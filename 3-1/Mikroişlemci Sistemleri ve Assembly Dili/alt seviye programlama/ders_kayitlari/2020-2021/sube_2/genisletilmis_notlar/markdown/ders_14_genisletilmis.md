# Ders 14 Genişletilmiş Notu: Linux'ta C Programından NASM Assembly Yordamı Çağırma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Linux tarafına geçiş: amaç ve çalışma ortamı
- 2. C ana programı
- 3. NASM ile assembly yordamı
- 4. Parametrelere yığından erişim
- 5. Dönüş değeri ve toplama döngüsü
- 6. Derleme, bağlama ve çalıştırma
- 7. 64 bitlik registerlar ve assembly'nin yeri
- Örnek Sorular
- Dersin Toparlaması

## 1. Linux tarafına geçiş: amaç ve çalışma ortamı

Dersin bu bölümü, önceki bölümde Windows'ta Visual Studio ve Microsoft Assembler (MASM) ile yapılan işin Linux karşılığını gösterir: bir C programının içinden, ayrı bir dosyada yazılmış bir assembly yordamını çağırmak. Mantık aynıdır; değişen yalnızca araçlar ve assembly sözdizimidir.

Hoca örneği basit tutar: bir dizinin elemanlarını toplayan bir assembly yordamı. Bunun için bir çalışma klasörü açılır ve içinde iki dosya oluşturulur: C ana programı `ornek.c` ve assembly yordamını içeren `ornek.asm` (ekrandan, 00:24:50). Editör olarak Ubuntu'da varsayılan gelen gedit kullanılır. Hoca, Linux'ta Sublime ya da Visual Studio Code gibi alışılmış editörlerin de kullanılabileceğini belirtir. Derleme ve bağlama işlemleri ise tamamen komut satırından yapılır.

## 2. C ana programı

Programın kurgusu şudur: kullanıcıya "birden kaça kadar sayıları toplamak istiyorsunuz?" diye sorulur, kullanıcı n değerini girer ve 1'den n'e kadar olan sayıları toplayan bir assembly yordamı çağrılır. Süre ölçümü gibi ek bir iş yapılmadığı için yalnız standart giriş-çıkış kütüphanesi (`stdio.h`) yeterlidir.

Hoca önce `main` fonksiyonunu ve `return 0;` satırını yazar, sonra değişkenleri tanımlar (ekrandan, 00:14:50). Ardından n kullanıcıdan okunur, dizi oluşturulur ve bir `for` döngüsüyle dizinin i'nci elemanına `i + 1` konur; böylece dizi 1, 2, ..., n değerlerini tutar. Boyutu çalışma anında belli olan `int dizi[n]` tanımının GCC'nin yeni sürümlerinde kullanılabildiğini söyler.

Toplama işi `Topla` adlı assembly yordamına bırakılır; yordama dizi ve n gönderilir, dönen sonuç `top` değişkenine atanır ve ekrana yazılır. Ancak derleyici `Topla`'yı bu dosyada bulamayacağı için ona bunun dışarıda olduğunu söylemek gerekir. Bu yüzden dosyanın başına prototip `extern` ile yazılır: bir tamsayı göstericisi ve bir tamsayı alan, tamsayı döndüren bir fonksiyon. Hoca, assembly'de bu iş için `EXTRN` (arada ikinci bir "e" olmadan) yazıldığını, C'de ise `extern` yazıldığını hatırlatır.

Programın son hali ekranda şöyledir (ekrandan, 00:29:50):

```c
#include <stdio.h>

extern int Topla(int *, int);

int main(){
    int i, top, n;
    printf("Birden kaca kadar sayilari toplamak istiyorsunuz: ");
    scanf("%d", &n);
    int dizi[n];
    for(i = 0; i < n; i++)
        dizi[i] = i + 1;

    top = Topla(dizi, n);

    printf("Toplam: %d\n", top);
    return 0;
}
```

Bu kod, `Topla` yerine geçici bir C fonksiyonu konarak `gcc -Wall` ile uyarısız derlendi; 16, 5 ve 10 girdileri için 136, 15 ve 55 sonucunu verdi (ajan tarafından test edildi; asıl assembly yordamıyla bağlanarak denenmedi, çünkü test ortamında NASM ve 32 bitlik kütüphaneler yoktu).

