import java.util.Scanner;

public class Principal {

    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);
        ArchivoPersona ap = new ArchivoPersona();

        int op;

        do{

            System.out.println("\n--- MENU ---");
            System.out.println("1. Listar");
            System.out.println("2. Agregar");
            System.out.println("3. Buscar");
            System.out.println("4. Eliminar");
            System.out.println("5. Modificar");
            System.out.println("6. Salir");

            op = sc.nextInt();

            if(op==1)
                ap.listar();

            if(op==2){

                System.out.print("Codigo: ");
                String c = sc.next();

                System.out.print("Apellido: ");
                String a = sc.next();

                System.out.print("Nombre: ");
                String n = sc.next();

                System.out.print("Sexo: ");
                String s = sc.next();

                System.out.print("Edad: ");
                String e = sc.next();

                System.out.print("Ciudad: ");
                String ci = sc.next();

                System.out.print("Telefono: ");
                String t = sc.next();

                System.out.print("Correo: ");
                String co = sc.next();

                Persona p = new Persona(c,a,n,s,e,ci,t,co);

                ap.agregar(p);
            }

            if(op==3){
                System.out.print("Codigo: ");
                ap.buscar(sc.next());
            }

            if(op==4){
                System.out.print("Codigo: ");
                ap.eliminar(sc.next());
            }

            if(op==5){
                System.out.print("Codigo: ");
                String cod = sc.next();

                System.out.print("Nuevo nombre: ");
                String nom = sc.next();

                ap.modificar(cod, nom);
            }

        }while(op!=6);
    }
}
