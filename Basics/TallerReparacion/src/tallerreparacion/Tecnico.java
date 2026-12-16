/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerreparacion;

import java.util.concurrent.ThreadLocalRandom;

/**
 *
 * @author marco
 */
public class Tecnico extends Thread {

    private Taller taller;

    public Tecnico(Taller taller) {
        this.taller = taller;
    }

    @Override
    public void run() {

        try {
            System.out.println("Tecnico esperando a que haya 3 moviles...");
            taller.esperarInicio();
            System.out.println("Tecnico comienza a trabajar.");
            
            while (!taller.todosProcesados()) {
                int id = taller.retirarMovil();
                Thread.sleep(ThreadLocalRandom.current().nextInt(100, 401));
                taller.finalizarReparacion(id);
                taller.esperarRecogida(id);
            }

            System.out.println("SIMULACION FINALIZADA");

        } catch (InterruptedException e) {
            System.out.println("Tecnico interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}
