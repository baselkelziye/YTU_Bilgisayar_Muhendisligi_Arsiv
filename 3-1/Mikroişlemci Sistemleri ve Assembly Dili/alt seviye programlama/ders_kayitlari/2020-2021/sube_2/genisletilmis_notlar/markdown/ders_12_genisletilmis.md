# Ders 12 Genişletilmiş Notu: Kesmeler (Interrupt), Kesme Öncelikleri ve Kesme Vektör Tablosu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kesme Neden Gerekir?
- 2. İşlemci ile Yavaş Birimler Arasındaki İlişki
- 3. Kesme Çeşitleri
- 4. Kesme Öncelikleri
- 5. Kesme Oluştuğunda Yapılan İşlemler
- 6. Kesmeden Dönüş ve Yığın
- 7. Kesme Vektör Tablosunun Görevi ve Konumu
- 8. Vektör Tablosunda Değişiklik
- 9. Kesme Servis Programı Yazarken Dikkat Edilecekler
- 10. Kesmelerin Çağrılması
- Örnek Sorular

## 1. Kesme Neden Gerekir?

Ders, kesme (interrupt) kavramını ve 8086'daki kesme vektör tablosunu ele aldı. Hoca dersin kod yazmaktan çok kavramı kafada canlandırmaya yönelik olduğunu söyledi; kesmelerin kodunun yazılması daha sonraki çalışmalara bırakıldı.

Anlatım tek çekirdekli bir işlemciyle başladı. 8086 da tek çekirdekli çalışır. Tek çekirdekli bir işlemci aynı anda yalnız bir iş yapabilir; 8 çekirdekli bir işlemci de fiziksel olarak en çok 8 işi aynı anda yapabilir. Oysa görev yöneticisi açıldığında yalnız işletim sisteminin yürümesi için yüzlerce işlemin çalıştığı görülür: ağdan paketler gelir, ses kartına veri gönderilir, ekran sürekli yenilenir. Kullanıcı aynı anda müzik dinleyip bir belge yazabilir. Bunun mümkün olması için çeşitli mekanizmalar vardır ve kesme mekanizması bunlardan biridir.

Slayttaki tanım şöyledir (ekrandan, 00:10:00):

- Çeşitli kriterler ve önceliklerle program işleyişlerinin kesintiye uğratılarak eş zamanlı çalışmanın sağlanması interrupt mekanizması ile sağlanır.
- Yavaş birimler ile hızlı birimler arasındaki bağlantıyı sağlarken zaman kaybetmeyi engellemek için kullanılır.
- Çevre birimleri işlemciden daha yavaş çalışır: fare, klavye, yazıcı, monitör.
- Diğer birimler: RAM.

### 1.1 Yavaş birimler ve işlemci zamanı

Hoca hız farkını örneklerle anlattı. Bir sayfanın yazıcıdan çıkması birkaç saniye sürer; yüz sayfa basılırken işlemcinin yalnız yazıcıyı beklemesi, fareyi bile hareket ettirmemesi kabul edilemez. Bir insan saniyede en çok birkaç tuşa basabilir, işlemci ise saniyede milyarlarca kez kontrol yapabilecek kapasitededir. Monitör saniyede 60 kez (ya da oyun monitörlerinde birkaç yüz kez) yenilenir; bu da işlemci için çok yavaştır. Sabit diske ya da SSD'ye yazarken disk tam kapasiteyle çalışırken bile işlemci kullanımı düşük kalır. RAM, işlemci dışındaki en hızlı birimdir ve frekansı işlemcilere yaklaşmıştır; yine de RAM'e yazarken bile işlemcinin aynı anda başka işler yapabilmesi için kesme mekanizmasına ihtiyaç vardır.

Bu yüzden işlemci zamanı bölünür. Hoca bir saniyenin örneğin bir milyar küçük dilime (time slot) bölündüğünü düşünmeyi önerdi. İşlemci bir dilimde video oynatır, bir dilimde fareyi hareket ettirir, bir dilimde klavyeden gelen yazıyı işler; yeni bir iş gelirse ona birkaç dilim ayırır. Ancak dilimler gelişigüzel dağıtılmamalıdır: kullanıcı belge yazıyorken düşünüp bir şey yazmıyorsa klavyeye ayrılan dilimler boşa gider. Dilimleri mantıklı dağıtmanın temel aracı kesme mekanizmasıdır.

## 2. İşlemci ile Yavaş Birimler Arasındaki İlişki

Slaytta üç ilişki türü listelendi: busy waiting, polling ve interrupt; interrupt altında da zaman kesmesi ve grafik kesmesi (ekrandan, 00:20:00).

### 2.1 Busy waiting

Busy waiting'de işlemcinin tek bir işi vardır ve o işin olayını sürekli bekler. Örneğin işlemcinin tek görevi klavyede basılan tuşu okuyup ekrana yazmaksa, tuşa basılmadığı sürece boş boş bekler. Yazıcıya veri gönderen bir program da aynı şekilde yazıcıyı kullanacak birini bekler. İlk mimariler genelde böyleydi: aynı anda tek bir süreç çalışabiliyordu, iş parçacığı (thread) mekanizması yoktu. 400 iş varsa 400 tane busy waiting yapan işlemci gerekirdi.

