# Ders 2 Genişletilmiş Notu: Kontrol Akışını Ele Geçirme Saldırıları ve Buffer Overflow

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kontrol Ele Geçirme Saldırılarının Amacı
- 2. Zafiyet Türleri ve Zorluk Sırası
- 3. Buffer Overflow'un Tarihçesi ve Yaygınlığı
- 4. Neden C/C++?
- 5. Saldırı İçin Gereken Bilgiler
- 6. 32 Bit Linux Proses Bellek Düzeni
- 7. Stack Frame Yapısı
- 8. Stack Tabanlı Buffer Overflow Örneği
- 9. Shellcode, NOP Slide ve Pratik Zorluklar
- 10. Gerçek Hayattan Buffer Overflow Örnekleri
- 11. Güvensiz C Fonksiyonları
- 12. Diğer Buffer Overflow Fırsatları
- 13. Tarayıcı Heap'inin İstismarı ve Heap Spraying
- 14. Fuzzing ile Taşma Bulma
- 15. Daha Gelişmiş Saldırılar: Double Free ve Use After Free
- 16. Integer Overflow
- 17. Format String Zafiyetleri
- 18. Use After Free: IE11 Örneği
- Örnek Sorular

## 1. Kontrol Ele Geçirme Saldırılarının Amacı

Ders, bir önceki hafta sayılan konulardan "temel kontrol ele geçirme saldırıları" (basic control hijacking attacks) ile başladı. Önce bu saldırının neden ve nasıl yapılabildiği, arka planda nelere ihtiyaç duyulduğu gözden geçirildi, ardından daha ileri türlerine giriş yapıldı.

Saldırganın hedefi, saldırdığı bilgisayar sisteminin kontrolünü ele geçirmektir. Slayttaki ifadeyle: hedef makineyi (örneğin bir web sunucusunu) ele geçirmek, yani uygulamanın kontrol akışını ele geçirerek hedefte istediği kodu çalıştırmak (execute arbitrary code on target by hijacking application control flow) (ekrandan, 00:05:00).

Bunun için sistemde bir servisin çalışıyor olması gerekir. Servisler işletim sistemi açılırken başlayan ve sistem kapanana kadar çalışan program parçalarıdır. Bu yüzden saldırgan, hedef aldığı uygulamanın ayakta olup olmadığı konusunda tereddüt yaşamaz. Web sunucusu, mail sunucusu, DNS sunucusu bunların örnekleridir. Ancak hoca, sürekli çalışmayan, anlık çalıştırılıp biten bir kod parçasında da aynı zafiyetin bulunabileceğini ve bu kod üzerinden de kontrolün ele geçirilebileceğini hatırlattı.

> **Hocanın vurgusu:** Aslında uygulamayı ele geçirmiyoruz, uygulamanın akışını ele geçiriyoruz.

Her uygulamanın bir tasarımı vardır ve gelen girdilere göre belirli çıktılar üretir. Uygulamanın bütün davranışı girdilere göre şekillenmeli, tasarlandığı davranış dışında bir davranış göstermemelidir. Zafiyetler kullanılarak uygulama, hedeflenen amacı dışında başka bir kod parçasını çalıştırmaya yönlendirilir; sonuçta uygulamanın kontrol akışı değiştirilmiş olur.

## 2. Zafiyet Türleri ve Zorluk Sırası

Kontrol akışını ele geçirmek için kullanılan teknikler slaytta şöyle sıralandı (ekrandan, 00:05:00):

