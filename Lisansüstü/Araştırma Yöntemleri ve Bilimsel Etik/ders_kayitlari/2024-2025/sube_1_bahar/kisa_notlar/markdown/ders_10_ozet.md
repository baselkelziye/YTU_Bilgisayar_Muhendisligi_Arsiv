# Ders 10 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci proje önerisi sunumları ve hocanın geri bildirimi
  - Kayıt bir Zoom oturumudur. Öğrenci grupları TÜBİTAK 1001 biçiminde hazırladıkları araştırma projesi önerilerini ekran paylaşarak sunar; her grubun yaklaşık 15 dakikası vardır.
  - Yedi öneri sunulur: dinamik araç rotalama, yapay zekâ ajanlarıyla web güvenlik taraması, havalimanlarında kuş çarpışmasının önlenmesi, ChatGPT ile DeepSeek'in yazılım güvenliği açısından karşılaştırılması, ağ yönetiminde otomasyon ve izleme, sağlık verilerinden derin öğrenmeyle hastalık teşhisi, Türkçe e-ticaret yorumlarında duygu analizi.
  - Hoca sunumların arasında öneriyi değerlendirirken hep aynı soruları sorar: problem ne, araştırma sorusu ne, yöntem ne, proje neden önemli (yaygın etki)?
- Öneri 1: Gerçek zamanlı trafik verileriyle dinamik çok depolu araç rotalama
  - Problem: statik rotalar trafik, hava durumu ve kaza gibi değişen koşullara uyum sağlayamaz; maliyet ve emisyon artar. Literatürde genellikle sabit rotalar ve homojen filo varsayılır, emisyon optimizasyonu az çalışılmıştır.
  - Özgün değer (ekrandan, 00:10:00): gerçek zamanlı veri entegrasyonu (trafik, hava durumu, kaza verileri), hibrit meta-sezgisel algoritmalar (GA + Simüle Tavlama + Tabu Arama), heterojen filo optimizasyonu (farklı kapasite ve yakıt türleri), çevreci rotalama ($CO_2$ emisyonu ve yakıt tüketiminde %25 azalma hedefi).
  - Yöntem dört adımdır: API ile gerçek zamanlı veri toplama, matematiksel model (amaç: en az teslimat süresi, maliyet ve $CO_2$; karar değişkenleri: rotalar ve teslimat zamanları; kısıtlar: araç kapasitesi, trafik, hava, müşteri talebi), algoritma geliştirme, simülasyonla performans değerlendirmesi.
  - Yöntem slaytında algoritmalar Genetik Algoritma, Tabu Arama ve Karınca Kolonisi (ACO) olarak verilir (ekrandan, 00:15:00). Özgün değer slaytındaki üçlüden farklıdır.
- Öneri 2: Yapay zekâ ajanlarıyla web uygulamalarında zafiyet analizi
  - Fikir: klasik tarama araçları uygulamanın mantığını bilmeden "kör tarama" yapar. Tarayıcı tabanlı bir yapay zekâ ajanı (Browser Use) siteyi gerçek kullanıcı gibi gezerek form, login ve input alanlarını, yani girdi noktalarını bulur; bu noktalar SQLMap, Nuclei gibi araçlara <!-- BELİRSİZ: altyazıda "Nükleer"; büyük olasılıkla Nuclei tarayıcısı --> verilerek hedefli tarama yapılır.
  - Araştırma sorusu: siber güvenlik tarama araçları yapay zekâ ajanlarıyla test edilmesi zor zafiyetleri bulabilir mi? Hipotez: ajan web uygulamasındaki girdi noktalarını bulup tarama araçlarını besleyebilir, böylece zor zafiyetler daha kolay ortaya çıkar.
  - Etik uyarı: tarama yalnız yetki verilmiş sistemlerde yapılır; aksi hem yasal hem etik değildir.
  - İş paketleri (ekrandan, 00:25:00): 36 aylık çizelgede 6 iş paketi; önem yüzdeleri 30, 15, 10, 25, 15, 5 (toplam 100).
  - Risk tablosu (ekrandan, 00:30:00): dinamik içeriğin analiz edilememesine karşı statik analizle desteklenen hibrit ajan; CAPTCHA, rate-limit ve IP engellemesine karşı otomatik çözücüler ve proxy ile IP rotasyonu; yanlış pozitif örüntülere karşı normal kullanıcı davranışından referans veri seti ve eşiklerin yeniden ayarlanması; anlamlı korelasyon çıkmamasına karşı özellik mühendisliği ve veri zenginleştirme.
