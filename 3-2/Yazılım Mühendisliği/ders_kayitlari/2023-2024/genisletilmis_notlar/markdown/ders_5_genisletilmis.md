# Ders 5 Genişletilmiş Notu: Dönem Projesi Sunumları: Analizden Birim Testine Bilgi Sistemi Geliştirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı ve değerlendirilen çıktılar
- 2. Kurs merkezi paket sistemi: kullanım öyküleri ve veritabanı kısıtları
- 3. Poliklinik sistemi (1): kabul ve kısıtlar, risk tablosu, sınıf diyagramı ve Unity testleri
- 4. Poliklinik sistemi (2): kullanım senaryosu tablosu, sıralama ve etkinlik diyagramları
- 5. OSGB etkinlik sistemi (1): proje çizelgesi, kullanım senaryosu ve JUnit bağlantı testleri
- 6. Poliklinik sistemi (3): kalıtım, ER diyagramı ve durum diyagramı
- 7. Poliklinik sistemi (4): riske göre tasarım ve takvimli randevu
- 8. Poliklinik sistemi (5): çokluklar, paralel akış, ödeme durumları ve PDF üretimi
- 9. El sanatları kurs programı (1): include/extend, dinamik filtreleme ve kademeli silme testi
- 10. El sanatları kurs programı (2): tek kişilik proje ve tasarımdan sapma
- 11. OSGB etkinlik sistemi (2): web mimarisi, enum tabanlı model ve API testleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun yapısı ve değerlendirilen çıktılar

Bu kayıt bir konu anlatımı değil, dersin dönem projesinin sunum oturumudur. Öğrenci grupları, kendilerine verilen bir bilgi sistemi konusunu yazılım yaşam döngüsünün adımlarına göre geliştirmiş ve sonucu sunmuştur. Oturumu yürüten kişi her gruptan yaklaşık on dakikalık bir sunum ve ardından yaklaşık beş dakikalık bir kod gösterimi istemiştir: programın nasıl çalıştığı, belirli bir işlevin kodda nerede yazıldığı ve küçük bir birim testinin çalıştırılması.

Sunumlarda tekrar eden belge başlıkları, derste işlenen yazılım mühendisliği konularının bir uygulamasıdır:

- Proje alan tanımı ve amacı
- Kabul ve kısıtlar
- Proje iş zaman çizelgesi (Gantt diyagramı) ve ekip organizasyon şeması
- Risk tablosu
- İsteklerin modellenmesi: kullanım durumu diyagramı, kullanım senaryoları, izlenebilirlik tablosu
- Nesneye dayalı tasarım: sınıf, sıralama, etkinlik ve durum diyagramları
- Veritabanı tasarımı, arayüz, kod ve birim testleri

Diyagramların ayrıntılı notlandırmasının yazılı rapor üzerinden yapılacağı söylenmiş, oturumda daha çok çalışan yazılım, kod ve test sorgulanmıştır. Yine de bazı diyagram hataları sözlü olarak belirtilmiştir (bkz. Bölüm 3.4).

Sunulan konular üç alanda toplanır: bir poliklinik (hastane) bilgi sistemi, bir el sanatları kurs merkezi sistemi ve iş sağlığı ve güvenliği mevzuatına göre zorunlu etkinlikleri izleyen bir OSGB (ortak sağlık ve güvenlik birimi) sistemi. Aynı konu birden çok grup tarafından ele alındığı için, aynı gereksinimlerin farklı tasarım ve teknoloji seçimleriyle nasıl gerçekleştirildiği karşılaştırılabilir.

## 2. Kurs merkezi paket sistemi: kullanım öyküleri ve veritabanı kısıtları

### 2.1 Kabul ve kısıtlar

İlk grup, el sanatlarının öğretildiği bir kurs merkezinde eğitimlerin tanımlanması, paketlerin oluşturulması ve kursiyer ile eğitmen planlamasının yapılması için bir sistem tasarlamıştır. Grup, işe kabul ve kısıtları belirleyerek başladığını ve sistemi bunlara göre kurduğunu vurgulamıştır. Belirlenen kabul ve kısıtlar şunlardır:

- Her eğitmen sisteme ad, soyad ve kendisine atanmış bir kimlik (ID) ile kaydedilir.
- Kurs havuzu başlangıçta sabittir (örgü, dikiş, nakış, dekoratif obje yapımı gibi), ancak sistem yöneticisi sonradan yeni kurs ekleyebilir.
- Bir kursa en az bir eğitmen atanmadan kurs sisteme kaydedilmez.
- Kurslar hafta içi ve hafta sonu olarak ayrılır, yalnız belirli saat aralığında verilir.
- Ücret kurs alımı sırasında nakit ya da kredi kartıyla ödenir; kursiyer sonradan vazgeçerse para iadesi yapılmaz.
- Kursiyer tek tek kurs seçemez, sistem yöneticisinin oluşturduğu bir paketi seçer. Bir pakette en az iki kurs, en çok 20 kişi bulunur.

Grup ayrıca risk tablosunu proje riskleri, yönetim riskleri ve teknoloji riskleri olarak üç türe ayırmış ve her risk için olasılık ile gerçekleşirse etkisinin şiddetini değerlendirmiştir.

### 2.2 Kullanım öyküsü: kursiyerin paket kaydı

Aktörler sistem yöneticisi, kursiyer ve eğitmendir. İlk öyküde kursiyerin ilgisi istediği tarihte ve özellikte bir pakete kaydolmaktır; sistem yöneticisi uygun paketi sunmak, satmak ve kaydetmekten sorumludur. Öykü metni raporda şöyledir (ekrandan, 00:15:00):

**Ana öykü:**

1. Sistem yönetici tarafından belirli derslerden oluşan paket tasarımı yapılır.
2. Öğrenci kurs merkezine kayıt yaptırır; isim, soy isim ve iletişim bilgilerini sistem yöneticisi ile paylaşır.
3. Sistem yöneticisi öğrencinin kaydını yapar ve öğrenciye bir kimlik numarası atanır.
4. Öğrenci kendi uygun olduğu ders saatlerini belirtir.
5. Öğrenci daha önceden hazırlanmış sunulan paketlerden kendine uygun olanı seçer.
6. Öğrenci seçtiği paket için ödeme işlemini gerçekleştirir.
7. Sistem yöneticisi tarafından öğrencinin pakete kaydı yapılır.

**Alternatif öykü:**

- 2.a Öğrencinin daha önceden sisteme kaydı bulunmaktadır.
  - 1. Sistem tarafından öğrencinin kaydı gözükür.
  - 2. Sistem yöneticisinin yeni kaydı sisteme eklenmez.
  - 3. Öğrencinin yeni paket seçimi daha önceden kayıtlı öğrenci bilgilerine eklenir.
- 5.a Öğrencinin seçmiş olduğu paketin kontenjanı dolmuştur.
  - 1. Öğrenciye o paketin farklı tarihlerinde planlanan versiyonu önerilir.
  - 2. Öğrenci için yeni versiyon uygun ise o pakete öğrencinin kaydı yapılır.
- 6.a Öğrenci ücret ödemesini kredi kartı ile yapar, provizyon alınamadı uyarısı gelir.
  - 1. Ücret ödemesi tekrarlanır.
  - 2. Ödeme başarısız ise hâlâ kredi kartı yerine sadece nakit ile ödeme yapılarak kayıt işlemini tamamlaması istenir.

Alternatif öykülerin numarası, saptığı ana adımın numarasıyla başlar (2.a, 5.a, 6.a). Böylece hangi adımda hangi istisnanın ele alındığı izlenebilir.

### 2.3 Öğretmen ataması öyküsü

Üçüncü öyküde birincil aktör sistem yöneticisidir. Ana öykü raporda şöyledir (ekrandan, 00:20:00):

1. Sistem yöneticisi öğretmenlerin çalışma saatlerini inceler.
2. Bir öğretmeni birim zamanda tek bir pakete dahil olacak şekilde sınıflandırma yapar.
3. Sistem yöneticisi 3. adımı tamamladıktan sonra bir pakete en az iki farklı kurs ekler.
4. Sistem yöneticisi her bir kursa müsaitlik durumuna göre tasnif ettiği hocalardan birini atar.
5. 4. adımı tamamlayan sistem yöneticisi öğretmen ve kurs id'sini sistemde birbirine atayarak kayıt işlemini gerçekleştirir.
6. Oluşturulan paketin hafta içi hafta sonu olmasına göre kurs için fiyat belirlenir ve fiyat bilgisi sisteme kaydedilir.
7. Oluşturulan paket için maksimum 20 kişilik kontenjan tanımlanarak paket tanımlaması tamamlanır.

Alternatif öykülerde paket oluşturmaya yetecek öğretmen yoksa (1.a) müdürle iletişime geçilip yeni öğretmen alınır; belirtilen zaman dilimine uygun öğretmen adayı bulunamazsa (2-4.a) yeni öğretmen mülakatı yapılır ve çalışma saatleri belirlenen öğretmenle ders ataması yapılır; ikinci bir seçenekte (2-4.b) paket saati müsait öğretmenlere göre güncellenir. Grup, hafta sonu paketlerinde fiyatın kursun birim fiyatının 1,5 katı olarak belirlendiğini de söylemiştir.

### 2.4 Diyagramlar ve veritabanı

Tasarım sıralama diyagramında sistem yöneticisi (kullanıcı) öğretmen sınıfından ad ve kimlik gibi bilgileri, öğretmen bilgisi sınıfından öğretmenin çalışabileceği başlangıç ve bitiş saatlerini, öğrenci sınıfından kimlik, ad ve iletişim bilgilerini alır; her pakete bir numara verilir. Etkinlik diyagramında sistem yöneticisinin kendi kimliğiyle giriş yapması ve bir kursu pakete eklemesi modellenmiştir. Durum diyagramı iki parçadır: paket oluşturma (paket numarası seçilir, kurs eklenir, öğretmen eklenir, paket oluşturulur) ve paket satın alma (öğrenci paketi seçer, kursları seçer, fiyat bilgisi alır, satın alır).