## 3. NASM ile assembly yordamı

Assembly dosyası yine gedit ile açılır. Burada NASM (Netwide Assembler) kullanıldığı için sözdizimi MASM'den biraz farklıdır, ama temel yapı çok benzerdir.

### 3.1 Segment yerine section

8086 ve MASM ile çalışırken program segmentlere ayrılıyordu; Visual Studio ortamında segmentler nokta ile (`.data`, `.code`) yazılıyordu. NASM'de segment yerine section kullanılır ve ikisi aynı işe karşılık gelir. Biri Microsoft Assembler sözdizimi, diğeri Netwide Assembler sözdizimidir.

- Veri kesimi: `section .data`. Bu örnekte harici bir yordam yazıldığı için ayrıca veri tanımlamaya gerek yoktur.
- Kod kesimi: `section .text`.

### 3.2 Yordam etiketi ve global bildirimi

Yordam, adının sonuna iki nokta konarak tanımlanır (`Topla:`); bu satırın altından itibaren yordamın komutları yazılır.

C tarafında `extern` ile "bu fonksiyon dışarıda" denildiği gibi, assembly tarafında da yordamın dışarıya açılması gerekir. MASM'de başka segmentlerdeki ve modüllerdeki yordamların kullanabilmesi için `PUBLIC` deniyordu; NASM'de bunun karşılığı `global Topla` yazmaktır. Burada dikkat edilmesi gereken nokta, C tarafında çağrılan ad ile assembly'deki yordam adının birebir aynı olmasıdır.

## 4. Parametrelere yığından erişim

### 4.1 Parametrelerin sırası

Yordamın yapacağı ilk iş, C'nin gönderdiği parametreleri yığından (stack) bulmaktır. Hoca bunun için önce gönderme sırasını hatırlatır: parametreler sağdan sola gönderilir. `Topla(dizi, n)` çağrısında önce `n`, sonra dizinin adresi yığına atılır.

> **Hocanın vurgusu:** "Burası önemli": önce n gönderilir, ondan sonra dizi gönderilir. Yığının içindeki ofsetleri doğru bulmak bu sıraya bağlıdır.

Hoca bu sırayı C dosyasının altına bir yorum bloğu içinde aşağıdan yukarıya doğru yazarak gösterir: en altta `n`, onun üstünde `dizi` (ekrandan, 00:19:50). Bunların üzerine çağrının dönüş adresi gelir. Bu tarz yordamlar her zaman yakın (near) tipte çağrıldığı için yığına yalnız bir ofset değeri atılır.

### 4.2 Registerların saklanması ve EBP

Yordamın içinde kullanılacak registerlar da yığına atılır. Hoca döngü için ECX'i, dizinin üzerinde ilerlemek için EDI'yi kullanacağını söyler; bunlara EBP de eklenir. Komutlar şu sırayla yazılır: `push ebp`, `push ecx`, `push edi`. Hoca, kod uzayınca karışmaması için geri alma komutlarını da hemen ters sırayla yazar: `pop edi`, `pop ecx`, `pop ebp`. Registerlar yığına atıldıktan sonra `mov ebp, esp` ile yığının tepesi EBP'ye alınır; bundan sonra parametrelere EBP'ye göre göreli olarak erişilir.

### 4.3 Ofsetlerin hesabı

Hoca önce 16 bitlik (word) yığın düşünülse adreslerin ikişer ikişer artacağını, ama burada 32 bitlik çalışıldığı için dörder dörder sayılması gerektiğini belirtir. Üç register saklandıktan ve `mov ebp, esp` yapıldıktan sonra yığın şöyledir:

| EBP'ye göre | İçerik |
|---|---|
| +0 | saklanan EDI |
| +4 | saklanan ECX |
| +8 | saklanan EBP |
| +12 | dönüş adresi (near çağrı, offset) |
| +16 | dizinin adresi |
| +20 | n |

