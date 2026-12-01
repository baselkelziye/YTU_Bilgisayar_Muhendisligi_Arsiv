# Ders 8 Çalışma Özeti

## Genel Konular

- Tasarım ile kodun uyumu (izlenebilirlik)
  - Genel tasarımda çizilen diyagram (klasik yaklaşımda yapı diyagramı, nesneye yönelik yaklaşımda ardışıl diyagram) ile yazılan kod birbirine uygun olmalıdır.
  - Doğru yön, tasarıma uygun kod yazmaktır; koddan sonra ona uyan diyagram çizmek doğru değildir. Yapı diyagramındaki modül hiyerarşisi ya da ardışıl diyagramdaki nesnelerin sisteme giriş sırası kodda da aynı biçimde izlenebilmelidir.
- Yapı diyagramı (structure chart): tanım ve elemanlar (ekrandan, 00:20:00)
  - Kaynak, dersin ardışıl diyagram ve yapı diyagramı uygulama föyüdür. Föyün içindekileri: ardışıl diyagram nedir, elemanları, MS Visio ve Violet UML ile çizimi; yapı diyagramı nedir, elemanları, MS Visio ile çizimi (ekrandan, 00:15:00).
  - Yapı diyagramı, yazılımdaki yönetilebilir düzeydeki her parçanın (modülün) fonksiyonunu ve modüller arasındaki ilişkiyi, hiyerarşiyi göstermek için kullanılır. Yapısal programlamada modüller ağaç yapısında dizilir; her modül içinde adı yazılı bir dikdörtgendir.
  - Modül kontrolü (Şekil 10): "Module 1" kontrol modülüdür, alt modülleri "Module 1.1", "Module 1.2", "Module 1.3"ü çağırır. Alt modüller kontrol modülünün denetiminde soldan sağa sırayla çalışır. Kenarlarında iki dikey çizgi olan "Module 1.3" kütüphane modülüdür: birden çok yerden çağrılabilen, genel amaçlı modül.
  - Veri ve kontrol akışı (Şekil 11): içi boş uçlu oklar veri akışını, içi dolu uçlu oklar kontrol akışını (işlemin tamamlandığını ya da onayını) gösterir. Okun yönü akışın yönüdür. Örnek: "Maintain Customer Data" modülü "Check Customer Status" modülüne müşteri numarasını gönderir, müşteri durumunu geri alır; "Update Customer File" modülüne müşteri borçlarını gönderir, "hesap gecikmede" kontrol bayrağını geri alır.
  - Döngü ve durum kontrolü (Şekil 12): durum kontrolü elmas (eşkenar dörtgen) ile, döngü kavisli ok ile gösterilir.
- Durum kontrolü örneği: envanter parçalarını sıralama (ekrandan, 00:25:00)
  - "Sort Inventory Parts" kontrol modülünün altındaki elmas bir karar noktasıdır. Sonuca göre "Sort By Part Name", "Sort By Part Number" ya da "Sort By Inventory Value" modüllerinden biri çalışır. Bu, kodda bir if/seçim yapısına karşılık gelir.
- Döngü örneği: öğrenci not raporu
  - Not okuma ve ortalama hesaplama modülleri dosya sonuna kadar bir döngü içinde çalışır. Ana modül öğrenci numarasını gönderir, "Get Student Grades" modülü notu geri gönderir, dosya sonu bilgisi döngünün bitişini belirler. Döngüden çıkan sonuçlarla not ve derece raporu oluşturulur.
