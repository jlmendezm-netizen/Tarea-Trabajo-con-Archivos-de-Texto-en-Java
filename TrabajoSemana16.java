/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajosemana16;
import java.io.*;


public class TrabajoSemana16 {

    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("mis_notas.txt");
            PrintWriter pw = new PrintWriter(fw);
            
            pw.println("1.- Hoy aprendí a usar FileWriter en Java.");
            pw.println("2.- Aprender no siempre es entender todo a la primera, sino tener la voluntad de volver a intentarlo con más claridad. Hoy descubrí que incluso los errores pueden enseñarme si los observo con paciencia y ganas de mejora.");
            pw.println("3.- Practicar con ejemplos me ayuda a entender mejor.");

            pw.close();
            fw.close();

            System.out.println("Archivo mis_notas.txt creado y escrito correctamente.\n");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }

         try {        
            BufferedReader br = new BufferedReader(new FileReader("mis_notas.txt"));
            String linea;
            System.out.println("Leyendo contenido del archivo:");
            
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }            
            br.close();
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    } 
}
