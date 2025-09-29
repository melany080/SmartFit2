package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Membresia SMARTFIT🤸🏼‍♀️");
        System.out.println("-------------------------");
        // crear un software que permita el ingreso a un usuario con nombre y contraseña que solo permita
        //hasta 3 intentos y si no logra ingresar correctamente lo bloquee


        //1. formulando los datos de BD
        String nombreGuardadoBD="melany080";
        String contraseñaGuaradadBD="melany2007";

        //"2 Capturando los datos del usuario


        //3. Comparar si los datos coinciden o No

        //4. Contador de opciones(intentos);
        Integer contador=0;
        while(contador<3){
            Scanner leerTeclado=new Scanner(System.in);
            System.out.println("1. Digita tu usuario👩🏽: ");
            String nombreDigitado=leerTeclado.nextLine();
            System.out.println("2. Digita tu contraseña🔒: ");
            String contraseñaDigitada=leerTeclado.nextLine();

            if (nombreGuardadoBD.equals(nombreDigitado) &&contraseñaGuaradadBD.equals(contraseñaDigitada) ){
                System.out.println("Bienvenido");
                break;
            } else{
                System.out.println("Coraxon no puedes entrar");
                contador++;
            }
        }



    }
}