# Ders 9 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci proje önerisi sunumları (Zoom kaydı)
  - Derste konu anlatımı yapılmaz; dört grup dönem boyunca hazırladıkları araştırma projesi önerilerini TÜBİTAK 1001 başvuru yapısında sunar (bir grubun slayt altbilgisinde "Araştırma Yöntemleri ve Bilimsel Etik | Tübitak 1001 Proje Sunumu" yazar, ekrandan, 00:55:00).
  - Her sunumdan sonra hoca slaytları hızlıca birlikte gözden geçirir ve biçim, araştırma sorusu ve yöntem üzerine geri bildirim verir.
  - Sunumların ortak omurgası: giriş ve motivasyon, özgün değer, araştırma sorusu ve hipotez, amaç ve hedefler, yöntem, iş paketleri ve zaman çizelgesi, risk yönetimi (B planı), yaygın etki ve öngörülen çıktılar, bütçe, kaynakça.
- Sunum 1: Büyük dil modelleri ve klinik karar verme
  - Konu: Türkçe veriyle ince ayar (fine-tuning) yapılmış büyük dil modelleriyle (LLM) hasta ile sağlık profesyoneli arasındaki iletişimi iyileştiren bir sağlık yardımcısı.
  - Araştırma sorusu: Türkçe ince ayarlı LLM'lerin kullanımı hasta-sağlık profesyoneli iletişimini nasıl iyileştirebilir ve tedavi süreçlerine nasıl katkı sağlar? Hipotez: Türkçe LLM'ler bu alanda faydalı olacaktır.
  - Etik sorunlar: hasta verilerinin teşhiste ya da sonradan pekiştirmeli eğitimde kullanılmasının etik olup olmadığı; yanlış teşhiste sorumluluğun kime ait olduğu; yanlı eğitilmiş modelin kitleleri yönlendirebilmesi; halüsinasyon (yanlış bilgi üretme).
  - Yöntem adımları (ekrandan, 00:10:00): ön çalışma, iş paketleri ilişkilendirme, model eğitimi (fine-tuning), anket ve geri bildirim formları, kullanıcı testleri ve geri bildirim toplama, final değerlendirme ve raporlama.
  - Karma (nicel + nitel) yöntem: bağımsız değişkenler (ince ayar, veri setinin boyutu ve kalitesi, öğrenme oranı, batch boyutu gibi eğitim parametreleri); bağımlı değişkenler (model doğruluğu, kullanıcı memnuniyeti); nicel analizde doğruluk, recall, F1; nitel analizde tematik analiz ve kullanıcı görüşleri.
  - Altı iş paketi, toplam 36 ay: planlama ve ekip, literatür taraması, araştırma yönteminin geliştirilmesi ve pilot test, veri toplama ve analiz, uygulama geliştirme ve test, sonuçların değerlendirilmesi ve paylaşımı.
  - Literatürdeki performans: Almanac adlı klinik modelin olgusallık, tamlık ve tercih metriklerinde Bard, Bing ve GPT-4'e göre daha iyi, doğru atıf yüzdesinde %80'in üzerinde ve kötü niyetli istemlere karşı %100 dirençli olduğu aktarılır; uzun klinik metinler için Clinical Longformer ve Clinical BigBird gibi uzun bağlamlı modeller.
  - Gelecek vizyonu akışı (ekrandan, 00:20:00): hasta → hasta verileri → LLM analizi → hemşire/hasta bakıcı → tedavi kararları; tedaviye tepki sonuçları yeniden LLM'e döner ve tedavi ayarlanır (sürekli öğrenme döngüsü).
