# Ders 11 Genişletilmiş Notu: Çoklu Dizi Hizalama: Global Yöntemler ve Yerel Hizalamada Profil, Blok ve EM Analizi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Çoklu Dizi Hizalamanın Amacı
- 2. MSA ve Filogenetik Analiz
- 3. MSA'ya Genel Bakış ve Yaklaşımlar
- 4. Dinamik Programlama ile Çoklu Hizalama
- 5. Arama Uzayını Küçültme: Sınırlı DP ve MSA Programı
- 6. Çiftlerin Toplamı Yöntemi
- 7. İlerlemeli Hizalama
- 8. Yinelemeli Yöntemler ve Diğer Optimizasyon Yaklaşımları
- 9. Derste Çözülen Örnekler
- 10. Yerel Çoklu Dizi Hizalama
- 11. Profil Analizi
- 12. Blok Analizi
- 13. Beklenti-Maksimizasyon (EM) Algoritması
- Örnek Sorular
- Dersin Toparlaması

## 1. Çoklu Dizi Hizalamanın Amacı

Ders, ikili (pairwise) dizi hizalamanın devamı olarak çoklu dizi hizalamayla (multiple sequence alignment, MSA) başlar. Slayttaki çıkış noktası şudur: benzer ya da aynı işlevi gören genler türler arasında korunmuş olabilir ve pek çok gen farklı organizmalarda yüksek oranda korunmuş biçimde bulunur (ekrandan, 00:15:00). Benzer işlevli birçok dizi aynı anda hizalanırsa, evrimsel zaman boyunca hangi bölgelerin mutasyona uğradığı, hangilerinin korunduğu görülebilir.

Bu bilgi, bir genin hangi bölgelerinin ya da domainlerinin işlevi için kritik olduğunu gösterir. Hoca ayrıca bazı genlerin zamanla mutasyona uğrayıp yeniden düzenlenerek başka bir işlev kazanabileceğini anlatır; bu tür dizilerin çoklu hizalamasına bakılarak dizideki hangi değişikliğin işlev değişikliğine yol açtığı söylenebilir. Örneğin bir kanser hücresinde gelişen değişiklikler dizileri karşılaştırarak izlenebilir.

MSA, proteinlerin yapısı ve işlevi hakkında bilgi verir; önemli dizi motiflerini ve biyolojik özgüllükleri ortaya çıkarırken genler arasındaki evrimsel ilişkileri de gösterir. Fikir, üç ya da daha fazla diziyi, en çok sayıda benzer karakter hizalamanın aynı sütununa gelecek şekilde hizalamaktır. Kavram ikili hizalamada konuşulanların uzantısıdır: eşleşme, ekleme ve silme kombinasyonları yine dikkate alınır; ama bu kez sayıları çok daha fazladır.

> **Hocanın vurgusu:** En yüksek skoru garanti eden yöntem hesaplama açısından uygulanabilir değildir. Bu yüzden MSA'da yaklaşık (ad hoc, sezgisel) yöntemler kullanılır. Bu yöntemler optimum sonucu garanti etmez, hız ve bellek için iyileştirilmiştir.

### 1.1 Ekran görüntüsü örnekleri

Hoca önce bir programın çıktısını gösterir: sekiz dizi alt alta yazılmış ve AlignX adlı bir MSA programıyla hizalanmıştır. Bu bir global çoklu hizalamadır; bütün diziler baştan sona hizalanır, bu yüzden hizalanmış uzunlukların aynı olduğu varsayılır. Hocanın gerekçesi şudur: diziler ortak bir atadan geldiyse uzunlukları bir biçimde aynı olmalıdır. Sekiz dizi immünoglobulin dizileridir; immünoglobulin, bağışıklık sistemi hücrelerinde bulunan ve antikor işlevi gören bir protein sınıfıdır.

İkinci ekran görüntüsünde daha çok dizi vardır. Her satır farklı bir protein dizisidir, her sütun bir hizalanmış konumdur. Program sütunları renklendirir; bazı sütunlarda çoğunlukla aynı kalıntı bulunduğu renkten hemen görülür.

## 2. MSA ve Filogenetik Analiz

Hocaya göre MSA algoritmalarının çoğu filogeniye, yani filogenetik analize dayanır. Filogenetik analiz dersin ilerisinde ayrıntılı işlenecektir; biyoenformatikte en çok kullanılan iki algoritma ailesi ikili dizi hizalama ve filogenetik analizdir. Burada yalnız giriş yapılır, çünkü MSA algoritmaları ağaçları kullanır.

Slayttaki örnekte A, B, C ve D adlı dört kısa dizi bir MSA algoritmasıyla hizalanır ve hizalamadan bir ağaç üretilir. Ağacın dalları ve uzaklıkları vardır; bu, dizileri üretmiş olabilecek varsayımsal bir evrim ağacıdır. <!-- BELİRSİZ: dört dizinin harfleri altyazıda "NYLS, NKYLS, NFS, NFLS" gibi geçiyor; karede görülmedi. -->

Ardından yaşam ağacı gösterilir: bakteriler, arkeler ve ökaryotlar ile alt dalları. Hoca ağaçtaki "Fungi" dalını sorar.

**Soru:** Fungi nedir? **Cevap:** Bir öğrenci mantar olduğunu söyler; hoca ağaçtaki adların bazı mantarların bilimsel adları olduğunu onaylar.

## 3. MSA'ya Genel Bakış ve Yaklaşımlar

### 3.1 Genel akış

Hoca, algoritmaların çoğunun izlediği genel bir akış şeması gösterir. Önce üç ya da daha fazla dizi seçilir. Dizi protein dizisiyse dizilerin global hizalaması yapılır. Değilse DNA ya da cDNA olup olmadığına bakılır; cDNA ise proteine çevrilip çoklu hizalama yapılabilir. Değilse genomik dizi olup olmadığına, ardından gen yapısına ve RNA olup olmadığına bakılır; her durum farklı bir analiz yoluna gider. Hoca bu akışın oldukça karmaşık olduğunu, hesabın da karmaşık olduğunu belirtir. <!-- BELİRSİZ: akış şemasının dalları altyazıdan kısmen anlaşılıyor; karede görülmedi. -->

### 3.2 Dört yaklaşım

Literatürde çok sayıda MSA algoritması önerilmiştir; son on yılda düzinelerce program çıkmıştır ve slaytta bunları karşılaştıran bir makalenin bağlantısı verilir (ekrandan, 00:30:00). Hocaya göre 20'den fazla farklı algoritma vardır ve hepsini anlatmak dersin kapsamını aşar. Derste dört yaklaşım ele alınır:

- Kesin yöntemler (dinamik programlama): verilen diziler ve skorlama şeması için kuramsal olarak optimum hizalamayı verir, ama zaman ve bellek sınırları vardır.
- İlerlemeli (progressive) hizalama: optimum değil, yaklaşık bir yöntemdir.
- Yinelemeli (iterative) hizalama: ilerlemeliye benzer ama yaklaşımı biraz farklıdır.
- İstatistiksel modelleme yöntemleri.

