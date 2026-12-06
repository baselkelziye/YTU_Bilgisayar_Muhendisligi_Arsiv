# Ders 12 Çalışma Özeti

## Genel Konular

- Bağlı liste ve fonksiyon işaretçisi uygulaması (tekrar)
  - Önceki derste yazılan çalışan (employee) örneği, global `head` kullanmadan ve bir fonksiyon işaretçisiyle yeniden yazıldı (ekrandan, 00:20:00).
  - Düğüm yapısı: `name[20]`, `surname[20]`, `id[12]` ve `struct Employee *next` alanları; `typedef` ile `EMPLOYEE` adı verildi.
  - `head`'i değiştirebilen fonksiyonlar (`addRecord`, `removeRecord`) `EMPLOYEE **head` alır; yalnız yazdıran `printRecords` tek işaretçi (`EMPLOYEE *head`) alır, çünkü listeyi değiştirmez.
  - `printRecords(EMPLOYEE *head, void (*fptr)(EMPLOYEE*))` her düğüm için kendisine verilen fonksiyonu çağırır. `printNameFirst` önce adı, `printIDFirst` önce kimlik numarasını yazar.
  - Menü: `1-Add`, `2-Remove`, `3-Exit`; `while(option!=3)` ve `switch` ile kurulur.
- Başa ekleme (`addRecord`)
  - Yeni düğüm `malloc` ile açılır; `NULL` dönerse fonksiyon `-1` döndürür (dönüş değerinin `int` olmasının nedeni bu kontrol).
  - Ekleme sırası: `tmp->next = *head;` sonra `*head = tmp;` (ekrandan, 00:30:00).
  - Dizi alanları (`name`, `surname`, `id`) `scanf` ile okunurken `&` gerekmez; dizi adı zaten adrestir.
- Kimlik numarasına göre silme (`removeRecord`)
  - Liste `tmp` ile gezilir, bir önceki düğüm `prev` ile tutulur; `prev` başta `NULL`'dır çünkü `head`'in öncesi yoktur (ekrandan, 00:35:00).
  - Stringler `==` ile karşılaştırılmaz, `strcmp(tmp->id, id)==0` kullanılır.
  - `prev==NULL` ise silinen ilk düğümdür: `*head = tmp->next`. Değilse `prev->next = tmp->next`. Sonra düğüm `free` edilir.
  - Döngü koşulu: `tmp!=NULL && !found`; `found` bayrağı döndürülerek kaydın bulunup bulunmadığı bildirilebilir.
- Yapı hizalama (structure alignment)
  - `struct { char mem1; short mem2; char mem3; }` hizalama kısıtı yoksa 4 baytta saklanır; `char`'dan büyük nesnelerin çift adreste olması gerekiyorsa `mem1` ile `mem2` arasında ve `mem3`'ten sonra 1 baytlık boşluk (hole) oluşur (ekrandan, 00:40:00).
  - Aynı türdeki alanları art arda yazmak boşlukları azaltabilir.
- Bit alanları (bit fields)
  - Tanım: `tür ad : bit_sayısı;` Genellikle `int`, `unsigned int`, `signed int` kullanılır; negatif değer olmayacaksa `unsigned` tercih edilir.
  - Bit alanının adresi alınamaz (`&d1.d` derleme hatası: "cannot take address of bit-field"); bit alanlarından dizi tanımlanamaz.
  - Değer önce geçici bir değişkene okunur, kontrol edilir, sonra bit alanına atanır. Aralık kontrolü programcının işidir.
  - Bit sayısı türün uzunluğunu geçemez. Bir alan sınırı aşıyorsa derleyiciye göre yeni bellek alanı açılabilir; örneğin `int a:10; int b:10;` için 16 bitlik ikinci alan (ekrandan, 00:45:00).
  - Derste yazılan örnek: `unsigned int d, m, y;` 12 bayt; `unsigned int d:5; m:4; y:11;` (20 bit) `sizeof` ile 4 bayt çıktı (ekrandan, 00:50:00).
