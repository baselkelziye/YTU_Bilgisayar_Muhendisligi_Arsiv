# Ders 13 Çalışma Özeti

## Genel Konular

- Oturumun biçimi: proje önerisi sunumları (TÜBİTAK 1512 simülasyonu)
  - Bu kayıt konu anlatımı değil, dönem projesi olarak hazırlanan girişimcilik destek (TÜBİTAK 1512 tarzı) proje önerilerinin sunulduğu bir Zoom oturumudur. Slaytlar öğrencilerin ekran paylaşımından gelir. Altı grup sırayla sunum yapar; hoca yalnız bir sunumdan sonra soru sorar, bu oturumda genel bir değerlendirme yapılmaz.
  - Sunumların hepsi aynı iskeleti izler: problem ve gerekçe (istatistiklerle), önerilen çözüm ve temel modüller, teknik mimari, hedef kitle, rakip analizi ve ayrışma noktaları, iş modeli ve gelir kalemleri, iş paketleri ve zaman planı, bütçe dağılımı, başarı ölçütleri, ekip ve görev dağılımı.
- Sunum 1: Yapay zeka destekli kanser destek ve erken teşhis platformu (OncoCare)
  - Modüller: hasta ve yakınlarının mesajlarından duygu durumu (anksiyete, stres, moral, motivasyon) çıkaran yapay zeka asistanı (ekrandan, 00:15:00); uzman hekimlerden oluşan erken teşhis konseyi; el muayenesi farkındalık animasyonları; uzmanlarca teyit edilmiş bilgi köşesi (ekrandan, 00:25:00); evde bakım hizmetleri; hatırlatma bildirimleri.
  - Hibrit iş modeli: abonelik + hizmet komisyonu + kurumsal işbirlikleri; altı gelir kalemi (ekrandan, 00:20:00).
  - Hocanın sorusu: yapay zeka çıktısı kullanıcıya gitmeden önce doktor tarafından doğrulanacak mı? Cevap: soru havuzu yapay zekayla filtrelenip benzer sorular gruplanacak, yayından önce doktor onayından geçecek.
- Sunum 2: Çok modlu akıllı gözlük (Seçici Görü)
  - Tek gözlükte otomatik mavi ışık filtresi, polarize güneş modu, gece görüşü ve parlama önleme (anti-glare), ortam ışığına göre otomatik mod yönetimi ve Bluetooth bağlantısı (ekrandan, 00:30:00).
  - Lens üç katmanlıdır: ortada voltaj uygulanınca kararan elektrokromik cam (güneş modu), önünde ve arkasında mavi ışık filtresi ve parlama önleyici kaplama. Işık sensörü verisine göre cama sinyal gönderilir; yanlış tetiklenmeye karşı elle mod tuşu ve mobil uygulama eklenir.
  - Konumlandırma iki eksenli bir haritayla gösterilir (optik koruma ve akıllı fonksiyonlar) (ekrandan, 00:35:00). 12 aylık plan dört iş paketine (WP1-WP4) ayrılır (ekrandan, 00:40:00).
- Sunum 3: Yapay zeka kullanımını gerçek zamanlı etik açıdan denetleyen tarayıcı eklentisi (Veri Bilinci Asistanı)
  - Kullanıcı yapay zeka aracına metin yazarken kişisel veri, kurumsal bilgi ve etik risk içeren kısımları anında işaretler; engellemez, gerekçe ve öneriyle uyarır. KVKK uyumu tasarımın merkezindedir, Türkçe odaklıdır.
  - Bileşenler: tarayıcı eklentisi, NLP tabanlı metin analiz modülü, etik risk sınıflandırıcısı, etik skor üretici, bildirim arayüzü.
  - Fikri haklar üç katmanlı korunur: kod için telif, ad ve görsel kimlik için marka tescili, etik analiz motorunun geliştirme bilgisi (know-how). Riskler: yanlış sınıflandırma, tutarsız sonuçlar, mevzuat değişiklikleri.
