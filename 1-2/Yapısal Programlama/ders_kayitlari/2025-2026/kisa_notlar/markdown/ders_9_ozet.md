# Ders 9 Çalışma Özeti

## Genel Konular

- Programı parçalara bölme (splitting a program)
  - Bütün kodu tek bir `.c` dosyasına yazmak yeniden kullanılabilirliği azaltır. Büyük projelerde ortak işler (dizi işlemleri, matris işlemleri, karmaşık sayılar, dosya işlemleri) ayrı kütüphane dosyalarına konur ve ana programdan çağrılır.
  - Fonksiyon prototipleri `.h` (header) dosyasına, gerçeklemeleri (implementasyon) aynı adlı `.c` dosyasına yazılır. `#include <stdio.h>` yazıp `printf` çağırmak da aynı mantıktır: önceden yazılmış bir kod bir header üzerinden çağrılır.
  - Ortak sabitler (ör. `pi`) ve birden çok dosyada kullanılan `struct` tanımları da tek bir header dosyasına yazılır. Böylece değer değiştirileceği zaman yüzlerce dosyada ayrı ayrı değişiklik yapılmaz, farklı dosyalarda farklı değerler kalıp programın yanlış davranması önlenir.
  - Slayttaki hatırlatma: global değişkeni yalnız bir dosya tanımlamalı (`int globalvar;`), diğer dosyalar header içinde `extern int globalvar;` ile bildirmelidir. Tanım (definition) değişkeni oluşturur, bildirim (declaration) değişkenin başka bir yerde tanımlandığını söyler; her tanım aynı zamanda bir bildirimdir (ekrandan, 00:15:00).
- Koşullu derleme ile header koruması
  - Header dosyası `#ifndef ETIKET`, `#define ETIKET`, prototipler, `#endif` kalıbıyla yazılır. Etiket bir makro olduğu için genellikle büyük harfle yazılır (ör. `MYMATH_H`).
  - Bu yapı aynı header'ın iki kez işlenmesini önler. Örnek: iki ayrı modülün (slaytta "green" ve "blue") ortak bir header'ı kullanması.
  - Standart kütüphane header'ı `< >` ile (derleyicinin kurulu olduğu yerde aranır), kendi header'ımız `" "` ile (proje klasöründe aranır) eklenir.
- Komut satırında çok dosyalı derleme
  - Derleme adımları: kaynak dosya, derleme (compile), bağlama (link), çalıştırılabilir dosya (ekrandan, 01:35:00).
  - Dev-C++ tek dosyada "Compiling single file" der; proje oluşturulunca "Compiling project" der ve arka planda bir Makefile üretir.
  - `gcc -c mymath.c` ile `mymath.o` nesne (object) dosyası üretilir; `-o` ile başka bir ad verilebilir. Her `.c` dosyası ayrı ayrı `-c` ile derlenir, sonra `gcc main.o mydizi.o mymath.o -o myprogram.exe` ile bağlanır (ekrandan, 00:50:00).
  - `gcc` komut satırında tanınmıyorsa Dev-C++'ın MinGW `bin` klasörü ortam değişkenlerindeki (environment variables) `Path` listesine eklenir; komut penceresi kapatılıp açılınca tanınır (ekrandan, 00:35:00).
  - Her küçük değişiklikte bütün derleme komutlarını yeniden yazmak gerekir; bu yüzden make aracına ihtiyaç vardır.
- Örnek kütüphaneler: mymath ve mydizi
  - `mymath`: `faktoriyel(int n)` ve `power(int x, int n)` (ekrandan, 00:25:00).
  - `mydizi`: `toplam(int dizi[], int n)` ve `max(int dizi[], int n)` (ekrandan, 00:40:00).
  - Derlemede çıkan hatalar: `'i' undeclared` (döngü değişkeni tanımlanmamış) ve `expected declaration or statement at end of input` (kapanmamış parantez) (ekrandan, 00:45:00).
  - Program çıktısı: `5!=120`, `Dizi Toplam = 15`, `Dizi Max = 5` (ekrandan, 00:50:00).
