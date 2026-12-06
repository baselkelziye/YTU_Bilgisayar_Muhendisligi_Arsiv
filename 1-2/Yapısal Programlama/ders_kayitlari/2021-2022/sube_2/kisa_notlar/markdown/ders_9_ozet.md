# Ders 9 Çalışma Özeti

## Genel Konular

- Yapılara (structure) neden ihtiyaç duyulur
  - Sıralı, şartlı ve tekrarlı yapılar ile diziler ve matrisler, farklı türden verileri bir arada tutmaya yetmez. Örneğin 1000 çalışanın adı, soyadı, numarası ve maaşı için ayrı ayrı diziler gerekir: `char names[1000][20], surnames[1000][20]; int IDs[1000]; float salaries[1000];` (ekrandan, 00:15:00).
  - Gerçek dünyadaki bir varlığı (öğrenci, çalışan, polinom) tek bir değişken türüyle modellemek soyutlamadır (abstraction). Hoca soyutlamayı harflerin bir sesi sembolize etmesi ve "hafta sonu" kavramı gibi günlük örneklerle anlattı.
  - Yapılar da temel (primitive) veri türlerinden kurulur; yapı, birleşik (kompozit) bir veri türüdür.
- Yapı tanımlama ve `typedef`
  - `struct` anahtar kelimesi, yapı adı ve süslü parantez içinde üye değişkenler (member) yazılır; tanım noktalı virgülle biter. Yapı genellikle `main`'den önce tanımlanır.
  - Değişken üretimi: `struct employee e1;`, işaretçi `struct employee *ep;`, dizi `struct employee e[1000];`.
  - `typedef struct { ... } EMPLOYEE;` ile `struct` kelimesi yazılmadan `EMPLOYEE e1;` ve `EMPLOYEE employees[1000];` yazılabilir (ekrandan, 00:25:00). Büyük harf, bunun bir yapı türü olduğunu gösteren bir gelenektir; `FILE *fp` da aynı mantıktadır.
  - Üç yazım: yalnız `struct ad {...};`, `typedef struct ad {...} AD;` (her iki biçimle değişken üretilebilir) ve `typedef struct {...} AD;` (yalnız `AD` ile üretilebilir).
- Polinom örneği ve alanlara erişim
  - İlk model: `typedef struct polinom1 { double katsayi; int derece; } POLINOM;` (ekrandan, 00:45:00). Üyeler bellekte yazıldıkları sırayla yerleşir; yapının adresi ilk üyenin adresiyle aynıdır.
  - Yapı değişkeninde alana nokta ile erişilir: `p1.derece = 0;`. `scanf` için alanın adresi verilir: `scanf("%d", &p1.derece);`.
  - İşaretçi önce bir yapıyı göstermelidir: `p2 = &p1;`. Sonra `p2->derece` ya da `(*p2).derece` yazılır. Nokta operatörü `*` operatöründen önceliklidir, bu yüzden parantez zorunludur.
  - `scanf` ile işaretçi üzerinden: `scanf("%d", &p2->derece);`. Ok operatörü yalnız işaretçiyle kullanılır; `&p1->katsayi` hatalıdır (ekrandan, 00:40:00).
- Polinom modelinin iyileştirilmesi ve iç içe yapılar
  - Tek katsayı ve tek dereceli yapı, $a_1x^n + a_2x^{n-1} + \dots + a_nx^0$ biçimindeki bir polinomu değil, yalnız tek bir terimi temsil eder.
  - Yeni model: `TERIM` (derece, katsayı) ve `POLINOM` (`TERIM *terimler; int terimsayisi;`) (ekrandan, 00:55:00). Terimler `malloc` ile açılır: `p1.terimler = (TERIM*) malloc(p1.terimsayisi*sizeof(TERIM));`.
  - Bir yapının içinde başka bir yapı (örneğin çalışan içinde tarih) bulunmasına iç içe yapı (nested structure) denir: `e1.enlisted.year = 2008;` (slayttaki değişken adı genel bir adla değiştirildi), işaretçiyle `e->enlisted.year`.
  - Terimlere erişim: `p1.terimler[i].katsayi`, işaretçiyle `p2->terimler[i].katsayi` ya da `(*p2).terimler[i].derece`. `terimler[i]` bir dizi elemanıdır, işaretçi değildir; ondan sonra yine nokta gelir.
- Polinomu yazdırma
  - Son terimden sonra fazladan `+` çıkmaması için döngü `terimsayisi-1`'e kadar gider, son terim döngü dışında yazılır.
  - Tersten yazdırmak için döngü `terimsayisi-1`'den başlar, `i>0` iken azalır; çıkışta `i=0` olan terim yazılır (ekrandan, 01:20:00).
