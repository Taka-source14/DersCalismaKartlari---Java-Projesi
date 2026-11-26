
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    // Tüm soru-cevap kartlarını saklayan liste
    static ArrayList<CalismaKarti> kartlar = new ArrayList<>();
    static int aktifKart = -1;

    static JLabel soruAlani;
    static JLabel cevapAlani;
    static JLabel dogruEtiketi;
    static JLabel yanlisEtiketi;

    static JButton cevapGoster;
    static JButton onceki;
    static JButton sonraki;
    static JButton rastgele;
    static JButton dogruButonu;
    static JButton yanlisButonu;

    static Random random = new Random();
    static int dogruSayisi = 0;
    static int yanlisSayisi = 0;
    static ArrayList<Integer> puanlananKartlar = new ArrayList<>();

    public static void main(String[] args) {
        JFrame pencere = new JFrame("Ders Çalışma Kartları");
        pencere.setSize(800, 500);
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pencere.setLocationRelativeTo(null);

        // Başlık
        JLabel baslik = new JLabel("DERS ÇALIŞMA KARTLARI");
        baslik.setHorizontalAlignment(SwingConstants.CENTER);
        baslik.setFont(new Font("Arial", Font.BOLD, 26));

        // Soru ve cevap alanları
        soruAlani = new JLabel("Henüz kart eklenmedi.");
        soruAlani.setHorizontalAlignment(SwingConstants.CENTER);
        soruAlani.setFont(new Font("Arial", Font.BOLD, 20));

        cevapAlani = new JLabel("");
        cevapAlani.setHorizontalAlignment(SwingConstants.CENTER);
        cevapAlani.setFont(new Font("Arial", Font.PLAIN, 18));
        cevapAlani.setVisible(false);

        JPanel kartPanel = new JPanel(new GridLayout(2, 1));
        kartPanel.add(soruAlani);
        kartPanel.add(cevapAlani);

        // Butonlar
        JButton kartEkle = new JButton("Kart Ekle");
        cevapGoster = new JButton("Cevabı Göster");
        onceki = new JButton("Önceki");
        sonraki = new JButton("Sonraki");
        rastgele = new JButton("Rastgele Kart");
        dogruButonu = new JButton("Doğru");
        yanlisButonu = new JButton("Yanlış");

        cevapGoster.setEnabled(false);
        onceki.setEnabled(false);
        sonraki.setEnabled(false);
        rastgele.setEnabled(false);
        dogruButonu.setEnabled(false);
        yanlisButonu.setEnabled(false);

        JPanel butonPanel = new JPanel();
        butonPanel.add(kartEkle);
        butonPanel.add(onceki);
        butonPanel.add(cevapGoster);
        butonPanel.add(sonraki);
        butonPanel.add(rastgele);
        butonPanel.add(dogruButonu);
        butonPanel.add(yanlisButonu);

        // Kart ekleme
        kartEkle.addActionListener(e -> {
            String soru = JOptionPane.showInputDialog(pencere, "Soruyu giriniz:");
            if (soru == null || soru.trim().isEmpty()) {
                return;
            }

            String cevap = JOptionPane.showInputDialog(pencere, "Cevabı giriniz:");
            if (cevap == null || cevap.trim().isEmpty()) {
                return;
            }

            kartlar.add(new CalismaKarti(soru.trim(), cevap.trim()));
            aktifKart = kartlar.size() - 1;
            kartGoster();
            JOptionPane.showMessageDialog(pencere, "Kart başarıyla eklendi!");
        });

        // Önceki kart
        onceki.addActionListener(e -> {
            if (aktifKart > 0) {
                aktifKart--;
                kartGoster();
            }
        });

        // Sonraki kart
        sonraki.addActionListener(e -> {
            if (aktifKart < kartlar.size() - 1) {
                aktifKart++;
                kartGoster();
            }
        });

        // Mevcut kart dışında rastgele kart seçimi
        rastgele.addActionListener(e -> {
            if (kartlar.size() > 1) {
                int yeniIndeks = random.nextInt(kartlar.size() - 1);
                if (yeniIndeks >= aktifKart) {
                    yeniIndeks++;
                }
                aktifKart = yeniIndeks;
                kartGoster();
            }
        });

        // Cevabı göster / gizle
        cevapGoster.addActionListener(e -> {
            if (cevapAlani.isVisible()) {
                cevapAlani.setVisible(false);
                cevapGoster.setText("Cevabı Göster");
            } else {
                cevapAlani.setVisible(true);
                cevapGoster.setText("Cevabı Gizle");
            }

            boolean puanlanabilir = cevapAlani.isVisible()
                    && !puanlananKartlar.contains(aktifKart);
            dogruButonu.setEnabled(puanlanabilir);
            yanlisButonu.setEnabled(puanlanabilir);
        });

        // Doğru-yanlış puanlama
        dogruButonu.addActionListener(e -> puanVer(true));
        yanlisButonu.addActionListener(e -> puanVer(false));

        dogruEtiketi = new JLabel("Doğru: 0");
        yanlisEtiketi = new JLabel("Yanlış: 0");

        JPanel sayacPanel = new JPanel();
        sayacPanel.add(dogruEtiketi);
        sayacPanel.add(yanlisEtiketi);

        JPanel altPanel = new JPanel(new BorderLayout());
        altPanel.add(sayacPanel, BorderLayout.NORTH);
        altPanel.add(butonPanel, BorderLayout.SOUTH);

        pencere.add(baslik, BorderLayout.NORTH);
        pencere.add(kartPanel, BorderLayout.CENTER);
        pencere.add(altPanel, BorderLayout.SOUTH);
        pencere.setVisible(true);
    }

    // Seçili kartın soru ve cevabını gösterir
    static void kartGoster() {
        CalismaKarti kart = kartlar.get(aktifKart);
        soruAlani.setText("Soru: " + kart.getSoru());
        cevapAlani.setText("Cevap: " + kart.getCevap());

        cevapAlani.setVisible(false);
        cevapGoster.setText("Cevabı Göster");
        cevapGoster.setEnabled(true);

        onceki.setEnabled(aktifKart > 0);
        sonraki.setEnabled(aktifKart < kartlar.size() - 1);
        rastgele.setEnabled(kartlar.size() > 1);
        dogruButonu.setEnabled(false);
        yanlisButonu.setEnabled(false);
    }

    // Her kart yalnızca bir kez puanlanabilir
    static void puanVer(boolean dogru) {
        if (aktifKart < 0
                || puanlananKartlar.contains(aktifKart)
                || !cevapAlani.isVisible()) {
            return;
        }

        puanlananKartlar.add(aktifKart);
        if (dogru) {
            dogruSayisi++;
        } else {
            yanlisSayisi++;
        }

        dogruEtiketi.setText("Doğru: " + dogruSayisi);
        yanlisEtiketi.setText("Yanlış: " + yanlisSayisi);
        dogruButonu.setEnabled(false);
        yanlisButonu.setEnabled(false);
    }
}
