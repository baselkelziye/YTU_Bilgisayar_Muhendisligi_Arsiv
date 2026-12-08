# Ders 14 (2. kayıt) Genişletilmiş Notu: C Programından Harici Assembly Yordamı Çağırma (Visual Studio)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Assembly ve yüksek seviyeli diller
- 2. C tarafı: selection sort ve süre ölçümü
- 3. Ayrıştırılmış kod (disassembly) penceresi
- 4. Assembly yordamının yazılması
- 5. Yığın hesabı: parametrelere erişim
- 6. Visual Studio'da .asm dosyasının derlenmesi ve sonuçlar
- 7. Çağırma sırasında yığının izlenmesi ve yığın temizliği
- 8. Son sorular: near/far çağrı ve ortak yığın
- Örnek Sorular
- Dersin Toparlaması

## 1. Assembly ve yüksek seviyeli diller

Dersin konusu assembly dilinin yüksek seviyeli dillerle birlikte kullanımıdır. Assembly Pascal gibi pek çok dille birlikte kullanılabilir; bu derste C ile nasıl kullanıldığı üzerinde duruldu.

Önceki haftalarda Visual Studio'da C kodunun içine satır içi (inline) assembly yazılmıştı. Bu kez yaklaşım farklıdır: assembly kodu ayrı bir dosyada, etiketleri ve yordam (procedure) adıyla baştan sona yazılır ve C tarafından sıradan bir C fonksiyonu gibi çağrılır.

Platform bağımsızlığını görmek için konu iki kısma ayrıldı. Bu kayıttaki birinci kısım Windows'ta Visual Studio ve Microsoft Assembler (MASM) ile yapıldı. İkinci kısımda Linux (Ubuntu) terminalinden kurulabilen NASM (Netwide Assembler) kullanılacak; onun sözdizimi biraz farklıdır.

Örnek olarak bir sıralama seçildi: aynı selection sort hem C'de hem assembly'de yazılacak, adım adım çalıştırılacak ve süreleri karşılaştırılacak.

## 2. C tarafı: selection sort ve süre ölçümü

### 2.1 Proje ve ana program

Visual Studio'da boş bir proje açıldı ve projeye bir C++ dosyası eklendi. C++ dosyasına C kodu da yazılabildiği için kod C olarak yazıldı. `stdio.h`, `stdlib.h` ve süre ölçümü için `time.h` eklendi.

Dizi `const int n` elemanlıdır ve 1'den n'e kadar küçükten büyüğe doldurulur. Amaç onu büyükten küçüğe sıralamaktır. Süre ölçmek için `time.h`'deki `clock()` bir kronometre gibi kullanılır: sıralamadan hemen önce ve hemen sonra çağrılır, aradaki fark alınır. `clock()` saat tıkı (clock tick) cinsinden değer döndürür; `CLOCKS_PER_SEC`'e bölünerek saniyeye çevrilir. Bölme kesirli olsun diye fark `double`'a dönüştürülür.

