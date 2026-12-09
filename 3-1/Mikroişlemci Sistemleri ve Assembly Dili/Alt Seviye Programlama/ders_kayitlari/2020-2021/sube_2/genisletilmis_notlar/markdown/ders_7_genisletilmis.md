# Ders 7 Genişletilmiş Notu: EXE Programlarının Derlenmesi, DEBUG ile İzlenmesi ve Örnek Programlar

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Üçgen tipi programının EXE olarak yazılması
- 2. DOSBox'ta derleme ve bağlama
- 3. LST, CRF ve MAP dosyaları; kod segment boyutu
- 4. EXE dosyasının boyutu ve çalıştırılması
- 5. DEBUG ile programın adım adım izlenmesi
- 6. Arada gelen sorular: Visual Studio, yığın işaretçisi ve dönüş
- 7. Örnek 2: dizinin küçükten büyüğe sıralı olup olmadığı
- 8. Derleme adımlarının tekrarı ve DEBUG ayrıntıları
- 9. Örnek 3: başarısız, bütünlemeye kalan ve başarılı öğrenci sayısı
- Örnek Sorular
- Dersin Toparlaması

## 1. Üçgen tipi programının EXE olarak yazılması

Ders, bir önceki hafta akış diyagramı çizilip kodlanan "üçgenin kenarları" örneğiyle başladı. Bu kez amaç, aynı programı baştan sona bir editörde (Notepad++) tam bir EXE tipi program olarak yazmak, DOSBox içinde derleyip bağlamak ve DEBUG ile adım adım çalıştırmaktı. Notepad++'ta dil olarak assembly seçilince anahtar sözcükler renklenir; hoca bunun yazım hatalarını fark etmeyi kolaylaştırdığını gösterdi.

### 1.1 Segmentler

EXE tipi programda üç segment vardır: data segment, stack segment ve code segment. Sıralarının bir önemi yoktur, derleyici ne yapılmak istendiğini anlar. Alışkanlık olarak data ve stack segment üste yazılır, çünkü code segment uzayıp gider.

Data segmentte üç kenar uzunluğu byte olarak tanımlandı (12, 17, 12) ve sonuç için `tip` değişkeni ayrıldı. Başlangıç değeri önemli olmayan değişkenler `?` ile tanımlanır. Segment `ENDS` ile kapatılır.

Stack segment `SEGMENT PARA STACK 'yigin'` biçiminde tanımlandı. Birleştirme tipinin mutlaka `STACK` yazılması gerekir, ki segment yığın düzeninde çalışsın. İçine `DW 12 DUP(?)` ile 12 word'lük, yani 12 kez `PUSH` yapılabilecek bir alan ayrıldı.

> **Hocanın vurgusu:** Programa bir kesme geldiğinde kesme mekanizması ya da işletim sistemi zaman zaman bizim yığınımızı da kullanır. Bu yüzden yığın ihtiyacımızdan en az 4-5 word büyük tanımlanmalıdır.

Code segment de `PARA` hizalamalı ve `'kod'` sınıflı tanımlandı. Hoca hizalama seçeneklerinin ilerleyen haftalarda ayrıca görüleceğini söyledi. Code segmentin hemen başında `ASSUME` ile hangi segment yazmacının hangi segment adıyla kullanılacağı söylenir (`CS:codesg, DS:datasg, SS:stacksg`). Segment adları serbestçe seçilebildiği için bu bildirim zorunludur.

### 1.2 Ana yordam

Ardından ana yordam `ANA PROC FAR` ile tanımlandı. C'de nasıl mutlaka bir `main` fonksiyonu varsa burada da bir ana yordam olmalıdır; ama adının `main` olması gerekmez, istenildiği gibi adlandırılabilir. Programın sonunda `END ANA` yazılarak hangi yordamın ana yordam olarak çalıştırılacağı belirtilir.

### 1.3 Her EXE programındaki beş satır

Program çalışmaya başladığında hangi code segmentte olduğumuz bellidir, ama verinin hangi data segmentten alınacağını programın kendisi ayarlamalıdır. Yapılmak istenen aslında `MOV DS, datasg` işlemidir, fakat komut setinde böyle bir komut yoktur. Bu yüzden değer önce segment yazmacı olmayan bir yazmaca (AX) alınır, sonra AX'ten DS'ye aktarılır:

```asm
MOV AX, datasg   ; data segment degerinin ayarlanmasi
MOV DS, AX
```

Ancak DS'nin değeri değiştirildiğinde, programdan önce işletim sisteminin ya da başka bir programın kullandığı data segment değeri hiçbir yere saklanmadan kaybolur. Program bitince oraya geri dönülebilmesi gerekir. Bunun için DS yığına atılır. Fiziksel adres segment değerinin 16 ile çarpılıp ofsete eklenmesiyle bulunduğu için yığına segmentle birlikte bir ofset değeri de konmalıdır; teamül gereği bu ofset 0'dır:

```asm
PUSH DS          ; geri donus adreslerinin ayarlanmasi
XOR AX, AX
PUSH AX
```

> **Hocanın vurgusu:** Bu beş satır istisnasız bütün EXE tipi programlarda bulunur. Tek fark data segmente verilen addır.

Hoca bu satırların anlamının kesmeler haftasında daha iyi oturacağını söyledi.

### 1.4 Programın gövdesi

Gövdede A, B ve C değerleri AL, BL ve CL'ye alındı. AL ile BL eşitse `J1`'e gidilir. Değilse AL ile CL, o da eşit değilse BL ile CL karşılaştırılır; bunlardan biri eşitse üçgen ikizkenardır ve `J2`'ye gidilir. Hiçbiri eşit değilse `tip` = 3 (çeşitkenar) yazılıp `SON`'a atlanır. Hoca yazarken BL–CL karşılaştırmasını unuttuğunu fark edip ekledi. `J1`'de AL aynı zamanda CL'ye de eşitse üçgen eşkenardır (`tip` = 1), değilse `J2`'ye gidilir; `J2`'de `tip` = 2 yazılır.

Yordam `RETF` ile biter. Yordamın tipi `FAR` ise `RETF`, `NEAR` ise `RET` ile dönülür. Sonra `ENDP`, `ENDS` ve `END ANA` yazılır. Ekrandaki son hali şöyledir (ekrandan, 00:45:00):

```asm
datasg   SEGMENT BYTE 'veri'
a        DB 12
b        DB 17
c        DB 12
tip      DB ?
datasg   ENDS
stacksg  SEGMENT BYTE STACK 'yigin'
         DW 12 DUP(?)
stacksg  ENDS
codesg   SEGMENT PARA 'kod'
         ASSUME CS:codesg, DS:datasg, SS:stacksg
ANA      PROC FAR
         PUSH DS          ; geri donus adreslerinin ayarlanmasi
         XOR AX, AX
         PUSH AX
         MOV AX, datasg   ; data segment degerinin ayarlanmasi
         MOV DS, AX
         MOV AL, a
         MOV BL, b
         MOV CL, c
         CMP AL, BL
         JE J1
         CMP AL, CL
         JE J2
         CMP BL, CL
         JE J2
         MOV tip, 3
         JMP SON
J1:      CMP AL, CL
         JNE J2
         MOV tip, 1
         JMP SON
J2:      MOV tip, 2
SON:     RETF
ANA      ENDP
codesg   ENDS
         END ANA
```

Data ve stack segmentteki `BYTE` hizalaması, hocanın Bölüm 3.3'te hizalamanın etkisini göstermek için yaptığı değişikliktir; ilk yazımda üç segment de `PARA` idi (ekrandan, 00:15:00).

Hoca, yazım (sözdizimi) hatası yapılırsa derleyicinin uyaracağını; yazım doğru ama mantık yanlışsa (örneğin bir koşul yanlış kurulmuşsa) bunun ancak DEBUG aşamasında fark edileceğini söyledi.

## 2. DOSBox'ta derleme ve bağlama

Dosya `.asm` uzantısıyla kaydedildi (`191120a.asm`; hoca dosyalara tarih ve sıra harfi veriyor). Uzantının türü aslında çok önemli değildir. DOSBox'ta önce disk bağlanır ve çalışma klasörüne gidilir (ekrandan, 00:20:00):

