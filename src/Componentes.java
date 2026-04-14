import java.util.ArrayList;

public class Componentes {
    enum TipoFormato{
        ATX, MICRO_ATX
    }
    enum TipoDDR{
        DRR4, DDR5
    }

    abstract class Componente{
        private String nombre;
        private String fabricante;
        private double precio;
        private int consumo;

        public Componente(String nombre, String fabricante, double precio, int consumo){
            this.nombre = nombre;
            this.fabricante = fabricante;
            this.precio = precio;
            this.consumo = consumo;
        }


        public double getPrecio() {
            return precio;
        }
        public int getConsumo() {
            return consumo;
        }
        public String getNombre() {
            return nombre;
        }
    }

    class MemoriaRam extends Componente{
        public MemoriaRam(String nombre, String fabricante, double precio, int consumo){
            super(nombre, fabricante, precio, consumo);
        }
    }

    class GDDR extends MemoriaRam{
        public GDDR(String nombre, String fabricante, double precio, int consumo){
            super(nombre, fabricante, precio, consumo);
        }
    }

    class DDR extends MemoriaRam{
        private TipoDDR tipo;

        public DDR(String nombre, String fabricante, double precio, int consumo, TipoDDR tipo){
            super(nombre, fabricante, precio, consumo);
            this.tipo = tipo;
        }

        public TipoDDR getTipo() {
            return tipo;
        }
    }

    class Gpu extends Componente{
        public Gpu(String nombre, String fabricante, double precio, int consumo){
            super(nombre, fabricante, precio, consumo);
        }
    }

    class FuenteAlimentacion extends Componente{
            private int potencia;
            public FuenteAlimentacion(String nombre, String fabricante, double precio, int consumo, int potencia){
                super(nombre, fabricante, precio, consumo);
                this.potencia = potencia;

            }

            public int getPotencia() {
                return potencia;
            }
    }


    class PlacaBase extends Componente{
        private TipoFormato formato;
        private boolean esGaming;
        private ArrayList<MemoriaRam> modulosRAM = new ArrayList<>();
        private ArrayList<Gpu> listaGPU = new ArrayList<>();

        public PlacaBase(String nombre, String fabricante, double precio, int consumo, TipoFormato formato, boolean esGaming){
            super(nombre, fabricante, precio, consumo);
            this.formato = formato;
            this.esGaming = esGaming;
        }

        public boolean agregarRAM(MemoriaRam nuevaRam){
            if (nuevaRam instanceof GDDR){
                System.out.println("Error: No se puede poner GDDR en la placa.");
                return false;
            }

            if (modulosRAM.size() >= 4){
                System.out.println("Error: Slots de RAM llenos.");
                return false;
            }

            if (!modulosRAM.isEmpty() && nuevaRam instanceof DDR){
                DDR nueva = (DDR) nuevaRam;
                DDR primera = (DDR) modulosRAM.get(0);

                if (nueva.getTipo() != primera.getTipo()){
                    System.out.println("Error: No se puede mezclar DDR4 con DDR5.");
                    return false;
                }
            }
            modulosRAM.add(nuevaRam);
            return true;
        }

        public void inspeccionarRAM(){
            int d4 = 0, d5 = 0, gddr = 0;
            for (MemoriaRam memoria : modulosRAM){
                if (memoria instanceof DDR){
                    if (((DDR) memoria).getTipo() == TipoDDR.DRR4) d4++;
                    else d5++;
                } else if (memoria instanceof GDDR){
                    gddr++;
                }
            }
            System.out.println("Inventario RAM: DDR4: " + d4 + " | DDR5: " + d5 + " | GDDR: " + gddr);
        }

        public TipoFormato getFormato() {
            return formato;
        }
        public boolean esGaming() {
            return esGaming;
        }
        public ArrayList<MemoriaRam> getModulosRAM() {
            return modulosRAM;
        }

        public double getPrecioTotal(){
            double total = this.getPrecio();

            for (MemoriaRam memoria : modulosRAM){
                total += memoria.getPrecio();
            }

            for (Gpu grafica : listaGPU) {
                total += grafica.getPrecio();
            }

            return total;
        }
    }

    class Caja extends Componente{
        private TipoFormato formato;

        public Caja(String nombre, String fabricante, double precio, int consumo, TipoFormato formato){
            super(nombre, fabricante, precio, consumo);
            this.formato = formato;
        }

        public TipoFormato getFormato() {
            return formato;
        }
    }

    class Refrigeracion extends Componente{
        public Refrigeracion(String nombre, String fabricante, double precio, int consumo){
            super(nombre, fabricante, precio, consumo);
        }
    }

    class Cpu extends Componente{
        public Cpu(String nombre, String fabricante, double precio, int consumo){
            super(nombre, fabricante, precio, consumo);
        }
    }


    class Ordenador {
        private Caja caja;
        private PlacaBase placa;
        private FuenteAlimentacion fuente;

        public void encender() {
            int consumoTotal = placa.getConsumo() + fuente.getConsumo();

            if (consumoTotal < fuente.getPotencia()) {
                System.out.println("¡PC encendido!");
            } else {
                System.out.println("La fuente no aguanta.");
            }
        }
    }

}

