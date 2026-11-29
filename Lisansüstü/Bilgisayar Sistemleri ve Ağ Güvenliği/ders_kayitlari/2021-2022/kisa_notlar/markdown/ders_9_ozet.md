# Ders 9 Çalışma Özeti

## Genel Konular

- Bölüme giriş: şifreleme algoritmaları
  - Yönetimsel güvenlik ve hukuki/etik konular bölümü önceki derste bitti. Bu ders, şifreleme algoritmaları bölümünün ilk kısmıdır: simetrik şifreleme ve mesaj gizliliği.
  - Konular lisans düzeyindeki bilişim sistemleri güvenliği dersindeki "kriptografik araçlar" konusunun üzerine kurulur; bu ders o konunun hızlı bir tekrarı ve devamıdır.
  - Bölümün planı (ekrandan, 00:25:00): simetrik şifreleme ve mesaj gizliliği, DES (Data Encryption Standard), AES (Advanced Encryption Standard), akış şifreleri (stream cipher) ve RC4, blok şifre çalışma kipleri (cipher block modes of operation).
- Simetrik şifreleme
  - Literatürdeki diğer adları: geleneksel (conventional, traditional) şifreleme, gizli anahtarlı şifreleme, tek anahtarlı şifreleme.
  - 1970'lere kadar tek şifreleme türüydü; 1970'lerde açık anahtarlı (asimetrik, çift anahtarlı) şifreleme teorileri yayımlandı. Bugün iki tür de yaygındır, ama en çok kullanılan hâlâ simetrik şifrelemedir.
  - Beş bileşen: düz metin (plaintext), şifreleme algoritması, gizli anahtar, şifreli metin (ciphertext), şifre çözme algoritması. Alıcı tarafında da aynı anahtar bulunmalıdır.
  - Algoritmalar (DES, 3DES, AES) herkesçe bilinir; aynı düz metinden farklı şifreli metin elde edilmesini sağlayan tek unsur kişiye özel anahtardır. Anahtar ele geçirilirse o anahtarla şifrelenmiş önceki ve sonraki bütün metinler çözülebilir.
- Şifrelemenin üç bağımsız boyutta sınıflandırılması (ekrandan, 00:30:00)
  - Düz metni şifreli metne dönüştüren işlemin türü:
    - Yerine koyma (substitution): düz metindeki her öğe başka bir öğeye eşlenir.
    - Yer değiştirme (transposition): düz metindeki öğelerin yeri belli bir kurala göre değiştirilir.
  - Kullanılan anahtar sayısı:
    - Gönderici ve alıcı aynı anahtarı kullanıyorsa simetrik şifreleme.
    - Her biri farklı anahtar kullanıyorsa (biriyle şifrelenen diğeriyle çözülüyorsa) asimetrik şifreleme.
  - Düz metnin işlenme biçimi:
    - Blok şifre (block cipher): girdi bir seferde bir blok olarak işlenir (DES'te 64 bit, AES'te 128 bit).
    - Akış şifresi (stream cipher): girdi öğeleri sürekli, bit bit işlenir.
- Asimetrik anahtar çiftinden istenen özellikler (hızlı tekrar)
  - Bir anahtardan diğeri üretilememeli.
  - Anahtarların her biri şifreleme ya da çözme için kullanılabilmeli; ama aynı anahtarla hem şifreleyip hem çözmek mümkün olmamalı.
  - Anahtar çifti tekil olmalı; başka bir anahtarla aynı sonuç elde edilememeli.
