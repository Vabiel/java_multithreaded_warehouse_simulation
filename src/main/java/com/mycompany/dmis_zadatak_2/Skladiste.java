/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dmis_zadatak_2;

/**
 *
 * @author vabiel
 */
public class Skladiste {

    private static int statId = 0;
    private int id = ++statId;
    private int[] niz;
    private int ulaz;
    private int izlaz;
    private int stanje;
    private final int kapacitet;

    public int getStanje() {
        return stanje;
    }

    public int getId() {
        return id;
    }

    public Skladiste(int kapacitet) {
        this.kapacitet = kapacitet;
        niz = new int[kapacitet];
    }

    public synchronized void Stavi(int element) throws
            InterruptedException {
        while (stanje == kapacitet) {
            wait();
        }
        niz[ulaz++] = element;
        stanje++;
        if (ulaz == kapacitet) {
            ulaz = 0;
        }
        notifyAll();
    }

    public synchronized int Uzmi() throws InterruptedException {
        while (stanje == 0) {
            wait();
        }
        int element = niz[izlaz];
        niz[izlaz++] = 0;
        stanje--;
        if (izlaz == kapacitet) {
            izlaz = 0;
        }
        notifyAll();
        return element;
    }

    public synchronized String getSadrzaj() {
        StringBuilder sb = new StringBuilder();
        sb.append("Skladiste ").append(id).append(" [stanje: ").append(stanje).append("/").append(kapacitet).append("]: ");
        int index = izlaz;
        for (int i = 0; i < stanje; i++) {
            sb.append(niz[index]);
            if (i < stanje - 1) sb.append(", ");
            index = (index + 1) % kapacitet;
        }
        return sb.toString();
    }
}
