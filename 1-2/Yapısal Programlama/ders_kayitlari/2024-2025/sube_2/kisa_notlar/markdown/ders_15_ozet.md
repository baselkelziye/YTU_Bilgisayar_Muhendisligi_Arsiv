# Ders 15 Çalışma Özeti

## Genel Konular

- C'de giriş/çıkış ve akış (stream) kavramı
  - Ekrana yazma, klavyeden okuma ve dosyaya yazma işlemlerinin hepsi program ile bir aygıt ya da dosya arasında açılan bir akış üzerinden yapılır.
  - Akış, sıralı bir bayt dizisi gibi düşünülür; bilgi bu akış boyunca aygıta ya da dosyaya akar.
  - Her program çalıştığında üç standart akış otomatik açılır: `stdin`, `stdout`, `stderr`. Bunlar normalde terminali gösterir ve metin kipinde açılır.
  - `printf` `stdout`'a yazar, `scanf` `stdin`'den okur. Bu akışlar dosyalara yönlendirilebilir (slaytta `freopen()` adı geçiyor).
- Dosyalar neden gerekli?
  - Program içinde tutulan veriler (örneğin kullanıcıdan alınıp bağlı listeye konan bilgiler) bellekte durduğu için program bitince kaybolur. Kalıcı olmaları için diske, yani dosyaya yazılmaları gerekir.
  - Resim ya da ses işlemek gibi işlerde de veri önce bir dosyadan okunur.
- Metin (text) ve ikili (binary) dosya biçimi
  - Metin biçimi: satır yapısının önemli olduğu dosyalar için (şiir, roman, Not Defteri ile açılıp okunacak metin). Yeni satırlar korunur.
  - İkili biçim: baytlar yorumlanmadan olduğu gibi okunur ve yazılır. Satır yapısı yoktur. Resim, müzik ya da bir `struct`'ın bellekteki bayt karşılığını aynen saklamak için kullanılır.
- `FILE` yapısı, dosya işaretçisi ve dosya konum göstergesi
  - `FILE`, `stdio.h` içinde hazır tanımlı bir yapıdır. Dosyanın adı, erişim kipi ve akıştaki konum gibi bilgileri tutar.
  - `FILE *fp;` ile bu yapıyı gösteren bir dosya işaretçisi tanımlanır; `fopen` bu yapıyı doldurur ve işaretçiyi döndürür.
  - Dosya konum göstergesi (file position indicator), akışta okunacak ya da yazılacak bir sonraki baytın yerini gösterir. Word'deki yanıp sönen imlece benzetildi.
  - Dosya işaretçisi açık akışı tanımlar; konum göstergesi ise akış içindeki belirli bir bayt konumudur. İkisi karıştırılmamalıdır.
- `fopen` ve erişim kipleri
  - `fopen(dosya_adi, kip)` iki parametre alır. Başarısız olursa `NULL`, başarılı olursa geçerli bir `FILE *` döndürür.
  - Metin kipleri: `"r"`, `"w"`, `"a"`, `"r+"`, `"w+"`, `"a+"`. İkili kipler aynıdır, sonuna `b` eklenir (`"rb"`, `"wb"`, `"r+b"` gibi).
  - `"r"`: var olan dosyayı okumak için açar, konum göstergesi başta olur.
  - `"w"`: yazmak için açar; dosya yoksa oluşturur, varsa içeriğini siler (boyutu sıfırlanır).
  - `"a"`: sona ekleme kipidir; yazma her zaman dosya sonunda yapılır.
  - `"r+"`: var olan dosyayı hem okumak hem yazmak için açar, konum başta olur.
  - `"w+"`: okuma ve yazma için yeni dosya oluşturur; dosya varsa sıfırlanır.
  - `"a+"`: okuma dosyanın her yerinden yapılabilir, yazma yalnız sona yapılır.
  - Dosya uzantısı (`.txt`, `.bin`) C açısından önemsizdir; yalnız işletim sisteminin hangi programla açacağını belirler.
