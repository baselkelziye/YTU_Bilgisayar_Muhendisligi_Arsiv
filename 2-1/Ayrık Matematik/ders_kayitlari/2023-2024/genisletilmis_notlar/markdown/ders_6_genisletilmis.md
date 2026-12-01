# Ders 6 Genişletilmiş Notu: Karar Ağaçları, Ağaçlarda İzomorfizm ve Sonlu Durum Makineleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ağaçların uygulamaları ve karar ağaçları
- 2. Beş para bulmacası
- 3. Play Tennis örneği: entropi ve bilgi kazancı
- 4. Karar ağacının başarısı: doğruluk (accuracy)
- 5. Ağaçlarda izomorfizm
- 6. Sonlu durum makineleri: kavram ve motivasyon
- 7. Sonlu durum makinesinin tanımı ve örnekleri
- 8. Deterministik ve deterministik olmayan makineler
- Örnek Sorular

## 1. Ağaçların uygulamaları ve karar ağaçları

Ders, ağaçlar konusunun kalan bölümüyle başladı. Hoca, ağaçların bu dersin kapsamının çok ötesinde uygulamaları olduğunu hatırlattı: daha önce en kısa yol algoritmaları ve bazı kör arama algoritmaları anlatılmıştı; B-tree, 2-3-4 ağacı, red-black ağacı ve AVL ağacı gibi dengeli ağaç yapıları ise Veri Yapıları dersinde ayrıntılı görülecektir. Bu derste ağaçların veri madenciliğinde çok sık karşılaşılan bir kullanımı olan **karar ağaçları** ele alındı.

Slayttaki tanıma göre karar ağaçları, bir olayın sonuçlandırılmasında sorunun cevabına göre hareket eden ağaçlardır; ikili arama (binary search) ve hileli paranın bulunması örnek olarak verilebilir (ekrandan, 00:05:00). Slayttaki şekilde "Start" düğümünden her adımda Y (evet) ve N (hayır) dallarına ayrılan bir ağaç vardır.

Karar ağacının temel kullanımı bir şart oluşturmaktır, yani `if` yapısıdır: "eğer bu şart doğruysa bunu yap, değilse (`else if`) şu şart doğruysa şunu yap". Her dalda yeni bir `if` olabilir; bu iç içe şartlar ağaç biçiminde bir yapı oluşturur. Hoca bunun bir kurallar kümesinden yola çıkarak karara varmak, yani tümevarımsal çıkarım (inductive inference) yapmak olduğunu söyledi.

Makine öğrenmesinde karar ağacı şöyle kullanılır: elimizde gözlemlerden (observation) oluşan bir veri kümesi (data set) vardır. Bu gözlemlerden bir model üretilir ve yeni bir gözlemin hangi sınıfa ait olduğu tahmin edilir. Sonuçta yapılan iş bir **sınıflandırmadır**: kişi dışarı çıkacak mı çıkmayacak mı, görüntüdeki nesne elma mı armut mu bardak mı gibi. Tahmin doğru ya da yanlış olabilir; karar ağacı yalnızca karar verme aşamasını modeller. Hoca bu algoritmanın eski olduğunu, daha güncel sürümlerinin bulunduğunu da belirtti.

## 2. Beş para bulmacası

### 2.1 Problem

Slayttaki problem şudur (ekrandan, 00:10:00): görünüşleri birbirinin aynı olan 5 paradan biri sahtedir. Sahte para diğerlerinden daha ağır ya da daha hafif olabilir. Karar ağacını kullanarak hangi paranın sahte olduğuna ve sahte paranın diğerlerine göre hafif mi ağır mı olduğuna karar verilmesi istenir.

Hoca önce daha basit bir durumu düşündürdü: elimizde birkaç para varsa eşit kollu terazi ile tartarız; iki para eşit gelirse ikisi de hileli değildir. Böyle adım adım ayırarak sahte paraya ulaşırız.

### 2.2 Özellikler ve ayırt edicilik

Hoca slaytın üstüne her gözlemi $\langle f_1, f_2, f_3, \dots, f_N \rangle \langle \text{output} \rangle$ biçiminde yazdı (ekrandan, 00:10:00): bir nesnenin $N$ tane özelliği (feature) ve bir çıktısı vardır. Bir para için yarıçap, renk, üzerindeki desen, kalınlık, ağırlık, hacim gibi birçok özellik tutulabilir (çevreyi ayrıca tutmaya gerek yoktur, çünkü yarıçapla orantılıdır). Ancak bu özelliklerden yalnız bazıları sonuçla ilgilidir. Sonucu etkileyebilmesi için özelliğin **ayırt edici** (distinctive) olması gerekir. Beş para probleminde ayırt edici özellik ağırlıktır.

Hoca bunu bir sağlık örneğiyle açtı: bir kişinin bir hastalığa yakalanıp yakalanmayacağını tahmin eden bir sistemde boy, yaş, kilo, cinsiyet, yaşanılan bölge gibi özelliklere bakılabilir.

**Soru:** Başka neye bakılabilir? **Cevap:** Bir öğrenci önceden geçirilen hastalıkları önerdi; hoca buna tıpta "anamnez" dendiğini söyledi. Bir başka öğrenci akrabalardaki hastalıkları önerdi; hoca bunun da olabileceğini söyledi. Hoca, kişinin adının ise hastalık için ayırt edici bir özellik olmadığını, "adı şu olanlar hep şu hastalığa yakalanıyor" denemeyeceğini vurguladı. Sonuç aslında $n$ değişkenli bir fonksiyonun çıktısıdır ve bu değişkenlerden yalnız bazıları onu etkiler.

### 2.3 Ağacın kurulması

Terazide 1. ve 2. para kıyaslanır. Üç sonuç olabilir: 1. para ağır basar, 2. para ağır basar ya da ikisi eşittir. 1. para ağır bastıysa sahte para ya 1. ya da 2. paradır; bu durumda 1. para örneğin 5. parayla kıyaslanır. 1. para yine ağır basarsa sahte olan 1. paradır ve ağırdır; değilse sahte olan 2. paradır ve hafiftir. Böylece 5 paranın ikili ilişkilerine bakılarak bütün olası durumlar ağaçta gösterilir.

Ağaç derinleştikçe yazılacak `if` ve `else` kollarının sayısı artar. Bütün durumlar analiz edildiğinde hangi paranın sahte olduğundan kesin olarak emin olunur. Kurallar daha kısa yazılarak yüksekliği daha az, daha sade bir ağaç da kurulabilir; bu, kullanılan algoritmanın karmaşıklığıyla ilgilidir. Hoca problemin bütün kollarını tek tek çözmedi.

## 3. Play Tennis örneği: entropi ve bilgi kazancı

### 3.1 Veri kümesi

Makine öğrenmesi kitaplarında meşhur bir örnek vardır: bir kişi, bir arkadaşıyla tenis oynamak istemektedir ve onun hangi günler dışarı çıktığını gözlemleyip veri tutar. 14 gün boyunca havanın görünüşü, sıcaklığı, nemi ve rüzgârı kaydedilmiş, o gün tenis oynanıp oynanmadığı yazılmıştır. Amaç 15. günün havasına bakarak tahmin yapmaktır. Tablo şöyledir (ekrandan, 00:15:00):

