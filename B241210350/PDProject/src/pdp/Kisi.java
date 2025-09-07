package pdp;
/** 
* 
* @author Muhammed Osman MERT muhammed.mert1@ogr.sakarya.edu.tr 
* @since 27.04.2025
* <p> 
*  Kişi özelliklerinin bulunduğu sınıf
* </p> 
*/ 
public class Kisi {
    private String ad;
    private int yasamSuresiSaat;
    private boolean hayatta = true;
    private String uzayAraciAdi;

    public Kisi(String ad, int yasamSuresiSaat, String uzayAraciAdi) {
        this.ad = ad;
        this.yasamSuresiSaat = yasamSuresiSaat;
        this.uzayAraciAdi = uzayAraciAdi;
        this.hayatta = true;
    }

    public void saatIlerle() {
        if (hayatta) {
            yasamSuresiSaat--;
            if (yasamSuresiSaat <= 0) {
                hayatta = false;
            }
        }
    }

    public boolean isHayatta() {
        return hayatta;
    }
    

    public String getAd() {
        return ad;
    }

    public int getYasamSuresiSaat() {
        return yasamSuresiSaat;
    }

    public String getUzayAraciAdi() {
        return uzayAraciAdi;
    }
    
    
    //Ne olur ne olmaz.
    @Override
    public String toString() {
        return ad + " (Ömür: " + yasamSuresiSaat + " saat, Hayatta: " + hayatta + ")";
    }
}
