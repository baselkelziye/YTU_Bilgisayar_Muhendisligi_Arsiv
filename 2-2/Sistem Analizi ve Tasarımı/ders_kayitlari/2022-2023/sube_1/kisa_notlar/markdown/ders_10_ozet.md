# Ders 10 Çalışma Özeti

## Genel Konular

- Uygulama dersi: spor salonu sisteminin analizi ve tasarımı
  - Ders, bir sistemin fizibiliteden tasarım diyagramlarına kadar bütün aşamalarının tek bir örnek üzerinde gösterildiği bir uygulama oturumudur. Örnek, yerel ve elle tutulan kayıtlarını çevrim içi bir platforma taşımak isteyen bir spor salonudur.
  - Problem tanımı (ekrandan, 00:10:00): artan müşteri sayısı ve genişleyen ders içerikleri nedeniyle yeni bir yönetim sistemine ihtiyaç vardır. Üyeler çevrim içi üye olmalı, derslere ait sınıfların takvim ve eğitmen bilgilerini görüntülemeli, istedikleri sınıfa kaydolabilmelidir. Aerobik, step, pilates, dans gibi farklı ders içerikleri vardır. Yönetimin belirlediği tarih, saat ve kapasite bilgileri üyelerce görülebilmeli; eğitmenler kişisel bilgilerini girip güncelleyebilmeli ve eğiticisi oldukları sınıfların katılımcılarını görebilmelidir.
  - Ek gereksinimler (sözlü): üyelik ücretiyle fitness alanı süresiz kullanılır; dans, pilates gibi derslere ek ücret alınır; dersler grup dersi ya da özel ders olarak seçilebilir ve ücret buna göre hesaplanır.
  - Üç aktör: üye, eğitmen, yönetim.
- Sistem analizi ve tasarımı adımları (ekrandan, 00:15:00)
  - Fizibilite (olabilirlik) araştırması: teknik, ekonomik, zaman vb. yönlerden sistemin olabilitesi araştırılır.
  - Gereksinim analizi: müşteriyle yapılan görüşmelerden elde edilen veriler modellenerek tasarımın temeli oluşturulur.
  - Sistem tasarımı: sistem, gereksinimler doğrultusunda yapısal olarak net ifade edilip gerçekleştirmeye hazır hâle getirilir.
  - Analiz ve tasarımın ayrıntılı yürütülmesinin nedeni, gerçekleştirme aşamasında müşterinin "bunu böyle istemiyordum" demesinin yol açacağı zaman ve para kaybını önlemektir.
- Fizibilite çalışması: altı yön
  - Teknik fizibilite: kullanılacak yazılım (nesneye dayalı yaklaşım; arka uçta Java, ön yüzde JavaScript) ve donanım birimleri (server, masaüstü bilgisayar, router) ayrıntılı teknik özellikleriyle (bellek, CPU, GPU, depolama, boyut) bir tabloda listelenir. İleride buluta taşıma gibi seçenekler ayrı maliyet hesabı gerektirir.
  - Ekonomik fizibilite (ekrandan, 00:20:00): yazılım-donanım masrafları ile iş gücü ücretleri hesaplanır; şirketin ne kadar sürede başabaş noktasına ulaşıp kâra geçeceği tahmin edilir. Örnek gider tablosunun toplamı 20300 dolardır.
  - Zaman fizibilitesi: Gantt çizelgesiyle iş kırılımı, süreler, kilometre taşları (elmas), kaynak ataması ve öncüllükler (bitiş-başlangıç, gecikmeli başlangıç-başlangıç) planlanır. Yazılım geliştirme modeli seçimi de bu başlıktadır; örnekte şelale (waterfall) modeli seçilmiştir (ekrandan, 00:25:00).
  - Sosyal fizibilite (ekrandan, 00:30:00): benzer sistemlerin başka spor salonlarınca kullanıldığı ve üyelerin yaş grubunda internet kullanımının yüksek olduğu dikkate alınarak sistemin sosyal açıdan kabul edileceği sonucuna varılır.
  - Yönetim fizibilitesi (ekrandan, 00:35:00): sistem yönetimin isteği ve desteğiyle geliştirildiği için yönetimsel sorun beklenmez. Üst yönetim onayı olmadan başlatılan projeler yarıda kesilebilir.
  - Yasal fizibilite: kişisel verilerin rızayla toplanması gibi yasal gereklilikler baştan belirlenir; üyelik sırasında kişisel verilerin korunmasına ilişkin onay formu sunulur.
  - Fizibilite matrisi: birden fazla alternatif sistem (örneğin farklı diller ya da platformlar) altı yönden karşılaştırılır; önceliğe (hız ya da maliyet) göre biri seçilir. Nesneye dayalı yaklaşımın seçilme gerekçeleri: değişikliklerin sınıf düzeyinde kalması, kod tekrarından kaçınma, kolay iş bölümü, verinin metotlarla korunması.