Sınıf modelinde kullanıcı (yönetici), kurs, paket, öğretmen, öğretmen bilgisi, öğrenci ve kurs kaydı sınıfları vardır. Her öğrencinin aldığı kurs, sonradan sorgulanabilmesi için kurs kaydı tablosuna tek tek yazılır.

Grup uygulama katmanında yalnız giriş, kullanıcı ekleme ve iki tablonun listelenmesini gerçekleştirebilmiştir; ancak kısıtların tamamı veritabanında tanımlanmıştır. Kimlikler dizilerle (*sequence*) üretilmiş, kurs tablosu öğretmen ve paket kimliklerini yabancı anahtar olarak tutmuş, iş kuralları tetikleyicilerle uygulanmıştır:

- Paketler tablosunda ders sayısını denetleyen bir tetikleyici (*trigger*): pakette en az iki kurs olmalı.
- Hafta sonu ise fiyatı 1,5 ile çarpan bir fonksiyon ve onu çağıran tetikleyici.
- Bir pakete en çok 20 kişinin katılabilmesini sağlayan denetim.

Değerlendirmede, diyagramda tasarlanıp yazılıma geçirilmeyen kısımların neler olduğu sorulmuştur. Bu soru, tasarım ile gerçekleştirme arasındaki izlenebilirliğin önemini gösterir: bir kısıtın yalnız veritabanında kalması, uygulamanın o kısıtı kullanıcıya anlamlı biçimde yansıtamaması demektir.

## 3. Poliklinik sistemi (1): kabul ve kısıtlar, risk tablosu, sınıf diyagramı ve Unity testleri

### 3.1 Proje alan tanımı ve kabuller

İkinci grubun konusu bir poliklinik bilgi sistemidir. Proje tanımındaki aktörler doktor, hasta, veznedar ve rezervasyon görevlisidir; grup ayrıca sistemi hastanın kendisinin de kullanabildiği bir kiosk makinesi gibi düşünmüş, hasta ve doktor için ayrı arayüzler tasarlamıştır. Temel işlevler hasta kaydı, randevu alma ve iptal, doktorun muayenesi ve muayeneleri görüntüleme, hastanın geçmiş muayenelerini görme ve ödeme işlemleridir.

Rapordaki kabuller (ekrandan, 00:30:00):

- Sistem başlangıçta 9 ana klinik alanı (Dahiliye, Cerrahi, Göz, Kulak Burun Boğaz, Kardiyoloji, Nöroloji, Ortopedi, Dermatoloji, Pediatri) için tasarlanacak ve ileride diğer disiplinler eklenebilecektir.
- Doktorların her biri için randevu süresi 30 dakika olarak belirlenmiştir.
- Hastaların sisteme kaydı ve güncellemeleri kayıt görevlileri tarafından yapılabilecektir.
- Randevu tarih ve saatleri, mevcut doktorların müsaitlik durumlarına göre belirlenecektir.

Grup, proje tanımında daha az klinik istenmesine karşın çeşitlilik için 9 klinik koyduğunu ve sistemi yeni disiplinler eklenebilecek şekilde esnek tasarladığını söylemiştir. Ödemeler yalnız nakit ve kredi kartıyla alınır, sosyal sigorta sorgulaması sonucunda indirim uygulanabilir. Kullanıcı girişi kullanıcı adı yerine kimlik numarasıyla yapılır.

Grup ayrıca programcıya kılavuz olsun diye bir arayüz tasarımı (birincil, ikincil, uyarı ve onay renklerinden oluşan bir renk paleti ve giriş ekranı taslağı) hazırlamış, 50 günlük bir zaman planına göre Gantt diyagramı çizmiştir.

### 3.2 Risk tablosu

Riskler, tanım, azaltma stratejisi ve olası etkiler başlıklarıyla verilmiştir:

- Veri kaybı veya bozulması: hasta kayıtlarının kaybolması ya da bozulması. Azaltma: düzenli yedekleme, kurtarma planları ve şifreleme. Olası etki: hasta güvenliğinin tehlikeye girmesi ve kurumun itibar kaybı.
- Siber saldırılar: hasta bilgilerinin ele geçirilmesi ve itibar kaybı.
- Yazılım hataları: test ve doğrulama süreçlerinin eksiksiz işletilmesiyle önlenir.
- Entegrasyon sorunları: üçüncü parti uygulama ve kurumlarla (ör. sigorta) bütünleşmede veri tutarsızlığı ve ödemede gecikme; sonuçta hasta memnuniyetsizliği.

### 3.3 Kullanım durumu diyagramı ve senaryolar

Kullanım durumu diyagramında dört kullanıcı vardır. Hasta ve doktorun ortak kullanım durumları giriş yapma ve kayıt olmadır. Hasta ödeme yapar, veznedar ödemeyi alır; ödeme kredi kartı ya da nakit olabilir, kredi kartında kart bilgileri girilir. Hasta muayene olur, doktor muayene eder; doktor muayene sırasında reçete ve rapor yazabilir, sevk edebilir, teşhis koyar ve hasta bilgilerini sorgular. Rezervasyon görevlisi tarih, gün, saat, doktor ve poliklinik seçerek rezervasyon yapar ve hastayı sisteme kaydeder. Veznedar sigorta sorgular, sigortaya göre indirim oranını alır, ücreti hesaplar ve ödemeyi alır.

Kullanım senaryoları bu diyagrama uygun yazılmıştır: randevu alma, muayeneye gelme, ücret ödeme ve randevu iptali. Etkinlik diyagramında hastanın araması, kaydının görevli yardımıyla oluşturulması, uygun zaman yoksa yeniden talep, uygun zaman varsa onay, muayene iptal edilirse sonlanma, muayene olursa rapor veya reçete ve ödeme adımları vardır; sevk tercih edilirse akış ayrıca sonlanır.

### 3.4 Sınıf diyagramı ve değerlendirmedeki uyarı

Grup nesneye dayalı programlama yaptığı için veritabanıyla bağlantılı sınıflardan oluşan bir sınıf diyagramı çıkarmıştır (ekrandan, 00:40:00). Diyagramdaki sınıflar ve nitelikler şunlardır:

| Sınıf | Nitelikler | Anahtarlar |
|---|---|---|
| Hasta | Ad, Soyad, Tc, Sifre (string), Dogum_tarihi (DATE) | Hasta_id SERIAL (PK), Sigorta_id INT (FK) |
| Doktor | Ad, Soyad (string) | Doktor_id SERIAL (PK), Poliklinik_id INT (FK) |
| KrediKarti | karttaki_isim, kart_no (string), kart_son_kullanma_tarihi (DATE), cvv (INT) | kredi_karti_id SERIAL (PK), Hasta_id INT (FK) |
| Muayene_randevu | Randevu_tarih (TIMESTAMP) | Muayene_randevu_id SERIAL (PK), Hasta_id, Doktor_id, Muayene_id INT (FK) |
| Muayene | Teşhis, Reçete, Rapor, Sevk (TEXT) | Muayene_id SERIAL (PK), Ucret DECIMAL(10,2), Odeme_id INT (FK) |
| Odeme | isCreditCard, isOdendi (BOOLEAN) | Odeme_id SERIAL (PK), Ucret DECIMAL(10,2) |

İlişkiler yalnız adlarıyla gösterilmiştir: Hasta "sahiptir" KrediKarti, Hasta "muayene olur" Muayene_randevu, Doktor "muayene eder" Muayene_randevu, Muayene_randevu "özellikleri" Muayene, Odeme Muayene "için ödenir".

Değerlendirmede bu tür diyagramlar için iki eksik belirtilmiştir:

> **Hocanın vurgusu:** Sınıf diyagramında sınıflar arasındaki ilişkiler açıkça belirtilmelidir: ilişkilendirme (*association*) türü ve bire bir, bire çok gibi çokluklar yazılmalıdır. Ayrıca niteliklerin ve yöntemlerin görünürlüğü (private, public) UML'deki `+`/`-` gösterimiyle verilmelidir.

Bu diyagram aslında bir veritabanı şemasına daha yakındır: yabancı anahtarlar ilişkinin varlığını gösterir, ama çokluk ve görünürlük UML anlamında ifade edilmemiştir.

### 3.5 Unity ile arayüz ve birim testleri

Grup ön yüzü Unity oyun motoruyla, veritabanını PostgreSQL ile yazmıştır. Gerekçe olarak Unity'nin sürükle-bırak arayüz tasarımını kolaylaştırması ve hata yakalama olanakları gösterilmiş, oyun motorlarıyla uygulama mağazası gibi sistemlerin de yazılabildiği belirtilmiştir. Proje klasöründe çalıştırılabilir dosya, kaynak kodlara ve veritabanı ayarına nasıl ulaşılacağını anlatan bir "beni oku" dosyası ve SQL betiği bulunmaktadır.

Raporda yer alan birim testi parçaları (ekrandan, 00:45:00):

```csharp
Assert.AreNotEqual(password.Length, 0);

Assert.AreEqual(LoginPanel.activeInHierarchy, true);
Assert.AreEqual(RegisterPanel.activeInHierarchy, false);

Assert.IsTrue(rendezvousType >= 0);
Assert.IsTrue(rendezvousType < 9);
int pressedButton;
```

Testlerin açıklamaları raporda şöyledir: giriş kısmında kimlik numarasının uzunluğu ve şifrenin girilip girilmediği sorgulanır; uygulama başlatılırken giriş ekranının açık, kayıt ekranının kapalı olup olmadığı sorgulanır; basılan butonun kimliği normal aralıktan farklıysa test false döndürür. Butonun kimlik aralığının 0-8 olması, sistemdeki 9 poliklinikle tutarlıdır.

