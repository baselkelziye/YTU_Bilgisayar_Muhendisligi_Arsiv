# Ders 9 Çalışma Özeti

## Genel Konular

- Karakter ile katar (string) arasındaki fark
  - Tek karakter tek tırnakla (`'a'`), katar çift tırnakla (`"a"`) yazılır. C'de ayrı bir katar türü yoktur; katar, sonu `'\0'` (null) ile biten karakter dizisidir.
  - Slayttaki kurallar (ekrandan, 00:10:00): `char ch = 'a';` için bir bayt ayrılır; `*p = 'a';` geçerli, `p = 'a';` geçersizdir. `char *p = "a";` için iki bayt ayrılır (`'a'` ve `'\0'`); `*p = "a";` yanlış, `p = "a";` doğrudur.
  - `p` işaretçinin kendisi, yani tuttuğu adrestir; `*p` o adresteki değerdir. Karaktere değer olarak `*p`, katara adres olarak `p` üzerinden atama yapılır.
  - Derleyici `p = 'a';` için "tamsayıdan işaretçiye dönüşüm" uyarısı verir, çünkü karakter arka planda bir baytlık sayıdır.
  - Hoca bunu sembolik isim / adres / değer tablosuyla gösterdi (ekrandan, 00:20:00): `char *p;` 1000 adresinde, içinde 1002 değeri var; 1002 adresinde `'a'` bulunuyor.
  - `char *p = "..."` ile oluşan katar sabit katardır (string literal), içeriği değiştirilmemelidir.
- Katarı klavyeden okuma ve dizi boyutu sorunu
  - Diziyle çalışırken kapasite en baştan sabit verilir ve sonra değiştirilemez. İnsan adları gibi uzunluğu değişen veriler için en uzun duruma göre yer ayırmak gerekir; kısa adlarda bellek boşa gider. Bu yüzden dinamik bellek yönetimine ihtiyaç vardır.
  - `scanf("%s", str);` ile okunur; dizi adı zaten adres olduğu için `&` konmaz.
  - `scanf` boşluğu katarın sonu sayar: iki kelimelik bir girişin yalnız ilk kelimesi okunur.
- Katar uzunluğu: kendi `strLen` fonksiyonu ve `strlen`
  - `'\0'` görülene kadar sayaç artırılır (ekrandan, 00:35:00). Parametre `char *` alınır, böylece hem dizi hem `malloc` ile açılmış alan verilebilir; fonksiyon içinde yine `str[i]` yazımı kullanılabilir.
  - Kendi fonksiyon ile `string.h`'daki `strlen` aynı sonucu verdi (9 karakterlik girişte 9).
- `string.h` fonksiyonları (ekrandan, 00:40:00)
  - `strcpy(hedef, kaynak)`, `strncpy(hedef, kaynak, n)`: ikinci parametreyi birinciye kopyalar; sıralama atamadaki gibidir (önce hedef).
  - `strcat`, `strncat`: ikinci katarı birincinin sonuna ekler; kopyalama eski içeriği silerken birleştirme korur.
  - `strcmp`, `strncmp`: sözlük sırasına göre karşılaştırır, `int` döndürür. Karşılaştırma ASCII koduna göre ve büyük/küçük harf duyarlıdır (büyük harfler küçüklerden önce gelir).
  - Adlardaki kısaltmalar: cpy = copy, cat = concatenate, cmp = compare, sz = string (zero-terminated), t = type.
- `strcmp` denemeleri (ekrandan, 00:50:00)
  - "Ankara" ile "Istanbul": birinci küçük, sonuç -1; ters sırada +1; aynı içerik 0.
  - İçerik aynı ama farklı adreslerdeki iki sabit katar karşılaştırılınca yine 0 çıkar; karşılaştırma adresi değil içeriği esas alır.
  - Küçük harfle "ankara" yazılınca "Istanbul"dan büyük olur (+1).
  - "Ankara" ile "ANKARA": `strcmp` +1, ama `strncmp(..., 1)` yalnız ilk harfe bakar ve 0 döndürür.
