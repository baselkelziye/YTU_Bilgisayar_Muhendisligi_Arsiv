# Ders 1 Çalışma Özeti: Bilgisayar Güvenliği Problemi, Saldırı Ekonomisi ve Güven Zinciri

## Genel Konular

- Bilgisayar güvenliği neden bir problemdir?
  - Slayttaki üç temel neden: hatalı yazılımların çokluğu, sosyal mühendisliğin çok etkili olması ve zafiyet bulup kullanmaktan para kazanılabilmesi (ekrandan, 00:20:00).
  - Para kazanma tarafı üç pazara ayrılır: exploit pazarı, ele geçirilmiş makine pazarı (PPI, pay-per-install) ve ele geçirilmiş makinelerden kazanç sağlamanın çeşitli yolları (ekrandan, 00:25:00).
- Hata ile zafiyet ayrımı
  - Tek satırlık "hello world" dışında her uygulamada hata vardır. Hatalar yanlış algoritmik yaklaşımdan, sorunlu bir kütüphaneden ya da mesajlaşma/etkileşim tasarımında güvenliğin gözetilmemesinden kaynaklanabilir.
  - Uygulamanın normal akışını değiştirmeye izin vermeyen hatalar düşük risklidir. Akışı değiştirip saldırganın kendi kodunu çalıştırmasına izin veren hatalar zafiyettir ve çok tehlikelidir.
- Zafiyet istatistikleri
  - 2019'da en çok farklı (distinct) zafiyet içeren ürünler listesinde Android, Debian, Windows 10 / Server 2016, Windows Server 2019, Acrobat, cPanel, Windows 7 / Server 2008 gibi yaygın ürünler yer alır. <!-- BELİRSİZ: Tablo karesi yok; sayılar (Android 414, Debian 360, Windows 10 357, Windows Server 2019 351, Acrobat 342, cPanel 321, Windows 7 250, Windows Server 2008 248) yalnız altyazıdan alındı. -->
  - Kaspersky Security Bulletin 2017'ye göre istismar edilen uygulamalar: Browser %42.56, Android %27.13, Office %17.63, Java %6.95, Adobe Flash %4.51, PDF %1.22 (ekrandan, 00:30:00).
- Vaka çalışması: Zoom istemcisi
  - Kullanıcı mahremiyet bekler, ama (1) kriptonun kullanımında sorunlar, (2) bir kullanıcı tıklamasını kurtarmak için yapılan yanlış tasarım ve (3) macOS hardened runtime'ın devre dışı bırakılması gibi sorunlar çıktı (ekrandan, 00:45:00).
  - Zoom istemcisi yerelde 19421 numaralı portta küçük bir web sunucusu çalıştırıyordu. Herhangi bir web sitesi tarayıcı üzerinden `http://localhost:19421/launch?action=join&confno=[conference number]` isteği göndererek kullanıcıyı haberi olmadan bir toplantıya sokabiliyordu (ekrandan, 00:40:00).
  - Güvenlik profili (XML) içinde kamera ve mikrofon izinleriyle birlikte "Disable Library Validation" ayarı vardı. Kullanıcı kamera/mikrofona onay verince bu ayar da onaylanmış oluyor, değiştirilmiş bir SSL kütüphanesi araya girip ses, görüntü ve ekran paylaşımını ele geçirebiliyordu.
- Dersin hedefleri ve kapsamı
  - Hedefler: exploit tekniklerini anlamak ve yaygın exploit'lere karşı savunmayı öğrenmek, güvenlik araçlarını anlamak, güvenli sistem mimarisi kurmayı öğrenmek (ekrandan, 00:50:00).
  - Kapsam: Bölüm 1 temel konular (uygulama, işletim sistemi ve miras kod güvenliği; sandboxing, erişim kontrolü, güvenlik testi), Bölüm 2 web güvenliği, Bölüm 3 ağ güvenliği. Bölüm 4 (mobil uygulama güvenliği) bu derste işlenmez (ekrandan, 00:55:00).
- Saldırganlar neden sistem ele geçirir?
  - IP adresi ve bant genişliği çalmak: saldırgan rastgele bir internet kullanıcısı gibi görünmek ister. Ele geçirilen makine spam ve DoS için kullanılır (ekrandan, 01:15:00).
  - Kullanıcı kimlik bilgilerini çalmak: bankacılık, kurumsal ve oyun şifreleri için keylogger. Örnek: SilentBanker (ekrandan, 01:20:00).
  - Fidye yazılımı (ransomware): WannaCry, SMB (port 445) zafiyetiyle yayılan bir solucan (ekrandan, 01:25:00).
  - Sunucu tarafı saldırılar: veri hırsızlığı (Equifax), siyasi amaçlı saldırılar ve ziyaretçilere zararlı yazılım bulaştırma.
