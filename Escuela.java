public class Escuela {

    Alumno alumno1;
    Alumno alumno2;
    Alumno alumno3;

    // Agregar alumnos directamente
    public void agregarAlumno1(Alumno a) {
        alumno1 = a;
    }

    public void agregarAlumno2(Alumno a) {
        alumno2 = a;
    }

    public void agregarAlumno3(Alumno a) {
        alumno3 = a;
    }

    // Mostrar alumnos
    public void mostrarAlumnos() {
        alumno1.mostrarAlumno();
        alumno2.mostrarAlumno();
        alumno3.mostrarAlumno();
    }
}