- Buffer overflow ve integer overflow saldırıları
- Format string zafiyetleri (format string vulnerabilities)
- Use after free (hoca buna double free'yi de ekledi)

Hoca listenin yukarıdan aşağıya ve soldan sağa artan zorluğu gösterdiğini söyledi. En rahat uygulanan buffer overflow'dur; ardından integer overflow, format string ve en son use after free ile double free gelir. Aynı satırdaki buffer overflow ile integer overflow'dan da buffer overflow daha kolaydır.

Adlandırmadaki fark da anlamlıdır. Buffer overflow, karşı önlem alınmamışsa neredeyse istisnasız kontrolün ele geçirilmesiyle sonuçlandığı için ona "zafiyet" demek zayıf kalır; "buffer overflow attack" demek daha doğrudur. Format string için ise "vulnerability" (zafiyet) denir: bu zafiyet düşük bir ihtimalle saldırıya, daha yüksek bir ihtimalle de erişilmemesi gereken hassas verilere erişmek için kullanılır. Böylece uygulamanın içinde tuttuğu şifreler, kullanıcı bilgileri, bağlantı adresleri gibi verilerin gizliliği ortadan kalkar.

## 3. Buffer Overflow'un Tarihçesi ve Yaygınlığı

Slayt başlığı: "First example: buffer overflows", alt başlık "C/C++ programlarında son derece yaygın bir hata" (ekrandan, 00:10:00).

İlk büyük buffer overflow istismarı 1988'deki Internet Worm'dür (ders tarihinden 32 yıl önce). Saldırı Unix'teki finger servisine (`fingerd`) yapılmıştır. Unix'te servis adlarının sonundaki "d", "daemon" sözcüğünden gelir; hoca bunun Türkçe karşılığının iblis, doğaüstü güçleri olan yaratık olduğunu, bu adın servislerin bir kez çalıştırıldıktan sonra arka planda sürekli çalışıp isteklere cevap vermesinden geldiğini anlattı. Finger bir rehber servisidir: sisteme kayıtlı kişilerin telefon numarası, e-posta adresi, oda ve bina numarası gibi bilgileri sorgulanabilir.

Zafiyeti keşfeden kişi bu servisteki buffer overflow'dan yararlanarak bir gece içinde o dönemin ağının tamamını ele geçirmiştir. "Worm" (solucan) adı da buradan gelir: solucanın toprakta kıvrıla kıvrıla ilerlemesi gibi saldırı, girdiği bilgisayardan ona bağlı bir sonrakine, oradan bir sonrakine geçerek bütün bağlı bilgisayarları ele geçirmiştir.

Slayttaki grafik (kaynak: web.nvd.nist.gov) yıllara göre bildirilen buffer overflow zafiyetlerini gösterir: 1997-2001 arasında sıfıra yakın, 2007'de yaklaşık 450, 2008-2010 arasında 500 civarı, 2015'te 1000'e yakın (ekrandan, 00:10:00). Hoca bu sayıların yorumuna dikkat çekti: 1000, 1000 saldırı demek değildir; 1000 farklı zafiyetli uygulama ya da servis tespit edilmiş demektir. Bu uygulamaların her biri 1000 farklı yerde çalışıyorsa etkilenen kurulum sayısı 1000 × 1000 = 1 milyon olur; 10 000 yerde çalışıyorsa 10 milyon, 100 000 yerde çalışıyorsa 100 milyon. Yani bu sayı aslında çok ciddi bir büyüklüğü gösterir.

## 4. Neden C/C++?

Konunun temelinde C/C++ vardır, ancak anlatılanlar başka dillerde de geçerlidir. C/C++'ın ön planda olmasının nedenleri şunlardır:

- Bütün işletim sistemleri çekirdekten sistem uygulamalarına kadar C/C++ ile yazılmıştır.
- Sistem ve destek kütüphaneleri C/C++ ile yazılmıştır.
- C/C++ çalışma zamanı ortamı (runtime) kurulurken alınan bazı kararlar beraberinde zafiyetler getirmiştir.

"Ben Go, Python ya da Perl kullanıyorum, C/C++'a hiç yaklaşmıyorum" demek bir şey değiştirmez. Bu diller de bir işletim sistemi ve çalışma zamanı ortamında çalışır; hoca bu ortamın %99,9 C/C++ ile üretildiğini söyledi. Ekrana çıktı verirken, diske yazarken ya da ağdan veri okurken bu kütüphaneler kullanılır; dolayısıyla tamamen izole olma şansı yoktur. Bu yüzden zafiyetleri, onlardan nasıl yararlanıldığını ve önlemlerin nasıl kurulacağını iyi anlamak gerekir. Hoca bunun tasarım, geliştirme, hata ayıklama ya da bir güvenlik olayına müdahale sırasında daha etkin önlem almayı sağlayacağını söyledi.

## 5. Saldırı İçin Gereken Bilgiler

Slayttaki "What is needed" listesi (ekrandan, 00:15:00):

- C fonksiyonlarını, stack ve heap yapısını anlamak.
- Sistem çağrılarının nasıl yapıldığını bilmek.
- `exec()` sistem çağrısı.
- Saldırganın hedef makinedeki CPU ve işletim sistemini bilmesi. Örnekler Linux ya da Windows çalıştıran x86 içindir. Ayrıntılar CPU ve işletim sistemine göre biraz değişir: stack frame yapısı (Unix ve Windows) ile little endian ve big endian.

Sistem çağrılarının en önemlisi `exec`'tir, çünkü karşı tarafa enjekte edilen kodun çalışması gerekir ve işletim sistemi altında bir kod parçasını çalıştırmak için kullanılan sistem çağrısı budur. Sistem çağrılarının ayrıntısı İşletim Sistemleri dersinde işlenir; burada yalnızca gereken kadarı görüldü.

İşlemci iki açıdan fark yaratır. Birincisi komut setidir: karşı tarafa hiçbir şey kaynak kod olarak gönderilmez, derlenmiş nesne kodu (object code) gönderilir; bu yüzden hedef işlemcinin mimarisi bilinmelidir. İkincisi endian düzenidir. Bayt düzeyinde endian ayrımı yoktur, çünkü bayt bellekten tek seferde okunup yazılabilen en küçük birimdir. Ancak 2, 4 ya da 8 bayt bir araya geldiğinde (short, 32 bit integer, 64 bit değer) en düşük ve en yüksek anlamlı baytın hangi adreste olacağı önem kazanır:

- **Little endian:** Düşük anlamlı kısım düşük adreste, yüksek anlamlı kısım yüksek adrestedir. Değeri kâğıda yazarken baytları "aynalamak", yani ters sırada yazmak gerekir.
- **Big endian:** Düşük adreste yüksek anlamlı kısım bulunur. Bellek düzeni ile kâğıt üzerine yazma düzeni aynıdır.

Bu fark bilindikten sonra bir CPU tipi için geliştirilmiş saldırıyı başka bir CPU tipine dönüştürmek kolaydır.

İşletim sistemindeki fark ise çalışma zamanı ortamındaki birkaç küçük noktadan gelir; en önemlisi stack frame yapısıdır. Bir fonksiyonu çağırmak için stack'te dönüş adresi, argümanlar ve yerel değişkenlerden oluşan bir veri yapısı kurulur; buna stack frame denir. Unix türevleri ile Windows'taki stack frame biçimi büyük ölçüde benzerdir, küçük farklar kolayca telafi edilir. Dersteki bütün örnekler Linux ve 32 bit üzerinden anlatılacaktır; aynı şeyler Windows ve 64 bit için de geçerlidir, 32 bit yalnızca adresleri kolay söyleyip yazmak için seçilmiştir.

## 6. 32 Bit Linux Proses Bellek Düzeni

İşletim sistemindeki bellek yönetimi her programa bir bellek alanı ayırır. Arka plandaki fiziksel yerleşim işletim sistemine ve yönteme göre değişse de, ön planda mantıksal bir yapı vardır. Buna programın ya da prosesin adres uzayı (address space) veya bellek düzeni (memory layout) denir. Bir işletim sisteminde çalışan bütün proseslerin bellek düzeni aynıdır; yazılımsal mekanizmalar ve donanım desteği sayesinde, istenmedikçe bunlar farklı fiziksel alanları gösterir. Sanal bellek (virtual memory) kavramı bunun üzerine kuruludur. Telefonun içindeki Android, masaüstündeki ya da sunucudaki Linux fark etmez; 32 bit Linux sürümlerinde bütün prosesler aynı düzene sahiptir.

Slayttaki düzen, yüksek adresten düşüğe (ekrandan, 00:20:00):

```text
0xC0000000  ---------------------------
            user stack        (aşağı doğru büyür, tepesi %esp)
            ... boşluk ...
            shared libraries  (yukarı doğru büyür)
0x40000000  ---------------------------
            ... boşluk ...
            run time heap     (yukarı doğru büyür)
            çalıştırılabilir dosyadan yüklenen kısım
0x08048000  ---------------------------
            unused
0           ---------------------------
```

Bölgeler şöyle açıklandı:

- **En üst sınır `0xC0000000`:** Prosesin erişebileceği en yüksek adrestir; üstündeki belleğe proses erişemez. Bu tasarımsal bir karardır. İşletim sisteminin kendi kullandığı ayrı bir kernel stack vardır.
- **User stack:** Kullanıcı programlarının fonksiyon parametrelerinin aktarıldığı, dönüş değerlerinin ve geçici değişkenlerin tutulduğu alandır. Stack yüksek adreslerden düşük adreslere doğru ilerler: push adresi azaltır, pop artırır.
- **Shared libraries:** Paylaşılan kütüphaneler `0x40000000`'dan itibaren yüklenir.
- **Run time heap:** Programın bittiği yerde başlar ve dinamik bellek ayırma içindir. Boyutu önceden bilinmeyen, program akışında belirlenen değişkenler `malloc` ile burada oluşturulur, iş bitince `free` ile bırakılır. Use after free ve double free'deki "free" de budur.
- **Çalıştırılabilir dosya:** 32 bit Linux'ta bütün prosesler `0x08048000` adresinden başlar.
- **Unused:** 0. adresten başlayan bu alan prosesin kullanımına kapalıdır, tamamen işletim sistemine aittir.

Hoca okların yönünü de yorumladı. Programdaki komutlara erişilirken adresler artan yöndedir; dizilerde de 0. elemandan n. elemana doğru gidilir. Yani doğal adresleme pozitif yöndedir. Alttaki iki ok (heap ve kütüphaneler) yukarıyı, stack'in oku ise aşağıyı gösterir. Bunların birbirinin üstüne geçmesi sorundur: user stack paylaşılan kütüphanelerin alanına kadar inerse stack overflow oluşur. Program ile heap birlikte `0x40000000` adresini geçemez; geçmeye kalkarsa heap overflow olur, bu adresten büyük bir kod parçası da çalıştırılamaz. Hoca bu yüzden 32 bitlik sistemde 4 GB'lık adres uzayının tamamının tek bir proses için kullanılamadığını vurguladı.

Saldırgan gözüyle bakıldığında bu teknik bilgiler çok değerlidir. Sistem ne olursa olsun paylaşılan kütüphanelerin `0x40000000`'dan itibaren yükleneceği bilinir; bir sistemde olmazsa olmaz paylaşılan kütüphaneler libc ve libc++'tır ve ilk onlar yerleşir. Çalıştırılabilir dosyanın hangi adresten başladığı, stack'in nasıl ilerlediği de bilinir. Saldırı bu bilgiler kullanılarak kurulacaktır.

> **Ek bilgi (derste anlatılmadı):** Günümüz sistemlerinde adres uzayı düzeni rastgeleleştirme (ASLR) bu sabit adresleri her çalıştırmada değiştirerek saldırganın işini zorlaştırır. Hoca bu tür savunmaların bir sonraki derste ele alınacağını söyledi.

## 7. Stack Frame Yapısı

Slayttaki stack frame, yüksek adresten düşük adrese (ekrandan, 00:30:00):

| Sıra | Alan |
|---|---|
| 1 (en yüksek adres) | arguments (argümanlar) |
| 2 | return address (dönüş adresi) |
| 3 | stack frame pointer (bir önceki frame'i gösterir) |
| 4 | exception handlers |
| 5 | local variables (yerel değişkenler) |
| 6 (en düşük adres, SP burada) | callee saved registers |

Stack'in büyüme yönü yüksek adresten düşüğe doğrudur (high to low stack growth).

**Argümanlar.** Fonksiyonlar parametre kabul etmelidir. Önceki derste konuşulan saldırı vektörü (attack vector), yani saldırı noktası, ancak girdi kabul eden bir yer olabilir; girdi kabul etmiyorsa saldırma şansı yoktur. Bu yüzden incelenecek buffer overflow içeren fonksiyonların hepsi argüman alır. Argümanlar değer ile (by value) ya da referans ile (by reference) aktarılır; değer ile aktarılanın kendisi, referans ile aktarılanın adresi konur. 32 bit mimaride adres 32 bittir. Stack frame'in genişliği de 32 bittir, çünkü dönüş adresi ve stack frame pointer birer adrestir.

**Dönüş adresi.** Fonksiyonun işi bitince döneceği adres, yani çağıranın (caller) adresidir. Çağrılana callee denir.

**Stack frame pointer.** Stack'te birden fazla stack frame bulunur ve bunlar birbirine bağlı liste şeklinde bağlanır. Tek görevi hata ayıklamayı kolaylaştırmaktır: bir yerde hata çıkarsa o fonksiyonu kimin, onu da kimin çağırdığı ve aktarılan argümanlar görülebilir.

**Exception handlers.** C++ istisna yakalama imkânı sağlar. Hoca, zafiyeti anlamak açısından şimdilik önemli olmadığını, yeri gelince anlatacağını söyledi.

**Yerel değişkenler.** Fonksiyon içinde tanımlanan yerel değişkenler fonksiyonun dışına çıkmaz. Hoca bunun nedenini açıkladı: fonksiyondan çıkınca değişkenler yok edilmez, aslında stack'te bir yerde dururlar; kaybolan stack pointer değeridir. Başlangıç referans noktası kalmadığı için onlara erişilemez.

**Callee saved registers.** Çağıran, geri dönüldüğünde bir register dışındaki bütün register'ların içeriğinin değişmemiş olmasını bekler; bu yüzden çağrılan girişte push, çıkışta pop yapar. Değişebilen register mimariye göre farklıdır; Intel'de AX ya da EAX'tir ve dönüş kodu ya da dönüş değeri aktarmak için kullanılır. Saldırı açısından bu kısmın önemi yoktur.

### 7.1 Stack Frame'in Kurulma Adımları

Hoca bu kısmı "çok iyi takip etmenizi istiyorum" diyerek anlattı:

- Başlangıçta stack pointer "high" noktasındadır.
- Çağıran (caller) argümanları `push` komutlarıyla stack'e koyar (ya değerini ya adresini). Dönüş adresine kadar olan kısmı yerleştirmek çağıranın sorumluluğudur.
- Çağıran `call` komutu ile fonksiyonu çağırır. `call` komutu, CPU'nun yapısı gereği donanım olarak dönüş adresini stack'e yerleştirir ve program sayacına çağrılan fonksiyonun adresini yükler. Artık kontrol çağrılandadır.
- Önceki stack frame pointer'ı çağrılan yerleştirir. Bunun için gereken kodu derleyici üretir.
- Yerel değişkenler stack'te yer açılarak oluşturulur. Örneğin fonksiyonda `char a, b;` tanımlanırsa her `char` 1 bayt olduğundan 2 baytlık yer gerekir, yani stack pointer 2 azaltılır. 32 bit mimaride bu azaltma genellikle 4'e bölünebilir bir değere denk gelecek şekilde, yani 32 bite hizalanarak yapılır.
- Son olarak çağrılan, çağıranın o anki register içeriklerini push eder (`push ebx`, `push ecx`, `push edx` gibi).

## 8. Stack Tabanlı Buffer Overflow Örneği

Slayttaki örnek: bir web sunucusunda şu fonksiyon bulunsun (ekrandan, 00:40:00).

```c
void func(char *str) {
    char buf[128];

    strcpy(buf, str);
    do-something(buf);
}
```

Fonksiyon kendisine gelen argümanı yerel bir değişkene kopyalayıp başka bir fonksiyona aktarıyor. Hoca bunun yaygın bir alışkanlık olduğunu, kod incelemelerinin de bunu gösterdiğini söyledi: aktarılan argümanın yerel kopyası alınır, böylece orijinali bozulmaz ve bu kopya (ya da değiştirilmiş hali) başka bir fonksiyona verilir. Sonuçta kodların büyük kısmında iki şey bulunur: bir yerel tampon ve gelen argümanı bu tampona kopyalayan bir kod parçası.

`func()` çağrıldıktan sonra stack şöyledir (ekrandan, 00:40:00):

| Alan | Boyut |
|---|---|
| argument: `str` | 4 bayt (işaretçi, 32 bit) |
| return address | 4 bayt |
| stack frame pointer | 4 bayt |
| `char buf[128]` | 128 bayt (SP burada) |

### 8.1 Tampon Ne Kadar Veri Tutar?

Hoca sınıfa `buf`'ın alabileceği en büyük uzunluğu sordu. Sohbetten 256 ve "128 bit" gibi cevaplar geldi. Hoca ikisini de düzeltti: tip `char` olduğu için her eleman 8 bittir, yani 128 eleman 128 bayttır. Tipin `char` olması bir string tutulacağını, string'in sonuna da sonlandırıcı 0 konması gerektiğini gösterir. Bu yüzden uzunluk 128 olsa da içinde tutulabilecek veri 127 karakterdir.

Ardından 128 baytın kaç adet 32 bitlik sözcükten oluştuğunu sordu; doğru cevap 32 geldi ($128 / 4 = 32$). Yani `buf` için stack pointer 32 sözcük aşağı indirilmiştir. `buf`'ın 0. indisi en düşük adreste, 127. indisi en yüksek adrestedir, çünkü değişkenler pozitif yönde, artan adreslerle adreslenir. Dolayısıyla tampona yazarken stack frame pointer'dan aşağı doğru değil, tam tersine SP'nin gösterdiği yerden stack frame pointer'a doğru yazılır.

Hoca bir soru daha sordu: Assembly'de fonksiyona girdikten sonra stack pointer'ın değeri hangi register'a kopyalanır? Cevap: base pointer'a. Yerel değişkenlere bu base pointer üzerinden pozitif yönde erişilir.

> **Hocanın vurgusu:** Bir fonksiyonda yerel değişkenlere yer açmak, fonksiyona girdikten sonra stack pointer'ı bu değişkenlerin kaplayacağı alan kadar azaltmak ve sonra bu alanı pozitif yönde adreslemek demektir. Bunu güvenlik dersiyle sınırlamayın; mühendisliğinizin temeliyle ilgili bir bilgidir.

### 8.2 136 Baytlık Girdi

`strcpy` sıfır baytıyla karşılaştığında duran bir fonksiyondur. Gelen argüman 136 bayt olsun (ekrandan, 00:45:00). Gönderen tamponun 128 bayt olduğunu bilmiyor olabilir ya da bilerek 136 bayt gönderiyor olabilir. `strcpy` 136 bayt kopyaladıktan sonra durur.

- Verilen: tampon 128 bayt, girdi 136 bayt.
- Taşan kısım: $136 - 128 = 8$ bayt.
- Tampon düşük adresten yüksek adrese doğru doldurulduğu için taşan 8 bayt önce stack frame pointer'ı (4 bayt), sonra dönüş adresini (4 bayt) ezer.
- Sonuç: Slayttaki şekilde `*str` dönüş adresi, stack frame pointer ve `buf` alanının tamamını kaplar (ekrandan, 00:45:00).

Hoca bunu "felaket" diye nitelendirdi: dışarıdan bir girdiyle fonksiyonun dönüş adresi değiştirildi. Dersin başında söz edilen "uygulama kontrol akışının ele geçirilmesi" işte budur. Fonksiyon döndüğünde orijinal adrese değil, saldırganın oraya yazdığı adrese gider.

Saldırgan buraya çalışmasını istediği kodun adresini yazar. Bunun için argümanı 136 değil, örneğin 236 bayt verir ve arkasına kod parçasını ekler. Kod düşük adresten yüksek adrese doğru çalıştığı için başlangıcı dönüş adresinin bulunduğu yerden sonra bir yere denk gelmeli ve oradan ilerlemelidir.

> **Hocanın vurgusu:** Dönüş adresinin değiştirilebilmesinin nedeni `strcpy`'nin sınır kontrolü yapmamasıdır. `buf`'ın en fazla 128 baytlık alanı olduğundan, sonlandırıcıyla birlikte 127 değer saklayabileceğinden haberi yoktur ve durma noktası olarak `str`'nin sonundaki sıfırı kullanır. Dışarıdan verilen girdi tek başına zararsız olabilirdi; ama argümanı yerel tampona kopyalama alışkanlığı ve sınır kontrolü yapmayan kopyalama fonksiyonu birleşince, girdi o fonksiyonun dönüş adresini değiştirdi. Önlem alınmadıysa artık her türlü saldırı yapılabilir.

## 9. Shellcode, NOP Slide ve Pratik Zorluklar

### 9.1 Shellcode

Hoca, Aleph One (Aleph1) adlı bir araştırmacının Intel mimarisi için yayımladığı çok temel bir shellcode'dan söz etti. Bu kod tek satırlık bir işi yapar: `exec("/bin/sh")` ile bir Unix sisteminde shell açar. İstenirse shell açıldığında çalıştırılacak program parçası da eklenebilir. Slayttaki şekilde dönüş adresinden sonra kırmızı alanın devam ettiği, orada kodun bulunduğu gösterildi.
<!-- BELİRSİZ: Altyazıda "EXEC1000SH" yazıyor; bağlamdan exec("/bin/sh") olduğu anlaşılıyor, ama shellcode slaytı kareler arasında yok. -->

> **Ek bilgi (derste anlatılmadı):** Aleph One'ın bu alandaki bilinen çalışması, 1996'da Phrack dergisinde yayımlanan "Smashing the Stack for Fun and Profit" makalesidir; büyük olasılıkla hocanın kastettiği kaynak budur.

### 9.2 Hizalama Sorunu ve NOP Slide

Hoca çözümü işlemcide olan basit bir sorundan söz etti. 32 bitlik işlemciler adreslerin 32 bite hizalanmış (32 bit aligned) olmasını, 16 bitlik işlemciler 16 bite hizalanmış olmasını bekler. Eski 8 bitlik işlemcilerde hizalama yoktu, kod tek ya da çift adresten başlayabiliyordu. 16 bitlik işlemcide adres 2'ye bölünebilir olmalıdır (0, 2, 4...), 1'den başlarsa hata olur. 32 bitlikte de 0'dan, 4'ten başlanır; 1, 2 ya da 3'ten başlanmamalıdır.

Çözüm araya tek baytlık NOP komutları koymaktır. NOP tek bayt olduğu için her adreste başlama hakkına sahiptir: komut setinde geçerli bir komuttur ve işlemcinin onu çalıştırması gerekir. Hizasız adreste işlemci 4 baytı birden alıp yalnız ilgili baytı kullanacağı için bellek erişim döngüsü sayısı artar, yeterince hızlı olmaz ama çalışır. Arka arkaya dizilen NOP'lar bir kaydırak (slide) oluşturur: birinci NOP, ikinci NOP, üçüncü NOP... ta programa kadar gidilir.

NOP dışında Intel mimarisinde tek baytlık başka komutlar da kullanılabilir: hoca EAX'in sıfırlanması için kendisiyle XOR'lanmasını ve AX'in bir artırılmasını (increment) örnek verdi. Bütün XOR ve increment komutları tek bayt değildir, yalnız buradaki özel biçimler tek bayttır.

> **Ders sonrası not:** Hoca NOP'u anlatırken önce "tek bitlik" dedi, hemen ardından tek bayt dedi; doğrusu tek bayttır (x86'da NOP `0x90`). Ayrıca x86'da `xor eax, eax` komutu 2 bayt (`31 C0`) olarak kodlanır; tek baytlık olan `inc eax` (`0x40`) gibi komutlardır. Slayttaki örnek kareler arasında olmadığı için hocanın tam olarak hangi komutu gösterdiği doğrulanamadı.

### 9.3 Saldırganın Dikkat Etmesi Gereken İki Nokta

Slayttaki "Some complications" (ekrandan, 00:50:00):

- Program P `'\0'` karakteri içermemelidir.
- Taşma, `func()` dönmeden programı çökertmemelidir.

İkinci maddenin nedeni: saldırgan bir şeyleri ezip kendi verisini yazarken programı çökertirse program geri dönemez, dönemezse saldırganın kodu çalışmaz.

Bu noktadan buffer overflow'un bir başka kritik özelliği çıkar: başarısız olup programın çökmesine neden olan bir buffer overflow saldırısı otomatik olarak Denial of Service (DoS) saldırısına dönüşür. Kontrolü ele geçirmek daha "kaliteli" bir saldırıdır; ama bir hesap yanlış yapılsa bile karşı taraftaki uygulama çöküyorsa, saldırı farklı kaynaklardan, farklı sıklıklarla tekrarlanarak programın sürekli çökmesi sağlanabilir.

Hoca bir öğrenciye program P'nin hangisi olduğunu, yani saldırganın eklediği kısım mı yoksa bizim fonksiyonumuz mu olduğunu sordu. Cevap: P saldırganın eklediği koddur ve içinde kesinlikle sıfır değeri olmamalıdır, çünkü `strcpy` sıfırdan sonrasını kopyalamaz. Programın ortasında bir sıfır baytı varsa program yarım kopyalanır ve istenen işi yapmaz.

## 10. Gerçek Hayattan Buffer Overflow Örnekleri

Slayttaki "(in)Famous remote stack smashing overflows" (ekrandan, 00:55:00):

Saldırılar uzaktan (internet üzerinden bir web sunucusuna) ya da yakından (terminalden sisteme bağlıyken) yapılabilir. Hoca hedefin servis programı olmak zorunda olmadığını tekrar hatırlattı.

- **Windows animasyonlu imleçleri (ANI), `LoadAniIcon()`:** Windows'un kum saati gibi animasyonlu imleçlerini yükleyen fonksiyonda buffer overflow zafiyeti vardır. Saldırganlar hem simgeler hem de saldırı kodu içeren özel bir animasyonlu simge paketi hazırlar. Simgeler hoşa gittiği için insanlar paketi yükler ve sistemlerinin kontrolü ele geçirilir.
- **Symantec virüs tarayıcısı (Mayıs 2016):** Windows'ta çalıştırılan hemen her şey Portable Executable (PE), yani `.exe` uzantılı dosyalardır. PE başlığında hangi kütüphanelere ve ne kadar belleğe ihtiyaç duyulduğu gibi bilgiler bulunur. Symantec bu başlığı ayrıştırıp dosyanın zararlı olup olmadığına karar verir ve bu ayrıştırmayı en yetkili yerde, kernel'de yapar. Ayrıştırıcıda buffer overflow zafiyeti vardır ("overflow when parsing PE headers ... kernel vuln."). Saldırganlar özel PE başlıklı bir dosya hazırlayıp gönderdiğinde, bu dosyayı tarayan bütün sistemlerin kontrolü ele geçer.

Hoca önlem alırken de dikkat etmek gerektiğini vurguladı. Rastgele bir kodu çalıştırabilmek için saldırılan uygulamanın sistemde en yetkili kullanıcı seviyesinde çalışması gerekir (Unix ve türevlerinde root, Windows'ta administrator). Symantec kodu kendini bir kernel uzantısı olarak kernel'in parçası yapar ve kernel'in yetkisi sınırsızdır. Böylece sistemi koruması gereken program onu daha zayıf ve açık hale getirmiş olur.

## 11. Güvensiz C Fonksiyonları

`strcpy`, `strcat`, `gets` ve `scanf` çok tehlikeli, güvenli olmayan fonksiyonlardır. Hoca `gets` için artık derleyicinin "kullanamazsın" diye doğrudan hata mesajıyla durdurduğunu söyledi. Nedeni şudur: `gets(char *s)` dosyadan ya da klavyeden ne uzunlukta veri okuyacağını bilmez. Arka tarafta hangi uzunlukta tampon ayrılmış olursa olsun, saldırgan ondan büyük bir veri gönderip tamponu taşırabilir.

> **Ek bilgi (derste anlatılmadı):** `gets` C11 standardından çıkarılmıştır. Güncel derleyiciler kullanımında genellikle uyarı verir; sürüme ve ayarlara göre derleme ya da bağlama hatasıyla da karşılaşılabilir.

`strcpy` ve `strcat`'in kopyalanacak en fazla karakter sayısını belirleyen "n"li sürümleri (`strncpy`, `strncat`) vardır. Ancak hoca bazı libc dağıtımlarında `strncpy` ve `strncat`'in hatalı kodlandığını söyledi. Hata fark edilip düzeltilse ve yeni sürüm yayımlansa bile bu, her yerde güncellendiği anlamına gelmez. Dünyada gömülü sistemlerde, masaüstlerinde, set-top box'larda milyonlarca Unix vardır ve hatalı sürüm bir yerlerde yaşamaya devam eder. Bu yüzden çok dikkatli olmak gerekir.

Örneğin Windows C runtime'ında `strcpy_s` adlı "güvenli" (safe) bir sürüm yapılmıştır. `strncpy` ile işlevce aynıdır, parametreleri hedef, hedef boyutu ve kaynak biçimindedir. Ama adı POSIX'e uymadığı için POSIX uyumluluğu, dolayısıyla taşınabilirlik kaybolur. Hocaya göre bunun nedeni, hatalı kopyayı genel bir dağıtım kapsamında kendilerinin düzeltip dağıtamayacak olmalarıdır; burada yerel çözümlerle ilerlemek gerekir.

## 12. Diğer Buffer Overflow Fırsatları

Slayttaki "Buffer overflow opportunities" (ekrandan, 01:00:00):

- **Exception handler'lar:** Stack frame'deki bir exception handler'ın adresinin üzerine yazılır. Exception handler'lar adres içerdiği için onları ezip bir istisna oluşturarak oraya gidilebilir. Hoca bunun ilerideki bir slaytta ayrıntılı inceleneceğini söyledi.
- **Function pointer'lar (örn. PHP 4.0.2, MS MediaPlayer Bitmaps):** Heap ya da stack'te `buf[128]`'in hemen arkasında bir `FuncPtr` varsa, `buf`'ı taşırmak function pointer'ı ezer. Function pointer'lar stack frame içine de yerleştirilir. Örneğin belirli bir boyuttan büyük `switch-case` yapıları function pointer'larla gerçekleştirilir: case değerleri normalize edilip bir function pointer dizisinde indis olarak kullanılır ve doğrudan dolaylı atlama (indirect jump) yapılır; `if`'lerden kurtulmak hem kolay hem hızlıdır. Bu işaretçiler yerel değişkenlerden önce, stack frame pointer ile exception handler'ların bulunduğu arada yer alır. Bu yüzden bir yerel değişken taşırıldığında function pointer'lar da ezilir.
- **Longjmp tamponları, `longjmp(pos)` (örn. Perl 5.003):** `pos`'un yanındaki tamponu taşırmak `pos`'un değerini ezer. Hoca bunu assembly dersindeki segmentli bellek yönetimiyle ilişkilendirdi: bir segment bitince segment değeri değiştirilerek başka bir segmente geçilir; iki adres uzayı arasında geçiş yapıp geri dönebilmek için sabit bir nokta, yani long jump tamponu gerekir. Bu da sonuçta bir adrestir; bir function pointer'dan ya da exception handler işaretçisinden farkı yoktur. Bu adrese müdahale edip kullanılmasını tetiklemek programın akışını değiştirir.

Hoca örneklerin yalnızca bu programlarda bulunduğu, öncesinde ya da sonrasında hiç olmayacağı anlamına gelmediğini belirtti.

### 12.1 C++ Nesneleri ve vtable

C ve C++ şimdiye kadar birlikte anlatıldı, ama C++ denince nesneler (sınıfların çalışan örnekleri, instance) devreye girer. Nesneler çalışma sırasında dinamik olarak oluşturulduğu için heap'te bulunur. Sınıflarda metotlar vardır; temel (base) sınıf metotları kendisi sağlar, ama çoğunlukla metotlar override ya da overload edilir. Bir sınıf miras alınıp tek bir fonksiyonu değiştirilebilir ya da aynı fonksiyonun farklı tipte parametrelerle çağrılan halleri yazılabilir. Bunların hepsinde function pointer'lardan yararlanılır; nesne yönelimli dünyada adı "metot" olsa da aynı şeydir (hoca bunu "tomato, tomato" benzetmesiyle anlattı).

Override ve overload için kullanılan function pointer'ların tutulduğu tabloya **vtable** denir. Nesnelerin içindeki yerel değişkenler de heap'te oluşturulduğundan, heap'teki bir tampon taşarsa arkasındaki vtable ezilebilir: tampona değer yazılıp taşırılınca vtable'daki function pointer saldırganın shellcode'unu gösterir. Hoca, bundan sonra "shellcode'a gidiliyor" denildiğinde önünde adresleme nedeniyle her zaman bir NOP slide bulunduğunun akılda tutulmasını istedi. İleride NOP slide'ın faydasının, bu kez adresin hizasıyla değil, adresin tam bilinmemesiyle ilgili bir durumda görüleceğini söyledi.

## 13. Tarayıcı Heap'inin İstismarı ve Heap Spraying

### 13.1 Kötü Niyetli Web Sitesi

Slayttaki "An example: exploiting the browser heap" (ekrandan, 01:05:00): solda kurbanın tarayıcısı, sağda kötü niyetli web sunucusu vardır. Kurban web sayfası ister, sunucu istismar kodu içeren sayfayı gönderir. Saldırganın amacı siteyi ziyaret eden tarayıcıları enfekte etmektir. Yöntem: tarayıcıya heap overflow'dan yararlanan JavaScript göndermek.

Kurban bu siteye bilmeden, örneğin sosyal mühendislikle yönlendirilmiş olabilir. Gelen sayfa, heap üzerinden function pointer'ları ezerek saldırı yapacak kodu içerir ve bu kod JavaScript'tir. Hoca, konunun C/C++ diye anlatılsa da başka dillerde de geçerli olduğunu burada bir kez daha vurguladı; JavaScript nesne yönelimli dillerle "kafa tutabilecek" durumdadır, oradaki saldırıların adı heap spraying gibi farklı olsa da sonuçta yine bir taşma yapılır.

Hoca durumu "ders almamazlık" diye eleştirdi: JavaScript yorumlanan bir dildir, kod derlenmiş değil kaynak kod olarak gelir. 1988'den beri derlenmiş kod bile dışarıdan girdiyle enjekte edilebilirken, bir sisteme çalıştıracağı kod kaynak halinde gönderilmektedir. Kodun yolda değiştirilmesi (önceki hafta görülen man in the middle ya da man in the browser saldırıları) ayrı bir konudur; kaynak olarak gönderilen şeyde zaten her türlü numara yapılabilir. Bunun sonucunda bugün heap spray ve heap overflow saldırıları vardır; önlemleri olsa da yenileri ya da önlemleri aşan biçimleri sürekli çıkar.

> **Ders sonrası not:** Hoca JavaScript yorumlayıcısı için "o da bir JVM" dedi. JavaScript motorları (V8, SpiderMonkey, Chakra gibi) Java Virtual Machine değildir; JavaScript ile Java farklı dillerdir. Doğrusu "tarayıcının JavaScript motoru"dur.

### 13.2 Açmaz: Shellcode Nerede?

Saldırganın açmazı şudur: kaynak kod tarayıcıya geldiğinde shellcode bellekte nerede yer alacak? vtable'daki işaretçiyi nokta atışı doğru adrese yöneltebilmek için shellcode'un tarayıcı prosesinin heap alanında nerede olduğu bilinmelidir. Cevap çok basittir: heap'in tamamı doldurulur.

### 13.3 Heap Spraying

Slayttaki fikir (ekrandan, 01:10:00):

1. JavaScript ile heap'i shellcode (ve NOP slide'lar) ile püskürt (spray).
2. Sonra vtable işaretçisini püskürtme alanının (heap spray area) herhangi bir yerine yönelt.

Slayttaki şekilde heap içinde bir vtable ve geniş bir "heap spray area" vardır; bu alanda her biri uzun bir NOP slide ve sonunda kısa bir shellcode'dan oluşan çok sayıda blok bulunur. NOP slide shellcode'a göre çok uzundur; hoca shellcode'un 20-30 bayt, hatta daha kısa olabileceğini söyledi. Bir kez bir NOP yakalandı mı kaydırak gibi arka arkaya kayılarak shellcode'a varılır.

Yazılan JavaScript'in tek işi, heap'i taşırmadan tamamen doldurmaktır. Çok abartılırsa heap overflow olur ve tarayıcı çöküp kapanır; hoca eskiden bir sayfa yüklenirken tarayıcının birden kapandığı bu tür olayların görüldüğünü, tarayıcı mimarileri değiştiği için artık görülmediğini söyledi. Kullanıcının algıladığı şey şudur: bir siteye tıklar, sayfa gelirken tarayıcı birden yavaşlar, çünkü heap çok hızlı kullanılmaya başlanır ve işletim sistemi sürekli bellek ayırmak zorunda kalır. Kullanıcı bilgisayarın takıldığını düşünürken kontrol elinden gitmiştir; script bitince her şey normale döner, ama kontrol artık kullanıcıda değildir.

### 13.4 Heap Spray Kodu

Hoca heap spray için kapanan parantezle birlikte yaklaşık 7 satırlık bir JavaScript kodu gösterdi ve satırları şöyle anlattı:

- NOP tanımlanır; JavaScript'te de Intel'de de NOP onaltılık `90`'dır.
- NOP dizgisinin uzunluğu onaltılık `100000`'den küçük olduğu sürece `nop += nop` yapılır; dizgi her adımda ikiye katlanarak (2'nin kuvvetleri biçiminde, logaritmik sayıda adımla) hızla büyür.
- Arkasından shellcode tanımlanır.
- Kritik kısım püskürtmedir: `x = new Array()` ile boyutu verilmemiş bir dizi açılır, sonra 0'dan 1000'e kadar 1000 elemanın her biri NOP + shellcode ile doldurulur.