- Gereksinim analizi
  - Fizibilite raporları incelenir, var olan kaynaklar gözden geçirilir, görüşmelerle sistem ihtiyaçları belirlenip modellenir (ekrandan, 00:40:00).
  - Veri toplama yöntemi: açık uçlu ve kapalı uçlu sorulardan oluşan bir anket; hem salon kullanıcılarına hem de salon çalışanlarına uygulanır.
  - Use case diyagramı ve kullanım senaryosu dokümanı (ödeme senaryosu).
  - Veri akış diyagramı: bağlam (sıfırıncı seviye), 1. seviye ve 2. seviye; veri sözlüğü.
  - Varlık ilişki (ER) diyagramı.
- Sistem tasarımı
  - Yapı diyagramı (yapısal yaklaşımda): modül hiyerarşisi, veri ve kontrol akışları, seçim (elmas).
  - Sınıf diyagramı: üç bölmeli sınıf kutusu, soyut ders sınıfından kalıtım, aggregation.
  - Ardışıl (sequence) diyagram: üye olma, sınıf bilgisi görüntüleme, kaydolma ve borç öğrenme metot çağrıları.
- Değerlendirme: aşamaların önem puanları (ekrandan, 01:25:00)
  - 100 üzerinden: teknik 8, ekonomik 7, zaman 7, sosyal 2, yönetim 3, yasal 3 (fizibilite toplamı 30); gereksinim analizi 40; sistem tasarımı 30. Puanlar projenin hedefine, büyüklüğüne ve hitap ettiği kitleye göre değişir.
- Araçlar
  - Use case, sınıf ve sequence diyagramları için masaüstüne kurulan Violet UML sıkça kullanılır; çevrim içi çizim araçları da vardır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Include ve extend ilişkilerinde okun yönü çok önemlidir
  - Include: bir senaryo diğerini gerektiriyorsa kullanılır. "Sınıfa kaydolma, sınıf bilgisi görüntülemeyi include eder": kaydolmadan önce sınıfın eğitmen, tarih, saat ve kontenjan bilgileri görülmelidir. Ok kaydolmadan görüntülemeye gider.
  - Extend: bir senaryonun genişletilmesidir. "Özel ders, sınıfa kaydolmayı extend eder." Ok özel dersten kaydolmaya gider. Buradaki extend, kalıtımdaki extends ile karıştırılmamalıdır.
- DFD'de bir işlemin yalnız girişi olamaz
  - Her işlemin mutlaka bir çıkışı da olmalıdır; örneğin sınıf bilgisi görüntüleme, depodan aldığı sınıf bilgisini üyeye gönderir.
- Tasarım aşamasındaki sınıf diyagramında metotlar mutlaka yazılır
  - Analiz aşamasında da sınıf diyagramı çizilebilir ama orada metot bilgisi şart değildir.
- Sequence diyagramında sıra doğru verilmelidir
  - Diyagram zaman ekseninde ilerler; üye önce üye olur, sonra kaydolur, sonra borç öğrenir. Çağrılar yukarıdan aşağı doğru sırada çizilir.
- Şelale modelinde bir aşama bitmeden diğerine geçilmez
  - Her aşama dikkatle ve doğru tamamlanmış kabul edilir; geri dönmek zaman ve para kaybıdır. Sorun çıkarsa sorunun olduğu faza dönülür, sonraki aşamalar ona göre düzenlenir. Model, benzer projeleri daha önce yapmış ekipler için uygundur; deneme ve geri bildirim gerektiren Ar-Ge projelerinde yinelemeli modeller tercih edilebilir.
- Sosyal fizibilite, kendi fikrine fazla güvenmeye karşı bir denetimdir
  - Geliştiricinin çok beğendiği bir fikir, anket ve görüşmelerde hedef kullanıcıların ihtiyaç duymadığı ya da güvenli bulmadığı bir şey çıkabilir.
- Projelerdeki teknik fizibilite
  - Ders projesinde kendi bilgisayarınız kullanılacaksa onun teknik özellikleri yazılır.

## Kısa Tekrar Notları

