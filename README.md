# Rastgeleleştirilmiş Algoritmalar Analizi: Las Vegas Yaklaşımı

Bu proje, büyük bir veri seti içerisinde belirli bir matematiksel koşulu sağlayan elemanların tespit edilmesinde kullanılan **Las Vegas Randomized Algorithm** yaklaşımının teorik ve deneysel analizini içermektedir.

## 📝 Proje Tanımı
Proje kapsamında, rastgele üretilmiş $10^5$ (100.000) elemanlı bir dizi içerisinde `x % 7 == 3` koşulunu sağlayan bir elemanın bulunma süreci analiz edilmiştir. 

### Parametreler
- **Öğrenci No:** [Numaranızın Tamamı]
- **Algoritma Tipi:** Las Vegas (Son iki hane 73 - Tek)
- **Veri Boyutu (n):** $10^5$ (Son rakam 3 - $Y < 5$)
- **Seed Değeri:** [Numaranızın Tamamı]
- **Dil:** Java (OOP Yaklaşımı)

## 🚀 Algoritma Mantığı
**Las Vegas Algoritması**, sonucu her zaman %100 doğrulukla bulan ancak çalışma süresi rastgelelik faktörüne bağlı olarak değişen bir yaklaşımdır. Bu projede:
1. Veri seti belirlenen `seed` ile tutarlı bir şekilde üretilir.
2. Hedef eleman bulunana kadar rastgele seçimler yapılır.
3. Her bir çalıştırma için adım sayısı ve geçen süre kaydedilir.

## 📊 Matematiksel Analiz
Hedef elemanı bulana kadar geçen beklenen adım sayısı (**E[X]**), başar olasılığı ($p$) üzerinden şu formülle hesaplanır:

$$E[X] = \frac{1}{p}$$

### Deney Sonuçları (100 İterasyon Ortalama)
- **Başarı Olasılığı (p):** 0.1455
- **Teorik Beklenen Adım Sayısı (E[X]):** 6.86
- **Deneysel Ortalama Adım Sayısı:** 5.99
- **Standart Sapma:** 5.33

Analiz sonuçları, deneysel verilerin teorik matematiksel beklentiyle yüksek oranda örtüştüğünü göstermektedir. Standart sapma değerinin varlığı, rastgeleliğin zaman karmaşıklığı üzerindeki etkisini kanıtlar niteliktedir.

## 🛠️ Proje Yapısı
Proje, Nesne Yönelimli Programlama (OOP) prensiplerine uygun olarak 6 ana sınıfa ayrılmıştır:
- `Configuration`: Sabit parametreler ve koşul tanımları.
- `DataGenerator`: Seed bazlı veri üretimi ve olasılık hesabı.
- `LasVegasSearcher`: Algoritmanın çekirdek mantığı.
- `SearchResult`: Veri modeli.
- `StatisticsManager`: Analiz ve standart sapma hesaplamaları.
- `Main`: Uygulamanın giriş noktası ve deney döngüsü.

## 💻 Kurulum ve Çalıştırma
Projeyi yerel makinenizde çalıştırmak için:

1. Depoyu klonlayın:
   ```bash
   git clone https://github.com/[kullanici-adiniz]/Randomized-Algorithms-Analysis-Las-Vegas.git
   
2. Proje dizinine gidin:
   ```bash
   cd Randomized-Algorithms-Analysis-Las-Vegas

3. Java dosyalarını derleyin ve çalıştırın:
   ```bash
   javac *.java
   java Main
