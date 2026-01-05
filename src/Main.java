//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    System.out.println("Mi primer Programa en Java");
     Scanner teclado = new Scanner(System.in);
     //Pedir datos del alumno
    System.out.println("Ingrese el nombre del alumno:");
    String nombre = teclado.nextLine();
    //Pedir tres calificaciones
    System.out.println("Ingrese la calificacion de la tarea: ");
    Double tarea = teclado.nextDouble();

    System.out.println("Ingrese la calificacion de la evaluacion: ");
    Double evaluacion = teclado.nextDouble();

    System.out.println("Ingrese la calificacion del proyecto: ");
    Double proyecto = teclado.nextDouble();

    //Calcular Promedio
    Double promedio = (tarea+evaluacion+proyecto)/3;
    System.out.println("El alumno" +nombre +"tiene un promedio de:" +promedio);


}


