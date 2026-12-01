# Ders 5 Genişletilmiş Notu: Proje Belgeleri, Analiz Aşaması, Veri Akış Diyagramları, Karar Tabloları ve Veri Sözlüğü

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dönem projesinde beklenen sistem geliştirme belgeleri
- 2. Bilgi sistemi geliştirme yaşam döngüsünün tekrarı
- 3. Proje planlama ve proje yönetimi
- 4. Problem tanımı, bağlam diyagramı ve fizibilite
- 5. Analiz aşamasında bilgi toplama ve SRS
- 6. Analiz modeli ve veri akış diyagramı sembolleri
- 7. Veri akış diyagramı düzeyleri: hasta faturalama örneği
- 8. Veri akış diyagramı kuralları
- 9. Karar tabloları ve karar ağaçları
- 10. Veri sözlüğü
- Örnek Sorular

## 1. Dönem Projesinde Beklenen Sistem Geliştirme Belgeleri

Ders, dönem projesi tanımının üzerinden geçilerek başlıyor. Bu kısım, bir bilgi sistemi geliştirme projesinde hangi belgelerin üretildiğini somut olarak gösterdiği için akademik açıdan da önemlidir.

### 1.1 Projenin amacı ve senaryosu

Projede öğrenciler bir bilgi sisteminin geliştirilme sürecini baştan sona yürütür (ekrandan, 00:15:00). Amaç, bir sistem geliştirme olayındaki olası rollerin (müşteri, proje müdürü, sistem analisti, uygulama geliştirici gibi) ekip içinde paylaşılması, herkesin kendi rolünü üstlenip yürütmesi, bir bilişim sisteminin analiz ve tasarımının yapılması, gerekli anlaşma, analiz ve tasarım belgelerinin hazırlanması ve tasarlanan sistemin müşteriye sunulmasıdır.

Senaryo şöyle kurulur:

- Gerçek bir müşteri bulmak zor olduğu için ekipten biri müşteri rolünü üstlenir. Müşteri, gereksinimleri ya gerçek hayatta çevresindeki benzer sistemlere bakarak ya da internetteki benzer sistemleri araştırarak ekibe aktarır.
- Grup, bilgi sistemi geliştirme sürecindeki diğer rolleri paylaşır.
- Müşteri ve geliştirici taraf gerekli diyalogları yaparak sistemin spesifikasyonunu çıkarır ve anlaşma yapılır. Bu diyaloglar toplantı raporları olarak yazılır.
- Sistem geliştirme belirli aşamalara (milestone) bölünür: her aşamada sistemin hangi duruma ulaşacağı ve bu duruma hangi süre sonunda ulaşılacağı belirlenir.

### 1.2 Yaklaşıma göre belgeler

Sistem geliştirme aşamasında yapılan analiz ve tasarım belgelenir (ekrandan, 00:10:00). Yapısal yaklaşım seçilirse beklenen belgeler aşama aşama şunlardır:

| Aşama | Yapısal yaklaşım | Nesneye yönelik yaklaşım |
|---|---|---|
| Ön inceleme ve fizibilite | Toplantı raporları, ekip yapısı ve organizasyon şeması, Gantt diyagramı | Aynı |
| Analiz | Taslak, 1. düzey ve 2. düzey veri akış diyagramları | Kullanım senaryoları (hiyerarşik use case diyagramları), kavramsal UML sınıf diyagramları |
| Tasarım | Yapı diyagramları, ER diyagramı | Tam UML sınıf diyagramları, sequence diyagramları (ER diyagramı da olabilir) |
| Gerçekleştirme | Fiziksel veri tabanı ve kod | Aynı |
| Test | Müşteri değerlendirmesi | Aynı |

Yani nesneye yönelik yaklaşımda veri akış diyagramlarının yerini hiyerarşik olarak hazırlanmış use case diyagramları, yapı diyagramlarının yerini sequence diyagramları alır. Büyük bir sistemin gerçekleştirilmesi düşünüldüğü için hızlı yazılım geliştirme araçlarından biri kullanılabilir ama bu şart değildir.

Hazırlanan sistem müşteri isteklerine ve diyagramlara uygun olmalı, bu uygunluk gösterilmelidir.

> **Hocanın vurgusu:** Diyagramlar "resim gibi" çizilmez. Bir başkası diyagramı okuduğunda altında ne yattığını anlayabilmeli; diyagram kurallarına ve anlamına uygun çizilmelidir.

Konu önerisinde yalnız konu başlığı değil, sistemin hangi modüllerden oluşacağı da belirtilir; sonuçta bütün modülleriyle çalışan bir sistem beklenir. Ekip üyelerinin de yalnız kendi kısmını değil, arkadaşlarının yaptıklarını ve onların altında yatan kavramları bilmesi beklenir.

**Soru:** Hayal ettiğimiz sistemin bir parçası dış dünyadan veri almak zorunda, ama öğrenci olarak bu verilere (örneğin bankacılık sistemi verilerine) erişemiyoruz. Bu verilerin geldiğini varsayan sanal servisleri kendimiz geliştirebilir miyiz?
**Cevap:** Evet. POS cihazı ya da bir algılayıcı gibi dış kaynakların yerine veriyi sağlıyormuş gibi davranan servisler yazılabilir.

## 2. Bilgi Sistemi Geliştirme Yaşam Döngüsünün Tekrarı

Proje tanımından sonra hoca, iki hafta önce görülen bilgi sistemi geliştirme sürecini hatırlatıyor.

