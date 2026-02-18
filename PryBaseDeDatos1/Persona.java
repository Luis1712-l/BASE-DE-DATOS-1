public class Persona {

    String codigo;
    String apellido;
    String nombre;
    String sexo;
    String edad;
    String ciudad;
    String telefono;
    String correo;

    public Persona(String codigo, String apellido, String nombre,
                   String sexo, String edad, String ciudad,
                   String telefono, String correo) {

        this.codigo = codigo;
        this.apellido = apellido;
        this.nombre = nombre;
        this.sexo = sexo;
        this.edad = edad;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String toArchivo() {
        return codigo+";"+apellido+";"+nombre+";"+sexo+";"
                +edad+";"+ciudad+";"+telefono+";"+correo;
    }
}
