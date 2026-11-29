# Ders 12 Çalışma Özeti

## Genel Konular

- Bölüme giriş: internet güvenlik protokolleri ve standartları
  - İnternet protokolleri başlangıçta askeri amaçlı, cihazların ve kullanıcıların güvenilir kabul edildiği kapalı bir ağ için tasarlandı. Bu yüzden güvenlik ve güvenilirlik tasarımın temel hedefi değildi; protokoller metin (ASCII) tabanlıdır.
  - İnternet yaygınlaşıp kullanıcı sayısı ve uygulama alanları arttıkça güvenlik sorun hâline geldi. Mevcut protokollerin üzerine güvenlik protokolleri ve standartları "giydirildi".
  - Dersin planı: güvenli e-posta (MIME ve S/MIME), etki alanı anahtarlı kimliği doğrulanmış posta (DKIM), TCP üzerine kurulu SSL/TLS, HTTPS, IPv4 ve IPv6'da güvenlik (IPsec).
- MIME ve S/MIME (ekrandan, 00:20:00)
  - RFC 822, internet e-posta biçimini tanımlar: To, From, Subject gibi basit başlıklar ve ASCII metin gövdesi. Bu standart 1982'den beri kullanılır.
  - MIME (Multipurpose Internet Mail Extensions), RFC 822'ye bir eklentidir. Mesaj gövdesi hakkında bilgi veren yeni başlık alanları tanımlar; böylece resim, video, ses ve çalıştırılabilir dosya gibi ekler ASCII tabanlı e-postayla gönderilebilir.
  - S/MIME (Secure/MIME), MIME'a güvenlik eklenmiş biçimidir. RSA Data Security'nin teknolojisine dayanır. E-postayı imzalama ve/veya şifreleme olanağı verir.
  - İmzalı bir mesaj iki parçadan oluşur: mesaj gövdesi ve imza. Bu yüzden S/MIME'da çok parçalı (multipart) içerik tipleri vardır.
  - S/MIME işlevleri: zarflanmış veri (enveloped data), imzalı veri (signed data), açık imzalı veri (clear-signed data), imzalı ve zarflanmış veri.
- S/MIME işlevsel akışı (ekrandan, 00:25:00)
  - Gönderici: mesajı kendi özel anahtarıyla imzalar (ör. RSA/SHA-256) ve imzayı mesaja ekler. Mesaj ile imzayı tek seferlik bir gizli anahtarla şifreler (ör. AES-128/CBC). Bu gizli anahtarı alıcının açık anahtarıyla şifreler (ör. RSA) ve mesaja ekler.
  - Alıcı: kendi özel anahtarıyla gizli anahtarı çözer (RSA), bu anahtarla mesaj ve imzayı çözer (AES-128/CBC), göndericinin açık anahtarıyla imzayı doğrular.
- İmzalı ve açık imzalı veri (ekrandan, 00:30:00)
  - Tercih edilen imza algoritmaları: SHA-256 özeti üzerinde RSA ya da DSA imzası.
  - Mesaj SHA-256 ile 256 bitlik sabit uzunlukta bir özete dönüştürülür. Özet mesaja özgüdür; mesajı değiştirip aynı özeti elde etmek pratikte imkânsızdır.
  - Özet, göndericinin özel RSA anahtarıyla şifrelenir; sonuç dijital imzadır ve mesaja eklenir.
  - Alıcı mesajın özetini kendisi yeniden hesaplar, imzayı göndericinin açık anahtarıyla çözer ve iki özeti karşılaştırır. Eşitse mesaj değişmemiştir ve o kişi tarafından imzalanmıştır.
  - Yalnız 256 bitlik bir blok şifrelenip çözüldüğü için işlem hızlıdır.