- Büyük/küçük harf çevirme
  - ASCII kodları: `'a'`=97, `'z'`=122, `'A'`=65, `'Z'`=90; fark 32'dir.
  - Yalnız harf aralığındaki karakterler değiştirilir (boşluk, `+` gibi karakterlere dokunulmaz). Slayttaki 123 ve 91 sınırları "off by one" hatasıydı, 122 ve 90 olarak düzeltildi (ekrandan, 01:05:00).
  - `toUpperCase` ve `toLowerCase` `while(*p != '\0')` ile işaretçi gösterimine çevrildi (ekrandan, 01:15:00).
- Örüntü arama (pattern matching): ikinci katar birincinin içinde nerede başlıyor?
  - Bulunursa başlangıç indisi, bulunmazsa -1 döner.
  - Örnek (ekrandan, 01:20:00 ve 01:25:00): `ptr1 = "abcdefbcet"`, `ptr2 = "bce"`. Arama indisi 0'dan `strlen(ptr1) - strlen(ptr2)` = 7'ye kadar (dahil) gider. Sonuç 6.
  - Uyuşmazlıkta `ptr1` eşleşme sayısının bir eksiği kadar, `ptr2` eşleşme sayısı kadar geri çekilir ve sayaç sıfırlanır.
  - Hazır yol `strstr(ptr1, ptr2)`: eşleşmenin başladığı yeri gösteren `char *` ya da `NULL` döndürür. İndis `ptr - ptr1` ile bulunur (ekrandan, 01:40:00).
- Büyük/küçük harfe duyarsız karşılaştırma `strcmpic`
  - Asıl katarlar değişmesin diye `malloc` ile iki kopya açılır, `strcpy` ile kopyalanır, kopyalar büyük harfe çevrilip `strcmp` ile karşılaştırılır.
  - "Ankara" ile "ANKARA" için 0 döndü ve asıl katarlar değişmeden kaldı.
- Çok boyutlu diziler (ekrandan, 02:05:00)
  - `int ar[5][3];` 5 satır, 3 sütundur; 3 elemanlı 5 dizi gibi düşünülebilir.
  - `ar[1][2]` = `*(ar[1]+2)` = `*(*(ar+1)+2)`. Satır satır saklandığı için tek boyutlu karşılığı `*(*ar + 5)`'tir (1·3+2).
  - Parantezlerin yeri yanlış konursa ifade bambaşka (geçersiz) bir adrese gider.
  - `char x[3][4][5];` 4×5'lik matrislerden 3 tanesi gibi düşünülür.
- Çok boyutlu dizilere ilk değer verme
  - İç içe süslü parantezlerde verilmeyen elemanlar 0 olur. Tek süslü parantez kullanılırsa değerler sol üstten başlayarak satır satır yerleştirilir, kalanlar 0 olur.
- İşaretçi dizisi (ekrandan, 02:15:00)
  - `char *ar_of_p[5];` beş ayrı `char *` tanımlar. `ar_of_p[0] = &c0; ar_of_p[1] = &c1;` ile karakter değişkenlerini gösterir; diğer elemanlar tanımsızdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- İşaretçinin kendisi (adres) ile gösterdiği değer (`*p`) karıştırılmamalıdır: "adrese değer atanamaz, değere değer atanır".
- `scanf("%s")` boşlukta durur; diğer katar fonksiyonlarında böyle bir sorun yoktur.
- Fonksiyonlara katar `char *` olarak verilmelidir; bu, dizi kapasitesine bağlı kalmaktan kurtarır.
- `strcpy`/`strcmp` gibi fonksiyonlarda parametre sırası atamadaki gibidir: önce hedef, sonra kaynak.
- Algoritmayı önce kâğıt üzerinde (tabloda) düşünüp sonra koda dökmek daha kolaydır.
- Çok boyutlu dizilerde önce satır sonra sütun gelir; parantezlerin yeri karıştırılmamalıdır.

