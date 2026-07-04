// Clase que representa el envio de un paquete
public class Envio {
    private Paquete paquete;
    private String tipoEnvio;
    private boolean conSeguro;

    // Constructor del envio
    public Envio(Paquete paquete, String tipoEnvio, boolean conSeguro) {
        this.paquete = paquete;
        this.tipoEnvio = tipoEnvio;
        this.conSeguro = conSeguro;
    }

    // Cargo base fijo para cualquier envio
    public double calcularCargoBase() {
        return 50;
    }

    // Cargo extra dependiendo del tipo de envio
    public double calcularCargoTipoEnvio() {
        if (tipoEnvio.equalsIgnoreCase("Express")) {
            return 80;
        } else if (tipoEnvio.equalsIgnoreCase("Mismo dia")) {
            return 150;
        } else {
            return 0;
        }
    }

    // Si el cliente quiere seguro, se agrega un cargo sencillo
    public double calcularSeguro() {
        if (conSeguro || paquete.esFragil()) {
            return 40;
        }
        return 0;
    }

    // Calcula el total sumando todos los cargos
    public double calcularTotal() {
        return calcularCargoBase() + paquete.calcularCargoPorPeso() + calcularCargoTipoEnvio() + calcularSeguro();
    }

    // Muestra el resumen como si fuera un ticket
    public void mostrarTicket() {
        System.out.println("==============================");
        System.out.println("        TICKET DE ENVIO");
        System.out.println("==============================");
        paquete.mostrarDatos();
        System.out.println("Tipo de envio: " + tipoEnvio);
        System.out.println("Seguro: " + (conSeguro ? "Si" : "No"));
        System.out.println("Cargo base: $" + calcularCargoBase());
        System.out.println("Cargo por peso: $" + paquete.calcularCargoPorPeso());
        System.out.println("Cargo por tipo de envio: $" + calcularCargoTipoEnvio());
        System.out.println("Cargo de seguro: $" + calcularSeguro());
        System.out.println("TOTAL A PAGAR: $" + calcularTotal());
        System.out.println();
    }
}
