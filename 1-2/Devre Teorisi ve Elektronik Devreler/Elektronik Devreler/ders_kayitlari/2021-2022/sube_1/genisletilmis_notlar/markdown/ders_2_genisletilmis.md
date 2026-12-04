# Ders 2 Genişletilmiş Notu: Diyotlar: Yarı İletken Temelleri, pn Eklemi ve Temel Diyot Devreleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Diyot: İki Uçlu Devre Elemanı
- 2. İdeal Diyot Karakteristiği
- 3. Yarı İletken Temelleri ve Doping
- 4. pn Eklemi ve Fakirleşmiş Bölge
- 5. İleri ve Ters Kutuplama
- 6. Gerçek Diyot Karakteristiği ve Zener Bölgesi
- 7. Diyot Direnci ve Eşdeğer Devre
- 8. Diyot Kılıfları, Ohmmetre ile Test ve Diyot Türleri
- 9. Seri Diyot Devreleri
- 10. Paralel Diyot Devreleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Diyot: İki Uçlu Devre Elemanı

Önceki derste elektronik devrelerin nerelerde kullanıldığı ve yarı iletken yapıların önemi konuşulmuştu. Bu derste temel devre elemanı olan diyotla başlanır; anlatım İngilizce ders slaytları üzerinden yürür.

Diyot iki bacaklı (2-terminal) bir devre elemanıdır. Sembolü bir üçgen ve üçgenin ucundaki bir çizgiden oluşur. Çizginin olduğu taraf eksi uç, diğer taraf artı uçtur. Diyotun üzerindeki gerilim $V_D$, üzerinden geçen akım $I_D$ ile gösterilir; slaytta $V_D$'nin artı ucu solda, eksi ucu sağda, $I_D$ ise soldan sağa doğru çizilmiştir (ekrandan, 00:10:00).

> **Hocanın vurgusu:** Çizginin olduğu taraf eksi taraftır. Aklınızda öyle kalsın.

Diyotun iki çalışma durumu vardır (ekrandan, 00:10:00):

- Artı uca pozitif, eksi uca negatif gerilim uygulanırsa ve $V_D$ sıfırı geçerse, ideal diyot kısa devre (short circuit) gibi davranır. Üzerinden, devrenin izin verdiği kadar akım akar; slaytta bu "$I_D$ (limited by circuit)" diye yazılır.
- $V_D$ negatif olursa (örneğin $-0{,}5$ V, $-1$ V, $-5$ V), diyot açık devre (open circuit) gibi davranır. Akımın geçebileceği bir yol kalmaz ve $I_D = 0$ olur.

Kısacası diyot, akımın yalnız bir yönde akmasını sağlar (slayttaki ifadeyle "A diode ideally conducts in only one direction").

## 2. İdeal Diyot Karakteristiği

Diyot ve transistör gibi elemanların davranışını görmek için devredeki değişkenlerin birbirine göre grafiği çizilir. Diyotta değişkenler $V_D$ ve $I_D$'dir.

$V_D$ negatifken ($-5$, $-4$, ..., $-1$ V) akım akmaz; grafikte bu kısım yatay eksen üzerinde kalır. $V_D$ sıfırı çok az geçtiği anda (örneğin $0{,}001$ V) diyot kısa devre olur. Kısa devrenin üzerindeki gerilim ise sıfırdır, çünkü:

- İki nokta arasındaki gerilim $V_{AB} = V_A - V_B$ biçiminde, iki noktanın gerilim farkı olarak tanımlanır.
- Kısa devrede gerilim düşümü yapacak bir eleman yoktur; A noktasının gerilimi B noktasınınkine eşittir ve $V_{AB} = 0$ olur.

Bu yüzden ideal karakteristik "yatık L" biçimindedir: negatif bölgede akım sıfır (açık devre), pozitif bölgede gerilim sıfır ve akım dikey eksen boyunca yükselir (kısa devre).

Slayttaki karşılaştırma şöyledir (ekrandan, 00:20:00):

