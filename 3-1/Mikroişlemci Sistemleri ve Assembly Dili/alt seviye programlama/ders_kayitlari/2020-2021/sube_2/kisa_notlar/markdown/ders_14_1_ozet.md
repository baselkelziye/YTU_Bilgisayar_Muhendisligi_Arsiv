# Ders 14 (2. kayıt) Çalışma Özeti: C Programından Harici Assembly Yordamı Çağırma (Visual Studio)

## Genel Konular

- Assembly dilinin yüksek seviyeli dillerle birlikte kullanımı
  - Assembly; Pascal, C gibi farklı dillerle birlikte kullanılabilir. Bu derste C ile kullanım ele alındı.
  - Önceki haftalarda C kodu içine satır içi (inline) assembly yazılmıştı. Bu derste ise ayrı bir `.asm` dosyasında yazılmış tam bir assembly yordamı C fonksiyonu gibi çağrıldı.
  - Platform bağımsızlığını göstermek için birinci kısım Windows'ta Visual Studio ve Microsoft Assembler (MASM) ile yapıldı. İkinci kısım Linux'ta NASM (Netwide Assembler) ile yapılacak (ayrı kayıt).
- Karşılaştırma örneği: selection sort
  - 1'den n'e kadar küçükten büyüğe sıralı bir dizi, büyükten küçüğe sıralandı. Aynı iş hem C fonksiyonu (`SelSortC`) hem de assembly yordamı (`SelSortASM`) ile yapıldı.
  - Süre `time.h` kütüphanesindeki `clock()` ile ölçüldü: `sure = (double)(bit - bas) / CLOCKS_PER_SEC` (ekrandan, 00:25:00).
- Ayrıştırılmış kod (disassembly) penceresi
  - Visual Studio'da kesme noktası (breakpoint) koyup hata ayıklama sırasında C kodunun derleyici tarafından üretilen assembly karşılığı görülebilir ve adım adım çalıştırılabilir.
  - Soldaki onaltılık sayılar komutların makine kodu (object code) karşılığıdır. Örneğin `lea ebx,[edi+1]` komutunun karşılığı `8D 5F 01`'dir (ekrandan, 00:35:00).
- 32 bitlik assembly yazımı
  - Yazmaçların başına E gelir (`EAX`, `EBX`, `ECX`, `EDI`...). Yeni yazmaç yoktur; yalnız 16 bitlik yazmaçların 32 bitlik halleridir. `ECX` yine döngü sayacıdır.
  - Dosya başı: `.586`, `.model flat,c`, `.stack 100h`, `.data`, `.code`; yordam `SelSortASM PROC NEAR` ile tanımlanır (ekrandan, 00:45:00).
- C tarafında bildirim
  - Gövdesi C dosyasında olmayan yordam için prototip `extern "C" void SelSortASM(int *, int);` biçiminde yazılır (ekrandan, 00:30:00).
- Visual Studio'da `.asm` dosyasını derletme
  - Visual Studio 2017 ve öncesi `.asm` dosyasını kendiliğinden derlemez. Dosyanın özelliklerinden "Özel Derleme Aracı" (Custom Build Tool) seçilir.
  - Komut satırına MASM ile `/coff` seçeneğiyle derleme komutu, çıktı alanına da `.obj` dosyasının adı yazılır. <!-- BELİRSİZ: komutun tam metni karede görünmüyor; altyazıda yalnız "coff", "fullpath" ve "filename .obj" geçiyor. -->

## Hocanın Özellikle Vurguladığı Kısımlar

- Parametreler yığın üzerinden gönderilir
  - C, parametreleri sağdan sola atar: önce `n`, sonra dizinin adresi. Pascal ise soldan sağa atar. Sıra dilin özelliğidir, dili bilmek gerekir.
  - Her iki parametre de 4 byte'tır (`int` değer ve `int` adres).
- Yığın uzaklıkları hesaplanmalı, havadan gelmez
  - Yordamda 7 yazmaç (EBP, ECX, EDI, ESI, EAX, EBX, EDX) yığına atılıp `MOV EBP, ESP` yapılınca dönüş adresi `[EBP+28]`, dizinin adresi `[EBP+32]`, `n` `[EBP+36]` konumundadır.
  - Hoca bu tür yığın hesabının sınavda kesin sorulacağını söyledi.
- Yığını çağıran temizler
  - Disassembly'de çağrıdan sonra derleyicinin `ESP`'ye 8 eklediği görüldü: iki tane 4 byte'lık parametreyi çağıran taraf temizliyor. Bu yüzden assembly yordamının sonuna `RET 8` değil yalnız `RET` yazılmalıdır.
  - Hoca bunun mülakatlarda bile sorulduğunu söyledi.
- Sıralamada çift döngü gerekir
  - Tek döngüyle sıralama yapmaya çalışan "optimizasyonlar" doğru değildir; selection sort iç içe iki döngüyle yazılır.
- Hız farkı
  - n = 100000 için C sürümü 12,46 s, assembly sürümü 3,57 s sürdü. Gerçek zamanlı uygulamalarda bu fark belirleyicidir.

## Kısa Tekrar Notları

