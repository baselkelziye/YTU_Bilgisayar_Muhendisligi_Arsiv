# Ders 4 Çalışma Özeti

## Genel Konular

- Dosya girdi/çıktı (I/O) ve akışlar (stream)
  - C, terminal, teyp sürücüsü ya da diskteki dosya gibi aygıtlar arasında ayrım yapmaz. Bütün girdi/çıktı işlemleri bir dosya ya da aygıtla ilişkilendirilmiş akışlar üzerinden yapılır (ekrandan, 00:15:00).
  - Akış, sıralı bir bayt dizisidir; tek boyutlu bir karakter dizisi gibi düşünülebilir. Asıl sorular baytların hangi sırayla, kaçar kaçar (tek tek mi, blok blok mu) aktarılacağı ve akışın ucundaki kaynağın rastgele erişime izin verip vermediğidir.
  - Akışa erişmek için `FILE` adlı yapı türünden bir işaretçi tanımlanır. `FILE` yapısının ayrıntıları `stdio.h` içindedir (dosya adı, erişim modu, sıradaki karakterin konumu gibi alanlar), ama derste ayrıntısına girilmedi.
- Standart akışlar
  - `stdin` (standart girdi, varsayılan olarak komut satırı/klavye), `stdout` (standart çıktı, konsol ekranı), `stderr` (standart hata).
  - `scanf` arka planda `stdin`, `printf` ise `stdout` kullanır. Dosyalar için bunların başına `f` gelen sürümleri vardır: `fprintf`, `fscanf`.
- Metin (text) modu ve ikili (binary) mod
  - Metin modu: insanın okuyabileceği dosyalar ve metin tabanlı biçimler (HTML, CSS, JSON, XML) için. Satır sonu (`\n`) ve satır yapısı gözetilir; işletim sistemine göre satır sonu karakterleri dönüştürülebilir (örneğin `\n` yerine satır başı karakteri eklenebilir).
  - İkili mod: derleyici baytları hiç yorumlamaz, bitleri olduğu gibi okur ve yazar. Satır yapısı olmayan, içeriğin birebir korunması gereken veriler (örneğin kendi `struct` kayıtlarımız) için kullanılır (ekrandan, 00:20:00).
  - Üç standart akış metin modunda açılır. UNIX'te iki mod arasındaki fark yüzeyseldir, çünkü UNIX bütün veriyi ikili veri sayar; yine de başka sistemlere taşınabilirlik düşünülmelidir.
- Dosya işaretçisi (file pointer) ve dosya konum göstergesi (file position indicator)
  - Dosya işaretçisi `fopen` tarafından döndürülen akış kimliğini tutar; akıştan okuma, akışa yazma ve akışı kapatma bununla yapılır (ekrandan, 00:25:00).
  - Dosya konum göstergesi `FILE` yapısının bir alanıdır ve bir sonraki baytın okunacağı/yazılacağı yeri gösterir. Okudukça ve yazdıkça işletim sistemi bunu kendiliğinden ilerletir. İkisi birbirine karıştırılmamalıdır.
  - Bir program aynı anda birden fazla akış açabilir, ama her gerçekleme aynı anda açık akış sayısına bir sınır koyar.
- `EOF` ve `NULL`
  - `stdio.h` içindeki iki önemli sabit. `NULL`, `malloc`/`calloc` bellek ayıramadığında da dönen değerdir. `EOF` (end of file), akışın sonuna ulaşıldığını bildirir.
- `fopen` erişim modları (ekrandan, 00:30:00 ve 00:35:00)
  - `"r"`: var olan dosyayı okumak için açar; konum göstergesi dosyanın başındadır.
  - `"w"`: yazmak için yeni dosya açar; aynı adlı dosya varsa içeriği sıfır uzunluğa kesilir (eski içerik geri alınamaz).
  - `"a"`: ekleme (append) modu; yalnız dosya sonuna yazılabilir, konum göstergesi elle taşınsa bile yazma dosya sonuna yapılır.
  - `"r+"`: okuma ve yazma; dosya önceden var olmalıdır, konum göstergesi başta.
  - `"w+"`: okuma ve yazma; aynı adlı dosya varsa yine kesilir.
  - `"a+"`: okuma her yerden yapılabilir, yazma yalnız dosya sonuna.
  - İkili mod için harfe `b` eklenir: `"rb"`, `"wb"`, `"ab"`, `"rb+"`, `"wb+"`, `"ab+"`. Modlar büyük/küçük harfe duyarlıdır; küçük harf kullanılır. `t` yazılmazsa varsayılan metin modudur.