- Şifreli mesajlara yönelik saldırı türleri (kripto analiz) (ekrandan, 00:35:00)

  | Saldırı türü | Kripto analistin bildikleri |
  |---|---|
  | Yalnız şifreli metin (ciphertext only) | Şifreleme algoritması; çözülecek şifreli metin |
  | Bilinen düz metin (known plaintext) | Algoritma; şifreli metin; gizli anahtarla oluşturulmuş bir ya da daha çok düz metin-şifreli metin çifti |
  | Seçilmiş düz metin (chosen plaintext) | Algoritma; şifreli metin; analistin seçtiği düz metin ve gizli anahtarla üretilmiş karşılığı |
  | Seçilmiş şifreli metin (chosen ciphertext) | Algoritma; şifreli metin; analistin seçtiği sözde şifreli metin ve gizli anahtarla çözülmüş karşılığı |
  | Seçilmiş metin (chosen text) | Algoritma; şifreli metin; hem seçilmiş düz metin hem seçilmiş şifreli metin çiftleri |

  - En zor durum yalnız şifreli metnin bilinmesidir; algoritma bilindiği için anahtar uzunluğu da bilinir ve tek yol kaba kuvvet (brute force) saldırısıdır.
  - Düz metnin biçimi biliniyorsa (PostScript, PDF, XML, HTML gibi standart başlıklarla başlayan belgeler) anahtar arama alanı daralır.
  - Düz metin-şifreli metin çiftleri elde ise anahtar arama alanı daha da daralır.
  - Seçilmiş şifreli metin ve seçilmiş metin saldırıları hocaya göre pek yaygın değildir.
- Hesaplamaya dayalı güvenlik (computational security)
  - Yüzde yüz güvenli, çözülme ihtimali sıfır olan bir algoritma yoktur.
  - Bir şifreleme iki koşuldan birini sağlıyorsa hesaplamaya göre güvenli kabul edilir:
    - Şifreyi kırmanın maliyeti bilginin değerini aşıyorsa.
    - Şifreyi kırmak için gereken süre bilginin yararlı olduğu süreden uzunsa.
- Feistel ağı (ekrandan, 00:45:00)
  - IBM'de Horst Feistel'in 1973'te önerdiği basit blok yapısıdır; DES gibi birçok simetrik blok şifre bu yapıyı kullanır.
  - $2w$ bitlik düz metin bloğu iki $w$ bitlik yarıya ayrılır: $L_0$ (sol) ve $R_0$ (sağ).
  - Her turda sağ yarı tur anahtarı $K_i$ ile $F$ fonksiyonuna girer; çıktı sol yarıyla XOR'lanır; sonra iki yarının yeri değiştirilir.
  - Bu tur $n$ kez tekrarlanır (tipik olarak 16); sonunda $2w$ bitlik şifreli metin çıkar.
- Blok şifre yapısı (ekrandan, 00:50:00)
  - Simetrik blok şifre, anahtarla denetlenen yerine koyma ve permütasyon işlemlerinden oluşan bir tur dizisidir.
  - Parametreler ve tasarım özellikleri: blok boyutu, anahtar boyutu, tur sayısı (tipik olarak 16), alt anahtar üretme algoritması, tur fonksiyonu, hızlı yazılım şifreleme/çözme, analiz kolaylığı.
  - Slaytta blok ve anahtar boyutu "128 kb" yazılmıştır; hoca bunun yanlış olduğunu, doğrusunun 128 bit olduğunu söyledi.
- DES (Data Encryption Standard)
  - 1977'de National Bureau of Standards (bugünkü NIST) tarafından FIPS PUB 46 olarak yayımlandı; açık bir standarttır.
  - 64 bitlik düz metin bloğunu 56 bitlik anahtarla 64 bitlik şifreli metne dönüştürür; Feistel ağını küçük değişikliklerle kullanır.
  - Bilgisayar hızı arttıkça 56 bitlik anahtar kaba kuvvet saldırısıyla makul sürede kırılabilir hâle geldi.
- Üçlü DES (3DES) (ekrandan, 00:55:00)
  - Önce finansal uygulamalar için 1985'te ANSI X9.17 standardında kullanıldı; 1999'da FIPS PUB 46-3 ile DES standardının parçası oldu.
  - Şifreleme: $C = E_{K_3}(D_{K_2}(E_{K_1}(P)))$. Ara çıktılar $A = E_{K_1}(P)$ ve $B = D_{K_2}(A)$.
  - Çözme: $P = D_{K_1}(E_{K_2}(D_{K_3}(C)))$.
  - Üç bağımsız 56 bitlik anahtarla toplam anahtar uzunluğu $3 \times 56 = 168$ bittir.
  - Dezavantajı: 1970'lerin algoritması olduğu için yazılımda yavaş (hantal) kalır.
