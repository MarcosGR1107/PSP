
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaservidormultihilo;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author 2DAM
 */
public class BasicServer {

    public static final int PORT = 4444;

    public static void main(String[] args) throws IOException {
        // Establece el puerto en el que escucha peticiones
        ServerSocket socketServidor = null;
        try {
            socketServidor = new ServerSocket(PORT);
        } catch (IOException e) {
            System.out.println("No puede escuchar en el puerto: " + PORT);
            System.exit(-1);
        }
        System.out.println("Escuchando: " + socketServidor);

        try {
            while (true) {
                Socket socketCliente = null;

                socketCliente = socketServidor.accept();

                new Worker(socketCliente).start();
            }
            
        } catch (IOException e) {
            System.out.println("IOException:" + e.getMessage());
        }

        try {
            socketServidor.close();
        } catch (Exception e) {
            System.out.println("Error liberando recursos\n" + e.getMessage());
        }
    }
}
