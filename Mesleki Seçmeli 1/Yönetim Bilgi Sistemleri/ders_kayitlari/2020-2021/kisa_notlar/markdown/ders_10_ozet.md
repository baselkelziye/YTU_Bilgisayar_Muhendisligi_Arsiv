# Ders 10 Çalışma Özeti: Karar Destek Sistemleri, Üst Yönetim Destek Sistemleri ve Kurumun Bilgi Sistemleriyle Yeniden Tasarımı

## Genel Konular

- Dijital firmada yönetim kararlarının iyileştirilmesi
  - Dersin ilk bölümü, bilgi sistemlerinin yöneticilerin daha iyi karar vermesine nasıl yardım ettiği üzerineydi (ekrandan, "Chapter 12 Enhancing Management Decision Making for the Digital Firm").
  - Ele alınan başlıklar: karar destek sistemleri (DSS), grup karar destek sistemleri (GDSS) ve üst yönetim destek sistemleri (ESS/EIS).
  - Amaç özellikle günlük işlerin dışında kalan, değişim anlarında verilen kararları desteklemektir.
- Karar destek sistemi (DSS) tanımı
  - Kurumun orta ve üst yönetim kademesinde çalışan bilgisayar sistemidir (ekrandan, 00:15:00).
  - Veriyi, analitik araçları ve karar modellerini birleştirir.
  - Yarı yapılandırılmış ve yapılandırılmamış kararları destekler.
    - Yapılandırılmamış: yazılım hazırlanırken önceden tanımlanmamış, yöneticinin anlık sorduğu sorgular.
    - Yarı yapılandırılmış: hemen hemen önceden tanımlanmış sorgular.
- Yönetim bilgi sistemi (MIS) ile DSS farkı
  - MIS, verinin normal akışına dayanan düzenli raporlar üretir ve bütün kurumun genel kontrolüne yardım eder.
  - DSS daha esnektir, hızlı cevap verir, modele dayanır, sonuçları grafikle gösterir ve belli problemlere yöneliktir.
- DSS türleri
  - Model güdümlü DSS (model-driven): çoğunlukla tek başına çalışır, modelle "what-if" ve benzeri analizler yapar (ekrandan, 00:20:00).
  - Veri güdümlü DSS (data-driven): büyük veri tabanlarından yararlı bilgi çıkarır; veri madenciliğini kullanır.
- Veri madenciliği işlemleri
  - Association (bağlılık/ilişki): bir olaya hangi durumların bağlı olduğu.
  - Sequence (sıralama): olayların zamana bağlı olarak hangi sırayla gerçekleştiği.
  - Classification (sınıflandırma): tanımlı bir grubun elemanı olmak için gereken kuralları bulmak.
  - Clustering (kümeleme): grup tanımlamadan önce verideki farklı grupları keşfetmek.
- DSS'nin genel yapısı (ekrandan, 00:30:00, Figure 12-2)
  - TPS ve dış veri, DSS veri tabanını besler.
  - DSS yazılım sistemi: modeller, OLAP araçları, veri madenciliği araçları.
  - Kullanıcı arayüzü üzerinden kullanıcı sorgu gönderir ve cevap alır.
- DSS bileşenleri
  - DSS veri tabanı: tarihsel ve anlık verinin toplamı; bir Excel tablosu da, büyük bir veri ambarı ya da büyük veri de olabilir.
  - Model: bir olgunun bileşenlerini ya da ilişkilerini gösteren soyut temsil (ekrandan, 00:35:00).
  - Duyarlılık analizi: bir ya da daha fazla faktör değiştiğinde çıktının nasıl etkilendiğini tekrar tekrar "what-if" sorularıyla belirleyen modeller; tersi yönde hedef arama (goal-seeking).
  - OLAP (online analytical processing): ikiden fazla boyut üzerinde hızlı sorgulama için hazırlanmış küp yapısı.
