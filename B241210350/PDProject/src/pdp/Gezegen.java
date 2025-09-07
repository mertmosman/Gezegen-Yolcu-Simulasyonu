package pdp;
/** 
* 
* @author Muhammed Osman MERT muhammed.mert1@ogr.sakarya.edu.tr 
* @since 27.04.2025
* <p> 
*  Gezegen özelliklerinin bulunduğu sınıf
* </p> 
*/ 
import java.util.ArrayList;
import java.util.List;

public class Gezegen {
    private final String ad;
    private final int gunSaat;
    private final Zaman zaman;
    private final List<Kisi> yasayanKisiler;

    public Gezegen(String ad, int gunSaat, int gun, int ay, int yil) {
        this.ad = ad;
        this.gunSaat = gunSaat;
        this.zaman = new Zaman(gun, ay, yil, gunSaat);
        this.yasayanKisiler = new ArrayList<>();
    }
    
    

    public void saatIlerle() {
        zaman.saatIlerle();
    }

    public void kisiEkle(Kisi kisi) {
        if (kisi != null && kisi.isHayatta()) {
            yasayanKisiler.add(kisi);
        }
    }

    public void kisiCikar(Kisi kisi) {
        yasayanKisiler.remove(kisi);
    }

    public int nufusuHesapla(List<UzayAraci> araclar) {
        int nufus = (int) yasayanKisiler.stream()
                      .filter(Kisi::isHayatta)
                      .count();

        nufus += araclar.stream()
                  .filter(arac -> !arac.isImha())
                  .filter(this::aracBuGezegende)
                  .mapToInt(arac -> (int) arac.getYolcular()
                                      .stream()
                                      .filter(Kisi::isHayatta)
                                      .count())
                  					  .sum();

        return nufus;
    }

    private boolean aracBuGezegende(UzayAraci arac) {
        if (arac.isYolda()) return false;
        
        return (arac.getHedefeKalanSaat() > 0 && arac.getCikisGezegeni().equals(ad)) ||
               (arac.getHedefeKalanSaat() == 0 && arac.getVarisGezegeni().equals(ad));
    }

    // Getter metodları
    public String getAd() { return ad; }
    public Zaman getZaman() { return zaman; }
    public List<Kisi> getYasayanKisiler() { return yasayanKisiler; }
    public int getGunSaat() { return gunSaat; }
}