Buna göre dizinin adresi `[ebp+16]`'dan EDI'ye, dizinin boyutu `[ebp+20]`'den ECX'e alınır. Hoca bu değerleri önce kesinleştirmeyip `ebp + x` biçiminde bırakır, çünkü başka register da kullanırsa ofsetlerin değişeceğini söyler. Altyazıya göre ilk derleme denemesinde bu yerler tanımsız kaldığı için NASM hata verir; hoca 16 ve 20 değerlerini yerleştirip yeniden derler.

## 5. Dönüş değeri ve toplama döngüsü

### 5.1 Fonksiyonun sonucu EAX'te döner

Önceki bölümdeki yordam geriye bir şey döndürmüyordu (`void`); bu yordam ise bir tamsayı döndürür. Hoca burada özellikle dikkat ister ve C derslerinden bilinen bir kısıtı hatırlatır: bir fonksiyon `return` ile birden fazla değer döndüremez. Bunun sebebi, çağrılan yordamın geri dönüş değerinin, ister tamsayı ister float ister bir değişkenin adresi olsun (adres de 4 baytlık bir tamsayıdır), her zaman AX ailesinden bir register üzerinden, yani 32 bitte EAX üzerinden dönmesidir. C tarafındaki `top = Topla(dizi, n);` ataması, yordam bittiğinde EAX'te bulunan değeri `top` değişkenine koyar.

> **Hocanın vurgusu:** "Lütfen çok dikkat kesilin": geri dönüş değeri olan bir yordamda sonuç her zaman EAX üzerinden döner. Bu yüzden bütün toplama işlemi EAX üzerinde yapılır.

### 5.2 Toplama

EAX toplamayı tutacağı için başta sıfırlanır. Sonra EDI'nin gösterdiği eleman EAX'e eklenir, EDI 4 artırılarak bir sonraki elemana geçilir ve `loop` komutuyla ECX sıfır olana kadar bu tekrarlanır. Hoca, toplamın taşmayacağını varsaydığını, taşma ihtimali varsa elde (carry) ile toplamanın gerektiğini ekler. Döngü bitince bütün elemanların toplamı EAX'tedir; registerlar ters sırayla geri alınır ve `ret` çalıştığı anda yordam bu değerle C'ye döner.

Anlatıma göre yordamın gövdesi aşağıdaki yapıdadır. Dosyanın kendisi hiçbir karede görünmediği için bu blok altyazıdaki anlatımdan kurulmuştur; derste yazılan kodla satır satır aynı olmayabilir ve test ortamında NASM bulunmadığı için derlenmemiştir.

<!-- BELİRSİZ: ornek.asm'nin tam içeriği karelerde görünmüyor; EAX'in sıfırlanma komutu (xor/mov), etiket adı ve satır sırası anlatımdan çıkarıldı. -->

```text
global Topla

section .data

section .text
Topla:
        push ebp
        push ecx
        push edi
        mov  ebp, esp
        mov  edi, [ebp+16]    ; dizinin adresi
        mov  ecx, [ebp+20]    ; n
        mov  eax, 0           ; toplam (dönüş değeri)
dongu:  add  eax, [edi]
        add  edi, 4
        loop dongu
        pop  edi
        pop  ecx
        pop  ebp
        ret
```

Mantığın sayısal kontrolü: n = 16 için dizi 1..16'dır ve toplam $\sum_{i=1}^{16} i = \frac{16 \cdot 17}{2} = 136$ olur; aynı şekilde n = 5 için 15, n = 10 için 55 çıkar. Bu değerler programın derste verdiği çıktılarla aynıdır (python ile doğrulandı).

## 6. Derleme, bağlama ve çalıştırma

### 6.1 Assembly dosyasının derlenmesi

Derleme için yeni bir terminal sekmesi açılır. `nasm` parametresiz çalıştırılınca girdi dosyası verilmediğini söyler; bu, NASM'nin kurulu olduğunu gösterir. Hoca, NASM'nin bazı Linux dağıtımlarında varsayılan olarak gelmediğini, kurulu değilse `sudo apt-get install nasm` ile kurulabileceğini söyler.

NASM ile assembly dosyası bir nesne dosyasına derlenir. Format olarak 32 bitlik format seçilir; NASM 64 bitlik formatta da derleyebilir, ama örnekteki kod 32 bitlik registerlarla (EAX, ECX, ...) yazılmıştır. Çıktı dosyasının adı `ornek.o`, derlenecek dosya `ornek.asm`'dir. Komut büyük olasılıkla şu biçimdedir:

```text
nasm -f elf32 -o ornek.o ornek.asm
```

<!-- BELİRSİZ: format adı altyazıda yalnız "32 bitlik format" diye geçiyor; elf32 büyük olasılıktır, ekranda görünmüyor. -->

Derleme bitince `ls` ile listelenince `ornek.o` adlı bir nesne dosyasının oluştuğu görülür. Hoca, C kodunun derlenmesinde de benzer bir nesne dosyasının oluştuğunu hatırlatır.

### 6.2 C dosyasının derlenmesi ve bağlama

Sıradaki adım iki nesne dosyasını birlikte bağlamaktır (link). C dosyası `gcc` ile derlenir; GCC'ye `-m32` parametresi verilerek 32 bitlik derlemesi söylenir. Bunun sebebi registerların ve yığın boyutlarının iki taraf arasında çakışmamasıdır. Aynı komuta `ornek.o` da eklenir; GCC önce `ornek.c`'yi derleyip nesne dosyası oluşturur, ardından bunu `ornek.o` ile bağlar ve verilen adla çalıştırılabilir dosyayı üretir. Hoca bunu, MASM tarafında bağlarken dosyaların artı işaretiyle birlikte verilmesine benzetir.

```text
gcc -m32 ornek.c ornek.o -o <çıktı_adı>
```

<!-- BELİRSİZ: çıktı dosyasının adı altyazıda bozuk ("asp son"); ekranda görünmüyor. -->

### 6.3 Çalıştırılabilir dosya

`ls` ile listelenince üretilen dosyanın yeşil renkte gösterildiği görülür; bu, dosyanın çalıştırılabilir olduğunu gösterir. Hoca, Linux'ta bir dosyanın çalıştırılabilirliğinin uzantısına bağlı olmadığını, dosyanın "çalıştırılabilir mi" işaretinin set olmasına bağlı olduğunu anlatır.

> **Ders sonrası not:** Hoca bu işaretin dosyanın başlığında (header) bulunan bir bit olduğunu söyledi; büyük olasılıkla kastedilen, dosya sisteminde tutulan "x" (execute) izin bitidir. Bu bit dosyanın içeriğinde değil, dosya sistemi kaydında tutulur ve `chmod +x` ile değiştirilir; `ls` renklendirmesi de bu izne göre yapılır.

Program `./<çıktı_adı>` ile çalıştırılır. Program "Birden kaca kadar sayilari toplamak istiyorsunuz:" diye sorar. Derste denenen değerler:

| Girdi (n) | Çıktı |
|---|---|
| 16 | 136 |
| 5 | 15 |
| 10 | 55 |

Böylece C'den çağrılan ve alt tarafta assembly ile toplama yapan yordamın Linux'ta da çalıştığı görülür.

## 7. 64 bitlik registerlar ve assembly'nin yeri

### 7.1 64 bitlik registerlar

Dersin sonunda bir öğrenci 64 bit için yalnız R öneki ekleyerek kod yazılıp yazılamayacağını sordu (ayrıntı Örnek Sorular bölümünde). Hoca, 64 bitlik registerların R önekli (RAX, RBX gibi) olduğunu, bunların E önekli 32 bitlik versiyonlarının da kullanılabildiğini ve ayrıca R11, R12 gibi ek registerların bulunduğunu, böylece 64 bitlik modda daha geniş bir register kullanımının mümkün olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** x86-64 mimarisinde 16 genel amaçlı 64 bitlik register vardır: RAX, RBX, RCX, RDX, RSI, RDI, RBP, RSP ve yeni eklenen R8–R15. EAX, 64 bitlik RAX'in alt 32 bitidir; R8–R15'in alt 32 bitlerine R8D–R15D adlarıyla erişilir.

### 7.2 Assembly neden hâlâ önemli

Hoca kapanışta assembly'nin yerini şöyle anlatır: işlemcilerin hızı artık eskisi gibi kısa sürede büyük sıçramalar yapmıyor; makine öğrenmesi, yapay zekâ, görüntü işleme gibi alanlarda programların çalışma süreleri günlerce sürebiliyor. Hıza ihtiyaç duyulduğunda ya da gerçek zamanlı çalışması gereken bir sistemde akla assembly gelmelidir. Örneğin Python'da yazılmış ve 10 saniye süren bir sıralama fonksiyonu, kritik kısmı assembly ile yazılıp yüksek seviyeli dilden çağrılarak hızlandırılabilir; bu durumda kontrol tamamen programcıdadır.

