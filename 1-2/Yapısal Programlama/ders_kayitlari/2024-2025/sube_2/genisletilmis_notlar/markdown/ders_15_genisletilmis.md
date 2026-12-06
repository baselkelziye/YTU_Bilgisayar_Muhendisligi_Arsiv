# Ders 15 Genişletilmiş Notu: Dosya Giriş/Çıkış İşlemleri: Akışlar, fopen Kipleri, Okuma/Yazma Yöntemleri ve Rastgele Erişim

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Akış (Stream) Kavramı ve Standart Akışlar
- 2. Dosyalara Neden İhtiyaç Duyarız?
- 3. Metin ve İkili Dosya Biçimi
- 4. FILE Yapısı, Dosya İşaretçisi ve Dosya Konum Göstergesi
- 5. fopen Fonksiyonu ve Erişim Kipleri
- 6. Kod Örneği: Dosya Açma ve Durum Kontrolü
- 7. fclose ile Dosyayı Kapatmak
- 8. Okuma ve Yazma Yöntemleri
- 9. Kod Örneği: Satır Satır ve Karakter Karakter Kopyalama
- 10. Biçimli Okuma: fscanf
- 11. Blok Okuma/Yazma: fread ve fwrite
- 12. Rastgele Erişim: fseek ve ftell
- 13. Kod Örneği: struct Kayıtlarında Rastgele Erişim
- Örnek Sorular

## 1. Akış (Stream) Kavramı ve Standart Akışlar

Dersin konusu dosya giriş/çıkış işlemleridir: bir dosyaya nasıl veri yazılır, bir dosyadan nasıl veri okunur. Hoca önce C'deki giriş/çıkış işlemlerine genel bir bakışla başladı, sonra dosyalara özelleşti. Ders bir sunumla başladı, ardından kod örnekleri üzerinden ilerledi.

Bir C programından ekrana bir şey yazdırmak, klavyeden programa bir şey almak ya da bir dosyaya bir şey yazmak istediğimizde bunların hepsi **akış** (stream) denen bir bayt dizisi üzerinden yapılır. Program ile ilişkilendirilen aygıt ya da dosya arasında bir akış kurulur ve bilgi bu akış boyunca hedefe akar. Akışı sıralı bir bayt dizisi gibi düşünmek yeterlidir. Klavyeden bir şey almak istiyorsak akış klavyeyle, dosyaya yazmak istiyorsak bir dosyayla ilişkilendirilir. Her giriş/çıkış işlemi için bir akış açılır ve bilgi bu akışın bağlı olduğu aygıta ya da dosyaya gidip gelir.

Her program çalıştığında üç varsayılan akış otomatik olarak açılır: `stdin`, `stdout` ve `stderr` (ekrandan, 00:10:00). Bunlar normalde terminali gösterir. `stdin` klavye ile program arasındaki bağlantıyı, `stdout` ekrana yazma bağlantısını kurar. Hata mesajları `stderr` ile ekrana yazdırılabilir ya da bir dosyayla ilişkilendirilip dosyaya yazdırılabilir; akışları yönlendirmek programcının elindedir. Slaytta, birçok işletim sisteminin bu akışların yönlendirilmesine izin verdiği (örneğin hata mesajlarının terminal yerine bir dosyaya yazılması) belirtiliyordu.

Daha önce kullandığımız `printf` ve `scanf` bu varsayılan akışları kullanır: `printf` `stdout`'a yazar, `scanf` `stdin`'den okur. Bu bağlantılar varsayılan olarak zaten kurulmuştur. Slaytta ayrıca `stdin` ve `stdout`'u `freopen()` ile dosyalara yönlendirerek aynı fonksiyonlarla dosya G/Ç yapılabileceği, ama daha kolay yolun belirli bir akışı parametre olarak alan eşdeğer fonksiyonları kullanmak olduğu yazıyordu. Dersin geri kalanı bu fonksiyonlarla ilgilidir: klavye yerine dosyadan nasıl okunur, ekran yerine dosyaya nasıl yazılır.

## 2. Dosyalara Neden İhtiyaç Duyarız?

Program içinde hesaplamalar yapar, kullanıcıdan veriler alırız. Ama bu veriler bellekte tutulduğu için program sonlandığında kaybolur. Hoca örnek olarak bağlı listeyi verdi: kullanıcıdan bir sürü bilgi alıp bağlı listeye yerleştirdiniz, ama programı kapatınca hepsi gitti. Bilgilerin program sonlandıktan, hatta bilgisayar kapandıktan sonra da kalması için diskteki bir alana, yani bir dosyaya yazılması gerekir.

Dosya okuma ileride başka işlerde de gerekecek. Görüntü işleme yapmak istediğinizde resmi açmak için bir resim dosyasından okuma yaparsınız; bir ses dosyasını işlemek için de önce dosyadan okumanız gerekir. Bütün bu işler bu derste görülen fonksiyonlarla yapılır.

## 3. Metin ve İkili Dosya Biçimi

Dosyalar akışlarla ilişkilendirilir ve iki farklı dosya biçimi vardır.

**Metin (text) biçimi**, bilginin satır satır tutulduğu, satır bilgisinin önemli olduğu dosyalar içindir. Dosya satır satır ya da karakter karakter okunabilir, ama satır yapısı bozulmadan korunur. Hoca örnek olarak bir şiir dosyasını ve bir romanı verdi: her satırın bir anlamı vardır. Ayrıca dosyayı Not Defteri gibi bir programla açtığınızda her karakterin karşılığını görmek, yeni satırlarla yapılandırılmış metni düzgün okumak istersiniz. Bu durumda dosya metin biçiminde açılır, okunur ve yazılır.

**İkili (binary) biçimde** dosya metin gibi ele alınmaz ve satır satır işlenmez. Dosyada görülen her bayt olduğu gibi okunur ya da yazılır; ortada satır gibi bir yapı yoktur. Slayttaki ifadeyle, ikili biçimde derleyici baytları hiç yorumlamaz, bitleri göründükleri gibi okur ve yazar (ekrandan, 00:15:00). İkili akışlar satır yapısı olmayan, içeriğin aynen korunmasının önemli olduğu metin dışı veriler için kullanılır. Resim ve müzik dosyaları bu tür dosyalardır. Hoca bir örnek daha verdi: bir `struct` oluşturup içine farklı tiplerde bilgiler koydunuz, belki bir `union` ya da bit alanları kullandınız ve bunların bellekteki bayt karşılığının dosyada aynen görünmesini istiyorsunuz. Satır satır okunabilir bir görüntü sizin için önemli değilse ikili biçimi kullanırsınız. Satır yapısını korumak istiyorsanız metin akışı kullanılır. Üç standart akış (`stdin`, `stdout`, `stderr`) metin kipinde açılır.

## 4. FILE Yapısı, Dosya İşaretçisi ve Dosya Konum Göstergesi

Bir dosyayı akışla ilişkilendirmek ve onu metin mi ikili mi açacağımızı belirtmek için `stdio.h` içinde hazır tanımlı **`FILE`** adlı bir yapı kullanılır. Bu yapının alanları dosyanın adını, erişim kipini (dosyanın metin mi ikili mi açıldığı ve okumak için mi yazmak için mi açıldığı) ve akışta hangi karakterde olunduğunu gösteren bir konum bilgisini tutar.

