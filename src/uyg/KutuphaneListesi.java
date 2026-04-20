package uyg;

public class KutuphaneListesi {

    KitapNode head = null;
    KitapNode tail = null;
    KitapNode temp = null;
    KitapNode temp2 = null;

    // --- KİTAP EKLE ---
    public String kitapEkle(String isbn, String ad, String yazar, String yayinevi) {
        
        // Bu ISBN daha önce eklenmiş mi?
        temp = head;
        while (temp != null) {
            if (temp.isbn.equals(isbn)) {
                return "HATA: " + isbn + " ISBN numaralı kitap zaten kayıtlı.";
            }
            temp = temp.next;
        }

        // Yeni kitap düğümünü oluştur
        KitapNode yeniKitap = new KitapNode(isbn, ad, yazar, yayinevi);

        if (head == null) {
            head = yeniKitap;
            tail = yeniKitap;
            return "Kütüphane listesi oluşturuldu ve ilk kitap (" + ad + ") eklendi.";
        } else {
            // Listeyi başa ekleyelim
            yeniKitap.next = head;
            head = yeniKitap;
            return "'" + ad + "' adlı kitap başarıyla eklendi.";
        }
    }

    // --- KİTAP SİL ---
    public String kitapSil(String isbn) {
        if (head == null) {
            return "Liste boş, silinecek kitap yok.";
        }
        
        // Silinecek kitap en baştaysa
        if (head.isbn.equals(isbn)) {
            if (head.oduncAlindiMi) {
                return "HATA: Ödünç verilmiş bir kitap silinemez!";
            }
            head = head.next;
            if (head == null) tail = null; // Liste boşaldıysa
            return isbn + " ISBN numaralı kitap silindi.";
        }

        // Kitap arada veya sondaysa
        temp = head.next;
        temp2 = head;

        while (temp != null) {
            if (temp.isbn.equals(isbn)) {
                if (temp.oduncAlindiMi) {
                    return "HATA: Ödünç verilmiş bir kitap silinemez!";
                }
                // Kitap bulundu
                temp2.next = temp.next;
                if (temp.next == null) { // Son elemanı sildiysek
                    tail = temp2;
                }
                return isbn + " ISBN numaralı kitap silindi.";
            }
            temp2 = temp;
            temp = temp.next;
        }

        return isbn + " ISBN numaralı kitap bulunamadı.";
    }

    // --- KİTAPLARI LİSTELE ---
    public String kitaplariListele() {
        if (head == null) {
            return "Kütüphanede hiç kitap yok.";
        }

        StringBuilder sb = new StringBuilder();
        temp = head;
        while (temp != null) {
            sb.append("ISBN      : " + temp.isbn + "\n");
            sb.append("Kitap Adı : " + temp.ad + "\n");
            sb.append("Yazar     : " + temp.yazar + "\n");
            sb.append("Yayınevi  : " + temp.yayinevi + "\n");
            
            // Durumunu da ekleyelim
            String durum = temp.oduncAlindiMi ? "Ödünç Verildi" : "Rafta";
            sb.append("Durumu    : " + durum + "\n");
            
            sb.append("------------------------------------\n");
            temp = temp.next;
        }
        return sb.toString();
    }

    // --- ÖDÜNÇ AL --- (Yeni Kütüphane Fonksiyonu)
    public String oduncAl(String isbn) {
        temp = head;
        while (temp != null) {
            if (temp.isbn.equals(isbn)) {
                // Kitap bulundu
                if (temp.oduncAlindiMi) {
                    return "HATA: Bu kitap zaten ödünç verilmiş.";
                } else {
                    temp.oduncAlindiMi = true; // Kitabı ödünç verildi olarak işaretle
                    return "'" + temp.ad + "' adlı kitap ödünç verildi.";
                }
            }
            temp = temp.next;
        }
        return "HATA: " + isbn + " ISBN numaralı kitap bulunamadı.";
    }

    // --- İADE ET --- (Yeni Kütüphane Fonksiyonu)
    public String iadeEt(String isbn) {
        temp = head;
        while (temp != null) {
            if (temp.isbn.equals(isbn)) {
                // Kitap bulundu
                if (temp.oduncAlindiMi) {
                    temp.oduncAlindiMi = false; // Kitabı rafa geri koy
                    return "'" + temp.ad + "' adlı kitap iade alındı.";
                } else {
                    return "HATA: Bu kitap zaten rafta.";
                }
            }
            temp = temp.next;
        }
        return "HATA: " + isbn + " ISBN numaralı kitap bulunamadı.";
    }
}