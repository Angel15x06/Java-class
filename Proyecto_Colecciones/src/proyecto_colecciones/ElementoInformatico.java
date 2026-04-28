/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_colecciones;

public class ElementoInformatico {
    private String nombre;
    private boolean estado;
    private int id;
    static int cont=0;

    public ElementoInformatico(String nombre) {
        this.nombre = nombre;
        estado=true;
        id=cont;
        cont++;
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return nombre + " estado=" + estado + " id=" + id;
    }
    
}