Demoda hasta kimlik numarası ve şifreyle giriş yapmış, poliklinik ya da doktora göre arama yapıp randevu almış, doktor olarak giriş yapıp teşhis, ilaç, rapor ve ücret girerek muayeneyi kaydetmiştir. Ödenmemiş muayene hastanın "borçlarım" kısmında görünür, ödeme yapılınca "muayenelerim" kısmına geçer. Kod gösteriminde randevu paneli açılınca nesnelerin oluşturulduğu, her butonun bir kimliği olduğu ve tıklamaların bir buton yöneticisi sınıfında işlendiği anlatılmıştır. Kayıt ekranında 11 haneden farklı kimlik numarası girildiğinde kaydın yapılmadığı gösterilmiş, ancak geçerli girişte de kayıt yapılamamış ve kullanıcıya bir hata mesajı (pop-up) gösterilmediği görülmüştür.

## 4. Poliklinik sistemi (2): kullanım senaryosu tablosu, sıralama ve etkinlik diyagramları

### 4.1 Kapsam, kabuller ve risk

Üçüncü grup aynı konuyu farklı bir sadeleştirmeyle ele almıştır: veznedarın işini kayıt görevlisi üstlenir. Projenin amaçları hasta takibini ve randevu işlemlerini otomatikleştirmek, hasta kayıtlarını güvenli saklamak, randevuları düzenlemek ve ödemelerin düzenli işlenmesini sağlamaktır; kapsam masaüstü tabanlı bir bilgi sistemidir. Kısıtlar bütçe içinde kalmak, ekip içi işbirliği ve teknoloji ile donanım kısıtlarıdır.

Risk tablosundaki örnekler: teknik altyapı aksaklığı (olasılık yüksek; önlem yeterli yedekleme ve ekipman bakımı), müşterinin ne istediğinin yanlış anlaşılması (ayrıntılı görüşme ve gereksinimlerin düzenli gözden geçirilmesi), işbirliği eksikliği ve iletişim sorunları (düzenli toplantılar), beklenmedik hasta talepleri ve ödemelerde gecikme. Ekip rolleri proje yöneticisi, yazılım geliştirici, test lideri, kalite kontrol uzmanı ve destek sorumlusu olarak tanımlanmıştır.

### 4.2 Kullanım senaryosu tablosu

Grup kullanım senaryolarını tablo biçiminde yazmıştır (ekrandan, 01:00:00):

| Alan | İçerik |
|---|---|
| Kullanım Senaryosu | Hastanın Randevu Kaydı |
| Birincil Aktör | Kayıt Görevlisi |
| İlgililer ve Beklentileri | 1) Hasta: İstediği doktor, poliklinikten istediği saatte randevu alması beklenmektedir. 2) Kayıt Görevlisi: Hastanın istediği talep doğrultusunda, istenen uygunluğa randevu oluşturması beklenmektedir. |
| Ön Koşullar | Hastanın sistemde kayıtlı olması gerekmektedir. Hastanın istediği poliklinik bulunması gerekmektedir. |
| Son Koşullar | Hastanın randevusu başarı ile tamamlanmış olmalıdır. |
| Ana Senaryo | 1) Kayıt görevlisi, hastanın sistemde kaydı olup olmadığını sorgular. 2) Hasta, randevu almak istediği polikliniği iletir. 3) Kayıt görevlisi istenen poliklinikte çalışan doktorları söyler ve hasta birini seçer. 4) Hasta istediği tarihi kayıt görevlisine iletir. 5) Kayıt görevlisi, hastaya randevuyu başarıyla oluşturmaktadır. |
| Alternatif Akış | 1.1) Sistemde kaydı yok ise hasta sisteme kaydedilir. 3.1) Hastanın istediği poliklinik hastanede açılmamıştır ve randevu alınamaz. 5.1) İstenen tarih ve saatte doluluk bulunmaktadır. 5.2) Hastanın farklı bir tarih ya da farklı bir doktor seçmesi istenir. 5.3) Hastanın randevusu başarıyla oluşturulmuştur. |

İkinci senaryo muayene ücreti ödemesidir. Bu grupta öncelik nakit ödemededir, nakit yoksa kredi kartı kullanılır; ön koşul randevunun gerçekleşmiş ve muayenenin yapılmış olmasıdır. Kayıt görevlisi hastanın kimlik numarasından borcunu ve sigorta durumunu denetler, ödemeyi alır ve sisteme kaydeder.

Kullanım durumu diyagramında kayıt görevlisinin beş ayrı işi vardır: yeni randevu oluşturma, poliklinikleri görme, poliklinikteki doktorları görme, doktor kaydı ve yeni klinik oluşturma; ayrıca hastayla birlikte randevu ayarlar ve hasta kaydı yapar. İzlenebilirlik diyagramında 9 gereksinimin izlenebilirliği denetlenmiştir; örneğin rezervasyon gereksinimi "her doktor ve poliklinik kendi randevularına sahiptir, uygun doktor ve saat bulunursa rezervasyon yapılır" biçiminde tanımlanmıştır.

Sınıf diyagramında kayıt görevlisi hastayla birlikte rezervasyon oluşturur ve bunu doktora ve polikliniğe iletir; muayene sonucunda sigortanın indirim oranına göre ödeme alınır; muayenenin raporu, raporun içinde ilaçlar vardır. Bir muayene bir rapor içerebilir, bir kayıt görevlisi birden çok rezervasyon oluşturabilir; poliklinik ile doktor arasında kompozisyon ilişkisi konmuştur.

### 4.3 Sıralama diyagramı

Hastanın ilk kez kayıt olduğu senaryo üç katmanlı bir yapıyla sıralama diyagramına çevrilmiştir (ekrandan, 01:05:00). Diyagramda aktör kayıt görevlisi (*registrar*), nesneler Bilgi Sistemi, Hasta Modülü ve Hasta Kaydı'dır:

1. Kayıt görevlisi Bilgi Sistemi'ne `Login(userName, Password)` mesajını gönderir.
2. Bilgi Sistemi "Login Succesful" dönüşünü verir.
3. Kayıt görevlisi Hasta Modülü'ne `registerPatient()` mesajını gönderir.
4. Hasta Modülü Hasta Kaydı'na `addNewPatient(name, surname, ...)` mesajını gönderir.
5. Hasta Kaydı kendi üzerinde `addNewPatient(name, surname, ...)` işlemini yürütür ve "successfully saved to database" sonucunu alır.
6. Hasta Kaydı Hasta Modülü'ne dönüş (*Return*) yapar.
7. Hasta Modülü kayıt görevlisine dönüş yapar; görevlinin ekranında bir bildirim (pop-up) görünür.

Hastayla ilgili tüm işlemler hasta modülünde toplanmıştır; ad, soyad, kimlik numarası ve cinsiyet gibi bilgiler bu yolla veritabanına yazılır.

### 4.4 Etkinlik ve durum diyagramları

Etkinlik diyagramında siyah nokta sistemin başladığını gösterir. İlk karar hastanın kayıtlı olup olmadığıdır: kayıtlıysa doğrudan devam edilir, değilse hasta kaydedilir ve akış aynı noktada birleşir. Randevu oluşturulduktan sonra muayenede iki dallanma vardır: rapor oluşturulacak mı, reçete oluşturulacak mı (rapor var/yok, reçete var/yok). Dallar birleştikten sonra muayene biter ve ödeme kısmına geçilir; ödeme yine iki yolla (nakit ya da kredi kartı) yapılır ve akış sonlanır.

Durum diyagramında hasta klinikle iletişime geçer, kayıt görevlisi kaydı denetler (kayıt yoksa kayıt yapılır), hasta bir tarih ve doktor önerir, tarih uygun değilse alternatif tarih önerilir, randevu başarıyla oluşturulunca doktor bunu kendi ekranında görür, muayene ve ödeme ile süreç sonlanır.

### 4.5 Veritabanı, demo ve testler

Veritabanında 10 tablo vardır: giriş kayıtları, poliklinikler, hasta ve doktor bilgileri, ilaçlar, muayene kayıtları (ödenip ödenmediği ve fiyatı), reçeteler, çalışanlar ve rezervasyonlar. Sigorta için hastanenin hastaya sormak yerine sigorta şirketlerinin var olan bir tablosundan kimlik numarasıyla sorgu yaptığı varsayılmıştır. İndirim muayene biter bitmez otomatik uygulanır. Randevu verilirken istenen saat doluysa sistem doktorun bir sonraki boş saatini önerir; geçmiş randevular süre dolunca listeden kalkar.

Ödeme kodu şöyle anlatılmıştır: önce hastanın borcu olup olmadığı denetlenir; borç varsa muayene tablosundan tüm borçlar çekilip ekranda gösterilir; ödeme yapılınca muayenenin `paid` değişkeni false'tan true'ya çevrilir.

Sekiz birim testi aynı test sınıfında yazılmış ve birlikte çalıştırılmıştır (JUnit, 8/8 başarılı; ekrandan, 01:10:00). Testler girişleri, doktor eklemeyi, borç ödemeyi denetler. Testlerin asıl veritabanını bozmaması için değiştirilen kayıtları eski haline döndüren, testten sonra çalışan (*after*) kodlar yazılmıştır.

## 5. OSGB etkinlik sistemi (1): proje çizelgesi, kullanım senaryosu ve JUnit bağlantı testleri

### 5.1 Proje tanımı, kabuller ve kısıtlar

Bu grubun konusu, iş sağlığı ve güvenliği (İSG) kanununca zorunlu etkinliklerin izlenmesi ve yönetilmesi için bir bilgi sistemidir. OSGB firmaları işyeri hekimi ve iş güvenliği uzmanı görevlendirerek etkinlikleri takip eder, birden çok müşteriyle çalışabilir ve müşteri bazında rapor sunar.

Kabuller arasında ekibin Java'ya ve ürünün gerektirdiği yazılım araçlarına hâkim olması, gerekli kaynaklara erişim, gereksinimlerin proje boyunca değişebileceğinin kabul edilmesi ve bunun yönetilmesi, İSG kanunu gerekliliklerinin doğru yorumlanması, işyeri hekimi ve uzmanların görevlerinin sistemde doğru izlenmesi ve OSGB firmalarının veri sağlamak için işbirliği yapması vardır. Kısıtlar seçilen dilin kullanılabilecek araçları belirlemesi, belirli bütçe ve süre, sınırlı kaynak ve projenin başında belirlenen özellikler dışında büyük ölçekli yeni özellik eklenmemesidir.