Hoca bu yöntemin bugün de kullanıldığını vurguladı. Gerçek zamanlı (real-time) işletim sistemlerinde verilen her komuta anında karşılık gelir; günlük kullanılan işletim sistemleri ise gerçek zamanlı değildir ve kullanıcı kum saati ya da dönen simge ile bekletilebilir. Savaş uçağında pilot füze butonuna bastığında ekranda kum saati dönemez; o butona basılmasını izleyen, busy waiting yapan ayrı bir işlemci bulunur.

Hocanın benzetmesi: eve misafir gelecekse busy waiting, kapıyı açıp misafir gelene kadar kapıda beklemektir. Misafir geldiği anda sıfır beklemeyle içeri alınır; ama bu sırada başka hiçbir iş yapılmaz.

### 2.2 Polling

Polling'de işlemci zamanını bölerek belli aralıklarla bir istek olup olmadığına bakar. Benzetmede ev sahibi her beş dakikada bir kapıya gidip kimse gelmiş mi diye bakar; gelmemişse dönüp başka işlerle uğraşır, sonra yine bakar. Polling'de istek olmasa bile her aralıkta o işe zaman ayrılır. Örneğin zaman on parçaya bölünmüşse on iş yapılabilir, ama her biri her saniye kendi payını alır.

Polling de hâlâ kullanılır. Hoca örnek olarak ağ trafiğini verdi: bir topolojide birincil (primary) cihaz diğer cihazları sırayla yoklayarak kimin veri göndereceğini düzenler.

### 2.3 Interrupt

Interrupt mekanizmasında kapıda beklemeye ya da sürekli kapıya bakmaya gerek yoktur: kapıya zil takılmıştır. Gelen zile basar, ev sahibi kapıyı açar. Zil çalmıyorsa kimse gelmemiştir.

"Interrupt" kesmek, bölmek demektir. Ev sahibi kitap okurken zil çalar; zil kitap okumayı keser. İnsan bu durumda sayfaya ayraç koyar, sayfanın ucunu kıvırır ya da sayfa numarasını aklında tutar, sonra kapıya gider. Hoca bu "ayraç koyma" adımının önemli olduğunu vurguladı: kapıdaki işi bitirip döndüğünde kitaba kaldığı yerden devam edebilmek gerekir. İşlemcide bu ayraç, kesme öncesi durumun yığına yazılmasıdır (Bölüm 5).

Interrupt mekanizması diğerlerine göre daha üst düzeydir, ama hemen hizmeti garanti etmez. Birçok kişi zile basarsa istekler bir kuyruğa girer ve işlemci kuyruğu tüketmeye çalışır. Yetişebilirse her şey akıcıdır; yetişemezse kullanıcıya "lütfen bekleyiniz" denir ve kum saati döner.

### 2.4 Zaman kesmesi ve grafik kesmesi

İlk ayrım olarak iki örnek verildi. Grafik kesmesi: ekran 60 Hz ise saniyede 60 kez bir kesme gelip işlemciden ekranı yenilemesini ister. Zaman kesmesi: belirli aralıklarla bilgisayarın saatini bir artırmak için bir kesme üretilir. Hoca bazı kesmelerin bekletilebileceğini ("zili çaldın, birazdan ilgileneceğim"), bazılarının ise hemen ele alınması gerektiğini söyledi. Saati artıran bir kesmenin birkaç milisaniye geciktirilmesi kabul edilemez; bu tür kesmeler önceliklidir.

## 3. Kesme Çeşitleri

Slayttaki sınıflandırma şöyledir (ekrandan, 00:35:00):

- Temel kesmeler
  - Donanım kesmeleri
  - Yazılım kesmeleri
- Interrupt Handler
- Dahili kesmeler
  - Logical interrupt
  - Sıfıra bölme
  - Adım adım çalıştırma
  - Vb.
- Harici kesmeler
  - Maskelenemez kesmeler (NMI)
  - Maskelenebilir kesmeler (INTR)
    - IF durumu önemli!
    - 8259A bütünleşik entegresi üzerinden sürdürülür.

### 3.1 Donanım ve yazılım kesmeleri

Donanım kesmeleri klavyede tuşa basma, fareye tıklama, ekranın yenilenmesi gibi olaylardan doğar. Yazılım kesmeleri program akışının içinde kullanılır; Assembly'de bunun komutu `INT`'tir ve her kesmenin numarası bir kesme tablosunda tanımlıdır. Bir programda ekrana bir şey yazdırmak ya da klavyeden okumak için bir kesme üretilir. Hoca, programlama dillerinde ilk yapılan işin ekrana "Hello World" yazdırmak olduğunu, bu derste ise buna ancak şimdi gelindiğini, çünkü bunun kesmelerle yapıldığını hatırlattı.

Yazılımda kesmelerin açılıp kapatılması kesme bayrağı (IF) ile kontrol edilir. Bir program hiçbir şekilde yarıda kesilmemesi gereken bir iş yapıyorsa, kitap okuyan kişinin kaç kez zil çalınırsa çalınsın kitabı bitirmeden kalkmaması gibi, kesmeler kapatılır. Bunun için daha önce görülen `STI` (set interrupt flag) ve `CLI` (clear interrupt flag) komutları kullanılır.

### 3.2 Interrupt handler

