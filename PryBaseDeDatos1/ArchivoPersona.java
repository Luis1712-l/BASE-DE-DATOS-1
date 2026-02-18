import java.io.*;

public class ArchivoPersona {

    String archivo = "personas.txt";

    // convierte linea del txt a objeto
    private Persona convertir(String linea){

        String d[] = linea.split(";");

        return new Persona(
                d[0], d[1], d[2], d[3],
                d[4], d[5], d[6], d[7]);
    }

    // LISTAR
    public void listar() throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;

        System.out.println("\nCOD | APELLIDO | NOMBRE | SEXO | EDAD | CIUDAD | TELEFONO | CORREO");
        System.out.println("--------------------------------------------------------------------");

        while((linea = br.readLine()) != null){

            Persona p = convertir(linea);
            p.mostrar();
        }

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
        boolean encontrado = false;

        while((linea = br.readLine()) != null){

            Persona p = convertir(linea);

            if(p.codigo.equals(codigo)){
                System.out.println("\nPersona encontrada:");
                p.mostrar();
                encontrado = true;
            }
        }

        if(!encontrado)
            System.out.println("No existe ese codigo.");

        br.close();
    }

    // ELIMINAR
    public void eliminar(String codigo) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        PrintWriter pw = new PrintWriter("temp.txt");

        String linea;

        while((linea = br.readLine()) != null){

            Persona p = convertir(linea);

            if(!p.codigo.equals(codigo))
                pw.println(linea);
        }

        br.close();
        pw.close();

        new File(archivo).delete();
        new File("temp.txt").renameTo(new File(archivo));
    }

    // MODIFICAR (solo nombre)
    public void modificar(String codigo, String nuevoNombre) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        PrintWriter pw = new PrintWriter("temp.txt");

        String linea;

        while((linea = br.readLine()) != null){

            String d[] = linea.split(";");

            if(d[0].equals(codigo))
                d[2] = nuevoNombre;

            pw.println(String.join(";", d));
        }

        br.close();
        pw.close();

        new File(archivo).delete();
        new File("temp.txt").renameTo(new File(archivo));
    }
}