| İletim bölgesi (conduction region) | İletim olmayan bölge (non-conduction region) |
|---|---|
| Diyot üzerindeki gerilim 0 V | Gerilimin tamamı diyotun üzerinde |
| Akım sonsuz (devre sınırlar) | Akım 0 A |
| İleri yön direnci $R_F = V_F / I_F$ | Ters yön direnci $R_R = V_R / I_R$ |
| Diyot kısa devre gibi davranır | Diyot açık devre gibi davranır |

İletim olmayan bölgede ne kadar negatif gerilim uygulanırsa uygulansın, ideal diyotta akım ters yönde akmaz; diyot sanki uçları arasında bir boşluk varmış gibi davranır.

## 3. Yarı İletken Temelleri ve Doping

Bu kısım yarı iletken fiziğinin temel kavramlarının bir hatırlatmasıdır; hoca fiziğin derinliklerine girmedi.

Yarı iletkenler çoğunlukla silisyum (Si), germanyum (Ge) ve galyum arsenit (GaAs) gibi elementler ve bileşiklerle yapılır. Doping (katkılama), bir malzemeye başka bir maddenin eklenmesidir. Çok saf bir silisyum ya da germanyumun içine, örneğin bir kilogramda miligramlar düzeyinde, onu n tipi ya da p tipi yapacak bir madde eklenir. Bu küçük ekleme malzemenin elektriksel özelliklerini önemli ölçüde değiştirir. Böylece iki tip malzeme elde edilir:

- **n tipi malzeme:** Elektronlar çoğunluktadır. Atomdaki pozitif yükten daha fazla elektron varmış gibi düşünülebilir. Hareketli negatif yükler (mobile negative charges) elektronlardır. Adı "negative" sözcüğünden gelir.
- **p tipi malzeme:** Valans bantlarında delikler (hole) çoktur; yani pozitif yüke göre daha az elektron vardır. Bir elektron bir delikten diğerine kolayca atlayabildiği için deliklere hareketli pozitif yükler (mobile positive charges) denir. Adı "positive" sözcüğünden gelir.

Hoca p tipi malzemedeki hareketi sandalye kapma oyununa benzetti: biri kalkar, biri oturur. n tipinde ise yörüngeler dolu olduğundan hareketli olan taraf fazla elektronlardır.

Çoğunluk ve azınlık taşıyıcıları da buradan gelir: n tipi malzemede çoğunluk taşıyıcıları (majority carriers) elektronlar, azınlık taşıyıcıları (minority carriers) deliklerdir. p tipi malzemede ise çoğunluk taşıyıcıları delikler, azınlık taşıyıcıları elektronlardır.

## 4. pn Eklemi ve Fakirleşmiş Bölge

p tipi ve n tipi malzeme yan yana getirilip birleştirildiğinde pn eklemi (pn junction) oluşur. Slayttaki açıklama şöyledir (ekrandan, 00:25:00):

- Eklemde, n tipi taraftaki fazla iletim bandı elektronları p tipi taraftaki valans bandı deliklerine çekilir.
- n tipi malzemedeki elektronlar eklemi geçerek p tipi malzemeye göç eder (elektron akışı).
- Bu göç sonucunda eklemin p tipi tarafında negatif, n tipi tarafında pozitif bir yük oluşur.
- Sonuçta eklemin çevresinde bir fakirleşmiş bölge (depletion region) oluşur.

Malzemeyi tam ortadan ikiye ayırdığımızı düşünürsek, p'nin n'ye bakan yüzünde eksiler, n'nin p'ye bakan yüzünde artılar toplanmış bir bant oluşur. Bu bölgeye uzay yükü katmanı (space charge layer) da denir.

Bu yük dağılımı bir potansiyel farkı yaratır. Diyot ideal değil de daha gerçekçi düşünülürse, elektronun karşıya geçip akım oluşturması için bu bariyeri aşması gerekir. Slaytta potansiyel bariyerin etkisi şöyle özetlenir (ekrandan, 00:30:00):

- Bariyer çoğunluk taşıyıcılarının akışına karşı koyar; yalnız az sayıda taşıyıcı onu aşacak enerjiye sahiptir. Bu küçük bir difüzyon akımı (diffusion current) oluşturur.
- Bariyer azınlık taşıyıcılarının akışını kolaylaştırır; ona yaklaşan azınlık taşıyıcıları karşıya süpürülür. Bu küçük bir sürüklenme akımı (drift current) oluşturur.
- Yalıtılmış (dışarıya bağlanmamış) bir eklemde bu iki akım birbirini dengeler ve net akım sıfırdır.