Kullanımı şöyledir: `FILE *fp;` ile bu yapı tipinde `fp` adlı bir işaretçi tanımlanır. Sonra `stdio.h`'daki `fopen` fonksiyonu çağrılır. `fopen` iki parametre alır: açılacak dosyanın adı ve kipi. `fopen` dönüş değeriyle `fp`'nin gösterdiği yapının ilgili alanlarını doldurur. Bundan sonra bu işaretçi üzerinden dosyaya erişip işlem yapılabilir.

`FILE` yapısının önemli alanlarından biri **dosya konum göstergesidir** (file position indicator). Bu gösterge bir sonra okunacak ya da yazılacak baytın dosyadaki yerini gösterir. Hoca bunu Word'deki yanıp sönen imlece benzetti: bir sonraki karakterin nereye yazılacağını gösteren küçük çizgi gibi, dosyanın neresinde olduğunuzu gösterir. Dosya okuma kipinde baştan açılırsa ya da yazma kipinde hiç olmayan bir dosya açılırsa gösterge başta olur; okudukça ya da yazdıkça ilerler. Bazen bu göstergeyi değiştirmek gerekebilir: dosyanın herhangi bir yerine yazmak ya da sıralı değil rastgele erişim yapmak istediğimizde. Slayttaki ifadeyle, konum göstergesine doğrudan (en azından taşınabilir biçimde) erişilemez, ama değeri kütüphane fonksiyonlarıyla okunup değiştirilebilir ve böylece akışa sıralı olmayan biçimde erişilebilir (ekrandan, 00:20:00).

Bu iki kavram sık karıştırılır:

- **Dosya işaretçisi** (`fp`), bir dosyaya ya da aygıta bağlı açık bir akışı tanımlar; yapı tipinden bir değişkendir.
- **Dosya konum göstergesi**, akış içindeki belirli bir bayt konumunu, yani bir sonraki karakteri gösterir.

## 5. fopen Fonksiyonu ve Erişim Kipleri

`stdio.h` eklendiğinde bazı hazır makrolar da gelir; bunlardan ikisi dosya örneklerinde sık görülür: `NULL` ve `EOF`. `NULL`'ı daha önce görmüştük: geçerli bir yeri göstermediğinden emin olduğumuz işaretçidir. `EOF` (end of file) ise fonksiyonların dosyanın sonuna erişildiğini bildirmek için döndürdüğü değerdir.

`fopen`'ın birinci parametresi dosyanın adı, ikinci parametresi erişim kipidir. Metin dosyaları için altı kip vardır: `"r"`, `"w"`, `"a"`, `"r+"`, `"w+"`, `"a+"`. Bunlar tek başına yazılırsa dosya metin kipinde açılır. İkili kipler bunların aynısıdır, yalnız sonuna `b` eklenir: `"rb"` (read binary), `"wb"` (write binary) gibi (ekrandan, 00:25:00).

Kiplerin anlamları slayttaki tablodan ve hocanın anlatımından:

| Kip | Anlamı |
|---|---|
| `"r"` | Var olan bir metin dosyasını okumak için açar. Okuma dosyanın başından başlar. |
| `"w"` | Yazmak için yeni bir metin dosyası oluşturur. Dosya zaten varsa boyutu sıfıra indirilir. Konum göstergesi başa ayarlanır. |
| `"a"` | Var olan bir metin dosyasını sona ekleme kipinde açar. Yazma yalnız dosya sonunda yapılır; konum göstergesi açıkça taşınsa bile yazma sonda olur. |
| `"r+"` | Var olan bir metin dosyasını okuma ve yazma için açar. Konum göstergesi başta olur. |
| `"w+"` | Okuma ve yazma için yeni bir metin dosyası oluşturur. Dosya varsa boyutu sıfıra indirilir. |
| `"a+"` | Var olan bir dosyayı açar ya da yeni bir dosya oluşturur. Veri dosyanın her yerinden okunabilir, ama yalnız sona yazılabilir. |

`"r"` kipinde amaç dosyayı değiştirmek değil, yalnız okumaktır. `"w"` kipi dikkatli kullanılmalıdır:

> **Hocanın vurgusu:** `fopen`'a verdiğiniz adla bir dosya zaten varsa ve onu `"w"` kipinde açarsanız dosyanın içi boşaltılır. Yarı yarıya dolu bir dosyayı `"w"` ile açmak içeriğini siler.

Var olan bir dosyanın içeriğini silmeden sonuna ekleme yapmak için `"a"` kullanılır; bu durumda konum göstergesi dosyanın sonunu gösterir. Hoca ayrıca kiplerin özelliklerini özetleyen bir tablodan söz etti: `"r"` ve `"r+"` için dosyanın önceden var olması gerekir; `"w"` ve `"w+"` var olan dosyayı sıfırlar, `"a"` kiplerinde böyle bir sorun yoktur; `"r"`, `"r+"`, `"w+"` ve `"a+"` ile okuma yapılabilir, `"w"` ve `"a"` ile okunamaz; `"r"` dışındaki bütün kiplerle yazılabilir; yalnız sona yazılabilen kipler `"a"` ile ilgili olanlardır.
<!-- BELİRSİZ: hocanın gösterdiği özet tablo karelerde yok; altyazıda "Read için ve Write+ için dosyanın önceden olması gerekiyor" deniyor. Yukarıda kipler tablosuyla uyumlu olarak "r" ve "r+" yazıldı. -->

`fopen` ilgili dosyaya daha sonra erişebilmek için bir dosya işaretçisi döndürür. Bir hatayla karşılaşırsa, örneğin açmak istenen dosya yoksa, `NULL` döndürür. Dosya düzgün açıldıysa sıfırdan farklı (geçerli) bir işaretçi döndürür.

Dosya uzantısı konusunda da bir açıklama yapıldı. C, dosya oluşturulurken ya da okunurken uzantıyla ilgilenmez. Uzantılar işletim sisteminin dosyayı hangi programla açacağını belirler: `.txt` uzantılı bir dosya Not Defteri ile açılır. Hoca metin dosyalarına `.txt` adını, onları Not Defteri'nde hızlıca açıp içeriği görebilmek için veriyor. Uzantısı `1000` olan bir dosya da C açısından metin olarak açılabilir; yalnız işletim sistemi onun metin dosyası olduğunu anlamaz ve hangi programla açılacağını sizin göstermeniz gerekir.

## 6. Kod Örneği: Dosya Açma ve Durum Kontrolü

Hoca `fileOpen.c` adlı bir programı açtı (ekrandan, 00:30:00 – 00:45:00). `main` önce kullanıcıdan dosya adını (örneğin `hikaye.txt`) ve kipi (örneğin `rb`) alır, sonra dosyayı `open_file` fonksiyonuyla açar:

```c
int main(){
  char file_name[100], mode[2], stat;
  FILE *fp;
  printf("enter name of the file to be opened\n");
  scanf("%s", file_name);
  printf("enter name of the access mode\n");
  scanf("%s", mode);
  fp=open_file(file_name, mode);
  /*
  .
  some reading and/or writing operations are performed
  .
  */
  stat=check_file(fp);
  if (stat==0)
    printf("everything is fine\n");
  else
    printf("%d",stat);
  fclose(fp);
  return 0;
}
```