- Okuma/yazma fonksiyon aileleri
  - Karakter karakter: `getc`/`putc` (genelde makro), `fgetc`/`fputc` (fonksiyon olmaları garanti).
  - Satır satır: `fgets`/`fputs`.
  - Blok blok (kayıt kayıt): `fread`/`fwrite`; özellikle ikili mod ve `struct` kayıtları için.
- Tamponlama ve okuma-yazma arasında geçiş kuralı
  - Bellek çok hızlı, disk çok yavaş olduğu için işletim sistemi ve donanım tampon bellek (cache) kullanır.
  - Bir akıştan okuyup ardından aynı akışa yazmak (ya da tersi) için araya `fseek`, `rewind` ya da `fflush` çağrısı girmelidir. Bu üç fonksiyon tamponları boşaltan tek girdi/çıktı fonksiyonlarıdır (ekrandan, 00:40:00).
  - `fseek` konum göstergesini belli bir bayta taşır, `rewind` başa alır, `fflush` tamponu boşaltmaya zorlar.
- `fclose`
  - Tek parametre olarak (NULL olmayan) dosya işaretçisini alır, akışı kapatır ve tamponu boşaltır.
- Dosya kopyalama uygulaması
  - Aynı `main` fonksiyonuyla `copyfile` fonksiyonunun üç sürümü denendi: karakter karakter (`getc`/`putc`), satır satır (`fgets`/`fputs`) ve blok blok (`fread`/`fwrite`). Her sürüm hem metin hem ikili modda bir `.txt`, bir `.pdf` ve bir `.docx` dosyası üzerinde çalıştırıldı.
- Tam yol ve göreli yol
  - Dosya adı yalnız ad olarak verilirse program çalışma dizininde arar. IDE'den çalıştırılan programın çalışma dizini, programın bulunduğu dizinden farklı olabilir; derste IDE'den çalıştırınca dosya açılamadı, aynı program komut satırından kendi dizininde çalıştırınca açıldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- `fopen` sonucu mutlaka `NULL` ile karşılaştırılmalı
  - Dosya olmayabilir, okuma izni olmayabilir, dosya bozuk olabilir ya da başka bir program dosyayı kilitlemiş olabilir. Derste PDF okuyucuda açık olan hedef dosya yazmak için açılamadı; kod güvenli yazıldığı için kaynak dosya da bozulmadı.
  - İkinci dosya açılamazsa, önceden açılmış birinci dosya kapatılıp öyle dönülmelidir.
- `"w"` ile açmak aynı adlı dosyanın içeriğini siler
  - Eski içerik geri alınamaz; dosyanın sonuna eklemek isteniyorsa `"a"` kullanılır.
- Aynı dosyaya aynı anda birden fazla dosya işaretçisi açılmamalı
  - Dosyanın başına yazmak gibi bir şey gerekiyorsa, önce dosya okunup kopyası çıkarılır, kapatılır, sonra yeni akışla yazılır. Okunan dosya, ona yazmadan önce kapatılmalıdır.
- Programdan çıkmadan önce `fclose` ve `free` unutulmamalı
  - Program bir işaretçi hatası yüzünden donup zorla kapatılırsa, yazma modunda açık kalmış dosyaya yazılanlar kaybolabilir. `main` içinde `return` ya da `exit` öncesinde ayrılan bellek geri verilmeli ve dosyalar kapatılmalıdır.
- Metin dosyası ikili modda açılmamalı, ikili dosya satır/karakter mantığıyla kopyalanmamalı
  - Deneylerin sonucu: özünde ikili olan PDF dosyası yalnız ikili modda karakter ya da blok kopyalamayla sağlam kalabildi; metin modundaki bütün denemelerde bozuldu. Satır satır (`fgets`/`fputs`) kopyalama ikili dosyaları her iki modda da bozdu. DOCX dosyasının kopyası derste hiçbir denemede açılamadı.