## Kısa Tekrar Notları

- `'a'` bir bayt; `"a"` iki bayt (`'a'` + `'\0'`).
- `*p = 'a';` doğru, `p = 'a';` yanlış; `p = "a";` doğru, `*p = "a";` yanlış.
- `scanf("%s", str)`: `&` yok, boşlukta durur.
- `strlen`: `'\0'`'a kadar sayar, kapasiteyi değil içeriği ölçer.
- `strcmp` eşitse 0, birinci küçükse negatif, büyükse pozitif değer döndürür; büyük/küçük harf duyarlıdır.
- Harf çevirme: küçükten büyüğe 32 çıkar, büyükten küçüğe 32 ekle; yalnız 97–122 ve 65–90 aralıkları.
- `strstr` sonucu `NULL` değilse indis = dönen işaretçi − başlangıç işaretçisi.
- `ar[i][j]` = `*(*(ar+i)+j)`; `int ar[5][3]` için `ar[1][2]` tek boyutta 5. eleman.
- `char *ar_of_p[5]`: 5 işaretçilik dizi.

## Detaylı Açıklamalar

Derse karakter ve katar farkıyla başlandı. Tek tırnak içindeki `'a'` bir baytlık bir sayıdır (ASCII 97). Bu yüzden bir `char *p` işaretçisinin gösterdiği yere `*p = 'a';` ile yazılabilir; ama `p = 'a';` işaretçinin kendisine, yani adres alanına bir sayı yazmaya çalışır ve derleyici "tamsayıdan işaretçiye dönüşüm" uyarısı verir. Çift tırnaklı `"a"` ise bellekte bir yere yerleştirilmiş iki baytlık sabit bir katardır; ifadenin değeri bu katarın başlangıç adresidir. Bu yüzden `p = "a";` geçerli, `*p = "a";` geçersizdir. Hoca bunu sembolik isim, adres ve değer sütunları olan bir tabloyla gösterdi: `p` 1000 adresinde duruyor ve içinde 1002 değeri var; 1002 adresinde `'a'` karakteri saklanıyor. `p` 1000 adresindeki gözdür, `*p` ise 1002'deki değerdir.

> Ders sonrası not: Derste `char *p; *p = 'a';` denemesi çalışma anında takıldı ve hoca nedenini derste bulamadı (00:12–00:16 ve 02:24–02:26 arası). Büyük olasılıkla neden `p`'nin hiçbir yere işaret etmeden (başlatılmadan) kullanılmasıdır: başlatılmamış işaretçinin gösterdiği yere yazmak tanımsız davranıştır. `p = &ch;` yapılınca sorun kalmadı. Slayttaki `*p = 'a'; // OK` satırı, `p`'nin önceden geçerli bir yeri gösterdiği varsayımıyla doğrudur.

Ardından katarların klavyeden okunması işlendi. Diziyle çalışırken kapasite sabittir; hoca ad soyad örneğinde, iki adı ve iki soyadı olan birinin adı için 40–64 karakter gerekebileceğini, ama kısa bir ad için ayrılan yerin büyük kısmının boşa gideceğini anlattı. Bu, dinamik bellek yönetimine geçişin gerekçesidir. `scanf("%s", str)` çağrısında dizi adı zaten ilk elemanın adresi olduğu için `&` yazılmaz. `scanf` boşluğu katarın sonu kabul ettiği için iki kelimelik bir giriş yapıldığında yalnız ilk kelime alınır.

Katar uzunluğu için önce kendi `strLen` fonksiyonu yazıldı (ekrandan, 00:35:00):

```c
int strLen( char *str ) {
    int i=0;
    while( str[i] != '\0' ) {
        i++;
    }
    return i;
}
```

Parametre `char *` olduğu için hem dizi hem de `malloc` ile açılmış bir alan verilebilir. Aynı sonuç `string.h`'daki `strlen` ile de alındı. Boşluklu girişte ikisi de yalnız ilk kelimenin uzunluğunu verdi; yani sorun fonksiyonlarda değil `scanf`'tedir. Katar `char *p = "..."` şeklinde koda yazılınca boşluk sorunu kalmadı.

