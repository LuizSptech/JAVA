package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class ExemploStream {
    public static void main(String[] args){
        List<String> nomes =  new ArrayList<>();
        nomes.add("Gabriel");
        nomes.add("Arthur");
        nomes.add("Sophie");
        nomes.add("Enzo");
        nomes.add("Luiz");
        nomes.add("Leticia");
        nomes.add("Arthur");
        System.out.println("Todos os nomes");
        System.out.println(nomes);

        //Filter: filtar os elementos
        List<String> nomesComA = nomes.stream().filter
                (nomeDavez -> nomeDavez.startsWith("L")).toList();
        System.out.println(nomesComA);


        //Map Transformar os dados
        List<String> nomesUpper = nomes.stream().map(nomeDaVez -> nomeDaVez.toUpperCase()).toList();
        System.out.println(nomesUpper);


        //Distinct: sem duplicatas
        List<String> nomesUnicos = nomes.stream().distinct().toList();
        System.out.println(nomesUnicos);

        //Nomes lower case apenas com quem começa com "A"

        List<String> nomesLower = nomes.stream().filter(nomesDavez -> nomesDavez.startsWith("A")).map(nomeVez -> nomeVez.toLowerCase()).toList();
        System.out.println(nomesLower);

        //Sort Ordenar

        List<String> ordenados = nomes.stream().sorted().toList();
        System.out.println(ordenados);
    }
}
