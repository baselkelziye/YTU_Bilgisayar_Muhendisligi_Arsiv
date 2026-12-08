# Ders 4 Çalışma Özeti: Güvenli Sistem Tasarımı İlkeleri ve İşletim Sistemi Güvenlik Modelleri

## Genel Konular

- Buffer overflow'un kaynakları üzerine kısa tekrar
  - Saldırıların başlangıç noktası `strcpy` gibi string fonksiyonlarıdır. Bir diziye kontrolsüz kopyalama yapılan her yer (`memcpy`, `strcat` ile birleştirme gibi) aynı saldırıya kapı açar.
  - Sınır denetimi (bound checking) çözüm yönündedir. `strncpy`, Windows'taki `_s` ile biten güvenli sürümler ve Libsafe gibi kütüphaneler bunu dener, ama her birinin kendi eksikleri vardır. Örneğin Libsafe yalnız string kopyalama ve birleştirme üzerinden yapılan saldırıları yakalar.
- Güvenli dillerde de hata olur
  - Type-safe dil: değişkenin tipiyle atanan değerin tipi uyuşmazsa derleme ya da yorumlama aşamasında atamaya izin verilmez (Java, Go, Python).
  - Python yorumlayıcısı C ile yazılmıştır. CVE-2016-5636: `zipimport.c` içindeki `get_data` fonksiyonunda negatif veri boyutu verilerek tetiklenen bir integer overflow, heap tabanlı buffer overflow'a yol açar ve yorumlanan Python betiklerinin içinden tetiklenebilir (ekrandan, 00:15:00).
  - Sonuç: programlarda her zaman hata olacaktır. Hatalarla birlikte yaşayıp onların zafiyete dönüşmesini engelleyecek kurallar gerekir.
- Güvenli tasarımın beş ilkesi
  - Defense in depth (katmanlı savunma): "hattı müdafaa değil, sathı müdafaa".
  - Principle of least privilege (en az yetki).
  - Privilege separation (yetki ayrımı, compartmentalization).
  - Open design (açık tasarım, Kerckhoffs ilkesi).
  - Keep it simple (basitlik).
- Subject, object, operation
  - Subject (kim?): işlemi yapan varlık; kullanıcı, uygulama, proses, domain, IoT cihazı.
  - Object (ne?): korunan kaynak; bellek, dosya, donanım aygıtı, cookie.
  - Operation (nasıl?): okuma, yazma, silme, çalıştırma gibi işlem.
  - Güvenlik politikaları bu üçlüyle tanımlanır, denetlenir ve bir olay olduğunda bu üçlü arasındaki hangi ilişkinin eksik kaldığı sorusuyla analiz edilir.
- Unix güvenlik modeli
  - Subject: kullanıcılar ve prosesler. Object: dosyalar ve dizinler; soketler, pipe'lar, aygıtlar, kernel nesneleri gibi bütün kaynaklar dosya olarak görünür. Operation: read, write, execute.
  - Hesaplar: servis hesapları (ör. web sunucusu için `www-data`) ve insana bağlı kullanıcı hesapları. Her hesabın tekil bir tamsayı UID'si vardır. UID 0 `root`'a ayrılmıştır; adı değişebilir, 0 değeri değişmez.
  - Kullanıcılar `/etc/passwd`, gruplar `/etc/group`, parolalar `/etc/shadow` dosyasındadır. Servis hesaplarında giriş kabuğu olarak `nologin` tanımlanır; bu hesaplar sisteme etkileşimli bağlanamaz.
  - Her dosyanın bir kullanıcı sahibi (user owner) ve bir grup sahibi (group owner) vardır. Erişim izinleri owner, group ve other için rwx üçlüleriyle verilir.
  - Unix izin modeli, Access Control List (ACL) stratejisinin basitleştirilmiş bir uygulamasıdır.
