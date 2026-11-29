# Ders 9 Genişletilmiş Notu: Simetrik Şifreleme ve Mesaj Gizliliği

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölüme giriş: şifreleme algoritmaları
- 2. Simetrik şifreleme ve bileşenleri
- 3. Şifrelemenin üç boyutta sınıflandırılması
- 4. Kripto analiz ve saldırı türleri
- 5. Hesaplamaya dayalı güvenlik
- 6. Feistel ağı ve blok şifre yapısı
- 7. DES ve Üçlü DES
- 8. AES
- 9. Akış şifreleri ve RC4
- 10. Blok şifre çalışma kipleri
- 11. Anahtar dağıtımı
- Örnek Sorular
- Dersin Toparlaması

## 1. Bölüme giriş: şifreleme algoritmaları

Önceki derslerde yönetimsel güvenlik konuları işlendi. Hoca bu kısmı şöyle hatırlattı: sistem güvenliği yalnızca bilgisayarın mantıksal düzeyde, güvenlik duvarları ya da uygun cihazlarla korunması değildir. Sistemi oluşturan bütün bileşenler, yani donanım ve yazılımın yanında insan kaynakları, bina ve altyapı da bütüncül bir güvenlik anlayışıyla ele alınmalıdır. Bu bölüm bir önceki derste hukuki ve etik konularla tamamlandı.

Bu dersle birlikte dersin üçüncü kısmına, şifreleme algoritmalarına geçildi. Hoca, bu konuların lisans düzeyindeki bilişim sistemleri güvenliği dersinin üzerine kurulduğunu söyledi. O derste ilk konu olan "kriptografik araçlar" kısmında ön bilgiler ayrıntılı verilmişti; bu ders onların hızlı bir tekrarı ve üzerine eklemedir. Şifreleme orada iki ana grupta ele alınmıştı: simetrik şifreleme ve asimetrik şifreleme. Bu derste simetrik şifreleme ve mesaj gizliliği üzerinde durulur.

Bölümün planı slaytta şöyledir (ekrandan, 00:25:00):

- Simetrik şifreleme ve mesaj gizliliği (Symmetric Encryption and Message Confidentiality)
- DES (Data Encryption Standard)
- AES (Advanced Encryption Standard)
- Akış şifreleri ve RC4 (Stream Ciphers and RC4)
- Blok şifre çalışma kipleri (Cipher Block Modes of Operation)

Hoca girişte bölümün mantığını da özetledi. Lisans dersinde DES ve 3DES görülmüştü. Bu algoritmaların eksikleri, metin (blok) boyutunun ve anahtar boyutunun kısa olmasıydı; bilgisayar donanımındaki hızlı gelişmeler yüzünden bu boyutlar artık ihtiyacı karşılamıyordu. Bu yüzden bir yarışma düzenlendi ve AES ortaya çıktı. AES'in amacı hem blok boyutunu hem anahtar boyutunu artırmak ve daha güvenli bir algoritma elde etmekti.

Hoca bir de veri akışındaki değişime dikkat çekti. Başlangıçta veriler belli boyutta mesajlar hâlinde iletiliyordu; DES'in 64 bitlik blok ve 56 bitlik anahtarı ya da AES'in 128 bitlik bloğu ve 128-256 bitlik anahtarı bunun için yeterliydi. Bugün ise veri paketler hâlinde değil sürekli bir akış olarak aktarılır ve güvenliğin bu akan veri üzerinde sağlanması gerekir. Buna iki çözüm vardır: büyük veriyi 64 ya da 128 bitlik küçük bloklara bölüp mevcut algoritmalarla şifreleyen blok şifreler (block cipher) ve veri üretilirken bit bit şifreleyen akış şifreleri (stream cipher).

> **Ders sonrası not:** Altyazıda girişte "64 kilobit tekst boyutu, 54 bit anahtar boyutu" geçiyor. DES'in blok boyutu 64 bit, anahtar boyutu 56 bittir; hoca da dersin ilerisinde bu değerleri doğru verdi.

## 2. Simetrik şifreleme ve bileşenleri

Simetrik şifrelemenin literatürde başka adları da vardır: geleneksel (traditional, conventional) şifreleme, gizli anahtarlı şifreleme ve tek anahtarlı şifreleme.

Simetrik şifreleme 1970'lere kadar tek şifreleme türüydü. Hoca 1970'lerin neden bir sınır olduğunu açıkladı: açık anahtarlı, yani çift anahtarlı ya da asimetrik şifreleme teorileri ilk kez 1970'lerde yayımlandı. Bugün iki tür de yaygın olarak kullanılır, ama hâlâ en yaygın kullanılan yöntem simetrik şifrelemedir. Asimetrik şifrelemenin tercih nedenleri ve iki türün birlikte (hibrit) kullanımı lisans dersindeki kriptografik araçlar sunumunda ayrıntılı olarak bulunmaktadır.

### 2.1 Beş bileşen

Hocaya göre aslında bütün şifrelemelerin beş bileşeni vardır:

