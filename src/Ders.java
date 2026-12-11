import java.util.ArrayList;
import java.util.Locale;

// Bir dersi (örn. Matematik) ve o derse ait çalışma kartlarını tutar.
public class Ders {

    private final String ad;
    private final ArrayList<CalismaKarti> kartlar = new ArrayList<>();

    public Ders(String ad) {
        this.ad = ad;
    }

    public String getAd() {
        return ad;
    }

    public ArrayList<CalismaKarti> getKartlar() {
        return kartlar;
    }

    public int kartSayisi() {
        return kartlar.size();
    }

    public void kartEkle(CalismaKarti kart) {
        kartlar.add(kart);
    }

    public void kartDegistir(int sira, CalismaKarti yeniKart) {
        kartlar.set(sira, yeniKart);
    }

    public void kartSil(int sira) {
        kartlar.remove(sira);
    }

    // Ders adı karşılaştırması: büyük-küçük harf ve baştaki/sondaki boşluk fark etmez.
    public boolean adiAyniMi(String baskaAd) {
        Locale turkce = Locale.forLanguageTag("tr-TR");
        return ad.trim().toLowerCase(turkce).equals(baskaAd.trim().toLowerCase(turkce));
    }

    // JComboBox listesinde dersin adı görünsün diye
    @Override
    public String toString() {
        return ad;
    }
}