- Öneri 3: Havalimanlarında kuş çarpışmasının yapay zekâ, otonom drone ve ses dalgalarıyla azaltılması
  - Problem: kuş çarpışmaları havacılık güvenliğini ve maliyetleri etkiler; mevcut yöntemler (yırtıcı kuş sesi, lazer) pasif ve manueldir (ekrandan, 00:35:00).
  - Veri: radar ve hava durumu verileri, geçmiş uçak-kuş çarpışma kayıtları, göç yolları ve coğrafi bilgi sistemleri.
  - Yöntem (ekrandan, 00:40:00): YOLO ve OpenCV ile gerçek zamanlı kuş tespiti; PX4 ve ROS tabanlı otonom drone'lar; biyoakustik ve ultrasonik sinyallerle kuş uzaklaştırma; LSTM ile kuş hareketlerinin tahmini (Random Forest ve XGBoost'a <!-- BELİRSİZ: altyazıda "Extrubus" --> göre zaman serisine uygun olduğu için seçilir); havalimanı yönetim sistemine entegrasyon.
  - Hedefler: kuş çarpışmalarında %40, uçuş gecikmelerinde %30 azalma; 18 aylık çizelgenin üçte biri literatür taraması ve veri toplamaya ayrılır.
- Öneri 4: ChatGPT ve DeepSeek'in yazılım güvenliği açısından karşılaştırmalı analizi
  - Literatürde çoğunlukla tek modele ya da doğruluk gibi temel ölçütlere odaklanıldığı, iki modelin güvenlik açısından karşılaştırılmasının eksik olduğu söylenir. Karşılaştırmada SWOT analizi kullanılır.
  - DeepSeek R1: Mixture of Experts (MoE) mimarisi; toplam yaklaşık 671 milyar parametre, her token için yaklaşık 37 milyar parametre aktif; 128K token bağlam.
  - MoE (ekrandan, 00:50:00): yoğun (dense) katmanlar yerine içinde çok sayıda "uzman" bulunan seyrek (sparse) katmanlar; gating network her token'ı en uygun bir ya da birkaç uzmana gönderir; yalnız ilgili uzmanlar çalıştığı için hesaplama azalır; ama bütün uzmanlar bellekte durduğu için yüksek VRAM gerekir ve ince ayar zorlaşır.
  - GPT-4o: yalnız kod çözücü (decoder) kullanan Transformer; girdi token'lara bölünür, self-attention ile bağlam kurulur, çıktı token token üretilir.
  - OWASP Top 10 maddelerinin her biri için iki modele tanım, tespit yöntemi ve korunma soruları sorulur ve cevaplar tabloyla karşılaştırılır (ekrandan, 00:55:00, A03 Injection). Grubun genel çıkarımı: DeepSeek R1 daha teknik ve ayrıntılı, ChatGPT daha anlaşılır ve hızlı öneriler verir.
- Öneri 5: Ağ yönetiminde otomasyon ve izleme
  - Problem (ekrandan, 01:05:00): artan trafik, karmaşık mimariler ve güvenlik tehditleri manuel ağ yönetimini zorlaştırır; manuel yapılandırma hata riskini artırır, izleme eksikliği sorunların geç fark edilmesine yol açar.
  - Bileşenler: yapay zekâ tabanlı anomali tespiti (LSTM, Random Forest), Ansible ve SaltStack <!-- BELİRSİZ: altyazıda "Encival, Solstek" --> gibi araçlarla merkezi ve sürümlenen yapılandırma, kendini iyileştiren ağ (self-healing; bağlantı koparsa yeniden rota hesaplama ve yedek hat), Zero Trust erişim politikası, entegrasyon ve simülasyon testleri (ekrandan, 01:10:00 ve 01:15:00).
- Öneri 6: Sağlık verilerinden hastalık teşhisi için derin öğrenme modeli
  - Araştırma sorusu ve hipotez (ekrandan, 01:20:00): "Sağlık verilerinden yüksek doğrulukla hastalık teşhisi yapılabilir mi?" H1: CNN ve RNN tabanlı modellerle erken teşhiste yüksek doğruluk sağlanabilir. H0: bu modeller anlamlı bir doğruluk oranına ulaşamaz.
  - Yöntem: görüntü için CNN, hasta geçmişi ve laboratuvar zaman serileri için dikkat mekanizmalı LSTM/RNN, iki kolu birleştiren füzyon katmanı, transfer öğrenme; histogram eşitleme ve piksel normalizasyonu, tıbbi görüntüye özgü veri artırma, sınıf dengesizliği için yeniden örnekleme ve ağırlıklı kayıp.
  - Eğitim (ekrandan, 01:25:00): Bayesçi hiperparametre optimizasyonu, hasta bazlı çapraz doğrulama, dengesiz veri yönetimi, federe öğrenme (veri kurumdan çıkmadan ortak model).
  - Değerlendirme: klinik öneme göre ağırlıklı ölçütler, belirsizlik tahmini, başka hastanelerden verilerle dış doğrulama, Grad-CAM ile açıklanabilirlik, HBYS ve PACS'e entegrasyon, düşük donanımla çalışabilme.
