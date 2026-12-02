# Ders 13 Çalışma Özeti

## Genel Konular

- Dersin yapısı: araştırma projesi önerisi sunumları
  - Bu derste konu anlatımı yoktur. Gruplar dönem boyunca hazırladıkları araştırma projesi önerilerini Zoom üzerinden ekran paylaşarak sunar; hoca sunumlardan sonra sorular sorar ve geri bildirim verir.
  - Sunumlar proje önerisi formunun ana bölümlerini izler: özgün değer (problem, kapsam, amaç ve hedefler), yöntem, proje yönetimi (iş paketleri, iş-zaman çizelgesi, risk yönetimi, araştırma olanakları), yaygın etki (bilimsel, ekonomik ve toplumsal çıktılar, yayılım) ve bütçe.
  - Derste dört öneri sunulur: yapay zekâ ile otomatik karar vermede adalet ve şeffaflık; sahte haberlerin algılanması ve özetlenmesi; iş süreçlerinde robotik süreç otomasyonunun (RPA) hız, doğruluk ve değer katkısı; sepet analiziyle müşteri davranışlarının modellenmesi.
- Yapay zekâ ve etik: otomatik karar verme süreçlerinde adalet ve şeffaflık
  - Özgün değer slaytı: proje, yapay zekâ algoritmalarının etik ilkelerle uyumlu hale getirilmesi ve adalet ile şeffaflığın karar süreçlerinde nasıl sağlanabileceğine ilişkin pratik çözümler sunmayı amaçlar (ekrandan, 00:05:00).
  - Yöntem beş aşamadır: literatür taraması ve kavramsal çerçeve; yapay zekâ sistemlerinde adalet ve şeffaflık sorunlarının belirlenmesi (literatür analizi, vaka incelemeleri, uzman görüşleri); adalet ve şeffaflık odaklı modellerin geliştirilmesi; performans değerlendirmesi ve iyileştirme; sonuçların analizi ve gelecek çalışmalar için öneriler.
  - İş paketleri: temsil gücü yüksek veri setlerinin toplanması; veri setlerinin incelenmesi ve önyargıların (sistematik veri hataları, yetersiz temsil, tasarımdaki taraflılık) belirlenmesi; önyargı giderme (veri temizleme, dengeleme ve örnekleme; eğitimde adalet kısıtları); adalet ilkelerine uygun açıklanabilir modellerin geliştirilmesi; modellerin demografik eşitlik (demographic parity) ve fırsat eşitliği gibi adalet metrikleriyle test edilmesi.
  - İş-zaman çizelgesinde iş paketlerinin projenin başarısındaki önemi %10, %20, %10, %40 ve %20 olarak verilir (ekrandan, 00:10:00).
  - Risk: veri toplanırken geniş kitleye ulaşılamaması; tedbir olarak farklı ekonomik, sosyal ve kültürel kesimlere ulaşılması.
  - Yaygın etki: bilimsel makale, kullanıcıların sisteme güveni ve sorumluluğun belirlenmesi, bursiyerin yüksek lisans ya da doktora tezini bu konuda yapmasının teşvik edilmesi (ekrandan, 00:15:00); toplumsal, ekonomik ve ulusal güvenlik etkileri.
  - Bütçe: makine-teçhizat (yaklaşık 85.000 TL), sarf, hizmet alımı (ör. veri normalizasyonu), temsil ve tanıtma, yurt içi ve yurt dışı saha çalışması, bursiyer giderleri. Temsil ve tanıtma tablosunda salon kirası 1250 TL, çalıştay ikramı 750 TL, kırtasiye-baskı 1000 TL, toplam 3000 TL yer alır (ekrandan, 00:20:00).
