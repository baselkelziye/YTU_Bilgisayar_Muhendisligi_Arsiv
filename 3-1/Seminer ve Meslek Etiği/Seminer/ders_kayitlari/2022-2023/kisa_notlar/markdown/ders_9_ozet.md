# Ders 9 Çalışma Özeti

## Genel Konular

- Dersin biçimi
  - Ders Zoom üzerinden yapıldı ve tamamen öğrenci sunumlarına ayrıldı. Yedi öğrenci kısa sunum yaptı. İlk sunumlardan sonra hoca önce dinleyicilere söz verdi, soru gelmeyince kendisi sorular sorup konuyu tartışmaya açtı; son sunumlarda zaman darlığı nedeniyle yalnız kısa yorumlar yaptı.
- Öğrenci sunumu: RTX ve DLSS teknolojilerinin oyun endüstrisindeki önemi
  - RTX, ışın izleme (ray tracing) tekniğini gerçek zamanlı oyunlara taşıyan ekran kartı teknolojisidir. Işın izlemede ışık, kaynağından çıkıp yüzeylerden sekerek izlenen bir yol olarak hesaplanır; böylece gölge ve ışıklandırma çok daha gerçekçi olur. Teknik daha önce film endüstrisinde kullanılıyordu; oyunlara 2018'de çıkan RTX kartlarla geldi.
  - Bedeli performanstır: sunulan Minecraft karşılaştırmasında RTX kapalıyken 90 FPS, açıkken 25 FPS görülüyor (ekrandan, 00:05:00).
  - DLSS (derin öğrenmeyle süper örnekleme), bu kaybı telafi etmek için geliştirildi. Ekran kartı görüntüyü daha düşük çözünürlükte çizer, eksik pikselleri kartın tensor çekirdeklerinde çalışan bir derin öğrenme modeli doldurur. Böylece görsel kayıp çok az olurken kare hızı belirgin biçimde artar.
  - DLSS 3, piksel doldurmanın ötesine geçip ara kareleri de yapay zekâyla üretir. Cyberpunk 2077 karşılaştırmasında ışın izleme açıkken DLSS kapalı 22 FPS, DLSS 3 açık 98 FPS; sunuma göre fark 4-5 kat (ekrandan, 00:10:00).
  - RTX kartın iç yapısında üç tür çekirdek anlatıldı: tensor çekirdekleri (yapay zekâ), ışın izleme çekirdekleri ve klasik gölgelendirme (shader) işlerini yapan çekirdekler.
  - Oyun geliştirme açısından: ışık hesabı donanım ve motor tarafından yapıldığı için ışın izlemeyi oyuna eklemek kolaydır; sunumda tek kişinin geliştirdiği bir oyunun bu sayede çok iyi göründüğü örnek verildi.