## 4. Dinamik Programlama ile Çoklu Hizalama

### 4.1 İki diziden hatırlatma

DP daha önce çalışılmıştır ve kesin bir yöntemdir. Hocaya göre iki diziyle DP'nin kodlanması görece kolaydır: çekirdek program iç içe iki `for` döngüsünden ibarettir. Döngülerin içinde daha önce konuşulan değerlendirme ölçütleri hesaplanır ve DP matrisinin bütün hücreleri doldurulur. Geri izleme (traceback) biraz daha zordur: her hücrenin değeri bellekte tutulmalı ve o değerin nereden geldiği hatırlanmalıdır. Ancak böylece geri izlenip optimum hizalama bulunur.

### 4.2 Üç diziyle DP

Slayttaki örnek dizi üçlüsü VSNS, SNA ve AS'dir (ekrandan, 00:35:00). İki dizide hücre sayısı $(|s_1|+1)\times(|s_2|+1)$ olan iki boyutlu bir matris doldurulur. Hoca burada sınıfa sorar: üç dizide neyi düşünmek gerekir? İki dizide geometrik olarak bir kare vardır; üç dizide bu kare üç boyutlu bir küpe dönüşür. Slayttaki cümle de "iki dizide yaptığımız gibi iki boyutlu bir matris doldurmak yerine" diye başlar.

Küpte bir hücreye birden çok yoldan gelinir. Altyazıda sayılan olanaklar şunlardır: üç dizinin kalıntılarının üçü de hizalanır; ya da çiftlerden biri (A ile B, A ile C, B ile C) hizalanıp üçüncü dizide boşluk bulunur; ya da yalnız bir dizide kalıntı olup diğer ikisinde boşluk bulunur. <!-- BELİRSİZ: 00:35-00:39 arası altyazı ağır bozuk; olanakların tam listesi karede görülmedi. --> Hoca bunun çok karmaşık bir problem olduğunu söyler.

> **Ek bilgi (derste anlatılmadı):** Üç diziyle bir küp hücresine gelinen yön sayısı $2^3 - 1 = 7$'dir: her dizi için "kalıntı ya da boşluk" seçilir, hepsinin boşluk olduğu durum dışlanır. Genel olarak $k$ dizide bu sayı $2^k - 1$ olur.

### 4.3 $k$ diziyle DP ve karmaşıklık

Slayt şöyle kurar (ekrandan, 00:40:00): her dizinin uzunluğu $n$ kalıntı olsun. İki dizi varsa skorlama matrisini doldurmak için gereken karşılaştırma sayısı $n^2$'dir, çünkü matris iki boyutludur. Üç dizide $n^3$, dört dizide $n^4$, genel olarak $k$ dizide $n^k$ olur. Dizi sayısı arttıkça karşılaştırma sayısı üstel olarak büyür; diziler uzunsa yük daha da artar.

Hocanın sayısal örneği:

- Uzunluğu 300 olan iki dizi: $300^2 = 9 \times 10^4$ karşılaştırma.
- Uzunluğu 300 olan üç dizi: $300^3 = 2{,}7 \times 10^7$ karşılaştırma.
- Dört dizide $300^4 = 8{,}1 \times 10^9$ olur (ara adım eklendi; altyazıda bu değer bozuk).

<!-- BELİRSİZ: Altyazıda üç dizi için "2.75 × 10^7" geçiyor; 300^3 = 2,7 × 10^7'dir (python ile doğrulandı). Uzunluğu 1000 olan dizilerle verilen örnekte dizi sayısı anlaşılmıyor. -->

DP'de hiçbir değişiklik yapılmazsa yöntem az sayıda kısa dizi için bile pratik olmaz. Kuramsal olarak DP optimum çözümü verir, ama mevcut bilgisayar sistemleriyle uygulanması mümkün değildir. Hoca bu karmaşıklık konusunu tartışan bir makaleyi okumayı önerir. Ayrıca DP'nin bellek yoğun ("memory-hungry") bir algoritma olduğunu vurgular: iyi çalışır ama çok bellek ister.

## 5. Arama Uzayını Küçültme: Sınırlı DP ve MSA Programı

### 5.1 Carrillo ve Lipman

Zaman ve bellek gereksinimini azaltmak için yaklaşımlar önerilmiştir. Slayttaki ilk yaklaşım Carrillo ve Lipman'a aittir: çoklu dizi hizalama uzayı ikili hizalamalarla sınırlanır (ekrandan, 00:45:00). Bu, daha önce iki dizi için değinilen sınırlı (bounded) dinamik programlamanın çoklu karşılığıdır. Yöntem DP ile aynı mantığı kullanır, ama küpteki bütün hücreler yerine hizalamaların izdüşümleri (projeksiyonları) dikkate alınır. Bir şekil, üç boyutlu arama uzayının yüzeylere nasıl izdüşürüldüğünü gösterir: yüzeylerdeki sınırlar sayesinde aranacak hacim küçülür, bu da hesaplama süresini azaltır.

Hocanın anlattığı fikir şöyledir: optimum MSA, $k$ dizinin her çifti üzerinde de bir hizalama dayatır. Her çift için bulunan hizalama, MSA'nın $k$ boyutlu küp içindeki yerine sınır koyabilir. Adımlar:

1. Diziler için ikili hizalamalar bulunur; bu görece kolay ve hesaplama açısından uygulanabilirdir.
2. Diziler için bir filogenetik ağaç tahmin edilerek bir deneme MSA'sı üretilir.
3. Diziler ağaçtaki ilişki sırasına göre çoklu hizalanır.

Bu sezgisel bir yaklaşımdır; sonuç optimum olmayabilir. Ama deneme hizalaması, optimum hizalamaların bulunma olasılığının yüksek olduğu hacme bir sınır koyar.

### 5.2 MSA programı

Slayta göre MSA adlı program 1989'da Lipman tarafından geliştirilmiştir ve genişletilmiş dinamik programlama kullanır (ekrandan, 00:50:00). MSA, kafes (lattice) içindeki çoklu hizalama skorunu, çoklu hizalamadaki ilgili ikili hizalamaların skorlarını toplayarak hesaplar. Bu toplama yöntemi bir sonraki bölümdeki çiftlerin toplamıdır.

> **Ders sonrası not:** Altyazıda geliştirme yılı "1939" diye geçiyor; slayttaki doğru değer 1989'dur.

## 6. Çiftlerin Toplamı Yöntemi

Çiftlerin toplamı (sum of pairs, SP) yöntemi çok kullanılır: çoklu hizalamanın bir sütunundaki bütün olası kalıntı çiftlerinin skorları toplanır. Dört dizide her sütun için 6 çift vardır: 1-2, 1-3, 1-4, 2-3, 2-4, 3-4.

### 6.1 Örnek: dört dizi, PAM250

Slayttaki hizalama (ekrandan, 00:55:00):

```text
E C S Q   (1)
S N S G   (2)
S W K N   (3)
S C S N   (4)
```

Skorlama matrisi PAM250'dir. Hoca her çifti tablodan okur; örneğin E-S kesişiminde 0, C-N kesişiminde −4 bulunur. Sütun sütun sonuç:

| Çift | Sütun 1 | Skor | Sütun 2 | Skor | Sütun 3 | Skor | Sütun 4 | Skor |
|---|---|---|---|---|---|---|---|---|
| 1-2 | E-S | 0 | C-N | −4 | S-S | 2 | Q-G | −1 |
| 1-3 | E-S | 0 | C-W | −8 | S-K | 0 | Q-N | 1 |
| 1-4 | E-S | 0 | C-C | 12 | S-S | 2 | Q-N | 1 |
| 2-3 | S-S | 2 | N-W | −4 | S-K | 0 | G-N | 0 |
| 2-4 | S-S | 2 | N-C | −4 | S-S | 2 | G-N | 0 |
| 3-4 | S-S | 2 | W-C | −8 | K-S | 0 | N-N | 2 |
| Toplam | | 6 | | −16 | | 6 | | 3 |

Hizalamanın SP skoru sütun toplamlarının toplamıdır: $6 + (-16) + 6 + 3 = -1$ (python ile doğrulandı).

> **Ek bilgi (derste anlatılmadı):** $k$ dizili bir hizalamada her sütun için $\binom{k}{2} = k(k-1)/2$ çift skoru toplanır. Dört dizide bu $4\cdot3/2 = 6$'dır.

### 6.2 SP yönteminin sorunu ve ağırlıklar

Bu yaklaşımın da sorunları vardır: birbirine çok yakın diziler yüksek skorlar üretir ve toplamda gereğinden fazla ağırlık taşır. MSA programı bunu her dizi çiftine bir ağırlık atayarak aşar; ağırlıklar dizilerden tahmin edilen ağaca dayanır. Hocanın sıraladığı adımlar şöyledir: bütün ikili hizalama skorları hesaplanır; skorlarla ağaç tahmin edilir; ağaçtan çift ağırlıkları hesaplanır; ağaca dayalı sezgisel bir MSA üretilir; her dizi çifti için en büyük ağırlık hesaplanır ve optimum hizalamayı elde etmek için incelenmesi gereken uzay belirlenir; sonra optimum hizalama yapılır ve sonuç kaydedilir. MSA programının boyut sınırı vardır, yani çok sayıda diziyle kullanılamaz. <!-- BELİRSİZ: adımların bir kısmı altyazıda bozuk; slayt karesi yok. -->

## 7. İlerlemeli Hizalama

### 7.1 Fikir

İlerlemeli hizalama en yakın akraba dizilerin hizalanmasıyla başlar, sonra giderek daha uzak diziler eklenir. Bu yaklaşımı kullanan birden çok algoritma vardır. Çalışma biçimleri şöyledir: önce en yakın diziler dinamik programlamayla hizalanır, ardından daha uzak diziler ya da dizi grupları bu ilk hizalamaya eklenir. Sıra, diziler için kurulan bir filogenetik (kılavuz) ağaçtan gelir: diziler ağaçtaki ilişki sırasıyla hizalanır, en yakın dizilerden başlanıp en uzaklara doğru ilerlenir. PileUp ve ClustalW bu yaklaşımı kullanır.

### 7.2 Akış şeması

Slayttaki şema (ekrandan, 01:00:00) şu adımları gösterir:

```text
1. Bütün dizi çiftleri ikili hizalanır: Skor 1-2, Skor 1-3, ..., Skor 4-5
2. Skorlar 5×5 benzerlik matrisine yazılır (simetrik, üçgen kısım yeterli)
3. Skorlar uzaklıklara çevrilir
4. Uzaklıklardan kılavuz ağaç kurulur
5. Ağaca göre çoklu hizalama yapılır
```

Hoca ağaçtan hizalamanın nasıl ilerlediğini şöyle anlatır: önce en benzer iki dizi (örneğin 1 ve 2) hizalanır, sonra başka bir benzer çift hizalanır; ardından bu gruplar birbirine hizalanır ve en sonunda bütün gruplar tek hizalamada birleşir. İstenirse bu süreç yinelenebilir.

### 7.3 ClustalW

ClustalW'da ilk ikili hizalamalar dinamik programlamayla hesaplanır. Hizalamalardan dizi uzaklıkları elde edilir ve bunlardan kılavuz ağaç kurulur. Hizalamalar, kökten uzaklığa dayanan ağırlıklarla ağırlıklandırılır; diziler mevcut bir profile ilerlemeli olarak eklenir. Hoca bu programların iç yapısını tam olarak geliştiricilerinin bildiğini, ama hepsinin ilerlemeli hizalama mantığını kullandığını söyler. Yöntem sezgisel olduğu için optimum değildir; hocaya göre öğrenciler kendi algoritmalarını da geliştirebilir. <!-- BELİRSİZ: ClustalW'da uzaklığın nasıl hesaplandığı (eşleşmeyen konum sayısının toplam konuma bölünmesi gibi) altyazıda bozuk geçiyor. -->

### 7.4 Ağaçtan dizi ağırlıkları (ClustalW örneği)

Slayttaki örnek (ekrandan, 01:05:00) iki bölümdür.

**A. Dizi ağırlıklarının hesabı.** Ağacın kökünden iki dal çıkar. Birinci dal 0,3 uzunluğundadır ve bir iç düğüme gider; bu düğümden A'ya 0,2, B'ye 0,1 uzunlukta dallar çıkar. İkinci dal doğrudan C'ye gider ve uzunluğu 0,5'tir. A ve B bir küme oluşturur. Bir yaprağın ağırlık çarpanı, kendi dalının uzunluğu ile paylaştığı dalların uzunluğunun o dalı paylaşan dizi sayısına bölümünün toplamıdır. 0,3'lük dal A ve B arasında paylaşıldığı için 2'ye bölünür:

$$w_A = 0{,}2 + \frac{0{,}3}{2} = 0{,}35, \qquad w_B = 0{,}1 + \frac{0{,}3}{2} = 0{,}25, \qquad w_C = 0{,}5$$

**B. Ağırlıkların kullanımı.** Hizalama 1'in bir sütununda A dizisinde (ağırlık $a$) K, B dizisinde (ağırlık $b$) I vardır. Hizalama 2'nin bir sütununda C dizisinde (ağırlık $c$) L, D dizisinde (ağırlık $d$) V vardır. Bu iki sütunu MSA'da eşleştirmenin skoru:

$$\text{skor} = \frac{a c\, s(K,L) + a d\, s(K,V) + b c\, s(I,L) + b d\, s(I,V)}{4}$$

Hoca önemli noktanın bu değerleri hesaplayabilmek olduğunu söyler.

### 7.5 PileUp

PileUp, Genetics Computer Group (GCG) paketindeki bir MSA programıdır. Diziler önce ikili olarak dinamik programlamayla hizalanır. Skorlar, aritmetik ortalamalı ağırlıksız çift grup yöntemiyle (UPGMA) bir ağaç üretmek için kullanılır; UPGMA filogenetik ağaçlar konusunda ayrıntılı işlenecektir. Elde edilen ağaç en yakın dizilerin ve dizi gruplarının hizalanmasına rehberlik eder. PileUp da ClustalW gibi ilerlemeli hizalamaya dayanır.