### 5.2 Gantt diyagramı

Grubun Gantt diyagramı (ekrandan, 01:20:00):

| No | İş | Tarih aralığı |
|---|---|---|
| 1 | Proje Alan Tanımı | 15 Nis - 21 Nis |
| 2 | Kabul & Kısıtların Belirlenmesi | 15 Nis - 21 Nis |
| 3 | Risk Tablosunun Hazırlanması | 15 Nis - 21 Nis |
| 4 | Kullanım Diyagramı Belirlenmesi | 22 Nis - 29 Nis |
| 5 | Kullanım Senaryoları Hazırlanması | 22 Nis - 29 Nis |
| 6 | Sınıf Diyagramı Çizilmesi | 24 Nis - 1 May |
| 7 | Senaryolar için Sıralama, Etkinlik ve Durum diyagramları çizilmesi | 24 Nis - 6 May |
| 8 | Arayüz Tasarımı | 26 Nis - 5 May |
| 9 | Kodların Geliştirilmesi | 26 Nis - 6 May |
| 10 | Birim Testlerinin Yazılması & Yapılması | 6/5 - 8/5 |
| 11 | Raporlama | 6/5 - 10/5 |

İlk üç iş paralel yürütülür; analiz çıktıları (kullanım diyagramı ve senaryolar) tasarımdan önce gelir; kodlama, zaman kısıtı nedeniyle tasarım diyagramlarıyla çakışacak şekilde erken başlatılmıştır. Risk tablosunda en olası risk sınırlı insan kaynağı ve ekipten birinin ayrılmasıdır; yazılım hataları, firmaların işbirliği yapmaması, kısıtlı kaynak ve gerekliliklerin yanlış yorumlanması da listelenmiştir.

### 5.3 Kullanım senaryosu

Kullanım durumu örneklerinden biri randevu almadır: şirket yöneticisi randevu alır, OSGB yöneticisi randevuyu görüntüler, müsait zamanı bulur ve onaylar. Diğeri personel görevlendirmedir: OSGB yöneticisi ilgili işe bir görevli (mesleki uzman ya da hekim) atar.

Kullanım senaryosu metninde birincil aktör OSGB firma yetkilisidir. Beklentileri müşteri bilgilerini girmek, randevuları takip etmek, personel görevlendirmek, ücretleri belirlemek ve raporlamaktır; yürütücü firma yetkilisi sistemden randevu almak, gerekli personeli belirlemek ve ücreti ödemek ister. Ön koşul yetkilinin yetkilendirilmiş bir hesaba sahip olması, son koşul iş etkinliğinin başarıyla gerçekleştirilip raporlanmasıdır. Ana akış: yetkili sisteme giriş yapar, yürütücü firmanın randevusunu takip eder, personel görevlendirir; hekim ve uzman atanmış etkinlikleri görüntüleyip gereğini yapar; etkinlik tamamlanınca raporlama ve ücret belirleme yapılır. Alternatif akışlar: yürütücü firma sisteme erişemezse OSGB yetkilisi randevu talebini elle girer; hekim ya da uzman etkinliği gerçekleştiremezse alternatif tarih planlanır.

Sınıf diyagramında koddaki sınıflar, public ve private değişkenler, yöntemler ve sınıflar arasındaki bire bir ilişkiler gösterilmiş, birim testi sınıfları da diyagrama eklenmiştir. Etkinlik diyagramında kullanıcı giriş yapıp randevu aldıktan sonra süreç iki yola ayrılır ve biri tamamlanınca diyagram kapanır. Sıralama diyagramında hizmet isteyen firma giriş yapıp talep gönderir, OSGB firması talebi görür, bütçe girer ve uzman ile hekim atamasını yapar.

### 5.4 Demo ve JUnit testleri

Demoda firma adı ve tarih seçilerek randevu alınmış, işyeri hekimi girişinden açılır listelerle (*combo box*) uzman ve hekim seçilip etkinlik kaydedilmiş, OSGB analisti girişinden ücretlendirilmemiş etkinliklere ücret girilmiş ve "etkinlikleri indir" butonuyla kayıtlar bir Excel dosyasına aktarılmıştır. Açılır listeler, veritabanındaki uzman ve hekim tablolarından `SELECT` sorgusuyla doldurulur.

Altı birim testi yazılmıştır (her üyeden ikişer). Veritabanı bağlantı testi şöyledir (ekrandan, 01:30:00):

```java
private Connection connection;

@BeforeEach
void setUp() {
    try {
        connection = DatabaseConnection.getConnection();
    } catch (SQLException e) {
        fail("Bağlantı oluşturulurken bir hata oluştu: " + e.getMessage());
    }
}

@AfterEach
void tearDown() {
    try {
        DatabaseConnection.closeConnection();
    } catch (SQLException e) {
        fail("Bağlantı kapatılırken bir hata oluştu: " + e.getMessage());
    }
}

@Test
void testConnectionNotNull() { assertNotNull(connection, "Bağlantı null olmamalı"); }

@Test
void testConnectionIsClosed() {
    try {
        assertFalse(connection.isClosed(), "Bağlantı kapalı olmamalı");
    } catch (SQLException e) {
        fail("Bağlantı durumu kontrol edilirken bir hata oluştu: " + e.getMessage());
    }
}
```

`@BeforeEach` ile işaretli yöntem her testten önce bağlantıyı açar, `@AfterEach` her testten sonra kapatır; böylece testler birbirinden bağımsız olur. Üç bağlantı testi bağlantının null olmadığını, açık olduğunu ve `closeConnection` çağrıldıktan sonra kapandığını denetler. Diğer testlerde veritabanına bağlanmadan sahte veri (*mock data*) üretilmiştir: Excel'e aktarma testi ve tüm alanlar doldurulup firma adı girildiğinde "randevu başarıyla alındı" sonucunu bekleyen randevu ekranı testi.

## 6. Poliklinik sistemi (3): kalıtım, ER diyagramı ve durum diyagramı

### 6.1 Kabuller ve kısıtlar

Beşinci grup kabul ve kısıtları aynı başlık altında toplamıştır. Kapsam hasta takibi, doktor randevusu, veritabanı kaydı ve ücret ödeme sistemleriyle sınırlıdır; finansal, idari ve muhasebe işlemleri kapsam dışıdır. Doktorlar belirli saatlerde çalışır ve randevular her doktor için iki günlük zaman diliminde verilebilir. Bunların yanında zaman kısıtları (önceden belirlenmiş başlangıç ve bitiş), maliyet kısıtları (veritabanı, arayüz ve güvenli ödeme sistemi içerdiği için bütçe planlaması ve uygun bir maliyet tahmini yöntemi), kaynak kısıtları (donanım, yazılım ve insan gücü), kalite kısıtları ve risk kısıtları (risklerin önceden belirlenip etkilerinin azaltılması, risk yönetim planının sürekli güncellenmesi) sayılmıştır.

Proje zaman çizelgesi fizibilite çalışmasıyla başlar, gereksinim analizi, kullanım senaryolarının modellenmesi, diyagramlar, yöntemlerin kodlanması, SQL veritabanının oluşturulması ve testlerle devam eder. Risk tablosundaki her risk için bir "risk bilgi kartı" hazırlanmıştır: riskin adı, olasılığı, gerçekleşirse proje etkisi, türü ve açıklaması. Örneğin zaman planlaması riski: başlangıçta yapılan tahminler gerçekleşme aşamasında aksiliklerle karşılaşabilir, proje gecikir ve bütçe aşılır; ekip deneyimsizse risk artar; en önemli önlem ayrıntılı bir plan yapmak ve planı ile riskleri sürekli gözden geçirip güncellemektir.

### 6.2 Kullanım senaryoları ve izlenebilirlik

Aktörler hasta (randevu alma, ödeme), doktor (muayene, hasta bilgilerini kontrol), kayıt görevlisi (randevu ayarlama, hasta kaydı) ve veznedardır (ödeme hesaplama, fatura). Randevu senaryosunda ön koşul hastanın kayıtlı olması, değilse kayıt olmasıdır; son koşul hastanın istediği randevuyu ya da alternatif bir zaman dilimini almasıdır. Alternatif akışta uygun doktor yoksa boş zamanlar bildirilir, hasta yine razı olmazsa başka polikliniklere yönlendirilir. Yeni hasta kaydı senaryosunda alternatif akış hastanın eksik ya da hatalı bilgi vermesidir: görevli eksikliği fark edip hastayla iletişime geçer, ulaşılamazsa kayıt yapılamaz. İzlenebilirlik tablosu randevu alma ve hasta kaydını hasta ile kayıt görevlisine, muayene, tedavi planı ve reçeteyi hasta ile doktora, ödeme ve sigorta sorgusunu veznedar ile hastaya bağlar.

### 6.3 Durum diyagramı

Doktor muayenesinin durum diyagramı (ekrandan, 01:45:00):

```text
(başlangıç)
  -- Doktor, randevu sistemine giriş yapar -->
[Sisteme giriş sağlandı]
  -- Hastanın bilgilerine erişim sağlanır -->
[Doktor, hastanın tıbbi geçmişini, önceki muayene kayıtlarını ve mevcut şikayetlerini tespit eder]
  -- Doktor, hastayı muayene eder -->
[Doktor, ilaca ihtiyaç olup olmadığını değerlendirir]
  -- Hastanın ilaç kullanmaya ihtiyacı yoktur --> [Doktor hasta için reçete oluşturmaz]
        -- Doktor, hastayı bilgilendirir -->
  -- Hastanın tedavisi için ilaç kullanması gerekmektedir --> [Doktor hastaya gerekli ilaçların reçetesini oluşturur]
        -- Doktor, hastayı reçete için bilgilendirir -->
[Doktor, hastayı tanı ve önerilen tedavi hakkında bilgilendirdi]
  -- Doktor sistemden çıkış yapar -->
(bitiş)
```