**Soru:** Yarı iletkenler ve fakirleşmiş bölge birinci sınıftaki fizik dersinde ne kadar ayrıntılı görülüyor? **Cevap:** Öğrenciler konunun temel düzeyde geçildiğini söyledi; hoca da bu yüzden konuyu yalnız hatırlatma düzeyinde anlattı.

## 5. İleri ve Ters Kutuplama

Kutuplama (bias), İngilizcede bir yöne eğim verme, çekme anlamındadır. Elektronikte bias vermek, elemana belirli bir gerilim uygulamak demektir.

### 5.1 İleri kutuplama (forward bias)

Diyotun artı ucuna (p tarafı, anot) kaynağın pozitif ucu, eksi ucuna (n tarafı, katot) kaynağın negatif ucu bağlanır. Bu, akımı ileri sürecek yönde bir beslemedir. Pozitif gerilim uygulandıkça bariyerin seviyesi aşağı iner ve fakirleşmiş bölge daralır. Elektronların aşması gereken "tepecik" alçaldığı için akım rahatça akar (ekrandan, 00:35:00).

> **Ders sonrası not:** Hoca bu kısmı anlatırken "P tarafına pozitif bir elektron göndermiş oluyorum" dedi. Elektron her zaman negatif yüklüdür. İleri kutuplamada kaynak p tarafından delikleri, n tarafından elektronları eklemin içine doğru iter; bu taşıyıcılar fakirleşmiş bölgedeki yükleri nötrleştirdiği için bölge daralır.

### 5.2 Ters kutuplama (reverse bias)

Bu kez negatif besleme p tarafına (anot), pozitif besleme n tarafına (katot) verilir; diyotun üzerine negatif bir $V_D$ düşer. Hoca bunun Türkçesinin "ters besleme" olduğunu, "geri besleme"nin (feedback) başka bir kavram olduğunu belirtti. Ters kutuplamada p tarafındaki negatif katmana ek elektron, n tarafındaki pozitif katmana ek delik verilmiş olur. Fakirleşmiş bölge genişler, bariyer yükselir ve elektronların karşıya geçmesi zorlaşır (ekrandan, 00:35:00).

Slayttaki üç durumlu çizim (ekrandan, 00:35:00): (a) yalıtılmış eklemde potansiyel, mesafeyle $V_b$ kadar yükselir ve iki yönlü akımlar dengededir; (b) ileri kutuplamada potansiyel basamağı uygulanan $V$ kadar azalır ve soldan sağa olan akım baskın olur; (c) ters kutuplamada potansiyel basamağı $V$ kadar artar ve iki akım da çok küçülür.

### 5.3 Üç çalışma koşulunun özeti

- **Kutuplama yok (no bias):** Uçlara hiçbir şey bağlanmamıştır, akım akmaz.
- **Ters kutuplama:** Fakirleşmiş bölge çok genişler; ters yönde yalnız ihmal edilebilir büyüklükte $I_s$ akımı akar.
- **İleri kutuplama:** Fakirleşmiş bölge daralır; elektronlar devreyi rahatça tamamlar. Diyot akımı, çoğunluk taşıyıcı akımından ters yöndeki $I_s$'nin çıkarılmasıyla bulunur; $I_s$ çok küçük olduğundan akımın tamamı çoğunluk akımı kabul edilir.

**Soru:** Ters kutuplamada gerilimi ne kadar artırırsak potansiyel bariyer de o kadar artar mı, bir sınırı var mı? **Cevap:** Bariyer, uygulanan gerilim kadar yükselebilir; uygulanan gerilim neyse bariyeri en fazla o seviyeye çeker.

**Soru:** Diyotu ters bağlarsak hiç akım geçmez mi? **Cevap:** Ters bağlanınca kayda değer akım akmaz. Yine de azınlık taşıyıcılarından kaynaklanan çok küçük bir ters akım vardır. Bilinmesi gereken, ileri kutuplamada bariyerin kolay aşılır hale geldiği, ters kutuplamada ise fakirleşmiş bölgenin genişleyip bariyerin arttığıdır.

