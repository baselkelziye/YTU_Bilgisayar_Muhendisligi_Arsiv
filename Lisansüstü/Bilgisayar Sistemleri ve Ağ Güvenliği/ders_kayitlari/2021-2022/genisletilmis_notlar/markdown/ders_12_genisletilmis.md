# Ders 12 Genişletilmiş Notu: İnternet Güvenlik Protokolleri: S/MIME, DKIM, TLS ve IPsec

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bölüme giriş: internet neden güvensiz doğdu
- 2. E-posta, MIME ve S/MIME
- 3. S/MIME işlevsel akışı
- 4. İmzalı ve açık imzalı veri
- 5. Zarflanmış veri ve radix-64 kodlaması
- 6. DKIM: etki alanı anahtarıyla kimliği doğrulanmış posta
- 7. İnternet posta mimarisi
- 8. Öğrenci sunumu: Türkiye'de bilişim suçları ve fikri-sınai haklar
- 9. SSL ve TLS
- 10. TLS kayıt protokolü
- 11. Change Cipher Spec ve Alert protokolleri
- 12. Handshake protokolü
- 13. Heartbeat protokolü
- 14. TLS'e yönelik saldırılar ve Heartbleed
- 15. HTTPS
- 16. IPsec
- 17. Taşıma kipi ve tünel kipi
- Örnek Sorular
- Dersin Toparlaması

## 1. Bölüme giriş: internet neden güvensiz doğdu

Bu dersle ağ güvenliği konusuna geçildi. Hoca, normalde birkaç haftalık bir konu olan ağ güvenliğinden bu derste yalnız internet güvenlik protokolleri ve güvenlik standartlarını işleyeceğini, kablosuz ağ güvenliği sunumuna da öğrencilerin kendilerinin bakmasını tavsiye ettiğini söyledi.

Hoca konuya internetin tarihçesiyle girdi. İnternet başlangıçta askeri amaçlı bir mesajlaşma ağı olarak tasarlandı. Ağa bağlı cihazlar belliydi; kapalı ve güvenli bir ağ içinde hem cihazların hem de onları kullananların güvenilir olduğu varsayılıyordu. Bu yüzden internet protokolleri tasarlanırken güvenlik ve güvenilirlik birinci hedef değildi. Üstelik internet protokolleri bütünüyle metin (text) tabanlıdır.

İnternet yaygınlaştıkça, uygulama alanları ve kullanıcı sayısı hızla arttıkça güvenlik bir sorun hâline geldi. Çözüm, mevcut protokolleri değiştirmek yerine onların üzerine güvenlik protokolleri ve standartları "giydirmek" oldu. Bu derste bu giydirmenin nasıl yapıldığına bakıldı. Plan şöyleydi:

- Güvenli e-posta: MIME (Multipurpose Internet Mail Extensions) ve S/MIME
- Etki alanı anahtarıyla kimliği doğrulanmış posta (DKIM)
- TCP üzerine kurulu SSL (Secure Sockets Layer) ve TLS (Transport Layer Security)
- TLS üzerinde çalışan HTTPS
- IPv4 ve IPv6'da güvenliğin sağlanması (IPsec)

## 2. E-posta, MIME ve S/MIME

### 2.1 SMTP ve RFC 822

E-postanın temel protokolü SMTP'dir (Simple Mail Transfer Protocol). Temel bir e-postada gönderici, alıcı, konu ve metin tabanlı bir mesaj gövdesi vardır. E-postayı ve e-posta biçimini RFC 822 tanımlar. RFC 822'de To, From, Subject gibi basit başlıklar bulunur ve mesajın ASCII metin biçiminde olduğu varsayılır (ekrandan, 00:20:00). RFC 822 1982'de oluşturuldu ve hâlâ kullanılıyor.

Hoca burada bir soru sordu: Günümüzde e-postaya resim, video, ses, hatta çalıştırılabilir ikili dosyalar ekleyebiliyoruz. RFC dokümanı ise tamamen metin tabanlıdır ve gövdeyi ASCII metin kabul eder. Bu ASCII tabanlı biçim üzerinden resimleri, belgeleri, videoları ve programları nasıl gönderiyoruz?

### 2.2 MIME

Cevabın ilk adımı MIME'dır, yani çok amaçlı internet posta eklentisi. MIME, RFC 822'deki bu eksikliği gidermek için oluşturulmuş bir eklentidir. Standart alıcı, gönderici ve konu alanlarının üzerine, mesajın gövdesi hakkında bilgi veren yeni başlık alanları ve gövde tanımları ekler (ekrandan, 00:20:00). Bu sayede e-postaya resim, video ve ses eklenebilir, metin biçimi değiştirilebilir.

### 2.3 S/MIME

S/MIME (Secure/Multipurpose Internet Mail Extension), MIME internet e-posta biçiminin güvenlik eklenmiş sürümüdür. Slayta göre RSA Data Security'nin teknolojisine dayanır ve e-posta mesajlarını imzalama ve/veya şifreleme olanağı verir (ekrandan, 00:20:00).

İmzalama, normal bir kâğıt belgeyi imzalamak gibi e-postayı imzalamaktır; şifreleme ise mesajın içeriğini gizlemektir. Hoca burada önemli bir noktaya dikkat çekti: mesaj şifrelense bile hâlâ SMTP kullanılır ve giden mesaj hâlâ ASCII metin biçimindedir. Yani şifreli mesajın da ASCII metne dönüştürülmesi gerekir; bu, radix-64 kısmında anlatıldı.

Bir mesaj imzalandığında mesaj iki parçadan oluşmaya başlar: mesajın gövdesi ve imza. Bu nedenle MIME ve S/MIME'da çok parçalı (multipart) içerik tipleri vardır. <!-- BELİRSİZ: hoca MIME ve S/MIME içerik tiplerini bir slayt tablosunda gösterdi; bu slaytın karesi yok, tablo aktarılamadı -->

### 2.4 S/MIME işlevleri

Hoca S/MIME'ın işlevlerini sıraladı:

- Zarflanmış veri (enveloped data): şifrelenmiş içerik ve bu içerikle ilişkili anahtar birlikte gönderilir.
- İmzalı veri (signed data): mesaj ve imzası.
- Açık imzalı veri (clear-signed data): mesaj şifrelenmeden imzalanır.
- İmzalı ve zarflanmış veri: mesaj imzalanır, şifrelenir ve hepsi zarfa konur.

Zarf benzetmesi şöyledir: Gerçek hayatta bir mektup yazar, zarfın içine koyar, zarfın üzerine adresi yazar ve gönderirsiniz. İçerik kapalı zarfın içindedir. Zarflanmış veride de şifrelenmiş içerik ile o içeriği çözecek anahtar zarfın içine konup gönderilir. İmzalı veri ise iki türlü gönderilebilir: mesaj şifrelenip imzalı gönderilebilir ya da şifrelenmeden imzalı gönderilebilir; ikisinde de sonuç ayrıca zarfa konabilir.

