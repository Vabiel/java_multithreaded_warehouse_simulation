/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dmis_zadatak_2;

/**
 *
 * @author vabiel
 */
public class Izvestac extends Thread {
    private static int statId = 0;
    private int id = ++statId;
    private Skladiste skladiste;
    private int interval;

    public Izvestac(Skladiste skladiste, int interval) {
        this.skladiste = skladiste;
        this.interval = interval;
    }

    public int getIzvestacId() {
        return id;
    }

    @Override
    public void run() {
        System.out.println("Izvestac " + id + " je krenuo sa radom");
        try {
            while (!interrupted()) {
                System.out.println("=== IZVESTAJ " + id + " ===");
                System.out.println(skladiste.getSadrzaj());
                System.out.println("=====================");
                sleep(interval);
            }
        } catch (InterruptedException ex) {
            System.out.println("Izvestac " + id + " je zavrsio sa radom");
        }
    }
}
