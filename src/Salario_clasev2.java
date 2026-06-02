public class Salario_clasev2 {

    private String nombre;
    private double horastrabajadas;
    private double pagoporhora;
    private double isr;
    private double salarioFinal;
    private double salariobruto;

    public Salario_clasev2(String nombre, double horastrabajadas, double pagoPorHora) {
        this.nombre = nombre;
        this.horastrabajadas = horastrabajadas;
        this.pagoporhora = pagoPorHora;
    }

    public void calcularSalario() {
        salariobruto = horastrabajadas * pagoporhora;
        isr = salariobruto * 0.10; // 10% de ISR ficticio
        salarioFinal = salariobruto - isr;
    }

    public void mostrarResultado() {
        System.out.println("\n--- RESULTADO ---");
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario bruto: $" + salariobruto);
        System.out.println("ISR (10%): $" + isr);
        System.out.println("Salario final: $" + salarioFinal);

        if (salarioFinal > 12000) {
            System.out.println("El empleado tiene un salario alto");
        }else {
        System.out.println("Su salario es bajo busca otra chamba");
        }
        }
    }