```text
Z:\>mount C C:\
Z:\>C:
C:\>cd asm
C:\ASM>dir 19*
C:\ASM>masm 191120a.asm
```

### 2.1 MASM

Derleyicinin adı MASM'dir. Komutun sonuna noktalı virgül konmazsa MASM çeşitli sorular sorar:

- Başarılı derlerse oluşturacağı nesne (OBJ) dosyasının adı ne olsun? (Varsayılan, kaynakla aynı ad.) Hoca ad olarak `test` verdi.
- Kaynak kodun, makine kodunun ve segment tanımlarının birlikte görüldüğü LST dosyası oluşturulsun mu? Varsayılan `NUL.LST`'dir, yani ad verilmezse oluşturulmaz. Hoca `test.lst` istedi.
- Çapraz başvuru (CRF) dosyası oluşturulsun mu? Bu da varsayılan olarak `NUL`'dur. Birden çok yordam varsa yordamların birbirine nasıl bağlandığını gösterir. Hoca bunu da `test` adıyla oluşturdu.

Derleme "0 Warning Errors, 0 Severe Errors" ile bitti.

> **Hocanın vurgusu:** Assembly'de birkaç durum dışında uyarı ile hata aynı şeydir; uyarı bile olmamalıdır. Java'da yüzlerce uyarıyla çalışan kod gibi düşünüp uyarılara aldanmayın.

Komut `masm 191120a.asm;` biçiminde noktalı virgülle verilirse hiçbir şey sormaz, yalnız `191120a.obj` dosyasını üretir.

### 2.2 LINK