- Sahte haberlerin algılanması ve özetlenmesi
  - Sahte haber, kasıtlı olarak yanlış ya da yanıltıcı bilgi yaymak için oluşturulan haber içeriğidir; sosyal medyada hızla yayılır, kamuoyunu, toplumsal barışı ve demokratik süreçleri etkileyebilir.
  - Algılama teknikleri: kaynağı ve yayın tarihini doğrulamak, dil bilgisi ve yazım hatalarını incelemek, önyargı ve duygusal tepki belirtilerini analiz etmek, iddiaları güvenilir kaynaklarla çapraz kontrol etmek.
  - Mücadele adımları: medya okuryazarlığını geliştirmek, doğrulama platformlarını kullanmak, sosyal medya platformlarının yayılmayı önleyecek adımlar atması, yapay zekâ ve doğal dil işleme (ekrandan, 00:35:00).
  - Yöntem aşamaları: veri toplama ve ön işleme, model geliştirme ve eğitme, doğrulama ve test, analiz ve sonuçlar, bulguların sunumu (ekrandan, 00:40:00).
  - Veri toplama: Python'un Beautiful Soup kütüphanesiyle haber sitelerinden web kazıma, sosyal medya API'leri, önceden etiketlenmiş yaklaşık 50 bin sahte ve gerçek haberden oluşan hazır bir veri seti. Ön işlemede eksikler giderilir, tutarsızlıklar düzeltilir.
  - Modelleme: Orange veri madenciliği aracında karar ağacı, Naive Bayes, Random Forest, k-NN ve SVM karşılaştırılır; en iyi sonuç SVM'den alınır. Makine öğrenmesi, derin öğrenme ve doğal dil işlemenin birleştirildiği hibrit bir yaklaşım hedeflenir.
  - Derin öğrenmenin sınırlılıkları: etiketli veri bulma güçlüğü, uzun ve masraflı hesaplama, yorumlanabilirliğin sınırlı olması.
  - İş-zaman çizelgesinde veri toplama ve ön işleme %40, modelleme ve algoritma geliştirme %50, değerlendirme ve sonuç analizi %10 ağırlıktadır.
  - Riskler: veri kaynaklarına erişilememesi, model performansının yetersiz olması, doğal dil işleme algoritmalarının uygulanmasında sorunlar, değerlendirmede veri yetersizliği (ekrandan, 00:50:00); tedbirler: alternatif API ve yedek veri setleri, model ve öznitelik mühendisliği değişikliği, daha basit algoritmalar ya da başka kütüphaneler, sentetik veri.
  - Yapay zekânın kullanım alanları: doğal dil işleme, makine öğrenmesi, duygu (sentiment) analizi, görüntü ve video analizi, veri doğrulama ve çapraz kontrol.
- İş süreçlerinde robotik süreç otomasyonu (RPA)
  - RPA, kural tabanlı, tekrarlı ve katma değeri düşük bilgisayar işlerinin yazılım robotlarına öğretilmesidir; robotlar 7/24 yorulmadan çalışır, çalışan daha yaratıcı işlere yönelir.
  - Yazılım robotları klasör taşıyabilir, dosya açıp okuyabilir, veri girişi yapabilir, e-posta alıp gönderebilir; slayta göre küresel yöneticilerin %63'ü RPA'yı dijital dönüşümün önemli bir bileşeni olarak görür (ekrandan, 01:00:00).
  - Özel amaçlı yapay zekâ (bir modelin belirli bir iş için eğitilmesi) ile üretken yapay zekâ (istemle bilgi çıkarılması) ayrımı yapılır; OCR ve belge anlama araçları taranmış belgelerden veri almayı sağlar.
  - Deney: ad, soyad, adres, e-posta, şirket, meslek ve telefon alanlı bir veri kümesi dinamik bir web formuna girilir. Süreç akışı: site açılır, alanlar sırayla doldurulur, "Submit butonu var mı?" kararında evetse sonraki satıra dönülür, hayırsa süreç biter (ekrandan, 01:05:00). Form her gönderimde alanların yerini değiştirse de robot alanları HTML özniteliklerinden bulduğu için doğru doldurur.
  - Bulgu: insan bir formu 200 saniyeye yakın sürede, robot 10-20 saniyede doldurur.
  - RPA artıları: verimlilik artışı, maliyet düşüşü, hata oranında azalma, gelecek iyileştirmeler için temel (ekrandan, 01:10:00).
  - Riskler: güvenlik ve gizlilik, sistem entegrasyonu, hatalı bot yapılandırması, kötü niyetli çalışanlar, çalışan direnci; tedbirler: güçlü kimlik doğrulama, şifreli iletim, düzenli güvenlik denetimi ve güncelleme, eğitim.
