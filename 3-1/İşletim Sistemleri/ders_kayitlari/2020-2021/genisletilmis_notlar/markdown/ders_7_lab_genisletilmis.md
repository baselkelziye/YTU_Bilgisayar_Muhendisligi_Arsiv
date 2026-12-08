# Ders 7 Lab Genişletilmiş Notu: Shell Programlama: tr, awk, bc, Koşullar, Döngüler ve case

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Geçen Haftadan Devam: Pipe
- 2. tr Komutu: Karakter Dönüşümü
- 3. awk Komutu: Sütunlara Göre Ayrıştırma
- 4. bc: Komut Satırında Hesap Makinesi
- 5. Betiğe Argüman Göndermek ve Sorgular (if)
- 6. Döngüler: for
- 7. Bir Soru: Shell'den JavaScript Çalıştırmak
- 8. Döngüler: while ve until
- 9. case Komutu
- 10. Uygulama Serisinin Özeti

## 1. Geçen Haftadan Devam: Pipe

Bu oturum, işletim sistemleri dersinin uygulama (lab) bölümündeki shell programlama anlatımının devamıdır. Bir önceki oturumda süreçler listelenmiş, `grep` ile süzülmüş ve pipe (`|`) gösterilmişti: süreç listesinden yalnız `root` kullanıcısına ait olanlar seçilmişti. Pipe, bir komutun çıktısını bir sonraki komutun girdisi yapar. Bu oturumdaki komutların neredeyse hepsi girdiyi pipe ile alır: `echo` ya da `cat` metni üretir, `tr`, `awk` ya da `bc` onu işler.

Anlatım bir Google Slaytlar sunumu ile bir Linux sanal makinesindeki terminal arasında gidip gelerek yapıldı. Her slaytta bir betik dosyası vardı; betik önce `cat` ile gösterildi, sonra çalıştırıldı.

## 2. tr Komutu: Karakter Dönüşümü

`tr` (translate), bir metin editöründe yapılan bul-değiştir işlemlerini komut satırında yapmayı sağlar. Büyük-küçük harf dönüşümü, tek bir karakteri başka bir karakterle değiştirme ve karakter silme gibi işlemler yapılabilir. `tr` girdiyi standart girdiden okur; bu yüzden metin ona pipe ile gönderilir.

Derste çalıştırılan betik (ekrandan, 00:10:00):

```bash
# asagidaki komuttan sonra tr, girilen kucuk harfli karakterleri buyuk harfe cevirecektir
echo "col1;col2;col3;col4" | tr a-z A-Z
# Birebir karakter bulma ve degistirme icin asagidaki komut kullanilabilir
echo "col1;col2;col3;col4" > birdosya.txt
cat birdosya.txt | tr ';' ','   # tr, icerigini aldigi dosyadaki noktali virgulleri virgul ile degistirecek
echo "col1;col2;col3;col4" > birdosya.txt
cat birdosya.txt | tr -d ';'    # tr, icerigini aldigi dosyadaki tum noktali virgulleri silecek
```

Betiğin ekrandaki çıktısı:

```text
COL1;COL2;COL3;COL4
col1,col2,col3,col4
col1col2col3col4
```

- **Birinci komut:** `a-z` aralığındaki her karakter `A-Z` aralığındaki karşılığına çevrilir, yani küçük harfler büyük harf olur. Noktalı virgüller aralıkta olmadığı için değişmez.
- **İkinci komut:** Metin önce `>` ile dosyaya yazılır, sonra `cat` ile okunup `tr`'ye gönderilir. Burada tek bir karakter (`;`) tek bir karakterle (`,`) değiştirilir.
- **Üçüncü komut:** Dosya `>` ile baştan yeniden yazılır, `tr -d ';'` ile bütün noktalı virgüller silinir. `-d` parametresi "sil" anlamındadır.

Hoca `tr` ile normal bir editörde yapılan dönüşümlerin hemen hepsinin yapılabildiğini, bu komutun varlığını bilmenin bir avantaj olduğunu söyledi.

## 3. awk Komutu: Sütunlara Göre Ayrıştırma

