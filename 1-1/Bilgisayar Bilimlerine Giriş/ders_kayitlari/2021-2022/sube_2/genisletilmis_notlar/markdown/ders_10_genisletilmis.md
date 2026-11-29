# Ders 10 Genişletilmiş Notu: Akış Diyagramı Uygulamaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun yapısı ve kullanılan simgeler
- 2. Soru 1: Kenarları verilen üçgenin tipi
- 3. Soru 2: Kütüphane gecikme cezası
- 4. Soru 3: Üç sayıyı artan sırada sıralama
- 5. Soru 4: Sekizlik sayıyı onluğa çevirme
- 6. Soru 5: Artık yıl
- Örnek Sorular
- Dersin Toparlaması

## 1. Oturumun yapısı ve kullanılan simgeler

Bu kayıt, teori derslerinde akış diyagramlarına giriş yapıldıktan sonra düzenlenen bir uygulama oturumudur. Oturumda beş soru çözüldü. Her soruda önce soru ekranda gösterildi, öğrencilere kendi denemeleri için birkaç dakika verildi; sonra çözüm draw.io (diagrams.net) üzerinde birlikte kuruldu. Değişkenlerin adım adım nasıl değiştiğini göstermek için ayrıca Paint üzerinde el yazısıyla küçük izleme tabloları çizildi.

Akış diyagramı notasyonları kaynaktan kaynağa küçük farklar gösterir. Oturumda derste öğretilen notasyona en çok benzeyen araç olarak draw.io seçildi ve kullanılan simgeler şunlardır (ekrandan, 00:45:00 ve 00:50:00):

- Başlangıç ve bitiş: oval (Start, Stop).
- Kullanıcıya mesaj ya da ekrana çıktı: alt kenarı dalgalı belge simgesi; örneğin `'Kenarlari giriniz'`.
- Kullanıcıdan girdi alma: bir köşesi kesik dikdörtgen; içine değişken adları yazılır, örneğin `a,b,c`.
- İşlem (process): dikdörtgen; örneğin `ceza = N * 0.4`.
- Karar (if): altıgen biçimli blok; bir True (T) ve bir False (F) kolu vardır.

Karar bloğunun T ve F kolları her zaman etiketlenmelidir; unutmamak için kollar bloğu çizer çizmez yazıldı. Girdi simgesinde kesik köşe solda olmalıdır. Çizim aracındaki şeklin yönü farklı olsa da sınavda derste öğrenilen biçim kullanılmalıdır.

Kullanıcıya ne gireceğini anlatan mesajlar gereksiz görünebilir, ama programlamaya geçildiğinde önemlidir: mesaj vermeyen bir program kullanıcıyı boş bir siyah ekranla karşılar ve kullanıcı girdiyi nasıl vereceğini bilemez.

> **Hocanın vurgusu:** Akış diyagramında değişken tanımlama bloğu kullanılmaz. Tanımlama programlama diline bağlıdır: C'de değişken baştan tanımlanır, Python'da öyle bir zorunluluk yoktur. Akış diyagramı bir dile göre tasarlanmadığı için değişken ilk kullanıldığı yerde tanımlanmış sayılır.

## 2. Soru 1: Kenarları verilen üçgenin tipi

### 2.1 Soru

"Kenarları verilen bir üçgenin tipini bulan algoritmanın akış diyagramını çiziniz." Üçgenler açılarına göre dar, dik ve geniş açılı diye sınıflandırıldığı gibi kenarlarına göre de üçe ayrılır: eşkenar, ikizkenar ve çeşitkenar. Kullanıcı üç kenarı girecek, algoritma üçgenin tipini ekrana yazacaktır.

### 2.2 Çözüm

Akış önce kullanıcıya `'Kenarlari giriniz'` mesajını verir, sonra `a, b, c` girdilerini alır. Üçgenin tipini belirlemek için kenarların birbirine eşit olup olmadığına bakmak gerekir. Karşılaştırma `a` ile `b` arasında başlar (ekrandan, 00:45:00 ve 00:50:00):

```text
Start
'Kenarlari giriniz'
Girdi: a, b, c
a = b ?
  T: a = c ?
       T: 'Eskenar ucgen'
       F: 'Ikizkenar ucgen'
  F: a = c ?
       T: 'Ikizkenar ucgen'
       F: b = c ?
            T: 'Ikizkenar ucgen'
            F: 'Cesitkenar ucgen'
(bütün kollar birleşir)
Stop
```

