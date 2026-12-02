# Ders 8 Genişletilmiş Notu: Robot Öğrenmesi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kaynağı ve Akışı
- 2. Robot Öğrenmesinin Problem Tanımı
- 3. Robot Algısı
- 4. Pekiştirmeli Öğrenme
- 5. Oyunlarda Pekiştirmeli Öğrenme
- 6. Gerçek Dünyada Pekiştirmeli Öğrenme ve Sınırları
- 7. Model Öğrenme ve Modele Dayalı Planlama
- 8. Taklit Yoluyla Öğrenme
- 9. Robotik Temel Modeller
- 10. Kalan Zorluklar ve Gelecek
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kaynağı ve Akışı

Bu ders, Stanford CS231n dersinin "Robot Learning" başlıklı 17. ders slaytları (103 sayfa) üzerinden iki öğrencinin yaptığı sunumla işlendi (ekrandan, 00:05:00). Sunumun ilk yarısında problem tanımı, robot algısı ve pekiştirmeli öğrenme (reinforcement learning, RL) anlatıldı; ikinci yarısında model öğrenme ve modele dayalı planlama, taklit yoluyla öğrenme, robotik temel modeller ve alandaki açık sorunlar ele alındı.

Sunumun ana fikri şudur: robotlara her şeyi tek tek kodlamak ya da önceden söylemek yerine öğrenme algoritmaları kurulur ve robotun denemesi, bazen bozması ve zamanla kendi kendine daha iyi hale gelmesi beklenir.

## 2. Robot Öğrenmesinin Problem Tanımı

### 2.1 Gözetimli ve öz-gözetimli öğrenmeden farkı

Şimdiye kadar derste çoğunlukla gözetimli öğrenme (supervised learning) görülmüştü. Orada elde veri ve doğru cevap vardır: bir fotoğrafın kedi mi köpek mi olduğu önceden etiketlenmiştir ve modelin tek işi girdiyi doğru etikete eşlemeyi öğrenmektir. Sınıflandırma ve regresyon bu gruptadır.

Öz-gözetimli öğrenmede (self-supervised learning) etiket yoktur, yalnız veri vardır. Model veriyi sıkıştırıp geri açarak ya da eksik kısmını tahmin ederek verinin yapısını kendi çıkarır. Ancak burada da çevreyle, gerçek dünyayla bir etkileşim yoktur; model yalnız kendisine verilen veriye bakar.

Robot öğrenmesinde ise işin içine ajan olarak adlandırılan bir robot ve bir çevre girer. Robot çevrenin içinde hareket eder ve yaptığı şey gerçek dünyada bir değişime yol açar. Ajanın amacı zamanla daha iyi kararlar almayı öğrenmektir. Burada kesin bir doğru ya da yanlış yoktur; daha iyi ve daha kötü vardır.

Slaytta alanın hızla büyüdüğü ve büyük kurumların bu konuda çalıştığı vurgulandı: Toyota Research Institute, Meta AI Research, Google Robotics ve Nvidia Research (ekrandan, 00:05:00). Bunun nedeni, öğrenen robotların yalnız fabrikalarda değil evlerde, hastanelerde ve sokakta da kullanılabilecek olmasıdır.

### 2.2 Ajan-çevre döngüsü

Problemin bileşenleri bir hedef, bir robot (ajan) ve fiziksel dünyadır. Slayttaki şema şöyledir (ekrandan, 00:10:00):

```text
İnsan --(hedef g)--> Ajan
Ajan  --(eylem a_t)--> Fiziksel Dünya
Fiziksel Dünya --(ödül r_{t+1}, durum s_{t+1})--> Ajan
Ajan bir sonraki adımda s_t ve r_t olarak bunları kullanır
```

Robot bir hareket yapar, dünya buna tepki verir, robot bir geri bildirim alır ve döngü böyle sürer. Hedef dışarıdan (insandan) gelir; durum ise robotun kendi sensörlerinden algılayarak oluşturduğu bilgidir.

### 2.3 Örnekler

