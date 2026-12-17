/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaVirtualTCP;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

/**
 *
 * @author 2DAM
 */
public class Servidor {

    static final int puertoAcceso = 5000;

    public static void main(String[] args) {
        ServerSocket socket = null;
        ArrayList<Producto> catalogoProductos = new ArrayList<>();

        Producto p1 = new Producto(1, "Teclado", 25);
        Producto p2 = new Producto(2, "Ratón", 15);
        Producto p3 = new Producto(3, "Monitor", 120);
        Producto p4 = new Producto(4, "Auriculares", 30);
        Producto p5 = new Producto(5, "Webcam", 40);

        catalogoProductos.add(p1);
        catalogoProductos.add(p2);
        catalogoProductos.add(p3);
        catalogoProductos.add(p4);
        catalogoProductos.add(p5);

        try {
            socket = new ServerSocket(puertoAcceso);
        } catch (Exception e) {
            System.out.println("Error estableciendo conexion");
        }

        try {
            while (true) {
                Socket socketCliente = null;
                socketCliente = socket.accept();
                
                new Worker(socketCliente, catalogoProductos).start();
            }
        } catch (Exception e) {
            System.out.println("Error en el procesamiento de un cliente");
        }

        try {
            socket.close();
        } catch (Exception e) {
            System.out.println("Error liberando recursos del servidor");
        }
    }

}