- **Düz metin (plaintext):** şifrelenmemiş mesaj.
- **Şifreleme algoritması.**
- **Gizli anahtar:** şifreleme algoritmasıyla birlikte kullanılan anahtar.
- **Şifreli metin (ciphertext):** algoritma, düz metin ve anahtarla elde edilen çıktı.
- **Şifre çözme algoritması:** hedefte aynı anahtarla düz metni geri elde eder. Anahtarın alıcı tarafında da bulunması gerekir.

### 2.2 Anahtarın önemi

Hoca anahtarın neden bu kadar önemli olduğunu şöyle açıkladı: DES, 3DES ve AES gibi şifreleme algoritmaları zaten herkesçe bilinir ve yaygın olarak kullanılır. Aynı düz metnin aynı algoritmayla farklı çıktılar vermesini sağlayan tek kritik unsur kişiye özel anahtardır. Bu nedenle anahtar temel yapıdır. Anahtar çözülürse o anahtarla şifrelenmiş hem önceki hem sonraki bütün metinler çözülebilir.

> **Hocanın vurgusu:** Algoritmalar açık olduğu için güvenliğin tek dayanağı anahtardır; anahtarın ele geçmesi geçmiş ve gelecekteki bütün şifreli metinleri açığa çıkarır.

## 3. Şifrelemenin üç boyutta sınıflandırılması

Şifrelemenin farklı sınıflandırma yöntemleri vardır, ama temel olarak birbirinden bağımsız üç boyutta gruplandırılabilir (ekrandan, 00:30:00).

### 3.1 Dönüşüm işleminin türü

Birinci boyut, düz metinden şifreli metne geçişte kullanılan dönüşüm yöntemidir:

- **Yerine koyma (substitution):** düz metindeki her öğe başka bir öğeye eşlenir, yani öğenin yerine başka bir öğe konur.
- **Yer değiştirme (transposition):** öğeler değiştirilmez, aynı metin içindeki öğelerin yeri belli bir algoritmaya göre değiştirilir.

Hoca bu ikisini Türkçede "yer değiştirme" (öğenin yerine başkasını koyma) ve "yerini değiştirme" diye ayırdı.

### 3.2 Kullanılan anahtar sayısı

İkinci boyut anahtar sayısıdır. Alıcı ve gönderici aynı anahtarı kullanıyorsa simetrik şifreleme söz konusudur. Alıcı ve göndericinin anahtarları farklıysa, yani bir anahtarla şifrelenen metin diğer anahtarla çözülebiliyorsa asimetrik şifrelemedir.

Hoca burada asimetrik anahtar çiftinden istenen özellikleri de hızlıca özetledi (ayrıntıları kriptografik araçlar sunumundadır):

- Bir anahtar kullanılarak diğer anahtar üretilememelidir.
- Anahtarların her biri iki amaçla ayrı ayrı kullanılabilmelidir: herhangi bir anahtar hem şifrelemek hem de gelen şifreli metni çözmek için kullanılabilir. Ama aynı anahtarla hem şifreleyip hem çözmek mümkün değildir; biriyle şifrelenen diğeriyle çözülür.
- Anahtar çifti tekil (unique) olmalıdır; başka bir anahtarla aynı sonuçlar elde edilememelidir.

### 3.3 Düz metnin işlenme biçimi

Üçüncü boyut düz metnin nasıl işlendiğidir. Metin büyükse şifreleme iki biçimde yapılabilir:

- **Blok şifre (block cipher):** şifreleme algoritması belli büyüklükte bir girdi alır (DES'te 64 bit, AES'te 128 bit). Büyük metin bu boyutta bloklara bölünür ve her blok tek bir şifreyle, şifreleme algoritmasının ürettiği anahtarlar kullanılarak şifrelenir. Girdi bir seferde bir blok olarak işlenir.
- **Akış şifresi (stream cipher):** bloklara bölme yoktur; veri girerken bit bit (bitwise) şifreleme yapılır. Girdi öğeleri sürekli işlenir.

## 4. Kripto analiz ve saldırı türleri

Hoca bu kez konuya ters taraftan baktı: elinizde şifrelenmiş bir metin var ve onu çözmek istiyorsunuz. Amaç algoritmayı ve anahtarı bulmaktır. Slayttaki tablo, kripto analiz saldırılarını saldırganın elindeki veri miktarına göre sınıflandırır (ekrandan, 00:35:00):

| Saldırı türü | Kripto analistin bildikleri |
|---|---|
| Yalnız şifreli metin (ciphertext only) | Şifreleme algoritması; çözülecek şifreli metin |
| Bilinen düz metin (known plaintext) | Şifreleme algoritması; çözülecek şifreli metin; gizli anahtarla oluşturulmuş bir ya da daha çok düz metin-şifreli metin çifti |
| Seçilmiş düz metin (chosen plaintext) | Şifreleme algoritması; çözülecek şifreli metin; kripto analistin seçtiği düz metin ve onun gizli anahtarla üretilmiş şifreli karşılığı |
| Seçilmiş şifreli metin (chosen ciphertext) | Şifreleme algoritması; çözülecek şifreli metin; kripto analistin seçtiği sözde şifreli metin ve onun gizli anahtarla çözülmüş düz metin karşılığı |
| Seçilmiş metin (chosen text) | Şifreleme algoritması; çözülecek şifreli metin; seçilmiş düz metin ile şifreli karşılığı ve seçilmiş sözde şifreli metin ile çözülmüş karşılığı |