> **Ders sonrası not:** Hocanın da biraz sonra anlattığı gibi, ters gerilim çok büyütülürse Zener (kırılma) bölgesine girilir ve ters yönde büyük akım akabilir. "Hiç akım geçmez" yargısı yalnız normal çalışma aralığı için geçerlidir.

## 6. Gerçek Diyot Karakteristiği ve Zener Bölgesi

Hoca, diyot akımını veren denklemdeki $I_s$ ve diğer sabitlerin (elektron volt düzeyleri gibi) daha çok fizik ve kimya içerikli olduğunu, bu dersi doğrudan ilgilendirmediğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Slayttaki grafikte "Eq. (1.4)" diye anılan eğri, kaynak kitapta büyük olasılıkla Shockley diyot denklemidir: $I_D = I_s\left(e^{V_D/(n V_T)} - 1\right)$. Burada $I_s$ ters doyma akımı, $V_T$ ısıl gerilim (oda sıcaklığında yaklaşık 26 mV) ve $n$ 1 ile 2 arasında bir katsayıdır.

İdeal karakteristikte ("yatık L") akım 0 V'ta yükseliyordu. Gerçekte fakirleşmiş bölgedeki bariyeri açmak için belirli bir gerilim gerekir ve iletimde de diyotun üzerinde bu gerilim kalır. Bu değerler:

| Malzeme | Eşik gerilimi |
|---|---|
| Silisyum (Si) | 0,7 V |
| Germanyum (Ge) | 0,3 V |
| Galyum arsenit (GaAs) | 1,2 V |

Derste esas olarak silisyumun 0,7 V'u kullanılır. <!-- BELİRSİZ: 00:36:11 civarında altyazıda bir malzeme için "0.6 volt" geçiyor; hoca 00:43:22'de ve slaytta (ekrandan, 00:55:00) germanyum için 0,3 V verdiği için tablo bu değerlerle yazıldı. -->

Slayttaki gerçek karakteristik grafiğinde (ekrandan, 00:40:00) dikey eksen $I_D$ (mA, 0-20), yatay eksen $V_D$ (V) olarak çizilmiştir. Ticari bir diyotun eğrisi 0,3-0,5 V arasında yavaşça, 0,7 V civarında ise hızla yükselir. Kesikli çizgi denklemin verdiği eğridir. Grafikte üç bölge işaretlidir:

- İleri kutuplama bölgesi: $V_D > 0$ V, $I_D > 0$ mA.
- Kutuplama yok: $V_D = 0$ V, $I_D = 0$ mA.
- Ters kutuplama bölgesi: $V_D < 0$ V, $I_D = -I_s$. Ters yöndeki akım $\mu$A düzeyindedir ($-0{,}1$ ile $-0{,}4$ $\mu$A arası ölçek).

Slayttaki "her koşul için ölçeğe dikkat edin" uyarısı önemlidir: ileri yönde eksen mA, ters yönde $\mu$A cinsindendir. Hoca, ters yöndeki bu akımın ihmal edilebilir düzeyde olduğunu vurguladı. Laboratuvarda osiloskop ekranında bu karakteristiğin gözlenebileceğini de ekledi.

### 6.1 Zener bölgesi

Grafiğin sol tarafında ters gerilim sürekli artırılırsa ne olur? Belirli bir $V_Z$ noktasından sonra ters yönde akım hızla artar; ters akım adeta "patlar". Bu bölgeye Zener bölgesi, $V_Z$ gerilimine Zener gerilimi denir. Normal bir diyot, bu bölgeye girmeyecek şekilde güvenli bölgede kullanılır. Zener diyot ise bu davranıştan yararlanır: ters yönde belirli bir gerilime ulaşıldığında akımı boşaltan bir eleman gibi çalışır. $V_Z$ değeri üretimde ayarlanarak yalnız belirli gerilimlerde akım geçiren elemanlar elde edilir.

### 6.2 Sıcaklığın etkisi

Sıcaklık arttıkça diyota ek enerji verilmiş olur. Bu yüzden diyot ısındıkça gerekli ileri kutuplama gerilimi düşer.

