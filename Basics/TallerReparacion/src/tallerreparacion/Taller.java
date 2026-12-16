/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerreparacion;

/**
 *
 * @author marco
 */
public class Taller {

    private int[] estanteria = new int[3];
    private int numMoviles = 0;

    private boolean[] reparado;
    private boolean[] recogido;

    private int totalMoviles;
    private int movilesProcesados = 0;

    public Taller(int numClientes) {

        totalMoviles = numClientes;

        reparado = new boolean[numClientes];
        recogido = new boolean[numClientes];
    }

    public synchronized boolean todosProcesados() {
        return movilesProcesados == totalMoviles;
    }

    public synchronized void esperarInicio() throws InterruptedException {
        while (numMoviles < 3) {
            wait();
        }
    }

    public synchronized void depositarMovil(int id) throws InterruptedException {
        while (numMoviles == 3) {
            wait();
        }

        estanteria[numMoviles] = id;
        numMoviles++;

        System.out.println("Cliente " + (id + 1) + " deposita su movil. "+ "Estanteria: " + numMoviles + "/3");
        notifyAll();
    }

    public synchronized int retirarMovil() throws InterruptedException {
        while (numMoviles == 0) {
            wait();
        }
        int id = estanteria[0];

        for (int i = 0; i < numMoviles - 1; i++) {
            estanteria[i] = estanteria[i + 1];
        }
        numMoviles--;
        System.out.println("Tecnico retira el movil del cliente " + (id + 1) + ". Estanteria: " + numMoviles + "/3");
        notifyAll();
        return id;
    }

    public synchronized void finalizarReparacion(int id) {
        reparado[id] = true;
        System.out.println("Movil del cliente " + (id + 1) + " reparado.");
        notifyAll();
    }

    public synchronized void recogerMovil(int id) throws InterruptedException {
        while (!reparado[id]) {
            wait();
        }
        recogido[id] = true;
        movilesProcesados++;
        System.out.println("Cliente " + (id + 1) + " recoge su movil."+ (id + 1) + ".");
        notifyAll();
    }

    public synchronized void esperarRecogida(int id) throws InterruptedException {
        while (!recogido[id]) {
            wait();
        }
    }
}