| Day | Outlook | Temperature | Humidity | Wind | PlayTennis |
|---|---|---|---|---|---|
| 1 | sunny | hot | high | weak | no |
| 2 | sunny | hot | high | strong | no |
| 3 | overcast | hot | high | weak | yes |
| 4 | rain | mild | high | weak | yes |
| 5 | rain | cool | normal | weak | yes |
| 6 | rain | cool | normal | strong | no |
| 7 | overcast | cool | normal | strong | yes |
| 8 | sunny | mild | high | weak | no |
| 9 | sunny | cool | normal | weak | yes |
| 10 | rain | mild | normal | weak | yes |
| 11 | sunny | mild | normal | strong | yes |
| 12 | overcast | mild | high | strong | yes |
| 13 | overcast | hot | normal | weak | yes |
| 14 | rain | mild | high | strong | no |

Özelliklerin aldığı değerler: Outlook üç değer (sunny, overcast, rain), Temperature üç değer (hot, mild, cool), Humidity iki değer (high, normal), Wind iki değer (weak, strong). Sınıf (PlayTennis) yes ya da no'dur.

**Soru:** Tek bir özelliğe bakarak karar verilebilir mi? **Cevap:** Hoca "Outlook şu durumdaysa tamamen yes'tir" gibi bir kural aranabileceğini söyledi, ama tek kriterli karar vermenin çoğu zaman zor olduğunu gösterdi. Outlook = overcast olan bütün günler yes'tir; fakat bütün yes günleri overcast değildir. Bu karşı örnek yüzünden bu özellik tek başına ayırt edici değildir. Bu yüzden her özelliğin sonuç (PlayTennis) üzerindeki etkisine bakan bir ağaç oluşturma algoritması kullanılır.

### 3.2 Köke hangi özellik konmalı?

Hoca öğrencilere ağacın en tepesine hangi özelliğin konmasının en makul olduğunu sordu. Sohbetten bir öğrenci "en az dallanan özellik" önerdi. Hoca bunun "tersten yaklaşmak" olduğunu söyledi: köke sonuca en az etkisi olan değil, **sonuca en fazla etkisi olan** özellik konur. Gerekçe şudur: örneğin 100 örnek varken tek bir `if` şartıyla yes ya da no örneklerinin %80'i yakalanabiliyorsa, bu şart en tepede olmalıdır. Hoca bunu "en saf olan" özellik diye de ifade etti.

Hoca, rastgele bir sırayla kurulan ağacın sorununu da gösterdi: humidity kök seçilip altına wind, onun altına outlook konursa ağaç çok detaylı ve derin olur; kodu yazılırken `if`'in doğru kolunda bir `if`, onun yanlış kolunda bir `if` daha gerekir ve bazı testler tekrar eder. 4 özellikte bile böyle olan bir ağaç, 10 özellikte modellenmesi zor hâle gelir. Optimum ağaca götüren ölçüt **bilgi kazancıdır** (information gain). <!-- BELİRSİZ: humidity kökten başlayan detaylı ağacın slaytı karelerde yok; dallardaki örnek sayıları (altyazıda "3, 6, 7") doğrulanamadı. -->

### 3.3 Entropi

Bilgi kazancı entropiden hesaplanır. Entropi bir veri dağılımının ne kadar karışık (saf olmayan) olduğunu ölçer. İki sınıflı bir dağılım için slayttaki formül (ekrandan, 00:20:00):

$$\text{Entropy}(S) \equiv -p_{\oplus}\log_2 p_{\oplus} - p_{\ominus}\log_2 p_{\ominus}$$

Burada $p_{\oplus}$ pozitif (yes), $p_{\ominus}$ negatif (no) örneklerin oranıdır. Sınıf sayısı üç olsaydı formüle bir terim daha eklenirdi; genel hâli her sınıf için $-p_i \log_2 p_i$ terimlerinin toplamıdır.

- Bütün örnekler aynı sınıfa ait ise $E(S)=0$ (homojen).
- Bütün örnekler sınıflara eşit dağılmışsa $E(S)=1$ (heterojen).
- Bu ikisi arasında entropi 0 ile 1 arasında değer alır; 1'e ne kadar yakınsa dağılım o kadar dengelidir.

Slayttaki grafikte yatay eksen pozitif örneklerin oranı (0'dan 1'e), dikey eksen entropidir; eğri iki uçta 0, ortada (oran 0.5 iken) 1'dir. Slayttaki iki örnek: $\text{Entropy}([9+,5-]) = 0.940$ ve $\text{Entropy}([7+,7-]) = 1$ (ekrandan, 00:20:00).

Play Tennis verisinde 9 yes ve 5 no vardır:

$$E(S) = -\tfrac{9}{14}\log_2\tfrac{9}{14} - \tfrac{5}{14}\log_2\tfrac{5}{14} = 0.940.$$

> **Ders sonrası not:** Hoca anlatırken bir yerde ikinci terimi "8/14" diye, bir yerde de sonucu "0.90" diye söyledi. Doğrusu yukarıdaki gibidir: oranlar $9/14$ ve $5/14$, sonuç $0.940$ (slayttaki değer; python ile doğrulandı).

> **Ek bilgi (derste anlatılmadı):** Entropi formülünde $0 \cdot \log_2 0$ terimi $0$ kabul edilir. Bu yüzden bir dalda örneklerin hepsi aynı sınıftaysa (ör. $[4+,0-]$) o dalın entropisi $0$'dır ve dal doğrudan bir yaprak olur.

### 3.4 Bilgi kazancı ve wind örneği

Bir özelliğin bilgi kazancı, tüm verinin entropisinden o özelliğe göre bölündükten sonra kalan ağırlıklı entropinin çıkarılmasıyla bulunur:

$$\text{Gain}(S,A) = \text{Entropy}(S) - \sum_{v \in \text{Değerler}(A)} \frac{|S_v|}{|S|}\,\text{Entropy}(S_v)$$

Kazanç ne kadar yüksekse özellik o kadar ayırt edicidir ve köke konmaya o kadar uygundur. Slaytta dört kazancın hesaplanması istenir: $\text{Gain}(S,\text{wind})$, $\text{Gain}(S,\text{humidity})$, $\text{Gain}(S,\text{temperature})$, $\text{Gain}(S,\text{outlook})$ (ekrandan, 00:25:00).

Wind için hesap slaytta adım adım verilmiştir (ekrandan, 00:25:00):

- Verilen: $S = [9+,5-]$, $E = 0.940$.
- weak olan 8 gün: $[6+,2-]$, $E = 0.811$.
- strong olan 6 gün: $[3+,3-]$, $E = 1.0$.
- İşlem:

