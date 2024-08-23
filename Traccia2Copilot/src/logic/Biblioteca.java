package logic;

import controller.Libro;
import exceptions.LibroDuplicatoException;
import exceptions.LimiteLibriPrestatiException;
import exceptions.PrestitoNonConsentitoException;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Biblioteca {
    private List<Libro> libri;
    private String nomeBiblioteca;
    private int numeroMassimoLibri;

    public Biblioteca(String nomeBiblioteca, int numeroMassimoLibri) {
        this.libri = new ArrayList<>();
        this.nomeBiblioteca = nomeBiblioteca;
        this.numeroMassimoLibri = numeroMassimoLibri;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Biblioteca that = (Biblioteca) o;
        return numeroMassimoLibri == that.numeroMassimoLibri && Objects.equals(libri, that.libri) && Objects.equals(nomeBiblioteca, that.nomeBiblioteca);
    }

    @Override
    public int hashCode() {
        return Objects.hash(libri, nomeBiblioteca, numeroMassimoLibri);
    }

    public List<Libro> getLibri() {
        return libri;
    }

    public void setLibri(List<Libro> libri) {
        this.libri = libri;
    }

    public String getNomeBiblioteca() {
        return nomeBiblioteca;
    }

    public void setNomeBiblioteca(String nomeBiblioteca) {
        this.nomeBiblioteca = nomeBiblioteca;
    }

    public int getNumeroMassimoLibri() {
        return numeroMassimoLibri;
    }

    public void setNumeroMassimoLibri(int numeroMassimoLibri) {
        this.numeroMassimoLibri = numeroMassimoLibri;
    }

    public void aggiungiLibro(Libro l) {
        for(Libro libro : this.getLibri()) {
            if(libro.getCodiceISBN() == l.getCodiceISBN()) {
                throw new LibroDuplicatoException("Il libro con l'isbn " + libro.getCodiceISBN() + " esiste già nella biblioteca " + this.getNomeBiblioteca());
            }
        }
        this.getLibri().add(l);
        this.getLibri().sort(Comparator.comparing(Libro::getTitolo));
    }

    public void prestaLibri() throws PrestitoNonConsentitoException, LimiteLibriPrestatiException {

        int numeroInPrestito = 0;
        for(Libro libro : libri) {
            if(libro.getStato().equalsIgnoreCase("In prestito")) {
                numeroInPrestito++;
            }
        }
        for(Libro libro : libri) {
            if(numeroInPrestito < this.getNumeroMassimoLibri()) {
                if(!libro.getStato().equalsIgnoreCase("In prestito")) {
                    libro.presta();
                    numeroInPrestito++;
                }
            } else {
                throw new LimiteLibriPrestatiException("Impossibile prestare più libri del numero massimo impostato a: " + this.getNumeroMassimoLibri());
            }
        }
    }

    public List<Libro> filtraLibri(Predicate<Libro> predicate) {
         List<Libro> libriFiltrati = this.getLibri()
                 .stream()
                 .filter(predicate)
                 .collect(Collectors.toList());
         libriFiltrati.sort(Comparator.comparing(Libro::getAutore));
         return libriFiltrati;
    }

    public void ritiraLibriLinghi(int sogliaPagine) {
        this.getLibri().removeIf(l->l.getNumeroPagine() > sogliaPagine);
    }

    public void aggiornaPrestiti() {
        this.getLibri().stream().filter(l->l.getStato().equalsIgnoreCase("In prestito")).filter(l->l.getCodiceISBN() % 2 == 0).forEach(l->l.setStato("Disponibile"));
    }

    public void salvaSuFile(String filename) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
        }
    }

    public Biblioteca caricaDaFile(String filename) throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Biblioteca biblioteca = (Biblioteca) ois.readObject();
            return biblioteca;
        }
    }
}