> **Ders sonrası not:** Hoca burada iki karakterlik bir kipe izin verildiğini, üç karakterin kabul edilmediğini söyledi. Ama `"rb"` gibi iki karakterli bir kip, sonundaki `'\0'` ile birlikte 3 bayt yer ister; `char mode[2]` içine `scanf("%s", ...)` ile okumak dizinin dışına taşar. Dizi en az `mode[3]` olmalı (`"r+b"` için `mode[4]`), okuma da `scanf("%2s", mode)` gibi sınırlanmalıdır.

`open_file` fonksiyonunun dönüş tipi `FILE *`, iki parametresinin tipi `char *`'dır: dosya adı ve kip.

```c
FILE *open_file(char* file_name, char* mode){
  FILE *fp;
  fp = fopen(file_name, mode); //fp = fopen("siirDosyasi.txt", "r");
  if (fp == NULL)   //eg. you try to open a file for reading that does not exist
  {
    /* fprintf() takes an extra argument indicating which stream
    the output should be sent to. The message is send to the standard I/O stream stderr.
    By default, this stream usually points to your terminal.
    */
    fprintf( stderr, "Error opening file\n");
    //fprintf( stdout, "Error opening file\n");
    exit (0);
  }
  return fp;
}
```

Fonksiyonun içinde parametreler yerine doğrudan değer de yazılabilirdi: yorumdaki `fopen("siirDosyasi.txt", "r")` şiir dosyasını okuma kipinde açar. Okuma kipinde var olmayan bir dosya açılmaya çalışılırsa `fopen` `NULL` döndürür. Bu durumda `fprintf` ile hata mesajı yazılır ve programdan çıkılır. `fprintf`, `printf`'e çok benzer; tek farkı, birinci parametre olarak hangi akışa yazılacağını almasıdır. İkinci parametre, `printf`'teki gibi tırnak içindeki mesajdır; `%d` gibi biçim belirteçleri de aynen geçerlidir. `stderr`'e yazılan mesaj terminale gider; yorum satırındaki `stdout` ile yazılsaydı da terminalde görünecekti. İlk parametre bir dosyaya bağlanmış bir işaretçi olsaydı, hata mesajı o dosyanın içine yazılacaktı. Dosya açılabildiyse `if`'e girilmez ve işaretçi `return fp;` ile döndürülür.

### 6.1 check_file: ferror, feof ve bit düzeyinde VEYA

Programın başında iki kullanıcı tanımlı makro vardı: `EOF_FLAG` 1, `ERR_FLAG` 2. Hoca makroyu, kodda adı geçtiği her yere değerinin yapıştırılması olarak tarif etti. `check_file` şöyleydi (ekrandan, 00:40:00):

```c
// If neither flag is set, stat will equal zero.
// If error is set, but not eof, stat equals 1
// If eof is set, but not error, stat equals 2
// If both flags are set, stat equals 3
char check_file(FILE* fp)
{
  char stat=0;
  if (ferror(fp))   //if you try to read a file which is opened in writing mode
    stat|=ERR_FLAG; //stat=2  010
  if (feof(fp))     //end of file
    stat|=EOF_FLAG; //stat=3  011 if both ERR_FLAG EOF_FLAG is on
  clearerr(fp);
  return stat;
}
```
<!-- BELİRSİZ: programın ilk 6 satırı (include ve define satırları) karelerde görünmüyor; EOF_FLAG=1 ve ERR_FLAG=2 değerleri altyazıdan ve 31. satırdaki "stat=2 010" yorumundan alındı. -->

Hoca adımları şöyle anlattı:

- `stat` başlangıçta 0'dır; `char` olduğu için ikilik düzende yan yana sekiz sıfır olarak düşünülebilir.
- `ferror(fp)`, `stdio.h`'daki bir fonksiyondur ve hata bayrağının kurulu olup olmadığını kontrol eder. Kuruluysa `stat |= ERR_FLAG;` çalışır. Bu, `stat`'ı `ERR_FLAG` ile VEYA'layıp sonucu yine `stat`'a yazmak demektir: $0 \mid 2 = 2$, yani ikilik `00000010`.
- `feof(fp)`, konum göstergesinin dosyanın sonunda olup olmadığını kontrol eder. Bir şiir dosyasını okuya okuya sona geldiğinizde bunu `feof`'un dönüş değerinden anlarsınız. Kuruluysa `stat |= EOF_FLAG;` çalışır. İki bayrak birden kuruluysa $2 \mid 1 = 3$, yani `00000011` olur.
- Sonuç olarak: 0 sorun yok, 1 yalnız dosya sonu, 2 yalnız hata, 3 ikisi birden demektir.
- `clearerr(fp)` bu akışın hata ve dosya sonu bayraklarını temizler.

`main`'de `stat` 0 ise "everything is fine", değilse `stat`'ın sayısal değeri yazdırılır. `stat`'ın `char` olması `%d` ile yazdırılmasına engel değildir, çünkü ilgilenilen içindeki sayısal değerdir.

> **Ders sonrası not:** Ekrandaki 24-25. satırlardaki yorumlar ("error set ise stat 1", "eof set ise stat 2") makro değerleriyle çelişiyor. Kod `ERR_FLAG`=2 ve `EOF_FLAG`=1 ile çalıştığından hata 2, dosya sonu 1 verir; hoca da sözlü olarak böyle anlattı.

> **Ders sonrası not:** Hoca hata bayrağını dosyanın açılamamasıyla ilişkilendirdi ("dosyayı açmaya çalıştığınızda bir sorunla karşılaştınız mı"). Oysa `fopen` başarısız olursa `NULL` döner ve sorgulanacak bir akış oluşmaz; bu programda `open_file` o durumda zaten çıkar. `ferror`, açık bir akışta okuma ya da yazma sırasında oluşan hatayı gösterir. Ekrandaki 30. satırın yorumu da bu yöndedir: yazma kipinde açılmış bir dosyadan okumaya çalışmak.

> **Hocanın vurgusu:** `check_file`'ı yalnız `ferror` ve `feof`'un ne olduğunu bilmeniz için yazdım. Asıl önemli olan, dosya işaretçisini oluşturmanız, dosyayı uygun kipte açmanız, içinde okuma/yazma yapmanız ve sonunda kapatmanızdır.

## 7. fclose ile Dosyayı Kapatmak

> **Hocanın vurgusu:** `fclose` önemli. Açtığınız dosyayı kapatın.

Program normal sonlansa da sonlanmasa da açık dosyalar sonunda kapanır, ama düzgün kapatmayı programcı kendisi yapmalıdır. `fclose(fp)` ile kapatıldığında, işaretçinin gösterdiği `FILE` yapısı serbest bırakılır; işletim sistemi bu yapıyı başka bir dosya için kullanabilir. Aynı zamanda o işaretçiyle ilişkili akış temizlenir. Normal olmayan bir sonlanmada da dosya bir şekilde kapanır, ama bu ek iş yükü getirir; normal sonlanmada açık akışlar otomatik kapanır. Kendi işinizi kendiniz yaparsanız işaretçiyi de başka bir yerde kullanmak üzere boşa çıkarmış olursunuz.