<!-- BELİRSİZ: Heap spray kodunun slaytı kareler arasında yok; yukarıdaki satırlar altyazıdaki anlatımdan kuruldu, kodun tam metni doğrulanamadı. -->

Hoca dizinin boyutunun verilmemesine özellikle dikkat çekti: bellek ne kadarsa o kadar kullanılır. Öğrencilerin "değişkenin boyutunu neden önceden tanımlayayım" tartışmasına gönderme yaparak, boyut tanımlanmadığında ortalığın karıştığını söyledi. Artık her taraf shellcode doludur. Slayttaki ifadeyle, çok şanssız olunmadıkça (NOP olmayan bir boşluk adresine denk gelinmedikçe) function pointer'ı heap'in neredeyse herhangi bir yerine yöneltmek shellcode'un çalışmasına yol açar.

**Soru:** Neden her yer NOP ile doldurulup en sona tek bir program (shellcode) konmuyor?
**Cevap:** Bellek ayırma arka planda parça parça yapılır, sürekli (contiguous) bir alan olarak yapılmaz. Tek seferde çok büyük bir yer istenirse fiziksel olarak art arda gelen o kadar boş alan bulunmayabilir ve ayırma hiç yapılamayabilir. Onaltılık 100000'lik daha küçük parçalar istenirse bunları alma ihtimali çok daha yüksektir; bu, bellek yöneticisinin çalışma mantığından kaynaklanır. Her yeri NOP ile doldurup sona tek shellcode koymak da olurdu, ama bu yöntem başarı şansını her anlamda artırır.

