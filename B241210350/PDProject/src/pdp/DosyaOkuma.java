package pdp;
/** 
* 
* @author Muhammed Osman MERT muhammed.mert1@ogr.sakarya.edu.tr 
* @since 27.04.2025
* <p> 
*  Dosya okuma sınıfı 
* </p> 
*/ 
import java.io.*;
import java.util.*;
import java.nio.file.*;


public class DosyaOkuma {

    // Kisi okuma metodu
    public static List<Kisi> kisileriOku(String dosyaAdi) {
        List<Kisi> kisiler = new ArrayList<>();

        try {
            List<String> satirlar = Files.readAllLines(Paths.get(dosyaAdi));
            for (String satir : satirlar) {
                satir = satir.trim();
                if (satir.isEmpty()) continue;

                String[] parcala = satir.split("#");
                if (parcala.length != 4) {
                    System.out.println("Hatalı satır formatı (Kisi): " + satir);
                    continue;
                }

                try {
                    String isim = parcala[0].trim();
                    int yas = Integer.parseInt(parcala[1].trim());
                    int kalanOmur = Integer.parseInt(parcala[2].trim());
                    String uzayAraciAdi = parcala[3].trim();

                    kisiler.add(new Kisi(isim, kalanOmur, uzayAraciAdi));
                } catch (NumberFormatException e) {
                    System.out.println("Sayısal veri hatası (Kisi): " + satir);
                }
            }
        } catch (IOException e) {
            System.out.println("Kisiler dosyası okunamadı: " + e.getMessage());
        }

        return kisiler;
    }

    // Uzay Aracı okuma metodu
    public static List<UzayAraci> araclariOku(String dosyaAdi) {
        List<UzayAraci> araclar = new ArrayList<>();

        try {
            List<String> satirlar = Files.readAllLines(Paths.get(dosyaAdi));
            for (String satir : satirlar) {
                satir = satir.trim();
                String[] parcala = satir.split("#");
                if (parcala.length != 5) {
                    System.out.println("Hatalı satır formatı (Uzay Aracı): " + satir);
                    continue;
                }

                try {
                    String ad = parcala[0].trim();
                    String cikis = parcala[1].trim();
                    String varis = parcala[2].trim();
                    String tarih = parcala[3].trim();
                    int mesafe = Integer.parseInt(parcala[4].trim());

                    String[] tarihParcala = tarih.split("\\.");
                    int gun = Integer.parseInt(tarihParcala[0]);
                    int ay = Integer.parseInt(tarihParcala[1]);
                    int yil = Integer.parseInt(tarihParcala[2]);

                    araclar.add(new UzayAraci(ad, cikis, varis, gun, ay, yil, mesafe));
                } catch (NumberFormatException e) {
                    System.out.println("Sayısal veri hatası (Uzay Aracı): " + satir);
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Tarih formatı hatası (Uzay Aracı): " + satir);
                }
            }
        } catch (IOException e) {
            System.out.println("Araclar dosyası okunamadı: " + e.getMessage());
        }

        return araclar;
    }

    // Gezegen okuma metodu
    public static List<Gezegen> gezegenleriOku(String dosyaAdi) {
        List<Gezegen> gezegenler = new ArrayList<>();

        try {
            List<String> satirlar = Files.readAllLines(Paths.get(dosyaAdi));
            for (String satir : satirlar) {
                satir = satir.trim();
                String[] parcala = satir.split("#");
                if (parcala.length != 3) {
                    System.out.println("Hatalı satır formatı (Gezegen): " + satir);
                    continue;
                }

                try {
                    String ad = parcala[0].trim();
                    int saatSayisi = Integer.parseInt(parcala[1].trim());
                    String tarih = parcala[2].trim();

                    String[] tarihParcala = tarih.split("\\.");
                    int gun = Integer.parseInt(tarihParcala[0]);
                    int ay = Integer.parseInt(tarihParcala[1]);
                    int yil = Integer.parseInt(tarihParcala[2]);

                    gezegenler.add(new Gezegen(ad, saatSayisi, gun, ay, yil));
                } catch (NumberFormatException e) {
                    System.out.println("Sayısal veri hatası (Gezegen): " + satir);
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Tarih formatı hatası (Gezegen): " + satir);
                }
            }
        } catch (IOException e) {
            System.out.println("Gezegenler dosyası okunamadı: " + e.getMessage());
        }

        return gezegenler;
    }
}