## 3. S/MIME işlevsel akışı

### 3.1 İmza neden mesaja bağlanmalı

Hoca imzalamanın mantığını bir benzetmeyle açıkladı. Mesajdan bağımsız bir imza atılırsa, bu imza başka mesajlar için de kullanılabilir. Bir belgeyi imzaladınız; birisi imzanın olduğu kısmı kesip başka bir belgeye taşırsa, o belgeyi siz imzalamamış olsanız bile imzanız orada kullanılmış olur. Bunun önüne geçmek için imzanın metinle ilişkilendirilmesi gerekir.

Bunun için örneğin RSA ve SHA-256 kullanılarak imza üretilir. SHA-256, bilinen özet (hash) fonksiyonları gibi, girdinin büyüklüğü ne olursa olsun aynı büyüklükte bir çıktı üretir. Çıktının boyutu sabittir ama içeriği mesaja bağlıdır; mesaj değişirse ya da imzalayan anahtar farklıysa aynı imzayı üretmek mümkün değildir.

> **Ders sonrası not:** Hoca özeti "mesajın ve gizli anahtarın fonksiyonu" diye anlattı. SHA-256 özeti yalnız mesaja bağlıdır. Anahtara bağlı olan, bu özetin göndericinin özel anahtarıyla şifrelenmesiyle oluşan imzadır.

### 3.2 Gönderici tarafı

Slayttaki akış şöyledir (ekrandan, 00:25:00):

```text
(a) Gönderici önce imzalar, sonra şifreler

Msg --[Sign (ör. RSA/SHA-256), göndericinin özel anahtarı]--> Msg + Sig
Msg + Sig --[Encrypt (ör. AES-128/CBC), tek seferlik gizli anahtar]--> şifreli (Msg + Sig)
tek seferlik gizli anahtar --[Encrypt (ör. RSA), alıcının açık anahtarı]--> şifreli anahtar
gönderilen: şifreli anahtar + şifreli (Msg + Sig)
```

Hoca adımları şöyle anlattı: Mesaj yazıldı. Göndericinin gizli (özel) anahtarıyla imza üretildi ve mesajın arkasına eklendi. Sonra bunun gizlenmesi, yani şifrelenmesi gerekir. Gönderici kendisi bir anahtar üretir ve mesaj ile imzayı birlikte bu anahtarla şifreler; burada örneğin AES-128 kullanılabilir. Ardından şifrelenmiş mesaj ile bu şifrelemede kullanılan anahtar zarfa konur ve anahtar, mesajın gönderileceği kişinin, yani alıcının açık anahtarıyla şifrelenir. Böylece belge imzalandı, imza belgeye eklendi, ikisi birlikte göndericinin ürettiği anahtarla şifrelendi ve bu anahtar alıcının açık anahtarıyla şifrelenerek zarfa kondu.

### 3.3 Alıcı tarafı

```text
(b) Alıcı önce çözer, sonra göndericinin imzasını doğrular

şifreli anahtar --[Decrypt (ör. RSA), alıcının özel anahtarı]--> göndericinin ürettiği gizli anahtar
şifreli (Msg + Sig) --[Decrypt (ör. AES-128/CBC), bu gizli anahtar]--> Msg + Sig
Msg + Sig --[Verify signature (ör. RSA/SHA-256), göndericinin açık anahtarı]--> doğrulama
```

Alıcı tarafında asimetrik şifrelemenin kuralı işler. Hoca sordu: Açık anahtarla şifrelenmiş bir belge neyle çözülebilir? Cevap: yalnız alıcının özel (gizli) anahtarıyla. Alıcı gelen zarfı kendi özel anahtarıyla çözer ve simetrik anahtarı ayırır. Bu simetrik anahtarla imzalı mesajın şifresini çözer. Elinde mesaj ve imza kalır. Göndericinin açık anahtarıyla imzayı açtığında imzalı metne ulaşır. Hocaya göre S/MIME'ın bu resmi, sistematik ve adım adım yapılan bir prosedürden ibarettir.

> **Ders sonrası not:** Hoca alıcı tarafında bir yerde "elde ettiğimiz simetrik anahtarla mesajın kendisini şifreledik" dedi. Kastedilen, mesajın şifresinin bu anahtarla çözülmesidir; slaytta da bu adım "Decrypt (AES-128/CBC)" olarak gösterilir.

## 4. İmzalı ve açık imzalı veri

Açık imzalı veri, mesajın şifresiz ama imzalı olduğu veridir. Slayta göre S/MIME mesajlarını imzalamak için tercih edilen algoritmalar, bir SHA-256 mesaj özetinin RSA ya da DSA (Digital Signature Algorithm) imzasıdır (ekrandan, 00:30:00). Süreç slaytta şöyle verilir:

1. Gönderilecek mesaj SHA-256 ile 256 bitlik sabit uzunlukta bir koda eşlenir.
2. Bu 256 bitlik özet mesaja özgüdür; birinin mesajı değiştirmesi ya da başka bir mesaj koyup yine aynı özeti elde etmesi pratikte imkânsızdır.
3. S/MIME, özeti RSA ve göndericinin özel RSA anahtarıyla şifreler.
4. Sonuç dijital imzadır ve mesaja eklenir.
5. Mesajı alan herkes mesaj özetini yeniden hesaplayabilir, sonra imzayı RSA ve göndericinin açık RSA anahtarıyla çözebilir.
6. İşlem yalnız 256 bitlik bir bloğun şifrelenip çözülmesini içerdiği için az zaman alır.

Hoca doğrulamayı şöyle anlattı: Alıcı göndericinin açık anahtarıyla imzayı çözer; elinde mesaj ve SHA-256 ile üretilmiş bir özet (digest) olur. İmzanın bu kişiye ait olduğunu ve mesajın bu imzayla imzalandığını anlamak için gelen mesajın SHA-256 özetini alıcı kendisi üretir ve göndericinin gönderdiği 256 bitlik özetle karşılaştırır. İkisi aynıysa belge değişmemiştir ve bu kişi tarafından imzalanmıştır.

## 5. Zarflanmış veri ve radix-64 kodlaması

### 5.1 Zarflanmış veri

Slayta göre S/MIME mesajlarını şifrelemek için varsayılan algoritmalar AES ve RSA'dır (ekrandan, 00:35:00):

- S/MIME, mesajı AES ya da başka bir geleneksel (simetrik) şifreleme yöntemiyle şifrelemek için sözde rastgele bir gizli anahtar üretir.
- Her yeni mesaj şifrelemesi için yeni bir sözde rastgele anahtar üretilir.
- Bu oturum anahtarı mesaja bağlanır ve mesajla birlikte gönderilir.
- Gizli anahtar, açık anahtarlı şifreleme algoritması RSA'ya girdi olarak verilir ve alıcının açık RSA anahtarıyla şifrelenir.
- Alıcı tarafta S/MIME, gizli anahtarı alıcının özel RSA anahtarıyla elde eder, sonra gizli anahtar ve AES ile düz metni çözer.
- Yalnız şifreleme kullanılıyorsa şifreli metni ASCII biçimine çevirmek için radix-64 kullanılır.