### 13.5 Savunmalar

Bunun önüne geçmek için tarayıcılarda mimari değişiklikler yapılmıştır. JavaScript dizgileri, yani dışarıdan gelen veri ayrı bir heap alanında tutulur; böylece nesnelerin yaşadığı alanı karıştırması engellenir.

Diğer önlem işletim sistemi ve bellek yönetimiyle ilgilidir. Günümüz işletim sistemleri sanal belleği sayfa (page) mantığıyla destekler. Sayfaların arasına belirli aralıklarla yazılamayan sayfalar yerleştirilir ve NOP slide'lar kesilmeye çalışılır. Slayttaki "cross page overflow" ifadesine göre taşma bir sayfadan öbürüne geçemez; veri yapıları yapısal olarak hep bir sayfanın içinde saklanır, dolayısıyla bir sayfadan büyük taşma olamaz. Ancak bu hem işletim sistemi hem bellek yönetimi açısından başka değişiklikler de gerektirir.

## 14. Fuzzing ile Taşma Bulma

Fuzzing "bulanıklaştırma" demektir; hoca bulanık mantık (fuzzy logic) ile ilişki kurdu: amaç programın "aklını karıştırmak"tır. Buffer overflow yanlış yapıldığında programın çöktüğü bilindiğine göre programa pervasızca, rastgele girdi verilir. Bunu yakalayabilmek için her girdinin sonuna göze çarpan bir işaret (eye catcher) konur; slaytta para kazanıldığı için dolar işareti kullanılmıştır. Hoca beş dolar, altı "&" ya da yedi "#" gibi sonradan yakalanabilecek arka arkaya gelen özel bir sonlandırıcı olabileceğini söyledi.