> **Hocanın vurgusu:** Kılavuz ağaç bir evrim ağacı değildir; yalnız hizalamaya yol gösteren bir rehberdir.

### 7.6 İlerlemeli yaklaşımın zayıf yanı

Her ilerlemeli yöntem ilk ikili hizalamalara bağımlıdır: sonucun kalitesi bu ilk hizalamaların ne kadar iyi olduğuna dayanır. Diziler benzerse bu sorun yaratmaz; benzer değillerse ilk hizalamadaki hatalar sonraki adımlara taşınır. Ayrıca dizilere uygun skorlama matrisleri ve boşluk cezaları seçilmelidir.

## 8. Yinelemeli Yöntemler ve Diğer Optimizasyon Yaklaşımları

### 8.1 Yinelemeli yöntem ile ilerlemeli yöntemin farkı

Yinelemeli hizalama yöntemleri dizilerin bir başlangıç hizalamasıyla başlar (ekrandan, 01:10:00). Hoca farkı on dizi üzerinden anlatır. İlerlemeli yöntemde önce en benzer iki ya da üç dizi hizalanır, sonra diğerleri adım adım eklenir; sonunda on dizinin hizalaması elde edilir. Yinelemeli yöntemde ise on dizinin tamamı baştan bir hizalamaya konur; sonraki adımlarda bu hizalama yinelemeli olarak iyileştirilir ve bu işlem optimum bir hizalamaya ulaşmak için birçok kez tekrarlanır. Bir durma ölçütü vardır; ölçüt sağlanınca hizalama sona erer. Amaç hizalamanın global skorunu artırmaktır: her hizalamanın bir global skoru vardır ve yeni hizalama bu skoru iyileştirmelidir. Hizalama seçimi yine filogenetik bilgiye dayanır.

### 8.2 Programlar

Yinelemeli yaklaşımı kullanan programlardan bazıları MultAlin ve PRRP'dir. <!-- BELİRSİZ: altyazıda başka program adları da sayılıyor ("profile-based, randomized, iterative refinement" gibi); tam adlar anlaşılmıyor. --> Yöntemleri farklı olabilir ama yaklaşım yinelemelidir.

- MultAlin: ikili skorlar yeniden hesaplanır, ağaç yeniden kurulur ve hizalama iyileştirilir; her turda bu üç adım tekrarlanır.
- PRRP: ilk ikili hizalama ağacı tahmin eder, ağaç ağırlıkları üretir (ekrandan, 01:15:00); ardından ağırlıklarla hizalama iyileştirilir ve bu döngü hizalama değişmeyene kadar sürer.

### 8.3 Genetik algoritma

Hocaya göre MSA'da genetik algoritma gibi optimizasyon algoritmaları da kullanılabilir. Altyazının bu kısmı büyük ölçüde bozuktur; slaytta mutasyon örneği vardır (ekrandan, 01:20:00): soldaki dört satırlık boşluksuz diziler (XXXXXXXX), sağda boşluklar eklenmiş biçimlere dönüşür:

```text
XXXXXXXX   ->   XXX---XXX--XX
XXXXXXXX   ->   XXX---XXX--XX
XXXXXXXX   ->   X--XXX---XXXX
XXXXXXXX   ->   X--XXX---XXXX
```

Anlatılan adımlar şunlardır: başlangıç hizalamalarından bir popülasyon kurulur; mutasyonlarla boşluklar eklenir ya da kaydırılır; iki ebeveynin birleştirilmesiyle (recombination) yeni nesil üretilir; yeni nesil değerlendirilir ve bu adımlar yüz ya da bin kez tekrarlanır. En iyi skorlu hizalama alınır. Bütün süreç her seferinde farklı bir başlangıç hizalamasıyla birkaç kez yinelenir. <!-- BELİRSİZ: 01:16-01:20 arası altyazı ağır bozuk; ilk adımların ayrıntısı karede görülmedi. -->

### 8.4 Benzetimli tavlama

Genetik algoritma yerine başka optimizasyon algoritmaları da kullanılabilir; hoca bunlardan birinin benzetimli tavlama (simulated annealing) olduğunu söyler. Sezgisel bir başlangıç çoklu hizalamasıyla başlanır; olasılıksal modellerle hizalamada değişiklikler önerilir ve hizalama skorunu artıranlar alınır. Yaklaşımın zayıf yanı, globale göre optimum hizalama yerine yalnız yerel optimuma takılabilmesidir; yöntem yerel minimumlardan kaçınmaya çalışarak optimum hizalamayı arar.

### 8.5 Grup ve ağaç yaklaşımları

Grup yaklaşımlarında diziler benzer gruplara ayrılarak hizalanır, her grubun uzlaşı (consensus) dizisi oluşturulur ve gruplar arası hizalamalar yapılır. Ağaç yaklaşımında önce bir ağaç kurulur; en yakın iki dizi hizalanır; bunların uzlaşısı sıradaki en iyi dizi ya da dizi grubuyla hizalanır ve bütün diziler hizalanana kadar devam edilir. Hoca slayttaki ağaçta önce en benzer dizilerin, sonra grupların, en sonunda tüm grupların birleştiğini gösterir.

## 9. Derste Çözülen Örnekler

Aradan sonra hoca, global MSA konusunu bitirip örneklere geçer.

### 9.1 Örnek 8: genetik uzaklık matrisi ve ağaç

Soru, hizalanmış dört dizi için bir genetik uzaklık matrisi kurmayı, sonra bu matristen genler arasındaki filogenetik ilişkiyi çıkarmayı ister (ekrandan, 01:50:00). Hizalama:

```text
(1) H Y Y - A U G W V M L L
(2) H A Y A A U G W U M L M
(3) H U - - A G W W U M A V
(4) A V Y - V V A W W L - A
```

Hoca burada bir algoritma kullanmadığını, dört dizide ağacın gözle çıkarılabileceğini söyler; çok daha fazla dizi olsaydı uygun bir algoritma gerekirdi.

**Uzaklığın tanımı.** İki dizi arasındaki genetik uzaklık şöyle bulunur: hiçbirinde boşluk olmayan ve iki harfin farklı olduğu hizalı çiftler sayılır; bu sayı, hiçbirinde boşluk olmayan hizalı çiftlerin sayısına bölünür. Hoca bunun uzunlukla normalize edilmiş Hamming uzaklığı olduğunu söyler.

**Hesap.** Dizi 1 ve 2'de boşluksuz 11 çift vardır; farklı olanlar Y-A, V-U ve L-M'dir (slaytta kırmızıyla işaretli). Uzaklık $3/11 \approx 0{,}27$. Diğer çiftler aynı biçimde hesaplanır:

| Çift | Farklı | Boşluksuz çift | Uzaklık |
|---|---|---|---|
| 1-2 | 3 | 11 | 0,27 |
| 1-3 | 6 | 10 | 0,6 |
| 1-4 | 8 | 10 | 0,8 |
| 2-3 | 5 | 10 | 0,5 |
| 2-4 | 8 | 10 | 0,8 |
| 3-4 | 8 | 9 | 0,89 |