- Örnek DSS uygulamaları
  - Havayolu kargo gelir optimizasyonu (ekrandan, 00:25:00, Figure 12-1).
  - Demiryolunda tren sevk ve rota kararı, petrol-gaz şirketinde sondaj alanı değerlendirme, giyim firmasında stok ve mağazacılık kararları (ekrandan, 00:40:00).
  - Bankada müşteri profili, sigortada sahtekârlık tespiti, promosyon seçimi, uçuş planı ve yolcu talep tahmini.
  - Fiyatlandırma DSS'i: geçmiş satışlardan mevsimsel talep eğrisi ve fiyat duyarlılığı (ekrandan, 00:45:00).
  - Tedarik zinciri yönetiminde DSS: stok seviyesi, üretim planı, taşıma ve dağıtım kararları.
  - Müşteri analizi ve segmentasyonu DSS'i (ekrandan, 01:10:00, Figure 12-4).
  - Müşteri ilişkileri yönetiminde tahmine dayalı analiz.
- Veri görselleştirme ve coğrafi bilgi sistemleri (CBS/GIS)
  - Veri görselleştirme: büyük verideki örüntü ve ilişkileri grafikle gösterme (ekrandan, 01:15:00).
  - GIS: sayısallaştırılmış haritalarla veriyi analiz eden ve gösteren yazılım; harita üzerinde hasta yoğunluğu, araç yönlendirme gibi örnekler.
- Grup karar destek sistemleri (GDSS)
  - Birbirinden uzakta olabilen karar vericilerin yapılandırılmamış problemlerde grup halinde çalışmasını kolaylaştıran etkileşimli sistem.
  - Bileşenler: donanım (konferans ortamı), yazılım araçları (fikir düzenleme, bilgi toplama, sıralama ve öncelik belirleme), insanlar (katılımcılar, eğitimli kolaylaştırıcı, destek personeli) (ekrandan, 01:20:00).
  - Grup sistem araçları: oturum planlama, fikir üretme, fikir düzenleme, önceliklendirme, politika geliştirme ve kurumsal hafıza (ekrandan, 01:25:00, Figure 12-5).
  - Kurumsal hafıza: kurum geçmişinden öğrenilenlerin karar vermede kullanılmak üzere saklanması.
- Üst yönetim destek sistemleri (ESS/EIS)
  - Üst yönetimin bilgi gereksinimlerine odaklanır; iç ve dış kaynaklı veriyi birleştirir.
  - Kurumsal performansı izler, rakiplerin faaliyetlerini izler, sorunları fark eder, fırsatları belirler, eğilimleri tahmin eder (ekrandan, 01:35:00).
  - Drill down: özet veriden giderek daha ayrıntılı düzeylere inebilme (ekrandan, 01:40:00).
  - Kurum çapında raporlama için stratejik performans yönetim araçları (ekrandan, 01:45:00).