$$\text{Gain}(S,\text{wind}) = 0.940 - \tfrac{8}{14}\left[-\tfrac{6}{8}\log_2\tfrac{6}{8} - \tfrac{2}{8}\log_2\tfrac{2}{8}\right] - \tfrac{6}{14}\left[-\tfrac{3}{6}\log_2\tfrac{3}{6} - \tfrac{3}{6}\log_2\tfrac{3}{6}\right]$$

- Ara sonuçlar: $\tfrac{8}{14}\cdot 0.811 \approx 0.464$, $\tfrac{6}{14}\cdot 1.0 \approx 0.429$ (ara adım eklendi).
- Sonuç: $\text{Gain}(S,\text{wind}) = 0.048$.

Hoca hesapların ayrıntısıyla çok uğraşmayacaklarını, ama entropi formülünün mantığının basit olduğunu, bir iki kez kâğıt üzerinde yapılınca algoritmanın kolay anlaşılacağını söyledi. Aynı işlem humidity, temperature ve outlook için yapıldığında en büyük kazanç outlook'ta çıkar ve outlook köke konur.

> **Ek bilgi (derste anlatılmadı):** Diğer kazançlar derste sayısal olarak verilmedi; aynı formülle hesaplandığında büyük olasılıkla $\text{Gain}(S,\text{outlook}) \approx 0.247$, $\text{Gain}(S,\text{humidity}) \approx 0.152$, $\text{Gain}(S,\text{temperature}) \approx 0.029$ çıkar (python ile hesaplandı). Bu sıralama outlook'un köke konmasını doğrular.

### 3.5 Alt dalların kurulması ve sonuç ağacı

Outlook'un üç değeri olduğu için kökten üç dal çıkar. Her dal için aynı bilgi kazancı hesabı, yalnızca o dala düşen örnekler üzerinde tekrarlanır. Slayttaki sonuç ağacı şöyledir (ekrandan, 00:30:00):

```text
outlook
├── sunny (1,2,8,9,11) [+2,-3]  -> humidity
│     ├── high   (1,2,8)  [+0,-3] -> NO
│     └── normal (9,11)   [+2,-0] -> YES
├── overcast (3,7,12,13) [+4,-0] -> YES
└── rainy (4,5,6,10,14) [+3,-2] -> wind
      ├── strong (6,14)   [+0,-2] -> NO
      └── weak   (4,5,10) [+3,-0] -> YES
```

- Overcast dalında 4 pozitif, 0 negatif örnek vardır; doğrudan YES kararına gidilir.
- Sunny dalının entropisi yaklaşık $0.97$'dir. Bu dalda humidity, temperature ve wind için kazanç hesaplanır; humidity seçilir. high olan günlerin hepsi no, normal olan günlerin hepsi yes olduğu için iki yaprak hemen bulunur.
- Rainy dalında aynı hesap wind'i baskın çıkarır; strong günler no, weak günler yes'tir.

Slayttaki ağaçta "huminity" yazımı vardır; doğrusu humidity'dir. Elde edilen ağacın derinliği ikidir ve yaklaşık dört şartla bütün eğitim verisini doğru sınıflandırır. Hoca, bu ağacın her zaman yüzde yüz doğru sonuç vermeyebileceğini, ama optimuma en yakın ağaç olduğunu söyledi; entropi ağaç oluşturmada bu yüzden işe yarar.

**Soru:** Burada ağacın dengeli olması gerekiyor mu? **Cevap:** Karar ağacında dengeli olma şartı yoktur. Önemli olan ağacın karmaşıklığının az olması ve olabildiğince doğru sonuca götürmesidir.

## 4. Karar ağacının başarısı: doğruluk (accuracy)

Doğru sonucun ölçütü olarak en çok **doğruluk** (accuracy) kullanılır. Hoca bunu slaytın üstüne çizerek anlattı (ekrandan, 00:30:00).

Örneğin 1000 veri vardır. Bu verinin hepsi ağaç kurmak için kullanılmaz; ikiye bölünür. %80 holdout ile 800 örnek eğitim (train, ağacın kurulması), 200 örnek test (kurulan ağacın sınanması) için ayrılır. Test örneklerinin gerçek (actual) sınıfları veri kümesinde bellidir; tahmin (predicted) sınıfları ağaçtan elde edilir. Bu ikisi bir matrise yerleştirilir:

| | Actual yes | Actual no |
|---|---|---|
| Predicted yes | A: true positive (TP) | B: false positive (FP) |
| Predicted no | C: false negative (FN) | D: true negative (TN) |

- True positive: gerçekte yes, tahmin de yes (gerçekte hasta, hasta olarak tahmin edildi).
- True negative: gerçekte no, tahmin de no.
- False positive: gerçekte no iken yes tahmin edildi (hasta değilken hasta denildi).
- False negative: gerçekte yes iken no tahmin edildi.

Doğruluk, doğru tahminlerin toplam örnek sayısına oranıdır:

$$\text{Accuracy} = \frac{A + D}{A + B + C + D} = \frac{TP + TN}{\text{toplam}}$$

Bu örnekte payda 200'dür. Hoca precision ve recall gibi başka ölçütler de olduğunu, ama bunların bu dersin konusu olmadığını söyledi.

> **Hocanın vurgusu:** Karar ağacında birinci önemli şey ağacın doğruluğu, ikinci önemli şey ağacın karmaşıklık açısından olabildiğince basit olmasıdır. Karmaşık bir ağaç, karar verirken algoritma karmaşıklığı getirdiği için tercih edilmez.

Hoca son olarak entropi yerine Gini indeksi gibi başka ölçütlerin de bulunduğunu, bunların ekonomi gibi alanlarda da kullanıldığını, ilgilenenlerin veri madenciliği kaynaklarına bakabileceğini ekledi.

## 5. Ağaçlarda izomorfizm

### 5.1 Graflardan hatırlatma ve tanım

İzomorfizm graflarda konuşulmuştu: iki grafın izomorfik olması için düğüm sayıları, kenar sayıları ve düğüm dereceleri aynı olmalı, ayrıca komşuluk matrisleri satır ve sütun değişimleriyle birbirine dönüştürülebilmelidir. Ağaç da bir graf olduğu için aynı kavram ağaçlarda da geçerlidir. Ağaçlar genellikle ağırlıksız ve yönsüzdür, döngü içermez; bu da işi biraz kolaylaştırır.

Slayttaki tanım (ekrandan, 00:35:00): verilen iki ağaç $T_1$ ve $T_2$ isomorphic ise bire-bir ve örten fonksiyon özelliklerini görmemiz gerekir, $f: T_1 \to T_2$; yani $T_1$ ve $T_2$ birbirlerine çok yakındır. Slaytta örnek olarak beşer düğümlü iki ağaç çizilmiştir.

Hoca birebir ve örten fonksiyonu hatırlattı. A kümesinden B kümesine birebir fonksiyonda A'daki her eleman B'de yalnızca bir elemana gider, iki elemana gitmez.

**Soru:** Örten fonksiyonun özelliği neydi? **Cevap:** Bir öğrenci "B'de hiç açıkta eleman kalmayacak" dedi; hoca bunu doğruladı.

