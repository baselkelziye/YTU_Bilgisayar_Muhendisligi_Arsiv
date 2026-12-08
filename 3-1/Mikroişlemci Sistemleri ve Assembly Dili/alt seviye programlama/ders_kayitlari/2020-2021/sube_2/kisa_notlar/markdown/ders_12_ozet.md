# Ders 12 Çalışma Özeti: Kesmeler (Interrupt), Kesme Öncelikleri ve Kesme Vektör Tablosu

## Genel Konular

- Kesme (interrupt) nedir? (ekrandan, 00:10:00)
  - Çeşitli kriter ve önceliklerle program işleyişleri kesintiye uğratılarak eş zamanlı çalışma sağlanır. Bu, kesme mekanizmasıyla yapılır.
  - Yavaş birimlerle hızlı birimler arasındaki bağlantıda zaman kaybını önlemek için kullanılır. Çevre birimleri (fare, klavye, yazıcı, monitör) işlemciden yavaştır; RAM gibi hızlı birimler için de kesmeye ihtiyaç vardır.
  - Tek çekirdekli bir işlemci aynı anda tek bir iş yapar; 8 çekirdekli bir işlemci en çok 8 iş yapar. Görev yöneticisinde yüzlerce işlem görülmesi, işlemci zamanının küçük dilimlere (time slot) bölünmesiyle mümkündür.
- İşlemci ile yavaş birimler arasındaki ilişki (ekrandan, 00:20:00)
  - Busy waiting: işlemci yalnız bir olayı (ör. bir tuşa basılmasını) bekler, başka iş yapmaz. Olay olduğu anda sıfır gecikmeyle tepki verir.
  - Polling: işlemci belli aralıklarla gidip bir istek olup olmadığına bakar; arada başka işlerle uğraşır.
  - Interrupt: birim, hizmet istediğinde işlemciyi kendisi uyarır; işlemci gereksiz yere bakmaz ya da beklemez. İlk ayrım olarak zaman kesmesi ve grafik kesmesi örnekleri verildi.
- Kesme çeşitleri (ekrandan, 00:35:00)
  - Temel kesmeler: donanım kesmeleri (tuş, fare, ekran yenileme) ve yazılım kesmeleri (`INT` komutu).
  - Interrupt handler: donanım ve yazılım isteklerini toplayan, kuyruğa alan, önceliklendiren işletim sistemi yazılımı.
  - Dahili kesmeler: logical interrupt, sıfıra bölme, adım adım çalıştırma vb.
  - Harici kesmeler: maskelenemez kesmeler (NMI) ve maskelenebilir kesmeler (INTR). INTR için IF durumu önemlidir; bu kesmeler 8259A bütünleşik entegresi üzerinden sürdürülür.
- Kesme öncelikleri (ekrandan, 00:40:00)
  - Tablo ve sıralama aşağıda "Kısa Tekrar Notları" bölümünde.
- Kesme oluştuğunda yapılan işlemler (ekrandan, 01:20:00)
  - Bayraklar yığına atılır, TF ve IF sıfırlanır, CS ve IP yığına atılır, sonra kesme numarası × 4 adresindeki vektörden yeni IP ve CS alınır.
- Kesme vektör tablosu (ekrandan, 01:35:00)
  - Kesme servis programları, BIOS ya da işletim sistemince sağlanan farklı uzunlukta kod parçalarıdır; bilgisayar açılışında belleğe yerleştirilir.
  - Vektör tablosunun tek görevi kesmelerin başlangıç adreslerini tutmaktır. Fiziksel olarak `00000H`–`003FFH` arasındaki 1024 baytlık alandadır.
- Vektör tablosunda değişiklik (ekrandan, 01:45:00)
  - Programcı kendi kesmesini ya da var olan bir kesmeden hemen önce devreye giren bir kesme yazabilir. Her iki durumda yazılan kesme vektör tablosuna yerleştirilmelidir.
