// Main.java — prueba de la clase Estudiante
public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante(); // Usando el constructor por defecto
        System.out.println("############## Sistema de Matricula #################");
        e1.setNombres("Ana Karina");
        e1.setApellidos("Martos Torres");
        e1.setCarrera("");
        e1.setEdad(19);
        e1.setCodigo("");
        e1.setDni("44128717");
        e1.setEstaMatriculado(false);

        System.out.println("Total estudiantes: " + e1.informacionBasica(true));
    }
}