Mantık şöyle kurulur. `a = b` ise üçüncü kenarı bu ikisinden herhangi biriyle karşılaştırmak yeterlidir: `a = c` de doğruysa üç kenar eşittir ve üçgen eşkenardır; değilse yalnız iki kenar eşittir, üçgen ikizkenardır. `a = b` değilse eşkenar olasılığı artık kaybolmuştur. Bu kolda önce `a = c` sorulur; eşitse üçgen ikizkenardır. Bu da değilse son olarak `b = c` sorulur; eşitse ikizkenar, değilse hiçbir kenar eşit olmadığı için çeşitkenardır. En sonda bütün kollar birleştirilip Stop'a götürülür.

### 2.3 Soru-cevaplar ve ek tartışma

Bir öğrenci çözümünde OR kullanmıştı. Kontroller tek bir if içinde AND ve OR ile birleştirilerek de yazılabilir; oturumda öğrencilerin bu işlemleri henüz görüp görmediğinden emin olunamadığı için ayrı if blokları tercih edildi.

**Soru:** Girilen kenarlar bir üçgen oluşturmuyorsa ne olacak? **Cevap:** Gerçek bir kullanıcı modülü yazılsaydı bu varsayılamazdı; program her türlü hataya karşı dayanıklı olmalıydı ve önce üçgenin sağlanıp sağlanmadığı kontrol edilmeliydi. Bu örneklerde amaç algoritmanın akışını öğretmek olduğu için bu tür hatalar yok sayılır.

Açılara göre sınıflandırma da benzer biçimde çizilebilir: açının 90 dereceden küçük, eşit ya da büyük olduğu sorgulanabilir ya da dik üçgen için $a^2 = b^2 + c^2$ bağıntısı kullanılabilir. Bu diyagram öğrencilere bırakıldı.

## 3. Soru 2: Kütüphane gecikme cezası

### 3.1 Soru

Bir kütüphanede kitapların geç teslim edilmesi halinde aşağıdaki tarife uygulanır (ekrandan, 00:55:00):

| Gün Sayısı | Günlük Ceza |
|---|---|
| İlk 10 gün | 40 kuruş |
| 11-20 gün | 60 kuruş |
| 20 günden fazla | 80 kuruş |

"Kullanıcının girdiği geciken gün sayısına (N) göre ödemesi gereken ceza miktarını hesaplayan algoritmanın akış diyagramını çiziniz."

### 3.2 Tarifenin anlamı

Tarife kademelidir; bütün günlere tek bir oran uygulanmaz. 23 günlük bir gecikmede ilk 10 gün 40 kuruştan, sonraki 10 gün 60 kuruştan, kalan 3 gün 80 kuruştan cezalandırılır. Kuruşlar lira cinsinden ondalıklı yazılabilir: 40 kuruş = 0.4. Bir öğrenci soruyu 20 günü geçen bir gecikmenin bütün günlerine 80 kuruş uygulanacak biçimde anlamıştı; doğrusu yukarıdaki kademeli hesaptır.

$$23 \text{ gün: } 10 \cdot 0.4 + 10 \cdot 0.6 + 3 \cdot 0.8 = 4 + 6 + 2.4 = 12.4 \text{ TL}$$

### 3.3 Hatalı bir ilk deneme

Bir öğrenci çözümünde if kullanmadan önce `N`'den 20 çıkarıp 80 kuruşluk gün sayısını, sonra diğer çıkarmalarla 60 ve 40 kuruşluk gün sayılarını bulmuştu. Kullanıcı 5 gün girerse ilk adımda $5 - 20 = -15$ çıkar; yani aralık kontrolü yapılmadan bu yöntem çalışmaz. Bu nedenle aralıkları ayıran if bloklarına ihtiyaç vardır.

### 3.4 Çözüm

Çözüm iki if ile kuruldu (ekrandan, 01:15:00):

```text
Start
'Geciken Gun sayisini giriniz'
Girdi: N
N <= 10 ?
  T: ceza = N * 0.4
  F: N <= 20 ?
       T: ceza = 10 * 0.4 + ((N - 10) * 0.6)
       F: ceza = 10 * 0.4 + 10 * 0.6 + (N - 20) * 0.8
(kollar birleşir)
'CEZA:', ceza
Stop
```

