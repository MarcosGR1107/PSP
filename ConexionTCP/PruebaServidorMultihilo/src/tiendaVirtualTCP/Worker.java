/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaVirtualTCP;

import java.net.Socket;
import java.util.ArrayList;

/**
 *
 * @author 2DAM
 */
public class Worker extends Thread {

    Socket socketCliente;
    ArrayList<Producto> productos;

    public Worker(Socket socketCliente, ArrayList<Producto> productos) {
        this.socketCliente = socketCliente;
        this.productos = productos;
    }
    
    
    ArrayList<Producto> carrito = new ArrayList<>();

    @Override
    public void run() {

        try {
            while (true) {
                
                
            }
        } catch (Exception e) {

        } finally {

        }

    }
    

}
