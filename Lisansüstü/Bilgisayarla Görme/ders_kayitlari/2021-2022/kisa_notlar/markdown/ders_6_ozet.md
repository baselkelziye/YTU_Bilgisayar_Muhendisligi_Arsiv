# Ders 6 Çalışma Özeti

## Genel Konular

- Oturumun biçimi
  - Bu ders öğrenci makale sunumlarına ayrıldı. Üç makale sunuldu: tek derinlik görüntüsünden gerçek zamanlı insan pozu tanıma, tek RGB kameralı videodan üç boyutlu insan modeli çıkarma ve sinir ağlarıyla göz bebeği (pupil) merkezinin tespiti.
- Tek derinlik görüntüsünden gerçek zamanlı insan pozu tanıma (Microsoft araştırmacıları, 2011; Kinect)
  - Eklemli vücut pozu tahmini: görüntüden insan vücudundaki eklemlerin yerini tahmin etmek. Kullanım alanları: eylem tanıma, oyun, insan izleme ve güvenlik kameralarında anomali tespiti.
  - Zorluklar (ekrandan, 00:10:00): insan duruşu deforme olabilir; farklı vücut şekilleri, ölçekler ve giysi türleri; vücut bölümlerinin nasıl tanımlanacağı ve etiketlemenin ne kadar ayrıntılı olacağı; arka plan, ışık, renk ve doku değişimleri.
  - Yaklaşım: önce derinlik görüntüsünde her pikseli bir vücut parçasına sınıflandırmak, sonra bu parçalardan 3B eklem konumlarını hesaplamak. Zamansal bilgi kullanılmaz; her kare ve her piksel bağımsız sınıflandırılır.
  - Derinlik görüntüsünün avantajları: renk ve dokudan bağımsızdır, düşük ışıkta iyi çalışır, arka plan çıkarmayı kolaylaştırır. Kinect kızılötesi bir nokta deseni yayar; noktaların görüntüdeki kaymasından derinlik elde edilir.
  - Sentetik veri (ekrandan, 00:15:00): hedef gerçeklik ve çeşitliliktir. Tamamen etiketli örnekler üreten bir işleme hattı (rendering pipeline) kullanılır; amaç kamera konumu, vücut pozu, vücut ölçüsü ve şekline karşı değişmezliktir. Boy, ağırlık, hareket yakalama (mocap) çerçevesi, kamera gürültüsü, giysi ve saç modeli gibi hafif varyasyonlar eklenir. Benzer pozlar en yakın komşu temelli ayıklama ile veri setinden atılır.
  - Akış: derinlik görüntüsü, 31 vücut parçasına piksel düzeyinde bölütleme (örneğin baş dört parçaya ayrılır), parça olasılıklarından mean shift ile 3B eklem önerileri, en sonda 3B iskelet.
  - Sınıflandırıcı rastgele ormandır (random forest). Slayttaki şekilde iki farklı ofsetle ($\theta_1$, $\theta_2$) bakılan piksel çiftleri ve her ağacın yaprağında bir sınıf dağılımı $P_t(c)$ görülür (ekrandan, 00:20:00).
  - Sunucunun aktardığı ayarlar ve sonuçlar: 3 ağaç, derinlik 20; ağaç başına 300.000 eğitim görüntüsü, görüntü başına 2000 örnek piksel, 2000 aday öznitelik, öznitelik başına 50 aday eşik; yaklaşık 200 kare/sn hız. Eğitim görüntüsü sayısı ve ağaç derinliği arttıkça doğruluk artar; eklem için kabul mesafesi eşiği büyüdükçe ortalama kesinlik (mAP) yükselir.