- **Çubuk dengeleme (cart-pole):** Robot çubuğun açısını ve hızını görür, buna göre arabayı sağa ya da sola iter. Çubuk düşmezse ödül, düşerse ceza alır; deneye deneye dengeyi öğrenir.
- **Robotun yürümesi:** Durum eklemlerin açıları ve hızlarıdır, eylem motorlara uygulanan kuvvettir. Amaç dengede kalıp ileri gitmektir. Robot, bir çocuk gibi düşe kalka yürümeyi öğrenir.
- **Atari oyunları:** Robot yalnız ekrandaki piksellere bakar. Oyun kurallarını, neyin top, neyin raket olduğunu bilmez; yaptığı hareketin piksel ve skor karşılığına göre öğrenir.
- **Go:** Ajan bütün taşların konumunu görür, nereye taş koyacağını seçer ve en sonunda kazanıp kazanmadığına göre ödül alır. Burada ödül tek bir hamleye değil uzun vadeli stratejiye bağlıdır.
- **Metin üretimi:** Model mevcut kelimelere bakıp sonraki kelimeyi tahmin eder; kelime seçmek de bir eylemdir.
- **Sohbet botu:** Durum konuşmanın o anki halidir; bot bir cevap seçer, insan memnun kalırsa ödül alır. Doğru cevap yoktur, daha iyi cevaplar vardır.
- **Çamaşır katlayan robot:** Robot kameradan görüntü alır ve çamaşırı hareket ettirir. İnsan katlanmış çamaşırı beğenirse ödül alır; yani ödülü veren, öğretmen rolündeki insandır.

## 3. Robot Algısı

### 3.1 Robot dünyayı nasıl algılar?

Robot algısı (robot perception), robotun dünyayı kamera, LiDAR, dokunma ve kuvvet sensörleri gibi kaynaklardan nasıl algıladığıdır. İnsanın beş duyusu olduğu gibi robotun da farklı sensörleri vardır ve robot bunlardan gelen bilgiyi birleştirip kendi içinde bir durum temsili oluşturur (ekrandan, 00:10:00; slaytta durum $s_t$ vurgulanmış).

Sunumda bir bebek fotoğrafı üzerinden benzetme yapıldı: bebek için etraftaki kitaplar, oyuncaklar her şey yenidir ve hangisinin ne olduğu net değildir. Robot için de gerçek dünya düzensizdir; nesneler net değildir, ortam sürekli değişir, insanlar girip çıkar. Bu yüzden robotun algısı hiçbir zaman yüzde yüz doğru değildir, her zaman bir belirsizlik vardır.

### 3.2 Bilgisayarla görme ile robot görme farkı

Bilgisayarla görme sistemi yalnız resme bakar. Robot görmede ise robot hareket eder, dokunur, bazen düşer; algı ile hareket birbirinden bağımsız değildir. Robotun gerçek dünyada bir varlığı vardır ve kendi hareketiyle çevreyi değiştirir.

### 3.3 Algı-eylem döngüsü

Robotlar düz bir çizgide ("önce bak, sonra iş yap, bitir") çalışmaz. Robot bakar, hareket eder; hareket ortamı değiştirir; ortam değişince yeniden bakmak zorunda kalır. Örnekler:

- Engeli gören bir drone yön değiştirir; yön değiştirince kameranın açısı ve gördüğü manzara da değişir.
- Bir robot kol nesneyi daha iyi görmek için konumunu değiştirir; ama kolu oynatınca bir şeye çarpıp onu düşürebilir.

Bu döngünün iyi kapanması için iki koşul gerekir: robotun gördüğüne göre yaptığı hareket mantıklı olmalı ve yaptığı hareket bir sonraki görmesini gerçekten iyileştirmelidir.

## 4. Pekiştirmeli Öğrenme

### 4.1 Temel fikir

Robot durumu oluşturduktan sonraki kritik soru, bu durumu bir eyleme nasıl dönüştüreceğidir. Burada pekiştirmeli öğrenme devreye girer. Slayttaki tanım (ekrandan, 00:15:00): RL, bir çevreyle etkileşen ajanları eğitir ve bu ajanlar ödülü en büyütmeyi deneme yanılmayla (trial and error) öğrenir.

Robot önce içinde bulunduğu durumu görür, buna göre bir hareket seçer, ardından çevre bu harekete göre bir geri bildirim verir. Örneğin robot kolunu bir nesneye uzatır; nesneye çarpıp düşürebilir ya da nesneyi kavrayıp kaldırabilir. Her hareketin bir puan karşılığı olur ve robot bir sonraki adımda yüksek puanlı hareketi seçmeye çalışır.

### 4.2 RL ile gözetimli öğrenmenin karşılaştırması

Slaytta iki yapı yan yana gösterildi (ekrandan, 00:20:00): RL'de çevre ajana durum $s_t$ ve ödül $r_t$ verir, ajan eylem $a_t$ üretir; bir sonraki adımda çevre değişmiş olur ve $s_{t+1}$, $r_{t+1}$ gelir. Gözetimli öğrenmede ise önceden hazırlanmış bir veri seti vardır; model bir tahmin yapar, dosyadaki doğru cevapla karşılaştırılır ve model ne yaparsa yapsın veri seti değişmez.