Sayımlar python ile doğrulandı. Hoca 3-4 uzaklığını yuvarlayarak 0,9 diye okur.

**Ağaç.** Hoca sınıfa en yakın iki diziyi sorar. Uzaklığın en küçük olduğu çift en benzer çifttir, yani daha az değişiklik geçirmiştir: 1 ve 2. Sonra 3 bu ikiliye en yakın dizidir, 4 en uzaktır. Böylece ağaç şöyle çizilir (ekrandan, 01:55:00):

```text
        +--------- (1)
     +--+
     |  +--------- (2)
  +--+
  |  +------------ (3)
--+
  +--------------- (4)
```

Hoca, ilerlemeli ve yinelemeli algoritmaların temel adımlarının bu olduğunu vurgular: önce ikili skorlar hesaplanır, onlardan bir ağaç kurulur.

### 9.2 Örnek 9: ağırlık çarpanları ve hizalama sırası

Bu örnekte beş genli bir filogenetik ağaç verilir; (a) şıkkında genlerin ağırlık çarpanları, (b) şıkkında ağacın dayattığı hizalama sırası istenir. Ağırlık hesabı için yine aynı formül kullanılır: yaprağın kendi dalı, üstündeki paylaşılan dallar o dalı paylaşan gen sayısına bölünerek eklenir. Altyazıda Gen 1 için toplam "$0{,}35 + 0{,}35/2 + 0{,}19/4$" biçiminde okunur. <!-- BELİRSİZ: ağacın dal uzunlukları ve beş genin ağırlıkları karede görülmedi; altyazıdaki değerler bozuk olabilir. -->

> **Hocanın vurgusu:** Ağırlık çarpanının formülünü ve adımlarını hatırlamanız gerekir.

(b) şıkkının çözümü (ekrandan, 02:00:00): ağaç sağdan sola izlenir. Ağacın iki parçayı birleştirdiği her nokta, o iki parçanın (dizi ya da hizalama) hizalanması gerektiğini gösterir.

1. Sağdan sola ilk birleşmeler geçilince iki çift birleşir: Gen1 ile Gen2 hizalanır (A1), ayrıca Gen3 ile Gen4 hizalanır (A2).
2. İkinci birleşmede Gen1-Gen4 dizileri bir araya gelir. Diziler zaten ikili hizalandığı için bu aşamada A1 ile A2 hizalanır; sonuca MS1 denir.
3. Son birleşmede Gen5'ten gelen yol Gen1-Gen4'ten gelen yolla buluşur; MS1, tek dizi olan Gen5 ile hizalanır ve aranan MSA elde edilir.

### 9.3 Örnek 10: kümeleme ile ağaç kurma

Son örnek bir kümeleme örneğidir. Örnek 8'de ağaç gözle kurulmuştu; bilgisayar ise bunu kümelemeyle yapar. Uzaklık ölçüsü olarak yine farklı harf sayısı (Hamming uzaklığı) kullanılır. Dört DNA dizisi: ATCC, ATGC, TTCG, TCGG.

**Uzaklık matrisi** (ekrandan, 02:05:00). Satırlarda ve sütunlarda aynı diziler bulunur; bir dizinin kendisiyle uzaklığı 0'dır. Örneğin ATCC ile ATGC karşılaştırılınca A-A, T-T eşleşir, C-G eşleşmez, C-C eşleşir; uzaklık 1'dir.

| | ATCC | ATGC | TTCG | TCGG |
|---|---|---|---|---|
| ATCC | 0 | 1 | 2 | 4 |
| ATGC | 1 | 0 | 3 | 3 |
| TTCG | 2 | 3 | 0 | 2 |
| TCGG | 4 | 3 | 2 | 0 |

Matris simetriktir, yarısı yeterlidir. Matris normalize edilmemiştir; dizi uzunluğu 4'e bölünerek normalize edilebilirdi (örneğin 1 → 0,25, 2 → 0,5, 4 → 1).

**Adım 1.** Sıfır dışındaki en küçük değer 1'dir ve ATCC ile ATGC'ye karşılık gelir. İlk küme {ATCC, ATGC} olur.

**Adım 2.** Küçültülmüş matris kurulur. Kümenin diğer dizilere uzaklığı, kümedeki dizilerin uzaklıklarının basit ortalamasıdır:

- {ATCC, ATGC} ile TTCG: $(2 + 3)/2 = 2{,}5$
- {ATCC, ATGC} ile TCGG: $(4 + 3)/2 = 3{,}5$
- TTCG ile TCGG: 2

**Adım 3.** Küçültülmüş matristeki en küçük değer 2'dir; ikinci küme {TTCG, TCGG} olur.

**Adım 4.** İki küme birleştirilir ve ağaç elde edilir (ekrandan, 02:10:00). Slayttaki ağaçta ATCC ve ATGC'nin dalları 0,5, TTCG ve TCGG'nin dalları 1, iki kümeden köke giden dallar 1,5'tir.

**Ağırlıklar.** Hoca ağırlıkları aynı formülle verir: ATCC ve ATGC için $0{,}5 + 1{,}5/2 = 1{,}25$, TTCG ve TCGG için $1 + 1{,}5/2 = 1{,}75$ (ara adım eklendi: toplamlar hesaplandı).

> **Ders sonrası not:** İki küme arasındaki ortalama uzaklık $(2 + 4 + 3 + 3)/4 = 3$'tür, dolayısıyla kök yüksekliği $3/2 = 1{,}5$ olur. Standart UPGMA'da yapraklardan köke uzaklık her yerde 1,5 olacağı için kümelerden köke giden dallar büyük olasılıkla 1,0 ({ATCC, ATGC} için) ve 0,5 ({TTCG, TCGG} için) olmalıdır; slayttaki 1,5 değerleri büyük olasılıkla kök yüksekliğini gösterir. Bu durumda ağırlıklar da değişir.

Hoca bu basit kümeleme yaklaşımına ağaç kurmanın hesaplamalı yolu olarak değinir ve kümeleme konusuna ileride zaman kalırsa döneceğini söyler. <!-- BELİRSİZ: hocanın yönteme verdiği ad altyazıda bozuk ("alveolar clustering"); büyük olasılıkla UPGMA ya da hiyerarşik kümelemedir. -->

## 10. Yerel Çoklu Dizi Hizalama

Global MSA'dan sonra yerel çoklu dizi hizalamaya geçilir. Burada ilgi global hizalamada değil, örneğin korunmuş belirli bölgelerdeki yerel hizalamalardadır. Yerel hizalamalar önemlidir: bir genin yukarı akış (upstream) bölgesindeki genomik DNA'da, transkripsiyon faktörlerinin farklı türlerde o gene ait DNA'ya bağlandığı diziler bulunabilir. Bir gen ailesinin yukarı akış bölgelerinde bir sinyal olup olmadığı merak ediliyorsa, bütün genomik DNA'yı hizalamaya çalışmak yerine yalnız korunmuş bölgeyi bulmak önemlidir. Protein dizilerinin yerel hizalamaları da başka, ilişkisiz proteinlerde bulunan korunmuş domainler hakkında bilgi verir.

