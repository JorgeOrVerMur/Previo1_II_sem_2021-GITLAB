/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Analisis_algoritmo;

import java.util.Scanner;

/**
 *
 * @author COLOQUE ACÁ SUS NOMBRES COMPLETOS
 */
public class Previo1 {

    public static void main(String[] args) {
        //char vectorFizzBuzz[] = leerCodigoFizz();
        //imprimirVector(vectorFizzBuzz);

        char vectorFizzBuzz2[] = leerCodigoFizz();
        //getNumeroFizzBuzzz(vectorFizzBuzz2);
        System.out.println("El código fizzBuzz es:" + getNumeroFizzBuzzz(vectorFizzBuzz2));

    }

    /*

NO VALIDO TRABAJAR CON REEMPLAZOS
     */
    private static long getNumeroFizzBuzzz(char[] vectorFizzBuzz2) {
        String str = "";
        for (char dato1 : vectorFizzBuzz2) {
            str += dato1;

        }
        //System.out.println("LA  CADENA "+str);

        String str1 = str;
        String str2;
        str2 = str1.replaceAll("fizz", "3");
        System.out.println("La cadena queda si contiene un FIZZ queda " + str2);

        String str3 = str;
        String str4;
        str4 = str1.replaceAll("buzz", "6");
        System.out.println("La cadena queda si contiene un BUZZ queda " + str4);

        String str5 = str;
        String str6;
        str6 = str5.replaceAll("fizzbuzz", "15");
        System.out.println("La cadena queda si contiene un FIZZBUZZ queda" + str6);

        return 0;
    }

    /**
     * **************************************************************
     */
    /**
     * *******************METODOS DE AYUDA PARA LECUTURA DE
     * DATOS*******************************************
     */
    /**
     * *******************NO DEBEN SER MODIFICADOS******************
     */
    /**
     * **************************************************************
     */
    /**
     * Esté método lee la cadena, NO HAY QUE CALCULARLE SU COSTO
     *
     * @return un vector de char con un código fizz buzz
     */
    private static char[] leerCodigoFizz() {
        Scanner in = new Scanner(System.in);
        limpiar();
        System.out.println("Por favor digite una cadena de fizzbuzz:");
        String cadena = in.nextLine().toLowerCase();
        return cadena.toCharArray();
    }

    private static void imprimirVector(char v[]) {
        limpiar();
        System.out.println("Vector de códigos:");
        for (char dato : v) {
            System.out.print(dato + "\t");
        }
        System.out.println("");
    }

    private static void limpiar() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
