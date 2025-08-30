
package registro.de.estudiante;


public class RegistroDeEstudiante {

    public static void main(String[] args) {
           Estudiante est = new Estudiante();
           est.nombre = "Nicolas";
           est.apellido = "Bonanno";
           est.curso = "Segundo";
           est.calificacion = 8.75;
           
           est.mostrarInfo();
           est.subirCalificacion(1.25);
           System.out.println("");
           est.mostrarInfo();
           est.bajarCalificacion(7);
           System.out.println("");
           est.mostrarInfo();
    }
    
    }
    