- Tek RGB kameralı videodan 3B insan modeli çıkarma
  - Sorun: çok kameralı ya da lazer tarayıcılı yöntemler pahalı ve yavaştır; kişinin uzun süre farklı pozlarda beklemesi gerekir. Önerilen yöntem tek RGB kamerayla çekilmiş birkaç saniyelik videoyu kullanır.
  - Üç adım: poz kestirimi, ortak (consensus) şekil kestirimi, doku haritası oluşturma.
  - SMPL modeli (ekrandan, 00:30:00): çıplak insanlar için parametrik bir model; 72 poz ve 10 şekil parametresi alır, $N = 6890$ köşeli üçgen ağ döndürür.
    - $T(\boldsymbol\beta,\boldsymbol\theta) = \mathbf{T}_\mu + B_s(\boldsymbol\beta) + B_p(\boldsymbol\theta)$: ortalama şekil artı şekle bağlı ve poza bağlı deformasyonlar.
    - $M(\boldsymbol\beta,\boldsymbol\theta) = W(T(\boldsymbol\beta,\boldsymbol\theta), J(\boldsymbol\beta), \boldsymbol\theta, \mathbf{W})$: $W$ doğrusal karışımlı deri giydirme (linear blend skinning), $J(\boldsymbol\beta)$ iskelet eklemleri.
    - Makalenin eklediği köşe ofsetleri: $T(\boldsymbol\theta,\boldsymbol\beta,\mathbf{D}) = \mathbf{T}_\mu + B_s(\boldsymbol\beta) + B_p(\boldsymbol\theta) + \mathbf{D}$.
  - Poz kestiriminde siluet kullanılır; siluetten uzaklık dönüşümü (distance transform) alınır ve 4 seviyeli Gauss piramidi uygulanır. Sonuç her kare için bir poz parametresi dizisidir: $\{\theta_p\}_{p=1}^{F}$ (ekrandan, 00:35:00).
  - Ortak şekil kestirimi (unposing): her karedeki siluet ışınları kanonik T-pozuna dönüştürülür; köşe ile ışın arasındaki uzaklık Plücker koordinatlarıyla hesaplanır. Enerji terimleri: veri terimi, Laplace düzgünleştirme terimi, vücut modeli terimi (L2 cezası) ve simetri terimi.
  - Doku: kareler arası RGB piksel değerleri, kareler arasındaki yakınlık dikkate alınarak modele aktarılır; böylece doku haritası çıkarılır. Sunucunun aktardığına göre modeller yaklaşık 4,5 mm doğrulukla üretilebilir; yöntem karmaşık arka planda da benzer sonuç verir ve kişisel 3B avatar üretimine uygundur.
- Göz takip teknolojisinde sinir ağıyla pupil merkezi tespiti
  - Göz takip teknolojisi (GTT) bakış noktalarını, göz kırpma sıklığını, göz bebeği çapını ve sakkad denen küçük hızlı hareketleri ölçer. Kullanım alanları: kullanılabilirlik (ısı haritaları), insan-bilgisayar etkileşimi, ALS'li hastaların bilgisayar kontrolü ve tıp.
  - Slayta göre GTT ile teşhis edilen bazı hastalıklar: şizofreni, bipolar, Alzheimer, Parkinson, otizm, ADHD, epilepsi, travmatik beyin hasarı, vertigo, multipl skleroz, distoni (ekrandan, 00:50:00).
  - İki form: sabit (ekran altındaki kamera; önce yüz, sonra göz bölgesi bulunur) ve giyilebilir (göze yakın kızılötesi kameralar; yüz tespiti gerekmez, ışık koşullarından az etkilenir).
  - Katkılar: ResNet-50 tabanlı hızlı bir model ve birkaç yüz veri setinin birleşiminden etiketlenmiş yeni bir veri seti (1791 yüz görüntüsü, her göz için pupil merkezi ve iki göz köşesi: 6 nokta, 12 koordinat).
  - Mimari (ekrandan, 00:55:00): 256×128 kırpılmış göz görüntüsü, ResNet-50, dekonvolüsyon katmanları yerine global ortalama havuzlama (1024), ELU aktivasyon ve 4 tam bağlantılı katman (512, 256, 128, 12). Çıkış $x_1, y_1, \dots, x_6, y_6$ yer işaretleridir.
  - Eğitim: −25° ile +25° arası döndürme ve 0,75–1,25 ölçekleme ile veri artırma; yığın boyutu 64; önce 500 epok ilkleme, sonra 5000 epok ana eğitim.
  - Değerlendirme: iki gözdeki tahmin hatalarının büyüğünün iki göz merkezi arasındaki uzaklığa (IPD) oranı. Göz bölgesi tespiti 120–125 ms, model tahmini 2–5 ms (500 ve 200 Hz) sürer.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sunumlarda hoca, yöntemin uygulanıp uygulanmadığını, yani çalıştırılan bir kod olup olmadığını sordu.
  - Derinlik tabanlı poz tanıma için Kinect benzeri bir derinlik kamerası gerektiği, ikinci makalenin kodunun yayımlandığı ama sürüm uyumsuzluğu yüzünden çalıştırılamadığı konuşuldu.
