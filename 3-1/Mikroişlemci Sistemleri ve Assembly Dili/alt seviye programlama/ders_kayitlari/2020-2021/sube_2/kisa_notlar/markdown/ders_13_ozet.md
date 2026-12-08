# Ders 13 Çalışma Özeti: Kesim Birleştirme (Ortak Kod Kesimi) ve MAP Dosyası

## Genel Konular

- Kesmelerle ilgili tekrar soruları
  - Bir kesme hizmet programı da kendisinden daha öncelikli bir kesme gelirse kesilebilir. Hangi kesmenin hangisini bölebileceğini öncelik sıralaması belirler.
  - Kesme hizmet programı da kod, veri ve yığın kullanan, belleğe yerleşik (resident) duran ve boyutu byte olarak bilinen bir programdır. Kendi kullandığı değerleri yığına yazar.
- Kesim (segment) birleştirme
  - Ayrı kaynak dosyalarda yazılan iki yordamın aynı kod kesiminde bulunması sağlanır. Bağlayıcı (linker) iki kesimi tek bir kesim olarak birleştirir.
  - Birleşme için üç koşul gerekir: kesim adları aynı, sınıf (class) adları aynı ve birleştirme tipi `PUBLIC`.
  - Birleşen kesimin boyu iki parçanın boylarının toplamıdır (derste $20h + 22h = 42h$).
- MAP dosyası ile kesim yerleşimini inceleme
  - `LINK` sırasında MAP dosyası istenir. Dosyada her kesimin başlangıç, bitiş ve uzunluk değerleri, adı ve sınıfı görülür.
  - Kesimin hizalama tipi (`BYTE`, `WORD`, `PARA`, `PAGE`) bir sonraki kesimin hangi adresten başlayacağını belirler.
- Örnek 1: word dizide byte bir değerin kaç kez geçtiğini sayan EXE program
  - Ana yordam aranan sayıyı, dizinin adresini ve eleman sayısını yığına atar, `SAYAC` yordamını çağırır. Sonuç AX ile döner.
  - İki yordam ayrı dosyalarda yazılır ve aynı kod kesiminde birleştirilir.
- Örnek 2: dizinin her elemanındaki 1 bitlerini sayıp elemanı bu sayıya bölen EXE program
  - Ana yordam her elemanı sırayla yığına atar ve `SAYveBOL` yordamını çağırır. Dönen sonuç dizinin aynı elemanının üzerine yazılır.
  - Bitler `RCR` (ya da `SHR`) ile tek tek elde bayrağına (CF) çıkarılıp sayılır. Bölme işaretli sayılar için `CWD` ve `IDIV` ile yapılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Byte tanımlı bir değer yığına doğrudan atılamaz
  - Yığın word ile çalışır. Byte değer önce AL'ye alınır, `CBW` ile AX'e genişletilir, sonra `PUSH AX` yapılır. `CBW` işareti de taşıdığı için sayı negatif olsa da doğru çalışır.
- Yığın hesabı tam (precise) yapılmalı
  - Yığın çizilmeli ve BP'ye göre her parametrenin uzaklığı tek tek hesaplanmalıdır. Üç parametreden ikisini doğru bulmak programı çalıştırmaz.
  - Far yordamda yığında CS ve IP birlikte durur. Yordam near olsaydı yalnız IP atılırdı ve bütün uzaklıklar 2 azalırdı.
- `RETF 6` yığından 10 byte çeker
  - 6 byte parametredir, 4 byte da dönüş adresidir (IP ve CS). Kesimler birleştirilmiş olsa bile yordam `FAR` tanımlıysa CS de yığından çekilir. Hoca bunun bir tuzak soru olabileceğini söyledi.
- Sıfıra bölme durumu ayrıca ele alınmalı
  - Hiç 1 biti olmayan sayı 0'dır. 1'lerin sayısı 0 olunca bölme yapılmamalı, değer olduğu gibi (0) döndürülmelidir.
- `RCR` elde bayrağını da döndürür
  - AX ile CF birlikte 17 bitlik bir halka gibi döner. 16 kez döndürülünce AX bozulur. Çözüm: başta `CLC` ile CF sıfırlanır ve döngü 17 kez çalıştırılır.
- İşaretli bölmede DX'i sıfırlamak yanlıştır
  - Negatif bir sayı için DX:AX işaret genişletmesiyle kurulmalıdır. Bunun için `CWD` kullanılır. `CWD` DX'i gizlice değiştirdiği için DX de yığında saklanmalıdır.

## Kısa Tekrar Notları

- Kod kesimi birleştirme: aynı kesim adı, aynı sınıf adı, `PUBLIC` birleştirme tipi.
- Çağrılan yordam tanımlandığı dosyada `PUBLIC`, çağıran dosyada `EXTRN ad:FAR` ile bildirilir.
- MAP dosyası kesimlerin başlangıç, bitiş, uzunluk, ad ve sınıf bilgisini verir.
- Hizalama: `BYTE` sonraki ilk adres, `WORD` 2'ye bölünen, `PARA` 16'ya bölünen (son hex hane 0), `PAGE` 256'ya bölünen (son iki hex hane 0) adres.
- Yığın uzunluğu: `DW 20 DUP(?)` = 40 byte = 28h.
- Parametreler yığına istenen sırada atılabilir; önemli olan alırken sırayı bilmektir.
- Kayıtları sakladıktan sonra `MOV BP, SP` yapılır, parametrelere `[BP+uzaklık]` ile erişilir.
- `RETF n`: n byte parametre ve 4 byte dönüş adresi çekilir.
- Diziyi değil dizinin adresini yığına at (`LEA`). Yordamda adres `MOV` ile alınır, ikinci kez `LEA` yapılmaz.
- Word dizide indis 2'şer artırılır.
- 1 bitlerini sayarken `RCR` için `CLC` ve 17 tur gerekir; `ROL`/`ROR` ya da `SHR` ile bu sorun yoktur.
- İşaretli bölme: `CWD` + `IDIV BX`; bölüm AX'te, kalan DX'te.