Slayttaki adımlar (ekrandan, 01:15:00):

- Web sunucusunu yerel makinede çalıştır.
- AFL ile bozuk biçimli istekler üret (sonları `$$$$$` ile biten). Fuzzer'lar bu işi yapan otomatik araçlardır.
- Web sunucusu çökerse taşmanın yerini bulmak için çekirdek dökümünde (core dump) `$$$$$` ara.
- İstismarı kur (bir sonraki derste görülecek güncel savunmalar nedeniyle kolay değildir).

Program çöktüğünde bellek dökümü alınır ve örneğin GNU ortamında `gdb` ile incelenir. Patlamanın hangi adreste olduğu görülür, buradan stack frame, stack frame'den fonksiyon tespit edilir. Fonksiyondan da neyin aktarılması gerektiği ve neden çöktüğü bulunup saldırı buna göre kurulur.

## 15. Daha Gelişmiş Saldırılar: Double Free ve Use After Free

Aradan sonra "More Control Hijacking Attacks" bölümüne geçildi (ekrandan, 01:25:00). Temel saldırı denince buffer overflow anlaşılır; anlatılırken heap overflow'a da girilmişti, o da ileride ayrıntılı görülecek. Buffer overflow ötesinde daha sofistike saldırılar vardır: integer overflow, double free, use after free ve format string.

