import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//recordatorio 1 : a la hora de hacer POO, es muy necesario los Arraylist, porque he tenido errores ya que no pongo el array de cierto objeto y tardo mucho buscando porque.
        ArrayList<Profesor> profesores = new ArrayList<Profesor>();
        ArrayList<Materia> materias = new ArrayList<Materia>();
        ArrayList<Estudiante> estudiantes = new ArrayList<Estudiante>();
        ArrayList<Tarea> tareas = new ArrayList<Tarea>();
       
        int opcion;
        do {
            System.out.println("Bienvenido a la escuela Quipux");
            System.out.println("Que desea hacer?");
            System.out.println("1. Registrar Profesor");
            System.out.println("2. Registrar Estudiante");
            System.out.println("3. Registrar Materia");
            System.out.println("4. Asignar Tarea");
            System.out.println("5. Actividades de Estudiante");
            System.out.println("6. Actividades de Profesor");  
            System.out.println("7. Mostrar Información de los Registros");
            System.out.println("8. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("INGRESE LOS DATOS DEL PROFESOR");
                    System.out.print("Nombre del profesor: ");
                    String nombreProfesor = sc.nextLine();
                    System.out.print("Apellido del profesor: ");
                    String apellidoProfesor = sc.nextLine();
                    System.out.print("Documento del profesor: ");
                    int documentoProfesor = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Area del profesor: ");
                    String areaProfesor = sc.nextLine();
                    Profesor profesor = new Profesor(nombreProfesor, apellidoProfesor, documentoProfesor,areaProfesor);
                    profesores.add(profesor);
                    System.out.println("Profesor registrado con éxito.");
                    break;
                    
                case 2:
                    System.out.println("INGRESE LOS DATOS DEL ESTUDIANTE");
                    System.out.print("Nombre del estudiante: ");
                    String nombreEstudiante = sc.nextLine();
                    System.out.print("Apellido del estudiante: ");
                    String apellidoEstudiante = sc.nextLine();
                    System.out.print("Documento del estudiante: ");
                    int documentoEstudiante = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Grado del estudiante: ");
                    String gradoEstudiante = sc.nextLine();
                    Estudiante estudiante = new Estudiante(nombreEstudiante, apellidoEstudiante, documentoEstudiante, gradoEstudiante);
                    estudiantes.add(estudiante);
                    System.out.println(" Estudiante registrado con éxito.");
                    break;
                    
                case 3:
                    System.out.println("INGRESE LA MATERIA");
                    System.out.print("Nombre de la materia: ");
                    String nombreMateria = sc.nextLine();
                    System.out.print("Código de la materia: ");
                    int codigoMateria = sc.nextInt();
                    System.out.print("Salón: ");
                    int salonMateria = sc.nextInt();
                    sc.nextLine();
                    Materia materia = new Materia(nombreMateria, codigoMateria, salonMateria);
                    materias.add(materia);
                    System.out.println(" Materia registrada con éxito.");
                    break;

 //disclamer: intente que el nombre,codigo,salon de la materia sea el mismo que se agregue pero no supe como hacerlo, lo pedi a una inteligencia artificial pero no entendi bien que era lo que estaba haciendo asi que solo decidi que se coloquen los mismos datos que se colocaron al momento de registrar la materia, en algun futuro sabre como hacerlo como quiero.
                    case 4:
                        if (materias.isEmpty()){
                            System.out.println("Se necesita registrar una materia primero.");
                        } else {
                        System.out.println("ASIGNAR TAREA");
                        System.out.print("Coloca el nombre de la materia: ");
                        String nombreMateriaTarea = sc.nextLine();
                        System.out.println("Coloca el mismo codigo de la materia: ");
                        int codigoMateriaTarea = sc.nextInt();
                        System.out.println("Coloca el mismo salon de la materia: ");
                        int salonMateriaTarea = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Descripción de la tarea: ");
                        String descripcionTarea = sc.nextLine();
                        System.out.print("Plazo de entrega: ");
                        String plazoEntregaTarea = sc.nextLine();
                        Tarea tarea = new Tarea(nombreMateriaTarea, codigoMateriaTarea, salonMateriaTarea, descripcionTarea, plazoEntregaTarea);
                        tareas.add(tarea);
                        System.out.println("Tarea asignada con éxito.");
                        }
                        break;
//recordatorio 2: cuando se quiera agregar o registrar los datos del hijo, es necesario declarar "sc.nextLine();" cuando se termine de pedir los datos del padre, sino no se podra pedir los datos del hijo.
                case 5:
                    System.out.println("ACTIVIDAD DE ESTUDIANTE");
                    if (estudiantes.isEmpty()) {
                        System.out.println("Primero registre un estudiante");
                    } else {
                        for (Estudiante e : estudiantes) {
                            e.hacerTarea();
                            e.programarAlgo();
                        }
                    }
                    break;
//este for es un ciclo donde lo que hace es que se repite el proceso de la accion de profesor hasta que se termine la lista de profesores dependiendo de cuantos se hayan registrado para que impriman ambos la accion.
                case 6:
                    System.out.println("ACTIVIDADES DE PROFESOR ");
                    if (profesores.isEmpty()) {
                        System.out.println("Primero registre un profesor");
                    } else {
                        for (Profesor p : profesores) {
                            p.darClase();
                            p.colocarNotas();
                        }
                    }
                    break;
                case 7:
                    System.out.println("ENSEÑAR LA INFORMACION DE TODOS LOS REGISTROS");
                    if (profesores.isEmpty()) {
                        System.out.println(" No hay profesores registrados, porfavor registrelos.");
                    } else {
                        for (Profesor p : profesores) {
                            p.mostrarInformacion();
                        }
                    }
                    if (estudiantes.isEmpty()) {
                        System.out.println(" No hay estudiantes registrados, porfavor registrelos.");
                    } else {
                        for (Estudiante e : estudiantes) {
                            e.mostrarInformacion();
                        }
                    }
                    if (materias.isEmpty()) {
                        System.out.println(" No hay materias registradas, porfavor registrelas.");
                    } else {
                        for (Materia m : materias) {
                            m.mostrarInformacion();
                        }
                    }
                    if (tareas.isEmpty()) {
                        System.out.println(" No hay tareas asignadas, porfavor asigne una.");
                    } else {
                        for (Tarea t : tareas) {
                            t.mostrarInformacion();
                        }
                    }
                break;

                default:
                    System.out.println("Opción inválida. Por favor, elige una opción del menú.");
                    break;
            } 
        }while (opcion != 8);

            sc.close();
    }
}
//aclaraciones: hice el codigo en Replit, muchas de las cosas fueron hechas por el autocompletado y tambien me ayude de la inteligencia artificial de replit para que me ayudara a corregir errores y siempre vi que me faltaba mucha sintaxis y fue algo que me ayudo mucho en este trabajo, me gusto mucho aprender POO porque si ayuda a organizar mucho el codigo para que no se vea tan desordenado, hay algunos recordatorios propios para poder ayudarme a recordar los conceptos cuando los necesite.