Hoca bunu "zarfın içine koymak için mesajı ve imzayı da şifrelememiz gerekir" diye özetledi: sözde rastgele bir üreteçle bir anahtar üretilir, mesaj ve özet bu anahtarla şifrelenir, anahtar da alıcının açık anahtarıyla şifrelenir.

### 5.2 Radix-64 kodlaması

Mesaj sonunda metin biçiminde gideceği için radix-64 kodlaması kullanılır. Radix-64'te $2^6 = 64$ farklı sembol vardır; bunlar büyük ve küçük harfler, rakamlar ve birkaç sembolden oluşan ASCII karakterlerdir. Kodlama şöyle yapılır:

1. Şifrelenmiş ikili veri 3 baytlık bloklara ayrılır. 3 bayt $3 \times 8 = 24$ bittir.
2. 24 bitlik her blok 6'şar bitlik 4 gruba bölünür ($24 / 6 = 4$).
3. Her 6 bitlik grup radix-64 alfabesine göre bir ASCII sembolüne kodlanır.
4. Sonuçta 3 baytlık ikili veri 4 ASCII sembolüne dönüşür ve zaten ASCII biçiminde çalışan SMTP üzerinden metin olarak gönderilir.

Hocanın vurguladığı kilit nokta: 3 bayt 4 karaktere dönüştüğü için çıktı her zaman 4'ün katı olmalıdır. Veri 3 baytlık parçalara tam bölünmüyorsa eksik kalan kısımlar `=` sembolüyle tamamlanarak gönderilir. Alıcı tarafta `=` işaretleri atılır, radix-64 sembolleri tekrar ikili veriye çevrilir; her 4 sembol 3 baytlık veriye karşılık gelir.

> **Ders sonrası not:** Hoca bir yerde "64 bitlik radix-64 kodlaması" ve "altı byte'lık alt gruplar" dedi. Doğrusu 64 sembollük bir alfabe ve 6 bitlik gruplardır; hoca aynı yerde gruplamanın 6 bitlik olduğunu da söyledi.

### 5.3 Alıcı tarafında bütün süreç

Alıcı radix-64'ü çözüp ikili veriyi elde eder. Bu veriyi kendi özel anahtarıyla açar ve gönderici tarafında sözde rastgele üreteçle üretilmiş anahtarı alır. Bu anahtarla mesajı ve imzayı çözer. Elinde mesaj ve göndericinin özel anahtarıyla şifrelenmiş özet vardır. Göndericinin açık anahtarıyla bu özeti, yani 256 bitlik özet değerini elde eder. Gelen mesajın da SHA-256 özetini hesaplar. İkisi aynıysa mesaj özgündür ve bu kişi tarafından imzalanmıştır. Böylece güvensiz ve metin tabanlı SMTP üzerinden güvenli bir iletişim sağlanır. Hoca bunu "basit, sistematik bir çözüm" diye niteledi.

## 6. DKIM: etki alanı anahtarıyla kimliği doğrulanmış posta

Hoca S/MIME'ı daha sistematik hâle getirme fikrini şöyle anlattı: Bir şirketin personelisiniz. Her birinize ayrı ayrı anahtar vermek yerine şifreleme etki alanı (domain) düzeyinde yapılır; siz de firma personeli olarak firma adına posta gönderirsiniz. DKIM (DomainKeys Identified Mail), e-posta sistemini belli bir etki alanı çerçevesinde güvenli hâle getirir ve sorumluluğu o etki alanına verir. Bu internet standardı RFC 4871'dir.

Kimler kullanır? Yahoo Mail ve Gmail gibi büyük sağlayıcılar etki alanı anahtarları kullanır. Gmail'den Gmail'e ya da Gmail'den dışarıya posta gönderdiğinizde Gmail, etki alanı anahtarıyla postayı karşı tarafa güvenli şekilde iletir. İnternet servis sağlayıcıları ve gerektiğinde büyük firmalar da DKIM kullanır.

DKIM'in işleyişi: Mesaj kullanıcı ajanlarında yazılır, SMTP ile gönderim ajanına (MSA) gider ve orada etki alanı tarafından imzalanır. İmzalanan mesaj SMTP ile karşı tarafa gönderilir. Karşı taraf, gelen postanın gerçekten o etki alanından gelip gelmediğini sorgulamak için gönderen etki alanının DNS sunucusuna anahtar sorgusu yapar. Anahtar sorgusuyla mesajın o etki alanından geldiği doğrulanınca posta, alıcının gelen kutusuna bırakılır. <!-- BELİRSİZ: DKIM akış şemasının karesi yok; akış altyazıdan kuruldu -->

## 7. İnternet posta mimarisi

Hoca, DKIM akışından önce bir mesajın nasıl iletildiğini slayttaki şemayla anlattı (ekrandan, 00:40:00). Bir mesajın göndericisi ve alıcısı vardır; arkada ise mesaj işleme sistemi (Message Handling System, MHS) bulunur.

```text
Mesaj yazarı
  -> Message user agent (MUA)
  -> ESMTP (submission)
  -> Mail submission agent (MSA)          [MHS içinde]
  -> SMTP -> Message transfer agent (MTA) -> SMTP -> MTA -> SMTP -> MTA
  -> (SMTP, local) -> Mail delivery agent (MDA)
  -> ESMTP (submission) -> Message store (MS)
  -> (IMAP, POP, local) -> Message user agent (MUA)
  -> Mesaj alıcısı
```

Mesajlar SMTP protokolüyle aktarılır; hem gönderici hem alıcı tarafında mesaj aktarım ajanları (MTA) vardır. SMTP metin tabanlı olduğu için ekler (resim, video, ses) MIME ya da S/MIME ile, genişletilmiş SMTP (ESMTP) kullanılarak gönderilir. Mesaj kullanıcı ajanı bir e-posta programı ya da tarayıcıda çalışan bir uygulama olabilir; mesaj onunla yazılır. Mesaj, arka planda SMTP ile gönderilebilecek ASCII tabanlı metne, alıcı, gönderici ve konu kısımlarına dönüştürülür; alıcı taraftaki SMTP onu tekrar özgün hâline getirir. Alıcı tarafında program sürekli yeni posta olup olmadığını kontrol eder ya da yerel program çalıştırılarak postaların gelen kutusuna düşmesi sağlanır.

## 8. Öğrenci sunumu: Türkiye'de bilişim suçları ve fikri-sınai haklar

Dersin ortasında bir öğrenci, daha önce verilen bir ödev kapsamında Türkiye'deki bilişim suçları ve fikri-sınai haklar mevzuatı üzerine bir sunum yaptı. Sunumun akademik içeriği aşağıda genel hatlarıyla verilmiştir.

### 8.1 Bilişim suçlarının düzenlenme biçimleri

