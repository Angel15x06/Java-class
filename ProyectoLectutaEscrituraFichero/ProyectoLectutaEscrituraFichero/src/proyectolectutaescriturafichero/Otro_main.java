/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectolectutaescriturafichero;
import java.io.*;
import java.util.Scanner;
/**
 *
 * @author scorp
 */
public class Otro_main {
    public static void main(String[] args) {
        File f=new File("prueba2.txt");
        Scanner sc=new Scanner (System.in);
        /*char letra;
        char letra2;
        System.out.println("Introduce letra entre A, T, G o C");
        letra=sc.next().charAt(0);
        System.out.println("Por cual la quieres cambiar? A, T, G o C");
        letra2=sc.next().charAt(0);*/
    try{
        FileWriter fW =new FileWriter(f);
       // BufferedWriter bW= new BufferedWriter (fW);
        BufferedReader bR=new BufferedReader(new FileReader("compra.txt"));
        String palabra=bR.readLine();
        while(palabra!=null){
            String [] array= palabra.split(":");
            System.out.println(array[0]);
            System.out.println(array[1]);
            palabra=bR.readLine();
        }
        
    }catch(Exception e){
        System.out.println("Error");
    }
    }
}