- Prosesler ve UID'ler
  - Her proses belirli bir kullanıcı olarak çalışır ve onun yetkilerini taşır. `fork` ile oluşan çocuk, ebeveyninin UID'sini miras alır; yeni program `fork` + `exec` ile başlar.
  - Üç UID: effective UID (erişim haklarını belirler), real UID (prosesi başlatanı gösterir), saved UID (değiştirilen effective UID'nin geri dönülebilmesi için saklanır).
  - Root üç değeri de istediği değere ayarlayabilir. Yetkisiz kullanıcı yalnız effective UID'yi, o da yalnız real UID ya da saved UID değerine ayarlayabilir.
  - Apache örneği: 80 numaralı porta yalnız root bağlanabildiği için sunucu root olarak başlar, soketi açtıktan sonra `setuid(getuid("www-data"))` ile yetkisini düşürür (ekrandan, 00:55:00).
  - SSH örneği: yalnız `seteuid` kullanılırsa real ve saved UID 0 kalır; açılan kabukta başarılı bir saldırı yeniden root olabilir. Doğrusu `setuid` ile üçünü birden değiştirmektir.
  - `pstree -u` ile proses ağacı ve hangi prosesin hangi kullanıcıyla çalıştığı görülür (ekrandan, 01:00:00).
- Setuid biti ve Linux capability'leri
  - Çalıştırılabilir dosyada x yerine s biti varsa, dosyayı kim çalıştırırsa çalıştırsın prosesin effective UID'si dosyanın sahibi olur. `/usr/bin/passwd` root'a aittir ve setuid bitlidir (`-rwsr-xr-x`), bu yüzden sıradan kullanıcı `/etc/shadow`'a yazabilir (ekrandan, 01:05:00). Hangi satırın değişeceği real UID'ye bakılarak sınırlanır.
  - Sorun: klasik Unix'te effective UID 0 ise her yetki vardır. Küçük bir iş için tam root vermek tehlikelidir (`passwd`'deki bir buffer overflow her kullanıcının parolasını değiştirmeye izin verebilir).
  - Çözüm: root yetkisinin alt yeteneklere bölünmesi (capability): `CAP_KILL` (sinyal gönderme), `CAP_NET_BIND_SERVICE` (1024 altı porta bağlanma), `CAP_SYS_PTRACE` (başka prosesi izleme).
  - Unix modelinin artısı basitlik ve çoğu durum için yeterli koruma. Eksisi kaba taneli ACL'ler (tek kullanıcı hesabındaki farklı uygulamaları ayıramaz) ve çoğu sistem işinin root istemesi (ekrandan, 01:10:00).
- Windows güvenlik modeli
  - ACL yapısı daha esnek ama daha karmaşık. Kullanıcı birden çok gruba üye olabilir, gruplar iç içe olabilir, bir grup birincil (primary) gruptur. Kurallar allow ve deny olarak yazılır.
  - Her nesnenin bir security descriptor'ı vardır: sahip ve birincil grup SID'leri, DACL (kime hangi erişim hakkının verildiği, isteğe bağlı) ve SACL (hangi girişimlerin denetim kaydı ürettiği, sistemle gelir) (ekrandan, 01:35:00).
  - Proseslerin security context'i access token ile gösterilir: kullanıcı SID'si, grup SID'leri, oturum bilgisi, işletim sistemi yetkileri ve kısıtlamalar. Deny kuralları allow kurallarından önce uygulanır.
  - Impersonation: bir sunucu (ör. yazıcı sunucusu) isteği gönderen kullanıcının kimliğine bürünerek işlem yapabilir.
- ACL ve capability karşılaştırması
  - ACL'de sistem kullanıcının kim olduğunu bilmek zorundadır; nesnenin listesine kullanıcı kimliğine göre bakılır.
  - Capability'de kimlik değil, elde tutulan belge (bilet, jeton) önemlidir. Belgenin kopyalanamaz ve değiştirilemez olması kriptografiyle sağlanır.
  - Klasik Unix yalnız ACL tabanlıydı; Windows NT ile ACL artı capability kullanıldı. Bugün iki tarafta da ikisi birlikte vardır.