Ağaç için bunun anlamı şudur: bir ağaçtaki her düğüm diğer ağaçtaki tam bir düğümle eşleşmeli ve hiçbir düğüm boşta kalmamalıdır.

### 5.2 Köklü ve ikili ağaçlarda izomorfizm

Köklü ağaçlarda $T_1$'in kökü $r_1$, $T_2$'nin kökü $r_2$ ise, birebir ve örten eşlemeye ek olarak kök köke eşlenmelidir: $f(r_1) = r_2$. Hoca slayttaki örnekte iki kökün de iki çocuğu olduğunu, çocukların alt yapısının da birbirini tuttuğunu, bu yüzden ağaçların köklü ağaç olarak izomorfik olduğunu gösterdi.

İkili ağaçta (binary tree) bir şart daha vardır: sol çocuk ile sağ çocuğun anlamı vardır. Genel bir köklü ağaçta sol çocuk ve sağ çocuk ayrımına bakılmaz, ama ikili ağaçta sol çocuğun sol çocuğa, sağ çocuğun sağ çocuğa eşlenmesi gerekir. Bu yüzden köklü ağaç olarak izomorfik olan iki ağaç ikili ağaç olarak izomorfik olmayabilir: örneğin birinde kökün tek çocuğu solda, diğerinde sağdaysa. <!-- BELİRSİZ: hocanın bu kısımda gösterdiği köklü/ikili ağaç çizimleri karelerde yok. -->

Hoca bunu bir hiyerarşi olarak özetledi:

- En genel: graf izomorfizmi.
- Onun altında: ağaç izomorfizmi.
- Onun altında: köklü ağaç izomorfizmi.
- En özel: ikili ağaç izomorfizmi.

### 5.3 Non-izomorfizmi göstermek

İki ağacın izomorfik olduğunu göstermek, graflarda olduğu gibi zordur. Bunun yerine **non-izomorfik** olduğunu göstermek, yani bir karşı örnek (counter example) bulmak daha kolaydır. İki ağaç arasında izomorfizm olması için şu şartların hepsi sağlanmalıdır:

- Düğüm sayıları aynı olmalı.
- Kenar sayıları aynı olmalı.
- Karşılıklı düğüm dereceleri aynı olmalı.
- (Köklü ağaçta) kök köke eşlenmeli.
- (İkili ağaçta) çocukların konumları eşlenmeli.

Şartlar en basitinden başlanarak denenir. Birinci şartta takılınırsa ağaçlar non-izomorfiktir denip iş bitirilir.

Slayttaki örnek (ekrandan, 00:40:00): "En tepedeki düğümü kök olarak kabul edersek düğüm ve kenar sayıları eşit olsa bile bu köklü ağaçlar non-isomorphism'dir. Köklü ağaç özelliği verilmeseydi, 1 ve 2. ağaç, 3 ve 4. ağaç kendi aralarında isomorphism olacaktı." Slayttaki dört ağaç ve derece dizileri:

- 1. ağaç: kökün üç çocuğu var (yıldız); derece dizisi $(1,1,1,3)$.
- 2. ağaç: kökün tek çocuğu var, o çocuğun iki çocuğu var; derece dizisi $(1,1,1,3)$.
- 3. ağaç: kökün iki çocuğu var, biri bir çocuk daha taşıyor; derece dizisi $(1,1,2,2)$.
- 4. ağaç: dört düğümlü bir yol (zincir); derece dizisi $(1,1,2,2)$.

Hepsinde 4 düğüm ve 3 kenar vardır. Köksüz ağaç olarak 1 ile 2, 3 ile 4 aynı derece dizisine sahiptir ve izomorfiktir. Ama en üstteki düğüm kök kabul edilince 1. ağacın kökünün üç, 2. ağacın kökünün bir çocuğu vardır; kök köke eşlenemez. Benzer şekilde 3. ağacın kökünün iki, 4. ağacın kökünün bir çocuğu vardır. Bu yüzden köklü ağaç olarak hiçbir çift izomorfik değildir. Hoca, normal bir graf olsaydı derece dizileri de aynı olduğu için matrislere geçmek gerekeceğini, köklü ya da ikili ağaçta ise non-izomorfizmin çok daha hızlı gösterilebildiğini söyledi.

> **Ders sonrası not:** Hoca derece dizilerini sesli okurken 2. ağaç için "1, 1, 1, 1, 3", 4. ağaç için "1, 1, 2, 3" dedi. Slayttaki değerler doğrudur: 2. ağaç $(1,1,1,3)$, 4. ağaç $(1,1,2,2)$ (ekrandan, 00:40:00).

### 5.4 Non-izomorfik ikili ağaç sayısı

Hoca son olarak şu teoremi verdi: $n$ düğümlü, birbiriyle izomorfik olmayan ikili ağaçların sayısı

$$\frac{1}{n+1}\binom{2n}{n}$$

kadardır. $n = 3$ için:

$$\frac{1}{4}\binom{6}{3} = \frac{1}{4}\cdot\frac{6\cdot5\cdot4}{3\cdot2\cdot1} = \frac{20}{4} = 5.$$

Yani 3 düğümle birbirine izomorfik olmayan 5 farklı ikili ağaç kurulabilir. Hoca bu ağaçların her birinin çizilebileceğini, örneğin birinin kökünün yalnız sağ çocuğu, diğerinin yalnız sol çocuğu olduğu için bunların ikili ağaç olarak izomorfik olmadığını söyledi; hangi ikisi seçilirse seçilsin bu beş ağaç birbiriyle izomorfik değildir. Sayıyı bulmak için ağaçları çizmeye gerek yoktur, formülde yerine koymak yeterlidir. <!-- BELİRSİZ: beş ikili ağacın çizildiği slayt karelerde yok. -->

> **Ek bilgi (derste anlatılmadı):** $\frac{1}{n+1}\binom{2n}{n}$ sayıları Catalan sayıları olarak bilinir: $n = 1, 2, 3, 4, 5$ için $1, 2, 5, 14, 42$.

Hoca izomorfizmin uygulamalarına da değindi: veri bir grafa çevrilip graf üzerinde işlem yapılıyorsa izomorfizm gibi kavramlara ihtiyaç duyulur. Örneğin biyoinformatikte proteinlerin etkileşimleri grafa dönüştürülür ve iki proteinin birbirine benzer ya da eşdeğer olup olmadığı bir graf benzerliği problemine çevrilir.

## 6. Sonlu durum makineleri: kavram ve motivasyon

### 6.1 Giriş

Dönemin son konusu sonlu durum makineleridir (finite state machines, SDM-FSM) (ekrandan, 00:45:00). Hoca konunun grafların bir uygulaması olarak anlatılacağını, ayrıntılı olarak Hesaplama Kuramı (Theory of Computation) dersinde görüleceğini söyledi. Öğrenciler lojik devrelerde Mealy ve Moore makinelerini gördüklerini söylediler; hoca bunların temelinin ve daha kapsamlı hâlinin hesaplama kuramında geleceğini belirtti.