Yerel hizalamada üç yaklaşım ele alınır: profil analizi, blok analizi ve istatistiksel yöntemler. Hoca buradaki yaklaşımların da sezgisel olduğunu, çok ayrıntıya girmeyeceğini söyler.

## 11. Profil Analizi

### 11.1 Profilin kurulması

Profiller şöyle oluşturulur: önce diziler çoklu hizalanır, en çok korunmuş bölgeler belirlenir, sonra bu bölgelerin hizalaması için bir skorlama matrisi kurulur. Profilde her kalıntı için bir sütun ve ekleme/silme için sütunlar bulunur; satırlar korunmuş bölgedeki her konuma karşılık gelir. Yani profil bir MSA'yı bir skorlama matrisiyle tanımlar.

Slayttaki örnek matriste (ekrandan, 02:15:00) satırlar hizalamanın konumlarıdır (1. konumda WGVL, 2. konumda LLSP, 3. konumda VVVV gibi sütun içerikleri) ve her satırda o konumun uzlaşı kalıntısı ile 20 amino asidin (A, C, D, E, ..., W) skorları yazılıdır. Örneğin bütün dizilerde V bulunan üçüncü konumda V'nin skoru yüksektir (15); bütün dizilerde G bulunan altıncı konumda G'nin skoru yüksektir (15).

Profil bir kez kurulunca hedef dizilerde ya da veritabanında profile uyan olası eşleşmeleri aramak için kullanılır: dizinin her konumu profildeki ilgili satırla skorlanır.

### 11.2 Profilin zayıf yanları

Profil yalnız eğitim kümesindeki çeşitlilik kadar temsil edicidir; bu yüzden eğitim verisine doğru bir yanlılık taşır. Eğitim kümesi doğru kurulmazsa profil de yanıltıcı olur.

### 11.3 Profil değerlerinin hesabı

Profilde her hücre bir log-odds skorudur: bir konumda belirli bir kalıntıyı bulmanın log-odds skoru. Boşluk açma ve uzatma için ek cezalar da profile hesaplanmış olarak konur. Bazı yöntemler dizi ağırlıklarını da kullanır; ağırlıkların nasıl bulunduğu daha önce gösterilmiştir. Bir yöntem, sütundaki kalıntı oranını kullanarak uzlaşı kalıntısının o konumdaki belirli kalıntıyla eşleşme skorunu ağırlıklandırır.

### 11.4 Entropi tabanlı evrimsel profil

Diğer yöntem entropi kavramını kullanır. Bu yöntem, bir evrim modeline göre beklenen çeşitlilik verildiğinde sütunun gözlenen çeşitliliğini hesaplar. Hoca entropinin bir bilgi ve belirsizlik ölçüsü olduğunu hatırlatır: entropi sıfırsa hiç belirsizlik yoktur; entropi yükseldikçe belirsizlik ve rastgelelik artar. Dolayısıyla $H$ ne kadar küçükse sütun o kadar korunmuştur; diziler tamamen aynıysa $H$ sıfırdır.

Tek bir sütun için entropi $H$ bir formülle tanımlanır. Formülde $a$ kalıntıları dolaşır: amino asit dizilerinde 20, DNA'da 4 farklı kalıntı vardır. $f_a$, $a$ kalıntısının sütundaki gözlenen frekansı; $p_a$ ise aynı sütunda $a$'nın beklenen frekansıdır (olasılığı).

<!-- BELİRSİZ: H'nin formülü karede görülmedi; altyazı yalnız f_a (gözlenen) ve p_a (beklenen) tanımlarını veriyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu tanıma uyan ifade büyük olasılıkla göreli entropidir: $H = \sum_a f_a \ln (f_a / p_a)$. Bu değer gözlenen dağılım beklenen dağılıma eşit olduğunda en küçük (sıfır) olur; bu nedenle aşağıdaki "en küçük $H$'yi veren uzaklık" seçimiyle tutarlıdır.

Slayta göre (ekrandan, 02:20:00) $H$, 20 olası ata amino asidin her biri ve çok sayıda evrimsel uzaklık (PAM1, PAM2, PAM4, ...) için hesaplanır. Her sütun-olası ata birleşimi için $H$'yi en küçük yapan uzaklık, o atadan sütun çeşitliliğini üreten uzaklığın en iyi tahminidir. Hocanın özetiyle mantık basittir: $H$ büyükse belirsizlik fazla, benzerlik azdır. Bu analiz, 20 olası amino asit olduğu için 20 olası model verir.

Evrimsel profilin sonraki adımı, her modelin sütunu ne ölçüde açıkladığını belirler. Bunun için her amino asit modeline bir olasılık hesaplanır: beklenen amino asit frekanslarının, MSA sütununda her amino asit için gözlenen oran kadar üssünün çarpımı alınır. Bu, sütuna yol açabilecek 20 olası dağılımın her biri için hesaplanır ve ağırlık olarak kullanılır. <!-- BELİRSİZ: 02:20-02:23 arası altyazı tekrarlı ve bozuk; ağırlık formülü karede görülmedi. -->

Hoca başka bir ölçü olarak, sütundaki gözlenen frekans oranının her konum için hesaplandığı ve hizalamadaki bilgi miktarının bit cinsinden verildiği bir yöntemden de söz eder. Bu tür bir profille herhangi bir dizi motif içerip içermediği için taranabilir; profiller blok skorlarını da gösterebilir.

## 12. Blok Analizi

### 12.1 Blok nedir?

Bloklar profillere benzer: ikisi de MSA içindeki korunmuş bölgeleri temsil eder. Fark şudur: bloklarda ekleme/silme (indel) yoktur; her sütun yalnız eşleşmeleri ve uyuşmazlıkları içerir. Bloklar ya çoklu dizi hizalama yapılarak ya da veritabanında aynı uzunlukta benzer diziler aranarak belirlenir; genellikle çoklu hizalamayla belirlenir. Önce boşluksuz bölgeler bulunur, sonra bunlar algoritmalarla bloklara ayrılır; hoca bu algoritmaların da sezgisel olduğunu söyler.

En benzer dizileri bulmak için istatistiksel yaklaşımlar da önerilmiştir; slayt bunlardan beklenti-maksimizasyon algoritmalarını ve Gibbs örnekleyiciyi sayar (ekrandan, 02:25:00). Bir blok kümesi bir kez belirlenince, blok hizalamasındaki bilgi bir dizi profili olarak gösterilebilir. Global bir hizalama genellikle diziler arasında hizalanmış boşluksuz bölgeler içerir; bu bölgeler çıkarılarak bloklar üretilebilir. Bunu yapan programlar arasında Blocks ve eMOTIF anılır; hoca birinin Stanford Üniversitesi'nden olduğunu söyler. Bu algoritmaların ayrıntısı da geliştiricilerinde kalır, tamamen açık değildir.

### 12.2 Örnek: protein kinaz dizileri