## 7. Diyot Direnci ve Eşdeğer Devre

### 7.1 DC ve AC direnç

DC sabit bir gerilimdir (örneğin 5 V). AC ise salınan bir beslemedir. Diyot iki uçlu bir eleman olduğundan, potansiyel bariyerin yanında bir direnç değeri de gösterir ve bu direnç DC ile AC'de farklıdır.

DC (statik) direnç: Belirli bir DC gerilim $V_D$ uygulandığında diyotun belirli bir akımı $I_D$ ve belirli bir direnci $R_D$ olur (ekrandan, 00:45:00):

$$R_D = \frac{V_D}{I_D}$$

AC (dinamik) direnç ise karakteristiğin o çalışma noktası çevresindeki değişimlerinden, diferansiyel olarak bulunur. <!-- BELİRSİZ: AC direnç formülünün gösterildiği slayt karelerde yok. -->

> **Ek bilgi (derste anlatılmadı):** Kaynak kitapta AC (dinamik) direnç büyük olasılıkla $r_d = \Delta V_D / \Delta I_D$ biçiminde, karakteristiğe çalışma noktasında çizilen teğetin eğiminden tanımlanır. Ortalama AC direnç ise daha geniş bir aralıktaki değişimlerden aynı oranla hesaplanır.

### 7.2 Gerçekçi eşdeğer devre

İdeal diyot ya kısa devre ya da açık devredir. Gerçekçi bir eşdeğer devre ise üç parçanın seri bağlanmasıyla çizilir:

```text
anot --[ eşik gerilimi (Si: 0,7 V) ]--[ iç direnç (küçük) ]--[ ideal diyot ]-- katot
```

İlk parça malzemeye bağlı bariyerdir: bir Si diyota 0,6 V ya da 0,69 V uygulanırsa akım akmaz, 0,7 V'tan sonra (örneğin 0,71 V) akım akar. İkinci parça, düşük de olsa var olan iç dirençtir. Üçüncü parça yatık L davranışını gösteren ideal diyottur. Böylece ideal karakteristik 0,7 V'a kaydırılmış olur; dikey yükselme de tam dik değil, eğimli ve hızlıdır.

**Soru:** Bilgisayarlarda 0,7 V'un üstü lojik 1 mi sayılıyor? **Cevap:** Hayır, o başka bir konudur. Sayısal devrelerde örneğin 5 V ile çalışıldığını düşünürsek, alt bir aralık (örneğin 2 V'a kadar) lojik 0, üst bir aralık (örneğin 4-5 V arası) lojik 1 kabul edilir ve arada bir geçiş bölgesi bulunur. Diyotun 0,7 V eşik gerilimi bununla ilgili değildir.

Hoca diyotun kapasitif etkilerinin de olduğunu, ama bunun ayrıntısına girmediğini söyledi.

## 8. Diyot Kılıfları, Ohmmetre ile Test ve Diyot Türleri

### 8.1 Anot, katot ve kılıflar

Diyotun pozitif ucuna anot, negatif ucuna katot denir. Diyotlar genellikle silindirik bir yapıda üretilir ve katot tarafı gövde üzerinde bir çizgiyle işaretlenir. Bazı tiplerde uç koni biçimindedir. Güç uygulamalarında vidalanarak bağlanabilen diyotlar kullanılır. Devre kartlarında yüzeye yapışık duran elemanlara SMD (Surface Mounted Device, yüzeye monte eleman) denir.

### 8.2 Ohmmetre ile test

Slayttaki kural şudur (ekrandan, 00:50:00): Düşük ohm kademesine alınmış bir ohmmetre diyotu test etmek için kullanılabilir; diyot devre dışındayken test edilmelidir.

| Bağlantı | Okunan değer |
|---|---|
| Kırmızı uç (V$\Omega$, +) anoda, siyah uç (COM, -) katoda | Görece düşük $R$ |
| Siyah uç (COM) anoda, kırmızı uç (V$\Omega$) katoda | Görece yüksek $R$ |

Uçlar değiştirildiğinde bir yönde düşük, diğer yönde yüksek direnç okunuyorsa diyot sağlamdır. Yüksek direnç okunan bağlantıda siyah ucun bağlı olduğu taraf aslında diyotun pozitif ucudur (anot).