Hatasız derlenen OBJ dosyası bağlayıcıdan (LINK) geçirilir. Noktalı virgül konmazsa LINK de sorular sorar: oluşturulacak EXE dosyasının adı (Enter'a basılırsa kaynakla aynı ad), MAP dosyasının adı (hoca `test` verdi) ve kullanılacak kütüphaneler (bu derste kütüphane kullanılmadığı için Enter). Bağlama sonunda uyarı ya da hata yazılmıyorsa işlem başarılıdır. Noktalı virgülle (`link 191120a.obj;`) verilirse doğrudan `191120a.exe` oluşur.

## 3. LST, CRF ve MAP dosyaları; kod segment boyutu

### 3.1 LST dosyası

LST dosyasında yazılan kodun birebir aynısı, yorum satırlarıyla birlikte bulunur. Her satırın yanında komutun makine kodu (OBJ karşılığı) yazar. Örneğin bir `CMP` komutunun karşılığı iki onaltılık bayttan oluşur, yani 2 bayttır. Dosyanın sonunda her segmentin boyutu, hizalaması, birleştirme tipi (tanımlanmamışsa boş), sınıfı, kullanılan etiket ve değişkenler ile hata durumu listelenir.

Bellekteki bir değişkene başvuran komutlarda adres alanının yanında `R` işareti görülür. Bunun nedeni, değişkenin adresinin henüz belli olmamasıdır; adres program çalıştırılırken işletim sistemi tarafından verilir.

CRF dosyası da Notepad++ ile açılabildi, ama içeriği büyük ölçüde okunmaz karakterlerden oluşuyordu (ekrandan, 00:25:00). Hoca kullanımının ilerleyen derslerde görüleceğini söyledi.

### 3.2 MAP dosyası

MAP dosyası her sınıf tipindeki segmentin bellekte nereye yerleştirildiğini gösterir (ekrandan, 00:30:00):

```text
 Start  Stop   Length Name     Class
 00000H 00003H 00004H DATASG   VERI
 00010H 00027H 00018H STACKSG  YIGIN
 00030H 00069H 0003AH CODESG   KOD

 Program entry point at 0003:0000
```

Data segmentin boyutu 4 bayttır (a, b, c, tip). Yığın 12 word = 24 bayt = `18h` bayttır. Code segment `3Ah` bayttır.

> **Ek bilgi (derste anlatılmadı):** `PARA` hizalamasında her segment 16'nın katı olan bir adreste başlar. Bu yüzden 4 baytlık data segmentten sonra yığın `00010H`'de, yığından sonra code segment `00030H`'de başlıyor; aradaki baytlar boş kalır. `BYTE` hizalamada segment bir önceki segmentin hemen ardından başlayabilir. Hoca bu farkı göstermek istedi, ama değişiklik o anda MAP dosyasına yansımadı.

### 3.3 Hizalama denemesi

Bir öğrencinin daha önce "Hizalama neyi değiştiriyor?" diye sorduğunu hatırlatan hoca, data segmentin hizalamasını `BYTE` yaptı, yeniden derleyip `test2.map` adıyla bağladı. Beklediği fark görünmeyince stack segmenti de `BYTE` yaptı; ancak açık olan MAP dosyası güncellenmiş haliyle gösterilemedi ve hoca buna daha sonra bakacağını söyleyerek konuyu kapattı.

### 3.4 Kod segment boyutunun hesaplanması

LST dosyasında code segment 0 ofsetinden başlar ve her komut boyu kadar ilerler: `PUSH DS` 1 bayt olduğu için sonraki komut 1'de, `XOR AX,AX` 2 bayt olduğu için sonraki 1 + 2 = 3'te, `PUSH AX` 1 bayt olduğu için 3 + 1 = 4'te, `MOV AX,datasg` 3 bayt olduğu için 4 + 3 = 7'de başlar; aynı biçimde 7 + 2 = 9, 9 + 3 = 12, 12 + 4 = 16 diye devam eder. Son komut `RETF`'in makine kodu `CB`'dir ve 1 bayttır; `0039h`'dan `003Ah`'ya gelinir. Dolayısıyla:

$$\text{3Ah} = 3 \cdot 16 + 10 = 58 \text{ bayt}$$

> **Hocanın vurgusu:** "Kod segmentin boyutu ne kadardır?" sınavda sorulan bir sorudur. Komutlar tek tek sayılabilir, her komutun boyu komut setinden bulunabilir ya da doğrudan LST dosyasına bakılabilir.

## 4. EXE dosyasının boyutu ve çalıştırılması

`dir 191120a.*` ile bakıldığında bir ASM, bir OBJ ve bir EXE dosyası görüldü. Ekranda EXE dosyası 619 bayt görünüyor (ekrandan, 00:35:00); hoca 618 diye okudu. Kodu birlikte incelerken 58 bayt bulunmuştu; aradaki farkın nedeni EXE başlığıdır. EXE programların başına, programın nasıl çalıştırılacağı ve belleklerin nasıl yönetileceği gibi bilgileri tutan bir başlık (header) eklenir ve bu başlık 512 bayt yer kaplar. Geri kalanı data, code ve stack segmentlerine, belki de derleyicinin eklediği birkaç ek bayta aittir.

Program komut satırına adı yazılarak (uzantı yazılmasa bile) çalıştırılabilir. Çalıştı ve hemen bitti; çünkü yalnızca üçgenin tipini bulup bir değişkene yazıyor. Bu, C'de bir hesap yapıp sonucu `printf` ile yazdırmamaya benzer: program çalışır ve kapanır. Henüz ekrana yazma ya da klavyeden okuma görülmediği için sonucu görmenin yolu programı DEBUG ile adım adım izlemektir.

## 5. DEBUG ile programın adım adım izlenmesi

Program `debug 191120a.exe` ile DEBUG'a yüklendi.

### 5.1 U ve R komutları

`U` (unassemble) komutu, code segmentin başından itibaren yazılan komutları gösterir; tekrar `U` denirse devam eder. `RETF`'e kadar olan komutlar bizimdir; `RETF` ile geldiğimiz yere döneceğimiz için ondan sonraki komutlar bellekteki rastgele değerlerin ya da başka programların komut karşılıklarıdır ve bizi ilgilendirmez.

`R` komutu yazmaçların o anki durumunu gösterir: AX, BX, CX, DX, SP, BP, SI, DI, DS, ES, SS, CS, IP ve sekiz bayrağın durumu. Örneğin elde yokken `NC` (no carry), yön bayrağı yukarı doğruyken `UP` yazar. Hoca bunların ezberlenmesine gerek olmadığını, zamanla alışılacağını söyledi. En alttaki satır sıradaki çalıştırılacak komutu, adresini (CS:ofset) ve makine kodunu gösterir; buradan komutun kaç bayt olduğu görülür.

> **Hocanın vurgusu:** DEBUG ortamında görülen her şey, sonunda `h` yazmasa bile onaltılıktır.

Ekranda başlangıç durumu şöyleydi (ekrandan, 00:40:00): `AX=FFFF BX=0000 CX=006A DX=0000 SP=0018 BP=0000 SI=0000 DI=0000 DS=075A ES=075A SS=076B CS=076D IP=0000`, bayraklar `NV UP EI PL NZ NA PO NC`, sıradaki komut `076D:0000 1E PUSH DS`.

### 5.2 T komutuyla ilk adımlar

Komut çalıştırmak için `T` (trace) kullanılır. Hoca her adımdan önce neyin değişeceğini tahmin ettirdi:

- `PUSH DS` (1 bayt): CS değişmez, IP 0 → 1 olur. AX, BX, CX, DX değişmez. Yığına bir word atıldığı için SP `0018` → `0016` olur. BP, SI, DI ve segment yazmaçları değişmez.
- `XOR AX,AX` (2 bayt): IP 1 + 2 = 3 olur, AX = 0 olur. `PUSH` komutu bayrakları etkilemez, ama `XOR` etkiler: sıfır bayrağı `NZ` → `ZR`, eşlik bayrağı `PO` → `PE` oldu.
- `PUSH AX`: SP `0014` olur, IP ilerler.
- `MOV AX,076A` ve `MOV DS,AX`: AX'e kendi data segmentimizin değeri `076A` alınır, sonra DS `075A`'dan `076A`'ya geçer (ekrandan, 00:45:00).

SP'nin neden `18`'den `16`'ya düştüğünü hoca şöyle açıkladı: yığın 12 word = 24 bayt = `18h` bayt kapasitelidir. Yığına atılan her şey word tipindedir, yani 2 bayttır. 2 bayt düşülünce SP `0016h` olur.

### 5.3 Data segmentin görüntülenmesi

DS ayarlandıktan sonra `D` (display) komutuyla `d ds:0` yazılarak data segment görüntülendi. Beklenen değerler 12 → `0C`, 17 → `11`, 12 → `0C` ve `tip` için `?` idi. Ekranda `0C 11 0C 00` görüldü (ekrandan, 00:45:00). `?` ile tanımlanan bayt bu çalıştırmada 0 çıktı; bellekte orada 0 varmış, her zaman 0 gelmeyebilir. Sonuç bu dördüncü baytta 1, 2 ya da 3 olarak görülecektir.

### 5.4 Karşılaştırmalar ve dallanma

`MOV AL,[0000]` satırında köşeli parantez adres anlamına gelir: veri olduğu için data segmentin 0. adresindeki değer alınır. DEBUG böyle satırlarda o adresteki değeri de yanına yazar (`DS:0000=0C`).

**Soru:** 1 baytlık veri alınacağı nereden anlaşılıyor?
**Cevap:** İlk operand (AL) byte olduğu için ikincisi de byte olmak zorundadır.

AL `0C`, BL `11`, CL `0C` oldu. IP `0014`'teyken `CMP AL,BL` çalıştı; AL ile BL eşit olmadığı için sonraki `JE J1` dallanmadı. DEBUG bu komutu `JZ` olarak gösterir; `JE` ile `JZ` aynı komuttur. 2 baytlık atlama komutu dallanmadığı için IP 16 + 2 = 18 olur ve bir alttan devam edilir. `CMP AL,CL`'de iki değer eşit olduğu için bu kez `0034`'e dallanıldı. Burada `MOV tip, 2` komutu `MOV BYTE PTR [0003],02` olarak görüldü. Önceki `MOV AL,[0000]`'da boyut AL'den anlaşılıyordu; ama bir adrese sabit sayı yazarken sayı byte, word ya da double word olarak yerleştirilebileceği için boyut `BYTE PTR` ile belirtilmiştir (ekrandan, 00:40:00).

`RETF`'ten önce `d ds:0` ile `0C 11 0C 02` görüldü; `tip` = 2, yani ikizkenar. `RETF` ile dönülünce program `INT 20` gibi işlemlerle sonlandı (ekrandan, 00:50:00).

### 5.5 G ve Q komutları; bütün durumların denenmesi

Hoca programı farklı değerlerle yeniden derleyip bağladı ve bu kez `G` (go) komutunu gösterdi. `G`, programı başarılı biçimde sonlanana kadar, `RETF` dahil bütün satırları çalıştırır. Önce baştaki beş satır `T` ile çalıştırılıp DS ayarlanır, sonra `G` denir, ardından `d ds:0` ile sonuca bakılır.

- c = 17 yapılınca (12, 17, 17) sonuç yine 2 (ikizkenar) çıktı.
- Değerler birbirinden farklı yapılınca sonuç 3 (çeşitkenar) çıktı.
- Üçü eşit yapılınca sonuç 1 (eşkenar) çıktı.

`Q` (quit) komutu DEBUG'dan çıkar.

**Soru:** Beş satırı çalıştırmadan data segmente bakarsak ne görürüz?
**Cevap:** O an DS'nin gösterdiği segment bizim data segmentimiz değildir. Data segment, değer ayarlayan iki satır (`MOV AX,datasg` ve `MOV DS,AX`) çalıştığı anda bizim segmentimize döner.

> **Hocanın vurgusu:** Yazdığınız programı bu şekilde bütün olası değerler için ayrı ayrı çalıştırarak test etmelisiniz.

Hoca, EXE programları için DOSBox'u önerdi; komut satırından çalıştırıp hangi makine kodlarının üretildiği ve programın adım adım nasıl izlendiği bu şekilde gözlenebilir.

**Soru:** DOSBox'ta MASM'ı çalıştırınca "illegal command" hatası alıyorum.
**Cevap:** DOSBox'ın bağlandığı klasörde MASM, LINK, DEBUG, EDIT ve çapraz başvuru araçları gibi programların bulunması gerekir. Bunlar birer programdır; hoca hepsini paketleyip paylaşacağını söyledi.

## 6. Arada gelen sorular: Visual Studio, yığın işaretçisi ve dönüş

### 6.1 Visual Studio'da satır içi assembly

**Soru:** Visual Studio'da `DB`, `SEGMENT`, `ENDS` gibi satırlar sözdizimi hatası veriyor. Neden?
**Cevap:** Ekranda paylaşılan örnekte bir C++ dosyasının `__asm { }` bloğu içine tam bir EXE programı (data segment, stack segment, `ASSUME`, `PROC`) yazılmıştı ve derleyici "satır içi assembler sözdizimi hatası" veriyordu (ekrandan, 01:10:00). Visual Studio'da bu şekilde tam program yazılamaz. `__asm` bloğu yalnız kod bloğudur: data segment, stack segment ya da baştaki `PUSH DS` gibi koruma satırları yazılmaz, doğrudan kodla başlanır. A, B, C ve `tip` gibi değişkenler yukarıda C değişkeni olarak tanımlanır ve blok içinde kullanılır. Dosyanın uzantısı da C olmalıdır.

**Soru:** Visual Studio'da tamamı assembly olan `.asm` dosyası yazılamaz mı?
**Cevap:** Yazılabilir, ama bu dönemin son haftasının konusudur.

Hoca, Visual Studio yolunun henüz EXE programı anlatılmamışken programları çalıştırabilmek için gösterildiğini söyledi. Artık tam EXE programlar MASM ve LINK ile derlenebildiği için bu yol esas yöntem değildir; ama değişken tanımlamadan bir şeyi hızlıca denemek ya da sonucu C tarafında ekrana yazdırmak için kullanılabilir.

### 6.2 Yığın işaretçisi neden değişiyor?

**Soru:** DEBUG'da SP'nin neye göre değiştiğini anlamadım.
**Cevap:** Yığın `DW 12 DUP(?)` ile tanımlandı. 12 word, 2 ile çarpılınca 24 bayttır. 24'ün onaltılık karşılığı: bir tane 16 çıkarılınca 8 kalır, yani `18h`. Yığına DS atıldığında bir word, yani 2 bayt atılmış olur; `18h − 2 = 16h` kalır. SP, yığında kalan kullanılabilir alanı gösterir; bu yüzden her `PUSH`'ta azalır.

**Soru:** Yığından geri bir şey çekersek SP tekrar artar mı?
**Cevap:** Evet. `PUSH` ile atılan değer `POP` ile çekilince SP yeniden `18h` olur.

### 6.3 `PUSH DS` yapıp neden `POP DS` yapmıyoruz?

**Soru:** Programın başında DS'yi yığına atıyoruz, ama sonda `POP` yapmıyoruz. O zaman atmanın anlamı ne?
**Cevap:** Programın sonundaki dönüş komutu iki çeşittir: `RET` ve `RETF`. `RET` yığından bir word, `RETF` iki word çeker. Dönüşün nereye yapılacağı yığından alınır; bu işlemler `RETF`'in içinde otomatik olarak tanımlıdır. Hoca bir sonraki programda `RETF` sırasında yığının nasıl değiştiğinin incelenmesini önerdi.

> **Ek bilgi (derste anlatılmadı):** DOS bir EXE programı başlatırken DS'ye programın PSP (Program Segment Prefix) bölgesinin segmentini koyar; PSP'nin 0 ofsetinde de programı sonlandıran `INT 20h` komutu bulunur. `PUSH DS` ve `PUSH 0` ile yığına PSP:0000 adresi bırakılmış olur; `RETF` bu adrese döner ve `INT 20h` programı bitirir. 00:50:00 karesinde dönüş sonrasında `075A:0000 CD20 INT 20` görülmesi bununla uyumludur.

## 7. Örnek 2: dizinin küçükten büyüğe sıralı olup olmadığı

İkinci örneğin sorusu ekranda şöyleydi: "Byte tanımlı bir dizinin küçükten büyüğe sıralı olup olmadığını bulunuz." (ekrandan, 01:30:00)

### 7.1 Akış diyagramı

Hoca önce akış diyagramını çizdi. Kullanıcıdan bir şey okunmayacak olsa da girdi olarak `n` ve `dizi[n]` gösterildi.

```text
START
  -> [n, dizi[n]]
  -> knt <- 0, i <- 0
  -> while (knt == 0 && i < n-1):
         if dizi[i] > dizi[i+1]: knt <- 1
         i <- i + 1
  -> if knt == 0:  S = 1   (sirali)
     else:         S = 0   (sirasiz)
STOP
```

`i` çevrim değişkenidir. Döngü `for` değil `while` mantığıyla kurulur, çünkü dizi sırasızsa sonuna kadar gitmeye gerek yoktur. Hoca bunu 13 milyonluk bir dizi örneğiyle açıkladı: ilk iki elemanın sırasız olduğu anlaşıldıysa bütün diziyi dolaşmanın anlamı yoktur.

İki çıkış koşulu vardır. Sırasızlık bulunursa `knt` 1 yapılır ve döngüden çıkılır. Ya da dizinin sonuna gelinmiştir; bu durumda dizi sıralıdır. Koşulun `i < n-1` olmasının nedeni, son eleman ile ondan sonraki (olmayan) elemanın karşılaştırılamamasıdır: son karşılaştırma sondan bir önceki eleman ile son eleman arasındadır. Soru "küçükten büyüğe" dediği için `dizi[i] > dizi[i+1]` durumu sırasızlık demektir. Döngü sonunda `knt` hâlâ 0 ise döngüden ikinci koşul bozulduğu için çıkılmıştır ve dizi sıralıdır.

Yazmaç seçimi: `n` için CX, kontrol (`knt`) için BX, `i` için SI. Dizinin elemanlarına adresleme yapılacağı için `i`'ye SI, DI ya da BX verilebilir; BX kontrol için kullanıldığından SI seçildi. `S` ayrı bir değişken olarak bırakıldı, dizi de doğrudan bellekte adreslenir.

### 7.2 Değişkenlerin tanımı

Data segmentte `dizi DB 1, 2, 3, 4, 5`, `n DW 5` ve `s` tanımlandı.

**Soru:** 5 küçük bir sayı; `n` neden byte değil de word?
**Cevap:** `n` hep CX'e atılarak kullanılacağı için baştan word tanımlanır.

`s` için hoca iki tasarım gösterdi. Başlangıç değeri `?` olabilir; ama `s` baştan 0 verilirse dizi sırasız olduğunda `s`'yi değiştirmeye gerek kalmaz, yalnız sıralı olduğunda 1 yapılır. Tersi de yapılabilir: başta 1 verilip yalnız sırasız durumda 0 yapılır. Hoca bu kez başlangıç değerini 0 seçti.

Stack segment `DW 20 DUP(?)` ile tanımlandı, code segment ve `MAIN PROC FAR` yazıldı, beş standart satır eklendi.

### 7.3 Kodun yazılması

`i`'nin ilk değeri 0 olduğu için `XOR SI,SI` yazıldı. BX de 0 yapılmalıdır; `XOR BX,BX` daha etkilidir, ama sıfırlamanın tek yolunun bu olmadığını göstermek için `MOV BX,0` yazıldı. Sonra `MOV CX,n` ve `DEC CX` geldi: dizi tamamen sıralıysa karşılaştırma n-1 kez yapılır (1 ile 2, 2 ile 3, 3 ile 4, 4 ile 5; 5'i karşılaştıracak bir eleman yoktur).

