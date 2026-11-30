# Ders 7 Çalışma Özeti

## Genel Konular

- İşaretçi (pointer) temelleri
  - İşaretçi `*` ile tanımlanır ve gösterdiği değişkenle aynı türden olmalıdır (`short` değişkeni `short *` gösterir).
  - İşaretçiye değer değil bellek adresi atanır: `p = &i;`. `p = i;` tür uyumsuzluğudur.
  - `*p` (dereferans) işaretçinin gösterdiği adresteki değeri verir: `j = *p;` ile `j`, `i`'nin değerini alır ama `i` ve `j` ayrı bellek gözleri olarak kalır.
  - Örnek kod ve bellek tablosu ekrandan alındı (ekrandan, 00:05:00 ve 00:15:00): adımlardan sonra çıktı önce `i:123 j:123`, sonra `i:125 j:126` olur.
- Dizilerin tanımı, ilk değer verilmesi ve bellekte saklanması
  - Tanım: `tür ad[kapasite];`. İndisler 0'dan başlar. Kapasite tanımdan sonra değiştirilemez; değişken boyut için dinamik bellek gerekir.
  - Elemanlar bellekte art arda yer alır; `int` 4 bayt olduğu için 1000 adresinden başlayan dizinin elemanları 1000, 1004, 1008, ... adreslerindedir.
  - İlk değer listesi: `int b_ar[5] = {1, 2, 3.5, 4, 5};` içindeki 3.5 tam sayıya çevrilir ve 3 olur. Liste dizi boyundan kısaysa (`int c_ar[5] = {1, 2, 3};`) kalan elemanlar sıfır olur (slayttaki bilgi; hoca sözlü olarak "tanımsız" dedi, doğrusu slayttaki gibi sıfırdır). Liste verilirse boyut yazılmayabilir: `char d_ar[] = {'a','b','c','d'};` 4 elemanlıdır (ekrandan, 00:20:00).
- Dizi elemanlarına işaretçiyle erişim
  - `p = &ar[0];` ile `p = ar;` aynıdır; dizi adı ilk elemanın adresi gibi yorumlanır.
  - `*(p+3)`, `ar[3]` ile aynı yeri gösterir; `p[i]` yazımı da `*(p+i)` ile aynıdır.
  - `p++` işaretçiyi bir sonraki elemana taşır; bayt sayısını (ör. `float` için 4) derleyici kendisi hesaplar.
  - Geçersiz komutlar (ekrandan, 00:25:00): `ar = p;`, `&p = ar;`, `ar++;`. Geçerli olanlar: `p = ar;`, `ar[1] = *(p+3);`, `p++;`.
  - Dizi elemanını `scanf` ile okurken adres verilir: `scanf("%d", &ai[0]);`.
- Dizi ve işaretçinin bellekteki yerini program çıktısında görmek
  - Elemanların adresleri `&ar[i]` ya da `p+i`, işaretçinin kendi adresi `&p`, gösterdiği adres `p` ile yazdırıldı. Ardışık adresler 4'er bayt artar (ekrandan, 00:55:00).
  - Adresler bayt cinsinden tam sayıdır; buçuklu adres yoktur.
- Sıralama algoritmaları ve kodun fonksiyonlara bölünmesi
  - Önce her şeyi `main` içinde yapan bir kabarcık sıralaması (bubble sort) kodu, sonra dizi girişini (`enterArray`) ve yazdırmayı (`printArray`) ayrı fonksiyonlara alan sürümü incelendi. Dizi boyutu `#define ARR_SIZE 8` ile verildi.
  - Parametre aktarımı henüz görülmediği için ortak dizi global değişken yapıldı.
  - Seçmeli sıralama (selection sort): her adımda kalan kısmın en küçük elemanı `findMinIndex` ile bulunur ve sıradaki göze yerleştirilir.
  - Karşılaştırma sayısı 8 elemanda iki algoritmada da 28'dir. Takas sayısı girdiye göre değişir (slayttaki girdide 16'ya 6). İkisi de $O(n^2)$'dir.
  - Döngü değişkenleri (`i`, `j`) de global yapılınca fonksiyonlar birbirinin değişkenini bozar ve sıralama yanlış çıkar.
