# Ders 14 Çalışma Özeti: Linux'ta C Programından NASM Assembly Yordamı Çağırma

## Genel Konular

- Linux ortamında C ile assembly'yi birlikte kullanma
  - Windows'ta Visual Studio ve MASM ile yapılan işin aynısı Linux'ta komut satırından yapılır: C dosyası (`ornek.c`) ve assembly dosyası (`ornek.asm`) ayrı ayrı yazılır, ayrı ayrı derlenir, sonra birlikte bağlanır (link).
  - Editör olarak Ubuntu'da varsayılan gelen gedit kullanılır; Sublime, Visual Studio Code gibi editörler de kullanılabilir.
- Örnek problem: 1'den n'e kadar sayıların toplamı
  - C tarafı kullanıcıdan n değerini okur, `dizi[i] = i + 1` ile 1..n değerlerini içeren bir dizi oluşturur ve diziyi toplaması için assembly yordamına gönderir.
  - Assembly yordamı `Topla` dizinin elemanlarını toplar ve sonucu C'ye geri döndürür.
- C tarafında harici yordamın bildirimi
  - Derleyiciye `Topla`'nın bu dosyada olmadığını söylemek için prototip `extern` ile yazılır: `extern int Topla(int *, int);` (ekrandan, 00:19:50).
  - Assembly'deki `EXTRN` anahtar kelimesinin C karşılığı `extern`'dir.
- NASM sözdizimi (MASM ile karşılaştırma)
  - MASM'deki segmentlerin (`.data`, `.code`) NASM'deki karşılığı section'dır: `section .data`, `section .text`.
  - Yordam, adının sonuna iki nokta konarak (`Topla:`) başlatılır.
  - MASM'de başka modüllerin kullanabilmesi için `PUBLIC` denirdi; NASM'de bunun karşılığı `global Topla`'dır.
  - C'de çağrılan ad ile assembly'deki yordam adı birebir aynı olmalıdır.
- Parametrelerin yığından okunması
  - Parametreler sağdan sola yığına atılır: önce `n`, sonra dizinin adresi; ardından yakın (near) çağrının dönüş adresi (offset) gelir.
  - Yordam kullandığı registerları (EBP, ECX, EDI) yığına atar, sonra `mov ebp, esp` ile yığının tepesini EBP'ye alır ve parametrelere EBP'ye göre göreli erişir.
  - 32 bitlik modda yığındaki her eleman 4 bayttır; adresler 0, 4, 8, 12, 16, 20 diye dörder dörder ilerler.
- Fonksiyonun dönüş değeri
  - Fonksiyonun geri dönüş değeri (int, adres vb.) her zaman EAX register'ı üzerinden döner. Bu yüzden toplama EAX üzerinde yapılır ve EAX başta sıfırlanır.
- Derleme ve bağlama
  - NASM kurulu değilse `sudo apt-get install nasm` ile kurulur.
  - `nasm` ile assembly dosyası 32 bitlik nesne dosyasına (`ornek.o`) derlenir.
  - `gcc -m32` ile C dosyası 32 bitlik derlenir ve aynı komutta `ornek.o` ile bağlanır; ortaya çalıştırılabilir dosya çıkar.
  - Program 16 için 136, 5 için 15, 10 için 55 sonucunu verir.
- Assembly'nin önemi üzerine kapanış
  - Hız gerektiren, gerçek zamanlı çalışan ya da çok küçük donanımlarda çalışan yazılımlarda kritik yordamlar assembly ile yazılıp yüksek seviyeli dilden çağrılabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Dönüş değeri EAX'te döner
  - Hoca buraya "çok dikkat kesilin" diyerek dikkat çekti. Bir fonksiyonun tek bir değer döndürebilmesinin sebebi, sonucun tek bir register'da (EAX) taşınmasıdır. C tarafındaki `top = Topla(dizi, n);` ataması bu değeri EAX'ten alır.
- Parametre sırası
  - "Burası önemli" vurgusuyla: parametreler sağdan sola atıldığı için yığında önce `n`, sonra dizinin adresi bulunur. Yordamın içinde doğru ofseti bulmak buna bağlıdır.
- İki tarafta adların eşleşmesi
  - C'de `extern`, NASM'de `global` yazılmalı ve yordamın adı iki tarafta birebir aynı olmalıdır.
- 32 bit tutarlılığı
  - Assembly 32 bitlik formatta derlendiği için C de `-m32` ile 32 bitlik derlenmelidir; aksi halde register ve yığın boyutları çakışır.
- Çalıştırılabilirlik dosya uzantısıyla belirlenmez
  - Linux'ta bir dosyanın çalıştırılabilir olması uzantısına değil, "çalıştırılabilir" işaretinin set olmasına bağlıdır; `ls` çıktısında bu dosyalar yeşil görünür.

## Kısa Tekrar Notları