- Sunum 4: Rehberli çekimle araç hasar tespiti (AutoSpect)
  - Çıkış noktası GIGO (çöp giren çöp çıkar) sorunu (ekrandan, 01:05:00): rakipler kötü fotoğraf geldikten sonra müdahale eder (reaktif), önerilen sistem fotoğraf çekilirken kullanıcıyı yönlendirir (proaktif, cihaz üzerinde, AR destekli).
  - Ekosistem: rehberli görüntü yakalama (GIA) modülü, çekirdek analitik motoru, kurumsal web portalı, ERP/CRM entegrasyon katmanı (ekrandan, 01:10:00). Rakip karşılaştırma tablosu (ekrandan, 01:15:00) ve hibe bütçe dağılımı (ekrandan, 01:20:00) verilir.
- Sunum 5: Yapay zeka destekli sosyal kaygı tespit uygulaması
  - Dijital fenotipleme: pasif veri (ekran süresi API'leri), aktif veri (Liebowitz Sosyal Kaygı Ölçeği tabanlı anlık duygu bildirimleri), kestirimsel analiz ve kişiselleştirilmiş içgörü (ekrandan, 01:25:00). Engelleyici değil, karar destek sistemidir.
  - Teknik: React Native, Python, PostgreSQL, CRISP-DM metodolojisi, XGBoost; başarı ölçütleri (%95 API veri doğruluğu, en az %75 tahmin doğruluğu, %1'in altında çökme). Freemium ve B2B lisanslama (ekrandan, 01:30:00).
- Sunum 6: Kivi üretiminde yapay zeka destekli erken uyarı ve kalite izleme sistemi
  - Üç sorun: geç fark edilen hastalıklar, sulama arızasından kaynaklanan bitki stresi, deforme meyvenin elle ayıklanması. Çözüm: drone ile periyodik tarama, buluta aktarım, CNN tabanlı modellerle analiz, mobil bildirim (ekrandan, 01:40:00).
  - Ayrıntılı maliyet tablosu (ekrandan, 01:45:00), beş iş paketli 12 aylık plan ve ölçülebilir başarı ölçütleri (hastalık tespitinde %85, deformasyonda %80 doğruluk).

## Hocanın Özellikle Vurguladığı Kısımlar

- Yapay zeka çıktısının doğrulanması
  - Sağlık gibi kritik alanda "doğrulanmış bilgi" iddiası netleştirilmelidir: sistemde yapay zeka var mı, varsa çıktısı kullanıcıya gitmeden önce uzman (doktor) onayından geçiyor mu? Hoca, cevap net olana kadar soruyu yineler; önemli olan sürecin açıkça tanımlanmasıdır.
- Sunum süresi
  - Hoca iki sunumda süreyi hatırlatır; sunumlar verilen sürede bitirilecek biçimde planlanmalıdır.

## Kısa Tekrar Notları

- Proje önerisi sunum iskeleti: problem, çözüm, teknik mimari, hedef kitle, rakip analizi, iş modeli, iş paketleri ve zaman planı, bütçe, başarı ölçütleri, riskler, ekip.
- Rakiplerden farkı göstermenin iki yolu: iki eksenli konumlandırma haritası (Sunum 2) ve özellik bazlı karşılaştırma tablosu (Sunum 4).
- Başarı ölçütleri sayısal ve takip edilebilir verilir (doğruluk yüzdesi, çökme oranı, gecikme süresi, memnuniyet oranı).
- Bütçede yazılım projelerinde en büyük kalem genelde personel gideridir (Sunum 5'te yaklaşık %73, Sunum 6'da %70).
- Fikri mülkiyet katmanları: telif (kod), marka (ad ve görsel kimlik), know-how (geliştirme süreci).
- Yapay zeka içeren bir öneride çıktının doğrulama süreci açıkça tanımlanmalıdır.
- GIGO: girdi kalitesi çıktı kalitesini belirler; özellikle görüntü işlemede.

## Detaylı Açıklamalar

- Sunumlarda ortak yapı ve proje önerisi mantığı
  - Bu oturum, önceki derslerde işlenen proje önerisi hazırlama konusunun uygulamasıdır. Her grup, bir destek programına başvuruyormuş gibi önce sorunu sayısal verilerle gerekçelendirir (ör. dünya ve Türkiye kanser istatistikleri, sosyal medya kullanıcı sayısı ve günlük kullanım süresi, kivi üretim ve verimlilik verileri), sonra çözümü modüllere ayırır, ardından nasıl yapılacağını (teknoloji yığını, iş paketleri), kime satılacağını (hedef kitle, pazar) ve neye mal olacağını (bütçe) gösterir.
- Sunum 1 (kanser destek platformu)
  - Yapay zeka asistanı, mesajlardan duygu durumunu tespit edip kişiselleştirilmiş psikolojik yönlendirme, nefes egzersizleri, motivasyon cümleleri ve günlük destek önerileri sunar; zaman içindeki duygu değişimlerini izleyip riskli durumda psikolog desteğine yönlendirir (ekrandan, 00:15:00).
  - Gelir kalemleri (ekrandan, 00:20:00): premium üyelik, uzman görüşme komisyonları, erken teşhis konseyi ücretleri, evde bakım hizmetleri, kurumsal sponsorluk ve reklam, kurumsal paketler (hastane, klinik, sigorta).
  - Takvim 12 aydır: analiz, tasarım ve veri hazırlığı, mobil uygulama ve yapay zeka modeli geliştirme, entegrasyon ve pilot, geri bildirimle iyileştirme, lansman.
- Sunum 2 (akıllı gözlük)
  - Konumlandırma haritasında (ekrandan, 00:35:00) geleneksel gözlükler (tek amaçlı, akıllı özellik yok), Bluetooth destekli gözlükler (ses odaklı, gelişmiş optik filtre yok) ve standart gözlükler ile önerilen hibrit model karşılaştırılır.
  - Prototip üç aşamada ilerler: temel optik modüllerin çalıştığı alfa prototip; ağırlık ve batarya dengesinin kurulup standart çerçeveye sığdırılması; standartlara uygun, seri üretime hazır ürün.
  - Hedefler: %35 mavi ışık filtreleme, uluslararası standartlara uygun UV koruması, 70 gramdan hafif gövde, 4 saatten uzun pil ömrü, 50 ms altı görüntü işleme gecikmesi.
  - İş paketleri (ekrandan, 00:40:00): WP1 optik modül geliştirme ve doğrulama, WP2 elektronik donanım ve Bluetooth entegrasyonu, WP3 endüstriyel tasarım, mekanik prototip ve ergonomi, WP4 yazılım ve mobil uygulama geliştirme (en uzun paket).
- Sunum 3 (etik denetim eklentisi)
  - Ölçeklenme (ekrandan, 01:00:00): 0-6 ay prototip, 6-12 ay pilot kullanım, 1-2 yıl SaaS satış, üniversiteler ve kurumlarla genişleme. Prototip döneminde başarı; uyarıların isabeti, yanlış alarm oranı ve kullanıcının uyarıyı faydalı bulma oranıyla izlenir.
- Sunum 4 (araç hasar tespiti)
  - Rakip tablosu (ekrandan, 01:15:00) dört yetkinliği karşılaştırır: GIGO sorunu, çekim yönlendirme, kalite kontrolü (sunucu tarafı ve cihaz üzerinde), kullanıcı profili.
  - Gelir modeli: kurumsal abonelik, kullanım başına (dosya başına) ödeme, kurumsal entegrasyon ve danışmanlık.
  - Hibe bütçesi (ekrandan, 01:20:00): alet-teçhizat-yazılım %39, danışmanlık %31, personel %21, malzeme %8, seyahat %1.
- Sunum 5 (sosyal kaygı)
  - Hedef kitle 18-35 yaş Z ve Y kuşağıdır (üniversite öğrencileri, beyaz yakalılar) (ekrandan, 01:30:00). Talep edilen bütçe 900 bin TL, personel gideri 660 bin TL (yaklaşık %73,3).
- Sunum 6 (kivi)
  - Maliyet tablosu toplamı 233.778,27 TL'dir (ekrandan, 01:45:00); kalemler toplandığında aynı sonuç çıkar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
