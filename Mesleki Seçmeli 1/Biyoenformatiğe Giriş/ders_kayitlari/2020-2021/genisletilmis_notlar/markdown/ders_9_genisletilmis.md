# Ders 9 Genişletilmiş Notu: Dinamik Programlama ile İkili Dizi Hizalama ve Puanlama Matrisleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

<!-- BELİRSİZ: Kaydın ilk 10 dakikasının (00:00-00:10) altyazısı yok; ekranda o sırada "Dynamic Programming" başlıklı slayt açık (ekrandan, 00:05:00). Dinamik programlamaya giriş anlatımı bu yüzden notta eksik. -->

## İçindekiler

- 1. Dinamik Programlamanın Adımları
- 2. Global Hizalama: Needleman-Wunsch
- 3. Lokal Hizalama: Smith-Waterman
- 4. Örtüşme Hizalaması
- 5. Üç Yöntemin Karşılaştırılması
- 6. Puanlama Sistemleri ve Boşluk Cezaları
- 7. Protein Puanlama Matrisleri: PAM ve BLOSUM
- 8. Nükleik Asit Puanlama Şemaları
- 9. Afin Boşluk Cezası
- 10. Dinamik Programlamanın Sakıncaları
- 11. Hizalamanın İstatistiksel Anlamlılığı
- 12. Bayes İstatistiği
- 13. İkili Hizalama Programları
- 14. Örnek Sorular

## 1. Dinamik Programlamanın Adımları

Hoca dinamik programlamanın (DP) optimizasyonda çok kullanılan bir yöntem olduğunu hatırlatarak devam etti. Dizi hizalamada DP aslında bir matris doldurma problemidir. Yaklaşım, önceki derste görülen nokta grafiğine (dot plot) benzer: bir dizi matrisin satırlarına, öteki sütunlarına yazılır ve harflerin kesiştiği hücreler hesaplanır.

DP'nin üç adımı vardır (ekrandan, 00:15:00):

- **Başlatma (initialization):** matrisin ilk satırı ve ilk sütunu doldurulur.
- **Matris doldurma (matrix fill, scoring):** önceden belirlenen bir puanlama şemasıyla bütün hücreler hesaplanır.
- **Geri izleme (traceback, alignment):** dolu matristen geriye doğru gidilerek hizalama çıkarılır.

Hesap maliyeti açısından iç içe iki `for` döngüsü vardır: biri satırları, öteki sütunları dolaşır. Önce satır satır mı, sütun sütun mu gidileceği fark etmez. Geri izleme yapılabilmesi için matris değerlerinin ve her değerin hangi hücreden geldiğinin bellekte saklanması gerekir.

### 1.1 Ders örneği

Hoca bütün yöntemleri aynı örnek üzerinde gösterdi (ekrandan, 00:15:00):

- Dizi 1: `GAATTCAGTTA`, uzunluk $M = 11$
- Dizi 2: `GGATCGA`, uzunluk $N = 7$
- Eşleşme puanı: $s(a_i, b_j) = +5$ (eğer $a_i = b_j$)
- Uyuşmazlık puanı: $-3$
- Boşluk cezası: $w = -4$

İki dizinin uzunluğu aynı olmak zorunda değildir; ortak bir atadan gelen iki dizi zamanla mutasyonlarla değişmiş olabilir. Hoca bu puanların tamamen keyfi seçildiğini, $+5$'in seçilmesinin özel bir nedeni olmadığını vurguladı.

Matrisin boyutu dizi uzunluklarının bir fazlasıdır: dizi 1 sütunlarda, dizi 2 satırlarda olduğundan matris $8 \times 12$'dir (genel olarak $(N+1)\times(M+1)$).

Hoca DP ile üç hizalama türünü göreceklerini söyledi: global hizalama, lokal hizalama ve örtüşme (overlap) hizalaması. Başka çeşitler de vardır, ama derste bu üçüyle sınırlı kalınır. Global hizalamada iki dizi baştan sona tamamen hizalanmaya çalışılır. Lokal hizalamada bütün dizi değil, diziler içindeki benzer desenler aranır.

## 2. Global Hizalama: Needleman-Wunsch

Global hizalama Needleman-Wunsch algoritması olarak da bilinir ve iki dizinin bütün kalıntılarını (residue) hizalamaya çalışır. Kaynak makale slaytta verildi (ekrandan, 00:20:00):

- Needleman, S. B. & Wunsch, C. D. (1970). A general method applicable to the search for similarities in the amino acid sequence of two proteins. *J. Mol. Biol.* 48, 443-453.

### 2.1 Başlatma ve yineleme denklemi

Başlatmada ilk satır ve ilk sütun, boşluk cezasının indeksle çarpımıyla doldurulur:

$$S_{i,0} = i\,w, \qquad S_{0,j} = j\,w$$

Örnekte ilk satır $0, -4, -8, -12, \dots, -44$, ilk sütun $0, -4, -8, \dots, -28$ olur (ekrandan, 00:30:00).

Bir hücrenin değeri üç komşusundan hesaplanır:

$$S_{i,j} = \max\left[\,S_{i-1,j-1} + s(a_i,b_j),\;\; S_{i,j-1} + w,\;\; S_{i-1,j} + w\,\right]$$

Birinci terim çapraz komşu artı eşleşme ya da uyuşmazlık puanıdır. İkinci ve üçüncü terimler sol ve üst komşu artı boşluk cezasıdır. Bu üç değerin en büyüğü hücrenin değeri olur. Global hizalamada en büyük skor sağ alt köşededir ve geri izleme oradan başlar.

<!-- BELİRSİZ: Yineleme denkleminin ilk anlatıldığı 00:20:40-00:23:15 arası altyazıda bozuk (tekrar eden "bu" satırları); denklem lokal ve örtüşme slaytlarındaki ortak biçimden ve 00:23:17 sonrası anlatımdan alındı. -->

Hoca DP'yi bir böl ve yönet (divide and conquer) yaklaşımı olarak anlattı: global problem yerel parçalara bölünür, önce yerel çözümler bulunur, sonra bunlardan global çözüme varılır. İlk satır ve sütun bilindiği için geri kalan bütün hücreler bulunabilir.

### 2.2 İlk hücrelerin hesabı

Hoca ilk hücreleri sınıfla birlikte hesapladı:

- İlk hücre (G-G): bu bir eşleşmedir. $\max(0 + 5,\; -4 + (-4),\; -4 + (-4)) = \max(5, -8, -8) = 5$.
- Yanındaki hücre (satır G, sütun A): uyuşmazlıktır. Çapraz komşu $-4$, sol komşu $5$, üst komşu $-8$: $\max(-4 - 3,\; 5 - 4,\; -8 - 4) = \max(-7, 1, -12) = 1$ (ara adım eklendi).