- Linux'ta akış: `ornek.c` + `ornek.asm` yaz → `nasm` ile `ornek.o` üret → `gcc -m32 ornek.c ornek.o -o <çıktı>` ile derle ve bağla → `./<çıktı>` ile çalıştır.
- C: `extern int Topla(int *, int);` | NASM: `global Topla`.
- MASM `segment` = NASM `section`; kod kesimi `section .text`.
- Yordam etiketi: `Topla:`.
- Parametreler sağdan sola: yığında yukarıdan aşağıya `n`, dizi adresi, dönüş adresi, sonra saklanan registerlar.
- 3 register saklanıp `mov ebp, esp` yapılınca: dizi adresi `[ebp+16]`, n `[ebp+20]`.
- Dönüş değeri EAX'te; toplamadan önce EAX sıfırlanır.
- Döngü: ECX = n, `add eax, [edi]`, `add edi, 4`, `loop`.
- 64 bitlik registerlar R öneklidir (RAX, RBX, ...); ayrıca R8–R15 gibi ek registerlar vardır.

## Detaylı Açıklamalar

Bu bölümde, önceki kısımda Windows'ta Visual Studio ve MASM ile yapılan "yüksek seviyeli dilden assembly yordamı çağırma" işinin Linux karşılığı gösterildi. Hoca Ubuntu'da bir klasör açıp iki dosya oluşturdu: C ana programı `ornek.c` ve assembly yordamını içeren `ornek.asm`. Editör olarak gedit kullanıldı; derleme ve bağlama komut satırından yapıldı.

C tarafındaki program ekranda şu haliyle görüldü (ekrandan, 00:29:50):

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

Program kullanıcıdan n değerini okur, 1'den n'e kadar sayıları diziye koyar ve toplama işini `Topla` adlı assembly yordamına bırakır. `int dizi[n]` gibi boyutu çalışma anında belirlenen dizi tanımı GCC'nin yeni sürümlerinde kullanılabilir. Bu C kodu, `Topla` yerine geçici bir C fonksiyonuyla `gcc -Wall` ile uyarısız derlendi ve 16, 5, 10 girdileri için 136, 15, 55 sonucunu verdi (ajan tarafından test edildi; asıl assembly yordamıyla bağlanarak denenmedi).

Assembly tarafında NASM sözdizimi kullanılır. MASM'de `.data` ve `.code` ile tanımlanan segmentlerin yerini NASM'de `section .data` ve `section .text` alır; ikisi aynı kavramdır, yalnız sözdizimi farklıdır. Bu örnekte ek veri gerekmediği için veri kesimine bir şey yazılmaz. Yordam `Topla:` etiketiyle başlar ve başka modüllerden görülebilmesi için `global Topla` ile dışa açılır (MASM'deki `PUBLIC`'in karşılığı).

Yordamın içinde önce kullanılacak registerlar (EBP, döngü sayacı ECX ve dizi göstergesi EDI) yığına atılır, sonra `mov ebp, esp` yapılır. Bu durumda yığın şöyledir (her satır 4 bayt):

| EBP'ye göre | İçerik |
|---|---|
| +0 | saklanan EDI |
| +4 | saklanan ECX |
| +8 | saklanan EBP |
| +12 | dönüş adresi (near çağrı, offset) |
| +16 | dizinin adresi |
| +20 | n |

Bu yüzden dizinin adresi `[ebp+16]`'dan EDI'ye, eleman sayısı `[ebp+20]`'den ECX'e alınır. Hoca ofsetleri başta boş bırakıp yazdı, sonra NASM'nin verdiği hatayla birlikte 16 ve 20 değerlerini yerleştirdi. Toplam EAX'te tutulur, çünkü fonksiyonun dönüş değeri EAX üzerinden döner; EAX başta sıfırlanır, her adımda `[edi]` eklenir, EDI 4 artırılır ve `loop` ile ECX sıfır olana kadar dönülür. Sonunda registerlar ters sırayla geri alınır ve `ret` ile dönülür.

<!-- BELİRSİZ: ornek.asm dosyasının tam içeriği hiçbir karede görünmüyor; komut sırası ve register adları altyazıdaki anlatımdan çıkarıldı. -->

Derleme için `nasm` 32 bitlik formatla çağrılır ve `ornek.o` nesne dosyası üretilir. Ardından `gcc -m32` ile C dosyası derlenir ve aynı komutta `ornek.o` ile bağlanır; sonuç çalıştırılabilir bir dosyadır. Çalıştırılınca 16 girdisi için 136, 5 için 15, 10 için 55 çıktısı alındı. Bunlar $\sum_{i=1}^{n} i = \frac{n(n+1)}{2}$ formülüyle uyumludur.

<!-- BELİRSİZ: nasm komutundaki format adı (büyük olasılıkla elf32) ve çıktı dosyasının adı altyazıdan net okunmuyor; terminalin derleme anı karelerde görünmüyor. -->

Dersin sonunda 64 bitlik registerlar soruldu: 64 bitlik registerlar R önekiyle (RAX, RBX, ...) kullanılır, bunların E önekli 32 bitlik alt parçaları da kullanılabilir; ayrıca R11, R12 gibi ek registerlar vardır. Hoca son olarak, işlemci hızlarının artık eskisi kadar hızlı artmadığını, makine öğrenmesi ve görüntü işleme gibi alanlarda ya da gerçek zamanlı ve çok küçük donanımlarda hıza ihtiyaç duyulduğunda kritik yordamların assembly ile yazılıp yüksek seviyeli dilden çağrılabileceğini vurguladı. Dersin asıl kazanımı, bütün programların çalıştırılmadan önce makine diline dönüştürüldüğünü ve bilgisayarın yalnız bundan anladığını içselleştirmektir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