- Öğrenci sunumu: Gelişen teknolojiyle artan gürültü kirliliği
  - Gürültü (ses) kirliliği: insan ve hayvan yaşamını olumsuz etkileyen, dengesini bozan, insan, hayvan ya da makine kaynaklı ses oluşumu; ya da canlıların günlük yaşamına ve sağlığına zararlı ses tonları (ekrandan, 00:20:00).
  - Sanayi devrimiyle (1760'lar) başlayan makineleşme; haberleşme, ulaşım ve üretim araçları (telefon, televizyon, araba, gemi, uçak, tren) gürültünün ana kaynaklarıdır.
  - Sunulan örnek değerler: alçak sesli radyo/televizyon yaklaşık 40 dB, ağır sanayi bölgesi 100 dB'e kadar, gök gürültüsü 110 dB, jet motoru 120 dB; 32 km/sa hızla giden araç yaklaşık 50 dB, 64 km/sa hızla giden araç yaklaşık 58 dB.
  - Çözüm önerileri (ekrandan, 00:25:00): bilinçli tüketici, ürünlerde ses yalıtımının aranan bir özellik olması, gürültünün de diğer çevre sorunları gibi ciddiye alınması.
- Öğrenci sunumu: Akkuyu Nükleer Güç Santrali
  - Nükleer santral, nükleer yakıtın enerjisini elektriğe çeviren tesistir. Savunanlar düşük karbon salımını ve yakıt verimliliğini öne çıkarır; karşı çıkanlar Çernobil gibi kazaları, atıkları ve nükleer silah riskini gösterir.
  - Sunuma göre santral Rus tasarımı 4 reaktörden oluşacak, toplam 4800 MW kurulu güce sahip olacak; reaktörlerden birinin üretimi santralin kendi ihtiyacına gittiği için şebekeye yaklaşık 3600 MW verilecek. Planlanan pay Türkiye elektrik ihtiyacının %10'u, açıldığında beklenen pay yaklaşık %7,7.
  - Yer seçiminde denize yakınlık önemlidir, çünkü reaktörler deniz suyuyla soğutulur.
  - Fiyat (ekrandan, 00:35:00): satın alma garantili elektrik kWh başına 12,35 sent, güncellemelerle 15,33 sent tavan fiyata kadar; dolara bağlı olduğu için ucuz elektrik zor görünüyor.
  - Nükleer atık (ekrandan, 00:35:00): atığın Türkiye'de kalacağı, nerede depolanacağının açıklanmadığı belirtildi.
  - Eleştiriler: ısınan deniz suyunun deniz canlılarına zararı, bölgenin deprem riski (fay hattına yaklaşık 25 km mesafe, ekrandan, 00:40:00), geçici istihdam.
- Öğrenci sunumu: App Store Optimization (ASO), Google Play örneği
  - ASO, uygulamanın mağazadaki görünürlüğünü artırarak daha çok organik (reklamsız, ücretsiz) indirme almayı amaçlar. Kullanıcı yaşam döngüsünün edinme, aktifleştirme, elde tutma, tavsiye ve gelir aşamalarından ASO edinme aşamasıyla ilgilenir.
  - Hedef, seçilen anahtar kelimelerde (keyword) ilk üç sıraya girmektir; indirmelerin büyük kısmını ilk üç uygulama alır.
  - Anahtar kelime araştırması (ekrandan, 00:50:00): hangi kelimelerde listelenmek istiyoruz, kelime uygulamayla ne kadar alakalı, yeterli arama hacmi var mı, üst sıraya çıkmak ne kadar zor.
  - Kısa kuyruklu (short tail) ve uzun kuyruklu (long tail) kelimeler: uzun kuyruklu kelimelerin hacmi düşük, rekabeti az, dönüşüm oranı yüksektir ("günlük" yerine "şifreli günlük").
  - Önceliklendirme: arama terimi değeri = hacim × alaka / zorluk; büyükten küçüğe sıralanır.
  - Yerleştirme: başlık (30 karakter), kısa açıklama (80 karakter), uzun açıklama (4000 karakter) indekslenir; önemli kelimeler başlık ve kısa açıklamaya konur, uzun açıklamada her kelime birkaç kez anlamlı cümleler içinde geçer. Metnin algoritma tarafından nasıl değerlendirileceği Google Cloud Natural Language API ile görülebilir (ekrandan, 00:55:00).
  - İndirmeye dönüşüm: ikon, yıldız puanı (4 ve özellikle 4,5 üzeri önemli), uygulama boyutu, ilk üç ekran görüntüsü ve yorumlar. Çeviri sayısı arttıkça indekslenen kelime sayısı artar. ASO sabır isteyen, yaklaşık sekiz haftalık döngülerle yinelenen bir süreçtir; düzenli güncelleme uygulamanın aktif sayılmasını sağlar.
- Öğrenci sunumu: Şeker tüketimi ve sağlığa etkileri
  - Şeker kamışı Hindistan'dan İran'a, oradan Arapların aracılığıyla Avrupa'ya; 15. yüzyılda Güney Amerika'ya taşındı.
  - Meyve ve sebzelerdeki doğal şeker değil, ilave şeker sorun yaratır. Uzmanlara göre günlük kalorinin en fazla %10'u ilave şekerden gelmelidir: 2000 kcal için 200 kcal, yani 50 g.
  - Şeker dildeki tat reseptörleri aracılığıyla beynin ödül mekanizmasını uyarır, dopamin salınımı geçici mutluluk verir; tolerans gelişir ve bağımlılık oluşur (ekrandan, 01:05:00). Bırakmanın ilk etkileri düşük ruh hali, uyku bozukluğu ve baş ağrısıdır; yavaş azaltma ve öğün arası meyve önerildi.
- Öğrenci sunumu: Stockholm sendromu
  - Rehinenin kendisini rehin alan kişiyle duygusal bağ (sempati, empati, sevgi) kurmasıdır; adını Stockholm'deki bir banka soygununda rehinelerin soyguncuları polise karşı korumasından alır.
  - Oluşma koşulları: hayati tehdit algısı, saldırgandan görülen küçük bir nezaket, kurtulma umudunun olmaması, yalıtılmışlık.
  - Açıklamalar: bilişsel uyumsuzluk kuramı, sosyal psikolojik açıklama (saldırganla özdeşim, lideri izleme ve uyum sağlama gibi grup dinamikleri, ekrandan, 01:10:00), psikodinamik açıklama (saldırganı da bir kurban olarak görme).
  - Lima sendromu: tersi yönde, kaçıranın kaçırdığı kişiye bağ kurması.
- Öğrenci sunumu: Deniz hıyarları
  - Derisi dikenliler şubesindendir; yaklaşık 1500 türü vardır, tüp ayaklarla yavaş hareket eder, kendini yenileyebilir, bazıları çift cinsiyetlidir; plankton ve çamurdaki organik maddeyle beslenir.
  - Kolajen yapısı sayesinde bazı türler vücudunu sıvılaştırıp dar aralıklardan geçebilir, sonra eski hâline döner.
  - "Denizlerin çöpçüsü/akciğeri": tabanı tarayarak havalandırır, kumu ağır metallerden arındırır (ekrandan, 01:15:00).
  - Yüksek ticari değeri nedeniyle avcılık artmış; tam yasak kaçak avı artırınca belirli aylarda izinli avcılığa geçilmiştir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Desibel logaritmik bir ölçektir
  - 100 dB ile 110 dB arasındaki fark %10 değildir. Ölçek logaritmik olduğu için verilen rahatsızlık çok daha fazla artar. Hoca bunu depremlerde kullanılan Richter ölçeğine benzetti: 6,0 ile 6,1 arasındaki fark "0,1" değil, çok daha hissedilirdir.
- Ekran kartları ve makine öğrenmesi
  - Ekran kartlarındaki çok sayıda küçük, paralel çalışan işlemci belirli problemleri çok iyi çözer; tensor çekirdekleri makine öğrenmesini (örneğin TensorFlow) doğrudan destekler. Bitirme projesinde makine öğrenmesi varsa farklı kartlarla elde edilen başarım sonuçlarının raporun performans kısmına eklenmesi önerildi.
- Fisyon ve füzyon
  - Bugünkü santraller büyük bir çekirdeğin parçalanmasına (fisyon) dayanır; zincirleme tepkime kontrolden çıkabildiği için güvenlik sorunu buradan doğar. Füzyon (birleşme) tepkimesi ise sıcaklık ya da manyetik ortam bozulursa kendiliğinden söner ve uzun ömürlü atık üretmez.
  - Hocaya göre füzyonda bugün sisteme bütün olarak bakıldığında verilen enerji alınandan fazladır (örnek olarak 10 birim girip 8 birim çıkması); açıklanan kazançlar çoğu zaman yalnız çekirdek bölümüne aittir.
- Yenilenebilir enerjinin sınırı
  - Güneş ve rüzgârda üretilen enerji oluştuğu anda kullanılmak zorundadır; şebeke her an o kadar güç talep etmeyebilir. Bu yüzden tek başına nükleerin yerini tutan bir seçenek gibi görünmüyor, ama payı mümkün olduğunca artırılmalıdır.
- Endemik türler
  - Endemik tür, yalnız belirli bir bölgenin koşullarına özgü yaşayan türdür. Akdeniz gibi kapalı bir denizde ısınmanın etkisi okyanusa göre daha az dağılır.

## Kısa Tekrar Notları

- Işın izleme: ışığın yolu yüzeylerden sekerek hesaplanır; gerçekçi ama pahalı. RTX ile oyunlara geldi.
- DLSS: düşük çözünürlükte çiz, eksik pikselleri yapay zekâ doldursun; DLSS 3 ara kare de üretir.
- Gürültü kirliliği: dB logaritmik bir ölçektir; 100 dB ile 110 dB arasındaki fark %10 değildir.
- Akkuyu: 4 reaktör, 4800 MW kurulu, yaklaşık 3600 MW şebekeye; soğutma için deniz kıyısı.
- Fisyon kontrolden çıkabilir; füzyon bozulunca kendiliğinden söner ama henüz net enerji üretmiyor.
- Yenilenebilir enerjinin temel sorunu üretimle tüketimin aynı anda olma zorunluluğudur.
- ASO: alaka, hacim, zorluk; hacim × alaka / zorluk ile önceliklendir; başlık ve kısa açıklama en değerli alanlar.
- Uzun kuyruklu anahtar kelime: düşük hacim, düşük zorluk, yüksek dönüşüm.
- İlave şeker günlük kalorinin en fazla %10'u: 2000 kcal için 50 g.
- Stockholm sendromu: rehinenin saldırgana bağlanması; Lima sendromu: saldırganın rehineye bağlanması.
- Deniz hıyarları deniz tabanını temizleyip havalandırır; aşırı avcılık tehdit oluşturur.

## Detaylı Açıklamalar

- RTX ve DLSS
  - Klasik oyun grafiklerinde ışık ve gölge, oyun motorunun yaklaşık hesaplarıyla üretilir. Işın izlemede ise ışığın kaynaktan çıkıp yüzeylere çarparak sektiği yollar tek tek izlenir. Sonuç çok daha gerçekçidir, ama hesap yükü büyüktür: Minecraft örneğinde kare hızı 90'dan 25'e düşer (ekrandan, 00:05:00). DLSS bu sorunu kartın kendi yapay zekâ çekirdekleriyle çözer: kart sahneyi düşük çözünürlükte çizer, model eksik pikselleri tahmin eder. Sunuma göre bazı örneklerde DLSS'li görüntü yerel çözünürlüktekinden bile daha keskin görünüyor. DLSS 3 ise ekran kartının çizdiği karelerin arasına yapay zekâyla üretilmiş kareler ekler; Cyberpunk 2077 karşılaştırmasında 22 FPS'den 98 FPS'ye çıkılması (yaklaşık 4,5 kat) bunun etkisidir (ekrandan, 00:10:00). <!-- BELİRSİZ: Sunumda düşük çözünürlükte çizim sonrası "747600 adet boş piksel" kaldığı söylendi; hangi çözünürlüklerin karşılaştırıldığı altyazıdan ve karelerden anlaşılamadı. -->
  - Hoca sunum sonrasında oyunun çıkışındaki performans sorunlarını sordu. Sunan öğrenci, oyunun yüksek donanımlı bilgisayarlar dışında akıcı oynanamadığını, konsollarda da ciddi sorunlar yaşandığını, kaplamaların yüklenmemesi gibi hataların uzun süre güncellemelerle giderildiğini anlattı. Hoca, büyük yazılım projelerinde gecikme ve teslim baskısının sık görülen bir sorun olduğunu hatırlattı.
- Gürültü kirliliği ve desibel
  - Sunumda verilen değerler (ağır sanayi 100 dB, gök gürültüsü 110 dB, jet motoru 120 dB) üzerinden hoca, aradaki farkın yüzdelik değil logaritmik okunması gerektiğini vurguladı. Sunan öğrenci farkın %10 olduğunu söylemişti; hoca bunun doğru olmayabileceğini, ölçeğin üstel arttığını ve öğrencinin bunu araştırmasını söyledi.
  - Ders sonrası not: Desibel ölçeğinde her 10 dB artış ses şiddetinin 10 katına çıkması demektir; algılanan ses yüksekliği ise yaklaşık 2 katına çıkar. Yani 100 dB ile 110 dB arasındaki fark şiddet olarak %10 değil, yaklaşık 10 kattır.
  - Sunan öğrenci gürültünün baş ağrısı, halsizlik, yorgunluk ve mutsuzluk gibi psikolojik etkilerine dikkat çekti; kulaklıktan dışarı taşan sesin bile çevredekileri rahatsız ettiğini, bu yüzden gürültünün bireysel değil çevresel bir sorun olduğunu söyledi.
- Nükleer enerji tartışması
  - Sunumdan sonra hoca deniz yaşamına zarar ve deprem riskini sordu. Sunan öğrenci, deniz suyunun ısınmasının etkisinin bilimsel olarak kesin olduğunu, deprem riski konusunda ise Mersin'in çok riskli olmadığını düşündüğünü söyledi. Fukushima karşılaştırmasında öğrenci, okyanusa göre daha küçük ve kapalı olan Akdeniz'de etkinin daha az dağılacağını belirtti; hoca da Akdeniz'deki endemik türlere dikkat çekti.
  - Nükleer atık konusunda öğrenci, gelişmiş ülkelerin atığı yeniden işleme yoluna gittiğini, kullanılamayanların insanlardan uzak yeraltı depolarında saklandığını, binlerce yıl sonraki insanları uyaracak işaretlerin bile etik tartışma konusu olduğunu anlattı.
  - Hoca füzyonun bugün neden enerji kaynağı olmadığını açıkladı: birleşme tepkimesi için gereken sıcaklık, basınç ve manyetik ortamı sağlamak çok enerji ister; sistemin tamamına bakıldığında kazanç yerine kayıp vardır. Ancak teknoloji olgunlaşırsa kontrolsüz zincirleme tepkime ve uzun ömürlü atık sorunları ortadan kalkar.
- ASO'nun mantığı
  - ASO bir arama motoru optimizasyonu türüdür: mağaza algoritması başlık, kısa açıklama, uzun açıklama, geliştirici adı, paket adı ve kullanıcı yorumlarını indeksler. Giriş seviyesinde en çok getiriyi başlık ve kısa açıklama verir. Anahtar kelimeleri arka arkaya sıralamak algoritma tarafından fark edilip sıralamayı düşürebilir; metin hem insan hem algoritma için anlamlı olmalıdır.
  - Arama terimi değeri formülü basit bir puanlamadır: $\text{değer} = \dfrac{\text{hacim} \times \text{alaka}}{\text{zorluk}}$. Hacim ve zorluk ASO araçlarından alınır; alaka düzeyini geliştirici kendisi belirler.
- Stockholm sendromu açıklamaları
  - Bilişsel uyumsuzluk açıklamasına göre kurtulamayacağını düşünen kişi, uzun süre mutsuz kalmak yerine saldırgana karşı olumlu duygular geliştirerek durumu katlanılır hâle getirir. Sosyal psikolojik açıklama, mağdurun saldırganı lider olarak görüp grup dinamikleriyle ona uyum sağlamasıdır. Psikodinamik açıklamada saldırgan kendi mağduriyetini anlattığında, mağdur onu da bir kurban olarak görüp dayanışma geliştirir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