### 4.1 Yalnız şifreli metin

En zor durum budur. Elde yalnızca şifreli metin vardır ve metnin ne olduğu bilinmez. Bilinen tek şey şifreleme algoritmasıdır; anahtar ve düz metin hakkında hiçbir bilgi yoktur.

Algoritma bilindiğine göre anahtarın uzunluğu da bilinir; örneğin AES kullanılıyorsa 128 ya da 256 bit. Bu en kötü durumda (worst case) kullanılabilecek tek yöntem kaba kuvvet saldırısıdır (brute force attack): olası her anahtar sırayla denenerek şifreli metin çözülmeye çalışılır. Hoca, böyle bir saldırıyla çözüm bulunana kadar bilginin genellikle değersiz hâle geleceğini belirtti.

### 4.2 Düz metnin yapısının bilinmesi

İkinci aşamada düz metin hakkında bilgi vardır. Örneğin metnin bir PostScript, PDF, XML ya da HTML belgesi olduğu bilinir. Algoritma ve şifreli metin elde vardır, anahtar bilinmez. Bu belge türleri belli, bilinen standart başlıklarla (header) başlar. Bu başlıkların şifreli karşılıklarının da şifreli metnin başında olduğu bilindiği için, kaba kuvvet saldırısındaki gibi bütün anahtar uzayında arama yapmak yerine daha özel, daha dar bir alanda arama yapılabilir. Böyle bir bilgi elde edilmişse anahtarı bulma ihtimali artar.

### 4.3 Düz metin-şifreli metin çiftleri

Üçüncü durumda düz metnin yalnızca yapısı değil, daha fazlası bilinir: bazı mesajlar ve onların şifreli hâlleri çiftler olarak eldedir. Önceki durumda belge türünden yola çıkarak başlıklardan hareket ediliyordu; burada bir mesajın kendisi ve şifreli hâli vardır. Bu, anahtar arama alanını daha da daraltır ve anahtara daha kolay ulaşmayı sağlar.

### 4.4 Seçilmiş şifreli metin ve seçilmiş metin

Hoca son iki türün çok yaygın kullanılmadığını, ama bunların da yapılabileceğini söyledi. Burada belli metinlere karşılık şifreli ya da çözülmüş hâller eldedir; ya da mesajın tamamı değil, içindeki belli bir metin parçası bilinir.

## 5. Hesaplamaya dayalı güvenlik

Hoca, yüzde yüz güvenli bir şifreleme olmadığını vurguladı: "Öyle bir algoritma buldum ki çözülme ihtimali sıfır" denebilecek bir algoritma yoktur. Bir şifrelemenin hesaplamaya göre güvenli (computationally secure) kabul edilmesi için iki ana kriter vardır:

1. **Maliyet:** Şifreyi çözmenin maliyeti bilginin değerini aşıyorsa şifreleme güvenli kabul edilir. Şifreyi çözmek için harcanacak para bilginin kendisinden pahalıysa kimse şifreyi çözmeye uğraşmaz.
2. **Zaman:** Şifreyi çözmek için gereken süre bilginin yararlı olduğu süreden uzunsa şifreleme yine hesaplamaya göre güvenli kabul edilir.

Bu iki koşuldan birinin sağlanması, bir şifrelemenin güvenli olup olmadığı hakkında bilgi verir.

> **Hocanın vurgusu:** Mutlak güvenlik yoktur; bir şifre ancak kırma maliyeti ya da süresi bilginin değerini ya da ömrünü aştığı için güvenli sayılır.

## 6. Feistel ağı ve blok şifre yapısı

### 6.1 Klasik Feistel ağı

DES ve AES gibi birçok simetrik blok şifreleme algoritması blok şifreleme kategorisindedir. Hoca, bunlardan DES gibilerinin IBM'de Horst Feistel'in 1973'te önerdiği ağı kullandığını söyledi. Bu çok basit bir blok yapısıdır ve şifreleme turunun tekrar edilmesine dayanır.

Slayttaki "Klasik Feistel Ağı" şeklinin yapısı şöyledir (ekrandan, 00:45:00):

```text
Düz metin (2w bit)
  -> L0 (w bit, sol yarı)  |  R0 (w bit, sağ yarı)

Tur 1:  R0 ve K1 -> F -> çıktı, L0 ile XOR'lanır
        Yarılar yer değiştirir -> L1, R1
...
Tur i:  R(i-1) ve Ki -> F -> çıktı, L(i-1) ile XOR'lanır
        Yarılar yer değiştirir -> Li, Ri
...
Tur n:  R(n-1) ve Kn -> F -> çıktı, L(n-1) ile XOR'lanır
        Yarılar yer değiştirir -> Ln, Rn

Son:    Ln ve Rn bir kez daha yer değiştirir -> L(n+1), R(n+1)
  -> Şifreli metin (2w bit)
```

