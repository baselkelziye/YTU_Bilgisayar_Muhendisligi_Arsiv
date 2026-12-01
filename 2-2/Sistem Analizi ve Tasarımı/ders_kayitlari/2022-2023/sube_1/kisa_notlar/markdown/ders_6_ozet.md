# Ders 6 Çalışma Özeti

## Genel Konular

- Veri akış diyagramı (DFD) uygulaması: ders kayıt sistemi (ekrandan, 00:05:00 ve 00:10:00)
  - Taslak (bağlam) diyagramında dış varlıklar öğrenci, bölüm ve öğretim üyesidir; hepsi ders kayıt sistemiyle veri alışverişi yapar.
  - Bir öğrenci çözümünde 1. düzey DFD dört işlemden oluşur: 1.0 Ders Seçimi İnceleme ve Kredi Hesabı, 2.0 Öğrenci Kaydı İşleme, 3.0 Açılacak Dersleri İşleme, 4.0 Sınıf Listesi İşleme.
  - Veri depoları: D1 Açık Dersler, D2 Müfredat, D3 Öğrenci Bilgi Deposu.
  - 2. düzey DFD'de 2.0 işlemi iki alt işleme açılır: 2.1 Öğrencinin Aldığı Derslerin Kaydedilmesi, 2.2 Öğrencinin Dersi Alanlar Listesine Eklenmesi ve Kontenjanın Güncellenmesi.
  - Daha sade bir başka çözümde bölüm dış varlık olarak alınmamış, ders listeleri ve kontenjanlar doğrudan öğretim üyelerinden gelen bilgiyle oluşturulmuştur; sistem kapsamı farklı kurulsa da kurallara uygunsa çözüm doğrudur.
- DFD kurallarının tekrarı
  - Bir dış varlıktan (veri kaynağından) başka bir dış varlığa doğrudan veri akmaz.
  - Bir veri deposundan başka bir veri deposuna doğrudan veri akmaz; arada mutlaka bir işlem bulunur.
  - Aynı veri deposu ya da dış varlık diyagramda ikinci kez çizilirse köşesine küçük bir çizgi çekilerek tekrar olduğu belirtilir.
- Karar tablosu, karar ağacı ve veri sözlüğünün tekrarı
  - $n$ koşul için karar tablosunda en fazla $2^n$ kolon olur; burs örneğinde 3 koşul vardır ama "disiplin cezası almışsa diğerlerine bakılmadan burs alamaz" kuralı (önemsiz durum) yüzünden tablo 5 kolona iner.
  - Karar ağaçları aynı if yapılarını sorular ve cevaplarla dallanan bir ağaçla gösterir.
  - Veri sözlüğü (data dictionary) veri elemanlarını, veri depolarını, veri akışlarını ve işlemleri (girdi, işlem, çıktı) tanımlar; DFD ve ER diyagramındaki bütün veri tanımlarını içerir.
- Nesneye yönelik analizin temel kavramları (ekrandan, 00:20:00 ve 00:25:00)
  - Sınıf, aynı özellik ve işlemlere sahip nesneler kümesinin tanımıdır; UML'de ad, özellikler ve işlemler bölmeleriyle gösterilir.
  - Bir özellik başka bir sınıf tipinde olabilir (Yapı sınıfının "Yapan : Mimar" özelliği); bu "sahip olma" (has-a) ilişkisidir.
  - Çokluk (multiplicity): 0..1, 0..*, 1, 1..*; alt sınır 0 ise ilişki seçimliktir, 1 ise en az bir nesneyle ilişki zorunludur.
  - Kümeleme (aggregation): parça-bütün ilişkisi, parçalar kendi başına da anlam taşır; içi boş eşkenar dörtgenle gösterilir.
  - Kompozisyon (composition): parçalar bütünden bağımsız anlam taşımaz (kitap ve bölümleri); içi dolu eşkenar dörtgenle gösterilir.
  - Genelleştirme: genel tanımları içeren ana sınıf ile alt sınıflar arasındaki ilişki (Müşteri, KurumsalMüşteri, ŞahsiMüşteri); içi boş üçgenle gösterilir.
  - Çok şekillilik (polymorphism): farklı sınıflardan nesnelerin aynı mesaja farklı tepki vermesi (krediHesapla() her müşteri türünde farklı hesaplanır).
