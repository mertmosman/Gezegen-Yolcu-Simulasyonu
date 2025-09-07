package pdp;
/** 
* 
* @author Muhammed Osman MERT muhammed.mert1@ogr.sakarya.edu.tr 
* @since 27.04.2025
* <p> 
*  Programın başlatıldığı Main sınıfı
* </p> 
*/ 
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Dosyalardan oku
        List<Kisi> kisiler = DosyaOkuma.kisileriOku("Kisiler.txt");
        List<UzayAraci> araclar = DosyaOkuma.araclariOku("Araclar.txt");
        List<Gezegen> gezegenler = DosyaOkuma.gezegenleriOku("Gezegenler.txt");

        // Kişileri araçlara ekle
        Simulasyon.kisileriAraclaraEkle(kisiler, araclar);

        // Simülasyonu başlat
        Simulasyon.baslat(gezegenler, araclar);
    }
}

