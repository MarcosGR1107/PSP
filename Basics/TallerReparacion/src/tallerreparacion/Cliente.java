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
public class Cliente extends Thread {

    private int id;
    private Taller taller;

    public Cliente(int id, Taller taller) {
        this.id = id;
        this.taller = taller;
    }

    @Override
    public void run() {

        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(0, 301));
            System.out.println("Cliente " + (id + 1) + " llega al taller.");
            taller.depositarMovil(id);
            taller.recogerMovil(id);

        } catch (InterruptedException e) {
            System.out.println("Cliente interrumpido. "+id);
            Thread.currentThread().interrupt();
        }
    }
}