İlk if, sayının 10'dan küçük ya da eşit olup olmadığını sorar. Öyleyse başka bir oran devreye girmez, ceza doğrudan `N * 0.4`'tür. Örneğin 5 gün için $5 \cdot 0.4 = 2$ TL. İkinci if yalnız ilk if'in False kolunda olduğu için, burada sayının 10'dan büyük olduğu zaten bilinir. `N <= 20` True ise sayı 11-20 aralığındadır; False ise 20'den büyüktür. Böylece üç aralık için üç if yerine iki if yeter. Koşul `N > 20` biçiminde de sorulabilir; o zaman True ve False kollarının yeri değişir.

11-20 aralığında ilk 10 günün cezası $10 \cdot 0.4$ olarak eklenir, kalan $N - 10$ gün 0.6 ile çarpılır. Örneğin 15 gün için: $10 \cdot 0.4 + (15 - 10) \cdot 0.6 = 4 + 3 = 7$ TL. 20 günden fazlası için son kol bir öğrenci tarafından tamamlandı: ilk 10 gün $10 \cdot 0.4$, ikinci 10 gün $10 \cdot 0.6$, kalan $N - 20$ gün 0.8 ile çarpılır.

Sonuç ekrana `'CEZA:', ceza` biçiminde yazdırılır: tırnak içindeki metinden sonra virgül konur ve değişkenin adı yazılır. Akış diyagramında ondalık ayırıcı olarak nokta kullanmakta sakınca yoktur.

> **Ek bilgi (derste anlatılmadı):** Derste örnek verilen değerler python ile yeniden hesaplandı: 3 gün için 1.2 TL, 5 gün için 2 TL, 15 gün için 7 TL, 23 gün için 12.4 TL, 25 gün için 14 TL.

### 3.5 Soru-cevaplar

**Soru:** `ceza` değişkenini önce tanımlamadık, sorun olur mu? **Cevap:** Bazı akış diyagramlarında değişkenler özel bir tanımlama simgesiyle baştan tanımlanır, ama bu derste o blok kullanılmaz. Değişken ilk kullanıldığı yerde tanımlanmış sayılır (bkz. 1. bölüm).

**Soru:** Ayrı bir `ceza` değişkeni yerine sonucu `N`'nin içine yazsak (`N = N * 0.4`) olur mu? **Cevap:** Bir değişkenin değeri değiştirildiğinde eski değeri kaybolur. Sonraki adımlarda `N` yeniden kullanılıyorsa gün sayısı kaybedilmiş olur ve hesap bozulur. Sonuç olarak yalnız para istendiği için günün kaybolması tek başına sorun değildir, ama algoritmanın içinde `N` sonradan kullanılacaksa değiştirilmemelidir. Bir algoritmanın doğruluğu 3, 5, 15, 25 gibi farklı girdilerle izlenerek kontrol edilir; hepsi için doğru sonuç veriyorsa algoritma doğrudur.

## 4. Soru 3: Üç sayıyı artan sırada sıralama

### 4.1 Soru

"Kullanıcı tarafından girilen 3 sayıyı artan sırada sıralayan algoritmanın akış diyagramını çiziniz." (ekrandan, 01:10:00). Örneğin 10, 3, 5 girilirse ekrana 3, 5, 10 yazılmalıdır. Döngü ve dizi kullanılmayacak; girdiler `a`, `b`, `c` olarak alınacak ve çözüm değiş tokuşla (swapping) yapılacaktır.

### 4.2 Yalnız en büyüğü bulmak yetmez

Bir öğrenci önce `a >= b` sorup büyüğü `max` adlı bir değişkene atamış, sonra `c > max` ise `max = c` yaparak en büyük sayıyı bulmuştu. Bu yalnız en büyük elemanı verir; diğer ikisinden hangisinin büyük olduğu belli değildir ve soruda üç sayının tamamının sıralı yazdırılması istenir. Ortalamaya göre karşılaştırma gibi başka fikirler de dile getirildi; az if kullanan farklı yollar denenebilir. `a > b, c` gibi virgüllü bir koşul yazılamaz; bunun yerine `a > b AND a > c` yazılırsa ve bu doğruysa a ikisinden de büyüktür.

