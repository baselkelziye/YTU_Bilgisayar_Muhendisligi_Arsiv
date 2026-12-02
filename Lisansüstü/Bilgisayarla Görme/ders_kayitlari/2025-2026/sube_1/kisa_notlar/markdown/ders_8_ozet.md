# Ders 8 Çalışma Özeti

## Genel Konular

- Dersin biçimi ve kaynağı
  - Ders, Stanford CS231n dersinin "Robot Learning" başlıklı 17. ders slaytları (103 sayfa) üzerinden iki öğrencinin yaptığı sunumla işlendi (ekrandan, 00:05:00).
  - Sunumun akışı: problem tanımı, robot algısı, pekiştirmeli öğrenme (RL), model öğrenme ve modele dayalı planlama, taklit yoluyla öğrenme, robotik temel modeller ve kalan zorluklar.
- Robot öğrenmesinin problem tanımı
  - Gözetimli öğrenmede veri ve doğru etiket hazırdır; öz-gözetimli öğrenmede etiket yoktur ama yine çevreyle etkileşim yoktur.
  - Robot öğrenmesinde bir ajan (robot) fiziksel bir çevrede hareket eder, yaptığı eylem çevreyi değiştirir ve robot bir geri bildirim alır. Doğru ya da yanlış yerine "daha iyi" ve "daha kötü" vardır.
  - Döngü (ekrandan, 00:10:00): İnsan ajana bir hedef $g$ verir; ajan durum $s_t$ ve ödül $r_t$ alır, eylem $a_t$ üretir; fiziksel dünya yeni ödül $r_{t+1}$ ve yeni durum $s_{t+1}$ döndürür.
  - Örnekler: çubuk dengeleme (cart-pole), robotun yürümesi, Atari oyunları (yalnız pikseller), Go, metin üretimi (kelime seçmek bir eylemdir), sohbet botları, insan beğenisine göre ödül alan çamaşır katlayan robot.
  - Alandaki büyük araştırma grupları slaytta: Toyota Research Institute, Meta AI Research, Google Robotics, Nvidia Research (ekrandan, 00:05:00).
- Robot algısı (robot perception)
  - Robot dünyayı kamera, LiDAR, dokunma ve kuvvet sensörleri gibi birden çok sensörle algılar ve bunları birleştirerek kendi durumunu oluşturur.
  - Gerçek dünya düzensizdir ve sürekli değişir; bu yüzden algı hiçbir zaman yüzde yüz doğru değildir, hep belirsizlik vardır.
  - Bilgisayarla görmede sistem yalnız görüntüye bakar; robot görmede algı ile hareket birbirine bağlıdır: robotun hareketi bir sonraki görüntüyü değiştirir (algı-eylem döngüsü). Örnekler: engel görüp yön değiştiren drone, nesneyi daha iyi görmek için konum değiştiren robot kol.
- Pekiştirmeli öğrenme (RL)
  - RL, çevreyle etkileşen ajanları ödülü en büyütecek biçimde deneme yanılmayla eğitir (ekrandan, 00:15:00).
  - Gözetimli öğrenmeden farkları: veri sabit değildir, robotun davranışına göre değişir; ödül gecikmeli gelebilir; çevre stokastiktir (aynı eylem farklı sonuç verebilir); dünya türevlenemez.
  - Türevlenemezlik: dünyanın içinden geri yayılım yapılamaz, $dr_t/da_t$ hesaplanamaz (ekrandan, 00:20:00).
- Oyun örnekleri
  - Atari: model yalnız ekrandaki piksellere bakar, son dört kareyi girdi alır ve her eylem için ileride kazandıracağı değeri gösteren bir sayı üretir; en yüksek değerli eylemi seçer. Breakout videosunda eğitim süresi arttıkça ajanın duvarın arkasına tünel açma stratejisini keşfettiği gösterildi (ekrandan, 00:25:00).
  - AlphaGo (Ocak 2016): taklit öğrenmesi + ağaç arama + RL; 18 kez dünya şampiyonu Lee Sedol'u yendi. AlphaGo Zero (Ekim 2017): taklit öğrenmesi yok, yalnız kendi kendine oyun. AlphaZero (Aralık 2018): satranç ve shogiye genelleşti. MuZero (Kasım 2019): oyunun kurallarını da bilmeden, öğrenilmiş bir modelle planlama (ekrandan, 00:30:00).
  - Çok oyunculu ve çok parametreli oyunlar (StarCraft, Dota) için çoklu ajan RL örnekleri.
