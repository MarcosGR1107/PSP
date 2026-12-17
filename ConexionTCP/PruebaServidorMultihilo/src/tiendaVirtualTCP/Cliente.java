/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaVirtualTCP;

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
    static String rutaSv = "localhost";
    static int puertoSv = 5000;
    static Scanner sc = new Scanner(System.in);
    
    
    public static void main(String[] args) {
        Socket socketCliente = null;
        BufferedReader entrada = null;
        PrintWriter salida = null;
        
        String linea;
        
        
        try{
            socketCliente = new Socket(rutaSv, puertoSv);
            entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));
            salida = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socketCliente.getOutputStream())), true);
            salida.println("Conexión establecida con el servidor");
        }catch(Exception e){
            System.out.println("Error en la conexion con el servidor");
        }
        
        try {
            while(true){
                System.out.println("");
                
            }
        } catch (Exception e) {
            System.out.println("Error en la gestión\n"+e.getMessage());
        }
        
        try {
            socketCliente.close();
            entrada.close();
            salida.close();
        } catch (Exception e) {
            System.out.println("Error liberando recursos del cliente");
        }
    }
}
