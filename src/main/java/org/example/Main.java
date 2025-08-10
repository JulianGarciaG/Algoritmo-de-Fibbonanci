package org.example;
/**
 * @autor: Julian Andres Garcia Galeano
 * @fecha: 22/10/2024
 * @descripcion: Primeros 50 elementos de fibbonanci
 */
public class Main{
    public static void main(String[] args) {
        long a = 0;
        long b = 1;
        long c;
        for (int i = 0; i <= 50; i++){
            System.out.println(a);
            c = a + b;
            a = b;
            b = c;
        }

    }

}