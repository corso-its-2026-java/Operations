package com.its.operations;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class Operazioni {

    public Double somma(@RequestParam Double num1, @RequestParam Double num2){
        return num1+num2;
    }

    public Double sottrazione(@RequestParam Double num1, @RequestParam Double num2){
        return num1-num2;
    }

    public Double moltiplicazione(@RequestParam Double num1, @RequestParam Double num2){
        return num1*num2;
    }

    public String divisione(@RequestParam Double num1, @RequestParam Double num2){
        if (num1==0)
            return "Risultato indeterminato";
        if (num2<=0)
            return "Operazione impossibile";
        Double risultato = num1/num2;
        return String.valueOf(risultato) ;
    }

    public String allOperations(@RequestParam Double num1, @RequestParam Double num2) {
        StringBuilder sb = new StringBuilder();
        Double somma = somma(num1, num2);
        sb.append("Somma=" +somma+ "\n" );
        Double sottrazione = sottrazione(num1, num2);
        sb.append("Sottrazione=" +sottrazione+ "\n");
        Double moltiplicazione= moltiplicazione(num1, num2);
        sb.append("Moltiplicazione=" +moltiplicazione+ "\n");
        String divisione = divisione(num1,num2);
        sb.append("Divisione=" +divisione);
        return sb.toString();
    }


}
