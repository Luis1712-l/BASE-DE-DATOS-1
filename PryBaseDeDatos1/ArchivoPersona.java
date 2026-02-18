import java.io.*;
import java.util.*;

public class ArchivoPersona {

    String archivo = "personas.txt";

    // LISTAR
    public void listar() throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;

        while((linea = br.readLine()) != null)
            System.out.println(linea);

        br.close();
    }

    // AGREGAR
    public void agregar(Persona p) throws Exception {

        PrintWriter pw =
                new PrintWriter(new FileWriter(archivo, true));

        pw.println(p.toArchivo());
        pw.close();
    }

    // BUSCAR
    public void buscar(String codigo) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;

        while((linea = br.readLine()) != null){

            String datos[] = linea.split(";");

            if(datos[0].equals(codigo))
                System.out.println("Encontrado: " + linea);
        }

        br.close();
    }

    // ELIMINAR
    public void eliminar(String codigo) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        PrintWriter pw = new PrintWriter("temp.txt");

        String linea;

        while((linea = br.readLine()) != null){

            String datos[] = linea.split(";");

            if(!datos[0].equals(codigo))
                pw.println(linea);
        }

        br.close();
        pw.close();

        new File(archivo).delete();
        new File("temp.txt").renameTo(new File(archivo));
    }

    // MODIFICAR (solo nombre para hacerlo básico)
    public void modificar(String codigo, String nuevoNombre) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        PrintWriter pw = new PrintWriter("temp.txt");

        String linea;

        while((linea = br.readLine()) != null){

            String datos[] = linea.split(";");

            if(datos[0].equals(codigo))
                datos[2] = nuevoNombre;

            pw.println(String.join(";", datos));
        }

        br.close();
        pw.close();

        new File(archivo).delete();
        new File("temp.txt").renameTo(new File(archivo));
    }
}