- Dosya işaretçisi üzerinde işaretçi aritmetiği yapılmamalı
  - Dosya işaretçisini `++` ile ya da dizi işleciyle ilerletmeye çalışmak riskli ve taşınamazdır; konum değiştirmek için `fseek`/`rewind` gibi fonksiyonlar kullanılmalıdır.
- `fread`'in dönüş değeri
  - Okunan eleman sayısını döndürür. Döngü bu sayı istenen blok sayısına eşit olduğu sürece sürer; döngüden sonra son, eksik dolu blok da `fwrite` ile yazılmalıdır. Hoca bunu bardakla bir kaptan diğerine su aktarmaya benzetti: son bardak yarım dolu da olsa boşa dökülmez.

## Kısa Tekrar Notları

- Bütün C girdi/çıktısı akışlarla yapılır; akışa `FILE *` ile erişilir.
- `stdin`, `stdout`, `stderr` hazır akışlardır ve metin modunda açılır.
- Metin modu satır yapısını gözetir ve satır sonu karakterlerini dönüştürebilir; ikili mod baytları olduğu gibi aktarır ve genelde daha hızlıdır.
- Dosya işaretçisi ile dosya konum göstergesi farklı şeylerdir.
- Modlar: `r`, `w`, `a`, `r+`, `w+`, `a+`; ikili için `b` eklenir (`rb`, `wb+` ...).
- `w` ve `w+` var olan dosyayı keser; `r` ve `r+` dosyanın var olmasını ister; `a` ve `a+` yalnız sonuna yazar.
- Okumadan yazmaya ya da yazmadan okumaya geçerken `fseek`, `rewind` ya da `fflush` çağrılır.
- `fopen` dönüşü `NULL` mı diye bakılır; işi biten dosya `fclose` ile kapatılır.
- Karakter: `getc`/`putc`, `fgetc`/`fputc`; satır: `fgets`/`fputs`; blok: `fread`/`fwrite`.
- `fgets(dizi, en_fazla, akış)` satır sonuna, EOF'a ya da en fazla karakter sayısına kadar okur, sona `'\0'` ekler; hiç karakter okuyamazsa `NULL` döndürür.
- `fread(tampon, eleman_boyu, eleman_sayısı, akış)` okunan eleman sayısını döndürür; `fwrite` aynı parametreleri aynı sırayla alır.
- `while (!feof(fp)) putc(getc(fp), fp2);` döngüsü hedef dosyanın sonuna fazladan bir bayt ekler (derste `ÿ` olarak görüldü).

## Detaylı Açıklamalar

C dili çok farklı donanımlarda ve işletim sistemlerinde çalışmak ister. Bu kadar farklı ortamda ortak çalışan girdi/çıktı yazmak zordur. C bunu akış soyutlamasıyla çözer: program ile dosya ya da aygıt arasında, nehir gibi akan sıralı bir bayt dizisi vardır. Eskiden kullanılan teyp kasetleri gibi bazı ortamlar yalnız sıralı erişime izin verir; diskler rastgele erişime de izin verir. Programcı akışın kendisiyle değil, `FILE *` türündeki dosya işaretçisiyle ve onu kullanan fonksiyonlarla çalışır.

Metin modunda her okuma/yazma `\n` satır sonuyla ve `\0` karakteriyle ilgilenir. Farklı işletim sistemleri satır sonunu farklı saklar; bu yüzden çalışma zamanı fonksiyonları satır sonu karakterlerini değiştirebilir. Slaytın vurguladığı gibi bir sistemde çalışan program başka bir sistemde aynı biçimde çalışmayabilir; hoca her durumda önce denemeyi, sonra kodu buna göre yazmayı önerdi. İkili modda böyle bir yorum ve dönüşüm yoktur. Metnin UTF gibi bir kodlamayla ikiliye çevrilmesi gibi ek yük olmadığı için ikili mod genelde daha hızlıdır.

`fopen` iki parametre alır: dosya adı ve erişim modu. Tablo biçiminde özet (ekrandan, 00:35:00):

| Özellik | r | w | a | r+ | w+ | a+ |
|---|---|---|---|---|---|---|
| Dosya açılmadan önce var olmalı | * |  |  | * |  |  |
| Eski dosya sıfır uzunluğa kesilir |  | * |  |  | * |  |
| Akıştan okunabilir | * |  |  | * | * | * |
| Akışa yazılabilir |  | * | * | * | * | * |
| Akışa yalnız sonuna yazılabilir |  |  | * |  |  | * |