- Kesme servis programı yazarken dikkat edilecekler ve kesmelerin çağrılması (ekrandan, 01:50:00)
  - `00H`–`1FH` BIOS, `20H`–`2FH` DOS kesmeleridir. Fonksiyon numarası `AH`'a, varsa alt fonksiyon `AL`'ye yazılır, sonra `INT n` çağrılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Busy waiting, polling ve interrupt farkı kesin bilinmeli
  - Kapıya misafir benzetmesi: busy waiting kapıyı açıp kapıda beklemektir; polling her beş dakikada bir gidip kapıya bakmaktır; interrupt ise zil takmaktır, zil çalınca kapı açılır.
  - Busy waiting bugün de kullanılır: gerçek zamanlı (real-time) sistemlerde, örneğin savaş uçağında füze butonunu yalnız onu bekleyen bir işlemci izler. Polling de kullanılır: ağ trafiğinde birincil cihaz diğer cihazları sırayla yoklar.
- Kesmede "ayraç koymak"
  - Kitap okurken zil çalınca sayfaya ayraç koyup kapıya gidilir, dönünce kaldığın yerden devam edilir. İşlemcinin bayrakları, CS ve IP'yi yığına atması bu ayraçtır.
  - Kesmeler bir kuyruğa girer; işlemci kuyruğa yetişemezse kullanıcı bekletilir ("kum saati").
- Kesme sırasında yazmaçlar otomatik korunmaz (sınavda sorulduğu söylendi)
  - İşlemci yalnız bayrakları, CS ve IP'yi yığına atar. Yazmaçları korumak kesme yordamının sorumluluğundadır: kullanılacak yazmaçlar başta yığına atılır, dönmeden önce geri çekilir. Harici yordamlardaki kuralın aynısıdır.
- `IRET` yığından 6 bayt çeker
  - `RET` (near) yalnız IP'yi, yani 2 bayt; `RETF` (far) IP ve CS'yi, yani 4 bayt; `IRET` IP, CS ve bayrakları, yani 6 bayt (3 word) çeker.
- Yığın boyutu hesaplanırken kesme payı bırakılmalı
  - Program her an kesme alabilir; kesme programın kendi yığınına 3 word yazar. Program en çok 8 word kullanıyorsa yığın en az 11 word olmalıdır. Kesme gelmeyebilir, ama yer yine boş bırakılır.
- Kesme servis programı yazma kuralları (tekrar tekrar vurgulanan konuların sınavda sorulacağı söylendi)
  - Kesme koduna girince kesmelere izin vermek iyi olur (kesilmesi istenmiyorsa verilmez).
  - Kullanılan yazmaçların önceki değerleri korunmalıdır.
  - Birden fazla kesim (segment) kullanılacaksa ilgili kesim değerleri kesmeye gitmeden önce yazmaçlara yazılmalıdır.
  - BIOS kesmesinin yerine yazılan kesmede DOS kesmeleri kullanılamaz: DOS BIOS kesmelerini tanır, BIOS DOS'u tanımaz.
  - Kesme programı TSR ile belleğe yerleştirilmelidir.
  - Yığın bulunduğu gibi bırakılmalıdır.

## Kısa Tekrar Notları

- Kesme öncelik tablosu (ekrandan, 00:40:00):

| Öncelik | Kesme | Açıklama |
|---|---|---|
| 1 | Divide by Zero | Hataya neden olan program sonlandırılır. Sistem güvenliğini yitirir, tekrar başlatılması gerekebilir. |
| 2 | INT # | Yazılım olarak numarası verilen kesmenin çağrılması |
| 3 | INTO | Aritmetik işlemin (MUL/IMUL) sonucunu değerlendirmek içindir. JO/JNO koşullu dallanma komutları da bu amaçla kullanılır. |
| 4 | NMI | INT 02H; bellek üzerinde oluşan kritik hatalarda kullanılır. |
| 5 | INTR | 8259A entegresi üzerinde oluşan donanım kesmeleridir. |
| 6 | Single step | INT 01H; programın adım adım çalışmasını sağlayan kesmedir. |

