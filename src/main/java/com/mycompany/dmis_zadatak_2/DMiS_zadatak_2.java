/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dmis_zadatak_2;

/**
 *
 * @author vabiel
 */
public class DMiS_zadatak_2 {

    public static void main(String[] args) {
        Skladiste skladiste = new Skladiste(5);

        Proizvodjac[] proizvodjaci = new Proizvodjac[10];
        for (int i = 0; i < 10; i++) {
            proizvodjaci[i] = new Proizvodjac(skladiste, 500, 2000);
            proizvodjaci[i].start();
        }

        Potrosac[] potrosaci = new Potrosac[10];
        for (int i = 0; i < 10; i++) {
            potrosaci[i] = new Potrosac(skladiste, 500, 2000);
            potrosaci[i].start();
        }

        Izvestac izvestac = new Izvestac(skladiste, 10000);
        izvestac.start();

        try {
            Thread.sleep(60000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        for (int i = 0; i < 10; i++) {
            proizvodjaci[i].interrupt();
            potrosaci[i].interrupt();
        }
        izvestac.interrupt();
    }
}
