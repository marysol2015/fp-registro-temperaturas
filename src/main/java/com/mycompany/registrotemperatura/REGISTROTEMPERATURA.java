/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrotemperatura;

/**
 *
 * @author SONIA
 */
public class REGISTROTEMPERATURA {

    public static void main(String[] args) {
        
     String[] ciudad = {"Riobamba","Quito","Atacames"};
     int nusemana=2;
     int numdias =7;
     
     double [][][] temp={
         
        //Semana1RIOBAMBA
         {
         {9, 11, 12, 14, 15,18, 21},
         {9, 10, 11, 12, 16, 17, 19}
         
         },
             //SEMA1QUITO
          {
              {8, 9, 10, 12, 15, 16, 18},
              {9, 11, 10, 12, 14, 16, 18}
         
          },
          //SEMAN1ATACAMES
           {
              {22, 23, 24, 25, 26, 27, 28},
              {21, 23, 24, 25, 26, 27, 28}              
          }
    
     };
     
     //BUCLE PARA CADA CIUDAD
     for(int i=0;i< ciudad.length;i++)
     {
     String ciudactual = ciudad[i];
     System.out.println("Calculo de promedio de para la ciudad de " +ciudactual);
  
     //cada semana
      for(int j=0;j < nusemana;j++)
      {
      double sumsem1 =0;
        
      //temperatura de cada dia
         for(int k=0;k < numdias;k++)
         {
         sumsem1 += temp [i][j][k];
         
         }
      double promedsem1 = sumsem1/numdias;
      System.out.printf("      - Promedio de la Semana %d: %.2f Grados Centigrados" ,(j+1), promedsem1);
      }
      System.out.println("..............");
     }
    }
}