- Stub (koçan) fikri
  - Bir fonksiyonun doğru çağrılıp çağrılmadığını test etmek için içi yazılmadan sabit bir değer döndürülebilir (derste `r = 258;`). 258 dönüyorsa fonksiyona erişim doğrudur; asıl kod sonra yazılır (ekrandan, 00:25:00).
- Make ve Makefile
  - `make` bir inşa (build) aracıdır. Makefile hedefleri, bağımlılıkları ve komutları tanımlayan bir metin dosyasıdır; `hedef: bağımlılıklar` satırının altına komutlar yazılır.
  - Dosya yukarıdan aşağı okunur ama referanslıdır: ilk hedef (`program`) bağımlı olduğu `.o` hedeflerine gider, onları üretir, sonra bağlama komutunu çalıştırır.
  - Windows'ta Dev-C++ ile gelen araç `mingw32-make` adıyla çalışır: `mingw32-make -f makefile.win` (ekrandan, 00:55:00).
  - Komut satırları sekme (TAB) ile başlamalıdır; boşlukla başlarsa `missing separator. Stop.` hatası alınır (ekrandan, 00:55:00).
  - make dosyaların değiştirilme zamanlarını kontrol eder; yalnız değişen dosyaya bağlı hedefleri yeniden derler (bağımlılık grafiği, dependency graph) (ekrandan, 01:15:00).
  - Makrolar: `OBJ = main.o salute.o` gibi bir tanım yapılıp `$(OBJ)` ile kullanılır. `CC`, `CFLAGS` gibi özel değişkenler derleyiciyi ve derleme seçeneklerini (ör. optimizasyon, `-g3`) belirtir. `clean` hedefi eski nesne ve çalıştırılabilir dosyaları siler (ekrandan, 01:00:00).
  - Dev-C++'ın ürettiği `Makefile.win` aynı mantıkla, MinGW kütüphane ve include yollarını da ekleyerek yazılmıştır. Daha güncel bir araç olarak CMake anıldı.
- Statik ve dinamik kütüphaneler
  - Statik kütüphane: birden çok nesne dosyası bağlama zamanında (link time) programa gömülür. Program kütüphane kurulu olmayan aynı işletim sistemli bir bilgisayarda da çalışır; ama dosya büyür (derste kaynaklar toplam yaklaşık 3 KB iken çalıştırılabilir dosya 126 KB) ve kütüphane güncellenirse yeniden derleme gerekir.
  - Dinamik kütüphane: çalışma zamanında (run time) yüklenir; yalnız ihtiyaç duyulan rutin bağlanır. Windows'ta DLL, Linux'ta `.so` uzantılıdır.
- Derleyici optimizasyonu
  - Optimizasyon seviyeleri seçilebilir. Örnek: 1'den sabit bir $n$'e kadar toplayan döngü, derleyici tarafından doğrudan $\frac{n(n+1)}{2}$ sonucuyla değiştirilebilir. Değerler kullanıcıdan alınıyorsa bu yapılamaz.
- Standart kütüphaneler ve rasyonel sayı kütüphanesi örneği
  - `stdio.h`, `stdlib.h`, `string.h`, `math.h`, `time.h`, `assert.h`, `stdint.h` ve içerikleri tablo halinde gösterildi (ekrandan, 01:25:00).
  - Rasyonel sayı kütüphanesi: pay ve payda `long` olarak tutulan bir `struct`; oluşturma, double'dan dönüşüm, dört işlem, negatif, mutlak değer, ters alma, karşılaştırma, yazdırma fonksiyonları. Sadeleştirme Öklid algoritmasıyla EBOB bulunarak yapılır (ekrandan, 01:30:00).
  - `static` fonksiyon yalnız tanımlandığı `.c` dosyasından erişilebilir; kütüphanenin iç yardımcıları (`ebob`, `sadele`) dışarıya kapatılır.
  - `assert` ile test: dönen değer beklenene eşit değilse program mesaj verir.