- Örnek senaryo: ödeme (bordro) hesaplama (ekrandan, 00:30:00)
  - "Ödeme Hesapla" kontrol modülünün altında 4 alt modül vardır: Ana Ödeme Hesapla, Fazla Mesai Ücreti Hesapla, Vergi Hesapla ve dördüncü olarak kesinti hesaplayan bir modül. <!-- BELİRSİZ: dördüncü modülün adı karede kesik; okların "Kesinti tutarı" ve "Kesinti bilgisi" olduğu okunuyor. -->
  - Ana Ödeme Hesapla: çalışma saati ve iş tipini alır, ana ödemeyi döndürür. Fazla Mesai Ücreti Hesapla: çalışma saatini alır, ek ödemeyi döndürür. Vergi Hesapla: iş tipine (çalışan tipine) göre vergi tutarını hesaplar.
  - Modüllerin aldığı veriler fonksiyon parametrelerine, ürettikleri veriler dönüş değerine (return value) karşılık gelir. Aynı düzeydeki alt modüller soldan sağa çalışır ama birbirinden bağımsız olabilir; bir alt modülün kendi alt modülleri varsa önce onlar (aşağı doğru) çalıştırılır, sonra sağa geçilir.
- Yapı diyagramının çizimi ve CASE araçları (ekrandan, 00:35:00)
  - MS Visio 2016'da New, Software, Program Structure adımlarıyla yapı diyagramı oluşturulur. Şekil kontrolleri: Function/subroutine kontrol modülü, Function w/ invocation alt modül, Invocation bağlantılar, Data flow veri akışı, Flag flow kontrol akışı, Flowchart Shapes döngü ve diğer kontroller, Conditional Invocation durum kontrolü.
  - CASE araçlarıyla yapı diyagramından taslak kaynak kod üretilebilir.
  - Visio yalnız standart sembollerle çizim ortamı sağlar; yazılım geliştirmede yönlendirme ve denetim yapmaz. Violet gibi UML araçları ise denetim de sağlayabilir. Günümüzde nesneye yönelik geliştirme yaygın olduğu için UML diyagramlarının hepsini çizebilen açık kaynaklı CASE araçları çoktur.
- Ardışıl (sequence) diyagram tekrarı (ekrandan, 00:40:00)
  - Ardışıl diyagram bir etkileşim diyagramıdır. Etkileşime katılan nesneler (sınıflardan oluşturulan nesneler) en üstte sıralanır.
  - Her nesnenin altındaki dikey çizgi yaşam çizgisidir; o anda hangi nesnenin etkin olduğunu gösterir.
  - Mesaj, nesneler arasındaki iletişimi bir okla gösterir; öz mesaj (self message) ve dönüş mesajı da vardır.
  - Örnek senaryo: otobüs bileti rezervasyonu. Yolcu, rezervasyon ekranı ve planlama kontrolü nesneleri arasında sefer bilgilerinin girilmesi, sorgulanması, geri dönmesi ve gösterilmesi mesajları.
- Dersin konu akışının tekrarı (ekrandan, 01:05:00)
  - Giriş ve sistem tanımı; sistem tipleri, tarafları ve sistem geliştirme süreci (şelale); ön inceleme, fizibilite çalışmaları ve zaman fizibilitesi (Gantt diyagramı); sistem analizi (veri toplama, iş analizi, kullanım senaryoları, veri modelleme, fonksiyonel çözümleme, nesneye yönelik çözümleme); sistem tasarımı (mimari tasarım: yapı ve ardışıl diyagram; girdi, çıktı, veri yapısı ve ara birim tasarımları). Sonraki konular veri tabanı tasarımı; kodlama, test, yeni sisteme geçiş, bakım ve destek süreçleri.
- Genel ve ayrıntılı tasarım
  - Genel tasarım: donanım altyapısı ve sistemin hangi modüllerden oluştuğu (nesneye yönelikse ardışıl diyagram, yapısalsa modül haritası gibi yapı diyagramı).
  - Ayrıntılı tasarım: girdi, çıktı, saklama ortamları, program tasarımı ve ara birim tasarımı.
- Çıktı tasarımı
  - Etkin çıktı: amaca uygun, kullanıcı için anlamlı, uygun miktarda, uygun kullanıcılara dağıtılan ve zamanında (günlük, aylık) temin edilen çıktı; doğru çıktı yöntemi ve ortamının seçilmesi.
  - Çıktı kullanıcıyı yönlendirecek biçimde düzenlenir: alfabetik, kronolojik ya da maliyete göre sıralama, kabul edilebilir sınırları gösterme; grafikte tip, renk ve ölçek ayarı. Örnek: minimum stok seviyesine yaklaşan malzemelerin kırmızıyla gösterilmesi.