- Adımlar: fizibilite, gereksinim analizi, sistem tasarımı, ardından gerçekleştirme.
- Fizibilite yönleri: teknik, ekonomik, zaman, sosyal, yönetim, yasal; sonra alternatiflerin karşılaştırıldığı fizibilite matrisi.
- Ekonomik fizibilite: gider kalemleri toplanır, başabaş noktası tahmin edilir (örnekte toplam 20300 dolar).
- Zaman fizibilitesi: Gantt çizelgesi, kilometre taşı (elmas), öncüllük; yazılım geliştirme modeli seçimi (örnekte şelale).
- Use case: aktör (çöp adam), senaryo (elips), sistem sınırı (dikdörtgen); include ve extend ilişkileri kesik çizgi ve okla gösterilir.
- Kullanım senaryosu dokümanı satırları: senaryo, birinci aktör, ilgililer ve beklentiler, ön koşullar, son koşullar, ana akış, alternatif akış.
- DFD: varlık (dikdörtgen), işlem (numaralı yuvarlatılmış kutu), veri deposu (D1, D2 ...), veri akışı (etiketli ok). Bağlam diyagramında sistem tek işlem (0) olarak çizilir; 1. seviyede işlemler 1.0, 2.0 ... diye açılır; 2. seviyede bir işlem 3.1, 3.2 ... gibi alt işlemlere kırılır.
- Veri sözlüğü: veri akışı için isim, tanım, nereden-nereye, veri yapısı (kompozit); veri deposu için isim, tanım, miktar.
- ER: varlık dikdörtgen, nitelik elips, ilişki eşkenar dörtgen; çoktan çoğa ilişki ayrı bir ilişki tablosuyla tutulur ve kendi niteliği olabilir (kayıt tarihi).
- Yapı diyagramı: içi boş daireli ok veri, içi dolu daireli ok kontrol/onay; elmas seçim.
- Sınıf diyagramı: ad, nitelikler, metotlar; ortak alanlar soyut sınıfta toplanır.
- Sequence: nesne gösterimi `ad:Sınıf`, kesikli yaşam çizgisi, etkinlik kutusu, çağrı ve dönüş okları.
- Borç hesabı: saat ücreti × katılım süresi.

## Detaylı Açıklamalar

- Sistemin tanıtımı ve problemin kapsamı
  - Spor salonu bugün üyelik ve ders kayıtlarını salonda, elle alıp yerel bir bilgisayarda saklamaktadır. Hedef, potansiyel müşterilerin sistemi incelemesi, kendi kendine üye olması ve istediği branşa kaydolmasıdır. Yönetim, üyelik başvurularını onaylar; derslere ait sınıfları gün, saat, kontenjan ve eğitmen bilgisiyle oluşturur ve gerektiğinde günceller. Üye, kişisel bilgilerini girip üye olur, sınıfların takvim ve eğitmen bilgilerini görür, kontenjan varsa kaydolur, isterse özel ders talep eder. Eğitmen kendi bilgilerini girer, günceller ve ders verdiği sınıfın katılımcılarını görür.
- Teknik ve ekonomik fizibilite
  - Salonun donanımı yetersizdir (yalnız depolama için kullanılan eski bir bilgisayar). Yönetim birçok işi çevrim içi yapacağı için güçlü bir bilgisayar ve server gerekir. Teknik fizibilite tablosunda her birimin adı ve özellikleri satır satır yazılır.
  - Ekonomik fizibilite gider tablosu (ekrandan, 00:20:00):

    | Gider kalemi | Ücret |
    |---|---|
    | Yazılım araçları | Ücretsiz |
    | Server | 5.000 $ |
    | Router | 300 $ |
    | Bilgisayar | 2500 $ × 2 |
    | Yazılım şirketi | 10.000 $ |
    | Toplam | 20300 $ |

  - Toplam: $5000 + 300 + 2 \times 2500 + 10000 = 20300$ dolar. Yazılım şirketi kalemi, yazılımın küçük bir yazılım evine yaptırılacağı varsayımından gelir.
- Zaman fizibilitesi ve yazılım geliştirme modeli
  - Gantt çizelgesinde işler ana başlık ve alt işlere ayrılır, her birine süre verilir. Kilometre taşları elmasla gösterilir ve bir ana işin bitişinden sonraki toplantı ya da görüşmeyi temsil eder. Öncüllük sütununda yalnız satır numarası yazmak "o satırdaki iş bitince bu iş başlasın" demektir; başlangıç-başlangıç ilişkisine gecikme eklenerek "bir gün sonra başlasın" gibi ilişkiler kurulabilir. Çizelge başlangıç tarihi ve kırılımlardan toplam süreyi ve bitiş tarihini otomatik hesaplar. Proje süresi; çalışan ücretleri ve şirketin başka proje alıp alamaması üzerinden maliyeti de etkiler.
  <!-- BELİRSİZ: Örnek Gantt çizelgesinin satırları, süreleri ve öncüllükleri yakalanan karelerde görünmüyor; yalnız altyazıdaki anlatım aktarıldı. -->
  - Şelale modelinde analiz, tasarım, geliştirme, test, teslim ve bakım sırayla yapılır. Spiral gibi modellerde geri bildirim alınıp süreç tekrar tekrar geçilir.