**Double free:** `malloc` ile ayrılıp `free` ile bırakılan bir yer ikinci kez `free` edilirse ne olacağı net değildir; tamamen bellek yönetiminin nasıl kodlandığına bağlıdır. Bellek yöneticisi oranın ayrılmış bir alan olmadığını fark ediyorsa ikinci `free`'de hiçbir şey yapmadan döner. Kodda ya da tasarımda hata varsa ve bu durum kontrol edilmiyorsa sorun çıkabilir. Örnek olarak CVS (Concurrent Versioning System) sunucusunda böyle bir hatadan yararlanılarak saldırı yapılmıştır: hatalı durumda belirli bir konuma veri yazılmakta, o konum da saldırı için elverişli olmaktadır. Ancak bu koşulların bir araya gelme ihtimali çok düşüktür. Double free çok nadir rastlandığı için ayrıca incelenmeyecektir, ama nadir olması önlem alınmayacağı anlamına gelmez.

**Use after free:** Bir alan ayrılır, kullanılır, `free` ile bırakılır ve sonra aynı alan yeniden kullanılır. Hoca "bir şey olmaz demeyin" dedi: hiçbir şey olmasa gizlilik bozulur, o alandaki bilgi görülür; daha kötüsü kontrol akışı değiştirilebilir. Örneği ilerideki slaytta görüldü (bkz. 18. bölüm).

Ders bundan sonra integer overflow, format string ve use after free'ye sırayla baktı.

## 16. Integer Overflow

Tam sayılar 8, 16, 32 ya da 64 bit gibi sınırlı bitlerle ifade edilir; bit sınırı aşılınca başlangıç değerine dönülür, yani aritmetik moduler hale gelir. Hoca üç örnek verdi:

- **8 bit `char`:** $128 + 128 = 256$; 8 bit en fazla 255 tutabildiği için $256 \bmod 2^8 = 0$, sonuç `c = 0`.
- **16 bit `short`:** onaltılık `0xff80 + 0x80` $= \text{0x10000}$; $\bmod\ 2^{16}$ ile sonuç 0.
- **32 bit `int`:** onaltılık `0xffffff80 + 0x80` $= \text{0x100000000}$; $\bmod\ 2^{32}$ ile sonuç `m = 0`.

<!-- BELİRSİZ: Bu üç örneğin slaytı kareler arasında yok; değerler altyazıdan alındı ve python ile doğrulandı (üçü de 0 verir). -->

### 16.1 Örnek: Uzunluk Kontrolünün Atlatılması

Slayttaki kod (ekrandan, 01:30:00):

```c
void func( char *buf1, *buf2,   unsigned int len1, len2) {
    char temp[256];
    if (len1 + len2 > 256)  {return -1}     // length check
    memcpy(temp,  buf1,  len1);              // cat buffers
    memcpy(temp+len1,  buf2,  len2);
    do-something(temp);                      // do stuff
}
```

Fonksiyona iki tampon ve iki uzunluk aktarılır. Kodu yazan akıllıca davranmış: geçici alan en fazla 256 bayt olduğu için `len1 + len2`'nin 256'yı aşmadığını garanti etmek istemiştir. Fakat integer overflow'u hesaba katmamıştır.

Slayttaki soru: `len1 = 0x80`, `len2 = 0xffffff80` olursa ne olur?

- Verilen: `len1 = 0x80` (128), `len2 = 0xffffff80`, ikisi de 32 bit `unsigned int`.
- İşlem: $\text{0x80} + \text{0xffffff80} = \text{0x100000000}$; 32 bite sığmadığı için sonuç $0$.
- Kontrol: $0 > 256$ yanlıştır, fonksiyon `return -1` ile çıkmaz, alt satıra devam eder.
- Sonuç: ikinci `memcpy`, `len2` kadar (yaklaşık 4 GB) veriyi kopyalamaya çalışır ve alakasız yerlere yazarak heap'i taşırır. Saldırgan `buf2` üzerinden programa çalıştırılmasını istediği kodu enjekte edebilir (slayttaki ifade: "Second memcpy() will overflow heap!!").

