/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana15;
import java.util.HashMap; 
import java.util.HashSet;
/**
 *
 * @author USER_LENOVO
 */
public class Tareasemana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        HashSet<String> estudiante = new HashSet<>();
        estudiante.add("Alex");
        estudiante.add("German");
        estudiante.add("Fathy");
        HashMap<String, Double> notas = new HashMap<>();
        notas.put("Alex", 9.4);
        notas.put("German", 10.7);
        notas.put("Fathy", 8.5);
         for(String e: estudiante){
             System.out.println(e + " : "+ notas.get(e));
         }
        
    }
    
}
