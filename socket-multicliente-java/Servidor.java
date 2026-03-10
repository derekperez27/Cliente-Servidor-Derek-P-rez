import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        try {
            ServerSocket servidor = new ServerSocket(5000);
            System.out.println("Servidor iniciado en el puerto 5000...");

            while (true) {
                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado");

                Thread hilo = new Thread(new ManejadorCliente(cliente));
                hilo.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