### 2.1 Aşamalar ve örtüşme

Bir bilgi sistemi geliştirme sürecinde sırasıyla proje planlama, analiz, tasarım ve gerçekleştirme aktiviteleri yer alır; kullanıcılara teslimden sonra destek (bakım, maintenance) aşaması sürer. İlk bakışta "plan bitti, gözden geçirilip analize geçildi; analiz bitti, tasarıma geçildi" şeklinde sıralı bir akış vardır. Ancak gerçekte aşamalar örtüşür.

Hocanın gösterdiği şekil bunu özetler (ekrandan, 00:20:00):

```text
Project planning  <>  Additional planning activities
     Analysis  <>  Additional analysis activities
          Design  <>  Additional design activities
               Implementation  <>
                              Support  -->
<> = projenin büyük bileşenlerinin tamamlanması
```

Her aşamanın yanında "ek" aktiviteler vardır: analiz sırasında planla ilgili ek aktiviteler, tasarım sırasında ek analiz aktiviteleri yapılabilir; eklemeler ve geri dönüşler olur.

### 2.2 Süreç modelleri

Bu süreci daha iyi yönetmek için farklı modeller geliştirilmiştir: waterfall (şelale), spiral (sarmal), prototip modeli ve Agile yaklaşımlar (içinde XP ve Scrum). Waterfall modelinde bir süreç bittikten sonra diğeri başlar. Prototip modelinde waterfall'daki adımlar uzun sürdüğü için, analiz ve tasarım aşamasında belirlenenler daha kolay oluşturulan bir yazılım aracıyla modellenir ve bu model müşteriyle birlikte kullanılarak gereksinimler netleştirilir.

Hocanın özetiyle: farklı süreç modellerinde yine bütün işler yapılır; modelleri birbirinden ayıran, aşamaların birbirini nasıl izlediği, kuralları ve içinde risk analizi olup olmadığıdır.

### 2.3 Aşamaların içeriği

**Planlama aşaması:** problemin tanımlanması, projenin fizibilitesinin doğrulanması, proje iş-zaman listesinin oluşturulması, proje ekibinin görevlendirilmesi ve projenin başlatılması.

**Analiz aşaması** (ekrandan, 00:25:00): temel hedef, yeni sistemin işlevsel gereksinimlerini ve bilgi ihtiyaçlarını anlamak ve belgelemektir. Genel olarak "ne?" sorusuna cevap verilir: üzerinde bilgi sistemi geliştireceğimiz sistem nedir? Aktiviteler:

- Bilgi toplama (interview, okuma, gözlem). Görüşme ve gözlem kuralları, açık ve kapalı uçlu sorular ders kitabından incelenmişti.
- Sistem gereksinimlerini tanımlama (raporlar ve diyagramlar). Diyagramlar klasik yolla geliştiriliyorsa veri akış diyagramları, nesneye yönelik geliştiriliyorsa use case diyagramlarıdır.
- Gereksinimleri daha iyi ortaya çıkarmak için prototip oluşturma.
- Gereksinimleri önceliklendirme.
- Alternatif çözümleri üretme ve değerlendirme.
- Önerileri yönetimle gözden geçirme.

**Tasarım aşaması:** çözümün tasarlanmasıdır; henüz gerçekleştirme yapılmaz. Bütün bir bilgi sistemi tasarlandığı için kullanıcı arayüzleri ve veri tabanı tasarlanır, tasarım ayrıntıları için prototip oluşturulur, sistem kontrolleri belirlenir. Analizde "ne?" sorusuna cevap verilirken tasarımda "nasıl?" sorusuna cevap verilir: bu sistem bilgi sistemi haline nasıl getirilecek?

**Gerçekleştirme (implementasyon) aşaması:** bilgi sisteminin oluşturulması, test edilmesi ve kurulmasıdır; bilgi sisteminin gerçek programının yazıldığı aşamadır. Aktiviteler: yazılım bileşenlerinin hazırlanıp birleştirilmesi, doğrulama ve test, veri dönüşümü (eski sistemde var olan sürekli verinin yeni veri tabanı oluşturulduktan sonra oraya aktarılması), eğitim, belgeleme ve sistemin kurulumu. Son iki madde bazen ayrı bir "kurulum (instalasyon)" adımı olarak verilir.

**Destek aşaması:** bilgi sisteminde değişiklik, ekleme, silme gibi işlemler gerektiğinde hata düzeltmeleri, anlam zenginleştirmeleri ya da güncelleme (upgrade) şeklinde bakım yapılır.

## 3. Proje Planlama ve Proje Yönetimi

Proje planlama, proje ekibine görev dağılımı yapılarak ve zaman planı çıkarılarak oluşturulur. Burada proje yöneticisi kavramı öne çıkar (ekrandan, 00:30:00):

- **Proje yöneticisi:** ekibin işleyişinden birinci derecede sorumlu kişidir.
- **Proje yönetimi:** planlanan bir sonuca önceden belirlenmiş takvim ve bütçe içinde ulaşmak için diğer insanları organize etmek ve yönlendirmektir. Proje yöneticisi adımları planlar, zaman yönetimini yapar, organize eder ve yönlendirir.
- **İyi yönetici:** plan yapmayı ve planı uygulamayı bilir, sorunları önceden görür ve sapmalara göre uyarlama yapar.
- **Müşteri (client):** projeyi finanse eden kişi ya da grup.
- **Gözetim komitesi (oversight committee):** projeyi gözden geçiren ve yönlendiren kurul.
- **Kullanıcı (user):** sistemi kullanacak kişi ya da grup.