- AES (Advanced Encryption Standard)
  - NIST 1997'de bir yarışma açtı. İstekler: güvenlik en az 3DES kadar, daha verimli, simetrik blok şifre, blok boyutu en az 128 bit, anahtar boyutu 128, 192 ve 256 bit.
  - İlk turda 15 öneri kabul edildi, sonra 5 finaliste inildi; 2001'de Rijndael algoritması AES olarak seçildi ve FIPS 197 olarak yayımlandı.
  - Her turda dört işlem: bayt yerine koyma (S-kutusu ile), satır kaydırma (ShiftRows), sütun karıştırma (MixColumns), tur anahtarını ekleme (XOR). Hocanın anlatımında işlemler 10 tur yapılır; çözme bunların tersini uygular.
  - S-kutusu onaltılık bir tablodur; örneğin 00 baytı 63 ile değiştirilir. Çözmede ters S-kutusu kullanılır.
  - ShiftRows (ekrandan, 01:00:00): şifrelemede State matrisinin satırları sırasıyla 0, 1, 2, 3 bayt sola döndürülür; amaç baytları sütunlar arasına yaymaktır. Çözme işlemi tersine yapar.
- Akış şifreleri (stream cipher)
  - Blok şifrede veri blok blok işlenirken akış şifresinde her girdi öğesi sürekli işlenir.
  - Anahtar, sözde rastgele bit üretecine (pseudorandom bit generator) girer; üreteç sürekli bir anahtar akışı üretir. Alıcı ve gönderici aynı algoritmaya ve anahtara sahip olduğu için aynı anahtar akışını üretir; şifreleme bu akışla basit XOR işlemidir.
  - 3 GHz işlemcide yapılan performans karşılaştırmasında RC4 gibi akış şifrelerinin veri hızı (throughput), ECB ve CBC kipindeki blok şifrelerden yüksektir; akış şifrelerinin tercih edilme nedeni budur.
    <!-- BELİRSİZ: Performans tablosunun sayısal değerleri 01:02:26 civarında slayttaydı; o anın karesi yok. -->
- Blok şifre çalışma kipleri
  - ECB (Electronic Codebook), CBC (Cipher Block Chaining), CFB (Cipher Feedback), OFB (Output Feedback), CTR (Counter).
  - ECB (ekrandan, 01:05:00): en basit kiptir; düz metin $b$ bitlik bloklar hâlinde işlenir ve her blok aynı anahtarla şifrelenir. Her $b$ bitlik düz metin bloğunun tek bir şifreli karşılığı olduğu için "kod kitabı" denir. Uzun mesajlarda tekrar eden düz metin tekrar eden şifreli metin olarak görüldüğünden güvenli değildir. Çözüm, aynı düz metin bloğu tekrar ettiğinde farklı şifreli blok üreten bir tekniktir.
  - CBC: her düz metin bloğu, önceki şifreli blokla XOR'landıktan sonra şifrelenir; şifreli çıktı bir sonraki XOR işleminde kullanılır.
