# Ders 6 Genişletilmiş Notu: Shell Programlama: Temel Komutlar, Dosya İzinleri, Değişkenler ve Pipe

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kernel, shell ve yardımcı programlar
- 2. Temel klasör ve dosya işlemleri
- 3. Kılavuz sayfaları ve ls seçenekleri
- 4. Kullanıcı ve grup yönetimi
- 5. Dosya sahipliği, izinler ve dosya türleri
- 6. İlk shell scriptleri ve echo
- 7. Shell değişkenleri
- 8. Aritmetik işlemler ve okuma
- 9. Eşleştirmeler (joker karakterler)
- 10. Dosya işlemleri ve yönlendirme
- 11. Pipe, ps aux ve egrep
- 12. Shell neden öğrenilmeli: soru-cevaplar
- Örnek Sorular

Bu oturum uygulamalı bir derstir. Anlatım bir sunum üzerinden yürür, her konu sanal makinede kurulu Ubuntu'nun terminalinde canlı çalıştırılarak gösterilir. Öğrencilerin bir şey kurması gerekmez; komutlar izlenir, sonra evde denenir. Shell programlama iki haftaya yayılmıştır; bu derste temel komutlar, izinler, değişkenler, yönlendirme ve pipe işlenir.

## 1. Kernel, shell ve yardımcı programlar

İşletim sistemi, donanımla ilişki kuran ve onu yöneten temel programlardır. Bu programların bütün temel bileşenleri bir çekirdekte toplanır; bu çekirdeğe kernel denir. Kernel'in yerine getirmesi gereken temel görevler şunlardır:

- Dosya yönetimi.
- Proses (işlem) yönetimi.
- I/O yönetimi.
- Bellek (memory) yönetimi.
- Aygıtların (device) yönetimi.

Katmanlı bir resim çizilirse en altta donanım, onun üzerinde kernel bulunur. Çekirdeğin bir de kabuğu vardır; buna shell denir. Shell, kernel üzerinde çalışabilen, işletim sistemi servislerine erişebilen bir program parçasıdır. Aynı zamanda kernel komutlarını ve daha fazlasını yapmayı sağlayan bir programlama dilidir.

Shell'in farklı türleri vardır: Bash, C Shell, Korn Shell ve Windows'taki PowerShell. Bunlarla işletim sistemindeki işler hızlıca yapılabilir.

Shell dışında yardımcı (utility) programlar da vardır. Derste Unix tabanlı sistem kullanıldığı için şunlar örnek verildi: `nano` bir metin editörüdür, `cat` dosya içeriğini terminal ekranına yazar, `ls` bulunulan yerdeki dosya ve klasörleri listeler.

## 2. Temel klasör ve dosya işlemleri

Slayttaki "Bazı işlemler" listesi iki gruptan oluşur (ekrandan, 00:20:00):

- Klasör işlemleri:
  - `mkdir <Klasör Adı>`: klasör oluşturur.
  - `cd <Path/Klasör Adı>`: klasör değiştirir. Bulunulan dizinde olmayan bir klasöre gitmek için yolun tamamı verilir. Yoldaki ayraç işletim sistemine göre düz bölü ya da ters bölüdür.
  - `ls`: mevcut klasördeki dosya ve klasörleri listeler.
  - `rmdir <Klasör Adı>`: boş klasörü siler. Dolu klasör silinemez; önce içi boşaltılmalıdır.
- Dosya işlemleri:
  - `touch <dosya_adı.uzantısı>`: yeni, boş bir dosya oluşturur. Uzantı verilmezse uzantısız bir dosya oluşur.
  - `rm <dosya adı>`: dosyayı siler.
  - `mv <dosya adı> <yeni konumu>`: dosyayı bir konumdan başka bir konuma taşır.
  - `cat`: dosyanın içeriğini ekrana yazar; bir editörle açmadan içerik görülür.
  - `nano`: dosyanın içeriğini düzenlemeyi sağlar; terminalin metin editörü gibi düşünülebilir.

Bunlara ek olarak `cp` dosya kopyalar; `mv` gibi önce dosya adı, sonra yeni konum verilir. `mv` derste çalıştırılmadı, denemesi öğrencilere bırakıldı.

> **Ek bilgi (derste anlatılmadı):** `touch` var olan bir dosyaya uygulanırsa içeriğini değiştirmez, yalnız zaman damgasını günceller. Linux dosyanın türünü uzantıdan değil içeriğinden anlar; `touch` ile oluşan dosya yalnızca boştur.

### 2.1 Terminalde gezinme