### 4.3 Değiş tokuş ve geçici değişken

Amaç ek değişken kullanmadan a, b ve c'nin içeriklerini yer değiştirerek a'da en küçük, b'de ortanca, c'de en büyük değeri toplamaktır. Bunun temel işlemi iki değişkenin içeriğini değiş tokuş etmektir.

Önce şu deneme yapıldı: `a = b`, ardından `b = a`. a = 3, b = 2 iken (Paint üzerinde izleme, ekrandan, 01:25:00):

```text
başlangıç:  a = 3, b = 2
a = b   ->  a = 2, b = 2
b = a   ->  a = 2, b = 2   (3 kayboldu)
```

İlk atamada a'nın değeri değiştiği için eski değeri (3) kaybolur ve ikinci atama işe yaramaz. Çözüm, değeri değişecek olan değişkeni önce geçici bir değişkende saklamaktır. Geçici değişkene genellikle `temp` ya da `tmp` gibi bunu belli eden bir ad verilir:

```text
temp = a    ->  temp = 3
a = b       ->  a = 2
b = temp    ->  b = 3
```

Böylece a ve b'nin içerikleri değiş tokuş edilmiş olur (ekrandan, 01:20:00).

### 4.4 Çözüm

Akış diyagramı şöyle kuruldu (ekrandan, 01:30:00 ve 01:40:00):

```text
Start
'3 adet sayi giriniz'
Girdi: a, b, c
a >= b ?
  T: temp = a ; a = b ; b = temp
(kollar birleşir)
b >= c ?
  T: temp = b ; b = c ; c = temp
(kollar birleşir)
a >= b ?
  T: temp = a ; a = b ; b = temp
(kollar birleşir)
a, '<=', b, '<=', c
Stop
```

Karşılaştırmada eşitlik de eklenebilir (`>=`); eşit sayılar değiş tokuş edilse de sonuç değişmez. Her if'in False kolunda hiçbir işlem yapılmaz.

Azalan sırada girilmiş 3, 2, 1 ile izleme:

| Adım | a | b | c |
|---|---|---|---|
| Başlangıç | 3 | 2 | 1 |
| `a >= b` True, a-b değiş tokuş | 2 | 3 | 1 |
| `b >= c` True, b-c değiş tokuş | 2 | 1 | 3 |
| `a >= b` True, a-b değiş tokuş | 1 | 2 | 3 |

İkinci adımdan sonra en büyük eleman c'ye yerleşmiştir, ama b ile c değiştirildiğinde a ile b'nin sırası yeniden bozulabilir; b artık ortanca eleman değildir. Bu yüzden son bir kez a ile b karşılaştırılır.

Çıktıda `a, '<=', b, '<=', c` yazılır. a, b, c değişkendir; `<=` işaretini ekrana olduğu gibi yazdırabilmek için tırnak içine alınır. Tırnak konmasaydı değişken gibi algılanırdı. Çıktı `1 <= 2 <= 3` biçiminde görünür.

> **Ek bilgi (derste anlatılmadı):** Bu üç karşılaştırmalı akışın bütün girdilerde doğru sıraladığı, 0-3 arasındaki değerlerin bütün üçlüleri denenerek python ile kontrol edildi.

### 4.5 Soru-cevaplar

**Soru:** `b >= c` sorgusunu yalnız ilk if'in False kolunda yapsak olmaz mı? **Cevap:** Olmaz. Sadece False kolunda kontrol edilirse True kolundan çıkıldığında b ile c karşılaştırılmamış olur. Aynı karşılaştırmayı iki kola ayrı ayrı koymak da bir işlemi gereksiz yere tekrarlamak olur. Bu yüzden kollar birleştirilip karşılaştırma ortak yolda yapılır.

**Soru:** Swapping'in ne yararı var, neden yeni değişkenlere sıralı atamıyoruz? **Cevap:** Swapping fazladan değişken kullanmayı engeller. Swapping olmadan a, b, c'nin yanında sıralı değerleri tutacak x, y, z gibi başka değişkenler gerekirdi. Burada yalnız a, b, c ve bir geçici değişken kullanılarak sıralama yapıldı. Programlamaya geçildiğinde swapping çok sık kullanılacak; üçüncü bir değişkene bile gerek bırakmayan daha pratik yolları da görülecek.