- Kurumun bilgi sistemleriyle yeniden tasarımı
  - İkinci bölüm "Chapter 13 Redesigning the Organization with Information Systems" üzerineydi.
  - Bilgi sistemi planı: sistem geliştirmenin yol haritası; gerekçe, mevcut durum, yönetim stratejisi, gerçekleştirme planı ve bütçe.
  - Kurumsal analiz (iş sistemleri planlaması): kurum çapındaki bilgi gereksinimlerinin analizi (ekrandan, 02:10:00).
  - Kritik başarı faktörleri (CSF) ile bilgi gereksinimlerinin belirlenmesi (ekrandan, 02:35:00, Figure 13-2).
  - Kurumsal değişim yelpazesi: otomasyon, rasyonelleştirme, iş süreçlerinin yeniden tasarımı (reengineering), paradigma kayması (ekrandan, 02:15:00).
  - İş akışı yönetimi ve etkili yeniden tasarımın adımları (ekrandan, 02:20:00 ve 02:25:00).
  - Süreç iyileştirme: iş süreci yönetimi (BPM), toplam kalite yönetimi (TQM) ve Six Sigma (ekrandan, 02:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Yapılandırılmamış ve yarı yapılandırılmış karar ayrımı
  - DSS'yi MIS'ten ayıran temel nokta, önceden tanımlanmamış ya da yarı tanımlı sorgulara cevap verebilmesidir.
  - Üst yönetim düzeyinde sistem yöneticinin anlık sorusuna cevap verebilmelidir.
- MIS bütün kurum içindir, DSS belli problemler içindir
  - MIS düzenli rapor üretir; DSS modele dayanır, esnektir ve sonucu grafikle sunar.
- Simülasyonun değeri
  - Gerçek sistem üzerinde deneme yapmak pahalı ya da riskliyse (ör. uçuş sıklığını gerçekten değiştirip sonucu görmek), karar simülasyonla DSS içinde verilir.
- ESS ve EIS aynı anlamdadır
  - Üst yönetim bilgi sistemi ve üst yönetim destek sistemi aynı yapıyı ifade eder; iki adla da kullanılabilir.
- Değişimin riski ve getirisi birlikte artar
  - Otomasyonda risk en azdır; rasyonelleştirme, yeniden tasarım ve paradigma kaymasına doğru risk artar, doğru yapılırsa getiri de artar.
- Kritik başarı faktörleri tek kişiden değil, yöneticilerin ortak katkısından çıkar
  - Her yöneticinin CSF'leri birleştirilir, kurumun ortak CSF'leri tanımlanır ve sistem önceliklerinde kullanılır.

## Kısa Tekrar Notları

- DSS: orta ve üst yönetim; veri + analitik araç + model; yarı yapılandırılmış ve yapılandırılmamış kararlar.
- Model güdümlü DSS: what-if, goal-seeking, simülasyon. Veri güdümlü DSS: veri madenciliği.
- Veri madenciliği işlemleri: association, sequence, classification, clustering.
- DSS yapısı: TPS + dış veri → DSS veri tabanı → DSS yazılımı (modeller, OLAP, veri madenciliği) → kullanıcı arayüzü → kullanıcı.
- Duyarlılık analizi: faktör değişince çıktı ne olur (what-if); hedef için ne gerekir (goal-seeking).
- OLAP küpü: çok boyutlu (ör. bölge × renk × beden) hızlı sorgulama.
- GDSS: donanım + yazılım araçları + insanlar; fikir üretme, düzenleme, önceliklendirme, politika geliştirme, kurumsal hafıza.
- ESS: iç ve dış veri, performans izleme, rakip izleme, sorun ve fırsat bulma, eğilim tahmini; drill down.
- Bilgi sistemi planı: yol haritası (gerekçe, mevcut durum, strateji, gerçekleştirme planı, bütçe).
- CSF: az sayıda, kolay tanımlanabilen, sayısal ifade edilebilen işlemsel hedefler.
- Değişim yelpazesi: otomasyon < rasyonelleştirme < reengineering < paradigma kayması (risk ve getiri artar).
- İş akışı yönetimi: belgelerin bir yerden diğerine kolay ve verimli taşınması için iş süreçlerinin sadeleştirilmesi.
- BPM: artımlı süreç değişikliği; TQM: kalite herkesin sorumluluğu; Six Sigma: milyon fırsatta 3,4 hata.

## Detaylı Açıklamalar

- **DSS'nin yeri ve farkı.** Karar destek sistemi, kurumun orta kademesinden üst yönetimine kadar karar vericilere yardım eden bir bilgi sistemi türüdür. Günlük uygulamalardan saklanan ve arşivlenen veri, analitik yazılım araçları ve karar modelleri tek sistemde birleştirilir. Yönetim bilgi sistemi verinin normal akışından düzenli raporlar üretip bütün kurumun kontrolüne yardım ederken, DSS belli bir probleme odaklanır, esnektir, hızlı cevap verir, modele dayanır ve sonucu grafikle gösterir. Yapılandırılmamış kararlar, yazılım hazırlanırken öngörülmemiş anlık sorulardır; yarı yapılandırılmış kararlar ise neredeyse önceden tanımlanmış sorgulardır.
- **Model güdümlü ve veri güdümlü DSS.** Model güdümlü DSS çoğunlukla tek başına çalışan, bir model üzerinden senaryo kuran sistemdir. "What-if" analizinde "şunu yaparsak sonuç ne olur" sorulur; hedef aramada (goal-seeking) sonuçtan geriye gidilerek "bu sonucu almak için ne yapmalıyız" sorulur. Veri güdümlü DSS ise önceden hazırlanmış büyük veri tabanlarından yararlı, gizli bilgi çıkarır ve bunun için veri madenciliğini kullanır. Veri madenciliğinde association bir olayla ilişkili durumları, sequence olayların zaman sırasını, classification bir grubun üyeliğini belirleyen kuralları, clustering ise henüz tanımlanmamış grupların keşfini hedefler.
- **Havayolu kargo örneği (ekrandan, 00:25:00).** Kargo rezervasyon acentesi kargo rezervasyon sistemine istek gönderir ve onay ya da red alır. Rezervasyon sisteminden kargo büyüklüğü ve fiyat verisi, uçuş planı sunucusundan kargo kapasitesi tahmini, yolcu rezervasyon sisteminden yolcu tahmin verisi ortak veri tabanına akar. Gelir yönetim sistemi bu veri tabanını kullanarak kapasite ve en düşük fiyat bilgisini rezervasyon sistemine verir. Böylece kargo birimindeki her sorguya optimize edilmiş bir cevap üretilir.
- **DSS yapısı ve OLAP (ekrandan, 00:30:00).** TPS'den ve dış kaynaklardan gelen veri DSS veri tabanında toplanır. Bu veri tabanının boyutu bir PC'deki Excel tablosundan büyük bir veri ambarına ya da büyük veriye kadar değişebilir. Üstünde modeller (what-if, goal-seeking, simülasyon, istatistiksel ve finansal fonksiyonlar), OLAP araçları ve veri madenciliği araçlarından biri ya da birkaçı çalışır. OLAP küpü, örneğin "hangi ürünün hangi bedeninden hangi renkte hangi bölgede ne kadar satıldı" gibi çok boyutlu sorgulara hazır hale getirilmiş veridir.
- **Fiyatlandırma ve tedarik zinciri örnekleri.** Fiyatlandırma DSS'i benzer ürünlerin birkaç yıllık satış verisini analiz ederek her ürün için mevsimsel talep eğrisi çıkarır ve farklı fiyatlarda haftada kaç birim satılacağını tahmin eder; tarihsel satış verisiyle müşteri talebinin fiyat değişikliğine duyarlılığını ölçer (ekrandan, 00:45:00). Tedarik zincirinde DSS stok seviyelerinin modellenmesine, hangi üründen hangi renk ve bedende ne kadar üretileceğine, üretimden dağıtıcı, toptancı ve müşteriye taşımanın nasıl daha kârlı yapılacağına yardım eder.
- **Müşteri segmentasyonu örneği (ekrandan, 01:10:00).** Müşteri veri ambarında eski sistem (legacy) verisi, web sitesi işlem verisi, çağrı merkezi verisi, üçüncü taraf verisi ve ERP verisi bulunur. Sorulara sırasıyla şu analizlerle cevap verilir: en sık alışveriş yapan ilk %25 istatistiksel analizle bulunur; konum ile satış sıklığı arasında korelasyon kurulur; yeni segmentler doğrulanır (mağaza yakınında oturmayan sık müşteriler, mağaza yakınında oturan sık müşteriler, mağaza yakınında oturan seyrek müşteriler); her segment için veri tabanı ayrıntılı sorgulanır.
- **GDSS.** Kararı her zaman tek kişi vermez; birbirinden uzakta olabilecek bir grup karar verecekse GDSS kullanılır. Donanım olarak konferans ortamı ve her katılımcıya ağa bağlı bir iş istasyonu, yazılım olarak elektronik anket, beyin fırtınası, fikir düzenleyici, oylama ve öncelik belirleme, paydaş tanımlama ve analiz, politika oluşturma araçları ve grup sözlüğü gerekir. İnsan tarafında sistemi kullandıracak eğitimli bir kolaylaştırıcı ve destek personeli bulunmalı, katılımcılar da eğitilmelidir. Oturum yöneticisi oturumu planlar; fikirler üretilir, düzenlenir, önceliklendirilir ve kurallara dönüştürülür; sonuçlar kurumsal hafızaya yazılır ve sonraki oturumlarda buradan okunur.
- **ESS ve drill down.** Üst yönetim destek sistemi iç ve dış kaynaklı veriyi birleştirir, değişen problemlere uygulanabilen genelleştirilmiş bir hesaplama ve iletişim ortamı yaratır. Bütün kurumdan veriyi toplar, yöneticinin veriyi seçmesine, erişmesine ve kendine göre düzenlemesine izin verir, aynı veriye farklı bakış açılarından bakılmasını sağlar. Drill down örneğinde sonbahar satış toplamından üç aya, en düşük satışlı bölgeye, o bölgedeki şehirlere doğru kademe kademe ayrıntıya inilir. Faydaları: eğilim analizi ve karşılaştırmaya hızlı ulaşma, daha anlaşılır veri, daha hızlı karar ve tahmin, pazar değişimlerinin daha iyi fark edilmesi ve yönetim performansının artması.
- **Bilgi sistemi planlaması ve CSF (ekrandan, 02:35:00).** Bilgi sistemi planı, gerçek duruma, yönetim stratejisine, gerçekleştirme planına ve bütçeye uygun bir yol haritasıdır. Kurumsal analizde kurum çapındaki bilgi gereksinimleri incelenir. Kritik başarı faktörleri; sektör, firma, yönetici ve çevre tarafından şekillenen, az sayıda ve kolay tanımlanabilen işlemsel hedeflerdir. Süreç şöyle işler: A, B, C, D yöneticilerinin CSF'leri toplanıp analiz edilir, kurumun CSF'leri üzerinde uzlaşılır ve tanımlanır, sonra bu CSF'ler hem DSS ve veri tabanlarının tanımında hem de bilgi sistemi önceliklerinin belirlenmesinde kullanılır.
- **Değişim yelpazesi ve yeniden tasarım.** Otomasyon işleri hızlandırır; rasyonelleştirme işletme prosedürlerini sadeleştirir; iş süreçlerinin yeniden tasarımı (reengineering) süreçleri kökten yeniden kurar; paradigma kayması kurumun doğrularını ve hedeflerini kökten yeniden kavramsallaştırır (ekrandan, 02:15:00). Risk ve getiri bu sırayla artar. Etkili yeniden tasarım için üst yönetim geniş bir stratejik vizyon geliştirmeli, mevcut süreçlerin performansını temel çizgi olarak ölçmeli, bilgi teknolojisi süreç tasarımını baştan etkileyebilmeli ve BT altyapısı süreç değişikliklerini destekleyebilmelidir (ekrandan, 02:25:00). Örnek olarak ABD'deki konut kredisi (mortgage) sürecinin yeniden tasarımı gösterildi: önce masadan masaya kâğıt aktarılan sıralı bir süreç, sonra ekip yaklaşımı ve bilgi sistemleriyle kısalmış bir süreç.
- **Süreç iyileştirme.** BPM, kurumun birçok alanında aynı anda gereken artımlı süreç değişikliklerini yönetmeyi sağlayan, iç süreçleri ve diğer şirketlerle paylaşılan süreçleri iyileştirmek için metodoloji sunan yaklaşımdır. TQM kalite kontrolünü kurumdaki herkesin paylaştığı bir sorumluluk yapar. Six Sigma milyon fırsatta 3,4 hatayı temsil eden belirli bir kalite ölçüsüdür (ekrandan, 02:30:00). Bilgi sistemleri TQM'e ürün ve üretim süreçlerini basitleştirerek, kıyaslama (benchmark) yaparak, müşteri taleplerini rehber alarak, döngü süresini kısaltarak ve tasarım ile üretimin kalitesini ve hassasiyetini artırarak katkı sağlar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