Hoca işleyişi adım adım anlattı:

1. $2w$ bit boyutundaki blok ikiye ayrılır: sağ taraf $w$ bit ($R_0$), sol taraf $w$ bit ($L_0$).
2. Sağ taraftaki kısım birinci turda $K_1$ anahtarı ile $F$ fonksiyonundan geçirilir. Sol tarafta şifreleme yapılmaz.
3. Sol taraf, sağ taraftan gelen bu çıktıyla XOR'lanır.
4. XOR çıktısı sağ tarafa, sağ tarafın şifrelenmemiş hâli sol tarafa geçer. Böylece birinci tur tamamlanır.
5. Bir sonraki turda bir sonraki anahtarla aynı işlem yapılır ve yarılar yine yer değiştirir.
6. Bu tur $n$ kez tekrarlanır; sonunda $2w$ bit boyutunda şifreli metin elde edilir.

Formülle bir tur: $L_i = R_{i-1}$ ve $R_i = L_{i-1} \oplus F(R_{i-1}, K_i)$ (ara adım eklendi; şekilden okunmuştur).

Tipik olarak $n = 16$ turdur. Hoca anahtar boyutunun DES kullanılıyorsa 56 bit, blok (metin) boyutunun 64 bit olduğunu söyledi.

> **Ders sonrası not:** Hoca $w$ için "standartlarda 128 bit" ve anahtar için "AES ya da 3DES kullanıyorsak 128 bit" dedi. Feistel yapısını kullanan DES'te blok $2w = 64$ bit olduğundan $w = 32$ bittir. 128 bitlik blok, büyük olasılıkla Feistel yapısını kullanmayan AES'e aittir; 3DES'in anahtarı ise bölüm 7.2'de görüleceği gibi 168 bittir.

### 6.2 Blok şifre yapısı

Hoca önceki ağdan yola çıkarak blok şifrenin bileşenlerini sıraladı. Slayta göre simetrik blok şifre, anahtarla denetlenen yerine koyma ve permütasyon işlemleri içeren bir tur dizisinden oluşur (ekrandan, 00:50:00). Birincisi, işlem birden fazla kez yapılır, bu yüzden tur sayısı önemlidir. İkincisi, anahtarla birlikte hangi yöntemin (yerine koyma mı, permütasyon mu) kullanılacağı belirlenmelidir.

Slayttaki parametreler ve tasarım özellikleri sırasıyla:

- **Blok boyutu:** tipik olarak 128 bit.
- **Anahtar boyutu:** tipik olarak 128 bit.
- **Tur sayısı:** tipik olarak 16 tur.
- **Alt anahtar üretme algoritması.**
- **Tur fonksiyonu.**
- **Hızlı yazılım şifreleme/çözme.**
- **Analiz kolaylığı.**

Slaytta blok ve anahtar boyutu "128 kb" yazılmıştır. Hoca bunun yanlış yazıldığını, düzeltilmesi gerektiğini ve doğrusunun 128 bit olduğunu söyledi.

Hoca alt anahtar üretme algoritmasının önemini vurguladı. Feistel ağında $K_1$'den $K_n$'e kadar alt anahtarlar vardır. Bu alt anahtarlar rastgele üretilmez; girdi olarak simetrik anahtarı alan bir alt anahtar üretme algoritmasıyla üretilir. Bu algoritmanın özelliği, aynı anahtar için her zaman aynı alt anahtarları, farklı anahtar için farklı alt anahtarları üretmesidir.

> **Hocanın vurgusu:** Alt anahtarlar rastgele değil, ana anahtardan deterministik bir algoritmayla üretilir; aynı anahtar aynı alt anahtarları verir.

Son özellik olan analiz kolaylığı ilk bakışta kafa karıştırabilir. "Şifreleme algoritması ne kadar az bilinirse o kadar güvenlidir" diye düşünülebilir. Hoca bu mantığın yanlış olduğunu söyledi. Kolay analiz edilebilen bir algoritma, hatalardan (bug) arınmış olduğu doğrulanabilen bir algoritmadır.

> **Hocanın vurgusu:** Algoritmayı gizli tutarak güvenlik sağlanmaz; açık ve kolay analiz edilebilen algoritma hatalardan arındırılabilir.

## 7. DES ve Üçlü DES

### 7.1 DES

Kullanılan simetrik şifreleme algoritmalarının ilki DES'tir (Data Encryption Standard). Hoca onu en yaygın kullanılan simetrik şifreleme yöntemi olarak tanıttı. 1977'de National Bureau of Standards (sonradan adı NIST, National Institute of Standards and Technology oldu) tarafından FIPS PUB 46 adıyla yayımlandı. Belgeleri açık bir standarttır ve internette bulunabilir. Yaygınlığı nedeniyle "DES" kısaltması algoritmanın adı olarak da (Data Encryption Algorithm) kullanılır.

