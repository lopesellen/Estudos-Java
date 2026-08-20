
package com.mycompany.testeuth;

   public class TesteUth {

    public static void main(String[] args) {

        System.out.println("Olá, coração!");

        System.out.println("file.encoding = "
                + System.getProperty("file.encoding"));

        System.out.println("stdout.encoding = "
                + System.getProperty("stdout.encoding"));

        System.out.println("native.encoding = "
                + System.getProperty("native.encoding"));
    }
}