- `const` ile işaretçi parametreler
  - `void f(int x, int *y)`: `x` değerle (kopya), `y` adresle gelir; `*y=0` çağıranı değiştirir. Çıktı `5 6` sonra `5 0`.
  - `const int *y`: gösterilen değer değiştirilemez (`*y=0` hata), işaretçi başka yeri gösterebilir (`y=&x` geçerli).
  - `int *const y`: işaretçi sabittir (`y=&x` hata), gösterilen değer değiştirilebilir (`*y=0` geçerli).
  - `const int *const y`: ikisi de değiştirilemez (ekrandan, 01:30:00 ve 01:40:00).
- Yapıların fonksiyonlara geçirilmesi
  - Varsayılan geçiş değerle (call by value) yapılır: yapının bütün alanları kopyalanır, fonksiyondaki yapının adresi farklıdır.
  - Yapıda işaretçi alan varsa (terim dizisi) yalnız adres kopyalanır; fonksiyonda `p1.terimler[0]` değiştirilirse çağırandaki dizi de değişir, ama `p1.terimsayisi` değişikliği yansımaz.
  - Adresle geçiş: `polinomYazv2(p2)` ya da `polinomOku(&p1)`; içeride `p->terimsayisi`, `p->terimler[i].katsayi` kullanılır (ekrandan, 01:55:00).
- Kendine başvuran yapı (self-referential structure) ve bağlı listeye giriş
  - `malloc` ile açılan dizi sabit boyutludur, büyütmek için `realloc` gerekir ve bellekte ardışık yer bulmak gerekir. Bağlı listede düğüm ekledikçe liste büyür.
  - Düğüm: veri + sonraki düğümün adresi: `typedef struct terim { int derece; double katsayi; struct terim *next; } TERIM;` (ekrandan, 02:05:00). Yapı kendi türünden değişken içeremez (tamamlanmamış tür), ama kendi türünden işaretçi içerebilir.
  - Terim sayısı her düğümde değil, ayrı bir polinom yapısında `head` işaretçisiyle birlikte tutulur. Son düğümün adresi (`last`) de tutulursa sona ekleme $n$ adım yerine doğrudan yapılır.
  - Elle kurulan liste ve `tmp` ile gezinme (ekrandan, 02:15:00). `next` bağları yanlış kurulursa sonsuz döngü ya da dairesel liste oluşur.
- Yapı ilklendirme
  - `TERIM t = {3, 4.0};` süslü parantezle, alan sırasına uygun değerlerle yapılır (ekrandan, 02:10:00). İçinde işaretçi alan varsa başka bir değişkenin adresi verilebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Yapılar ve dinamik bellek yönetimi dersin en önemli iki konusudur
  - Dönem projesi ve sonraki dönemdeki veri yapıları dersi büyük ölçüde yapılar ve bağlı listeler üzerine kuruludur.
- Erişim varyasyonlarının hepsine hakim olmak gerekir
  - `p1.alan`, `&p1.alan`, `p2->alan`, `(*p2).alan`, `&p2->alan` biçimlerinin hepsi farklı yerlerde gerekecektir.
  - `scanf` ile işaretçi üzerinden alan okurken de `&` yazılır; işaretçi olması önemli değildir, alanın adresi gerekir.
- Bir işaretçi kullanılmadan önce bir yeri göstermelidir
  - Bir yeri göstermeyen işaretçi üzerinden alana erişmek anlamsız değerler ya da hata verir.
- Büyük yapılarda call by value tercih edilmez
  - Hem bellekte fazladan yer tutar hem kopyalama maliyeti vardır. Adresle geçiş kullanılır; fonksiyonun değiştirmemesi gereken yerde `const` yazılır.
- Modelleme doğru yapılmalı
  - Değişkene verilen ad ile temsil ettiği şey uyuşmalıdır: tek terimli yapıya "polinom" demek yanlış bir modellemedir.

## Kısa Tekrar Notları

- `struct` farklı türden alanları tek bir değişken altında toplar; `typedef` ile `struct` kelimesi yazmadan kullanılır.
- Yapı değişkeni: `.`; yapı işaretçisi: `->` ya da `(*p).`.
- `scanf("%d", &p.alan)` ve `scanf("%d", &p->alan)`.
- `POLINOM *p2;` tek başına hiçbir yeri göstermez; önce `p2 = &p1;` ya da `malloc`.
- `(TERIM*) malloc(n*sizeof(TERIM))` ile n terimlik dinamik yapı dizisi açılır.
- `p.terimler[i].katsayi` ve `p->terimler[i].katsayi`.
- `const int *y`: değer sabit; `int *const y`: işaretçi sabit; `const int *const y`: ikisi de sabit.
- Yapı değerle geçirilince kopyalanır; içindeki işaretçi alan aynı diziyi gösterir.
- Kendine başvuran yapı: `struct terim *next;` alanı; bağlı listenin düğümü.
- Yapı ilklendirme: `TERIM t = {3, 4.0};`.

## Detaylı Açıklamalar