Ekip yapısı aşamaya göre değişir. Planlama aşamasında daha az kişi çalışır: proje yöneticisi ve yazılımla ilgili temel bilgileri danıştığı uzmanlar. Analiz ve tasarımda müşteri, ekip ve danışmanlarla biraz daha fazla kişi yer alır. Gerçekleştirme aşamasında kod ve veri tabanı tanımları yapıldığı için en fazla kişi çalışır.

Analizle ilgili slaytta projedeki roller de hatırlatıldı. Müşteri gereken bilgiyi basitten ayrıntıya doğru vermeli, gereksiz ayrıntıya boğmamalıdır. Proje lideri işi anlamaya çalışmalıdır. Analist ve tasarımcı gereksinimleri doğru anlamalı ve çözümleri doğru planlamalıdır; aksi halde gerçek hayatın dışında işler ortaya çıkar. Programcı analistlerin tanımlarını yerine getirir, bu yüzden analizdeki hatalar programa da yansır ve proje bambaşka bir yöne gidebilir.

> **Hocanın vurgusu:** Belgeleme çok önemlidir; belgeleme yoksa hiçbir şey yapılmamış sayılabilir.

## 4. Problem Tanımı, Bağlam Diyagramı ve Fizibilite

### 4.1 Problem tanımı: müşteri destek sistemi örneği

Planlama aşamasının ilk işi problemin tanımıdır. Örnekte ihtiyaç bir müşteri destek sistemidir. Tanımda nasıl bir sistem istendiği, sistem gerçekleştirildiğinde işletmeye sağlayacağı faydalar ve sistemin hedefleri (neleri karşılayacağı, hangi yeteneklere sahip olacağı) yazılır. Örnek hedefler:

- Yeni siparişleri sürekli alabilmek için kesintisiz hizmet veren bir sistem olması.
- Sipariş gönderimini koordine edebilmesi.
- Pazar taleplerini tahmin edebilmek için arşiv verisinin bakımının yapılması.

Projelerin raporlarında da benzer açıklamalar beklenir.

### 4.2 Bağlam (context) diyagramı

Müşteri destek sistemi için bir bağlam diyagramı gösterildi. Bu diyagram genel amaçlı bir özet diyagramdır: sistem ortada tek bir şekil olarak çizilir, çevresinde sistemle bilgi alışverişi yapan kişi ya da varlıklar yer alır. Örnekte bunlar banka, müşteri, pazarlama, kredi bürosu, satış, yönetim ve gönderim birimleridir; sistem her birinden veri alır ya da her birine bilgi gönderir. Genel sistem yapısı böyle bir diyagramda özetlenebilmelidir. <!-- BELİRSİZ: diyagramın kendisini gösteren kare yok; varlık adları altyazıdan alındı, okların yönleri ve etiketleri doğrulanamadı. -->

### 4.3 Fizibilite türleri

Planlamada projenin fizibilitesi doğrulanır (ekrandan, 00:35:00):

- **Ekonomik fizibilite:** maliyet-fayda analizi; sistem geliştirmeye yapılacak yatırımın maliyetinden daha faydalı olup olmayacağını görmek için maliyet ve faydaların karşılaştırılması.
- **Organizasyonel ve kültürel fizibilite:** örneğin düşük bilgisayar okuryazarlığı ya da çalışanların işini kaybetme korkusu.
- **Teknolojik fizibilite:** önerilen teknolojik gereksinimler ve mevcut uzmanlık.
- **Takvim fizibilitesi:** sabit bir süre ya da teslim tarihi içinde ne kadar iyi yapılabileceği.
- **Kaynak fizibilitesi:** ekip, bilgisayar kaynakları ve destek personelinin varlığı; ekip yapısının uygunluğu.

Ekonomik fizibilitenin ayrıntıları iki hafta önce işlendiği için tekrar edilmedi.

## 5. Analiz Aşamasında Bilgi Toplama ve SRS

### 5.1 Analiz akışı

Hoca analiz aşamasının akışını özetleyen şekli hatırlattı: ana sistemin yazılım elemanları, konu, kaynaklar, giderler ve yapılabilirlik incelenerek bir yazılım planı ortaya çıkar; plan gözden geçirilir. Ardından gereksinimlerin ortaya konup konmadığına bakılır; gerekirse prototip oluşturulur. Bilişim alanı, işlevler ve arayüzlerin kısıtları belirlenerek yazılım gereksinimleri çıkarılır.

Bilgi toplamak için önce kurumun yapısı ve organizasyon şeması incelenir, sonra hangi görüşmelerin yapılacağı planlanır. Önce görüşme (interview) ile sistem hakkında bilgi alınır; daha ayrıntılı bilgi gerekirse işi yapan son kullanıcıların yaptığı işi anlamak için gözlem (observation) yapılır. Gözleme "yerinde inceleme" de denir: yapılan iş birkaç gün takip edilerek süreç adımlarının nasıl işlediği görülür. Bunu daha iyi anlamak için bir model oluşturulup müşteriyle bu model üzerinde anlaşılabilir.

### 5.2 Görüşme ve soru türleri

Kişisel görüşmede (karşılıklı görüşme) hedefler önceden saptanarak sorular belirlenir. Görüşme iki türlüdür:

- **Yapılandırılmış:** sorular önceden hazırlanır. Değerlendirmesi daha kolaydır.
- **Yapılandırılmamış:** müşteriyle görüşürken o anda akla gelenler sorulur.

