# Ders 9 Genişletilmiş Notu: Programı Parçalara Bölme, Makefile, Kütüphaneler, Jenerik Fonksiyonlar ve Çok İş Parçacıklı Programlama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Planı
- 2. Tek Dosyadan Projeye: Dev-C++'ın Derleme Mekanizması
- 3. Programı Neden Parçalara Böleriz?
- 4. Header Dosyası ve Koşullu Derleme
- 5. Komut Satırında Çok Dosyalı Derleme: mymath ve mydizi
- 6. Make ve Makefile
- 7. Dev-C++'ın Ürettiği Makefile
- 8. Bağımlılık Grafiği ve Makrolar
- 9. Statik ve Dinamik Kütüphaneler
- 10. Derleyici Optimizasyonu ve Standart Kütüphaneler
- 11. Rasyonel Sayı Kütüphanesi Örneği
- 12. Void İşaretçi
- 13. C'de Jenerik Fonksiyonlar
- 14. Çok İş Parçacıklı Programlama
- 15. POSIX Thread Örnekleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Planı

Bu ders, dönemin son konularını ve ilerideki derslerde işe yarayacak birkaç konuyu bir araya getiriyor. Önce bir programın birden fazla dosyaya nasıl bölündüğü, header dosyaları ve bu dosyaların make aracıyla nasıl derlendiği anlatılıyor. Ardından statik ve dinamik kütüphaneler, void işaretçi ve bunun üzerine kurulan jenerik fonksiyonlar ele alınıyor. Ders, çok iş parçacıklı (multi-thread) programlamaya giriş ve POSIX thread örnekleriyle bitiyor. Ders çevrim içi yapıldı; kodlar Dev-C++, Notepad++ ve Windows komut isteminde yazılıp çalıştırıldı, slaytlar ve PDF'ler ekranda paylaşıldı.

## 2. Tek Dosyadan Projeye: Dev-C++'ın Derleme Mekanizması

Şimdiye kadar derste bir kod çalıştırılırken Dev-C++'ta yeni bir kaynak dosya (source file) açılıyordu. Bir kaynak kodun çalıştırılması için önce derlenmesi (compile), sonra bağlanması (link) gerekir; bağlamadan sonra çalıştırılabilir (executable) dosya ortaya çıkar. Ekrandaki void işaretçi örneğinin altında bu sıra yorum satırı olarak yazılıydı: `//Source file - Compile - Link - Executable Code` (ekrandan, 01:35:00).

Tek bir dosya derlendiğinde Dev-C++ derleme kaydında "Compiling single file" mesajını verir ve arka planda gcc'yi çağırır: kaynak dosyadan bir nesne (object) dosyası ve ondan da `.exe` dosyası üretilir. Hoca bunu göstermek için klasördeki `.exe` dosyasını silip yeniden derledi; dosya yeniden oluştu.

Dosya menüsünden yeni bir proje (boş konsol uygulaması, C projesi) oluşturulduğunda durum değişir. Bu kez mesaj "Compiling project" olur ve Dev-C++ proje klasörüne bir Makefile yazar. Proje içine birden fazla `.c` ve `.h` dosyası eklenebilir ve bunların derlenmesi tek dosya gibi yapılmaz. Bunun nedeni dersin geri kalanında aşama aşama gösterildi.

## 3. Programı Neden Parçalara Böleriz?

Yazılan bütün kodu tek bir `.c` dosyasına koymak yeniden kullanılabilirliği azaltır. Bir projede birden fazla uygulama aynı işleri ortak kullanabilir. Hoca bunu e-posta örneğiyle anlattı: herkesin bir e-posta hesabı vardır, ama e-posta gönderme işini yapan kod (kimden kime hangi mesaj gidecek, ek nasıl eklenecek) her hesap için ayrı ayrı yazılmaz; tek bir kod vardır ve herkes onu çağırarak hizmet alır. `printf` da böyledir: bir kez yazılmıştır, bütün projelerde çağrılır.

Büyük projelerde bu nedenle kendi kütüphanelerimizi yazarız. Örneğin ana programın dizi işlemleri için bir kütüphanesi, matris işlemleri için ayrı bir kütüphanesi (matris, dizinin daha karmaşık bir hali olduğu için dizi kütüphanesini kullanabilir), karmaşık sayılar için başka bir kütüphanesi olabilir. Dosya işlemleri örneğinde de kayıt ekleme, silme, güncelleme, listeleme, sıralama gibi her iş ayrı bir fonksiyondur ve hepsi bir kütüphanede toplanır.

Fonksiyonların prototipleri `.h` uzantılı header dosyalarına, gerçeklemeleri (implementasyon) `.c` dosyalarına yazılır ve bu iki dosya birbiriyle ilişkilendirilir. `#include <stdio.h>` yazıp `printf` çağırmak da aynı şeydir: bir header üzerinden başka bir yerde yazılmış kod çağrılır. Derleyicinin kafası karışmasın diye `.h` ile `.c` dosyasına genellikle aynı ad verilir.

Yalnız fonksiyonlar değil, sabitler de ortak bir yerde tutulmalıdır. Hoca iki ayrı `.c` dosyasına `#define P 3.14` yazdı ve sonra hassasiyeti artırmak istediğini düşündü. Proje yüzlerce dosyadan oluşuyorsa her dosyayı tek tek bulup değiştirmek zahmetlidir; bir dosyada 3.14, başka bir dosyada 3.145 kalırsa program yanlış davranır. Bu yüzden böyle sabitler bir kez, ortak bir header'a yazılır. Birden fazla yerde kullanılacak `struct` tanımları da aynı şekilde ortak header'a konabilir.

Slaytta global değişkenlerle ilgili bir hatırlatma vardı (ekrandan, 00:15:00):

- Global değişken kullanılıyorsa onu yalnız bir dosya tanımlamalı (`int globalvar;`), header'da ise `extern int globalvar;` diye bildirilmelidir.
- Tanım (definition) değişkeni oluşturur; bildirim (declaration) değişkenin başka bir yerde tanımlandığını söyler.
- Her tanım aynı zamanda bir bildirimdir.

## 4. Header Dosyası ve Koşullu Derleme

### 4.1 salut örneği

Hoca slayttaki basit bir selamlama örneğini Dev-C++ projesine kopyaladı. Proje üç dosyadan oluşuyordu: `main.c`, selam yazan bir fonksiyonu içeren `salut.c` ve bu fonksiyonun prototipini içeren `salut.h`. `main.c` içinde `#include "salut.h"` vardı. Slayttan kopyalanan kodda Word biçimindeki tırnak işaretleri vardı; hoca C'nin bunları tanımadığını, düz tırnakla değiştirilmeleri gerektiğini belirtti.

Proje derlendiğinde klasörde `main.o` ve `salut.o` oluştu, ardından bu ikisi `Proje1.exe` olarak bağlandı. Program komut isteminden çalıştırıldığında selam mesajı görüldü. Hoca sadece bir mesaj yazdırmak için kütüphane yazılmayacağını, örneğin mantığı göstermek için seçildiğini söyledi.

### 4.2 #ifndef / #define / #endif

Header dosyasının başındaki yapı koşullu derleme yönergeleridir: "Bu etiket daha önce tanımlanmamışsa (`#ifndef`), tanımla (`#define`), prototipleri yaz ve bitir (`#endif`)." Etiket bir makro olduğu için genellikle büyük harfle ve dosya adıyla ilişkili yazılır.

Bunun amacı aynı header'ın iki kez işlenmesini önlemektir. Slayttaki örnekte "green" ve "blue" adlı iki modül ve ikisinin ortak kullandığı bir "common" header vardı. Green derlenirken bu header kullanılır, blue derlenirken yine kullanılır; koruma olmazsa aynı tanımlar iki kez işlenir ve işler karışır.

### 4.3 Açılı ayraç ve tırnak