İşletim sistemlerinin bir interrupt handler'ı vardır. Tek bir kapı (port) çalınmaz: ağ kartı paket geldiğini, ekran yenilenmesi gerektiğini, başka birimler başka istekleri bildirir. Interrupt handler bütün bu donanım ve yazılım isteklerini toplar, gerekirse kuyruğa alır ve bazılarına öncelik verir. Bu bir yazılımdır, ama bağlı olduğu donanım birimleri de vardır: 8086'nın 40 bacağından ikisi kesmelerle ilgilidir.

### 3.3 Dahili kesmeler

Sıfıra bölme işlemi yapıldığında otomatik olarak bir kesme üretilir. Sıfıra bölme hem işlemci hem işletim sistemi için güvensiz bir durumdur (unsafe state); işlemciler sıfıra bölmek için tasarlanmadığından bu durumda hemen kesme üretirler. Mantıksal kesmeler (logical interrupt) yapılan mantık işlemleri ya da program akışındaki işlemler sonucunda üretilebilir.

Adım adım çalıştırma da bir kesmedir. Hata ayıklarken program trace ile adım adım çalıştırılır; her adımda program bölünür.

### 3.4 Harici kesmeler: NMI ve INTR

Harici kesmeler maskelenebilir ve maskelenemez olarak ikiye ayrılır. Maskelenemez bir kesme geldiği anda ayraç konur ve o iş mutlaka hemen yapılır. Hoca zaman kesmesini maskelenemez kesmeye örnek verdi: saniyeyi artırma isteği bekletilemez.

> **Ders sonrası not:** Hoca zaman kesmesini maskelenemez kesmeye örnek verdi. PC'de sistem zamanlayıcı kesmesi büyük olasılıkla 8259A üzerinden gelen maskelenebilir bir donanım kesmesidir; NMI bacağı slayttaki gibi bellek hatası gibi kritik durumlar içindir. Hocanın kastı, bu kesmenin geciktirilmemesi gerektiğidir.

Maskelenebilir kesmeler bekletilebilir. Bir insan saniyede en çok birkaç düzine tuşa basabilir; işlemci için bunu kontrol etmek çok kolaydır. Bu yüzden bazen tuşa basılır ve karakter ekrana biraz geç gelir, ya da fare imleci bir an donup sonra kendine gelir. Bu, kesmenin maskelenebildiğini, işlemcinin daha öncelikli işleri öne aldığını gösterir. Maskelenebilir bir kesmenin alınıp alınmayacağı IF bayrağına bağlıdır: program IF'i sıfırlarsa maskelenebilir kesmeler alınmaz; IF birse program kesilebilir.

> **Ek bilgi (derste anlatılmadı):** Deadlock, birden çok sürecin birbirinin tuttuğu kaynağı bekleyerek sonsuza kadar kilitlenmesidir. Hoca bu kavramın işletim sistemleri dersinde işleneceğini söyledi.

Hoca, Zoom gibi bir uygulamanın saniyede yüzlerce kez kesildiğini, insanın bunu fark etmediğini anlattı. İnsan gözü saniyede yaklaşık 25 kereden fazla yenilenen görüntüyü kesintisiz algılar; bu yüzden 500 Hz ile 1000 Hz arasındaki fark gözle anlaşılmaz.

8086'da iki harici kesme bacağı vardır: NMI ve INTR. Bunlar entegrenin fiziksel bacaklarıdır. Maskelenebilir kesmeler 8259A bütünleşik entegresi üzerinden yönetilir; bacaktan gelen istekler bu entegrede işlenir.

### 3.5 Dijital ve analog: müzik örneği

Bir öğrencinin sorusu üzerine hoca kesmelerin müzik dinlerken nasıl çalıştığını anlattı.

**Soru:** Spotify'ın saniyede defalarca kesme alması nasıl oluyor, tam canlandıramadım. **Cevap:** Tek çekirdekli ve 2,4 GHz'lik bir işlemci düşünülsün; bu işlemci bir saniyeyi 2,4 milyar dilime bölebilir. İşlemci bir dilim grubunda müzik verisini okuyup hoparlöre verir, sonra arka planda dosya indiren programa, saati güncellemeye, ekranı yenilemeye, belgeyi kaydetmeye dilim ayırır ve yeniden müziğe döner. Bu döngü saniyede çok kez döndüğü için hoparlörden ses çıkmayan anlar algılanamaz.

Hoca bunu alternatif akımla bağladı: evdeki elektrik sinüs biçimlidir, lamba her periyotta sıfırdan geçer, yani söner, ama bu fark edilmez. Uzaktan bir şehrin ışıklarına bakınca ışık zayıfladığı için yanıp sönme görülebilir. İnsan saniyede 25-30 kezden sık olan olayları sürekli algılar. Dijital müzik de kesik kesik çalınır; bu yüzden hoca analog kayıtların (plak) dinleme deneyiminin farklı olduğunu söyledi.