- Void işaretçi (void pointer)
  - Her türden adresi tutabilen genel işaretçidir. Değere erişmek için önce uygun türe dönüştürülür (cast), sonra dereferans edilir: `*(int*)ptr = 10;` (ekrandan, 01:35:00).
  - Dönüştürme (cast) operatörü dereferans operatöründen önce uygulanır.
- C'de jenerik fonksiyonlar
  - `swap_int`, `swap_short`, `swap_string` gibi içi aynı, yalnız türü farklı fonksiyonlar yazmak yerine tek bir jenerik `swap` yazılır: parametreler `void *`, ayrıca kaç bayt değiştirileceği (`nbytes`) gönderilir (ekrandan, 01:40:00).
  - `void *` dereferans edilemediği için `=` ile kopyalama yapılamaz; `memcpy` (ya da `memmove`) ile bayt bayt kopyalanır. Geçici alan `char` dizisidir, çünkü C'de 1 baytlık tür `char`'dır.
  - `swap_ends`: dizinin ilk ve son elemanını değiştirir. Jenerik halde eleman boyutu ayrı parametre olarak gelir ve son elemanın adresi `char *` üzerinden bayt aritmetiğiyle hesaplanır (ekrandan, 01:45:00 ve 01:50:00).
  - Jenerik kabarcık sıralama (bubble sort): komşu elemanlar jenerik swap ile değiştirilir; karşılaştırma için bir karşılaştırma fonksiyonu işaretçisi verilir. Dizgi karşılaştırmasında argüman `char **`'a dönüştürülüp `strcmp` çağrılır (ekrandan, 01:55:00).
- Çok iş parçacıklı programlama (multi-thread)
  - Şimdiye kadarki programlar tek yürütme akışlıydı (single thread). Birbirinden bağımsız işler (ör. iki dizinin eleman eleman toplanması, matris çarpımı) paralel yürütülebilir; kümülatif toplam gibi bir önceki sonuca bağlı işler doğrudan paralelleştirilemez.
  - Gerçek paralellik: birden fazla çekirdek, aynı anda farklı işler. Eşzamanlılık (concurrency, sanal paralellik): tek çekirdek, işler küçük zaman dilimleriyle (time slice) sırayla; bir iş G/Ç (I/O) yaparken işlemci diğerine verilir.
  - POSIX thread (`pthread.h`): `pthread_t`, `pthread_create(&id, NULL, &fonksiyon, NULL)`, thread fonksiyonu `void *` alır ve `void *` döndürür (ekrandan, 02:05:00).
  - `pthread_self`, `pthread_equal`, `pthread_exit(&deger)`, `pthread_join` ile thread'in bitmesini bekleme (ekrandan, 02:15:00 ve 02:20:00).
  - Sırayı işletim sisteminin zamanlayıcısı (planlayıcı) belirler; çıktıdaki thread sırası çalıştırmadan çalıştırmaya değişebilir.
  - Görev yöneticisinde (Task Manager) çok thread'li programın 2, tek thread'li programın 1 thread kullandığı gösterildi.
  - Son örnek: iki dizinin toplamını 5 işçi thread ve bir yazdırıcı thread ile parçalara bölerek yapan, `pthread_mutex_lock`/`unlock` kullanan bir program (ekrandan, 02:30:00).
  - Darboğaz genellikle işlemci değil, bellek ve disktir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Makefile'da komut satırları sekme ile başlar
  - Hoca kendi yazdığı Makefile'da `missing separator` hatası aldı; sebebi satırların boşlukla başlamasıydı. Slaytta da "boşluk değil, tab" uyarısı var.
- Derleme sırası ve bağımlılık
  - Bağımlı olunan kütüphane dosyası önce derlenir, sonra ana program, en son nesne dosyaları bağlanır. Bu bağımlılıkları elle takip etmek zor olduğu için make kullanılır.