Ödeme işlemi durum diyagramı benzer biçimdedir: veznedar giriş yapar, hastanın bilgilerine ve ödeme yöntemine erişir, nakit ya da kredi kartına göre ödenecek tutarı hesaplar, tutarı bildirir, ödemeyi alıp fatura oluşturur ve çıkış yapar.

### 6.4 Sınıf ve ER diyagramı

Sınıf diyagramında İnsan sınıfından Hasta ve Çalışan, Çalışan'dan Kayıt Görevlisi ve Doktor kalıtım alır. Kayıt görevlisi ile hasta arasında bire çok ilişki vardır, çünkü bir görevli birden çok hastayı kaydeder. Randevu ile reçete, randevu ile hasta ve randevu ile doktor arasında bire bir ilişki konmuştur. Poliklinik randevu listesini, poliklinik klinikleri, klinik de doktorları bire çok ilişkiyle tutar. Sıralama diyagramında kayıt görevlisi çalışan kimliğiyle giriş yapar; giriş başarılıysa "kayıt yap" fonksiyonu hastanın kurucusunu (*constructor*) çalıştırır, başarısızsa "giriş başarısız" döner.

Veritabanı tasarımındaki ER diyagramında kalıtım yine gösterilir ve birincil anahtarlar altı çizili yazılır. Kayıt görevlisi ile hasta arasındaki bire n ilişkide hasta tarafında tam katılım (*total participation*) vardır: kayıt görevlisince kaydedilmemiş bir hasta olamaz.

Uygulamada iki modül kodlanmıştır: hasta kaydı (ad, soyad, kimlik numarası, telefon, yaş) ve randevu. Randevu ekranında poliklinik seçilince o poliklinikteki doktorlar veritabanından listelenir; her doktor yarım saatlik randevularla çalışır ve iki günlük randevu verilir; alınan bir saat listeden kalkar, böylece aynı saat ikinci kez verilemez.

Birim testinde hasta kaydı denetlenmiştir: ad, soyad, kimlik numarası, telefon ve yaş eksiksiz girildiğinde dönüş değeri 1, kimlik alanı boş bırakıldığında 0 beklenir; iki test de `assertEquals` ile doğru sonucu vermiştir.

## 7. Poliklinik sistemi (4): riske göre tasarım ve takvimli randevu

### 7.1 Proje alan tanımı ve kabuller

Yedinci grup poliklinik sistemini dört temel özellik üzerine kurmuştur: randevu yönetimi, hasta kayıt ve takibi, doktor planlama, muayene işlemleri ve ödeme. Hasta kayıt görevlisi aracılığıyla bir gün ve saat seçerek randevu alır; doktor eksikliği ya da saatin dolu olması durumunda alternatif öneriler sunulur. Doktor kendi takvimini, hastaların geçmiş muayenelerini ve hangi saatte kiminle randevusu olduğunu görür. Ödemede sigorta türüne ve ödeme yöntemine göre farklı fiyat uygulanır.

Kabuller: başlangıçta dört klinik (göz, üroloji, psikiyatri, ortopedi) vardır, yeni klinik ve doktor bir yönetici (admin) tarafından eklenir; her klinikte en az bir doktor bulunur; muayene süresi 30 dakikadır; poliklinik rezervasyonla hizmet verir; hasta kayıtlı değilse kayıt ekranına yönlendirilir; uygun doktor yoksa alternatif tarih önerilir; doktor rapor ve reçete verebilir ve bunlar yazdırılabilir.

Gantt diyagramı beş başlıktadır: tanımlama ve ekip kurma, analiz (gereksinimler, kaynaklar, teknoloji seçimi), tasarım (arayüz ve veritabanı), uygulama (altyapı, ana özellikler, ek özellikler, kod gözden geçirme ve düzeltme) ve test (birim, sistem, entegrasyon testleri) ile teslim. Arayüz için ekibin ortak bildiği Java Swing (JFrame), veritabanı için PostgreSQL seçilmiştir.

### 7.2 Riskler ve tasarıma etkisi

Bu grubun risk tablosu, risklerin doğrudan tasarım kararlarına nasıl dönüştüğünü gösterir:

- SQL enjeksiyonu: veritabanıyla çalışan bir uygulamanın en büyük risklerinden biridir; biri uygulama üzerinden tüm verileri silebilir. Önlem olarak hazır deyim (*prepared statement*) kullanılmıştır.
- Randevu çakışması (olasılık orta): aynı saatte bir doktora birden fazla randevu verilmesi ciddi karışıklık yaratır. Önlem: randevu onaylanmadan önce bir denetim yapılır.
- Geçmiş tarihe randevu alınması: hasta randevusunu göremeyebilir ya da başka gün aldığını sanabilir. Önlem: randevu alanında geçmiş günler farklı renkte ve seçilemez gösterilir.

> **Ek bilgi (derste anlatılmadı):** Hazır deyimde SQL komutunun iskeleti (ör. `SELECT ... WHERE tc = ?`) veritabanına önceden gönderilir, kullanıcı girdisi ise ayrı bir parametre olarak bağlanır. Böylece girdi hiçbir zaman komutun bir parçası olarak yorumlanmaz ve girdiye eklenen tırnak ya da `; DROP TABLE` gibi ifadeler veri olarak kalır. Java'da bu `PreparedStatement` sınıfı ve `setString`, `setInt` gibi yöntemlerle yapılır.

### 7.3 Kullanım durumu diyagramı ve senaryolar

Kullanım durumu diyagramı (ekrandan, 02:10:00):

| Aktör | Kullanım durumları |
|---|---|
| Kayıt Memuru | Rezervasyon Oluştur, Ödeme Al |
| Hasta | Randevu Talebi Oluştur, Muayene Ol, Ödeme Yap |
| Doktor | Muayene Et |
| Sistem Yöneticisi | Sisteme Yeni Doktor Ekle, Polikliniğe Yeni Klinik Ekle |

Diyagramda "Rezervasyon Oluştur" ile "Randevu Talebi Oluştur", "Ödeme Al" ile "Ödeme Yap" ve "Muayene Ol" ile "Muayene Et" çift yönlü oklarla birbirine bağlanmıştır. Sistem yöneticisinin ayrı bir kullanıcı olması bilinçli bir tasarım kararıdır: kayıt görevlisinin sisteme doktor ya da klinik ekleyebilmesinin art niyetli birinin elinde ciddi güvenlik açığı yaratabileceği düşünülmüştür.

> **Ek bilgi (derste anlatılmadı):** Standart UML kullanım durumu diyagramında aktör ile kullanım durumu düz bir ilişkilendirme çizgisiyle bağlanır; kullanım durumları arasında yalnız `<<include>>`, `<<extend>>` ve genelleme ilişkileri bulunur. İki kullanım durumu arasındaki çift yönlü kalın oklar standart bir gösterim değildir. Aynı etkileşimi (ör. ödeme) iki aktör birlikte yürütüyorsa, genellikle tek bir kullanım durumu iki aktöre birden bağlanır.

Örnek senaryolar: hasta ve randevu rezervasyonu (aktörler hasta ve kayıt memuru; memur istenen klinik ve tarih için doktorların uygunluğunu denetler, uygunsa randevu oluşturur, değilse alternatif tarih önerir, hasta kabul ederse bilgileri sisteme girer) ve hasta muayenesi (aktörler doktor ve hasta; doktor hastanın bilgilerine erişir, muayeneyi yapıp kaydı teşhis, tedavi ve ek notlarla günceller, rapor ya da reçete düzenleyebilir).

### 7.4 Sınıf diyagramı ve akış

Sınıf diyagramında hasta sınıfı kimlik, ad, soyad, cinsiyet, doğum tarihi, telefon, adres ve sosyal güvenlik numarası tutar. Ödeme bilgisi sınıfı hastayla bire çok ilişkidedir, çünkü bir hasta birden çok kez muayene olup birden çok ödeme yapabilir; ödemenin kimliği, hastanın kimliği, tarihi, toplam tutarı ve ödeme tipi tutulur. Randevu bilgisi sınıfı randevu, hasta ve doktor kimliklerini, tarih-saati ve durumu; muayene bilgisi sınıfı muayene, hasta ve doktor kimliklerini, tarih-saati ve doktorun notlarını tutar. Doktor sınıfı doktorun kimliği, adı, soyadı ve klinik kimliğini içerir ve doktor girişi ile kliniklerle ilişkilidir.

Akış diyagramı parçalar halinde anlatılmıştır: yönetici paneli poliklinik ve doktor kaydını veritabanına yazar; doktor o günün randevularını alır ve muayene ettiği hastanın bilgilerini `GetPatientExamination` ile görür; kayıt görevlisi kimlik numarasıyla `CheckPatientID` çağırır, hasta kayıtlı değilse önce kaydeder, sonra doktor seçim ekranı ve takvim açılır; `GetAppointment` seçilen günün dolu ve boş randevularını getirir, `InsertAppointment` ve `DeleteAppointment` randevu ekler ve siler; ödemede tamamlanmış ve ödenmemiş muayeneler gösterilir, ödeme yapılınca `UpdateStatus` ve `InsertPaymentInfo` çalışır.

### 7.5 Demo ve testler

Demoda üç kullanıcı tipi gösterilmiştir. Yönetici yeni poliklinik ekler ve bir polikliniğe doktor atar; her doktorun kendine özgü kullanıcı adı ve rastgele karakterlerden oluşan şifresi vardır. Kayıt personeli randevu ve ödeme işlemlerini yönetir: kimlik numarası sorgulanır, kayıt yoksa hasta kaydedilir; takvimde bugünden önceki günler ve hafta sonları seçilemez; seçilen saat kırmızıyla dolu işaretlenir; başka bir hastaya ait randevu iptal edilemez. Doktor ekranında o günün hastaları yaş, cinsiyet ve adlarıyla listelenir, hastanın geçmiş muayene, reçete ve tedavileri görülür. Ödeme ekranında sigortaya ve ödeme yöntemine göre toplam tutar gösterilir, ödenen muayene listeden kalkar.

Değerlendirmede giriş ekranıyla ilgili bir öneri yapılmıştır:

> **Hocanın vurgusu:** Tüm kullanıcı türleri için tek ve karışık bir giriş ekranı yerine, her kullanıcı türüne ayrı giriş akışı daha kullanışlı olurdu.

Kod gösteriminde doktorun günlük hastalarını getiren fonksiyonun, veritabanı işlemleri sınıfından çağrıldığı ve hasta ile randevu bilgilerini birleştiren bir SQL sorgusuyla o günün hastalarını bir liste olarak döndürdüğü anlatılmıştır. Sekiz birim testi vardır (her üyeden ikişer). Örneğin bir test doktor oluşturup sistemde olup olmadığını denetler ve sonra oluşturulan doktorları siler; başka testler yeni klinik ve yeni hasta ekleyip doğrulama ile denetler, ardından eklenen kaydı kaldırır.

## 8. Poliklinik sistemi (5): çokluklar, paralel akış, ödeme durumları ve PDF üretimi

### 8.1 Kabuller ve kullanım durumu

Sekizinci grubun sistemi de çok klinikli bir yapıyla (göz, üroloji, ortopedi, psikiyatri) başlar ve yeni klinik eklenebilir. Dikkat edilen noktalar veri güvenliği ve gizliliği (hastane verileri hassastır), kullanıcı dostu arayüz (sistem çok farklı yaş ve beceri düzeyindeki kullanıcılara hitap eder), uyumluluk ve entegrasyon, yasal uyum ve yoğun veri trafiğini kaldırabilecek performanstır. Risk tablosunda yazılım kütüphanelerinin güncel olmaması (düşük olasılık; gecikme ya da saldırıya yol açabilir) ve test aşamasında sorun yaşanması (orta olasılık) yer alır.

Kullanım durumu diyagramında altı aktör vardır: hasta (randevu alma, ücret yatırma, tedavi bilgilerini görme), hekim (hasta bilgilerini görme, tedavi girişi, randevuları görme), memur (rezervasyon oluşturma), kayıt görevlisi (hasta kaydı), veznedar (ödeme) ve sistem yöneticisi. Doktor ekleme senaryosunda birincil aktör sistem yöneticisidir; ön koşullar yöneticinin giriş yapması ve doktorun poliklinikle anlaşmış olmasıdır; ana senaryoda yönetici yeni hekimin ad, soyad, kimlik numarası, iletişim bilgileri ve uzmanlık alanını girer. Bu senaryoda alternatif akış yoktur.

### 8.2 Sınıf diyagramı

Sınıf diyagramı (ekrandan, 02:35:00):

| Sınıf | Nitelikler |
|---|---|
| Rezervasyon | - doktor: Doktor, - hasta: Hasta, - tarih: Date |
| Muayene | - tanı: String, - tedavi: String, - tarih: Date |
| Hasta | - boy: int, - kilo: int, - sigaraKullanimi: boolean |
| KişiselBilgiler | - tcKimlikNo: String, - isim: String, - soyisim: String, - telefonNumarasi: String |
| Çalışan | - kisiselBilgiler: KişiselBilgiler, - sifre: String |
| Doktor, SistemYöneticisi, Görevli, KayıtGörevlisi, Veznedar | Çalışan'ın alt sınıfları |
| Klinik | - isim: String, - muayeneUcreti: int |

İlişkiler ve çokluklar:

- Rezervasyon (1) -> Muayene (0..1): hasta randevuya gelirse muayenesi olur, gelmezse olmaz.
- Hasta (1) -> Rezervasyon (0..*): bir hasta çok rezervasyon yapabilir.
- Doktor (1) -> Rezervasyon (0..*): bir doktorun çok rezervasyonu olabilir.
- Hasta (1) -> KişiselBilgiler (1) ve Çalışan (1) -> KişiselBilgiler (1).
- Doktor (0..*) -> Klinik (1): bir doktor bir kliniğe bağlıdır, bir klinikte hiç ya da çok doktor olabilir.
- Doktor, SistemYöneticisi, Görevli, KayıtGörevlisi ve Veznedar, Çalışan'dan kalıtım alır (içi boş üçgen okla).

Bu diyagram, Bölüm 3.4'teki uyarıda istenen öğeleri içerir: görünürlük (`-` private), çokluklar ve kalıtım gösterimi.

### 8.3 Sıralama, etkinlik ve durum diyagramları

Doktor işlemleri sıralama diyagramında doktor ekrana gider ve rezervasyonları listeler; ekran veritabanından "tüm rezervasyonları getir" yöntemiyle listeyi alıp doktora gösterir. Doktor hastanın boy, kilo ve sigara kullanımı bilgilerini düzenleyebilir, tanı ve tedaviyi girer, rezervasyon aracılığıyla muayeneye erişip onay alır ve muayene tamamlanır.

Doktor muayene işleminin etkinlik diyagramında doktor sistemi başlatır ve giriş bilgilerini girer; şifre yanlışsa doğru olana kadar tekrar girer; doğruysa o günün randevularını listeler. Ardından bir paralel akış vardır: doktor tanı koyar, tedavi bilgilerini sisteme girer, gerekirse rapor verir ve işlem tamamlanır.

Muayene ücreti ödemesinin durum diyagramı:

```text
[Rezervasyon yapıldı] -> [Ödenmedi]
[Ödenmedi] -- hasta muayene olur --> [İşlemde]
[İşlemde] -- ücret ödenir --> [Ödendi] -> (işlem başarıyla sonlanır)
[Ödenmedi] -- iptal --> [İptal edildi]
[İptal edildi] -- randevu yeniden alınır --> [Ödenmedi]
[İptal edildi] -- işlem yapılmaz --> (muayene ücreti çıkmaz)
```

### 8.4 Demo: rol tabanlı ekranlar ve PDF üretimi

Sistemde beş tür çalışan vardır: sistem yöneticisi, kayıt görevlisi, hastaya randevu veren memur, doktor ve veznedar; herkes kimlik numarasıyla giriş yapar. Sistem yöneticisi çalışan ekler, düzenler, siler ve klinik ile muayene ücretini tanımlar. Kayıt görevlisi hastayı kaydeder, düzenler, siler ve kimlik numarası ya da telefona göre filtreler; görevli hastanın istediği klinikteki doktordan belirli bir tarihe 30 dakikalık seanslardan birini seçerek rezervasyon yapar; alınan seans başkası tarafından alınamaz. Demoda doktor ekranının yalnız o günün randevularını listelediği, bu yüzden ertesi güne alınan randevunun görünmediği fark edilmiştir.

Doktor reçete ya da istirahat raporu yazdırdığında bir PDF oluşturulur. Kodda `generateAndPrintPdf` yöntemi bir seçenek parametresi alır: 0 gelirse reçete, 1 gelirse istirahat raporu üretilir. Rapor içeriği, hastanın kimliği ve kimlik numarası parametre olarak verilir; doktor bilgisi ekran nesnesinde zaten tutulduğu için ayrıca aktarılmaz. PDF üretimi için hazır bir kütüphane kullanılmıştır.

