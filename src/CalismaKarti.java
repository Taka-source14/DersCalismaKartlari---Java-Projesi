import java.util.Locale;

public class CalismaKarti {

    // Her kartin sorusu ve cevabi nesnenin icinde tutulur.
    private final String soru;
    private final String cevap;

    public CalismaKarti(String soru, String cevap) {
        this.soru = soru;
        this.cevap = cevap;
    }

    public String getSoru() {
        return soru;
    }

    public String getCevap() {
        return cevap;
    }

    // Zorlu oyun modunda cevap kontrolü: baştaki/sondaki boşluklar ve
    // büyük-küçük harf farkı dikkate alınmaz (Türkçe kurallarına göre: I-ı, İ-i).
    public boolean cevapDogruMu(String verilenCevap) {
        if (verilenCevap == null) {
            return false;
        }
        return duzenle(verilenCevap).equals(duzenle(cevap));
    }

    private static String duzenle(String metin) {
        return metin.trim().toLowerCase(Locale.forLanguageTag("tr-TR"));
    }
}