- Zarflanmış veri ve radix-64 (ekrandan, 00:35:00)
  - Varsayılan algoritmalar AES ve RSA'dır. S/MIME her mesaj için yeni bir sözde rastgele gizli anahtar (oturum anahtarı) üretir; mesaj bu anahtarla AES ile şifrelenir, anahtar alıcının açık RSA anahtarıyla şifrelenip mesajla birlikte gönderilir.
  - Alıcı özel RSA anahtarıyla gizli anahtarı, sonra bu anahtar ve AES ile düz metni elde eder.
  - SMTP ASCII metin taşıdığı için şifreli ikili veri radix-64 kodlamasıyla ASCII'ye çevrilir: veri 3 baytlık (24 bit) bloklara, her blok 6 bitlik 4 gruba bölünür, her grup 64 sembollük alfabeden bir ASCII karaktere eşlenir. Çıktı 4'ün katıdır; eksik kalan kısım `=` ile doldurulur.
- DKIM (DomainKeys Identified Mail)
  - E-postayı tek tek kullanıcı anahtarları yerine bir etki alanı (domain) çerçevesinde imzalayan ve sorumluluğu o etki alanına veren internet standardı: RFC 4871.
  - Gmail, Yahoo Mail gibi büyük e-posta sağlayıcıları, ISS'ler ve büyük firmalar kullanır.
  - Gönderen etki alanı mesajı imzalar; alıcı taraf, imzayı doğrulamak için gönderen etki alanının DNS sunucusuna anahtar sorgusu yapar ve doğrulama başarılıysa mesajı alıcının gelen kutusuna bırakır.
- İnternet posta mimarisi (ekrandan, 00:40:00)
  - Mesaj kullanıcı ajanı (MUA) → ESMTP (gönderim) → posta gönderim ajanı (MSA) → SMTP → mesaj aktarım ajanları (MTA) → posta teslim ajanı (MDA) → mesaj deposu (MS) → IMAP/POP → alıcının MUA'sı.
  - MSA, MTA ve MDA birlikte mesaj işleme sistemini (MHS) oluşturur.
- Türkiye'de bilişim suçları ve fikri-sınai haklar (bir öğrencinin sunumu)
  - Dünyada bilişim suçları iki yolla düzenlenir: ayrı bir özel kanunla ya da mevcut ceza kanununa madde eklenerek. Türkiye karma bir yapı izler.
  - 765 sayılı eski TCK'ya 1991'de "Bilişim Alanında Suçlar" bölümü eklendi. Bu düzenlemede sisteme girip veri almayan kişinin eylemi suç sayılmıyordu.
  - 5237 sayılı yeni TCK'da bilişim suçları (ekrandan, 00:50:00): m.243 bilişim sistemine girme, m.244 sistemi engelleme, bozma, verileri yok etme veya değiştirme, m.245 banka veya kredi kartlarının kötüye kullanılması, m.246 tüzel kişiler hakkında güvenlik tedbiri uygulanması.
  - Yeni kanunda veri alınmasa bile sisteme hukuka aykırı girmek suçtur; "bilgileri otomatik işleme tabi tutan sistem" ifadesi yerine "bilişim sistemi" kavramı kullanılır.
  - 5846 sayılı Fikir ve Sanat Eserleri Kanunu'na 1995'te yapılan değişiklikle bilgisayar programları da eser kavramına alındı (ekrandan, 01:10:00). Haklar mali haklar ve manevi haklar olarak ikiye ayrılır.
- SSL ve TLS (ekrandan, 01:45:00)
  - En yaygın güvenlik servislerinden biridir; TCP'ye dayanan bir protokol kümesi olarak uygulanır. TLS, RFC 4346 ile internet standardı oldu.
  - İki uygulama seçeneği vardır: alttaki protokol kümesinin parçası olarak sunmak ya da belirli paketlere gömmek.
  - Taşıma katmanı (TCP) ile uygulama katmanı arasında iki alt katman oluşturur: altta kayıt (record) protokolü; üstünde el sıkışma (handshake), şifre belirtimi değiştirme (change cipher spec), uyarı (alert) ve kalp atışı (heartbeat) protokolleri.
  - TLS oturumu (session): istemci ile sunucu arasında el sıkışma protokolüyle kurulan ilişkidir; şifreleme ve güvenlik parametreleri bir kez belirlenir ve birden fazla bağlantı tarafından paylaşılır. TLS bağlantısı (connection): geçici, eşler arası (peer-to-peer) bir ilişkidir; her bağlantı bir oturumla ilişkilidir.