Sorular cevaplayıcıyı şartlandırmamalıdır. Ders kitabından gösterilen örnekte (ekrandan, 00:45:00) "Microsoft Internet Explorer mı kullanıyorsunuz?" sorusu cevaplayıcıyı evet ya da hayır demeye zorlar; bunun yerine "tarayıcı olarak ne kullanıyorsunuz?" diye sorulmalıdır. Aynı sayfada anket soruları için başka ilkeler de görünüyor: cevap verme arzusu oluşturmak (başlangıç soruları kolay ve ilgi çekici olmalı), hataya engel olmak (örneğin aylık gelir doğrudan sorulmaz, gelir grupları verilir; ilgisiz kişiler bir eleme sorusuyla ayrılır) ve ifade kolaylığı (şekil, resim, katalog gibi görsel öğelerle açıklama).

Açık ve kapalı uçlu soruların karşılaştırması:

| Özellik | Açık uçlu | Kapalı uçlu |
|---|---|---|
| Tamamlanma hızı | Yavaş | Hızlı |
| Araştırma derinliği | Yüksek (akla gelmeyen ayrıntılar çıkabilir) | Düşük |
| Hazırlanması | Kolay | Önceden çalışma gerektirir |
| Analizi | Zor | Kolay |

Kapalı uçlu soruya örnek: çalışma konusundaki eğitimlerin önceden bilinip listelenmesi ve cevaplayıcıdan bunları işaretlemesinin istenmesi.

### 5.3 SRS belgesi

Bu çalışmanın sonunda bir rapor hazırlanır: SRS (Software Requirements Specification, yazılım gereksinim belirtimi). SRS'nin amaçları:

- Müşteri ihtiyaçlarını açıklamak.
- Yazılım tasarımının nasıl oluşturulacağına temel oluşturmak.
- Yazılımın ihtiyaçları karşılayıp karşılamadığını gösterecek bir anlaşma metni ortaya çıkarmak.

## 6. Analiz Modeli ve Veri Akış Diyagramı Sembolleri

### 6.1 Analiz modelinin bileşenleri

Gereksinim analizi modelinin merkezinde bir **veri sözlüğü** vardır. Çevresinde:

- **Veri ve nesne tanımı:** yapısal yaklaşımda varlık-ilişki (ER) diyagramı, nesneye yönelikte sınıf diyagramı.
- **Süreç spesifikasyonu:** yapısal yaklaşımda veri akış diyagramı, nesneye yönelikte use case diyagramları ve belgeleri; bunlar tasarımda sequence diyagramlarıyla ayrıntılandırılır.
- **Kontrol spesifikasyonu:** durum geçiş diyagramları; sistem bir durumdan diğerine geçerken neyin kontrol edildiğini gösterir.

ER diyagramı veri modellemede kullanılır ve veri tabanı dersinde ayrıntılı işlenir; bu derste temel bir ER yapısı ileride gösterilecek. Veri akış diyagramları ise her verinin sistem içinde nasıl taşındığını ve hangi işlevlerin gerçekleştirildiğini gösterir.

### 6.2 Dört temel sembol

Veri akış diyagramında (VAD) sistemin içindeki veri akışı dört temel sembolle gösterilir (ekrandan, 00:50:00 ve 01:05:00):

| Sembol | Anlam | Örnek |
|---|---|---|
| Kare (dikdörtgen) | Varlık | Öğrenci |
| Ok | Veri akışı | "Yeni Öğrenci Bilgisi" etiketli ok |
| Köşeleri yuvarlatılmış dikdörtgen; üst bölmede numara | İşlem | 1.1 Yeni Öğrenci Kaydı |
| Bir ucu açık dikdörtgen; solda kimlik | Veri deposu | D1 Öğrenciler |

Varlık, sistemin bilgi aldığı ya da bilgi gönderdiği herhangi bir dış kaynaktır. Veri akışı okun yönünde gerçekleşir. Veri deposu, örneğin öğrencilerin sürekli verisinin saklandığı ortamdır.

Ekrandaki kitap metni (ekrandan, 01:05:00) şunları ekler: sisteme ait VAD bu sembollerin birleşimidir; veri akış oklarının üst üste çakışmasını önlemek için aynı varlık diyagramda birden fazla kez çizilebilir; VAD'de ok iki uçlu değildir, okun ucu verinin ulaşması gereken hedefi gösterir; kaynak bir veri deposu, varlık ya da işlem olabilir ve her okun yalnız bir kaynağı ve hedefi vardır. İşlemler hiyerarşik yapı göz önüne alınarak numaralandırılır; numara yuvarlak köşeli dikdörtgenin üstüne, işlevi belirten ad alt kısma yazılır.

Bir işleme veri girişi bir varlıktan olabileceği gibi bir veri deposundan da olabilir. İşlemler sırayla gerçekleşir ve VAD'lerde hiyerarşik bir yapı vardır: önce özet (bağlam) diyagram, sonra bütün sistemi içeren ama biraz daha ayrıntılı diyagram, sonra her alt birimin daha ayrıntılı diyagramı çizilir.

## 7. Veri Akış Diyagramı Düzeyleri: Hasta Faturalama Örneği

Örnek, birden fazla doktorun çalıştığı bir muayenehanenin faturalama sistemidir. Doktorlardan yapılan işle ilgili bilgi (muayene kaydı) gelir, hasta sigorta formunu verir, hastaya ve sigorta şirketine fatura gönderilir.

### 7.1 Taslak (bağlam) VAD

