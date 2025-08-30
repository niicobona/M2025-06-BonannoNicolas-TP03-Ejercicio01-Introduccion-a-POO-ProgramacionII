
package registro.de.estudiante;


public class Estudiante {
         String nombre;
         String apellido;
         String curso;
         double calificacion;
        
        void mostrarInfo() {
            System.out.println("Nombre: "+ nombre + "\nApellido: " + apellido + "\nCurso: " + curso + " \nCalifiacion: " + calificacion);
        }
        
        double subirCalificacion(double puntos) {
             calificacion += puntos;
            return calificacion;
            }
        
        double bajarCalificacion(double puntos){
            calificacion -= puntos;
            return calificacion;
        }
}
