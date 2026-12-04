package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class ExemploSteamDouble {
    public static void main(String[] args){
        List<Double> numeros = new ArrayList<>();
         numeros.add(10.0);
         numeros.add(5.0);
         numeros.add(20.0);



         //Procurar
        //findFirst -> achar o primeiro

         numeros.stream()
                .filter(num -> num < 10.0)
                .findFirst();
        


         //Sum -> somar
        Double total = numeros.stream().reduce((a,b) -> a+b).orElse(0.0);
        System.out.println(total);
    }
}