### 8.3 Zener diyot, LED ve diyot dizileri

**Zener diyot:** Normal diyot anoddan katoda akım geçirir. Zener diyot ise ters yönde bağlanarak kullanılır ve sembolünde katot çizgisi kıvrık çizilir. Karakteristiği ters çevrilirse kırılmanın pozitif gerilimde olduğu söylenebilir. Zener gerilimleri 1,8 V ile 200 V arasında değişir. Örneğin 10 V'luk bir Zener, ters yönde 9 V uygulandığında açık devre gibidir; 10 V'u geçtiği andan itibaren ters yönde $I_Z$ akımı akıtır.

**LED (Light Emitting Diode, ışık yayan diyot):** Yapısı diyottur, ama üzerinden akım geçince belirli bir dalga bandında ışık yayar. Televizyonlardan dizüstü bilgisayar ekranlarına kadar görüntü oluşturan elemanlardır.

**Diyot dizileri:** Çok sayıda diyot gereken yerlerde diyotlar tek tek kullanılmak yerine bir çip içinde toplanır. Bir ucundan besleme verilir, diğer uçları devreye bağlanır ve her diyottan akımın geçip geçmemesine göre kullanılır. Diyotlar pozitif uçlarından birleşmişse ortak anotlu, negatif uçlarından birleşmişse ortak katotlu dizi olur.

## 9. Seri Diyot Devreleri

### 9.1 İleri kutuplamada seri devre

Slayttaki devre (ekrandan, 00:55:00):

```text
E (+ üstte) --- Si diyot (anot solda, katot sağda) --- R (V_R: + üstte, - altta)
     |                                                        |
     +------------------------ toprak ------------------------+
```

Slayttaki sabitler: silisyum diyot için $V_D = 0{,}7$ V, germanyum diyot için $V_D = 0{,}3$ V. Silisyum için analiz (ekrandan, 00:55:00):

- $V_D = 0{,}7$ V (ya da $E < 0{,}7$ V ise $V_D = E$)
- $V_R = E - V_D$
- $I_D = I_R = I_T = V_R / R$

Kirchhoff gerilim yasasına göre kaynağın gerilimi, diyot ve direnç üzerine düşen gerilimlerin toplamıdır:

$$V_E = V_D + V_R$$

Diyot üzerinde 0,7 V kalır, geri kalan bütün gerilim dirence düşer. Devrede tek bir kol olduğu için diyot akımı, direnç akımı ve toplam akım eşittir. Direnç üzerindeki gerilim bilindiğine göre, bu gerilim dirence bölünerek akım bulunur.

### 9.2 Ters kutuplamada seri devre

Kaynağın polaritesi ters çevrilirse (ya da $E$ negatif olursa) diyot ters kutuplanır ve akım akmaz. Akım sıfırsa direnç üzerinde gerilim oluşmaz, çünkü $V_R = I \cdot R = 0$. O zaman

$$V_E = V_D + V_R = V_D + 0 \Rightarrow V_D = E$$

olur; uygulanan negatif gerilimin tamamı diyotun üzerine düşer.

**Soru:** Ters kutuplamada neden $V_D = -E$ değil de $V_D = E$ yazıldı? **Cevap:** Kaynağın üzerindeki artı ve eksi işaretleri bir referanstır. Bir gerilim ölçerde değer pozitif görülüyorsa artı işaretli ucun potansiyeli eksi işaretli uçtan yüksektir; negatif görülüyorsa tersidir. Ters bağlamak, $E$'nin negatif bir gerilim olması demektir; bu yüzden işaret $E$'nin içindedir. Hoca bunun devre çözerken daha iyi oturacağını söyledi.

## 10. Paralel Diyot Devreleri

Slayttaki devre (ekrandan, 01:00:00):

```text
        I1 ->   R = 0,33 kΩ
E=10V(+)----/\/\/\----+-----------+------o (+)
  |                   |           |
  |                 D1 (Si)     D2 (Si)    V_o
  |              (anot üstte) (anot üstte)
  |                   |           |
toprak ---------------+-----------+------o (-)
```