- TLS kayıt protokolü (ekrandan, 01:50:00)
  - Uygulama verisi parçalara bölünür (fragment), sıkıştırılır (compress), MAC eklenir (add MAC), şifrelenir (encrypt) ve SSL kayıt başlığı eklenir (append SSL record header).
- Change Cipher Spec ve Alert protokolleri
  - Change Cipher Spec en basit TLS protokolüdür: değeri 1 olan tek baytlık bir mesajdır. Karşı tarafa şifre takımının (cipher suite) değişeceğini bildirir.
  - Alert mesajları da sıkıştırılıp şifrelenir. Her mesaj 2 bayttır: ilk bayt seviyeyi (uyarı ya da ölümcül/fatal), ikinci bayt uyarının kodunu belirtir. Seviye fatal ise TLS bağlantıyı hemen sonlandırır.
- Handshake protokolü (ekrandan, 01:55:00)
  - TLS'in en karmaşık kısmıdır. Uygulama verisi gönderilmeden önce sunucu ile istemcinin birbirini doğrulamasını, şifreleme ve MAC algoritmaları ile kullanılacak anahtarlar üzerinde anlaşmasını sağlar.
  - Dört faz: (1) client_hello / server_hello ile güvenlik yeteneklerinin belirlenmesi; (2) sunucunun sertifika, anahtar değişimi, sertifika isteği ve server_hello_done göndermesi; (3) istemcinin sertifika (istenirse), client_key_exchange ve certificate_verify göndermesi; (4) iki tarafın change_cipher_spec ve finished mesajlarıyla el sıkışmayı bitirmesi.
- Heartbeat protokolü
  - Periyodik olarak üretilen bir sinyaldir; tarafların hayatta ve erişilebilir olduğunu, boşta kalınan sürelerde bile bağlantının canlı olduğunu kontrol eder. TLS kayıt protokolü üzerinde çalışır.
- TLS'e yönelik saldırılar ve Heartbleed (ekrandan, 02:00:00)
  - Saldırı kategorileri: el sıkışma protokolüne, kayıt ve uygulama verisi protokollerine, PKI'ya yönelik saldırılar ve diğer saldırılar.
  - Heartbleed (2014) TLS tasarımındaki değil, yazılım gerçeklemesindeki bir zayıflıktır. İstemci küçük bir yük gönderip yükün büyük olduğunu (ör. 64 KB) beyan eder; sunucu uzunluğu kontrol etmeden bellekten o kadar veri kopyalayıp geri gönderir. Böylece özel anahtarlar, oturum çerezleri, parolalar gibi bellek verileri sızar. Mantığı tampon taşmasına benzer.
- HTTPS
  - HTTP ile SSL/TLS'in, web tarayıcısı ile web sunucusu arasında güvenli iletişim için birleşimidir. Adresi `https://` ile başlar; HTTP verisi bir TLS istemci-sunucu bağlantısı üzerinden iletilir.
