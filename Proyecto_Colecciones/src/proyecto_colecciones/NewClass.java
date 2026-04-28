/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_colecciones;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/**
 *
 * @author scorp
 */
public class NewClass {
    public static void main(String[] args) {
        /*Scanner sc= new Scanner (System.in);
        ArrayList<ElementoInformatico> Array =new ArrayList<>();
        String nombre="";
        for (int i = 0; i < 5; i++) {
            System.out.println("Elije un nombre para un elemento");
            nombre=sc.next();
            Array.add(new ElementoInformatico(nombre));
        }
        System.out.println("Los que tiene id pares estan rotos");
        for (int i = 0; i < Array.size(); i++) {
            int getid= Array.get(i).getId();
            if(getid%2==0){
                Array.get(i).setEstado(false);
                
            }System.out.println(Array.get(i));
        }
        System.out.println("");
        for (ElementoInformatico elem:Array) {
            if(elem.getId()%2==0){
                elem.setEstado(false);
                
            }System.out.println(elem);
        }*/
        
        //Poder Ordenar la lista de numeros
        List<Integer> lista= new ArrayList<>();
        lista.add(7);
        lista.add(3);
        lista.add(9);
        Collections.sort(lista);
        System.out.println(lista);
        Collections.reverse(lista);
        System.out.println(lista);
        
        //Java te lo ordena alfabeticamente con String
        List<String> nombres2= new ArrayList <>();
        nombres2.add("Zoe");
        nombres2.add("Beatriz");
        nombres2.add("Alan");
        System.out.println(nombres2);
        
        Collections.sort(nombres2);
        System.out.println(nombres2);
        
        ArrayList<String> nombres=new ArrayList<String>();
        nombres.add("Kiko");
        nombres.add("Jaime");
        nombres.add("Lorenzo");
        nombres.add("Rocio");
        nombres.add("Ale");
        //Aqui tendria que salir una excepcion 
        /*for (int i = 0; i < nombres.size(); i++) {
            if(nombres.get(i).equals("Ale")){
                nombres.remove(i);
            }
        }
        System.out.println(nombres);*/
        
        //Tendria que salir una excepcion(a mi no me sale ns xq)
        for (String nombre1:nombres) {
            if(nombre1.equals("Lorenzo")){
                nombres.remove(nombre1);
            }
                
            System.out.println(nombres);
        }
        
    }
}