- Hata ve dosya sonu kontrolü: `ferror`, `feof`, `clearerr`
  - `EOF` ve `NULL`, `stdio.h` ile gelen hazır makrolardır.
  - Derste `check_file` fonksiyonuyla iki bayrak bit düzeyinde VEYA (`|=`) ile bir `char` değişkende birleştirildi; sonuç 0, 1, 2 ya da 3 olabilir.
  - `clearerr(fp)` akışın hata ve dosya sonu bayraklarını temizler.
- `fclose`
  - Açılan her dosya `fclose` ile kapatılmalıdır. Kapatma `FILE` yapısını serbest bırakır ve akışı temizler.
- Okuma/yazma yöntemleri
  - Karakter karakter: `getc`, `fgetc`, `putc`, `fputc`. `getc`/`putc` makro, `fgetc`/`fputc` fonksiyondur.
  - Satır satır: `fgets`, `fputs`.
  - Blok blok: `fread`, `fwrite` (özellikle ikili dosyalar için).
  - Biçimli: `fprintf`, `fscanf` (ilk parametresi akıştır, gerisi `printf`/`scanf` ile aynıdır).
- Rastgele erişim: `fseek` ve `ftell`
  - `int fseek(FILE *stream, long int offset, int whence);` konum göstergesini `whence` noktasından `offset` kadar uzağa taşır (ekrandan, 01:40:00).
  - `whence` değerleri: `SEEK_SET` (dosya başı), `SEEK_CUR` (şu anki konum), `SEEK_END` (dosya sonu).
  - `fseek` istek geçerliyse 0, değilse sıfırdan farklı bir değer döndürür.
  - `ftell(fp)` o anki konumu döndürür. Metin dosyalarında bu değer ancak `fseek`'e geri verilmek için anlamlıdır.
- Derste incelenen kod örnekleri
  - Dosya açma ve `check_file` ile durum kontrolü.
  - Satır satır (`fgets`/`fputs`) ve karakter karakter (`fscanf`, `getc`/`putc`) dosya kopyalama; İstiklal Marşı'nın ilk iki kıtası ile çalıştırıldı.
  - `fscanf` ile `%d %s %s` biçimli okuma.
  - `struct` kayıtlarının `fwrite` ile ikili dosyaya yazılması, `fread` ile okunması ve `fseek` ile belirli bir kaydın güncellenmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- `"w"` kipi dikkatli kullanılmalı
  - Aynı adda bir dosya varsa `"w"` ile açılınca içeriği silinir. Var olan dosyaya ekleme yapmak için `"a"` kullanılır.
- `fopen` dönüş değeri mutlaka kontrol edilmeli
  - Dosya bulunamazsa, diskte yer yoksa ya da yazma izni yoksa `NULL` döner. İkinci dosya açılamazsa önce açılmış birinci dosya kapatılır.
- Önemli olan akış: işaretçi oluştur, uygun kipte aç, oku/yaz, kapat
  - Hoca `check_file`'ı yalnız `ferror` ve `feof`'u tanıtmak için yazdığını; asıl önemli olanın `fopen`, okuma/yazma ve `fclose` olduğunu söyledi.
- Dosya işaretçisi ile dosya konum göstergesi farklı şeylerdir.
- `fread` → yazdır → `fread` sırası
  - Döngüden önce bir okuma yapılır, sonra döngüde önce yazdırılır sonra yeni okuma yapılır. Böylece dosya sonundaki son başarısız okumanın sonucu ekrana yazdırılmaz.
- Okunan ama yazılmayan karakter kaybolur
  - Karakter kopyalamada `fscanf` ile okunan ilk karakter hiç yazılmadığı için kopyada ilk harf eksik çıktı.
- Okuduktan sonra aynı kaydın üzerine yazmak için geri gidilmeli
  - `fread` konumu kaydın sonuna taşır; bu yüzden yazmadan önce `fseek(..., -sizeof(VITALSTAT), SEEK_CUR)` ile bir kayıt geri gidilir. Yazma kaydın üzerine yapılır, diğer kayıtlar kaydırılmaz.