- 8086'da 256 kesme vardır (0–255). INT 0 sıfıra bölme, INT 1 single step, INT 2 NMI, INT 3 breakpoint, INT 4 overflow.
- 8086'nın 40 bacağından ikisi harici kesmeler içindir: NMI ve INTR.
- Kesme oluşunca (ekrandan, 01:20:00): 1) `PUSHF`, 2) `TF = 0`, 3) `IF = 0` (`CLI`), 4) `PUSH CS`, 5) `PUSH IP`, 6) `INT` çalıştırılır: numara × 4 adresindeki ilk word IP'ye, ikinci word CS'ye yazılır.
- Her vektör 4 bayttır (2 bayt offset + 2 bayt segment). Tablo boyutu $256 \times 4 = 1024$ bayt, adres aralığı `00000H`–`003FFH`.
- Örnek: 17 numaralı kesme için $17 \times 4 = 68$; tablonun 68. baytındaki word IP'ye, sonraki word CS'ye yüklenir.
- `RET` 2 bayt, `RETF` 4 bayt, `IRET` 6 bayt çeker.
- Kullanıcıya ayrılmış kesmeler: `60H`–`67H`.
- Kesme çağırma: `MOV AH, fonksiyon`; varsa `MOV AL, alt_fonksiyon`; `INT n`. Örnek: `MOV AH, 1` / `INT 21H`.
- IF = 0 iken maskelenebilir kesmeler alınmaz; IF `STI`/`CLI` ile değiştirilir.
- Maskelenemez kesmeler hemen ele alınır; maskelenebilir kesmeler (klavye, fare) bekletilebilir.

## Detaylı Açıklamalar

Kesme mekanizmasının amacı, işlemcinin zamanını farklı birimler arasında verimli bölmektir. İşlemci çevre birimlerinden çok daha hızlıdır. Bir yazıcının sayfa basmasını, kullanıcının tuşa basmasını ya da diske yazılmasını boş boş beklemek işlemci zamanını harcar. Hoca bunu bir saniyenin milyarlarca küçük dilime bölünmesiyle anlattı: işlemci bir dilimde videoyu oynatır, bir dilimde fareyi hareket ettirir, bir dilimde klavyeden gelen karakteri işler. Dilimler mantıklı dağıtılmalıdır; kullanıcı yazmıyorken klavyeye zaman ayırmak boşa gider. Bu dağıtımı kesme mekanizması sağlar.

Yavaş birimlerle ilişki üç biçimde kurulur. Busy waiting'de işlemci tek bir olayı sürekli bekler. Tepki gecikmesizdir, ama işlemci başka iş yapamaz; ilk mimariler böyleydi ve her iş için ayrı işlemci gerekirdi. Polling'de işlemci zamanı bölünür ve belirli aralıklarla istek olup olmadığına bakılır; istek yoksa bile her aralıkta o işe zaman ayrılır. Interrupt'ta ise birim hizmet istediğinde işlemciyi uyarır. İşlemci o anki işini bir "ayraç" koyarak bırakır, isteği karşılar, sonra kaldığı yerden devam eder. Birden çok istek gelirse kuyruğa girer. Kuyruk yetişilemeyecek kadar uzarsa kullanıcı bekletilir.

Kesmeler donanım ve yazılım kesmeleri olarak ayrılır. Yazılım kesmeleri `INT` komutuyla çağrılır; ekrana yazdırmak ya da klavyeden okumak bu yolla yapılır. Dahili kesmeler işlemcinin kendi ürettiği kesmelerdir: sıfıra bölme işlemciyi güvensiz duruma (unsafe state) soktuğu için otomatik bir kesme üretir; hata ayıklayıcıda adım adım çalıştırma (trace) da bir kesmedir. Harici kesmeler NMI ve INTR bacaklarından gelir. NMI maskelenemez, yani mutlaka hemen işlenir. INTR maskelenebilir; IF bayrağı sıfırsa alınmaz. Maskelenebilir donanım kesmeleri 8259A entegresi üzerinden yönetilir.