- Header koruması
  - `#ifndef`/`#define`/`#endif` kalıbı, ortak header'ın birden fazla kez işlenmesini engeller.
- Void işaretçide önce dönüştürme
  - Void işaretçi doğrudan dereferans edilemez; önce türe dönüştürülür. Jenerik kodda kopyalama `=` ile değil `memcpy` ile yapılır.
- `sleep` yerine `pthread_join`
  - `sleep(5)` ana programı sabit süre bekletir; thread daha uzun sürerse ana program önce biter. `pthread_join` thread bitene kadar kesin bekler, daha sağlıklıdır.

## Kısa Tekrar Notları

- Prototipler `.h`'ye, gövdeler `.c`'ye; ikisi aynı adla eşlenir.
- Header: `#ifndef X_H` / `#define X_H` / ... / `#endif`.
- `#include <...>` sistem yolunda, `#include "..."` proje klasöründe arar.
- `gcc -c dosya.c` nesne dosyası üretir; `gcc a.o b.o -o prog` bağlar.
- Makefile: `hedef: bağımlılıklar` + TAB ile başlayan komut. `mingw32-make -f makefile.win`.
- make yalnız değişen dosyalara bağlı hedefleri yeniden derler.
- Makro: `OBJ = ...`, kullanım `$(OBJ)`.
- Statik kütüphane: programa gömülür, büyük dosya, bağımsız çalışır. Dinamik: çalışma zamanında yüklenir (DLL, `.so`).
- `static` fonksiyon yalnız kendi dosyasından erişilebilir.
- `*(int*)ptr`: önce cast, sonra dereferans.
- Jenerik swap: `void *` + bayt sayısı + `memcpy`.
- Gerçek paralellik çok çekirdek; concurrency tek çekirdekte zaman dilimleri.
- `pthread_create`, `pthread_exit`, `pthread_join`; thread fonksiyonu `void *f(void *)`.

## Detaylı Açıklamalar

- Çok dosyalı proje örneği
  - Derste önce Dev-C++ ile `main.c`, `salut.c` ve `salut.h` dosyalarından oluşan bir proje kuruldu; derleme sonunda `main.o` ve `salut.o` üretilip `Proje1.exe` olarak bağlandı. Ardından Notepad++ ile `mymath.h/.c`, `mydizi.h/.c` ve `main.c` yazıldı. Header dosyası şu kalıptaydı:

    ```c
    #ifndef MYMATH_H
    #define MYMATH_H
    int faktoriyel(int n);
    int power(int x, int n);
    #endif
    ```

  - Derste ekranda görülen faktöriyel fonksiyonu (ekrandan, 00:25:00):

    ```c
    int faktoriyel(int n){
        int r=1;
        int i;
        for(i=1;i<=n;i++){
            r = r * i;
        }
        r = 258;   /* stub denemesi: erişimi test etmek için */
        return r;
    }
    ```

    `r = 258;` satırı yalnız stub fikrini göstermek için yazıldı; asıl çalıştırmada faktöriyel 120 sonucunu verdi.
  - `mydizi.c` içindeki `max` fonksiyonu, en büyük elemanı dizinin ilk elemanıyla başlatır ve döngüyü 1'den başlatır. Derste `int i;` unutulduğu için `'i' undeclared` hatası alındı.
  - Komut satırında derleme ve bağlama (ekrandan, 00:50:00):

    ```text
    gcc -c mymath.c
    gcc -c mydizi.c
    gcc -c main.c
    gcc main.o mydizi.o mymath.o -o myprogram.exe
    myprogram
    5!=120
    Dizi Toplam = 15
    Dizi Max = 5
    ```