- IPsec (ekrandan, 02:05:00)
  - IPv4 güvenlik amacıyla tasarlanmadı (32 bitlik adres, sınıflar). IPv6 IPsec'i doğrudan destekler.
  - Güvenlik duvarına ya da yönlendiriciye uygulandığında sınırı geçen bütün trafiğe güçlü güvenlik sağlar, atlatılmayı önler ve son kullanıcıya şeffaftır.
  - İki ana işlev: birleşik kimlik doğrulama/şifreleme işlevi olan ESP (Encapsulating Security Payload) ve anahtar değişimi. Yalnız kimlik doğrulama için AH (Authentication Header) de vardır. VPN'ler hem kimlik doğrulamayı hem şifrelemeyi ister.
  - Tanımı karmaşıktır ve birden fazla RFC'ye dağılmıştır: 2401, 4302, 4303, 4306.
  - Güvenlik ilişkisi (SA) tek yönlüdür; iki yönlü güvenli trafik için iki SA gerekir. SA'yı tanımlayan üç parametre: güvenlik parametre indeksi (SPI), IP hedef adresi ve protokol tanımlayıcısı.
  - ESP biçimi: güvenlik parametre indeksi, sıra numarası, yük verisi, dolgu (padding) ve dolgu uzunluğu alanları derste anıldı. Dolgu, yükü gereken boyuta tamamlar; dolgu uzunluğu alıcıya ne kadarının dolgu olduğunu bildirir. <!-- BELİRSİZ: hocanın dolgu hedef boyutu ve ESP biçiminin son alanları için söyledikleri altyazıda bozuk; ESP slaytının karesi yok -->
- Taşıma (transport) ve tünel (tunnel) kipi (ekrandan, 02:10:00)
  - Taşıma kipi: korumayı IP paketinin yüküne uygular; genelde iki uç bilgisayar arasındaki uçtan uca iletişimde kullanılır; ESP yükü şifreler (isteğe bağlı doğrular), IP başlığını korumaz.
  - Tünel kipi: IP paketinin tamamını korur; özgün paket bir IP ağının bir noktasından diğerine tünel içinde taşınır; güvenlik ilişkisinin bir ya da iki ucu güvenlik geçidiyse kullanılır; güvenlik duvarı arkasındaki bilgisayarlar IPsec uygulamadan güvenli iletişim kurabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- İnternet güvenlik için tasarlanmadı
  - Bütün internet protokolleri metin tabanlıdır ve güvenlik sonradan katmanlar hâlinde eklendi. S/MIME, DKIM, SSL/TLS, HTTPS ve IPsec bu eklemelerin örnekleridir.
- İmzayı mesaja bağlamak
  - Mesajdan bağımsız bir imza, kâğıttaki imzanın kesilip başka belgeye yapıştırılması gibi başka mesajlarda kullanılabilir. Bunu önlemek için imza, mesajın özetinden üretilir; mesaj değişirse imza tutmaz.
- Şifreli mesaj da ASCII olarak gider
  - S/MIME'da mesaj şifrelense de SMTP hâlâ ASCII metin taşır. Bu yüzden şifreli veri radix-64 ile ASCII'ye çevrilir ve çıktı 4 karakterin katıdır; eksik kısım `=` ile tamamlanır.
- Zarf benzetmesi
  - Mektup zarfa konup adres yazılarak gönderilir; içerik kapalı zarfın içindedir. Zarflanmış veride de şifreli içerik ve onu çözen anahtar (alıcının açık anahtarıyla şifrelenmiş olarak) birlikte gönderilir.
- Oturum ile anahtar yükünü azaltmak
  - TLS'te güvenlik parametreleri bir oturumda bir kez belirlenir; her bağlantıda anahtarı yeniden kurmak yerine oturum paylaşılır.
- Heartbleed bir protokol tasarım hatası değildir
  - Zayıflık, gelen uzunluk alanının kontrol edilmemesinden doğan bir yazılım hatasıdır; tampon taşması saldırılarına benzer.

## Kısa Tekrar Notları