- Sunum 2: Yapay zekâ destekli çevrim içi terapi uygulaması
  - Konu: çevrim içi terapide danışanın yüz ifadeleri ve biyosinyallerinden (kan basıncı, kalp atışı, solunum sıklığı) duygu tespiti yapıp psikoloğa gerçek zamanlı bilgi veren hibrit (yapay zekâ + insan terapist) sistem.
  - Benzer uygulamalar (ekrandan, 00:25:00): Talkspace ve Ginger (lisanslı terapistle çevrim içi terapi, yapay zekâ yok), Wysa ve Tess (yapay zekâ terapist).
  - Yöntem: Eulerian Video Magnification ile videodaki küçük renk değişimleri ve mikro hareketler zamansal filtreleme (temporal filtering) ile büyütülür; yüzdeki kan akışından kan basıncı ve stres seviyesi gibi değerler kestirilir (ekrandan, 00:30:00). Asıl Ar-Ge yükü algoritmanın hızlandırılmasıdır.
  - Yüz ve göz/ağız tespiti için Haar Cascade sınıflandırıcı: integral görüntüyle bölgesel yoğunluk hızlı hesaplanır; AdaBoost zayıf sınıflandırıcıları birleştirip güçlü bir sınıflandırıcı oluşturur.
  - Doğrulama: algoritmanın ölçümleri akıllı bileklik ölçümleriyle karşılaştırılarak test edilir.
  - Risk tablosu ve bütçe tablosu ekrandan alınmıştır (Detaylı Açıklamalar).
- Sunum 3: Derin öğrenme ile meme kanserinde erken teşhis (TÜBİTAK 1001)
  - Literatürde meme görüntüleme analizi üç kategoride incelenir: sınıflandırma (CNN, DenseNet, dikkat tabanlı görüntü dönüştürücüleri, GAN, 3B U-Net), tespit (Faster R-CNN, YOLO, RetinaNet), segmentasyon (U-Net).
  - Problem: etiketli veri eksikliği. Öneri: yarı denetimli autoencoder ile az miktardaki etiketli veriden alınan bilgiyle etiketsiz verilerin de veri kümesine katılması.
  - Veri setleri: etiketsiz RSNA (yaklaşık 8000 katılımcı) ve etiketli bir set (1566 katılımcı, farklı lezyonlar nedeniyle 6671 hasta kaydı gibi görünür).
  - Görüntü ön işleme: 80 çalışmayı inceleyen bir derlemeye göre en sık kullanılan adımlar (ekrandan, 00:55:00).
  - Mimari: autoencoder'ın kodlayıcı-gizli katman-kod çözücü yapısı; autoencoder çıktıları U-Net'e girdi olarak verilir, U-Net'in atlama (skip) bağlantıları daha keskin segmentasyon sağlar.
  - Dört iş paketi: araştırma ve analiz, model geliştirme ve test, uygulama ve validasyon, dağıtım ve eğitim (ekrandan, 01:00:00).
- Sunum 4: Borsa İstanbul teknoloji şirketlerinde finansal başarı tahmini
  - Veri: Kamuyu Aydınlatma Platformu'ndaki (KAP) finansal rapor bildirimleri; işlenebilir veri için XML tabanlı uluslararası standart XBRL (eXtensible Business Reporting Language) formatı. Teknoloji sektöründe 68 şirket.
  - Yöntemler: Facebook Prophet (zaman serisi; eksik veri ve aykırı değerlere dayanıklı), LSTM (uzun dönem bağımlılıkları saklayan yinelemeli sinir ağı), karar ağacı (entropi ile en faydalı finansal kalemlerin seçimi).
  - Özgün değer: yalnız zaman serisi tahmini yapan önceki çalışmalardan farklı olarak tahmin sonucuna göre karar/aksiyon önerisi sunan sistem.