**Soru:** Dizideki gibi köşeli parantezle `[a, b] = [b, a]` yazılabilir mi? **Cevap:** Bu adımda dizi kullanılmıyor; değiş tokuş geçici değişkenle yapılmalı.

## 5. Soru 4: Sekizlik sayıyı onluğa çevirme

### 5.1 Soru

"En fazla 3 digite sahip octal sayı sistemindeki bir sayıyı decimal sayı sistemine dönüştüren algoritmanın akış diyagramını çiziniz." (ekrandan, 01:35:00) <!-- BELİRSİZ: Slayttaki cümlenin orta kısmı karede bir pencerenin arkasında kalıyor; soru metni altyazıdaki anlatımla tamamlandı. -->

"En fazla" ifadesine dikkat edilmelidir: sayı 1 basamaklı (ör. 3), 2 basamaklı (ör. 12) ya da 3 basamaklı (ör. 123) olabilir, ama 4 basamaklı olamaz. Kullanıcıdan yalnız bir `N` girdisi alınır; basamak sayısı kullanıcıya sorulmaz, if blokları ile belirlenir. Girilen sayının sekizlik tabanda olduğu varsayılır.

Sekizlikten onluğa çevirmek için ilk basamak $8^0 = 1$, ikinci basamak $8^1 = 8$, üçüncü basamak $8^2 = 64$ ile çarpılıp sonuçlar toplanır:

$$(123)_8 = 1 \cdot 64 + 2 \cdot 8 + 3 \cdot 1 = 64 + 16 + 3 = 83$$

### 5.2 Basamakları ayırmak

Öğrencilerden iki öneri geldi: iki if ile sayının 10'dan küçük mü, 10 ile 100 arasında mı olduğuna bakmak ya da mod kullanmak. Sayı sekizlik olmasaydı onluk bir sayının basamakları nasıl elde edilirdi? Sayının 10'a bölümünden kalan son basamağı verir: `123 % 10 = 3`. Kullanıcının girdiği rakamlar onluk sayı gibi saklandığı için basamaklar `% 10` ile alınır; yalnız basamak değerleri 8'in kuvvetleriyle çarpılır. Bir öğrenci basamağı aldıktan sonra sayıdan çıkarıp 10'a bölmeyi önerdi; doğrudan `N / 10` yazmak yeterlidir, çünkü tam sayı bölmesi `123 / 10 = 12` verir. Başka bir öğrenci üç basamağı ayrı ayrı üç değişkende tuttu; bu da geçerli bir yoldur.

### 5.3 Çözüm

Akış diyagramı şöyle kuruldu (ekrandan, 01:50:00 ve 02:15:00; ilk işlem kutusunun içeriği altyazıdan):

```text
Start
'En fazla 3 dijitli 8 tabaninda bir sayi giriniz'
Girdi: N
tb = 0
r = N % 10 ; N = N / 10 ; tb = tb + (r * 1)
N > 0 ?
  F: (basamaklar bitti)
  T: r = N % 10 ; N = N / 10 ; tb = tb + (r * 8)
     N > 0 ?
       F: (basamaklar bitti)
       T: r = N % 10 ; N = N / 10 ; tb = tb + (r * 64)
(kollar birleşir)
tb yazdırılır
Stop
```

`N = N / 10` işleminden sonra `N > 0` sorusu basamakların bitip bitmediğini belirler. Sayı tek basamaklıysa (ör. 3), $3 / 10 = 0$ olur ve False kolundan doğrudan sonuca gidilir. Sayı 13 ise $13 / 10 = 1$ kalır; 1 sıfırdan büyük olduğu için işlemler devam eder. Üç basamak işlendikten sonra başka bir şey kontrol etmeye gerek yoktur, çünkü sayı en fazla üç basamaklıdır.

### 5.4 Toplamı biriktirmek: neden `tb = 0`?

İlk denemede ikinci basamağın sonucu doğrudan `tb = r * 8` diye yazıldı. O zaman ilk basamaktan gelen 3 kaybolur, sanki önceki işlem hiç yapılmamış gibi üzerine 16 yazılır. Dönüşümde basamakların katkıları toplanmalıdır; bu yüzden her adımda `tb = tb + ...` yazılır. Her çarpımı ayrı değişkenlerde tutup sonda toplamak yerine tek bir değişken her seferinde kendisiyle toplanır.