### 6.2 RAM modeli ile karşılaştırma

Hoca "iki sayıyı toplayan bir programın algoritması nasıl olur?" diye sordu ve öğrencilerle birlikte adımları kurdu:

- Kullanıcıdan birinci sayı alınır ve bir değişkende saklanır (atanır).
- İkinci sayı alınır ve saklanır.
- Toplam üçüncü bir değişkende tutulur ve çıktı olarak verilir.

**Soru:** Girilen sayılar nerede saklanıyor? **Cevap:** Bir öğrenci "bellekte" dedi; hoca bunun genel bir kavram olduğunu söyleyip sordu, cevap RAM'dir. Program çalıştırılana kadar çalıştırılabilir (executable) hâli sabit diskte durur; çalışınca RAM'e alınır. İşletim sistemi sayı 1, sayı 2 ve sayı 3 için RAM'de yer ayırır, iş bitince bu yerler temizlenir. Hoca slaytın yanına bu durumu "S1, S2, S3 = S1 + S2" ve "RAM Model" diye çizdi (ekrandan, 00:50:00). Bu, rastgele erişilebilir bellek modelidir ve bugüne kadar yazılan bütün programlar bu modeli kullanır.

### 6.3 Belleksiz makineler

Bazı sistemlerde ise bellek yoktur. Hoca fakültedeki kahve makinesini örnek verdi: istenen tutara ulaşana kadar madeni para atılır. Madeni para bir değişken değil, fiziksel (analog) bir nesnedir. Makinenin bu paraları anlayıp ürünü teslim etmesi sonlu durum makineleriyle sağlanır. Bu makinelerin bir kısmı belleksizdir: girilen veri bir yerde saklanmaz.

**Soru:** Neden bellekli ve belleksiz diye ayrım yapılmış olabilir? **Cevap:** Bellek kullanmak bir maliyettir. Bazı problemler belleksiz çözülebilir ve ayrıca bellek oluşturmaya gerek yoktur. Bilgisayarların tarihine bakıldığında da (1940'lar ve 50'lerdeki ilk bilgisayarlar ve öncesi) mekanik olarak karar veren, bilgisayar gibi çalışan düzenekler vardır. Hesaplama kuramı, bazı problemlerin belleksiz, bazılarının bellekli çözülebildiğini söyler ve farklı **hesaplama modelleri** sunar. Bu makinelere otomat (automata) denir.

### 6.4 Turnike örneği

En bilinen örnek turnikedir. Duvar gibi bir gövde, bir kart okuyucu ve bir engel kolu vardır. Makine kart okutulana kadar başlangıç durumundadır (durum $S_0$). Kart okutulduğunda bir girdi gelir ve makine yeni bir duruma ($S_1$) geçer; bu bilgi hiçbir bellekte saklanmaz, yalnızca durum değişir. Kol çevrilip geçildiğinde makine yeniden başlangıç durumuna döner.

Durum geçişleri şöyle düşünülür:

- $S_0$'da bilet okutulmadıysa makine $S_0$'da kalır.
- $S_0$'da bilet okutulursa $S_1$'e geçilir.
- $S_1$'de yeniden bilet okutulursa hata verdirilebilir ya da başka bir şey yaptırılabilir; bu yeni bir durum gerektirebilir.
- $S_1$'de kol hareket ettirilirse başlangıç durumuna dönülür.

> **Ders sonrası not:** Hoca bu kısımda kol hareket ettirilince "S1 durumuna geri getirebilirsiniz" dedi; anlatımın gelişinden büyük olasılıkla başlangıç durumu olan $S_0$ kastedildi.

Turnike ya açıktır ya kapalıdır; üçüncü bir durum yoktur. Durum sayısı sonludur; "sonlu durum" adı buradan gelir. Slayttaki genel modelde kapalı durumda gerekli jeton atılınca (jeton tek seferde değil, birkaç parça hâlinde atılabilir) açık duruma geçilir; turnikeden geçme işlemiyle yeniden kapalı duruma dönülür.

Hoca ayrıca bir metroda kâğıt kartlı daha karmaşık bir turnikenin videosunu gösterdi (ekrandan, 00:55:00). Bu turnikede kart takılır, kart diğer uçtan çıkar, kişi kartı eline alana kadar kapı açılmaz (kartın unutulmasının önüne geçmek için), kart alınınca kapı açılır ve kişi geçer geçmez kapanır. Yani 3-4 farklı durumu olan bir durum makinesidir. Benzer şekilde el tutunca sabun ya da kolonya veren cihazlar, kurutma makineleri, madeni paralı otomatlar da (bazen tamamen mekanik olarak) birer otomattır.

### 6.5 Kullanım alanları

- Simülasyon ve animasyon: pahalı bir sistemin önce düşük maliyetle simülasyonu yapılır.
- Doğal dil işleme ve programlama dillerinin tasarımı: örneğin `for (int x; x < 10; x++)` ifadesinde derleyici `for`, parantez ve `int`'i tanır; `x` yerine `y` ya da başka bir ad da olabilir. Programlama dilleri biçimsel (formal) dillerdir; otomatlardan türetilebilen gramerlerle ayrıştırılır. Doğal diller ise biçimsel değildir, bu tekniklerden yalnız kısmen yararlanır.
- Konuşma tanıma ve herhangi bir dilin modellenmesi.

Slayttaki özet (ekrandan, 01:00:00): "Sonlu Durum Makinesi sonlu sayıda duruma (state) sahip, verilen girişi bir durumdan diğer bir duruma ileten ve çıkış üretebilen bir ağdır. Kullanım alanları olarak konuşma tanıma ve herhangi bir dilin modellemesinde kullanılması verilebilir." Bu ağ bir graftır, $G = (V, E)$: durumlar düğümlerle (vertex), durum geçişleri kenarlarla (edge) gösterilir.

### 6.6 Makine türleri

Hoca slaytın üstüne belleksiz ve bellekli makineleri yazdı (ekrandan, 01:00:00):

- Belleksiz: DFA (Deterministic Finite Automata, her durumu belli olan sonlu otomat) ve NFA (Non-deterministic Finite Automata). Bunlar düzenli dilleri (regular languages) ya da düzenli gramerleri tanıyan makinelerdir.
- Bellekli: PDA (Pushdown Automata, yığın kullanır) ve en genel model olan Turing makinesi (ayrı bir belleği/şeridi vardır).

Hoca "belleksiz" kavramını bir alfabe örneğiyle açtı: girdi $0,1,2,1,2,3$ gibi bir dizidir ve bu dilin alfabesi yalnızca $\{0,1,2,3\}$ sembollerinden oluşur. Otomatta bu semboller madeni paralar olabilir: makine yalnızca 1 lira, 50 kuruş ve 25 kuruşla çalışıyor olsun. 3,5 liralık bir ürün için paralar istenen sırayla atılabilir (önce 25 sonra 50 kuruş ya da tersi); önemli olan toplam hedefe ulaşan bir sembol dizisi göndermektir. Paralara 0, 1, 2 gibi semboller verilirse girdi bir sembol dizisi olur.