- Harici assembly yordamı: ayrı `.asm` dosyası, C'de `extern "C"` prototip, Visual Studio'da Özel Derleme Aracı.
- `.586` işlemci ailesi, `.model flat,c` düz bellek modeli ve C çağırma kuralı.
- Flat model korumalı kiptir; gerçek kipte belleğin her yerine erişilirken korumalı kipte her adrese serbestçe erişilemez.
- 32 bit: yazmaçlar E ile başlar, yığın gözleri 4 byte'tır, uzaklıklar 4'er artar.
- C parametreleri sağdan sola atar; dizi adresi `[EBP+32]`, `n` `[EBP+36]` (7 PUSH + 4 byte dönüş adresi = 32).
- Çağıran temizler: `ADD ESP, 8`; yordam düz `RET` ile döner.
- Visual Studio harici assembly yordamının `NEAR` olmasını bekler; yığına yalnız dönüş offset'i atılır. FAR'da offset ve kod kesimi, kesmede ayrıca bayraklar atılır.
- Bütün yordamlar programın tek yığınını kullanır; böylece parametre yığından okunabilir.
- `n = 100000 = 186A0h`; disassembly'de `cmp ebx,186A0h` olarak görünür.
- Ölçüm: C 12,46 s, assembly 3,57 s.

## Detaylı Açıklamalar

Derste önce Visual Studio'da boş bir proje açıldı ve bir `.cpp` dosyasına C kodu yazıldı (C++ dosyasına C kodu yazılabilir). `const int n` boyutunda bir dizi `dizi[i] = i + 1` ile küçükten büyüğe dolduruldu. Sıralamadan önce ve sonra dizinin ilk ve son elemanı yazdırıldı, `clock()` ile başlangıç ve bitiş zamanı alınıp süre saniyeye çevrildi. İlk denemede `printf` içinde `dizi[i]` kullanıldığı için yanlış değer çıktı; döngüden sonra `i = n` olduğundan ilk eleman için `dizi[0]` yazılması gerekiyordu.

`SelSortC(int *dizi, int n)` fonksiyonu klasik selection sort'tur: dış döngü `i = 0 .. n-2`, iç döngü `j = i+1 .. n-1`; `dizi[j] > dizi[max]` ise `max = j`; iç döngü bitince `dizi[max]` ile `dizi[i]` takas edilir. Böylece dizi büyükten küçüğe sıralanır. 10 elemanlı diziyle doğruluk denendi (1, 10 → 10, 1), sonra n = 100000 ile süre 12,46 s ölçüldü.

Sonra aynı fonksiyonun derleyici tarafından üretilen assembly hali ayrıştırılmış kod penceresinde gösterildi. Release kipinde derleyici fonksiyonu `main` içine gömmüş ve `cmp ebx,186A0h`, `cmovle`, `jl` gibi komutlarla döngüleri kurmuştu (ekrandan, 00:35:00). Hoca bütün dillerin en sonunda makine düzeyine indirildiğini, buradan derleyicinin kodu nasıl yazdığının izlenebileceğini söyledi.

Assembly sürümü `selsort.asm` dosyasında yazıldı (ekrandan, 00:45:00 ve 00:50:00):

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
            MOV EDI, [EBP+32]   ; dizinin adresi
            MOV ECX, [EBP+36]   ; n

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

Yordam, dizinin kalan kısmındaki en küçük elemanı bulur (`EDI` onu gösterir) ve kalan kısmın son elemanıyla (`ESI`) takas eder. `EAX` hep dizinin başını gösterdiği, `ECX` her turda bir azaldığı için en küçükler sırayla sona yerleşir ve dizi büyükten küçüğe sıralanır. Son iki satır (`ENDP`, `END`) karede görünmüyor, altyazıdaki anlatıma göre eklendi. Yordamın mantığı ajan tarafından python ile benzetilerek rastgele dizilerde denendi; sonuç büyükten küçüğe sıralıdır.

C tarafında `extern "C" void SelSortASM(int *, int);` bildirildi ve `SelSortC(dizi, n)` yerine `SelSortASM(dizi, n)` çağrıldı. Özel Derleme Aracı ayarlanıp çözüm temizlenip yeniden derlenince program çalıştı, 10 elemanda doğru sıraladı, n = 100000 için 3,57 s sürdü.

Hata ayıklayıcıda çağrı izlendiğinde önce dizinin adresi ve `n` yığına atıldı, `call` ile yordama gidildi, dönüşte `ESP`'ye 8 eklendi. Bu, C'nin varsayılan kuralında parametreleri çağıranın temizlediğini gösterir. F10 çağrının üzerinden geçer, F11 yordamın içine girer.

**Ders sonrası notlar:**

- Hoca hız farkını "4 kat" olarak yorumladı. Ölçülen değerlerle oran $12{,}46 / 3{,}57 \approx 3{,}5$'tir. Ayrıca C sürümü Debug kipinde (iyileştirme kapalı) ölçüldü; Release kipinde derleyicinin ürettiği kod büyük olasılıkla çok daha hızlı çalışır, bu yüzden fark kipten de etkilenir.
- Hoca stack pointer'ın programcı tarafından "kafaya göre" artırılıp azaltılamayacağını söyledi. Aslında `ADD ESP, 8` gibi komutlarla elle yazılan assembly'de de çağıran tarafın yığını temizlemesi yaygındır; önemli olan yığının dengeli kalmasıdır (büyük olasılıkla hoca bunu yanlış kullanıma karşı bir uyarı olarak söyledi).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
