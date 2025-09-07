package pdp;
/** 
* 
* @author Muhammed Osman MERT muhammed.mert1@ogr.sakarya.edu.tr 
* @since 27.04.2025
* <p> 
	Zaman için gerekli temel değişkenlerin ve kurucuların sınıfı
* </p> 
*/ 
public class Zaman {
    private int saat;
    private int gun;
    private int ay;
    private int yil;
    private int gunSaat; // bir gün kaç saatten oluşuyor

    public Zaman(int gun, int ay, int yil, int gunSaat) {
        this.gun = gun;
        this.ay = ay;
        this.yil = yil;
        this.saat = 0;
        this.gunSaat = gunSaat;
    }

    public Zaman(Zaman z) {
        this.gun = z.gun;
        this.ay = z.ay;
        this.yil = z.yil;
        this.saat = z.saat;
        this.gunSaat = z.gunSaat;
    }

    public void saatIlerle() {
        saat++;
        if (saat >= gunSaat) {
            saat = 0;
            gun++;
            if (gun > getGunSayisi(ay, yil)) {
                gun = 1;
                ay++;
                if (ay > 12) {
                    ay = 1;
                    yil++;
                }
            }
        }
    }

    public void saatIlerle(int kacSaat, int gunSaat) {
        for (int i = 0; i < kacSaat; i++) {
            saat++;
            if (saat >= gunSaat) {
                saat = 0;
                gun++;
                if (gun > getGunSayisi(ay, yil)) {
                    gun = 1;
                    ay++;
                    if (ay > 12) {
                        ay = 1;
                        yil++;
                    }
                }
            }
        }
    }

    public int getGunSayisi(int ay, int yil) {
        if (ay == 2) {
            if (yil % 4 == 0 && (yil % 100 != 0 || yil % 400 == 0)) return 29;
            else return 28;
        }
        if (ay == 4 || ay == 6 || ay == 9 || ay == 11) return 30;
        return 31;
    }

    @Override
    public String toString() {
        return gun + "." + ay + "." + yil;
    }

    public int getSaat() { return saat; }
    public int getGun() { return gun; }
    public int getAy() { return ay; }
    public int getYil() { return yil; }
    public int getGunSaat() { return gunSaat; }
}