- Öneri 7: Türkçe e-ticaret yorumlarında duygu analiziyle karar destek sistemi
  - Veri (ekrandan, 01:35:00): Hepsiburada, Trendyol, N11 gibi platformlardan 100.000'den fazla yorum; web scraping ve topluluk destekli etiketleme (olumlu, olumsuz, nötr).
  - Ön işleme: stopword temizleme, yazım hatası düzeltme, kök bulma (ör. "kitapçı" → "kitap"), ek çıkarımı. Amaç özellik sayısını azaltmaktır.
  - Akış (ekrandan, 01:40:00): girdi metinleri → ön işleme → işlenmiş veri → özellik çıkarımı (N-gram, TF-IDF) → ML modelleri (LR, NB, SVC, RF, DT, KNN) → tahminler. Algoritmalar: Naive Bayes, SVM, LSTM; Transformer tabanlı BERTurk, DistilBERTurk, Electra-Turkish. Ölçütler: doğruluk, F1, ROC-AUC.
  - Çok sık ve çok seyrek terimler belge sıklığı eşikleriyle (üst sınır %90, alt sınır %5) atılarak özellik sayısı azaltılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Öneride önce problem ve araştırma sorusu net olmalı
  - Hoca bir grubun sunumu bitince "Problem ne, araştırma sorusu ne?" diye sorar. Grup iki dil modelini karşılaştırdığını anlatmış ama soruyu açıkça koymamıştır.
  - Başka bir grubun sunumunu keserek "Araştırma sorusu ne? Oradan başlayalım" der, ardından "Yöntem ne?" diye sorar.
- Yöntem açıkça yazılmalı
  - Karşılaştırma yapan grupta hoca "Hangi yöntemle yaptınız, slaytta yazıyor mu?" diye sorar.
  - Bulguların nasıl elde edildiği sorgulanır: "Teknik olarak daha iyi olduğunu nasıl anladınız?" Aynı prompt'lara verilen cevaplar karşılaştırılmış olmalıdır.
- Slaytta az metin
  - Slaytlarda paragraf olmaz; yalnız ana maddeler yazılır. Slayt hatırlatma amaçlıdır.
- Okumadan anlatmak
  - Hoca, slaytı okumadan, kendi cümleleriyle anlatan bir sunucuyu "böyle anlatmak lazım" diye örnek gösterir.
- Yaygın etki
  - Hoca bir grubun ayrıntılı iş planı anlatımını keser ve projenin neden önemli olduğunu, yaygın etkisini anlatmasını ister.

## Kısa Tekrar Notları

- Öneri iskeleti: problem → literatürdeki eksik → araştırma sorusu ve hipotez → yöntem → iş paketleri ve riskler (B planı) → beklenen çıktılar ve yaygın etki.
- Araştırma sorusu tek cümlede, açık biçimde söylenebilmeli; hipotez H1/H0 biçiminde yazılabilir.
- Karşılaştırmalı çalışmada karşılaştırma ölçütü ve yöntemi açık olmalı (aynı girdiler, aynı değerlendirme ölçütleri).
- Slaytlar arası tutarlılık: bir slaytta GA + Simüle Tavlama + Tabu Arama, başka slaytta GA + Tabu + ACO yazması değerlendiriciyi şaşırtır.
- Sayısal hedefler (%25, %40, %30 gibi) gerekçesiyle verilmeli.
- MoE: seyrek uzman katmanları + gating network; daha az hesaplama ama yüksek bellek.
- Dengesiz veride doğruluk tek başına yanıltıcıdır; F1 ve ROC-AUC eklenir.
- Hasta verisinde aynı hastanın hem eğitimde hem testte olmaması gerekir (hasta bazlı bölme).

## Detaylı Açıklamalar