Ceza hukukunda bilişim suçları iki yolla düzenlenir. Birincisi özel kanundur: bilişim suçları için ayrı bir kanun çıkarılır. Sunumda örnek olarak ABD'nin 1986 tarihli bilgisayar sahtekârlığı ve kötüye kullanımı kanunu ile Hindistan'ın 2000 tarihli bilişim teknolojisi kanunu anıldı. İkincisi, mevcut ceza kanununa madde eklenmesi ve mevcut suç tariflerine açıklamalar getirilmesidir; Fransa, Türkiye ve Lüksemburg bu gruba örnek verildi. Almanya, Kanada, Japonya ve İsviçre'de ise korunan hukuki menfaat ölçüt alınarak düzenlemeler ilgili kanun gruplarına yerleştirilmiştir. Türk ceza hukukunda bilişim suçlarının düzenlenme sistematiği karma bir yapıdır.

Bu düzenlemelerden önce bilişim suçu sayılabilecek fiiller hırsızlık, dolandırıcılık, mala zarar verme gibi suç tipleri altında değerlendiriliyordu. Bilişim tekniği hızla yaygınlaştığı için programların, verilerin ve diğer unsurların özel hükümlerle korunması gerekli görüldü.

### 8.2 765 sayılı eski TCK

Türkiye'de bilişim suçlarına yönelik ilk düzenleme, 1926'dan 2005'e kadar yürürlükte kalan 765 sayılı (mülga) Türk Ceza Kanunu'na 1991'de eklenen "Bilişim Alanında Suçlar" bölümüdür. Bu bölümde "bilgileri otomatik işleme tabi tutan sistem" ifadesi kullanılıyordu ve dört madde vardı: verilerin ele geçirilmesi, zarar vermek amacıyla verilerin tahribi ya da dağıtımı, sahte belge oluşturmak amacıyla verilerde tahrip ve bunların kullanılması, ek (fer'i) cezalar. Sunumda bu maddelerdeki "verilir" ifadesine dikkat çekildi: kesin bir hüküm olduğu için hâkimin cezayı takdire göre değil kanuna uyarak vermesi gerektiğini gösterir.

### 8.3 5237 sayılı yeni TCK

Slayta göre 765 sayılı kanun, özellikle 1985'ten itibaren yoğunlaşan yeni ceza kanunu yapma girişimleri sonunda yerini 5237 sayılı yeni TCK'ya bıraktı ve bilişim suçları çağın gereklerine göre yeniden düzenlendi (ekrandan, 00:50:00). Yeni TCK'da devleti önde tutan anlayıştan sıyrılarak bireyin ön plana çıkarıldığı ve Avrupa'nın modern ceza kanunlarıyla sistematik uyum sağlandığı belirtilir. "Bilişim Alanında Suçlar" başlığı altında 243, 244 ve 245. maddelerle üç ana suç tipi düzenlenmiş, 2016'da bir suç tipi daha eklenmiş ve 246. madde ile tüzel kişiler hakkındaki tedbirlerle bölüm bitirilmiştir.

> **Ders sonrası not:** Slaytta 5237 sayılı kanunun "1 Nisan 2005" tarihinde yürürlüğe girdiği yazıyor. 5237 sayılı TCK büyük olasılıkla 1 Haziran 2005'te yürürlüğe girdi.

Eski ve yeni kanun arasındaki farklar:

- Eski kanunda sisteme girip veri almayan kişinin eylemi suç sayılmıyordu; verinin ele geçirilmesi şarttı. Yeni kanunda veri elde edilip edilmediğine bakılmaksızın bir bilişim sistemine hukuka aykırı olarak girmek suçtur.
- "Bilgileri otomatik işleme tabi tutan sistem" ifadesi yerine "bilişim sistemi" kavramı kullanılır.
- "Program, veri veya herhangi bir unsur" yerine yalnız "veri" ifadesi kullanılır.
- Eski kanunda bulunmayan 245. madde (banka ve kredi kartlarının kötüye kullanılması) eklenmiştir.

### 8.4 Madde 243: Bilişim sistemine girme

- Bir bilişim sisteminin bütününe ya da bir kısmına hukuka aykırı olarak giren ya da orada kalmaya devam eden kişiye bir yıla kadar hapis ya da adli para cezası verilir. Yani içinden bir şey almasa bile sisteme giren kişi cezalandırılır.
- Bu fiil bedeli karşılığında yararlanılabilen sistemler hakkında işlenirse ceza yarı oranına kadar indirilir.
- Fiil nedeniyle sistemdeki veriler yok olur ya da değişirse altı aydan iki yıla kadar hapis cezası verilir.
- Bir bilişim sisteminin içinde ya da bilişim sistemleri arasında gerçekleşen veri nakillerini sisteme girmeden teknik araçlarla hukuka aykırı olarak izleyen kişi bir yıldan üç yıla kadar hapisle cezalandırılır.

Sunumdaki örnek (ekrandan, 00:55:00): İki farklı tüzel kişiye ait iki e-ticaret sitesinden birinin temsilcisi, bir "hacker" ile anlaşarak rakip sitenin sistemine girerse hacker ve temsilcinin şahsi cezai sorumluluğu olduğu gibi, yararına suç işlenen tüzel kişi hakkında da güvenlik tedbirine hükmedilmelidir. Sunan öğrenci bunu şöyle yorumladı: bir ortak, diğer ortağın haberi olmadan rakibe karşı böyle bir eylem yaparsa, şirket bundan ticari kâr sağlayacağı için diğer ortak da sorumlu tutulabilir.

### 8.5 Madde 244: Sistemi engelleme, bozma, verileri yok etme veya değiştirme

- Bir bilişim sisteminin işleyişini engelleyen ya da bozan kişi bir yıldan beş yıla kadar hapisle cezalandırılır.
- Bir bilişim sistemindeki verileri bozan, yok eden, değiştiren ya da erişilmez kılan, sisteme veri yerleştiren, var olan verileri başka yere gönderen kişi altı aydan üç yıla kadar hapisle cezalandırılır.
- Bu fiillerle kişinin kendisi ya da başkası yararına haksız çıkar sağlaması, başka bir suç oluşturmuyorsa, iki yıldan altı yıla kadar hapis ve beş bin güne kadar adli para cezası gerektirir.

Sunumda iki yargı kararı aktarıldı. Birincisinde bir sosyal medya hesabının şifresinin kırılarak ele geçirildiği ve şifresi değiştirilerek erişilmez hâle getirildiği iddiası vardı. Kararda, şifrenin hangi tarihte ve hangi IP numarasından değiştirildiğinin internet sağlayıcısından ve ilgili şirketten sorulmadan, eksik araştırmayla hüküm kurulmasının hatalı olduğu belirtildi: erişim engellendiyse fiil 244/2, aksi hâlde 243/1 kapsamında değerlendirilmelidir. Sunan öğrencinin yorumu, eksik araştırmayla sistemin engellendiği ya da verinin değiştirildiği kanıtlanmadıkça ceza verilemeyeceğiydi.