- Kullanım senaryoları (use case) (ekrandan, 00:30:00 ve 00:35:00)
  - Sistemin dışarıdan görülebilen ve test edilebilen davranışını gösterir; aktör, senaryoyla etkileşen kişi, kavram ya da donanım birimidir.
  - Kahve sitesi örneği: müşteri kahve seçer, isterse özel (blend) kahve oluşturur, sipariş verir, bilgi girer; depo siparişi teslim eder, teslimatta fatura basılır.
  - Senaryolar arası ilişkiler: içerme (include), genişletme (extend), özelleştirme (genelleştirme).
  - Her senaryo bir senaryo belgesiyle ayrıntılandırılır: senaryo adı, birinci aktör, ilgililer ve beklentileri, ön koşullar, son koşullar, ana akış, alternatif akış.
  - Çok karmaşık işlemlerde sözleşmeler (contracts) eklenir: ön koşul sağlandığında sistemin nasıl işlediğini ve son durumunu daha ayrıntılı anlatır.
- Kavramsal sınıf diyagramı (ekrandan, 00:40:00 ve 00:45:00)
  - Analizde yalnız sınıflar, özellikleri ve aralarındaki ilişkiler (çokluk, kümeleme, kompozisyon, genelleştirme) gösterilir; işlemlere girilmez.
  - Sınıf adayları kullanım senaryosu belgesindeki isimlerden çıkarılır; önce senaryodan ya da önce sınıf diyagramından başlamak ekibin çalışma biçimine bağlıdır.
  - Kahve sitesi sınıf diyagramı: Kahve Sitesi, Müşteri, Kahve, Sipariş, Sipariş Kalemi (soyut), ÖzelKalem, StandartKalem, Fatura, Ödeme.
- Sistem tasarımı (ekrandan, 00:55:00 ve 01:00:00)
  - Tanım: belirlenmiş gereksinimlerin ana sistem içinde işlevsel bir öğe haline, başka bir deyişle yazılım şekline dönüştürülmesi.
  - Analiz "ne?" (sistem nedir, ihtiyaçları nelerdir), tasarım "nasıl?" (gereksinimler yazılıma nasıl aktarılacak) sorusuna cevap verir.
  - İki aşama: ön tasarım (genel tasarım) ve ayrıntılı tasarım; her aşama inceleme, revizyon ve kabul döngüsüyle ilerler.
  - SRS (Software Requirements Specification) gereksinim analizinin, SDS (Software Design Specification) tasarımın belgesidir.
- Ön tasarım: altyapı ve donanım/yazılım alımı (ekrandan, 01:05:00 ve 01:10:00)
  - Adımlar: var olan donanım ve yazılım envanterini belirleme, iş yüklerinin tahmini, donanımı ve yazılımı değerlendirme, satıcı firmayı belirleme, finansal satın alma türünü belirleme.
  - Finansal edinme türleri: satın alma, leasing, kiralama.
  - Yazılım değerlendirme ölçütleri: gereksinimler, performans ve verimlilik, kullanım kolaylığı, girdi/çıktı seçenekleri; satıcı firma ürün kalitesi, garanti, yazılım desteği, kurulum, eğitim ve bakıma göre seçilir.
- Yapı diyagramı (structure chart) (ekrandan, 01:15:00)
  - Yapısal yaklaşımda mimari tasarım yapı diyagramıyla gösterilir: modüller, alt modüller ve aralarındaki veri ve kontrol akışları.
  - DFD'deki her işlem her zaman bir modüle karşılık gelmez, ama her işlemin hangi modülde yapıldığı gösterilebilmelidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Diyagramların kurallara uygunluğu
  - Ödev çözümleri değerlendirilirken önce DFD kurallarına (varlıktan varlığa, depodan depoya akış olmaması) bakıldı; kapsamın sade ya da ayrıntılı olması sorun sayılmadı.
- Bir aktörün en az bir senaryoyla ilişkisi olmalı
  - İşle ilgili görünse bile hiçbir senaryoyla ilişkisi kurulamayan aktörün diyagramda yeri yoktur.
- Sınavda ve projede beklenen modelleme
  - Yapısal yaklaşımda hiyerarşik DFD'ler ve kabaca ER diyagramı; nesneye yönelik yaklaşımda verilen bir senaryo için use case diyagramı ve use case belgesi istenebilir. Senaryo belgesinin nasıl yazıldığı bu yüzden önemlidir.
- Karar tabloları ve karar ağaçları iki yaklaşımda da kullanılabilir
  - Uygulamanın karar mekanizmasını anlatırlar; nesne ya da yapısal yaklaşımdan bağımsızdırlar.
- Analiz ile tasarım farkı
  - Analiz "ne?", tasarım "nasıl?" sorusuna cevap verir.
- Yapı diyagramının tek bir doğru çözümü yoktur
  - Aynı gereksinimler için birden fazla yapı diyagramı çizilebilir.

## Kısa Tekrar Notları