`while` döngüsü `CMP` komutlarıyla kurulur. Önce `CMP BX,0`; sıfıra eşit değilse `son_if` etiketine atlanır. Hoca bu satırı önce yanlışlıkla `CMP CX,0` yazdı, bir öğrenci düzeltti. Sonra `CMP SI,CX`; döngü SI, CX'ten küçük olduğu sürece sürer, bu yüzden çıkış koşulu "küçük"ün tersi olan "büyük eşit"tir: `JGE son_if`.

**Soru:** Burada `great`/`less`'li atlamalar kullandık, ama `above`/`below`'lu atlamalar da vardı. Neden onları kullanmadık?
**Cevap:** Soru işaretli ya da işaretsiz dememiş, bu örnekte ikisi de doğru çalışır. Sınavda soru "işaretli sayılardan oluşan byte tanımlı bir dizi" derse mutlaka `G`/`L`'li, "işaretsiz sayılardan oluşan" derse `A`/`B`'li atlamalar kullanılmalıdır.

Ardından `dizi[i] > dizi[i+1]` karşılaştırması geldi. Byte dizide sonraki eleman bir sonraki adrestedir, yani `dizi[SI+1]`. Hoca `CMP dizi[SI], dizi[SI+1]` yazıp "Bu konuda fikri olan var mı?" diye sordu. Bir öğrenci iki bellek alanının karşılaştırılamayacağını söyledi; hoca doğru olduğunu, komut setinde böyle bir komut bulunmadığını belirtti. Elemanlardan biri önce yazmaca alınır: `MOV AL,dizi[SI]` ve `CMP AL,dizi[SI+1]`.

Küçük eşitse `artir` etiketine atlanır (`JLE artir`); değilse bir alttaki `MOV BX,1` çalışır. Hoca `IF` yapısını şöyle özetledi: ya `true` koluna dallanılır ve `false` kolundan devam edilir, ya da tersi. Her iki durumda da `artir`'a gelinir: `INC SI` ve `JMP don` ile döngünün başındaki ilk karşılaştırmaya dönülür.

Döngüden çıkılan `son_if`'te `CMP BX,0` yapılır; sıfıra eşit değilse `JNE SON` ile sona gidilir, eşitse `MOV s,1` yazılır. `s` başta 0 verildiği için sırasız durumda bir şey yapmaya gerek yoktur. `s DB ?` olsaydı `JNE L1`, ardından `JMP SON` ve `L1:` etiketinde `MOV s,0` yazmak gerekirdi. Hoca bunun bir tasarım şekli olduğunu ve daha az kodla sonuca ulaştırdığını söyledi.