## Detaylı Açıklamalar

Derse önceki haftanın kesme konusuyla ilgili sorularla başlandı. Kesmeler bir öncelik sıralamasına göre çalışır. Bir programın kesme almaması istenirse bu istek de sıralamada bir yere karşılık gelir: o sıradaki ve daha düşük öncelikli kesmeler alınmaz, daha yüksek öncelikli olanlar yine alınır. Bir kesme hizmet programı da kendinden öncelikli bir kesme gelirse kesilir. Kesme hizmet programları belleğe yerleştirilmiş, boyutu belli, kendi yığın kullanımı olan programlardır. Kesme kendi değerlerini yığına yazar.

Dersin asıl konusu kesim birleştirmedir. Önceki derslerde alt yordamlara parametre aktarımı yığınla ve ortak veri kesimiyle yapılmıştı. Bu derste kod kesimlerinin ortak kullanımı gösterildi. Ayrı `.asm` dosyalarında yazılan ana yordam ile yardımcı yordamın kod kesimleri, bağlayıcı tarafından tek bir kesimde birleştirilir. Bunun için iki dosyadaki kesim tanımlarında kesim adı ve sınıf adı aynı olmalı, birleştirme tipi `PUBLIC` olmalıdır. Örnekte önce farklı sınıf adları (`'code'`, `'code2'`) ve farklı kesim adlarıyla bağlanınca MAP dosyasında iki ayrı kod kesimi görüldü (20h ve 22h uzunlukta). Ad ve sınıf aynı yapılınca MAP dosyasında tek kod kesimi kaldı ve uzunluğu $20h + 22h = 42h$ oldu. DEBUG ile bakıldığında çağrı `CALL 076F:0020` biçimindeydi: çağıran ve çağrılan aynı CS değerini kullanıyordu (ekrandan, 01:00:00). Hoca birleştirmenin faydası olarak her kesimin ayrı yer tutmasının önlenmesini, kesim sayısının azalmasını ve birleşik kesim içinde adresler bilindiği için etiketlere doğrudan atlanabilmesini saydı.

MAP dosyası üzerinden hizalama tipleri de incelendi. İlk örnekte yığın kesimi 00000h–00027h arasında, uzunluğu 28h idi; çünkü `DW 20 DUP(?)` 40 byte yer tutar ve 40 = 28h. Veri kesimi 1Bh = 27 byte'tır (11 word dizi 22 byte, `n` 2 byte, `aranan` 1 byte, `sonuc` 2 byte). `PARA` hizalamada veri kesimi 27h'den sonraki ilk paragraf olan 30h'den başladı. `BYTE` ya da `WORD` yapılınca 28h'den başladı. `PAGE` yapılınca 100h'den başladı ve sonraki `PARA` kesimler 120h ve 140h'ye yerleşti (ekrandan, 00:45:00 ve 00:50:00).

Birinci örnekte 300 elemanlı word bir dizide byte tanımlı bir değerin kaç kez geçtiği sayıldı (derste 11 elemanlı bir diziyle denendi). Ana yordam aranan değeri `MOV AL, aranan` / `CBW` / `PUSH AX` ile, dizinin adresini `LEA AX, dizi` / `PUSH AX` ile, eleman sayısını `PUSH n` ile yığına atar ve `CALL SAYAC` yapar. `SAYAC` yordamı CX, BX, DI ve BP'yi saklar, `MOV BP, SP` ile n'yi `[BP+12]`, dizi adresini `[BP+14]`, aranan değeri `[BP+16]` konumundan alır. AX sıfırlanır, her eşitlikte `INC AX` yapılır, DI 2 artırılır, `LOOP` ile dizi gezilir ve `RETF 6` ile dönülür. 12 arandığında sonuç 6, 13 arandığında 1, 18 arandığında 0 bulundu.

İkinci örnekte 5 elemanlı word bir dizinin her elemanının ikili gösterimindeki 1'ler sayıldı ve eleman bu sayıya bölündü. `SAYveBOL` yordamı BP, CX, BX ve DX'i sakladıktan sonra parametreyi `[BP+12]` konumundan alır (yordam near olsaydı `[BP+10]` olurdu). AX sıfırsa doğrudan çıkılır. Değilse `RCR AX, 1` ve `JNC` ile 1'ler BX'te sayılır, sonra `CWD` ve `IDIV BX` ile bölünür. İlk çalıştırmada sonuçlar beklenenin iki katı çıktı (FEh için 24h yerine 48h). DEBUG ile izlenince 16 kez `RCR` yapıldıktan sonra AX'in 00FEh yerine 01FCh olduğu görüldü. Sebep, `RCR`'nin CF'yi de halkaya katmasıdır. `CLC` eklenip döngü 17 tura çıkarılınca sonuçlar doğru oldu: 24h, 21h, 23h, 1Ch, 15h (ekrandan, 02:15:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
