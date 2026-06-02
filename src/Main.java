import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner leer = new Scanner(System.in);

        System.out.println("Nombre del empleado: ");
        String nombre = leer.nextLine();

        System.out.println("Horas de trabajo: ");
        double horas = leer.nextDouble();

        System.out.println("Pago por horas trabajadas: ");
        double pagoHora = leer.nextDouble();

        Salario_clasev2 empleado = new Salario_clasev2(nombre, horas ,pagoHora);

        empleado.calcularSalario();
        empleado.mostrarResultado();

        leer.close();

    }
}