Hücreler bu şekilde doldurulurken her hücre için değerin hangi komşudan geldiği (ok) saklanır. Bazen iki komşu aynı değeri verebilir; o zaman iki ok da tutulur.

### 2.3 Dolu matris

Slayttaki dolu matris şudur (ekrandan, 00:30:00). Python ile yeniden hesaplandı ve aynı çıktı:

```text
        -    G    A    A    T    T    C    A    G    T    T    A
   -    0   -4   -8  -12  -16  -20  -24  -28  -32  -36  -40  -44
   G   -4    5    1   -3   -7  -11  -15  -19  -23  -27  -31  -35
   G   -8    1    2   -2   -6  -10  -14  -18  -14  -18  -22  -26
   A  -12   -3    6    7    3   -1   -5   -9  -13  -17  -21  -17
   T  -16   -7    2    3   12    8    4    0   -4   -8  -12  -16
   C  -20  -11   -2   -1    8    9   13    9    5    1   -3   -7
   G  -24  -15   -6   -5    4    5    9   10   14   10    6    2
   A  -28  -19  -10   -1    0    1    5   14   10   11    7   11
```

Sağ alt köşedeki değer $11$'dir; bu, global hizalamanın skorudur.

### 2.4 Geri izleme

Geri izlemede sağ alt köşeden başlanır ve her adımda "bu hücrenin değerini hangi komşu belirledi?" diye bakılır. Slayttaki yol şudur (ekrandan, 00:35:00):

```text
11 (A,A) <- 6 <- 10 <- 14 (G,G) <- 9 <- 13 (C,C) <- 8 (T,T) <- 3 <- 7 (A,A) <- 2 (G,A) <- 5 (G,G) <- 0
```

Hoca burada önceki derste görülen nokta grafiğini hatırlattı. Nokta grafiğinde bu yolu gözle, deneyime dayanarak bulmaya çalışıyorduk; yöntem özneldi. DP aynı yolu sayısal ve nesnel olarak bulur.

Oklardan hizalamaya geçiş kuralı:

- **Çapraz ok:** iki harf karşı karşıya yazılır. Harfler aynıysa eşleşme, farklıysa uyuşmazlıktır. Uyuşmazlık bir mutasyon, yani biyokimyasal yapının bir şekilde değişmesi demektir.
- **Yatay ok:** sütundaki dizinin (dizi 1) harfi, öteki dizide bir boşluğun karşısına gelir.
- **Dikey ok:** satırdaki dizinin (dizi 2) harfi, dizi 1'de bir boşluğun karşısına gelir.

> **Ders sonrası not:** Hoca ve slayt yatay oku "dizi 1'de boşluk", dikey oku "dizi 2'de boşluk" diye adlandırdı (ekrandan, 00:45:00). Örnekteki hizalamada ise yatay ok, sütundaki dizi 1'in bir harfini dizi 2'deki bir boşluğun karşısına koyuyor (`GGA-TC...`). Adlandırma, dizilerin hangisinin satıra hangisinin sütuna konduğuna göre değişir; uygulamada okun hangi dizinin harfini "tükettiğine" bakmak yeterlidir.