## 8. Okuma ve Yazma Yöntemleri

Dosya açıldıktan sonra okuma/yazma işlemleri dosya işaretçisiyle yapılır. Hoca yöntemleri tahtaya yazdı (ekrandan, 00:50:00):

1. Bir seferde bir karakter (one character at a time)
2. Bir seferde bir satır (one line at a time)
3. Bir seferde bir blok (one block at a time)
4. Biçimli okuma/yazma (formatted read-write)

Her birinin kendine göre avantajları ve dezavantajları vardır.

### 8.1 Karakter karakter: getc, fgetc, putc, fputc

Karakter karakter okuma/yazma için `getc`, `fgetc`, `putc` ve `fputc` kullanılır. `getc` ve `putc` makrodur, `fgetc` ve `fputc` ise `stdio.h` kütüphanesindeki fonksiyonlardır. Şimdiye kadar makroları yalnız kodda gördükleri yere bir sabit konan ifadeler olarak kullanmıştık (matris boyutu sınırı, az önceki bayraklar). Bir de fonksiyon gibi davranan makrolar (function-like macro) vardır; fonksiyonun dönüş ve tip kısıtlarını taşımadan iş yaptıkları için daha hızlı çalışırlar, ama dikkatli kullanılmaları gerekir. Hoca bu konuyu sonraki derse bıraktı.

Bu fonksiyonlar parametre olarak bir dosya işaretçisi alır: "bir karakter al, ama nereden?" sorusunun cevabı `fopen`'ın döndürdüğü işaretçidir. Tahtadaki örnek (ekrandan, 00:55:00):

```c
FILE *fi = fopen("note.txt", "r");
char ch;
ch = getc(fi);
FILE *fo = fopen("copyNote.txt", "w");
putc(ch, fo);
```

Kodun bulunduğu klasörde `note.txt` adlı bir dosya vardır; okuma kipinde açılır ve `fi` akışıyla ilişkilendirilir. `getc(fi)` dosyanın başından bir karakter çekip `ch`'ye koyar. `copyNote.txt` adlı ikinci dosya `fo` akışıyla açılır ve `putc(ch, fo)` okunan karakteri ona yazar. Bu okuma ve yazma, dosya sonuna gelene kadar bir döngüde tekrarlanırsa dosya kopyalanır. Dosyalar döngü içinde tekrar tekrar açılmaz, kodun başında bir kez açılır.

> **Ders sonrası not:** Hoca anlatırken `copyNote.txt`'yi okuma kipinde açtığını söyledi; tahtada doğru olarak `"w"` yazıyor. Var olmayan bir dosyaya yazmak için `"w"` (ya da `"a"`) gerekir.

Okuma sıralıdır: birinci karakter okunduktan sonra konum göstergesi bir sonraki karaktere geçer, o okununca bir sonrakine geçer. Yazarken de durum aynıdır: başka bir akışa yazdıkça o akışın konum göstergesi ilerler.

### 8.2 Satır satır: fgets ve fputs

Satır satır okuma için `fgets`, yazma için `fputs` kullanılır. Söz dizimi şöyledir:

```c
while (fgets(line, LINESIZE, fi) != NULL)
    fputs(line, fo);
```
<!-- BELİRSİZ: hocanın bu anda tahtaya yazdığı satır karelerde yok; altyazıda "if gets, line, Line size, fi ... fputs line, fo" geçiyor. Yukarıdaki biçim derste gösterilen koddaki döngüye göre yazıldı. -->

Burada `fi`'nin okuma kipinde, `fo`'nun yazma kipinde açıldığı ve `fi`'deki bütün satırların tek tek `fo`'ya kopyalandığı düşünülür. `fgets`'in birinci parametresi tampondur: okunan bilginin duracağı yer. Bu yüzden bir karakter dizisi olmalıdır (örneğin `char line[100]`). İkinci parametre okunabilecek en büyük karakter sayısını belirler. `fgets` konum göstergesinden okumaya başlar ve üç durumdan birinde durur:

- Yeni satır karakteri görür (satır sonu),
- Dosya sonuna gelir,
- Boyut sınırına ulaşır.

Okuduğu karakterleri `line` içine koyar ve sonuna otomatik olarak bir `'\0'` ekler. `fputs` da okunan bu diziyi yazar.

## 9. Kod Örneği: Satır Satır ve Karakter Karakter Kopyalama

Hoca `fscanfile.cpp` adlı bir program açtı. Program bir girdi dosyasını önce satır satır, sonra karakter karakter aynı çıktı dosyasına kopyalar.

### 9.1 copyfileLinebyLine

Fonksiyon girdi ve çıktı dosyalarının adlarını `char *` olarak alır ve `int` döndürür (ekrandan, 01:05:00 ve 01:30:00):

```c
#include <stddef.h>
#include <stdio.h>
#define FAIL 0
#define SUCCESS 1
#define LINESIZE 100
int copyfileLinebyLine(char * infile, char * outfile)
{
    FILE *fp1, *fp2;
    char line [LINESIZE] ;
    int lineNum=0;
    if ((fp1 = fopen( infile, "r"  ))== NULL) return FAIL;
    if ((fp2 = fopen( outfile, "w" )) == NULL)
    {
        fclose ( fp1 );
        return FAIL;
    }
    //fgets() newline veya end-of-file ile karsilasana kadar ya da en fazla LINESIZE-1 karakter okur
    //fgets() line[] icerisine ekledigi karakterlerin sonuna NULL ekler
    //dosya sonuna olastiya NULL, aksi takdirde okudugu char* 'i dondurur
    //LINESIZE 10 olsaydı ne olurdu?
    //yine düzgün kopyalardı. Ama kopyalamada daha hala döngüde biterdi
    while (fgets( line, LINESIZE-1, fp1 ) != NULL)
    {
        fputs( line, fp2 ); // function writes a string to the specified stream up to but not includi...
        lineNum++;
    }
    /* 26-29. satırlar ekranda kapalıydı; altyazıya göre: */
    fprintf(fp2, "dosyada %d line var\n", lineNum);
    fclose( fp1 );
    fclose( fp2 );
    return SUCCESS;
}
```

Adımlar:

- Okunan her satır bir tamponda tutulur: `LINESIZE` makrosuyla 100 karakterlik `line` dizisi. `lineNum` kaç kez `fgets` çağrıldığını sayar, başta 0'dır.
- Birinci dosya okuma kipinde açılır; açılamazsa `FAIL` (0) döndürülür.
- İkinci dosya yazma kipinde açılır. Diskte yer kalmamışsa ya da diske yazma izni yoksa açılamayabilir; bu durumda önce açılmış olan birinci dosya kapatılır ve `FAIL` döndürülür.
- İkisi de açıldıysa girdi dosyası vardı ve okuma kipinde açıldı, çıktı dosyası da sıfırdan oluşturuldu demektir.
- `while` koşulundaki `fgets`, `fp1`'den bir miktar bilgi okuyup `line`'a koyar. Dosya sonuna gelinince `NULL` döndürür ve döngüden çıkılır.
- Döngüde `fputs(line, fp2)` okunan satırı çıktı dosyasına yazar, `lineNum` artırılır.
- Döngüden sonra `fprintf` ile satır sayısı ekrana değil `fp2`'ye, yani çıktı dosyasına yazılır. Sonra iki dosya kapatılır ve `SUCCESS` (1) döndürülür.