- Anahtar dağıtımı
  - Simetrik şifrelemenin temel varsayımı anahtarın güvenli yolla paylaşılmasıdır; anahtar başkasının eline geçerse şifrelemenin pratik anlamı kalmaz.
  - A ile B arasında anahtar dağıtma yolları:
    - A anahtarı B'ye fiziksel olarak elden teslim eder.
    - Güvenilir bir üçüncü taraf anahtarı A'ya ve B'ye fiziksel olarak teslim eder.
    - Taraflardan biri yeni anahtarı eski anahtarla şifreleyip gönderir.
    - Üçüncü taraf anahtarı A'ya ve B'ye şifreli olarak gönderir.
  - Bağlantı yönelimli protokolde otomatik anahtar dağıtımı (ekrandan, 01:10:00):
    1. Uygulama bağlantı isteyen paketi gönderir (host'taki güvenlik servisine).
    2. Güvenlik servisi paketi tamponda tutar ve anahtar dağıtım merkezinden (KDC) oturum anahtarı ister.
    3. KDC oturum anahtarını iki host'a da dağıtır.
    4. Tampondaki paket gönderilir; artık iki taraf bu anahtarla (blok ya da akış şifresiyle) çift yönlü iletişim kurar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Anahtarın önemi
  - Algoritmalar açık olduğu için güvenliğin tek dayanağı anahtardır; anahtarın ele geçmesi geçmiş ve gelecekteki bütün şifreli metinleri açığa çıkarır.
- Hesaplamaya dayalı güvenlik
  - Mutlak güvenlik yoktur; bir şifre ancak kırma maliyeti ya da süresi bilginin değerini ya da ömrünü aştığı için güvenli sayılır.
- Analiz kolaylığı ve "gizli algoritma" yanılgısı
  - "Algoritma ne kadar az bilinirse o kadar güvenlidir" mantığı yanlıştır. Açık ve kolay analiz edilebilen algoritma hatalardan (bug) arınmış olarak doğrulanabilir.
- Alt anahtar üretme algoritması
  - Alt anahtarlar rastgele üretilmez; simetrik anahtarı girdi alan bir algoritmayla üretilir. Aynı anahtar her zaman aynı alt anahtarları, farklı anahtar farklı alt anahtarları üretmelidir.
- Slayttaki birim hatası
  - Blok şifre yapısı slaytındaki "128 kb" ifadesi yanlıştır; doğrusu 128 bittir.
- Anahtar dağıtımı simetrik şifrelemenin ana koşuludur.

## Kısa Tekrar Notları

- Simetrik şifrelemenin beş bileşeni: düz metin, şifreleme algoritması, gizli anahtar, şifreli metin, şifre çözme algoritması.
- Üç sınıflandırma boyutu: dönüşüm türü (substitution/transposition), anahtar sayısı (simetrik/asimetrik), işleme biçimi (blok/akış).
- Saldırı türleri: yalnız şifreli metin, bilinen düz metin, seçilmiş düz metin, seçilmiş şifreli metin, seçilmiş metin. Yalnız şifreli metinde tek yol kaba kuvvettir.
- Hesaplamaya dayalı güvenlik: maliyet > bilginin değeri ya da süre > bilginin yararlı ömrü.
- Feistel: $2w$ bit blok, iki yarı, her turda $F(R, K_i)$ sol yarıyla XOR'lanır ve yarılar yer değiştirir; tipik 16 tur.
- DES: 64 bit blok, 56 bit anahtar, 1977, FIPS PUB 46.
- 3DES: E-D-E, $K_1, K_2, K_3$, 168 bit anahtar; ANSI X9.17 (1985), FIPS PUB 46-3 (1999).
- AES: Rijndael, 2001, FIPS 197; 128 bit blok; 128/192/256 bit anahtar; tur işlemleri: SubBytes, ShiftRows, MixColumns, AddRoundKey.
- AES S-kutusu: 00 → 63 (onaltılık).
- ShiftRows: satırlar 0, 1, 2, 3 bayt sola döndürülür.
- Akış şifresi: sözde rastgele anahtar akışı ile XOR; RC4; blok şifrelerden yüksek veri hızı.
- Kipler: ECB, CBC, CFB, OFB, CTR. ECB'de aynı düz metin bloğu aynı şifreli bloğu verir.
- KDC ile otomatik anahtar dağıtımı dört adımdır: istek, KDC'den oturum anahtarı isteme, anahtarın iki host'a dağıtılması, tampondaki paketin gönderilmesi.

## Detaylı Açıklamalar

- Simetrik şifrelemede gönderici düz metni bir algoritma ve gizli anahtarla şifreli metne çevirir; alıcı aynı anahtarı ve şifre çözme algoritmasını kullanarak düz metni geri elde eder. DES, 3DES ve AES gibi algoritmaların ayrıntıları açık standartlarda yayımlandığı için saldırganın bilmediği tek şey anahtardır. Bu yüzden anahtar uzunluğu ve anahtarın gizli tutulması güvenliği doğrudan belirler.
- Kripto analiz açısından saldırganın elindeki bilgi arttıkça iş kolaylaşır. Yalnız şifreli metin varsa algoritma bilindiği için anahtar uzunluğu da bilinir ve olası bütün anahtarlar tek tek denenir. Hoca, bu yolla çözüm bulunana kadar bilginin çoğu zaman değersiz hâle geleceğini belirtti. Düz metnin biçimi biliniyorsa (ör. belge belli bir standart başlıkla başlıyorsa) şifreli metnin karşılık gelen kısmı bilinen içerikle eşleştirilir ve arama daha dar bir alanda yapılır. Düz metin-şifreli metin çiftleri elde ise anahtar arama alanı daha da daralır.
- Feistel ağında her tur şu işlemleri yapar: sağ yarı $R_{i-1}$ tur anahtarı $K_i$ ile $F$ fonksiyonuna girer, çıktı sol yarı $L_{i-1}$ ile XOR'lanır, sonra yarılar yer değiştirir. Formülle: $L_i = R_{i-1}$, $R_i = L_{i-1} \oplus F(R_{i-1}, K_i)$. Son turdan sonra yarılar bir kez daha yer değiştirir ve $2w$ bitlik şifreli metin elde edilir (ekrandan, 00:45:00). Tur anahtarları $K_1, \dots, K_n$ alt anahtar üretme algoritmasıyla ana anahtardan türetilir.
  - Ders sonrası not: Hoca $w$ için "standartlarda 128 bit" dedi. Feistel yapısını kullanan DES'te blok $2w = 64$ bit olduğundan $w = 32$ bittir. 128 bit, Feistel yapısını kullanmayan AES'in blok boyutudur.
- DES'in zayıflığı algoritmasından değil kısa anahtarından gelir: 56 bitlik anahtar uzayı ($2^{56} \approx 7{,}2 \times 10^{16}$ anahtar) günümüz donanımıyla kaba kuvvetle taranabilir. İlk iyileştirme fikri aynı algoritmayı farklı anahtarlarla üç kez uygulamaktır. 3DES'te ortadaki adım $K_2$ ile şifre çözmedir; farklı anahtar kullanıldığı için bu adım da etkisi bakımından bir şifreleme gibidir. Çözmede işlemler ters sırayla yapılır: $K_3$ ile çözme, $K_2$ ile şifreleme, $K_1$ ile çözme.
  - Ders sonrası not: Hoca bir yerde DES için "126 bit veri boyutu", girişte ise "64 kilobit tekst boyutu, 54 bit anahtar" dedi (altyazıya göre). Doğrusu 64 bit blok ve 56 bit anahtardır.
- AES yarışmasının amacı 3DES'in yavaşlığını gidermek ve daha büyük blok ve anahtar boyutlarıyla uzun vadeli bir standart elde etmekti. AES her turda baytları S-kutusundan geçirir, satırları kaydırır, sütunları karıştırır ve tur anahtarını XOR ile ekler. S-kutusu onaltılık bir tablodur; bir baytın üst yarısı satırı, alt yarısı sütunu seçer ve 00 baytı 63 olur (python ile doğrulandı). Satır kaydırmada ilk satır yerinde kalır, ikinci satır 1, üçüncü 2, dördüncü 3 bayt sola döndürülür; sondan taşan bayt başa gelir.
  - Ders sonrası not: Hoca kaydırma ve sütun karıştırmayı "bit" düzeyinde anlattı; slayta göre ShiftRows bayt düzeyinde çalışır. Hocanın "10 tur" dediği sayı 128 bitlik anahtar içindir; büyük olasılıkla 192 bitlik anahtarda 12, 256 bitlik anahtarda 14 tur yapılır.
- Akış şifrelerinde güvenlik sözde rastgele üretecin kalitesine dayanır; iki tarafın aynı anahtarla aynı anahtar akışını üretmesi gerekir. Şifreleme ve çözme aynı XOR işlemidir. Blok şifre kiplerinde ECB'nin zayıflığı, aynı düz metin bloklarının aynı şifreli blokları üretmesidir; bu, saldırgana düz metin-şifreli metin çiftlerine benzer bir bilgi verir. CBC gibi kipler önceki şifreli bloğu bir sonraki bloğun girdisine katarak bu tekrarı ortadan kaldırır.
- Simetrik şifrelemede anahtarın güvenli dağıtımı ayrı bir sorundur. Fiziksel teslim küçük ölçekte işe yarar; büyük ağlarda anahtar dağıtım merkezi (KDC) kullanılır. KDC, iki host'un güvenlik servislerinin isteği üzerine oturum anahtarı üretip iki tarafa da güvenli biçimde gönderir; sonra taraflar bu anahtarla iki yönlü şifreli iletişim kurar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