- **Hocanın değerlendirme soruları.** Bu derste hoca uzun bir konu anlatmaz, ama her sunuma yönelttiği sorular bir proje önerisinin hangi parçalarının olmazsa olmaz olduğunu gösterir. Dil modellerini karşılaştıran grup sunumunu bitirdiğinde hoca önce "problem ne, araştırma sorusu ne" diye sorar. Grup "yapay zekâ yazılım güvenliğinde riskli midir" sorusunu vaka senaryoları üzerinden iki model karşılaştırarak incelediğini söyler. Hoca ardından "ne buldunuz" ve "teknik olarak daha iyi olduğunu nasıl anladınız" diye sorar. Grup, aynı prompt'lara verilen cevaplarda DeepSeek'in araç kullanımına ve uygulama adımlarına daha çok girdiğini, ChatGPT'nin daha çok sözel ve kavramsal cevap verdiğini söyler. Bu soru-cevap, karşılaştırmalı bir çalışmada değerlendirme ölçütünün önceden tanımlanması gerektiğini gösterir; "daha kapsamlı" gibi bir yargının neye göre verildiği açık olmalıdır.
- **Ağ yönetimi önerisinde araştırma sorusu.** Hoca bu grubun bileşenleri anlattığı sırada sözü keser ve araştırma sorusunu sorar. Grup, kurumsal ağlarda izleme ve otomasyon eksikliğini ve izlemenin yaygınlaştırılmasını anlatır. Hoca sonra yöntemi sorar; grup veri toplama, anomali tespiti, otomatik yapılandırma ve KPI'larla değerlendirme adımlarını sayar. Burada araştırma sorusu ile hedef bir arada anlatılmıştır; öneride sorunun ölçülebilir bir soru biçiminde ayrıca yazılması gerekir.
- **İş paketi tablosu (ekrandan, 00:25:00).** Web güvenliği önerisinin TÜBİTAK biçimindeki iş-zaman çizelgesi şöyledir: 1) Proje planlama ve ekip oluşturma, %30, 1-5. aylar; 2) Ön araştırma ve literatür taraması, %15, 4-9. aylar; 3) Araştırma yönteminin geliştirilmesi ve test edilmesi, %10, 10-16. aylar; 4) Veri toplama ve analizi, %25, 17-23. aylar; 5) Uygulama geliştirme ve test etme, %15, 24-30. aylar; 6) Sonuçların değerlendirilmesi, raporlama ve paylaşım, %5, 31-36. aylar. Önem yüzdelerinin toplamı 100'dür.
- **OWASP karşılaştırma tablosu (ekrandan, 00:55:00).** A03 Injection için ölçütler tanım, tespit yöntemleri, güvenlik açığı tespit araçları, güncelleme önerileri, bağımlılık yönetimi, özel örnekler ve ek güvenlik önlemleridir. Örneğin SQL enjeksiyonunu önlemek için ChatGPT parametreli sorgular (prepared statements), DeepSeek ORM araçları önermiş; araç olarak ChatGPT Burp Suite, Postman ve OWASP ZAP, DeepSeek SQLMap, OWASP ZAP ve Burp Suite ile otomatik testler önermiştir. Her satırda karşılaştırma sonucu DeepSeek R1 lehinedir.
- **Duygu analizinde özellik çıkarımı.** Her kelimeyi ayrı özellik saymak bağlamı kaybettirir. Bu yüzden 1, 2 ve 3 kelimelik dizilerden (unigram, bigram, trigram) oluşan N-gram'lar kullanılır. TF-IDF bir terimin belgedeki sıklığını, o terimin bütün belgelerdeki yaygınlığına göre ağırlıklandırır. Kök bulma ve ek çıkarımı aynı kelimenin farklı biçimlerini tek özellikte toplar.
- **Ders sonrası notlar.**
  - Kuş çarpışması sunumunda uçak tipi altyazıda "Boeing 277" diye geçer; böyle bir tip yoktur, büyük olasılıkla Boeing 777 kastedilmiştir.
  - Duygu analizi sunumunda "1 gram, 2 gram ve unit gram dediğimiz 3 gram" denir; doğrusu unigram = 1, bigram = 2, trigram = 3 kelimelik dizidir.
  - Sağlık önerisinde hasta bazlı bölme "stratified çapraz doğrulama" diye anılır. Tabakalı (stratified) bölme sınıf oranlarını korur; aynı hastanın hem eğitimde hem testte bulunmasını engelleyen yöntem büyük olasılıkla grup (hasta) bazlı k-katlı çapraz doğrulamadır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
