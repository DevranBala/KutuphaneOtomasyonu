package uyg;

import javax.swing.SwingUtilities;

public class KutuphaneUygulama {

    public static void main(String[] args) {
        
        // Arayüzü güvenli bir şekilde başlat
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                KutuphaneArayuz arayuz = new KutuphaneArayuz();
                arayuz.setVisible(true);
            }
        });
    }
}