package model;

import exceptions.AzioneException;

public interface Creatura {
    void emettiVerso();
    void eseguiAzione(CreaturaFantastica creaturaFantastica) throws AzioneException;
    String getNome();
}
