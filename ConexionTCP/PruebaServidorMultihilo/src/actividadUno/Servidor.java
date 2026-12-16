/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadUno;

import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author 2DAM
 */
public class Servidor {

    public static final int puertoEscucha = 5000;

    public static void main(String[] args) {
        
        // Escucha del servidor y apertura de la escucha 
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(puertoEscucha);
        } catch (Exception e) {
            System.out.println("Error \n" + e.getMessage());
        }
        
        // Gestion de los clientes
        try {
            while (true) {
                Socket socketCliente = null;
                socketCliente = serverSocket.accept();

                new Worker(socketCliente).start();
            }

        } catch (Exception e) {
            System.out.println("Error \n" + e.getMessage());
        }

        // Liberacion de recursos servidor
        try {
            serverSocket.close();
        } catch (Exception e) {
            System.out.println("Error \n" + e.getMessage());
        }

    }
}