- Masaüstünde zayıf koruma
  - Kullanıcı izinlerine dayanmak kötü niyetli uygulamaya karşı az koruma sağlar. Kullanıcı olarak çalışan bir zararlı, kullanıcının bütün dosyalarına erişir; ör. Adobe Acrobat üzerinden gelen bir fidye yazılımı bütün verileri şifreleyebilir (ekrandan, 01:45:00).
- Chrome güvenlik mimarisi
  - Eski tarayıcılarda her şey tek proses içinde thread'lerdi; thread'ler aynı adres uzayını paylaştığı için birbirinden veri saklayamaz.
  - Chrome her şeyi ayrı proseslere böler: browser prosesi (arayüz, ağ istekleri gibi ayrıcalıklı işler), renderer prosesleri, GPU prosesi, plugin prosesi. Bir sayfadaki her iframe (farklı domain) ayrı renderer prosesinde çalışabilir (ekrandan, 01:55:00).
  - Prosesler arası iletişimi policy engine içeren bir broker denetler (genel adı reference monitor). Renderer'lar sandbox içindedir.
  - Ek önlemler: kullanıcı ve grubu `nobody` olan kısıtlanmış token, renderer'ın Windows job object olarak çalışması (masaüstü, pano, alt proses oluşturma ve global atom tablosu erişimi kalkar) (ekrandan, 02:00:00), ayrı masaüstleri ve integrity level (untrusted, low, medium, high, system); yazma gerekmeyen prosesler low seviyede çalışır.
- Mac OS ve Android
  - Mac OS uygulamaları sandbox'lar; donanım, ağ bağlantıları, uygulama verisi ve kullanıcı dosyalarına erişim aracılıkla olur. Proje tanımında istenmeyen kaynağa erişim çalışma anında reddedilir (ekrandan, 02:05:00).
  - Android'de her uygulama kendi JVM'inde ayrı proses olarak çalışır; uygulamalar bir broker üzerinden izin alarak haberleşir.
- Open design ve keep it simple
  - Güvenlik tasarımın gizliliğine dayanamaz; yalnız anahtar gizli tutulur (Kerckhoffs ilkesi) (ekrandan, 02:10:00).
  - Esneklik karmaşıklık getirir; karmaşık sistemlerin hata ayıklaması, analizi ve doğrulanması zordur. Tasarım basit tutulmalıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Güvenli sistem tasarımının beş ilkesi
  - Hoca "güvenli sistem tasarlamanın temel prensipleri nelerdir" sorusuna bu beşinin sayılması, ilk üçünün (defense in depth, least privilege, privilege separation) çok iyi öğrenilmesi gerektiğini söyledi.
- Defense in depth
  - Tek mekanizma olmaz; farklı katmanlarda, birbirinden bağımsız ama birbirini tamamlayan mekanizmalar olur. Aynı katmanda aynı mekanizmanın farklı biçimleri birbiriyle çelişebilir.
- Subject, object, operation üçlüsü
  - Unutulmaması istendi. Politikalar bu üçlüyle tanımlanır, bir olay bu üçlü arasındaki ilişkiye bakılarak analiz edilir.
- Real, effective, saved UID ayrımı
  - Yetkisiz kullanıcının effective UID'yi yalnız real ya da saved UID'ye ayarlayabildiği unutulmamalı. SSH örneğindeki `seteuid` hatası bu ayrımdan doğar.
- Deny kurallarının önceliği
  - Windows'ta kullanıcıya doğrudan allow verilmiş olsa bile üyesi olduğu grup için deny varsa erişim reddedilir.
- Tasarımın gizliliği güvenlik değildir
  - "Bunu bir kez aklınızdan çıkartın": gizliliğe dayalı güvenlik tersine mühendislik ya da bilgi sızmasıyla çöker.

## Kısa Tekrar Notları

