package controller;

import exceptions.PrestitoNonConsentitoException;

public interface Prestabile {
    void presta() throws PrestitoNonConsentitoException;
}
