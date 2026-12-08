# Ders 4 Genişletilmiş Notu: Güvenli Sistem Tasarımı İlkeleri ve İşletim Sistemi Güvenlik Modelleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Buffer overflow kaynakları üzerine tekrar
- 2. Neden güvenli tasarım ilkelerine ihtiyaç var?
- 3. Defense in depth (katmanlı savunma)
- 4. Least privilege ve privilege separation
- 5. Subject, object, operation
- 6. Unix güvenlik modeli
- 7. Unix'te prosesler ve kullanıcı kimlikleri
- 8. Setuid biti ve capability'ler
- 9. Unix modelinin artıları ve eksileri
- 10. Windows güvenlik modeli
- 11. ACL ve capability karşılaştırması
- 12. Masaüstünde zayıf koruma
- 13. Chrome güvenlik mimarisi
- 14. Mac OS ve Android
- 15. Open design ve keep it simple
- Örnek Sorular

## 1. Buffer overflow kaynakları üzerine tekrar

Ders, bir öğrencinin buffer overflow'un string fonksiyonları kullanılmadan da yapılıp yapılamayacağı sorusuyla açıldı.

**Soru:** Buffer overflow'a yalnız `strcpy` gibi iki üç fonksiyon mu sebep oluyor? **Cevap:** Hayır. String fonksiyonları işin başlangıcıdır; saldırılar ilk olarak string kopyalama üzerinden yapılmıştır. Ama bir dizi türü değişkene erişilen ve oraya bir kopyalama yapılan her yer, ister `strcpy` ister `memcpy` ile olsun, buffer overflow için kullanılabilir. Function pointer'lar ve longjmp buffer'ları da başka bir buffer overflow türüyle üzerine yazılarak hedef olur.

**Soru:** Her dizi erişiminde sınır denetimi (bound checking) yapılarak, yani bir pointer'ın ötesine gidilmeye çalışıldığında uzunluğu kontrol ederek bundan kurtulunamaz mı? **Cevap:** Yapılan şey zaten budur; önceki derslerde `strncpy`, Windows tarafındaki `_s` ile biten güvenli sürümler ve Libsafe gibi kütüphaneler bu amaçla incelendi. Ama her birinin belirli noktalarda eksikleri var. Örneğin program yeniden derlenemiyorsa Libsafe kullanılır, fakat Libsafe yalnız string kopyalama ve birleştirme (`strcat`) üzerinden yapılan saldırıları yakalar. Birleştirme de bir kopyalamadır; oradaki kontrolsüzlükten de yararlanılabilir.

## 2. Neden güvenli tasarım ilkelerine ihtiyaç var?

Önceki iki derste saldırganın buffer overflow, use-after-free ya da ilklendirilmemiş veya sıfıra atanmış bir pointer üzerinden bellek erişimiyle kötü niyetli kod çalıştırabildiği ayrıntılı biçimde incelendi. Değişmeyen tek gerçek şudur: bütün programlarda hata olabilir. "Hataları tamamen ayıkladık, hiç zafiyet barındırmayan kod yazıyoruz" deme şansımız yoktur. O halde hatalarla birlikte yaşayacağız; hatalar zafiyetleri, zafiyetler de saldırıları getirir.

Buna karşılık tehdit modelimizi, yani tehdidin nereden ve nasıl geldiğini biliyoruz. Bu, güvenlik analizi açısından çok önemlidir. Bu derste, tehditler sürerken güvenli çalışan sistemler kurmak için uygulanması gereken kurallar bütününün (politika) ne olduğu ve işletim sistemlerinin bu kuralları nasıl uyguladığı incelenir.

### 2.1 Güvenli diller de hata içerebilir

Type-safe dilin tanımı basittir: bir değişkenin tipiyle o değişkene atanmak istenen değerin (ya da değişkenin) tipi uyuşmuyorsa, dil bu atamaya derleme ya da yorumlama aşamasında izin vermez. Java, Go ve Python bu gruptadır. Daha önce verilen örnek: C'de 0 ve 0 dışındaki değerlerle temsil edilen mantık değeri ile Java'daki gerçek `boolean` tipi arasındaki fark.

Ekrandaki örnek (ekrandan, 00:15:00): "Python language is written in C and has itself had vulnerabilities." CVE-2016-5636: `get_data` fonksiyonundaki bir integer overflow, `zipimport.c` içinde negatif bir veri boyutu verilerek heap tabanlı buffer overflow tetiklenmesine izin verir. Hata yorumlanan Python betiklerinin içinden tetiklenebilir.

CVE, "Common Vulnerabilities and Exposures" listesidir; hoca kısaltmayı "Common Vulnerability and Exploit" diye açtı.

> **Ders sonrası not:** Hoca CVE'yi "Common Vulnerability and Exploit" olarak açtı; doğrusu "Common Vulnerabilities and Exposures"dır.

Python bugün gömülü sistemlerden yapay zeka ve veri bilimine kadar her yerde kullanılır ve "Python kullanıyoruz, güvendeyiz" diye düşünülür. Oysa Java ve Go gibi diller altta C ile yazılmış kütüphanelere dayanır; Python'un kendisi ise C ile yazılmıştır. C ve C++ için öğrenilen zafiyetlerden biri herhangi bir modülde varsa saldırgan oradan ilerleyip daha önce konuşulan saldırıları gerçekleştirebilir. O halde hataların varlığında onları yönetmek ve zafiyete dönüşmelerini engellemek gerekir.

## 3. Defense in depth (katmanlı savunma)

Hocanın sık tekrarladığı söz: "Hattı müdafaa değil, sathı müdafaa." Tek bir savunma mekanizması olmaz. Birden fazla, birbirinden bağımsız ama birbirini tamamlayan mekanizma olmalıdır; böylece sistemin güvenliği ve güvenilirliği artar.

Slayttaki ilke (ekrandan, 00:20:00): "Systems should be built with security protections at multiple layers." Örnek: Chrome'un JavaScript yorumlayıcısında bir zafiyet varsa ne olur? Chrome gelen JavaScript'i ayrıştırır, çalışma anında derler ve çalıştırır; burada Python örneğindeki gibi bir buffer overflow ya da integer overflow olabilir. Slayttaki dört madde farklı katmanlarda birbirini tamamlayan savunmayı gösterir:

- **Chrome, kötü niyetli sitenin diğer sekmelere erişmesini engellemeli.** Saldırı o sekmede sınırlı kalmalıdır. Aksi halde zafiyet arka planda çalışırken kullanıcı başka bir sekmede bankasına girip kullanıcı adı ve parolasını yazar, para transferi yapar; bu bilgiler başkasının eline geçer.
- **İşletim sistemi diğer proseslere erişimi engellemeli** (slaytta örnek: parola yöneticisi). Prosesler birbirinden yalıtılmıştır; özel mekanizmalar ve kullanıcı izni olmadıkça bir proses diğeriyle tek bit bile alışveriş edemez. Bunun işletim sisteminde karşılığı olmalıdır.
- **Donanım, aygıt firmware'ine kalıcı zararlı yazılım kurulmasını engellemeli.** Aygıtların denetleyicilerinin de işlemcisi ve güncellenebilen kodu vardır. Bazı saldırılar kullanıcıyı bir parçanın firmware'ini güncelleyeceğine inandırır; kullanıcı bağlantıyı izleyip indirir ve çalıştırır, güncelleme aslında kötü niyetli kodu firmware'e gömer. Bir disk denetleyicisine yerleşen böyle bir kod, diske yazılan ve diskten okunan her verinin kopyasını başka yere gönderebilir. Üst katmandaki bütün denetimler doğru çalışsa bile disk ortak bir noktadır.
- **Ağ, zararlının yakındaki bilgisayarlara bulaşmasını engellemeli.** Kurumsal kullanımda aynı güvenlik politikaları her makineye uygulandığı için bir makinedeki açık aynı ağdaki diğer makinelerde de büyük olasılıkla vardır. Zararlı yerleştiği makineden ağ bağlantılarıyla nereye yayılabileceğine bakar, aynı zafiyetle bir sonraki sisteme geçer. Ağda kurulu bir yapıyla bu yayılım engellenebilmelidir.