Taslak, genel, özet ya da bağlam (context) VAD olarak da anılır. Bütün sistem tek bir işlem olarak gösterilir: Faturalama Sistemi. Varlıklar doktor, hasta ve sigorta şirketidir. Veri deposu ayrıntısı ve birden fazla işlem yoktur.

### 7.2 1. düzey ayrıntılı VAD

Faturalama sistemi açılarak içinde hangi işlemlerin hangi sırayla gerçekleştiği numaralandırılarak gösterilir. Bu diyagram taslak VAD ile uyumlu olmalıdır: taslakta doktor, hasta ve sigorta şirketi olmak üzere üç varlık varsa burada da aynı üç varlık olur.

Alt işlemler: 1.0 Muayene Kaydı İnceleme ve Ücret Hesabı, 2.0 Fatura Hazırlama, 3.0 Hasta Ödemeleri İşleme, 4.0 Sigorta Ödemeleri İşleme. Diyagram karede şöyle okunur (ekrandan, 01:10:00):

```text
Varlıklar : Doktor, Hasta, Sigorta Şirketi
Depolar   : D1 Ücret Listeleri, D2 Hastalar, D3 Sigorta Şirketleri, D4 Muhasebe Kayıtları

Doktor          --Muayene Kaydı-->                  [1.0 Muayene Kaydı İnceleme ve Ücret Hesabı]
[1.0]           --Ücret-->                          D1 Ücret Listeleri   (karedeki ok yönü)
[1.0]           --Doğrulanmış Ücret-->              [2.0 Fatura Hazırlama]
Hasta           --Sigorta Formu-->                  [2.0]
D3              --Sigorta Şirketi Adı ve Adresi-->  [2.0]
D2              --Hasta Adresi-->                   [2.0]
[2.0]           --Hasta Faturası-->                 Hasta
[2.0]           --Sigorta Faturası-->               Sigorta Şirketi
Hasta           --Hasta Ödeme-->                    [3.0 Hasta Ödemeleri İşleme]
[3.0]           --Hasta Ödeme-->                    D4 Muhasebe Kayıtları
Sigorta Şirketi --Sigorta Ödeme-->                  [4.0 Sigorta Ödemeleri İşleme]
[4.0]           --Sigorta Ödeme-->                  D4 Muhasebe Kayıtları
```

Diyagramın okunuşu (hocanın anlatımıyla): hasta bilgilerinin önceden sürekli hasta bilgisi olarak kaydedildiği varsayılır; diyagram yalnız fatura hazırlamak için doktor ve hastanın son anda yaptığı işlemleri gösterir. Doktor muayeneyi yapar ve ücretin hesaplanması için muayene kaydını gönderir; ücret bilgisi ücret listelerinden alınır. Doğrulanmış ücret fatura hazırlama işlemine aktarılır; sigorta şirketinin adı ve adresi ile hastanın adresi ilgili depolardan okunur. Hastaya bir fatura, sigortaya bir fatura hazırlanır. Hastaya giden fatura hastanın ödemesi için hastaya aktarılır, hastadan alınan ödeme muhasebe kayıtlarına geçirilir. Sigorta faturası sigorta şirketine gider, sigorta ödemeyi yaptığında bu ödeme de muhasebe kayıtlarına aktarılır.

> **Ders sonrası not:** Karede 1.0 ile D1 Ücret Listeleri arasındaki "Ücret" oku depoya doğru çizilmiştir. Hoca ücretin listeden alınması gerektiğini, bunun için "bir ok daha olacak, ücreti gönderen" dedi; yani listeden işleme doğru bir ok da gerekir (01:16:57).

Bu diyagram neden "ayrıntılı"? Çünkü hazırlanacak bilgi sistemindeki bütün alt işlemleri, her birinin hangi varlıkla ilişkili olduğunu ve hangi depoya veri gönderip hangisinden okuduğunu gösterir. Yine de çok fazla ayrıntı içermez; her alt işlemin ayrıntısı ayrı bir diyagramda verilir.

Ekrandaki kitap metni (ekrandan, 01:25:00) iki pratik ipucu daha verir: VAD'yi okumanın en kolay yolu soldan sağa okumaktır; okların birbirini kesmesini ve karmaşıklığı önlemek için aynı kaynak diyagramın farklı yerlerine yerleştirilebilir, bunun ayrı bir kaynak olmadığını göstermek için kutunun sağ alt köşesine eğik bir çizgi çizilir. Diyagramda Hasta varlığının ikinci kopyası bu işaretle çizilmiştir.

### 7.3 2. düzey ayrıntılı VAD

1. düzeyden bir işlem seçilir, burada 2.0 Fatura Hazırlama, ve onun alt işlemleri gösterilir. Alt işlemler 2.1, 2.2, 2.3 diye numaralandırılır. Sistemler hiyerarşik olduğu için bütün ayrıntıyı tek diyagramda vermek karmaşa yaratır; kademe kademe ayrıntı vermek önemlidir. Hoca use case diyagramlarında da aynı mantığın geçerli olduğunu belirtti.

Diyagram (ekrandan, 01:20:00):

