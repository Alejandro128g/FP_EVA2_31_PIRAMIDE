/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_31_piramide;

import java.util.Scanner;

/**
 *
 * @author chchc
 */
public class EVA2_31_PIRAMIDE {

    public static void main(String[] args) {
       
        System.out.println("Hello World!");
        Scanner captu=new Scanner(System.in);
        int valor;
        
        System.out.println("escribe la cantidad");
        valor = captu.nextInt();
        
        for (int i = 1; i<= valor; i++){
            for (int j = 0; j < i; j++){
                 System.out.print("*");
            
            }
            System.out.println();
        }
         for (int i = valor; i>= 1; i--){
            for (int j = 0; j < i; j++){
                 System.out.print("*");
            
            }
            System.out.println();
        }
    }
}
