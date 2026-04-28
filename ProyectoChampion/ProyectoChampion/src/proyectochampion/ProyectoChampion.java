/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectochampion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.*;
import java.util.Arrays;

/**
 *
 * @author scorp
 */
public class ProyectoChampion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try{
            BufferedReader bR=new BufferedReader(new FileReader("champion.txt"));
            String [] array= new String[4];
            String line="";
            int cont=0;
            line=bR.readLine();
            while(line!=null){
                line=line.toUpperCase();
                array[cont]=line;
                cont++;
                System.out.println(line);
                line=bR.readLine();
                
            }
            System.out.println(Arrays.toString(array));
            bR.close();
            BufferedWriter bW= new BufferedWriter (new FileWriter("champion.txt"));
            for (int i = 0; i < array.length; i++) {
                bW.write(array[i]);
                bW.newLine();
            }
            bW.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    
}
