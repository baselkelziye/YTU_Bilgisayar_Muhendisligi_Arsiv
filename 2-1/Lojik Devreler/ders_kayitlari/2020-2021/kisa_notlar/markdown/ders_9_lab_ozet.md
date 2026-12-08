# Ders 9 Lab Çalışma Özeti: Seçici (MUX) ile Lojik Fonksiyon Gerçekleme ve Simülasyon Programında Doğrulama

## Genel Konular

- Laboratuvar çalışmasının amacı
  - Önceki laboratuvar sorularına benzer biçimde verilen dört değişkenli bir lojik fonksiyon $F$, bu kez bir seçici (multiplexer, MUX) kullanılarak gerçeklenir.
  - Çözüm önce kâğıt üzerinde yapılır: doğruluk tablosu kurulur ve gerekli analiz yazılır. Sonra aynı devre bir lojik devre simülasyon programında (Digital, Logisim ya da başka bir program) kurulur.
  - Programın devreden ürettiği doğruluk tablosu, kâğıttaki doğruluk tablosuyla karşılaştırılarak devrenin doğruluğu gösterilir.
  - <!-- BELİRSİZ: Lab sorusunun metni (fonksiyonun nasıl belirlendiği, hangi MUX'un istendiği) PDF olarak dağıtıldı; ekran paylaşılmadığı için karelerde ve altyazıda tam metin yok. -->
- Seçme ve veri girişlerinin belirlenmesi
  - Fonksiyonun değişkenlerinden üçü MUX'un seçme (select) girişi olarak kullanılır, kalan değişken veri girişlerine verilecek değerlerin belirlenmesinde kullanılır.
  - Hangi değişkenlerin seçici olacağına doğruluk tablosu analiz edilerek karar verilir: seçme değişkenlerinin her bileşiminde $F$ çıkışının kalan değişkene göre değişip değişmediğine bakılır.
  - Seçme ucu sayısı serbest değildir; kullanılan MUX'un boyutuyla sabittir. Sekiz veri girişli bir MUX için üç seçme ucu gerekir.
- MUX bileşeni olmayan programlar
  - Programda hazır MUX bileşeni yoksa MUX kapılarla elle kurulabilir; ancak Digital ve Logisim gibi yaygın programların hepsinde hazır MUX bileşeni bulunur.
- Çok bitli seçme girişi (Digital ve Logisim)
  - Programlardaki MUX bileşeninde seçme girişi tek bir çok bitli uçtur. "Number of selector bits" 3 yapıldığında sekiz veri girişi ve tek bir 3 bitlik seçme ucu oluşur.
  - Üç ayrı 1 bitlik giriş bu uca doğrudan bağlanamaz; üç giriş bir ayırıcı/birleştirici (Splitter/Merger) bileşeniyle tek bir 3 bitlik yolda (bus) birleştirilip seçme ucuna verilir.
  - Bu yapılmazsa programın devre analizi "cannot handle multi bit inputs" benzeri bir uyarı verir ve devrenin doğruluk tablosu çıkmaz.
- Sabit 0 ve 1 değerleri (Logisim)
  - Veri girişlerine verilen sabit 0 ve 1 değerleri giriş pini (Pin) olarak eklenirse analiz bunları ek giriş sayar ve doğruluk tablosunda fazladan sütunlar çıkar. Bunun yerine Wiring grubundaki **Constant** bileşeni kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Soru dikkatle okunmalıdır
  - Soru önceki laboratuvar sorularıyla aynı yapıdadır; yanlış anlama kaynaklı hatalar en sık görülen hatalardır.
- Kâğıttaki ve programdaki doğruluk tablosu birlikte gösterilmelidir
  - Kontrolde iki tablo yan yana karşılaştırılır. Programın kendi doğruluk tablosu çıkmıyorsa devrenin doğruluğu bu yolla gösterilemez.
- Seçme ucu sayısı MUX'un boyutuna bağlıdır
  - Seçici sayısını öğrenci seçmez; MUX'un giriş sayısı ile seçme ucu sayısı arasındaki ilişki sabittir.
- Program seçimi öğrencinin sorumluluğundadır
  - Hangi program kullanılırsa kullanılsın MUX, Splitter ve analiz araçlarının nasıl kullanıldığını öğrenmek öğrenciye kalır; bu programların temel kullanımı kısa sürede öğrenilebilir.

## Kısa Tekrar Notları

- Akış: doğruluk tablosu, seçme değişkenlerinin seçimi, veri girişlerinin belirlenmesi, programda kurulum, programın doğruluk tablosuyla karşılaştırma.
- $2^n$ veri girişli MUX'ta $n$ seçme ucu vardır: $8\times1$ MUX için $n = 3$.
- Seçme değişkenlerinin her bileşiminde $F$'nin kalan değişkene göre nasıl değiştiğine bakılır.
- Digital/Logisim: seçme ucu çok bitlidir; üç ayrı girişi Splitter ile tek 3 bitlik yolda birleştir.
- Logisim: sabit 0/1 için Pin değil Constant kullan; yoksa doğruluk tablosunda fazladan giriş çıkar.
- Analiz çalışmazsa girişler tek tek değiştirilip çıkış elle izlenerek tablo kontrol edilebilir.

## Detaylı Açıklamalar

- **Çalışmanın yapısı.** Oturum bir uygulama oturumudur: soru dağıtıldıktan sonra öğrenciler kendi başlarına çözer, bitirenler sırayla kontrol edilir. Akademik içerik, sorunun gerektirdiği MUX ile fonksiyon gerçekleme ve öğrencilerin sorularına verilen cevaplardan oluşur. Çözümün kâğıt kısmı fonksiyonun doğruluk tablosunu ve MUX girişlerinin nasıl belirlendiğini içerir; program kısmı aynı devrenin kurulup programın otomatik ürettiği doğruluk tablosuyla doğrulanmasıdır.
- **Seçme değişkenlerinin seçimi.** Dört değişkenli fonksiyon sekiz veri girişli bir MUX'la kurulurken değişkenlerden üçü seçme uçlarına gider. Bir öğrencinin "hangi değişkenleri seçeceğim bana mı kalmış?" sorusuna verilen cevap, tablonun analiz edilmesi gerektiğiydi: hangi değişkenler seçici yapılırsa, seçme bileşimlerinin her birinde çıkışın dördüncü değişkene göre değişip değişmediğine bakılarak veri girişleri belirlenir. Cevabın ayrıntısı sorunun çözümünü vereceği için derste açılmadı.
- **Seçme ucu sayısı.** Başka bir soruya verilen cevap, seçme ucu sayısının seçilemeyeceğiydi: MUX'un kaça bir olduğu bellidir ve buna göre seçme ucu sayısı sabittir.
- **Programdaki çok bitli seçme ucu sorunu.** Digital'de MUX'un ayarlarında veri bit genişliği 1, seçme bit sayısı 3 yapıldığında sekiz veri girişi ve altta tek bir seçme ucu oluşur. Bu uç 3 bitliktir; üç ayrı 1 bitlik giriş buraya bağlanamaz. Çözüm, üç girişi bir Splitter/Merger bileşeniyle birleştirip tek 3 bitlik yolu seçme ucuna vermektir. Bileşenin giriş tarafı üç tane 1 bitlik parçaya ("1,1,1" gibi), çıkış tarafı 3 bite ayarlanır. Ayarlar her programda farklıdır. Logisim'de de benzer biçimde analiz çok bitli girişleri işleyemediğini bildirir.
- **Sabitlerin doğru bileşenle verilmesi.** Logisim kullanan bir öğrencinin bulduğu çözüm: veri girişlerine giden 0 ve 1 değerleri giriş pini olarak eklenmişse devre analizi bunları da giriş sayıyor ve doğruluk tablosunda fazladan değerler çıkıyordu. Wiring grubundaki Constant bileşeniyle verildiğinde tablo düzeldi.
- **Analiz çalışmadığında elle kontrol.** Programın tablo çıkaramadığı durumda girişlere tıklayarak değerleri tek tek değiştirip çıkışı izlemek de doğruluk tablosunu kontrol etmenin bir yoludur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
