abstract class UnidadEntrega {
    protected String transporte;
    protected String nombreOperador;
    protected double capacidadCarga;
    protected String zona;
    protected String pedido;
    protected int tiempo;

    public UnidadEntrega(String transporte, String nombreOperador, double capacidadCarga,
                         String zona, String pedido, int tiempo) {
        this.transporte = transporte;
        this.nombreOperador = nombreOperador;
        this.capacidadCarga = capacidadCarga;
        this.zona = zona;
        this.pedido = pedido;
        this.tiempo = tiempo;
    }

    public abstract void mostrarInfo();
    public abstract void realizarEntrega();
}

interface Operable {
    void iniciarOperacion();
    void finalizarOperacion();
}

class Bicicleta extends UnidadEntrega implements Operable {
    private String electrica;

    public Bicicleta(String transporte, String nombreOperador, double capacidadCarga,
                     String zona, String pedido, int tiempo, String electrica) {
        super(transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo);
        this.electrica = electrica;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Informacion del pedido:");
        System.out.println("Transporte: " + transporte + " (" + electrica + ")");
        System.out.println("Operador: " + nombreOperador);
        System.out.println("Capacidad: " + capacidadCarga + " kg");
        System.out.println("Pedido: " + pedido);
    }

    @Override
    public void realizarEntrega() {
        System.out.println("Iniciando entrega de " + pedido + " en zona: " + zona);
    }

    @Override
    public void iniciarOperacion() {
        System.out.println("Pedido en camino... tiempo estimado: " + tiempo + " minutos");
    }

    @Override
    public void finalizarOperacion() {
        System.out.println("Pedido entregado con exito");
    }
}

class Motocicleta extends UnidadEntrega implements Operable {
    private String marca;

    public Motocicleta(String transporte, String nombreOperador, double capacidadCarga,
                       String zona, String pedido, int tiempo, String marca) {
        super(transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo);
        this.marca = marca;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Informacion del pedido:");
        System.out.println("Transporte: " + transporte + " (" + marca + ")");
        System.out.println("Operador: " + nombreOperador);
        System.out.println("Capacidad: " + capacidadCarga + " kg");
        System.out.println("Pedido: " + pedido);
    }

    @Override
    public void realizarEntrega() {
        System.out.println("Iniciando entrega de " + pedido + " en zona: " + zona);
    }

    @Override
    public void iniciarOperacion() {
        System.out.println("Pedido en camino... tiempo estimado: " + tiempo + " minutos");
    }

    @Override
    public void finalizarOperacion() {
        System.out.println("Pedido entregado con exito");
    }
}

class Dron extends UnidadEntrega implements Operable {
    private String tipoVuelo;

    public Dron(String transporte, String nombreOperador, double capacidadCarga,
                String zona, String pedido, int tiempo, String tipoVuelo) {
        super(transporte, nombreOperador, capacidadCarga, zona, pedido, tiempo);
        this.tipoVuelo = tipoVuelo;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Información del pedido:");
        System.out.println("Transporte: " + transporte + " (" + tipoVuelo + ")");
        System.out.println("Operador: " + nombreOperador);
        System.out.println("Capacidad: " + capacidadCarga + " kg");
        System.out.println("Pedido: " + pedido);
    }

    @Override
    public void realizarEntrega() {
        System.out.println("Iniciando entrega de " + pedido + " en zona: " + zona);
    }

    @Override
    public void iniciarOperacion() {
        System.out.println("Pedido en camino.... tiempo estimado: " + tiempo + " minutos");
    }

    @Override
    public void finalizarOperacion() {
        System.out.println("Pedido entregado con éxito");
    }
}

public class Main {
    public static void main(String[] args) {
        UnidadEntrega[] transportes = {
            new Bicicleta("Bicicleta", "Juan", 80, "Calle 7a #13-A", "Armario", 300, "electrica"),
            new Motocicleta("Motocicleta", "Ana", 150, "Carrera 10 #20-30", "Televisor", 120, "Yamaha"),
            new Dron("Dron", "Carlos", 20, " Norte de Bogota", "Medicamentos", 30, "automatico")
        };

        for (UnidadEntrega t : transportes) {
            t.mostrarInfo();
            t.realizarEntrega();

            if (t instanceof Operable) {
                Operable op = (Operable) t;
                op.iniciarOperacion();
                op.finalizarOperacion();
            }

           
        }
    }
}