Sunumda vurgulanan farklar:

- **Değişmeyen veri - değişen veri:** Gözetimli öğrenmede veri baştan bellidir ve eğitim boyunca değişmez. RL'de veri robotun kendi yaptıklarının sonucudur; robot öğrendikçe davranışı, davranışı değiştikçe karşılaştığı durumlar değişir.
- **Gecikmeli ödül:** Bir şeyin iyi mi kötü mü olduğu çoğu zaman hemen anlaşılmaz; oyunda yapılan hareketlerin başarılı olup olmadığı oyunun sonunda görülür.
- **Stokastiklik:** Aynı şey iki kez yapılsa bile sonuç aynı olmayabilir. Robot kol aynı hareketle bazen nesneyi tutar, bazen düşürür; sohbet botunun aynı cevabını bazen insanlar beğenir, bazen beğenmez. Gözetimli öğrenmede ise aynı veri aynı hatayı verir.
- **Türevlenemezlik:** Slayttaki ifadeyle dünyanın içinden geri yayılım yapılamaz ve $dr_t/da_t$ hesaplanamaz (ekrandan, 00:20:00).

### 4.3 Neden geri yayılım yetmiyor?

Gözetimli öğrenmede bir kayıp fonksiyonu vardır; modelin hatası türev yoluyla geriye doğru hesaplanır ve kayıp azaltılarak model düzeltilir. RL'de model ile ödül arasında gerçek dünya vardır. Gerçek dünyanın türevi alınabilir bir matematiksel formülü yoktur: robot hareket eder, dünya tepki verir ve ikisi sürekli değişir. Bu yüzden klasik geri yayılım doğrudan kullanılamaz; RL daha dolaylı, deneme yanılmaya dayalı yöntemlerle çalışır.

## 5. Oyunlarda Pekiştirmeli Öğrenme

### 5.1 Atari oyunları

Bu örneğin önemi, bilgisayara oyunla ilgili özel bir bilgi verilmemesidir. Birçok farklı Atari oyunu vardır, kurallar önceden kodlanmaz ve modele verilen tek şey ekrandaki piksellerdir. Aynı algoritma farklı oyunları oynayabilir; amaç en yüksek skoru almaktır. Ajan sağa-sola gitme ya da ateş etme gibi basit hareketler yapar; skor artarsa iyi, düşerse kötüdür. Başta rastgele yapılan hareketlerden yüksek puan getirenler zamanla rastgelelikten çıkar ve anlamlı, başarılı hareketlere dönüşür.

Tek bir kare hareketi anlamaya yetmez, çünkü topun yönü ve hızı tek fotoğraftan anlaşılmaz. Bu yüzden ardışık son dört kare birlikte girdi olarak verilir. Model bu karelere bakarak ekranda neyin hareket ettiğini kendisi çıkarır; bunlar tek tek tanımlanmaz. Çıktıda yapılabilecek her hareket için bir sayı üretilir: "bu hareketi yaparsam ileride bana ne kadar kazanç sağlar?" sorusunun cevabı. Model her karede ekrana bakar, her hareket için bu değeri hesaplar ve en iyi görüneni seçer.

> **Ek bilgi (derste anlatılmadı):** Her eylem için gelecekteki toplam ödülün beklenen değerini tahmin eden bu fonksiyona eylem-değer fonksiyonu ya da Q fonksiyonu denir. Atari oyunlarını piksellerden öğrenen DeepMind çalışması bu fonksiyonu derin bir konvolüsyonel ağla yaklaşıklayan Deep Q-Network (DQN) yöntemidir.

Sunumda Breakout oyununun eğitim videosu açıldı (ekrandan, 00:25:00). Belli bir eğitim süresinden sonra ajan topu hızla karşılamayı öğrenir; daha uzun eğitimden sonra ise tuğla duvarın bir yanından tünel açıp topu duvarın arkasına göndermenin daha faydalı olduğunu kendisi keşfeder.

**Soru:** Bu bir oyun; gerçek dünyada durum nasıl? **Cevap:** Oyunda hata yapmanın ve oyunu sıfırlamanın maliyeti yoktur. Gerçek dünyada hatalar pahalıdır, zaman alır, bazen geri dönüşü yoktur ve robot kırılabilir. Yine de Atari çalışması, algıdan karara kadar her şeyin uçtan uca öğrenilebileceğini gösterdiği için önemli bir dönüm noktasıdır.

### 5.2 AlphaGo'dan MuZero'ya

