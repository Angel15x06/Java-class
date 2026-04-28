/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_colecciones;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Proyecto_Colecciones {

    public static void main(String[] args) {
        //Primera manera
        ArrayList<Integer> primerArray= new ArrayList<Integer>();
        //Segunda manera
        
        primerArray.add(3);
        primerArray.add(2);
        primerArray.add(2);
        System.out.println(primerArray);
        
        //Esto para eliminar uno en concreto por numero
       /* primerArray.remove(2);
        System.out.println(primerArray);
        //Esto para eliminar todo
        primerArray.clear();
        System.out.println(primerArray);*/
        
       //Añade un 5 en posicion 1
        primerArray.add(1,5);
        System.out.println(primerArray);
        //Busca un 3 
        System.out.println(primerArray.contains(3));
        //Devuelve el numero
        System.out.println(primerArray.get(0));
        //Devuelve posicion
        System.out.println(primerArray.indexOf(5));
        System.out.println(primerArray.isEmpty());
        
        //Elimina la posicion
        primerArray.remove(0);
        System.out.println(primerArray);
        //Muestra el tamaño
        System.out.println(primerArray.size());
        //Convertir array list en normal como hemos hecho antes.
        Integer [] arrayOld2=primerArray.toArray(new Integer[0]);
        System.out.println(Arrays.toString(arrayOld2));
        
        //Otro Array
        ArrayList<Integer> segundoArray= new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            segundoArray.add(i);
        }
        System.out.println(segundoArray);
        
        //Array con string
        ArrayList<String> cuartoArray= new ArrayList<>();
        cuartoArray.add("Pepe");
        cuartoArray.add("Juan");
        cuartoArray.add("Olga");
        for (int i = 0; i < cuartoArray.size(); i++) {
            System.out.println("nombre "+(i+1)+": "+cuartoArray.get(i));

        }
        //Aqui para convertir en lista de array normal al nuevo
        String[] nombre={"Pepe","Juan","Olga"};
        List<String>lista=new ArrayList<>(Arrays.asList(nombre));
        primerArray.set(0, 9);
        System.out.println(primerArray);
        
        
    }
        
        
}
