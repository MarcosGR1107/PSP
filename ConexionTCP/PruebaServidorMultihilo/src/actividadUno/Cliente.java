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
import java.util.Scanner;

/**
 *
 * @author 2DAM
 */
public class Cliente {

    static String dir = "localhost";
    static int puerto = 5000;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Socket socketCliente = null;
        BufferedReader entrada = null;
        PrintWriter salida = null;

        String linea;

        try {
            socketCliente = new Socket(dir, puerto);
            entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
            salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true);
        } catch (Exception e) {
            System.out.println("Error estableciendo conexion\n" + e.getMessage());
        }

        try {
            while (true) {
                System.out.println("Enviar al SV");
                linea = sc.nextLine();
                salida.println(linea);
                linea = entrada.readLine();
                System.out.println("Server: " + linea);

                if (linea.equalsIgnoreCase("fin")) {
                    break;
                }
            }
        } catch (Exception e) {
        }

        try {
            sc.close();
            socketCliente.close();
            entrada.close();
            salida.close();
        } catch (Exception e) {
            System.out.println("Error liberando recursos\n" + e.getMessage());
        }
    }

}
