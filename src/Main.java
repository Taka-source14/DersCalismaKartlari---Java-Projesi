import javax.swing.SwingUtilities;

// Uygulamanın başlangıç noktası. Tüm arayüz .form dosyalarında tanımlıdır;
// pencereyi AnaPencere sınıfı yönetir.
public class Main {

    public static void main(String[] args) {
        // Swing arayüzü kendi iş parçacığında (EDT) başlatılır
        SwingUtilities.invokeLater(() -> new AnaPencere().goster());
    }
}
