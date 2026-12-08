# Ders 2 Lab Genişletilmiş Notu: Akış Diyagramında Bitiş Sembolü ve Döngü Bağlantıları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uygulama saatinin kapsamı
- 2. Akış diyagramında bitiş sembolü
- 3. Döngü ve koşul bağlantılarının doğruluğu
- Örnek Sorular
- Dersin Toparlaması

## 1. Uygulama saatinin kapsamı

Bu kayıt, haftalık dersin ardından yapılan kısa bir uygulama saatidir. Bu oturumda yeni bir konu anlatılmamış, ek bir uygulama da yapılmamıştır. Hoca, önceki derste işlenen konularla ilgili soruları cevaplamak için oturumu açmıştır. Ekranda dersin giriş slayt dosyası (Veri Yapıları ve Algoritmalar, BLM2512) açık kalmış, ama slaytlar üzerinden anlatım yapılmamıştır (ekrandan, 00:05:00). Oturumun akademik kısmı, önceki derste anlatılan akış diyagramlarıyla ilgili tek bir soru ve cevabından oluşur.

## 2. Akış diyagramında bitiş sembolü

Bir öğrenci, akış diyagramını yanlış çizmemek için şunu sormuştur: derste gösterilen diyagramlarda sonda küçük bir üçgen biçiminde bitiş işareti vardır, ama kaynak kitaplarda bu işaret çoğu zaman kullanılmamıştır. Öğrenci, bu işareti koyduğunda doğru, koymadığında yanlış bir diyagram çizmiş olup olmayacağını, yani işaretin zorunlu mu yoksa isteğe bağlı mı olduğunu öğrenmek istemiştir.

Hoca, bu bitiş ("end") işaretinin günümüzde artık çok fazla kullanılmadığını söylemiştir. Sembolleri göstermek için elindeki bir algoritma çizim şablonunu kameraya yaklaştırarak üzerindeki şekilleri göstermiştir. <!-- BELİRSİZ: Şablon yalnız kamerada gösterildi; o anın (yaklaşık 00:06:10-00:06:45) karesi yok, şablon üzerindeki sembollerin listesi aktarılamadı. -->

Hocanın cevabının özü şudur: bu işaret kullanılabilir ama kullanmak zorunlu değildir. Özellikle bir bitiş noktası göstermek gerekiyorsa konur; gerekmiyorsa konmaması bir sorun yaratmaz.

> **Ek bilgi (derste anlatılmadı):** Yaygın akış diyagramı gösteriminde başlangıç ve bitiş noktaları çoğunlukla oval (yuvarlatılmış dikdörtgen) "Başla/Bitir" kutularıyla gösterilir; işlem dikdörtgenle, karar ise eşkenar dörtgenle çizilir. Bitiş sembolünün biçimi kaynaktan kaynağa değişebilir.

## 3. Döngü ve koşul bağlantılarının doğruluğu

Hoca, bitiş sembolünden daha önemli olanın döngünün gerçekten bittiğinden emin olmak olduğunu vurgulamıştır. Döngünün çıkışı, döngüden sonra çalışması gereken doğru adıma bağlanmalıdır.

> **Hocanın vurgusu:** Bitiş işaretini koysanız da koymasanız da döngünün mutlaka bittiğinden ve çıkışının doğru yere bağlandığından emin olun.

Hoca, öğrenci çizimlerinde karşılaşılan tipik hataları şöyle sıralamıştır:

- Bir `while` döngüsünün çıkış okunun bambaşka, alakasız yerlere gitmesi.
- Bir `if` kararının bir kolunun bağlanıp öbür kolunun hiçbir yere gitmemesi.
- Bir dalın tutarsız biçimde başka bir noktaya geri bağlanması.

Bu tür hatalar diyagramın anlattığı algoritmayı değiştirir ya da anlamsız kılar. Bu yüzden hoca, diyagram bittikten sonra baştan sona gözden geçirilmesini, akıştaki bütün yolların doğru aktığından emin olunmasını önermiştir.

> **Ek bilgi (derste anlatılmadı):** Pratik bir kontrol yolu, başlangıçtan çıkıp her karar kutusunda iki kolu da ayrı ayrı izlemektir. Her yol ya bir döngü üzerinden geri dönmeli ya da bitişe ulaşmalıdır; hiçbir ok boşta kalmamalıdır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:05:04): Akış diyagramının sonuna konan küçük üçgen biçimli bitiş (end) işareti zorunlu mudur? Konmazsa diyagram yanlış mı sayılır?

> **Cevap (derste verildi):** Zorunlu değildir. Bu işaret günümüzde çok kullanılmaz; özellikle bir bitiş göstermek gerekiyorsa kullanılır, gerekmiyorsa konmaması sorun olmaz. Önemli olan, döngünün gerçekten bittiğinden ve çıkışının doğru yere bağlandığından emin olmaktır.

## Dersin Toparlaması

Bu kısa uygulama saatinde akış diyagramı çiziminde bitiş sembolünün isteğe bağlı olduğu öğrenilmiştir. Asıl dikkat edilmesi gereken nokta sembol seçimi değil, akışın doğruluğudur: döngülerin çıkışları doğru adıma bağlanmalı, karar kutularının iki kolu da bir yere gitmeli ve diyagram baştan sona her yol izlenerek kontrol edilmelidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
