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
        
        Estudiante e2 = new Estudiante(); // Usando el constructor por defecto
        System.out.println("############## Sistema de Matricula #################");
        e2.setNombres("Ana Claudia");
        e2.setApellidos("Martos Torres");
        e2.setCarrera("");
        e2.setEdad(19);
        e2.setCodigo("");
        e2.setDni("44128718");
        e2.setEstaMatriculado(false);

        System.out.println("Total estudiantes: " + e2.informacionBasica(true));
    }
}