- Zafiyet pazarı
  - Bug bounty programları ("aydınlık taraf") ve zafiyetleri karanlık pazara gitmeden satın alan firmalar.
- Neye güvenebiliriz?
  - Ken Thompson'ın Turing Ödülü konuşmasındaki soru: login programına, kaynak koduna, derleyiciye, işletim sistemine, BIOS/UEFI'ye güvenilebilir mi?
  - Çözüm: güvenilir hesaplama tabanı (trusted computing base).

## Hocanın Özellikle Vurguladığı Kısımlar

- Her zafiyet aynı derecede tehlikeli değildir
  - Asıl tehlike, uygulamanın akışını değiştirip saldırganın kodunu çalıştırmasına izin veren zafiyetlerdedir. Örnek olarak, Windows Active Directory servisine şifre kullanmadan en yetkili kullanıcı olarak bağlanılabilen yeni bir zafiyet verildi: güçlü şifre politikası ne kadar sıkı olursa olsun böyle bir açık sistemi açık hale getirir.
- Kripto kütüphanesi kullanmak tek başına güvenlik sağlamaz
  - "Veriyi şifreleyerek gönderdim, haberleşme güvenlidir" demek yetmez. Kriptonun doğru kurallar çerçevesinde kullanılması ve bunun ciddi şekilde analiz edilmesi gerekir.
- Senaryo analizi yapılmaması affedilir bir eksiklik değildir
  - Zoom örneğinde yerel web sunucusuna aslında gerek yoktu. Uygulama geliştiricisi "herhangi bir site bu isteği gönderirse ne olur?" senaryosunu düşünmeliydi.
- Güvenlik baştan tasarlanmalıdır
  - Güvenli tasarım, tasarım ve analiz aşamasında yaklaşık %10-15 ek yük getirir. Bu yapılmazsa zafiyetleri sonradan kapatmak %85-95 mertebesinde ek maliyet gerektirir.