- Yapıların kopyalanması
  - Sıralamada yapı elemanlarının yer değiştirmesi için her alanı ayrı ayrı takas etmek yerine tek bir geçici yapı değişkeni (`temp`) ve `=` operatörü kullanılır.
  - `=` ile atama içeriği yeni yere birebir kopyalar; kopyadan sonra orijinalde yapılan değişiklik kopyaya yansımaz, adresler farklıdır (ekrandan, 01:05:00).
  - İkinci yol `memcpy(hedef, kaynak, sizeof(...))`; üçüncü yol alanları tek tek kopyalamak (string alanlar için `strcpy`), az tercih edilir.
  - Yapıda işaretçi alan varsa `=` ve `memcpy` yalnız adresi kopyalar; buna dikkat edilmelidir.
- İç içe yapılar
  - Bir yapı türü (`TARIH`) başka bir yapının içinde alan olarak kullanılabilir (ekrandan, 01:10:00).
  - İsimsiz bir yapı doğrudan başka yapının içinde tanımlanırsa değişken adı yazılmalıdır ve o tür başka yerde kullanılamaz.
- Birlikler (union)
  - Birliğin bütün üyeleri aynı bellek bölgesini paylaşır; boyutu en büyük üyenin boyutudur.
  - Slayt örneği: `struct {char c1, c2;} s; long j; float x;` 4 bayt; `example.j = 5;` atanınca iki karakterin üzerine yazılır (ekrandan, 01:15:00).
  - Derste yazılan örnekte `char` çiftli yapı, `int x` ve `double y` içeren birliğin boyutu 8 bayt çıktı (ekrandan, 02:15:00).
  - Kullanım örneği: T.C. vatandaşı ise doğum yeri, değilse uyruk tutulur; ikisi için ayrı yer ayırmak israftır, bir bitlik bayrak ve birlik kullanılır (ekrandan, 01:45:00).
- Karakterler ve stringler
  - String, sonunda otomatik `'\0'` bulunan karakter dizisidir; `%s` ilk karakterden `'\0'`'a kadar yazar.
  - `<ctype.h>`: `isdigit`, `isalpha`, `isalnum`, `isxdigit`, `islower`, `isupper`, `tolower`, `toupper`, `isspace`, `iscntrl`, `ispunct`, `isprint`, `isgraph`.
  - `<stdlib.h>` dönüşümleri: `atof`, `atoi`, `atol`, `strtod`, `strtol`, `strtoul`.
  - `<stdio.h>`: `getchar` (int döndürür), `gets` (satır sonuna kadar okur, boşluklu stringler için), `putchar`, `puts`, `sprintf`, `sscanf` (ekrandan, 01:50:00).
  - `sprintf` bir stringe biçimli yazar, `sscanf` bir stringi değişkenlere ayrıştırır; dosyadan satır okuyup `sscanf` ile parçalamak proje için yararlıdır (ekrandan, 01:55:00).
  - `<string.h>`: `strcpy`, `strncpy`, `strcat`, `strncat`, `strcmp`, `strncmp`, arama fonksiyonları, `strtok`, `memcpy`, `memmove`, `memcmp`, `memset`, `strerror`, `strlen` (ekrandan, 02:00:00).
- Biçimli giriş/çıkış
  - Dönüşüm belirteçleri: `%o`, `%x`, `%e`, `%f`, `%g`, `%c`, `%s`, `%p`, `%n`, `%%`.
  - Alan genişliği ve hassasiyet: `%.3f`, `%5.3f`, `*` ile genişlik; negatif genişlik sola, pozitif sağa hizalar (ekrandan, 02:05:00).
  - `#` bayrağı: `%#x` ile `0x` önekiyle onaltılık yazdırma.
  - `scanf` kümeleri: `%[^aeiou]` kümedeki bir karakter görülene kadar okur; `%[^\n]` boşluklarla birlikte satırı okur.
  - `%*c` bir karakteri okuyup atar: `scanf("%d%*c%d", &x, &y)` ayıracın ne olduğuna bakmadan iki sayıyı alır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Derleme sık yapılmalı
  - Kod yazarken arada derleyip sözdizimi hatalarını erken görmek gerekir; iş sonunda hataları bulmak zorlaşır.