Sonuç: tek mekanizma değil, farklı katmanlarda birbirini tamamlayan birden çok mekanizma kurulur. Aynı katmanda aynı mekanizmanın farklı biçimleri pek anlam taşımaz; bazen birbirleriyle çelişip birinin olumlu etkisini olumsuza bile çevirebilir.

## 4. Least privilege ve privilege separation

### 4.1 Least privilege (en az yetki)

Bir kullanıcının yetkilendirildiği ve yapmakla yükümlü olduğu işleri yapabilmesi için gereken en düşük yetki seviyesi, aynı zamanda o kullanıcının en yüksek yetki seviyesidir. Daha fazlasına ihtiyacı yoktur. Bu seviyenin ötesindeki yetki zafiyet getirir: kullanıcının yanlışlıkla bir komut çalıştırması, kullanıcının kötü niyetli olması ya da kullanıcının bilgisayarının saldırıya uğrayıp ele geçirilmesi durumunda fazladan sahip olunan her yetki zararı büyütür.

Gerçek hayattan örnekler:

- Bir öğretim üyesi verdiği derslerdeki öğrencilerin notlarını kurallar çerçevesinde girebilir ve değiştirebilir. Ama aynı öğrenci başka bir öğretim üyesinin dersini de alıyor olsa bile o dersteki notu değiştirme hakkı yoktur.
- "Only employees with background checks have access to classified documents." Kurumlar (banka, emniyet, askeriye, devlet kurumları) işe aldıkları kişiler için güvenlik soruşturması yapar. Soruşturmadan geçen kişi, soruşturmanın derinliğine bağlı bir seviyede güvenilir kabul edilir ve yalnız o seviyeye eşit ya da daha düşük seviyedeki belge ve bilgilere erişebilir.

### 4.2 Privilege separation (yetki ayrımı)

Least privilege'ın uygulanabilmesi için yetkilerin birbirinden ayrılabilmesi gerekir. Sistem, bir işlemi yapmak için gereken yetki seviyelerine göre birbirinden yalıtılmış parçalara bölünür (ekrandan, 00:25:00): "Least Privilege requires dividing a system into parts to which we can limit access. Known as Privilege Separation. Segmenting a system into components with the least privilege needed can prevent an attacker from taking over the entire system."

Saldırgan başarılı bir saldırıyla kontrolü ele geçirse bile bu yalnız bir modüldür; modül diğerlerinden yetki olarak yalıtıldığı için saldırgan oraya hapsolur. Bir başka kazanç: zafiyetin nerede olduğunu ve saldırının nereye yapıldığını bulmak, buna göre önlem almak kolaylaşır. Privilege separation'a compartmentalization (bölmelere ayırma) da denir.

## 5. Subject, object, operation

Least privilege tanımında geçen "users" kelimesi genişletilip "subject" denebilir. Güvenlikte üç kavram vardır:

- **Subject:** işlemi gerçekleştiren. Kullanıcı, proses, uygulama, domain, IoT cihazı ya da makineden makineye iletişimdeki bir makine; yani bir kaynak üzerinde işlem yapacak her türlü varlık.
- **Object:** işlemin yapıldığı kaynak.
- **Operation:** yapılan işlem.

Slayttaki tanımlar (ekrandan, 00:30:00):

- Subject (Who?): acting system principals (e.g., user, app, process)
- Object (What?): protected resources (e.g., memory, files, HW devices)
- Operation (How?): how subjects operate on objects (e.g., read, delete)

Örnek güvenlik politikaları (aynı slayt):

- UNIX: A **User** should not be able to **delete** other users' **files**.
- UNIX: A **Process** should not be able to **read** another process's **memory**.
- Mobile: An **App** should only be able to **edit** its own **data**.
- Web: A **Domain** should not be able to **read** another domain's **cookies**.

Domain ve cookie örneğinde, bir domainin sunucusu kullanıcıyı daha sonra hatırlamak ve kaldığı yerden devam ettirmek için kullanıcıya özel bilgiler gönderir. Bunları kendisi kullanmak için gönderdiğinden, örneğin Zoom'un gönderdiğini Google kullanamamalıdır. Bunun, bir kullanıcının yalnız kendi dosyalarına erişebilmesinden hiçbir farkı yoktur.

Hoca slaytlarda bazen Unix bazen Linux yazdığını, Linux'un Unix'ten türediğini ve farklı bir nokta yoksa ikisinin aynı okunabileceğini belirtti.

Bu üçlü neden önemlidir? Güvenlik kuralları bu üçlüyle tanımlanır, bu üçlüyle denetlenir ve bir sorun çıktığında bu üçlüyle analiz edilir: bu durum oluştuysa, üçü arasındaki hangi ilişkide sıkıntı vardı, hangi ilişki eksikti?

## 6. Unix güvenlik modeli

Hoca, bir sonraki uygulamanın Unix ve Windows güvenlik modelleri üzerine olacağını, bu yüzden bazı noktaları uygulamayı anlamaya yetecek kadar genel geçeceğini söyledi.

Unix'te:

- **Subject:** kullanıcılar ve prosesler.
- **Object:** en temel haliyle dosyalar ve dizinler. Ama ağ erişimini sağlayan soketler, prosesler arası iletişim için pipe'lar, donanım aygıtları, kernel nesneleri, bir prosesin verisi gibi erişilebilen her kaynak Unix'te dosya olarak görünür. Dosyalara ya karakter karakter (bayt bayt) ya da akış (stream) olarak erişilir.
- **Operation:** read, write, execute.

### 6.1 Kullanıcılar

Slayttaki içerik (ekrandan, 00:35:00): UNIX sistemlerinde birçok hesap vardır.

- **Service accounts:** arka plan proseslerini (ör. web sunucusu) çalıştırmak için kullanılır. Hesaba görevini anlatan bir ad vermek, rastgele bir ad vermekten daha anlamlıdır.
- **User accounts:** genellikle belirli bir insana bağlıdır.

Her hesabın tekil bir tamsayı kimliği vardır: User ID (UID). UID 0, her şeye erişimi olan özel `root` kullanıcısına ayrılmıştır; birçok sistem işlemi yalnız root olarak çalışabilir. `root` adı değiştirilebilir ama 0 değeri kernel'de sabit kodlanmıştır, değiştirilemez. Çoğunlukla ad da değiştirilmez.

Bütün kullanıcılar `/etc/passwd` dosyasında tanımlıdır. Slayttaki örnekte en üstte root, ardından üç servis hesabı (`www-data`: web sunucusu; `backup`: sistem yedeği; `systemd-resolve`: DNS, yani adların adrese ve adreslerin ada çözülmesi) ve en altta iki insan kullanıcısı vardı. Her satırın sonunda kullanıcı bağlandığında çalışacak kabuk tanımlıdır. Servis hesaplarında `/usr/sbin/nologin` yazar: bu hesaplar proses başlatıp sonlandırabilir, kaynaklara erişebilir ama sisteme etkileşimli olarak bağlanamaz. Web servisi veren bir hesabın sistemde etkileşimli bir işi olmadığından bu güvenliği bir kat artırır. <!-- BELİRSİZ: /etc/passwd örneğinin satırları karelerde yok; içerik altyazıdan aktarıldı. -->

### 6.2 Gruplar