`string.h` fonksiyonlarından `strcpy`, `strncpy`, `strcat`, `strncat`, `strcmp` ve `strncmp` tanıtıldı. `strcmp` iki katarı ilk farklı harfe kadar ilerleyip ASCII koduna göre karşılaştırır. "Ankara"–"Istanbul" karşılaştırması -1, ters sırası +1, aynı içerikli iki ayrı sabit katar 0 verdi (adresleri farklı olduğu halde). Büyük harfler ASCII tablosunda önce geldiği için "ankara" "Istanbul"dan büyük çıktı. `strncmp("Ankara", "ANKARA", 1)` yalnız ilk harfe baktığı için 0 verdi.

> Ders sonrası not: Hoca `strcmp`'nin -1, 0 ya da +1 döndürdüğünü söyledi. C standardı yalnız işareti garanti eder (negatif, sıfır, pozitif); bazı derleyici/kütüphanelerde fark değeri (ör. -8) dönebilir. Karşılaştırmada `== -1` yerine `< 0` kullanmak büyük olasılıkla daha güvenlidir.

Büyük/küçük harf çevirme fonksiyonları için önce ASCII kodları yazdırıldı: 97, 122, 65, 90. Küçük harfi büyüğe çevirmek için 32 çıkarılır, tersi için 32 eklenir. Önceki hazır kodda sınırlar 123 ve 91 yazılmıştı; hoca bunu "off by one" hatası olarak 122 ve 90'a düzeltti ve `for` döngüsünü `while(*p != '\0')` ile işaretçi gösterimine çevirdi (ekrandan, 01:15:00).

> Ders sonrası not: Derste `toUpperCase(p1)` çağrısı, `p1` `char *p1 = "ankara";` biçiminde sabit bir katarı gösterirken takıldı. Büyük olasılıkla neden sabit katarın (string literal) değiştirilmeye çalışılmasıdır; bu tanımsız davranıştır. Değiştirilecek katar `char s[] = "ankara";` gibi bir dizide ya da `malloc` ile açılmış alanda tutulmalıdır. Aynı derste `strcmpic`'in `malloc` ile kopya açınca sorunsuz çalışması bunu destekler.

Örüntü arama örneğinde amaç, ikinci katarın birincinin içinde hangi indisten başladığını bulmaktı. Hoca algoritmayı önce bir tabloda `ptr1 = "abcdefbcet"`, `ptr2 = "bce"` üzerinde adım adım işledi: indis 1'de "bc" eşleşip "d"/"e" uyuşmayınca geri dönülür, 6. indiste üç harf de eşleşir ve 6 döndürülür. `strstr` kullanan ikinci sürüm daha kısadır: dönen işaretçiden başlangıç işaretçisi çıkarılınca indis bulunur. Son olarak `strcmpic` ile iki katarın büyük harfli kopyaları karşılaştırıldı; "Ankara" ile "ANKARA" eşit (0) bulundu ve asıl katarlar değişmedi.

Son bölümde çok boyutlu diziler anlatıldı. `int ar[5][3]` bellekte satır satır saklanan 15 tam sayıdır. `ar[1][2]`, `*(ar[1]+2)` ve `*(*(ar+1)+2)` aynı gözü gösterir; tek boyutlu düşünülünce bu göz başlangıçtan 1·3+2 = 5 eleman ileridedir. Bu yüzden tüm elemanları toplamak gibi işlerde iki iç içe döngü yerine 0'dan 15'e tek bir döngü kurulabilir. İlk değer verirken iç içe süslü parantezde eksik bırakılan elemanlar 0 olur; tek süslü parantezde değerler satır satır doldurulur. Ders işaretçi dizisi `char *ar_of_p[5]` ile bitti: her eleman ayrı bir işaretçidir ve `&c0`, `&c1` gibi adresler atanarak kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
