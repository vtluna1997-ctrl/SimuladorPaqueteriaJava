// Programa principal para probar el simulador de paqueteria
public class Main {
    public static void main(String[] args) {
        // Se crean algunos paquetes de ejemplo
        Paquete paquete1 = new Paquete("Caja con libros", 3.5, "Monterrey", false);
        Paquete paquete2 = new Paquete("Vaso de vidrio", 1.2, "Guadalajara", true);
        Paquete paquete3 = new Paquete("Ropa deportiva", 2.0, "Ciudad de Mexico", false);

        // Se crean los envios usando los paquetes anteriores
        Envio envio1 = new Envio(paquete1, "Estandar", false);
        Envio envio2 = new Envio(paquete2, "Express", true);
        Envio envio3 = new Envio(paquete3, "Mismo dia", false);

        // Se muestran los tickets para revisar que los metodos funcionan
        envio1.mostrarTicket();
        envio2.mostrarTicket();
        envio3.mostrarTicket();
    }
}