Slayttaki zaman çizelgesi (ekrandan, 00:30:00):

| Sistem | Tarih | Özellik |
|---|---|---|
| AlphaGo | Ocak 2016 | Taklit öğrenmesi + ağaç arama + RL; 18 kez dünya şampiyonu Lee Sedol'u yendi |
| AlphaGo Zero | Ekim 2017 | AlphaGo'nun sadeleştirilmiş hali; taklit öğrenmesi yok; o sırada 1 numara olan Ke Jie'yi yendi |
| AlphaZero | Aralık 2018 | Satranç ve shogi gibi diğer oyunlara genelleşti |
| MuZero | Kasım 2019 | Öğrenilmiş bir modelle planlama |

AlphaGo önce usta insanların oynadığı oyunları izleyerek öğrenir, sonra kendi kendine oynayarak gelişir. AlphaGo Zero'ya insan oyunu gösterilmez; yalnız oyunun kurallarını bilir, kendi kendine oynar, hatalarından ders çıkararak kendini günceller ve önceki AlphaGo'yu da geçer. Bu, bilgisayara her şeyin tek tek öğretilmesinin gerekmediğini, ortam doğru kurulursa kendi kendine öğrenebildiğini gösterir. AlphaZero aynı sistemin satranç ve shogide de çalıştığını gösterdi. MuZero'da oyunun kuralları bile açıkça verilmez; ajan oynaya oynaya kuralları (dünyanın modelini) kendisi çıkarır ve bununla plan yapar.

Sunumda bu sistemlerin "önce hareket edip sonra düşündüğü" yorumu yapıldı: insan hareket etmeden önce sonucunu düşünür, öğrenen ajan ise önce dener sonra sonuçtan öğrenir; bu gerçek dünyada sorun yaratabilir (bölüm 6). Ayrıca Lee Sedol'un 2019'da emekli olurken yapay zekâya karşı artık zirvede olamayacağını söylediği aktarıldı; bu, iyi kurulmuş bir RL sisteminin insanın aklına gelmeyen stratejileri bulabildiğini gösterir.

<!-- BELİRSİZ: 00:28:35 civarında ilk AlphaGo için söylenen "4 bilgisayar" ifadesi altyazıda anlaşılmıyor; nota alınmadı. -->

### 5.3 Çok oyunculu karmaşık oyunlar

StarCraft ve Dota gibi oyunlarda çok sayıda farklı karakter, farklı yetenekler, takım arkadaşları, rakipler ve zaman kısıtı vardır; parametre sayısı çok büyüktür. Sunumda, StarCraft için geliştirilen AlphaStar'ın insan seviyesinde oynadığı ve bunun birden fazla ajanın birlikte öğrenmesiyle sağlandığı, beş ajanın takım gibi birlikte oynayarak insanları yendiği anlatıldı. Bu örnekler RL'nin artık çok oyunculu ve çok parametreli oyunları da öğrenebildiğini gösterir.

> **Ders sonrası not:** Sunumda beş ajanın takım halinde oynaması AlphaStar'a ve 2018'e bağlandı. Büyük olasılıkla burada iki çalışma karışmıştır: beş ajanın takım olarak oynadığı sistem Dota 2 için geliştirilen OpenAI Five'dır (2018-2019); StarCraft II için geliştirilen AlphaStar (2019) ise tek bir oyuncuyu yöneten ve bir ajanlar "ligi" içinde eğitilen bir sistemdir.

## 6. Gerçek Dünyada Pekiştirmeli Öğrenme ve Sınırları

### 6.1 Bacaklı robotlar

Oyunlardan gerçek dünyaya geçildiğinde robotun ekranda değil gerçek hayatta bir şey yapması gerekir. Sunumda engebeli arazide yürüyen, üzerine bir insan çıktığında bile dengede kalabilen bacaklı robotlar gösterildi. Zemin kayabilir, taş, çukur ya da rüzgâr olabilir. Robot "ayağımı şuraya koyarsam düşer miyim?" sorusunun cevabını ayağını oraya koyarak öğrenir. İnsan ise düşebileceğini önceden hayal eder ve o hareketi hiç yapmaz.

### 6.2 Becerikli manipülasyon

Nesne tutmak yürümekten de zordur. Bir nesneyi parmaklarla döndürmek insan için basittir ama robot için çok karmaşıktır: nesneyi kaldırırken ne kadar sıkması gerektiğini bilmez ve nesne elinden kayabilir. Robot ne kadar güçlü, ne kadar nazik tutacağını deneyerek öğrenir. Slayttaki örnekler (ekrandan, 00:35:00): OpenAI'ın 2019'daki robot elle Rubik küpü çözme çalışması ve "Visual Dexterity: In-Hand Reorientation of Novel and Complex Object Shapes" (Science Robotics 2023).

