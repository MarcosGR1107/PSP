/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaservidormultihilo;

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

    public Worker(Socket socketCliente) {
        this.socketCliente = socketCliente;
    }
    
    
    
    @Override
    public void run() {
        BufferedReader entrada = null;
        PrintWriter salida = null;

        try{
        while (true) {
            entrada = new BufferedReader(
                    new InputStreamReader(socketCliente.getInputStream()));
            // Establece canal de salida
            salida = new PrintWriter(
                    new BufferedWriter(
                            new OutputStreamWriter(socketCliente.getOutputStream())), true);
            String str = entrada.readLine();

            System.out.println("Cliente: " + str);
            salida.println(str);

            if (str.equals("Adios")) {
                break;
            }
        }
    }catch(Exception e){System.out.println("Error en el cliente\n"+e.getMessage());}
    }

}