İkincisi dijital oyun sektörüyle ilgilidir. Oyun geliştiricileri telif hakkı sorunları yaşarken oyuncular, çok zaman ve para harcadıkları oyun karakterlerinin başkalarının eline geçmesi sorunuyla karşılaşır; karakterlerin ticari değeri vardır. Aktarılan kararda (ekrandan, 01:00:00) bir oyuncunun e-posta hesabına girilip şifresinin değiştirildiği ve oyun karakterlerinin çalındığı bir olayda, delillerin bilişim suçlarından anlayan, tercihen bilgisayar mühendisi bir bilirkişinin raporuyla birlikte değerlendirilmesi gerektiği, ekonomik değer taşısa bile verinin taşınır mal hâline gelmeyeceği ve eylemin 244/4'teki suçu oluşturacağı belirtilmiştir. Buna göre sanal dünyaya ait karakter ve eşyaların hukuka aykırı ele geçirilip erişilmez kılınması 244/2'deki suçu; bunlardan yarar sağlanması, kullanılması ya da başkasına menfaat karşılığı verilmesi 244/4'teki suçu oluşturur.

### 8.6 Madde 245: Banka veya kredi kartlarının kötüye kullanılması

- Başkasına ait bir banka ya da kredi kartını her ne suretle olursa olsun ele geçiren ya da elinde bulunduran, kart sahibinin rızası olmadan kullanarak ya da kullandırarak kendisine ya da başkasına yarar sağlayan kişi üç yıldan altı yıla kadar hapis ve beş bin güne kadar adli para cezasıyla cezalandırılır.
- Başkalarına ait banka hesaplarıyla ilişkilendirerek sahte banka ya da kredi kartı üreten, satan, devreden, satın alan ya da kabul eden kişi üç yıldan yedi yıla kadar hapis ve on bin güne kadar adli para cezasıyla cezalandırılır.
- Sahte oluşturulan ya da üzerinde sahtecilik yapılan bir kartı kullanarak yarar sağlayan kişi, fiil daha ağır cezalı bir suç oluşturmuyorsa, dört yıldan sekiz yıla kadar hapis ve beş bin güne kadar adli para cezasıyla cezalandırılır.
- Birinci fıkradaki suç; hakkında ayrılık kararı verilmemiş eşlerden birinin, üst soy ya da alt soyun, bu derece kayın hısımlarının, evlat edinen ya da evlatlığın ya da aynı konutta birlikte yaşayan kardeşlerin zararına işlenirse ilgili akraba hakkında cezaya hükmolunmaz.
- Birinci fıkradaki fiiller için mal varlığına karşı suçlara ilişkin etkin pişmanlık hükümleri uygulanır.

Sunumdaki açıklamaya göre (ekrandan, 01:05:00) hayali hesaplara bağlı üretilen kartlarla işlem yapılıp doğrudan banka ya da finans kurumunun mal varlığı zarara uğratılmışsa suçun mağduru bankadır. Yargıtay da 245/2 ve 245/3'teki suçlarda adına kart üretilen kişilerin davaya katılma hakkı olmadığına karar vermiş ve mağduru "banka" kabul etmiştir. Sunan öğrenci, bankanın bir güvenlik açığı olmadıkça bankaya karşı tazminat taleplerinin genellikle olumsuz sonuçlandığını aktardı.

### 8.7 Madde 246: Tüzel kişiler hakkında güvenlik tedbiri

Bu bölümdeki suçların işlenmesi suretiyle yararına haksız menfaat sağlanan tüzel kişiler hakkında bunlara özgü güvenlik tedbirlerine hükmolunur. Bunun için tüzel kişinin doğrudan ya da dolaylı biçimde suçun içinde olması gerekir. TCK'nın 20. maddesine göre tüzel kişiler hakkında ceza yaptırımı uygulanamaz, ama kanunda öngörülen güvenlik tedbiri niteliğindeki yaptırımlar saklıdır. Bu tedbirler 60. maddede açıklanır: kamu kurumunun verdiği izne dayanarak faaliyet gösteren bir özel hukuk tüzel kişisinin organ ya da temsilcilerinin katılımıyla, bu iznin kötüye kullanılmasıyla tüzel kişi yararına işlenen kasıtlı suçlardan mahkûmiyet hâlinde iznin iptaline karar verilir; müsadere hükümleri de uygulanır; ancak bu tedbirler işlenen fiile göre daha ağır sonuçlar doğuracaksa hâkim bunlara hükmetmeyebilir. Sunan öğrenciye göre bu maddeler büyük ölçüde hâkimin takdirine bırakılmıştır.

### 8.8 Özel hayatın gizliliği ve fikri haklar

Kanunun kişilere karşı suçlar kısmında 132-140. maddeler arasında haberleşmenin gizliliğinin ihlali, özel hayatın gizliliğine müdahale ve kişisel verilerin korunmasına ilişkin suç tipleri düzenlenir. Sunumda özel hayatın gizliliğinin görüntü ya da ses kaydıyla ihlali ve kişilerin özel hayatına ilişkin görüntü ya da seslerin ifşası ile basın-yayın yoluyla ifşa anıldı.

> **Ders sonrası not:** Sunumda bu hükümler 136. madde olarak anıldı ve basın yoluyla işlenmesinde cezanın "iki katı" olacağı yorumu yapıldı. Özel hayatın gizliliğini ihlal büyük olasılıkla 134. maddededir ve madde metni basın-yayın yoluyla işlenmesi için "aynı cezaya hükmolunur" der; yani ceza iki katına çıkmaz.

Son olarak 5846 sayılı Fikir ve Sanat Eserleri Kanunu (FSEK) ele alındı (ekrandan, 01:10:00). Fikri mülkiyet hakları, şahsa ait ancak maddi nitelikte olmayan fikir ve düşünceler üzerindeki hak ve yetkilerdir. FSEK'te 1995'te yapılan değişiklikle bilişim yazılımları (bilgisayar programları) da eser kavramına alınmıştır; gerekçe, hızla gelişen yazılım sektörünün ürünleri üzerindeki fikri hakların açık ve net biçimde korunmasıdır. Haklar iki gruptur:

- Mali haklar: işleme, çoğaltma, yayma, temsil, işaret, ses ya da görüntü nakline yarayan araçlarla umuma iletim hakkı ve güzel sanat eserlerinin satışından pay alma hakkı.
- Manevi haklar: umuma arz yetkisi, adın belirtilmesi yetkisi ve eserde değişiklik yapılmasını yasaklama yetkisi.

## 9. SSL ve TLS

Aradan sonra hoca, internetin başlangıçta metin tabanlı ve güvenlik temel alınmadan kurulduğunu tekrar hatırlatıp SSL ve TLS'e geçti. Bunlar en sık kullanılan iki güvenlik protokol ailesi olarak düşünülebilir.