### 6.3 Modelden bağımsız RL'nin sorunları

Deneme yanılmayla öğrenen, dünyanın modelini kurmayan (model-free) RL'nin sorunları şöyle sıralandı:

- **Çok fazla deneme gerekir:** AlphaGo Zero'nun başarısının arkasında çok sayıda makine ve milyonlarca oyun vardır. Gerçek hayatta bu kadar deneme çoğu zaman mümkün değildir.
- **Güvenlik:** Robot öğrenirken hata yaptığında yalnız puan kaybetmez; birine çarpabilir, bir şeyi ya da kendini kırabilir, insana zarar verebilir.
- **Açıklanamazlık:** Bir şey ters gittiğinde modelin neden öyle davrandığı geriye dönüp kestirilemez.
- **İnsan gibi öğrenmez:** İnsan mutfakta bıçağı belli bir biçimde tutarsa elini keseceğini önceden kafasında canlandırır ve bunu denemez. Model-free bir robot ise önce eli keser, sonra o hareketin zararlı olduğunu öğrenir.

Sonuç olarak model-free RL çalışır ama riskli ve yavaştır; dünyayı daha iyi anlayabilen, eylemin sonucunu önceden düşünebilen modellere ihtiyaç vardır. Sunumun ikinci kısmı bu noktadan devam etti.

<!-- BELİRSİZ: 00:35:46 civarında AlphaGo Zero'nun eğitim maliyetiyle ilgili söylenen "üç bin yıl" ifadesi altyazıda anlaşılmıyor; nota alınmadı. -->

## 7. Model Öğrenme ve Modele Dayalı Planlama

### 7.1 Temel fikir

Bu yaklaşımda robotun dünyanın nasıl çalıştığını anlaması hedeflenir. Amaç, dünyanın nasıl işlediğine dair bir model, yani bir durum geçiş fonksiyonu öğrenmek ve bu modeli kullanarak geleceği planlamaktır. İşleyiş şöyledir:

- Öğrenilen modelle bir plan (eylem dizisi) çıkarılır; plan gradyan inişiyle optimize edilir.
- Planın yalnız ilk eylemi gerçekleştirilir.
- Oluşan yeni durum gözlenir ve plan bu duruma göre yeniden yapılır.

> **Ek bilgi (derste anlatılmadı):** Her adımda planı yeniden yapıp yalnız ilk eylemi uygulama stratejisine model öngörülü kontrol (model predictive control, MPC) denir. Model türevlenebilir bir sinir ağı olduğu için, gerçek dünyanın aksine, eylemlere göre gradyan alınabilir ve plan doğrudan optimize edilebilir.

Buradaki asıl soru durumun nasıl ifade edileceğidir. Sunumda üç temsil anlatıldı.

### 7.2 Piksel dinamiği

İlk yaklaşım piksel dinamiğidir; literatürde Deep Visual Foresight olarak geçer. Ağ kamera görüntüsünü alır ve gelecekteki piksellerin nasıl görüneceğini tahmin eder. Bunun için konvolüsyonel LSTM katmanları kullanılmıştır. Örnekte robotun bir şişeyi ittiğinde şişenin nasıl hareket edeceği tahmin edilir (ekrandan, 00:40:00; slaytta "transparent object" örneği).

### 7.3 Anahtar nokta dinamiği

Görüntüdeki bütün pikselleri tahmin etmek maliyetli olduğu için anahtar nokta dinamiği (keypoint dynamics) kullanılır. Bütün pikseller yerine yalnız nesnenin üzerinde belirli anahtar noktalar seçilir ve robot eylemi gerçekleştirdikten sonra bu noktaların nerede olacağı tahmin edilir. Örnek videoda robot bir kutuyu iterken kutunun üzerindeki noktaların itmeden sonraki yerleri gösterilir.

### 7.4 Parçacık dinamiği

Katı olmayan, basit şekilli olmayan, örneğin tanecikli nesnelerde parçacık dinamiği (particle dynamics) kullanılır. Nesne tek bir bütün olarak değil, binlerce küçük parçacıktan oluşan bir küme olarak modellenir.