Dört birim testi vardır: yeni hasta ekleyip doğru eklendiğini denetleme; veznedar ekranında sosyal sigorta sunucusundan dönen bilgiye göre indirimli fiyatın doğru hesaplandığını denetleme; çalışan şifresi güncellemesinin veritabanına gerçekten yazıldığını denetleme (sonra geri alınır); yanlış kullanıcı adı ve şifreyle girişin reddedildiğini denetleme. Sigorta sunucusu basit bir karma (*hash*) fonksiyonuyla hastaya A, B ya da C tipi sigorta döndüren bir benzetimdir; indirim fonksiyonu bu tipe göre fiyatın bir yüzdesini uygular (örnekte fiyatın %80'i ödenir, %20 indirim).

## 9. El sanatları kurs programı (1): include/extend, dinamik filtreleme ve kademeli silme testi

### 9.1 Kabul ve kısıtlar, risk tablosu

Dokuzuncu grubun sistemi, el sanatları kurslarını yönetmek ve kursiyer işlemlerini sistemleştirmek içindir. Kabul ve kısıtlar şunlardır: yalnız personel giriş yapar (e-posta ve şifreyle); bir kursta ahşap boyama, kumaş boyama gibi farklı el sanatları bulunabilir; öğretmen ve kursiyer kayıtları güvenle saklanır; kursiyerin katıldığı kurslar kurstan sonra da saklanır; personel e-posta ile kişileri arayıp bilgilerini görüntüler ve günceller; öğretmenler için hafta içi ve hafta sonu farklı ücret modeli desteklenir; sistem maliyet hesaplaması ve dinamik fiyatlandırma yapar (kurs ücreti öğretmen ücreti, malzeme maliyeti ve diğer giderlerin toplamıdır); uygulama Windows'ta çalışır; tüm işlevler test edilir, arayüz erişilebilirlik ve performans testlerinden geçer; veri kaybına izin verilmez.

Gantt diyagramında yaklaşık iki buçuk haftalık başlangıç (ön araştırma ve görev dağılımı), iki haftalık ihtiyaç analizi ve planlama, iki haftalık sistem tasarımı, iki haftalık geliştirme ve son bir haftalık test ve raporlama vardır. Risk tablosu: teknolojik uyum sorunları (etki yüksek, olasılık orta; önlem kullanılacak veritabanı ve dillerin önceden araştırılması), zaman aşımı (etki yüksek, olasılık orta; önlem modüler geliştirme), yasal uyumluluk (etki ve olasılık düşük; kullanıcı bilgilerini mevzuata uygun tutma), personel eksikliği (orta; kaynak yönetimi ve gerekirse dış kaynak kullanımı).

### 9.2 Kullanım durumu diyagramı ve include/extend

Genel kullanım şeması diyagramı (ekrandan, 02:55:00):

- Personel: Kullanıcı Kaydı, Kişi Sorgulama, Kurs Ekleme, Kursa Kayıt
- Öğretmen: Maaş, Kursa Kayıt
- Kursiyer: Ödeme, Kursa Kayıt
- Kurs Ekleme `<<include>>` El Sanatları
- Boyama, Vitray, Tahta Oymacılık ve Kumaş Boyama, El Sanatları'nı `<<extend>>` ile genişletir
- Maliyet Hesaplama, Kurs Ekleme'yi `<<extend>>` ile genişletir
- Maaş `<<include>>` Tarih
- Nakit ve Kredi Kartı, Ödeme'yi `<<extend>>` ile genişletir

Sunan öğrenci, maliyet hesaplama ile kurs ekleme arasındaki ilişkiyi yanlış kurduğunu kendisi belirtmiştir: kurs ekleme her zaman maliyet hesaplamayı içerdiği için bu ilişki ters yönde ve `<<include>>` olmalıdır. Öğretmenin maaş bilgisi, hafta içi ya da hafta sonu olmasına göre değiştiği için tarihi içerir.

> **Ek bilgi (derste anlatılmadı):** `<<include>>` ilişkisinde ok temel kullanım durumundan dahil edilene doğru çizilir ve dahil edilen davranış her çalıştırmada zorunlu olarak yürütülür. `<<extend>>` ilişkisinde ok genişletenden temel kullanım duruma doğrudur; genişleten davranış yalnız belirli bir koşul (genişleme noktası) sağlandığında eklenir. Bu yüzden "kurs eklenirken maliyet her zaman hesaplanır" bilgisi Kurs Ekleme `<<include>>` Maliyet Hesaplama olarak modellenir; ödeme yönteminin nakit ya da kredi kartı olması ise koşula bağlı seçenekler olduğu için `<<extend>>` ile gösterilebilir.

### 9.3 Senaryolar ve diyagramlar

Dört senaryo yazılmıştır: yeni çalışan kaydı, kurs programı hazırlama, yeni kursiyer kaydı ve kurs satışı. Yeni çalışan kaydında birincil aktör personeldir; ön koşul personelin giriş yapmış olması, son koşul çalışanın kaydedilmesidir. Ana senaryoda personel çalışana form verir, çalışan formu doldurup teslim eder, personel öğretmenler sekmesinde "yeni çalışan" butonuna basar, bilgileri girer, öğretmense maaşını belirler ve onaylar. Sıralama diyagramında personel, sistem ve çalışan sınıfları arasında giriş, bilgi alma ve kaydetme mesajları vardır.

Kurs programı hazırlamada personel kurslar sekmesini açar, "kurs ekle" ile atölyeleri seçer, hafta içi/hafta sonu ve tarih aralığını seçer, bu tarihlere uyan öğretmenler listelenir, öğretmen seçilince sistem fiyatı hesaplar ve onayla kurs veritabanına kaydedilir. Bu senaryonun durum diyagramında her geri dönüş oku bir alternatif senaryodur: uygun tarih yoksa ders seçimine, uygun öğretmen yoksa tarih seçimine dönülür; öğretmen seçimi başarılıysa kurs kaydedilir. Yeni kursiyer kaydının etkinlik diyagramında teslim edilen belgeler okların üstüne yazılmıştır. Kurs satışının etkinlik diyagramında, uygun kurs bulunamadığı alternatif senaryo bir kutu içinde gösterilmiş, kullanıcının kayıtlı olmadığı alternatif senaryo ayrı bir alt bölümde modellenmiştir.

### 9.4 Demo ve kademeli silme testi

Uygulamada öğrenci, öğretmen, personel ve kurs için ayrı sekmeler vardır (ekrandan, 03:05:00). Yeni öğretmen eklenirken hafta içi ve hafta sonu ücreti, verebileceği dersler ve çalışabileceği tarihler girilir; öğretmenin önceki dersleri takvimde kalın rakamlarla görünür. Bir öğrenciye kurs atanırken listelenen kurslar öğrencinin zaten aldığı kursların tarih aralığına göre dinamik olarak filtrelenir: tarihi çakışan kurslar listede görünmez. Boş ya da yanlış alan varsa "lütfen tüm alanları doldurunuz" uyarısı verilir.

Dört birim testi vardır: kullanıcı, öğretmen ve kurs için ekleme ve silme. Son test kademeli silmeyi (*cascading delete*) doğrular: öğretmen ile kursu bağlayan ara tablo `ON DELETE CASCADE` ile tanımlıdır. Temel tablodan bir satır silindiğinde etkilenen satır sayısı 1 beklenir; ardından ara tablodan aynı ilişkiyi silmeye çalışınca etkilenen satır sayısı 0 beklenir, çünkü satır kademeli silmeyle zaten silinmiştir. Dört test de başarılı olmuştur.

## 10. El sanatları kurs programı (2): tek kişilik proje ve tasarımdan sapma

Onuncu sunum aynı konuyu tek kişi olarak geliştiren bir öğrenciye aittir. Kabul ve kısıtlar rapora şöyle yazılmıştır (ekrandan, 03:15:00):

- Sistem, çeşitli el sanatları kurslarını ve bu kursları verecek öğretmenlerin kayıtlarını tutabilmelidir.
- Her kursiyer ve öğretmen için ad, iletişim bilgileri (ev ve cep telefonu, adres, e-mail), çalışma saatleri ve verebileceği derslerin detayları veritabanında saklanmalıdır.
- Personel, sistem üzerinden belirli el sanatlarının ve hafta içi/hafta sonu seçeneklerinin yer aldığı kurs programları hazırlayabilmelidir.
- Kursiyerler, sisteme belirli el sanatlarını, uygun zamanı (hafta içi/hafta sonu) ve ödeyebilecekleri bütçeyi girdikten sonra, sistem tarafından uygun kurslar listelenmelidir.
- Yapılan satışın bilgileri (kursiyer, seçilen kurs, ödenen miktar, tarih) sisteme kaydedilmelidir.
- Kullanıcılar, kolaylıkla kurs programlarına göz atabilmeli, öğretmenlerin ve kursiyerlerin bilgilerini sorgulayabilmelidir.
- Tüm kişisel ve mali bilgiler güvenli bir şekilde saklanmalı ve yalnızca yetkilendirilmiş personel tarafından erişilebilir olmalıdır.

Risk tablosunda öğretmen veya kursiyer bilgi kaybı (olasılık orta, etki yüksek; veri yedekleme ve düzenli yedek), yazılım hataları (olasılık yüksek, etki orta; sürekli test), veritabanı sorunları (olasılık ve etki yüksek; yedek veritabanı, bakım ve izleme, otomatik geri yükleme) ve arayüzün verimsiz kullanımı (olasılık orta, etki düşük; kullanıcı deneyimi testleri ve geri bildirim) vardır.

Kullanım durumu diyagramında iki aktör vardır: kursiyer (giriş, kursları görme, kişisel bilgileri güncelleme, profil görme, kursa kaydolma) ve öğretmen (aynı işlevler ve ek olarak kurs oluşturma). Kurs oluşturma senaryosunun alternatif akışları ana senaryodaki adım numaralarıyla verilmiştir: 4. adımda öğretmen gerekli bilgileri girmeyi unutursa sistem uyarı mesajı gösterir ve eksik bilgilerin doldurulmasını ister; 7. adımda veritabanına kayıt sırasında hata olursa sistem hata mesajı gösterir ve kursun oluşturulmadığını bildirir; 8. adımda öğretmen onay mesajından sonra yeni kursun ayrıntılarını görüntüleyebilir.

Öğrenci, zaman yetmediği için kodda sınıf diyagramından saptığını açıkça belirtmiştir: diyagramda tek bir kullanıcı sınıfı varken kodda öğrenci ve öğretmen ayrı sınıflar olarak yazılmıştır. Veritabanında kurs tablosu (ad, açıklama, öğretmen kimliği, başlangıç ve bitiş tarihi, el sanatı kimliği), el sanatı türlerini tutan bir tablo ve kayıt tablosu (öğrenci kimliği, kurs kimliği, kayıt tarihi ve ödenen tutar) vardır. Sıralama diyagramı kullanıcı, sistem ve veritabanı arasındaki kayıt, giriş, kurs inceleme ve kurs oluşturma mesajlarını gösterir; durum diyagramı kursları görüntülemeyi modeller (giriş başarılıysa ana sayfa, kurs varsa liste, yoksa "mevcut kurs yok" uyarısı). Bu sunumda birim testi yoktur ve öğrencinin geçmiş kurslarını görme, öğretmenin kayıtlı öğrencileri görmesi gibi işlevler eksik kalmıştır.

## 11. OSGB etkinlik sistemi (2): web mimarisi, enum tabanlı model ve API testleri

### 11.1 Proje tanımı ve kabuller

Son grup OSGB konusunu bir web uygulaması olarak geliştirmiştir. Sistemden beklenen, OSGB firmalarının ve yürütücü firmaların ihtiyaçlarına hızlı yanıt vermesidir. Ana özellikler: personel yönetimi (her etkinliğe en az bir işyeri hekimi ve iş güvenliği uzmanı atanır), randevu sistemi, müşteri bazında raporlama ve finansal işlemler (OSGB analistleri yürütücü firma için fiyat belirler). Kabul ve kısıtlar: bir yönetici etkinlikleri düzenleyip atamaları yönetir; sistemde firma, yönetici, güvenlik uzmanı, doktor ve asistan gibi rollere sahip kullanıcılar vardır; sekiz sabit etkinlik türü tanımlıdır ve bunların dışına çıkılamaz; uzmanın belirlediği ücret uygulamada rastgele üretilerek benzetilmiştir; atamalar yalnız yönetici panelinden yapılır.

### 11.2 Risk tablosu

- Görevlilere yanlış etkinlik atanması: olasılığı düşük ama etkisi çok büyük. Önlem: tüm atamalar yönetici tarafından denetlenerek yapılır.
- Diğer kullanıcıların yönetici paneline erişmesi: bir giriş sistemi kurulmuştur.
- Randevuların yanlış tarihte ya da yanlış doktora atanması: etkisi yalnız o randevuyu alanı ilgilendirir, ama yine de randevu, kullanıcı ve randevuyu veren doktor onayladıktan sonra kesinleşir.
- Dışarıdan alınan değerlendirmeler: önce yönetici onayından geçer.

### 11.3 Kullanım senaryosu ve diyagramlar

Randevu alma senaryosunda birincil aktör OSGB sisteminden denetim isteyen firma temsilcisidir; ikincil aktörler OSGB firması ile işyeri hekimi ve güvenlik uzmanıdır. Ön koşullar firmanın sisteme kayıtlı olması ve hekim ile uzmanın istenen saatte müsait olmasıdır. Ana akış: temsilci giriş yapar (yapamazsa alternatif akışta kullanıcı adı/şifre yanlış ya da kayıt yok bildirimi verilir ve doğru giriş istenir), randevu sayfasında sekiz etkinlikten birini seçer, saat ve tarih aralığını seçer, hekim veya uzmanın uygunluğu denetlenir, uygunsa iki taraftan onay istenir, randevu planlanır, ücret firmaya bildirilir, ücret ödenince randevu oluşturulur ve analist onaylar. Son koşul olarak iki tarafa bildirim gider ve veritabanı kaydı tutar.

Nesneye dayalı modelde bir kullanıcı sınıfı, bildirimleri tutan bir bildirim (*notification*) sınıfı ve etkinlik (*event*) sınıfı vardır. Kullanıcıların fonksiyonları ve parametreleri aynı olduğu için roller ayrı sınıflar yerine bir enum ile tutulmuştur; etkinlik türleri de enumdur; randevunun onaylandı mı, reddedildi mi ya da ücret ödemesi mi bekleniyor olduğu bildirim içindeki bir durum (*status*) enumuyla izlenir.

Yöneticinin rapor görüntüleme etkinlik diyagramı (ekrandan, 03:35:00):

```text
(başlangıç)
-> [Admin sisteme giriş isteği yapar]
-> [Sistem tarafından kontrol yapılır]
-> <Şifre ve mail kontrolü yapılır>
     -- Şifre veya mail yanlış --> [Admin sisteme giriş isteği yapar] (başa dönülür)
     -- doğru --> [Şifre ve mail doğru girildi]
-> [Admin kendi ekranından report butonuna tıklar]
-> [Raporlar bilgisayara iner ve admine rapor sayfası açılır]
-> [Tüm statülerdeki randevular durum ve bilgileri ile birlikte görüntülenir]
-> (bitiş)
```

Yöneticinin randevu talepleri için ücret onayı sıralama diyagramında aktörler yönetici, sistem, OSGB personeli ve firmadır. Giriş doğruysa akış devam eder, yanlışsa yeniden giriş istenir. Sistem OSGB personelinden hizmet bedeli belirlemesini ister, personel bedeli girer. Sonra koşullu bloklar (*if*) gelir: yönetici bedeli kabul ederse firmaya randevu ve ücret bilgisi gönderilir; firma onaylayıp öderse yöneticiye randevu bilgisi gelir, kabul etmezse "onaylanmadı" bilgisi gelir; yönetici bedeli reddederse işlem sonlanır.

> **Ek bilgi (derste anlatılmadı):** UML sıralama diyagramında koşula bağlı mesaj grupları birleşik parçalarla (*combined fragment*) gösterilir: tek koşul için `opt`, birbirini dışlayan seçenekler için `alt` (her seçenek köşeli parantez içinde bir korumayla, ör. `[bedel kabul edildi]`), tekrar için `loop`. Sunumdaki "if" blokları bu `alt` ve `opt` parçalarına karşılık gelir.

### 11.4 Mimari, rapor üretimi ve API testleri

Sistem istemci-sunucu mimarisindedir: sunucu Node.js üzerinde Express ile, istemci Angular ile yazılmış, veritabanı olarak MongoDB kullanılmıştır; istemci 4200, sunucu 4000 numaralı portta çalışır. Giriş ve kayıt ekranlarında doğrulamalar (*validation*) vardır. Yönetici profilinde gelen randevu talepleri firma, etkinlik, durum ve fiyat sütunlarıyla listelenir ve "Approve"/"Reject" ile onaylanır ya da reddedilir (ekrandan, 03:40:00). Yönetici etkinlik ekleyebilir, firma kendi randevularını ve durumlarını görür.

Rapor üretme kodu şöyle çalışır: önce tüm bildirimler getirilir, çünkü raporlanacak olan onlardır. Her bildirim için kullanıcı, etkinlik ve katılımcı bilgileri gerekir; her kayıt için tekrar tekrar MongoDB'ye gitmemek amacıyla bilgiler önce önbellekte (*cache*) aranır, yoksa veritabanından alınır. Bilgiler `map` ile işlenip bir listeye eklenir ve sonuç CSV dosyası olarak dışa aktarılır.

Birim testleri sunucu tarafındadır. Her model için uç noktalar sırayla test edilir: ekleme (POST), tek kayıt ve tüm kayıtları getirme (GET), güncelleme (PUT) ve en sonda silme (DELETE). Silme işlemleri en sona konmuştur ki testten sonra veritabanında test verisi kalmasın. Rol bazlı kayıt getirme gibi işlevler de test edilmiştir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:25:49): Diyagramlarınızda olup yazılımda tasarlamadığınız, uygulamaya geçirmediğiniz neler vardı?