Slayta göre SSL/TLS en yaygın kullanılan güvenlik servislerinden biridir, TCP'ye dayanan bir protokol kümesi olarak gerçeklenen genel amaçlı bir servistir ve sonradan RFC 4346 ile internet standardı (TLS) olmuştur (ekrandan, 01:45:00). Hoca bu dokümanın 2006'da yayımlandığını söyledi. İki gerçekleme seçeneği vardır: alttaki protokol kümesinin bir parçası olarak sunulmak ya da belirli paketlere gömülmek. Amaç, alttaki güvenli olmayan TCP'nin üzerine güvenlik için bir katman oluşturmaktır.

### 9.1 Katmanlar içindeki yeri

Hoca TCP/IP katmanlarını hatırlattı: uygulama, taşıma, ağ, bağlantı ve fiziksel katman. Taşıma katmanında TCP ve UDP kullanılır. TCP güvenilir (reliable) bir iletim ortamı sağlar ve bağlantı yönelimlidir (connection oriented). UDP bağlantısızdır, dolayısıyla güvenilmezdir ama hızlıdır; verinin hızlı iletilmesi gerektiğinde kullanılır.

SSL/TLS, ağ katmanındaki IP ve taşıma katmanındaki TCP'nin üzerinde, uygulama katmanına geçmeden önce iki alt katman oluşturur:

- Altta kayıt protokolü (Record protocol).
- Onun üzerinde, kayıt protokolünü kullanan el sıkışma (Handshake), şifre belirtimi değiştirme (Change Cipher Spec), uyarı (Alert) ve kalp atışı (Heartbeat) protokolleri.

### 9.2 TLS oturumu ve TLS bağlantısı

TLS iki ana kavramdan oluşur:

- **TLS oturumu (session):** istemci ile sunucu arasında kurulan bir ilişkidir ve handshake protokolüyle oluşturulur. Oturum kurulurken şifreleme ve güvenlik parametreleri belirlenir. Bir oturumun üzerine birden fazla bağlantı kurulabilir. Her bağlantıda anahtarı yeniden kurup değiştirmek yerine bir oturum oluşturularak bu iş bir kez yapılır ve bu yük ortadan kalkar.
- **TLS bağlantısı (connection):** uygun bir servis sağlayan, eşler arası (peer-to-peer) bir ilişkidir ve şeffaftır. Her bağlantı bir oturumla ilişkilidir.

> **Ders sonrası not:** Hoca TLS oturumunun "three-way handshake" ile kurulduğunu söyledi. Üç yönlü el sıkışma TCP bağlantısının kurulma biçimidir; TLS oturumu ise 12. bölümde anlatılan dört fazlı handshake protokolüyle kurulur.

## 10. TLS kayıt protokolü

Slayttaki şemaya göre (ekrandan, 01:50:00) kayıt protokolünün işleyişi şöyledir:

1. **Application Data:** uygulamanın verisi; bir mesaj, video ya da ses olabilir.
2. **Fragment:** hem TCP'nin hem UDP'nin taşıyabileceği en büyük yük (payload) kapasitesi vardır. Uygulama verisi bu yüke uygun parçalara bölünür (fragmentasyon, bölütleme).
3. **Compress:** daha az yer kaplaması için parça sıkıştırılır.
4. **Add MAC:** sıkıştırılmış veriye bir mesaj doğrulama kodu (Message Authentication Code) eklenir. Hoca bunu önceki şekillerde olduğu gibi bir anahtar ve özet fonksiyonuyla bir kod üretip mesaja eklemek diye anlattı.
5. **Encrypt:** sıkıştırılmış veri ve MAC şifrelenir.
6. **Append SSL Record Header:** şifreli parçanın önüne SSL kayıt başlığı eklenir.

> **Ders sonrası not:** Hoca kayıt başlığında, kullanılan anahtarın alıcının açık anahtarıyla şifrelenmiş hâlinin bulunabileceğini söyledi. TLS kayıt başlığı büyük olasılıkla yalnız içerik tipi, sürüm ve uzunluk alanlarını taşır; anahtar üzerinde anlaşma handshake protokolünde yapılır.

## 11. Change Cipher Spec ve Alert protokolleri

### 11.1 Change Cipher Spec

Şifreleme işlemleri belirlenen anahtarla yapılır, ama belli aralıklarla anahtarın değiştirilmesi gerekir. Karşı tarafa bu değişiklik Change Cipher Spec protokolüyle bildirilir. Bu, TLS'e özgü protokollerin en basitidir: tek baytlık bir mesajdan oluşur ve bu baytın değeri 1'dir. Bu mesajı alan taraf, şifre takımının (cipher suite) değişeceğini anlar.

### 11.2 Alert protokolü

Alert protokolü veri aktarımıyla ilgili uyarıları taşır. Uyarı mesajları da sıkıştırılıp şifrelenir. Her mesaj 2 bayttır:

- Birinci bayt seviyeyi belirtir: uyarı (warning) mı, ölümcül (fatal) bir hata mı.
- İkinci bayt bu özel uyarının kodunu içerir.

Birinci bayttaki seviye fatal ise TLS bağlantıyı hemen sonlandırır. Fatal olmayan, güvenlikle ilgili bir uyarıysa oturum sonlandırılmaz; bağlantıda değişiklikler yapılarak aynı oturumla devam edilebilir.

## 12. Handshake protokolü

Handshake protokolü TLS'in en karmaşık kısmıdır. Uygulama verisi iletilmeden önce bağlantıyı kurar. Sunucu ile istemcinin birbirinin kimliğini doğrulamasını, şifreleme ve MAC algoritmaları üzerinde uzlaşmasını ve şifrelemede kullanılacak anahtarlar üzerinde anlaşmasını sağlar.

Slayttaki şemada protokol dört fazdır (ekrandan, 01:55:00):

| Faz | Yön | Mesajlar | Amaç |
|---|---|---|---|
| 1 | İstemci → sunucu, sunucu → istemci | client_hello, server_hello | Protokol sürümü, oturum kimliği, şifre takımı, sıkıştırma yöntemi ve başlangıç rastgele sayıları dahil güvenlik yeteneklerini belirlemek |
| 2 | Sunucu → istemci | certificate, server_key_exchange, certificate_request, server_hello_done | Sunucu sertifika ve anahtar değişimi gönderebilir, sertifika isteyebilir; hello fazının bittiğini bildirir |
| 3 | İstemci → sunucu | certificate, client_key_exchange, certificate_verify | İstenirse istemci sertifikasını gönderir; anahtar değişimini gönderir; sertifika doğrulaması gönderebilir |
| 4 | İki yönde | change_cipher_spec, finished (önce istemci, sonra sunucu) | Şifre takımını değiştirmek ve el sıkışmayı bitirmek |

Şemadaki nota göre gölgeli aktarımlar (2. fazda certificate, server_key_exchange, certificate_request; 3. fazda certificate ve certificate_verify) isteğe bağlı ya da duruma bağlı mesajlardır ve her zaman gönderilmez.

Hoca dört fazı şöyle özetledi: karşılıklı merhaba mesajlaşması; sunucunun sertifikasını göndermesi; istemcinin sertifikasını göndermesi ve gelen sertifikanın doğrulanması; ardından şifreli veri alışverişinin başlaması.

