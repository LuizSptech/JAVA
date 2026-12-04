package school.sptech;

import java.nio.charset.IllegalCharsetNameException;

public class Main {
    public static void main(String[] args) {
        Integer[] lista = {0,1,2,3,4,5,6,7,8,9,10};
        Integer objetivo = 8;
        Integer indiceMenor = 0;
        Integer indiceMaior = lista.length;
        Integer meio = (indiceMenor + indiceMaior) / 2;
        Boolean encontrado = false;

        encontrar(lista, objetivo);


}

    public static Integer encontrar(Integer[] lista, Integer objetivo) {

        Integer inferior = 0;
        Integer sup = lista.length - 1;
        Integer meio = 0;
        while (inferior <= sup) {
            meio = (inferior + sup) / 2;
            if (lista[meio] == objetivo) {
                return meio;
            } else if (objetivo < lista[meio]) {
                sup = meio - 1;
            } else { inferior = meio + 1;
            }
        }
        return -1;
    }
    }