`awk` ile yapılan iş temelde ayrıştırmadır (parsing). Örneğin bir CSV dosyası `awk` ile satır satır okunur, her satır sütunlara bölünür ve her sütun bir değişkene atanır. Sonra bu değişkenler karşılaştırma operatörleriyle sınanarak satırlar süzülebilir.

### 3.1 Örnek dosyanın hazırlanması

Betik önce örnek bir dosya oluşturur (ekrandan, 00:10:00; ekrandaki örnek ad burada genel bir adla, `kisi` ile yazıldı):

```bash
echo "kisi;4;1" > birdosya.txt
echo "kisi;3;2" >> birdosya.txt
echo "kisi;2;3" >> birdosya.txt
echo "kisi;1;4" >> birdosya.txt
echo "kisi;0;5" >> birdosya.txt
cat birdosya.txt | awk -F ';' 'int($2)>3'   # ikinci sutunu 3ten buyuk olan satirlar
cat birdosya.txt | awk -F ';' 'int($3)<=4'  # ucuncu sutunu 4ten kucuk veya esit olan satirlar
```

İlk `echo` `>` ile dosyayı sıfırdan yazar, sonrakiler `>>` ile dosyanın sonuna ekler (append). Böylece dosyada ikinci ve üçüncü sütunları (4,1), (3,2), (2,3), (1,4), (0,5) olan beş satır oluşur.

### 3.2 Süzme

`cat birdosya.txt | awk -F ';' 'int($2)>3'` çalıştırıldığında yalnız ilk satır (`kisi;4;1`) yazdırıldı, çünkü ikinci sütunu 3'ten büyük olan tek satır odur. Hoca bunun aslında bir bulma (find) işlemi olduğunu söyledi; ekrana yazdırmak yerine bulunan satırlarla başka işler de yapılabilir.

İkinci satırdaki `int($3)<=4` koşulu üçüncü sütunu 4'ten küçük ya da eşit olan satırları seçer. Bu satırın çıktısı derste ayrıca konuşulmadı; koşula göre ilk dört satır seçilir (ara adım eklendi; komut çalıştırılarak doğrulandı).

### 3.3 Sözdiziminin ayrıntıları

- **`-F` parametresi:** Ayıracı (delimiter) belirtir. Bu örnekte ayıraç noktalı virgüldür: `-F ';'`.
- **Sütun değişkenleri:** Satır ayıraca göre bölündükten sonra her parça bir değişkene atanır. `$1` birinci sütun (ad), `$2` ikinci sütun, `$3` üçüncü sütundur.
- **Karşılaştırma:** Sütunlar `>`, `<`, `<=` gibi operatörlerle karşılaştırılabilir; `int(...)` değeri tamsayı olarak ele alır.

> **Hocanın vurgusu:** `awk` kullanırken ayıracı `-F` ile belirtmek gerekir. Ayıraç belli olduğu için özellikle CSV ve Excel kaynaklı dosyalar tablo gibi çok rahat kullanılabilir.

**Soru:** Sütun numaralandırması 1'den mi başlıyor? **Cevap:** Evet, 1'den başlıyor.

## 4. bc: Komut Satırında Hesap Makinesi

Shell'den hesap makinesi çağrılabilir; bunun için `bc` yazmak yeterlidir. Hoca önce terminalde `bc`'yi etkileşimli açıp birkaç ifade denedi: `3>1` için 1 (doğru), `3>4` için 0 (yanlış) geldi. Slayttaki örnekler (ekrandan, 00:15:00):

| İfade | Sonuç | Açıklama |
|---|---|---|
| `3>1` | 1 | doğru |
| `3<1` | 0 | yanlış |
| `1==1` | 1 | eşitlik karşılaştırması |
| `1+1` | 2 | toplama |
| `3-1` | 2 | çıkarma |
| `5%5` | 0 | kalan |

Hoca tek eşittirin (`=`) atama, çift eşittirin (`==`) karşılaştırma olduğunu belirtti.

Betik içinde aynı ifadeler pipe ile `bc`'ye gönderildi (ekrandan, 00:20:00):

```bash
echo "3>1" | bc   # 1
echo "3<1" | bc   # 0
echo "1==1" | bc  # 1
echo "1+1" | bc   # 2
echo "3-1" | bc   # 2
echo "5%5" | bc   # (Kalan) 0
```

