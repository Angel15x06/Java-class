/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoexcepcionbanco;

import java.util.Scanner;

/**
 *
 * @author scorp
 */
public class ProyectoExcepcionBanco {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        try {
        System.out.println("Introduce nombre");
        String titular=sc.next();
        System.out.println("Introduce numero");
        int numero=sc.nextInt();
        
            Cuenta c= new Cuenta(titular, numero, 500);
            c.movimiento(-1000);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        } catch(java.util.InputMismatchException e){
            System.out.println("Error por atos incorrectos");
            System.out.println(e.getMessage());
        } catch(Exception e){
            System.out.println("Error general");
        }
    }
    
}