`tb = tb + r * 1` atamasında `tb` sağ tarafta kullanıldığı için önceden bir değeri olmalıdır. En başta sıfırlanmazsa program ilk satırda `tb`'nin değerini bilemez. Bu yüzden en başta `tb = 0` yapılır; böylece ilk basamağın sonucu da etkilenmez.

123 için adım adım (ekrandan, 01:45:00):

| Adım | r | N | tb |
|---|---|---|---|
| Başlangıç | - | 123 | 0 |
| 1. basamak | `123 % 10 = 3` | `123 / 10 = 12` | $0 + 3 \cdot 1 = 3$ |
| 2. basamak | `12 % 10 = 2` | `12 / 10 = 1` | $3 + 2 \cdot 8 = 19$ |
| 3. basamak | `1 % 10 = 1` | `1 / 10 = 0` | $19 + 1 \cdot 64 = 83$ |

Diyagramda bu sayılar değil, her yerde `N` yazılır; 123 yalnız izleme için verilen örnektir.

> **Ek bilgi (derste anlatılmadı):** Akış python ile denendi: 3 için 3, $(13)_8$ için 11, $(123)_8$ için 83 sonucu çıkar; 83, python'un `int('123', 8)` değeriyle aynıdır.

### 5.5 Tam sayı bölmesi

> **Hocanın vurgusu:** Akış diyagramında ve C'de tam sayı tam sayıya bölünürse sonuç tam sayıdır. `7 / 2` 3.5 değil 3'tür. Sınavda buna dikkat edilmeli.

Ondalıklı sonuç elde etmek için değişken tipinin float ya da double olması gerekir; bunlar ileride görülecek. Bölen `10.0` biçiminde ondalıklı yazılırsa bölme tam sayı bölmesi olmaktan çıkar ve ondalıklı sonuç elde edilir; programlarda böyle yapılır. Akış diyagramında da kullanılabilir, ama hocaların tarzı farklı olabileceği için emin olunmazsa sorulabilir.

Bir öğrenci kullanıcının sekizlik tabanda geçersiz bir sayı (ör. 8 ya da 9 içeren) girme olasılığını sordu. Bu örnekte kullanıcının sekizlik tabanda girdiği varsayıldı; kontrol etmek daha iyi olurdu, ama küçük örneklerde her hatayı kontrol etmek asıl amaçtan uzaklaştırır. Sınavda bu kontrol istenebilir.

## 6. Soru 5: Artık yıl

### 6.1 Soru ve kural

"Kullanıcı tarafından girilen yılın, Artık Yıl (Leap Year) olup olmadığını belirleyen algoritmanın akış diyagramını çiziniz." (ekrandan, 01:55:00)

Artık yıl, Şubat ayının 29 gün çektiği yıldır. Kural ekranda şöyle verildi (ekrandan, 02:05:00):

- Genel kural olarak artık yıllar 4'ün katı olan yıllardır: 1992, 1996, 2000, 2004, 2008, 2012, 2016 gibi.
- Ancak 100'ün katı olan yıllardan yalnız 400'e kalansız bölünebilenler artık yıldır. Örneğin 1200, 1600, 2000 artık yıldır; 1700, 1800 ve 1900 artık yıl değildir.

Bu durum, bir yılın tam 365 gün olmayıp küsuratla artmasından kaynaklanır; ayrıntısına girilmedi.

### 6.2 Çözüm

Kalansız bölünebilme yine mod ile denetlenir. Karar sırası, derste birkaç deneme ve öğrenci düzeltmesiyle şu biçime oturdu (ekrandan, 02:00:00 ve 02:15:00):

```text
Start
'Yil giriniz'
Girdi: N
(N % 4) = 0 ?
  F: (artık yıl değil)
  T: (N % 100) ≠ 0 ?
       T: 'Artik yil'
       F: (N % 400) = 0 ?
            T: 'Artik yil'
            F: 'Artik yil degildir'
(kollar birleşir)
Stop
```

<!-- BELİRSİZ: Diyagram derste birkaç kez değiştirildi; 02:15:00 karesinde en üstteki karar geçici olarak "(N % 400) = 0" görünüyor ve 4'e bölünmeyen kolun mesajı karede seçilemiyor. Burada sözlü olarak doğrulanan son yapı verildi. -->