Bu yaklaşımı kullanan bir proje RoboCook'tur. Amaç belirli araçlarla hamur gibi bir nesneyi işlemektir. Zorluk, hamurun şekil tutabilen bir nesne olması ve her işlemde şeklinin değişmesidir. Hamur bir parçacık bulutu olarak temsil edilir ve dinamikleri graf sinir ağlarıyla tahmin edilir. Kavrama, bastırma ve silindirik bir araçla açma işlemlerinde tahminler gerçek sonuca (ground truth) yakın çıkar. Proje, hamurdan bir mantı (dumpling) yapılana kadar gereken adımları (bıçağı alma, tutucuyu alma, bastırma, açma gibi) sırayla planlayıp başarıyla uygular.

## 8. Taklit Yoluyla Öğrenme

### 8.1 Temel fikir

Taklit yoluyla öğrenmede (imitation learning) robotun çevreyi keşfedip kendi kendine ödül araması yerine bir uzman sürece katılır. Uzman (örneğin bir insan) işin nasıl yapılacağını bilir; görevi gerçekleştirir ve karşılaştığı durumlar ile yaptığı eylemler bir veri seti olarak kaydedilir. Bu veri seti üzerinde gözetimli öğrenme yapılır. Slayttaki benzetme, bir annenin yaptığını taklit eden çocuktur: uzman anne, çocuk ise eğitilen modeldir.

### 8.2 Davranış klonlama ve hata birikimi

En temel yöntem davranış klonlamadır (behavior cloning). Sorunu hata birikimidir: robot küçük bir hata yapıp rotadan saptığı anda uzmanın hiç bulunmadığı bir duruma gelir. Uzman hiç hata yapmadığı için verilerde bu durumdan nasıl dönüleceğine dair örnek yoktur; hatalar birikerek robotun tamamen başarısız olmasına yol açar.

### 8.3 Uzman gösterimlerinin yinelemeli toplanması

Çözüm uzmanı döngüye katmaktır. Robot hata yaptığında uzman devreye girip ne yapması gerektiğini söyler; bu geri bildirim eğitim setine eklenir ve model yeniden eğitilir. Slayttaki döngü (ekrandan, 00:45:00):

```text
Ortamda deneme (rollout) --(gidilen yol / trajectory)--> Uzman geri bildirim/gösterim verir
Uzman --(eğitim verisi)--> Gözetimli öğrenme
Gözetimli öğrenme --(politika)--> Ortamda deneme
```

> **Ek bilgi (derste anlatılmadı):** Bu yinelemeli şemanın bilinen bir örneği DAgger (Dataset Aggregation) algoritmasıdır; robotun kendi politikasıyla ulaştığı durumlar için uzmandan doğru eylem istenir ve bu örnekler veri setine eklenerek eğitim tekrarlanır.

### 8.4 Ters pekiştirmeli öğrenme

Davranış klonlamada robot ne yapıldığını kopyalar. Ters pekiştirmeli öğrenmede (inverse reinforcement learning) ise neden yapıldığı anlaşılmaya çalışılır: önce uzmanın davranışları izlenerek uzmanın en büyütmeye çalıştığı ödül fonksiyonu bulunur, ardından robot bu ödülü en büyütecek biçimde eğitilir.

### 8.5 Açık, örtük ve difüzyon politikaları

- **Açık (explicit) politika:** Verilen bir görüntüye karşılık doğrudan bir eylem tahmini yapılır. Sorunu ortalama değer tahmin etmesidir: robot bir yol ayrımında hem sola hem sağa gidebiliyorsa, iki seçeneğin ortalamasını alıp ortadan gitmeye çalışabilir; bu istenmeyen sonuçlara yol açar.
- **Örtük (implicit) politika:** Önce bir enerji fonksiyonu öğrenilir. Enerji, yapılacak eylemin uygunluğunu gösterir; enerjisi en düşük eylem en istenen eylemdir. Eylem, bu fonksiyonu en küçükleyen değer olarak bulunur. Bu yaklaşım çok seçenekli durum sorununu çözer ama eğitimi daha zordur.
- **Difüzyon politikası (diffusion policy):** Gürültüden başlanır, adım adım yinelemeli gürültü giderme (iterative denoising) yapılır ve sonunda eylem elde edilir. Bu, günümüz görüntü üretme modellerinin kullandığı yöntemin robotiğe uyarlanmış halidir.

## 9. Robotik Temel Modeller

### 9.1 Temel fikir

Robotik temel modellerde (robotic foundation models) önceki yöntemlerin aksine durumlar ve geçiş fonksiyonları ayrıca modellenmez. Gözlem ve hedef alıp eylem üreten bir politika kullanılır; aradaki matematiksel karmaşıklık tamamen sinir ağına bırakılır. Sunumda RL ve taklit öğrenmesiyle Rubik küpü çözümü gibi örnekler hatırlatıldı.