- Sepet analiziyle müşteri davranışlarının modellenmesi
  - Sepet analizi, müşterilerin birlikte satın aldığı ürünlerin analizidir; amaç müşteri davranışını anlamak, segmentasyon ve kişiselleştirilmiş pazarlama, raf düzeni, promosyon ve stok yönetimini desteklemektir.
  - Yöntem: farklı sektörlerdeki firmaların satış noktası ve e-ticaret verilerinin toplanması, veri temizleme ve hazırlama (ekrandan, 01:25:00), frekans analizi ve ürün kategorisi analizi, ardından Apriori algoritması (birlikte satın alma ilişkileri), sınır durumu analizi, kümeleme ve derin öğrenmeyle modelleme.
  - Proje 13 aydır: ilk 6 ay gereksinim ve yöntem belirleme, sonraki 7 ay uygulama; 10 iş paketi (proje yönetimi ve ekip, literatür taraması, gerekçe, veri kaynakları ve API erişimi, veri toplama ve temizleme, yöntem, modelleme, performans değerlendirme, sonuçların yorumu, raporlama).
  - Riskler: yetersiz veri kalitesi, modelleme karmaşıklığı, gizlilik ve güvenlik, teknolojik altyapı, yönetim, zaman ve bütçe aşımı, paydaş beklentileri.
  - Yayılım: proje web sayfası, seminer, sosyal medya, makale, proje tanıtım günü (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Yöntemde "ne yapılacağı" somut olmalı
  - Adalet önerisinde hoca, geliştirilecek yapay zekâ modelinin tam olarak ne yapacağını sordu. Fikrin güzel ama uygulamasının zor olduğunu, örneğin basit bir sınıflandırma modelinde önyargısız ve şeffaf veriyle bir model geliştirmek gibi somut bir hedefin tanımlanabileceğini söyledi.
- Model seçimi belirtilmeli
  - Sahte haber önerisinde "derin öğrenme kullanacağız" demenin yetmediğini, derin öğrenmede ve doğal dil işlemede çok sayıda model ve görev olduğunu, "şu modeli şu iş için kullanacağız" biçiminde yazmanın daha iyi olduğunu vurguladı.
- Kaynaklar sunulan iddiaları desteklemeli
  - Sunumda geçen veri seti ve makalenin raporun kaynakçasında bulunması gerektiğini belirtti.

## Kısa Tekrar Notları

- Proje önerisinin iskeleti: özgün değer, yöntem, proje yönetimi (iş paketleri, zaman çizelgesi, risk ve tedbir, olanaklar), yaygın etki, bütçe.
- Yapay zekâda adalet: önyargı kaynakları veri, temsil ve tasarımdır; giderme yolları veri dengeleme ve eğitimde adalet kısıtlarıdır; ölçütler demografik eşitlik ve fırsat eşitliğidir.
- Sahte haber: web kazıma ve API ile veri, hazır etiketli veri seti, klasik sınıflandırıcıların karşılaştırılması (en iyisi SVM), NLP ve derin öğrenmeyle hibrit yaklaşım.
- RPA: kural tabanlı tekrarlı işlerin yazılım robotuyla yapılması; deneyde insan yaklaşık 200 s, robot 10-20 s.
- Sepet analizi: birlikte satın alma ilişkileri (Apriori), kümeleme, segmentasyon.
- Risk tablosunda her riskin karşısında bir B planı (tedbir) yazılmalıdır.

## Detaylı Açıklamalar

- Bu ders, dönem projesi olarak hazırlanan araştırma projesi önerilerinin sunulduğu son oturumlardan biridir. Her grup önerisini bölüm bölüm farklı üyelerle sunar. Sunumların ortak yanı, bir önerinin yalnız fikirden değil, ölçülebilir hedeflerden, adım adım bir yöntemden, kim tarafından ne zaman yapılacağını gösteren bir iş-zaman çizelgesinden, risklere karşı tedbirlerden ve gerekçelendirilmiş bir bütçeden oluşmasıdır.
- Adalet ve şeffaflık önerisinde grup, kendi geliştirecekleri modeli başka yapay zekâ sistemlerinin kararlarını etik kurallara göre denetleyen bir sistem olarak tanımladı ve sürücüsüz araçların kaza anındaki kararlarını örnek verdi. Hoca da iki seçenek arasında kalan bir karar ikilemini örnek gösterdi: bir insan kendi yakınını kurtarmayı seçebilir, oysa yapay zekânın bu durumda nasıl karar verdiğinin adil ve açıklanabilir olması önemlidir. Hoca fikri beğendi ama somut bir modelle (ör. bir sınıflandırma problemi) sınanabilir hale getirilmesini önerdi.
- Sahte haber önerisinde veri toplama, modelleme ve değerlendirme ayrıntılı anlatıldı. Hoca sorularında derin öğrenmede hangi modelin ne amaçla kullanılacağını sordu; grup metin sınıflandırma için yapay sinir ağlarını, görüntü ve videodaki sahteliği bulmak için evrişimli sinir ağlarını (CNN) ve Transformer modellerini saydı. <!-- BELİRSİZ: altyazıda "transfer modelleri" geçiyor; Transformer ya da transfer öğrenme kastedilmiş olabilir. -->
- RPA önerisi, deneye dayalı bir bildiri biçiminde (giriş, materyal ve yöntem, bulgular, tartışma, sonuç) sunuldu ve sonunda canlı bir demo yapıldı: robot test verilerini Excel'den okuyup bir veri tablosuna (DataTable) aktardı, tarayıcıyı açıp her satırı forma girdi ve sonuçta alanların doğruluğunu raporladı. RPA aracı seçiminin gerekçesi olarak sektör analiz raporundaki (Gartner Magic Quadrant) lider konumu gösterildi.
- Sepet analizi önerisinde veri toplama ve temizlemenin projenin en önemli adımı olduğu vurgulandı; modelleme için birliktelik kuralı madenciliği (Apriori) ve kümeleme önerildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