Önce `echo` ile ifade üretilir, sonra pipe ile hesap makinesine gönderilir. Bu yöntem yalnız `bc`'ye özgü değildir: terminal programlarının çoğuna komut ve argümanlar pipe ile bu biçimde gönderilebilir.

Hoca, önceki oturumda gösterilen `expr` ile basit aritmetik işlemlerin aynılarının yapılabildiğini, ama logaritma ya da üstel hesaplar gibi işlerde hesap makinesine ihtiyaç duyulabileceği için `bc`'nin de gösterildiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** `bc` varsayılan olarak tamsayı bölmesi yapar. `bc -l` ile açıldığında ondalık hassasiyet ayarlanır ve `l(x)` (doğal logaritma), `e(x)` (üstel) gibi matematik fonksiyonları kullanılabilir hâle gelir.

## 5. Betiğe Argüman Göndermek ve Sorgular (if)

Bu bölümdeki uzun betik iki şeyi birlikte gösterir: betiğe argüman göndermek ve `if` koşulları.

### 5.1 Argümanlar

Her shell betiği bir program gibi davranır. C'de `int main` fonksiyonuna komut satırından parametre gönderildiği gibi, shell betiğine de çalıştırırken argüman gönderilebilir. Argümanlar betik adından sonra birer boşlukla ayrılarak yazılır; sayılarında bir sınır yoktur. Betiğin içinde `awk`'taki sütunlara benzer biçimde sırayla numaralanırlar. Slaytın başındaki açıklamalar (ekrandan, 00:20:00):

- `$0`: shell betiği dosyasının adı.
- `$1`: betiği çalıştırırken komut satırına girilen birinci parametre (sonrakiler `$2`, `$3`, ...).
- `$#`: betiğe gönderilen argümanların sayısı. Hoca `#` işaretinin genel olarak "number of" (bir şeyin sayısı) anlamında kullanıldığını hatırlattı.

Betik ekranda `./13_queries.sh asd 3 4 5` biçiminde, yani dört argümanla çalıştırıldı (ekrandan, 00:20:00). Burada `$1 = asd`, `$2 = 3`, `$3 = 4`, `$4 = 5` olur.

### 5.2 if yapısı