- Gereksinim analizi ve use case
  - Anket örnek soruları (sözlü): var olan sistemde sorun yaşıyor musunuz, çevrim içi sisteme geçmek sorunları çözüyor mu, hangi modüllere ihtiyaç duyuyorsunuz; açık uçlu olarak rakiplerde beğenilen özellikler.
  - Use case diyagramı (ekrandan, 00:45:00), sistem sınırı "Spor Salonu Sistemi":

    | Aktör | Senaryolar |
    |---|---|
    | Üye | Üye Olma, Sınıf Bilgisi Görüntüleme, Sınıfa Kaydolma, Ödeme |
    | Eğitmen | Katılımcıları Görme, Bilgi Güncelle |
    | Yönetim | Sınıf Oluşturma |

    - Sınıfa Kaydolma `<<include>>` Sınıf Bilgisi Görüntüleme (kesikli ok kaydolmadan görüntülemeye).
    - Özel Ders `<<extend>>` Sınıfa Kaydolma (kesikli ok özel dersten kaydolmaya).
  - Ödeme senaryosu dokümanı (ekrandan, 00:50:00):

    | Alan | İçerik |
    |---|---|
    | Senaryo | Ödeme |
    | Birinci aktör | Üye |
    | İlgililer ve beklentiler | Üyeler doğru hesaplanan ücretleri sorunsuz şekilde çevrim içi sistem üzerinden ödemek ister. |
    | Ön koşullar | Kişiler üye olmalı ve sistemde çevrim içi bulunmalıdır. |
    | Son koşullar | Ödeme bilgileri doğrulanmıştır. |
    | Ana akış | 1. Üye, ödenecek toplam tutarı görüntüler. 2. Ödenecek tutar için kredi kartı bilgileri ile fatura bilgilerini girer. 3. Üyenin onayı ile ödeme gerçekleşir. |
    | Alternatif akış | 2a: Üyenin verdiği bilgilerde yanlışlık olması durumunda sistem hata mesajı vererek bilgileri yeniden girmesini ister. |

- Veri akış diyagramı (1. seviye, ekrandan 00:55:00)
  - Varlıklar: Üye, Yönetim, Eğitmen. Depolar: D1 Üyeler, D2 Sınıf Bilgileri, D3 Ücretler, D4 Eğitmenler.

    | İşlem | Gelen akışlar | Giden akışlar |
    |---|---|---|
    | 1.0 Üye Olma | Üye → Kişisel Bilgiler; Yönetim → Üyelik Onayı | D1 ← Üye Bilgileri |
    | 2.0 Sınıf Oluşturma | Yönetim → Sınıf Bilgileri | D2 ← Sınıf Bilgileri |
    | 3.0 Ödeme Yapma | Üye → Ücret; D3 → Ödenecek Tutar | D3 ← Ödenen Tutar |
    | 4.0 Sınıf Bilgileri Görüntüleme | Üye → Sınıf Seçimi; D2 → Sınıf Bilgisi | Üye ← Sınıf Bilgisi |
    | 5.0 Sınıfa Kaydolma | Üye → Sınıf Seçimi | D2 ← Üye Bilgisi |
    | 6.0 Katılımcıları Görüntüleme | D2 → Katılımcılar | Eğitmen ← Katılımcı Listesi |
    | 7.0 Bilgilerini Güncelleme | Eğitmen → Bilgiler | D4 ← Eğitmen Bilgisi |

  - 2. seviyede 3.0 Ödeme Yapma üç alt işleme açılır: toplam ücretin (ödenecek tutarın) hesaplanması, ödemenin alınması, ödenen tutar ve kalan borcun hesaplanması.
  <!-- BELİRSİZ: Bağlam diyagramı ile 2. seviye diyagramın ekran görüntüsü yakalanan karelerde yok; alt işlem numaraları ve akış etiketleri altyazıdan aktarıldı. -->