Hocanın verdiği bir diğer örnek, kalp pili ya da insan damarlarında gezen minik robotlar gibi çok küçük donanımlardır: <!-- BELİRSİZ: "kalp pili" altyazıda bozuk yazılmış ("kart pili"); bağlamdan çıkarıldı. --> bu kadar kısıtlı donanımlarda Java gibi bir dille yazmak mümkün değildir ve alt seviye programlamaya ihtiyaç duyulur.

> **Hocanın vurgusu:** Dersin asıl amacı, alt seviyede neler olduğunu görmek; bütün programların çalıştırılmadan önce makine diline dönüştürüldüğünü ve bilgisayarın yalnızca bundan anladığını idrak etmek ve içselleştirmektir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:24:50): Assembly yordamının sonunda `ret` yerine `ret 4` gibi bir sayı yazmamız gerekmiyor mu?

Soru derste iki kez soruldu, hoca ise o sırada derleme adımına geçtiği için doğrudan cevaplamadı.

> **Çözüm (derste verilmedi):** GCC'nin 32 bitte varsayılan çağırma kuralı (cdecl) ile parametreleri yığından çağıran taraf (C kodu) temizler. Bu yüzden yordam yalnız `ret` ile döner; `ret n` biçimi, yığını çağrılan yordamın temizlediği kurallarda (örneğin stdcall ya da Pascal kuralı) kullanılır. Bu örnekte `ret 8` yazılsaydı yığın iki kez temizlenmiş olurdu ve program büyük olasılıkla hatalı çalışırdı.

**Soru 2** (derste sözlü, 00:33:00): 64 bit için registerların başına yalnız R ekleyerek kod yazabilir miyiz?

**Cevap:** Evet, R önekli 64 bitlik registerlar (RAX, RBX, ...) kullanılabilir. Ancak 64 bitlik modda E önekli 32 bitlik versiyonlar da kullanılabilir ve ayrıca R11, R12 gibi ek registerlar vardır; bunlar da bilinmeli ve kullanılabilir.

**Soru 3** (ekrandan, 00:29:50): Ekrandaki `ornek.c` programı ve `Topla` yordamıyla çalıştırılan program 16, 5 ve 10 girdileri için ne yazdırır?

**Cevap (derste çalıştırıldı):** `Topla` dizinin elemanlarını, yani 1..n sayılarını toplar. Sonuç $\frac{n(n+1)}{2}$'dir: n = 16 için `Toplam: 136`, n = 5 için `Toplam: 15`, n = 10 için `Toplam: 55`.

## Dersin Toparlaması

Bu bölümde, yüksek seviyeli bir dilden assembly yordamı çağırmanın Linux'taki karşılığı adım adım görüldü. C tarafında harici yordam `extern` ile bildirilir; NASM tarafında yordam `global` ile dışa açılır, kod `section .text` içinde `Topla:` etiketiyle yazılır. Parametreler sağdan sola yığına atıldığı için, saklanan registerlar ve dönüş adresinden sonra dizinin adresi `[ebp+16]`, eleman sayısı `[ebp+20]` konumundadır. Fonksiyonun dönüş değeri her zaman EAX üzerinden döndüğünden toplama EAX'te yapılır. Assembly dosyası NASM ile 32 bitlik nesne dosyasına derlenir, C dosyası `gcc -m32` ile derlenip bu nesne dosyasıyla bağlanır ve çalıştırılabilir dosya elde edilir.

Böylece hem Windows'ta Visual Studio ve MASM ile hem de Linux'ta GCC ve NASM ile yüksek seviyeli dilden assembly yordamı çağırma görülmüş oldu; satır içi (inline) assembly ise dönemin ilk haftalarında işlenmişti. Farklı derleyici ve ortamlarda sözdizimi değişse de yığın, parametre sırası ve dönüş register'ı gibi temel kavramlar aynı kalır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
