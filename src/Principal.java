import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        Componentes.PlacaBase placa = new Componentes.PlacaBase("B550", "Gigabyte", 150.0, 50, Componentes.TipoFormato.ATX, false);
        Componentes.DDR ram1 = new Componentes.DDR("Fury", "Kingston", 45.0, 5, Componentes.TipoDDR.DRR4);
        Componentes.DDR ram2 = new Componentes.DDR("Fury", "Kingston", 45.0, 5, Componentes.TipoDDR.DRR4);

        placa.agregarRAM(ram1);
        placa.agregarRAM(ram2);

        placa.inspeccionarRAM();

        double costeTotal = placa.getPrecioTotal();
        System.out.println("\n El coste total es de: " + costeTotal + "€");
        System.out.print("¿Cuánto presupuesto tienes? ");
        double presupuesto = teclado.nextDouble();

        if (presupuesto >= costeTotal) {
            System.out.println("¡Compra realizada! El cambio: " + (presupuesto - costeTotal) + "€");
        } else {
            System.out.println("Error: faltan " + (costeTotal - presupuesto) + "€");
        }
    }
}