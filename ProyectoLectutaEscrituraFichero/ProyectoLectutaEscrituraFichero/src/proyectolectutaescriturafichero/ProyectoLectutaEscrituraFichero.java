/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectolectutaescriturafichero;
import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class ProyectoLectutaEscrituraFichero {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        /*File dir= new File("C:\\Users\\scorp\\OneDrive\\Escritorio");
        System.out.println(dir.getAbsoluteFile());
        File f= new File(dir,"prueba.txt");
        System.out.println("f.exists="+f.exists());
        System.out.println("f is file= "+f.isFile());
        System.out.println("d is file= "+dir.isFile());*/
        char letra;
        char letra2;
        File f=new File("prueba2.txt");
        File e=new File("ejercicio1.txt");
        System.out.println("Introduce letra entre A, T, G o C");
        letra=sc.next().charAt(0);
        System.out.println("Por cual la quieres cambiar? A, T, G o C");
        letra2=sc.next().charAt(0);
        try{
            FileReader fR= new FileReader(e);
            /*int num=fR.read();
            while(num!=-1){
                letra=(char)num;
                System.out.print(letra);
                num=fR.read();
            }**/
            BufferedReader bR= new BufferedReader(fR);
            String palabra=bR.readLine();
            String palabra2=palabra.replace(letra, letra2);
            System.out.println(palabra2);
            BufferedWriter bW= new BufferedWriter (new FileWriter(f));
            bW.write(palabra);
            bW.newLine();
            bW.write(palabra2);
            bW.close();
            /*System.out.println(palabra);
            palabra=bR.readLine();
            System.out.println(palabra);
            fR.close();*/
        //System.out.println(f.exists());
        /*try{
            FileReader fR= new FileReader(f);
            /*int num=fR.read();
            while(num!=-1){
                letra=(char)num;
                System.out.print(letra);
                num=fR.read();
            }
            BufferedReader bR= new BufferedReader(fR);
            String palabra=bR.readLine();
            /*System.out.println(palabra);
            palabra=bR.readLine();
            System.out.println(palabra);
            fR.close();*/
            
            /*while(palabra!=null){
                System.out.println(palabra);
                palabra=bR.readLine();
            }*/
            
        }catch(Exception a){
            System.out.println("Error del archivo");
        }
    }
    
}