Ekrandaki son kod (ekrandan, 01:55:00 ve 02:15:00):

```asm
myds   SEGMENT PARA 'veri'
dizi   DB 1, 2, 3, 4, 5
n      DW 5
s      DB 0
myds   ENDS
myss   SEGMENT PARA STACK 'yigin'
       DW 20 DUP(?)
myss   ENDS
mycs   SEGMENT PARA 'kod'
       ASSUME CS:mycs, SS:myss, DS:myds
MAIN   PROC FAR
       PUSH DS
       XOR AX, AX
       PUSH AX
       MOV AX, myds
       MOV DS, AX
       XOR SI, SI
       MOV BX, 0
       MOV CX, n
       DEC CX
don:   CMP BX, 0
       JNE son_if
       CMP SI, CX
       JGE son_if
       MOV AL, dizi[SI]
       CMP AL, dizi[SI+1]
       JLE artir
       MOV BX, 1
artir: INC SI
       JMP don
son_if: CMP BX, 0
       JNE SON
       MOV s, 1
SON:   RETF
MAIN   ENDP
mycs   ENDS
       END MAIN
```

### 7.4 Kod hakkında sorular

**Soru:** `S` için neden bir yazmaç kullanmadık? Buna nasıl karar verdik?
**Cevap:** Bir değer programın akışında birden çok kez kullanılıyor, üzerinde işlem yapılıyorsa yazmaçta tutmak mantıklıdır. `S` ise yalnız bir yerde, tek bir kez atanır. Onu yazmaç üzerinden atamak (`MOV AX,1` ve `MOV s,AX` gibi) lüks olur. Önceki örnekte A, B ve C sürekli birbiriyle karşılaştırıldığı için yazmaçlara alınmıştı, ama `tip` alınmamıştı. Alınsaydı karşılaştırmalarda AH'a yazılıp sonda `MOV tip,AH` denebilirdi; kod yine doğru çalışırdı, ama tek kez kullanılan bir değişkeni yazmaca atamak makul değildir. Hoca ayrıca çarpma ve bölme gibi işlemlerin özellikle uzun sürdüğünü belirtti.

**Soru:** `n`'yi neden `DW` yaptık, `DB` yapmadık?
**Cevap:** `DW 5`, `DB 5`'ten bir bayt fazla yer kaplar. Ama `n` mutlaka CX'e atılacaktır; dönme işlemleri hep CX üzerinden yapılır. Döngüsel bir şey varsa programcı CX'e baktığında işin en fazla kaç kez yapılacağının orada tutulduğunu varsayar.

> **Hocanın vurgusu:** Çevrim `while` da olsa `for` da olsa `n` üzerinden yapılıyorsa sayacı mutlaka CX'e koyun; buna "psikolojik olarak" alışın.

`n` byte tanımlansaydı doğrudan CX'e konamazdı; `XOR CX,CX` ve `MOV CL,n` (ya da `XOR CH,CH` ve `MOV CL,n`) gibi iki satır gerekirdi. Bu durumda veride bir bayt kazanılırken kodda daha fazla bayt yazılmış olur ve kod daha yavaş çalışır. Bu yüzden `n`'yi word tanımlamak daha makuldür.

**Soru:** `MOV CX,n` yerine `MOV CX,LENGTH dizi` diyebilir miydik?
**Cevap:** Diyebiliriz. Daha önce görülen sözde komutlarla (`LENGTH`, `SIZE` ve bir öğrencinin hatırlattığı `TYPE`) eleman sayısı ve dizinin bayt boyu bulunabilir. Ama başkalarının kodunda genellikle bu şekilde görülmez; `n` kullanmak yüksek seviyeli dillerdeki yaklaşıma daha yakındır. Hoca bir uyarı da ekledi: dizi byte tanımlı olduğu için bu yöntem rahat çalıştı. Dizi word tanımlı olsaydı SI her adımda 2 artırılacaktı (`ADD SI,2`); CX 4 iken SI 0, 2, 4, 6 diye gideceği için `CMP SI,CX` karşılaştırması bozulurdu.

### 7.5 Derleme ve deneme

Dosya `191120b.asm` olarak kaydedildi, `masm 191120b.asm;` ile hatasız derlendi, `link` ile bağlandı. Hoca DOSBox'ta `mount` komutunun bir yapılandırma dosyasına yazılarak açılışta otomatik yapılabileceğini, ama herkes görsün diye elle yaptığını söyledi. DEBUG'da `U` ile kod `RETF`'e kadar listelendi, beş satır çalıştırılıp `d ds:0` denince `01 02 03 04 05` (dizi), `05 00` (`n`) ve `00` (`s`) görüldü. `n` word tanımlı olduğu için düşük anlamlı bayt düşük adreste, yüksek anlamlı bayt yüksek adreste durur (`0005` → `05 00`).

`G` ile program bitirilince `s` 1 oldu, çünkü dizi küçükten büyüğe sıralıdır. Dördüncü eleman 6 yapılıp (`1, 2, 3, 6, 5`) yeniden derlenip bağlanınca `s` 0 kaldı (ekrandan, 02:15:00).

## 8. Derleme adımlarının tekrarı ve DEBUG ayrıntıları

### 8.1 DIR komutu