**Soru:** Saniyede daha çok örnekleme yapılınca kalitede değişim olur mu? **Cevap:** Olur. Müzik uygulamalarında daha yüksek kalitede dinleme seçildiğinde zaman daha çok parçaya bölünür, yani örnekleme frekansı artar ve ses analoğa daha çok yaklaşır, ama hiçbir zaman analog olmaz. Mobil bağlantıda düşük kaliteyle dinlenince örnekleme frekansı azalır. Örnekleme çok düşükse (ör. saniyede 20) ses çok kesik gelir; bu, sinyal işleme derslerinde ya da MATLAB gibi araçlarla denenebilir. Önemli bir nokta: yüksek örnekleme frekansı analog kaynaktan örneklenerek elde edilmelidir. 22 kHz ile örneklenmiş bir dosya bir programla daha yüksek frekansa çıkarılırsa yeni bilgi oluşmaz, var olan örnekler kopyalanır.

**Soru:** Kalite farkı algılanıyorsa insan beyni saniyede 30'dan fazlasını algılayabiliyor demek değil mi? **Cevap:** Evet, algılıyor; özellikle müzik kulağı olan kişiler farkı anlar. Dijital ses gerçeğe yakın bir his verir, ama o his değildir.

## 4. Kesme Öncelikleri

Kesmeler kuyruğa girer ve bir öncelik mekanizmasıyla sıralanır. Slayttaki tablo şöyledir (ekrandan, 00:40:00):

| Öncelik | Kesme | Açıklama |
|---|---|---|
| 1 | Divide by Zero | Hataya neden olan program sonlandırılır. Sistem güvenliğini yitirir. Tekrar başlatılması gerekebilir. |
| 2 | INT # | Yazılım olarak numarası verilen kesmenin çağrılması |
| 3 | INTO | Aritmetik işlemin (MUL/IMUL) sonucunu değerlendirmek içindir. JO/JNO koşullu dallanma komutları da bu amaçla kullanılır. |
| 4 | NMI | INT 02H; bellek üzerinde oluşan kritik hatalarda kullanılır. |
| 5 | INTR | 8259A entegresi üzerinde oluşan donanım kesmeleridir. |
| 6 | Single step | INT 01H; programın adım adım çalışmasını sağlayan kesmedir. |

Hocanın açıklamaları:

- **Divide by zero** en yüksek önceliklidir. İşlemciyi güvensiz duruma düşürdüğü için ilk fırsatta gösterilmelidir; o durumda ekranı yenilemenin ya da saati artırmanın önemi kalmaz. Sıfıra bölündükten sonra "programın geri kalanını da yapalım" denemez, program hemen kesilmelidir.
- **INT #**: `INT` komutuyla numarası verilerek çağrılan yazılım kesmeleridir. Örneğin `INT 21H` ekrana bir şey yazdırmak için kullanılır. Fare, klavye, ekrana yazma, yeni satıra geçme gibi işler için ayrı kesmeler vardır. Kesme numarası bir bayttır, ama her kesmenin alt fonksiyonları olduğundan 8086 için bile kesmelerin anlatıldığı kaynak çok kalındır. Bunlar DOS içinde kodu tanımlı, programcının kullanabileceği kesmelerdir.
- **INTO**: Aritmetik işlem sonucunda taşma (overflow) oluşmuşsa üretilir. Taşma, güvensiz duruma yakın ama ele alınabilir (handle edilebilir) bir durumdur; buna göre koşullu dallanma komutları kullanılabilir.
- **NMI** (`INT 02H`): maskelenemez kesmelerin kontrol edildiği giriştir; bellekte oluşan kritik hatalarda kullanılır.
- **INTR**: maskelenebilir kesmelerdir; 8259A entegresi üzerinden fare hareketi, ekran yenilenmesi, ağ kartından veri okunması gibi donanım kesmeleri gelir. İşlemci çok yoğunsa ağ kartından gelen verileri okuyamaz ve paketler düşer (drop); görüntü donarak izlenir. Bu her zaman ağın yavaşlığından kaynaklanmaz.
- **Single step** (`INT 01H`) en düşük önceliklidir. Adım adım çalıştıran bir insandır ve saniyede ancak birkaç kez tuşa basabilir; işlemci ise saniyede milyarlarca kez kontrol yapabilir.

Arada sorulan bir soru üzerine (Örnek Sorular, Soru 1) hoca molada kaynağa bakıp 8086'da kesme numaralarının ilk değerlerini verdi: INT 0 sıfıra bölme, INT 1 single step, INT 2 maskelenemez kesme (NMI), INT 3 breakpoint, INT 4 aritmetik taşma (overflow). Toplam 256 kesme vardır (0-255) ve her kesmenin alt fonksiyonları olabilir. Örneğin `INT 21H`'nin çok sayıda alt fonksiyonu vardır; programı sonlandırma (terminate program) bunlardan biridir. <!-- BELİRSİZ: 01:17:03'te INT 21H'nin alt fonksiyon sayısı söyleniyor, altyazıda anlaşılmıyor. -->

`INT 21H` DOS kesmesidir. DOS, Windows gibi işletim sistemlerinden önceki bir işletim sistemidir ve derste kullanılan DOSBox ortamı onun kesmelerini sağlar. Program içinde kullanılabilen bir diğer grup da BIOS kesmeleridir.

## 5. Kesme Oluştuğunda Yapılan İşlemler

Hoca bir örnekle başladı: program bir diziyi küçükten büyüğe sıralıyor ve sayıların yarısını sıralamışken bir kesme geliyor. Program yarıda kesilir. Bu anda işlemci şu adımları otomatik olarak yapar (ekrandan, 01:20:00):

