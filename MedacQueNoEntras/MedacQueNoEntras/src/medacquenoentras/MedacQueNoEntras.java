/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package medacquenoentras;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MedacQueNoEntras {
    public static void main(String[] args) throws NombreNoValidoException {
        Scanner sc = new Scanner(System.in);
        String respuesta;
        BufferedWriter bW = null;

        System.out.println("Ey buenas, bienvenido a medac que no entras, si quieres entras debe darme datos compi");

        //try (BufferedWriter bW = new BufferedWriter(new FileWriter("output.txt"))) {
        try {
            bW = new BufferedWriter(new FileWriter("output.txt"));
            
            do {
                try {
                    String nombre="";
                    boolean nombreV = false;
                    do {
                        try {
                        System.out.println("Introduce el nombre: ");
                        nombre = sc.nextLine();
                        //Decirle a kiko que hemos usado trim pq quita los espcaios en blanco por si el usuario le da sin querer
                        //tambien el Empty que verifica si todo esta vacio para decirle que no puede dejar un espacio en blanco.
                        if (nombre.trim().isEmpty()) {
                        throw new NombreNoValidoException("No puedes dejar el nombre en blanco, compi! Escribe algo");
                        }
                        //el matches se usa comunmente para los @ en los correos, los dni, los numero de telefono
                        //ejemplos:  1 DNI: if (dni.matches("[0-9]{8}[A-Za-z]")) {
                        // El DNI es correcto
                        //2 numero de telefono: if (telefono.matches("[6789][0-9]{8}")) 
                        //3 email if (correo.matches("[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) 

                        else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                            throw new NombreNoValidoException("Ey compi el nombre solo puede contener letras y espacios, no pongas números.");
                        } else {
                            nombreV = true; 
                        }
                        }catch (NombreNoValidoException e) {
                            System.out.println(e.getMessage());
                        }
                    } while (nombreV!=true);
                    
                        boolean edadV = false;
                        int edad=0;
                    do {
                        
                    try {
                        System.out.println("Introduce la edad de " + nombre + ":");
                        edad = sc.nextInt();
                        sc.nextLine();
                        edadV = true;
                    } catch (InputMismatchException e) {
                        System.out.println("Debes introducir un número, no texto.");
                        sc.nextLine();
                    }
                } while (edadV!=true);
                    
                    Persona p = new Persona(nombre, edad);
                    bW.write(p.toString());
                    bW.newLine();

                } catch (EdadNoPermitidaException e) {
                    System.out.println(e.getMessage());
                    sc.nextLine(); 
                }
                do {
                    System.out.println("¿Quieres añadir otra persona? (si/no): ");
                    respuesta = sc.nextLine();
                    
                    if (!respuesta.equalsIgnoreCase("si") && !respuesta.equalsIgnoreCase("no")) {
                        System.out.println("Por favor solo es si o no, que no hay tanto misterio");
                    }
                } while (!respuesta.equalsIgnoreCase("si") && !respuesta.equalsIgnoreCase("no"));

            } while (respuesta.equalsIgnoreCase("si"));

            System.out.println("Ya has añadido a la gente que querias, mira el archivo compi");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (bW != null) {
                    bW.close();
                }
            } catch (IOException e) {
                System.out.println("Creo que no has metido nada en el archivo.");
            }
        }
    }
}
