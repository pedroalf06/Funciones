/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.co.unipacifico.funcion;
import java.util.Scanner;
/**
 *
 * @author ALUMNO#
 */
public class Funcion {
 //Variables Globales
 static int num1;
 static int num2;
 static int suma=0;
 
 //Funcion de entrada de datos
 public static void entrada(){
    
     Scanner sc = new Scanner(System.in);
     System.out.println("Ingrese el numero 1:");
     num1 = sc.nextInt();
     System.out.println("Ingrese el numero 2:");
     num2 = sc.nextInt();
    
 }
 
 //Funcion donde se procesan u operan los datos
 public static void proceso(){
     suma = num1 + num2;
 }
  
 //Funcion donde se imprime o muestran los datos
 public static void salida(){
      System.out.println("Resultado es: "+suma);
 }
    
 //Funcion principal main donde se llaman las funciones o metodos
 public static void main(String[] args) {
        
        entrada();
        proceso();
        salida();
        
    }
 }