- Type-safe diller de altlarındaki C/C++ kodu yüzünden zafiyet taşıyabilir (CVE-2016-5636).
- Beş ilke: defense in depth, least privilege, privilege separation, open design, keep it simple.
- Least privilege: bir işi yapmak için gereken en az yetki, aynı zamanda verilecek en çok yetkidir.
- Privilege separation: saldırgan ele geçirdiği bölümde hapsolur; zafiyetin yeri kolay bulunur.
- Subject = kim, object = ne, operation = nasıl.
- Unix'te her kaynak dosyadır; işlemler read, write, execute.
- UID 0 = root; adı değişebilir, değeri değişmez.
- `/etc/passwd` kullanıcılar, `/etc/group` gruplar, `/etc/shadow` parolalar.
- Dizinde x izni, dizine girilebileceği (cd) anlamına gelir.
- İzni yalnız sahip değiştirebilir; root sahipliği de değiştirebilir.
- `fork` ile çocuk ebeveyninin UID'sini miras alır.
- Effective UID erişimi, real UID başlatanı belirler; saved UID geri dönüş içindir.
- Yetkisiz kullanıcı: euid yalnız ruid ya da suid değerine.
- `setuid` üçünü birden, `seteuid` yalnız effective UID'yi değiştirir.
- Setuid biti (s): effective UID dosya sahibi olur (`/usr/bin/passwd`).
- Capability: `CAP_KILL`, `CAP_NET_BIND_SERVICE`, `CAP_SYS_PTRACE`.
- Windows: security descriptor (owner SID, group SID, DACL, SACL), access token, deny önce gelir, impersonation.
- ACL kimliğe, capability elde tutulan jetona bakar.
- Chrome: browser, renderer, GPU, plugin prosesleri; broker (reference monitor), sandbox, `nobody` token, job object, integrity level.
- Kerckhoffs: anahtar dışında her şey açık olsa bile sistem güvenli olmalı.

## Detaylı Açıklamalar

- **Neden ilkeler?** Önceki derslerde buffer overflow, use-after-free ve null pointer üzerinden saldırganın kod çalıştırabildiği görüldü. Hataları tamamen ayıklamak mümkün değildir; Python örneğinde görüldüğü gibi güvenli diye bilinen dillerin yorumlayıcıları bile C ile yazıldığı için aynı açıkları taşır. Tehdit modelini bildiğimize göre, bu tehditler sürerken güvenli çalışan sistemler kurmak için kurallar bütünü (politika) gerekir.
- **Defense in depth örneği.** Chrome'un JavaScript yorumlayıcısında bir zafiyet olduğunu varsayalım (ekrandan, 00:20:00). Chrome kötü niyetli sitenin diğer sekmelere erişmesini engellemeli; işletim sistemi başka proseslere (ör. parola yöneticisi) erişimi engellemeli; donanım, aygıt firmware'ine kalıcı zararlı yerleşmesini engellemeli (sahte firmware güncellemesiyle disk denetleyicisine yerleşen zararlı, diske giden her verinin kopyasını dışarı gönderebilir); ağ, zararlının yakın bilgisayarlara yayılmasını engellemeli (kurumsal ortamda aynı politika her makinede aynı açığı bırakır).
- **Least privilege örnekleri.** Bir öğretim üyesi kendi derslerindeki notları girebilir ama aynı öğrenci olsa bile başka bir öğretim üyesinin dersindeki notu değiştiremez. Kurumlarda güvenlik soruşturmasından geçen çalışan ancak kendi seviyesine eşit ya da altındaki belgelere erişebilir. Fazla yetki; yanlışlıkla çalıştırılan komut, kötü niyetli kullanıcı ya da ele geçirilen hesap durumunda zararı büyütür.
- **Güvenlik politikası örnekleri** (ekrandan, 00:30:00): Unix'te bir kullanıcı başka kullanıcıların dosyalarını silememeli; bir proses başka prosesin belleğini okuyamamalı; mobilde bir uygulama yalnız kendi verisini düzenleyebilmeli; web'de bir domain başka domainin cookie'lerini okuyamamalı. Hepsinde kullanıcı, proses, uygulama ya da domain subject; dosya, bellek, veri ya da cookie object; silme, okuma, düzenleme operation'dır.
- **Dosya sahipliği örneği** (ekrandan, 00:40:00). `ls -l` çıktısı:

  ```text
  d rwx rwx ---   5 zakir cs155-tas    4096 Apr  2 15:56 homework
  d rwx rwx ---   5 zakir cs155-instr  4096 Apr  2 15:56 grades
  d rwx rwx r-x  11 zakir cs155-tas    4096 Dec 28 21:09 lectures
  - rwx r-x r--   1 zakir dabo         0    Apr 11 04:15 test.py
  ```

  - `cs155-tas` grubundaki bir kullanıcı `homework`'ü okuyabilir mi? Kullanıcı sahibi değildir; grup izinlerine bakılır: rwx, yani evet.
  - Sunucuya erişimi olan bir öğrenci hangi dosyalara erişebilir? Öğrenci ne sahip ne grup üyesidir; other izinlerine bakılır: `homework` ve `grades` için `---` (erişim yok), `lectures` için `r-x` (okuyup içine girebilir ama yazamaz), `test.py` için `r--` (okuyabilir).
  - `dabo` grubu `test.py` ile ne yapabilir? Grup izni `r-x`: okuyabilir ve çalıştırabilir.