Bir öğrencinin `b` harfinin `+` işaretinin sağına yazılıp yazılamayacağı sorusuna hoca bunun gerçeklemeye bağlı olduğunu, en yaygın kullanımın `+` işaretini en sağa koymak olduğunu söyledi (`"rb+"`).

Disk erişimi bellek erişiminden çok yavaştır. Hoca bunu yangın söndürmek için elden ele kova taşıyan insanlara benzetti: bir kişi yorulup yetişemezse kovalar düşer; yanına destek kişiler konursa onlar bir tampon bölge oluşturur. Diskler de üzerlerinde tampon bellek taşır; yazılacak veri önce orada bekler, disk kafası hazır olunca yazılır. İşletim sistemi de okunacak baytları tahminle önceden belleğe çekebilir. Bu yüzden okuma ile yazma arasında geçerken tamponun boşaltılması gerekir (`fseek`, `rewind`, `fflush`). Bellek sıkıntısı yoksa girdi akışının tamamı belleğe okunup çıktı bellekte hazırlanabilir ve sonra yazılabilir; sıkıntı varsa boş bellek kadar parça parça okunup yazılır.

Karakter kopyalama örneği (ikili mod, ekrandan, 00:55:00; açma satırları anlatımdan):

```c
#include <stdio.h>
#include <stdlib.h>
#define FAIL 0
#define SUCCESS 1
int copyfile(char * infile, char * outfile){
  FILE *fp1, *fp2;
  if ((fp1 = fopen(infile, "rb")) == NULL) {
    printf("Could not open the input file\n"); return FAIL;
  }
  if ((fp2 = fopen(outfile, "wb")) == NULL) {
    printf("Could not open the output file\n"); fclose( fp1 ); return FAIL;
  }
  while (!feof( fp1 ))
    putc( getc(fp1), fp2 );
  fclose(fp1); fclose(fp2); return SUCCESS;
} //to be continued with the main method

int main(){
  char infl[100], outfl[100];
  int result;
  printf("enter name of the input file\n");  scanf("%s", infl);
  printf("enter name of the output file\n"); scanf("%s", outfl);

  result=copyfile(infl, outfl);
  if(result == SUCCESS)
    printf("input file is copied to the output file \n");
  if(result == FAIL)
    printf("input file could not be copied to the output file \n");
  system("pause"); return 0;
}
```

