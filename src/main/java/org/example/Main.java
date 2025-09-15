package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Restaurante tradicion antigua");
        System.out.println("*****************************");

        String rojo = "\u001B[31m";
        System.out.println(rojo + "menu del dia 🥡");

        String amarillo = "\u001B[33m";
        System.out.println(amarillo + "1.Entradas 🥟:");
        System.out.println("*****Empanaditas de iglesia ----> $18000");
        System.out.println("***** picada antioqueña (choricitos, morcillitas, patacon ---->$33000");
        System.out.println("*****arepa de mote con quesito ----> $15000");
        System.out.println("***** salchipapas paisa (papa criolla, papa capira, chicharron, salchicha ranchera, queso) ---->35000");

        String verde = "\u001B[32m";
        System.out.println(verde + "2. sobremesa 🥃:");
        System.out.println("***** aguapanela con limon ---->6000");
        System.out.println("***** chocolate migao ---->12500");
        System.out.println("***** shot de tapa roja ---->8000");
        System.out.println("***** shot de tapa azul ---->11000");
        System.out.println("***** shot de tapa verde ---->12000");
        System.out.println("***** coctel cucaracho ---->38500");
        System.out.println("***** coctel BlodyMary ---->40000");
        System.out.println("caverne savugnon ----> 850000");

        String azul = "\u001B[34m";
        System.out.println(azul + "3. platos fuertes🍜:");
        System.out.println("*****sancocho trifasico ----> 48000");
        System.out.println("***** bandeja paisa ---->62000");
        System.out.println("*****sancocho trifasico ----> 48000");
        System.out.println("*****Mondongo de la abue ----> 52000");
        System.out.println("*****sopa del obispo ----> 40000");
        System.out.println("*****sopa de la juanfe ----> 42000");

        String purpura = "\u001B[35m";
        System.out.println(purpura + "4.postres🧁");
        System.out.println("*****arroz con leche----> 19000");
        System.out.println("*****brevas con arequipe ----> 20000");
        System.out.println("*****dulce de vitoria ----> 18000");

        //creando un ciclo para seleccionar el pedido:

        Scanner leerTeclado = new Scanner(System.in);
        Integer opcionMenu = 0;
        while (opcionMenu != 5) {
            System.out.println("dijita una opcion:");
            opcionMenu = leerTeclado.nextInt();
        }
    }
}