Gösterime `cd ~` ile başlandı. Tilde (`~`) işareti kullanıcının home klasörünü gösterir; `cd ~` doğrudan home klasörüne götürür. Home klasöründe `ls` ile Desktop, Downloads gibi varsayılan klasörler ve birkaç dosya listelendi. Sonra `cd Desktop` ile masaüstüne geçilip yeniden `ls` yapıldı (ekrandan, 00:15:00). Listede klasörler ve dosyalar farklı renklerle gösterilir.

Tab tuşu ad tamamlar. Örneğin `sh` yazıp Tab'a basıldığında, bu harflerle başlayan iki klasör varsa, ikisinin ortak kısmına kadar tamamlanır; birkaç harf daha yazıp Tab'a basınca ad tamamlanır.

### 2.2 Klasör oluşturma ve silme örneği

Gösterimin adımları şunlardı (ekrandan, 00:20:00):

```text
mkdir sampledir          # klasör oluştur
cd sampledir/            # içine gir
touch sampletext         # boş dosya oluştur
nano sampletext          # içine bir metin yaz, kaydet
cat sampletext           # içeriği ekrana yaz
touch asd                # ikinci dosya
cd ..                    # üst klasöre çık
rmdir sampledir/         # hata: Directory not empty
cd sampledir/ ; rm sampletext ; rm asd ; cd ..
rmdir sampledir/         # artık boş, silindi
```

`cd ..` bir üst klasöre çıkar. `rmdir` dolu klasörde "failed to remove 'sampledir/': Directory not empty" hatası verdi. İçerideki iki dosya `rm` ile silinip klasör boşalınca `rmdir` başarılı oldu. `cat` ilk denemede hiçbir şey yazmadı, çünkü dosya o anda boştu; `nano` ile metin yazılıp kaydedildikten sonra `cat` metni gösterdi.

Ardından dolu bir klasörün tek komutla nasıl silineceği soruldu. İkinci bir klasör (`sampledir2`) oluşturulup içine bir dosya kondu. İlk denemede `rm rf sampledir2/` yazıldı ve iki hata alındı: "cannot remove 'rf': No such file or directory" ve "cannot remove 'sampledir2/': Is a directory". Seçenek tire olmadan yazıldığı için `rf` bir dosya adı sanılmıştı. Doğru komut `rm -rf sampledir2/` oldu ve klasör içindekilerle birlikte silindi.

`-r` recursive (özyinelemeli), `-f` force (zorla) anlamındadır. Komut klasörü açar, içinde klasör varsa onu da açar, en alttaki dosyalardan başlayarak yukarı doğru her şeyi tek tek siler.

> **Hocanın vurgusu:** `rm -rf` çok tehlikeli bir komuttur. En üst dizinde çalıştırılırsa sistemdeki her şey silinir, ekran bile kapanır. Klasör ve dosya silerken çok dikkatli kullanılmalıdır.

## 3. Kılavuz sayfaları ve ls seçenekleri

`man` "manual", yani kılavuz demektir. `man ls` yazıldığında `ls` yardımcı programının bütün seçeneklerini (option) anlatan uzun bir sayfa açılır; `q` ile çıkılır. Bu sayfadan ihtiyaca göre seçenek bulunup komut özelleştirilir.

Örnek olarak `ls -a` seçeneği gösterildi. Kılavuzdaki açıklaması "do not ignore entries starting with ." biçimindedir: nokta ile başlayan (gizli) girdiler de listelenir. `ls -l` ise uzun listedir; her dosyanın izinlerini, sahibini ve grubunu, boyutunu ve tarihini gösterir. Derste oluşturulan dosyanın uzun listesinde, sahibi olan kullanıcının okuma ve yazma hakkı olduğu görüldü; bu hakla dosyaya bir şeyler yazılabildi.

## 4. Kullanıcı ve grup yönetimi

Kullanıcı komutları sistemi karıştırmamak için derste çalıştırılmadı, yalnız anlatıldı:

- Yeni kullanıcı oluşturmak yönetici yetkisi ister. Mevcut kullanıcının yetkisi yoksa komutun başına `sudo` yazılır ve yönetici parolası girilir: `sudo useradd <kullanıcı adı>` (seçeneklerle birlikte).
- Kullanıcıyı oluşturmak yetmez, yetkileri de tanımlanır. Bunun için `usermod` kullanılır: kullanıcıya yetki verilir ya da kullanıcı gruplara atanır.
- Kullanıcı silmek için `userdel` kullanılır. Seçeneklerle kullanıcının dosyalarının da silinip silinmeyeceği seçilir.
- Gruplar `groupadd` ve `groupdel` ile eklenip silinir.

Kullanıcıyı silip dosyalarını tutmanın neden gerekebileceği için bir örnek verildi: bir şirkette bir çalışan işten ayrıldığında hesabı silinir, ama yaptığı çalışmalar silinmek istenmeyebilir.