## Kısa Tekrar Notları

- Tüm G/Ç işlemleri akış (stream) üzerinden yapılır; üç standart akış `stdin`, `stdout`, `stderr`.
- Metin dosyası: satır yapısı önemli. İkili dosya: baytlar olduğu gibi.
- `FILE *fp = fopen("ad", "kip");` başarısızsa `NULL`.
- Kipler: `r`, `w`, `a`, `r+`, `w+`, `a+`; ikili için sonuna `b`.
- `w` ve `w+` var olan dosyayı sıfırlar; `a` ve `a+` yalnız sona yazar; `r` yalnız okur.
- `fclose(fp)` ile her dosya kapatılır.
- Karakter: `getc`/`fgetc`, `putc`/`fputc`. Satır: `fgets`/`fputs`. Blok: `fread`/`fwrite`. Biçimli: `fprintf`/`fscanf`.
- `fgets` yeni satırda, dosya sonunda ya da boyut sınırında durur, sonuna `'\0'` ekler; dosya sonunda `NULL` döndürür.
- `feof(fp)` dosya sonuna gelinmişse sıfırdan farklı döndürür; `ferror(fp)` hata bayrağını gösterir; `clearerr(fp)` ikisini temizler.
- `fread(ptr, eleman_boyutu, eleman_sayisi, akış)`; `fwrite` aynı parametrelerle yazar.
- `fseek(fp, offset, SEEK_SET | SEEK_CUR | SEEK_END)`; geçerliyse 0 döner.
- `ftell(fp)` konumu verir; metin dosyasında yalnız `fseek`'e geri verilmek için kullanılır.
- Kayıt numarası `k` olan `struct`'a gitmek için `offset = k * sizeof(VITALSTAT)` (k sıfırdan başlar).

## Detaylı Açıklamalar

- **Akışlar ve dosyalar.** C programı dış dünyayla akışlar üzerinden konuşur. Klavyeden okumak için akış klavyeye, dosyaya yazmak için bir dosyaya bağlanır. Program açıldığında `stdin`, `stdout` ve `stderr` hazırdır; hata mesajları `stderr` ile ekrana ya da bir dosyaya gönderilebilir. Dosyalar, program bittikten sonra da verinin kalması için gereklidir. Bağlı listeye yüklenen veriler program kapanınca kaybolur, ama dosyaya yazılırsa saklanır.

- **Metin ve ikili biçim.** Metin dosyasında satırlar anlamlıdır ve dosya bir metin düzenleyicide okunabilir. İkili dosyada derleyici baytları yorumlamaz, bitleri olduğu gibi okur ve yazar (ekrandan, 00:15:00). Bir `struct`, `union` ya da bit alanlarının bellekteki karşılığını aynen saklamak isteniyorsa ikili biçim kullanılır.

- **Dosya açma örneği (ekrandan, 00:35:00 ve 00:40:00).** Derste gösterilen `open_file` fonksiyonu dosyayı açar, açamazsa `stderr`'e hata yazıp programdan çıkar:

  ```c
  FILE *open_file(char* file_name, char* mode){
    FILE *fp;
    fp = fopen(file_name, mode); //fp = fopen("siirDosyasi.txt", "r");
    if (fp == NULL)   //eg. you try to open a file for reading that does not exist
    {
      fprintf( stderr, "Error opening file\n");
      //fprintf( stdout, "Error opening file\n");
      exit (0);
    }
    return fp;
  }
  ```

  `fprintf`'in `printf`'ten tek farkı, ilk parametre olarak hangi akışa yazılacağını almasıdır. `stderr` ya da `stdout` verilirse mesaj terminalde görünür; bir dosyaya bağlı `FILE *` verilirse mesaj o dosyaya yazılır.