## 13. Heartbeat protokolü

Heartbeat (kalp atışı), donanımsal ya da yazılımsal olarak periyodik üretilen bir sinyaldir. Normal işleyişin sürdüğünü, sistemdeki tarafların (gönderici ve alıcı ya da bileşenler) normal biçimde senkron çalıştığını gösterir. Yani iletişimin taraflarının erişilebilirliğini izlemek için kullanılır. Hoca protokolün bir RFC dokümanıyla 2012'de tanımlandığını söyledi.

> **Ders sonrası not:** Altyazıda RFC numarası "62-50" olarak geçiyor. Heartbeat eklentisini tanımlayan doküman büyük olasılıkla RFC 6520'dir (2012).

Heartbeat, TLS kayıt protokolü üzerinde çalışır. Kullanımı 1. fazdaki hello mesajlarında belirlenir. İki tür hizmet verir: her bir tarafın hayatta olduğunu kontrol etmek ve boşta (idle) geçen sürelerde bile bağlantının canlı tutulduğunu kontrol etmek.

## 14. TLS'e yönelik saldırılar ve Heartbleed

### 14.1 Saldırı kategorileri

TLS'e yönelik saldırılar dört kategoride toplanır:

- Handshake protokolüne yönelik saldırılar.
- Kayıt protokolüne ve uygulama verisi protokolüne yönelik saldırılar.
- Açık anahtar altyapısına (PKI) yönelik saldırılar.
- Diğer saldırılar.

### 14.2 Heartbleed

Hoca örnek olarak 2014'te keşfedilip raporlanan Heartbleed saldırısını anlattı. Bu saldırı TLS'in tasarımındaki bir eksiklikten değil, yazılım gerçeklemesindeki bir zayıflıktan kaynaklanır ve heartbeat protokolünün istismar (exploit) edilmesidir.

Slayttaki şema iki durumu karşılaştırır (ekrandan, 02:00:00):

- **(a) TLS Heartbeat protokolünün normal işleyişi:** İstemci bir heartbeat isteği mesajı ve bir yük gönderir. Sunucu yükü çıkarıp yanıt mesajına koyar ve geri gönderir. İstemci, gelen yükün gönderdiğiyle aynı olduğunu kontrol ederek karşı tarafın hayatta olduğunu anlar.
- **(b) Heartbleed istismarı:** İstemci bozuk bir heartbeat gönderir: yük küçüktür ama büyük gösterilmiştir. Sunucu yükün büyük olduğunu beklediği için yanıta bellekteki başka verileri de koyar. İstemcinin aldığı yanıtta TLS özel anahtarları, kimlik doğrulama çerezleri, parolalar ve kimlik bilgileri bulunabilir.

Hocanın anlatımıyla: İstemci yükün arkasına dolgu koyarken dolgunun büyüklüğünü de bildirir, örneğin "64 KB'lık dolgu koyuyorum" der, ama gerçekte koymaz. Sunucu cevap verirken kendi bilgilerini koyar, sonra 64 KB'lık veriyi istemciden almış gibi RAM'in o bölgesinde ne kadar bilgi varsa onu koyup gönderir. Bu bilgiler başka kullanıcılara, başka uygulamalara ya da işletim sistemine ait olabilir; istemci bunları açık hâliyle elde eder.

Hoca Heartbleed'i tampon taşması (buffer overflow) saldırısına benzetti: orada da tamponun boyutu kontrol edilmediği için bellekte sonraki bölgelere ulaşılır ve çalıştırılabilir parçalarla başka program koşturulabilir. Heartbleed de benzer bir zayıflık ve onun istismarıdır.

> **Ders sonrası not:** Hoca bir yerde Heartbleed'i handshake protokolündeki bir yazılım zayıflığı diye andı. Zayıflık büyük olasılıkla OpenSSL kütüphanesinin heartbeat eklentisi gerçeklemesindeydi; şemada da istismar heartbeat mesajları üzerinden gösterilir.

## 15. HTTPS

HTTPS (HTTP over SSL), web tarayıcısı ile web sunucusu arasında güvenli iletişim için HTTP ile SSL/TLS'in birleşimidir. Adresi `https://` ile başlayan web siteleri HTTPS desteği verir. HTTPS'te HTTP verisi, bir TLS istemcisi ile TLS sunucusu arasındaki bağlantı üzerinden iletilir.

<!-- BELİRSİZ: hoca 02:01:36 civarında "arama motorları HTTPS'i desteklemiyor" gibi bir cümle kurdu; altyazı bozuk, kastedilen anlaşılamadı ve HTTPS slaytının karesi yok -->

> **Ek bilgi (derste anlatılmadı):** Günümüzde bütün yaygın web tarayıcıları HTTPS'i destekler; HTTPS kullanılıp kullanılamayacağı sunucunun HTTPS desteğine bağlıdır.

## 16. IPsec

### 16.1 IPv4'ün sınırları

IPv4 güvenlik ihtiyaçlarına göre tasarlanmış bir protokol değildir. 32 bitlik adreslerle $2^{32}$ tekil adres üretilebilir; adresler sınıflara ayrılır ve bazı bölgeler yeniden kullanım için dinamik olarak ayrılmıştır. Ama hiçbir zaman güvenlik birinci amaç olmamıştır. Bu yüzden güvenlik, TCP katmanının üzerinde S/MIME, Kerberos, SSL ve HTTPS gibi mekanizmalarla sağlandı. IPv6 ise IPsec'i doğrudan destekler.

> **Ders sonrası not:** Altyazıda adres sınıfları "A, B, C, D, E, F" diye sayılıyor. IPv4 adres sınıfları A, B, C, D ve E'dir.

### 16.2 IPsec'in sağladıkları

IPsec bir güvenlik duvarında ya da yönlendiricide uygulandığında, sınırı geçen bütün trafiğin güvenli parametrelerle iletilmesini sağlar ve atlatılmasını (bypass) önler. Uçtan uca güvenlik sağlanır ama bu, son kullanıcıya şeffaftır. Böylece güvenli bir iletim ortamı ve güvenli bir yönlendirme mimarisi elde edilir.

Slayta göre IPsec'in kapsamı şöyledir (ekrandan, 02:05:00):

- İki ana işlev: birleşik kimlik doğrulama/şifreleme işlevi olan ESP (Encapsulating Security Payload) ve anahtar değişimi işlevi.
- Ayrıca yalnız kimlik doğrulama yapan, AH (Authentication Header) ile gerçeklenen bir işlev vardır. Mesaj doğrulamasını ESP de sağladığı için AH, IPsecv3'te geriye uyumluluk için tutulur ama yeni uygulamalarda kullanılmamalıdır.
- VPN'ler hem kimlik doğrulamayı hem şifrelemeyi ister; VPN kullanarak ikisi tek yapı altında birleştirilir.
- Tanım oldukça karmaşıktır; birden fazla RFC vardır: 2401, 4302, 4303, 4306.