- C'de karakter katarları (string)
  - C'de ayrı bir string türü yoktur; string, null karakteri (`'\0'`, sayısal değeri 0) ile biten karakter dizisidir.
  - `char str[] = "some text";` 10 baytlık dizi ayırır (9 karakter ve `'\0'`). `char str[10] = "yes";` ilk üç gözü doldurur; kalan gözler `'\0'` olur.
  - `char str[3] = "four";` ve `char str[4] = "four";` yanlıştır (kırmızı ile işaretli, ekrandan, 02:00:00).
  - Tırnak içindeki metin string sabitidir. `char *ptr = "more text";` işaretçiyi bu sabitin ilk harfine yönlendirir; sabitin harfleri değiştirilemez.
  - Atama örnekleri (ekrandan, 02:15:00): `array = "not OK";` derlenmez; `array[5] = 'A';` mantık hatasıdır; `ptr1[8] = 'r';` çalışma anında segment ihlaline yol açar; `*ptr2 = "not OK";` tür uyumsuzluğudur; `ptr2 = "OK";` çalışır.
  - Değiştirilebilir bir string için önce `malloc` ile yer ayrılır, sonra `strcpy` ile metin kopyalanır. Böylece `ptr1[8] = 'r';` çalışır ve çıktı `10 spacer` olur (ekrandan, 02:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- İşaretçinin türü gösterdiği verinin türüyle aynı olmalıdır.
  - Tür uyumu atamalarda da aranır: `j = *p;` doğrudur, `j = p;` ya da `j = &p;` yanlıştır.
- Notasyon çok önemlidir.
  - Parantezin, `*`'ın, `&`'nin ve `+`'nın yeri ya da hiç olmaması bambaşka anlamlara gelir.
- İşaretçiyle dolaşırken başlangıç adresini kaybetmemek gerekir.
  - `p++` yerine `p+i` ve `*(p+i)` kullanılırsa `p` hep dizinin başını göstermeye devam eder.
- Odaklı küçük fonksiyonlar yazmak hata bulmayı kolaylaştırır (parçala ve yönet).
  - Yanlış çıktıda hatanın hangi fonksiyonda olduğu daha kolay anlaşılır.
- Global değişkenden mümkün olduğunca kaçınmak gerekir.
  - Yerel değişkenler global yapılınca fonksiyonlar "birbirinin ayağına basar".
- String'in sonuna null karakteri koyun.
  - Fazladan bir null karakteri zarar vermez, koymamak ise birçok durumda sorun çıkarır.
- String sabiti değiştirilemez.
  - Değiştirilebilir string için bellek ayırıp (`malloc`) kopyalamak (`strcpy`) gerekir.

## Kısa Tekrar Notları

- `p = &i;` adres atar, `*p` o adresteki değeri verir.
- `p = ar;` ile `p = &ar[0];` aynıdır.
- `*(p+k)` = `ar[k]` = `p[k]`.
- `p++` bir sonraki elemanı gösterir; bayt hesabını derleyici yapar.
- Dizi adına atama yapılamaz, dizi adı artırılamaz (`ar = p;` ve `ar++;` geçersiz).
- Dizi kapasitesi sabittir. İlk değer listesi kısaysa kalan elemanlar 0 olur.
- 8 elemanlı dizide kabarcık ve seçmeli sıralama 28 karşılaştırma yapar; ikisi de $O(n^2)$.
- String = `'\0'` ile biten `char` dizisi.
- `char *p = "..."` string sabitini gösterir, harfleri değiştirilemez.
- `malloc` ile yer ayır, `strcpy` ile kopyala, sonra değiştir.

## Detaylı Açıklamalar

- **İşaretçi örneği.** `short i, j; short *p;` tanımından sonra derleyici her değişkene yer ayırır. Bellek tablosunda `i` 1200, `j` 1202, `p` 1204 adresinde varsayılır. `i = 123; j = 321;` değerleri yazar. `p = &i;` ile `p`'nin içeriği 1200 olur. `j = *p;` "1200 adresine git, oradaki değeri al" demektir ve `j` 123 olur. `i += 2; j += 3;` sonrasında `i` 125, `j` 126 olur, `p` hâlâ 1200'dür (ekrandan, 00:15:00). Kod gcc ile derlenip çalıştırıldı, çıktı tablodaki değerlerle aynıdır.
- **Diziye işaretçiyle erişim örneği.** `float ar[5] = {1.0,2.0,3.0,4.0,5.0}; float *p; p = ar;` sonrasında `ar[1] = *(p+3);` ikinci elemana dördüncü indisteki 4.0 değerini kopyalar. `p+3` adres (örnekte 1012), `*(p+3)` o adresteki değerdir. Yazdırılan dizi `1 4 3 4 5` olur. `p++` sonrasında `p` 1004 adresini, yani yeni değeri 4.0 olan `ar[1]`'i gösterir. Hoca hangi 4'ü gösterdiğini ayırt etmek için `p += 2;` kullandı; `p` 3.0'ı gösterdi (ekrandan, 00:45:00). Kod gcc ile derlenip çalıştırıldı, çıktı aynıdır.
- **Geçersiz komutların nedeni.** `ar = p;`: dizi adı değiştirilemeyen bir adrestir, ona işaretçi atanamaz. `&p = ar;`: `&p` işaretçinin kendi bellek gözüdür, bir adrese dizi atanamaz. `ar++;`: dizinin başlangıç adresi değiştirilemez. Derleyici `wrong type argument to increment` benzeri hata verir. Bir öğrencinin önerdiği "ilk elemanı bir artırmak" isteniyorsa doğru yazım `ar[0]++`'dır.
- **Adres tablosu.** `printf` ile `(%d)` biçiminde adres, `%.2f` ile değer yazdırıldı. Adresler 4'er bayt arttı. İşaretçi `p`'nin kendi adresi dizinin dışında başka bir yerdedir; yerini derleyici belirler, her çalıştırmada farklı olabilir. Adres yazdırırken `%.2f` kullanmak yanlış çıktı verdi, `%d` gerekiyordu.
- **Kabarcık sıralaması.** Dış döngü `i = 0 .. ARR_SIZE-2`, iç döngü `j = i+1 .. ARR_SIZE-1`'dir. `arr[i] > arr[j]` ise takas yapılır, her takastan sonra dizi yazdırılır. Fonksiyonlu sürüm aynı sonucu verir ve `count` ile 28 karşılaştırma sayılır. Hocanın girdisinde (5 3 4 6 8 1 7 2) 14, slayttaki girdide (6 5 3 1 8 7 2 4) 16 takas yapıldı; ikisi de gcc ile doğrulandı.
- **Seçmeli sıralama.** `findMinIndex(from)` dizinin `from` indisinden sonraki en küçük elemanın indisini döndürür; `main`'deki döngü bu elemanı `i` gözüyle takas eder. Görünüşte tek döngü vardır, ama fonksiyonun içinde ikinci döngü olduğu için toplam yine iç içe iki döngüdür. Karşılaştırma sayısı için `count` global yapıldı ve `findMinIndex` içinde artırıldı; sonuç 28 çıktı.
- **Karmaşıklık.** İki döngü de eleman sayısı $n$ ile orantılı döner. Toplam iş $n^2$ ile orantılıdır, yani $O(n^2)$. 8 elemanda 64 değil 28 karşılaştırma yapılır, ama eleman sayısı arttıkça iş yine karesiyle artar. Daha iyi algoritmalar $O(n \log n)$'dir; ayrıntısı algoritmalar dersindedir.
  - Ders sonrası not: Hoca katsayının "2/3 gibi" olduğunu söyledi; doğrusu $n(n-1)/2$ karşılaştırmadır (8 için $28/64 \approx 0{,}44$).
- **String atamaları.** `char *ptr1 = "10 spaces";` string sabitini gösterir. Okunup yazdırılabilir, ama `ptr1[8] = 'r';` çalışma anında hata verir (Dev-C++ önce uyarı verip ikinci denemede derliyor). `char *ptr2; ptr2 = "OK";` geçerlidir; `*ptr2 = "not OK";` bir baytlık yere string atamaya çalıştığı için tür uyumsuzluğudur. `printf("%s", ptr)` işaretçinin kendisini ister, başına `*` ya da `&` konmaz. Null karakteri görünce `printf` durur: `array[5] = 'A'` bellekte vardır ama `%s` ile yalnız `OK` yazılır.
- **Bellek ayırıp kopyalama.** `char *ptr1 = (char*) malloc(10);` 10 baytlık değiştirilebilir alan ayırır; `malloc` `void *` döndürdüğü için `char *`'a dönüştürülür. `strcpy(ptr1, "10 spaces");` metni bu alana kopyalar; artık `ptr1[8] = 'r';` geçerlidir ve `ptr1 :10 spacer` yazılır. Kod `stdlib.h` ve `string.h` eklenerek gcc ile derlenip çalıştırıldı.
  - Ders sonrası not: Hoca `strcpy`'nin `stdio.h`'te olduğunu söyledi; doğrusu `string.h`'tir, `malloc` da `stdlib.h`'te bildirilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