`if` ile başlanır, ardından koşul, sonra `then` ve koşul doğruysa çalışacak komutlar gelir; `else` ile koşul yanlışsa çalışacak komutlar yazılır. Shell süslü parantez kullanmadığı için yapı `fi` (if'in tersten yazılışı) ile kapanır. Döngülerde de benzer bir kapanış sözcüğü kullanılır.

Betiğin ilk bölümünde önce bir dosya oluşturulup içine "Ornek bir metni dosyaya koyduk" metni yazılır. Sonra `$1` adlı dosyanın içeriği `cat` ile okunmaya çalışılır. `cat` hata vermezse "dosya mevcut", hata verirse "dosya mevcut değil" iletisi yazılır. `asd` adlı bir dosya olmadığı için ekranda şu çıktı görüldü (ekrandan, 00:20:00):

```text
cat: asd: No such file or directory
asd isimli dosya mevcut DEGIL
```

Hoca bunu şöyle özetledi: `if`'ten sonra köşeli parantezsiz tek bir komut yazılırsa o komutun başarıyla çalışıp çalışmadığına bakılır; köşeli parantez konursa parantezin içi bir koşul olarak değerlendirilir. Daha karmaşık koşullar için köşeli parantez kullanılır.

> **Ek bilgi (derste anlatılmadı):** "Komutun başarıyla çalışması", komutun çıkış durumunun (exit status) 0 olması demektir. `[ ... ]` aslında `test` komutunun kısa yazılışıdır; bu yüzden slaytta `if test $3 = $4` ile `if [ $3 = $4 ]` aynı işi yapar.

### 5.3 Sayısal karşılaştırma: -gt, -lt

İkinci bölüm, gönderilen argüman sayısının 3'ten büyük olup olmadığını sınar. Koşulun içinde `>` yerine `-gt` (greater than) yazılır. Bunun nedeni, shell'de `>` işaretinin çıktı yönlendirme (dosyaya yazma) için kullanılmasıdır; bu yüzden karşılaştırmalar için `-gt`, `-lt` (less than) gibi ayrı anahtar sözcükler vardır. Koşul doğruysa kaç parametre girildiği, değilse parametre sayısının yeterli olmadığı yazılır. Dört argüman verildiği için çıktı "4 adet parametre girdiniz" oldu (ekrandan, 00:20:00).

Bu bölümün kodu karede terminal penceresinin arkasında kaldı; altyazıdaki anlatıma göre kabaca şu biçimdedir:

```bash
if [ $# -gt 3 ]
then
echo "$# adet parametre girdiniz"
else
echo "parametre sayisi yeterli degil"
fi
```

<!-- BELİRSİZ: bu bölümün slayttaki tam kodu ve "yeterli değil" iletisinin metni karede görünmüyor; yukarıdaki kod altyazıdan kuruldu -->

### 5.4 Eşitlik ve dosya testleri

Slaytta görünen satırlar (ekrandan, 00:20:00):

```bash
if test $3 = $4 # eger $3 parametresi ile $4 ayni degerde string ise
then # bu durumda
echo "$3 ile $4 ayni" # bu komutu calistir
else # eger degil ise
echo "$3 ile $4 farkli" # bu komutu calistir
fi # sorguyu tamamla
# birden fazla alt alta sorgu yapmak icin elif ( else if ) komutu kullanilir
if [ -w $1 ]
then # bu durumda
echo "$1 yazilabilir bir dosyadir" # bu komutu calistir
elif [ -r $1 ] # ilk kosul saglanmadiysa buna bakalim
then # bu durumda
echo "$1 yazilamaz ama okunabilir bir dosyadir" # bu komutu calistir
else # eger degil ise
echo "$1 ne yazilabilir ne de okunabilir bir dosyadir" # bu komutu calistir
fi # sorguyu tamamla
```

- **Eşitlik:** Üçüncü argüman 4, dördüncü argüman 5 olduğu için ekranda "4 ile 5 farkli" yazdı.
- **Dosya testleri:** `-w` dosyanın yazılabilir, `-r` okunabilir olup olmadığını denetler. `asd` diye bir dosya olmadığı için çıktı "asd ne yazilabilir ne de okunabilir bir dosyadir" oldu. Hoca ardından betiği var olduğu bilinen bir dosyanın adıyla da çalıştırdı; bu kez dosyanın (en azından o kullanıcı için) yazılabilir olduğu görüldü.
- **elif:** `if`'ten sonra ardışık koşullar yazılacaksa `else` ile `if` birleştirilerek `elif` yazılır. İç içe koşullar da kurulabilir.

Bütün çıktılar betik çalıştırılarak doğrulandı (ara adım eklendi).

> **Ders sonrası not:** Slayttaki `if [ -w $1 ]` satırının yorumu "eger $1 bir dosya ve okunabilir ise" diyor; `-w` okunabilirliği değil yazılabilirliği denetler (çıktıdaki ileti de "yazilabilir"dir). Derste anlatım sırasında `-w` için "writeable, readable" da denildi; doğrusu `-w` yazılabilir, `-r` okunabilirdir.

Hoca koşullardaki operatörleri şöyle topladı: büyüktür, küçüktür, büyük eşittir, küçük eşittir gibi karşılaştırmalar için `-gt`, `-lt` vb. kullanılmalıdır.

> **Ek bilgi (derste anlatılmadı):** Sayısal karşılaştırma operatörlerinin tamamı `-eq` (eşit), `-ne` (eşit değil), `-gt`, `-ge` (büyük eşit), `-lt`, `-le` (küçük eşit) biçimindedir. `=` ise iki değeri metin (string) olarak karşılaştırır; slayttaki yorumun "ayni degerde string ise" demesi bu yüzdendir.

## 6. Döngüler: for

Hoca, C'deki `for` döngüsünde önce değişkenin ilk değeri, sonra koşul, sonra artırım ifadesi yazıldığını hatırlattı. Shell ise aralık (range) ve yineleme (iteration) mantığını kullandığı için çok daha basit bir sözdizimi sunar. Döngü gövdesi süslü parantez yerine `do` ile `done` arasına yazılır. Döngü değişkeninin değerine erişmek için `$` kullanılır; shell betiğinde bir değişkenin içindeki değere erişmek için her zaman `$` kullanılır.

Slayttaki örnekler (ekrandan, 00:25:00):

```bash
# for icin temel kullanim. $i degiskeni, for icindeki i sayacini ifade eder
for i in 1 2 3 4 5
do
echo "sayac $i"
done
# yukaridaki ile ayni sonucu ...
for i in {1..5}
do
echo "sayac $i"
done
# yukaridaki ile ayni sonucu ...
for ((i=1; i<=5; i++))
do
echo "sayac $i"
done
# 1'den baslar 10'a kadar 2's ...
for i in {1..10..2}
do
echo "sayac $i"
done
# $(..) kalibi ile bir shell ... kullanabiliriz
for i in $(ls)
do
echo "dosya $i"
done
```

- **`for i in 1 2 3 4 5`:** 1'den 5'e kadar dönen bir döngü başlatır.
- **`{1..5}`:** Süslü parantez içinde iki nokta ile aralık belirtilir; sonuç aynıdır.
- **`for ((i=1; i<=5; i++))`:** C'deki sözdizimine benzeyen biçimdir; yine aynı sonucu verir.
- **`{1..10..2}`:** 1'den 10'a kadar giderken iki nokta daha konup 2 yazılınca adım 2 olur. Ekranda `sayac 1`, `sayac 3`, `sayac 5`, `sayac 7`, `sayac 9` görüldü (ekrandan, 00:25:00).
- **`$(ls)`:** Sayıları elle vermek yerine bir komutun döndürdüğü değerler de döngüde kullanılabilir. `ls` birden fazla satır döndüren bir listeleme komutudur; döngü bu satırların her birinde döner. Ekranda bulunulan dizindeki betik dosyalarının adları `dosya 01_helloworld.sh` gibi satırlarla listelendi.

Sonraki örnekte bulunulan dizin yerine ev dizinindeki (`~/`) bütün dosya ve klasörler dolaşıldı. Döngü içinde bir önceki bölümdeki `if` yapısı da kullanıldı: `-f` ile öğenin bir dosya, `-d` ile bir dizin olup olmadığına bakıldı. Çalıştırıldığında önce üç ayrı biçimle beşer sayım, sonra ikişer atlayan sayım, sonra bulunulan dizindeki dosyalar, en son ev dizinindeki klasör ve dosyalar yazdırıldı.

<!-- BELİRSİZ: ev dizinini dolaşan döngünün tam kodu karede yalnız kısmen görünüyor (slaytın 27. satırındaki yorum); -f / -d dallarının yazdırdığı iletiler okunamıyor -->

## 7. Bir Soru: Shell'den JavaScript Çalıştırmak

**Soru:** Shell ile bir JS dosyası çalıştırılabilir mi? **Cevap:** Hoca, shell ile yalnız shell betiklerinin çalıştırılabileceğini, JS dosyalarının tarayıcı tarafından yorumlanıp çalıştırıldığı için bir tarayıcıya ihtiyaç olduğunu söyledi. Shell'den bir tarayıcı açıp JS dosyasını orada çalıştırmak ve sonucu yeniden shell'de görmek mümkündür; bu, betikten hesap makinesi çağırmaya benzer. Ancak bu yol uğraştırıcıdır: tarayıcının bir komut istemi olmayabilir ya da tarayıcı o an açık olmayabilir; ayrıca her tarayıcı sürümü farklı JavaScript sürümlerini desteklediği için doğru yolda olunsa bile yanlış sonuçlar alınabilir ve çok kontrol yapmak gerekir.

> **Ders sonrası not:** Node.js gibi bir JavaScript çalışma ortamı kuruluysa bir `.js` dosyası tarayıcı olmadan doğrudan komut satırından çalıştırılabilir (`node dosya.js`). Hocanın anlattığı zorluklar tarayıcıya bağlı JS kodu için geçerlidir.

## 8. Döngüler: while ve until

`for` tek döngü türü değildir; `while` ve `until` döngüleri de vardır.

### 8.1 while

Örnekte bir değişken bir başlangıç değeriyle oluşturulur. `while` sözcüğünden sonra bir koşul gelir; bu koşul `if`'teki ile birebir aynı biçimde yazılır: değişkenin değerine `$` ile erişilir, `-gt` (greater than) ve karşılaştırılan değer yazılır. `do` ve `done` döngünün başladığı ve bittiği yeri gösterir. Gövdede `echo` ile değer yazdırılır, sonra `expr` ile değişken birer birer azaltılır.

Hoca, `while`'ın sözdiziminin `for`'dan çok `if`'e benzediğini, çünkü koşul ifadesinin `if`'teki ile aynı olduğunu söyledi. Bunu, `while`'ın aslında bir sayacı değiştirerek tekrar tekrar sınanan bir `if` gibi çalışması diye açıkladı.

### 8.2 until

`until` döngüsünde yapılan işin özü biraz farklıdır: koşul doğru olana kadar döngü sürer. Örnekte sayaç bir başlangıç değerinden (altyazıda "altı") başlatılır ve "üçten küçük olana kadar" `do` denir. Gövdede `let` ile sayaç bir azaltılır; hoca `let` ile yazılan bu satırın `while` örneğindeki `expr` ile aynı işi yaptığını, yani sayaçtan bir çıkarıp sonucu yeniden sayaca verdiğini söyledi. Ardından `echo` ile sayaç yazdırılır.

<!-- BELİRSİZ: while/until slaytının karesi yok; başlangıç değerleri, koşullar ve tam kod altyazıdan net çıkmıyor -->

> **Ek bilgi (derste anlatılmadı):** Bash'te bu iki yapı genelde şöyle yazılır: `while [ $i -gt 0 ]; do echo $i; i=$(expr $i - 1); done` ve `until [ $sayac -lt 3 ]; do echo $sayac; let sayac-=1; done`. `while` koşul doğru oldukça döner, `until` ise koşul yanlış oldukça döner ve koşul doğru olunca durur.

Hoca bu sözdizimlerinin basit ve akılda kalıcı olduğunu, çünkü `while`'ın `do`/`done` kullanımıyla `for`'a, koşul ifadesiyle de `if`'e benzediğini söyledi.

## 9. case Komutu

Son olarak `case` komutu gösterildi. Bu, diğer dillerdeki switch-case yapısının karşılığıdır. Slayttaki betik (ekrandan, 00:35:00):

```bash
#
# case dosyasi #
read ne_ariyorum
case $ne_ariyorum in
"arac") echo "arac icin www.arac.com";; # degiskenimiz arac ise
"ev") echo "ev icin www.ev.com";; # degiskenimiz ev ise
*) echo "biz sadece arac ve ev icin yonlendirebiliyoruz";; # diger durumlar
esac
```

- **`read ne_ariyorum`:** Kullanıcının konsola yazdığı değer `ne_ariyorum` değişkenine okunur.
- **Dallar:** Değişkenin değeri `arac` ise birinci, `ev` ise ikinci dal çalışır. Her dal `;;` ile biter.
- **`*)`:** Yıldız, yukarıdaki desenlere uymayan diğer bütün durumları ifade eder (switch-case'teki varsayılan durum).
- **`esac`:** `case`'in tersten yazılışıdır ve yapıyı kapatır.

Betik çalıştırıldığında ekrandan girdi beklendi. `arac` yazılınca "arac icin www.arac.com", `ev` yazılınca "ev icin www.ev.com" yazdı (ekrandan, 00:30:00); başka bir şey yazılınca "biz sadece arac ve ev icin yonlendirebiliyoruz" iletisi geldi.

## Örnek Sorular

**Soru 1** (ekrandan, 00:10:00): `birdosya.txt` içinde `col1;col2;col3;col4` satırı varken aşağıdaki komutların çıktısı nedir?

```bash
echo "col1;col2;col3;col4" | tr a-z A-Z
cat birdosya.txt | tr ';' ','
cat birdosya.txt | tr -d ';'
```

> **Çözüm:** Derste çalıştırılan çıktılar sırasıyla `COL1;COL2;COL3;COL4`, `col1,col2,col3,col4` ve `col1col2col3col4` oldu.

**Soru 2** (ekrandan, 00:10:00): Dosyada `kisi;4;1`, `kisi;3;2`, `kisi;2;3`, `kisi;1;4`, `kisi;0;5` satırları varken `awk -F ';' 'int($2)>3'` ve `awk -F ';' 'int($3)<=4'` hangi satırları yazdırır?

> **Çözüm:** Birincisi derste gösterildi: yalnız `kisi;4;1`. İkincisinin çıktısı derste konuşulmadı (derste verilmedi): üçüncü sütunu 4'ten küçük ya da eşit olan ilk dört satır (`kisi;4;1`, `kisi;3;2`, `kisi;2;3`, `kisi;1;4`); komut çalıştırılarak doğrulandı.

**Soru 3** (ekrandan, 00:15:00): `bc` ile `3>1`, `3<1`, `1==1`, `1+1`, `3-1`, `5%5` ifadelerinin sonucu nedir?

> **Çözüm:** Slayta göre sırasıyla 1, 0, 1, 2, 2, 0. Karşılaştırmalar doğruysa 1, yanlışsa 0 döner; `%` kalanı verir.

**Soru 4** (ekrandan, 00:20:00): Sorgular betiği `./13_queries.sh asd 3 4 5` ile çalıştırılıyor ve `asd` adlı bir dosya yok. Argüman sayısı, `$3`/`$4` eşitliği ve `-w`/`-r` testleri için çıktı ne olur?

> **Çözüm:** Ekrandaki çıktı: `cat: asd: No such file or directory`, "asd isimli dosya mevcut DEGIL", "4 adet parametre girdiniz", "4 ile 5 farkli", "asd ne yazilabilir ne de okunabilir bir dosyadir".

**Soru 5** (ekrandan, 00:25:00): `for i in {1..10..2}` döngüsü `echo "sayac $i"` ile hangi satırları yazdırır?

> **Çözüm:** Ekranda `sayac 1`, `sayac 3`, `sayac 5`, `sayac 7`, `sayac 9` görüldü.

**Soru 6** (derste sözlü, 00:12:44): `awk`'ta sütun numaralandırması 1'den mi başlar?

> **Çözüm:** Evet; `$1` birinci sütundur.

## 10. Uygulama Serisinin Özeti

Oturumun sonunda hoca shell programlama sunumunun tamamını baştan özetledi:

- Dosya oluşturma, dosyalara yazma, dosyaları taşıma.
- Kullanıcılara ve dosyalara yetki verme, kullanıcı grupları oluşturma.
- `echo` kullanımı, sistem değişkenleri ve değişken atama.
- Aritmetik işlemler ve `expr`; hesap makinesi (`bc`) ile hesaplama.
- Konsoldan değişkene değer okuma (veri girişi).
- Joker karakterlerle eşleştirme: dosyaları süzerek listeleme.
- Farklı dosya işlemleri; `>` ile `>>` arasındaki fark.
- Süreçleri listeleme, `grep` ve pipe.
- Bu oturumda: `tr` ile karakter dönüşümü, `awk` ile ayrıştırma ve bulma, `bc`, betiğe argüman gönderme ve sorgular, `for`/`while`/`until` döngüleri ve `case`.

> **Hocanın vurgusu:** Pipe çok sık kullanılacaktır; daha karmaşık işlerde arka arkaya yazılan komutları birleştirmek, yani bir komutun çıktısını başka bir komuta göndermek gerekir.

## Dersin Toparlaması

Bu oturumda shell programlamanın metin işleme ve akış denetimi araçları tamamlandı. `tr` ile karakterler dönüştürüldü, değiştirildi ve silindi; `awk` ile ayıracı belli bir dosya sütunlara bölünüp sütun değerlerine göre satırlar süzüldü; `bc` ile karşılaştırma ve aritmetik işlemler pipe üzerinden yapıldı. Ardından betiğe argüman gönderme (`$0`, `$1`, `$#`), `if`/`elif`/`else`/`fi` ile koşullar, `-gt`/`-lt` karşılaştırmaları ve `-r`/`-w`/`-f`/`-d` dosya testleri gösterildi. Son olarak `for` döngüsünün farklı yazılışları, `while` ve `until` döngüleri ve `case` yapısı işlendi.

Hocaya göre bu noktada shell'in temel bütün yapıları görülmüş ve nasıl çalıştırıldıkları izlenmiş oldu; beklenen, basit düzeyde bir shell programını yazabilmektir. Sonraki uygulama oturumlarında süreçler, süreçler arası iletişim (interprocess communication) ve çoklu süreç (multi-processing) konularına geçileceği söylendi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