> **Ders sonrası not:** Hoca `fgets`'e `LINESIZE-1` verilmesini, `fgets`'in sona `'\0'` ekleyeceği ve ona yer kalması gerektiği için yaptığını söyledi. Aslında `fgets(line, n, fp)` kendisi en çok `n-1` karakter okur ve `'\0'` için yer bırakır; `fgets(line, LINESIZE, fp1)` yazmak yeterlidir. `LINESIZE-1` verilince çağrı başına en çok `LINESIZE-2` karakter okunur.

### 9.2 copyfileCharbyChar

Bu fonksiyon da dosya adlarını parametre olarak alır. Hoca, dosya açma işlemlerinin `main`'de yapılıp fonksiyona `FILE *fp1, FILE *fp2` parametrelerinin gönderilebileceğini de söyledi; bu örnekte `fopen` fonksiyonun içinde yapıldığı için `main`'den dosya adları geliyor (ekrandan, 01:10:00 ve 01:15:00):

```c
int copyfileCharbyChar(char * infile, char * outfile)
{
    FILE *fp1, *fp2;
    char ch,ch2;
    int charNum=0;
    if ((fp1 = fopen( infile, "r"  ))== NULL) return FAIL;
    if ((fp2 = fopen( outfile, "a" )) == NULL)   // w modda açılsaydi ayni kopya bir daha olusurdu. a...
    {
        fclose ( fp1 );
        return FAIL;
    }
    fscanf(fp1,"%c",&ch2);   // burada tek char okundugu icin ikinci dosyaya ilk char ...
    ch=getc(fp1);
    while (!feof(fp1))   //dosya sonu ise non-zero, degilse zero
    {
        putc(ch,fp2);    //or fputc(ch,fp2);
        ch=getc(fp1);    //or ch=fgetc(fp1);
        charNum++;
    }

    fclose( fp1 );
    fprintf(fp2,"dosyada %d char var\n",charNum);
    fclose( fp2 );
    return SUCCESS;
}
```

Okunan karakterleri tutmak için `ch` ve `ch2`, okunan karakter sayısı için `charNum` tanımlanmıştır. Girdi dosyası yine okuma kipinde açılır, ama çıktı dosyası bu kez **`"a"` kipinde** açılır. Satır satır kopyada çıktı dosyası `"w"` ile sıfırdan oluşturulmuştu. `"a"` ile açılınca var olan dosyanın sonuna gidilir ve oradan itibaren yazılır.

Sonra `fscanf(fp1, "%c", &ch2)` ile biçimli olarak bir karakter okunur. `fscanf`'in biçimi `scanf` ile aynıdır, yalnız nereden okunacağını belirten ek bir ilk parametresi vardır. Okunan ilk karakter `ch2`'de durur, ama onunla hiçbir şey yapılmaz. Ardından `getc(fp1)` ile bir karakter daha okunup `ch`'ye konur. `fscanf`'ten önce konum göstergesi 0. baytta, yani dosyanın başındaydı; bir karakter okununca bir ilerledi. Bu yüzden `getc` ikinci karakteri okudu. Her karakter okunduğunda gösterge bir sonrakine, her satır okunduğunda o satırın sonuna gider; böylece art arda 10 okuma yapılırsa sıradaki 10 bilgi okunmuş olur.

`feof`, dosya sonuna gelinip gelinmediğini kontrol eder ve sona gelindiyse sıfırdan farklı döndürür. `while (!feof(fp1))` "dosya sonuna gelinmediği sürece dön" demektir. Satır satır kopyada `feof` kullanılmamış, `fgets`'in dönüş değerine bakılmıştı, çünkü `fgets` dosya sonunda `NULL` döndürür. Hoca, `fgets` ve `getc`'nin de hata ya da dosya sonunda özel bir değer döndürdüğünü, ama dosya sonunu ayrıca `feof` ile kontrol etmenin daha güvenli olduğunu söyledi.

Döngüde en son okunan karakter (ilk turda dosyanın ikinci karakteri) `putc(ch, fp2)` ile yazılır, sonra `getc` ile yenisi okunur. Yeni karakter yazılır, yenisi okunur; bu dosya sonuna kadar sürer. Döngüden çıkınca önce okunan dosya kapatılır, sonra `fprintf` ile karakter sayısı çıktı dosyasına yazılır ve o da kapatılır.

### 9.3 main ve çalıştırma

`main`, kullanıcıdan `scanf` ile iki dosya adı alır, önce `copyfileLinebyLine`'ı çağırır ve dönüş değeri `SUCCESS` ise satır satır kopyalandığını ekrana yazar; sonra `copyfileCharbyChar`'ı çağırır ve aynı şekilde mesaj verir. Aşağıdaki `main` derste ekranda görülmedi, altyazıdaki anlatıma göre kuruldu:

```c
int main(void)
{
    char file1[100], file2[100];
    printf("input, output dosyalarini veriniz\n");
    scanf("%s %s", file1, file2);
    if (copyfileLinebyLine(file1, file2) == SUCCESS)
        printf("dosya satir satir kopyalandi\n");
    if (copyfileCharbyChar(file1, file2) == SUCCESS)
        printf("dosya karakter karakter kopyalandi\n");
    return 0;
}
```

Bu `main` ve yukarıdaki iki fonksiyon (26-29. satırlar altyazıdan tamamlanarak) ders sonrasında `gcc -Wall` ile derlenip İstiklal Marşı'nın ilk iki kıtasını içeren bir dosyayla çalıştırıldı; ekrandaki sonuçların aynısı elde edildi.

Hoca girdi olarak İstiklal Marşı'nın ilk iki kıtasının (8 satır) yazılı olduğu bir metin dosyası kullandı. Program çalışınca, önceden olmayan bir kopya dosyası oluştu. Kopyanın içeriği (ekrandan, 01:20:00):

```text
Korkma, sönmez bu şafaklarda yüzen al sancak;
...
Hakkıdır, Hakk'a tapan, milletimin istiklâl.
dosyada 8 line var
orkma, sönmez bu şafaklarda yüzen al sancak;
...
Hakkıdır, Hakk'a tapan, milletimin istiklâl.
dosyada 388 char var
```

İlk 8 satır satır satır kopyadır; ardından satır sayacının yazdığı `dosyada 8 line var` gelir. Sonra karakter karakter kopya başlar. Çıktı dosyası `"a"` kipinde açıldığı için sıfırlanmamış, konum göstergesi sona gidip oradan yazmaya devam etmiştir. Karakter kopyası "Korkma" yerine "orkma" ile başlar: `fscanf` ile `K` okunup `ch2`'ye konmuş, sonra `getc` ile `o` okunmuş, ilk yazılan `ch` yani `o` olmuştur. `ch2` hiç yazılmadığı için `K` kopyada yoktur, ama konum göstergesi onun üzerinden geçmiştir. En sonda yazılan karakter sayısı görülür.

### 9.4 LINESIZE küçülürse ne olur?