- **`check_file` ve bayraklar (ekrandan, 00:40:00).** Kodda iki kullanıcı makrosu vardı: `EOF_FLAG` 1, `ERR_FLAG` 2. `stat` başta 0'dır. `ferror(fp)` doğruysa `stat |= ERR_FLAG` ile `stat` ikilik `010` (2) olur. `feof(fp)` doğruysa `stat |= EOF_FLAG` ile 1 eklenir; ikisi birden doğruysa sonuç `011` (3) olur. Böylece 0 sorun yok, 1 dosya sonu, 2 hata, 3 ikisi birden demektir. Sonunda `clearerr(fp)` bayrakları temizler. `char` bir değişkenin `%d` ile yazdırılabileceği, çünkü ilgilenilenin sayısal değer olduğu da hatırlatıldı.
  <!-- BELİRSİZ: kodun ilk 6 satırı (include ve define satırları) karelerde görünmüyor; EOF_FLAG=1 ve ERR_FLAG=2 değerleri altyazıdan ve satır 31'deki "stat=2 010" yorumundan alındı. -->

  > **Ders sonrası not:** Ekrandaki kodun 24-25. satırlarındaki yorumlar ("error set ise stat 1", "eof set ise stat 2") makro değerleriyle çelişiyor; kod `ERR_FLAG`=2, `EOF_FLAG`=1 ile çalıştığı için hata 2, dosya sonu 1 verir (hoca da sözlü olarak böyle anlattı).

  > **Ders sonrası not:** Hoca hata bayrağını dosyanın açılamamasıyla ilişkilendirdi. Oysa `fopen` başarısız olursa `NULL` döner ve ortada sorgulanacak bir akış yoktur (bu kodda `open_file` zaten programdan çıkar). `ferror` açılmış bir akışta okuma ya da yazma sırasında oluşan hatayı gösterir; ekrandaki 30. satırın yorumu da bu yöndedir ("yazma kipinde açılmış dosyadan okumaya çalışmak").

  > **Ders sonrası not:** `main` içinde kip için `char mode[2]` tanımlanmış ve `scanf("%s", mode)` ile okunuyor. Hoca iki karakterlik kipe izin verildiğini söyledi; ama `"rb"` gibi iki karakterli bir kip sonundaki `'\0'` ile 3 bayt gerektirir, bu yüzden dizi en az `mode[3]` olmalı (`"r+b"` için `mode[4]`).

- **Karakter karakter okuma (ekrandan, 00:55:00).** Tahtada: `FILE *fi = fopen("note.txt", "r");`, `char ch; ch = getc(fi);`, `FILE *fo = fopen("copyNote.txt", "w");`, `putc(ch, fo);`. Bu okuma/yazma bir döngüde dosya sonuna kadar tekrarlanırsa dosya kopyalanır. Dosyalar döngüden önce bir kez açılır. Her okumadan sonra konum göstergesi bir ilerler.

- **Satır satır okuma.** `fgets(line, boyut, fi)` en çok `boyut - 1` karakter okur; yeni satırda ya da dosya sonunda da durur ve okunanların sonuna `'\0'` ekler. Dosya sonunda `NULL` döndürür. `fputs(line, fo)` okunan satırı yazar.