Hoca IPsec için tek bir RFC olmadığını, her uygulama için birden fazla dokümanın incelenmesi gerektiğini söyledi: RFC 2401 internet protokolü için güvenlik mimarisi (1998), RFC 4302 IP kimlik doğrulama başlığının IP paketlerine eklenmesi (2005), RFC 4306 internet anahtar değişimi (IKE) protokolü.

> **Ek bilgi (derste anlatılmadı):** Slayttaki listede bulunan RFC 4303, ESP'yi tanımlayan dokümandır; derste ayrıca açıklanmadı.

### 16.3 Güvenlik ilişkisi

Hoca, alıcı ile gönderici arasında güvenli trafik için tek yönlü bir ilişkiden söz edildiğini anlattı; iki yönlü güvenlik gerekiyorsa iki yönlü bir ilişki, yani iki ayrı ilişki gerekir. Bir güvenlik ilişkisi üç parametreyle tanımlanır: güvenlik parametre indeksi (Security Parameter Index, SPI), IP hedef adresi ve protokol tanımlayıcısı.

### 16.4 ESP biçimi

Yük (payload), başlıklar dışında paketin taşıdığı anlamlı veridir, yani uygulama verisidir. Bunu güvenli hâle getirmek için yük kısmına ESP eklenir. Hoca ESP biçiminde şu alanları andı: güvenlik parametre indeksi, paketin sıra numarası, yük verisi, dolgu (padding) ve dolgu uzunluğu. Dolgu, yükü gereken boyuta tamamlamak için eklenir; dolgu uzunluğu alanı alıcıya verinin ne kadarının dolgu olduğunu bildirir.

<!-- BELİRSİZ: ESP biçimi slaytının karesi yok; hocanın dolgunun hangi boyuta tamamlandığı ve biçimin son alanları hakkında söyledikleri altyazıda bozuk -->

## 17. Taşıma kipi ve tünel kipi

IPsec iki kipte çalışır: taşıma (transport) kipi ve tünel (tunnel) kipi. Slayttaki karşılaştırma şöyledir (ekrandan, 02:10:00):

| Taşıma kipi | Tünel kipi |
|---|---|
| Korumayı IP paketinin yüküne uygular | IP paketinin tamamını korur |
| Genelde iki uç bilgisayar (host) arasındaki uçtan uca iletişimde kullanılır | Özgün paketin tamamı, bir IP ağının bir noktasından diğerine bir tünel içinde taşınır |
| ESP, IP yükünü şifreler ve isteğe bağlı olarak doğrular, ama IP başlığını korumaz | Güvenlik ilişkisinin bir ya da iki ucu güvenlik geçidi (security gateway) olduğunda kullanılır |
| | Güvenlik duvarları arkasındaki ağlarda bulunan bilgisayarlar, IPsec uygulamadan güvenli iletişim kurabilir |

Hoca farkı şöyle anlattı: Taşıma kipinde giden ve gelen her paket ayrı ayrı güvenli hâle getirilir. Tünel kipinde ise uçtan uca bir tünel kurulur; tünel içinden akan veriler şifrelenerek gider, dolayısıyla tünelden geçen her IP paketi güvenlidir. Bütün paket özgün hâliyle tünel içinden gönderilir; uçlarda güvenlik geçitleri oluşturulmuş olur.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:20:00): RFC 822 tamamen metin tabanlıdır ve mesajı ASCII metin kabul eder. Bu ASCII tabanlı e-posta biçimi üzerinden resim, belge, video, ses ya da çalıştırılabilir program nasıl gönderilir?

> **Cevap (derste verildi):** MIME, mesaj gövdesi hakkında bilgi veren yeni başlık alanları ve gövde tanımları ekleyerek eklerin gönderilmesini sağlar. İkili veri, SMTP'nin taşıyabileceği ASCII metne kodlanır (ör. radix-64) ve alıcı tarafta özgün hâline geri çevrilir.

**Soru 2** (derste sözlü, 00:26:26): İmza, mesajın SHA-256 özetinden göndericinin gizli anahtarıyla üretiliyor. Mesaj değişirse ya da anahtar farklıysa aynı imzayı üretmek mümkün müdür?

> **Cevap (derste verildi):** Hayır. İmza mesaja ve imzalayan anahtara bağlıdır; bu yüzden imza başka bir mesaja taşınamaz.

**Soru 3** (derste sözlü, 00:28:40): Alıcının açık anahtarıyla şifrelenmiş bir veri neyle çözülebilir?

> **Cevap (derste verildi):** Yalnız alıcının özel (gizli) anahtarıyla.

**Soru 4** (derste sözlü, 00:34:45 ve 00:36:09): Radix-64 kodlamasında 3 baytlık bir blok kaç bittir ve kaç sembole dönüşür? Veri 3 baytın katı değilse çıktı nasıl 4'ün katına tamamlanır?

> **Cevap (derste verildi):** 3 bayt 24 bittir; 6'şar bitlik 4 gruba bölünür ve 4 ASCII sembolüne dönüşür. Eksik kalan kısımlar `=` sembolüyle doldurulur; alıcı `=` işaretlerini atarak çözer.

## Dersin Toparlaması

Bu derste, güvenlik düşünülmeden ve metin tabanlı olarak tasarlanmış internet protokollerine güvenliğin nasıl sonradan eklendiği katman katman incelendi. Uygulama katmanında S/MIME, e-postayı SHA-256 özeti üzerinde RSA/DSA imzası, tek seferlik simetrik anahtarla AES şifrelemesi ve bu anahtarın alıcının açık RSA anahtarıyla zarflanması yoluyla güvenli hâle getirir; şifreli ikili veri radix-64 ile ASCII'ye çevrilerek SMTP üzerinden taşınır. DKIM aynı fikri etki alanı düzeyine taşır ve alıcının DNS üzerinden anahtar sorgulamasıyla doğrulama yapar. Taşıma katmanının üzerinde SSL/TLS, kayıt protokolü ve onun üzerindeki handshake, change cipher spec, alert ve heartbeat protokolleriyle güvenli bir kanal kurar; HTTPS bu kanalın web için kullanımıdır. Heartbleed örneği, sağlam bir protokol tasarımında bile gerçeklemedeki bir uzunluk kontrolü eksikliğinin bellek sızıntısına yol açabileceğini gösterdi. Ağ katmanında ise IPsec, ESP, AH ve anahtar değişimi işlevleriyle, taşıma ya da tünel kipinde, kullanıcıya şeffaf uçtan uca güvenlik sağlar.

Dersin ortasındaki öğrenci sunumu, teknik güvenlik önlemlerinin hukuki karşılığını gösterdi: Türk Ceza Kanunu'nun 243-246. maddeleri bilişim sistemine girmeyi, sistemi engelleme ve verileri değiştirmeyi, kart sahtekârlığını ve tüzel kişilerin sorumluluğunu düzenler; Fikir ve Sanat Eserleri Kanunu ise bilgisayar programlarını eser olarak korur.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
