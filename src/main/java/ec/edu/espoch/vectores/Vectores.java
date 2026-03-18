package ec.edu.espoch.vectores;

import java.util.Scanner;

public class Vectores {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
       int []ventas =new int [7];
       int valorTotal=0;
       int valorMaximo=0;
       int ventasSuperiorPromedio=0;
       int promedio=0;
       //ingreso de ventas
        System.out.println("ingrese los valores de las ventas");
        for (int i = 0; i < ventas.length; i++) {
            ventas[i]=leer.nextInt();
            valorTotal = valorTotal+ventas[i];
        }
        //muestras ventas
       for (int i = 0; i < ventas.length; i++) {
            System.out.println("venta "+i+":"+ventas[i]);
        }
       promedio= (valorTotal / ventas.length);
        for (int i = 0; i < ventas.length; i++) {
            if (ventas[i] > valorMaximo){
                valorMaximo= ventas[i];
                
            }
            if (ventas[i]>promedio){
                ventasSuperiorPromedio++;
            }
        }
        System.out.println("---------------------------------------------");
        System.out.println("valor total= " + valorTotal);
        System.out.println("---------------------------------------------");
        System.out.println("Promedio de ventas= " + valorTotal/ventas.length);
        System.out.println("---------------------------------------------");
        System.out.println("valor maximo: " + valorMaximo);
        System.out.println("---------------------------------------------");
        System.out.println("N, dias superior promedio:" + ventasSuperiorPromedio);
    }
}
/*
        Scanner leer = new Scanner(System.in);
        //declarar
        int[] notas = new int[4];

        for (int i = 0; i < notas.length; i++) {
            System.out.println("ingrese los valores en la posicion=" + i);
            notas[i] = leer.nextInt();

        }
        for (int i = 0; i < notas.length; i++) {
            System.out.println("valor=" + i + ":" + notas[i]);
        }
*/