1. Bayraklar yığında saklanır (`PUSHF`).
2. `TF = 0`.
3. `IF = 0` (`CLI`).
4. CS yazmacı yığına atılır (`PUSH CS`).
5. IP yazmacı yığına atılır (`PUSH IP`).
6. `INT` çalıştırılır (# × 4 sonucunda vektör tablosundaki adrese erişilir).
   - Alınan ilk word değeri IP yazmacına,
   - İkinci word değeri CS yazmacına yerleştirilir.

Bu adımları programcı yazmaz; arka planda otomatik yapılırlar. Bayraklar, kesme kodu onları bozabileceği için saklanır. CS ve IP, kesme bitince kalınan yere dönebilmek için saklanır; bu, kitaba konan ayracın karşılığıdır.

### 5.1 Yazmaçlar korunuyor mu?

Hoca öğrencilere yazmaçların da korunması gerekip gerekmediğini sordu. Cevap şudur: kesme çağrıldığında ayrı bir program, yani bir yordam çalışır. Harici yordamlarda olduğu gibi, yazmaçları korumak o yordamın sorumluluğundadır. Kesme yordamı kullanacağı yazmaçları başta yığına atar, bitirmeden önce yığından geri çeker. İşlemci kesme oluşurken yazmaçları otomatik saklamaz.

> **Hocanın vurgusu:** Bu sınavda sorulur. Öğrenci slayttaki beş maddeyi görüp "yazmaçlar korunmuyor, kesme çağırınca yazmaçları istediğim gibi bulamıyorum" diye düşünmemeli. Yazmaçları korumak kesme yordamının sorumluluğundadır.

### 5.2 Vektör tablosuna erişim ve tablo boyutu

`INT n` çalıştırıldığında $n \times 4$ adresine gidilir. Vektör tablosu bir arama tablosu (lookup table) gibidir: hangi kesmenin kodunun bellekte hangi adreste olduğunu tutar. İşletim sistemi açılırken kesme kodlarını belleğe yükler; DOS kesmeleri ise donanıma kazınmış durumdadır (güncellenebilir).

Bir kesmenin adresi iki parçadır: hangi kod segmentinde ve o segmentin hangi offsetinde. Kod segmenti değeri 4 onaltılık basamaktan oluşur ve 2 bayt yer kaplar; offset de 2 bayttır. Bu yüzden her kesme için tabloda 4 bayt ayrılır. 256 kesme olduğuna göre tablonun boyutu:

$$256 \times 4 = 1024 \text{ bayt}$$

Hocanın örneği: 17 numaralı kesme çalıştırılmak istenirse $17 \times 4 = 68$ bulunur ve tablonun (onluk) 68. baytına gidilir. Oradaki ilk word (2 bayt) IP'ye, ikinci word CS'ye yazılır. Böylece CS:IP gidilecek kesmenin kodunu gösterir ve kod çalışmaya başlar.

> **Ek bilgi (derste anlatılmadı):** Kesme numarası genelde onaltılık yazılır. Örneğin `INT 21H` için vektör adresi $21\text{H} \times 4 = 84\text{H}$ (onluk 132) olur.

Programcı yalnız BIOS ve DOS kesmelerini kullanmak zorunda değildir; kendi kesmesini de yazabilir. Bu durumda da DOS ve BIOS kesmelerinde olduğu gibi kullandığı yazmaçları kendisi korumalıdır.

> **Hocanın vurgusu:** Bayrakları işlemci kendisi korur, yazmaçları programcıya bırakır. Buna dikkat edin.

## 6. Kesmeden Dönüş ve Yığın

Kesmeden `IRET` (interrupt return) ile dönülür (ekrandan, 01:30:00: "Kesme servis programını yazan; yazmaçlarla ilgili durumları değerlendirmeli, IRET komutu ile kesmeden dönmelidir"). Hoca üç dönüş komutunu karşılaştırdı:

- `RET` (near): near dallanmada CS yığına atılmaz, yalnız offset (IP) atılır. Dönüşte yığından 2 bayt çekilir.
- `RETF` (far): başka bir segmentten dönüldüğü için gitmeden önce CS de yığına atılmıştır. Dönüşte 4 bayt çekilir.
- `IRET`: kesme oluşurken IP, CS ve bayraklar yığına atılmıştır. Dönüşte 6 bayt (3 word) çekilir.

### 6.1 Yığın boyutu ve kesme payı

Hoca her yıl sorulan tipik bir sorunu anlattı: öğrenci yığını idareli kullanmak ister; programında en çok 10 word kullandığını hesaplayıp yığını 10 (hatta 11) word tanımlar, ama yığın taşması (stack overflow) hatası alır. Bunun nedeni, programın kesme alabilmesidir. Kesme geldiğinde işlemci bayrakları, CS ve IP'yi programın kendi yığınına yazar. Yığın düzenlenirken bu 3 word için mutlaka yer bırakılmalıdır. Kesme gelmeyebilir, ama yer yine ayrılır.

Örnek sınav sorusu biçimi (Örnek Sorular, Soru 6): bir kod verilir, içinde çok sayıda `PUSH`/`POP` vardır ve yığının en az ne kadar olması gerektiği sorulur. Kod en çok 8 word kullanıyorsa kesme için 3 word eklenir ve cevap 11 word olur. Bu 3 word kodda görünmez, bilinmesi gerekir.

## 7. Kesme Vektör Tablosunun Görevi ve Konumu

Slayttaki maddeler (ekrandan, 01:35:00):

- Kesme servis programları gerek BIOS gerekse işletim sistemi tarafından sağlanan değişik uzunluktaki kod parçalarıdır.
- Bilgisayar açılışında belleğe yerleştirilirler.
- Farklı bellek alanlarında bulunan bu kodlara erişmek için Vektör Tablosu kullanılır.
- Vektör Tablosunun tek görevi kesmelerin başlangıç adreslerini tutmaktır.
- `00000H`–`003FFH` fiziksel adresleri arasında bulunan 1024 byte'lık alanda bulunur.

Hoca, kesme kodlarının uzunluklarının farklı olabileceğini (biri 30 bayt, diğeri 350 bayt), ama hepsine aynı uzunlukta, 4 baytlık bir adresle erişildiğini vurguladı: 2 bayt kod segmenti, 2 bayt offset. Bilgisayar açılınca ilk iş vektör tablosu belleğe yerleştirilir. Kesmelerin kodları belleğin farklı yerlerindedir; nerede olduklarını bulmak için vektör tablosu bir dizin ya da kitabın içindekiler sayfası gibi kullanılır.

8086'da fiziksel adres 20 bittir ve en çok 1 MB bellek adreslenir. Tablo bu alanın en başındadır; son adresi $1024 - 1 = 1023 = 3\text{FFH}$'dir. Her adres iki word ile (offset ve kesim adresi) ifade edildiği için $1024 / 4 = 256$ kesme sığar.

> **Ders sonrası not:** Altyazıda fiziksel adresin "20 byte" olduğu geçiyor; doğrusu 20 bittir ($2^{20}$ = 1 MB). Bu büyük olasılıkla konuşma ya da Whisper kaynaklı bir kaymadır.

### 7.1 Kendi kesmesini yazma ve var olanı değiştirme

Kullanıcıya ayrılmış kesmeler `60H`–`67H` arasındadır; programcı bu numaralara kendi kodunu yazabilir. Var olan bir kesme yordamının yerine de kod yazılabilir. Hoca burada bir soru sordu: yeni kod eski kodun yerine sığmazsa ne yapılır? Cevap: `JMP` ile başka bir segmente atlanır, kod orada istenildiği kadar uzun yazılır, sonra geri dönülür (Örnek Sorular, Soru 8).

Var olan bir kesmeyi değiştirmenin tipik amacı, hocanın deyişiyle virüs yazmaktır. Örneğin farenin sol ve sağ tuş kesmelerinin kodları birbirine karıştırılabilir ya da fare hareket ettikçe yeni pencereler açılabilir. Hoca bu konuları, ileride antivirüs geliştirme gibi işlerde nereye müdahale edildiğini bilmek için anlattığını söyledi. Günümüzdeki zararlı yazılımlar kullanıcıya fark ettirmeden çalışır: örneğin her Enter'a basıldığında vektör tablosuna eklenmiş bir kod çalışır ve bilgisayar kullanıcının haberi olmadan başka işlerde kullanılır.

## 8. Vektör Tablosunda Değişiklik

Slayttaki maddeler (ekrandan, 01:45:00):

- Programcı kendi kesmesini yazabilir.
- Var olan bir kesmeden hemen önce devreye girebilecek bir kesme yazabilir.
- Her iki durumda da yazılan kesme vektör tablosuna yerleştirilmelidir.
- Bunun için yapılması gereken işlemler:
  1. Kesmenin TSR ile belleğe yerleştirilmiş olması gerekir (TSR: Terminate and Stay Resident).
  2. Yazılan kodun adresinin (offset + kesim) Vektör Tablosunda ilgili alanlara yazılması gerekir (Kesmeler disable edilmelidir. Edilmezse?).
  3. Değiştirilecek kesmenin adresi saklanmalıdır.
  4. INT 21H, Fonksiyon 15H (Set Interrupt Vector) kullanılarak yazılan kesme kodunun adresi vektör tablosuna yazılmalıdır.
  5. Kesmelere izin verilmelidir.
     - Kendi kesmemizi yazmışsak IRET ile dönmeliyiz.
     - Orijinal kesmeden önce çalışmışsak JMP ile orijinal kesme adresine gitmeli ve akışa oradan devam etmeliyiz.
  6. Kullanım tamamlandıktan sonra orijinal kesmenin adresi vektör tablosuna yazılmalıdır.

### 8.1 Adımların açıklaması

Programcı kendi kesmesini yazınca kodun hangi kod segmentinde ve hangi offsette olduğunu vektör tablosuna bildirmelidir. Hoca burada belleğin (RAM) uçucu (volatile) olduğunu, yani bilgisayar kapanınca içeriğin silindiğini hatırlattı ve kesmenin kalıcı olması için TSR ile belleğe yerleştirilmesi gerektiğini söyledi.

Var olan bir kesmeden önce çalışan bir kod yazılırsa, orijinal kesme kodunun önüne `JMP` ile kendi koda atlanır, kendi iş yapılır, sonra `JMP` ile orijinal koda geri dönülür. Böylece orijinal işlev (ör. fare hareketi) de çalışmaya devam eder. Orijinal kesmeye hiç dönülmezse onun işlevi yerine getirilmez, yalnız yeni kod çalışır. Bu da istenebilir: örneğin sol tuşa basınca yalnız bir uygulamanın açılması isteniyorsa eski kod devre dışı bırakılır. Eski koda da dönülürse hem uygulama açılır hem sol tuşun normal işlevi yapılır.

Değiştirilecek kesmenin vektör tablosundaki 4 baytlık adresi kaybedilmek istenmiyorsa bir yerde saklanmalıdır. Yeni adres tabloya bir DOS kesmesiyle yazılır. Bu işlem bölünmez bir işlem (transaction) gibi olmalıdır; bu yüzden başlangıçta kesmeler kapatılır, işlem bitince yeniden izin verilir.

Kesmenin yalnız bir kez çalışması isteniyorsa, örneğin sol tuş kesmesinin yerine bir kez çalışacak bir kod konmuşsa, kullanım tamamlanınca orijinal kesmenin adresi tablodaki yerine geri yazılmalıdır. Kullanıcı bir kez tıklar, tıklama çalışmamış gibi görünür; ikinci tıklamadan itibaren her şey normal çalışır.

> **Ders sonrası not:** Slaytta ve derste vektörü yazmak için "INT 21H Fonksiyon 15H (Set Interrupt Vector)" denildi. DOS'ta kesme vektörünü yazan fonksiyon büyük olasılıkla `AH = 25H`'tir (vektörü okuyan `AH = 35H`); `15H` slayt hatası olmalıdır.

**Soru:** Kaydettiğimiz değerleri nerede saklıyoruz, bilgisayar kapanınca kaybolmuyor mu? **Cevap:** Hoca, TSR ile yazılan kodun bellekte kalıcı olduğunu, bilgisayar kapatılınca sıfırlanmadığını söyledi.

> **Ders sonrası not:** TSR (Terminate and Stay Resident), programın sonlandıktan sonra kodunun bellekte (RAM'de) kalmasını sağlar; elektrik kesilince RAM silinir. Kalıcılık için kesmeyi yükleyen program büyük olasılıkla her açılışta yeniden çalıştırılmalıdır (ör. açılış betiğine eklenerek).

## 9. Kesme Servis Programı Yazarken Dikkat Edilecekler

Hoca kesme servis programı yazarken şu kuralları sıraladı:

- Kesme koduna girildiğinde kesmelere izin vermek iyi olur. Yazılan kesme de başka kesmelere izin verebilir; bir kesme kodu çalışırken de kesilebilir. Kesilmesi istenmiyorsa izin verilmez. Bu bir öneridir.
- Kesme içinde yazmaçların önceki değerleri korunmalıdır: kullanılan yazmaçlar kesmeye girince yığına atılır, çıkmadan hemen önce yığından geri çekilir.
- Kesme programı birden fazla kesim (ör. veri kesimi ve ekstra kesim) kullanacaksa, kesmeye gitmeden önce ilgili kesim değerleri yazmaçlara yazılmalıdır.
- Donanım kesmesi yerine geçecek bir BIOS kesmesi yazılacaksa işletim sistemine ait DOS fonksiyonları kullanılamaz. Kesme içinden başka kesme çağrılabilir; ancak BIOS'un üzerine DOS yerine başka bir işletim sistemi de yüklenebileceği için BIOS DOS kesmelerini tanımaz. DOS BIOS kesmelerini tanır, tersi geçerli değildir.
- Kesmenin programı (yalnız tablodaki adresi değil, kodun kendisi) TSR ile belleğe yerleştirilmelidir. Yeni işlemcilerde TSR'a benzer farklı mekanizmalar vardır.
- Yığına veri konduysa dönmeden önce temizlenmeli, yığın bulunduğu gibi bırakılmalıdır.

> **Hocanın vurgusu:** Yazmaçların korunmasını tekrar tekrar vurguluyorum; tekrar tekrar vurguladığım şeyleri genelde sınavda sorarım.

## 10. Kesmelerin Çağrılması

Slayttaki maddeler (ekrandan, 01:50:00):

- `00H`–`1FH` arasında BIOS kesmeleri,
- `20H`–`2FH` arasında DOS kesmeleri bulunur.
- Kesmeler çağrılırken fonksiyon numarası `AH`'a yazılır.

Her kesmenin fonksiyonları, her fonksiyonun da alt fonksiyonları olabilir. Fonksiyon numarası `AH`'a, varsa alt fonksiyon numarası `AL`'ye yazılır, sonra `INT` komutu kesme numarasıyla çağrılır. Hoca örnek olarak `MOV AH, 17H` yazıldığında 17H numaralı fonksiyonun seçildiğini, `INT 21H` komutundaki 21'in de kesmenin numarası olduğunu söyledi.

21 numaralı kesmenin 1 numaralı fonksiyonu şöyle çağrılır:

```asm
MOV AH, 1
INT 21H
```

21 numaralı kesmenin 17 numaralı fonksiyonunun 2 numaralı alt fonksiyonu şöyle çağrılır (Örnek Sorular, Soru 9):

```asm
MOV AL, 2
MOV AH, 17
INT 21H
```

> **Ek bilgi (derste anlatılmadı):** `INT 21H`'nin `AH = 01H` fonksiyonu büyük olasılıkla klavyeden bir karakter okuyup ekrana yansıtır ve karakteri `AL`'de döndürür. Ekrana karakter dizisi yazdırmak için yaygın kullanılan fonksiyon büyük olasılıkla `AH = 09H`'tir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:54:16): 8086'da sıfır numaralı kesme sıfıra bölme kesmesi midir?

> **Cevap (derste verildi, 01:16:29):** Evet. INT 0 sıfıra bölme, INT 1 single step, INT 2 NMI, INT 3 breakpoint, INT 4 overflow'dur. Toplam 256 kesme vardır (0-255).

**Soru 2** (derste sözlü, 01:19:47): Kesme oluşunca bayraklar, CS ve IP korunuyor. Yazmaçların da korunması gerekmez mi?

> **Cevap (derste verildi):** İşlemci yazmaçları otomatik korumaz. Kesme bir yordamdır; kullanacağı yazmaçları başta yığına atıp sonda geri çekmek kesme yordamının sorumluluğundadır.

**Soru 3** (derste sözlü, 01:22:52): Kod segmenti değeri kaç onaltılık basamaktan oluşur ve kaç bayttır?

> **Cevap (derste verildi):** 4 onaltılık basamak, 2 bayt. Offset ile birlikte bir kesme adresi 4 bayttır.

**Soru 4** (derste sözlü, 01:23:49): Kesme vektör tablosunun boyutu kaç bayttır?

> **Cevap (derste verildi):** $256 \times 4 = 1024$ bayt.

**Soru 5** (derste sözlü, 01:26:36): `RET`, `RETF` ve `IRET` arasındaki fark nedir?

> **Cevap (derste verildi):** `RET` (near) yığından yalnız IP'yi (2 bayt), `RETF` IP ve CS'yi (4 bayt), `IRET` IP, CS ve bayrakları (6 bayt) çeker.

**Soru 6** (derste sözlü, 01:29:58): Bir kodda çok sayıda `PUSH`/`POP` var ve yığında en çok 8 word kullanılıyor. Yığının en az kaç word olması gerekir?

> **Cevap (derste verildi):** Program kesme alabileceği için kesmenin yığına yazdığı 3 word (bayraklar, CS, IP) eklenir: $8 + 3 = 11$ word.

**Soru 7** (derste sözlü, 01:30:40): `IRET` yığından kaç bayt veri çeker? Şıklar: 1, 2, 3, 4, 5, 6.

> **Cevap (derste verildi):** 6 bayt (3 word). "3" cevabı yanlıştır; 3 word çekilir, bu 6 bayt eder.

**Soru 8** (derste sözlü, 01:36:42): Var olan bir kesme yordamının yerine kendi kodumuzu koymak istiyoruz, ama kodlar farklı uzunlukta ve yeni kod eski yere sığmıyor. Nasıl sığdırılır? <!-- BELİRSİZ: Altyazıda boyutlar "mevcut 100 bayt, yerine koyacağımız 80 bayt" diye geçiyor; soru büyük olasılıkla yeni kodun daha uzun olduğu durum içindir. -->

> **Cevap (derste verildi):** `JMP` ile başka bir segmente atlanır, kod orada istenildiği kadar uzun yazılır ve dönüşte eski yere geri gelinir.

**Soru 9** (derste sözlü, 01:52:20): 21 numaralı kesmenin 17 numaralı fonksiyonunun 2 numaralı alt fonksiyonu nasıl çağrılır?

> **Cevap (derste verildi):** `MOV AL, 2`, `MOV AH, 17`, `INT 21H`. Fonksiyon `AH`'a, alt fonksiyon `AL`'ye yazılır.

## Dersin Toparlaması

Bu derste işlemcinin yavaş birimlerle çalışırken zaman kaybetmemesi için kullanılan kesme mekanizması işlendi. Busy waiting, polling ve interrupt kapı ve zil benzetmesiyle karşılaştırıldı; kesmeler donanım/yazılım, dahili/harici ve maskelenebilir/maskelenemez olarak sınıflandırıldı ve 8086'daki öncelik sırası (sıfıra bölme, `INT n`, `INTO`, NMI, INTR, single step) görüldü. Kesme oluşunca işlemcinin bayrakları, CS ve IP'yi yığına attığı, TF ve IF'yi sıfırladığı, $n \times 4$ adresindeki vektörden yeni IP ve CS'yi aldığı; yazmaçları korumanın ise kesme yordamına kaldığı vurgulandı. `IRET`'in 6 bayt çektiği ve yığın boyutu hesaplanırken kesme için 3 word yer bırakılması gerektiği tekrarlandı.

İkinci kısımda `00000H`–`003FFH` arasındaki 1024 baytlık vektör tablosu, kullanıcıya ayrılmış `60H`–`67H` kesmeleri, tabloya yeni kesme yerleştirme adımları (TSR, eski adresi saklama, yeni adresi yazma, kesmeleri kapatıp açma, `IRET` ya da `JMP` ile dönüş) ve kesme servis programı yazma kuralları anlatıldı. Son olarak kesmelerin `AH` (fonksiyon), `AL` (alt fonksiyon) ve `INT n` ile çağrıldığı gösterildi. Hoca, bundan sonra kesmelerle ekrana yazı yazdırma gibi işlerin yapılabileceğini söyledi; bir sonraki derste ortak segment kullanımının işleneceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