`#include <stdio.h>` açılı ayraçla yazılır, çünkü bu dosya derleyicinin (gcc'nin) kurulu olduğu yerde aranır. Kendi header'ımız `#include "mymath.h"` diye tırnakla yazılır, çünkü proje klasöründe (burada masaüstündeki klasörde) aranır.

## 5. Komut Satırında Çok Dosyalı Derleme: mymath ve mydizi

### 5.1 mymath kütüphanesi ve stub fikri

Hoca Notepad++'ta faktöriyel ve üs alma işlemlerini yapan bir kütüphane yazdı. Faktöriyel fonksiyonu ekranda şöyleydi (ekrandan, 00:25:00):

```c
int faktoriyel(int n){
    int r=1;
    int i;
    for(i=1;i<=n;i++){
        r = r * i;
    }
    r = 258;
    return r;
}
```

`r = 258;` satırı bir tasarım fikrini göstermek için eklendi. Göreviniz fonksiyonun içinin doğruluğunu değil, fonksiyona doğru erişilip erişilmediğini test etmekse, kodu yazmanız gerekmez: fonksiyon sabit bir değer döndürür (burada 258), çağıran tarafta 258 görülüyorsa header ve bağlantılar doğrudur. Fonksiyonun içi sonra yazılır. Bu tür yer tutucu fonksiyonlara stub denir. Döngü kısmı burada yorum satırı gibi düşünülmelidir. Asıl çalıştırmada bu satır yoktu ve program `5!=120` sonucunu verdi.

İkinci fonksiyon `power(int x, int n)` oldu: `r` 1'den başlar, döngü 1'den $n$'e kadar `r = r * x` yapar. Dosya `mymath.c` olarak kaydedildi (`math.h` ile karışmasın diye `math` adı kullanılmadı). Prototipler `mymath.h` dosyasına koruma yapısıyla yazıldı:

```c
#ifndef MYMATH_H
#define MYMATH_H
int faktoriyel(int n);
int power(int x, int n);
#endif
```

<!-- BELİRSİZ: Header'daki etiketin tam yazımı karede görünmüyor; altyazıya göre büyük harfli, dosya adıyla ilişkili bir etiket kullanıldı. -->

Ana programda iki include satırı vardı (ekrandan, 00:30:00):

```c
#include <stdio.h>
#include "mymath.h"
```

`main` içinde `printf` ile `faktoriyel(5)` sonucu yazdırıldı. `printf` `stdio.h` üzerinden, `faktoriyel` ise `mymath.h` üzerinden gelir. Hoca ayrıca `mymath.c` dosyasının da kendi header'ını include etmesi gerektiğini, bunu unuttuğunu belirtti.

### 5.2 gcc'yi komut satırına tanıtmak

Komut isteminde `gcc` yazıldığında komut tanınmadı. Bunun için Windows'un sistem özelliklerinden ortam değişkenlerine (environment variables) girilir. `Path` değişkeni, bilgisayarda doğrudan çalıştırılabilen komutların bulunduğu klasörlerin listesidir; örneğin Python bu listede olduğu için `python` komutu doğrudan çalışıyordu. Dev-C++ ile kurulan gcc, Dev-C++ klasörünün içindeki MinGW64 `bin` klasöründedir. Bu klasör kullanıcı ya da sistem `Path` listesine eklenir. Komut penceresi kapatılıp açıldıktan sonra `gcc` tanındı ve "no input files" hatası verdi; yani derleyici bulunuyordu ama derlenecek dosya verilmemişti (ekrandan, 00:35:00).

### 5.3 Derleme ve bağlama

Klasörde `main.c`, `mymath.c` ve `mymath.h` vardı. Önce kütüphane derlendi:

```text
gcc -c mymath.c
```

`-c` yalnız derleme yapılacağını söyler ve aynı adlı `mymath.o` nesne dosyasını üretir. `-o` ile farklı bir ad verilebilir (`gcc -c mymath.c -o mymatematik.o`), ama varsayılan ad yeterlidir. Sonra `gcc -c main.c` ile ana program derlendi. Bu iki nesne dosyasının bağlanması artık derleme değil, bağlama işlemidir:

```text
gcc main.o mymath.o -o myprogram.exe
myprogram
5!=120
```

(ekrandan, 00:45:00)

Derleme sırası önemlidir. `main.c`, `stdio.h`'a (zaten derlenmiş) ve `mymath.h`'a ihtiyaç duyar; `mymath.h` da `mymath.c` ile ilişkilidir. Bu yüzden önce kütüphane, sonra ana program derlenir, en son nesne dosyaları bağlanır. Buna bağımlılık (dependency) denir.

### 5.4 mydizi kütüphanesinin eklenmesi

Ardından dizi işlemleri için ikinci bir kütüphane yazıldı: dizinin toplamı ve en büyük elemanı. Önce header (`mydizi.h`, koruma yapısıyla), sonra gerçekleme yazıldı (ekrandan, 00:40:00):

```c
int toplam(int dizi[], int n){
    int t=0;
    int i;
    for(i=0;i<n;i++){
        t += dizi[i];
    }
    return t;
}
int max(int dizi[], int n){
    int max = dizi[0];
    int i;
    for(i=1;i<n;i++){
        if(dizi[i] > max){
            max = dizi[i];
        }
    }
    return max;
}
```

(ara adım eklendi: `toplam` ve `max` gövdelerinin son hali karede tam görünmüyor, altyazıdaki anlatıma ve derleme hatalarına göre tamamlandı.)

`max` fonksiyonunda en büyük eleman dizinin sıfırıncı elemanıyla başlatıldığı için döngü 1'den başlar. İlk derlemede iki hata çıktı (ekrandan, 00:45:00):

```text
mydizi.c:13:6: error: 'i' undeclared (first use in this function)
mydizi.c:19:1: error: expected declaration or statement at end of input
```

Birincisi `max` içinde `int i;` tanımının unutulmasından, ikincisi `if`'in süslü parantezinin kapatılmamasından kaynaklandı. Düzeltmeden sonra bütün dosyalar yeniden derlenip bağlandı (ekrandan, 00:50:00):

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

Ekrandaki çıktıda "Toplam" kelimesinde bozuk bir karakter vardı; hoca bunun `main.c`'de yazılan Türkçe karakterden kaynaklandığını söyledi. <!-- BELİRSİZ: main.c'deki dizinin elemanları karelerde görünmüyor; yalnız toplamın 15, en büyüğün 5 olduğu çıktıdan biliniyor. -->

Buradaki zorluk açıktır: en küçük bir değişiklikte bütün derleme komutlarını yeniden yazmak gerekir. Hangi dosyanın değiştiğini, neyin yeniden derlenmesi gerektiğini akılda tutmak büyük projelerde mümkün değildir. Bu iş için make aracı kullanılır.

## 6. Make ve Makefile

### 6.1 Make nedir?

make, kendisine verilen bir metin dosyasındaki kurallara göre derleme işini yapan bir programdır. Bu metin dosyasına Makefile denir. Komut satırına her seferinde uzun gcc komutları yazmak yerine bu komutlar bir kez Makefile'a yazılır ve yalnız make çalıştırılır. Visual Studio Code gibi güncel ortamlar ve Dev-C++ arka planda bu tür mekanizmalar kullanır.

Makefile hem yukarıdan aşağı okunan hem de referanslı çalışan bir dosyadır. Her kural `hedef: bağımlılıklar` biçiminde, iki nokta üst üste ile tanımlanır; altına o hedefi üretecek komut yazılır. İlk hedef okunurken make onun bağımlılıklarına gider, her biri için ilgili kuralı çalıştırır, en son ilk hedefin komutunu çalıştırır. Hoca bunu "biraz önce yaptığımızı tersten düşünün" diye anlattı: program `main.o`, `mydizi.o` ve `mymath.o`'dan oluşur; her `.o` da kendi `.c` dosyasından oluşur.

### 6.2 Derste yazılan Makefile

Hoca `makefile.win` adlı dosyaya şunu yazdı (ekrandan, 00:55:00):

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

Önce `.o` hedeflerinin yanına `main.c`, `mymath.h`, `mydizi.h` gibi bağımlılıklar yazılmıştı; hoca dosyalar aynı klasörde olduğu için bunlara burada gerek olmadığını söyleyip sildi.

Komut isteminde `make` yazıldığında tanınmadı. Dev-C++ ile gelen araç `mingw32-make` adını taşır ve gcc ile aynı `bin` klasöründe olduğu için `Path`'e eklenmiş durumdaydı. Dosya adı verilmeden çalıştırıldığında "No targets specified and no makefile found" hatası verdi; `-f` ile dosya adı verildi (ekrandan, 00:55:00):

```text
mingw32-make -f makefile.win
makefile.win:2: *** missing separator.  Stop.
```

Hatanın nedeni ikinci satırdaki komutun sekme (TAB) yerine boşluklarla başlamasıydı. Makefile'da komut satırları mutlaka TAB ile başlamalıdır; hoca bunu Python'daki girinti zorunluluğuna benzetti. Düzeltme yapılınca make önce `main.o`, sonra `mydizi.o`, sonra `mymath.o` hedeflerini derledi ve en son bunları bağladı. `myprogram2` çalıştırıldığında aynı çıktı görüldü.

> **Hocanın vurgusu:** Makefile'da komutlar boşlukla değil TAB ile başlar. Hoca kendi yaptığı bu hatanın slaytta da uyarı olarak yazılı olduğunu gösterdi.

Bu Makefile ve aynı içerikli kaynak dosyalar ajan tarafından gcc/make ile derlenip çalıştırıldı; çıktı `5!=120`, `Dizi Toplam = 15`, `Dizi Max = 5` oldu.

Makefile'ın faydası şudur: yüzlerce dosya olsa bile komut satırında her dosya için ayrı işlem yapılmaz, yalnız Makefile düzenlenir. Örneğin yeni bir `myString` kütüphanesi eklenecekse `myString.o` ilk hedefin bağımlılıklarına ve bağlama komutuna eklenir, onun için de bir kural yazılır.

## 7. Dev-C++'ın Ürettiği Makefile

Hoca salut projesi için Dev-C++'ın otomatik ürettiği `Makefile.win` dosyasını açtı. Bu dosya çok daha kapsamlıdır ama mantığı aynıdır (ekrandan, 01:00:00):

```text
CPP      = g++.exe
CC       = gcc.exe
WINDRES  = windres.exe
OBJ      = main.o salute.o
LINKOBJ  = main.o salute.o
LIBS     = -L"C:/Program Files (x86)/Dev-Cpp/MinGW64/lib" ...
INCS     = -I"C:/Program Files (x86)/Dev-Cpp/MinGW64/include" ...
CXXINCS  = -I"C:/Program Files (x86)/Dev-Cpp/MinGW64/include" ...
BIN      = Proje-1.exe
CXXFLAGS = $(CXXINCS) -g3
CFLAGS   = $(INCS) -g3
RM       = rm.exe -f

.PHONY: all all-before all-after clean clean-custom

all: all-before $(BIN) all-after

clean: clean-custom
	${RM} $(OBJ) $(BIN)

$(BIN): $(OBJ)
	$(CC) $(LINKOBJ) -o $(BIN) $(LIBS)

main.o: main.c
	$(CC) -c main.c -o main.o $(CFLAGS)

salute.o: salute.c
	$(CC) -c salute.c -o salute.o $(CFLAGS)
```

Hoca satırları şöyle açıkladı:

- Başta tanımlanan adlar sabitlerdir; `$( )` ile kullanıldıkları yere tanımları yerleştirilir. Örneğin `$(BIN)` yerine `Proje-1.exe`, `$(OBJ)` yerine `main.o salute.o` gelir.
- Çalıştırılabilir dosya `OBJ`'deki nesnelerden oluşur ve gcc ile `LINKOBJ` bağlanarak üretilir.
- `LIBS` ve `INCS`, MinGW64 içindeki kütüphane ve include klasörlerini verir. Böylece Dev-C++, kullanıcının `Path` ayarı yapıp yapmadığına bakmadan derleyiciyi kendi kurulum klasöründen bulur.
- `CFLAGS` gibi bayraklar (flag) derleme seçenekleridir: hangi seviyede optimizasyon yapılacağı, hatta C'nin hangi sürümüne göre derleneceği bu tür seçeneklerle söylenir. C++ derlemesi için `CXXFLAGS` kullanılır.
- `clean` hedefi, yeni bir derlemeden önce eski nesne dosyalarını ve eski `.exe`'yi siler (`rm.exe -f`). Aynı klasörde aynı adlı iki dosya olamayacağı için eski çıktının silinmesi gerekir.

Hoca Makefile'ın çok daha kapsamlı bir konu olduğunu, güncel karşılığının CMake olduğunu ve C++ geliştiricilerinin bunu çok kullandığını söyledi.

## 8. Bağımlılık Grafiği ve Makrolar

Molanın ardından slayttaki bağımlılık grafiğine dönüldü (ekrandan, 01:15:00). Örnekte `project1` hedefi `data.o`, `main.o` ve `io.o`'dan oluşur; `data.o` `data.c` ile `data.h`'a, `main.o` `data.h`, `io.h` ve `main.c`'ye, `io.o` `io.h` ile `io.c`'ye bağlıdır. Slayttaki örnek Makefile:

```text
project1: data.o main.o io.o
	cc data.o main.o io.o -o project1
data.o: data.c data.h
	cc -c data.c
main.o: data.h io.h main.c
	cc -c main.c
io.o: io.h io.c
	cc -c io.c
```

Slayttaki açıklamaya göre make bağımlılık grafiğini Makefile adlı, kaynak dosyalarla aynı klasörde duran bir metin dosyasından alır. make dosyaların değiştirilme zamanlarını kontrol eder; bir dosya kendisine bağlı bir hedeften daha yeniyse ilgili derleme komutunu çalıştırır. Hoca bunu şöyle örnekledi: bir dosyada hata bulup düzelttiniz; o dosyaya bağlı hedefler yeniden derlenmeli, ama onunla ilgisi olmayan diğer dosyaların yeniden derlenmesine gerek yoktur. make bunu kendisi ayırt eder.

Makrolar uzun listelerin tekrarını önler. `OBJECTS = data.o main.o io.o` gibi bir tanım yapılır ve `$(OBJECTS)` ile kullanılır. Derste yazılan Makefile'da nesne listesi hem bağımlılık satırında hem bağlama komutunda tekrar yazılmıştı; 20 dosya olsaydı iki yerde 20'şer ad yazmak gerekirdi. Ayrıca `CC` (derleyici) ve `CFLAGS` (derleme seçenekleri) gibi özel makrolar da vardır.

Hocanın hazırladığı ek sayfada aynı kurallar değişkenlerle yazılmış haliyle gösterildi (ekrandan, 01:20:00):

```text
CC     = gcc
CFLAGS = -Wall -Wextra -g
TARGET = program
OBJS   = main.o matematik.o

$(TARGET): $(OBJS)
	$(CC) $(CFLAGS) -o $(TARGET) $(OBJS)

main.o: main.c matematik.h
	$(CC) $(CFLAGS) -c main.c

matematik.o: matematik.c matematik.h
	$(CC) $(CFLAGS) -c matematik.c

clean:
	rm -f $(OBJS) $(TARGET)

.PHONY: clean
```

Aynı sayfada `make` komutunun Makefile'daki ilk hedefi çalıştırdığı ve `.PHONY`'nin dosya adı değil eylem belirttiği yazıyordu.

## 9. Statik ve Dinamik Kütüphaneler

### 9.1 Statik kütüphane

Derste yapılan örneklerde kütüphaneler statik olarak kullanıldı: `mymath.c` ve `mydizi.c` gibi kodlar derlenince doğrudan çalıştırılabilir dosyanın içine girer. Hoca bunu dosya boyutlarıyla gösterdi: kaynak dosyalar 1'er KB civarındaydı, toplamları yaklaşık 3 KB'tı, ama `myprogram` 126 KB idi. Fark, statik olarak eklenen `stdio` gibi kütüphanelerden gelir. Çok sayıda kütüphane statik eklenirse program bu şekilde şişer.

Statik kütüphane, birden fazla nesne dosyasının tek bir pakette toplanmasıdır; bağlama zamanında (link time) programa eklenir ve tek bir dosya oluşur. Avantajı bağımsızlıktır: hoca "çalışan programı gönder, kodu derlemeyeceğim" denildiğini düşünün dedi; `.exe` aynı işletim sistemine (ve aynı mimariye) sahip başka bir bilgisayara taşındığında kütüphaneler, kaynak kod ya da derleyici olmadan çalışır. Dezavantajları: program büyür ve kütüphane güncellenirse program yeniden derlenmelidir.

### 9.2 Dinamik kütüphane

Dinamik kütüphaneler işletim sistemine göre değişir: Windows'ta DLL, Linux'ta `.so` (shared object) uzantılıdır, macOS'ta da kendi biçimi vardır. Slayttaki Linux örneğinde gcc ile paylaşımlı bir nesne üretilir ve program çalışırken (run time) bu kütüphaneyi yükler. Örneğin programın matematik kütüphanesindeki kare alma fonksiyonuna ihtiyacı olduğunda o rutin çalışan programa bağlanır. Gerekmeyen kütüphaneler çalıştırılabilir dosyanın içinde yer almaz. Statik kütüphanede bağlama derleme/bağlama zamanında biter; dinamik kütüphanede çalışma zamanında yapılır.

## 10. Derleyici Optimizasyonu ve Standart Kütüphaneler

### 10.1 Optimizasyon

Derleme aşamaları (ön işleme, derleme, assembly, bağlama) ilk derslerde gösterilmişti. Derleme sırasında optimizasyon seviyesi seçilebilir: optimizasyonsuz derleme, üretim için önerilen seviyeler gibi. Hoca bir örnek verdi: kodda 1'den sabit bir $n$'e kadar sayıları toplayan bir döngü varsa derleyici bunun $\frac{n(n+1)}{2}$ olduğunu algılayabilir. Döngü 1'den 100'e kadarsa derleyici doğrudan $\frac{100 \cdot 101}{2} = 5050$ sonucunu koda yazar ve çalışma zamanında döngü çalıştırılmaz. Değerler kullanıcıdan alınacaksa bu optimizasyon yapılamaz; yalnız önceden belli ve değişmeyecek değerlerde mümkündür.

### 10.2 Standart ve üçüncü taraf kütüphaneler

Ekrandaki tabloda C standart kütüphanesinin sık kullanılan header'ları vardı (ekrandan, 01:25:00):

| Header | İçerik | Önemli fonksiyonlar |
|---|---|---|
| `stdio.h` | Giriş/Çıkış | `printf`, `scanf`, `fopen`, `fclose`, `fread`, `fwrite` |
| `stdlib.h` | Genel araçlar | `malloc`, `free`, `atoi`, `qsort`, `rand`, `exit` |
| `string.h` | String işlemleri | `strlen`, `strcpy`, `strcmp`, `memcpy`, `memset` |
| `math.h` | Matematik (`-lm`) | `sqrt`, `sin`, `cos`, `pow`, `fabs`, `ceil`, `floor` |
| `time.h` | Tarih/Zaman | `time`, `clock`, `difftime`, `strftime` |
| `assert.h` | Hata ayıklama | `assert(koşul)` |
| `stdint.h` | Boyut garantili | `int8_t`, `uint32_t`, `int64_t` |

Aynı sayfada sık kullanılan harici kütüphaneler (`libm` matematik `-lm`, `libpthread` thread `-lpthread`, `libcurl`, `libssl`, `libsqlite3`) ve bunların bayrakları da listeleniyordu. Hoca `assert`'in hata ayıklamayla ilgili bir kütüphane olduğunu, ayrıntısına girmeyeceğini söyledi.

## 11. Rasyonel Sayı Kütüphanesi Örneği

### 11.1 Neden rasyonel sayı?

Hoca öğrencilere rasyonel sayıları `float` ya da `double` ile tutmanın dezavantajını sordu ve aralıkları karşılaştırdı. 32 bitlik `int`'te bir bit işarete gider, kalan 31 bitle $-2^{31}$ ile $2^{31}-1$ arası değerler saklanır. Kayan noktalı sayıda bitlerin bir kısmı üsse ayrıldığı için tam sayı kısmını temsil eden bit sayısı azalır. 64 bitlik bir tam sayı türüyle ise yaklaşık $2^{63}$'e kadar değer tam olarak tutulabilir. Bu yüzden çok büyük sayılarda hassasiyet kaybetmemek için rasyonel sayı pay ve payda olarak iki tam sayıyla tutulur.

> **Ders sonrası not:** Hoca `float`'ta yaklaşık 8 bitin hassasiyete gittiğini, "32'den 10 çıkarın, yaklaşık 22 bit" kaldığını söyledi. IEEE 754 tek duyarlıklı `float` büyük olasılıkla şöyle bölünür: 1 işaret biti, 8 üs biti, 23 kesir (mantissa) biti; gizli bit ile birlikte 24 bitlik anlamlı kısım vardır. Ayrıca hoca `long int`'in 64 bit olduğunu söyledi; Windows'ta (MinGW dahil) `long` büyük olasılıkla 32 bittir, 64 bit garantisi için `long long` ya da `int64_t` kullanılır.

### 11.2 Kütüphanenin yapısı

Örnek kütüphanenin header'ında (`rasyonel.h`) pay ve paydası `long` olan bir `struct` tanımı ve şu fonksiyonların prototipleri vardı: yeni rasyonel sayı oluşturma, `double`'dan rasyonele dönüşüm, toplama, çıkarma, çarpma, bölme, negatif alma, mutlak değer, ters alma ($a/b$'den $b/a$), eşitlik ve büyüklük karşılaştırmaları, ekrana ve dosyaya yazdırma, `double`'a dönüşüm.

`rasyonel.c` dosyasının başında dahili yardımcılar vardı (ekrandan, 01:30:00):

```c
/* Özyinelemeli Öklid algoritması ile EBOB */
static long ebob(long a, long b) {
    a = llabs(a);
    b = llabs(b);
    while (b != 0) {
        long t = b;
        b = a % b;
        a = t;
    }
    return a;
}

/* Kesri sadeleştirir ve payda > 0 garantisi verir */
static Rasyonel sadele(long pay, long payda) {
    if (payda == 0) {
        fprintf(stderr, "Hata: Payda sıfır olamaz!\n");
        exit(EXIT_FAILURE);
    }
    /* İşareti pay'a taşı */
    if (payda < 0) { pay = -pay; payda = -payda; }
    long g = ebob(pay, payda);
    if (g == 0) g = 1;
    Rasyonel r = { pay / g, payda / g };
    return r;
}
```

<!-- BELİRSİZ: sadele fonksiyonunda bazı satırlar karede açılır menünün altında kalıyor; "if (g == 0) g = 1;" ve "Rasyonel r = { pay / g, payda / g };" satırları görünen parçalara göre tamamlandı. -->

Ekrandaki görselleştirmede `ebob(12, 8)` adımları vardı: $(a=12, b=8) \to (a=8, b=4) \to (a=4, b=0)$, EBOB $=4$. Ayrıca $6/8$ kesri için $\text{EBOB}(6,8)=2$ bulunup $3/4$'e sadeleştirildiği gösteriliyordu. Yandaki kutuda "Neden static?" sorusunun cevabı vardı: `ebob` ve `sadele` kütüphanenin iç detayıdır, dışarıya açılmamalıdır; `static` ile bu dosyaya özel kılınır ve isim çakışması riski ortadan kalkar.

Hoca `static` anahtar kelimesinin Java gibi dillerde başka anlamlarda kullanıldığını, burada ise fonksiyonu yalnız tanımlandığı `.c` dosyasından erişilebilir yaptığını vurguladı: kütüphane kullanıcısı `main.c`'den doğrudan `ebob`'u çağıramaz.

`double`'dan rasyonele dönüşümde 6 basamak hassasiyet kullanılır: payda 1000000 alınır, pay `round(d * payda)` ile hesaplanıp sonuç sadeleştirilir (ekrandan, 01:30:00).

Toplama işlemi $\frac{a}{b} + \frac{c}{d} = \frac{ad + bc}{bd}$ formülüyle yapılır, sonuç Öklid algoritmasıyla sadeleştirilip rasyonel türünde döndürülür. Çıkarma, çarpma, bölme, negatif, mutlak değer ve ters alma da benzer şekilde yazılır.

### 11.3 Kullanım ve test

Ana programda `rat_yeni` gibi bir fonksiyonla $1/2$, $1/3$ ve $4/8$ sayıları oluşturuluyor; $4/8$ sadeleştirilince $1/2$ yazdırılıyordu. `assert` ile yapılan testte örneğin iki sayının toplamının beklenen rasyonel sayıya eşit olup olmadığı (eşitlik fonksiyonu 1 döndürüyor mu) kontrol ediliyordu. Örneğin Makefile'ı da sayfadaydı; hoca make ikinci kez çalıştırıldığında hiçbir dosya değişmediği için bir şey derlenmediğini, yalnız `rasyonel.c` değişirse yalnız onun yeniden derlendiğini ve `main.c`'nin etkilenmediğini belirtti. Sayfada yine "boşluk değil, tab" uyarısı vardı.

## 12. Void İşaretçi

Derse başlarken açılan kod void işaretçi örneğiydi (ekrandan, 01:35:00):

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

//Source file - Compile - Link - Executable Code
```

Ajan bu kodu gcc ile derleyip çalıştırdı; çıktı:

```text
Integer value:10
float value:11.500000
char value:s----s
```

Void işaretçi her türden adresi tutabilen, kullanılırken uygun türe dönüştürülen (cast edilen) genel bir işaretçidir. `int` değişkene erişmek için normalde `int *` gerekir; burada aynı `void *` önce `i`'nin adresini tutar ve `*(int*)ptr = 10;` ile değer yazılır. Bu satırda üç operatör vardır: dönüştürme (cast), dereferans ve atama. Operatör önceliğinde cast dereferanstan önce geldiği için önce `ptr` `int *`'a dönüştürülür, sonra gösterdiği yere erişilir, en son atama yapılır. Aynı işaretçi sonra `float` ve `char` için kullanılır.

Hoca bu örneğe bakınca void işaretçinin anlamsız görünebileceğini, üç ayrı işaretçi tanımlamanın da mümkün olduğunu söyledi; asıl güzel kullanımı jenerik fonksiyonlardadır.

## 13. C'de Jenerik Fonksiyonlar

Bu bölüm Stanford'un CS107 dersinin slaytlarından anlatıldı. Hoca konunun dersin tamamını kapsayan bir konu olmadığını, iyi bir program tasarımı örneği olduğu için anlattığını söyledi.

### 13.1 Problem: türe göre çoğalan swap fonksiyonları

İki sayının yerini değiştiren (swap) fonksiyon `int` için yazıldığında, `short`, `float`, `double`, karakter, dizgi ya da kendi `struct`'ımız için ayrı ayrı yazmak gerekir: `swap_int`, `swap_short`, `swap_string`, `swap_kitap` gibi. Bunların hepsinin içi aynıdır, yalnız türler değişir. Dizgiler için swap'ta `char **` kullanılır. Aynı mantıkla çalışan 20 fonksiyon yazmak programı gereksiz yere kalabalıklaştırır. Amaç tek bir jenerik fonksiyon yazmaktır.

### 13.2 Boyut problemi ve memcpy

Jenerik swap'ın parametreleri birinci ve ikinci verinin işaretçileridir. Ama boyut farklıdır: `int` 4 bayt, `short` 2 bayt, `char *` 8 bayt, kendi `struct`'ımız belki 20 bayttır. Slayttaki sözde kod (ekrandan, 01:40:00):

```text
void swap(void *data1ptr, void *data2ptr) {
    store a copy of data1 in temporary storage
    copy data2 to location of data1
    copy data in temporary storage to location of data2
}
```

Tür bilinmediği için boyut da bilinmez; bu yüzden fonksiyona kaç bayt değiştirileceği ayrı bir parametre olarak gönderilir. Çağıran taraf bunu `sizeof(x)` ile kolayca verir. İkinci sorun, `void *`'ın dereferans edilememesidir: hangi türe dereferans edileceği bilinmediği için `=` ile kopyalama yapılamaz, çünkü atama ne kadar veri kopyalayacağını bilemez. Burada `memcpy` kullanılır: "kaynaktan hedefe şu kadar bayt kopyala." `memmove` da aynı amaçla kullanılabilir.

Geçici alan bir `char` dizisidir. Gelen veri `int`, `float`, dizgi ya da `struct` olsun, bellekte sonuçta 0 ve 1'lerden oluşan bir bayt dizisidir; bu baytlar kopyalanıp yerleri değiştirildiğinde adresteki `float` yine aynı `float`'tır, yalnız yeri değişmiştir.

**Soru:** Geçici alanın bu şekilde tanımlanması yanlış değil mi, `malloc` kullanılmalı mı? **Cevap:** Boyut sabit değil, değişkendir; geçici alan `malloc` ile de ayrılabilir, sorun değil. Slaytta yalnız genel mantık gösteriliyor.

**Soru:** Geçici alan için özellikle `char` dizisi kullanılmasının sebebi var mı? **Cevap:** Var. Veri baytlar halinde saklanır ve C'de bir bayta karşılık gelen tür `char`'dır. `int` 4 bayt olduğu için bayt bayt işlem yapılamaz; 1 baytlık en uygun tür `char`'dır.

Slayttaki mantıkla ajanın yazıp test ettiği jenerik swap (derste tam kod karelerde görünmedi):

```c
void swap(void *data1ptr, void *data2ptr, size_t nbytes) {
    char temp[nbytes];
    memcpy(temp, data1ptr, nbytes);
    memcpy(data1ptr, data2ptr, nbytes);
    memcpy(data2ptr, temp, nbytes);
}
```

Çağrı örneği: `swap(&x, &y, sizeof(x));`. Aynı fonksiyon `short`, karakter, dizgi ve `struct` değişkenleri için de çalışır.

### 13.3 Dizinin uç elemanlarını değiştirmek (swap ends)

Slayttaki problem: bir sayı dizisinin ilk ve son elemanını değiştiren bir fonksiyon yazın (ekrandan, 01:45:00):

```c
void swap_ends_int(int *arr, size_t nelems) {
    int tmp = arr[0];
    arr[0] = arr[nelems - 1];
    arr[nelems - 1] = tmp;
}

int main(int argc, char *argv[]) {
    int nums[] = {5, 2, 3, 4, 1};
    size_t nelems = sizeof(nums) / sizeof(nums[0]);
    swap_ends_int(nums, nelems);
    // want nums[0] = 1, nums[4] = 5
    printf("nums[0] = %d, nums[4] = %d\n", nums[0], nums[4]);
    return 0;
}
```

Jenerik swap yazıldığı için onu kullanmak akla gelir. Slaytta farklı türler için sürümler yazılmıştı (ekrandan, 01:50:00):

```c
void swap_ends_int(int *arr, size_t nelems) {
    swap(arr, arr + nelems - 1, sizeof(*arr));
}

void swap_ends_short(short *arr, size_t nelems) {
    swap(arr, arr + nelems - 1, sizeof(*arr));
}

void swap_ends_string(char **arr, size_t nelems) {
    swap(arr, arr + nelems - 1, sizeof(*arr));
}

void swap_ends_float(float *arr, size_t nelems) {
    swap(arr, arr + nelems - 1, sizeof(*arr));
}
```

Slayttaki not: tür ne olursa olsun kod aynı görünüyor. O halde her tür dizi için çalışan tek bir `swap_ends` yazılabilir mi?

Doğrudan `void *arr` alıp aynı kodu yazmak çalışmaz. İki sorun vardır. Birincisi, `sizeof(*arr)` artık bilinmez: önceden gelen dizi `int` ise eleman boyutu `int`'in boyutuydu, `void` için bu bilgi yoktur. İkincisi, işaretçi aritmetiği (`arr + nelems - 1`) eleman boyutuna göre yapılır; `void *` ile bu bilgi kaybolur. Çözüm, eleman boyutunu ayrı bir parametre olarak eklemek ve son elemanın adresini bayt düzeyinde hesaplamaktır: dizinin başlangıç adresi `char *`'a dönüştürülür ve üzerine `(nelems - 1) * eleman_boyutu` bayt eklenir. Hoca `size_t` türünün bir boyutu ifade eden pozitif tam sayı olarak düşünülebileceğini söyledi.

Ajanın test ettiği jenerik sürüm:

```c
void swap_ends(void *arr, size_t nelems, size_t elem_bytes) {
    swap(arr, (char *)arr + (nelems - 1) * elem_bytes, elem_bytes);
}
```

`{5, 2, 3, 4, 1}` dizisiyle çağrıldığında `nums[0] = 1, nums[4] = 5` sonucu alındı; üç dizgilik bir `char *` dizisiyle de ilk ve son dizgiler yer değiştirdi.

Slaytlarda bunun daha ileri sürümleri de vardı: dizinin başından ve sonundan belirli sayıda elemanı döndürmek (rotate) gibi.

### 13.4 Jenerik kabarcık sıralama

Kabarcık sıralamada (bubble sort) baş ve son değil, komşu elemanlar karşılaştırılır: `i`'inci ve `i+1`'inci eleman büyüklük-küçüklük ilişkisini sağlamıyorsa yer değiştirilir. Jenerik sürüm de `void *` dizi, eleman sayısı ve eleman boyutu alır; yer değiştirme için jenerik swap kullanılır. Ayrıca bir karşılaştırma fonksiyonu işaretçisi verilir; artan ya da azalan sıralama bu fonksiyonla belirlenir.

Dizgi karşılaştırması tam sayı karşılaştırmasından farklıdır. Slayttaki dizgi karşılaştırma fonksiyonu (ekrandan, 01:55:00):

```c
int string_compare(void *ptr1, void *ptr2) {
    // cast arguments and dereference
    char *str1 = *(char **)ptr1;
    char *str2 = *(char **)ptr2;

    // perform operation
    return strcmp(str1, str2);
}
```

Yanındaki yığın (stack) şemasında üç çerçeve vardı: çağıranın çerçevesinde dört elemanlı dizi (değerleri `?`), `bubble_sort` çerçevesinde `i` (değeri 2), `arr`, `p_prev_elem` ve `p_curr_elem`, karşılaştırma fonksiyonunun çerçevesinde `ptr1` ve `ptr2`. `ptr1` ve `ptr2` dizideki elemanların adreslerini gösterir; dizi elemanları `char *` olduğu için argümanlar `char **`'a dönüştürülüp dereferans edilir ve `strcmp` çağrılır.

## 14. Çok İş Parçacıklı Programlama

### 14.1 Tek akıştan çok akışa

Şimdiye kadarki programlar `main`'in ilk satırından son satırına kadar tek bir yürütme akışıyla (execution flow) ilerliyordu; arada fonksiyon çağrıları olsa da bir satır bitmeden sonrakine geçilmez. Buna tek iş parçacıklı (single thread) program denir.

Bazı problemler eşzamanlı, paralel çalışmaya uygundur. Hocanın örneği: iki dizi eleman eleman toplanıp üçüncü bir diziye yazılacak. Döngüyle `C[i] = A[i] + B[i]` yazıldığında `C[0]` hesaplanmadan `C[1]` hesaplanmaz. Oysa sıfırıncı elemanlar toplanırken birinci elemanlar da toplanabilir; bilgisayarlarda zaten birden fazla çekirdek vardır, ama tek akışlı yazılım bunu kullanmaz. Çok iş parçacıklı (multi-thread) programlamada yürütme akışı birden fazla parçaya bölünüp paralel çalıştırılabilir.

Her kod buna uygun değildir. Hoca kümülatif toplam örneğini verdi: dizi $1, 2, 3, 4, 5$ ise sonuç $1, 3, 6, 10, 15$ olur; her eleman bir önceki toplamı kullandığı için bu iş doğrudan bölünemez. Matris çarpımında ise her hücre bir satır ile bir sütunun çarpımıdır ve hücreler birbirinden bağımsızdır; paralel çarpım ciddi hızlanma sağlar. C'de thread kütüphaneleri işletim sisteminden işletim sistemine değişir ve thread'ler işletim sisteminden izin alınarak oluşturulur.

Günlük örnekler: çevrim içi derste hocanın sesi aktarılırken aynı anda çizimleri de görülür; çok thread olmasaydı ses ve görüntü sırayla, karmakarışık gelirdi. Tarayıcıda her sekme kendi içinde eşzamanlı çalışır.

### 14.2 Gerçek paralellik ve eşzamanlılık

- **Gerçek paralellik:** En az iki işlemci ya da çekirdek varsa iki program herhangi bir $t$ anında gerçekten aynı anda çalışır. Hoca bunu markette iki kasada aynı anda iki müşterinin işleminin yapılmasına benzetti.
- **Sanal paralellik / eşzamanlılık (concurrency):** Tek işlemci vardır. Bir program `scanf`, `printf` ya da dosyaya yazma gibi bir G/Ç (I/O) işlemi yaparken işlemciye ihtiyaç duymaz; işlemci boşta kalır ve o boşluk başka bir program ya da thread tarafından kullanılır. Yüzde yüz paralellik olmaz ama işlemcinin boş kaldığı anlar değerlendirilir. İşler çok küçük zaman dilimleriyle (time slice) sırayla işlemciyi kullanır.

Ekranda gösterilen görsele göre dört durum vardır: ne eşzamanlı ne paralel (bir iş bitince diğeri başlar), eşzamanlı ama paralel değil (tek çekirdekte işler birbirinin boşluğunda çalışır), paralel ama eşzamanlı değil (her iş ayrı bir çekirdekte), hem eşzamanlı hem paralel (çekirdek sayısından fazla iş varken). Çekirdek sayısı sonsuz değildir (bazı sunucularda 128'e çıkar, hocanın bilgisayarında 8 çekirdek vardı), ama çalışan süreç sayısı çok daha fazladır (görev yöneticisinde onlarcası görülüyordu); bu yüzden pratikte hem paralellik hem eşzamanlılık birlikte bulunur.

**Soru:** (Bir öğrencinin eşzamanlılık ve paralellik farkıyla ilgili sorusu.) **Cevap:** Hoca soruyu yukarıdaki dört durumlu görselle cevapladı: küçük zaman dilimleriyle sırayla çalışma eşzamanlılığı sağlar; ayrı çekirdeklerde aynı anda çalışma paralelliktir. <!-- BELİRSİZ: Öğrencinin sorusu altyazıda geçmiyor (sohbetten yazılmış olabilir); yalnız hocanın cevabı var. -->

Ayrıntılar işletim sistemleri dersine bırakıldı.

### 14.3 Zaman dilimi örneği

Hoca üç thread çizdi: T1 40, T2 30, T3 20 birimlik (satır gibi düşünülebilir) işlerdir. İşletim sistemi işlemciyi yönetir ve her birine adil olarak 15 birimlik zaman dilimi verir (ekrandan, 02:25:00):

| Zaman | İşlemcideki thread | Sonra kalan iş |
|---|---|---|
| 0-15 | T1 | T1: 25 |
| 15-30 | T3 | T3: 5 |
| 30-45 | T2 | T2: 15 |
| 45-60 | T1 | T1: 10 |
| 60-65 | T3 | T3: 0 |

Bu noktada T1'in 10, T2'nin 15 birim işi kalır ve işlemci için rekabet bu ikisi arasında sürer.

> **Ders sonrası not:** Hoca bu noktada rekabetin "T1 ve T3" arasında olduğunu söyledi; T3 65. birimde bittiği için kalan rekabet T1 ile T2 arasındadır.

Thread işlemciden çıkarıldığında kaldığı yer saklanır; tıpkı fonksiyon çağrısında dönüş noktasının yığında (stack) tutulması gibi. Sırası geldiğinde thread kaldığı yerden devam eder.

### 14.4 Donanım darboğazı

Hoca işlemcinin gigahertz düzeyinde çalıştığını, yani saniyede $10^9$ mertebesinde makine komutu çalıştırabildiğini söyledi. Ama süreçler ve thread'ler açısından darboğaz genellikle işlemci değil, ana bellek ve disktir. Benzetmesi: bir köprüye giden yolu 10 şeritli yapıp köprünün kendisini 2 şeritli bırakırsanız köprüdeki kuyruk bütün yolu tıkar. İşlemler G/Ç yapmak zorunda olduğu için işlemciyi boşaltırlar; bu aralıklarda işlemci diğer süreçler ve thread'ler için kullanılır.

> **Ders sonrası not:** Hoca RAM'in "megahertz seviyesinde", sabit diskin "kilohertz'in biraz üzerinde" çalıştığını söyledi. Bu, büyük olasılıkla erişim gecikmelerinin işlemci saat çevrimine göre çok daha uzun olduğunu anlatmak için yapılmış bir benzetmedir; RAM'in saat frekansı da büyük olasılıkla yüzlerce megahertz ile birkaç gigahertz arasındadır. Asıl fark gecikmededir: RAM erişimi onlarca nanosaniye, sabit disk erişimi milisaniyeler düzeyindedir.

Süreç (process), çalıştırılan programın çalışan halidir; thread'ler ise onun altındaki iş parçacıklarıdır.

## 15. POSIX Thread Örnekleri

### 15.1 İlk örnek: iki sonsuz döngü

Thread oluşturmak için POSIX thread kütüphanesi `pthread.h` kullanılır. Gerekenler: thread'i oluşturan fonksiyon, thread'in özellikleri (burada varsayılan), thread'in çalıştıracağı fonksiyon, bu fonksiyona giden argümanlar ve dönüş değeri. Slayttaki ilk örnek (ekrandan, 02:05:00):

```c
#include <stdio.h>
#include <pthread.h>
/*thread (worker) function definition*/
void* threadFunction(void* args){
  while(1)
    printf("I am threadFunction.\n");
}
int main(){  /*creating a thread id in the main function (main thread) */
  pthread_t id;
  int ret;
  /*creating thread*/
  ret=pthread_create(&id, NULL, &threadFunction, NULL);
  if(ret==0)
    printf("Thread is created successfully.\n");
  else{
    printf("Thread is not created.\n");
    return 0; /*return from main*/
  }
  while(1)
    printf("I am main function.\n");
  return 0;
}
```

`pthread_t` türünden bir değişken thread'in kimliğini tutar. `pthread_create` bu kimliği, özellikleri (NULL: varsayılan), thread'in çalıştıracağı fonksiyonun adresini (fonksiyon işaretçisi) ve fonksiyona gidecek argümanı (NULL: argüman yok) alır. Thread olmasaydı `threadFunction` çağrıldığında sonsuza kadar aynı mesaj yazılırdı. İki thread olduğu için çıktıda "I am threadFunction." ve "I am main function." satırları karışık görülür. Thread fonksiyonu sonsuz döngü olduğu için hiç bitmez. Hoca kodu Dev-C++'ta çalıştırdı ve iki mesajın arasındaki geçişleri gösterdi. Görev yöneticisinin ayrıntılar sekmesine thread sayısı sütunu eklendiğinde bu programın 2 thread, sonradan yazılan tek thread'li bir programın 1 thread kullandığı görüldü.

Hoca bu tür kodu komut satırından derlemenin her zaman kolay olmadığını, çünkü pthread'in dinamik bir kütüphane olduğunu, Dev-C++ ile doğrudan derlenebildiğini söyledi.

> **Ek bilgi (derste anlatılmadı):** Linux'ta gcc ile pthread kullanan bir program genellikle `gcc dosya.c -o prog -lpthread` (ya da `-pthread`) ile derlenir. Ekrandaki kütüphane tablosunda da `libpthread` için `-lpthread` bayrağı yazıyordu.

### 15.2 İkinci örnek: iki thread ve sleep

İkinci slaytta iki thread oluşturuluyordu; `main` ile birlikte toplam üç thread çalışır (ekrandan, 02:15:00):

```c
#include<stdio.h>
#include<string.h>
#include<pthread.h>
#include<stdlib.h>
#include<unistd.h>

pthread_t tid[2];

void* doSomeThing(void *arg){
    unsigned long i = 0;
    pthread_t id = pthread_self();

    if(pthread_equal(id,tid[0]))
        printf("\n First thread processing\n");
    else
        printf("\n Second thread processing\n");
    for(i=0; i<(0xFFFFFFFF);i++);
    return NULL;
}

int main(void){
    int i = 0;
    int err;

    while(i < 2) {
        err = pthread_create(&(tid[i]), NULL, &doSomeThing, NULL);
        if (err != 0)
            printf("\ncan't create thread: %s", strerror(err));
        else
            printf("\n Thread created successfully\n");
        i++;
    }
    sleep(5); // this is important!!
    return 0;
}
```

<!-- BELİRSİZ: doSomeThing içindeki "pthread_t id = pthread_self();" ve "pthread_equal(id, tid[0])" satırlarının bir kısmı bu karede araç çubuğunun altında; aynı satırlar 02:20:00 karesindeki çalışan kodda tam okunuyor. -->

`doSomeThing` fonksiyonu kendi kimliğini `pthread_self()` ile alır, global `tid` dizisindeki ilk kimlikle `pthread_equal` ile karşılaştırır ve birinci ya da ikinci thread olduğunu yazar. Boş `for` döngüsü bekletme içindir, ekranın hızlı akmasını yavaşlatır. Thread fonksiyonuna giden argüman ve dönüş değeri `void *` olmak zorundadır.

`sleep(5)` neden önemli? `main` de bir thread'dir; diğer thread'ler bitmeden `main` biterse program kapanır ve thread'ler yarım kalır. `sleep` olmadan çıktı yalnız "Thread created successfully" satırlarından ibaret olabilir. `sleep` ile thread mesajları da görülür. Hangi thread'in önce işlemciyi kullanacağına işletim sisteminin zamanlayıcısı (planlayıcı) karar verir; bu yüzden "ikinci thread" mesajı "birinci thread" mesajından önce de görülebilir.

### 15.3 Üçüncü örnek: pthread_exit ve pthread_join

Thread'den dönerken `return` yerine `pthread_exit` kullanılır ve döndürülecek değerin adresi verilir; ana program bu değeri `pthread_join` ile alır. `pthread_join` ilgili thread bitene kadar kesin olarak bekler. Hoca bunun `sleep`'ten daha sağlıklı olduğunu vurguladı: `sleep(5)` denir ama thread 20 saniye sürerse ana program önce kapanır.

Derste çalıştırılan kodun thread fonksiyonu (ekrandan, 02:20:00):

```c
pthread_t tid[2];
int ret1,ret2;
void* doSomeThing(void *arg) {
    unsigned long i = 0;
    pthread_t id = pthread_self();
    for(i=0; i<(0xFFFFFFFF);i++);
    if(pthread_equal(id,tid[0])) {
        printf("\n 1st thread processing done\n");
        ret1 = 100;
        pthread_exit(&ret1);
    }
    else {
        printf("\n 2nd thread processing done\n");
        ret2 = 200;
        pthread_exit(&ret2);
    }
```

Ekrandaki çıktı (ekrandan, 02:20:00):

```text
Thread created successfully
Thread created successfully
2nd thread processing done
1st thread processing done
return value from first thread is 100
return value from second thread is 200
```

<!-- BELİRSİZ: Çıktı penceresinin sol kenarı kesik; satır başları ve iki "processing done" satırının sırası karede kısmen okunuyor. -->

Ana programda iki `pthread_join` çağrısına gelindiğinde iki thread bitmeden `main`'in sonraki satırları çalışmaz. Hoca çıktıyı yorumlarken thread'lerin işlemciyi sırayla kullandığını anlattı: thread 1 birkaç satır çalıştırır, işletim sistemi onu çıkarıp thread 2'yi alır, thread 2 belki daha uzun süre çalışıp mesajını yazar, sonra thread 1 kaldığı yerden devam eder.

> **Ek bilgi (derste anlatılmadı):** Ajan aynı mantıkla bir `main` yazıp (`int *ptr[2];` ile `pthread_join(tid[0], (void**)&(ptr[0]));` ve `*ptr[0]` yazdırma) Linux'ta `-lpthread` ile derleyip çalıştırdı; dönüş değerleri 100 ve 200 olarak alındı, "processing done" satırlarının sırası çalıştırmadan çalıştırmaya değişebildi.

### 15.4 Son örnek: diziyi 5 thread ile toplamak

Son örnek hocanın bir yapay zeka aracına yazdırdığı bir koddu. Problem: 100 elemanlı iki dizi üçüncü bir diziye toplanacak; toplama işi 5 parçaya bölünecek (birinci thread 1-20, ikinci thread 21-40. elemanlar, ...); ayrıca sonucu yazdıran bir yazıcı thread olacak ve bunlar eşzamanlı çalışacak. Hoca, thread'e parametre geçirmeyi ve tür dönüştürmeyi bu derste anlatmadığı için değişkenleri global tanımladığını söyledi. Dizilerden biri 1, 2, 3, 4, ... diğeri 10, 20, 30, ... diye dolduruluyor, sonuç dizisi sıfırla başlıyordu. İşçi thread'lere başlangıç ve bitiş sınırları veriliyor, ana program bütün işçi thread'leri ve en son yazdırma thread'ini bekliyordu.

Ekranda görülen parça (ekrandan, 02:30:00):

```c
        C[i] = A[i] + B[i];
        tamamlananEleman++;

        pthread_mutex_unlock(&mutex);
    }

    pthread_exit(NULL);
}

/* Sonuç dizisini yazdıran thread */
void* yazdir(void* arg)
{
    int i;
    while(1)
    {
        pthread_mutex_lock(&mutex);

        printf("\nSonuc Dizisi:\n");

        for( i = 0; i < SIZE; i++)
        {
            printf("%4d ", C[i]);
        }
```

Ortak değişkenlere (`C` dizisi ve tamamlanan eleman sayacı) erişim `pthread_mutex_lock` ve `pthread_mutex_unlock` arasında yapılıyordu. Hoca thread'lere öncelik gibi özellikler atanabileceğini (örneğin T3'ün en yüksek öncelikli olması), ama bunun bu dersin konusu olmadığını belirtti. İş bitince thread'lerin yok edilmesini, `malloc`'tan sonra `free` kullanmaya benzetti. Program önce 100, sonra 10 elemanla çalıştırıldı; geçişler çok hızlı olduğu için sonuç hemen yazdırıldı. 8 çekirdekli bir işlemcide 5 işçi, 1 yazıcı ve `main` ile 7 thread rahatça çalışabilir.

> **Ek bilgi (derste anlatılmadı):** Mutex (karşılıklı dışlama kilidi), aynı anda yalnız bir thread'in kilitli bölgeye girmesini sağlar. Birden çok thread aynı değişkeni (burada sayaç) değiştirirken kilit kullanılmazsa artırma işlemleri birbirini ezebilir ve sonuç yanlış çıkabilir.

## Örnek Sorular

**Soru 1** (derste sözlü, 01:25:42): Rasyonel sayıları `float` ya da `double` ile tutabiliriz. Bunun dezavantajı nedir?

> **Çözüm (derste verilen anlatıma göre):** Kayan noktalı türlerde bitlerin bir kısmı üsse gider; tam sayı kısmını temsil eden bit sayısı azalır ve çok büyük sayılarda hassasiyet kaybı olur. Pay ve paydayı iki tam sayı olarak tutmak hem daha büyük değerleri tam olarak saklamaya hem de kesirli işlemleri hatasız yapmaya imkan verir.

**Soru 2** (ekrandan, 01:45:00): Bir sayı dizisinin ilk ve son elemanının yerini değiştiren bir fonksiyon yazın. `int nums[] = {5, 2, 3, 4, 1};` için `nums[0] = 1`, `nums[4] = 5` olmalıdır. Sonra fonksiyonu her türden dizi için çalışacak şekilde jenerik yapın.

> **Çözüm:** `int` için: `int tmp = arr[0]; arr[0] = arr[nelems - 1]; arr[nelems - 1] = tmp;`. Jenerik sürümde dizi `void *` olarak alınır, eleman boyutu ayrı parametre olur ve son elemanın adresi `(char *)arr + (nelems - 1) * elem_bytes` ile hesaplanıp jenerik `swap(arr, son, elem_bytes)` çağrılır. Ajan bu kodu derleyip çalıştırdı: `nums[0] = 1, nums[4] = 5`.

**Soru 3** (derste sözlü, 01:43:24): Jenerik swap'ta geçici alan için `char temp[nbytes]` gibi bir tanım yanlış değil mi; `malloc` kullanılmalı mı?

> **Çözüm (derste verildi):** Kopyalanacak veri miktarı sabit değil, çağrıya göre değişir; geçici alan `malloc` ile de ayrılabilir, sorun değildir. Slayt yalnız mantığı gösteriyor.

**Soru 4** (derste sözlü, 01:44:59): Geçici alan için `char` dizisi kullanılmasının özel bir sebebi var mı?

> **Çözüm (derste verildi):** Evet. Veri bayt bayt kopyalanır ve C'de bir bayta karşılık gelen tür `char`'dır. `int` ya da `float` 4 bayt olduğu için bayt düzeyinde işlem için uygun değildir.

**Soru 5** (derste sözlü, 01:58:29): Bir dizinin kümülatif toplamı isteniyor; dizi $1, 2, 3, 4, 5$ ise sonuç nedir ve bu iş thread'lerle doğrudan paralelleştirilebilir mi?

> **Çözüm (derste verildi):** Sonuç $1, 3, 6, 10, 15$'tir. Her eleman bir önceki toplamı kullandığı için adımlar birbirine bağlıdır; iki dizinin eleman eleman toplanması gibi doğrudan parçalara bölünemez.

**Soru 6** (ekrandan, 02:25:00): T1 40, T2 30, T3 20 birimlik işlerdir. İşletim sistemi sırasıyla T1, T3, T2, T1, T3'e en fazla 15 birimlik zaman dilimi veriyor. Her dilimin sonunda kalan işler nedir?

> **Çözüm:** 0-15 T1 (T1'de 25 kalır), 15-30 T3 (T3'te 5 kalır), 30-45 T2 (T2'de 15 kalır), 45-60 T1 (T1'de 10 kalır), 60-65 T3 (T3 biter). Kalan: T1 10, T2 15 birim.

## Dersin Toparlaması

Bu derste bir C programının birden fazla dosyaya nasıl bölündüğü baştan sona uygulandı: prototipler header dosyalarına, gerçeklemeler `.c` dosyalarına yazıldı, header'lar `#ifndef` korumasıyla çift işlenmeye karşı korundu, dosyalar komut satırında `gcc -c` ile ayrı ayrı derlenip bağlandı. Bu sürecin elle yürütülmesinin zorluğu make aracıyla çözüldü; Makefile'da hedef, bağımlılık ve TAB ile başlayan komut yapısı, makrolar, `clean` hedefi ve make'in yalnız değişen dosyaları yeniden derlemesi görüldü. Statik ve dinamik kütüphanelerin farkı, derleyici optimizasyonu ve standart kütüphaneler özetlendi; rasyonel sayı kütüphanesi üzerinden `static` yardımcı fonksiyonlar ve `assert` ile test gösterildi.

Dersin ikinci yarısında void işaretçinin cast ile kullanımı, bunun üzerine kurulan jenerik swap, swap ends ve jenerik kabarcık sıralama anlatıldı; `void *` ile tür ve boyut bilgisinin kaybolduğu, bunun bayt sayısı parametresi, `memcpy` ve `char *` aritmetiğiyle aşıldığı görüldü. Son olarak çok iş parçacıklı programlamaya giriş yapıldı: gerçek paralellik ile eşzamanlılık ayrıldı, zaman dilimi örneği çizildi ve `pthread_create`, `pthread_self`, `pthread_equal`, `pthread_exit`, `pthread_join` ve mutex kullanan örnekler çalıştırıldı. Hoca thread konusunun ayrıntılarının işletim sistemleri dersinde ele alınacağını, bu dersle yapısal programlama konularının tamamlandığını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