- Girdi tasarımı (ekrandan, 00:50:00)
  - GIGO (Garbage In Garbage Out): hatalı veri girilirse hatalı çıktı alınır; ekranlar hatalı girişi engelleyecek biçimde tasarlanır.
  - İyi tasarlanmış girdinin özellikleri: etkinlik, doğruluk, kullanım kolaylığı, uyumluluk, basitlik, çekicilik (güzel görünüm).
  - Girdinin kodlanması: sayısal olmayan bir bilginin sayısal kodla girilmesi (örnek: eğitim durumu için 1 ilkokul, 2 ortaokul, 3 lise, 4 üniversite). Kodlar müşteriyle baştan kararlaştırılır; kısa, okunur, kolay değişmeyen, her sınıf için tekil olmalı ve sonradan ekleme için aralarında boşluk bırakılmalıdır. İyi örnek: hastalık kodlama sistemleri.
  - Kâğıt formlarla ekran yapısı uyumlu olmalıdır.
  - Ekran tasarımı: gereksiz bilgi olmaması ve açıklamalarla kolay kullanım ve basitlik; formlarla uyumluluk; imlecin doldurma sırasına uygun hareketiyle hareket kolaylığı; gözü yormayan çekici tasarım (ekrandan, 00:55:00). Kolay okunan renk çiftleri: sarı üzerine siyah, beyaz üzerine yeşil, mavi üzerine beyaz.
  - Doğrulama (validation, verification) önemlidir.
- Veri saklama ortamı tasarımı
  - Beklentiler: veri bütünlüğü ve tutarlılık, kullanışlı ve etkin veri, hızlı erişim, etkin güncelleme, anlamlı bilgi alma. Dosya ya da veri tabanı fark etmez.
- Kullanıcı ara birimi tasarımı (ekrandan, 01:00:00)
  - Ara birim (genellikle bir ekran formu) girdinin kabul edilip edilmediğini, doğru formda olup olmadığını, beklemeyi ya da işlemin tamamlandığını bildirir; girdi ve çıktı yapılarının açıklamalarını verir.
  - Etkin, verimli, kullanıcı görüşünü yansıtan ve ergonomik olmalıdır; genelde önce prototip hazırlanıp kullanıcıyla birlikte incelenir.
  - Olası sorunlar: bilginin düzensiz görünümde yığınlar hâlinde olması, görevler arası geçişte uyumsuzluk, komut terminolojisinin karmaşık olması, hata mesajlarının açıklayıcı olmaması, el kitaplarının ve menülerin karmaşık olması.

## Hocanın Özellikle Vurguladığı Kısımlar

- Tasarım ile kod uyumlu olmalı
  - "Şekil olsun diye" diyagram çizip kodu ayrı yazmak kabul edilmez; kod, tasarımdaki modül hiyerarşisini ya da nesne etkileşim sırasını izlemelidir.
- Yapı diyagramında üç temel yapı
  - Veri ve kontrol akışı (modülden modüle aktarılan veri ve kontrol), modüllerin soldan sağa çağrılması, döngü ve durum (karar) kontrolü. Hoca, kitaptaki şekilde bunların belirgin olmadığını, bu yüzden föy üzerinden netleştirdiğini söyledi.
- Okların anlamı
  - İçi boş uçlu ok veri, içi dolu uçlu ok kontrol akışıdır.
- Girdinin kodlanması program kodu değildir
  - Sayısal olmayan bilginin sınıflanıp kodla temsil edilmesidir; sınıflama sistemleri ayrı bir bilim dalı konusudur.

## Kısa Tekrar Notları

