package pdp;
/** 
* 
* @author Muhammed Osman MERT muhammed.mert1@ogr.sakarya.edu.tr 
* @since 27.04.2025
* <p> 
	Uzay aracı özelliklerinin variş tarihi vb. hesaplandığı sınıf
* </p> 
*/ 
import java.util.*;

public class UzayAraci {
    private String ad, cikisGezegeni, varisGezegeni;
    private Zaman cikisTarihi;
    private int mesafeSaat;
    private int hedefeKalanSaat;
    private boolean yolda = false, imha = false;
    private boolean varisTarihiHesaplandi = false;
    private Zaman varisTarihi;
    private List<Kisi> yolcular;

    public UzayAraci(String ad, String cikis, String varis, int gun, int ay, int yil, int mesafe) {
        this.ad = ad;
        this.cikisGezegeni = cikis;
        this.varisGezegeni = varis;
        this.cikisTarihi = new Zaman(gun, ay, yil, 24);
        this.mesafeSaat = mesafe;
        this.hedefeKalanSaat = mesafe;
        this.yolcular = new ArrayList<>();
    }
    public void kisiEkle(Kisi k) {
        yolcular.add(k);
    }
    
    
    
    public void saatIlerle() {
        if (yolda && !imha && hedefeKalanSaat > 0) {
            hedefeKalanSaat--;
            if (hedefeKalanSaat <= 0) {
                hedefeKalanSaat = 0;
                yolda = false;
            }
        }
    }

    public void baslatYolculuk() {
        this.yolda = true;
    }
    public void bitirYolculuk()
    {
    	this.yolda =false;
    }

    public boolean yolcularHayattaMi() {
        return yolcular.stream().anyMatch(Kisi::isHayatta);
    }

    public void imhaEt() {
        this.imha = true;
        this.yolda = false;
        this.hedefeKalanSaat = -1;
    }

    public void varisTarihiniHesapla(List<Gezegen> gezegenler) {
    	if (this.isImha() || this.varisTarihiHesaplandi) return;

        Gezegen cikisGezegen = gezegenler.stream()
            .filter(g -> g.getAd().equals(this.getCikisGezegeni()))
            .findFirst()
            .orElse(null);

        Gezegen varisGezegen = gezegenler.stream()
            .filter(g -> g.getAd().equals(this.getVarisGezegeni()))
            .findFirst()
            .orElse(null);

        if (cikisGezegen != null && varisGezegen != null) {
            // 1. Çıkış gezegeninden çıkış zamanına kadar geçen saat miktarını bul
            Zaman simdikiZaman = new Zaman(cikisGezegen.getZaman()); // Gezegenin şu anki zamanı
            int gecenSaat = 0;

            while (simdikiZaman.getGun() != this.getCikisTarihi().getGun() ||
                   simdikiZaman.getAy() != this.getCikisTarihi().getAy() ||
                   simdikiZaman.getYil() != this.getCikisTarihi().getYil()) {
                simdikiZaman.saatIlerle(1, cikisGezegen.getZaman().getGunSaat());
                gecenSaat++;
            }

            // 2. Varış gezegeninin saatini, bu geçen saat kadar ilerlet
            Zaman varisZamani = new Zaman(varisGezegen.getZaman());
            varisZamani.saatIlerle(gecenSaat, varisGezegen.getZaman().getGunSaat());

            // 3. Yolculuk süresini ekle
            varisZamani.saatIlerle(this.getHedefeKalanSaat(), varisGezegen.getZaman().getGunSaat());

            // 4. Varış tarihi ayarla
            this.setVarisTarihi(varisZamani);
        }
    }

    public String varisTarihiniYazdir() {
        return (varisTarihi != null) ? varisTarihi.toString() : "--";
    }

    public String getAd() { return ad; }
    public String getCikisGezegeni() { return cikisGezegeni; }
    public Zaman getVarisTarihi() { return varisTarihi; }
    public void setVarisTarihi(Zaman zaman) {
        this.varisTarihi = zaman;
        this.varisTarihiHesaplandi = true;
    }
    public String getVarisGezegeni() { return varisGezegeni; }
    public Zaman getCikisTarihi() { return cikisTarihi; }
    public int getHedefeKalanSaat() { return hedefeKalanSaat; }
    public boolean isYolda() { return yolda; }
    public boolean isImha() { return imha; }
    public List<Kisi> getYolcular() { return yolcular; }
}
