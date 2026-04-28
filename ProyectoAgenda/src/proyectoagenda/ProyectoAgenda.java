/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoagenda;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author scorp
 */
public class ProyectoAgenda {

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int size=leer();
        int resp=0;
        int resp2=0;
        Persona p=null;
        
        do {
            System.out.println("1. Ajustes  2.Insertar Contacto  3.Ver contactos 4.Mayuscula 5.Salir");
            resp=sc.nextInt();
            switch(resp){
                case 1:
                    size=leer();
                    System.out.println("El size es: "+size);
                    System.out.println("Quieres cambiar size 1.Si 2.No");
                    resp2=sc.nextInt();
                    switch(resp2){
                        case 1:
                            System.out.println("Introduce valor");
                            size=sc.nextInt();
                            //Para convertir int a String
                            String textosize=String.valueOf(size);
                            escribir("setup.txt",textosize);
                    }
                    break;
                case 2:
                    int num=leer();
                    if(num<=0){
                        System.out.println("Para insertar tiene que ir a Ajustes y aumentar el tamaño");
                    }else{
                        int linea=contarLineas();
                        if(linea>=num){
                            System.out.println("la agenda esta llena");
                        }else{
                            System.out.println("Introduce nombre");
                            String nombre=sc.next();
                            System.out.println("Escribe el numero de la persona");
                            int numero=sc.nextInt();
                            p=new Persona(nombre,numero);
                            escribir("agenda.txt",p.toString());
                        }
                    }
                    break;
                case 3:
                    leerAgenda();
                    break;
                case 4:
                    try{
                    BufferedReader bR = new BufferedReader(new FileReader("agenda.txt"));
                    BufferedWriter bW= new BufferedWriter(new FileWriter("agendaMayus.txt"));
                    String linea=bR.readLine();
                    while(linea!=null){
                        bW.write(linea.toUpperCase());
                        bW.newLine();
                        linea=bR.readLine();
                    }
                    bR.close();
                    bW.close();
                    }catch(IOException e){
                        System.out.println("Error de archivo");
                    }
                    break;
                case 5:
                    break;
                default:System.out.println("No puedes introducir ese numero");
            }
        } while (resp!=5);

        
    }

    private static int leer() {
        int num=0;
        try{
            BufferedReader bR = new BufferedReader(new FileReader("setup.txt"));
            String aux= bR.readLine();
            //Esta forma es para pasar de string a int
            num=Integer.parseInt(aux);
        }catch(IOException e){
            System.out.println("Error archivo");
            }
        return num;
    }

    private static void escribir(String setuptxt, String textosize) {
        try{
            BufferedWriter bW= new BufferedWriter(new FileWriter(setuptxt,true));
            bW.write(textosize);
            bW.newLine();
            bW.close();
        }catch(IOException e){
            System.out.println("Error de archivo");
        }
    }

    private static int contarLineas() {
        int linea=0;
        try{
            BufferedReader bR= new BufferedReader(new FileReader("agenda.txt"));
                String aux=bR.readLine();
                while(aux!=null){
                    linea++;
                    aux=bR.readLine();
                }
                bR.close();
        }catch(IOException e){
            System.out.println("Error archivo");
        }
        return linea;
    }

    private static void leerAgenda() {
        try{
            BufferedReader bR = new BufferedReader(new FileReader("agenda.txt"));
            String aux= bR.readLine();
            while(aux!=null){
                System.out.println(aux);
                aux=bR.readLine();
            }
            bR.close();
        }catch(IOException e){
            System.out.println("Error archivo");
            }
    }
    
}