Öncelik sıralamasında en üstte sıfıra bölme vardır, çünkü sistem güvenliğini yitirir ve program hemen kesilmelidir. Ardından `INT n` ile çağrılan yazılım kesmeleri, taşma durumunda `INTO`, bellek hatalarında NMI (`INT 02H`), 8259A üzerinden gelen INTR donanım kesmeleri gelir. En düşük öncelikli olan single step'tir (`INT 01H`), çünkü adım adım çalıştıran bir insandır ve saniyede ancak birkaç kez tuşa basabilir.

Kesme oluştuğunda işlemci otomatik olarak bayrakları yığına atar, TF ve IF'yi sıfırlar, CS ve IP'yi yığına atar. Sonra kesme numarasını 4 ile çarparak vektör tablosundaki adrese gider; buradaki ilk word IP'ye, ikinci word CS'ye yüklenir ve kesme kodu çalışmaya başlar. Yazmaçlar otomatik saklanmaz; bunu kesme yordamı yapar. Kesmeden `IRET` ile dönülür. `IRET` IP, CS ve bayrakları geri alır, yani yığından 6 bayt çeker. Program her an kesme alabileceği için yığın boyutu hesaplanırken bu 3 word için yer bırakılmalıdır.

Vektör tablosu belleğin başındaki 1024 baytlık alandır (`00000H`–`003FFH`). 256 kesmenin her biri için 4 baytlık bir adres (offset ve segment) tutar. Kesme kodlarının uzunluğu farklıdır, ama her birine 4 baytlık bir adresle erişilir; tablo bir kitabın içindekiler sayfası gibidir. Kullanıcıya `60H`–`67H` arasındaki kesmeler ayrılmıştır. Var olan bir kesmenin yerine kod yazılabilir. Yeni kod eskisinden uzunsa `JMP` ile başka bir segmente atlanıp geri dönülür. Var olan kesmeden önce çalışan bir kod yazmak, virüslerin çalışma biçimidir: kod işini yapar, sonra `JMP` ile orijinal kesmeye geçer ve kullanıcı farkı anlamaz.

Vektör tablosunu değiştirmek için slayttaki adımlar şunlardır (ekrandan, 01:45:00): kesme TSR (Terminate and Stay Resident) ile belleğe yerleştirilir; kodun offset ve segment adresi tablodaki ilgili alana yazılır (bu sırada kesmeler kapatılır, işlem bölünmez olsun diye); değiştirilecek kesmenin eski adresi saklanır; yeni adres `INT 21H` ile yazılır; sonra kesmelere izin verilir. Kendi kesmemizi yazmışsak `IRET` ile döneriz; orijinal kesmeden önce çalışıyorsak `JMP` ile orijinal kesmenin adresine gidip akışa oradan devam ederiz. Kesmenin yalnız bir kez çalışması isteniyorsa kullanım bitince orijinal kesmenin adresi tabloya geri yazılır.

- Ders sonrası not: Slaytta ve derste vektör yazmak için "INT 21H Fonksiyon 15H (Set Interrupt Vector)" denildi. DOS'ta kesme vektörünü yazan fonksiyon `AH = 25H`'tir (okuyan `AH = 35H`); `15H` büyük olasılıkla yazım hatasıdır.
- Ders sonrası not: Hoca TSR ile yazılan kesmenin bilgisayar kapatılıp açılınca da kaybolmadığını söyledi. TSR, programın sonlandıktan sonra bellekte (RAM'de) kalmasını sağlar; elektrik kesilince RAM silinir, kesme her açılışta yeniden yüklenmelidir.
- Ders sonrası not: Hoca zaman kesmesinin maskelenemez olduğunu söyledi. PC'de sistem zamanlayıcı kesmesi 8259A üzerinden gelen maskelenebilir bir donanım kesmesidir (IRQ0); NMI bacağı bellek/parite hatası gibi kritik durumlar içindir. Hocanın kastı büyük olasılıkla "geciktirilmemesi gereken" bir kesme olmasıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