- DFD: varlıktan varlığa ve depodan depoya doğrudan akış yok; tekrar çizilen depo/varlık köşesine çizgi çekilir.
- 2. düzey DFD'de alt işlemler aynı veri deposu üzerinden haberleşebilir (biri yazar, diğeri okur).
- Karar tablosu: $n$ koşul, en fazla $2^n$ kolon; önemsiz durumlar kolon sayısını azaltır.
- Sınıf: ad, özellikler, işlemler. Çokluk: 0..1, 0..*, 1, 1..*.
- Kümeleme: içi boş eşkenar dörtgen; kompozisyon: içi dolu eşkenar dörtgen; genelleştirme: içi boş üçgen.
- Polimorfizm: aynı mesaja farklı sınıflardan farklı tepki (krediHesapla()).
- Use case ilişkileri: include (senaryo başka senaryoyu kullanır), extend (doğal akışa isteğe bağlı ek), özelleştirme (alt türler).
- Senaryo belgesi: ad, birinci aktör, ilgililer ve beklentileri, ön koşul, son koşul, ana akış, alternatif akış; gerekirse sözleşmeler.
- Kavramsal sınıf diyagramında işlemler yok, yalnız sınıflar, özellikler, ilişkiler.
- Tasarım: ön tasarım + ayrıntılı tasarım; SRS analiz, SDS tasarım belgesi.
- Ön tasarım alım adımları: envanter, iş yükü, donanım/yazılım değerlendirme, satıcı, finansal tür (satın alma, leasing, kiralama).
- CASE: Computer Aided Software Engineering.
- Yapı diyagramında: içi boş/dolu işaretli küçük oklar veri ya da kontrol akışı, eşkenar dörtgen koşullu çağrı, yarım daire döngü.

## Detaylı Açıklamalar

- **Ders kayıt sistemi DFD'si.** Bir öğrenci çözümünde 1. düzey diyagram şöyle kuruludur (ekrandan, 00:05:00): Bölüm, "açılacak derslerin bilgileri"ni 3.0 Açılacak Dersleri İşleme'ye verir; bu işlem D2 Müfredat'tan müfredat bilgilerini alır, öğrenciye "seçilebilir ders listesi" sunar ve D1 Açık Dersler'e ders bilgilerini yazar. Öğrenci "seçilmiş dersler"i 1.0 Ders Seçimi İnceleme ve Kredi Hesabı'na gönderir; bu işlem D2'den kredi bilgilerini, D1'den ders saati ve kontenjan bilgisini alır, ders saati çakışması gibi kontrollerden sonra "doğrulanmış ders seçimi"ni 2.0 Öğrenci Kaydı İşleme'ye iletir. 2.0, D3 Öğrenci Bilgi Deposu'na alınan dersleri yazar, oradan öğrenci bilgilerini okur ve D1'e öğrenci ders kaydını işler. 4.0 Sınıf Listesi İşleme, D1'deki öğrenci kayıtlarından öğretim üyesine dersi alan öğrencileri gönderir; öğretim üyesinden gelen sınıf listesi (notlarla) bölüme iletilir. Diyagramda D1, D2 ve Bölüm ikinci kez çizildikleri için köşelerinde çizgi vardır.
- **2. düzey DFD.** 2.0 işlemi açıldığında (ekrandan, 00:10:00) 1.0'dan gelen doğrulanmış ders seçimi hem 2.1'e hem 2.2'ye gider. 2.1 alınan dersleri D3'e yazar; 2.2 D3'ten öğrenci bilgilerini okur ve D1'e öğrenci ders kaydını yazarak kontenjanı günceller. İki alt işlem arasında doğrudan akış yoktur; biri depoya yazar, diğeri aynı depodan okur, bu kurallara uygundur.
- **Sınıflar ve ilişkiler.** Mimar sınıfının özellikleri Ad, Soyad (String), DogumTarih, OlumTarih (Date); Yapı sınıfının Ad, Yer (String), YapımTarih (Date) ve Yapan : Mimar özellikleri vardır (ekrandan, 00:20:00). Yapan özelliği başka bir sınıf tipinde olduğu için iki sınıf arasında "sahip olma" ilişkisi oluşur. Genelleştirme örneğinde Müşteri (ad, adres : String; krediHesapla() : Money) ana sınıftır; KurumsalMüşteri (krediDerecesi : int, krediLimiti : Money, krediHesapla() : Money) ve ŞahsiMüşteri (krediKartTipi : String) alt sınıflardır (ekrandan, 00:25:00). KurumsalMüşteri krediHesapla() metodunu yeniden tanımlar (overriding); bu, polimorfizmin örneğidir.
- **Kahve sitesi kullanım senaryosu diyagramı** (ekrandan, 00:30:00):
  - Müşteri aktörü: Kahve Seçimi, Özel Kahve Oluşturma, Bilgi Girişi, Sipariş Verme, Sipariş Teslimatı senaryolarıyla ilişkilidir.
  - Depo aktörü: Sipariş Teslimatı ile ilişkilidir.
  - Özel Kahve Oluşturma ---«extend»---> Kahve Seçimi.
  - Sipariş Verme ---«include»---> Bilgi Girişi (bilgiler daha önce girildiyse yeniden girilmez, yalnız getirilir).
  - Sipariş Teslimatı ---«include»---> Fatura Basımı.