- Yapı diyagramı: modüllerin fonksiyonu ve hiyerarşisi; dikdörtgen modül, ağaç yapısı.
- Kontrol modülü alt modülleri soldan sağa çağırır; iki dikey çizgili kutu kütüphane modülüdür.
- Boş uçlu ok veri, dolu uçlu ok kontrol (bayrak); elmas durum kontrolü, kavisli ok döngü.
- Modülün aldığı veri parametre, ürettiği veri dönüş değeridir.
- Visio: Function/subroutine, Function w/ invocation, Invocation, Data flow, Flag flow, Conditional Invocation.
- Ardışıl diyagram: nesneler üstte, yaşam çizgisi dikey, mesaj, öz mesaj, dönüş mesajı.
- Genel tasarım: donanım ve modül yapısı; ayrıntılı tasarım: girdi, çıktı, saklama, program, ara birim.
- Çıktı: amaca uygun, anlamlı, uygun miktar, uygun dağıtım, zamanında.
- Girdi: etkinlik, doğruluk, kullanım kolaylığı, uyumluluk, basitlik, çekicilik; GIGO.
- Girdi kodlama: kısa, okunur, değişmez, tekil, ekleme için boşluklu.
- Veri saklama: bütünlük, hızlı erişim, etkin güncelleme.
- Ara birim: prototiple kullanıcıyla birlikte; tutarlı görünüm ve terminoloji, açıklayıcı hata mesajı.

## Detaylı Açıklamalar

- Yapı diyagramı, klasik (yapısal) yaklaşımda genel tasarımın ana çıktısıdır ve sistemin modül haritası gibidir. En üstteki kontrol modülü alt modülleri çağırır; çağrılar soldan sağa sırayla gerçekleşir. Bir alt modülün kendi alt modülleri varsa, akış sağa geçmeden önce aşağı inerek onları çalıştırır. Bu yapı, yapısal programlamadaki fonksiyon çağrı ağacına karşılık gelir: oklar üzerindeki veri adları fonksiyon parametreleri ve dönüş değerleridir, kontrol bayrakları ise işlemin sonucunu ya da durumunu bildirir.
- Akış her zaman yalnız soldan sağa sıralı değildir. Bazı modüller bir döngü içinde tekrar tekrar çalışır (örneğin dosya sonuna kadar her öğrenci için not okuma ve ortalamaya ekleme); bunu kavisli ok gösterir. Bazen de bir mantıksal ifadenin sonucuna göre alt modüllerden yalnız biri çalışır (örneğin envanterin isme, parça numarasına ya da envanter değerine göre sıralanması); bunu kontrol modülünün altındaki elmas gösterir.
- Ödeme hesaplama senaryosu bu yapıları bir arada gösterir: kontrol modülü önce çalışma saati ve iş tipiyle ana ödemeyi, sonra çalışma saatiyle fazla mesai ek ödemesini hesaplatır, toplam ödemeyi bulur, ardından çalışan tipine göre vergi tutarını hesaplatır. Aynı düzeydeki bu modüller birbirinden bağımsızdır.
- MS Visio ve benzeri araçlar standart sembolleri doğru kullanmayı kolaylaştırır ama yazılım geliştirme kurallarını denetlemez. CASE araçları ise diyagramdan taslak kod üretmek gibi destekler sunar; nesneye yönelik yaklaşımda ardışıl diyagram dahil bütün UML diyagramları için açık kaynaklı araçlar bulunur.
- Ayrıntılı tasarımda çıktı, girdi, veri saklama ve ara birim tasarımı birbirini tamamlar. Çıktı, kullanıcının kararını yönlendirecek biçimde (sıralama, renk, grafik tipi) düzenlenir. Girdi tasarımında amaç hatalı girişi baştan engellemektir (GIGO); bunun bir aracı da girdi kodlamadır. Ekran tasarımı kâğıt formlarla uyumlu, imleç hareketi doldurma sırasına uygun, gözü yormayan renklerde olmalıdır. Veri saklama ortamı bütünlük, hızlı erişim ve etkin güncelleme sağlamalıdır. Ara birimler kullanıcıya sistemin durumunu bildirir ve genelde prototip üzerinden kullanıcıyla birlikte kararlaştırılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