Sohbetten gelen bir soru üzerine `dir` komutu açıklandı: komut isteminde bir klasördeki dosyaları listeler (Linux'taki `ls` gibi). Adın yalnız başı hatırlanıyorsa sonuna `*` konur; `*` "herhangi bir şey olabilir" demektir. Örneğin `dir 191120b.*` uzantısı ne olursa olsun bu adlı dosyaları (ASM, OBJ, EXE) gösterir.

### 8.2 Dosya adları ve klasör yolu

**Soru:** `.asm` dosyasını kaydettim, `mount` yaptım ama DOSBox dosyayı bulamıyor.
**Cevap:** Dosya adı kısa olmalıdır (beş altı, en fazla on karakter kadar), alt çizgi ve tire gibi karakterler kullanılmamalıdır. Türkçe karakter asla kullanılmamalıdır; "o dönemde Türkçe karakterler daha keşfedilmemişti" diye düşünülebilir. `ornek2.asm` gibi adlar sorun çıkarmaz.

**Soru:** Dosyanın kaydedildiği yer önemli mi?
**Cevap:** Evet. Kaydedilen klasörün yolunda da Türkçe karakter ve boşluk olmamalıdır. Örneğin kullanıcı adında Türkçe karakter ve boşluk varsa masaüstüne kaydedilen dosya buradan açılamaz. Bu yüzden hoca `C:\asm` gibi bir klasör kullanıyor.

### 8.3 Hata mesajı ve neden ayrı bağlama

Hoca derleme adımlarını tekrar gösterdi. Derlemede bir hata çıktı: 15. satırda `x` diye tanınmayan bir sembol vardı. `AX` yazılacak yere `X` yazılmıştı; düzeltilip yeniden derlendi. Hata ve uyarı yoksa bağlamaya geçilir. Bağlanan dosya ASM değil, derlemenin ürettiği OBJ dosyasıdır.

**Soru:** Bu neden tek seferde olmuyor?
**Cevap:** Birkaç ders sonra birden çok OBJ dosyası ayrı ayrı oluşturulup birlikte bağlanacak. Bağlama adımının asıl anlamı o zaman ortaya çıkacak.

EXE program, ekrana yazma ya da klavyeden okuma yapıyorsa doğrudan adıyla çalıştırılabilir. Bu derste öyle bir şey yapılmadığı için DEBUG ile çalıştırılır: `U` ile kod görülür, `T` ile satırlar tek tek çalıştırılır (döngü ne kadar dönecekse o kadar `T`), sonucu doğrudan görmek için herhangi bir anda `G` denir, sonra `d ds:0` ile sonuca bakılır. Bunun için aranan değişkenin data segmentte nerede olduğunu bilmek gerekir.

### 8.4 Kod segment boyutunun DEBUG'dan bulunması

**Soru:** Kod segmentin ne kadar yer kapladığını hangi dosyada görüyorduk, OBJ mi?
**Cevap:** LST dosyasında. DEBUG'da da görülebilir: `U` ile listelenince en son `RETF`'ten sonraki adres `0037h`'dır (ekrandan, 01:55:00). Yani kod $3 \cdot 16 + 7 = 55$ bayt yer kaplar.

### 8.5 DS ayarlanmadan G denirse

**Soru:** Baştaki ayarları yapmadan `G` dersem `d ds:0` farklı sonuç gösteriyor.
**Cevap:** `G` programı başarıyla sonlandırır ve sonuçlar doğru hesaplanır. Ama DEBUG'da en son bırakılan DS değeri, sonuçların yazıldığı data segment değildir; `D` ile görüntülenen yer başka bir segment olur. Bu yüzden önce DS'yi ayarlayan satırlar çalıştırılır, sonra `G` ve `d ds:0` denir.

**Soru:** `T` ile nerede duracağımızı nasıl anlayacağız?
**Cevap:** `L` (load) komutuyla program yeniden yüklenebilir. Beş standart satır mutlaka çalıştırılmalıdır. `MOV AX,myds` satırı AX'e segment değerini alır; `MOV DS,AX` satırı çalışınca DS'nin değiştiği görülür. Bundan sonra data segment görüntülenebilir. Hoca bunu `L` ile gösterdi: yüklemeden hemen sonra `d ds:0` anlamsız değerler gösterdi; beş satırdan sonra `01 02 03 04 05` görüldü.

## 9. Örnek 3: başarısız, bütünlemeye kalan ve başarılı öğrenci sayısı

### 9.1 Soru

Ekrandaki soru (ekrandan, 02:25:00): "Alt Seviye Programlama dersinin yıl sonu notları hesaplanmaktadır. Eşik değerin altında notu olan öğrenciler başarısız, eşik değerin üstünde notu olan öğrencilerin not ortalaması hesaplanır ve ortalamanın altında kalan öğrenciler bütünlemeye girmeye hak kazanır. Ortalamanın üstündeki öğrenciler ise dersten başarılı sayılır. 280 kişinin aldığı dersten başarılı, başarısız ve bütünlemeye kalan öğrenci sayısını bulunuz." <!-- BELİRSİZ: sorunun sağ kenarı karede kesik; "olan ö[ğrenciler]", "altında [kalan]", "başarılı[dır]" kısımları hocanın anlatımından tamamlandı -->

Hoca örneği şöyle anlattı: eşik değer 40 olsun; 40'ın altında kalan öğrenci başarısızdır. 40 ve üstündeki öğrencilerin ortalaması (çan) hesaplanır; bunun altında kalanlar bütünlemeye girer, üstünde kalanlar başarılıdır.

### 9.2 Akış diyagramı

Hoca, assembly ile hiç ilgisi olmadan algoritmanın önce akış diyagramında tasarlandığını vurguladı (ekrandan, 02:25:00 ve 02:45:00):

```text
START
  -> [esik, n, not[n]]
  -> kalan = 0, but = 0, basarili = 0, topNot = 0
  -> for i = 0 .. n-1:
         if not[i] >= esik:  topNot += not[i]
         else:               kalan++
  -> esikustu = n - kalan
     ort = topNot / esikustu
  -> for i = 0 .. n-1:
         if ort <= not[i]:        basarili++
         else if not[i] >= esik:  but++
STOP
```

Birinci döngü kalanları sayar ve eşik üstündekilerin notlarını toplar. Toplam öğrenci sayısından kalanlar çıkarılınca eşik üstündeki öğrenci sayısı, toplam not buna bölününce ortalama bulunur. İkinci döngüde ortalamanın üstündekiler başarılı sayılır. Ortalamanın altındaki bir not için bütünleme sayacı hemen artırılmaz; o notun aynı zamanda eşikten büyük ya da eşit olması gerekir, yoksa öğrenci zaten başarısızdır. Hoca bu sorunun başka çözümlerinin de olabileceğini, diyagramda gereksiz bir işlem bulunduğunu ama kafa karıştırmamak için bıraktığını söyledi.

Yazmaç seçimi diyagramın üzerine işaretlendi (ekrandan, 02:45:00): `n` için CX, `i` için SI, birinci karşılaştırmada not için AL, eşik üstü sayısı için CX, ortalama için AL, ikinci döngüde not için AH.

> **Hocanın vurgusu:** BX'i, SI ve DI bitmeden kullanmayın. Karşılaştırmada iki taraf birden bellek değişkeni olamaz, biri yazmaç olmalıdır. Soru "öğrencilerin notları" diyorsa notlar dizisinin byte olduğunu (100'ü aşmaz) ve notların negatif olamayacağını, yani işaretsiz sayı olduğunu hemen fark etmelisiniz.

**Soru:** `not[i] >= esik` karşılaştırmasında neden eşiği bir yazmaca koymadık da her seferinde notu AL'ye aldık? Eşik yazmaçta olsa daha hızlı olmaz mı?
**Cevap:** Mantıklı görünüyor, ama o zaman akış diyagramının dengesi değişir: eşik sol tarafa, not sağ tarafa geçer, "büyük eşit" yerine "küçük" kullanılır ve `true`/`false` kolları yer değiştirir. Yapılabilir; ama diyagram bu şekilde tasarlandığı ve karşılaştırmada ilk operandın AL/AX olması daha hızlı çalıştığı için bu seçildi. Sorunun tek çözümü bu değildir.

> **Ders sonrası not:** 8086'da akümülatöre (AL/AX) özel kısa kodlamalar yalnız anlık (sabit) operandlı biçimlerde vardır (örn. `CMP AL, 40`). Burada eşik bellekte olduğu için `CMP AL, esik` ile başka bir 8 bitlik yazmacın kullanımı arasında büyük olasılıkla bir hız farkı yoktur.

### 9.3 Segmentler ve değişkenler

Dosya `191120c.asm` olarak kaydedildi. Bu kez farklılık olsun diye stack segment önce yazıldı (ekrandan, 02:30:00). Data segmentte değişkenler şöyle tanımlandı (ekrandan, 02:40:00):

- `n DW 280`: öğrenci sayısı.
- `kalan DW 0`, `but DW 0`, `basarili DW 0`: bütün öğrenciler aynı gruba düşebilir ve bu sayı 255'i aşabileceği için word tanımlandı.
- `topNot DW 0`: bütün öğrenciler 100 alırsa toplam 280 · 100 = 28000 olur; 65535'ten küçük olduğu için word yeter.
- `esik DB 40`: notlar 0–100 arasında olduğu için byte.
- `notlar DB 280 DUP(?)`: notlar dizisi.

> **Hocanın vurgusu:** Tanımlar çok önemlidir. Sınavda 780 öğrenci verilirse toplam 78000 olabileceği için `topNot`'un double word tanımlanması gerekir.

Hoca, kodun içinde `topNot` satırına açıklama olarak bu hesabı yazdı.

> **Ders sonrası not:** Karede açıklama `;100*80 = 28000` olarak görünüyor (ekrandan, 02:40:00); hocanın anlattığı hesap 280 · 100 = 28000'dir.

Hoca önce diziyi `not` diye adlandırdı, ama `NOT` bir komuttur. Ayrılmış sözcükler değişken adı olarak kullanılamaz; dizi `notlar` adını aldı. 280 notu tek tek yazmak yerine `DUP(?)` kullanıldı. Hoca, `?` ile başlangıç değerleri rastgele olacağı için gerçek bir denemede değerlerin 0–100 arasında elle yazılması gerektiğini, evde örneğin 28 öğrenciyle denenebileceğini söyledi.

Kod segment, `CAN PROC FAR`, `RETF`, `ENDP`, `ENDS` ve `END CAN` önce yazıldı; hoca blokları baştan kapatmayı sevdiğini söyledi. Beş standart satırdan sonra kod araya yazıldı.

### 9.4 Birinci döngü