- Derste yazılan Makefile (ekrandan, 00:55:00)

    ```text
    program: main.o mydizi.o mymath.o
    	gcc main.o mydizi.o mymath.o -o myprogram2.exe

    main.o:
    	gcc -c main.c

    mydizi.o:
    	gcc -c mydizi.c

    mymath.o:
    	gcc -c mymath.c
    ```

  - Hoca önce `.o` hedeflerinin yanına `.c` ve `.h` bağımlılıklarını yazdı, sonra bunları sildi; aynı klasörde oldukları için örnek yine çalıştı. Slayttaki örnekte bağımlılıklar yazılıdır (`main.o: data.h io.h main.c` gibi); make'in değişiklik takibi bu bağımlılıklara dayanır.
  - Bu Makefile ile `mymath.c`, `mydizi.c`, `main.c` (`#include "mymath.h"` ve `#include "mydizi.h"` ile) ajan tarafından gcc ile derlenip çalıştırıldı; çıktı yukarıdakiyle aynıdır (`5!=120`, `Dizi Toplam = 15`, `Dizi Max = 5`). <!-- BELİRSİZ: main.c'deki dizinin elemanları karelerde görünmüyor; denemede toplamı 15, en büyüğü 5 olan {1, 2, 3, 4, 5} kullanıldı. -->
- Void işaretçi örneği (ekrandan, 01:35:00)

    ```c
    #include<stdio.h>
    int main(){
        int i;
        float f;
        char c;
        void *ptr;
        ptr=&i;
        *(int*)ptr=10;
        printf("Integer value:%d",i);
        ptr=&f;
        *(float*)ptr=11.5;
        printf("\nfloat value:%f",f);
        ptr=&c;
        *(char*)ptr='s';
        printf("\nchar value:%c",c);
        printf("----%c",*(char*)ptr);
    }
    ```

  - Ajan gcc ile derleyip çalıştırdı: `Integer value:10`, `float value:11.500000`, `char value:s----s`.
  - `*(int*)ptr=10;` satırında üç operatör vardır: önce cast, sonra dereferans, en son atama.
- Jenerik swap
  - Slayttaki sözde kod: `void swap(void *data1ptr, void *data2ptr)` içinde "data1'in kopyasını geçici alana al, data2'yi data1'in yerine kopyala, geçici alandakini data2'nin yerine kopyala" (ekrandan, 01:40:00). Tür bilinmediği için boyut da bilinmez; bu yüzden üçüncü parametre olarak bayt sayısı eklenir ve kopyalama `memcpy` ile yapılır.
  - Bir öğrenci geçici alanın sabit boyutlu olmaması gerektiğini sordu; hoca geçici alanın `malloc` ile de ayrılabileceğini söyledi.
  - Aşağıdaki kod slayttaki mantığa göre ajan tarafından yazılıp test edildi (derste tam hali karelerde görünmedi):

    ```c
    void swap(void *data1ptr, void *data2ptr, size_t nbytes) {
        char temp[nbytes];
        memcpy(temp, data1ptr, nbytes);
        memcpy(data1ptr, data2ptr, nbytes);
        memcpy(data2ptr, temp, nbytes);
    }
    void swap_ends(void *arr, size_t nelems, size_t elem_bytes) {
        swap(arr, (char *)arr + (nelems - 1) * elem_bytes, elem_bytes);
    }
    ```

  - `{5, 2, 3, 4, 1}` dizisiyle (slayttaki örnek, ekrandan, 01:45:00) çalıştırıldığında `nums[0] = 1, nums[4] = 5` sonucu alındı.
- Thread'lerin zaman dilimleriyle çalışması
  - Hocanın çizdiği örnekte T1 40, T2 30, T3 20 birimlik işlerdir ve her birine 15 birimlik zaman dilimi verilir: 0-15 T1, 15-30 T3, 30-45 T2, 45-60 T1, 60-65 T3 (kalan 5 birim) (ekrandan, 02:25:00). Bu noktada T1'in 10, T2'nin 15 birim işi kalır.
  - İşletim sistemi thread'i işlemciden çıkarırken kaldığı yeri saklar; sırası gelince thread kaldığı yerden devam eder.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
