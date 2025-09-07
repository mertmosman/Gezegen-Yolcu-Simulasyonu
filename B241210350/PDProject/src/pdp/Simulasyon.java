package pdp;
/** 
* 
* @author Muhammed Osman MERT muhammed.mert1@ogr.sakarya.edu.tr 
* @since 27.04.2025
* <p> 
	Simülasyon ve döngülerin belirli sirayla işleme konulduğu sınıf
* </p> 
*/ 
import java.util.List;
import java.io.IOException;


public class Simulasyon {

	public static void baslat(List<Gezegen> gezegenler, List<UzayAraci> araclar) {
	    // Başlangıçta tüm araçların varış tarihlerini hesapla
	    for (UzayAraci arac : araclar) {
	        arac.varisTarihiniHesapla(gezegenler);
	    }

	    boolean tumAraclarVardiMi = false;
	    int iterasyonSayisi = 0;

	    while (!tumAraclarVardiMi) {
	        // 1- Gezegenlerin saatlerini ilerlet
	        for (Gezegen gezegen : gezegenler) {
	            gezegen.saatIlerle();
	        }

	        // 2- Araçlar için işlemler
	        for (UzayAraci arac : araclar) {
	            Gezegen cikisGezegen = null;
	            Gezegen hedefGezegen = null;

	            for (Gezegen gezegen : gezegenler) {
	                if (gezegen.getAd().equals(arac.getCikisGezegeni())) {
	                    cikisGezegen = gezegen;
	                }
	                if (gezegen.getAd().equals(arac.getVarisGezegeni())) {
	                    hedefGezegen = gezegen;
	                }
	            }

	            // Kalkış zamanı geldiyse, yolculuk başlatılacak
	            if (!arac.isYolda() && !arac.isImha()) {
	                Zaman simZaman = cikisGezegen != null ? cikisGezegen.getZaman() : null;
	                if (simZaman != null &&
	                    simZaman.getGun() == arac.getCikisTarihi().getGun() &&
	                    simZaman.getAy() == arac.getCikisTarihi().getAy() &&
	                    simZaman.getYil() == arac.getCikisTarihi().getYil()) {

	                    // KALKIŞ ANINDA: Çıkış gezegenden yolcuları çıkar
	                    if (cikisGezegen != null) {
	                        for (Kisi kisi : arac.getYolcular()) {
	                            cikisGezegen.kisiCikar(kisi);
	                        }
	                    }

	                    arac.baslatYolculuk();
	                }
	            }	            

	            // 3- Araç ve yolcuların saatlerini ilerlet
	            arac.saatIlerle();
	            for (Kisi kisi : arac.getYolcular()) {
	                kisi.saatIlerle();
	            }

	            // 4- Eğer yolcular hayatta değilse araç imha edilir
	            if (!arac.isImha() && !arac.yolcularHayattaMi()) {
	                arac.imhaEt();
	            }

	            // 5- VARIŞ anı kontrolü: Araç yolda ve hedefeKalanSaat == 0 ise
	            if (arac.isYolda() && arac.getHedefeKalanSaat() == 0) {
	                if (hedefGezegen != null) {
	                    for (Kisi kisi : arac.getYolcular()) {
	                        if (kisi.isHayatta() && !hedefGezegen.getYasayanKisiler().contains(kisi)) {
	                            hedefGezegen.kisiEkle(kisi);
	                        }
	                    }
	                }
	                // sadece hedefe ekliyoruz.
	                arac.bitirYolculuk(); // Artık araç yolda değil
	            }
	        }

	        // 6- Ekrana yazdır
	        yazdirGezegenlerVeAraclar(gezegenler, araclar);

	        // 7- Tüm araçlar hedefe vardı mı?
	        tumAraclarVardiMi = true;
	        for (UzayAraci arac : araclar) {
	            if (arac.getHedefeKalanSaat() != 0 && !arac.isImha()) {
	                tumAraclarVardiMi = false;
	                break;
	            }
	        }

	        iterasyonSayisi++;
	        
	     // Ekranı temizle ve gecikme ekle
	        try {
	            String os = System.getProperty("os.name").toLowerCase();
	            if (os.contains("win")) {
	                // Windows sisteminde ekranı temizleme
	                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
	            } else {
	                // Unix tabanlı sistemlerde (Linux, macOS) ekranı temizleme
	                System.out.print("\033[H\033[2J");
	                System.out.flush();
	            }
	            // Gecikme ekleyebilirsiniz
	            Thread.sleep(100);  // 1 saniye bekleme
	        } catch (IOException | InterruptedException e) {
	            e.printStackTrace();
	        }
	    }

	    System.out.println("Geçen zaman (iterasyon): " + iterasyonSayisi);
	    System.out.println("Simülasyon sona erdi.");
	}

    public static void yazdirGezegenlerVeAraclar(List<Gezegen> gezegenler, List<UzayAraci> araclar) {
        System.out.println("Gezegenler");
        System.out.print("          ");
        for (Gezegen g : gezegenler) {
            System.out.printf("--- %s ---", g.getAd());
            System.out.print("          ");
        }
        System.out.println();

        System.out.print("Tarih     ");
        for (Gezegen g : gezegenler) {
            System.out.printf("%-12s       ", g.getZaman().toString());
        }
        System.out.println();

        System.out.print("Nüfus         ");
        for (Gezegen g : gezegenler) {
            int nufus = g.nufusuHesapla(araclar);
            System.out.printf("%-12d       ", nufus);
        }
        System.out.println("\n");

        System.out.printf("%-10s%-12s%-8s%-8s%-20s%-20s\n",
                "Araç Adı", "Durum", "Çıkış", "Varış", "Hedefe Kalan Saat", "Hedefe Varacağı Tarih");

        for (UzayAraci a : araclar) {
            String durum;
            String hedefeKalanSaatStr;
            String varisTarihStr;

            if (a.isImha()) {
                durum = "IMHA";
                hedefeKalanSaatStr = "--";
                varisTarihStr = "--";
            } else if (a.getHedefeKalanSaat() == 0 && !a.isYolda()) {
                durum = "Vardı";
                hedefeKalanSaatStr = "0";
                varisTarihStr = a.varisTarihiniYazdir();
            } else if (a.isYolda()) {
                durum = "Yolda";
                hedefeKalanSaatStr = String.valueOf(a.getHedefeKalanSaat());
                varisTarihStr = a.varisTarihiniYazdir();
            } else {
                durum = "Bekliyor";
                hedefeKalanSaatStr = String.valueOf(a.getHedefeKalanSaat());
                varisTarihStr = a.varisTarihiniYazdir();
            }

            System.out.printf("%-10s%-12s%-8s%-8s%-20s%-20s\n",
                    a.getAd(),
                    durum,
                    a.getCikisGezegeni(),
                    a.getVarisGezegeni(),
                    hedefeKalanSaatStr,
                    varisTarihStr
            );
        }
        System.out.println();
        System.out.println();
    }

    public static void kisileriAraclaraEkle(List<Kisi> kisiler, List<UzayAraci> araclar) {
        for (Kisi kisi : kisiler) {
            for (UzayAraci arac : araclar) {
                if (kisi.getUzayAraciAdi().equals(arac.getAd())) {
                    arac.kisiEkle(kisi);
                    break;
                }
            }
        }
    }
}