- Hocanın geri bildirimleri
  - Slaytlarda uzun cümleler yerine ana noktalar yazılmalı, ayrıntıyı konuşmacı anlatmalı.
  - Alıntıda nokta, kaynak göstergesinden sonra konur.
  - İyi araştırma sorusu literatürdeki bir boşluktan (gap) çıkar; betimleyici ("nelerdir?") sorular yerine "nasıl?" ve "neden?" soruları tercih edilir; yöntem araştırma sorusunu cevaplayabilecek sonuçlar üretmelidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Araştırma sorusu nasıl kurulur
  - Önce literatürde karşılaşılan zorluklar görülür, bunlardan bir araştırma boşluğu çıkarılır, sonra bu boşluğu kapatmaya yönelik soru yazılır. "Karşılaşılan zorluklar nelerdir?" sorusu bir başlangıç adımıdır, araştırma sorusunun kendisi değildir.
  - "Şunlar nelerdir?" gibi betimleyici "what" soruları uygun değildir; "how" ve "why" ile başlayan sorular genelde iyi araştırma sorularıdır.
  - İyi araştırma sorusu örnekleri için bu konudaki kaynaklara ve makalelerde soruların nasıl sorulduğuna bakılmalıdır.
- Yöntem ile araştırma sorusunun uyumu
  - Önceki yöntemler nasıldır, nasıl geliştirilebilir ve seçilen yöntem uygulandığında araştırma sorusuna cevap verecek sonuçlar elde edilebilir mi? Araştırmada genelde böyle olması gerekir.
- Sunum ve yazım biçimi
  - Slaytlarda çok fazla metin olmamalı; özellikle ilk slaytlar kısaltılabilir, konuşmacı anlatır.
  - Alıntı yapılan cümlede nokta, kaynak göstergesinden sonra konur (cümle "...vaat etmektedir" diye bitip noktadan sonra kaynak gelmez). Makale ve rapor yazarken de buna dikkat edilmelidir.

## Kısa Tekrar Notları

- Proje önerisi omurgası: motivasyon, özgün değer, araştırma sorusu/hipotez, amaç-hedef, yöntem, iş paketleri, zaman çizelgesi, risk ve B planı, yaygın etki, bütçe, kaynakça.
- Araştırma sorusu: boşluk → soru; "nasıl/neden" soruları; betimleyici sorulardan kaçın.
- Yöntem, araştırma sorusunu cevaplayabilecek sonuç üretmeli.
- Slaytta ana nokta, sözlü anlatımda ayrıntı.
- Alıntıda nokta kaynak göstergesinden sonra.
- Karma yöntem: nicel (doğruluk, recall, F1) + nitel (tematik analiz, kullanıcı görüşü).
- Bağımsız değişken: deneyde değiştirilen (veri boyutu, öğrenme oranı); bağımlı değişken: ölçülen (doğruluk, memnuniyet).
- Risk tablosu: iş paketi no, riskin tanımı, alınacak tedbir (B planı).
- Eulerian Video Magnification: zamansal filtreleme ile videodaki görünmez renk/hareket değişimlerini büyütür.
- Haar Cascade: integral görüntü + AdaBoost ile hızlı yüz/göz tespiti.
- Etiket azlığında yarı denetimli autoencoder; segmentasyonda U-Net ve skip bağlantıları.
- XBRL: finansal raporlar için XML tabanlı standart; Prophet, LSTM ve entropi tabanlı karar ağacı.

## Detaylı Açıklamalar