Hoca bir örnek gösterir: her biri yaklaşık 75 kalıntı uzunluğunda bir grup protein kinaz dizisi. Kinaz, hücredeki başka proteinlere fosfat grupları ekleyerek onları değiştiren bir enzimdir. Diziler önce global olarak çoklu hizalanır (örnekte bir hizalama programıyla, gösterim için BoxShade kullanılmıştır). Ardından bir blok belirleme programı bu hizalamada boşluk içermeyen blokları bulur. Örnekte iki blok elde edilir. <!-- BELİRSİZ: dizi sayısı altyazıda "10" ve "9" arasında karışık; program adları ve bloklar karede görülmedi. -->

## 13. Beklenti-Maksimizasyon (EM) Algoritması

### 13.1 Genel tanım

Motif bulmada yaygın kullanılan istatistiksel yöntemler beklenti-maksimizasyon (EM) ve Gibbs örneklemedir; derste EM ayrıntılı anlatılır. Slayta göre EM, hem hizalanmamış proteinlerde korunmuş domainleri hem de hizalanmamış DNA dizilerinde, boşluk içerebilen protein bağlanma yerlerini bulmak için kullanılmıştır (ekrandan, 02:30:00).

Başlangıç noktası, ortak ama kolayca görülemeyen bir dizi örüntüsü taşıdığı düşünülen bir dizi kümesidir. Her dizide ilgilenilen yerin konumu ve boyutu için bir ilk tahmin yapılır ve bu ilk yerler hizalanır. Motifin yaklaşık uzunluğu verilmelidir; motif yerleri her dizide rastgele atanır.

### 13.2 İki adım

- **Beklenti (E) adımı:** Hizalanan yerlerin dışında kalan kalıntılardan arka plan frekansları, yerlerin içindeki kalıntılardan her motif konumunun kalıntı frekansları hesaplanır. Bu bilgiyle, dizilerin herhangi bir konumunda yeri bulma olasılığı hesaplanır.
- **Maksimizasyon (M) adımı:** E adımında bulunan sayımlar, her dizide E adımında hesaplanan motif örüntüsüne en iyi uyan yeri bulmak için kullanılır. Bu her dizi için yapılır. Yeni motif yerleri bulununca E adımı tekrarlanır; döngü çözüm yakınsayana kadar sürer.

> **Hocanın vurgusu:** İstatistiksel veri analizindeki beklenti-maksimizasyon gibi algoritmalar çoğunlukla sayısal değerlerle çalışır. Bizim verimiz kategoriktir (amino asit ya da nükleotit harfleri). Kategorik veriyi sayısal değerlere çevirmek için frekanslar yaygın olarak kullanılır; burada yapılan da budur.

### 13.3 Örnek: başlangıç hizalaması

Slaytta 29 DNA dizisi vardır ve her dizide 6 uzunluklu bir motif için rastgele bir başlangıç yeri kırmızıyla işaretlenmiştir (ekrandan, 02:35:00). Örneğin birinci dizide ATTTAT, ikincide GCCGCC, üçüncüde CAGTCA başlangıç yeri olarak seçilmiştir. Bu yerel bir hizalamadır: yalnız işaretli parçalar alt alta hizalanır.

### 13.4 Örnek: frekanslar

Hizalamadan her kalıntının her konumda görülme sayısı hesaplanır: birinci konumdaki A sayısı, G sayısı vb. Motif 6 uzunlukta olduğundan yedi frekans kümesi gerekir: motifin her konumu için bir tane ve bir arka plan frekansı. Arka plan frekansı, motifte bulunmayan kalıntıların frekansıdır. Sayımlar gözlenen frekanslara şöyle çevrilir:

- Arka plan (sütun 0) için $a$ nükleotidinin frekansı = sütun 0'daki $a$ sayısı / sütun 0'daki bütün nükleotidlerin sayısı.
- Sütun $c$'de $a$'nın frekansı = sütun $c$'deki $a$ sayısı / sütun $c$'deki bütün nükleotidlerin sayısı.

Slayttaki gözlenen frekans tablosu (ekrandan, 02:40:00):

| Nükleotit | 0 (arka plan) | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| A | 0,267 | 0,209 | 0,414 | 0,209 | 0,209 | 0,379 | 0,241 |
| C | 0,267 | 0,276 | 0,103 | 0,172 | 0,241 | 0,241 | 0,241 |
| G | 0,216 | 0,310 | 0,276 | 0,345 | 0,241 | 0,172 | 0,276 |
| T | 0,250 | 0,209 | 0,209 | 0,276 | 0,310 | 0,209 | 0,241 |

Motif sütunlarındaki değerlerin çoğu 29'a bölünmüş sayımlardır (örneğin $12/29 \approx 0{,}414$, $9/29 \approx 0{,}310$).

### 13.5 Sahte sayımlar

Sayımlarda sıfır varsa istenmeyen sonuçlar ortaya çıkar; sıfır sayım sorununu ve verinin aşırı eğitilmesini (over-training) önlemek için gözlenen sayımlara sahte sayımlar (pseudo-counts) eklenir. Örneğin sütun $c$'de $a$ nükleotidinin frekansı şöyle hesaplanabilir:

$$q_{c,a} = \frac{n_{c,a} + b_{c,a}}{N_c + B_c}$$

Burada $q_{c,a}$ sütun $c$'de $a$'nın olasılığı, $n_{c,a}$ sütun $c$'deki $a$ sayısı, $b_{c,a}$ sütun $c$'de $a$ için sahte sayım, $N_c$ sütun $c$'deki toplam sayım, $B_c$ sütun $c$'deki toplam sahte sayımdır. Sahte sayım seçimi keyfidir: bütün nükleotidlerin eşit olasılıklı olduğu varsayılıp $B_c = 1$ seçilirse her nükleotidin sahte sayımı $1/4$ olur.

> **Hocanın vurgusu:** Sonraki tabloda farklı bir sahte sayım şeması kullanılmıştır; hoca bu tablonun hangi şemayla hesaplandığını çıkaramadığını, tablonun bir program çıktısından alındığını açıkça söyler. Bu tabloya bakıp hesabı çıkaramazsanız kafanız karışmasın.

### 13.6 Örnek: bir yerin skoru

Beklenti adımında motif için kalıntı frekansları motif yerinin bileşimini kestirmek için kullanılır. Her dizide olası her motif konumu, o dizideki en olası yeri bulmak için değerlendirilir. Birinci dizide 41 kalıntı vardır; 6 uzunluklu bir motif için $41 - 6 + 1 = 36$ olası yer vardır. Motif dizinin başından başlayarak birer kaydırılır ve 36 skor hesaplanır.

Sekizinci yer CAGTTA olsun (ekrandan, 02:45:00). Skor için sahte sayımlı gözlenen frekans tablosu kullanılır:

| Nükleotit | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| A | 0,267 | 0,256 | 0,296 | 0,256 | 0,256 | 0,289 | 0,263 |
| C | 0,267 | 0,263 | 0,230 | 0,243 | 0,256 | 0,256 | 0,256 |
| G | 0,216 | 0,240 | 0,233 | 0,246 | 0,226 | 0,213 | 0,233 |
| T | 0,250 | 0,241 | 0,241 | 0,254 | 0,261 | 0,241 | 0,248 |