Derste yazılan ana program şöyleydi (ekrandan, 00:25:00 ve 00:30:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

const int n = 10;

void SelSortC(int *, int);

int main() {
    int dizi[n];
    int i;
    double sure;
    clock_t bas, bit;
    for (i = 0; i < n; i++)
        dizi[i] = i + 1;

    printf("Dizinin siralamadan once ilk elemani: %d, son elemani: %d\n", dizi[0], dizi[n - 1]);

    bas = clock();

    SelSortC(dizi, n);

    bit = clock();

    sure = (double) (bit - bas) / CLOCKS_PER_SEC;

    printf("Dizinin siralamadan sonra ilk elemani: %d, son elemani: %d\n", dizi[0], dizi[n - 1]);
    printf("Toplam sure: %.2f\n", sure);

    system("PAUSE");
    return 0;
}
```

İlk çalıştırmada `printf` içinde `dizi[i]` yazılmıştı (ekrandan, 00:25:00). Döngü bittikten sonra `i` değeri `n` olduğu için bu yanlış bir eleman okur; hoca bunu fark edip ilk eleman için `dizi[0]` yazdı.

### 2.2 SelSortC fonksiyonu

Fonksiyon geriye değer döndürmez; dizinin adresini (`int *`) ve eleman sayısını (`int`) alır. Değişkenler `i`, `j`, `tmp` ve `max`'tır (ekrandan, 00:25:00):

```c
void SelSortC(int *dizi, int n) {
    int i, j, tmp, max;
    for (i = 0; i < n - 1; i++) {
        max = i;
        for (j = i + 1; j < n; j++)
            if (dizi[j] > dizi[max])
                max = j;
        tmp = dizi[max];
        dizi[max] = dizi[i];
        dizi[i] = tmp;
    }
}
```

Her dış turda kalan kısmın en büyük elemanının indisi bulunur ve `i`'inci elemanla takas edilir. Böylece dizi büyükten küçüğe sıralanır. Fonksiyonun son satırları karede kısmen görünüyor; takas adımları hocanın anlatımından tamamlandı. Kod ajan tarafından `gcc -Wall` ile (dizi boyutu sabit 10 verilerek) derlenip çalıştırıldı: çıktı önce "1, 10", sonra "10, 1" oldu.

> **Hocanın vurgusu:** Sınavlarda farklı sıralama yöntemleri soruluyor. Diziyi tek döngüyle sıralayabileceğini düşünüp böyle bir "optimizasyon" deneyenler oluyor; bu doğru değildir, okuması da zordur ve puan kaybettirir. Sıralamada çift döngü kullanılmalıdır.

### 2.3 C sürümünün sonuçları

10 elemanla denendiğinde ilk eleman 1, son eleman 10 iken sıralamadan sonra ilk eleman 10, son eleman 1 oldu. Süre farkını görebilmek için `n = 100000` yapıldı. Bu durumda C sürümü **12,46 saniye** sürdü. Hoca öğrencilerin selection sort'u kendi yöntemleriyle iyileştirip denemelerini önerdi; ama karşılaştırma için bu değerin akılda tutulmasını istedi.

## 3. Ayrıştırılmış kod (disassembly) penceresi

Assembly yordamına geçmeden önce, C'nin parametreleri nasıl aktardığını görmek için `SelSortC` çağrısına bir kesme noktası (breakpoint) konup hata ayıklama başlatıldı. Hata ayıklama menüsünden "Ayrıştırılmış Kod" (disassembly) penceresi açıldı. Kodu daha temiz görmek için Release kipine geçildi.

Hoca dersin başından beri söylenen bir noktayı tekrarladı: bütün diller çalıştırılmadan önce makine düzeyine, yani assembly karşılığına dönüştürülür. Disassembly penceresinde C satırlarının altında derleyicinin ürettiği komutlar görünür ve adım adım çalıştırılabilir. Release kipinde derleyici `SelSortC`'yi `main`'in içine gömmüştü. Ekranda şu komutlar görüldü (ekrandan, 00:35:00):

```text
SelSortC(dizi, n);
8D 5F 01          lea    ebx,[edi+1]
8B F7             mov    esi,edi
8B D3             mov    edx,ebx
81 FB A0 86 01 00 cmp    ebx,186A0h
7D 18             jge    main+0F8h
8B 44 94 38       mov    eax,dword ptr [esp+edx*4+38h]
8B CA             mov    ecx,edx
3B 44 B4 38       cmp    eax,dword ptr [esp+esi*4+38h]
0F 4E CE          cmovle ecx,esi
42                inc    edx
8B F1             mov    esi,ecx
81 FA A0 86 01 00 cmp    edx,186A0h
7C E8             jl     main+0E0h
8B 44 BC 38       mov    eax,dword ptr [esp+edi*4+38h]
8B 4C B4 38       mov    ecx,dword ptr [esp+esi*4+38h]
89 44 B4 38       mov    dword ptr [esp+esi*4+38h],eax
89 4C BC 38       mov    dword ptr [esp+edi*4+38h],ecx
8B FB             mov    edi,ebx
81 FF 9F 86 01 00 cmp    edi,1869Fh
7C BF             jl     main+0D1h
```

Burada `186A0h` = 100000 (`n`), `1869Fh` = 99999 (`n - 1`) değeridir. Derleyici diziye `esp` tabanlı adreslerle erişiyor, en büyük elemanın indisini `cmovle` ile seçiyor ve döngü sınırını sabit olarak gömüyor.

**Soru:** Soldaki onaltılık sayılar neyi belirtiyor?

**Cevap:** Komutun makine kodu (object code) karşılığını. Örneğin `lea ebx,[edi+1]` komutunun karşılığı `8D 5F 01`'dir. Çalıştırılabilir dosya sonunda birler ve sıfırlardan oluşur; onaltılık gösterim bunun kısa yazılışıdır ve kolayca ikiliğe çevrilebilir.

Pencerede kod baytlarını, adresleri, sembol adlarını ve satır numaralarını gösterme seçenekleri de vardır.

32 bitlik kodda tek fark yazmaçların başına E gelmesidir. `BX` 16 bit iken `EBX` 32 bittir. Ek bir yazmaç yoktur; `ECX` yine döngü sayacıdır. Yani derste öğrenilen komutlarla derleyicinin ürettiği kod okunabilir. Hoca, madem kod assembly'ye dönüştürülüyor, bu karşılığı kendimiz yazalım diyerek bir sonraki adıma geçti.

## 4. Assembly yordamının yazılması

### 4.1 C tarafındaki bildirim

Assembly yordamı için de C'de bir prototip yazılır. Ancak bu fonksiyonun gövdesi C dosyasında değildir; başka bir yerde yazılıp C koduyla birlikte bağlanacaktır. Bunu belirtmek için başına `extern "C"` eklenir (ekrandan, 00:30:00):

```c
void SelSortC(int *, int);
extern "C" void SelSortASM(int *, int);
...
//SelSortC(dizi, n);
SelSortASM(dizi, n);
```

Çağrı, C fonksiyonu çağırır gibi yapılır. Projeye yeni bir öğe olarak `selsort.asm` dosyası eklenir (ad serbesttir).

> **Ek bilgi (derste anlatılmadı):** Kaynak dosya `.cpp` olduğu için C++ derleyicisi fonksiyon adlarını tür bilgisiyle süsler (name mangling). `extern "C"` bu süslemeyi kapatır; böylece bağlayıcı, assembly dosyasındaki `SelSortASM` adını C kodundaki çağrıyla eşleyebilir.

### 4.2 Dosya yapısı

Hoca, yordamın gövdesini geçen dönem öğrencilerle birlikte yazdıkları koddan kopyaladı; dosyanın başındaki tanımları ise anlatarak yazdı:

- `.586`: Kodun 586 ailesi (yeni nesil x86) işlemciler için olduğunu söyler.
- `.model flat,c`: Bellek modeli düz (flat) modeldir; `c` de C dili kurallarının kullanılacağını belirtir.
- `.stack 100h`: Yığın kesimi tanımıdır; bu kadarı yeterlidir.
- `.data`: Veri kesimi tanımı; değişken varsa buraya yazılır (bu örnekte yok).
- `.code`: Bundan sonrası kod kesimidir.
- Dosya `END` ile biter; yordam da `ENDP` ile kapatılır.

Hoca flat modeli ilk haftalarda geçen iki bellek erişim biçimiyle ilişkilendirdi: 8086'nın gerçek kipinde (real mode) belleğin her yerine erişilebilir; flat modelde, yani korumalı kipte (protected mode) belleğin her adresine programcının istediği gibi erişmesine izin verilmez.

### 4.3 Yordamın kodu

Derste kullanılan yordam şudur (ekrandan, 00:45:00 ve 00:50:00; son iki satır karede görünmüyor, anlatıma göre eklendi):

```asm
.586
.model flat,c
.stack 100h
.data
.code
SelSortASM  PROC NEAR
            PUSH EBP
            PUSH ECX
            PUSH EDI
            PUSH ESI
            PUSH EAX
            PUSH EBX
            PUSH EDX

            MOV EBP, ESP
            MOV EDI, [EBP+32]
            MOV ECX, [EBP+36]

            DEC ECX
            MOV EAX, EDI
dis_don:    MOV EBX, ECX
            MOV ESI, EAX
            MOV EDI, EAX
            MOV EDX, [EDI]
ic_don:     ADD ESI, 4
            CMP [ESI], EDX
            JGE ATLA
            MOV EDI, ESI
            MOV EDX, [EDI]
ATLA:       DEC EBX
            JNZ ic_don
            MOV EDX, [ESI]
            XCHG EDX, [EDI]
            MOV [ESI], EDX
            LOOP dis_don

            POP EDX
            POP EBX
            POP EAX
            POP ESI
            POP EDI
            POP ECX
            POP EBP
            RET
SelSortASM  ENDP
END
```

Derste yordamın satır satır çalışması anlatılmadı; aşağıdaki açıklama ajan tarafından koddan çıkarıldı (ara adım eklendi):

- `EDI` dizinin adresini, `ECX` `n`'yi alır. `DEC ECX` ile dış döngü `n - 1` kez döner. `EAX` dizinin başını tutar.
- Her dış turda `EBX` iç döngü sayacıdır (kalan eleman sayısı - 1). `ESI` taramayı yapar, `EDI` şimdiye kadarki en küçük elemanı, `EDX` onun değerini tutar.
- `ic_don`'da `ESI` 4 artar (bir `int` 4 byte'tır). `[ESI]` `EDX`'ten küçükse yeni en küçük odur.
- İç döngü bitince `ESI` kalan kısmın son elemanını gösterir. `XCHG` ile en küçük eleman bu son elemanla yer değiştirir.
- `LOOP` `ECX`'i azaltır; kalan kısım bir eleman kısalır. En küçükler sırayla sona yerleştiği için dizi büyükten küçüğe sıralanır.

Bu mantık python ile benzetilerek rastgele dizilerde denendi; sonuç her seferinde büyükten küçüğe sıralı çıktı. C sürümü en büyüğü başa taşırken assembly sürümü en küçüğü sona taşır; sonuç aynıdır.

## 5. Yığın hesabı: parametrelere erişim

### 5.1 Parametreler yığına nasıl gider

C'den `SelSortASM(dizi, n)` çağrıldığında parametreler yığın üzerinden gönderilir.

> **Hocanın vurgusu:** Burası çok önemli: parametreler yığının içine atılır. Sıra dile göre değişir. Pascal parametreleri soldan sağa, C ise sağdan sola atar. Bunun nasıl olduğuna ancak dilin özelliklerini bilerek vakıf olunabilir. Parametre iki değil elli tane de olsa aynı kural geçerlidir; C kendi fonksiyonlarına da parametreyi böyle aktarır.

`n` bir `int` değer, `dizi` ise bir `int` adresidir. 32 bitlik ortamda ikisi de 4 byte'tır. Yığının her gözü artık 32 bit genişliğindedir (Paint'te 31..0 bitleriyle çizildi; ekrandan, 00:40:00).

### 5.2 Yığının çizimi

Çağrı sırasında yığına sırasıyla şunlar gelir:

1. `n` (C sağdan sola attığı için önce),
2. dizinin adresi,
3. dönüş adresi: yordam `NEAR` olduğu için yalnız çağıran kodun offset değeri,
4. yordamın sakladığı yazmaçlar: `EBP`, `ECX`, `EDI`, `ESI`, `EAX`, `EBX`, `EDX`.

Hoca yazmaçların neden saklandığını önceki haftalarda anlattığını hatırlattı. Son `PUSH`'tan sonra `ESP` `EDX`'in bulunduğu gözü gösterir. `MOV EBP, ESP` ile `EBP` de aynı yeri gösterir. Uzaklıklar 4'er artar:

| Uzaklık | İçerik |
| --- | --- |
| `[EBP+0]` | EDX |
| `[EBP+4]` | EBX |
| `[EBP+8]` | EAX |
| `[EBP+12]` | ESI |
| `[EBP+16]` | EDI |
| `[EBP+20]` | ECX |
| `[EBP+24]` | EBP (eski) |
| `[EBP+28]` | dönüş adresi (offset) |
| `[EBP+32]` | dizinin adresi |
| `[EBP+36]` | n |

Hesap: 7 yazmaç × 4 byte = 28 byte, üstüne 4 byte dönüş adresi = 32. Bu yüzden dizinin adresi `[EBP+32]`, `n` `[EBP+36]`'dadır. Kodda `MOV EDI, [EBP+32]` ile adres `EDI`'ye alınır ve diziye `EDI` üzerinden erişilir; `MOV ECX, [EBP+36]` ile `n` sayaç olarak alınır. `[EBP+32]`'deki değer dizinin kendisi değil, adresidir (sanki `LEA` ile yüklenmiş bir adres).

> **Hocanın vurgusu:** Bu 32 ve 36 havadan gelmiyor; yığın çizilerek hesaplanmalıdır. Sınavda böyle şeyler kesin sorulur.

<!-- BELİRSİZ: Çizim sırasında hoca EAX gözü için "soru işareti olacak, nasıl olduğunu göreceksiniz" dedi; bunun neyi kastettiği altyazıdan anlaşılmıyor. -->

## 6. Visual Studio'da .asm dosyasının derlenmesi ve sonuçlar

### 6.1 Özel Derleme Aracı

Visual Studio'nun yeni sürümleri `.asm` dosyalarını doğrudan assembly kodu olarak tanıyabilir; 2017 ve öncesi tanımaz. Bu durumda dosyanın nasıl derleneceği elle söylenir. `selsort.asm` dosyasına sağ tıklanıp Özellikler açılır, öğe türü olarak "Özel Derleme Aracı" (Custom Build Tool) seçilip uygulanır. Bunun üzerine gelen menüde:

- Komut satırına dosyanın Microsoft Assembler ile, `/coff` gibi seçeneklerle ve dosyanın tam yolu kullanılarak derleneceği yazılır.
- Çıkışlar alanına derleme sonunda üretilecek dosyanın adı (dosya adı + `.obj`) yazılır.

<!-- BELİRSİZ: Komutun tam metni karede görünmüyor; altyazıda yalnız MASM, "coff", "fullpath" ve "filename .obj" geçiyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu ayar için yaygın kullanılan biçim büyük olasılıkla komut satırına `ml /c /coff /Fo "$(IntDir)%(FileName).obj" "%(FullPath)"`, çıkışlara `$(IntDir)%(FileName).obj` yazmaktır. Burada `/c` yalnız derleme (bağlama yok), `/coff` COFF biçiminde nesne dosyası, `/Fo` çıktı dosyasının adı anlamına gelir.

Hoca bu tür ayrıntıların ezberlenmesine gerek olmadığını, kendisinin de belgeden bakarak yazdığını ve gerekince aranarak bulunabileceğini söyledi. Ayardan sonra çözüm temizlenip yeniden derlendi. İlk denemede derleme başarısız oldu, ikinci denemede başarıyla derlendi. Önceki çalışan program penceresi kapatılmadığı için bir çalıştırma da başarısız oldu.

### 6.2 Sonuçlar

10 elemanla çalıştırıldığında assembly sürümü de diziyi 10, 1 olacak şekilde sıraladı. Çağrı yorum satırı yapılınca çıktının 1, 10 kaldığı, yani sıralamayı gerçekten yordamın yaptığı görüldü. Sonra `n = 100000` ile bir stres testi yapıldı: assembly sürümü **3,57 saniye** sürdü (C sürümü 12,46 saniye).

Hoca iki kodun aynı algoritma olduğunu, yalnız hız bakımından yaklaşık 4 katlık bir farktan söz edildiğini vurguladı. Biri 4 gün sürerken diğeri 1 gün sürüyor gibi düşünülebilir; yarım saniyede biten bir iş gerçek zamanlı sayılırken 2 saniye süren işte kullanıcı kum saatini bekler.

> **Ders sonrası not:** Hoca farkı "4 kat" olarak yorumladı; ölçülen değerlerle oran $12{,}46 / 3{,}57 \approx 3{,}5$'tir. Ayrıca C sürümü Debug kipinde (iyileştirmeler kapalı) ölçüldü. Release kipinde derleyicinin ürettiği kod büyük olasılıkla çok daha hızlıdır; bu yüzden karşılaştırma derleme kipine bağlıdır.

## 7. Çağırma sırasında yığının izlenmesi ve yığın temizliği

Assembly sürümünün çağrısına da kesme noktası konup disassembly penceresine geçildi. Çağrıdan önce dizinin adresi ve `n` yığına atılır, sonra `call` ile yordama gidilir.

> **Hocanın vurgusu:** Bunu hiç unutmayın, mülakatlarda bile soruluyor: `call` ile yordama gidip döndükten sonra derleyici `ESP`'ye 8 ekliyor. Yani yığına atılan iki tane 4 byte'lık değeri **çağıran** taraf temizliyor.

Alt seviye programlamada iki yaklaşım görülmüştü: ya gönderen (çağıran) yığını temizler, ya da yordam `RET 8` gibi bir sayı yazarak dönüşte o kadar byte'ı yığından çeker. Burada çağıran temizlediği için assembly yordamının sonuna `RET 8` yazılmamalı, yalnız `RET` yazılmalıdır; yoksa yığın iki kez temizlenir.

**Soru:** Stack pointer'ı böyle istediğimiz gibi artırıp azaltabilir miyiz?

**Cevap:** Hoca, programcının serbestçe değiştirebileceği şeyin base pointer olduğunu, stack pointer'ı burada derleyicinin değiştirdiğini söyledi; "derleyici yazarsanız siz de değiştirebilirsiniz" dedi. Gösterilmek istenen, işin nasıl yapıldığıdır.

> **Ders sonrası not:** Elle yazılan assembly'de de çağıranın `ADD ESP, 8` gibi bir komutla yığını temizlemesi yaygın ve geçerlidir. Önemli olan yığının dengeli kalmasıdır: atılan kadar byte geri alınmalı ve dönüşte `ESP` dönüş adresini göstermelidir. Hocanın sözü büyük olasılıkla yığının rastgele değiştirilmemesi yönünde bir uyarıdır.

Hata ayıklayıcıda F10 çağrının üzerinden geçer (yordam bir bütün olarak çalışır), F11 ise yordamın içine girer. F11 ile girildiğinde önce yazmaçların yığına atıldığı, sonra döngünün adım adım çalıştığı görüldü. 100000 eleman için tek tek ilerlemek pratik olmadığından izleme durduruldu.

Hoca özetle şunu vurguladı: bir C kodunun içinden, sanki bir C fonksiyonu çağırıyormuş gibi, satır içi olmayan, etiketleri ve yordam adıyla baştan sona yazılmış bir assembly yordamı çağrıldı. Kod kesimi, veri kesimi ve yığın `.code`, `.data` ve `.stack` ile tanımlandı.

## 8. Son sorular: near/far çağrı ve ortak yığın

**Soru:** Yığına yalnız offset atılıyor. Bu, iki kodun aynı kod kesiminde olduğu anlamına mı geliyor?

**Cevap:** Evet. Yordam `NEAR` tanımlıdır; Visual Studio da bu şekilde yazılan harici assembly yordamlarının near olmasını bekler. Near çağrıda yığına yalnız offset atılır. Far çağrıda hem offset hem kod kesimi değeri atılır. Kesmede bunlara bayraklar da eklenir; 16 bitlik ortamda kesme yığına üç değer (6 byte) atar. Burada ise tek bir değer gider.

**Soru:** Far bir yordam yazdığımızda veri ve kod kesimleri farklı olabiliyordu, ama yığın kesimi hep aynı kalıyordu. Neden?

**Cevap:** Sistem böyle tasarlanmıştır. Programın (ana yordamın) bir yığın kesimi vardır ve çağrılan bütün fonksiyonlar aynı yığını kullanır. Her yordamın kendi yığını olsaydı, bir yerde yığına atılan veri karşı tarafta okunamazdı. Yığın, hepsi kullanabilsin diye ortaktır.

Bu kısımdan sonra ara verildi; ikinci kısımda Visual Studio yerine Ubuntu'ya geçilecek.

## Örnek Sorular

**1.** (derste sözlü, 00:43:28) C'den `SelSortASM(dizi, n)` çağrılıyor. Yordam `NEAR`'dır ve başında sırasıyla `EBP, ECX, EDI, ESI, EAX, EBX, EDX` yazmaçlarını yığına atıp `MOV EBP, ESP` yapıyor. Dizinin adresine ve `n`'ye `EBP`'ye göre hangi uzaklıklarla erişilir?

> **Çözüm (derste verildi):** C parametreleri sağdan sola atar: önce `n`, sonra dizinin adresi, sonra 4 byte'lık dönüş offset'i yığına gider. 7 yazmaç × 4 byte = 28 byte, dönüş adresiyle 32 byte. Dizinin adresi `[EBP+32]`, `n` `[EBP+36]`'dadır. Yordam near olmasaydı (far) dönüş adresi 8 byte olurdu ve uzaklıklar 36 ve 40 olurdu (ara adım eklendi).

**2.** (derste sözlü, 00:33:56) Disassembly penceresinde komutların solundaki onaltılık sayılar neyi belirtir?

> **Çözüm (derste verildi):** Komutun makine kodunu. Örneğin `lea ebx,[edi+1]` = `8D 5F 01` (ekrandan, 00:35:00).

**3.** (derste sözlü, 00:52:01) C'den çağrılan bir assembly yordamında dönüşten sonra derleyici `ESP`'ye 8 ekliyor. Yordamın sonuna `RET 8` mi yazılmalı, `RET` mi? Neden?

> **Çözüm (derste verildi):** Yalnız `RET`. İki tane 4 byte'lık parametreyi çağıran taraf `ESP`'ye 8 ekleyerek temizliyor; yordam da `RET 8` yaparsa yığından 8 byte fazla çekilir ve yığın bozulur.

**4.** (derste sözlü, 00:55:10) Near çağrıda, far çağrıda ve kesmede yığına hangi değerler atılır?

> **Çözüm (derste verildi):** Near: yalnız dönüş offset'i. Far: offset ve kod kesimi (CS). Kesme: bunlara ek olarak bayraklar (16 bitte toplam 6 byte).

**5.** (derste sözlü, 00:56:02) Far yordamlarda kod ve veri kesimi değişebilirken yığın kesimi neden aynı kalır?

> **Çözüm (derste verildi):** Programın tek bir yığını vardır ve çağrılan bütün yordamlar onu kullanır. Ayrı yığınlar olsaydı çağıranın yığına attığı parametreler çağrılan tarafta okunamazdı.

## Dersin Toparlaması

Bu kısımda ayrı bir `.asm` dosyasında yazılmış bir assembly yordamının C kodundan sıradan bir fonksiyon gibi çağrılması gösterildi. C tarafında `extern "C"` ile prototip yazıldı; assembly tarafında `.586`, `.model flat,c`, `.stack`, `.data`, `.code` ve `PROC NEAR` ile yordam tanımlandı; Visual Studio'ya dosyanın MASM ile nasıl derleneceği Özel Derleme Aracı ile söylendi. Parametrelerin C'de sağdan sola, 4'er byte olarak yığına atıldığı, yığın çizilerek `[EBP+32]` ve `[EBP+36]` uzaklıklarının nasıl bulunduğu ve yığını çağıranın temizlediği (`ADD ESP, 8`, yordamda düz `RET`) görüldü. Aynı selection sort için C sürümü 12,46 s, assembly sürümü 3,57 s sürdü.

Ders arasından sonraki ikinci kısımda aynı işin Linux'ta (Ubuntu) NASM ile nasıl yapıldığına ve NASM sözdiziminin farklarına geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