Bu modellerin kullanılma sebebi her şeyi mükemmel yapmaları değil, her zaman uygulanabilir ve akıcı fiziksel hareketler üretebilmeleridir. Sunumdaki benzetme: bir dil modeli her zaman doğru bilgi vermez ama her zaman dilbilgisi açısından düzgün cümle kurar; robotik temel model de her zaman uygulanabilir bir eylem üretir. İki örnek türü verildi: görme-dil-eylem modelleri (Vision-Language-Action, VLA) ve büyük davranış modelleri (Large Behavior Models, LBM). Alanın son yıllarda çok hızlı ilerlediği gösterildi.

### 9.2 Pi-Zero

2024'te yayımlanan Pi-Zero ($\pi_0$, Physical Intelligence) ayrıntılı ele alındı. Slayttaki yapı (ekrandan, 00:50:00):

- **Veri:** $\pi$ cross-embodiment robot veri seti; farklı biçimlerdeki robotlardan toplanmış görevler (masa toplama, şişe paketleme, market poşetleme, bulaşık yerleştirme, kahve yapma, kurutucu boşaltma, kutu düzleştirme vb.). Bunun yanında internet ölçeğinde ön eğitim ve Open X-Embodiment veri seti.
- **Model:** $\pi_0$ görme-dil-eylem modeli; önceden eğitilmiş bir VLM ve ona bağlı bir "action expert". Girdi kamera görüntüleri ve "fold shirt" gibi bir dil komutudur.
- **Ön eğitim (pre-training):** Farklı robotlardan oluşan veriyle eğitilen model masa silme gibi temel işleri yapabilir (dağılım içi görevlerde sıfır atış).
- **Son eğitim (post-training):** Yüksek kaliteli veriyle çamaşır makinesi/kurutucu boşaltma ve çamaşır katlama gibi zor ve özel görevler öğretilir.
- **Görülmemiş görevler:** Az veriyle verimli son eğitim sayesinde kâğıt havlu değiştirme ya da eşyaları çekmeceye koyma gibi daha önce öğretilmemiş işler de yapılabilir.

Modelin farklı biçimlerdeki robotlarla eğitilmesinin amacı, farklı gövdelere sahip robotları aynı modelle kontrol edebilmektir. Sunumda modelin açık kaynak olduğu da belirtildi.

## 10. Kalan Zorluklar ve Gelecek

### 10.1 Değerlendirme

En büyük sorun değerlendirmedir. Robotik gerçek dünyayı etkileyen bir alandır; bir yöntemi test etmek için işi fiziksel olarak yaptırmak gerekir ve bu pahalı, yavaş ve gürültülü bir süreçtir. Ayrıca eğitim kaybı ile başarı oranı her zaman ilişkili değildir; kayıp azaldıkça başarının artacağı garanti değildir.

Bunu çözmek için simülasyonlar kullanılır. Simülasyonda sahnelerin prosedürel olarak, gerçekçi ve çeşitli biçimde üretilmesi gerekir. Ancak gerçek hayatla arada büyük fark olabilir; özellikle kumaş, sıvı ve şekil değiştiren nesneler simülasyonda zor modellenir. Bu farkı azaltmak ve simülasyonu daha hızlı ve etkili yapmak üzerinde çalışılmaktadır.

### 10.2 Dünya modelleri

Gelecek çalışmalarda dünya modellerine (world models) bakılmaktadır. Amaç yalnız eylem üreten değil, "bu eylem yapılırsa dünya birkaç saniye sonra nasıl görünür?" sorusunu eylemi yapmadan yanıtlayan modellerdir. Böylece robot eylemi yapıp hatasını gördükten sonra düzeltmek yerine, olası hatayı önceden tahmin edip ona göre hareket eder. Örnek olarak NVIDIA Cosmos modeli verildi: robot yapacağı hareketin sonucunu önceden tahmin eder ve bu tahmine bakarak işlemi yapıp yapmayacağına karar verir.

### 10.3 Dil modellerinin fiziksel dünya eksikliği

ChatGPT gibi LLM'ler ve VLM'ler internet verisiyle eğitilir. Bu yüzden fiziksel dünyayı, geometriyi ve yer çekimini tam olarak kavrayamazlar. Bu modeller doğrudan bir robota konursa bu kavramları anlayamadıkları için ciddi zorluk çıkar.

### 10.4 İstenen robot davranışı

Robotların yeni senaryolara açık olması ve uyum sağlayabilmesi, insan tercihine göre kendini ayarlayabilmesi ve yaşadığı her şeyden deneyim çıkarıp sürekli kendini geliştirmesi beklenir.

