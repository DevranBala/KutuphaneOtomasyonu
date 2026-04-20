package uyg;

public class KitapNode {

    String isbn; // Kitabın benzersiz numarası (Bu sefer String kullanalım ki 'int'/'long' sınırına takılmayalım)
    String ad;
    String yazar;
    String yayinevi;
    boolean oduncAlindiMi; // true = Kitap dışarıda, false = Kitap rafta

    KitapNode next; // Listedeki bir sonraki kitabı gösterir

    // Kurucu Metot (Constructor)
    public KitapNode(String isbn, String ad, String yazar, String yayinevi) {
        this.isbn = isbn;
        this.ad = ad;
        this.yazar = yazar;
        this.yayinevi = yayinevi;
        
        // Yeni eklenen her kitap başlangıçta raftadır (ödünç alınmamıştır)
        this.oduncAlindiMi = false; 
        
        this.next = null;
    }
}