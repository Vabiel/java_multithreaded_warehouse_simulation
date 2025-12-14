/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dmis_zadatak_2;

/**
 *
 * @author vabiel
 */
import java.util.logging.Level;
import java.util.logging.Logger;

public class Proizvodjac extends Thread {

    private static int statId = 0;
    private int id = ++statId;
    private Skladiste skladiste;
    private int brojac = 0;
    private int minTime;
    private int maxTime;
    private int trajanje = minTime + (int) Math.random() * (maxTimeminTime);

    public Proizvodjac(Skladiste skladiste, int minTime, int maxTime) {
        this.skladiste = skladiste;
        this.minTime = minTime;
        this.maxTime = maxTime;
    }

    public void run() {
        System.out.println("Proizvodjac " + id + " je krenuo sa proizvodnjom");
        try {
            while (!interrupted()) {
                int trajanje = minTime + (int) Math.random() * (maxTimeminTime);
                sleep(trajanje);
                int proizvod = id * 1000 + brojac++;
                skladiste.Stavi(proizvod);
                System.out.println("Proizveden je proizvod" + proizvod);
            }
        } catch (InterruptedException ex) {
            System.out.println("Prozivodjac " + id + " je zavrsio sa radom");
        }
    }
}