Hoca kodun içindeki yorumda yazan soruyu sordu: `LINESIZE` 100 değil de 10 olsaydı ne değişirdi? `fgets` bir seferde ancak birkaç karakter alabilecek, İstiklal Marşı'nın bir satırını tek seferde alamayacaktı. Peki kopyada satırlar küçük parçalar halinde alt alta mı görünecekti? Hoca `LINESIZE`'ı 10 yapıp eski kopyayı silerek programı yeniden çalıştırdı. Kopya yine düzgündü: "Korkma"dan sonra satır kırılmamıştı. Değişen tek şey satır sayısıydı: `dosyada 53 line var`. Dosyada 53 satır yoktur, ama döngü her seferinde boyut sınırı kadar okuduğu için `fgets` tam 53 kez çağrılmıştır. Her parçanın sonuna `'\0'` eklenir, ama yazarken parçalar bitişik yazılır; `'\0'` yeni satır olmadığı için alt satıra inme etkisi oluşmaz. Yani kopyalamada sorun yoktur, yalnız `fgets` daha çok çağrılır ve döngü daha çok döner.

Hoca bunun performansı düşündüğümüz kadar azaltmayacağını da ekledi: `fgets` her çağrıldığında gidip diskten okumaz, çünkü işletim sistemi en iyileme için diskten belirli büyüklükte bir sayfa okuyup bellekte tutar.

> **Ders sonrası not:** `LINESIZE` 10 iken `fgets`'e 9 verildiği için çağrı başına en çok 8 bayt okunur (hoca 9 karakter dedi). Ders sonrası denemede bu dosya UTF-8 olarak 8'er baytlık parçalarla okununca ekrandaki 53 sayısı elde edildi; 9'ar baytlık okumada sayı 48 olurdu.

## 10. Biçimli Okuma: fscanf

### 10.1 write_format fonksiyonu

Hoca daha önce yorum içine aldığı `write_format` fonksiyonunu açtı (ekrandan, 01:25:00). Fonksiyon yine girdi dosyasını `"r"`, çıktı dosyasını `"a"` kipinde, metin kipinde açar:

```c
    FILE *fp1, *fp2;
    char ch,ch2;
    int num;
    char isim1[50],isim2[50];
    int charNum=0;
    if ((fp1 = fopen( infile, "r"  ))== NULL) return FAIL;
    if ((fp2 = fopen( outfile, "a" )) == NULL)
    {
        fclose ( fp1 );
        return FAIL;
    }
    fscanf(fp1,"%d %s %s",&num,isim1,isim2);
    while (!feof(fp1))   //dosya sonu ise non-zero, degilse zero
    {
        printf("%d %s %s\n",num,isim1,isim2);
        fscanf(fp1,"%d %s %s",&num,isim1,isim2);
    }
```

`fscanf` ile `%d`, `%s`, `%s` biçiminde bir sayı ve iki kelime okunur, dosya sonuna gelinmediği sürece bunlar `printf` ile ekrana yazılıp yenisi okunur. Hoca girdi olarak her satırında bir sayı, bir ad ve bir bölüm kısaltması bulunan örnek bir veri dosyası verdi (örneğin `4 Ali BLM`, `200 Ahmet ELM` gibi satırlar). `%d` önce sayıyı görüp okur, `%s` boşluk görene kadar bir kelime okur. Bu biçim `struct`'lara okuma yapmak için pratiklik sağlar. Çıktı dosyasında `dosyada 0 char var` görüldü, çünkü bu fonksiyonda sayaç artırılmıyordu ve `fp2`'ye yalnız bu mesaj yazılıyordu. Hoca, döngüde `fprintf` ile `fp2`'ye yazılarak dosyanın biçimli bir kopyasının da oluşturulabileceğini söyledi.
<!-- BELİRSİZ: fonksiyonun son satırları (fprintf ve fclose) karelerde görünmüyor; çıktıdaki "dosyada 0 char var" mesajı altyazıdan. -->

## 11. Blok Okuma/Yazma: fread ve fwrite

Karakter karakter ya da satır satır yerine blok blok okuma/yazma da yapılabilir; bu özellikle ikili biçim için kullanılır. Bir dizinin elemanlarını toplu yazmak gibi düşünülebilir. Bu iş için `fread` ve `fwrite` kullanılır; ikisi birbirinin aynası gibidir. Hoca genel biçimi tahtaya yazdı (ekrandan, 01:35:00):

```c
size_t fread(void *ptr, size_t size, size_t nmemb, FILE *stream);
size_t fwrite(...aynı parametreler...);
```

- `ptr`: okunan verinin konacağı dizinin (bloğun) işaretçisi; satır satır okumadaki tampon gibidir.
- `size`: bloktaki her elemanın boyutu.
- `nmemb`: kaç eleman okunacağı.
- `stream`: okumanın yapılacağı dosya.
- Dönüş tipi `size_t`, sisteme bağlı işaretsiz bir tamsayıdır (sisteme göre `int` ya da `long` büyüklüğünde olabilir).

`fwrite` aynı parametreleri alır, yalnız okuma yerine yazar: birinci parametre yazılacak veri, ikincisi her elemanın boyutu, üçüncüsü eleman sayısı, dördüncüsü nereye yazılacağıdır. Bloklar genelde bir `struct` içinde tutulup olduğu gibi yazılır.

> **Ders sonrası not:** Hoca `fread`'in dönüşünün okunan bilginin bayt büyüklüğü olduğunu söyledi. Doğrusu, başarıyla okunan **eleman** sayısıdır (en çok `nmemb`); bayt sayısı bunun `size` ile çarpımıdır.

## 12. Rastgele Erişim: fseek ve ftell

Şimdiye kadar hep sıralı erişim gördük: bir karakter okunur, sıra bir sonrakine geçer. Ama konum göstergesini belirli fonksiyonlarla dosyanın bir noktasından başka bir noktasına atlatmak da mümkündür. Bunun için `fseek` ve `ftell` kullanılır.

### 12.1 fseek

Tahtadaki tanım (ekrandan, 01:40:00):

```c
int fseek(FILE *stream, long int offset, int whence);
```

- `stream`: hangi akıştan söz edildiği, yani dosya işaretçisi (`FILE *`).
- `offset`: pozitif ya da negatif olabilen, karakter cinsinden ölçülen uzaklık.
- `whence`: uzaklığın sayılmaya başlanacağı nokta. Üç seçenek vardır: `SEEK_SET` dosyanın başı, `SEEK_CUR` konum göstergesinin şu anki yeri, `SEEK_END` dosyanın sonu. Bunlar hazır makrolar olduğu için büyük harfle yazılır.

Örnek olarak `stat = fseek(fp, 10, SEEK_SET);` konum göstergesini dosyanın başından itibaren 10. karaktere getirir. Akışlarda da dizilerdeki gibi sayma sıfırdan başladığı için bu, okunacak ya da yazılacak sıradaki karakterin 10. karakter olması demektir. Başından itibaren okumak istemiyorsanız böylece 10. karaktere atlayabilirsiniz.

Dönüş değeri `int` türünde bir `stat`'tır: istek geçerliyse (legal) 0, geçerli değilse sıfırdan farklıdır. Hoca geçersiz istek örneği olarak şunu verdi (ekrandan, 01:40:00):

```c
FILE *fp = fopen("file.bin", "rb");
stat = fseek(fp, 1, SEEK_END);
```