- **Sipariş verme senaryo belgesi** (ekrandan, 00:35:00): Senaryo KS1 "Sipariş verme"; birinci aktör Müşteri; ilgililer: kahve sitesi (sipariş doğru ve eksiksiz kaydedilmeli, ödeme ve teslimat bilgileri doğru alınmalı), depo (siparişteki kahve miktarları doğru ve eksiksiz olmalı); ön koşul: müşteri alışveriş sitesinde olmalı ve istediği kahveyi oluşturmuş olmalı; son koşul: ödeme ve teslimat bilgileri doğrulanmış, sipariş veritabanına kaydedilmiştir; ana akış dört adım (sipariş isteği, teslimat/fatura bilgisi, ödeme bilgisi, sistemin benzersiz kod üretip kaydetmesi); alternatif akış 2a-3a: müşteri eksik bilgiyle tamamlamak isterse sistem hata mesajı verip eksiklerin tamamlanmasını ister.
- **Kahve sitesi kavramsal sınıf diyagramı** (ekrandan, 00:45:00): Kahve Sitesi 1 — * Müşteri; Kahve Sitesi 1 — * Kahve (tanım : String, birimFiyat : Money); Müşteri (ad, telefon, email : String) 1 — 0..1 Sipariş (tarih : Date, teslimAdres : String, durum : String); Sipariş 1 — 1..* Sipariş Kalemi (miktar : int); Kahve ile Sipariş Kalemi arasında içi boş eşkenar dörtgenli kümeleme; Sipariş Kalemi soyut sınıftır ve ÖzelKalem (içerik : List, özelFiyat : Money) ile StandartKalem (stdFiyat : Money) alt sınıflarına genelleşir; Sipariş 1 — 0..1 Fatura (tarih : Date, adres : String, IDno : int); Sipariş 1 — 1 Ödeme (miktar : Money, tarih : Date, tip : String).
  - Ders sonrası not: Hoca, Müşteri–Sipariş ilişkisinde sipariş tarafının 0..1 değil * (0..*) olması gerektiğini belirtti; bir müşteri hiç sipariş vermemiş ya da farklı tarihlerde çok sayıda sipariş vermiş olabilir.
- **Sistem tasarım akışı** (ekrandan, 01:00:00): sistem gereksinimlerinden veri yapıları, modüllere ayırma ve kısıtlar belirlenerek ön tasarım raporu hazırlanır; inceleme sonucu revizyon ya da kabul olur. Kabulden sonra modüllerin ayrıntılı tanımı yapılır (veri tabanı, ekran, girdi ve işlem tasarımı); bu da incelenir, kabul edilince sistem tasarım raporları (SDS) çıkar. Ayrıntılı tasarımın çıktısı kodlamaya hazır yarı ürünlerdir.
- **Envanter belirleme** (ekrandan, 01:05:00): her teçhizatın modeli ve üreticisi, durumu (kullanılmıyor, bakıma ihtiyacı var, çalışır durumda), yaşı, planlanan yaşı, işletme içindeki fiziksel yeri, sorumlu çalışanı ya da bölümü ve finansal durumu (işletmenin malı, kiralık, leasing) belirlenir. Envanter listesi önerilen sistemin altyapı ihtiyacıyla kıyaslanır.
- **Yapı diyagramı.** Bir ana modül alt modüllere ayrılır, alt modüller başka alt modülleri çağırabilir. Oklardaki küçük işaretin içinin boş ya da dolu olmasına göre veri akışı ile kontrol akışı ayırt edilir; ayrıca bir fonksiyonun mu yoksa bağımsız bir modülün mü çağrıldığı da gösterilir. Bağlantı noktasındaki eşkenar dörtgen koşula göre alt modüllerden birinin çağrıldığını, yarım daire döngüyle çağrıyı gösterir; işaret yoksa alt modüller soldan sağa sırayla çalışır. <!-- BELİRSİZ: Ekrandaki structure chart örneği bulanık; modül adları okunamıyor (01:15:00). -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