- Sunum 1 ayrıntıları (LLM ile sağlık yardımcısı)
  - Grup, LLM'lerin hasta iletişimi, teşhis, araştırma ve analizde yardımcı olabileceğini; tıp alanındaki çok sayıda makale ve çalışmanın dil modellerine veri kaynağı olduğunu belirtir. Bir makaleden alınan örnekte bir modelin hasta yakınmasına koyduğu teşhis ile doktorun gerçek teşhisi karşılaştırılır ve uyumlu olduğu gösterilir. <!-- BELİRSİZ: modelin adı altyazıda "Creve Short" (ve daha iyi eğitilmiş "Long" sürümü) diye geçiyor; slayt karesi yok, gerçek adı doğrulanamadı. -->
  - Hedefler: geliştirme (Türkçe ince ayarlı LLM tabanlı sağlık yardımcısı), erişilebilirlik (web ve mobil uygulama), doğruluk (sağlık profesyonelleriyle sürekli kalite kontrolü), eğitim (kullanıcıyı bilinçlendirme), geri bildirim ve iyileştirme, yaygınlaştırma (üniversite ve hastanelerle iş birliği).
  - Veri toplama araçları: Türkçe sağlık veri setleri (sağlık formları, medikal makaleler, hasta kayıtları), anket ve geri bildirim formları.
  - Risk-tedbir örnekleri: ekip içi iş yükü ve uyum sorunu → düzenli toplantı ve tanımlı roller; yöntemden beklenen verim alınamaması → pilot test ve gerekirse yöntem değişikliği; veri gizliliği ve güvenliği → güvenlik protokolleri ve şifreleme; uygulamanın kullanıcı beklentisini karşılamaması → beta aşamasında kullanıcı geri bildirimi.
  - Çıktıların paylaşımı (ekrandan, 00:15:00): çalıştay (sağlık profesyonelleri ve araştırmacılar, projenin 12. ayında 1 gün), eğitim seminerleri (sağlık profesyonelleri, dil bilimciler, mühendisler; 6. ve 18. ayda 1 hafta), web sayfası ve sosyal medya (tüm proje boyunca), makale yayınları (proje sonrası ve sürekli).
  - Uzun klinik metinler: LLM yalnız soruları kendi bilgisiyle cevaplamaz, doktorlar için literatür taraması, hasta kaydı ve klinik not incelemesi de yapabilir; bunun için yüksek token kapasiteli modeller gerekir. Sağlık alanında özel eğitilmiş modellerin klasik modellere göre farklı veri setlerinde yaklaşık %5, soru cevaplamada yer yer %15'e varan başarım farkı olduğu aktarılır. <!-- BELİRSİZ: soru cevaplama metrikleri altyazıda "Exec, Match ve Quesson Enzürek'te bir de F1" diye geçiyor; büyük olasılıkla Exact Match ve F1, ama tablo karesi yok. -->
- Sunum 2 ayrıntıları (çevrim içi terapi)
  - Özgün değer: pandemiyle yaygınlaşan çevrim içi terapide danışan ile danışman arasında "sanal duvar" oluşması ve duygusal derinliğin azalması; yapay zekâ analizleriyle psikoloğa ek bilgi verilerek empatik bağın güçlendirilmesi.
  - Araştırma soruları: bu entegrasyon iletişim engellerini nasıl etkiler ve terapi verimliliğine katkısı nedir; toplanan verilerin uzun vadeli tedavi sonuçlarına etkisi nedir; araçların etkisi demografik gruplar (cinsiyet, kültürel arka plan) arasında tutarlı mıdır.
  - Proje uygulama planı (ekrandan, 00:35:00): proje ekibi → yazılım geliştirme (Eulerian Video Magnification entegrasyonu, web sitesi, mobil uygulama) → ilk testler → kullanıcı geri bildirimi → geliştirmeler için geri bildirim → güvenlik ve veri koruma incelemesi → güvenlik önerileri → son testler → ürünün nihai sürümü.
  - Risk yönetimi (ekrandan, 00:40:00):

    | İP No | Riskin tanımı | Alınacak tedbir (B planı) |
    |---|---|---|
    | 1 | Bütçenin aşılması ile maddi kesinti ve projenin aksaması | Ek gelir kaynağı için başka bir kuruluşla anlaşmak |
    | 2 | Dağıtım konumlarında ağ güvenliğinin yetersizliğinden veri kaybı veya veri değişikliği | Geçici olarak o bölgede hizmeti kaldırmak, altyapı için internet sağlayıcıyla konuşmak |
    | 3 | Yoğun günlerde aşırı yük nedeniyle web sitesi ve mobil uygulamanın yavaşlaması veya kopması | Önemli bölgelerde hizmeti sürdürüp diğer bölgelerde bir süre kapatmak |
    | 4 | Yoğun siber saldırılarda sistem hataları ve veri hırsızlığı | Saldırı geçene kadar sistemi kapatmak, sonra gerekli önlemleri almak |

  - Bütçe (ekrandan, 00:45:00): Ar-Ge personel ücretleri 250.000 TL; yazılım lisansları (IDE lisansları ve uygulama mağazası hesapları) 80.000 TL; donanım ve sunucu 410.000 TL; siber güvenlik ve veri koruma (penetrasyon testleri dahil) 150.000 TL; test ve değerlendirme 25.000 TL. Kalemlerin toplamı 915.000 TL'dir (toplam derste söylenmedi, tablodan hesaplandı).
