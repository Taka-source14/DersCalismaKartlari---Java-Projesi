import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Ana giriş ekranı: kullanıcı türü seçimi (şifre / hesap yok).
public class GirisEkrani implements ActionListener {

    // Form bileşenleri (GirisEkrani.form)
    private JPanel anaPanel;
    private JButton ogrenciGirisButonu;
    private JButton ogretmenGirisButonu;

    private final AnaPencere pencere;

    public GirisEkrani(AnaPencere pencere) {
        this.pencere = pencere;
        ogrenciGirisButonu.addActionListener(this);
        ogretmenGirisButonu.addActionListener(this);
    }

    public JPanel getAnaPanel() {
        return anaPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object kaynak = e.getSource();
        if (kaynak == ogrenciGirisButonu) {
            pencere.ogrenciEkraniniAc();
        } else if (kaynak == ogretmenGirisButonu) {
            pencere.ogretmenEkraniniAc();
        }
    }
}