### 10.5 Sistem düzeyinde düşünme

Slayttaki ifadeyle her robotik çalışma bir sistem çalışmasıdır; gecikmeler, hesaplama gücü ve modüller arası iletişim gibi sistem düzeyi etkenler birlikte düşünülmelidir (ekrandan, 00:55:00). Yalnız çok iyi bir modele sahip olmak iyi bir robot yapmaya yetmez. Slaytta iki örnek mimari vardı:

- **Figure AI Helix:** "System 2" seyrek çalışan, görme-dil anlamsal akıl yürütme yapan 7B parametreli önceden eğitilmiş bir VLM'dir; "System 1" hızlı tepkisel kontrol yapan 80M parametreli bir transformer'dır. İkisi bir gizli vektörle (latent vector) haberleşir; girdi robot görüntüleri, metin komutu ve eklem açıları/parmak konumlarıdır, çıktı üst gövdenin tamamının kontrolüdür.
- **Physical Intelligence Hi-Robot:** Kullanıcı komutunu alan yüksek seviye politika (VLM) robotun sözlü cevabını ve düşük seviye bir dil komutunu üretir; düşük seviye politika (VLA) bu komut ve eklem bilgisiyle eylemleri üretir.

Sunum, hedefin bütün ev işlerinde insanlara yardım eden, ne yaptığını görebilen ve desteksiz çalışabilen robotlar olduğu vurgusuyla bitti.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:19:27; ilgili slayt ekrandan, 00:20:00): Gözetimli öğrenmede kullandığımız geri yayılım, robot öğrenmesinde (pekiştirmeli öğrenmede) neden doğrudan işe yaramaz?

> **Cevap (derste verildi):** Gözetimli öğrenmede kayıp fonksiyonu modelin çıktısına bağlıdır ve türevi alınarak hata geriye yayılır. RL'de ödülü fiziksel dünya üretir; dünyanın türevlenebilir bir formülü yoktur. Bu yüzden dünyanın içinden geri yayılım yapılamaz ve $dr_t/da_t$ hesaplanamaz. Buna ek olarak veri sabit değildir, robotun davranışıyla değişir; ödül gecikmeli gelebilir ve çevre stokastiktir. RL bu nedenle deneme yanılmaya dayalı dolaylı yöntemlerle çalışır.

**Soru 2** (derste sözlü, 00:14:36): Robot sensörlerinden bir durum oluşturduktan sonra bu durumu bir eyleme nasıl dönüştürür?

> **Cevap (derste verildi):** Pekiştirmeli öğrenmeyle: robot durumu görür, bir eylem seçer, çevre bu eyleme bir geri bildirim (ödül) verir. Her eylemin bir değer karşılığı oluşur ve robot zamanla yüksek değerli eylemleri seçmeyi öğrenir. Alternatif olarak dünyanın modeli öğrenilip planlama yapılabilir (bölüm 7) ya da uzman gösterimlerinden taklit yoluyla öğrenilebilir (bölüm 8).

## Dersin Toparlaması

Bu derste robot öğrenmesi baştan sona ele alındı. Robotun, sabit bir veri setinden değil kendi eylemleriyle değişen bir çevreden öğrendiği; algının birden çok sensörden gelen ve hareketle sürekli değişen bir durum temsili olduğu vurgulandı. Pekiştirmeli öğrenme, türevlenemeyen dünyada deneme yanılmayla ödülü en büyütme yöntemi olarak anlatıldı; Atari, AlphaGo ailesi ve çok oyunculu oyunlar bu yaklaşımın başarılarını, bacaklı robotlar ve el manipülasyonu ise gerçek dünyaya geçişini gösterdi. Model-free RL'nin çok veri istemesi, güvenlik riski ve yavaşlığı, dünyanın modelini öğrenip planlayan yöntemlere (piksel, anahtar nokta ve parçacık dinamiği) ve uzmandan öğrenen taklit yöntemlerine (davranış klonlama, uzmanın döngüye katılması, ters RL, örtük ve difüzyon politikaları) yol açtı.

Son bölümde büyük ve çeşitli veriyle eğitilen robotik temel modeller ($\pi_0$ gibi VLA modelleri) ve alanın açık sorunları (değerlendirme, simülasyon-gerçek farkı, dünya modelleri, dil modellerinin fizik eksikliği, sistem düzeyi tasarım) tartışıldı. Hoca, bu sunumla Stanford dersinin slaytlarının tamamlandığını; dersin ilk yarısında kurulan altyapının ardından son bölümlerin daha çok uygulamalara ayrıldığını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