Bu kod `gcc -Wall` ile derlenip (`system("pause")` satırı Linux'ta kaldırılarak) küçük bir metin dosyasıyla çalıştırıldı: 20 baytlık dosyanın kopyası 21 bayt oldu ve son bayt `0xFF` çıktı. Derste metin dosyasının sonunda görülen `ÿ` karakteri budur.

> **Ders sonrası not:** Hoca fazladan karakterin nedenini açıklamadı. Nedeni döngünün yapısıdır: `feof` ancak bir okuma dosya sonunu geçmeye çalışıp başarısız olduktan sonra doğru döner. Son gerçek bayt okunduktan sonra döngü bir kez daha döner, `getc` `EOF` (-1) döndürür ve `putc` bunu `0xFF` baytı olarak yazar; bu bayt Windows'un Latin kod sayfasında `ÿ` görünür. `int c; while ((c = getc(fp1)) != EOF) putc(c, fp2);` biçimi bu sorunu çözer; bu sürüm derste yazılmadı, derlenip denendi ve hem metin hem ikili dosyayı birebir kopyaladı.

Satır satır kopyalama örneği (metin modu, ekrandan, 01:15:00 ve 01:20:00):

```c
#include <stdio.h>
#define FAIL 0
#define SUCCESS 1
#define LINESIZE 100
int copyfile(char * infile, char * outfile){
  FILE *fp1, *fp2; char line[LINESIZE];
  if ((fp1 = fopen(infile, "r" )) == NULL) {
    printf("Could not open the input file\n"); return FAIL;
  }
  if ((fp2=fopen (outfile, "w" )) == NULL) {
    printf("Could not open the output file\n"); fclose( fp1 ); return FAIL;
  }
  while (fgets ( line, LINESIZE-1, fp1 ) != NULL)
    fputs( line, fp2 );
  fclose(fp1); fclose(fp2); return SUCCESS;
} //the main method will be the same as the previous example
```

`fgets` satır sonuna, EOF'a ya da en fazla karakter sayısına kadar okur. Örnek metin dosyasında tek bir satır (paragraf) 100 karakterden uzundu, ama bu sorun çıkarmadı: `fgets` satırı parça parça okur, `fputs` parçaları sırayla yazar. Metin dosyası birebir kopyalandı ve sonda fazladan karakter oluşmadı. PDF ve DOCX dosyaları ise bu yöntemle her iki modda da bozuldu. `fgets` okuduğu karakterlerin sonuna `'\0'` ekler; hoca bozulmanın bununla ilgili olabileceğini söyledi.

> **Ders sonrası not:** Büyük olasılıkla asıl neden şudur: ikili dosyalar içinde `0` değerli baytlar bulunur. `fgets` bu baytı da diziye okur, ama `fputs` diziyi ilk `'\0'` karakterine kadar yazdığı için o satırın geri kalanı kaybolur. Derleyip denendiğinde içinde `0` baytları olan 3005 baytlık bir dosyanın kopyası 2212 bayt çıktı.

Blok kopyalama örneği (ikili mod, ekrandan, 01:45:00):

```c
typedef char DATA;

int copyfile(char * infile, char * outfile){
  FILE *fp1, *fp2; int num_read; char block[BLOCKSIZE];
  if ((fp1 = fopen( infile, "rb" )) == NULL){
    printf( "Error opening file %s for input.\n", infile ); return FAIL;
  }
  if ((fp2 = fopen( outfile, "wb" )) == NULL){
    printf( "Error opening file %s for output.\n", outfile );
    fclose(fp1); return FAIL;
  }
  while ((num_read = fread( block, sizeof(DATA), BLOCKSIZE, fp1 )) == BLOCKSIZE)
    fwrite( block, sizeof(DATA), num_read, fp2 );
  fwrite( block, sizeof(DATA), num_read, fp2 ); //notice this line!
  fclose(fp1); fclose(fp2);
  if (ferror(fp1)) { printf( "Error reading file %s\n", infile ); return FAIL; }
  return SUCCESS;
} //the main method will be the same as the previous example
```

<!-- BELİRSİZ: BLOCKSIZE sabitinin değeri karelerde görünmüyor; FAIL ve SUCCESS tanımları önceki örneklerle aynıdır. -->

`typedef char DATA;` ile veri türüne bir ad verilir. Daha sonra `char` yerine kendi `struct` kayıtlarımız okunacaksa yalnız bu tanım değiştirilir, kodun geri kalanı aynı kalır. Bu sürüm ikili modda metin dosyasını ve PDF'i sorunsuz kopyaladı; DOCX dosyasının kopyası derste açılamadı. Büyük olasılıkla bu, kopyalamadan değil ortamdan kaynaklanıyordu; ikili modda blok kopyalama dosyayı bayt bayt aynen çıkarmalıdır (aşağıdaki denemede de öyle oldu). Aynı kod metin modunda (`b` harfleri silinerek) çalıştırılınca metin dosyası yine düzgün kopyalandı, PDF ve DOCX kopyalanamadı.

> **Ders sonrası not:** Ekrandaki kodda `ferror(fp1)` çağrısı `fclose(fp1)`'den sonra yapılıyor. Kapatılmış bir akış üzerinde `ferror` çağırmak tanımsız davranıştır; hata kontrolü `fclose`'dan önce yapılmalıdır. Kod bu düzeltmeyle ve `BLOCKSIZE` 512 alınarak derlenip denendi; metin ve ikili dosyaları birebir kopyaladı.

Bloğun boyutu, diskin ve işletim sisteminin kullandığı blok boyutuyla aynı olursa en iyi performans alınır, ama bunu bulmak kolay değildir. Slayttaki örneğe göre tampon 1024 bayt, `fread` ile istenen blok 512 bayt ise işletim sistemi yine diskten 1024 bayt çeker ve belleğe koyar; `fread`'e yalnız ilk 512 bayt verilir, bir sonraki `fread` kalan 512 baytı diskten değil bellekten alır (ekrandan, 01:40:00). Yani `fread`/`fwrite` içindeki blok boyutu, yapılan aygıt girdi/çıktı işlemi sayısını değiştirmez.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
