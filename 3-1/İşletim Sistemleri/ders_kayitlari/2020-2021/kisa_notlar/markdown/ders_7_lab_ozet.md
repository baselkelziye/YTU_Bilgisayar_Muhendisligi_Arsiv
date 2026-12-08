# Ders 7 Lab Çalışma Özeti: Shell Programlama: tr, awk, bc, Koşullar, Döngüler ve case

## Genel Konular

- `tr` komutu ile karakter dönüşümü
  - Metin editörlerindeki bul-değiştir işlemlerinin komut satırındaki karşılığıdır; girdi genellikle pipe (`|`) ile verilir.
  - `echo "col1;col2;col3;col4" | tr a-z A-Z` küçük harfleri büyük harfe çevirir: `COL1;COL2;COL3;COL4` (ekrandan, 00:10:00).
  - `cat birdosya.txt | tr ';' ','` her noktalı virgülü virgülle değiştirir: `col1,col2,col3,col4`.
  - `cat birdosya.txt | tr -d ';'` noktalı virgülleri siler: `col1col2col3col4`.
- `awk` komutu ile sütunlara göre ayrıştırma (parsing)
  - CSV benzeri, ayıracı belli dosyalar satır satır okunur ve her satır sütunlara bölünür.
  - `-F ';'` parametresi ayıracı (delimiter) belirtir.
  - Sütunlar `$1`, `$2`, `$3` ... ile anılır; numaralandırma 1'den başlar.
  - Sütunlar karşılaştırma operatörleriyle filtrelenebilir: `awk -F ';' 'int($2)>3'` ikinci sütunu 3'ten büyük olan satırları yazdırır (ekrandan, 00:10:00).
- `bc` ile hesap makinesi işlemleri
  - `bc` etkileşimli olarak açılabilir ya da ifade pipe ile gönderilebilir: `echo "3>1" | bc`.
  - Karşılaştırmalar 1 (doğru) ya da 0 (yanlış) döndürür; `%` kalanı verir (ekrandan, 00:15:00).
  - `=` atama, `==` eşitlik karşılaştırmasıdır.
- Betiğe argüman gönderme ve sorgular (`if`)
  - Betik adından sonra boşlukla ayrılmış argümanlar verilir; içeride `$1`, `$2`, ... ile okunur, `$0` betiğin adıdır, `$#` argüman sayısıdır.
  - `if` yapısı: `if <koşul>` / `then` / komutlar / `else` / komutlar / `fi`; ardışık koşullar için `elif` kullanılır.
  - Köşeli parantez (`[ ... ]`) koşul yazmayı sağlar; sayısal karşılaştırma için `-gt`, `-lt` gibi operatörler kullanılır, çünkü `>` ve `<` yönlendirme için ayrılmıştır.
  - Dosya testleri: `-r` okunabilir, `-w` yazılabilir, `-f` normal dosya, `-d` dizin.
- Döngüler
  - `for i in 1 2 3 4 5`, `for i in {1..5}` ve C benzeri `for ((i=1; i<=5; i++))` aynı sonucu verir; gövde `do` ile `done` arasındadır.
  - `{1..10..2}` adım 2 ile 1, 3, 5, 7, 9 üretir.
  - `for i in $(ls)` bir komutun çıktısındaki her öğe üzerinde döner.
  - `while` koşul doğru oldukça, `until` koşul sağlanana kadar döner; sayaç `expr` ya da `let` ile değiştirilir.
- `case` komutu
  - Diğer dillerdeki switch-case yapısıdır: `read` ile okunan değer desenlerle karşılaştırılır, her dal `;;` ile biter, `*)` diğer bütün durumları yakalar, yapı `esac` ile kapanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- `awk` kullanırken ayıracın `-F` ile belirtilmesi
  - Ayıraç verilmezse satır doğru sütunlara bölünmez; sütun değişkenleri (`$1`, `$2`, ...) ancak bu bölmeden sonra anlamlıdır.
  - Ayıracı belli olan CSV ve Excel kaynaklı dosyalar bu sayede tablo gibi kolayca işlenebilir.
- Pipe çok sık kullanılır
  - Bir komutun çıktısını başka bir komuta (ör. `tr`, `awk`, `bc`) girdi olarak vermek, karmaşık işleri küçük komutları birleştirerek yapmayı sağlar.
- Koşullarda `>` yerine `-gt` kullanılması
  - Shell'de `>` çıktı yönlendirme anlamı taşır; bu yüzden köşeli parantez içindeki sayısal karşılaştırmalar için ayrı anahtar sözcükler gerekir.
- `bc` ile `expr` farkı
  - Basit aritmetik `expr` ile de yapılabilir; logaritma ya da üstel hesap gibi işler için hesap makinesine ihtiyaç duyulabilir.

## Kısa Tekrar Notları