- RFC 822: ASCII metin e-posta biçimi. MIME: resim, ses, video gibi ekler için yeni başlık alanları. S/MIME: MIME + imzalama/şifreleme.
- S/MIME gönderici: imzala (RSA/SHA-256) → tek seferlik anahtarla şifrele (AES-128/CBC) → anahtarı alıcının açık anahtarıyla şifrele (RSA).
- S/MIME alıcı: özel anahtarla oturum anahtarını çöz → AES ile mesajı çöz → göndericinin açık anahtarıyla imzayı doğrula.
- Dijital imza: SHA-256 özeti + göndericinin özel anahtarıyla RSA/DSA. Doğrulama: özeti yeniden hesapla, imzayı açık anahtarla çöz, karşılaştır.
- Radix-64: 3 bayt = 24 bit → 4 × 6 bit → 4 ASCII karakter; dolgu `=`.
- DKIM (RFC 4871): etki alanı düzeyinde imza; alıcı DNS'ten anahtarı sorgular.
- Posta mimarisi: MUA → MSA → MTA'lar → MDA → MS → MUA (SMTP, ESMTP, IMAP/POP).
- TLS katmanları: kayıt protokolü; üstünde handshake, change cipher spec, alert, heartbeat.
- Kayıt protokolü: parçala → sıkıştır → MAC ekle → şifrele → başlık ekle.
- Change Cipher Spec: tek bayt, değeri 1. Alert: 2 bayt (seviye + kod); fatal → bağlantı kapanır.
- Handshake 4 faz: hello'lar; sunucu sertifika/anahtar; istemci sertifika/anahtar/doğrulama; change_cipher_spec + finished.
- Heartbleed: beyan edilen yük uzunluğu kontrol edilmez, sunucu belleği sızar (en çok 64 KB).
- HTTPS = HTTP over SSL/TLS.
- IPsec: ESP (doğrulama + şifreleme), AH (yalnız doğrulama), anahtar değişimi; RFC 2401/4302/4303/4306.
- SA: tek yönlü; SPI + IP hedef adresi + protokol tanımlayıcısı.
- Taşıma kipi: yalnız yük korunur. Tünel kipi: bütün paket korunur, güvenlik geçitleri arasında.
- TCK m.243-246: bilişim sistemine girme; engelleme/bozma/veri değiştirme; banka/kredi kartı kötüye kullanımı; tüzel kişilere güvenlik tedbiri.

## Detaylı Açıklamalar

- Güvenli e-postanın mantığı
  - SMTP ve RFC 822, gönderici, alıcı, konu ve ASCII metin gövdesinden oluşan basit bir mesaj varsayar. Günümüzde e-postaya resim, video, ses ve çalıştırılabilir dosya eklenebilmesi, MIME'ın tanımladığı ek başlık alanları ve gövde tanımları sayesindedir. Mesaj kullanıcı ajanında yazılan mesaj ESMTP ile gönderilir, arka planda SMTP'nin taşıyabileceği ASCII biçimine çevrilir ve alıcı tarafta tekrar özgün hâline getirilir.
  - S/MIME bu biçimin üzerine şifreleme ve imza ekler. Hocanın anlattığı akışta önce mesaj imzalanır ve imza mesajın arkasına eklenir. Sonra gönderici kendi ürettiği tek seferlik bir anahtarla mesaj ve imzayı birlikte simetrik olarak şifreler (ör. AES-128). Bu anahtar da alıcının açık anahtarıyla şifrelenip "zarfa" konur. Alıcı tarafta asimetrik şifrelemenin kuralı işler: açık anahtarla şifrelenen veri yalnız alıcının özel anahtarıyla çözülebilir. Alıcı önce simetrik anahtarı elde eder, onunla mesaj ve imzayı çözer, sonra göndericinin açık anahtarıyla imzayı doğrular.
  - İmzanın doğrulanması: alıcı gelen mesajın SHA-256 özetini kendisi hesaplar ve imzadan çözdüğü özetle karşılaştırır. İki değer aynıysa belge değişmemiştir ve gönderici tarafından imzalanmıştır. Bu basit ve sistematik çözüm, güvensiz ve metin tabanlı SMTP üzerinden güvenli iletişim sağlar.
  - Ders sonrası not: Hoca imza özetini "mesajın ve gizli anahtarın fonksiyonu" diye anlattı. SHA-256 özeti yalnız mesaja bağlıdır; anahtara bağlı olan, özetin özel anahtarla şifrelenmesiyle elde edilen imzadır.
  - Ders sonrası not: Hoca alıcı tarafını anlatırken bir yerde "simetrik anahtarla mesajı şifreledik" dedi; kastedilen, mesajın şifresinin bu anahtarla çözülmesidir (slayttaki akışta "Decrypt (AES-128/CBC)").