- Veri sözlüğü
  - Veri akışı örneği (sözlü): isim "Kişisel Bilgiler"; tanım, üye olacak kişinin vermesi gereken ad, soyad, yaş, kilo, iletişim bilgileri gibi veriler; nereden-nereye, Üye varlığından 1.0 Üye Olma işlemine; veri yapısı kompozit (farklı türde birden çok veri).
  - Veri deposu örneği (ekrandan, 01:05:00): isim Sınıf Bilgileri; tanım, sınıflarda hangi dersin verildiği, eğitmen-katılımcı bilgisi ile takvim bilgileri; miktar, günlük ortalama 10 giriş.
- ER diyagramı (ekrandan, 01:10:00)
  - Varlıklar ve nitelikleri: Üye (Ad Soyad, Yaş, Boy-Kilo, İletişim Bilgisi), Sınıf (İsim, Kapasite, Yer, Tarih-Saat), Eğitmen (Ad Soyad, Yaş, Branş), Muhasebe (Ödenen Tutar, Borç), Yönetim.
  - İlişkiler: Üye–Kaydol–Sınıf (ilişkinin niteliği: Kayıt tarihi), Sınıf–Ders Ver–Eğitmen, Yönetim–Sınıf Oluştur–Sınıf, Üye–Ödeme Yap–Muhasebe, Muhasebe–Raporla–Yönetim.
  - İlişki tablosu fikri: üye ve sınıf bilgileri ayrı tablolarda tutulur; kim hangi sınıfa kaydoldu bilgisi yalnız iki kimlik numarası içeren bir ilişki tablosunda tutulur. Bu, aynı kişi ve ders bilgilerinin satır satır tekrarını önler; kimlikler üzerinden iki taraftaki bütün bilgilere ulaşılabilir.
- Yapı diyagramı (ekrandan, 01:15:00)
  - Hiyerarşi: Spor Salonu ana modülünün altında Üye Olma, Üye Girişi Yapma ve Sınıf Oluşturma; Üye Girişi Yapma altında Sınıf Bilgileri Görüntüleme; oradan Sınıfa Kaydol; Sınıfa Kaydol altında elmasla seçim: Grup Dersine Katıl ya da Özel Ders Al.
  - Akışlar: Üyelik Bilgileri (veri) ve Üyelik Onayı (kontrol); Kullanıcı Bilgileri (veri) ve Doğrulama (kontrol); Sınıf Bilgileri (veri, Sınıf Oluşturma'ya); Sınıf Seçimi (veri, iki yerde).
  - Modüller arası düz oklar çağırma hiyerarşisini, yanlarındaki küçük daireli oklar veri ya da kontrol akışını gösterir.
- Sınıf diyagramı
  - Sınıflar: Üye (numara, isim, yaş, boy, kilo), Sınıf (ID, ders, katılımcı listesi), soyut Ders sınıfı (isim, saat ücreti ve saat ücretini veren metot) ile ondan türeyen Aerobik, Dans, Pilates; Yönetim, Eğitmen, Üyelik. Bir eğitmenin birden fazla sınıfı olabilir; bir üyenin bir üyeliği vardır; Sınıf ile Üye arasında aggregation vardır (elmas, bütünü temsil eden Sınıf tarafında).
  <!-- BELİRSİZ: Sınıf diyagramının ekran görüntüsü yakalanan karelerde yok; nitelik ve metot adları altyazıdan aktarıldı. -->
- Ardışıl diyagram (ekrandan, 01:20:00)
  - Nesneler: `üye:Üye`, `:SporSalonu`, `sınıf:Sınıf`, `ders:Ders`. Nesneye isim, bir metoda parametre olarak gönderilecekse verilir; gerekmiyorsa yalnız sınıf adı yazılabilir.

    ```text
    üye:Üye     -> :SporSalonu : üyeOl(üye)
    :SporSalonu --> üye:Üye    : onay
    üye:Üye     -> sınıf:Sınıf : getSınıfBilgisi()
    sınıf:Sınıf --> üye:Üye    : sınıfBilgileri
    üye:Üye     -> sınıf:Sınıf : Kaydol(üye)
    üye:Üye     -> :SporSalonu : borcOgren
    :SporSalonu -> sınıf:Sınıf : getOdenecekTutar
    sınıf:Sınıf -> ders:Ders   : getSaatUcreti
    ders:Ders   --> sınıf:Sınıf: saatUcreti
    sınıf:Sınıf -> sınıf:Sınıf : getKatılımSüresi
    sınıf:Sınıf --> :SporSalonu: saatUcreti*katılımSüresi
    :SporSalonu --> üye:Üye    : borc
    ```

  - Ücret bilgisi derste, haftalık katılım süresi sınıfta tutulduğu için borç hesabı bu nesnelerden sırayla geçer.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