Makinelerin gücü iç içedir: DFA'nın tanıdığı bir dili NFA, PDA ve Turing makinesi de tanır; ama Turing makinesinin tanıdığı bir dili PDA tanımayabilir. DFA ve NFA'da girdi baştan sona okunur: bir düğümdeyken 0 gelince bir düğüme, sonra 1 gelince başka bir düğüme geçilir ve geri dönülemez. PDA ve Turing makinesinde ise ek bellek kullanma (ve Turing makinesinde geri gelme) yeteneği vardır.

## 7. Sonlu durum makinesinin tanımı ve örnekleri

### 7.1 Sonlu durum makinesi altılısı

Slayttaki tanım (ekrandan, 01:25:00): bir sonlu durum makinesi $M = (I, O, S, f, g, \sigma)$ altılısından oluşur.

- $I$: giriş sembollerinin sonlu kümesi (makineye hangi girdiler verilebilir; ör. paralar ya da $a, b, c, d$).
- $O$: çıkış sembollerinin sonlu kümesi.
- $S$: sonlu durumlar kümesi (grafın düğümleri).
- $f: S \times I \to S$: gelecek durumun fonksiyonu (bir düğümden diğerine geçiş; "bu durumda $a$ gelirse şu duruma git").
- $g: S \times I \to O$: çıkış fonksiyonu.
- $\sigma$: başlangıç durumu.

Hoca en önemlilerinin ilk üçü olduğunu söyledi. Pushdown otomatta bunlara ek olarak bir yığın (stack), Turing makinesinde ayrı bir bellek vardır.

### 7.2 Tablo ve geçiş diyagramı örneği

Slayttaki örnek (ekrandan, 01:05:00): $I = \{a, b\}$, $O = \{0, 1\}$, $S = \{\sigma_0, \sigma_1\}$. $f$ ve $g$ tabloda verilmiştir:

| Durum | $f$, giriş $a$ | $f$, giriş $b$ | $g$, giriş $a$ | $g$, giriş $b$ |
|---|---|---|---|---|
| $\sigma_0$ | $\sigma_0$ | $\sigma_1$ | 0 | 1 |
| $\sigma_1$ | $\sigma_1$ | $\sigma_1$ | 1 | 0 |

Geçiş diyagramında (transition diagram) kenarlar "giriş/çıkış" diye etiketlenir:

- $\sigma_0$ başlangıç durumudur (dışarıdan gelen okla gösterilir).
- $\sigma_0$'da kendi üzerine dönen döngü: $a/0$.
- $\sigma_0 \to \sigma_1$: $b/1$.
- $\sigma_1$'de kendi üzerine dönen iki döngü: $a/1$ ve $b/0$.

Hoca, sınavda bazen tablonun verilip diyagramın, bazen diyagramın verilip tablonun istenebileceğini söyledi. Başlangıç durumu problemin tanımından gelir: turnikede başlangıçta kimse geçemez, bilet okutulmamıştır. Tablodaki her hücre dolu olduğu için bu makine **deterministiktir**: hangi durumda hangi girdi gelirse nereye gidileceği ve ne üretileceği bellidir. Bazı hücreler boş olsaydı makine deterministik olmazdı.

Hoca $aaab$ girdisini izledi: $a$ ile $\sigma_0$'da kalınır, ikinci ve üçüncü $a$ ile yine $\sigma_0$'da kalınır, $b$ gelince $\sigma_1$'e geçilir. Durum dizisi $\sigma_0, \sigma_0, \sigma_0, \sigma_0, \sigma_1$'dir. Tabloya göre çıkış dizisi $0, 0, 0, 1$ olur (ara adım eklendi: çıkışlar derste tek tek söylenmedi, tablodan okundu).

Hoca ayrıca kabul durumunu anlattı: paralı otomatta istenen tutara ulaşıldığında olduğu gibi, işlemin geçerli sayıldığı son durum düğüm iki kez (çift çember) çizilerek gösterilir. Makine en sonunda bu durumda kalırsa işlem geçerli kabul edilir.

### 7.3 Çıkış dizisini bulma

Hoca bir başka makine için girdinin hangi çıktıyı ürettiğini sordu ve izledi. Durum geçişleri doğrudan istenmiyorsa yalnızca çıkışlara bakılır. <!-- BELİRSİZ: bu makinenin diyagramı karelerde yok; girdi ve geçişler altyazıdaki izlemeden kuruldu. --> Altyazıdaki izlemeye göre girdi $101011$'dir:

| Adım | Durum | Giriş | Çıkış | Sonraki durum |
|---|---|---|---|---|
| 1 | $S_0$ | 1 | 0 | $S_3$ |
| 2 | $S_3$ | 0 | 0 | $S_1$ |
| 3 | $S_1$ | 1 | 1 | $S_2$ |
| 4 | $S_2$ | 0 | 0 | $S_3$ |
| 5 | $S_3$ | 1 | 0 | $S_0$ |
| 6 | $S_0$ | 1 | 0 | $S_3$ |

Çıkış dizisi $001000$, son durum $S_3$'tür. Durum geçişleri de sorulursa $S_0 \to S_3 \to S_1 \to S_2 \to S_3 \to S_0 \to S_3$ yazılır.

### 7.4 Bir makinenin ne yaptığını bulma: sağa öteleme

Slayttaki soru (ekrandan, 01:10:00): "State diyagramı aşağıda verilmiş olan işlem neyi gerçekleştirmektedir?" Kenar etiketleri "giriş,çıkış" biçimindedir. Hoca önce girdi kümesini ve durumları yazdı: $I = \{0, 1\}$, $S = \{S_0, S_1, S_2\}$, başlangıç durumu $S_0$.

| Durum | Giriş 0 | Giriş 1 |
|---|---|---|
| $S_0$ (başlangıç) | $S_2$, çıkış 0 | $S_1$, çıkış 0 |
| $S_1$ | $S_2$, çıkış 1 | $S_1$, çıkış 1 |
| $S_2$ | $S_2$, çıkış 0 | $S_1$, çıkış 0 |

Hoca durumları tek tek inceledi: $S_0$'dan hangi giriş gelirse gelsin çıkış 0'dır; $S_2$'deyken de çıkış her zaman 0, $S_1$'deyken her zaman 1'dir. Makine son okunan bitin 1 mi 0 mı olduğunu durumunda saklar: $S_1$ "son bit 1", $S_2$ "son bit 0" demektir. Her adımda çıkışa bir önceki giriş verilir.

Hoca cevabın **bir bitlik sağa öteleme (shift)** olduğunu söyledi. Örneğin $010$ girildiğinde:

- $S_0$'da 0 gelir: çıkış 0, $S_2$'ye geçilir.
- $S_2$'de 1 gelir: çıkış 0, $S_1$'e geçilir.
- $S_1$'de 0 gelir: çıkış 1, $S_2$'ye geçilir.

