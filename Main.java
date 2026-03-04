public class Main {

    public static void main(String[] args) {

        Escuela escuela = new Escuela();

        // Crear alumnos
        Alumno a1 = new Alumno("Juan", "001");
        a1.setCalificaciones(8, 9, 7);

        Alumno a2 = new Alumno("Maria", "002");
        a2.setCalificaciones(9, 8, 10);

        Alumno a3 = new Alumno("Luis", "003");
        a3.setCalificaciones(7, 6, 8);

        // Agregar a la escuela
        escuela.agregarAlumno1(a1);
        escuela.agregarAlumno2(a2);
        escuela.agregarAlumno3(a3);

        // Mostrar todos
        escuela.mostrarAlumnos();
    }
}