Konumlara göre kalıntılar C (1), A (2), G (3), T (4), T (5), A (6)'dır. Her olasılık tablodan okunup çarpılır:

$$S_{CAGTTA} = 0{,}263 \times 0{,}296 \times 0{,}246 \times 0{,}261 \times 0{,}241 \times 0{,}263 \approx 0{,}000317$$

Altyazıda bu skorun 1,23 ile ilişkilendirildiği geçer. Aynı yerin arka plan frekanslarıyla olasılığı $0{,}267 \times 0{,}267 \times 0{,}216 \times 0{,}250 \times 0{,}250 \times 0{,}267 \approx 0{,}000257$'dir ve oran $0{,}000317 / 0{,}000257 \approx 1{,}23$'tür (ara adım eklendi; python ile doğrulandı). Yani bu yerin motif modeline göre olasılığı arka plana göre yaklaşık 1,23 kat fazladır. Aynı hesap dizideki her yer için yapılır; en yüksek skoru veren yer maksimizasyon adımında yeni motif yeri olarak seçilir ve bu, bütün diziler için tekrarlanır. <!-- BELİRSİZ: 02:45-02:46 arası altyazı Türkçeye kaymış ve bozuk; en yüksek skorlu yerin hangisi olduğu anlaşılmıyor. -->

## Örnek Sorular

**Soru 1** (derste sözlü, 00:33:54): İki diziyle DP'de iki boyutlu bir matris doldurulur. Üç diziyle DP'de geometrik olarak neyi düşünmek gerekir?

> **Çözüm:** İki dizide matris bir karedir; üç dizide bu, üç boyutlu bir küpe (kafese) dönüşür. Her hücreye birden çok yönden gelinir ve doldurulacak hücre sayısı $n^3$ ile büyür.

**Soru 2** (ekrandan, 00:55:00): ECSQ, SNSG, SWKN, SCSN dizilerinden oluşan dört dizili hizalamanın PAM250 ile çiftlerin toplamı skorunu hesaplayın.

> **Çözüm:** Sütun toplamları 6, −16, 6 ve 3'tür (çiftler için bkz. Bölüm 6.1). Hizalamanın SP skoru $6 - 16 + 6 + 3 = -1$'dir.

**Soru 3** (ekrandan, 01:05:00): Kökten A-B düğümüne dal 0,3, A'ya 0,2, B'ye 0,1, C'ye 0,5 olan ağaçta dizi ağırlıklarını bulun.

> **Çözüm:** $w_A = 0{,}2 + 0{,}3/2 = 0{,}35$, $w_B = 0{,}1 + 0{,}3/2 = 0{,}25$, $w_C = 0{,}5$.

**Soru 4 — Örnek 8** (ekrandan, 01:50:00): Aşağıdaki dört dizi için hizalamadaki her çifti kullanarak bir genetik uzaklık matrisi kurun ve bu matrisle genler arasındaki filogenetik ilişkiyi çıkarın.

```text
(1) H Y Y - A U G W V M L L
(2) H A Y A A U G W U M L M
(3) H U - - A G W W U M A V
(4) A V Y - V V A W W L - A
```

> **Çözüm:** Uzaklık = boşluksuz konumlarda farklı harf sayısı / boşluksuz konum sayısı. $d_{12} = 3/11 \approx 0{,}27$, $d_{13} = 0{,}6$, $d_{14} = 0{,}8$, $d_{23} = 0{,}5$, $d_{24} = 0{,}8$, $d_{34} = 8/9 \approx 0{,}89$. En yakın çift 1-2'dir; 3 bu ikiliye, 4 en son katılır: ((1, 2), 3), 4.

**Soru 5** (derste sözlü, 01:52:13): Örnek 8'deki uzaklık matrisine bakarak en benzer iki diziyi söyleyin.

> **Çözüm:** Uzaklığın en küçük olduğu çift, yani 1 ve 2 (0,27).

**Soru 6 — Örnek 9.b** (ekrandan, 02:00:00): Verilen kılavuz ağaç, beş genin çoklu hizalamasında hangi hizalama sırasını dayatır?

> **Çözüm:** Ağaç sağdan sola izlenir: Gen1-Gen2 → A1, Gen3-Gen4 → A2; sonra A1 ile A2 → MS1; en son MS1 ile Gen5 → nihai MSA.

**Soru 7 — Örnek 10** (ekrandan, 02:05:00): ATCC, ATGC, TTCG, TCGG dizileri için farklılık sayısını uzaklık ölçüsü alarak kümeleme ile bir ağaç kurun.

> **Çözüm:** Uzaklık matrisi Bölüm 9.3'tedir. İlk küme {ATCC, ATGC} (uzaklık 1). Küçültülmüş matriste küme-TTCG 2,5, küme-TCGG 3,5, TTCG-TCGG 2'dir; ikinci küme {TTCG, TCGG}. İki küme birleşerek ağacı verir; slayttaki dal uzunlukları 0,5, 0,5, 1, 1 ve üst dallar 1,5'tir.

**Soru 8** (ekrandan, 02:45:00): Verilen frekans tablosuyla CAGTTA yerinin skorunu hesaplayın.

> **Çözüm:** $0{,}263 \times 0{,}296 \times 0{,}246 \times 0{,}261 \times 0{,}241 \times 0{,}263 \approx 0{,}000317$. Arka plan olasılığına oranı yaklaşık 1,23'tür.

## Dersin Toparlaması

Bu derste çoklu dizi hizalamanın neden önemli olduğu ve neden zor olduğu işlendi. Korunmuş bölgeler genlerin ve proteinlerin işlevi için kritik bilgiler taşır; bunları görmek için birçok diziyi aynı anda hizalamak gerekir. Dinamik programlama kuramsal olarak optimum sonucu verse de karşılaştırma sayısı $n^k$ ile büyüdüğü için pratik değildir. Bu yüzden Carrillo-Lipman sınırlaması ve MSA programı gibi arama uzayını küçülten yöntemler, çiftlerin toplamı skoru, kılavuz ağaca dayanan ilerlemeli yöntemler (ClustalW, PileUp) ve hizalamayı adım adım iyileştiren yinelemeli yöntemler (MultAlin, PRRP, genetik algoritma, benzetimli tavlama) kullanılır. Örneklerde uzaklık matrisi, ağaç kurma, ağırlık hesabı ve ağaçtan hizalama sırası çıkarma adım adım gösterildi.

Dersin ikinci kısmında yerel çoklu hizalamaya geçildi: korunmuş bölgeleri log-odds matrisiyle temsil eden profil analizi, entropiye dayanan evrimsel profiller, boşluksuz korunmuş bölgeleri kullanan blok analizi ve motif yerlerini frekanslarla yinelemeli olarak bulan beklenti-maksimizasyon algoritması. Hoca filogenetik ağaçların (UPGMA dahil) ve kümelemenin sonraki derslerde ayrıntılı işleneceğini belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