```text
Hasta  --Sigorta Formu-->                    [2.1 Hastanın Sigorta Durumunun İncelenmesi]
[1.0]  --Doğrulanmış Ücret-->                [2.1]
[2.1]  --Sigorta ve Ücret Bilgisi-->         [2.2 Listelenen Miktarla Faturayı Kıyaslama]
D3 Sigorta Şirketleri --Sigorta Şirketi Adı ve Adresi--> [2.2]
[2.2]  --Sigorta Faturası-->                 Sigorta Şirketi
[2.2]  --Hastanın Ödemesi Gereken Tutar-->   [2.3 Hastanın Ödemesi Gereken Tutarın Faturalanması]
D2 Hastalar --Hasta Adresi-->                [2.3]
[2.3]  --Hasta Faturası-->                   Hasta
```

Hastadan sigorta formu, muayene kaydı inceleme işleminden doğrulanmış ücret gelir. Sigorta durumu incelenir, sigorta ve ücret bilgisi bir sonraki adıma gider. Listelenen miktarla fatura kıyaslanır: sigorta şirketinin ödemesi gereken miktar sigorta faturasına basılarak gönderilir, hastanın ödemesi gereken tutar da faturalanıp hastaya gönderilir. 2.0'ın 1. düzeydeki girdi ve çıktıları (sigorta formu, doğrulanmış ücret, iki depo, iki fatura) 2. düzeyde de aynen yer alır.

Hoca bu kademeli yapıyı şöyle özetledi: taslak diyagram bütün sistemi tek kutu olarak gösterir; 1. düzey ayrıntılı diyagram sistemin tümünü (fatura hazırlamayla ilgili bütün işlemleri ve bütün veri kaynaklarını) içerir ama çok ayrıntı vermez; 2. düzey bir alt işlemi daha da açar. Böyle kademe kademe çalışınca sistemin nasıl çalıştığına dair daha sistematik bir bilgi elde edilir.

## 8. Veri Akış Diyagramı Kuralları

VAD geliştirirken uyulması gereken kurallar (ekrandan, 01:15:00):

- **İşlemin hem girdisi hem çıktısı olmalıdır.** Bir işlemden yalnız çıktı ya da yalnız girdi olmaz; en az bir girdi ve bir çıktı gerekir. Girdi bir varlıktan da (örneğin doğrudan hastadan) bir veri deposundan da (hasta bilgilerinin saklandığı depodan) gelebilir.
- **Girdi mantıksal olarak yeterli olmalıdır.** Örneğin bir maaş hesaplama işlemine yalnız çalışma saatleri verilirse hesap yapılamaz; kimin çalıştığını ve herkesin farklı olan saat ücretini taşıyan çalışan verisi de gelmelidir.
- **Her veri deposu bir işlemle ilişkili olmalıdır.** Bir veri deposundan başka bir veri deposuna doğrudan akış olmaz; arada bir işlem bulunur. Bir varlıktan veri deposuna da doğrudan veri aktarılmaz.
- **İki uçlu ok kullanılmaz.** Akışın üstüne ne girdiği ve ne çıktığı ayrı ayrı yazılır. Aynı veri iki işleme gidiyorsa bu belirtilerek gösterilir; aynı veri için ayrı ayrı çıkış çizilmez.
- **Kendine dönüş olmaz.** Veri, hiçbir işlemden geçmeden çıktığı işleme doğrudan dönemez. Karedeki doğru örnekte 1.0'dan 2.0'a giden akış, 2.0'dan 3.0'a, oradan yine 2.0'a döner; yani dönüş başka bir işlem üzerinden olur.
- **Ok etiketleri isim biçiminde olmalıdır.** Okun üzerine işlem adı yazılmaz: "Siparişi Doğrula", "Zaman Çizelgesini Tamamla" yanlış; "Doğrulanmış Sipariş", "Tamamlanmış Zaman Çizelgesi" doğrudur.

> **Hocanın vurgusu:** Ders kitabındaki kural tablolarından birinde, veri deposundan veri deposuna doğrudan akış yanlışlıkla "doğru" sütununda da aynen çizilmiştir. Bu hatalıdır; iki veri deposu arasında mutlaka bir işlem olmalıdır.

**Soru (hocadan sınıfa):** Veri akış diyagramlarında hiyerarşik olarak hangi tür diyagramlar var?
**Cevap (bir öğrenci ve hoca):** Taslak (bağlam) VAD, 1. düzey ayrıntılı VAD ve 2. düzey ayrıntılı VAD. 1. düzeyde sistemin bütün işlemleri, 2. düzeyde bir işlemin alt işlemleri gösterilir.

## 9. Karar Tabloları ve Karar Ağaçları

### 9.1 Amaç

Analiz aşamasında sistemin yaptığı işler sırayla anlaşılmaya çalışılır. Sistemlerde çok sayıda karar verilen süreç vardır. Karar tabloları bu karar süreçlerini daha iyi anlamak için kullanılır: durumları, kuralları ve kurallara karşılık yapılacak işlemleri gösterir. Özellikle iç içe çok fazla if yapısı olan karar mekanizmalarını doğru kurmak ve incelemek için yararlıdır.

### 9.2 Sütun sayısı

Ekrandaki kitap metnine göre (ekrandan, 01:30:00) karar tablolarında satır ve sütun sayıları belirlidir:

$$\text{Sütun sayısı} = 2^{\text{durum sayısı}}$$

Ancak gereksiz sütunlar ya da karar yapısında etkisi olmayan sütunlar kullanılmadığı için sütun sayısı daha az olabilir. Her durum evet ya da hayır cevabı aldığı için bu formül en fazla sütun sayısını verir.

### 9.3 Öğrenci burs sistemi örneği

Durumlar: disiplin cezası almış mı, not ortalaması 70'ten büyük mü, giriş puanı giriş ortalamasının üstünde mi? Karar tablosu (ekrandan, 01:30:00; E = evet, H = hayır):