Çizim aracında "eşit değildir" işareti bulunamadığı için `=` işaretinin üzerine çizgi çekilerek ≠ gösterildi.

Önce 4'e bölünebilme sorulur. Bu ilk adım gereklidir; yalnız 400'e bakılsaydı 12 ya da 24 gibi küçük yıllar yakalanamazdı. 4'e bölünen bir yıl 100'e bölünmüyorsa (`N % 100 ≠ 0` True) artık yıldır. 100'e de bölünüyorsa False koluna gidilir ve son olarak 400'e bölünebilmeye bakılır.

Örneklerle izleme:

- 12: 4'e bölünür (T), 100'e bölünmez (`≠ 0` True), artık yıldır.
- 1200: 4'e bölünür (T), 100'e bölünür (`≠ 0` False), 400'e bölünür (T), artık yıldır.
- 1700: 4'e bölünür (T), 100'e bölünür (False), 400'e bölünmez (F), artık yıl değildir.
- 4'e bölünmeyen bir yıl (ör. 2003): ilk kararın False kolundan artık yıl olmadan çıkar.

> **Ek bilgi (derste anlatılmadı):** Bu karar yapısı python ile 1-2999 arasındaki bütün yıllar için standart kütüphanenin `calendar.isleap` fonksiyonuyla karşılaştırıldı ve hepsinde aynı sonucu verdi.

> **Ders sonrası not:** Altyazıda örnek yıllar "1201 artık yılken 17001 artık yıl değil" diye geçiyor; slayta göre doğrusu 1200 artık yıl, 1700 artık yıl değil. Altyazıdaki rakamlar büyük olasılıkla Whisper bozmasıdır.

### 6.3 Soru-cevaplar

**Soru:** 4'e bölünmeyen bir yılı tekrar 400'e götürmek yerine doğrudan sona götüremez miyiz? **Cevap:** Evet. 4'e bölünmeyen bir sayı 400'e de bölünemez; bu kol doğrudan sona götürülebilir, 400 kontrolü yalnız True tarafında gerekir.

**Soru:** 4'ü ve 100'ü sorduğumuzda 400'ü de sormuş olmuyor muyuz? **Cevap:** Hayır. 100'e bölünen bir sayı 4'e de bölünür ama 400'e bölünmeyebilir. 1200 ile 1700'ü ayırmak için 400 kontrolü ayrıca yapılmalıdır.

**Soru:** 12 için akış yanlış sonuç vermiyor mu? **Cevap:** Derste bu soru üzerine diyagram yeniden izlendi. 100 kontrolü "eşit değil mi" biçiminde sorulduğu için 12, bu kararın True kolundan "artık yıl" olarak çıkar; sonuç doğrudur.

Oturum sırasında sohbette sorulan bir başka soru da karşılaştırma ile atamanın farkı üzerineydi. `b = a > x` gibi bir ifadede `a > x` karşılaştırmasının sonucu True ya da False'tur; True 1, False 0 anlamına gelir. Bu ifadede `b` ile karşılaştırma yapılmaz, `b`'ye 0 ya da 1 atanır.

### 6.4 Tırnak işareti ve programlama dili

**Soru:** Mesajlarda tırnak işareti kullanmazsak ne olur? **Cevap:** Tırnak işareti olmadan yazılan şey değişken olarak algılanır. Örneğin tırnaksız `A` yazılırsa ve `A` diye bir değişken yoksa ekrana anlamsız bir bellek değeri yazılabilir. `'A'` yazılırsa ekrana A harfi yazılır. Akış diyagramında genellikle kesme işareti, programlama dillerinde genellikle tırnak kullanılır.

**Soru:** Kodlama ödevleri hangi dilde olacak, C++ kullanılabilir mi? **Cevap:** Programlamaya C ile başlanacak ve uzunca bir süre C ile devam edilecek; C++ kullanılamaz.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00; soru metni derste sözlü, 00:35:16)

Kenarları verilen bir üçgenin tipini (eşkenar, ikizkenar, çeşitkenar) bulan algoritmanın akış diyagramını çiziniz.

> **Çözüm:** Bkz. 2.2. `a = b` → T: `a = c` ? (T: eşkenar, F: ikizkenar); F: `a = c` ? (T: ikizkenar, F: `b = c` ? (T: ikizkenar, F: çeşitkenar)).