Dosya `"rb"` ile okuma kipinde açılmış, sonra sonuna gidilip bir adım daha ilerlenmek isteniyor. Hocaya göre okuma kipinde açılmış dosya büyütülemeyeceği için bu geçerli bir istek değildir ve sıfırdan farklı bir değer döner. Bu yüzden hoca, salt okunur açılmış bir dosyada `SEEK_END` ile ofsetin 0 ya da negatif, `SEEK_SET` ile 0 ya da pozitif olması gerektiğini, çünkü başlangıçtan geriye çıkılamayacağını söyledi. İkili dosyalarda ofset pozitif ya da negatif olabilir; yeter ki konum göstergesini dosyanın dışına götürmesin ve `fopen`'da verilen kiple uyumlu olsun. Ofset `10`, `20` gibi doğrudan sayılarla verilebilir.

> **Ders sonrası not:** Ders sonrası denemede (Linux, gcc) `"rb"` ile açılmış dosyada `fseek(fp, 1, SEEK_END)` 0 döndürdü; dosya sonunun ötesine konumlanmak genellikle hata sayılmaz, okuma yapılınca dosya sonu görülür. Başlangıçtan önceye gitmek (`fseek(fp, -1, SEEK_SET)`) ise -1 döndürdü. Bu yüzden dosya sınırı kontrolünde yalnız `fseek`'in dönüşüne güvenmemek gerekir.

### 12.2 Metin dosyalarında ofset ve ftell

Metin akışlarında ofset biraz sorunludur: ya 0 olmalı ya da `ftell` fonksiyonunun verdiği değer kullanılmalıdır. `ftell` tek argüman alır, dosya işaretçisini; o dosya için konum göstergesinin değerini döndürür. `ftell` kullanılarak bir metin dosyasında `fseek` yapılabilir.

Hoca şu örneği verdi: bir metin dosyasında belirli bir kelimeyi arayan, kendi yazdığınız bir `search` fonksiyonu var. Arama, dosyadaki kelimeleri sırayla okuyup "aradığım kelime bu mu?" diye bakarak ilerler. Bütün dosya gezildiği halde kelime bulunamazsa konum göstergesinin aramaya başlanan noktaya dönmesi isteniyor. Tahtadaki kod (ekrandan, 01:45:00):

```c
cur_pos = ftell(fp);
if (search(string) == FAIL)
    fseek(fp, cur_pos, SEEK_SET);
```

Başlangıçtaki konum `long` türündeki bir değişkende saklanır, sonra geri dönmek gerektiğinde `fseek`'e ofset olarak 10, 20, 30 gibi sayılar yerine bu değer verilir. `ftell`'in metin dosyası için döndürdüğü değer sisteme bağlıdır; ekrana yazdırılsa gözünüze anlamlı görünmeyebilir ve kaçıncı bayt olduğunu tam olarak söylemez. Metin dosyasında yalnız `fseek`'e ofset olarak verilmek üzere anlamlıdır.

**Soru:** `stat` bir değişken mi? **Cevap:** Evet, `int` türünde bir değişkendir ve `fseek`'in dönüş değerini tutar. Bu değer isteğin geçerli olup olmadığını söyler; örneğin okuma kipinde açılmış bir dosyanın dışına çıkılmaya çalışılıp çalışılmadığı buradan anlaşılabilir. İstek geçerli değilse programın bu bilgiyi ele alması gerekir.

## 13. Kod Örneği: struct Kayıtlarında Rastgele Erişim

Son örnek `fileRandomAccess3.c` adlı programdı (ekrandan, 01:50:00 ve 01:55:00). Programda ad, kimlik numarası ve doğum günü, ayı, yılı tutan `VITALSTAT` adlı bir yapı vardır; alanları `vs_name`, `vs_ssnum`, `vs_day`, `vs_month`, `vs_year`'dır.
<!-- BELİRSİZ: yapının tanımı karelerde görünmüyor; alan adları main'deki printf satırından alındı. Hoca alanları "name, surname, day, year, month" diye okudu; ikinci alan ekranda vs_ssnum ve %s ile yazdırılıyor. -->

`main` (ekrandan):

```c
int main()
{
    char filename[20];
    FILE *data_file;
    int k=0,stat=0;
    long offset=0,boyut;
    VITALSTAT vs;
    printf("olusturulacak dosya ismini veriniz\n");
    scanf( "%s", filename );
    printf_file(filename);
    data_file = fopen( filename, "r+b" );
    if (data_file == NULL)
    {
        printf( "Error opening file %s.\n", filename );
        exit ( 1 );
    }

    list_file(data_file);

    printf("kacinci kisiye ulasmak istiyorsunuz?\n");
    scanf("%d",&k);
    offset=k*sizeof(VITALSTAT);
    stat=fseek( data_file, offset, SEEK_SET);
    fread(&vs,sizeof(VITALSTAT),1,data_file);
    printf("ilgili kisinin bilgileri:\n");
    printf("%s %s %d %d %d\n",vs.vs_name,vs.vs_ssnum, vs.vs_day, vs.vs_month, vs.vs_year);
    printf("yeni dogum yili?\n");
    scanf("%d",&vs.vs_year);
    //stat=fseek( data_file, offset, SEEK_SET);
    stat=fseek( data_file, -sizeof(VITALSTAT), SEEK_CUR);
    fwrite(&vs,sizeof(VITALSTAT),1,data_file);
    list_file(data_file);
}
```

### 13.1 printf_file: kayıtları ikili dosyaya yazmak

`printf_file` dosya adını alır ve dosyayı **`"wb"`** (ikili yazma) kipinde açar; açamazsa hata mesajı verir. Kullanıcıya kaç kayıt girmek istediğini sorar, çünkü bilgiler klavyeden tek tek alınıp dosyaya yazılacaktır. Verilen sayı kadar döner; her turda `scanf` ile ad, numara ve üç tamsayı alınıp `VITALSTAT` tipindeki `vs` değişkenine konur. İlk iki alan karakter dizisi olduğu için başlarına `&` konmaz, tamsayı alanlarının başına konur. Sonra `fwrite(&vs, sizeof(VITALSTAT), 1, fs)` ile kayıt yazılır.

`fwrite`'ın birinci parametresi `void *` türündedir. Hoca bunun "`void`'e çevirip gönderin" anlamına gelmediğini, değişkenin adresinin istendiğini vurguladı: `&vs` yazınca bilgilerin bulunduğu bellek bloğunun adresi `fwrite`'a gider. İkinci parametre `sizeof(VITALSTAT)`, yani bir kaydın bayt boyutudur. Üçüncü parametre yazılacak eleman sayısıdır: burada her seferinde bir kayıt yazılıyor; 10 elemanlı bir `VITALSTAT` dizisi tutulsaydı buraya 10 yazılıp 10 blok birden yazılabilirdi. Bu işlem kullanıcının verdiği sayı kadar tekrarlanır, sonra dosya `fclose` ile kapatılır.
<!-- BELİRSİZ: printf_file ve list_file fonksiyonlarının kodu karelerde görünmüyor; anlatım altyazıdan. -->

### 13.2 list_file: kayıtları okuyup listelemek

`main` aynı dosyayı bu kez **`"r+b"`** kipinde açar: hem okunacak hem üzerinde değişiklik yapılacaktır. `list_file` dosya işaretçisini parametre olarak alır ve kişi listesini ekrana yazar:

- `fseek(fs, 0, SEEK_SET)` ile dosyanın en başına gelinir.
- `fread(&vs, sizeof(VITALSTAT), 1, fs)` ile bir kayıt okunur.
- `while (!feof(fs))` döngüsünde okunan kaydın alanları `printf` ile yazılır, sonra yeni kayıt okunur.

Önce döngü dışında bir `fread`, döngüde yazdırma ve yeni `fread` yapılmasının nedeni şudur: dosya sonuna gelindiği okumadan önce anlaşılamaz; son okuma başarısız olur ve ancak ondan sonra dosya sonu bayrağı kurulur. Okuma döngünün sonunda yapılınca bu başarısız okumadan sonra `feof` kontrol edilir ve döngüden çıkılır; böylece dosyanın sonunda alakasız bir kayıt ekrana yazdırılmaz.

> **Ders sonrası not:** Hoca dosya sonunda özel bir "EOF karakteri" okunduğunu söyledi. Dosyanın içinde böyle bir karakter yoktur; `EOF`, okuma fonksiyonlarının daha fazla veri kalmadığında döndürdüğü özel bir değerdir ve `feof` bayrağı başarısız bir okuma denemesinden sonra kurulur. Döngü yapısının nedeni hocanın anlattığı gibidir.

### 13.3 Bir kaydı güncellemek

Program kullanıcıya kaçıncı kişiye ulaşmak istediğini sorar. Kayıtlar art arda yazıldığı için k. kişinin dosyadaki yeri `offset = k * sizeof(VITALSTAT)` ile bulunur ve `fseek(data_file, offset, SEEK_SET)` ile baştan itibaren o kaydın başına gidilir. Hoca burada `stat`'ın kontrol edilip isteğin geçerli olup olmadığına bakılabileceğini, ama bunu yapmadığını belirtti. Sonra `fread` ile o kişinin bilgileri okunur ve ekrana yazılır. Kullanıcıdan yeni doğum yılı alınıp `vs.vs_year` alanına konur.

Yazmadan önce bir sorun vardır: okuma yapılınca imleç o kaydın sonuna gelmiştir. Aynı kaydın üzerine yazmak için önce bir kayıt geri gidilmelidir. Bunu `fseek(data_file, -sizeof(VITALSTAT), SEEK_CUR)` yapar: bulunduğun noktadan bir yapı boyutu geri git. Ardından `fwrite` yeni bilgiyi kaydın üzerine yazar. Kayıtlar kaydırılmaz; yazma, bulunduğu yeri doldurur. Son olarak `list_file` ile dosyanın güncel hali gösterilir. Yorum satırındaki `fseek(data_file, offset, SEEK_SET)` de aynı yere dönmenin diğer yoludur.

> **Ek bilgi (derste anlatılmadı):** Burada `k` sıfırdan sayılır: `k = 1` girilirse ikinci kayıt güncellenir. Ayrıca `-sizeof(VITALSTAT)` işaretsiz bir `size_t` değerinin eksisidir ve `long`'a dönüşümü uygulamaya bağlıdır; `-(long)sizeof(VITALSTAT)` yazmak daha güvenlidir. Okuma ile yazma arasında bir `fseek` bulunması da `"r+b"` kipindeki akışlarda zorunludur; bu programda bu koşul sağlanıyor.

Ders sonrasında `main`, bu yapı alanlarıyla ve altyazıya göre yazılan `printf_file`/`list_file` ile `gcc -Wall` altında derlenip üç kayıtla denendi; ikinci kaydın doğum yılı güncellendi, diğer kayıtlar değişmedi.

Hoca bu konuyla ilgili birkaç kod daha olduğunu, ama sürenin dolduğunu ve sonraki derste devam edileceğini söyledi.

## Örnek Sorular

**Soru 1** (ekrandan, 01:05:00; derste sözlü, 01:21:43): Satır satır kopyalama programında `LINESIZE` 100 yerine 10 olsaydı ne olurdu? Kopyada satırlar küçük parçalar halinde alt alta mı görünürdü?

> **Çözüm (derste verildi):** Kopya yine düzgün olur; satırlar bölünmez, çünkü her parçanın sonuna eklenen `'\0'` yeni satır değildir ve `fputs` parçaları art arda yazar. Değişen, `fgets`'in çağrılma sayısıdır: döngü daha çok döner. Derste İstiklal Marşı'nın ilk iki kıtasıyla sayaç `dosyada 53 line var` gösterdi (gerçekte 8 satır). Kodun yorumundaki cevap: "yine düzgün kopyalardı. Ama kopyalamada daha hala döngüde biterdi."

**Soru 2** (derste sözlü, 00:14:26): Hangi dosyaları ikili (binary) biçimde açmak mantıklıdır?

> **Çözüm (derste verildi):** Satır yapısının önemli olmadığı ve baytların olduğu gibi korunması gereken dosyaları: resim ve müzik dosyaları ya da bir `struct`'ın (içinde `union` ya da bit alanları olabilir) bellekteki bayt karşılığının aynen saklanması istenen dosyalar. Satır yapısı önemliyse metin biçimi kullanılır.

**Soru 3** (derste sözlü, 01:20:22): Karakter karakter kopyada neden "Korkma" yerine "orkma" yazıldı?

> **Çözüm (derste verildi):** `fscanf(fp1, "%c", &ch2)` ilk karakteri (`K`) okuyup `ch2`'ye koydu, ama `ch2` hiç yazılmadı. Ardından `getc` ikinci karakteri (`o`) okudu ve döngü yazmaya `ch`'den başladı. Konum göstergesi `K`'nin üzerinden geçtiği için o karakter kopyada yoktur.

## Dersin Toparlaması

Bu derste C'de bütün giriş/çıkış işlemlerinin akışlar üzerinden yapıldığı, üç standart akış, metin ve ikili dosya ayrımı ile `FILE` yapısı, dosya işaretçisi ve dosya konum göstergesi kavramları görüldü. `fopen`'ın altı metin kipi ve `b` eklenmiş ikili karşılıkları, özellikle `"w"`'nin var olan dosyayı silmesi ve `"a"`'nın yalnız sona yazması üzerinde duruldu; `fopen`'ın dönüşünün `NULL` kontrolü, `ferror`/`feof`/`clearerr` ile durum kontrolü ve `fclose` ile kapatma bir örnek programla gösterildi. Ardından dört okuma/yazma yöntemi (karakter, satır, blok, biçimli) tanıtıldı ve İstiklal Marşı metni üzerinde satır satır ile karakter karakter kopyalama çalıştırılarak konum göstergesinin nasıl ilerlediği, `"a"` kipinin etkisi ve `LINESIZE`'ın döngü sayısına etkisi görüldü.

Son bölümde `fread`/`fwrite` ile blok halinde ikili okuma/yazma, `fseek`/`ftell` ile rastgele erişim ve bunların `struct` kayıtlarından oluşan bir ikili dosyada belirli bir kaydı bulup güncellemek için nasıl kullanıldığı anlatıldı. Hoca konuyla ilgili diğer kod örneklerine sonraki derste devam edileceğini, ayrıca fonksiyon benzeri makroların da sonraki derste anlatılacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
