public class Alumno {

    // Atributos
    String nombre;
    String matricula;
    double cal1;
    double cal2;
    double cal3;

    // Constructor
    public Alumno(String nombre, String matricula) {
        this.nombre = nombre;
        this.matricula = matricula;
    }

    // Método para poner calificaciones
    public void setCalificaciones(double c1, double c2, double c3) {
        cal1 = c1;
        cal2 = c2;
        cal3 = c3;
    }

    // Calcular promedio
    public double calcularPromedio() {
        return (cal1 + cal2 + cal3) / 3;
    }

    // Mostrar información
    public void mostrarAlumno() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matricula: " + matricula);
        System.out.println("Promedio: " + calcularPromedio());
        System.out.println("-------------------");
    }
}