- **Yapının bellekteki görünümü.** Bir yapı değişkeni bellekte tek bir blok olarak ayrılır, üyeler tanım sırasıyla bu bloğa yerleşir. Hoca `&p1`, `p2`, `&p1.derece`, `&p2->katsayi` ve `&p1.katsayi` adreslerini `%p` ile yazdırdı: yapının adresi ile ilk üye olan `katsayi`'nin adresi aynıdır, `derece` ise 8 bayt ileridedir. Alanların boyutları farklı olabildiği için bir alandan diğerine işaretçi aritmetiğiyle gidilmez, alan adıyla erişilir.
  - Ders sonrası not: Hoca `int` (4 bayt) ve `double` (8 bayt) içeren yapı için toplam 12 bayt dedi. Derleyici hizalama (padding) ekler; bu yapı için `sizeof` 64 bit gcc'de 16 çıktı (ajan tarafından derlenip denendi).
  - Ders sonrası not: Hoca `typedef`'i "yazılan adın yerine türün kopyalanması" gibi anlattı. Metin yerine koyma `#define` önişlemcisinin işidir; `typedef` derleyicinin tanıdığı bir tür takma adı (alias) üretir. Kullanım açısından sonuç benzerdir.
- **Erişim örneği.** İlk dosyada `POLINOM p1; POLINOM *p2;` tanımlandı, `p1.derece=0; p1.katsayi=0;` ile ilk değer verildi, `printf("%2.2lf X ^ %d\n", p1.katsayi, p1.derece);` ile yazdırıldı. Ardından `scanf("%d",&p1.derece); scanf("%lf",&p1.katsayi);` ile okundu (`double` için `%lf`). `p2=&p1;` sonrası `p2->derece=33; (*p2).katsayi=7;` atamaları da aynı değişkeni değiştirdi (ekrandan, 00:40:00 ve 00:50:00). Bu örnek gcc ile derlenip çalıştırıldı.
- **Dinamik terim dizisi.** İkinci dosyada `POLINOM` içinde `TERIM *terimler` ve `int terimsayisi` tutuldu. Kullanıcıdan terim sayısı alınıp `p1.terimsayisi=N;` yazıldı, sonra `malloc` ile yer açıldı. Döngüde `p1.terimler[i].derece = i+1; p1.terimler[i].katsayi = rand() %5;` ile rastgele değer verildi (ekrandan, 01:50:00). Hoca önce `scanf`'i terim sayısı atamasından sonra yazınca çöp değer kullanıldığını gösterdi ve okumayı yukarı taşıdı.
  - Ders sonrası not: Ekrandaki derlemede `malloc` için "incompatible implicit declaration" uyarısı vardı; `#include <stdlib.h>` eklenmelidir. `srand(time(NULL))` için de `<time.h>` gerekir.
- **Öğrenci sorusu.** `malloc`'un başındaki `(TERIM*)` dönüşümünün nedeni soruldu. Hoca, `int` dizisi için `int*` kullanıldığı gibi terimleri tutan dizinin başlangıç adresinin de `TERIM*` türünde olması gerektiğini söyledi.
- **Değerle geçişte işaretçi alan.** `void polinomYaz(POLINOM p1)` içinde `p1.terimler[0].derece = p1.terimler[0].katsayi = 0;` yazıldı. Hoca önce değişikliğin yansımamasını bekledi, ama ikinci çağrıda ilk terim sıfır çıktı. Sonra fonksiyonda `p1.terimsayisi=28` yazıp dışarıda değişmediğini gösterdi: yapı kopyalanır, ama `terimler` alanında yalnız adres kopyalandığı için iki kopya aynı diziyi gösterir. Bu davranış gcc ile denendi ve doğrulandı.
  - Ders sonrası not: Hoca bu kopyalamaya "derin kopya (deep copy)" dedi. Yaygın terimle bu sığ kopyadır (shallow copy): işaretçinin kendisi kopyalanır, gösterdiği veri kopyalanmaz.
- **`const` örnekleri.** `main`'de `x=5, y=6` için `f(x,&y)` sonrası `5 0`, `x=y=7` ve `f2(x,&y)` sonrası `7 0` yazdırıldı (ekrandan, 01:40:00; çıktı gcc ile doğrulandı). Derleyici `const int *y`'de `*y=0` için "assignment of read-only location", `int *const y`'de `y=&x` için "assignment of read-only parameter" hatası verir.
- **Bağlı liste ön izlemesi.** Elle kurulan listede `thead=&t3; t3.next=&t2; t2.next=&t1; t1.next=NULL;` ile `while(tmp!=NULL){ ... tmp = tmp->next; }` döngüsü `3 3`, `2 2`, `1 1` yazar (ekrandan, 02:15:00; gcc ile doğrulandı). Hoca bağları `t1 → t2 → t3` yönünde yeniden kurarken eski `t3.next=&t2` kaldığı için sonsuz döngü oluştuğunu, `t3.next=&t1` ile dairesel liste elde edildiğini gösterdi. Bağlı listenin ekleme ve silme fonksiyonları sonraki konuya bırakıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
