import java.util.Scanner;

public class Programa2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String nombre;
        int horasTrabajadas;
        double tarifaHora;
        double sueldoBruto;
        double descuento;
        double sueldoNeto;

        System.out.print("Ingrese nombre del empleado: ");
        nombre = teclado.nextLine();

        System.out.print("Ingrese horas trabajadas: ");
        horasTrabajadas = teclado.nextInt();

        System.out.print("Ingrese tarifa por hora: ");
        tarifaHora = teclado.nextDouble();

        sueldoBruto = horasTrabajadas * tarifaHora;
        descuento = sueldoBruto * 0.13;
        sueldoNeto = sueldoBruto - descuento;

        System.out.println("\nEmpleado: " + nombre);
        System.out.println("Sueldo Bruto: " + sueldoBruto);
        System.out.println("Descuento (ONP): " + descuento);
        System.out.println("Sueldo Neto: " + sueldoNeto);
    }
}

class EJEMPLOPARCIAL {

    public static void main(String[] args){
        System.out.print("Hola a todos...!");
    }

}