- Videodan 3B model çıkarma sunumunun sonunda hoca yöntemin kişisel avatar oluşturmaya imkân verdiğini vurguladı.
- Hoca kısaltmaların açılmasını istedi ("GTT ne demektir?").

## Kısa Tekrar Notları

- Kinect poz tanıma: derinlik görüntüsü, piksel başına vücut parçası sınıflandırma (rastgele orman, 31 parça), mean shift ile eklem kestirimi; zamansal bilgi yok; sentetik veriyle eğitim.
- Derinlik görüntüsü renk ve dokudan bağımsızdır, arka plan çıkarmayı kolaylaştırır.
- SMPL: 72 poz + 10 şekil parametresi, 6890 köşe; $T = \mathbf{T}_\mu + B_s(\boldsymbol\beta) + B_p(\boldsymbol\theta)$, deri giydirme fonksiyonu $W$.
- Videodan 3B insan: siluet + uzaklık dönüşümü ile poz, T-pozuna çevirme (unposing) ile ortak şekil, kareler arası renk aktarımı ile doku.
- Pupil merkezi: ResNet-50 + GAP + ELU + 4 FC, 12 çıkış; hata ölçütü $\max(d_l, d_r)/\text{IPD}$; 2–5 ms tahmin süresi.

## Detaylı Açıklamalar

- Derinlik görüntüsünden poz tanımada problem, zor bir regresyon problemi yerine piksel düzeyinde bir sınıflandırma problemine dönüştürülür. Her piksel 31 vücut parçasından birine atanır. Parçalar, eklemlerin etrafında kalacak biçimde tanımlanır; sağ-sol ve üst-alt ayrımı yapılır. Rastgele ormandaki her ağaç bir pikseli yaprağa kadar indirir ve yaprakta bir parça olasılık dağılımı bulunur; ağaçların dağılımları ortalanır. Parça olasılıkları 3B uzayda yoğunluk olarak düşünülüp mean shift ile yerel tepeler (modlar) bulunur; her tepe bir eklem önerisidir. Aynı bölgedeki birden fazla parça tek bir ekleme birleştirilebilir (dört baş parçası tek baş eklemi verir). Kare başına bağımsız çalıştığı için önceki karede hata olsa bile sistem toparlanır.
- Sentetik veri, gerçek hareket yakalama pozlarının farklı vücut modelleri, giysiler, saçlar ve kamera konumlarıyla yeniden işlenmesiyle üretilir. Böylece etiket (her pikselin hangi parçaya ait olduğu) kendiliğinden elde edilir; gerçek görüntüleri elle etiketlemek gerekmez. Eğitimde yalnız sentetik veri, testte hem sentetik hem gerçek veri kullanılmıştır.
- SMPL tabanlı yöntemde fikir, bir ortalama insan şekline şekil ve poz deformasyonlarını ekleyip deri giydirme fonksiyonuyla istenen poza getirmektir. Makale buna her köşe için serbest ofset $\mathbf{D}$ ekler; böylece giysi ve saç gibi çıplak modelin dışındaki ayrıntılar da temsil edilir. Ofsetleri tek bir karede değil bütün videoda tutarlı kestirmek için her karedeki siluet ışınları ortak bir kanonik poza (T-pozu) geri çevrilir; bu adıma "unposing" denir. Böylece optimizasyon tek bir şekil üzerinde yapılır, parametre sayısı ve bellek kullanımı azalır.
- Pupil merkezi çalışmasında hız ve doğruluk arasındaki denge vurgulanır. Model ResNet-50 omurgasını basit bir regresyon başıyla birleştirir ve 12 sayılık bir vektör (6 noktanın koordinatları) üretir. Hata ölçütü göz merkezleri arası uzaklıkla normalize edildiği için farklı görüntü boyutları arasında karşılaştırılabilir; 0,025 eşiği neredeyse tam merkez, 0,05 eşiği biraz daha geniş bir çember anlamına gelir. Sunucu kendi değerlendirmesinde yüksek fiyatlı donanımla ölçüm yapıldığını, ortalama bir sistemdeki performansın da verilmesi gerektiğini, artırma oranlarının gerekçesinin ve tahmin sürelerinin standart sapmasının açıklanmadığını belirtti (ekrandan, 01:00:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