`kalan`, `but`, `basarili` ve `topNot` data segmentte zaten 0 olduğu için yeniden sıfırlanmadı. `i` için SI sıfırlandı (`XOR SI,SI`), döngü öğrenci sayısı kadar döneceği için `MOV CX,n` yazıldı. Not AL'ye alınıp eşikle karşılaştırıldı. Notlar işaretsiz olduğu için "büyük eşit" `JAE` ile yazıldı: büyük eşitse `esikustu` etiketine atlanır, değilse `INC kalan` ile kalan artırılır ve `d1` etiketine atlanır.

Hoca, kalanı yazmaçta tutmanın `but` ve `basarili` için de yazmaç gerektireceğini, yazmaç sayısı kısıtlı olduğu için değişken üzerinden gidilebileceğini söyledi. Gerçek bir programda yazmaca almanın kaç milisaniye kazandıracağı hesaplanıp ona göre karar verilmesi beklenir.

`esikustu` etiketinde `topNot += notlar[i]` yazılmalıydı. Hoca bunu öğrencilere yazdırdı:

- Bir öğrenci `MOV AX,topNot`, `ADD AX,notlar[SI]`, `MOV topNot,AX` önerdi. Hoca karede soru işareti olan yeri sordu: boyutlar uyuşmuyor. `notlar[SI]` byte, AX word'dür.

> **Hocanın vurgusu:** "Küçük büyüğün içine sığar" anlayışını lütfen gütmeyin. İki operandın boyutu mutlaka aynı olmalıdır.

- Başka bir öneri notu 1 baytlık bir yazmaçta (BH) saklamaktı.
- Doğru cevap bir öğrenciden geldi: `CBW` (Convert Byte to Word). Not zaten AL'dedir; `CBW` ile AX'e genişletilir ve `ADD topNot,AX` yazılabilir.

Hoca, notları AL'ye almanın bu yüzden de iyi bir seçim olduğunu söyledi: AL'ye alınan değer `CBW` ile hemen AX'e büyütülebiliyor. Alternatif olarak `XOR AH,AH` ile AH sıfırlanıp toplansa da aynı sonuç elde edilir; ama dışarıdan bakan biri AL'nin AX'e büyütülmek istendiğini anlamayabilir. Bunun için ayrı bir komut vardır ve daha etkili çalışır.

> **Ek bilgi (derste anlatılmadı):** `CBW` işaret genişletmesi yapar: AL'nin en yüksek biti 1 ise (değer 127'den büyükse) AH `FFh` olur. Notlar 0–100 arasında olduğu için burada sorun çıkmaz. İşaretsiz ve 127'yi aşabilen byte değerler AX'e genişletilecekse `XOR AH,AH` (sıfır genişletmesi) doğru sonucu verir.

Sonra `d1` etiketinde `INC SI` (dizi byte olduğu için 1 artırmak yeterli) ve `LOOP L1` yazıldı.

### 9.5 Ortalamanın hesaplanması

Eşik üstündeki öğrenci sayısı için CX'e yeniden `n` alındı: `MOV CX,n`, `SUB CX,kalan`. Sonuç CX'te kalır.

**Soru (hocanın sorusu):** CX'e zaten `n` atanmıştı ve döngüde CX'i değiştirmedik; neden yeniden atıyoruz?
**Cevap:** `LOOP` komutu CX'i kendisi otomatik olarak azaltır. `LOOP`'tan çıkıldığında CX her zaman 0'dır; bu yüzden yeniden atanmalıdır.

Sonra ilk kez bir bölme yapıldı. Hoca öğrencilerden `topNot / CX` bölmesini yazmalarını istedi; yazan olmayınca `DIV` komutunu kendisi anlattı. `DIV CX`, AX / CX gibi görünse de böyle bir komut yoktur: bölünen her zaman DX:AX ikilisidir. Bu yüzden önce DX sıfırlanmalıdır, DX'in başka bir iş için kullanılmamış olması da gerekir:

```asm
XOR DX, DX
MOV AX, topNot
DIV CX           ; DX:AX / CX -> Bolum: AX, Kalan: DX
```

**Soru (hocanın sorusu):** Soru sonucu AL'de istiyordu; bölüm AX'te oluştu. Sonuç AL'de mi, AX'te mi?
**Cevap:** Bölüm AX'te oluşur, ama öğrencilerin notları 0–100 arasında olduğu için ortalama da 100'ü aşmaz; AH hiçbir zaman dolmaz, her zaman `00`'dır. Aranan sonuç AL'dedir.

> **Ek bilgi (derste anlatılmadı):** Bütün öğrenciler eşiğin altında kalırsa CX = 0 olur ve `DIV CX` sıfıra bölme kesmesine yol açar. Gerçek bir programda bölmeden önce CX'in 0 olup olmadığı kontrol edilmelidir.

### 9.6 İkinci döngü

SI yeniden sıfırlandı, CX'e yeniden `n` alındı. Not bu kez AH'ye alındı (`MOV AH,notlar[SI]`), çünkü ortalama AL'dedir. `CMP AL,AH` ile ortalama nota göre karşılaştırıldı. Yine işaretsiz sayılarla çalışıldığı için ortalama küçük eşitse `JBE gecti` ile başarılı koluna atlanır. Değilse `CMP AH,esik` yapılır; not eşiğin altındaysa `JB` ile öğrenci zaten sayılmış olduğundan doğrudan döngü sonuna atlanır, değilse `INC but` ile bütünlemeye kalanlar artırılır.

Hoca döngü sonu etiketine önce `kalan` adını vermek istedi, ama aynı adlı bir değişken vardı. Etiket adları değişken adlarıyla aynı olamaz; etiket `kaldi` oldu. `gecti` etiketinde `INC basarili`, `kaldi` etiketinde `INC SI` ve `LOOP L2` yazıldı. Kalanlar birinci döngüde sayıldığı için ikinci döngüde yalnız bütünlemeye kalanlar ve başarılılar sayıldı.

Ekrandaki son kod (ekrandan, 02:40:00 ve 02:55:00):

```asm
mystack SEGMENT PARA STACK 'y'
        DW 20 DUP(?)
mystack ENDS
myds    SEGMENT PARA 'v'
n       DW 280
kalan   DW 0
but     DW 0
basarili DW 0
topNot  DW 0
esik    DB 40
notlar  DB 280 DUP(?)
myds    ENDS
mycs    SEGMENT PARA 'k'
        ASSUME CS:mycs, SS:mystack, DS:myds
CAN     PROC FAR
        PUSH DS
        XOR AX, AX
        PUSH AX
        MOV AX, myds
        MOV DS, AX
        XOR SI, SI
        MOV CX, n
L1:     MOV AL, notlar[SI]
        CMP AL, esik
        JAE esikustu
        INC kalan
        JMP d1
esikustu: CBW            ; AL -> AX
        ADD topNot, AX
d1:     INC SI
        LOOP L1
        MOV CX, n
        SUB CX, kalan
        XOR DX, DX
        MOV AX, topNot
        DIV CX           ; DX:AX / CX -> Bolum: AX, Kalan: DX
        XOR SI, SI
        MOV CX, n
L2:     MOV AH, notlar[SI]
        CMP AL, AH
        JBE gecti
        CMP AH, esik
        JB kaldi
        INC but
        JMP kaldi
gecti:  INC basarili
kaldi:  INC SI
        LOOP L2
        RETF
CAN     ENDP
mycs    ENDS
        END CAN
```

Program `masm 191120c.asm` ile hatasız derlendi, `link` ile bağlandı ve `dir 191120c.*` ile EXE dosyasının oluştuğu görüldü. Hoca notların 28 gibi küçük bir sayıya indirilip elle değer verilerek evde denenmesini ve DEBUG ile analiz edilmesini önerdi; derste programı DEBUG'da çalıştırmadı.

### 9.7 Son sorular