Kullanıcı grupları bütün işletim sistemlerinde temel bir kavramdır. Windows'ta da vardır ama kişisel bilgisayarlarda bir iki kullanıcı olduğu için pek kullanılmaz. Terminaldeki istem (prompt) satırında `kullanıcı@makine` biçiminde mevcut kullanıcının adı görünür.

> **Ders sonrası not:** Derste `userdel` için "`-r` ve `-f` var, `-f` dosyalarla birlikte sil demek" dendi. Büyük olasılıkla doğrusu şudur: `userdel -r` kullanıcının home klasörünü ve içindeki dosyaları da siler, `-f` ise silmeyi zorla yapar (kullanıcı oturumu açık olsa bile).

## 5. Dosya sahipliği, izinler ve dosya türleri

"Dosya Yönetimi" slaytı üç şeyi özetler (ekrandan, 00:25:00):

- Dosya sahipliği: `chown :username filename` ve `chown :groupname filename` ile dosyanın sahibi olan kullanıcı ya da grup değiştirilir.
- İzinler: `chmod 777 filename`. Üç rakam sırayla dosya sahibi kullanıcı (file owner user), dosyanın grubu (file group) ve diğerleri (others) içindir.
- Dosya türleri: `d` (directory), `c` (character device), `l` (symlink), `p` (named pipe), `s` (socket), `b` (block device), `D` (door; Linux'ta yaygın değildir ama taşınmıştır).

Dosyayı kişi kendisi oluşturmuş olsa bile her zaman bütün haklara sahip olmayabilir; çünkü dosyaya gerekli izinler verilmemiş olabilir. İzin vermek için `chmod` kullanılır. "Permission denied" hatası alınırsa dosyanın ilgili hakkı yoktur ve `chmod` ile verilir.

### 5.1 Neden 7?

Slayttaki `chmod 777` için sınıfa "neden 7; 8, 9 ya da 1, 2, 3 olabilir mi?" diye soruldu. İlk tahmin "okuma izni" oldu; doğru cevap sohbetten geldi: her rakam 3 bittir. Üç bitle $2^3 = 8$ değer, yani 0'dan 7'ye kadar sayılar ifade edilir. Her bit bir hakkı gösterir: okuma, yazma, çalıştırma.

| Hak | Harf | Bit | Değer |
|---|---|---|---|
| Okuma (read) | `r` | 100 | 4 |
| Yazma (write) | `w` | 010 | 2 |
| Çalıştırma (execute) | `x` | 001 | 1 |

Haklar toplanarak rakam elde edilir (ara adım eklendi): $4 + 2 + 1 = 7$ bütün haklar, $4 + 2 = 6$ okuma ve yazma, $4 + 1 = 5$ okuma ve çalıştırma, $4$ yalnız okuma. `chmod 777` sahip, grup ve diğerlerinin üçüne de bütün hakları verir.

> **Ders sonrası not:** Slaytta izinler "4 - read, 3 - write, 1 - execute" diye yazıyordu (ekrandan, 00:25:00). Yazma hakkının değeri 3 değil 2'dir; derste sözlü anlatılan 3 bitlik yapı da bunu verir (3 = yazma + çalıştırma olurdu).

### 5.2 ls -l çıktısını okumak

Slayttaki örnek çıktı şu yapıdadır (ekrandan, 00:25:00; kullanıcı adı genel adla değiştirildi):

```text
$ ls -l
total 12
lrwxrwxrwx 1 root      root      10 Oct  6 19:35 'Parallels Shared Folders' -> /media/psf
drwxrwxrwx 2 kullanici kullanici 4096 Oct  9 14:16 shellprog
drwxrwxrwx 2 kullanici kullanici 4096 Oct  8 09:04 'shellprog 1'
-rwxrwxrwx 1 kullanici kullanici   19 Oct  9 14:14 test.sh
```

İlk karakter dosya türüdür. `l` ile başlayan satır bir symlink'tir; sanal makinenin paylaşılan klasörü bir bağlantı olarak görünür. `d` ile başlayanlar klasör, `-` ile başlayan normal dosyadır. Sonraki dokuz karakter üçer üçer sahip, grup ve diğerlerinin `rwx` haklarıdır. Ardından sahip kullanıcı ve grup gelir.

### 5.3 chmod gösterimi

Terminalde bir dosyanın hakları `-rw-...` biçimindeydi: ilk işaret `-` olduğu için normal dosyadır; sahip için okuma ve yazma hakkı vardır ama çalıştırma (execute) hakkı yoktur. Önce `sudo chmod 777` ile dosyaya bütün haklar verildi; `sudo` yönetici parolası istedi. Sonra dosya kullanıcı için de, grubu için de, diğerleri için de bütün haklara sahip oldu. Ardından çalıştırma hakkını yalnız bazı aktörlere bırakan başka bir mod verildi. <!-- BELİRSİZ: ikinci chmod komutunda verilen rakamlar karelerde görünmüyor; altyazıda hangi aktörlerin execute hakkı kaldığı net değil. -->

## 6. İlk shell scriptleri ve echo

Derste kullanılan scriptler önceden hazırlanıp bir klasöre konmuştu. Bulunulan klasördeki çalıştırılabilir bir script `./` ile çalıştırılır; örneğin `./01_....sh`. Bunun için ek bir komut gerekmez, yalnız bu iki karakter yeterlidir. Dosyanın çalıştırma (`x`) hakkı olmalıdır.

### 6.1 Hello world

İlk script önce ekranı temizler (`clear`), sonra ekrana "hello world" yazar. `echo`, C'den bilinen `printf` gibi ekrana yazdırır. Shell dilinde C'deki parantez, noktalı virgül ve süslü parantez yükü yoktur; sözdizimi çok daha sade olduğu için hem yazmak hem okumak kolaydır.

### 6.2 Info echo scripti

İkinci örnek "info" scriptidir (ekrandan, 00:30:00). Slaytta görülen satırlar şunlardır (bazı satırlar terminal penceresinin altında kalmıştır):

```bash
#
# info dosyasi #
clear
# Oturum acmis olup o an ...
echo "Merhaba $USER"
# date degiskeni anlik ta... ; noktali virgul ( ; ) birden fazla
#   komutlar birbirinden bag...
echo "Bugun \c" ; date
# who degiskeni oturum ac... komutu ard arda isleme ko...
#   ciktisini parametre olara...
echo "Oturum acmis kullan...
# cal degiskeni ay bazin...
echo "Takvim" cal
```

<!-- BELİRSİZ: 4, 6, 8, 9 ve 10. satırların sonu terminal penceresinin altında kaldı; 9. satırın kalanı görünmüyor. -->

Çalıştırılınca terminal şunları yazdı (ekrandan, 00:30:00): "Merhaba" ve ardından mevcut kullanıcının adı; "Bugun" ve ardından günün tarihi ve saati; "Oturum acmis kullanici sayisi : \c" ve bir alt satırda 1. `$USER` bir sistem değişkenidir ve o an oturumu açık kullanıcının adını verir. `date` komutu yalnız günü değil saati saniyesine kadar yazar; derste bunun "date" ile "date time" arasındaki fark gibi düşünülebileceği söylendi.

Script iki hata da verdi: "line 11: unexpected EOF while looking for matching" ve "line 12: syntax error: unexpected end of file". Bunlar bir tırnağın kapanmamasından ve bir boşluğun eksik olmasından kaynaklandı; düzeltildi. Takvim (`cal`) yine de yazılmadı; bunun sürüm farkından kaynaklanabileceği söylendi ve nedenini bulmak öğrencilere bırakıldı.

> **Hocanın vurgusu:** Sunum paylaşılacak, ama sunumdan kopyalanan kod doğrudan çalışmayabilir. Sunumdaki tırnaklar terminalin beklediği tırnaklardan farklıdır; kopyalarken buna dikkat edilmelidir.

> **Ders sonrası not:** Bash'te `echo` seçeneksiz kullanılırsa `\c` yorumlanmaz ve olduğu gibi basılır. Karedeki "Oturum acmis kullanici sayisi : \c" çıktısı bunu gösteriyor. `\c` (satır sonunu bastırma) gibi belirteçlerin çalışması için `echo -e` kullanılmalıdır (bash ile denenerek doğrulandı).

> **Ek bilgi (derste anlatılmadı):** Slayttaki açıklamaya göre oturum açmış kullanıcı sayısı `who` komutunun çıktısı pipe ile başka bir komuta verilerek bulunur; bu tür bir satır büyük olasılıkla `who | wc -l` biçimindedir. `wc -l` girdisindeki satır sayısını verir; `who` her oturum için bir satır yazdığı için sonuç kullanıcı sayısıdır.

### 6.3 echo -e ve kaçış karakterleri

`echo`'nun farklı kullanımları vardır. `echo -e` metindeki ters bölü ile başlayan belirteçleri yorumlar; bu belirteçler ekrana yazdırmaya yeni özellikler katar. Derste anlatılanlar şunlardır:

- `\a`: alert. Metin yazılırken bilgisayardan bir uyarı sesi çıkar. Derste ses Zoom üzerinden duyulmadı.
- `\b`: bir önceki karakteri siler.
- `\n`: yeni satıra geçer.
- `\t`: sekme (tab) ekler.
- `\\`: ters bölünün kendisini yazar.

Ters bölü özel bir karakterdir. Metnin içinde gerçekten ters bölü yazılmak istenirse C'deki gibi bir ters bölü daha eklenerek kaçış (escape) yapılır.

<!-- BELİRSİZ: slayttaki echo -e örneğinin satırları karelerde yok; altyazıda "bir önceki satırı siliyor" diye anlatılan üçüncü belirteç anlaşılamadı. -->

## 7. Shell değişkenleri

Info scriptindeki `$USER` bir sistem değişkenidir. Sistem değişkenleri önemlidir, çünkü birçok program onları kullanır ve program kurarken çıkan sorunların bir kısmı onlardan kaynaklanır. Derste iki örnek verildi:

- Eclipse tek başına Java kodunu çalıştıramaz; arkada bir Java sanal makinesi (JVM) gerekir. Eclipse'e hangi JVM'yi ve hangi sürümünü kullanacağı sistem değişkenleri üzerinden bildirilir.
- Anaconda hangi Python sürümünü kullanacağına sistem değişkenlerine bakarak karar verir.

Yani sistem değişkenleri programların birbiriyle uyumlu çalışması için önemlidir.

"Shell Değişkenleri" slaytına göre iki tür değişken vardır (ekrandan, 00:35:00):

- System variables: büyük harflerden oluşur, hâlihazırda sistemde bulunur ve sistem bileşenlerini gösterir.
- User variables: küçük harflerden oluşması beklenen kullanıcı değişkenleridir; kullanıcı tanımlar. Küçük harf bir alışkanlıktır, zorunluluk değildir; ama sistem değişkenlerinden ayırmayı kolaylaştırır.

Slayttaki tablo (ekrandan, 00:35:00; kullanıcı adı genel adla değiştirildi):

| Değişken | Örnek değer | Anlamı |
|---|---|---|
| `SHELL` | /bin/bash | Shell adı |
| `COLUMNS` | 204 | Terminal ekranının sütun sayısı |
| `LINES` | 24 | Terminal ekranının satır sayısı |
| `HOME` | /home/kullanici | Home klasörünün konumu |
| `USER` | kullanici | Kullanıcı adı |
| `OSTYPE` | linux-gnu | İşletim sistemi tipi |
| `PATH` | /usr/local/sbin:/usr/local/bin | Path klasörünün konumu |
| `PWD` | /home/kullanici/Desktop/shellprog | Bulunduğumuz klasörün konumu |

`PWD` mevcut shell komutunun çalıştığı klasörü gösterir; `COLUMNS` ve `LINES` terminal ekranının o anki ayarlarıdır.

### 7.1 Kendi değişkenini tanımlamak

Derste daha önce tanımlanmış bir değişken gösterildi. `/etc/environment` dosyasına, scriptlerin bulunduğu klasörün yolunu tutan bir değişken yazılmıştı. Terminalde `eval cd $<değişken>` yazılınca doğrudan o klasöre gidildi. `eval` verilen ifadeyi değerlendirip oluşan komutu çalıştırır.

Bu örnekte değişken kullanmak, klasör yolunu doğrudan yazmaktan daha zahmetli görünür. Ama karmaşık yollar ve ifadeler bir değişkene konursa, hepsi tek bir yerden değiştirilebilir. Bu değişkenler scriptlerin içinde de kullanılabilir. İleride Ubuntu daha karmaşık işler için kullanılırsa kendi global değişkenlerini tanımlama ihtiyacı doğabilir.

> **Ek bilgi (derste anlatılmadı):** `/etc/environment` dosyasındaki tanımlar oturum açılırken okunur; yeni bir değişkenin görünmesi için büyük olasılıkla oturumun yeniden açılması gerekir. Tek bir terminal için `export DEGISKEN=deger` de kullanılabilir.

### 7.2 Değişken scripti

Dördüncü script değişkenlerle çalışır. Scriptte:

- Bir değişken tanımlanmış ve `=` işaretinin sağı boş bırakılmıştır; bu, değişkene boş (null) değer atandığı anlamına gelir.
- Bir değişkene 10 atanmıştır.
- İki değişkene "deneme" metni atanmıştır; birinde tırnak vardır, birinde yoktur.

Bunlar `echo` ile yazdırılınca boş değişken bir şey basmaz, diğerleri 10, deneme, deneme biçiminde yazılır. Tırnaklı ve tırnaksız atanan metin aynı çıktıyı verir; yani metin yazmak için tırnak zorunlu değildir. Scriptteki `pwd` komutu bulunulan klasörü ekrana yazar.

Değişkenin içindeki değere erişmek için başına `$` konur. Derste şöyle bir benzetme yapıldı: değişkeni bir pointer gibi düşünün; pointer'ın gösterdiği değere `$` ile erişirsiniz.

<!-- BELİRSİZ: değişken scriptinin satırları ve değişken adları karelerde yok. -->

## 8. Aritmetik işlemler ve okuma

Beşinci script aritmetik işlemleri gösterir. Derste anlatılan işlemler şunlardır:

- 1 ile 2 toplanır: sonuç 3.
- 3 ile 4 çarpılır: sonuç 12. Çarpma işaretinin önünde ters bölü vardır (`\*`). Yıldız shell'de özel bir karakterdir (joker karakter, bkz. Bölüm 9) ve çarpmadan farklı bir şey ifade eder; çarpma olduğunu belirtmek için kaçış karakteri konur.
- 2'den 1 çıkarılır: sonuç 1.
- Bir mod (kalan) işlemi yapılır: sonuç 1.
- `echo` ile ters tırnak içinde `expr 3 + 4` yazdırılır: sonuç 7.

Ters tırnak (backquote) normal tek tırnak değildir. Ters tırnak içindeki komut çalıştırılır ve çıktısı yerine konur; böylece `expr 3 + 4` sonucunu `echo` yazar.

<!-- BELİRSİZ: aritmetik scriptinin satırları ve mod işleminin işlenenleri karelerde yok. -->

Doğrulama (bash ile, ara adım eklendi): `expr 3 \* 4` 12, `expr 2 - 1` 1, `` echo `expr 3 + 4` `` 7 verir. Mod işleminde örneğin `expr 10 % 3` 1 verir; ama derste hangi sayıların kullanıldığı altyazıdan anlaşılamadı.

Altıncı script `read` komutunu gösterir. `read`, C'deki `scanf` gibi klavyeden okuma yapar: kullanıcının girdiği değer bir değişkene alınır, sonra `echo` ile ekrana yazdırılır.

## 9. Eşleştirmeler (joker karakterler)

"Eşleştirmeler" slaytı `ls`'nin joker karakterlerle kullanımını gösterir (ekrandan, 00:40:00):

```bash
#
# eslestirme dosyasi #
clear
ls *            # tum dosyalar listelenir
ls a*           # a ile baslayan tum dosyalar listelenir
ls *.py         # uzanti... (terminalin altında kaldı)
ls deneme_*.py  # ...
ls ?            # tek karak...
ls deneme?      # den... listelenir ls [d...
```

<!-- BELİRSİZ: 6-9. satırların açıklamaları terminal penceresinin altında kaldı. -->

`ls *` ile `ls` arasında bu klasörde fark yoktur; ikisi de hepsini listeler. `ls a*` a ile başlayan dosyaları listeler; derste klasörde a ile başlayan dosya olmadığı için hiçbir şey çıkmadı. Sonra `ls 0*` ile 0 ile başlayan bütün dosyalar listelendi (scriptlerin adları rakamla başlıyordu). `*.sh` ile de adı .sh ile biten dosyalar listelendi; nano'nun kayıt sırasında bıraktığı .sh ile bitmeyen dosya listeye girmedi.

Yıldız (`*`) bir wildcard'dır: herhangi sayıda karakterin yerini tutar. `0*` "başı 0 olan, sonrası ne olursa olsun" demektir. `?` ise tek bir karakterin yerini tutar. Diğer varyantlar derste tek tek çalıştırılmadı.

## 10. Dosya işlemleri ve yönlendirme

Dosya işlemleri scripti şu adımları yapar:

- Bir klasör oluşturur, ona gider ve içinde `deneme` adlı bir dosya oluşturur.
- `ls` ile `deneme` dosyasını listeler.
- `mv` ile dosyanın adını değiştirir (yeni ad uzantılıdır).
- Eski adla yeniden `ls` yapılınca hata verir, çünkü artık öyle bir dosya yoktur: dosya kopyalanmadı, taşındı. Yeni adla `ls` hata vermez.
- `echo` ile `deneme2` dosyasına yazar, sonra ekler ve sıralar.

Yönlendirme işaretlerinin anlamı:

- `>`: write. Dosyayı baştan yazar. Önce `echo 1 > deneme2`, sonra `echo 3 > deneme2` yapılırsa dosyada 1 silinir, yerine 3 yazılır.
- `>>`: append. Silmeden, var olan içeriğin sonuna ekler.
- `sort`: dosyanın satırlarını sıralar.

<!-- BELİRSİZ: scriptin tam satırları, mv ile verilen yeni ad ve >> ile eklenen değerler karelerde yok; altyazıda 5 değeri geçiyor. -->

Doğrulama (bash ile, ara adım eklendi): `echo 1 > d; echo 3 > d; echo 5 >> d; echo 2 >> d` sonrası dosya 3, 5, 2 satırlarını içerir; `sort d` 2, 3, 5 verir. Buradaki 2 değeri yalnız doğrulama içindir, derste geçmedi.

Script derste çalıştırılınca hata verdi: klasör önceden var olduğu için "cannot create directory ... File exists" türünde bir hata alındı, tırnaklar da bozuktu. Tırnaklar sunumdan kopyalandığı için yanlıştı; editörde doğru tırnaklar farklı renge boyanır. Zaman yetmediği için düzeltme öğrencilere bırakıldı: tırnaklar düzeltilecek, komutlar alt alta satırlara alınacak ve önceden oluşmuş klasör silinecek.

> **Hocanın vurgusu:** Dosya işlemlerinde bilinmesi gereken en önemli şey şudur: tek `>` dosyaya baştan yazar, çift `>>` sonuna ekler.

## 11. Pipe, ps aux ve egrep

"Pipe ile komutları birbirine bağlamak" slaytı şöyle başlar (ekrandan, 00:45:00): "|" (pipe) karakteri ile birden fazla komut birbirine bağlı olarak çalıştırılabilir. Bu komut ile bir komutun çıktısı diğer bir komuta parametre olarak verilebilir. Slayttaki script satırları:

```bash
#
# pipe dosyasi #
ps aux              # ps aux ile a... (terminalin altında kaldı)
egrep 1 deneme2     # e... filtreleyebiliyoruz. Bu...
ps aux | egrep root # ... aramayi da ps aux ko...
```

### 11.1 ps aux ve htop

`ps aux` bütün kullanıcıların çalışan bütün proseslerini listeler. Çıktı sütunlar hâlinde bir tablodur: kullanıcı, PID, CPU ve bellek kullanımı, durum, başlama zamanı ve komut (ekrandan, 00:45:00).

Daha görsel bir alternatif olarak `htop` gösterildi. Windows kullanıcıları için görev yöneticisi (task manager) gibidir: hangi prosesin hangi kullanıcı tarafından çalıştırıldığı ve ne kadar kaynak kullandığı ayrıntılı bir listede görülür. Kullanılacaksa `htop` paketi kurulup proseslerin bununla izlenmesi önerildi; `ps aux` görsel olarak o kadar rahat değildir.

### 11.2 ps aux | egrep root

Amaç, `ps aux` çıktısında yalnız root kullanıcısına ait satırları görmektir. Komut `ps aux | egrep root` biçimindedir. `egrep`, `grep`'in genişletilmiş (extended) versiyonudur ve arama yapmayı sağlar. Sonuçta önceki listede görülen diğer kullanıcıların prosesleri gitti; yalnız root satırları geldi ve eşleşen "root" kelimesi kırmızıya boyandı.

Genel kalıp şudur: arama yapılacak veriyi döndüren komut sola yazılır, çıktısı pipe ile sağdaki komuta aktarılır; sağdaki komut (burada `egrep root`) bu çıktıyı filtreler.

### 11.3 Dosyada egrep

Daha basit bir örnek için `touch` ile bir metin dosyası oluşturuldu. `nano` yerine `gedit` editörü kullanıldı; bu, terminalde başka metin editörlerinin de bulunduğunu göstermek içindi. Dosyaya `abcd`, `1234` ve harf ve rakam içeren iki satır daha yazıldı; `cat` ile içerik kontrol edildi.

- `egrep 1 dosya`: yalnız içinde 1 geçen satırlar geldi. `abcd` ve içinde 1 olmayan satır gelmedi.
- `egrep a dosya`: içinde a geçen bütün satırlar geldi; `1234` gelmedi.

Yani `egrep`, verilen ifadeyi verinin içinde arar ve yalnız ifadenin geçtiği satırları getirir. Bu bir arama (search) işlemidir.

> **Hocanın vurgusu:** Pipe çok sık görülecek. Unix kullanılmasa bile, altyapısı Unix'e ait kütüphaneler kurulurken pipe ve shell komutları karşıya çıkar. Anlamını bilmek, kurulum sırasında çıkan sorunları çözmeye yarar. Bu yüzden kullanmayacağını düşünenler de bu komutları genel bilgi olarak mutlaka bilmelidir.

## 12. Shell neden öğrenilmeli: soru-cevaplar

Sonraki iki haftada `tr` komutuyla karakter dönüştürme, `awk` ile sütun değeri kıyaslama ve ayrıştırma (parsing), operatörler, koşullar (`if`), döngüler ve en sonda `switch case` işleneceği söylendi. Derste bu konulara ait slaytlar ekranda kısa süre göründü, ama anlatılmadı.

**Soru:** Shell programlamayı üçüncü bir programlama dili olarak mı görüyoruz? Bu konunun ayrıntısına girilecek mi, yoksa temel bu kadar mı?

**Cevap:** C, C#, Java ya da Python, hangi dille yazılırsa yazılsın, burada anlatılanlar mutlaka karşıya çıkar. Örneğin Ubuntu'da her şeyin bir grafik arayüzü yoktur; bazı programlar komutlarla kurulur ve bu komutların içinde shell komutları bulunur. Bunları görünce tanımak bile büyük kolaylık sağlar. Temel bu kadardır; ayrıca döngüler ve script yazımı da gösterilecektir. Bir işletim sisteminde yapılan her temel hareket scriptlerle yapılabilir; C'de 100 satır tutan bir kod shell'de 10 satırda yazılabilir. Komutların çok sayıda parametresi vardır; bunlara bakarak küçük hareketlerle büyük işler yapılabilir.

**Soru:** Shell'i kullanmak için ayrıca bir şey kurmak gerekir mi?

**Cevap:** Hayır. Ubuntu kurulunca shell (Bash) hazır gelir; komutlar doğrudan çalıştırılabilir. Windows'ta VirtualBox ile sanal makine kurulup içine Ubuntu ya da daha az yer tutan bir Linux türevi kurulabilir.

**Soru:** Windows'taki Linux alt sistemi yeterli olur mu?

**Cevap:** Windows üzerine VirtualBox ile Ubuntu kurmak ya da diske ayrı bir bölüm (partition) açıp Linux kurmak mümkündür. Windows 10'daki shell uygulamaları ve terminal de kullanılabilir. Ama en sağlıklısı Ubuntu kurmaktır: alt sistem yalnız shell'i getirir, oysa derste shell dışındaki yardımcı (utility) programlar da kullanıldı ve bunlar alt sistemde bulunmayabilir. Alt sistem kişisel olarak denenmediği için kesin bir şey söylenmedi; çalışıyorsa kullanılabilir.

> **Ek bilgi (derste anlatılmadı):** Windows'taki Linux alt sistemi (WSL) içine genellikle tam bir Ubuntu dağıtımı kurulur; bu durumda `nano`, `htop`, `egrep` gibi yardımcı programlar da paket yöneticisiyle eklenebilir. Büyük olasılıkla derstekilerin çoğu orada da çalışır.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:27): `chmod 777 dosya` komutunda neden 7 kullanılır? 8 ya da 9 olabilir mi?

**Çözüm:** Her rakam bir aktörün (sahip, grup, diğerleri) haklarını gösteren 3 bitlik bir sayıdır. Üç bit 0'dan 7'ye kadar değer alır, bu yüzden 8 ya da 9 olamaz. Bitler okuma (4), yazma (2) ve çalıştırma (1) haklarıdır; 7 = 4 + 2 + 1 üç hakkın hepsidir. `777` sahibe, gruba ve diğerlerine bütün hakları verir.

**Soru 2** (derste sözlü, 00:19:06): İçi dolu bir klasör nasıl silinir?

**Çözüm:** `rmdir` yalnız boş klasörü siler. Dolu klasör `rm -rf klasör/` ile silinir: `-r` klasörün içindekileri özyinelemeli olarak, `-f` zorla siler. Seçenek tiresiz yazılırsa (`rm rf klasör/`) `rf` bir dosya adı sanılır ve hata alınır. Komut dikkatli kullanılmalıdır.

## Dersin Toparlaması

Bu derste shell'in kernel ile kullanıcı arasındaki yeri anlatıldı ve Ubuntu terminalinde temel komutlar uygulamalı gösterildi. Klasör ve dosya işlemleri (`mkdir`, `cd`, `ls`, `rmdir`, `touch`, `rm`, `rm -rf`, `mv`, `cp`, `cat`, `nano`), `man` ile seçenek arama, kullanıcı ve grup komutları işlendi. Dosya sahipliği ve izinler `chmod` rakamlarının 3 bitlik yapısıyla açıklandı, `ls -l` çıktısındaki dosya türleri tanıtıldı. Ardından scriptler `./` ile çalıştırıldı: `echo` ve kaçış karakterleri, sistem ve kullanıcı değişkenleri, `expr` ile aritmetik ve ters tırnak, `read` ile okuma, joker karakterlerle eşleştirme, `>` ve `>>` ile yönlendirme ve son olarak pipe ile `ps aux | egrep root` gösterildi.

Sonraki derslerde aynı sunumdan devam edilerek `tr` ile karakter dönüştürme, `awk` ile sütun kıyaslama, koşullar, döngüler ve `switch case` işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