Grup, "dosyaları ve diğer sistem kaynaklarını paylaşabilen kullanıcılar topluluğu"dur. Benzer role sahip kullanıcılar bütünü olduğu için gruba rol de denir; örneğin öğrenciler bir rol, öğretim üyeleri başka bir roldür. Yetkiler role verilirse, bir kullanıcı A rolünden B rolüne geçtiğinde yetkilerini tek tek güncellemek gerekmez. Bu, rol tabanlı yetkilendirmenin kolaylığıdır.

Her grubun tekil bir ID'si ve adı vardır; grup bilgisi `/etc/group` dosyasında tutulur. Slayttaki örnekte `root`, `daemon`, `bin`, `sys`, `adm`, `tty` grupları 0, 1, 2, 3, 4, 5 numaralarıyla listelenmişti. Satırın son iki noktasından sonra virgülle ayrılmış olarak grubun üyeleri gelir; örnekte `adm` grubunun üyesi `syslog`'du.

Hoca Unix'te bir kullanıcının yalnız bir gruba üye olabildiğini söyledi.

> **Ders sonrası not:** Hoca "Unix'te bir kullanıcı yalnız bir gruba üye olabilir" dedi. Büyük olasılıkla kastedilen, her kullanıcının `/etc/passwd`'de tek bir birincil grubunun olmasıdır; Linux ve diğer Unix'lerde bir kullanıcı `/etc/group` üzerinden birden çok ek (supplementary) gruba da üye olabilir. Nitekim `/etc/group` satırının sonundaki üye listesi bu amaçla vardır.

### 6.3 Dosya sahipliği ve izinler

Slayttaki içerik (ekrandan, 00:40:00): "All Linux resources — sockets, devices, files — are managed as files. All files and directories have a single user owner and group owner."

```text
zakir@scratch-01:~$ ls -l
total 8
d rwx rwx ---   5 zakir cs155-tas    4096 Apr  2 15:56 homework
d rwx rwx ---   5 zakir cs155-instr  4096 Apr  2 15:56 grades
d rwx rwx r-x  11 zakir cs155-tas    4096 Dec 28 21:09 lectures
- rwx r-x r--   1 zakir dabo         0    Apr 11 04:15 test.py
```

Üçüncü sütun kullanıcı sahibini (user owner), dördüncü sütun grup sahibini (group owner) gösterir. `homework`, `grades` ve `lectures` dizin, `test.py` sıradan bir dosyadır. Hepsinin kullanıcı sahibi `zakir`'dir; `homework` ve `lectures`'ın grup sahibi `cs155-tas` (öğretim asistanları), `grades`'in grup sahibi `cs155-instr` (öğretim görevlileri), `test.py`'nin grup sahibi `dabo`'dur.

Erişim denetiminde user owner ve group owner dışında kalan herkes **other** sınıfındadır. Üç sınıfın her biri için read, write, execute izinleri verilir. İzni yalnız kaynağın sahibi değiştirebilir; ama root da dosyanın sahipliğini değiştirebilir. Dizinlerde x izni, dizine `cd` ile girilebileceği anlamına gelir: x verilmezse dizinin içinde hangi dosya ve dizinlerin olduğu okunabilir ama dizine girilip alt seviyeye geçilemez.

Bu tablo üzerinden çözülen üç soru Örnek Sorular bölümündedir.

### 6.4 Access Control List

Slayttaki içerik (ekrandan, 00:45:00): "UNIX's permission model is a simple implementation of a generic access control strategy known as Access Control Lists (ACLs). Every object has an ACL that identifies what operations subjects can perform. Each access to an object is checked against the object's ACL."

Her nesnenin bir listesi vardır; listede o nesne üzerinde işlem yapma hakkı olan subject'ler ve ne yapabilecekleri yazar. Her erişimde bu liste denetlenir. Slayttaki `hw/` dizini örneği:

| Subject | hw/ |
|---|---|
| Dan | read/write |
| Zakir | read/write |
| Amelie | read |

Rol tabanlı yaklaşımda yetkilerin çözümlenmesi rol, yani grup üzerinden yapılır: haklar gruplara verilir, kullanıcılar ihtiyaca göre gruplar arasında taşınır.

## 7. Unix'te prosesler ve kullanıcı kimlikleri

### 7.1 Proses yalıtımı ve kullanıcı olarak çalışma

İşletim sistemi tasarımı proseslerin birbirinin belleğine erişmesine izin vermez. Prosesler arasında işletim sistemi üzerinden geçen ve yetkilendirmeyle tanınan haberleşme mekanizmaları vardır, ama bunlar bile bir prosesin başka bir prosesin belleğine doğrudan erişmesini kapsamaz.

Her proses belirli bir kullanıcı olarak çalışır:

- Bir proses çalıştırıldığında o kullanıcının UID'sinin izinleriyle çalışır.
- Proses, kullanıcının erişebildiği her dosyaya erişebilir.
- Aynı UID ile başlatılan proseslerin izinleri aynıdır; bir kullanıcı üç, beş ya da yedi proses başlatsa hepsi haklarını o kullanıcıdan alır.
- Root olarak başlayan prosesler gerekli ilklendirmeyi yaptıktan sonra daha az yetkili bir UID'ye geçerek yetkilerini düşürebilir (ör. `www-data`).

Slayttaki içerik (ekrandan, 00:50:00): "When you run a command, it runs with all of your privileges because your shell runs as your user account and forks to start the command. When any process forks, it inherits its parents UID."

Sisteme etkileşimli bağlıyken bir kabuk (shell) ortamında çalışılır; kabuk da girdileri alıp programları başlatan bir programdır. İşletim sistemlerinde yeni bir program başlatmanın temel yolu, var olan programın kopyasını oluşturmaktır (`fork`). Kopya, var olanın kime aitse onun yetkileriyle oluşur; ardından çalıştırılacak program değiştirilir. Yani yeni bir program iki sistem çağrısının arka arkaya çağrılmasıyla başlar: `fork` ve `exec`. Fork edilen proses ebeveyninin UID'sini ve dolayısıyla yetkilerini miras alır.

### 7.2 Üç kullanıcı kimliği

Her Unix'te en az üç UID vardır (sürüme göre daha fazlası olabilir):

- **Effective UID (EUID):** prosesin erişim haklarını belirler.
- **Real UID (RUID):** prosesi başlatan kullanıcıyı belirler.
- **Saved UID (SUID):** effective UID değiştirildiğinde eski değerin yazıldığı alandır; geri dönülebilmesi için saklanır. Adı amacını anlatır.

Başlangıçta üçü de aynıdır; bazı senaryolar bunların değiştirilmesine izin verir. Bazı değişiklikler zafiyet oluşturur, bazıları daha güvenlidir.

Değiştirme kuralları:

- Root, EUID, RUID ve SUID'yi hiçbir kısıtlama olmadan istediği değere ayarlayabilir.
- Yetkisiz (root olmayan) kullanıcılar yalnız EUID'yi değiştirebilir ve EUID'yi yalnız RUID ya da SUID'deki değere ayarlayabilir.
- `setuid(x)`: root çalıştırırsa üç değeri birden x yapar.
- `seteuid(x)`: yalnız effective UID'yi x yapar.

Hocanın sayısal örneği: EUID 100, RUID ve SUID 0 olsun. Yetkisiz bir kullanıcı olarak EUID'yi geri değiştirmek istendiğinde yalnız 0 yapılabilir, çünkü RUID ve SUID alanlarındaki değer 0'dır. 10, 101 ya da 200 yapılamaz.

> **Hocanın vurgusu:** Yetkisiz kullanıcının effective UID'yi yalnız real ya da saved UID değerine ayarlayabildiği ayrımı unutulmamalı.

### 7.3 Apache örneği: setuid ile yetki düşürme

