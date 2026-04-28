/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoagenda;

/**
 *
 * @author scorp
 */
public class Persona {
    private int numero;
    private String nombre;

    public Persona(String nombre,int numero ){

        this.nombre = nombre;
        this.numero = numero;
    }
    

    @Override
    public String toString() {
        return nombre+":"+numero;
    }
}
