/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadUno;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

/**
 *
 * @author 2DAM
 */
public class Worker extends Thread {

    Socket socketCliente;
    BufferedReader entrada = null;
    PrintWriter salida = null;

    public Worker(Socket socketCliente) {
        this.socketCliente = socketCliente;
    }

    @Override
    public void run() {
        try {
            while (true) {
                entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
                salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true);

                String str = entrada.readLine();

                System.out.println("Recibido del cliente " + str);

                // Devolución al cliente (Lo que ve el cliente de texto)
                if (str.equals("fin")) {
                    salida.println("Adios");
                    break;
                } else {
                    salida.println("Recibido en servidor " + str);

                }
            }

        } catch (Exception e) {
            System.out.println("Error\n" + e.getMessage());
        }

        try {

            entrada.close();
            salida.close();
            socketCliente.close();
        } catch (Exception e) {
            System.out.println("Error cerrando recursos\n" + e.getMessage());
        }
    }

    private String calcular(String operacion){
        // \\s es una REGEX de espacio en blanco
        String[] partes = operacion.trim().split("\\s+");
        if(partes.length != 3){
            System.out.println("");
        }
        
        return "";
    }
}