İki diyot aynı iki düğüm arasına bağlıdır. Hoca üst düğüme C, alt düğüme D adını verdi. Şekilde iki diyotun bağlantı noktaları birbirinden uzakta gibi görünse de aralarında iletken tel olduğu için gerilim farkı yoktur; bunlar aynı düğümdür. Paralel bağlı elemanlar aynı gerilimi gördüğünden iki Si diyotun her biri üzerinde 0,7 V vardır: $V_{CD} = V_{D1} = V_{D2} = V_o = 0{,}7$ V.

Kirchhoff gerilim yasası: $V_E = V_R + V_{CD}$. Buradan direnç gerilimi, direnç akımı ve diyot akımları bulunur (çözüm aşağıda, Örnek Sorular bölümünde).

## Örnek Sorular

### Soru 1 (ekrandan, 01:00:00)

$E = 10$ V'luk kaynak, $R = 0{,}33$ k$\Omega$'luk direnç ve direncin ardından paralel bağlı iki özdeş silisyum diyot ($D_1$, $D_2$) içeren devrede $V_o$, $V_R$, $I_R$ ve diyot akımlarını bulun.

**Çözüm (derste verildi):**

- Silisyum diyot iletimde olduğundan $V_D = 0{,}7$ V.
- Paralel bağlantı nedeniyle $V_{D1} = V_{D2} = V_o = 0{,}7$ V.
- $V_R = E - V_D = 10 - 0{,}7 = 9{,}3$ V.
- $I_R = I_1 = \dfrac{E - V_D}{R} = \dfrac{10\,\text{V} - 0{,}7\,\text{V}}{0{,}33\,\text{k}\Omega} \approx 28$ mA.
- C düğümünde $I_1$ iki özdeş kola eşit bölünür: $I_{D1} = I_{D2} = \dfrac{28\,\text{mA}}{2} = 14$ mA.

Python ile kontrol: $9{,}3 / 330 = 28{,}18$ mA ve $28{,}18 / 2 = 14{,}09$ mA; slayttaki 28 mA ve 14 mA yuvarlanmış değerlerdir.

### Soru 2 (derste sözlü, 00:34:10)

Bir diyot ters bağlanırsa üzerinden hiç akım geçmez mi?

**Cevap (derste verildi):** Normal çalışma aralığında kayda değer akım geçmez; yalnız azınlık taşıyıcılarından kaynaklanan ve ihmal edilebilecek kadar küçük ters doyma akımı $I_s$ akar ($\mu$A düzeyinde). Ters gerilim $V_Z$ değerini aşarsa Zener bölgesine girilir ve ters akım hızla artar (00:41:05).

## Dersin Toparlaması

Bu derste diyot, en temel yarı iletken eleman olarak ele alındı. İdeal diyotun ileri yönde kısa devre, ters yönde açık devre gibi davrandığı ve karakteristiğinin "yatık L" biçiminde olduğu görüldü. Bu davranışın kaynağı olarak doping ile elde edilen n ve p tipi malzemeler, pn ekleminde oluşan fakirleşmiş bölge ve potansiyel bariyer anlatıldı. İleri kutuplamanın bölgeyi daraltıp bariyeri düşürdüğü, ters kutuplamanın bölgeyi genişletip bariyeri yükselttiği vurgulandı. Gerçek diyotta Si için 0,7 V, Ge için 0,3 V, GaAs için 1,2 V'luk eşik gerilimi, ters yöndeki küçük $I_s$ akımı ve büyük ters gerilimlerde ortaya çıkan Zener bölgesi gösterildi.

Ardından diyot direnci, gerçekçi eşdeğer devre (eşik gerilimi, iç direnç ve ideal diyot), ohmmetreyle diyot testi, Zener diyot, LED ve diyot dizileri tanıtıldı. Son olarak seri ve paralel diyot devrelerinin analizine başlandı: iletimdeki Si diyot üzerinde 0,7 V kaldığı, geri kalan gerilimin dirençlere düştüğü ve akımın Kirchhoff yasaları ile Ohm yasasından bulunduğu görüldü. Hoca, paralel ve diğer diyot konfigürasyonlarının bir sonraki derste ayrıntılı işleneceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