- Sunum 3 ayrıntıları (meme kanseri)
  - Görüntü ön işleme tablosu (ekrandan, 00:55:00), 80 çalışmada kullanım sayısı: görüntü artırma 45 (döndürme, çevirme, gürültü ekleme, parça oluşturma, SMOTE), ROI çıkarımı 30 (bölge büyütme, Otsu, Markov rastgele alanı), ölçekleme 20 (Gauss piramidi, bikübik/bilineer interpolasyon), normalizasyon ve iyileştirme 25 (histogram eşitleme, medyan filtre, log dönüşümü), artefakt giderme 6, boya normalizasyonu 12. Bir çalışma birden çok yöntem kullanabildiği için sayıların toplamı 80'i aşar.
  - Riskler ve tedbirler: veri yetersizliği → ek veri toplama aşaması; modelin öğrenememesi → ek optimizasyon, farklı öğrenme yaklaşımı veya model değişikliği; gerçek dünya verisinde başarısızlık → düzenli doğrulama, hiperparametre güncelleme; dağıtım ve eğitim sorunu → sağlık kuruluşlarıyla iş birliği ve eğitim materyalleri.
  - Öngörülen çıktılar: dergi ve uluslararası konferans yayınları, sağlık kuruluşlarına lisanslanabilir ürün, 4 yüksek lisans tezi; etkiler toplumsal, ekonomik ve ulusal güvenlik başlıklarında verilir (ekrandan, 01:05:00).
- Sunum 4 ayrıntıları (finansal başarı tahmini)
  - KAP, borsanın resmi bildirim platformudur; şirketler mali durumlarını belirli dönemlerde bildirmek zorundadır (ekrandan, 01:15:00). HTML çıktısından işlenebilir veri elde etmek zordur; XBRL anahtar-değer biçiminde, çok dilli ve standart yapılı veri sunar, ancak grup bu verinin KAP'ın ücretli API'leri üzerinden alınabildiğini belirtir.
  - Prophet, Facebook'un Veri Bilimi Ekibi tarafından geliştirilmiş zaman serisi tahmin aracıdır (Taylor ve Letham, 2017; ekrandan, 01:20:00); finansal tabloların periyodik yayımlanması zaman serisi yöntemlerine uygundur.
  - Karar ağacı tek başına model olarak değil, entropi hesabıyla en faydalı finansal kalemleri seçip diğer iki algoritmaya girdi hazırlamak için önerilir (ekrandan, 01:35:00).
  - Örnek kâr/zarar tablosu (ekrandan, 01:25:00): hasılat, satışların maliyeti, brüt kâr, esas faaliyet kârı, net dönem kârı gibi kalemler 2020-2023 yılları için verilir; brüt kâr = hasılat − satışların maliyeti ilişkisi tablodaki dört yılda da tutar (python ile kontrol edildi).
  - Çıktılar (ekrandan, 01:30:00): 1 ulusal, 1 uluslararası dergi makalesi ve 2 konferans bildirisi; tanıtım için projenin 24. ayında seminer, 36. ayında çalıştay.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