> **Cevap (derste verilen):** Grup, kısıtların ve tabloların tamamını veritabanında oluşturduğunu, ancak Java koduna geçiremediğini söylemiştir: veritabanında paket başına en az iki kurs denetimi, hafta sonu fiyatını 1,5 katına çıkaran fonksiyon ve tetikleyici, paket başına en çok 20 kişi denetimi vardır; uygulamada ise yalnız giriş, kayıt ve iki tablonun listelenmesi bulunmaktadır.

**Soru 2** (derste sözlü, 00:45:49): Sınıf diyagramınızda ne eksik?

> **Cevap (derste verilen):** Sınıflar arasındaki ilişkilerin türü (ilişkilendirme vb.) ve çoklukları (bire bir, bire çok) yazılmamış; nitelik ve yöntemlerin private/public görünürlüğü `+`/`-` gösterimiyle belirtilmemiştir.

**Soru 3** (derste sözlü, 01:12:41): Ödeme kısmını kod üzerinde gösterebilir misiniz?

> **Cevap (derste verilen):** Önce hastanın borcu olup olmadığı denetlenir ve sonuç geri döndürülür. Borç varsa muayene tablosundan tüm borçlar çekilip ekranda listelenir. Ödeme yapıldığında muayene kaydındaki `paid` değişkeni false'tan true'ya çevrilir.

**Soru 4** (derste sözlü, 01:28:41): Hekim girişindeki uzman ve hekim seçimi verileri nereden alıyor, nereye yazıyor?

> **Cevap (derste verilen):** Açılır listeler (*combo box*), veritabanındaki iş güvenliği uzmanı ve işyeri hekimi tablolarından `SELECT` sorgusuyla doldurulur. Seçimden sonra girilen atama ve tarih yine SQL ile veritabanına aktarılır.

**Soru 5** (derste sözlü, 02:21:14): Doktor ekranı günün hastalarını nereden çekiyor?

> **Cevap (derste verilen):** Veritabanı işlemleri sınıfındaki bir fonksiyon, hasta bilgisi ve randevu bilgisi tablolarından o güne ait hastaların yaşını, cinsiyetini, adını ve soyadını getiren bir SQL sorgusu çalıştırır; sonucu bir liste olarak döndürür ve arayüz bu listeyi gösterir.

**Soru 6** (ekrandan, 02:55:00; sunan öğrencinin kendi düzeltmesi): Kullanım durumu diyagramında "Maliyet Hesaplama, Kurs Ekleme'yi `<<extend>>` ile genişletir" biçiminde gösterilen ilişki doğru mu?

> **Cevap (derste verilen):** Hayır. Kurs ekleme her zaman maliyet hesaplamayı içerdiği için ilişki ters yönde ve `<<include>>` olmalıdır: Kurs Ekleme `<<include>>` Maliyet Hesaplama.

**Soru 7** (derste sözlü, 03:07:42): Personelin öğrenciye kurs atadığı kısım kodda nasıl çalışıyor?

> **Cevap (derste verilen):** "Öğrenci kurs" butonuna tıklanınca bir geri çağırma (*callback*) fonksiyonu çalışır. Bu fonksiyon önce boş ya da yanlış seçilmiş alan olup olmadığını denetler, varsa "lütfen tüm alanları doldurunuz" uyarısı verir. Kurs atamadan önce öğrencinin ve öğretmenin eklenmiş olması gerekir. Listelenen kurslar öğrencinin aldığı kursların tarih aralığına göre filtrelenir, çakışan kurslar gösterilmez.

## Dersin Toparlaması

Bu oturumda dönem boyunca işlenen yazılım mühendisliği adımları, öğrenci projeleri üzerinden uçtan uca görülmüştür. Her proje kabul ve kısıtlar, risk tablosu ve iş zaman çizelgesiyle planlanmış; istekler kullanım durumu diyagramı, kullanım senaryosu metinleri ve izlenebilirlik tablosuyla modellenmiş; tasarım sınıf, sıralama, etkinlik ve durum diyagramlarıyla yapılmış; ardından veritabanı, arayüz, kod ve birim testleriyle gerçekleştirilmiştir. Aynı konunun farklı gruplarca ele alınması, aynı gereksinimin farklı kabullerle (ör. veznedarın ayrı aktör olup olmaması), farklı modellerle (ayrı alt sınıflar ya da rol enumu) ve farklı teknolojilerle (Java Swing, Unity, C# Windows Forms, Node.js/Angular/MongoDB) nasıl gerçekleştirilebileceğini göstermiştir.

Değerlendirmede öne çıkan dersler şunlardır: sınıf diyagramında ilişki türü, çokluk ve görünürlük eksiksiz olmalıdır; `<<include>>` ve `<<extend>>` doğru yönde ve doğru anlamda kullanılmalıdır; tasarlanan her işlevin gerçekleştirmede karşılığı izlenebilmelidir; riskler somut tasarım kararlarına (hazır deyim, çakışma denetimi, geçmiş tarihlerin engellenmesi, yönetici onayı) dönüştürülmelidir; birim testleri birbirinden bağımsız çalışmalı ve test verisini arkasında bırakmamalıdır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