| Durum / İşlem | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Disiplin cezası almış | E | H | H | H | H |
| Not ortalaması > 70 | H | E | H | E | H |
| Giriş puanı > giriş ortalaması | H | E | E | H | H |
| Okul süresince tam burs |  | X |  |  |  |
| 1 yıl yarım burs |  |  | X |  |  |
| Okul süresince yarım burs |  |  |  | X |  |
| Burs alamaz | X |  |  |  | X |

Çözüm adımları:

- Verilen: 3 durum, her biri E/H.
- En fazla sütun sayısı: $2^3 = 8$.
- Disiplin cezası alınmışsa (E) diğer iki durumun önemi yoktur, sonuç her zaman "burs alamaz"dır. Disiplin = E olan $2^2 = 4$ sütun tek sütunda birleşir (ara adım eklendi).
- Kalan sütunlar: $8 - 4 + 1 = 5$. Tabloda 5 kural vardır.
- Disiplin cezası yoksa: ortalama > 70 ve giriş puanı yüksekse okul süresince tam burs; ortalama ≤ 70 ama giriş puanı yüksekse 1 yıl yarım burs; ortalama > 70 ama giriş puanı düşükse okul süresince yarım burs; ikisi de hayırsa burs alamaz.

Bu mantık python ile 8 kombinasyonun tamamı denenerek kontrol edildi; her kombinasyon tablodaki 5 kuraldan birine düşer.

> **Ders sonrası not:** Hoca karar ağacını anlatırken sonuçlardan birini "sadece bir yıl tam burs" diye söyledi (01:31:45); ekrandaki tabloda bu sonuç "1 yıl yarım burs" olarak yazılıdır. Tablodaki ifade esas alınmalıdır. Ayrıca tablonun 1. sütununda diğer iki durum H olarak yazılmış olsa da hocanın açıklamasına göre disiplin cezası varsa bu iki durumun değeri önemsizdir.

### 9.4 Karar ağacı

Aynı yapı karar ağacıyla da gösterilebilir:

```text
Disiplin cezası almış mı?
├── Evet → Burs alamaz
└── Hayır → Not ortalaması > 70 mi?
    ├── Evet → Giriş puanı > giriş ortalaması mı?
    │   ├── Evet → Okul süresince tam burs
    │   └── Hayır → Okul süresince yarım burs
    └── Hayır → Giriş puanı > giriş ortalaması mı?
        ├── Evet → 1 yıl yarım burs
        └── Hayır → Burs alamaz
```

<!-- BELİRSİZ: karar ağacının çizildiği anın karesi yok; ağaç, ekrandaki karar tablosundan ve hocanın anlatımından kuruldu. -->

Karar tablosu ile karar ağacı arasında yaptıkları iş açısından hiçbir fark yoktur. Ekip hangisini daha kullanışlı buluyorsa onu seçebilir; veri yapılarından ağaçlara alışkın olanlar ağacı tercih edebilir. Kararlar kodlanırken buradan yola çıkmak kodlamayı çok kolaylaştırır.

## 10. Veri Sözlüğü

Gereksinim analizi modelinde VAD, ER diyagramı, süreç spesifikasyonu ve veri/nesne tanımı yapıldıkça ortada bir veri sözlüğü (data dictionary) oluşur.

Ekrandaki kitap metnine göre (ekrandan, 01:35:00) veri sözlüğü; veri akış diyagramında, işlem spesifikasyonlarında ve sözlükte geçen her verinin tanımlarından oluşturulur. Bileşik veriler öğelerine göre, basit veriler anlamlarına göre tanımlanmalıdır. Böylece veri sözlüğü veri akışlarının, dosyaların ve veriye uygulanan işlemlerin tanımlarından oluşur. Kısa isimlerle belirtilen veri akışları ve işlemler sözlükte tanımlanmadıkça analiz tamamlanmış sayılmaz.

Bir veri sözlüğünde beş tür bilgi girişi vardır:

- Veri akışı sözlük girişi
- Veri deposu sözlük girişi
- Veri yapısı sözlük girişi
- Veri elemanı sözlük girişi
- İşlem sözlük girişi

İşlem girişinde hangi işlemlerin olduğu ve bunların hangi veri depoları ya da kaynaklarla ilişkili olduğu yazılır. Veri deposu girişinde o depoda hangi varlıkla ilgili hangi verilerin saklandığı belirlenir. Analiz edilen her varlık ve her veri akışı veri sözlüğünde yerini bulur. Bazı platformlarda sözlük otomatik oluşturulur; bazılarında çalışanların sözlüğü girecekleri bir veri tabanı uygulaması hazırlaması istenebilir. Kitapta veri deposu, veri yapısı, veri akışı ve işlem sözlük girişleri için örnekler gösterildi. <!-- BELİRSİZ: örnek sözlük girişlerinin içeriği karelerde okunacak biçimde görünmüyor. -->

Ders, sistem tasarımı bölümüne geçilmeden analizle ilgili temel işlerle bitirildi.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:19:34): Bilgi sistemi geliştirme süreç modellerinden hangilerini biliyorsunuz? Waterfall, spiral ve prototip modelleri nasıl çalışır?

> **Çözüm (derste verilen):** Waterfall modelinde bir aşama bittikten sonra diğeri başlar. Spiral (sarmal) modelde süreç aşamaları birbiriyle bağlantılı olarak döngü halinde tekrarlanır. Prototip modelinde analiz ve tasarımda belirlenenler kolay oluşturulan bir araçla modellenir ve müşteriyle birlikte kullanılarak gereksinimler netleştirilir. Agile yaklaşımlar içinde XP ve Scrum vardır.

