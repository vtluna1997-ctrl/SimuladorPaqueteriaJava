// Clase sencilla para guardar los datos de un paquete
public class Paquete {
    private String descripcion;
    private double pesoKg;
    private String destino;
    private boolean fragil;

    // Constructor para crear un paquete con sus datos principales
    public Paquete(String descripcion, double pesoKg, String destino, boolean fragil) {
        this.descripcion = descripcion;
        this.pesoKg = pesoKg;
        this.destino = destino;
        this.fragil = fragil;
    }

    // Este metodo calcula un cargo extra segun el peso del paquete
    public double calcularCargoPorPeso() {
        return pesoKg * 25;
    }

    // Muestra los datos del paquete en la consola
    public void mostrarDatos() {
        System.out.println("Paquete: " + descripcion);
        System.out.println("Peso: " + pesoKg + " kg");
        System.out.println("Destino: " + destino);
        System.out.println("Fragil: " + (fragil ? "Si" : "No"));
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public String getDestino() {
        return destino;
    }

    public boolean esFragil() {
        return fragil;
    }
}