- Gerçek dünyada RL
  - Engebeli arazide yürüyen bacaklı robotlar ve becerikli el manipülasyonu (OpenAI 2019 robot el ile Rubik küpü, Science Robotics 2023 el içi yeniden yönlendirme) (ekrandan, 00:35:00).
  - Modelden bağımsız (model-free) RL'nin sorunları: çok fazla deneme gerekir, güvenlik riski vardır (robot kendine, çevreye ya da insana zarar verebilir), neden öyle davrandığı açıklanamaz, insan gibi sonucu kafasında canlandıramaz.
- Model öğrenme ve modele dayalı planlama
  - Amaç dünyanın nasıl işlediğine dair bir model (durum geçiş fonksiyonu) öğrenmek ve bu modelle geleceği planlamak; planın ilk eylemi uygulanır, oluşan yeni durum gözlenir, plan gradyan inişiyle optimize edilir.
  - Durum temsilleri: piksel dinamiği (Deep Visual Foresight, konvolüsyonel LSTM ile gelecekteki pikselleri tahmin), anahtar nokta dinamiği (yalnız nesne üzerindeki noktaların gelecekteki yeri), parçacık dinamiği (şekil değiştiren nesneler binlerce parçacıkla; RoboCook'ta hamur, graf sinir ağıyla tahmin).
- Taklit yoluyla öğrenme (imitation learning)
  - Uzman gösterimleri veri seti olarak kaydedilir ve gözetimli öğrenme yapılır; temel yöntem davranış klonlamadır (behavior cloning).
  - Sorun hata birikimidir: robot rotadan biraz saparsa uzmanın hiç görmediği durumlara düşer. Çözüm uzmanı döngüye katmaktır: ortamda deneme (rollout) → uzman geri bildirimi/gösterimi → eğitim verisi → gözetimli öğrenme → politika (ekrandan, 00:45:00).
  - Ters pekiştirmeli öğrenme (inverse RL): önce uzmanın en büyüttüğü ödül fonksiyonu bulunur, sonra robot bu ödülü en büyütecek biçimde eğitilir.
  - Açık (explicit) politika gözlemden doğrudan eylem tahmin eder; örtük (implicit) politika bir enerji fonksiyonu öğrenir ve enerjiyi en küçükleyen eylemi seçer. Difüzyon politikası gürültüden başlayıp yinelemeli gürültü giderme ile eylem üretir.
- Robotik temel modeller (foundation models)
  - Durum ve geçiş fonksiyonu modellenmez; gözlem ve hedef alıp eylem üreten bir politika kullanılır, karmaşıklık sinir ağına bırakılır. Örnekler: görme-dil-eylem modelleri (VLA), büyük davranış modelleri (LBM).
  - Pi-Zero ($\pi_0$, Physical Intelligence): farklı robot gövdelerinden oluşan (cross-embodiment) veri setiyle ön eğitim, önceden eğitilmiş VLM + "action expert"; zor görevler için özel son eğitim, görülmemiş görevlere uyum (ekrandan, 00:50:00).
- Kalan zorluklar
  - Değerlendirme: fiziksel test pahalı, yavaş ve gürültülüdür; eğitim kaybı ile başarı oranı her zaman ilişkili değildir. Simülasyon kullanılır ama kumaş, sıvı ve şekil değiştiren nesnelerde gerçeklikle fark büyüktür.
  - Dünya modelleri (ör. NVIDIA Cosmos): eylemi yapmadan önce dünyanın sonra nasıl görüneceğini tahmin etmek.
  - İnternet verisiyle eğitilen LLM/VLM'ler fiziği, geometriyi ve yer çekimini tam kavrayamaz.
  - Her robotik çalışma bir sistem çalışmasıdır: gecikmeler, hesaplama ve modüller arası iletişim (ekrandan, 00:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Bu derste anlatımı öğrenciler yaptı; hoca konuya dair ayrı bir vurgu yapmadı.
  - Ders sonunda hoca, bu sunumla Stanford dersinin slaytlarının tamamlandığını, dersin ilk yarısında altyapının ayrıntılı kurulduğunu, sonraki bölümlerin daha çok uygulama olduğunu belirtti.
- Sunumda öne çıkan ana fikirler
  - Robot öğrenmesinde veri sabit değildir; robotun davranışı gördüğü veriyi değiştirir.
  - Dünya türevlenemez olduğu için klasik geri yayılım doğrudan kullanılamaz; RL dolaylı, deneme yanılmaya dayalı çalışır.
  - Davranış klonlamanın temel sorunu hata birikimidir.

## Kısa Tekrar Notları

- Döngü: hedef $g$ → ajan; durum $s_t$, ödül $r_t$ → eylem $a_t$ → dünya → $r_{t+1}$, $s_{t+1}$.
- RL: çevreyle etkileşim + ödülü en büyütme + deneme yanılma.
- RL ile gözetimli öğrenme farkı: değişen veri, gecikmeli ödül, stokastik çevre, türevlenemez dünya ($dr_t/da_t$ yok).
- Atari ajanı: son 4 kare girdi, her eylem için bir değer çıktısı.
- AlphaGo (2016) → AlphaGo Zero (2017) → AlphaZero (2018) → MuZero (2019).
- Model-free RL: çok veri, güvenlik riski, yavaş öğrenme.
- Model tabanlı: geçiş fonksiyonu öğren, planla, ilk eylemi uygula, yeniden planla. Temsiller: piksel, anahtar nokta, parçacık.
- Taklit: davranış klonlama (hata birikimi) → uzmanı döngüye katma; ters RL ödülü öğrenir.
- Açık politika ortalama alıp çok modlu durumda bozulabilir; örtük politika enerji fonksiyonu kullanır; difüzyon politikası gürültüden eylem üretir.
- Temel modeller: VLA, LBM, $\pi_0$ (ön eğitim + son eğitim).
- Zorluklar: değerlendirme, simülasyon-gerçek farkı, dünya modelleri, sistem düzeyi tasarım.

## Detaylı Açıklamalar

Robot öğrenmesi, robota her hareketi tek tek kodlamak yerine çevrede deneyerek ve geri bildirim alarak daha iyi kararlar vermeyi öğrenmesini hedefler. Gözetimli öğrenmede model sabit bir veri kümesindeki girdileri doğru etiketlere eşlemeyi öğrenir ve modelin ne yaptığı veriyi değiştirmez. Robot öğrenmesinde ise ajanın her eylemi çevreyi, dolayısıyla bir sonraki gözlemi değiştirir. Bu yüzden robotun gördüğü veri kendi davranışının bir sonucudur ve öğrenme ilerledikçe değişir.

Robot algısı birden çok sensörden gelen bilginin birleştirilmesiyle bir durum temsili oluşturmaktır. Sunumda klasik bilgisayarla görme ile robot görme arasındaki fark vurgulandı: klasik sistem yalnız verilen görüntüye bakar, robot ise hareket ederek gördüğü şeyi değiştirir. İyi bir robot hem gördüğüne göre mantıklı hareket etmeli hem de yaptığı hareketle bir sonraki algısını iyileştirmelidir.

Pekiştirmeli öğrenmede gözetimli öğrenmedeki gibi kayıp fonksiyonunun türevini alıp geri yayılım yapmak mümkün değildir, çünkü ödülü üreten şey fiziksel dünyadır ve ödülün eyleme göre türevi ($dr_t/da_t$) hesaplanamaz (ekrandan, 00:20:00). Ayrıca ödül çoğu zaman gecikmelidir (Go'da sonuç oyun sonunda belli olur) ve aynı eylem her seferinde aynı sonucu vermez. Atari örneğinde ajan oyun kuralları hakkında hiçbir bilgiye sahip değildir; ardışık dört kareye bakarak her eylemin ileride getireceği değeri tahmin eder. Başta rastgele olan eylemlerden yüksek puan getirenler zamanla tercih edilir hale gelir.

Model-free yöntemlerin çok sayıda deneme gerektirmesi ve güvenlik riskleri, dünyanın bir modelini öğrenip onunla plan yapan yaklaşımlara yol açar. Durumun nasıl temsil edileceği burada ana sorudur: tüm pikselleri tahmin etmek pahalıdır; anahtar noktalar katı nesneler için yeterlidir; hamur gibi şekil değiştiren nesneler parçacık bulutu olarak temsil edilip graf sinir ağıyla dinamikleri öğrenilebilir.

Taklit yoluyla öğrenmede uzman gösterimleri gözetimli öğrenme verisi olur. Davranış klonlama basit ama kırılgandır: küçük bir sapma robotu uzmanın hiç gitmediği bir duruma taşır ve hatalar birikir. Uzmanın döngüye katıldığı yinelemeli veri toplama bu sorunu azaltır. Robotik temel modeller ise büyük ve çeşitli veriyle eğitilip gözlem ve dil komutundan doğrudan eylem üretir; amaçları her şeyi mükemmel yapmak değil, her zaman fiziksel olarak uygulanabilir ve akıcı hareketler üretmektir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