**Soru 2** (derste sözlü, 01:22:41): Veri akış diyagramlarında hiyerarşik olarak hangi tür diyagramlar vardır?

> **Çözüm (derste verilen):** Taslak (bağlam, context) VAD; 1. düzey ayrıntılı VAD (sistemin bütün alt işlemleri); 2. düzey ayrıntılı VAD (bir alt işlemin alt işlemleri).

**Soru 3** (derste sözlü, 01:38:30): Öğrenci bilgi sisteminin yalnız ders kayıt kesitini modelleyin. Bölüm açacağı dersleri sisteme girer; dersler kontenjanlarıyla görünür; öğrenciler derslere kaydolur; öğretim üyesi verdiği derse kayıt olanlardan sınıf listesini oluşturur (isterseniz not girişi de eklenebilir; sınavlar kapsam dışıdır). Bu sistem için taslak VAD, 1. düzey ayrıntılı VAD ve bir işlemin 2. düzey ayrıntılı VAD'sini çizin. Sınırlarınızı, kısıtlarınızı ve kabullerinizi yazın.

> **Çözüm (derste verilmedi):** Aşağıdaki, olası çözümlerden biridir.
>
> Kabuller: öğrenci ve ders tanım bilgileri önceden kayıtlıdır; tek dönem ele alınır; şube ayrımı yapılmaz.
>
> Taslak VAD: tek işlem "0 Ders Kayıt Sistemi"; varlıklar Bölüm, Öğrenci, Öğretim Üyesi. Bölüm → Açılacak Dersler → sistem; Öğrenci → Ders Seçimi → sistem; sistem → Kayıt Onayı → Öğrenci; sistem → Sınıf Listesi → Öğretim Üyesi.
>
> 1. düzey VAD:
>
> ```text
> Bölüm          --Açılacak Ders Bilgisi-->   [1.0 Ders Açma]
> [1.0]          --Açılan Ders-->             D1 Açılan Dersler
> D1             --Ders ve Kontenjan Bilgisi--> [2.0 Ders Kaydı]
> Öğrenci        --Ders Seçimi-->             [2.0]
> D2 Öğrenciler  --Öğrenci Bilgisi-->         [2.0]
> [2.0]          --Ders Kaydı-->              D3 Ders Kayıtları
> [2.0]          --Kayıt Onayı-->             Öğrenci
> Öğretim Üyesi  --Liste İsteği-->            [3.0 Sınıf Listesi Oluşturma]
> D3             --Derse Kayıtlı Öğrenciler--> [3.0]
> [3.0]          --Sınıf Listesi-->           Öğretim Üyesi
> ```
>
> 2. düzey VAD (2.0 Ders Kaydı):
>
> ```text
> Öğrenci --Ders Seçimi--> [2.1 Öğrenci Durumunu Kontrol Etme]
> D2      --Öğrenci Bilgisi--> [2.1]
> [2.1]   --Kontrol Edilmiş Ders Seçimi--> [2.2 Kontenjan Kontrolü]
> D1      --Ders ve Kontenjan Bilgisi--> [2.2]
> [2.2]   --Uygun Ders Seçimi--> [2.3 Kaydı Oluşturma]
> [2.3]   --Ders Kaydı--> D3 Ders Kayıtları
> [2.3]   --Kayıt Onayı--> Öğrenci
> ```
>
> Kurallar kontrolü: her işlemin girdi ve çıktısı var; depolar arasında doğrudan akış yok; ok etiketleri isim biçiminde; 1. ve 2. düzeyde 2.0'ın girdi-çıktıları (Ders Seçimi, Öğrenci Bilgisi, Ders ve Kontenjan Bilgisi, Ders Kaydı, Kayıt Onayı) aynı.

**Soru 4** (ekrandan, 01:30:00): Üç durumlu (disiplin cezası, not ortalaması > 70, giriş puanı > giriş ortalaması) burs karar tablosunda en fazla kaç sütun olur, tabloda neden 5 sütun vardır?

> **Çözüm (derste verilen):** En fazla $2^3 = 8$ sütun. Disiplin cezası alınmışsa diğer durumlar sonucu değiştirmediği için bu dört sütun tek sütunda birleşir; $8 - 4 + 1 = 5$.

## Dersin Toparlaması

Bu derste önce dönem projesi üzerinden bir bilgi sistemi geliştirme projesinde hangi belgelerin üretildiği görüldü; yapısal yaklaşımda VAD, yapı diyagramı ve ER diyagramı, nesneye yönelik yaklaşımda use case, sınıf ve sequence diyagramları kullanılır. Ardından SDLC aşamaları (planlama, analiz, tasarım, gerçekleştirme, destek) ve bunların örtüşmesi, proje yönetimindeki roller, fizibilite türleri, görüşme teknikleri ve SRS belgesi tekrar edildi.

Dersin asıl yeni konusu analiz aşamasının araçlarıydı: dört sembollü veri akış diyagramları, taslak, 1. düzey ve 2. düzey diyagramlarla kademeli ayrıntı, VAD çizim kuralları, karmaşık karar süreçleri için karar tabloları ve karar ağaçları ve bütün bu tanımların toplandığı veri sözlüğü. Sonraki derslerde sistem tasarımına geçileceği ve temel ER diyagramı yapısının gösterileceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