**Soru 2** (ekrandan, 00:55:00)

Bir kütüphanede kitapların geç teslim edilmesi halinde şu tarife uygulanmaktadır: ilk 10 gün günlük 40 kuruş, 11-20 gün günlük 60 kuruş, 20 günden fazla günlük 80 kuruş. Kullanıcının girdiği geciken gün sayısına (N) göre ödemesi gereken ceza miktarını hesaplayan algoritmanın akış diyagramını çiziniz.

> **Çözüm:** Bkz. 3.4. `N <= 10` ise `ceza = N * 0.4`; değilse `N <= 20` ise `ceza = 10 * 0.4 + (N - 10) * 0.6`; değilse `ceza = 10 * 0.4 + 10 * 0.6 + (N - 20) * 0.8`. 23 gün için 12.4 TL.

**Soru 3** (ekrandan, 01:10:00)

Kullanıcı tarafından girilen 3 sayıyı artan sırada sıralayan algoritmanın akış diyagramını çiziniz (döngü ve dizi kullanmadan).

> **Çözüm:** Bkz. 4.4. Sırasıyla (a, b), (b, c), (a, b) çiftleri karşılaştırılır; soldaki büyükse geçici değişkenle değiş tokuş edilir. Sonunda `a, '<=', b, '<=', c` yazdırılır.

**Soru 4** (ekrandan, 01:35:00)

En fazla 3 basamağa sahip sekizlik (octal) sayı sistemindeki bir sayıyı onluk (decimal) sayı sistemine dönüştüren algoritmanın akış diyagramını çiziniz. Kullanıcıdan yalnız bir N girdisi alınacaktır.

> **Çözüm:** Bkz. 5.3. `tb = 0`; her basamakta `r = N % 10`, `N = N / 10`, `tb = tb + r * 8^k`; her adımdan sonra `N > 0` kontrol edilir. $(123)_8 = 83$.

**Soru 5** (ekrandan, 01:55:00)

Kullanıcı tarafından girilen yılın artık yıl (leap year) olup olmadığını belirleyen algoritmanın akış diyagramını çiziniz.

> **Çözüm:** Bkz. 6.2. `N % 4 = 0` ve (`N % 100 ≠ 0` ya da `N % 400 = 0`) ise artık yıl; aksi halde değil.

**Soru 6** (derste sözlü, 00:49:05)

Üçgeni açılarına göre (dar, dik, geniş açılı) sınıflandıran algoritmanın akış diyagramını çiziniz.

> **Çözüm (derste verilmedi):** Derste yalnız ipucu verildi: açı 90 derece ile karşılaştırılabilir ya da kenarlar üzerinden Pisagor bağıntısı kullanılabilir. Kenarlar girdiyse, en uzun kenar `c` olacak biçimde kenarlar önce sıralanır (Soru 3'teki yöntemle). Sonra `a*a + b*b = c*c` ise dik, `a*a + b*b > c*c` ise dar, `a*a + b*b < c*c` ise geniş açılı üçgen yazdırılır. Örneğin 3, 4, 5 için $9 + 16 = 25$ olduğundan üçgen dik açılıdır; 4, 5, 6 için $16 + 25 = 41 > 36$ olduğundan dar açılıdır (python ile kontrol edildi).

## Dersin Toparlaması

Bu uygulama oturumunda akış diyagramlarının temel yapı taşları beş soru üzerinde çalışıldı: girdi alma ve kullanıcıya mesaj verme, if blokları ile karar verme ve kolların birleştirilmesi, kademeli hesaplama, değiş tokuş ile sıralama, mod ve tam sayı bölmesiyle basamak ayırma, biriktirici bir değişkenle toplam alma ve iç içe koşullarla kural denetimi. Her soruda algoritmanın doğruluğu farklı girdilerle izlenerek kontrol edildi; özellikle artık yıl sorusunda karar sırasının ve True/False kollarının doğru bağlanmasının ne kadar önemli olduğu görüldü.

Oturumda öne çıkan genel ilkeler şunlardır: bir değişkene yeni değer atanınca eski değeri kaybolur; toplam tutan değişken başta sıfırlanır; tam sayı bölmesinin sonucu tam sayıdır; metinler tırnak içinde yazılır. Bu ilkeler, programlamaya C dili ile geçildiğinde doğrudan kullanılacaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