- `head`'in değişip değişmeyeceği parametre türünü belirler
  - Ekleme ve silme `head`'i değiştirebileceği için çift işaretçi; yazdırma değiştirmediği için tek işaretçi yeterlidir.
- Stringlerde `==` kullanılmaz
  - `==` yalnız adresleri karşılaştırır; içerik karşılaştırması için `strcmp` kullanılır.
- Bit alanlarının iki kısıtı
  - Adresleri alınamaz ve dizileri tanımlanamaz; okuma geçici değişkenle yapılır.
- Yapı kopyalarken işaretçi alanlara dikkat
  - `=` ya da `memcpy` işaretçinin gösterdiği veriyi değil adresi kopyalar.
- `strtok` çok kullanışlıdır
  - Stringi verilen ayırıcıya göre (boşluk, virgül) parçalara ayırır.

## Kısa Tekrar Notları

- Başa ekleme: `tmp->next = *head; *head = tmp;`
- Silme: `prev==NULL` ise `*head = tmp->next`, değilse `prev->next = tmp->next`; sonra `free(tmp)`.
- Fonksiyon işaretçisi parametresi: `void (*fptr)(EMPLOYEE*)`; çağrı `fptr(tmp)`.
- Hizalama boşluk doğurabilir; `sizeof` alanların toplamından büyük olabilir.
- Bit alanı: `unsigned int d:5;`; adres yok, dizi yok, aralık kontrolü programcıda.
- `n` bitlik `unsigned` alan $0$ ile $2^n-1$ arasını tutar.
- Birlik boyutu en büyük üyenin boyutudur; son yazılan üye geçerlidir.
- Yapı takası: `temp = a; a = b; b = temp;`
- `sprintf` stringe yazar, `sscanf` stringten okur; `sscanf`'te sayısal değişkenlerin adresleri verilmelidir.
- `%[^\n]` satırı boşluklarla okur, `%*c` bir karakteri atlar.
- `%#x` onaltılık öneki ekler; `%-10s` sola hizalar.

## Detaylı Açıklamalar

