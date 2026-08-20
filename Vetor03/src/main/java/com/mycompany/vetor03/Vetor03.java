
package com.mycompany.vetor03;

import java.util.Arrays;

public class Vetor03 {

    public static void main(String[] args) {
        double v[] = {3.5, 2.75, 9, -4.5};
        Arrays.sort(v); // para ordenar valores de dentro dos vetores
        for (double valor: v) { /*Para cada double que existir no vetor v, coloque esse valor na variável valor.*/
            System.out.println(valor + " ");
        }
    }
}