Doğru kontrol, her uzunluğun tek tek ve toplamın ayrıca sınır içinde olmasıdır:

```c
/* hocanın sözlü verdiği koşul; derste kod olarak yazılmadı */
if (len1 < 256 && len2 < 256 && len1 + len2 < 256) { /* devam */ }
```

> **Hocanın vurgusu:** Her birinin tek tek sınırlar içinde olduğunu, sonra toplamlarının da sınırlar içinde olduğunu kontrol etmeniz gerekir. Bunu aklınızdan çıkarmayın; integer overflow'un hesaba katılmaması en sık yapılan hatalardan biridir.

Hoca integer overflow istatistiklerini de buffer overflow ile karşılaştırdı: buffer overflow binli mertebelerdeyken, integer overflow zafiyetleri yıllara göre artıp azalsa da en fazla 120'ler civarındadır. Bu, integer overflow üzerinden saldırının daha zor olduğunu, her şeyden önce saldırı vektörünün bulunmasının daha zor olduğunu gösterir; ama göz ardı edileceği anlamına gelmez.
<!-- BELİRSİZ: İstatistik grafiği kareler arasında yok; "120'ler" değeri altyazıdan alındı. -->

## 17. Format String Zafiyetleri

Format string'ler C'de bolca kullanılır, başka dillerde de benzerleri vardır. Örnek fonksiyon bir `char` işaretçisi alır ve içeride `fprintf` ile standart hataya (stderr) yazar. Kodlayan, gelen argümanı olduğu gibi yazdırmıştır; muhtemelen "biçimlendirmek istiyorsa format bilgisini de içine koysun" diye esnek bir tasarım düşünmüştür. Ama bu tasarım çok ciddi bir güvenlik açığına neden olur.

```c
/* derste anlatılan hatalı kullanım ve doğrusu */
fprintf(stderr, user);        /* hatalı */
fprintf(stderr, "%s", user);  /* doğru  */
```

<!-- BELİRSİZ: Format string örnek kodunun slaytı kareler arasında yok; kod hocanın sözlü anlatımından kuruldu. -->

Kullanıcı yedi tane `%s` gönderdi diyelim (sayının önemi yoktur). `%s` "string bas" demektir, ama parametresi yoktur. Fonksiyon o anda stack'te gösterilen yerden 4 baytı alır, bir işaretçi gibi kullanır ve 0 görene kadar içeriği yazdırır. Erişilen adresler erişilemez adreslerse program çöker; bu bir denial of service saldırısıdır. Daha kötüsü, adresler erişilebilirse oradaki içerik dışarı çıkar: belki kullanıcı adı, şifre, veritabanı adı ya da bağlantı URL'si.

Hocaya göre öğrencilerin bugüne kadar kullandığı format string'lerin tamamı veriyi biçimlendirip okuma yönünde çalışır. `%n` ise yazma yönünde çalışır: o ana kadar çıktıya yazılan karakter sayısını tutar (5 karakter yazıldıysa 5, 7 yazıldıysa 7) ve bunu bir değişkene atar. Bu özellik sağa sola hizalama, alt satıra geçme, ekranı ya da sayfayı temizleme gibi işler için düşünülmüştür.

### 17.1 Savunmasız Fonksiyonlar

Slayttaki "Vulnerable functions" (ekrandan, 01:35:00): format string kullanan her fonksiyon.

- Yazdırma: `printf`, `fprintf`, `sprintf`, ... ile `vprintf`, `vfprintf`, `vsprintf`, ...
- Loglama: `syslog`, `err`, `warn`

Hoca `printf` ailesinin ve bunların üzerine kurulu servislerin tamamının sorunlu olduğunu söyledi. Unix ve Linux'ta `err` hata loguna, `warn` uyarı loguna, `syslog` sistem loguna yazar. Her program parçasının sistem loguna yazma yetkisi vardır, bu çok doğal bir yetkidir. `printf` bu fonksiyonlarda yanlış kullanılırsa, bunlar üzerinden hassas bilgi elde edilebilir ya da kontrol ele geçirilebilir.

### 17.2 Bellek İçeriğini Gösterme ve `%n` ile Yazma

Hoca bellek içeriğini gösteren örneği şöyle anlattı: format dizgisindeki her bir belirteçle stack'te ilerlenir; dört belirteçle ilerledikten sonra gelen 32 bitlik değer `%s` ile işaretçi olarak alınır ve gösterdiği adresten itibaren bellek içeriği yazdırılır. Belirteçler değiştirilerek istenen adrese gidilebilir; o adrese erişim varsa içerik okunur.

`%n` örneği: `"hello "` yazdırıldıktan sonra gelen `%n`, o ana kadar yazılan karakter sayısını, yani 6'yı (5 harf + 1 boşluk) ilgili değişkene (`temp`) yazar. Normal kullanımda bu, örneğin 80 karakterlik bir satırda 74 karakter daha yazılabileceğini hesaplamak için kullanılır. Yukarıdaki dört belirteçli dizgide `%s` yerine `%n` konursa, her biri 8 karakter basan dört belirteçten sonra $4 \times 8 = 32$ karakter yazılmış olur ve stack'te o noktada gösterilen adrese 32 değeri yazılır. Böylece belki yalnızca bir bayt değiştirilebilir, ama hoca yalnızca `%n` ile bir bayt değiştirerek yapılmış (az sayıda da olsa) saldırılar bulunduğunu söyledi.

<!-- BELİRSİZ: Bellek dökümü ve %n slaytı kareler arasında yok; format dizgisinin tam metni doğrulanamadı. -->

> **Ders sonrası not:** Hoca her adımda "8 bayt ilerledik" dedi. Klasik örnekte her `%08x` belirteci stack'ten 4 bayt (bir 32 bit sözcük) okur ve çıktıya 8 karakter yazar. Yani stack'te ilerleme sözcük başına 4 bayttır; 8 olan, her belirtecin bastığı karakter sayısıdır. Hocanın `%n` için verdiği 32 değeri de bu 4 × 8 karakterden gelir (belirteçlerin arasında ayraç karakteri varsa sayı büyük olasılıkla buna göre artar).

> **Hocanın vurgusu:** Format string'leri yanlış kullandığınızda mutlaka bir zafiyetin kapısını açarsınız; aralık bir kapı değil, boydan boya açık bir kapı. Bellek içeriğinin dökülmesi, programın çökmesi ya da veri yazılarak bir şeylerin değiştirilmesi, hangi açıdan bakılırsa bakılsın çok ciddi bir güvenlik sorunudur.

## 18. Use After Free: IE11 Örneği

Hoca örneğe geçmeden önce tarayıcıların hiçbirinin "süper güvenli" olmadığını söyledi. Chrome güvenli olmak için ortaya çıkmış, birçok güvenlik özelliği barındıran bir tarayıcıdır (dersin ilerisinde işlenecek). Ancak Chrome'daki 2015-2020 dönemine ait zafiyetler incelendiğinde use after free kaynaklı zafiyetlerin oranı %36,1, diğer bellek kullanımı kaynaklı zafiyetlerin oranı %32,9'dur; toplamda yaklaşık %69 eder. Chrome da C++ ile yazılmıştır. Yani tarama işlemini güvenli hale getirmek için kurallar uygulasa da kendi içinde başka açılardan sorunlar taşır. Internet Explorer 11 de C++ ile yazılmıştır; hoca bunu doğal buldu, çünkü tarayıcıların hızlı olması ve az kaynak tüketmesi gerekir.

<!-- BELİRSİZ: Chrome istatistik slaytı kareler arasında yok. Hoca toplamı "68-69" dedikten sonra bellek yönetimi kaynaklı zafiyetler için "yüzde 77" de dedi; iki değer arasındaki tutarsızlık slayt görülmeden çözülemedi. -->

Slayttaki kod, "IE11 Example: CVE-2014-0282 (simplified)", IE11 C++ ile yazılmıştır (ekrandan, 01:40:00):

```html
<form id="form">
  <textarea id="c1" name="a1" ></textarea>
  <input    id="c2" type="text" name="a2" value="val">
</form>

<script>
  function changer() {
    document.getElementById("form").innerHTML = "";
    CollectGarbage();        // erase  c1 and c2 fields
  }

  document.getElementById("c1").onpropertychange = changer;
  document.getElementById("form").reset();
</script>
```