- **Kopyalama programı (ekrandan, 01:05:00, 01:10:00, 01:15:00, 01:30:00).** `copyfileLinebyLine`, girdi dosyasını `"r"`, çıktı dosyasını `"w"` kipinde açar; `while (fgets(line, LINESIZE-1, fp1) != NULL)` döngüsünde her satırı `fputs` ile yazar ve `lineNum`'u artırır, sonunda `fprintf(fp2, ...)` ile satır sayısını dosyaya yazar. `copyfileCharbyChar` çıktı dosyasını bu kez `"a"` ile açar, böylece satır satır kopyanın sonuna ekleme yapar. Önce `fscanf(fp1, "%c", &ch2)` ile bir karakter okur, sonra `ch = getc(fp1)` ile ikinci karakteri okur; `while (!feof(fp1))` döngüsünde `putc(ch, fp2)` ve `ch = getc(fp1)` ile kopyalar, `charNum`'u artırır ve sonunda `"dosyada %d char var\n"` yazar.
  - Çıktıda (ekrandan, 01:20:00) satır satır kopyanın ardından `dosyada 8 line var`, ardından karakter kopyası ve `dosyada 388 char var` görüldü. Karakter kopyası "Korkma" yerine "orkma" ile başladı, çünkü `fscanf` ile `ch2`'ye okunan ilk karakter hiç yazılmadı.
  - `LINESIZE` 10 yapıldığında kopya yine düzgün çıktı (araya yeni satır girmedi, çünkü `'\0'` yeni satır değildir), ama satır sayacı 53 oldu: döngü 53 kez döndü. Hoca, işletim sistemi diskten sayfa sayfa okuyup bellekte tuttuğu için performansın düşündüğümüz kadar azalmayacağını söyledi.

  > **Ders sonrası not:** Hoca `fgets`'e `LINESIZE-1` verilmesini sondaki `'\0'`'a yer bırakmak için gerekli diye açıkladı. Aslında `fgets(line, n, fp)` kendisi en çok `n-1` karakter okur ve `'\0'`'a yer bırakır; `fgets(line, LINESIZE, fp1)` yazmak yeterlidir. `LINESIZE-1` verilince çağrı başına en çok `LINESIZE-2` karakter okunur (LINESIZE 10 iken 9 değil 8). Ders sonrası denemede 8'er baytlık okumayla ekranda görülen 53 sayısı elde edildi.

- **Biçimli okuma (ekrandan, 01:25:00).** `fscanf(fp1, "%d %s %s", &num, isim1, isim2);` ile bir sayı ve iki kelime okunup `printf` ile ekrana yazıldı. `%s` boşluğa kadar okur. Bu biçim `struct` alanlarını okumak için pratiktir.

- **Blok okuma/yazma ve rastgele erişim.** `size_t fread(void *ptr, size_t size, size_t nmemb, FILE *stream);` ve aynı parametreli `fwrite` tahtaya yazıldı (ekrandan, 01:35:00). `fseek(fp, 10, SEEK_SET)` konumu dosya başından itibaren 10. karaktere (sıfırdan sayılarak) taşır. Metin dosyasında `fseek` için ofset olarak ya 0 ya da daha önce `ftell` ile alınmış değer kullanılmalıdır: tahtadaki örnekte `cur_pos = ftell(fp);` ile konum saklanır, arama başarısız olursa `fseek(fp, cur_pos, SEEK_SET);` ile geri dönülür (ekrandan, 01:45:00).

  > **Ders sonrası not:** Hoca `fread`'in dönüş değerinin okunan bayt sayısı olduğunu söyledi; doğrusu, başarıyla okunan **eleman** sayısıdır (`nmemb`'e kadar).

  > **Ders sonrası not:** Hoca, `"rb"` ile açılmış dosyada `fseek(fp, 1, SEEK_END)` çağrısının geçersiz olduğunu ve sıfırdan farklı döneceğini söyledi. Ders sonrası denemede (Linux, gcc) bu çağrı 0 döndürdü; dosya sonunun ötesine konumlanmak genellikle hata sayılmaz, okuma yapılınca dosya sonu görülür. Dosya başından önceye gitmek (`fseek(fp, -1, SEEK_SET)`) ise -1 döndürdü.

- **`struct` kayıtlarıyla rastgele erişim (ekrandan, 01:50:00 ve 01:55:00).** `VITALSTAT` yapısında `vs_name`, `vs_ssnum`, `vs_day`, `vs_month`, `vs_year` alanları vardır. `printf_file` dosyayı `"wb"` ile açar, kullanıcıdan kaç kayıt girileceğini sorar ve her kaydı `fwrite(&vs, sizeof(VITALSTAT), 1, fs)` ile yazar. `main` aynı dosyayı `"r+b"` ile açar, `list_file` ile listeler, `offset = k*sizeof(VITALSTAT)` ve `fseek(data_file, offset, SEEK_SET)` ile k. kayda gider, `fread` ile okur, yeni doğum yılını alır, `fseek(data_file, -sizeof(VITALSTAT), SEEK_CUR)` ile bir kayıt geri gider ve `fwrite` ile kaydın üzerine yazar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