- Radix-64 kodlaması
  - Radix-64'te $2^6 = 64$ farklı ASCII sembolü vardır. Şifreli ikili veri 3 baytlık (24 bit) bloklara ayrılır, her blok 6'şar bitlik 4 gruba bölünür ve her grup bir sembole eşlenir. Böylece 3 baytlık ikili veri 4 ASCII karaktere dönüşür ve SMTP üzerinden metin olarak gönderilebilir. Veri 3 baytın katı değilse eksik kalan yer `=` sembolüyle doldurulur; alıcı `=` işaretlerini atıp her 4 sembolü 3 bayta geri çevirir.
  - Ders sonrası not: Hoca bir yerde "altı byte'lık alt gruplar" ve "64 bitlik radix-64" dedi; doğrusu 6 bitlik gruplar ve 64 sembollük alfabedir.
- DKIM
  - Bir firmanın her personeline ayrı anahtar vermek yerine e-posta sistemi etki alanı düzeyinde güvenli hâle getirilir; personel firma adına posta gönderir ve sorumluluk etki alanındadır. Mesaj kullanıcı ajanında yazılır, SMTP ile gönderim ajanına gider ve etki alanı tarafından imzalanır. Alıcı taraf, mesajın gerçekten o etki alanından geldiğini doğrulamak için gönderen etki alanının DNS sunucusuna anahtar sorgusu yapar.
- SSL/TLS'in yapısı
  - TCP/IP katmanları uygulama, taşıma, ağ, bağlantı ve fiziksel katmandır. Taşıma katmanında TCP güvenilir ve bağlantı yönelimli, UDP bağlantısız, güvenilmez ama hızlıdır. SSL/TLS, güvenli olmayan TCP'nin üzerinde, uygulama katmanının altında iki alt katman oluşturur.
  - Kayıt protokolünde uygulama verisi (mesaj, video, ses fark etmez) TCP'nin taşıyabileceği yük boyutuna uygun parçalara bölünür, daha az yer kaplaması için sıkıştırılır, bütünlük için bir MAC eklenir, şifrelenir ve kayıt başlığı eklenir.
  - Ders sonrası not: Hoca TLS oturumunun "three-way handshake" ile kurulduğunu söyledi. Üç yönlü el sıkışma TCP bağlantısının kuruluşudur; TLS oturumu yukarıdaki dört fazlı handshake protokolüyle kurulur.
  - Ders sonrası not: Hoca kayıt başlığında, alıcının açık anahtarıyla şifrelenmiş anahtarın bulunabileceğini söyledi. TLS kayıt başlığı büyük olasılıkla yalnız içerik tipi, sürüm ve uzunluk alanlarını taşır; anahtar değişimi handshake protokolünde yapılır.
- Heartbeat ve Heartbleed
  - Normal işleyişte istemci bir heartbeat isteği ve bir yük gönderir; sunucu yükü aynen geri yollar, istemci yükün aynı geldiğini kontrol ederek karşı tarafın hayatta olduğunu anlar. Heartbleed'de istemci yükün boyutunu (ör. 64 KB) beyan eder ama gerçekte çok küçük bir yük koyar. Sunucu boyutu kontrol etmediği için bellekte o bölgede ne varsa (başka uygulamaların ve işletim sisteminin verileri, TLS özel anahtarları, kimlik doğrulama çerezleri, parolalar) yanıta koyup gönderir.
  - Ders sonrası not: Hoca Heartbleed'i bir yerde handshake protokolündeki yazılım zayıflığı diye andı; zayıflık büyük olasılıkla OpenSSL'in heartbeat eklentisi gerçeklemesindeydi.
- IPsec kipleri
  - Taşıma kipinde her paket ayrı ayrı güvenli hâle getirilir; ESP yükü korur, başlık açıktır. Tünel kipinde uçtan uca bir tünel kurulur, bütün özgün paket şifrelenip tünel içinde taşınır; uçlardan biri ya da ikisi güvenlik geçidi olduğunda kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
