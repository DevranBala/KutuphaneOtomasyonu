package uyg;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KutuphaneArayuz extends JFrame {

    // "Beyin" sınıfımızdan bir nesne
    private KutuphaneListesi kutuphane = new KutuphaneListesi();

    // Görsel Bileşenler
    private JTextField txtIsbn, txtAd, txtYazar, txtYayinevi;
    private JTextArea txtListeAlani;
    private JButton btnEkle, btnSil, btnListele, btnOduncAl, btnIadeEt;

    public KutuphaneArayuz() {
        // --- Ana Pencere Ayarları ---
        setTitle("Kütüphane Otomasyonu v1.0");
        setSize(800, 700); // Biraz daha uzun yapalım
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Ana Panel (Tüm içeriği tutacak) ---
        JPanel anaPanel = new JPanel(new BorderLayout(10, 10));
        anaPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- Üst Panel: Girdi Formu ---
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5)); // 4 satır, 2 sütun
        
        formPanel.add(new JLabel("ISBN:"));
        txtIsbn = new JTextField();
        formPanel.add(txtIsbn);

        formPanel.add(new JLabel("Kitap Adı:"));
        txtAd = new JTextField();
        formPanel.add(txtAd);

        formPanel.add(new JLabel("Yazar:"));
        txtYazar = new JTextField();
        formPanel.add(txtYazar);
        
        formPanel.add(new JLabel("Yayınevi:"));
        txtYayinevi = new JTextField();
        formPanel.add(txtYayinevi);

        // --- Merkez Panel: Liste Alanı ---
        txtListeAlani = new JTextArea("... Kütüphane listesi burada görünecek ...");
        txtListeAlani.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtListeAlani); // Kaydırma çubuğu

        // --- Alt Panel: Butonlar ---
        JPanel butonPanel = new JPanel(new GridLayout(2, 3, 10, 10)); // 2 satır, 3 sütun
        btnEkle = new JButton("Kitap Ekle");
        btnSil = new JButton("Kitap Sil (ISBN'e göre)");
        btnListele = new JButton("Tüm Kitapları Listele");
        btnOduncAl = new JButton("Ödünç Al (ISBN'e göre)");
        btnIadeEt = new JButton("İade Et (ISBN'e göre)");
        
        butonPanel.add(btnEkle);
        butonPanel.add(btnSil);
        butonPanel.add(btnListele);
        butonPanel.add(btnOduncAl);
        butonPanel.add(btnIadeEt);
        // (Bir butonluk yer boş kalacak, sorun değil)

        // --- Panelleri Ana Pencereye Ekleme ---
        anaPanel.add(formPanel, BorderLayout.NORTH);
        anaPanel.add(scrollPane, BorderLayout.CENTER);
        anaPanel.add(butonPanel, BorderLayout.SOUTH);

        add(anaPanel); // Ana paneli JFrame'e ekle

        // --- Olay Dinleyicilerini (Action Listeners) Ayarla ---
        butonOlaylariniAyarla();
    }

    private void butonOlaylariniAyarla() {

        // --- KİTAP EKLE Butonu ---
        btnEkle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String isbn = txtIsbn.getText().trim();
                String ad = txtAd.getText().trim();
                String yazar = txtYazar.getText().trim();
                String yayinevi = txtYayinevi.getText().trim();

                if (isbn.isEmpty() || ad.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "ISBN ve Kitap Adı boş bırakılamaz!", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String mesaj = kutuphane.kitapEkle(isbn, ad, yazar, yayinevi);
                JOptionPane.showMessageDialog(null, mesaj, "Kayıt İşlemi", JOptionPane.INFORMATION_MESSAGE);

                if (!mesaj.startsWith("HATA")) {
                    txtListeAlani.setText(kutuphane.kitaplariListele());
                    alanlariTemizle();
                }
            }
        });

        // --- KİTAP SİL Butonu ---
        btnSil.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String isbn = txtIsbn.getText().trim();
                if (isbn.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Lütfen silinecek kitabın ISBN'sini girin.", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String mesaj = kutuphane.kitapSil(isbn);
                JOptionPane.showMessageDialog(null, mesaj, "Silme İşlemi", JOptionPane.INFORMATION_MESSAGE);
                
                if (!mesaj.startsWith("HATA")) {
                    txtListeAlani.setText(kutuphane.kitaplariListele());
                    alanlariTemizle();
                }
            }
        });

        // --- TÜMÜNÜ LİSTELE Butonu ---
        btnListele.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListeAlani.setText(kutuphane.kitaplariListele());
            }
        });

        // --- ÖDÜNÇ AL Butonu ---
        btnOduncAl.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String isbn = txtIsbn.getText().trim();
                if (isbn.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Lütfen ödünç alınacak kitabın ISBN'sini girin.", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String mesaj = kutuphane.oduncAl(isbn);
                JOptionPane.showMessageDialog(null, mesaj, "Ödünç Alma İşlemi", JOptionPane.INFORMATION_MESSAGE);
                
                // Başarılı veya başarısız, her durumda listeyi yenilemek iyi olur (durum değişti)
                txtListeAlani.setText(kutuphane.kitaplariListele());
            }
        });

        // --- İADE ET Butonu ---
        btnIadeEt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String isbn = txtIsbn.getText().trim();
                if (isbn.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Lütfen iade edilecek kitabın ISBN'sini girin.", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String mesaj = kutuphane.iadeEt(isbn);
                JOptionPane.showMessageDialog(null, mesaj, "İade Etme İşlemi", JOptionPane.INFORMATION_MESSAGE);

                // Listeyi yenile
                txtListeAlani.setText(kutuphane.kitaplariListele());
            }
        });
    }

    // Yardımcı metot: Metin kutularını temizler
    private void alanlariTemizle() {
        txtIsbn.setText("");
        txtAd.setText("");
        txtYazar.setText("");
        txtYayinevi.setText("");
    }
}