Hoca kodu adım adım açıkladı. Formda kimliği `c1` olan bir metin alanı (textarea) ve kimliği `c2` olan, varsayılan değeri bulunan bir giriş alanı (input) vardır; bunlara kimlik (id) ya da ad (name: `a1`, `a2`) üzerinden erişilebilir. `changer()` fonksiyonu formun `innerHTML`'ini boşaltarak formu sıfırlar, böylece hem `c1` hem `c2` temizlenir; ardından çöp toplayıcıyı (`CollectGarbage()`) çağırır. `c1`'in `onpropertychange` olayına `changer` bağlanır, yani `c1`'de değişiklik olursa `changer` çalışır. Son satır formu sıfırlar (`reset()`). Hoca bunun saldırıda kullanılmış gerçek bir kod olduğunu vurguladı.

Sorun şöyle oluşur:

- `form.reset()` formdaki bütün elemanların reset metotlarını sırayla çağırır: önce `c1`'in, sonra `c2`'nin.
- `c1`'in reset'i çağrılınca `c1` değiştiği için `changer` tetiklenir.
- `changer` formu boşaltıp çöp toplayıcıyı çağırdığından `c2` serbest kalır, geçerliliğini yitirir.
- Tam bu noktada saldırganın, serbest kalan yere vtable boyutunda bir nesne yerleştirdiğini ve bu sahte vtable'ın shellcode'u gösterdiğini varsayalım.
- Ardından `c2`'nin reset metodu (DoReset) çağrıldığında aslında saldırganın shellcode'u çalışır.

Sahte vtable'ın oraya nasıl yerleşeceği sorusunun cevabı yine JavaScript'in tamamen yorumlanan bir dil olmasında, kaynağın karşı taraftan gelmesinde ve her şey için heap'te yer ayrılmasındadır. Saldırının tam halinde `changer` fonksiyonuna, vtable'ın bulunduğu yeri kaplamak üzere bir string nesnesi ayıran satırlar ("allocate string object to occupy vtable location") eklenir. Saldırgan bunu kendi makinesinde deneyerek yerleştirdiği string nesnesinin vtable ile üst üste geldiğini görür. Böylece vtable'ın yeri ve kendisi tespit edilmiş, içine shellcode'u gösteren işaretçi konmuş olur. DoReset çağrısı da vtable'daki ilgili metodu (hoca vtable'da üç metot olduğunu söyledi) çağırtarak shellcode'u çalıştırır.
<!-- BELİRSİZ: Saldırının tam halini gösteren ikinci slayt kareler arasında yok; anlatım altyazıdan kuruldu. -->

> **Hocanın vurgusu:** Use after free ciddi bir güvenlik açığı olabilir. Free ettiğiniz alanları kullanmayın, kullanmadığınızdan emin olun. Ama bir daha free de etmeyin, yoksa double free zafiyeti oluşur. Free edin ve orayı unutun. Bu kadar masum görünen küçük bir kod parçası ortalığı karıştırabiliyor.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:38:13): `void func(char *str) { char buf[128]; strcpy(buf, str); ... }` fonksiyonunda `buf` en fazla ne uzunlukta veri tutabilir?

> **Çözüm (derste verildi):** `buf` `char` tipinde olduğu için her eleman 8 bit (1 bayt) olup toplam 128 bayttır (256 ya da 128 bit değil). `char` dizisi bir string tutacağından sonuna sonlandırıcı `'\0'` konmalıdır; bu yüzden tutulabilecek veri en fazla 127 karakterdir.

**Soru 2** (derste sözlü, 00:40:29): 128 bayt kaç adet 32 bitlik sözcükten oluşur?

> **Çözüm (derste verildi):** 32 bit = 4 bayt olduğundan $128 / 4 = 32$. Yani `buf` için stack pointer 32 sözcük aşağı indirilir.

**Soru 3** (derste sözlü, 00:41:44): Assembly'de fonksiyona girildikten sonra stack pointer'ın değeri hangi register'a kopyalanır?

> **Çözüm (derste verildi):** Base pointer'a. Yerel değişkenlere bu register üzerinden pozitif yönde erişilir.

**Soru 4** (ekrandan, 00:45:00): `func()` örneğinde `*str` 136 bayt uzunluğunda olursa `strcpy`'den sonra stack nasıl görünür?

> **Çözüm (derste verildi):** `strcpy` sınır kontrolü yapmaz, yalnızca sıfır baytında durur ve 136 baytın hepsini kopyalar. İlk 128 bayt `buf`'ı doldurur, taşan $136 - 128 = 8$ bayt stack frame pointer'ı (4 bayt) ve dönüş adresini (4 bayt) ezer. Fonksiyon döndüğünde saldırganın yazdığı adrese gidilir; kontrol akışı ele geçirilmiş olur.

**Soru 5** (derste sözlü, 00:52:10): "Program P `'\0'` karakteri içermemelidir" maddesindeki program P, saldırganın eklediği kod mudur yoksa saldırılan fonksiyon mu? Neden sıfır içermemelidir?

> **Çözüm (derste verildi):** P saldırganın eklediği koddur. `strcpy` sıfır baytından sonrasını kopyalamadığı için kodun ortasında bir sıfır bulunursa kod yarım kopyalanır ve istenen işi yapmaz.

**Soru 6** (ekrandan, 01:30:00): Aşağıdaki fonksiyonda `len1 = 0x80`, `len2 = 0xffffff80` olursa ne olur?

```c
void func( char *buf1, *buf2,   unsigned int len1, len2) {
    char temp[256];
    if (len1 + len2 > 256)  {return -1}     // length check
    memcpy(temp,  buf1,  len1);              // cat buffers
    memcpy(temp+len1,  buf2,  len2);
    do-something(temp);                      // do stuff
}
```

> **Çözüm (derste verildi):** 32 bitlik `unsigned int` toplamında $\text{0x80} + \text{0xffffff80} = \text{0x100000000}$, $2^{32}$'ye göre mod alınınca $0$ olur. $0 > 256$ yanlış olduğu için kontrol atlatılır ve ikinci `memcpy`, `len2` kadar veriyi kopyalamaya çalışarak heap'i taşırır. Doğru kontrol `len1 < 256`, `len2 < 256` ve `len1 + len2 < 256` koşullarının üçünü birlikte istemektir.

**Soru 7** (derste sözlü, 01:11:58, bir öğrencinin sorusu): Heap spraying'de neden her yer NOP ile doldurulup en sona tek bir shellcode konmuyor da çok sayıda NOP slide + shellcode bloğu kullanılıyor?

> **Çözüm (derste verildi):** Bellek ayırma sürekli (contiguous) bir alan olarak değil parça parça yapılır. Tek seferde çok büyük bir alan istenirse art arda o kadar boş yer bulunmayabilir ve ayırma hiç yapılamayabilir. Onaltılık 100000'lik küçük parçalar istendiğinde ayırmanın yapılma ihtimali çok daha yüksektir ve her parçada shellcode bulunduğu için başarı şansı artar.

## Dersin Toparlaması

Bu derste kontrol ele geçirme saldırılarının temeli kuruldu. Saldırganın amacı uygulamanın kontrol akışını değiştirip hedefte kendi kodunu çalıştırmaktır. Bunun için 32 bit Linux'un sabit bellek düzeni, stack'in aşağı doğru büyümesi ve yerel değişkenlerin yukarı doğru adreslenmesi kullanılır. Sınır kontrolü yapmayan `strcpy` gibi fonksiyonlarla taşan yerel bir tampon, stack frame pointer'ı ve dönüş adresini ezer. Shellcode'un önüne konan NOP slide, hizalama ve adres belirsizliği sorunlarını çözer. Aynı mantık function pointer'lar, `longjmp` tamponları, exception handler'lar ve C++ vtable'ları için de geçerlidir. Tarayıcılarda JavaScript ile heap spraying yapılarak shellcode'un adresini bilme sorunu aşılır. Ardından daha sofistike saldırılara geçildi: toplam kontrolünü sıfıra sararak atlatan integer overflow, `%s` ile bellek okuyup `%n` ile belleğe yazan format string zafiyetleri ve IE11'deki CVE-2014-0282 üzerinden use after free.

Bir sonraki derste bu saldırılara karşı savunma mekanizmalarına (defenses) geçilecek; heap tarafı ve exception handling tarafı da ayrıntılı incelenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
