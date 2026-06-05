
package Persistencia;

import java.io.*;
import java.util.List;
import Modelo.Proyecto;

public class ArchivoGestor {
    public static void guardarBinario(List<Proyecto> lista) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("proyectos.dat"))) {
            oos.writeObject(lista);
        }catch (IOException e) { System.out.println("No se puede guardar el archivo de texto"); }
    }

    @SuppressWarnings("unchecked")
    public static List<Proyecto> leerBinario() throws IOException, ClassNotFoundException {
        File f = new File("proyectos.dat");
        if (!f.exists()) return new java.util.ArrayList<>();
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<Proyecto>) ois.readObject();
        }
    }

    // Para exportar el reporte
    public static void exportarTXT(List<Proyecto> lista) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("reporte.txt", false))) {    //tiene false para volver a reescribir cada que se apriete el boton
            bw.write("-----REPORTE DE PROYECTOS DE EXTENSIÓN-----\n");
            for (Proyecto p : lista) {
                bw.write(p.generarResumen());
                bw.newLine();
            }
        }catch (IOException e) { System.out.println("No se puede guardar el archivo binario"); }
    }
}