Çıkış $001$'dir; $010$ bir bit sağa kaymıştır. Hoca bunun 10 ya da 20 bitlik girdilerle de denenebileceğini söyledi. Böyle bir makinenin ne yaptığını görmek zordur, çünkü dil çok sınırlıdır (yalnız 0 ve 1) ve tecrübe gerektirir. Bu yüzden bu makinelere soyut makineler (abstract machines) de denir.

### 7.5 İki bitlik toplama örneği

Hoca bir sonraki örnekte iki bitlik iki sayıyı toplayıp sonucu veren bir makineyi gösterdi. Burada girdiler tek bit değil, $00$, $01$, $10$, $11$ gibi bit çiftleridir; elde (carry) durumunun da düşünülmesi gerekir. Hoca bunun bir lojik devre tasarımı olmadığını vurguladı. Başlangıçta $S_0$ durumundadır ve sonuç boştur (0). $10$ ile $01$ toplandığında önce $10$ gelir ve ilgili durumda 1 görülür; sonra $01$ gelir ve sonuç $11$ olur. <!-- BELİRSİZ: iki bitlik toplama makinesinin diyagramı karelerde yok; durumlar ve kenar etiketleri doğrulanamadı. -->

### 7.6 Arka arkaya üç 1 algılayan makine

Slayttaki soru (ekrandan, 01:15:00): "Öyle bir FSM/SDM tasarlayınız ki, gönderilen mesaj içerisinde arka arkaya tekrar eden 3 tane 1 varsa 'hata mesajı' olarak dışarıya 1 değerini versin."

Girdi baştan sona karakter karakter okunur; geleceğe dair bilgi yoktur. Üç 1'i saymak gerekir, ama bellek yoktur. Bellek yerine **durumlar** kullanılır.

**Soru:** En az kaç durum gerekir? **Cevap:** Hoca tasarımı adım adım kurdu:

- $S_0$ başlangıç durumudur. 0 gelirse 1'ler sayılmadığı için $S_0$'da kalınır ve çıkış 0 olur ($0,0$). 1 gelirse elde bir tane 1 vardır, ama çıkışı 1 yapmaya yetmez: $S_1$'e gidilir, çıkış 0 ($1,0$).
- $S_1$'de 0 gelirse o ana kadarki 1'in hiçbir önemi kalmaz; başa, $S_0$'a dönülür, çıkış 0. 1 gelirse ikinci 1 elde edilmiştir: $S_2$'ye gidilir, çıkış 0.
- $S_2$'de 0 gelirse yine başa dönülür. Bir öğrenci "en başa" dedi; hoca doğruladı, çünkü önemli olan ardışık (consecutive) gelen 1'lerdir.
- $S_2$'de 1 gelirse ne olacak?

**Soru:** Bir öğrenci $S_3$ durumu açıp çıkışa 1 vermeyi önerdi. **Cevap:** Hoca bunun olabileceğini, ama o zaman $S_3$'te 0 ve 1 gelince ne yapılacağının da tanımlanması gerektiğini söyledi: 0 gelirse başa dönülür, 1 gelirse ($0,1,1,1,1$ gibi) yine üç 1 sağlanmıştır. Buna gerek yoktur: $S_2$'de 1 gelirse $S_2$'de kalınır ve çıkış 1 verilir, çünkü kendinden önceki iki 1 zaten sağlanmıştır. Böylece üç durum yeter.

Hocanın slayta çizdiği diyagram (ekrandan, 01:20:00):

| Durum | Giriş 0 | Giriş 1 |
|---|---|---|
| $S_0$ (başlangıç) | $S_0$, çıkış 0 | $S_1$, çıkış 0 |
| $S_1$ | $S_0$, çıkış 0 | $S_2$, çıkış 0 |
| $S_2$ | $S_0$, çıkış 0 | $S_2$, çıkış 1 |

Hoca $0100110111110$ girdisiyle izledi (ekrandan, 01:20:00):

| Giriş | 0 | 1 | 0 | 0 | 1 | 1 | 0 | 1 | 1 | 1 | 1 | 1 | 0 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Sonraki durum | $S_0$ | $S_1$ | $S_0$ | $S_0$ | $S_1$ | $S_2$ | $S_0$ | $S_1$ | $S_2$ | $S_2$ | $S_2$ | $S_2$ | $S_0$ |
| Çıkış | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 0 | 1 | 1 | 1 | 0 |

Üçüncü ardışık 1 geldiğinde çıkış 1 olur; sonraki her 1 de kendinden önceki iki 1 ile birlikte sayıldığı için çıkış 1 kalır; 0 gelince başa dönülür ve çıkış 0 olur (izleme python ile doğrulandı).

Arka arkaya dört 1 istenseydi bir $S_3$ durumu eklemek ve her durumun 0 ve 1 geçişlerini yeniden tanımlamak gerekirdi.

## 8. Deterministik ve deterministik olmayan makineler

Üç 1 makinesi deterministiktir: her durumda her giriş için ne olacağı tanımlıdır ve bu tanımın dışına çıkılamaz. Hoca karşılaştırma için alfabesi $\{0, 1, 2\}$ olan, uydurma bir makine çizdi. Bu makinede bir durumda 0 gelince ne yapılacağı tanımlı değildir; bir başka durumda ise 1 geldiğinde iki farklı duruma gidilebilmektedir. Böyle bir makine deterministik değildir (non-deterministic). <!-- BELİRSİZ: hocanın çizdiği deterministik olmayan makine karelerde yok; durum ve kenarları aktarılamadı. -->

Deterministik olmamak kötü bir şey değildir; deterministik olmayan makineler deterministik olanları kapsar. Deterministik makineler belli türde girdileri tanıyabilir; daha karmaşık olanları deterministik olmayan ya da bellekli makineler tanır.

Hoca düzenli diller konusuna girmeden örnekler verdi:

- Bir string okunuyor ve $a$'ların sayısı kadar $b$ olması isteniyor. Bir programda bu kolaydır, ama makinede okunan $a$'ları saklayacak bir yer yoktur; yalnız durumlar, girdiler ve geçişler vardır.
- Kural olarak $a^k b^m c^{k+m}$: $a^k$, $k$ tane $a$'nın yan yana bitiştirilmesidir ($aaa\dots a$). Önce $k$ tane $a$, sonra $m$ tane $b$, sonra bu ikisinin toplamı kadar $c$ bulunmalıdır; bunun için saymak gerekir.
- Araya herhangi semboller dizisi girerse ($a^k \, * \, b^m \, * \, c^{k+m}$) problem çok daha zor olur.

Bunları DFA tanıyamaz; Turing makinesi gibi modeller bunları tanıyacak kurallara ve yeteneğe sahiptir.

> **Ek bilgi (derste anlatılmadı):** Kesin sınıflandırmayla $a^n b^n$ gibi diller bağlamdan bağımsızdır ve bir PDA ile tanınabilir; DFA ve NFA aynı dil sınıfını (düzenli diller) tanır. Bu ayrıntılar Hesaplama Kuramı dersinde işlenir.

