/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medacquenoentras;

/**
 *
 * @author scorp
 */
public class Persona {
    private int edad;
    private String nombre;

    public Persona(String nombre,int edad ) throws EdadNoPermitidaException{
        if(edad<18){
            throw new EdadNoPermitidaException ("Edad no permitida");
        }
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    

    @Override
    public String toString() {
        return nombre+":"+edad;
    }
    
    
}