DES 64 bitlik düz metin alır, 56 bitlik anahtarla 64 bitlik şifreli metin üretir. Feistel ağını çok az değişiklikle kullanır.

Bilgisayar teknolojisi geliştikçe, bilgisayarların saniyede deneyebildiği anahtar sayısı arttı. 64 bitlik blok ve 56 bitlik anahtarla DES'in, anahtar hakkında hiçbir şey bilinmese bile kaba kuvvet saldırısıyla makul bir sürede çözülebileceği ortaya çıktı.

> **Ders sonrası not:** Hoca bu kısımda veri boyutunu "126 bit" dedi (altyazıya göre); DES'in blok boyutu 64 bittir. 56 bitlik anahtar uzayında $2^{56} \approx 7{,}2 \times 10^{16}$ anahtar vardır (python ile hesaplandı).

### 7.2 Üçlü DES (3DES)

DES'i iyileştirmek için ilk akla gelen fikir şudur: şifreleme aynı algoritmayla ama farklı anahtarlarla üç kez yapılırsa daha güvenli olur. Bu mantıkla Üçlü DES (Triple DES, 3DES) geliştirildi. Slayta göre 3DES önce finansal uygulamalar için 1985'te ANSI X9.17 standardında kullanıldı; 1999'da FIPS PUB 46-3'ün yayımlanmasıyla DES standardının parçası oldu (ekrandan, 00:55:00).

Hoca çalışmasının çok basit olduğunu söyledi. $E$ şifreleme, $D$ şifre çözme algoritmasıdır; $K_1$, $K_2$, $K_3$ üç anahtardır. Slayttaki şekil (ekrandan, 00:55:00):

```text
(a) Şifreleme:  P --E(K1)--> A --D(K2)--> B --E(K3)--> C
(b) Çözme:      C --D(K3)--> B --E(K2)--> A --D(K1)--> P
```

Şifreleme adımları:

1. Düz metin $P$, $K_1$ anahtarıyla şifrelenir: $A = E_{K_1}(P)$.
2. $A$, $K_2$ anahtarıyla şifre çözme algoritmasından geçirilir: $B = D_{K_2}(A)$. Farklı bir anahtar kullanıldığı için bu adım da etkisi bakımından bir şifreleme gibidir.
3. $B$, $K_3$ anahtarıyla yeniden şifrelenir: $C = E_{K_3}(B)$.

Yani $C = E_{K_3}(D_{K_2}(E_{K_1}(P)))$.

Çözme adımları ters sıradadır: $C$, $K_3$ ile çözülür ve $B$ elde edilir; $B$, $K_2$ ile şifrelenir ve $A$ elde edilir; $A$, $K_1$ ile çözülür ve $P$ elde edilir. Yani $P = D_{K_1}(E_{K_2}(D_{K_3}(C)))$.

Anahtar uzunluğu: her anahtar 56 bit olduğundan toplam $3 \times 56 = 168$ bit olur (python ile doğrulandı).

3DES'in dezavantajı, 1970'lerde geliştirilmiş bir algoritmaya dayandığı için özellikle yazılım uygulamalarında hantal kalmasıdır.

> **Ek bilgi (derste anlatılmadı):** Ortadaki adımın şifreleme değil şifre çözme olması büyük olasılıkla geriye uyumluluk içindir: $K_1 = K_2 = K_3$ seçilirse E-D-E dizisi tek bir DES şifrelemesine eşit olur. Ayrıca yalnız iki farklı anahtar ($K_3 = K_1$) ile kullanılan ve 112 bit anahtarlı bir 3DES biçimi de vardır.

## 8. AES

### 8.1 AES yarışması

NIST 1997'de bir yarışma açtı. Gerekçe, 3DES'in uzun vadeli kullanım için uygun olmamasıydı; çünkü yazılım uygulamalarına pek uygun değildi. NIST'in istekleri şunlardı:

- Güvenliği en az 3DES kadar olmalı.
- Daha verimli çalışmalı.
- Simetrik bir blok şifre algoritması olmalı, yani DES'e alternatif olmalı.
- Blok boyutu en az 128 bit olmalı.
- 128, 192 ve 256 bitlik anahtarlarla kullanılabilmeli.

Yarışmanın ilk turunda 15 öneri kabul edilip ikinci tura geçirildi, ikinci turda bu 15 yöntem 5'e indirildi. 2001'de Rijndael algoritması NIST tarafından Advanced Encryption Standard olarak kabul edildi ve FIPS 197 standardı olarak yayımlandı. AES, 3DES ve DES karşılaştırmaları lisans dersindeki kriptografik araçlar sunumunda bulunmaktadır.

### 8.2 AES'in tur yapısı

Hoca, AES'te şifrelemenin yine turlar hâlinde yapıldığını ve her turda verinin dört işlemden geçtiğini anlattı: bayt yerine koyma, satır kaydırma, sütunların karıştırılması ve tur anahtarının eklenmesi (XOR). Hoca bu işlemlerin on kez yapıldığını, şifre çözmenin de ters işlemlerin yine on kez uygulanmasıyla yapıldığını söyledi.

