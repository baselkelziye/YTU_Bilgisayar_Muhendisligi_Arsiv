# Ders 4 Çalışma Özeti: 8255 Tekrarı, Mod 0 Örnekleri, BSR Modu ve Mod 1'e Giriş

## Genel Konular

- Arayüzler PDF'i (programlama başvuru sayfası)
  - Ders boyunca kullanılacak entegrelerin kontrol kelimesi yapıları, port yön tabloları ve akış diyagramları dört sayfalık bir "arayüzler" belgesinde toplanmıştır. Bit dizilimlerinin ezberlenmesi beklenmez; belgeyi okuyup kullanabilmek beklenir.
  - Belgede 8255 için şunlar vardır (ekrandan, 00:10:00):
    - Adresleme tablosu: $A_1A_0$ = 00 Port A, 01 Port B, 10 Port C (Mod 1/2'de status), 11 kontrol yazmacı.
    - BSR kontrol yazmacı: $D_7=0$, $D_3D_2D_1 = B_2B_1B_0$ (Port C'nin pin numarası), $D_0 = S/\overline{R}$.
    - Mod 0 kontrol yazmacı: $D_7=1$, $D_6D_5=00$, $D_4$=PA, $D_3$=PC üst, $D_2=0$, $D_1$=PB, $D_0$=PC alt; 0 çıkış, 1 giriş.
    - Mod 1 giriş/çıkış blok şemaları, Mod 1 giriş ve çıkış status kelimeleri, Mod 2 kontrol yazmacı ve Mod 2 status kelimesi, ayrıca 8086 bacakları ve bayrakları.
- 16 bitlik veri yolunda 8 bitlik çevre birimi: F8H'den başlayan, yalnız çift adresli 8255
  - 8255'in veri yolu 8 bittir, 8086'nınki 16 bittir. Çift adreslere bir 8255, tek adreslere başka bir 8255 yerleştirilip ikisi birlikte 16 bitlik veri yolu gibi kullanılabilir. Bu örnek o mantığa hazırlıktır.
  - Adresler: Port A = F8H, Port B = FAH, Port C = FCH, kontrol = FEH (ekrandan, 00:15:00). Ardışık çift adresler 2'şer artar; F9H Port B olamaz.
  - Değişen bitler $A_2A_1$ olduğu için işlemcinin $A_2$'si 8255'in $A_1$'ine, $A_1$'i 8255'in $A_0$'ına bağlanır. $A_0$ ise seçim koşuluna girer ($A_0=0$).
  - Chip select için 3'e 8 dekoder ('138) kullanılır: girişlerde $A_3A_4A_5 = 111$ iken 7 numaralı çıkış 0 olur ve $\overline{CS}$'yi sürer. Etkinleştirme uçları: $\overline{E1} = M/\overline{IO}$, $\overline{E2} = A_0$, $E3 = A_7 \cdot A_6$ (AND kapısı) (ekrandan, 00:20:00).
- Aynı adres çözümlemesini kapılarla kurmak
  - Hocanın ilk denediği art arda NAND zinciri doğru çalışmadı; test edilince bazı girişlerde istenmeyen çıkış verdi (ekrandan, 00:25:00).
  - Bir öğrencinin önerdiği çözüm çalıştı: $A_3$-$A_7$ art arda AND kapılarıyla birleştirilir (hepsi 1 ise çıkış 1), $M/\overline{IO}$ ve $A_0$ NOR kapısına girer (ikisi de 0 ise çıkış 1), bu iki çıkış bir NAND'e girer ve $\overline{CS}$ = 0 olur (ekrandan, 00:35:00).
  - Çok girişli tek bir NAND kapısı (1 olması gereken bitler doğrudan, 0 olması gerekenler terslenerek) teoride doğrudur, ama gerçekte bu kadar girişli bir kapı yoktur; çizimlerde gösterim için kullanılır.
- Tek adresli ve sıra düzen (ardışık) yerleştirme
  - Tek adreslerde $A_0 = 1$ şartı aranır, bu yüzden $A_0$ seçim lojiğine terslenerek girer; port seçimi yine $A_2A_1$ ile yapılır.
  - Sıra düzen adreslemede (çift/tek ayrımı olmadan) port seçimi $A_1A_0$ ile yapılır. Bu durumda verinin 16 bitlik yolun alt ya da üst yarısına yazılacağı $\overline{BHE}$ (Bus High Enable) ile belirlenmelidir.
- 8255 modları ve kontrol kelimesi
  - Mod 0: el sıkışma olmadan porta yaz, porttan oku. İki adet 8 bitlik (A, B) ve iki adet 4 bitlik (C üst, C alt) port.
  - BSR (Bit Set/Reset): yalnız Port C'nin tek bir pinini 1 ya da 0 yapar. Mod 1 ve Mod 2'de Port C'nin bazı pinleri el sıkışma işareti olduğu için bu mod önemlidir.
  - Mod 1: el sıkışmalı (handshake) tek yönlü veri aktarımı; Port A ve Port B veri taşır, Port C el sıkışma işaretlerini üretir/alır.
  - Mod 2: yalnız Port A için çift yönlü el sıkışmalı aktarım.
  - Kontrol kelimesi (ekrandan, 00:40:00): $D_7=1$ mod seçimi; $D_6D_5$ Grup A modu (00 Mod 0, 01 Mod 1, 1X Mod 2); $D_4$ Port A; $D_3$ Port C üst; $D_2$ Grup B modu (0 Mod 0, 1 Mod 1); $D_1$ Port B; $D_0$ Port C alt (1 giriş, 0 çıkış). Port B Mod 2'ye alınamaz.
- Tuş takımı (keypad) tarama: pull-up ve pull-down
  - "Sütundan sürülen" tuş takımında sütunlar sırayla taranır, satırlar okunur (ekrandan, 00:45:00).
  - Satırlarda pull-up direnç varsa sütunlar 0 ile taranır ve satırda 0 aranır. Pull-down direnç varsa sütunlar 1 ile taranır ve satırda 1 aranır.
- 7 segment gösterge: ortak anot ve ortak katot
  - Ortak katotta bütün LED katotları birleşip GND'ye bağlanır; segment 1 ile yanar. "0" için 3FH gönderilir.
  - Ortak anotta bütün anotlar birleşip 1'e bağlanır; segment 0 ile yanar. "0" için C0H gönderilir. İki değer birbirinin tümleyenidir.
- Proteus örneği: 8255 Port B'ye bağlı ortak anotlu gösterge
  - Adres çözümleme 74LS137 ile yapılmıştır: $A_5A_6A_7$ = A, B, C girişleri; $A_0$ bir NOT kapısından E1'e, $M/\overline{IO}$ E2'ye, $A_4$ + $A_3$ (OR) LE'ye gider; Y3 çıkışı $\overline{CS}$'dir (ekrandan, 00:55:00).
  - Çıkan adresler: Port A 60H, Port B 62H, Port C 64H, kontrol 66H (ekrandan, 01:00:00).
  - Kontrol kelimesi 80H (her şey Mod 0 ve çıkış). Önce Port B'ye 0FFH yazılıp gösterge söndürülür, sonra `DIGITS` değişkenindeki 0C0H yazılarak "0" gösterilir (ekrandan, 01:05:00).
  - 0-9 rakamlarının ortak anot kodları dizi olarak da tanımlanabilir: 0C0H, 0F9H, 0A4H, 0B0H, 99H, 92H, 82H, 0F8H, 80H, 98H; `DIGITS[i]` ile istenen rakam seçilir (ekrandan, 01:10:00).
  - Dört göstergeli düzende Port C göstergelerin ortak uçlarını sürer; Port C ile sırayla bir gösterge seçilip Port B'den onun rakamı yazılır. Tarama hızlı yapılırsa dört rakam aynı anda yanıyor görünür.
- Proteus örneği: 4 düğme ve 4 LED (Port C)
  - Düğmeler pull-up dirençlerle Port C'nin alt yarısına, LED'ler Port C'nin üst yarısına bağlıdır (ekrandan, 01:15:00).
  - Kontrol kelimesi 81H: Port C üst çıkış, Port C alt giriş, gerisi Mod 0 çıkış (ekrandan, 01:35:00).
  - Döngü: `IN AL,64H`, `OR AL,0F0H`, `CMP AL,0FFH`, `JZ ENDLESS`; bir düğmeye basıldıysa `MOV CL,4`, `SHL AL,CL`, `OUT 64H,AL`. Basılan düğmenin 0'ı 4 bit sola kayınca aynı sıradaki LED'e gelir ve o LED söner.
- BSR mod örneği (ekrandan, 01:40:00)
  - 80H'den itibaren ardışık çift adreslere yerleştirilmiş 8255'te kontrol adresi 86H'dir.
  - PC2'yi 1 yapmak için kontrol kelimesi 0xxx0101 = 05H.
  - PC6'da %66 doluluk oranlı (duty cycle) kare dalga: PC6'yı set et (0xxx1101), iki gecikme bekle; reset et (0xxx1100), bir gecikme bekle; tekrarla.
- Mod 1'e giriş: el sıkışma işaretleri (ekrandan, 01:45:00)
  - Port A giriş: $\overline{STB_A}$ = PC4, $IBF_A$ = PC5, $INTR_A$ = PC3; PC6-7 serbest G/Ç.
  - Port A çıkış: $\overline{OBF_A}$ = PC7, $\overline{ACK_A}$ = PC6, $INTR_A$ = PC3; PC4-5 serbest G/Ç.
  - Port B giriş: $\overline{STB_B}$ = PC2, $IBF_B$ = PC1, $INTR_B$ = PC0. Port B çıkış: $\overline{OBF_B}$ = PC1, $\overline{ACK_B}$ = PC2, $INTR_B$ = PC0.
  - INTE A ve INTE B iç kesme izin bitleridir; Port C pinlerinin BSR ile set/reset edilmesiyle kontrol edilir (INTE A için PC4, INTE B için PC2, giriş modunda).
- Mod 1 giriş ve çıkış zamanlaması (ekrandan, 01:50:00)
  - Giriş: çevre birimi veriyi koyup $\overline{STB}$'yi düşürür, 8255 veriyi tutar ve IBF'yi 1 yapar. $\overline{STB}$ tekrar 1 olduğunda (IBF = 1 ve INTE = 1 iken) INTR 1 olur. İşlemci $\overline{RD}$ ile okur.
  - Çıkış: işlemci $\overline{WR}$ ile yazar, 8255 $\overline{OBF}$'yi düşürerek veri olduğunu bildirir. Karşı taraf veriyi alınca $\overline{ACK}$ gönderir, $\overline{OBF}$ kalkar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Pull-up ve pull-down farkı
  - Pull-up dirençli girişte 0 taranır ve 0 kontrol edilir, pull-down'da 1. Yanlış varsayım bütün tarama kodunu ve kontrol değerini ters çevirir. Hoca sınavlarda bu hatanın her seferinde birkaç kişide görüldüğünü söyledi.
- Ortak anot ve ortak katot farkı
  - Tasarım ortak anotsa gönderilen değer ortak katodun tümleyenidir. Bu fark gözden kaçarsa ters veri gönderilir ve göstergede bir şey çıkmaz.
- Adres çözümlemede dekoder tercih edilmeli
  - Kapılarla da çözüm kurulabilir ve birden fazla doğru çözüm vardır, ama kapı zincirlerinde gözden kaçan bir giriş kombinasyonu devreyi bozabilir. Dekoderde etkinleştirme uçlarına koşulları vermek yeterlidir.
- Kontrol kelimesinin adresi
  - Devre şablonundan adres çıkarmanın ilk amacı kontrol kelimesinin gönderileceği adresi (örnekte 66H) bulmaktır; entegre önce programlanmalıdır.
- Port B Mod 2'yi desteklemez
  - Mod 2'de Port C'nin bitleri Port A'nın el sıkışması için kullanılır.
- Arayüzler belgesini okuyabilmek
  - Mod 1 pin atamaları ezberlenmez, belgeden ve diyagramdan okunur.

## Kısa Tekrar Notları

- 8255: $A_1A_0$ = 00 PA, 01 PB, 10 PC, 11 kontrol.
- Yalnız çift adres: port seçimi işlemcinin $A_2A_1$'i ile, $A_0=0$ seçim koşuluna girer. F8H/FAH/FCH/FEH.
- Yalnız tek adres: $A_0=1$ şartı. Sıra düzen: $A_1A_0$ doğrudan, $\overline{BHE}$ gerekir.
- Kontrol kelimesi: $D_7=1$ mod seçimi, $D_7=0$ BSR.
- BSR: $D_3D_2D_1$ pin numarası, $D_0$ set (1) / reset (0).
- Pull-up: 0 tara, 0 ara. Pull-down: 1 tara, 1 ara.
- Ortak katot "0" = 3FH, ortak anot "0" = C0H.
- 60H/62H/64H/66H örneği: CW 80H, Port B'ye önce 0FFH (söndür), sonra 0C0H.
- 4 düğme 4 LED: CW 81H; `IN`, `OR AL,0F0H`, `CMP AL,0FFH`, `SHL AL,4` ile basılan düğmenin LED'i söner.
- BSR örneği (80H tabanı, kontrol 86H): PC2 = 1 için 05H; %66 kare dalga için PC6 set (0DH) + 2 gecikme, reset (0CH) + 1 gecikme.
- Mod 1: Port A giriş STB=PC4, IBF=PC5, INTR=PC3; Port A çıkış OBF=PC7, ACK=PC6, INTR=PC3; Port B için PC0-PC2.

## Detaylı Açıklamalar

- F8H çift adresli 8255 örneğinde amaç, ileride 16 bitlik veri yolunu iki 8 bitlik entegreyle doldurma fikrine hazırlık yapmaktır. Ardışık çift adresler F8H, FAH, FCH, FEH olduğundan bu dört adres yalnız $A_2A_1$ bitlerinde farklıdır (00, 01, 10, 11). Bu iki bit 8255'in kendi $A_1A_0$ uçlarına verilir. Geriye kalan $A_7$-$A_3$ = 11111, $A_0$ = 0 ve $M/\overline{IO}$ = 0 (G/Ç çevrimi) koşulları chip select lojiğini oluşturur. Dekoderli çözümde $A_3A_4A_5$ dekoderin seçim girişlerine verilir ve 111 için 7 numaralı çıkış kullanılır; $A_7$ ile $A_6$ bir AND kapısından aktif yüksek E3'e, $M/\overline{IO}$ ve $A_0$ aktif düşük E1 ile E2'ye gider (ekrandan, 00:20:00).
- Kapılı çözümde dikkat edilmesi gereken, her ara kapının hangi giriş kombinasyonunda ne ürettiğini tek tek test etmektir. Hocanın art arda NAND'lerle kurduğu ilk zincir, 1-0 gibi girişlerde de 1 ürettiği için yanlış seçim yaptı. Öğrencinin AND zinciri + NOR + son NAND yapısı ise yalnız $A_7..A_3 = 11111$ ve $M/\overline{IO} = A_0 = 0$ iken $\overline{CS}=0$ verir. NOR'un yalnız 00 girişinde 1 ürettiği derste ayrıca doğrulandı.
- Proteus göstergeli örnekte adres analizi tersinden yapılır: 74LS137'nin Y3 çıkışının 0 olması için C B A = $A_7A_6A_5$ = 011 olmalıdır; $A_0$ bir NOT kapısından geçtiği için $A_0 = 0$; $M/\overline{IO} = 0$; OR kapısı ancak 00 girişinde 0 verdiği için $A_4A_3 = 00$. $A_2A_1$ port seçer: 0110 0000 = 60H (Port A), 62H (Port B), 64H (Port C), 66H (kontrol) (ekrandan, 01:00:00).
- Kaynak kod (ekrandan, 01:05:00):

```asm
DATA    SEGMENT PARA 'DATA'
DIGITS  DB 0C0H
DATA    ENDS
...
        MOV AX, DATA
        MOV DS, AX
        MOV AL, 80H
        OUT 66H, AL      ; kontrol kelimesi: hepsi Mod 0, çıkış
        MOV AL, 0FFH
        OUT 62H, AL      ; Port B: göstergeyi söndür (ortak anot)
        MOV AL, 0FFH
        OUT 64H, AL      ; Port C (bu örnekte kullanılmıyor)
        MOV AL, DIGITS
        OUT 62H, AL      ; "0" yaz
ENDLESS:
        JMP ENDLESS
```

- Kodlamada H segmenti en anlamlı bit, A segmenti en düşük anlamlı bit kabul edilmiştir. Ortak anotta yanacak segmentlere 0 verilir: "0" için a-f yanar, g ve h söner: 1100 0000 = C0H. Ortak katotta aynı segmentler 1 ile yanar: 0011 1111 = 3FH.
- Dört düğme dört LED örneğinde düğmeler basılmadığında pull-up nedeniyle 1 okunur. Okunan değerin üst yarısı `OR AL,0F0H` ile 1'e çekilir; böylece hiç basılmadıysa AL = 0FFH olur ve `CMP`/`JZ` döngüyü sürdürür, port yeniden yazılmadığı için LED'lerin son durumu korunur. Örneğin PC2'deki düğmeye basılınca AL = 1111 1011 olur, 4 bit sola kaydırılınca 1011 0000 olur ve PC6'daki LED söner (ekrandan, 01:35:00).
- BSR örneğinde kare dalga yalnız PC6'nın set ve reset edilmesiyle ve gecikme altprogramlarıyla üretilir: set sonrası iki gecikme, reset sonrası bir gecikme, yani periyodun üçte ikisi yüksek kalır (ekrandan, 01:40:00).
- Mod 1 girişinde $\overline{STB}$ "veriyi gönderdim" işaretidir, IBF "veri giriş tutucusuna alındı" anlamına gelir ve karşı tarafa bir tür onay olur. INTR işlemciyi bilgilendirir; işlemci okumayı kesme geldikten sonra yapar. Çıkışta $\overline{OBF}$ "porta veri yazıldı" bildirimi, $\overline{ACK}$ ise karşı tarafın "veriyi aldım" yanıtıdır.
- Ders sonrası not: Hoca BSR anlatırken "C portunun 7 portu" dedi; Port C'nin PC0-PC7 olmak üzere 8 pini vardır, $D_3D_2D_1$ = 000-111 bu 8 pini seçer.
- Ders sonrası not: Hoca Mod 1 giriş zamanlamasında kesmenin "strobe bittikten bir süre sonra" bittiğini söyledi. Slayttaki tanıma göre INTR, $\overline{RD}$'nin düşen kenarıyla sıfırlanır; IBF ise $\overline{RD}$'nin yükselen kenarıyla sıfırlanır (ekrandan, 01:50:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