- Bağlı liste uygulaması
  - Hoca, global `head` yerine `main` içinde `EMPLOYEE *head=NULL;` tanımladı ve adresini ekleme ve silme fonksiyonlarına gönderdi. Yazdırma fonksiyonu, hangi sırada yazdırılacağını bir fonksiyon işaretçisiyle aldı: ekleme sonrası `printNameFirst`, silme sonrası `printIDFirst` çağrıldı. Böylece aynı gezinme kodu farklı biçimlerde yazdırma için kullanıldı (ad-soyad-kimlik sırası altı farklı biçimde düzenlenebilir).
  - Test: üç kayıt eklenince (a b c, x y z, m n p) liste başa eklendiği için ters sırada görünür; `z` kimlikli kayıt silinince ortadaki düğüm çıkar ve liste kimlik önce olmak üzere `p m n`, `c a b` diye yazılır. Kod (ekranda görülen kısımlar, silme fonksiyonunun sonu anlatıma göre tamamlanarak) `gcc -Wall` ile derlendi ve aynı girdiyle aynı sonuç elde edildi.
  - Hoca ekranı temizlemek için `system` ile işletim sistemine komut gönderilebileceğini (Windows ve Unix'te farklı komutlar) söyledi, ancak denemede çıktıyı sildiği için kapattı.
  - Çalışma sorusu olarak bağlı listede iki düğümün takasının, `next` bağlantıları da düzeltilmeden yapılamayacağı verildi.
- Bit alanları ve tarih örneği
  - Gün 5 bit, ay 4 bit, yıl 11 bit ile saklanabilir. Hoca okunan değerleri `int day, month, year` geçici değişkenlerine aldı; `day>=1 && day<=31` ve `month>=1 && month<=12` kontrollerinden geçenleri bit alanlarına atadı. 8 14 2009 girişinde ay 14 kontrolü geçemedi ve atanmadı; ekranda 0 görüldü.
  - Ders sonrası not: Hoca 4 baytlık sonucu "16 bitlik yer ayırdı" diye yorumladı; 4 bayt 32 bittir. 20 bitlik alanların hepsi tek bir 32 bitlik `unsigned int` biriminin içine sığdığı için boyut 4 bayttır (gcc ile de 4 çıktı).
  - Ders sonrası not: Hoca 5 bitle "işaretli" sayının 0-31 arasını tuttuğunu söyledi; 0-31 aralığı işaretsiz (`unsigned`) 5 bitlik alanındır. İşaretli 5 bit büyük olasılıkla -16 ile 15 arasını tutar.
  - Ders sonrası not: Atama yapılmayan bit alanının 0 görünmesi değişken başlatılmadığında garanti değildir; yerel değişken büyük olasılıkla rastgele değer taşıyabilir.
  - Ders sonrası not: Slayttaki `PERSONALSTAT` örneğindeki `unsigned int month : 3;` en çok 7'yi tutar, 12 ay için büyük olasılıkla 4 bit gerekir.
- Yapı kopyalama örnekleri
  - Kriket oyuncusu örneğinde oyuncular takım adına göre kabarcık sıralamasıyla sıralanırken `temp = player[j]; player[j] = player[j+1]; player[j+1] = temp;` biçiminde tek bir geçici yapıyla takas yapıldı. Ortalama alanına harf girildiğinde anlamsız değerler görüldü (ekrandan, 01:00:00).
  - Öğrenci kaydı örneğinde `record2 = record1;` sonrası `record1`'in adının ikinci karakteri değiştirildi; `record1` "RXju" olurken `record2` "Raju" kaldı. `memcpy` ile kopyalanan kayıtta da değişiklik sonrası içerik görüldü (ekrandan, 01:05:00).
  - Ders sonrası not: Hoca `memcpy`'nin `stdlib` içinde olduğunu söyledi; `memcpy` `<string.h>` başlığında bildirilir.
- Birlik örneği
  - `union u { struct {char a, b;} c; int x; double y; }` için çıktılar: `Sizeof(u)=8`; `a` ve `b` yazılınca `x` olarak okunan değer 25185 (iki baytın birleşimi, `0x6261`); `x=5` sonrası karakterler bozuldu; `y=4.4` sonrası `x` anlamsız (-1717986918) oldu, yalnız `y` doğru okundu (ekrandan, 02:15:00). Aynı değerler gcc ile doğrulandı.
- `sprintf` ve `sscanf`
  - `sprintf(name, "%d %d %c abc %s %lf", 3, x, 'A', "deneme", element.y);` ile `3 5 A abc deneme 4.400000` stringi üretildi (ekrandan, 01:55:00 ve 02:15:00).
  - `sscanf(name, "%d %d %c %s %s %lf", &x, &y, &c, s, s1, &yy);` ile aynı string geri ayrıştırıldı. İlk denemede adresler verilmediği için segmentasyon hatası alındı. String değişkenlerde `&` gerekmez.
- `scanf` ile ayıraç atlama
  - `scanf("%d-%d", &x, &y)` girişte `-` yerine başka bir karakter (örneğin `*`) olursa ikinci sayıyı alamaz. `scanf("%d%*c%d", &x, &y)` ayıraç ne olursa olsun bir karakteri atıp iki sayıyı da alır. gcc ile `6*8` girdisinde ilk biçim yalnız 6'yı, ikinci biçim 6 ve 8'i aldı.
  - Ders sonrası not: Hoca `%#x` örneğinde 1024'ün onaltılık karşılığını önce 100 sanıp sonra 256 ile düzeltti; 256 = `0x100`, 1024 = `0x400`.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