> **Ders sonrası not:** On tur 128 bitlik anahtar içindir. 192 bitlik anahtarda 12, 256 bitlik anahtarda 14 tur yapılır (büyük olasılıkla; derste söylenmedi).

### 8.3 Bayt yerine koyma ve S-kutusu

Yerine koyma işlemi S-kutusu (S-box) ile yapılır. S-kutusu onaltılık (hexadecimal) bir tablodur. Bir bayt, tablonun x ve y eksenlerindeki bir çifte karşılık gelir ve tablodaki değerle değiştirilir. Hocanın örneğinde 00 baytı 63 ile değiştirilir. Şifre çözmede bu tablonun tersi olan ters S-kutusu (inverse S-box) kullanılır.

Örnek (derste sözlü, 00:59:22):

- Verilen: girdi baytı 00 (onaltılık).
- İşlem: S-kutusunda satır 0, sütun 0 hücresine bakılır.
- Sonuç: 63 (onaltılık). Ters S-kutusu 63'ü yeniden 00'a çevirir.

Bu değer, S-kutusunun tanımı ($GF(2^8)$'de ters alma ve ardından afin dönüşüm) python ile hesaplanarak doğrulandı.

> **Ek bilgi (derste anlatılmadı):** AES S-kutusu sabit bir tablo olarak verilir ama tablo rastgele değildir: her bayt önce $GF(2^8)$ sonlu cisminde çarpma tersine çevrilir, sonra sabit bir afin dönüşümden geçirilir. 00'ın tersi 00 kabul edildiği için afin dönüşümün sabiti olan 63 doğrudan çıktı olur.

### 8.4 Satır kaydırma (ShiftRows)

Slayttaki ShiftRows tanımı şöyledir (ekrandan, 01:00:00):

- Amaç: tek tek baytları bir sütundan diğerine taşımak ve baytları sütunlara yaymak.
- Şifrelemede State matrisinin her satırı sırasıyla 0, 1, 2 ve 3 bayt sola döndürülür.
- Şifre çözme bunun tersini yapar.

Hoca bunu, ikinci satırın bir kez, sonrakinin iki kez, sonrakinin üç kez kaydırılması ve sola kaydırılınca sondaki öğenin başa gelmesi olarak anlattı. Ters yönde aynı işlem tersten yapılır. Hoca ayrıntıların, şifreleme üzerine çalışacak olanlar için kitaplarda bulunabileceğini, burada yalnızca fikir vermek amaçlandığını belirtti.

> **Ders sonrası not:** Hoca kaydırmayı "her bir bireysel bit" üzerinden anlattı; slayta göre ShiftRows bayt düzeyinde çalışır.

### 8.5 Sütun karıştırma ve tur anahtarı ekleme

Sütun karıştırmada (MixColumns) her sütun ayrı ayrı işleme girer ve sütun içindeki değerler karıştırılır. Ardından tur anahtarı ile basit bir XOR işlemi yapılır (AddRoundKey).

> **Ek bilgi (derste anlatılmadı):** Hoca sütun karıştırmayı "bitwise karıştırma" olarak anlattı. MixColumns işleminde her 4 baytlık sütun, $GF(2^8)$ üzerinde sabit bir $4 \times 4$ matrisle çarpılır; böylece bir sütundaki her çıktı baytı o sütunun dört baytına da bağlı olur. AddRoundKey ise gerçekten de tur anahtarıyla bit düzeyinde XOR'dur.

## 9. Akış şifreleri ve RC4

Buraya kadar blok şifreler anlatıldı. Akış şifreleri (stream cipher, sürekli şifreleme) blok şifrelerden şu yönden ayrılır: blok şifrede veriler blok blok girerken, akış şifresinde işlem her bir girdi öğesi için sürekli olarak yapılır.

Anahtar, sözde rastgele bit üretecine (pseudorandom bit generator) verilir. Bu üreteç anahtara göre sürekli rastgele sayılar üretir. Aynı algoritma ve aynı anahtar hem alıcı hem gönderici tarafında bulunduğu için iki taraf da aynı anahtar akışına sahip olur. Şifreleme, veri akışının bu anahtar akışıyla basitçe XOR'lanmasından ibarettir. Sözde rastgele üreteçten istenen özellikler lisans dersindeki kriptografik araçlar sunumunda bulunmaktadır.

Hoca simetrik şifrelerin 3 GHz'lik bir işlemcideki performanslarını karşılaştıran bir slayt gösterdi. Bir tarafta 128, 192 ya da 256 bitlik anahtarla RC4 gibi akış şifreleri, diğer taraflarda ECB ve CBC kiplerinde çalışan blok şifreler vardı. Akış şifrelerinin veri hızı (throughput) daha yüksekti; hoca bunun akış şifrelerinin neden tercih edildiğini gösterdiğini söyledi. Ardından RC4 şifrelemesinin blok diyagramları gösterildi.

<!-- BELİRSİZ: Performans tablosunun sayısal değerleri ve RC4 diyagramları 01:02:26-01:03:45 arasında slayttaydı; o anların karesi yok, değerler altyazıdan da çıkarılamıyor. -->

## 10. Blok şifre çalışma kipleri

Blok şifrelerin büyük verilere nasıl uygulanacağını belirleyen çalışma kipleri şunlardır: Elektronik Kod Kitabı (ECB), Şifre Bloğu Zincirleme (CBC), Şifre Geri Beslemesi (CFB), Çıktı Geri Beslemesi (OFB) ve Sayaç (CTR).

### 10.1 Electronic Codebook (ECB)

Slayttaki ECB tanımı (ekrandan, 01:05:00):

- En basit kiptir.
- Düz metin bir seferde $b$ bit olarak işlenir ve her blok aynı anahtarla şifrelenir.
- Her $b$ bitlik düz metin bloğu için tek bir şifreli metin olduğu için "kod kitabı" (codebook) adı kullanılır.
- Uzun mesajlar için güvenli değildir; çünkü tekrar eden düz metin, tekrar eden şifreli metin olarak görünür.
- Bu güvenlik eksikliğini gidermek için, aynı düz metin bloğu tekrar ettiğinde farklı şifreli bloklar üreten bir tekniğe ihtiyaç vardır.

Hoca ECB'nin zayıflığını kripto analiz konusuyla bağladı: metin içinde aynı bloklar tekrarlandığında aynı şifreli bloklar oluşur. Kripto analiz kısmında görüldüğü gibi elde ne kadar çok düz metin-şifreli metin çifti varsa anahtarı bulmak o kadar kolaylaşır.

### 10.2 Cipher Block Chaining (CBC) ve diğer kipler

CBC'de şifreleme şöyle işler: ilk anda düz metin bloğu $P_1$ bir başlangıç değeriyle XOR'lanır, sonra anahtarla şifrelenir. Elde edilen şifreli blok bir sonraki düz metin bloğuyla XOR'lanmak üzere kullanılır ve aynı anahtarla şifreleme devam eder. Böylece aynı düz metin bloğu farklı konumlarda farklı şifreli bloklar üretir. Hoca ardından CFB kipinde $s$ bitlik parçalarla şifrelemenin ve CTR kipinde blok şifrelemenin nasıl yapıldığını gösteren şekilleri ayrıntıya girmeden gösterdi.

<!-- BELİRSİZ: CBC, CFB ve CTR şekilleri 01:05:45-01:06:38 arasında slayttaydı; o anların karesi yok. CBC'deki başlangıç değeri altyazıda bozuk geçiyor ("codebook dört numara"). -->

> **Ek bilgi (derste anlatılmadı):** CBC'de ilk blok, şifreli metinle birlikte gönderilen ve gizli olması gerekmeyen bir başlatma vektörüyle (IV) XOR'lanır: $C_1 = E_K(P_1 \oplus IV)$, $C_i = E_K(P_i \oplus C_{i-1})$. CFB, OFB ve CTR kipleri ise blok şifreyi bir anahtar akışı üreteci gibi kullanarak blok şifreyi akış şifresine benzer biçimde çalıştırır.

## 11. Anahtar dağıtımı

Hoca simetrik şifrelemenin ana yapısının anahtar olduğunu hatırlattı. Elde tek bir anahtar vardır ve temel kabul, bu anahtarın güvenli yolla paylaşıldığıdır. Anahtar başka biri tarafından ele geçirilmişse şifrelemenin pratik bir anlamı kalmaz. Bu yüzden anahtarın güvenli biçimde dağıtılması simetrik şifrelemenin ana koşuludur.

> **Hocanın vurgusu:** Simetrik şifrelemenin ana koşulu anahtarın güvenli biçimde dağıtılmasıdır.

### 11.1 Dört dağıtım yöntemi

A ile B arasında güvenli bir iletişim kurulmak istendiğinde dört yöntem vardır:

1. Anahtar fiziksel olarak dağıtılır: A, anahtarı B'ye elden ve güvenli biçimde teslim eder.
2. Güvenilir bir üçüncü taraf (dağıtıcı) anahtarı A'ya ve B'ye güvenli biçimde, fiziksel olarak dağıtır.
3. Taraflardan biri yeni anahtarı eski anahtarla şifreleyip diğerine gönderir.
4. Üçüncü taraf anahtarları A'ya ve B'ye şifreli olarak gönderir.

### 11.2 Otomatik anahtar dağıtımı

Slayttaki "Bağlantı Yönelimli Protokol için Otomatik Anahtar Dağıtımı" şekli iki host'u, her host'ta bir uygulama ve bir güvenlik servisini, ağ üzerinden erişilen bir anahtar dağıtım merkezini (Key Distribution Center, KDC) gösterir (ekrandan, 01:10:00). Adımlar:

1. Host, bağlantı isteyen bir paket gönderir. A tarafındaki uygulama B ile iletişim kurmak ister; henüz anahtar yoktur.
2. Güvenlik servisi paketi tamponda tutar ve KDC'den oturum anahtarı ister. Yani KDC'ye güvenli bir talep iletilir: "B ile iletişim kurmak istiyorum, bana anahtar sağla."
3. KDC oturum anahtarını iki host'a da dağıtır. Anahtar hem A'ya hem B'ye güvenlik servisleri aracılığıyla şifreli olarak gönderilir; artık iki tarafta da KDC'nin dağıttığı aynı anahtar vardır.
4. Tampondaki paket gönderilir. Bu aşama artık basittir: taraflar aynı algoritmayı ve aynı anahtar üretme algoritmasını kullanarak blok ya da akış şifrelemesi yapabilir.

Hoca iletişimin çift yönlü olduğunu da açıkladı: A şifreleyip B'ye gönderir, B gelen mesajı çözer. B, A'ya mesaj göndermek istediğinde aynı anahtarla şifreleyip gönderir; böylece çift kanallı iletişim sağlanır.

## Örnek Sorular

Bu derste ekranda soru gösterilmedi; aşağıdakiler hocanın derste sınıfa yönelttiği ve kendisinin cevapladığı sorulardır.

**Soru 1** (derste sözlü, 00:22:57): DES ve 3DES'in eksiklikleri nelerdi ve bu eksiklikler neden AES'e geçişi gerektirdi?

> **Çözüm (derste verildi):** Metin (blok) boyutu ve anahtar boyutu kısaydı. Bilgisayar donanımındaki hızlı gelişmeler nedeniyle bu boyutlar artık güvenlik ihtiyacını karşılamıyordu; 56 bitlik DES anahtarı kaba kuvvetle makul sürede kırılabilir hâle geldi. 3DES ise yazılımda verimsizdi. Bu yüzden NIST, en az 128 bit blok ve 128/192/256 bit anahtar destekleyen yeni bir standart için yarışma açtı.

**Soru 2** (derste sözlü, 00:27:44): Algoritmalar herkesçe biliniyorsa simetrik şifrelemede anahtar neden bu kadar önemlidir?

> **Çözüm (derste verildi):** Aynı düz metnin aynı algoritmayla farklı şifreli metinler vermesini sağlayan tek unsur kişiye özel anahtardır. Anahtar ele geçirilirse o anahtarla şifrelenmiş önceki ve sonraki bütün metinler çözülebilir.

**Soru 3** (derste sözlü, 00:38:26): Saldırgan şifreli metnin bir PostScript, XML ya da HTML belgesi olduğunu biliyorsa bu ona ne sağlar?

> **Çözüm (derste verildi):** Bu belgeler bilinen standart başlıklarla başlar. Başlıkların şifreli karşılıkları da şifreli metnin bilinen kısmında bulunduğu için, kaba kuvvetteki gibi bütün anahtar uzayını taramak yerine daha dar bir alanda anahtar aramak mümkün olur.

**Soru 4** (derste sözlü, 01:06:38): Simetrik şifrelemede ana yapı nedir ve temel kabulümüz nedir?

> **Çözüm (derste verildi):** Ana yapı tek bir gizli anahtardır. Temel kabul bu anahtarın iki taraf arasında güvenli yolla paylaşıldığıdır; anahtar başkasının eline geçerse şifrelemenin pratik anlamı kalmaz. Bu yüzden anahtar dağıtımı simetrik şifrelemenin ana koşuludur.

**Soru 5** (derste sözlü, 00:54:28): 3DES'te üç ayrı 56 bitlik anahtar kullanıldığında toplam anahtar uzunluğu kaç bittir?

> **Çözüm (derste verildi):** $3 \times 56 = 168$ bit.

## Dersin Toparlaması

Bu derste şifreleme algoritmaları bölümüne simetrik şifrelemenin tekrarıyla girildi. Simetrik şifrelemenin beş bileşeni, şifrelemenin üç bağımsız boyutta (dönüşüm türü, anahtar sayısı, işleme biçimi) sınıflandırılması, saldırganın elindeki bilgiye göre kripto analiz saldırı türleri ve hesaplamaya dayalı güvenliğin iki ölçütü ele alındı. Ardından blok şifrelerin temeli olan Feistel ağı ve blok şifre tasarım parametreleri, DES, 3DES'in E-D-E yapısı ve 168 bitlik anahtarı, AES yarışması ve AES turlarının dört işlemi (S-kutusuyla bayt yerine koyma, satır kaydırma, sütun karıştırma, tur anahtarı ekleme) incelendi.

Dersin son kısmında akış şifrelerinin sözde rastgele anahtar akışıyla XOR mantığı ve blok şifrelere göre yüksek veri hızı, blok şifre çalışma kipleri (özellikle ECB'nin tekrar eden bloklar nedeniyle güvensizliği ve CBC'nin zincirleme çözümü) ve simetrik şifrelemenin ana koşulu olan anahtar dağıtımı anlatıldı. Anahtar dağıtımında fiziksel teslimden KDC ile otomatik oturum anahtarı dağıtımına kadar dört yöntem görüldü.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
