/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoestrellita2;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class ProyectoEstrellita2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String frase;
        
        String [][] diccionario= new String[10][2];
        try{
            System.out.println("Escribeme una frase con insultos");
            frase=sc.nextLine();
            BufferedWriter bW= new BufferedWriter (new FileWriter("input.txt"));
            bW.write(frase);
            bW.close();
            
            BufferedReader bR=new BufferedReader(new FileReader("insultos.txt"));
            String palabra=bR.readLine();
            int cont=0;
            while(palabra!=null){
                String [] palabras =palabra.split(":");
                diccionario [cont][0]=palabras[0];
                diccionario [cont][1]=palabras[1];
                cont++;
                palabra=bR.readLine();
                
            }
           
                   for (int i = 0; i < diccionario.length; i++) {
                       System.out.println(Arrays.toString(diccionario[i]));
            }
                
            
            bR.close();
            
            for (int i = 0; i < diccionario.length; i++) {
                       frase=frase.replaceAll(diccionario[i][0],diccionario[i][1]);
            }
            System.out.println(frase);
            BufferedWriter bC= new BufferedWriter (new FileWriter("output.txt"));
            bC.write(frase);
            bC.close();
          
                
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    
}
}