- **Apache ve SSH.** 1024 altındaki portlara yalnız root bağlanabildiği için Apache root olarak başlar. Yetki düşürülmezse Apache'deki her hata saldırgana sınırsız erişim verirdi. Bu yüzden `fork()` sonucu 0 olan çocuk proses 80 numaralı portu açar, ardından `setuid` ile `www-data` kullanıcısına geçer (ekrandan, 00:55:00). SSH sunucusu ise kimlik doğrulamadan sonra kendini kopyalar; çocukta yalnız `seteuid(uid)` çağrılırsa real ve saved UID 0 kalır. O kabukta başarılı bir buffer overflow ile `setuid(0)` çağrılırsa saldırgan root olur; doğrusu `setuid(uid)` ile üç değeri birden değiştirmektir. <!-- BELİRSİZ: SSH örneğinin slayttaki kodu karelerde yok; anlatım altyazıdan alındı. -->
- **passwd ve setuid biti.** `/etc/shadow`'a yalnız root yazabilir. Sıradan kullanıcı kendi parolasını değiştirmek için root'a ait ve setuid bitli `/usr/bin/passwd`'yi çalıştırır; effective UID root olur, real UID ise kullanıcının kendisi kalır. Program yalnız real UID'ye karşılık gelen satırı değiştirir. Ekranda bu yüzden şu soru vardı: passwd, çağıranın hangi kullanıcının parolasını değiştirmesine izin vereceğini nasıl bilir? Cevap real UID'dir.
- **Windows erişim isteği örneği** (ekrandan, 01:40:00). Access token: User Mark, Group1 Administrators, Group2 Poets. Nesnenin security descriptor'ında DACL: Deny Poets Read, Write; Allow Mark Read, Write. Mark'a doğrudan izin verilmiş olsa da üyesi olduğu Poets grubu için deny kuralı önce uygulandığından Mark erişemez.
- **Chrome ve diğer sistemler.** Her sekme ve hatta sayfadaki her farklı domainden gelen iframe ayrı renderer prosesinde çalışır. Bu daha çok bellek tüketir ve yavaşlatır; hocanın deyişiyle "ya hızlı çalışsın güvensiz olsun ya biraz daha yavaş çalışsın ama güvenli olsun". Prosesler arası iletişimi broker denetler, renderer'lar sandbox içindedir. Sandbox adı patlayıcı denemelerinin zarar vermemesi için yapıldığı kum havuzlarından gelir. Farklı masaüstlerinde başlatılan prosesler doğrudan mesajlaşamaz; bu, bir sekmedeki zararlının başka sekmede girilen parolayı tuş kaydıyla çalmasını engeller. Android ve Mac OS da benzer biçimde uygulamaları ayrı proseslere ya da sandbox'lara koyup erişimi aracıyla ve kullanıcı onayıyla verir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