Slayttaki içerik (ekrandan, 00:55:00): "Apache Web Server must start as root because only root can create a socket that listens on port 80 (a privileged port). Without any privilege reduction, any Apache bug would result in the attacker having unrestricted server access. Instead, Apache creates children using the following scheme:"

```c
if (fork() == 0) {
    int sock = socket(":80");
    setuid(getuid("www-data"));
}
```

Apache neden baştan `www-data` olarak çalıştırılmaz? Çünkü 80 ve 443 numaralı portları dinlemesi gerekir ve 1024'ün altındaki portlar ayrıcalıklıdır, yalnız root tarafından açılabilir. Bu yüzden Apache root olarak başlar. `fork()` sonucunun 0 olması çocuk prosesin başarıyla oluşturulduğu ve kodun çocukta çalıştığı anlamına gelir. Çocuk soketi açar, sonra `www-data`'nın UID'sini (`/etc/passwd`'den) alıp `setuid` ile üç kimliği birden o değere çeker. Bundan sonra Apache hem `www-data` tarafından başlatılmış gibi görünür hem de dosyalara `www-data`'ya verilen izinlerle erişir.

(Slayttaki kod şemadır: gerçek C'de `socket` ve `getuid` bu imzalara sahip değildir; bu yüzden derlenmedi.)

### 7.4 SSH örneği: yanlış yetki düşürme

SSH sunucusu (`sshd`) root olarak çalışır. Uzaktan bağlanan kullanıcının kimliği ve parolası doğrulanınca sunucu kendinden bir kopya oluşturur (fork) ve slayttaki şemada çocukta yalnız `seteuid(uid)` çağırır, ardından kabuğu çalıştırır. Bu durumda yalnız effective UID kullanıcınınkine döner; real ve saved UID, sshd root olarak çalıştığı için 0 kalır. Oturumun sahibi real UID'ye göre root görünür, erişim hakları ise gelen kullanıcınınkidir. <!-- BELİRSİZ: SSH örneğinin slayttaki kodu karelerde yok; anlatım altyazıdan alındı. -->

Burada ciddi bir zafiyet vardır: kabuk açıldıktan sonra o kabukta başarılı bir buffer overflow saldırısı yapılıp `setuid` çağrılırsa parametre olarak 0 verilebilir, çünkü real ve saved UID alanlarında 0 vardır. Bu anda kullanıcı root'a dönüşür. Doğrusu `setuid(uid)` kullanmaktır; böylece üç değer de kullanıcının UID'sine çekilir ve böyle bir açıkla yetki yükseltmenin önü kesilir.

Hoca ayrıca slayttaki şemanın basitleştirilmiş olduğunu, gerçekte sabit bir kabuk değil `/etc/passwd`'de o kullanıcı için tanımlanmış kabuğun çalıştırılması gerektiğini belirtti.

### 7.5 Proses ağacı

Slayttaki içerik (ekrandan, 01:00:00): "Main system process starts as root and forks. Output of `pstree -u`":

```text
systemd─┬─accounts-daemon───2*[{accounts-daemon}]
        ├─lighttpd(www-data)
        ├─rsyslogd(syslog)───3*[{rsyslogd}]
        ├─screen(zakir)───bash─┬─zdns───82*[{zdns}]
        │                      └─ziterate
        ├─sshd─┬─sshd───sshd(zakir)───bash───pstree
        │      └─sshd───sshd(dabo)───bash
        └─systemd-resolve(systemd-resolve)
```

Yeni sistemlerde bütün prosesleri `systemd` başlatır. Ağaçta `accounts-daemon`'ın iki kopyası, `www-data` olarak çalışan `lighttpd`, `syslog` olarak çalışan ve üç kopyası olan `rsyslogd`, yerel terminalden `screen` ile bağlı bir kullanıcının kabuğu altındaki programlar, `sshd` ile bağlı iki kullanıcı ve DNS hizmeti veren `systemd-resolve` görülür. Parantez içindeki ad, prosesin hangi kullanıcıyla çalıştığını gösterir.

## 8. Setuid biti ve capability'ler

### 8.1 passwd problemi

Bütün kullanıcılar `/etc/passwd`'de, parolaları `/etc/shadow`'dadır. İki soru vardır:

- `/etc/shadow`'a okuma ve yazma hakkı olan tek kullanıcı root'tur. Root olmayan bir kullanıcı kendi parolasını değiştirmek için bu dosyaya nasıl erişir?
- Erişim sağlansa bile kullanıcının yalnız kendi satırını değiştireceği nasıl garanti edilir? Dosyaya yazma hakkı olan biri root'un ya da başka bir kullanıcının parolasını da değiştirebilir.

### 8.2 Setuid biti

Unix ve Linux kernel'inde tanımlı bir özellik, geçici yetki yükseltmenin ilk ve özgün halidir. Dosyanın rwx üçlüsünde x yerine kullanılan bir s biti tanımlanır. Dosya çalıştırılabilirse ve bu bit varsa, dosyayı kim çalıştırırsa çalıştırsın oluşan prosesin effective UID'si dosyanın sahibi olur. Örneğin sıradan bir kullanıcı, sahibi root olan ve x yerine s bulunan bir komutu çalıştırırsa real ve saved UID kendisi kalırken effective UID root olur; bir süreliğine root yetkisiyle çalışır. Bu, Apache ve SSH örneklerine benzer ama tersten bakar: bir süreliğine başka bir kullanıcıymış gibi davranılır, sonra yetki geri verilir.

Slayttaki içerik (ekrandan, 01:05:00):

```text
zakir@scratch-03:~$ ls -ali /usr/bin/passwd
2235 -rwsr-xr-x 1 root root 59640 Mar 22  2019 /usr/bin/passwd
```

Bu s sayesinde `passwd`'yi kim çalıştırırsa çalıştırsın effective UID root olur ve yalnız root'un okuyup yazabildiği `/etc/shadow`'a erişilebilir. Hiçbir kullanıcının `/etc/shadow`'a doğrudan erişimi yoktur, ama setuid biti sayesinde her kullanıcı kendi kaydını değiştirebilir. Hoca bunu çok akıllıca bir mekanizma olarak nitelendirdi.

### 8.3 Esnekliğin bedeli ve capability'ler

Akıllı mekanizmalar getirdikleri esneklikle birlikte güvenlik sorunları da getirebilir. Klasik Unix'te yetki ayrımı tersten yapılır: effective UID 0 ise her yetki vardır, değilse kısıtlı yetki vardır. Oysa örneklerdeki ihtiyaçlar çok dardır: 1024 altındaki bir porta erişmek ya da bir dosyadaki yalnız kendi satırını değiştirmek için tam root olmak gerekir. Bu çok tehlikelidir; örneğin `passwd` programındaki bir buffer overflow, sistemdeki herhangi bir kullanıcının parolasını değiştirmeye imkan verebilir.

Alternatif, temeli Sun Solaris'te atılmış, bugün Linux ve diğer Unix'lerde bulunan **capability** (yetenek) yapısıdır. Root'un her şeyi yapabilme yeteneği alt gruplara bölünür:

- `CAP_KILL`: proseslere sinyal gönderme. Adı yanıltmasın: ilk başta `kill` yalnız prosesi sonlandırmak için gönderilen bir sinyaldi (dışarıdan gelen bir reset kesmesi gibi). Sonra bu kesme mekanizmasının, donanım seviyesindeki kesmelerin donanımla iletişimi sağlaması gibi, yazılım seviyesinde prosesle iletişim için de kullanılabileceği görüldü. Sistem çağrısının adı `kill` kaldı ama farklı sinyaller gönderilebilir hale geldi. Hocanın ifadesine göre bugün 32 tanınan sinyal vardır.
- `CAP_NET_BIND_SERVICE`: 1024'ten küçük bir porta bağlanıp hizmet verme.
- `CAP_SYS_PTRACE`: başka bir prosesi hata ayıklama amacıyla izleme (trace).

Mantık şudur: sinyal gönderme ihtiyacı varsa yalnız `CAP_KILL`, düşük porttan hizmet ihtiyacı varsa yalnız `CAP_NET_BIND_SERVICE` verilir.

> **Ek bilgi (derste anlatılmadı):** Linux'ta 1-31 arası standart sinyaller ve bunların üstünde gerçek zamanlı sinyaller bulunur; `kill -l` komutu sistemdeki sinyalleri listeler. Toplam sayı sisteme göre değişir.

## 9. Unix modelinin artıları ve eksileri

Slayttaki içerik (ekrandan, 01:10:00):

- Artılar
  - Basit model çoğu durumda koruma sağlar.
  - Pratikte basit sistemlerin çoğunu mümkün kılacak kadar esnektir.
- Eksiler
  - ACL'ler kaba tanelidir; kurumsal karmaşıklığı karşılamaz. Tek bir kullanıcı hesabındaki farklı uygulamaları ayıramaz.
  - Neredeyse bütün sistem işlemleri root erişimi ister ve insanlar özensizdir.

Hocanın açıklaması: basit sistemlerin hata ayıklaması, anlaşılması, analizi ve doğrulanması kolaydır; bu yüzden kendimizi daha rahat hissederiz. Ama bir kullanıcının başlattığı her program, kullanıcının bütün yetkilerine sahip olmak zorunda değildir (capability örneklerinde görüldüğü gibi). Root çok önemli bir kullanıcıdır ve sistem işlemlerinin çoğu yalnız onunla yapılabilir; kullanıcılar ise tembel, dikkatsiz ya da "bir şey olmaz" diye pervasız olabilir. Sonuçta güvenlik açıkları daha kolay ortaya çıkar ve kullanılır.

## 10. Windows güvenlik modeli

Windows'taki ACL yapısı daha esnektir, ama esneklik karmaşıklığı da getirdiği için daha dikkatli olmak gerekir. Unix'te ACL'nin basitleştirilmiş bir uygulaması vardı; Windows'ta nesneler için ACL tam olarak uygulanmıştır ve nesnelere daha ince ayarlı erişim izni verilebilir.

Kullanıcı tarafında:

- Kullanıcılar birden fazla grubun üyesi olabilir ve gruplar iç içe olabilir.
- Birden çok gruba üye olunsa da bir grup birincil (primary) grup olarak belirlenir; bazı senaryolarda bu öne çıkar.
- ACL'lerde allow (izin ver) ve deny (reddet) kuralları vardır. Unix'te ACL yalnız okuyabilir, yazabilir, çalıştırabilir listesiydi; burada bir kullanıcı ya da grup için bir şeye açıkça izin verilebilir ya da bir şey açıkça reddedilebilir.

### 10.1 Nesnelerin security descriptor'ı

Slayttaki içerik (ekrandan, 01:35:00): "Every object has a security descriptor. Specifies who can perform what and audit rules." İçerdikleri:

- Nesnenin sahibi ve birincil grubu için security identifier'lar (SID).
- Discretionary ACL (DACL): kullanıcı ve gruplara izin verilen erişim hakları.
- System ACL (SACL): denetim (audit) kaydı üreten girişim türleri.

Security descriptor, hangi kullanıcının bu nesne üzerinde hangi işlemleri yapabileceğini ve bunun sistem loglarına nasıl yansıyacağını (audit: silme, açma, kapatma, değiştirme, yeniden adlandırma gibi işlemlerin kaydı) belirtir. Unix'teki gibi nesnelerin de sahipliği vardır ve nesneler gruplara ait olabilir.

**Discretionary** "isteğe bağlı, keyfimize kalmış" demektir: nesneye erişim hakkı olan kullanıcı ve gruplar verilir, istenirse hiçbir şey verilmeyebilir. Unix'te buna en yakın durum üç alanın da `---` olmasıdır; owner'a, gruba ve other'a hiçbir şey verilmemiş olur.

**SACL** ise sistemle gelen zorunlu kurallardır: nesnelere şu tür erişimler olduğunda (silme, yeniden adlandırma, açma) sistem loguna kayıt düşülür. Bunlara ekleme yapılabilir ama sistemle gelenler değiştirilemez. Hocanın açıklamasına göre bu yüzden aslında zorunlu (mandatory) niteliktedir; Windows bunlara "mandatory" demez, mutlak olarak izlenecek bir alt kümeyi tanımlayıp "system ACL" adını vermiştir.

### 10.2 Proseslerin security context'i ve access token

Nesnelerde security descriptor varken proseslerde (proses kullanıcıyla ilişkili olduğundan kullanıcılarda da) **security context** vardır ve bu, token'larla gösterilir. Token kavramı capability'yi hatırlatmalıdır. Token'da şunlar bulunur:

- Prosesi çalıştıran kullanıcının ID'si ve grup ID'leri.
- Oturum (login) bilgisi: kullanıcı sisteme etkileşimli bağlıysa onun ID'si; ama bir servis hesabı (`nologin` tanımlı `www-data` gibi) da olabilir.
- Kullanıcı ve grupların sahip olduğu işletim sistemi yetkileri ("list of OS privileges held by user and groups").
- Kısıtlamalar listesi ("list of restrictions"): allow/deny'deki deny tarafı.

Kısıtlamaların allow ile belirtilenlere göre önceliği vardır: önce kısıtlamalar, sonra izinler uygulanır.

**Impersonation (kimliğe bürünme):** bir dosya sunucusu ya da yazıcı sunucusu düşünelim. Kullanıcı yazıcı sunucusuna bir şey bastırmak için gönderir; sunucu bunu kullanıcı adına basmalı ve "şu kullanıcıdan şu kadar sayfa çıktı alındı" diye loglayabilmelidir. En kolay yol, sunucunun gelen token bilgisiyle anlık olarak kendisi gibi değil isteği gönderen proses ve ona bağlı kullanıcıymış gibi davranmasıdır. Unix'te bu iş setuid ile biraz tersten yapılıyordu; Windows'ta daha düzgün biçimde tasarlanmıştır.

### 10.3 Erişim isteği

Slayttaki içerik (ekrandan, 01:40:00): "When a process wants to access an object, it presents its set of security tokens (security context). Windows checks whether the security context has access to the object based on the object's security descriptor."

Proses "elimde bu token'lar, bu yetkiler var; şu nesneye şu şekilde erişmek istiyorum" der (kim, neye, nasıl). Security context alınır, nesnenin security descriptor'ıyla karşılaştırılır ve erişime izin verilir ya da verilmez. Access token, security context'in gösterim biçimidir; Windows'ta aynı şeyin farklı yerlerde farklı adları olabilir.

Slayttaki yapı:

```text
Access token:          User: Mark
                       Group1: Administrators
                       Group2: Poets

Security descriptor:   Revision Number
                       Control flags
                       Owner SID
                       Group SID
                       DACL Pointer
                       SACL Pointer
                         Deny   Poets  Read, Write
                         Allow  Mark   Read, Write
```

Bu örneğin çözümü Örnek Sorular bölümündedir.

**Soru:** Allow ve deny'den hiçbiri seçilmezse ya da ikisi birden seçilirse ne olur? **Cevap:** Hoca önce örneğin görülmesini önerdi; örnekten sonra öğrenci cevabın anlaşıldığını söyledi. Örnekten çıkan sonuç, deny kuralının önceliği olduğudur.

> **Ek bilgi (derste anlatılmadı):** Windows'ta bir kullanıcı ya da grup için DACL'de hiçbir giriş yoksa erişim örtük olarak reddedilir. DACL'nin kendisi hiç yoksa (null DACL) herkese tam erişim verilir; boş bir DACL ise herkese erişimi kapatır.

## 11. ACL ve capability karşılaştırması

Şimdiye kadar Unix ve Windows tarafı, capability'ler ve ACL'ler görüldü. Hocanın aktardığına göre özgün Unix ve türevleri yalnız ACL tabanlıydı; Windows NT ile (NT 3.51 ile birlikte) ACL artı capability tabanlı oldu. Bugün modern Unix'ler de capability içerir; yani iki tarafta da hem capability hem ACL vardır.

- **Capability:** kullanıcının kim olduğunun önemi yoktur; erişimi sağlayacak, elinde bulundurduğu belge (bilet, jeton, ticket, token) önemlidir. Hocanın benzetmesi: arkadaşınızın akbilini alıp otobüste bastınız ve geçtiniz; normalde göstermeniz gerekir ama kimse sormaz, ikiniz de öğrencisiniz ve ödenecek miktar aynıdır. Elinizdeki jeton otobüse binme yeteneğini verdi. Sinemada bileti göstermek de böyledir.
- **ACL:** sistem kullanıcının kim olduğunu bilmek zorundadır, çünkü kullanıcı adına ya da ona karşılık gelen tekil ID'ye göre ne yapabileceğinin tanımlandığı bir liste vardır. Burada user ID öne çıkar.

Capability'de yetki elde tutulan belgeye bağlı olduğundan belgenin kopyalanamaz ve değiştirilemez olması gerekir; dijital ortamda bu kriptografiyle sağlanır.

## 12. Masaüstünde zayıf koruma

Slayttaki içerik (ekrandan, 01:45:00): "Relying on user permission provides user with little protection against malicious applications. Malicious application running as you has access to all of your files. Adobe Acrobat can edit, delete, and encrypt/ransom all of your data."

Eskiden Windows kurulumunda hangi adı girerseniz girin o kullanıcı sistemde yönetici yetkisine sahip olurdu; her programı kurup silebilir, her dosyaya ve kaynağa erişebilirdiniz. Sonra güvenlik seviyeleri devreye girdi: sistem, çalıştırdığınız programın korunaklı bir konuma yazmak istediğini söyleyip izin ister. Bugün masaüstü hayatı bunun üzerine kuruludur.

Bütün bu mekanizmalara rağmen şu senaryo vardır: Adobe Acrobat'ı kendi kullanımınız için siz kurdunuz, sistemde oturum açan da sizsiniz ve yönetici değil sıradan bir kullanıcısınız. Kurulum sırasında size sorulur, güzel. Ama bir web sayfasından ya da e-posta ekinden gelen ve aslında zararlı olan bir şey açtığınızda, o an etkin kullanıcı yine sizsiniz. O zararlının sizin dosyalarınıza erişmesini engelleyecek mekanizma yoktur. Fidye yazılımı içeren bir PDF açıldığında kurulum bile gerekmez, çünkü Acrobat Reader zaten kuruludur; fidye yazılımı arka planda bütün dosyalarınızı alıp şifreleyip yeniden yazabilir. Acrobat sizin kullanıcınızla kurulmuş, dosyalar sizin kullanıcınızla oluşturulmuş, açılan PDF sizin kullanımınızdadır; hepsi aynı seviyededir.

Bu, sistemin en zayıf noktasıdır: kendimizi kendimizden koruyacak bir şey yoktur. Bunun mekanizmalarını kurmak çok zordur, çünkü kullanıcıya birçok kısıt getirmek gerekir; kullanıcı da kendini kısıtlayan şeylere onları kapatacak biçimde cevap verirse bunların bir anlamı kalmaz. Böyle bir açmaz vardır.

## 13. Chrome güvenlik mimarisi

Chrome'un yanında Mozilla, Opera ve Safari de benzer mimari kullanır. Neden Chrome? Hocanın aktardığına göre Google 2006 yılında yaptığı bir incelemede birçok güvenlik zafiyetinin tarayıcılardaki açıklardan kaynaklandığını ve web siteleri üzerinden etkisi yüksek saldırılar yapıldığını gördü. Daha güvenli bir tarayıcı modeli planladı; Chrome modeli ortaya çıktı ve daha sonra diğer tarayıcı üreticileri tarafından da aşağı yukarı benimsendi.

### 13.1 Tek proses yerine çok proses

2006 öncesinde kullanıcı arayüzü, ağ erişimi, rendering, disk erişimi gibi tarayıcının eriştiği her kaynakla ilgili işler tek bir tarayıcı prosesinin içindeki thread'lerdi. Bir prosesin altındaki iki thread birbirinden veri saklayamaz, çünkü prosesin adres uzayını, yani aynı belleği paylaşırlar. Bir thread'in başka bir thread'in verisini görmesini ya da bozmasını engellemek için ek mekanizmalar gerekir. Hocanın ifadesine göre bu mekanizmalar işletim sisteminde vardır ama özellikle Intel mimarisinde uygulanması zordur, çünkü CISC mimarisindeki Intel işlemcilerde register sayısı azdır ve RISC için önerilmiş mekanizmalar ancak belirli bir noktaya kadar uygulanabilir.

Google bu yoldan gitmeyip her şeyi prosese dönüştürmeye karar verdi. Proseslerin bellekleri birbirinden ayrı olduğu için en azından birbirlerinin belleğine bulaşmaları engellenir; her sekme ayrı proses olacağından bir sekme diğerine erişemez. Aralarında ise haberleşmeyi sağlayan bir mekanizma kurulur. Sonuç olarak açılan her sekme bağımsız bir prosestir; daha çok bellek ve sistem kaynağı tüketilir, bir noktadan sonra daha yavaş çalışılır. Hocanın deyişiyle her şeyin bir bedeli vardır: ya hızlı çalışsın güvensiz olsun, ya biraz daha yavaş çalışsın ama güvenli olsun.

### 13.2 Prosesler

- **Browser prosesi:** uygulamanın "chrome" kısmını (adres çubuğu, yer imleri) denetler; ayrıca ağ istekleri gibi görünmeyen ayrıcalıklı işleri yürütür.
- **Renderer prosesi:** bir sekmenin ve sekmedeki her bağımsız adresin, her bağımsız domainin ekranda biçimlendirilmesi için gereken işlerin tamamı burada yapılır.
- **GPU prosesi:** renderer'ların ürettiğinin ekrana yansıtılması bunun üzerinden olur. Dört, beş, yedi sekme açıksa her biri ekrana bir şey göndereceğinden, doğrudan etkileşmelerini engellemek için araya GPU prosesi konmuştur; sistemde GPU varsa görüntülemeyi daha verimli yapmaya da çalışır.
- **Plugin prosesi:** web sitesinden gelen ya da sisteme yüklenmiş eklentileri birbirinden yalıtır. En bilinen eklenti, sürekli güvenlik açığı çıkan Flash'tır.

### 13.3 Proses tabanlı site yalıtımı

Slayttaki şema (ekrandan, 01:55:00): `a.com` sayfası açılmış, sayfa `b.com` ve `c.com`'u iframe olarak içeriyor.

```text
Sekme: a.com          -> Renderer Process (a.com)
  iframe b.com        -> Renderer Process (b.com)
  iframe c.com        -> Renderer Process (c.com)
```

`a.com`'un kendi renderer prosesi sayfayı ayrıştırırken iframe görür görmez yeni bir renderer prosesi oluşturulur ve `b.com`'u o yönetir; diğer iframe için de başka bir renderer oluşturulur. Yani tek bir sayfa bile içeriğine bağlı olarak birden çok proses oluşturabilir. Sayfaların çoğu reklam alanları ve özellikle kullanıcı davranışını izleyen analitik bilgilerin toplanması yüzünden tek bir domainden gelmez; tek sayfa gibi görünen bir sayfa bazen 5, bazen 10 proses başlatabilir. Bu performansı ciddi biçimde etkiler ama güvenlik açısından iyidir.

### 13.4 Broker, reference monitor ve sandbox

Bir **broker** prosesi, diğer proseslerin aralarında nasıl haberleşip haberleşemeyeceğini belirler. Broker'daki **policy engine**'de kurallar vardır: hangi proses hangi isteği yapabilir; tıpkı bir access control list gibi. Broker "simsar" gibi arada geçişi sağlayan yapıdır; bunun genel adı **reference monitor**'dür ve sonraki derste ayrıntılı incelenecektir.

Şemada tırtıklı çizgilerle kutulanan hedef (target) proseslere **sandbox** denir. Kum havuzu askeri bir terimdir: patlayıcıların zarar vermeden imha edilmesi ya da patlayıcı deneyleri kum havuzlarında yapılır ki ters bir durumda çevreye zarar en aza insin.

### 13.5 Chrome'un ek önlemleri

Chrome bu önlemleri öncelikle Windows için geliştirdi, çünkü uç noktada en çok kullanılan ve masaüstünde en çok saldırıya uğrayan işletim sistemi Windows'tur ve saldırıda en çok kullanılan aracı program tarayıcıdır. Hocaya göre buradaki özelliklerin tamamının diğer işletim sistemlerinde de karşılığı vardır.

- **Kısıtlanmış security context:** Chrome kısıtlanmış bir token üretir ve kullanıcı ile grubunu `nobody`'ye ayarlar. `nobody`'nin hiçbir erişim yetkisi yoktur; dosyalarınızın sahibini `nobody` yapmadığınız ya da herkese açıkça erişim vermediğiniz sürece `nobody` bu dosyalara erişemez. Vista ve sonrasında `nobody` ağ erişiminde de benzer kısıtlamalarla karşılaşır.
- **Windows job object:** renderer çok tehlikelidir, çünkü dosyalara ve gelen ağ akışına erişir, onu yorumlayıp ekranda gösterilebilir hale getirir. Slayttaki içerik (ekrandan, 02:00:00): "Renderer runs as a 'Job' object rather than an interactive process. Eliminates access to: desktop and display settings, clipboard, creating subprocesses, access to global atoms table." Etkileşimli bağlanamayan servis hesaplarına (`nologin`) benzer biçimde job olarak çalışan proses komut kabuğu ya da grafik arayüz açamaz, panoya erişemez, tek bir amaç için çalışır ve alt proses oluşturamaz.
- **Ayrı masaüstleri:** Windows'ta bir program bir masaüstünde, diğeri başka bir masaüstünde başlatılabilir; sayı sınırı yoktur ve hepsi aynı ekrana yansıtılır. Aynı masaüstündeki prosesler birbirleriyle proseslerarası iletişim yapabilirken farklı masaüstlerindekiler doğrudan yapamaz, araya bir aracı girmelidir. Chrome ihtiyaç duyduğu prosesler için ayrı masaüstleri oluşturur. Böylece bir sekmedeki zararlı, başka sekmede girilen kullanıcı adı, parola, kimlik numarası ya da banka bilgilerini çalamaz; tuş kaydedicilerin (keylogger) yaptığının önüne geçilir. Teknik olarak işletim sisteminin yalıtımından yararlanılır.
- **Integrity level:** Windows Vista ile gelen bir özelliktir. İnternetten indirilen bir programın sertifikası uygun değilse sistem "emin misin?" diye sorar. Hoca, seviyelendirmenin daha çok uygulama geliştirme için düşünüldüğünü söyledi: geliştirilen uygulamayı her derlemede onaylamak ya da bitmemiş uygulama için sertifika almak anlamsızdır. Beş seviye tanımlanmıştır: untrusted, low, medium, high ve system. Untrusted hiçbir yetkisi olmayan, ne okuyabilen ne yazabilen, tamamen kapana kısılmış bir seviyedir. Low okuyabilir ama yazamaz: security context'te yazma hakkınız olsa bile proses low seviyede çalıştığı için sistem bu yazmayı durdurur. Yani integrity level erişimi daha üst bir seviyeden denetler. Chrome yazma ihtiyacı olmayan bütün proseslerini low seviyede çalıştırır; o proses ele geçirilse bile yazılamaz.

> **Ek bilgi (derste anlatılmadı):** Windows'un zorunlu bütünlük denetiminde (Mandatory Integrity Control) varsayılan kural "no write up"tır: düşük bütünlük seviyesindeki bir proses, daha yüksek seviyedeki nesnelere yazamaz. Kullanıcı dosyaları genellikle medium seviyededir; bu yüzden low seviyedeki bir proses onlara yazamaz.

## 14. Mac OS ve Android

### 14.1 Mac OS uygulama sandbox'ı

Slayttaki içerik (ekrandan, 02:05:00): Mac OS artık birçok uygulamayı sandbox'a alır ve şunlara erişimi aracılık ederek verir:

- Donanım (kamera, mikrofon, USB, yazıcı)
- Ağ bağlantıları (gelen ya da giden)
- Uygulama verisi (takvim, konum, kişiler)
- Kullanıcı dosyaları (İndirilenler, Resimler, Müzik, Filmler, kullanıcının seçtiği dosyalar)

"Access to any resource not explicitly requested in the project definition is rejected by the system at run time." Uygulama geliştirici bir kaynağa erişim gerektiğini açıkça belirtmediyse o kaynağa erişilemez. Belirttiği kaynaklar için de kullanım anında kullanıcıya sorulur: örneğin Zoom istemcisi ilk kurulup kullanıldığında kameraya erişmek için izin ister. Bu noktada sormak daha anlamlıdır, çünkü kullanıcı ne yapıldığını bildiği için daha bilinçli ve doğru cevap verebilir. Windows'ta da benzer şeyler vardır.

### 14.2 Android

Android'in altında Linux vardır ve proses seviyesinde yalıtım uygulanır. Kernel seviyesinde çalışan bir sandbox ve broker'a karşılık gelen bir yapı üzerinden sandbox içindeki prosesler birbirleriyle konuşur. Android uygulamaları Java ile yazılır ve çalışmak için JVM gerekir. Birden çok uygulama aynı JVM altında çalışırsa thread mantığıyla çalışırlar ve aynı proses altındaki thread'lerin verisini yalıtmak zordur. Google'ın çözümü: her Android uygulaması kendi bağımsız JVM'inde, yani bağımsız bir proses olarak çalışır (Chrome mimarisindeki gibi). Uygulamalar haberleşmek isterse bir broker üzerinden ve ondan izin alarak haberleşir: takvime, kişilere erişmek, SMS göndermek ya da internet bağlantısını kullanmak gibi.

## 15. Open design ve keep it simple

Şimdiye kadar defense in depth, least privilege ve privilege separation derinlemesine incelendi.

> **Hocanın vurgusu:** "Güvenli bir sistem tasarlamanın temel prensipleri nelerdir" diye sorulursa beşini birden saymanız lazım; ilk üçünü çok iyi öğrenmiş olmanız gerekiyor.

### 15.1 Open design (açık tasarım)

Bir tasarımın ayrıntılarını gizleyerek o tasarımı güvenli hale getiremezsiniz. Tersine mühendislikle, bilgilerinizin çalınmasıyla ya da içeride çalışan hoşnutsuz bir elemanın ayrılırken her şeyi ifşa etmesiyle tasarım ayrıntıları ortaya çıktığında tamamen açıkta kalırsınız, çünkü bütün güvenliğiniz tasarımın gizliliğine kuruludur. Hocanın ifadesiyle: "Bunu bir kez aklınızdan çıkartın, tasarımın gizliliği üzerine kurulu güvenlik yapılamaz." Güvenliği sağlayan anahtar noktalar, güvenlik mekanizmalarının kendisinden ayrılmalıdır.

Bu çok eski bir ilkedir (ekrandan, 02:10:00): "a crypto system should be secure even if everything about the system, except the key, is public knowledge." (Auguste Kerckhoffs). Yalnız kullanılan anahtar gizlenir; yöntem açıktır. AES, DES, RSA ya da ECC kullanıldığı, anahtarın 1024 ya da 2048 bit olduğu, nasıl kaydırıldığı, XOR'landığı herkesçe bilinir; kodunu siz de yazabilirsiniz. Ama güvenli mesajlaşmada kullanılan anahtarı bilmediğiniz sürece içeriğe ulaşamazsınız. O halde tasarladığımız sistemlerin tasarımı açık olmalı; gizliliği sağlanacak olan, kripto sistemdeki anahtara karşılık gelen anahtar noktalardır. Bunun bir yararı da korunması gereken şeylerin sayısının azalmasıdır.

### 15.2 Keep it simple (basit tut)

Esneklik ve basitlik birbirine zıttır: esneklik karmaşıklık getirir, karmaşıklık basitliği ortadan kaldırır. Basit olmayan yapıların hata ayıklaması, analizi ve doğrulanması çok daha zordur. Karmaşık, bazen öngörülemeyen senaryolar bir araya geldiğinde açıklar oluşabilir. Bu yüzden bütün tasarımlar basit ve temel olmalıdır. "Yarın öbür gün şuna da ihtiyaç olur, şu da olsa fena olmaz" diyerek kullanılmayacak özellikleri bir araya getirirseniz, hocanın deyişiyle açıklarınızı paketleyip saldırganlara hediye olarak önlerine koymuş olabilirsiniz. Beşinci ilke budur: tasarımın basit olması.

## Örnek Sorular

**Soru 1** (ekrandan, 00:40:00; derste sözlü çözüldü, 00:42:00): Aşağıdaki `ls -l` çıktısına göre `cs155-tas` grubunun üyesi olan (sahip olmayan) bir kullanıcı `homework` dizinini okuyabilir mi?

```text
d rwx rwx ---   5 zakir cs155-tas    4096 Apr  2 15:56 homework
d rwx rwx ---   5 zakir cs155-instr  4096 Apr  2 15:56 grades
d rwx rwx r-x  11 zakir cs155-tas    4096 Dec 28 21:09 lectures
- rwx r-x r--   1 zakir dabo         0    Apr 11 04:15 test.py
```

> **Çözüm:** Kullanıcı, user owner (`zakir`) olmadığı için grup izinlerine bakılır. `homework`'ün grup sahibi `cs155-tas`'tır ve grup izni `rwx`'tir. Kullanıcı dizini okuyabilir, içine yazabilir ve (x sayesinde) dizine girebilir. Cevap: evet.

**Soru 2** (ekrandan, 00:40:00; derste sözlü çözüldü, 00:43:03): "If a student has access to this server, which files can they access?" Aynı çıktıya göre sunucuya erişimi olan bir öğrenci hangi dosyalara erişebilir?

> **Çözüm:** Öğrenci ne kullanıcı sahibi ne de gruplardan birinin üyesidir; other sınıfına girer. Other izinleri: `homework` `---` (erişim yok), `grades` `---` (erişim yok), `lectures` `r-x` (okuyabilir ve dizine girebilir ama yazamaz, değiştiremez), `test.py` `r--` (okuyabilir, çalıştıramaz ve değiştiremez).

**Soru 3** (ekrandan, 00:40:00; derste sözlü çözüldü, 00:44:07): `dabo` grubu `test.py` ile ne yapabilir?

> **Çözüm:** `test.py`'nin grup sahibi `dabo`'dur ve grup izni `r-x`'tir. Grup üyeleri dosyayı okuyabilir ve çalıştırabilir, ama değiştiremez.

**Soru 4** (ekrandan, 01:05:00): "How does `passwd` know which user it should allow the caller change the password for?" `passwd` setuid biti sayesinde effective UID root olarak çalışırken, çağıranın hangi kullanıcının parolasını değiştirmesine izin vereceğini nasıl bilir?

> **Çözüm:** Setuid biti yalnız effective UID'yi dosyanın sahibine (root) çevirir; real UID çağıran kullanıcının UID'si olarak kalır. `passwd`, `/etc/shadow`'da yalnız real UID'ye karşılık gelen satırı değiştirir; böylece her kullanıcı yalnız kendi kaydını değiştirebilir.

**Soru 5** (derste sözlü, 00:55:48): Effective UID 100, real UID ve saved UID 0 olan yetkisiz bir proses effective UID'sini hangi değerlere ayarlayabilir?

> **Çözüm:** Yetkisiz bir proses effective UID'yi yalnız real UID ya da saved UID değerine ayarlayabilir. İkisi de 0 olduğundan yalnız 0 yapılabilir; 10, 101 ya da 200 gibi değerler yapılamaz.

**Soru 6** (derste sözlü, 00:58:28): SSH sunucusu kimlik doğrulamadan sonra çocuk proseste yalnız `seteuid(uid)` çağırıp kabuğu başlatırsa nasıl bir zafiyet oluşur?

> **Çözüm:** `sshd` root olarak çalıştığından çocuğun real ve saved UID'si 0 kalır; yalnız effective UID kullanıcınınkine döner. Kabukta başarılı bir buffer overflow ile `setuid(0)` çağrılırsa bu, yetkisiz kullanıcı için bile izinlidir (0, real/saved UID değeridir) ve saldırgan root olur. Önlem `setuid(uid)` ile üç kimliği birden kullanıcının UID'sine çekmektir.

**Soru 7** (ekrandan, 01:40:00; derste sözlü çözüldü, 01:40:48): Access token'ı `User: Mark, Group1: Administrators, Group2: Poets` olan bir proses, DACL'sinde `Deny Poets Read, Write` ve `Allow Mark Read, Write` girişleri bulunan bir nesneye okuma/yazma için erişebilir mi?

> **Çözüm:** Hayır. Kullanıcının adı doğrudan allow girişinde geçse de kısıtlamaların (deny) tasarım gereği önceliği vardır ve önce uygulanır. Mark, Poets grubunun üyesi olduğu için okuma ve yazma reddedilir.

## Dersin Toparlaması

Ders, hataların kaçınılmaz olduğu kabulünden yola çıkarak güvenli sistem tasarımının beş ilkesini verdi: defense in depth, least privilege, privilege separation, open design ve keep it simple. Bu ilkeler subject, object ve operation üçlüsü üzerinden tanımlanan güvenlik politikalarıyla somutlaştırıldı. Unix'te her kaynağın dosya olarak görüldüğü, owner/group/other ve rwx üzerine kurulu basit ACL modeli; real, effective ve saved UID ayrımı; Apache ve SSH örneklerinde yetki düşürmenin doğru ve yanlış yolları; `passwd`'deki setuid biti ve tam root yetkisi yerine capability'lerin kullanılması incelendi.

Windows tarafında security descriptor (SID, DACL, SACL), access token, deny önceliği ve impersonation görüldü; ACL ile capability yaklaşımları karşılaştırıldı. Masaüstünde kullanıcı izinlerinin zararlıya karşı zayıf kaldığı gösterildikten sonra Chrome'un çok prosesli, broker ve sandbox tabanlı mimarisi ile Mac OS ve Android'deki benzer yalıtım yaklaşımları anlatıldı. Broker'ın genel karşılığı olan reference monitor'ün sonraki derste ayrıntılı inceleneceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