**Soru:** İki koldan da (başarılı ve bütünleme) neden aynı yere dönüyoruz? <!-- BELİRSİZ: sorunun kendisi altyazıda yok (yaklaşık 02:54:18–02:55:19 arası boş); soru hocanın cevabından çıkarıldı -->
**Cevap:** Hangi koldan gelinirse gelinsin bir sonraki notu alabilmek için SI artırılmalıdır. Hoca, son kısımda akış diyagramı ekranda kalmadığı için kodu izlemenin nasıl zorlaştığına dikkat çekti: algoritmayı kafada tasarlarken aynı anda kod yazmak çok zordur. Sınavdan sonraki haftalarda akış diyagramı olmadan yazmayı da göstereceğini söyledi.

**Soru:** `CBW` yapmasaydık nasıl bir hata alırdık?
**Cevap:** Hoca `CBW`'yi kaldırıp denedi. AH'nin ne olduğu bilinmediği için `ADD topNot,AX` yanlış sonuç verir; satırı `ADD topNot,AL` yapınca MASM 30. satırda "operand types must match" hatası verdi. Operand tipleri eşleşmelidir; bu da bir hatadır ve hiçbir hata ya da uyarı kalmamalıdır.

**Soru:** `CBW` nasıl çalışıyor? Yanına bir şey yazmadık, neyi çevireceğini nasıl anlıyor?
**Cevap:** `CBW` operand almayan bir komuttur. Her zaman AL'yi AX'e genişletir. AL negatifse AX de negatif olacak, pozitifse pozitif olacak biçimde genişletir; bu yüzden işaretli sayılarla çalışırken AH'ye doğrudan 0 vermek yeterli olmaz. AH'nin eski değeri kaybolur.

**Soru:** Bütünleme sayacını döngüden önce bir yazmaca alıp döngüde yazmacı artırsak ve döngüden sonra belleğe yazsak daha hızlı çalışmaz mı?
**Cevap:** Çalışır. Örneğin BX kullanılmıyor: döngüden önce `MOV BX,but`, döngüde `INC BX`, döngüden sonra `MOV but,BX` yazılabilir (ekrandan, 03:00:00). Kod biraz daha fazla yer kaplar, ama döngü sayısına bağlı olarak daha hızlı çalışır. Kullanılmayan DI de başarılı sayacı için kullanılabilir. Hoca bu örneklerin ısınma amaçlı olduğunu, ileride bütün yazmaçların kullanılacağı, yazmaç değerlerinin yığında saklanıp başka amaçla kullanılacağı örneklerin geleceğini söyledi.

## Örnek Sorular

**1. Üçgenin tipini bulan EXE programı** (ekrandan, 00:15:00 ve 00:45:00)

Byte tanımlı A, B, C kenar uzunluklarına göre üçgen eşkenarsa `tip` = 1, ikizkenarsa 2, çeşitkenarsa 3 yapan EXE tipi assembly programını yazınız.

> **Çözüm (derste verildi):** Kod Bölüm 1.4'tedir. A = 12, B = 17, C = 12 için DEBUG'da `d ds:0` sonucu `0C 11 0C 02`, yani `tip` = 2 (ikizkenar). (12, 17, 17) için 2, hepsi eşitken 1, hepsi farklıyken 3 bulundu.

**2. Kod segmentin boyutu** (derste sözlü, 00:32:32)

Üçgen tipi programının kod segmenti kaç bayttır?

> **Çözüm (derste verildi):** LST dosyasında son komut `RETF` (`CB`, 1 bayt) `0039h` ofsetindedir; kod segment `3Ah` = 3 · 16 + 10 = 58 bayttır. MAP dosyasında da CODESG uzunluğu `0003AH` görünür (ekrandan, 00:30:00).

**3. SP değeri** (derste sözlü, 00:38:46)

`DW 12 DUP(?)` ile tanımlanan yığında başlangıçta SP kaçtır, `PUSH DS` sonrası kaç olur?

> **Çözüm (derste verildi):** 12 word = 24 bayt = `18h`; başlangıçta `SP=0018`. `PUSH DS` bir word (2 bayt) attığı için `SP=0016` olur, `PUSH AX` sonrası `0014` (ekrandan, 00:40:00 ve 00:45:00).

**4. İki bellek operandının karşılaştırılması** (derste sözlü, 01:40:11)

`CMP dizi[SI], dizi[SI+1]` yazılabilir mi?

> **Çözüm (derste verildi):** Hayır. Komut setinde iki bellek alanını karşılaştıran bir komut yoktur. Elemanlardan biri önce yazmaca alınır: `MOV AL,dizi[SI]` ve `CMP AL,dizi[SI+1]`.

**5. Dizinin sıralılığı** (ekrandan, 01:30:00)

Byte tanımlı bir dizinin küçükten büyüğe sıralı olup olmadığını bulan EXE programını yazınız (sıralıysa `s` = 1, değilse `s` = 0).

> **Çözüm (derste verildi):** Akış diyagramı Bölüm 7.1'de, kod Bölüm 7.3'tedir. `1, 2, 3, 4, 5` için `s` = 1; `1, 2, 3, 6, 5` için `s` = 0 (ekrandan, 02:15:00).

**6. Toplam nota byte notun eklenmesi** (derste sözlü, 02:38:25)

Word tanımlı `topNot` değişkenine, AL'deki byte tanımlı notu ekleyen komutları yazınız.

> **Çözüm (derste verildi):** `CBW` ile AL, AX'e genişletilir ve `ADD topNot, AX` yazılır. `ADD topNot, AL` "operand types must match" hatası verir; `MOV AX,topNot` / `ADD AX,notlar[SI]` önerisi de boyut uyuşmazlığı içerir.

**7. Ortalamanın hesaplanması** (derste sözlü, 02:45:26)

Word tanımlı `topNot`'u CX'teki eşik üstü öğrenci sayısına bölüp ortalamayı AL'de elde ediniz.

> **Çözüm (derste verildi):** `XOR DX,DX`, `MOV AX,topNot`, `DIV CX`. Bölüm AX'te, kalan DX'tedir; ortalama 100'ü aşmadığı için AH = 0 ve sonuç AL'dedir.

**8. Öğrenci notları** (ekrandan, 02:25:00)

Eşik değerin altında notu olanların başarısız, eşik üstündekilerin ortalamasının altında kalanların bütünlemeye kalan, ortalamanın üstündekilerin başarılı sayıldığı 280 kişilik bir derste başarılı, başarısız ve bütünlemeye kalan öğrenci sayısını bulan EXE programını yazınız.

> **Çözüm (derste verildi):** Akış diyagramı Bölüm 9.2'de, kod Bölüm 9.6'dadır. Derste program yalnız derlenip bağlandı, örnek notlarla çalıştırılmadı.

## Dersin Toparlaması

Bu derste EXE tipi bir programın yaşam döngüsü baştan sona görüldü: üç segmentin tanımlanması, `ASSUME`, `PROC FAR`, her programda bulunan beş satır (geri dönüş adresleri ve data segment ayarı), MASM ile derleme, LINK ile bağlama ve DEBUG ile `U`, `R`, `T`, `D`, `G`, `L`, `Q` komutlarıyla adım adım izleme. LST ve MAP dosyalarından kod segment boyutunun nasıl bulunacağı, EXE dosyasının 512 baytlık başlık nedeniyle koddan çok daha büyük olduğu, yığın işaretçisinin her `PUSH` ile 2 azaldığı ve `RETF`'in yığından iki word çekerek programı çağıran yere döndürdüğü görüldü.

İkinci ve üçüncü örneklerde problem çözme yaklaşımı vurgulandı: önce akış diyagramı, sonra yazmaç seçimi, en son kod. Dizinin sıralılık kontrolünde `while` mantığı, işaretli ve işaretsiz atlama seçimi, iki bellek operandının karşılaştırılamaması; not örneğinde ise değişken türlerinin en kötü duruma göre seçilmesi, `LOOP`'un CX'i sıfırlaması, `CBW` ile byte değerin word'e genişletilmesi ve `DIV` komutunun DX:AX bölüneniyle çalışması işlendi. Hoca, sınavdan sonraki haftalarda akış diyagramı olmadan kod yazmanın neden zor olduğunu gösteren örnekler yapacağını ve birden çok OBJ dosyasının birlikte bağlanacağını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
