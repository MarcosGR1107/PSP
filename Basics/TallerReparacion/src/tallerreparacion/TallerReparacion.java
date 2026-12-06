/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerreparacion;

/**
 *
 * @author marco
 */
public class TallerReparacion {

    public static void main(String[] args) {

        int numClientes = 12;
        Taller taller = new Taller(numClientes);
        
        Tecnico tecnico = new Tecnico(taller);
        Cliente[] clientes = new Cliente[numClientes];

        for (int i = 0; i < numClientes; i++) {
            clientes[i] = new Cliente(i, taller);
        }

        tecnico.start();

        for (int i = 0; i < numClientes; i++) {
            clientes[i].start();
        }

        try {
            for (int i = 0; i < numClientes; i++) {
                clientes[i].join();
            }

            tecnico.join();

        } catch (InterruptedException e) {
            System.out.println("Main interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}