- `tr a-z A-Z` büyük harfe çevirir, `tr ';' ','` karakter değiştirir, `tr -d ';'` karakter siler.
- `awk -F ';' 'koşul'`: `-F` ayıraç, `$n` n. sütun (1'den başlar).
- `echo "ifade" | bc`: doğru 1, yanlış 0; `%` kalan.
- `$0` betik adı, `$1`... argümanlar, `$#` argüman sayısı.
- `if [ ... ]; then ...; elif ...; else ...; fi`.
- Sayısal karşılaştırma: `-gt`, `-lt`; dosya testleri: `-r`, `-w`, `-f`, `-d`.
- `for ... in ...; do ...; done`; `{a..b..adım}` aralık; `$(komut)` komut çıktısı.
- `while` / `until` döngülerinde koşul `if` ile aynı biçimde yazılır.
- `case $x in desen) ...;; *) ...;; esac`.

## Detaylı Açıklamalar

- **tr örnekleri.** Derste önce `echo "col1;col2;col3;col4" | tr a-z A-Z` çalıştırıldı ve bütün küçük harfler büyük harfe çevrildi. Sonra aynı metin `birdosya.txt` dosyasına yazıldı, `cat` ile okunup `tr ';' ','` komutuna gönderildi; tek bir karakter başka bir karakterle değiştirildi. Son örnekte `tr -d ';'` ile noktalı virgüller silindi. Ekrandaki çıktılar sırasıyla `COL1;COL2;COL3;COL4`, `col1,col2,col3,col4` ve `col1col2col3col4` oldu (ekrandan, 00:10:00). `tr` dosyanın kendisini değiştirmez, dönüştürülmüş metni standart çıktıya yazar.
- **awk örneği.** Bir dosyaya `>` ile ilk satır yazıldı, `>>` ile dört satır daha eklendi; her satır bir ad ile iki sayıdan oluşuyordu ve sayılar (4,1), (3,2), (2,3), (1,4), (0,5) idi (ekrandan, 00:10:00). `cat birdosya.txt | awk -F ';' 'int($2)>3'` komutu satırları noktalı virgülden böldü ve ikinci sütunu 3'ten büyük olan tek satırı (ikinci sütunu 4 olan ilk satır) yazdırdı. Bu aslında bir arama (find) işlemidir. Betikte ayrıca `int($3)<=4` koşuluyla üçüncü sütunu 4'ten küçük ya da eşit olan satırları yazdıran bir satır vardı (ekrandan, 00:10:00).
- **bc örnekleri.** Slayttaki örnekler: `3>1` 1, `3<1` 0, `1==1` 1, `1+1` 2, `3-1` 2, `5%5` (kalan) 0 (ekrandan, 00:15:00). Betik içinde her biri `echo "3>1" | bc` biçiminde çalıştırıldı (ekrandan, 00:20:00). Pipe ile argüman gönderme yalnız `bc`'ye özgü değildir; terminal programlarının çoğuna girdi bu yolla verilebilir.
- **Argümanlar ve sorgular.** Betik `./13_queries.sh asd 3 4 5` biçiminde dört argümanla çalıştırıldı (ekrandan, 00:20:00). İlk bölüm `$1` adlı dosyayı `cat` ile okumaya çalıştı; dosya olmadığı için hata verdi ve "asd isimli dosya mevcut DEGIL" yazdı. İkinci bölüm `$#` değerinin 3'ten büyük olup olmadığına baktı ve "4 adet parametre girdiniz" yazdı. Üçüncü bölüm `if test $3 = $4` ile üçüncü ve dördüncü argümanı karşılaştırdı; 4 ile 5 eşit olmadığı için "4 ile 5 farkli" yazdı. Son bölüm `if [ -w $1 ]` / `elif [ -r $1 ]` / `else` ile dosyanın yazılabilir ya da okunabilir olup olmadığına baktı; dosya olmadığı için "asd ne yazilabilir ne de okunabilir bir dosyadir" yazdı. Var olan bir dosya adıyla çalıştırılınca dosyanın kullanıcı için yazılabilir olduğu görüldü.
- **Döngüler.** Slayttaki dört biçim aynı 1-5 sayımını üretir: `for i in 1 2 3 4 5`, `for i in {1..5}`, `for ((i=1; i<=5; i++))`; `for i in {1..10..2}` ise `sayac 1, 3, 5, 7, 9` yazdırır (ekrandan, 00:25:00). `for i in $(ls)` bulunulan dizindeki her dosya adını tek tek döndürür. Bir sonraki örnekte ev dizinindeki öğeler dolaşılıp `-f` ile dosya, `-d` ile dizin olup olmadıkları denetlendi. `while` örneğinde sayaç bir başlangıç değerinden başlatılıp koşul `-gt` ile sınandı ve her adımda `expr` ile bir azaltıldı; `until` örneğinde sayaç `let` ile azaltıldı. Bu iki örneğin tam kodu kayıtta görünmüyor. <!-- BELİRSİZ: while/until slaytının karesi yok; başlangıç değerleri ve koşullar altyazıdan net değil -->
- **case örneği.** `read ne_ariyorum` ile kullanıcıdan değer okunur. `case $ne_ariyorum in` içinde `"arac")` dalı "arac icin www.arac.com", `"ev")` dalı "ev icin www.ev.com" yazar; `*)` dalı diğer bütün girdiler için "biz sadece arac ve ev icin yonlendirebiliyoruz" yazar. Yapı `esac` ile kapanır (ekrandan, 00:35:00).
- **Ders sonrası not:** Sorgular slaytında `if [ -w $1 ]` satırının yorumu "okunabilir ise" diyor (ekrandan, 00:20:00); `-w` yazılabilirliği denetler, çıktıdaki ileti de buna uygundur. Derste bir yerde `-w` için "readable" da denildi; doğrusu `-w` yazılabilir, `-r` okunabilirdir.
- **Ders sonrası not:** Derste bir soruya verilen cevapta JavaScript dosyalarının shell'den yalnız tarayıcı aracılığıyla çalıştırılabileceği söylendi. Node.js gibi bir çalışma ortamı kuruluysa `.js` dosyası doğrudan komut satırından da çalıştırılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