> **Hocanın vurgusu:** Bu ders adına durum, girdi, çıktı, durum geçişi ve başlangıç durumu kavramlarının bilinmesi gerekir. Konunun devamı Hesaplama Kuramı dersindedir; soyut makineler (abstract machines), hesaplama kuramı ve otomata teorisi adlarıyla kaynak bulunabilir.

## Örnek Sorular

### Soru 1: Beş para bulmacası (ekrandan, 00:10:00)

Görünüşleri birbirinin aynı olan 5 paradan biri sahtedir. Sahte olan para diğerlerinden daha ağır veya daha hafif olabilir. Karar ağacını kullanarak hangi paranın sahte olduğuna karar veriniz. Sahte olan para diğerlerine göre hafif midir yoksa ağır mıdır?

> **Çözüm (derste kısmen verildi):** Derste ağacın yalnız ilk kolları anlatıldı: 1. ve 2. para kıyaslanır; 1. ağır basarsa 1. para normal olduğu bilinen bir parayla (ör. 5.) kıyaslanır; yine ağır basarsa sahte 1. paradır ve ağırdır, eşit gelirse sahte 2. paradır ve hafiftir. 2. ağır basarsa simetrik işlem yapılır. Eşit gelirlerse sahte para 3, 4 ya da 5'tir ve aynı yöntemle 1. (artık normal olduğu bilinen) para referans alınarak kalan paralar kıyaslanır. Bütün kolların ayrıntısı derste verilmedi.

### Soru 2: Köke hangi özellik konmalı? (derste sözlü, 00:16:14)

Play Tennis verisinde dört özellik de ayırt edici olsun. Ağacın en tepesine hangi özellik konmalıdır?

> **Çözüm:** Sonucu en fazla etkileyen, yani bilgi kazancı en yüksek özellik. Bu veri kümesinde bu özellik outlook'tur (ekrandan, 00:30:00).

### Soru 3: Wind özelliğinin bilgi kazancı (ekrandan, 00:25:00)

$S = [9+,5-]$ iken $\text{Gain}(S,\text{wind})$ değerini hesaplayınız.

> **Çözüm:** weak: $[6+,2-]$, $E=0.811$; strong: $[3+,3-]$, $E=1.0$. $\text{Gain} = 0.940 - \frac{8}{14}(0.811) - \frac{6}{14}(1.0) = 0.048$.

### Soru 4: Köklü ağaçlarda non-izomorfizm (ekrandan, 00:40:00)

Derece dizileri $(1,1,1,3)$, $(1,1,1,3)$, $(1,1,2,2)$, $(1,1,2,2)$ olan dört ağaçta en üstteki düğüm kök kabul edilirse bu ağaçlar izomorfik midir?

> **Çözüm:** Hayır. Düğüm ve kenar sayıları eşit olsa da köklerin çocuk sayıları (3, 1, 2, 1) farklı olduğundan kök köke eşlenemez; köklü ağaç olarak hiçbiri diğeriyle izomorfik değildir. Köklü olma özelliği verilmeseydi 1 ile 2, 3 ile 4 kendi aralarında izomorfik olurdu.

### Soru 5: Non-izomorfik ikili ağaç sayısı (derste sözlü, 00:41:02)

3 düğümlü, birbiriyle izomorfik olmayan kaç ikili ağaç vardır?

> **Çözüm:** $\frac{1}{3+1}\binom{6}{3} = \frac{20}{4} = 5$.

### Soru 6: Tablodan çıkış dizisi (ekrandan, 01:05:00)

$I=\{a,b\}$, $O=\{0,1\}$, $S=\{\sigma_0,\sigma_1\}$ ve tablodaki $f$, $g$ ile tanımlanan makineye $aaab$ girildiğinde durum dizisi nedir?

> **Çözüm:** Durumlar $\sigma_0, \sigma_0, \sigma_0, \sigma_0, \sigma_1$. Çıkış dizisi tablodan $0001$ olur (çıkışlar derste tek tek söylenmedi; tablodan okundu).

### Soru 7: Makine neyi gerçekleştiriyor? (ekrandan, 01:10:00)

State diyagramı aşağıda verilmiş olan işlem neyi gerçekleştirmektedir? Geçişler (giriş,çıkış): $S_0 \xrightarrow{1,0} S_1$, $S_0 \xrightarrow{0,0} S_2$, $S_1 \xrightarrow{1,1} S_1$, $S_1 \xrightarrow{0,1} S_2$, $S_2 \xrightarrow{0,0} S_2$, $S_2 \xrightarrow{1,0} S_1$; başlangıç $S_0$.

> **Çözüm:** Bir bitlik sağa öteleme (bir adımlık gecikme): her çıkış bir önceki giriştir, ilk çıkış 0'dır. Örnek: $010 \to 001$.

### Soru 8: Arka arkaya üç 1 (ekrandan, 01:15:00)

Öyle bir FSM/SDM tasarlayınız ki, gönderilen mesaj içerisinde arka arkaya tekrar eden 3 tane 1 varsa "hata mesajı" olarak dışarıya 1 değerini versin.

> **Çözüm:** Üç durum: $S_0 \xrightarrow{0,0} S_0$, $S_0 \xrightarrow{1,0} S_1$, $S_1 \xrightarrow{0,0} S_0$, $S_1 \xrightarrow{1,0} S_2$, $S_2 \xrightarrow{0,0} S_0$, $S_2 \xrightarrow{1,1} S_2$. Girdi $0100110111110$ için çıkış $0000000001110$ (ekrandan, 01:20:00; python ile doğrulandı).

## Dersin Toparlaması

Bu derste ağaçlar konusu iki uygulamayla tamamlandı. Karar ağaçlarında bir veri kümesinden, entropi ve bilgi kazancı ölçütleriyle, en ayırt edici özelliği köke koyan ve az kuralla doğru sınıflandırma yapan bir ağaç kurmak öğrenildi; ağacın başarısı test verisi üzerinde doğrulukla ölçülür. Ağaçlarda izomorfizm graf izomorfizminin özel bir hâli olarak ele alındı: köklü ağaçta kök köke, ikili ağaçta sol ve sağ çocuklar da eşlenmelidir; non-izomorfizm sırayla denenen şartlardan birinin bozulduğu gösterilerek kolayca kanıtlanır ve $n$ düğümlü non-izomorfik ikili ağaç sayısı $\binom{2n}{n}/(n+1)$'dir.

Dönemin son konusu olarak sonlu durum makineleri, yönlü grafların bir uygulaması olarak tanıtıldı. Bellek yerine durumları kullanan bu makineler $M=(I,O,S,f,g,\sigma)$ altılısıyla tanımlanır; tablo ve geçiş diyagramı arasında dönüşüm yapmak, verilen bir girdinin çıkışını izlemek, bir makinenin ne iş yaptığını bulmak ve basit bir algılayıcı (arka arkaya üç 1) tasarlamak örneklerle çalışıldı. Deterministik ve deterministik olmayan makineler ile bellekli modellerin (PDA, Turing makinesi) gerektiği diller kısaca tanıtıldı; konunun ayrıntısı Hesaplama Kuramı dersinde görülecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
