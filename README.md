# 🪐 Gezegen-Yolcu-Simülasyonu

**⌚ Zaman döngüsü odaklı uzay aracı yolculuğu simülasyonu uygulaması**

Bu proje, zaman döngüsü mantığı üzerine kurulmuş bir uzay aracı yolculuğu simülasyonu uygulamasıdır. Java diliyle yazılmış olup, simülasyon amaçlı kullanılabilir.


## 🚀 Açıklama

Programda 'Kisiler.txt' 'Araclar.txt' 'Gezegenler.txt' adındaki txt dosyalarından veriler alınır ve ilgili şartlar altında kişiler gezegenlere ve uzay araçlarına yerleştirilir. Mevcut gezegende aracın kalkış vakti geldiğinde araç yola çıkar ve varış gezegenine indiğinde yolculuk biter. Gezegenlerdeki nüfüslar ve ölümler da bu duruma göre güncellenir. Tüm yolculuklar bittiğinde simülasyon sona erer.


## 🔖 Özellikler
- Zaman döngüsü temelinde simülasyon dinamikleri  
- Gezegenlerin dönüş saatine endeksli tarih akışı

## 🚀 Başlarken

Bu talimatlar, projeyi kendi bilgisayarınızda çalıştırmak için gerekli adımları içerir.

### 📋 Gereksinimler
```
-Eclipse editörü (opsiyonel)
-Komut istemi
```
### 📂 Dosya Hiyerarşisi

```
>B241210350/PDProject
|──bin/
|    |──pdp/
|         └──DosyaOkuma.class
|         └──Gezegen.class
|         └──Kisi.class
|         └──Main.class
|         └──Simulasyon.class
|         └──UzayAraci.class
|         └──Zaman.class
├──dist/
|    └──B241210350.jar
├──src/
|    |──pdp/
|         └──DosyaOkuma.java
|         └──Gezegen.java
|         └──Kisi.java
|         └──Main.java
|         └──Simulasyon.java
|         └──UzayAraci.java
|         └──Zaman.java
```

### ⚙️ Çalıştırma

Dist klasöründe iken komut istemini yönetici olarak çalıştırıp konsola "cd" yazdıktan sonra bir boşluk ile mevcut dosya konumunu yazın ve entera basın. Daha sonra "java -jar B241210350.jar" yazdıktan sonra entera basarsanız simülasyonun konsolda başladığını göreceksiniz. İlgili txt dosyalarının .jar uzantılı dosya ile aynı dizinde olması şarttır.

## 👨‍💻 Yazar
- **Muhammed Osman MERT** – [GitHub Profilim](https://github.com/mertmosman)