Sağdan sola doğru okunduğunda: A-A eşleşmesi; ardından iki yatay ok (T ve T'nin karşısına iki boşluk); G-G eşleşmesi; bir yatay ok (A'nın karşısına boşluk); C-C; T-T; bir yatay ok (T'nin karşısına boşluk); A-A; G-A uyuşmazlığı (oklar çapraz olduğu için uyuşmazlık olsa da karşı karşıya yazılır); G-G. Sonuç:

```text
Dizi 1: G A A T T C A G T T A
Dizi 2: G G A - T C - G - - A
```

### 2.5 Hizalamanın doğrulanması

Bulunan hizalamanın puanları tek tek toplanınca köşedeki skor çıkmalıdır:

$$+5 - 3 + 5 - 4 + 5 + 5 - 4 + 5 - 4 - 4 + 5 = 11$$

Bu değer sağ alt köşedeki $11$ ile aynıdır; demek ki hizalama doğrudur ve en iyi (optimum) hizalamadır.

**Soru:** Eşleşmede $5$ eklenirken bazı yerlerde $3$, bazı yerlerde $4$ düşülüyor; neden? **Cevap:** Uyuşmazlık cezası $-3$, boşluk cezası $-4$'tür. $4$ düşülen yerler boşluklardır.

Hoca bazen birden fazla en iyi hizalama çıkabileceğini söyledi: bir hücrenin değeri iki farklı komşudan aynı şekilde gelebilir, o zaman birden fazla geri izleme yolu, yani iki ya da üç global çözüm olur. Hoca bu örnekte böyle bir durum olmadığını düşündüğünü söyledi.

> **Ders sonrası not:** Python ile yapılan kontrolde bu örnekte de aynı skoru ($11$) veren ikinci bir global hizalama çıktı: `GAATTCAGTTA` / `GGAT-C-G--A`. Fark, satır A'daki $3$ hücresine (satır A, ilk T sütunu) çapraz yoldan da ulaşılabilmesidir. Slayttaki yol birinci hizalamadır.

### 2.6 Hizalamanın biyolojik yorumu

İki dizinin ortak bir atadan geldiği varsayılırsa, bu hizalamaya göre dizi indellerle (insersiyon ve delesyon) değişmiştir. Bir konumda A, G'ye mutasyona uğramıştır; bazı yerlerde de bu dizide delesyonlar ya da öteki dizide insersiyonlar vardır. Hoca bunun yorumunun biyoloğa ait olduğunu, bilgisayar mühendisinin işinin genetikçilerin ve biyologların kullanacağı bu tür araçları geliştirmek olduğunu söyledi.

Hoca ayrıca bu basit puanlama şemasının yerine gerçek uygulamalarda anlamlı puanlama matrisleri kullanıldığını belirtti: G-G eşleşmesi bir puan, A-A eşleşmesi başka bir puan, T-T eşleşmesi başka bir puan alabilir. Boşluk için de şimdilik sabit ceza kullanılıyor, ama başka yaklaşımlar da vardır.

## 3. Lokal Hizalama: Smith-Waterman

Global hizalama istenmiyorsa, yani dizilerin tamamı değil benzer alt bölgeleri aranıyorsa, lokal hizalama kullanılır. Bu algoritma Smith-Waterman algoritmasıdır.

<!-- BELİRSİZ: Smith-Waterman makalesinin yılı altyazıda bozuk ("1991" diye geçiyor, 00:48:48); slayt karesi yok. Bilinen yayın 1981'dir. -->

> **Ders sonrası not:** Altyazıda Smith-Waterman algoritmasının yılı 1991 olarak geçiyor; bu büyük olasılıkla Whisper hatasıdır. Smith ve Waterman'ın makalesi 1981'de yayımlanmıştır (*J. Mol. Biol.* 147, 195-197).

Global algoritmada iki değişiklik yapılır (ekrandan, 00:45:00):

- **Başlatma:** İlk satır ve ilk sütun boşluk cezasıyla değil, sıfırla doldurulur: $S_{i,0} = 0$, $S_{0,j} = 0$.
- **Yineleme:** Denkleme dördüncü bir seçenek olarak $0$ eklenir:

$$S_{i,j} = \max\left[\,S_{i-1,j-1} + s(a_i,b_j),\;\; S_{i,j-1} + w,\;\; S_{i-1,j} + w,\;\; 0\,\right]$$

Bunun anlamı, lokal hizalamada hücre değerlerinin negatif olmasına izin verilmemesidir: skor matrisindeki bir değer negatif olacaksa $0$'a çekilir.

- **Skor:** Matristeki en büyük değerdir. Global hizalamadaki gibi sağ alt köşede olmak zorunda değildir; matrisin herhangi bir yerinde olabilir.

Matrisin kendisi ve dizilerin yerleşimi aynıdır. Hoca, dizi 1'in satıra, dizi 2'nin sütuna konmasının da serbest olduğunu, yerlerinin değiştirilebileceğini söyledi.

### 3.1 Lokal matris ve geri izleme

Aynı örnek dizilerle ve aynı puanlamayla doldurulan lokal matris (Python ile hesaplandı; slayttaki değerlerle uyumlu):

```text
        -    G    A    A    T    T    C    A    G    T    T    A
   -    0    0    0    0    0    0    0    0    0    0    0    0
   G    0    5    1    0    0    0    0    0    5    1    0    0
   G    0    5    2    0    0    0    0    0    5    2    0    0
   A    0    1   10    7    3    0    0    5    1    2    0    5
   T    0    0    6    7   12    8    4    1    2    6    7    3
   C    0    0    2    3    8    9   13    9    5    2    3    4
   G    0    5    1    0    4    5    9   10   14   10    6    2
   A    0    1   10    6    2    1    5   14   10   11    7   11
```

İlk hücre yine $5$'tir, yanındaki $1$'dir. Hoca önce en büyük değerin nerede olduğunu sordu. Matriste iki tane $14$ vardır. Demek ki iki dizinin en büyük lokal hizalama skoru $14$'tür ve aynı toplam skoru veren birden fazla lokal hizalama vardır. Geri izleme bu hücrelerden birinden başlar.

Geri izleme global hizalamadakiyle aynıdır: her hücrede değeri hangi komşunun belirlediğine bakılır. Tek fark, geri izlemede $0$'a ulaşılınca hizalamanın bitmesidir.

Hoca son satırdaki $14$'ten başladı (ekrandan, 00:55:00): önce A-A eşleşmesi; sonra G harfinin karşısına bir boşluk (yukarıdaki değere çıkılır, $14 \to 9 \to 13$); sonra $13 \to 8$. Burada iki seçenek vardır; iki yol ayrılıp yeniden birleşir, ardından bir yerde yine iki seçenek çıkar. Hoca bu matriste dört farklı lokal hizalama olduğunu, ikisini gösterdiğini, öteki ikisini öğrencilerin bulması gerektiğini söyledi.

Python ile bulunan dört lokal hizalama ($14$ puanlı):

```text
GAATTC-A      GAATTC-A      GAATTCAG      GAATTCAG
GGA-TCGA      GGAT-CGA      GGA-TC-G      GGAT-C-G
```

İlk ikisi son satırdaki $14$'ten, son ikisi G satırındaki $14$'ten başlar.

Hoca lokal hizalamanın amacını şöyle özetledi: uzun bir dizi içinde yerel bir desen ya da tekrar aranıyorsa lokal hizalama kullanılır.

## 4. Örtüşme Hizalaması

<!-- BELİRSİZ: 00:57:54-01:20:00 arası altyazı yok; ekranda bu sürenin tamamında yalnız "Overlap Alignment" başlıklı boş slayt açık (ekrandan, 01:00:00, 01:05:00 ve 01:15:00). Bu aralık büyük olasılıkla ara ya da kayıp ses; örtüşme hizalamasının giriş anlatımı notta yok. -->

Örtüşme hizalamasında başlatma lokal hizalamadaki gibi, yineleme ise global hizalamadaki gibidir (ekrandan, 01:20:00):

- **Başlatma:** $S_{i,0} = 0$, $S_{0,j} = 0$.
- **Yineleme:** $S_{i,j} = \max\left[\,S_{i-1,j-1} + s(a_i,b_j),\; S_{i,j-1} + w,\; S_{i-1,j} + w\,\right]$ ($0$ seçeneği yok, bu yüzden negatif değerler olabilir).
- **Skor:** En büyük değer alt satırda ya da en sağ sütunda aranır.

Hoca üç yöntemin skorunun nerede olduğunu şöyle karşılaştırdı: global hizalamada sağ alt köşeden sol üst köşeye; lokal hizalamada matrisin herhangi bir yerinden; örtüşme hizalamasında alt satır ya da en sağ sütundan başlanır.

### 4.1 Örtüşme örneği

Uzunlukları farklı iki dizi alınır: `PAWHEAE` (sütunlar) ve `HEAGAWGHEE` (satırlar). Puanlama: eşleşme $+4$, uyuşmazlık $-1$, boşluk $-5$. İkinci satır ve ikinci sütun doldurulup matris tamamlandığında negatif değerler de çıkar. Python ile hesaplanan matris:

```text
        -    P    A    W    H    E    A    E
   -    0    0    0    0    0    0    0    0
   H    0   -1   -1   -1    4   -1   -1   -1
   E    0   -1   -2   -2   -1    8    3    3
   A    0   -1    3   -2   -3    3   12    7
   G    0   -1   -2    2   -3   -2    7   11
   A    0   -1    3   -2    1   -4    2    6
   W    0   -1   -2    7    2    0   -3    1
   G    0   -1   -2    2    6    1   -1   -4
   H    0   -1   -2   -3    6    5    0   -2
   E    0   -1   -2   -3    1   10    5    4
   E    0   -1   -2   -3   -4    5    9    9
```

Alt satırdaki ve en sağ sütundaki en büyük değer $11$'dir (en sağ sütunda, G satırında). Hoca slaytta okları göstermediğini, ama hatırladığı kadarıyla geri izlemenin $11 \to 12 \to 8 \to 4 \to 0$ olduğunu söyledi. Bu, Python ile bulunan yolla aynıdır. En iyi örtüşme şudur (ekrandan, 01:25:00):

```text
P A W H E A E - - - - - -
- - - H E A G A W G H E E
```

Örtüşen kısım `HEAE` / `HEAG`'dir: $4 + 4 + 4 - 1 = 11$.

Slayttaki "Dikkat!" kutusu, farklı bir puanlama şemasının farklı bir sonuç verebileceğini gösterir. Eşleşme $+4$, uyuşmazlık $-1$, boşluk $-2$ alınırsa slayttaki sonuç şudur (ekrandan, 01:25:00):

```text
- - - P A W - H E A E
H E A G A W G H E E -
```

> **Ders sonrası not:** Bu ikinci şema ($+4$, $-1$, $-2$) Python ile hesaplandığında en büyük skor sağ alt köşede $15$ çıkıyor ve hizalama `---PAW-HEAE` / `HEAGAWGHE-E` oluyor ($-1 + 4 + 4 - 2 + 4 + 4 - 2 + 4 = 15$). Slayttaki hizalamanın (`---PAW-HEAE` / `HEAGAWGHEE-`) örtüşen kısmının puanı ise $-1 + 4 + 4 - 2 + 4 + 4 - 1 = 12$'dir. Slayttaki sonuç büyük olasılıkla bu şema için en iyi örtüşme değildir. Asıl mesaj değişmez: sonuç puanlama şemasına çok bağlıdır.

Hoca bunun global ve lokal hizalama için de geçerli olduğunu, hizalamaların seçilen puanlama şemasına çok bağlı olduğunu vurguladı.

## 5. Üç Yöntemin Karşılaştırılması

Hoca ikili dizi hizalamanın üç çeşidini şöyle özetledi:

| Yöntem | Başlatma | Yineleme | Skorun yeri |
|---|---|---|---|
| Global (Needleman-Wunsch) | $S_{i,0} = i\,w$, $S_{0,j} = j\,w$ | üç seçenekli max | sağ alt köşe |
| Lokal (Smith-Waterman) | $0$ | üç seçenek ve $0$ | matrisin en büyük değeri |
| Örtüşme | $0$ (lokal gibi) | üç seçenekli max (global gibi) | alt satır ya da en sağ sütunun en büyüğü |

Hoca sınıfa soru sorup soru gelmeyince konuyu bir örnekle pekiştirdi (bkz. Örnek Sorular, 1. soru).

## 6. Puanlama Sistemleri ve Boşluk Cezaları

Şimdiye kadarki örneklerde kullanılan basit puanlama şeması keyfiydi ve hiçbir biyolojik temeli yoktu; yalnız dizilerin benzerliğini değerlendirmek için bir ölçü veriyordu. Daha anlamlı hizalamalar için biyolojik özelliklerden yararlanılarak oluşturulmuş puanlama matrisleri kullanılır.

Bu özelliklerden biri, DNA ya da amino asit bileşenlerinin mutasyon olasılığıdır: ör. A harfinin T'ye dönüşme olasılığı nedir? Bu olasılıklar çeşitli çalışmalarla kestirilir ve puanlar bunlardan elde edilir. Bu yüzden bu matrislere çoğunlukla olabilirlik (likelihood) matrisleri denir: puanlar, doğada bulunan yer değiştirme olasılığına dayanır. Hoca bunun özellikle amino asit dizileri için uygun olduğunu söyledi.

Hizalamanın iki parametresi vardır (ekrandan, 01:35:00):

- **Puanlama sistemi:** her sembol çiftine bir sembol karşılaştırma tablosuna göre sayısal bir değer verilir.
- **Boşluk cezaları:** boşluk açma (opening), yani bir boşluk başlatmanın maliyeti; boşluk uzatma (extension), yani var olan boşluğu uzatmanın maliyeti.

Bir hizalamada birden fazla boşluk varsa, yeni bir boşluk açmanın maliyeti var olanı uzatmanın maliyetinden farklı olmalıdır. Bu yaklaşıma afin boşluk cezası denir (bkz. Bölüm 9).

### 6.1 DNA ve protein için basit şemalar

DNA'da dört harf (dört biyokimyasal madde) vardır ve fazla seçenek yoktur. En basit yaklaşım eşleşmeye $1$, uyuşmazlığa $0$ vermektir.

Proteinlerde 20 amino asit vardır ve her biri eşleştiğinde ve eşleşmediğinde farklı puan alır. Örneğin C-C eşleşmesine $9$, S-S eşleşmesine $4$, T-T eşleşmesine $5$ verilir; S ile C uyuşmazlığı $-1$, P ile C uyuşmazlığı $-3$ ile cezalandırılır. (Bu değerler BLOSUM62 tablosundaki değerlerle aynıdır, ekrandan, 01:50:00.) Bu tür puanlama, harften bağımsız olarak "eşleşme ise $4$" demekten çok daha anlamlıdır.

### 6.2 Amino asitlerin özellikleri

Bu puanlama şemalarının temeli proteinlerin biyokimyasal özellikleridir. Hoca amino asitlerin özelliklerine göre sınıflandırıldığı bir slayt gösterdi: alifatik, hidrofobik, aromatik, yüklü, polar, pozitif, negatif, küçük ve çok küçük amino asit grupları. Amino asitler eşit değildir; farklı yapıları ve kimyasal özellikleri vardır. Bu yüzden bütün harfler için aynı puan kullanılamaz.

<!-- BELİRSİZ: Amino asit sınıflandırma diyagramının (hangi amino asidin hangi gruba girdiği) karesi yok; yalnız grup adları altyazıdan alındı. -->

## 7. Protein Puanlama Matrisleri: PAM ve BLOSUM

Puanlama matrisleri şunları yansıtır (ekrandan, 01:40:00):

- bir amino asidi ötekine çevirmek için gereken mutasyon sayısı,
- kimyasal benzerlik,
- gözlenen mutasyon sıklıkları.

Bu özellikler kullanılırsa elde edilen hizalama çok daha anlamlı olur. Bu matrisleri oluşturmak için istatistiksel yöntemler de vardır; bunlardan biri log-odds matrisleridir. Log-odds matrislerinde değerler, hizalanmış bir çiftin olasılığının rastgele bir hizalanma olasılığına oranının logaritmasıdır. Oranlar çok küçük sayılar olduğu için bu sayılar yerine logaritmaları kullanılır. En çok kullanılan iki matris ailesi PAM ve BLOSUM'dur.

### 7.1 PAM matrisleri

PAM (Percent Accepted Mutations, kabul edilmiş mutasyon yüzdesi) matrisleri protein ailelerinin global hizalamalarından çıkarılır:

- Aile üyeleri en az %85 özdeşlik paylaşır.
- Dayhoff tarafından 1978'de önerilmiştir.
- Matrisleri oluşturmak için filogenetik ağaç ve her protein ailesinin atasal dizisi kullanılır. Filogenetik ağacın nasıl kurulacağı ileride işlenecektir.
- Her amino asit çifti için yer değiştirme sayısı (yer değiştirme sıklığı) hesaplanır.
- PAM1 matrisi, bütün amino asit konumlarının ortalama %1'inin değişmesine karşılık gelir.
- PAM250, 100 kalıntıda 250 mutasyona karşılık gelir; daha büyük evrimsel uzaklıkları yansıtır.

PAM250 matrisinde amino asitler satır ve sütunlardadır ve eşleşme ile uyuşmazlık puanları amino aside göre değişir (ekrandan, 02:25:00). Örneğin köşegende C-C $12$, W-W $17$, F-F $9$'dur. Matris, gözlenen yer değiştirme sıklığının beklenen sıklığa oranının logaritması olarak hesaplanır.

### 7.2 BLOSUM matrisleri

BLOSUM (Blocks Substitution Matrix, blok yer değiştirme matrisi) Henikoff ve Henikoff tarafından 1992'de önerilmiştir (ekrandan, 01:45:00):

- Uzak akraba proteinlerin bölgelerinin (domain) hizalamalarından çıkarılır.
- Bloklar içindeki diziler özdeşlik düzeyine göre kümelenir ve her küme tek bir dizi gibi sayılır; adı buradan gelir.
- Her blok hizalamasının her sütunundaki amino asit çiftlerinin geçiş sayıları sayılır. Bütün bloklardan elde edilen sayılarla BLOSUM matrisleri hesaplanır.

Slayttaki örnek sütun `A, A, C, E, C`'dir. Bu sütundaki çift sayıları: A-C $= 4$, A-E $= 2$, C-E $= 2$, A-A $= 1$, C-C $= 1$ (ekrandan, 01:45:00). Toplam $10$ çift vardır, bu da 5 elemandan 2'li seçim sayısına ($\binom{5}{2} = 10$) eşittir (ara adım eklendi).

BLOSUM matrisleri kümelemede kullanılan dizi özdeşliği yüzdesine göre ayrılır. BLOSUM62'deki $62$, matrisi kurmak için kullanılan özdeşlik yüzdesidir. Büyük sayı küçük evrimsel uzaklık demektir; bu PAM'ın tersidir.

### 7.3 Hangi matris ne zaman kullanılır?

- BLOSUM matrisleri lokal benzerlik aramalarında PAM'dan daha iyi sonuç verir; lokal hizalama için BLOSUM tercih edilir.
- Yakın akraba proteinler karşılaştırılırken düşük PAM ya da yüksek BLOSUM kullanılmalıdır.
- Uzak akraba proteinler için yüksek PAM ya da düşük BLOSUM kullanılmalıdır.
- Veritabanı aramasında en çok kullanılan matris BLOSUM62'dir. Hoca örneklerde ve sorularda BLOSUM62'yi kullanacaklarını söyledi.

### 7.4 BLOSUM62 tablosu

BLOSUM62 tablosu, bir kalıntı çiftinin bir hizalamada görülme olasılığını tanımlayan değerlerdir (ekrandan, 01:50:00). Değerler iki olasılığın oranının logaritmasıdır:

1. bir amino asidin rastgele görülme olasılığı (köşegen),
2. bir kalıntı çiftinin anlamlı olarak görülme olasılığı.

Slayttaki açıklamalar:

- Kimyasal olarak benzer yer değiştirmeler pozitiftir (ör. E-D $= 2$).
- Sık görülen amino asitlerin köşegen puanı düşüktür (ör. I-I $= 4$).
- Nadir amino asitlerin köşegen puanı yüksektir (ör. W-W $= 11$).

Hoca ardından PAM1 matrisini, yer değiştirme oranları için odds oranı alınarak hesaplanan log-odds matrislerini ve PAM250 log-odds matrisini tekrar olarak hızlıca gösterdi.

## 8. Nükleik Asit Puanlama Şemaları

Nükleik asitler için puanlama şemaları da nükleik asitlerin özelliklerinden yararlanır. Burada geçiş (transition) ve çapraz değişim (transversion) mutasyonlarının olasılıkları kullanılır:

- **Geçiş mutasyonu:** pürin tipi bir baz başka bir pürine dönüşür (A→G ya da G→A) ya da pirimidin tipi bir baz başka bir pirimidine dönüşür (T→C ya da C→T).
- **Çapraz değişim mutasyonu:** bir pürin pirimidine ya da bir pirimidin pürine dönüşür. Bu daha büyük bir değişimi yansıtır.

Yaklaşım, geçiş ve çapraz değişim mutasyonlarını farklı puanlamaktır. Hocanın örneğinde A-A eşleşmesi $20$, A-G (geçiş) $10$, A-T (çapraz değişim) $5$ puan alıyordu.

<!-- BELİRSİZ: 01:48:53'te "A to T is scored as 10" diye bir değer daha geçiyor; hangi çift için söylendiği altyazıdan anlaşılmıyor ve slayt karesi yok. -->

Hoca slaytta geçişleri yeşil (A-G, C-T), çapraz değişimleri kırmızı (A-C, C-G, G-T vb.) oklarla gösterdi. Bu mutasyonları modelleyen birkaç model vardır:

- **Jukes-Cantor modeli:** nükleotitler arasında tek tip (uniform) mutasyon oranı varsayar.
- **Kimura modeli:** geçiş oranı ($\alpha$) ile çapraz değişim oranını ($\beta$) ayırır.
- **Geçişin çapraz değişimden üç kat sık olduğu model:** farklı değişim türlerine farklı değerler verir.

<!-- BELİRSİZ: Model matrislerinin sayısal değerleri ve α ile β'nın tam tanımı altyazıda bozuk ("Beta is rate of transition", 01:53:19); slayt karesi yok. -->

> **Ek bilgi (derste anlatılmadı):** Kimura'nın iki parametreli modelinde genellikle $\alpha$ geçiş oranı, $\beta$ çapraz değişim oranıdır. Jukes-Cantor modeli bunun $\alpha = \beta$ olduğu özel durumudur.

## 9. Afin Boşluk Cezası

Şimdiye kadar boşluklar doğrusal (linear) olarak modellendi: her boşluk karakteri aynı ceza alıyordu. Oysa biyolojide bitişik bir kalıntı bloğunun topluca eklenmesi ya da silinmesi daha olasıdır: $k$ uzunluğunda tek bir boşluk, bir uzunluklu $k$ boşluktan daha olasıdır (ekrandan, 01:55:00). Bu yüzden boşluk açma ve uzatma cezaları ayrı ayrı temsil edilir.

Afin boşluk cezası, boşluk açma cezası $g$, boşluk uzatma cezası $r$ ve boşluk uzunluğu $x$ ile bir denklemle hesaplanır. Altyazıdaki anlatıma göre denklem şu biçimdedir:

$$w_x = g + r\,x$$

<!-- BELİRSİZ: 01:55:00-01:57:00 arası altyazı Türkçe çeviri halüsinasyonuyla bozuk; denklemin slayttaki tam biçimi (ör. g + r·x ya da g + r·(x-1)) ve hocanın verdiği tipik g ve r değerleri okunamıyor; slayt karesi yok. -->

Afin boşluk cezası kullanılınca DP çok daha zorlaşır. Geri izlemede bir hücreye üç yoldan gelinebildiği için tek bir matris yerine üç matris tutulur: M matrisi, D matrisi ve I matrisi.

> **Ek bilgi (derste anlatılmadı):** Bu üç matrisli yöntem Gotoh algoritması olarak bilinir. M matrisi son sütunda iki harfin eşleştiği, D ve I matrisleri ise son sütunda dizilerden birinde boşluk olduğu (delesyon ve insersiyon) hizalamaların en iyi skorlarını tutar.

## 10. Dinamik Programlamanın Sakıncaları

Hoca sınıfa DP'nin faydasını ve maliyetini sordu. Slayttaki cevap şudur (ekrandan, 02:00:00):

- DP yaklaşımları, verilen bir puanlama şeması için iki dizi arasındaki en iyi (optimal) hizalamayı garanti eder.
- Ancak iki ana sakıncası vardır: hesap ve bellek yoğundur. Şimdiye kadar görülen durumlarda en az $O(n^2)$ bellek ve $O(n^2)$ ile $O(n^3)$ arasında zaman gerekir.

Bellek ihtiyacının nedeni, geri izleme için bütün ara çözümlerin hatırlanması gerektiğidir.

<!-- BELİRSİZ: 01:58:30-02:01:50 arası altyazı büyük ölçüde halüsinasyon; DP'nin bellek gereksinimi ve hızlandırma yöntemlerinin ilk anlatımı okunamıyor. -->

DP'yi hızlandırmak için yaklaşımlar vardır: doğrusal bellekli (linear space) algoritmalar (ör. Myers-Miller algoritması) ve sınırlı (bounded) dinamik programlama. Bu algoritmalar bellek gereksinimini ve dolayısıyla hesap gereksinimini azaltmaya çalışır. Ancak bu yaklaşımlara geçildiğinde DP'nin temel avantajı, yani en iyi çözümü garanti etmesi feda edilir; sınırlı ya da kısıtlı DP yaklaşımları en iyi çözümü garanti etmeyebilir.

> **Hocanın vurgusu:** Doğrusal bellekli algoritmanın ne olduğu ve DP'yi hızlandırmak için nasıl kullanıldığı, sınırlı DP'nin ne olduğu derste anlatılmadı; hoca bunları öğrencilerin kendilerinin çalışmasını, sorulduğunda açıklayabilmelerini istedi.

## 11. Hizalamanın İstatistiksel Anlamlılığı

<!-- BELİRSİZ: 02:05:00-02:20:00 arası altyazı yok (hoca 02:04:35'te 10 dakikalık ara verdi). Anlatım 02:20:00'de konunun ortasından başlıyor; boşluksuz hizalama istatistiğinin girişi notta yok. -->

### 11.1 Puanların bit cinsine çevrilmesi

Şimdiye kadar incelenen log-odds puanlama şemaları normalde $S = 10\log_{10}x$ biçiminde bir puanlama kullanır (ekrandan, 02:20:00). Bu boşluksuz puanlama sistemleriyle elde edilen ham puanlar normalize edilerek bir puanın içerdiği bilgi miktarı bit cinsinden (ya da doğal logaritmayla nat cinsinden) bulunabilir.

Hocanın sözlü anlattığı formüller şunlardır:

- Ham puan $S$'den bit skoru: $S' = \dfrac{\lambda S - \ln K}{\ln 2}$
- Bir bit skoruna karşılık gelen E değeri: $E = m\,n\,2^{-S'}$
- Bir skorun rastgele elde edilme olasılığı (P değeri): $P = 1 - e^{-E}$; bu da yaklaşık olarak $P \approx E$'dir.

<!-- BELİRSİZ: Bit skoru, E ve P formülleri altyazıdan alındı; formül slaytlarının karesi yok. -->

Bir puanlama matrisi bit skorlarına ölçeklenmişse bir hizalamanın anlamlı olup olmadığı hızlıca anlaşılabilir. Tipik bir amino asit puanlama matrisinde $K$ yaklaşık $0{,}1$ alınır; $\lambda$ puanlama matrisinin değerlerine bağlıdır. PAM ya da BLOSUM matrisi kullanılıyorsa $\lambda$ önceden hesaplanmıştır. Logaritmayı 2 tabanına çevirmek bilgi miktarını bit olarak, $e$ tabanına çevirmek nat olarak verir.

### 11.2 Anlamlılık eşiği örneği

Hoca hızlı bir anlamlılık eşiği hesabını örnekle gösterdi. Her biri yaklaşık 250 amino asit uzunluğunda iki dizi Smith-Waterman yöntemiyle hizalanıyor.

- **Anlamlılık eşiği:** $\log_2(250 \cdot 250) = \log_2 62500 \approx 15{,}9 \approx 16$ bit.
- **Hizalama puanı:** PAM250 ile bir hizalama bulunmuş. Hoca puanların tablodan nasıl okunduğunu gösterdi: F-F için tabloda F satırı ile F sütununun kesişimine bakılır, değer $9$'dur; W-W $17$'dir (ekrandan, 02:25:00). Bütün sütunların puanları toplanınca toplam puan $S = 73$ bulunmuş.

<!-- BELİRSİZ: Puanı 73 olan hizalamanın kendisi (diziler) altyazıda geçmiyor; slayt karesi yok. -->

- **Puanın bite çevrilmesi:** $S = 10\log_{10}x$ ise $\log_{10}x = S/10$ ve

$$\log_2 x = \frac{S}{10}\,\log_2 10 \approx \frac{S}{10} \cdot 3{,}32 \approx 0{,}33\,S$$

Yani bit cinsinden puan $S' \approx S/3$'tür. $S' \approx 73/3 \approx 24{,}3$ bit (hoca "25 ya da 24 bit" dedi).

- **Karar:** $24$ bit, $16$ bitlik eşikten büyük olduğu için bu hizalama anlamlı bir lokal hizalamadır.

Hoca arkadaki istatistiksel denklemlerin oldukça karmaşık olduğunu, ama sonunda bu kestirimin kabaca anlamlılık eşiğini verdiğini söyledi: bit cinsinden puan anlamlılık eşiğinden büyükse hizalama anlamlıdır.

E ve P'nin kestirimi de bu matrislerin parametreleriyle yapılır; ör. PAM250 için $K = 0{,}09$ ve $\lambda = 0{,}229$'dur. Hoca bu örnekte E değerinin çok çok küçük çıktığını söyledi.

<!-- BELİRSİZ: 02:28:45-02:29:17 arası E değeri hesabının altyazısı bozuk; hesaplanan sayı okunamıyor. -->

### 11.3 Boşluklu hizalamalar

Boşluklu hizalamalar da anlamlılık için boşluksuz hizalamalarla aynı istatistiği kullanır. Ancak boşluklu hizalamalarda $\lambda$ ve $K$ değerleri kolayca kestirilemez. Bu durumda rastgele dizilerin hizalamalarına bakılarak bazı deneysel kestirimler ve boşluk puanları belirlenmiştir. Bayes istatistiği de kullanılabilir.

## 12. Bayes İstatistiği

Bayes istatistiği koşullu olasılıklar üzerine kuruludur ve iki olayın ya da koşulun ortak olasılığını türetmek için kullanılır (ekrandan, 02:30:00). Gösterimler önemlidir:

- $P(B|A)$: A doğruyken B'nin olasılığı (koşullu olasılık).
- $P(B)$: A'dan bağımsız olarak B'nin kendi olasılığı.
- $P(A,B)$: A ve B'nin aynı anda gerçekleşme olasılığı (ortak olasılık).

### 12.1 Örnek

A'nın iki durumu ($A_1$, $A_2$), B'nin iki durumu ($B_1$, $B_2$) olsun.

- $P(B_1) = 0{,}3$ biliniyor; o zaman $P(B_2) = 1 - 0{,}3 = 0{,}7$. Bunlar marjinal olasılıklardır.
- $A_1$ ve $B_1$'in birlikte gerçekleşme olasılığı $P(A_1, B_1)$ isteniyor. $A_1$ ve $A_2$'nin marjinal olasılıkları bilinmediği için bu noktada yeterli bilgi yoktur.
- Ek bilgi verilirse ortak olasılık Bayes kuralıyla bulunabilir: $P(A_1, B_1) = P(A_1|B_1)\,P(B_1)$.
- $P(A_1|B_1) = 0{,}8$ verilsin. A'nın yalnız iki durumu olduğundan $P(A_2|B_1) = 1 - 0{,}8 = 0{,}2$.
- $P(A_2|B_2) = 0{,}7$ de verilirse $P(A_1|B_2) = 0{,}3$ olur.

Bu değerlerle ortak olasılıklar hesaplanır (ara adım eklendi; hoca sayısal sonucu söylemedi):

$$P(A_1,B_1) = 0{,}8 \cdot 0{,}3 = 0{,}24, \qquad P(A_2,B_1) = 0{,}2 \cdot 0{,}3 = 0{,}06$$

$$P(A_1,B_2) = 0{,}3 \cdot 0{,}7 = 0{,}21, \qquad P(A_2,B_2) = 0{,}7 \cdot 0{,}7 = 0{,}49$$

Dört ortak olasılığın toplamı $1$'dir.

Hoca sonsal (posterior) olasılıklardan da söz edilebileceğini, ama ayrıntının bu dersin kapsamı dışında olduğunu söyledi.

<!-- BELİRSİZ: 02:34:10-02:34:53 arası sonsal olasılık anlatımı altyazıda bozuk. -->

### 12.2 Biyoenformatikte kullanımı

Bayes istatistiği biyoenformatikte ve başka alanlarda çok kullanılır (ekrandan, 02:35:00). Uygulama örnekleri:

- iki dizi arasındaki evrimsel uzaklık,
- dizi hizalamaları,
- hizalamaların anlamlılığının belirlenmesi,
- Gibbs örneklemesi (ileride işlenecek).

## 13. İkili Hizalama Programları

Hoca ikili dizi hizalama için hazır programları listeledi:

- `needle`: global (Needleman-Wunsch) hizalama.
- `water`: lokal (Smith-Waterman) hizalama.
- BLAST 2 Sequences: iki dizinin BLAST ile hizalanması.
- LALIGN: FASTA paketinin bir parçasıdır, birden fazla lokal hizalama da verir.
- İfade edilmiş DNA'yı genomik dizilere hizalayan araçlar gibi başka programlar.

<!-- BELİRSİZ: Listedeki son programların adları altyazıda bozuk ("genomic to protein sim for alliance", 02:36:04). -->

Hoca bunların bazılarının artık bulunmayabileceğini, internette başka programlar da bulunabileceğini söyledi. Bunlar, sizin gibi bilgisayar bilimcileri tarafından geliştirilmiş, algoritmaları hazır uygulanmış araçlardır. Bir sonraki konu çoklu dizi hizalamadır.

## 14. Örnek Sorular

### Soru 1: Doldurulmuş matristen parametreleri bulma (ekrandan, 01:30:00)

Aşağıdaki doldurulmuş DP hizalama matrisine göre soruları cevaplayın. Sütunlarda `HEAG`, satırlarda `AWHE` vardır:

```text
        -    H    E    A    G
   -    0    0    0    0    0
   A    0   -1   -1    4   -1
   W    0   -1   -2   -1    3
   H    0    4   -1   -3   -2
   E    0   -1    8    3   -2
```

a. Bu bir Needleman-Wunsch (global), Smith-Waterman (lokal) ya da örtüşme hizalaması mıdır?

b. Eşleşme puanı parametresi neydi?

c. Uyuşmazlık puanı parametresi neydi?

d. Boşluk cezası parametresi neydi?

**Çözüm (derste verilen kısımlar):**

- a. Örtüşme hizalamasıdır. İlk satır ve ilk sütun sıfırla başlatılmış (global değil), ama matriste negatif sayılar var (lokal değil).
- b. Eşleşme puanı $4$'tür. Örneğin A-A hücresi: çapraz komşu $0$, değer $4$; o hâlde $0 + s = 4$.
- c. Uyuşmazlık puanı $-1$'dir. Örneğin ilk uyuşmazlık hücresi (A-H) $-1$'dir ve değeri çapraz komşudan ($0$) gelir: $0 + (-1) = -1$.

> **Çözüm (derste verilmedi):** d. Hoca boşluk cezasının da aynı yaklaşımla bulunabileceğini söyledi ama sonucu vermedi. E satırı, E sütunundaki $8$ hücresinin sağındaki hücreye ($3$) bakalım. Çapraz komşu (H satırı, E sütunu) $-1$, uyuşmazlık $-1$: $-2$. Sol komşu $8$'dir: $8 + w$. Değer $3$ olduğuna göre $8 + w = 3$, yani $w = -5$. Kontrol: H satırı, E sütunundaki $-1$ hücresi için çapraz $-1 - 1 = -2$, sol $4 + w = -1$; en büyük $-1$'dir, tutarlı. Boşluk cezası $-5$'tir; bu, Bölüm 4'teki örtüşme örneğinin şemasıyla ($+4$, $-1$, $-5$) aynıdır.

### Soru 2: Nokta grafiği ve DP ile global hizalama (ekrandan, 02:40:00 ve 02:45:00)

Satırlarda `FKHMEDPLE`, sütunlarda `FMDTPLNE` dizileri verilmiştir.

a. Dizilerin nokta grafiğini çizin.

b. Nokta grafiğini kayan pencere boyu 3 ve benzerlik eşiği 2 ile tekrarlayın.

c. Şu puanlama kurallarıyla global hizalama için DP matrisini doldurun: eşleşme $+1$, uyuşmazlık $-2$, boşluk cezası $-2$.

d. En iyi global hizalamayı bulun.

**Çözüm a (derste verildi):** Satırdaki her harf sütundaki harflerle karşılaştırılır; eşleşme varsa hücreye X konur, yoksa boş bırakılır. F için F sütununa, M için M sütununa, E için E sütununa, D, P, L için kendi sütunlarına X konur; K ve H'nin eşi yoktur:

```text
    F M D T P L N E
F   X . . . . . . .
K   . . . . . . . .
H   . . . . . . . .
M   . X . . . . . .
E   . . . . . . . X
D   . . X . . . . .
P   . . . . X . . .
L   . . . . . X . .
E   . . . . . . . X
```

**Çözüm b:** Hoca yöntemi anlattı: başa bir boşluk (`-`) eklenerek her seferinde 3 harflik bir pencere (ör. `-FK`) öteki dizinin 3 harflik pencereleriyle (`-FM`, `FMD`, `MDT`, ...) karşılaştırılır; üç karşılaştırmadan en az ikisi eşleşirse pencerenin ortasındaki hücreye eşleşme işareti konur. Bu, nokta grafiğindeki rastgele gürültüyü süzmek içindir. Hoca sonucu tamamlamadı.

> **Çözüm (derste verilmedi):** Pencere hücreyi ortalayacak biçimde alınır ve dizi dışındaki boşluk eşleşme sayılmazsa (hocanın `-FK` ile `-FM` için "eşleşme yok" demesine uygun), yalnız iki hücre eşiği geçer: P-P (`DPL` ile `TPL`: P ve L eşleşir) ve L-L (`PLE` ile `PLN`: P ve L eşleşir). Python ile kontrol edildi.
>
> ```text
>     F M D T P L N E
> F   . . . . . . . .
> K   . . . . . . . .
> H   . . . . . . . .
> M   . . . . . . . .
> E   . . . . . . . .
> D   . . . . . . . .
> P   . . . . X . . .
> L   . . . . . X . .
> E   . . . . . . . .
> ```

**Çözüm c (derste kısmen verildi):** Başlatma, indeks çarpı boşluk cezasıdır. Bir öğrenci ilk hücre için $-2$ dedi; hoca indeksleri yazarak gösterdi: ilk satır $0, -2, -4, \dots, -16$, ilk sütun $0, -2, -4, \dots, -18$ olur (ekrandan, 02:50:00). İlk hücre (F-F eşleşmesi):

$$\max(1 + 0,\; -2 - 2,\; -2 - 2) = \max(1, -4, -4) = 1$$

Hoca kuralın doğru uygulanması ve hesap hatası yapılmaması şartıyla yanlış yapma olasılığının pek olmadığını söyledi; her hücre bir önceki sonuçlardan elde edilir. Ardından önceden hazırlanmış çözümü gösterdi.

<!-- BELİRSİZ: Hocanın gösterdiği hazır çözüm matrisi ve hizalamanın karesi yok; 02:51:00-02:52:30 arası anlatım altyazıda bozuk. Aşağıdaki matris Python ile hesaplandı. -->

> **Çözüm (derste verilmedi):** Python ile doldurulmuş matris:
>
> ```text
>         -    F    M    D    T    P    L    N    E
>    -    0   -2   -4   -6   -8  -10  -12  -14  -16
>    F   -2    1   -1   -3   -5   -7   -9  -11  -13
>    K   -4   -1   -1   -3   -5   -7   -9  -11  -13
>    H   -6   -3   -3   -3   -5   -7   -9  -11  -13
>    M   -8   -5   -2   -4   -5   -7   -9  -11  -13
>    E  -10   -7   -4   -4   -6   -7   -9  -11  -10
>    D  -12   -9   -6   -3   -5   -7   -9  -11  -12
>    P  -14  -11   -8   -5   -5   -4   -6   -8  -10
>    L  -16  -13  -10   -7   -7   -6   -3   -5   -7
>    E  -18  -15  -12   -9   -9   -8   -5   -5   -4
> ```

**Çözüm d:** Hoca sözlü olarak hizalamada bir boşluk, ardından birkaç boşluk daha ve sonda L'nin eşleştiğini anlattı; ayrıntı altyazıdan çıkmıyor.

> **Çözüm (derste verilmedi):** Sağ alt köşedeki skor $-4$'tür ve tek bir en iyi global hizalama vardır (Python ile kontrol edildi):
>
> ```text
> F - - M - D T P L N E
> F K H M E D - P L - E
> ```
>
> Puan: $+1 - 2 - 2 + 1 - 2 + 1 - 2 + 1 + 1 - 2 + 1 = -4$.

### Soru 3: DP'nin faydası (derste sözlü, 01:57:21)

Dinamik programlamanın faydası nedir, bedeli nedir?

**Cevap:** DP, verilen puanlama şeması için en iyi hizalamayı garanti eder. Bedeli hesap ve bellek yoğunluğudur: en az $O(n^2)$ bellek, $O(n^2)$ ile $O(n^3)$ arası zaman (ekrandan, 02:00:00).

## Dersin Toparlaması

Bu derste ikili dizi hizalamanın dinamik programlama ile nasıl yapıldığı ayrıntılı olarak görüldü. Üç adım (başlatma, matris doldurma, geri izleme) aynı kalmak üzere, başlatma ve yineleme kuralı değiştirilerek üç çeşit elde edilir: Needleman-Wunsch global hizalaması, Smith-Waterman lokal hizalaması ve örtüşme hizalaması. Aynı örnek dizilerle global skor $11$, lokal skor $14$ bulundu; hizalamanın puanları toplanarak doğrulanabileceği ve birden fazla en iyi hizalama olabileceği gösterildi. Sonuçların puanlama şemasına çok bağlı olduğu vurgulandı.

Dersin ikinci yarısında keyfi puanlamanın yerine biyolojik temelli puanlama matrisleri (PAM, BLOSUM, geçiş ve çapraz değişim temelli nükleik asit şemaları), afin boşluk cezası, DP'nin bellek ve zaman maliyeti ve bir hizalamanın istatistiksel anlamlılığının bit skoru ile nasıl değerlendirildiği anlatıldı. Bayes istatistiğinin temel gösterimleri bir örnekle verildi. Bir sonraki konu, ikiden fazla dizinin hizalandığı çoklu dizi hizalamasıdır; onun da global ve lokal iki çeşidi işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