- Sosyal mühendisliğe karşı dikkat
  - Tebrik kartı gibi beklenmedik mesajlar, sosyal mühendislik için gönderilmiş kabul edilmeli ve hiç gelmemiş gibi davranılmalıdır (1:260K tebrik kartı spam'i enfeksiyonla sonuçlanır).
- Araçları doğru seçmek ve sonuçlarını doğru yorumlamak
  - "Vidayı çekiçle vidalayamazsınız." Güvenlik analiz aracının neye baktığını bilmeden sonucunu doğru kullanmak mümkün değildir.
- Etik ve hukuki uyarı
  - Derste görülen açık kaynak araçlar ve internetteki örnek kodlar yalnız yerelde kurulan sanal makineler arasında denenmelidir. İnternette gerçek sistemlere paket göndermek ciddi hukuki sorunlara yol açar.
- Hiçbir şeye tam güvenilemez
  - Kaynak kod tertemiz olsa bile onu ikili koda dönüştüren derleyicide arka kapı olmadığından emin değilsek koda güvenemeyiz. Güven, en alt seviyede bir noktaya varsayımla dayandırılmak zorundadır.

## Kısa Tekrar Notları

- Güvenlik probleminin üç nedeni: hatalı yazılım, sosyal mühendislik, saldırı ekonomisi.
- Zafiyet: uygulamanın akışını değiştirmeye izin veren hata. Exploitation: bir zafiyetten yararlanma.
- PPI (pay-per-install): ele geçirilmiş makinelere para karşılığı kod yükletmek.
- İstismar edilen uygulamalarda en büyük pay tarayıcıların (%42.56), ardından Android'in (%27.13).
- Zoom'un yerel web sunucusu (port 19421): her site kullanıcıyı haberi olmadan toplantıya sokabiliyordu.
- Güvenlik analizinde A = Alice, B = Bob, E = Evil (kötü niyetli taraf).
- Reference monitor: işletim sistemine gelen istekleri bağımsız olarak denetleyip izin veren ya da engelleyen ek mekanizma. Kullanıcıya soran ilk yaygın örnek Windows Vista'da görüldü.
- Spamalytics: 1:12M ilaç spam'i satın almayla, 1:260K tebrik kartı spam'i enfeksiyonla sonuçlanır.
- DoS: kapasitenin üzerinde istek göndererek sistemi servis veremez hale getirmek.
- Man-in-the-Browser (MITB): araya giren bileşen tarayıcıdır; zararlı yazılım banka sayfasına JavaScript enjekte eder.
- FinSpy: mobil cihazlarda kişi, çağrı geçmişi, konum, SMS ve şifreli mesajlaşma uygulamalarının yazışmalarını toplar.
- Ransomware: kullanıcı dosyalarını şifreler, fidye ister. WannaCry, SMB (port 445) zafiyetiyle yayıldı; EternalBlue 14 Nisan 2017, solucan 12 Mayıs 2017 (3 hafta).
- Equifax (2017): Apache Struts'taki bilinen RCE zafiyetiyle yaklaşık 143 milyon müşteri verisi.
- Şirketler müşteri verisini en çok malware/hacking (%32), kazara ifşa (%22), fiziksel doküman kaybı (%21), kayıp/çalıntı dizüstü ya da sunucu (%17) ve içeriden kötüye kullanım (%8) ile kaybeder.
- Bug bounty üst sınırları: Google 31.337 $, Microsoft 100 bin $, Apple 200 bin $, Stanford 1 bin $, Pwn2Own 15 bin $.
- Trusted computing base: sistemin küçük bir kısmının ele geçirilmediğini varsay, güvenli ortamı onun üzerine kur.

## Detaylı Açıklamalar

- **Güvenlik probleminin kaynakları.** Günümüzde neredeyse bütün uygulamalar mesajlaşma ve etkileşim içerir. Bu etkileşimde güvenlik gözetilmezse hatalar zafiyete dönüşür. Sosyal mühendislik ise e-posta, sosyal medya ya da SMS ile gelen ve kişinin o an ilgilendiği konuya uygun bir mesajla onu bir linke tıklamaya, form doldurmaya ya da zararlı bir programı yüklemeye yönlendirir. Böylece ya sisteme kötü niyetli program yüklenir ya da kimlik, şifre ve banka bilgisi saldırgana gider. Üçüncü neden ekonomiktir: zafiyet bulmanın bir bedeli vardır, ele geçirilmiş makineler PPI mantığıyla satılır ve ödemeler büyük ölçüde kripto paralarla yapılır. Ele geçirilmiş makinelerden hassas veri çalınır ya da veriler şifrelenip fidye istenir.

- **İstismar edilen uygulamalar.** Kullanıcı arayüzü büyük ölçüde tarayıcıya taşındığı için tarayıcı en büyük paya sahiptir (%42.56, ekrandan, 00:30:00). Android ikinci sıradadır (%27.13), çünkü iOS dışındaki neredeyse bütün telefonlarda Android vardır. Java'nın payı, tarayıcı içinden doğrudan çağrılması engellendiği için azalmıştır. Onun yerini alan JavaScript ise sürekli değişen ECMAScript sürümleri yüzünden parçalanmıştır: çalışma ortamları sürümlere yetişemez, eski ortamlar yaşamaya devam eder. Adobe Flash mobilden neredeyse kalkmış ama masaüstünde sürmektedir; çalışma ortamı tasarlanırken güvenlik tedbiri alınmamış, sonradan yapılan yamalar ortalığı karıştırmıştır. PDF'nin %1.22'lik payı bile hem zafiyet çokluğunu hem kullanım yaygınlığını gösterir.

- **Zoom istemcisi vaka çalışması.** Kullanıcı tarayıcıda `https://zoom.com/[meeting]` adresine gider, zoom.com tarayıcıya Zoom uygulamasını doğru parametrelerle başlatmasını söyler (ekrandan, 00:35:00). Ses ve görüntü, Zoom'un sunucuları üzerinden anahtarlanır; sunucu seçimi kapasiteye, bant genişliğine ve coğrafi yakınlığa göre yapılabilir. Eski sürümlerde bu başlatma işlemi için uygulamaya gömülü küçük bir web sunucusu kullanılıyordu (REST API üzerinden konuşmak için birçok uygulama bunu yapar). Sorun şudur: yerel web sunucusu, isteğin yerel tarayıcıdan geldiğini görünce ona güvenir; ama isteğin aslında kötü niyetli bir siteden (evil.com) tetiklendiğini bilemez (ekrandan, 00:40:00). Sonuç olarak herhangi bir site kullanıcıyı haberi olmadan bir toplantıya sokabilir. Çözüm yerel web sunucusunu kaldırmaktır: tarayıcı Zoom istemcisini açar, istemci ne yapacağını kendi sunucusundan öğrenir. İkinci sorun macOS'taki ek denetim mekanizmasıyla ilgilidir. Uygulama bu mekanizmayla uyumlu olmadığı için XML biçiminde bir güvenlik profiliyle dağıtılıyordu. Kullanıcı yalnız kamera ve mikrofon iznine "evet" dediğini düşünürken "Disable Library Validation" da onaylanmış oluyordu. Böylece saldırganın değiştirdiği, proxy gibi çalışan bir SSL kütüphanesi ses, görüntü, ekran paylaşımı ve beyaz tahta içeriğine erişebilirdi. Uygulama işletim sisteminin şartlarına uygun şekilde kriptografik olarak imzalanmış olsaydı kullanıcıya sorulmasına bile gerek kalmazdı.

- **Reference monitor ve kullanıcı onayları.** İşletim sisteminin normal güvenlik mekanizmasının üstünde, gelen her isteği bağımsız değerlendiren ve bir zafiyeti tetikleyip tetiklemeyeceğine göre izin veren ya da engelleyen bir mekanizma vardır. Kullanıcıya "şu uygulama şunu yapmak istiyor, izin veriyor musunuz?" diye soran bu yapı ilk olarak Windows Vista'da yaygın biçimde görüldü. Hocaya göre bu soru pratikte anlamsızdır: yüklemeyi zaten kullanıcı istediği için neredeyse herkes "evet" der. Konu ileride işletim sistemi güvenliği kısmında ayrıntılı işlenecektir.

- **Saldırı motivasyonları.** Ele geçirilen sistemin IP adresi ve bant genişliği, saldırının saldırgandan bağımsız, rastgele bir adresten yapılmasını sağlar. Bu IP'ler çoğunlukla spam için kullanılır (örnek: Storm botnet). 12 milyonda 1 oran küçük görünse de günde milyarlarca e-posta gönderildiği için kârlıdır. Bant genişliği ise DoS saldırısı için kullanılır: her sistemin bağlantı ve işlem kapasitesinin bir üst sınırı vardır. Hoca bunu, aynı anda birkaç öğrenciyle ilgilenebilen bölüm sekreterliğine yüz öğrencinin birden gelmesine benzetti. Karanlık ağda DoS saldırısı 1 saatlik 20 $, 24 saatlik 100 $ fiyatlıdır: 24 kat süre için 5 kat para ödenir. Kimlik bilgisi çalan SilentBanker benzeri zararlılar, bankanın gönderdiği giriş sayfasına JavaScript enjekte eder; kullanıcı bilgileri gönderdiğinde bunlar saldırgana da gider (ekrandan, 01:20:00). Araya giren bileşen tarayıcı olduğu için buna Man-in-the-Browser (MITB) denir. Kaspersky'nin 2017 bülteninde öne çıkan bankacılık zararlıları keylogger ile şifre kaydeder, spam e-posta ve ele geçirilmiş web siteleriyle yayılır ve sonraki yüklemeler için makinede erişimini korur.

- **Mobil casus yazılım ve fidye yazılımı.** FinSpy iOS ve Android sürümleriyle kişi bilgilerini, çağrı geçmişini, konumu, SMS'leri ve WhatsApp, Telegram gibi uygulamalardaki yazışmaları toplar. Yazışma internette şifreli gitse ve cihazda şifreli saklansa bile ekranda gösterilmek için çözülmesi gerekir; zararlı tam bu noktada araya girer. 2017 öncesinde Android'e uzaktan bir linkle yüklenebiliyordu; artık fiziksel erişim (USB bağlantısı) gerekir. Fidye yazılımı sistemin açılışını bozmadan kullanıcının oluşturduğu dosyaların bulunduğu dizinleri şifreler, anahtar uzunluğu yüzünden makul sürede çözmek mümkün olmaz ve süreye bağlı artan bir fidye ister. WannaCry, TCP 445 portunu dinleyen ve uzun süredir açıkları yamanan SMB protokolündeki zafiyetle yayıldı. EternalBlue 14 Nisan 2017'de ShadowBrokers tarafından yayınlandı, solucan 12 Mayıs 2017'de fark edildi; arada 3 haftada mümkün olduğunca çok makineye yerleşti (ekrandan, 01:25:00). Fidye ekranında 300 $ ödeme ve Bitcoin adresi istenir; adresin sahibini bulmak zordur.

- **Sunucu tarafı saldırılar ve veri kaybı.** Equifax (Temmuz 2017) olayında Apache Struts'taki bilinen bir uzaktan kod çalıştırma (RCE) zafiyetiyle yaklaşık 143 milyon müşterinin verisi çalındı (ekrandan, 01:30:00). Sunucu saldırıları siyasi amaçlı da olabilir ya da siteye görünmez bir iframe yerleştirip ziyaretçilere zararlı yazılım bulaştırmak için yapılabilir. Hazır bir araç seti PHP tabanlı iframe yerleştirir, enfeksiyon istatistiği gösteren bir yönetim konsoluyla birkaç yüz dolara satılır ve bir yıllık destek sözleşmesi bile sunar; çoğunlukla SQL injection ile yaklaşık 500 bin sitenin enfekte olduğu bildirilmiştir. <!-- BELİRSİZ: Altyazıda aracın adı "MPEG" geçiyor, büyük olasılıkla "MPack"; karesi yok. --> Buna karşı Google ve Mozilla'nın güvenli gezinme (safe browsing) hizmetleri siteleri tarayıp zararlı olanları kataloglar ve tarayıcı uyarı verir. Çalınan kayıt türleri arasında sosyal güvenlik numarası (yaklaşık 24 milyon), sağlık sigortası (yaklaşık 18 milyon), ödeme kartı (yaklaşık 16 milyon), çevrimiçi kimlik bilgisi (yaklaşık 12 milyon) ve ehliyet (yaklaşık 9 milyon) vardır (ekrandan, 01:35:00). Şirketlerin veri kaybı nedenleri arasında fiziksel doküman kaybı ve kazara ifşa, malware/hacking kadar büyüktür (ekrandan, 01:40:00). İçeriden saldırıya örnek olarak, terfi beklentisi karşılanmayan bir üst düzey teknik yöneticinin şirketin dünya çapındaki yönlendiricilerinin yapılandırmasını sıfırlayıp ağı çökertmesi anlatıldı. Kayıp ya da çalıntı dizüstü ve sunucularda disk şifrelenmemişse saldırganın şifreye ihtiyacı yoktur; diski çıkarıp sektör sektör okuyabilir. Hoca, hurdaya verilen ama parçalanmayan banka şube bilgisayarlarının ikinci el piyasada satışa çıktığı bir olayı örnek verdi.

- **Zafiyet pazarı.** Bug bounty programları zafiyet için sınırlı ödeme yapar: Google 31.337 $, Microsoft 100 bin $, Apple 200 bin $, Stanford 1 bin $, Pwn2Own 15 bin $ (ekrandan, 01:45:00). Karanlık pazarda ödemeler çok daha yüksektir. Zerodium gibi firmalar zafiyetleri karanlık pazara gitmeden satın alır; hocaya göre 2019'da iOS açıklarına 2 milyon $, Android açıklarına 2,5 milyon $ ödüyordu. Firmanın SSS sayfasına göre müşterileri ağırlıkla Avrupa ve Kuzey Amerika'daki devlet kurumlarıdır. Bu hem savunma hazırlığı hem de sıfırıncı gün (zero-day) saldırılarının sürpriz etkisi açısından tartışmalıdır.

- **Güven zinciri ve trusted computing base.** Ken Thompson'ın Turing Ödülü konuşmasındaki soruyu Linux üzerinden sorarsak: Bir dağıtımdaki login programına güvenebilir miyiz? Hayır, şifreyi yazarken kaydeden bir arka kapı içerebilir (ekrandan, 01:50:00). Kaynak kodunu inceleyip kendimiz derlesek de derleyici, login kodunu tanıyıp arka kapıyı enjekte edebilir. Derleyicinin kaynak kodunu inceleyip derleyiciyi derlesek de (C derleyicisi C'de yazıldığı için) başlangıçtaki ikili derleyici hem derleyiciye hem login'e arka kapı yerleştirebilir. Postayla gelen bir dizüstüne de güvenilemez: işletim sistemini yeniden kursak bile ön-açılış BIOS/UEFI koduna güvenmemiz gerekir; ShadowHammer (2018) bunun da ele geçirilebileceğini gösterdi (ekrandan, 01:55:00). Tam güvenlik perspektifinden hiçbir şeye güvenilemez, ama bu ilerlemeyi imkansız kılar. Çözüm, sistemin küçük bir kısmının (örneğin üreticinin kriptografik anahtarla koruduğu BIOS kodu) ele geçirilmediğini varsaymak ve güvenli ortamı onun üzerine kurmaktır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
