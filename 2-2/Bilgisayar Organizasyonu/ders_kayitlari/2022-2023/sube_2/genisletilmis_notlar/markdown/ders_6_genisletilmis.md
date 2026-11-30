# Ders 6 Genişletilmiş Notu: Komut Kümesi Mimarisi, Adresleme Modları ve Tek Çevrimli Bilgisayarın Veri Yolu

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Komut Kümesi ve Donanım İlişkisi
- 2. Komut Biçimi: Opcode, Mode, Adres
- 3. Program Sayacı ve Akümülatörlü Örnek Makine
- 4. Adresleme Modları
- 5. CISC ve RISC
- 6. Veri Transfer Komutları
- 7. Aritmetik Komutlar
- 8. Mantık ve Bit İşleme Komutları
- 9. Load/Store Mimarisi ile Örnek Program
- 10. Kaydırma ve Döndürme Komutları
- 11. Program Kontrol Komutları
- 12. Durum Bayrakları
- 13. Koşullu Dallanma: İşaretsiz ve İşaretli Sayılar
- 14. Kesme (Interrupt)
- 15. 4 Bitlik Bir Karşılaştırma Örneği
- 16. Tek Çevrimli Bilgisayarın Veri Yolu
- 17. Aritmetik Birim Tasarımı
- Örnek Sorular

## 1. Komut Kümesi ve Donanım İlişkisi

Ders Mano, Kime ve Martin'in "Logic and Computer Design Fundamentals" kitabını izliyor. Hoca bu derste kitapta biraz ileri atlayıp komut kümesiyle ilgili konuları anlattı; ders sonunda da "Computer Design Basics" bölümüne geçti. Hocaya göre bu haftanın konuları, lojik ve alt seviye programlama altyapısı olan biri için zor değildir; almamış olanların da anlayacağı biçimde anlatıldı.

Dersin genel hedefi bir bilgisayar mimarisi kurmaktır. Assembly'de şöyle bir kod parçası yazdığımızı düşünelim: `ADD R1, R2` (R1 ile R2'yi topla, sonucu R1'e yaz), ardından bir değeri belleğe yazan bir store, bellekten bir değer getiren bir load, bir yere dallanan bir jump ve `AND R1, R2` gibi bir mantık işlemi. Şimdiye kadar bu kodun arkasında hangi donanımların çalıştığını pek bilmiyorduk. Bu ve sonraki derslerde bir komut kümesini gerçekleştirecek donanımın nasıl tasarlanacağı konuşulacak.

Bu küçük kümede bile toplama ve çıkarma için bir aritmetik birim, AND için bir mantık birimi, kaydırma için yine bir birim gerekir. Bunların hepsine birlikte ALU (aritmetik lojik birim) denir. Ayrıca komut yazıldığında ilgili kontrol sinyallerini üretecek ve bunları ilgili kapı dizilerine uygulayacak bir donanım gerekir. İş bununla da bitmez: bellekten bir değeri yazmaca getirmek, yazmaçtaki bir değeri belleğe yazmak, bir işlemin sonucu sıfırsa programın akışını değiştirmek isteyebiliriz.

Her işlemcinin bir komut kümesi mimarisi (instruction set architecture, ISA) vardır ve istenen işlem bu kümenin komutlarıyla yazılır. Yazılım tarafında yazılan her komut arka planda bir donanıma bağlıdır; bu yüzden ikisi birlikte tasarlanır. Buna hardware/software co-design denir. Örneğin kümeye MUL komutu eklenebilir, ama o zaman arka tarafa bir çarpıcı devre koymak gerekir.

## 2. Komut Biçimi: Opcode, Mode, Adres

Her komut üç bölgeye ayrılabilir (ekrandan, 00:15:00):

```text
+----------+--------+----------------------+
|  Opcode  |  Mode  |  Address or operand  |
+----------+--------+----------------------+
```

**Opcode.** Hoca öğrencilere opcode'un ne olduğunu sordu. Opcode, ilgili komutun kimliği (ID'si) gibi düşünülebilir. Kümedeki her komuta (toplama, çarpma, store vb.) bir opcode karşılık gelir; örneğin AND işleminin kodu 0001, ADD'in kodu 0010 olabilir (ekranda kalemle yazılan örnek). Opcode için ayrılan bit sayısı, kümede en çok kaç komut olabileceğini belirler: 4 bit ayrıldıysa $2^4 = 16$ komut olabilir.

**Mode.** Hoca bunu da sordu ve kendisi cevapladı: mode alanı adresleme modunu seçer. `ADD R1, R2` yazmaçlar üzerinden işlem yapar; bu, örneğin 0. moda karşılık gelebilir. Başka bir modda R2 bir adres gibi görülür, o adresteki değer alınıp R1 ile toplanır. Bir başka modda sabit bir değer kullanılır: `ADD R1, #5` kabaca $R1 \leftarrow R1 + 5$ demektir ve bu immediate (anlık) moda karşılık gelir. Hoca burada komut yazımlarının yaklaşık olduğunu, komutlara takılmamak gerektiğini belirtti.

**Adres ya da operand.** Son alan, işlemin hangi bileşenlerle yapılacağını söyler: R1, R2 gibi yazmaçlar ya da doğrudan bir adres.

Özetle bir komutun bir bölümü hangi işlemin yapılacağını, bir bölümü hangi adresleme modunun kullanılacağını, son bölümü de hangi bileşenlerle sonuç üretileceğini söyler.

## 3. Program Sayacı ve Akümülatörlü Örnek Makine

### 3.1 Program sayacı

Bir bilgisayar mimarisinde program sayacı (program counter, PC) tanımlanır. PC sıfırdan ya da belirli bir adresten başlar ve komutlar sırayla işlenir. PC 0'ı gösterirken kontrol birimi çözülmesi gereken komutun yerini bilir; o komutu alır, çözer, ne yapılacağını anlar ve yürütür. Komut bitince PC, 1 ya da ilgili word değeri kadar artar ve sıradaki komuta geçilir.

Dallanma varsa, örneğin bir jump yazıldıysa, jump'ın arka planında PC'nin içeriği değiştirilir. PC'ye 500 yazılırsa program 500'den devam eder. Dallanma komutlarının arka planı kabaca budur.

Assembly'de yazılan kod derlenince makine koduna dönüşür ve program belleğine yerleşir. Program bellekte sırayla okunarak işletilir; bir yerde biter ya da döngüdeyse dönmeye devam eder.

**Soru:** Program counter, alt seviye programlama dersindeki instruction pointer mı? **Cevap:** Bir öğrenci aramayla ikisinin aynı şey olduğunu doğruladı. Kitapta ve genel kullanımda "program counter" adı geçtiği için derste bu ad kullanılacak.

### 3.2 Doğrudan adresli yükleme

Örnek makinede işlem sonuçlarının biriktiği özel bir yazmaç, akümülatör (ACC) vardır; ayrıca PC'yi tutan bir yazmaç ve kod belleği bulunur. Program ve veri aynı belleği paylaşır: 500'e kadar program, 500'den sonra veri vardır (bazı sistemlerde iki bellek ayrıdır).

İlk örnek (ekrandan, 00:20:00):

- PC = 250; 250. gözde Opcode ve Mode, 251. gözde ADRS, 252. gözde sonraki komut.
- Opcode: Load ACC. Mode: Direct address. ADRS: 500.
- 500. gözde 800 vardır.
- Operation: $ACC \leftarrow 800$.

Doğrudan adreslemede adres alanındaki 500 bir adres olarak kullanılır: 500. göze gidilir, oradaki 800 getirilip akümülatöre yazılır. Yazmaç transfer dilindeki karşılığı ACC'ye 800 atanmasıdır.

### 3.3 Akümülatör sıfırsa dallanma

İkinci örnek farklı bir bellek yerleşimiyle verildi (ekrandan, 00:25:00):

- PC = 300; 300. gözde Opcode ve Mode, 301. gözde ADRS, 302. gözde sonraki komut, 500. gözde başka bir komut.
- Opcode: Branch if ACC = 0. Mode: Direct address. ADRS: 500.
- Operation: $ACC = 0$ ise $PC \leftarrow 500$, $ACC \neq 0$ ise $PC \leftarrow 302$.

Önce akümülatörün değeri sıfırla karşılaştırılır. Sıfırsa PC'ye verilen adres (500) yazılır. Değilse PC ile ilgili ekstra bir şey yapmaya gerek yoktur; PC zaten kendiliğinden 2 artar ve 302 olur. Akümülatörde 5 varsa koşul tutmaz ve program 302'den sürer; 0 varsa program 500. satırdan devam eder.

**PC neden 2'şer artıyor?** Bu örnekte opcode ve mode birlikte bir word, adres de bir word kaplar. PC 1 artsaydı 301'e, yani adres alanına giderdi; bunun anlamı yoktur, çünkü sıradaki opcode 302'dedir. Bu işlemciden işlemciye değişir; bazı yapılarda 4'er atlamak gerekebilir. Bu dersteki bütün örneklerde artış 2'dir.

## 4. Adresleme Modları

Hoca önceki örnekleri bir ısınma turu saydı ve adresleme modlarını kitabın şekli üzerinden ayrıntılı gösterdi. Tasarlanacak işlemci farklı adresleme modlarını destekleyebilir; bu tasarımcıya kalmıştır. Bu modların çoğunun 8086'da da karşılığı vardır.

Kullanılan bellek görüntüsü (ekrandan, 00:30:00 ve 00:35:00):

| Adres | İçerik |
|---|---|
| 250 | Opcode, Mode |
| 251 | ADRS or NBR = 500 |
| 252 | Next instruction |
| 400 | 700 |
| 500 | 800 |
| 752 | 600 |
| 800 | 300 |

Yazmaçlar: PC = 250, R1 = 400. Komut: Load to ACC (LDA).

### 4.1 Doğrudan (direct)

Adres alanındaki değer adres olarak kullanılır; belirtilen bellek gözündeki değer akümülatöre yüklenir. 500. göze gidilir ve $ACC \leftarrow M[500] = 800$.

### 4.2 Anlık (immediate)

Kodda `#` ile gösterilir. `LDA FFH` gibi bir yazım o adresteki değeri yüklerken, `LDA #5` akümülatöre doğrudan 5 sabitini yükler. Örnekte NBR = 500 sayısının kendisi akümülatöre yazılır: $ACC \leftarrow 500$. Anlık modda hiçbir bellek gözüyle ilgilenmeye gerek yoktur.

### 4.3 Dolaylı (indirect)

Komutta köşeli parantezle gösterilir. Adres alanında belirtilen göze gidilir ve oradaki değer yeniden adres olarak kullanılır. 500. gözde 800 vardır; 800. gözdeki 300 getirilip akümülatöre yüklenir: $ACC \leftarrow M[M[500]] = 300$. Hocanın deyişiyle iki tur gidilmiş olur.

Hoca, "Bunlara ne gerek var?" sorusunu öngörerek bu modların hepsinin kullanılan, ihtiyaçtan doğmuş şeyler olduğunu söyledi.

### 4.4 Bağıl (relative)

Adres alanındaki değere PC eklenir ve bulunan adresteki değer getirilir. Komut okunduktan sonra PC'nin beklediği değer 252'dir. $500 + 252 = 752$; $ACC \leftarrow M[752] = 600$ (ekrandan, 00:35:00).

### 4.5 İndisli (index)

Bağıl moddaki gibidir, yalnız PC yerine bir yazmaçta belirtilen değer eklenir. Adres alanı 500, R1 = 400 olduğundan 900. göze gidilir ve oradaki 200 akümülatöre yazılır: $ACC \leftarrow M[500 + R1] = M[900] = 200$.

<!-- BELİRSİZ: 900. göz ve 200 değeri okunan karelerde görünmüyor; değer altyazıdan alındı. -->

### 4.6 Yazmaç (register) ve yazmaç dolaylı (register indirect)

Yazmaç modunda R1'in içeriği akümülatöre yüklenir: $ACC \leftarrow R1 = 400$. Yazmaç dolaylı modda 400 bir adres gibi görülür ve o gözdeki değer yüklenir: $ACC \leftarrow M[R1] = M[400] = 700$.

### 4.7 Etkin adres sorusu

**Soru:** Anlık değer için gösterilen etkin adres neyin adresi? **Cevap:** Hoca önce adresin 252 olması gerektiğini düşündü, sonra tabloya yeniden bakıp düzeltti: etkin adres 500 değerinin bulunduğu yeri gösterir ve 500 komutun 251. gözündedir. Bu yüzden anlık modda etkin adres 251'dir. Hoca, tablodaki bu sütunun takip kolaylığı için yazıldığını, çok sorulan bir şey olmadığını ekledi.

### 4.8 Modlar neden var?

Öğrenciler adresleme yöntemlerini alt seviye programlama dersinde gördüklerini söyledi. Hocaya göre tasarlanacak yapıda bunların hepsi olmayabilir, ama desteklendikçe programcının eli güçlenir. Örneğin anlık mod olmasaydı akümülatöre bir sabit yüklemek için önce sabiti bir yazmaca yükleyip sonra yazmaçtan akümülatöre aktarmak gerekirdi.

## 5. CISC ve RISC

İki tür bilgisayar mimarisi vardır: CISC (complex instruction set) ve RISC (reduced instruction set). Hoca farkı hatırlayan olup olmadığını sordu.

**Soru:** Biri açık kaynak, diğeri şirketlerin kullandığı mimari mi? **Cevap:** Tam olarak değil.

CISC, 8086'da kullanılan türden komutları içerir. Elde çok sayıda komut vardır (hoca x86 için 300'ün üstünde dedi) ve kodlarken uygun olan seçilir. Komutların uzunlukları aynı olmayabilir; ayrıca her komut aynı sürede çalışmaz: çarpma birkaç çevrim beklerken toplama bir çevrimde biter.

RISC'te komut sayısı azdır; çoğu zaman 50 civarındadır, 10 komutla işi götürenler bile olabilir. Bir komutu diğerlerinden türetmek için programcının "takla atması" gerekir, yani yazılımcının işi zorlaşır. Buna karşılık her komut aynı sürede, aynı çevrimde çalışır ve bütün komutların uzunluğu aynıdır (örneğin hepsi 20 bit); CISC'te ise kimi komut 32, kimi 10 bit olabilir. Bu derste daha basit olan RISC yapısı üzerinden ilerlenecek.

## 6. Veri Transfer Komutları

Kitaptaki tipik veri transfer komutları (ekrandan, 00:40:00):

| Ad | Mnemonic |
|---|---|
| Load | LD |
| Store | ST |
| Move | MOVE |
| Exchange | XCH |
| Push | PUSH |
| Pop | POP |
| Input | IN |
| Output | OUT |

Her kısaltma bir opcode'a karşılık gelir. Yalnız bu 8 komut varsa 3 bit yeter: 000, 001, 010, ... gibi $2^3 = 8$ kod.

- **Load:** Bellekten işlemciye, yani bir yazmaca bilgi taşır. Bellekteki bir değerle işlem yapmak için önce onu kendimize getirmemiz gerekir.
- **Store:** Yazmaçtaki değeri belleğe yazar.
- **Move:** Bir yazmaca değer atar.
- **Exchange:** Üçüncü bir yazmaca gerek duymadan iki yazmacın içeriğini takas eder. Bazı mimariler bunu sağlar.
- **Push ve Pop:** Yığın işlemleridir; bilgi yığına doldurulur ya da yığından geri çekilir. Yığına veri atıldığında yığın göstericisi (stack pointer) 1 ya da 2 azalır; bu sayıya takılmamak gerekir. Önemli olan, yığın göstericisinin her zaman yığının tepesini göstermesi ve push/pop sırasında kendiliğinden güncellenmesidir; tıpkı PC'nin kendiliğinden artması gibi, ekstra bir işlem gerekmez.
- **In ve Out:** Mimarinin dış giriş ve çıkışlarıyla haberleşir. Bir LED yakmak ya da bir motoru çalıştırmak bir çıkıştır.

## 7. Aritmetik Komutlar

Bir işlemcinin en önemli özelliği işlem yapabilmesidir. Tipik aritmetik komutlar (ekrandan, 00:50:00): INC, DEC, ADD, SUB, MUL, DIV, ADDC, SUBB, SUBR, NEG.

- **INC / DEC:** Değeri bir artırır ya da bir azaltır.
- **ADD:** İki ya da üç operand alabilir. `ADD R1, R2, R3` bazı donanımlarda $R1 \leftarrow R2 + R3$ demektir; kitap bu yazımı kullanır. Bazı donanımlarda `ADD R1, R2` yazılır ve $R1 \leftarrow R1 + R2$ yapılır. Her assembly'nin tanımı farklıdır; derste kitaptaki gibi iki kaynak ve bir hedef kullanılacak.
- **SUB:** $A - B$'yi hesaplar. İkiye tümleyen aritmetiğinde B'nin değili alınıp 1 eklenir ve A ile toplanır: $A - B = A + \overline{B} + 1$; burada $\overline{B} + 1 = -B$'dir (ekrandan, 00:50:00).
- **MUL / DIV:** Çarpıcılarla ya da kaydırmayla yapılabilir; bir bit dizisini sağa ya da sola kaydırmak bölme ya da çarpma yapar.
- **ADDC (add with carry):** Hoca bunun ne işe yaradığını sordu; bir öğrenci taşma durumunda toplamayı doğrulamaya çalıştığını, bir başkası elde bayrağıyla topladığını söyledi. Doğrusu elde bayrağıyla toplamadır.
- **SUBB (subtract with borrow):** Ödünçle (eldeyle) çıkarmadır; borrow, carry'ye benzer düşünülebilir.
- **SUBR (subtract reverse):** $A - B$ yerine $B - A$ hesaplar.
- **NEG (negate):** Hoca, NEG'in eksiyle çarpmaya mı yoksa bire tümleyen almaya mı karşılık geldiğini sordu. Bir öğrenci bire tümleyen, bir başkası eksiyle çarpma dedi. Bu derste NEG eksiyle çarpmadır: aritmetik işlemlerde ters alma, toplamaya göre ters almadır, yani $-B$. $B - A$ elde edilip NEG uygulanarak da $A - B$ bulunabilir.

Mantık işlemlerinde göreceğimiz complement ise NOT, yani bire tümleyendir. Böylece komut kümesinde hem ikiye hem bire tümleyen almak mümkün olur.

## 8. Mantık ve Bit İşleme Komutları

Tipik mantık ve bit işleme komutları (ekrandan, 00:55:00):

| Ad | Mnemonic |
|---|---|
| Clear | CLR |
| Set | SET |
| Complement | NOT |
| AND | AND |
| OR | OR |
| Exclusive-OR | XOR |
| Clear carry | CLRC |
| Set carry | SETC |
| Complement carry | COMC |

İstenen bit temizlenebilir ya da kurulabilir, yazmacın değili alınabilir, AND, OR ve XOR uygulanabilir; elde biti üzerinde işlem yapan komutlar da vardır. Bunlar kod yazmayı kolaylaştıran yollardır.

### 8.1 Bir bitin sınanması

Hoca şu soruyu sordu: 8 bitlik R1 yazmacının belirli bir bitinde 1 olup olmadığını hangi komutla sınayabiliriz? Bir öğrenci ondalık 8 ile AND'leyip sonucu kontrol etmeyi önerdi. Hoca önce bitleri ters sırada yazıp "dördüncü bit" dedi, sonra LSB sağda, MSB solda olacak şekilde düzeltti ve sınanan biti 3. bit (0'dan sayarak) olarak aldı. Maske $0000\,1000_2 = 08H$'dir; R1 bu maskeyle AND'lenir. Bu bir maskeleme işlemidir; sonuca göre bir dallanma yapılabilir. Benzer şekilde bir bitin sıfır olup olmadığı da AND ya da OR ile denetlenebilir.

### 8.2 Birlerin sayılması

İkinci soru: R1'de $1011\,1011$ gibi 8 bitlik bir değer var; kaç tane 1 olduğu nasıl sayılır? Hoca bunu biraz erken sorduğunu söyleyip cevabı verdi: kaydırma işlemlerinde her kaydırmada en düşük anlamlı bit elde bayrağına (carry) düşer. Bir kez kaydırıp ADDC ile toplamak o bitin değerini sayaca ekler. 8 bit için bu bir döngü olarak 8 tur çalıştırılırsa toplam 1 sayısı elde edilir. Yani yalnız mantık işlemleri değil, aritmetik işlemler de birlikte kullanılabilir.

## 9. Load/Store Mimarisi ile Örnek Program

Aradan sonra hoca kitaptan bir program gösterdi ve kitabı izlemenin yararlı olacağını, derste anlatılanların çok daha geniş hâlinin orada bulunduğunu söyledi. RISC mimarisine load/store mimarisi de denir: işlem yapmak için değerler önce yazmaçlara yüklenir, işlem yazmaçta yapılır ve sonuç büyük olasılıkla bir yere store edilir.

Örnek program (ekrandan, 01:10:00):

```text
LD   R1, A        R1 <- M[A]
LD   R2, B        R2 <- M[B]
ADD  R3, R1, R2   R3 <- R1 + R2
LD   R1, C        R1 <- M[C]
LD   R2, D        R2 <- M[D]
ADD  R1, R1, R2   R1 <- R1 + R2
MUL  R1, R1, R3   R1 <- R1 x R3
ST   X, R1        M[X] <- R1
```

A adresindeki değer R1'e, B adresindeki değer R2'ye getirilir; bu doğrudan adreslemedir. Ardından toplam R3'e yazılır. Sonra C ve D adreslerindeki değerlerle R1 ve R2 güncellenir ve toplanıp R1'e yazılır. En sonunda R1 ile R3 çarpılıp yine R1'e yazılır ve sonuç store ile X adresine kaydedilir. Program $X = (A + B)(C + D)$ hesaplar. Sekiz komut vardır; PC 0'dan başlarsa her komuttan sonra 2 artar (0, 2, 4, 6, ...).

## 10. Kaydırma ve Döndürme Komutları

Kaydırma için kaydırmalı yazmaçlar kullanılabileceği önceki haftalarda konuşulmuştu; burada arka planı düşünmeden komutların ne yaptığı anlatıldı. Kitaptaki tipik kaydırma komutları (ekrandan, 01:20:00):

| Ad | Mnemonic | Davranış |
|---|---|---|
| Logical shift right | SHR | Soldan 0 girer, en sağdaki bit C'ye çıkar |
| Logical shift left | SHL | Sağdan 0 girer, en soldaki bit C'ye çıkar |
| Arithmetic shift right | SHRA | En soldaki (işaret) bit korunur ve kendini besler, en sağdaki bit C'ye çıkar |
| Arithmetic shift left | SHLA | Sağdan 0 girer, en soldaki bit C'ye çıkar |
| Rotate right | ROR | En sağdaki bit hem C'ye hem en sola geri girer |
| Rotate left | ROL | En soldaki bit hem C'ye hem en sağa geri girer |
| Rotate right with carry | RORC | C halkaya katılır; en sağdaki bit C'ye, eski C en sola girer |
| Rotate left with carry | ROLC | C halkaya katılır; en soldaki bit C'ye, eski C en sağa girer |

Komutlar mantıksal ve aritmetik olarak iki gruba ayrılabilir.

### 10.1 Mantıksal kaydırma

R1'de $1111\,0000$ varken `SHR R1` uygulanırsa en sağdaki 0 elde bayrağına geçer, bütün bitler bir sağa kayar ve soldan sabit olarak 0 girer: sonuç $0111\,1000$, C = 0 olur.

**Soru:** Bir kez sağa kaydırınca değer nasıl değişir? **Cevap:** (Bir öğrenci) İkiye bölünür. Hoca sola kaydırmanın da 2 ile çarptığını, 2'nin kuvvetleriyle çarpma ya da bölmede bunun kullanılabileceğini ekledi. Mantıksal kaydırmalar hiçbir şeyi umursamadan kaydırır; dışarı çıkan en yüksek ya da en düşük bit C'ye atılır.

### 10.2 Aritmetik kaydırma

Aritmetik sağa kaydırma en yüksek anlamlı biti korur. **Soru:** Bu ne sağlar? **Cevap:** (Bir öğrenci) Sayı negatifse baştaki 1 sağa giderse sayı pozitif gibi olur. Hoca bunu işaretli sayılarda işareti korumak diye özetledi: en yüksek bit negatiflik biti olduğu için yerinde kalır.

Örnek: $1100\,0000$ işaretli bir sayıdır. Hoca değerini sordu; bir öğrenci $-64$ dedi. Öğrencinin pratik yolu: işaret biti 1 olduğu için sayı eksidir; kalan 7 bitte tek 1, $2^6 = 64$'tür. Hocanın yolu ikiye tümleyendir: değili $0011\,1111$, 1 eklenince $0100\,0000 = 64$; sayı negatif olduğu için $-64$ (ekrandan, 01:20:00).

SHRA uygulanınca en yüksek bit yerinde kalır ve kendini besler, sonuç $1110\,0000$ olur (SHR olsaydı soldan 0 girer, sonuç $0110\,0000$ olurdu). Bir öğrenci değeri $-96$ diye tahmin etti; hoca hesabı açtı: değili $0001\,1111$, 1 eklenince $0010\,0000 = 32$, yani sonuç $-32$. İşaret korunarak değer yarıya inmiştir.

Sola kaydırmada aritmetik ile mantıksal arasında fark yoktur; ikisinde de sağdan 0 girer ve koruma işlemi yoktur.

### 10.3 Döndürme

Döndürmede en düşük anlamlı bit atılmaz, öbür uca geri beslenir. $1111\,0000$ sağa döndürülürse en sağdaki 0 başa geçer: $0111\,1000$. Bilgi hiç kaybedilmez. Sola döndürme bunun tersidir. ROR ve ROL'da dışarı çıkan bit hem C'ye yazılır hem öbür uca geri girer. Eldeli döndürmede (RORC, ROLC) veri 8 bit olsa da C halkaya katıldığı için 9 bitlik bir döndürme gibi çalışır. Hoca kitaptaki çizimlerin komutu bilmeyen birinin bile işleyişi canlandırabileceği kadar açık olduğunu söyledi.

> **Hocanın vurgusu:** Kaydırmalarla ve işaretli değer hesaplarıyla ilgili pratik yapmak herkes için iyi olur.

## 11. Program Kontrol Komutları

Koşullu ve koşulsuz dallanma komutları program yazarken hayati önemdedir; fonksiyon yazmak ve fonksiyona belirli şartlarla dallanmak gerekir. Tipik program kontrol komutları (ekrandan, 01:30:00): Branch (BR), Jump (JMP), Call procedure (CALL), Return from procedure (RET), Compare by subtraction (CMP), Test by ANDing (TEST).

### 11.1 JMP

**Soru:** Jump nerede kullanılır? **Cevap:** (Bir öğrenci) for ya da while döngülerinde. Hoca bunu "koşulsuz dallanmada" diye düzeltti. Program işlerken PC hep 2 artar; `JMP` ile verilen satırın adresi PC'ye yazılır ve program oradan devam eder. İş bitince geri dönmek için yine bir jump yazıp nereye dönüleceğini belirtmek gerekir.

### 11.2 CALL ve RET

**Soru:** CALL'un JMP'den farkı ne? **Cevap:** (Bir öğrenci) CALL çağrılınca yığına bir şeyler atılıyor. Hoca açıkladı: bir ana programdan jump ile bir alt programa dallanılırsa dönüşte de jump ile yukarıyı göstermek gerekir. CALL ise bir alt program (procedure, function) çağırır gibi çalışır; iş bitince RET ile doğrudan geri dönülür. Geri dönülecek nokta yığına atıldığı için RET, PC'nin değerini kendiliğinden yığından çekip çalışmaya devam eder. CALL ve RET birlikte aynı amaca hizmet eder.

### 11.3 CMP ve TEST

Koşullu bir şey yapmak için önce durum bayraklarının değişmesi gerekir; konulacak şart bu bayraklarla ilgilidir. Bu yüzden önce CMP ya da TEST çalıştırılır. Hocanın örneği (ekrandan, 01:30:00):

```text
MOVE R1, #5
CMP  R1, 5
BRZ  ...
```

CMP arka planda çıkarma kullanır: $R1 - 5 = 5 - 5 = 0$. Hoca CMP'nin SUB'dan farkını sordu; bir öğrenci doğru cevabı verdi: CMP R1'in değerini değiştirmez. Çıkışı etkilemez, yalnız bayrakları günceller. Sonuç 0 olduğu için Z = 1 olur, N, V ve C sıfır kalır. Ardından BRZ (branch if zero) Z bayrağına bakıp dallanır.

TEST ise iki 8 bitlik sayıyı AND'ler ve yalnız bayrakları etkiler; bu bayraklara göre yine dallanılabilir.

## 12. Durum Bayrakları

Dört bayrak vardır (ekrandan, 01:35:00):

- **N (negative):** Sonucun negatif olması.
- **Z (zero):** Sonucun sıfır olması.
- **C (carry):** İşaretsiz sayılarda taşma.
- **V (overflow):** İşaretli sayılarda taşma.

Z'yi anlamak kolaydır: aynı iki sayı ($0000\,1111 - 0000\,1111$ gibi) çıkarılırsa bütün bitler 0 olur ve Z kurulur. N için işaretli sayının en yüksek bitine bakılır: $1111\,0000$'da N = 1, $0111\,0000$'da N = 0 (ekrandan, 01:35:00).

### 12.1 Carry

Hoca C ile V'nin farkını sordu ve kendisi cevapladı: biri işaretsiz, diğeri işaretli sayılar içindir. İşaretsiz 4 bitlik örnek: $A = 0111$, $B = 1100$. Bitler sağdan toplanır: $1 + 0 = 1$, elde yok; $1 + 0 = 1$, elde yok; $1 + 1 = 0$, elde 1; $0 + 1 + 1 = 0$, elde 1. Toplam $0011$, en uçtaki elde 1'dir ve C bu değeri alır. Gerçekten $7 + 12 = 19$, 4 bitle yazılabilecek en büyük sayı olan 15'i aşar; taşma olmuştur ve C kurulur.

### 12.2 Overflow

İşaretli 8 bitlik örnek (ekrandan, 01:55:00): $A = 1100\,0010 = -62$, $B = 1100\,0101 = -59$.

```text
   1100 0010   (-62)
 + 1100 0101   (-59)
 -----------
   1000 0111   (S)
   1100 0000   (C, eldeler c8 ... c1; c8 = 1, c7 = 1)
```

Overflow, en yüksek anlamlı iki eldenin XOR'udur: $V = 1 \oplus 1 = 0$. Gerçekten $-62 + (-59) = -121$ ve 8 bitlik işaretli aralık $[-128, 127]$ içinde kaldığı için taşma yoktur (sonuç python ile doğrulandı). Hoca, 4 bitlik sayılarla hızlıca çok sayıda örnek deneyerek bu kuralı pekiştirmeyi önerdi.

## 13. Koşullu Dallanma: İşaretsiz ve İşaretli Sayılar

Bayraklar, bir sayının diğerinden büyük olup olmadığını anlamak için gereklidir. Önce mutlaka `CMP A, B` yapılır; bu, $A - B$ çıkarmasına karşılık gelir ve C, Z, N, V bayraklarını günceller. Ardından herhangi bir dallanma komutu gelir.

### 13.1 İşaretsiz sayılar

İşaretsiz sayılarda V dikkate alınmaz, C dikkate alınır. Kitaptaki tablo (ekrandan, 01:40:00):

| Dallanma koşulu | Mnemonic | Koşul | Durum bitleri |
|---|---|---|---|
| Branch if above | BA | $A > B$ | $C + Z = 0$ |
| Branch if above or equal | BAE | $A \ge B$ | $C = 0$ |
| Branch if below | BB | $A < B$ | $C = 1$ |
| Branch if below or equal | BBE | $A \le B$ | $C + Z = 1$ |
| Branch if equal | BE | $A = B$ | $Z = 1$ |
| Branch if not equal | BNE | $A \ne B$ | $Z = 0$ |

Tablonun dipnotuna göre buradaki C bir ödünç (borrow) bitidir.

- **BA:** $A > B$ iken (ör. $100 - 80$) çıkarmanın sonucu hiçbir zaman sıfır olamaz, çünkü eşitlik yoktur: Z = 0. A, B'den büyük olduğu için ödünç de oluşmaz: C = 0. İkisi OR'lanıp sıfırsa dallanma şartı donanımda bu bitlerle denetlenir.
- **BAE:** Eşitlik de kabul edildiği için Z 0 ya da 1 olabilir ($A = B$ ise 1, $A > B$ ise 0). Z koşula katılmaz, yalnız $C = 0$'a bakılır.
- **BB:** $A = 80$, $B = 100$ olsun. Ondalıkta $-20$ çıkardı, ama işaretsiz gösterimde bu yazılamaz; taşma (ödünç) oluşur ve C kurulur. C = 1 ise A küçüktür.
- **BE / BNE:** Z = 1 eşitliği, Z = 0 eşitsizliği gösterir.

> **Hocanın vurgusu:** Dallanma komutlarından önce mutlaka bir compare komutu kullanılmalıdır; bayraklar o işlemle güncellenir ve dallanma bu güncellemeye göre yapılır.

### 13.2 İşaretli sayılar

Kitaptaki tablo (ekrandan, 01:50:00):

| Dallanma koşulu | Mnemonic | Koşul | Durum bitleri |
|---|---|---|---|
| Branch if greater | BG | $A > B$ | $(N \oplus V) + Z = 0$ |
| Branch if greater or equal | BGE | $A \ge B$ | $N \oplus V = 0$ |
| Branch if less | BL | $A < B$ | $N \oplus V = 1$ |
| Branch if less or equal | BLE | $A \le B$ | $(N \oplus V) + Z = 1$ |
| Branch if equal | BE | $A = B$ | $Z = 1$ |
| Branch if not equal | BNE | $A \ne B$ | $Z = 0$ |

Hoca BG koşulunu şöyle türetti. Kod `CMP R1, R2` ardından `BG` olsun. R1 ile R2 pozitif ya da negatif olabilir; $R1 > R2$ üç durumda olur:

1. R1 pozitif, R2 negatif (ör. $R1 = 50$, $R2 = -2$).
2. İkisi de pozitif, R1 daha büyük (ör. $R1 = 50$, $R2 = 25$).
3. İkisi de negatif, R1 daha büyük (ör. $-3 - (-30)$).

İkinci durumda büyük pozitif sayıdan küçük pozitif sayı çıkar; taşma olmaz ve sonuç negatif değildir: V = 0, N = 0. Üçüncü durumda da sonuç pozitiftir ($-3 - (-30) = 27$): V = 0, N = 0. Birinci durumda taşma olabilir; örneğin $127 - (-127)$ kesinlikle taşar. Taşma olursa N her durumda 1 olur (V = 1); taşma olmazsa N = 0 (V = 0). Her üç durumda da N ile V aynı değerdedir; aynı mı diye bakmak için XOR'ları alınır: $N \oplus V = 0$. Eşitliği dışlamak için Z de eklenir: $(N \oplus V) + Z = 0$. BGE'de eşitlik de kabul edildiğinden Z çıkarılır.

Sonuç olarak donanım, bir işlemden sonra hangi bayraklara bakması gerektiğini bilerek dallanıp dallanmayacağına karar verir. Hoca vakit darlığı yüzünden hızlı geçtiğini, birkaç değer vererek bu kuralları denemenin en iyi anlama yolu olduğunu söyledi.

## 14. Kesme (Interrupt)

Hoca bu konunun mikroişlemciler dersinde de görüleceğini, bu ders için çok hayati olmadığını, ama burada vermişken konuşulacağını söyledi. Öğrenciler kesmeyi daha önce gördüklerini söyledi.

Kesme, program akışını bir yerde durdurup başka bir alt yordama dallanmayı ve iş bitince kaldığı yerden devam etmeyi gerektirir. CALL ve JMP'den farkı, programcının isteğiyle değil dışarıdan gelen bir olayla oluşmasıdır. Örneğin bilgisayar sürekli hesap yaparken dışarıdan bir düğmeye basılır ve sistem acil duruma geçip verileri yedeklemeye başlar.

Kesmenin birden fazla kaynağı olabilir. Kaynaklar bir OR kapısıyla birleştirilir; herhangi birinden 1 gelirse sinyal iletilir. Kesmeleri genel olarak etkinleştiren bir bayrak da kuruluysa, o an işlenen komut bitince kontrol birimine "kesme için hazırım" sinyali gider (interrupt acknowledge). Kontrol birimi bunu görünce dallanır. Her kaynağın bir kesme adresi vardır; kontrol birimi nereye dallanacağını bildiği için bu değeri doğrudan PC'ye yazar.

## 15. 4 Bitlik Bir Karşılaştırma Örneği

Hoca pratik için 4 bitlik, ikiye tümleyenli işaretli bir örnek yaptı (ekrandan, 02:00:00).

**Verilen:** $R1 = 0111$, $R2 = 1110$.

**Değerler:** R1'in işaret biti 0'dır, doğrudan $+7$ okunur. R2'nin işaret biti 1'dir; değili $0001$, 1 eklenince $0010 = 2$, yani $R2 = -2$.

**İşlem:** `CMP R1, R2` arka planda $A - B$ yapar: $+7 - (-2) = 9$. 4 bitle işaretli aralık $[-8, 7]$ olduğundan sonuç aralığın dışındadır. Eksi eksi olduğu için B'nin ikiye tümleyeni, yani 2 eklenir:

```text
   0111   (R1)
 + 0010   (-R2)
 ------
   1001   (S)
   0110   (C, eldeler: c4 c3 c2 c1)
```

Sağdan: $1 + 0 = 1$, elde yok; $1 + 1 = 0$, elde 1; $1 + 0 + 1 = 0$, elde 1; $0 + 0 + 1 = 1$, elde yok.

**Bayraklar:**

- $V = c_4 \oplus c_3 = 0 \oplus 1 = 1$: taşma vardır; gerçekten 9, $[-8, 7]$ aralığının dışındadır.
- $Z = 0$: sonuç sıfır değildir.
- $N = 1$: sonucun en yüksek biti 1'dir. Bir öğrenci önce N'nin 0 olacağını söyledi; hoca sonucun en yüksek bitine bakılması gerektiğini, sonucun gerçekte negatif olmadığını ama taşma yüzünden negatif göründüğünü açıkladı.
- C'ye bakmaya gerek yoktur, çünkü işaretli sayılarla ilgileniyoruz.

**Dallanma:** BG, $(N \oplus V) + Z$'ye bakar: $(1 \oplus 1) + 0 = 0 + 0 = 0$. Koşul sağlanır ve dallanılır. Gerçekten $7 > -2$'dir; BG doğru çalışmıştır (sonuçlar python ile doğrulandı).

> **Ek bilgi (derste anlatılmadı):** Donanım çıkarmayı genellikle $A + \overline{B} + 1$ biçiminde yapar; bu örnekte $0111 + 0001 + 1$ işlemi aynı toplamı ($1001$) ve aynı en yüksek iki eldeyi verir, dolayısıyla V ve N aynı çıkar.

## 16. Tek Çevrimli Bilgisayarın Veri Yolu

Aradan sonra yeni bölüme, "Computer Design Basics"e geçildi. Önce komutların görülmesinin sebebi, donanımın hangi komutları gerçekleştirmesi gerektiğini bilmektir: transfer, aritmetik ve mantık komutlarının donanım seviyesinde nasıl gerçekleşeceği konuşulacak. Hedef en basit tek çevrimli (single cycle) bilgisayardır: tek bir saat verildiğinde işlemin yapılması beklenir. Temel işlemleri, çoğunlukla bir önceki bölümde görülen komutları içerir.

> **Hocanın vurgusu:** Bu kısım dersin belki de en önemli kısımlarından biridir; anlaşılmayan yer mutlaka sorulmalıdır, burada zaman harcamak sorun değildir.

### 16.1 Genel yapı

Şemadaki bileşenler (ekrandan, 02:20:00 ve 02:30:00):

```text
Register file (mavi alan, senkron):
  R0, R1, R2, R3   her birinin Load girişi, dekoder çıkışı AND Load enable ile sürülür
  Decoder (0..3)   Destination select (D address, 2 bit) ile hedef yazmacı seçer
  MUX (A)          4'e 1, A select (2 bit) -> A data
  MUX (B)          4'e 1, B select (2 bit) -> B data
MUX B              0: B data, 1: Constant in; MB select ile seçilir -> Bus B
Bus A              ALU'nun A girişine ve Address out'a gider
Bus B              ALU'nun ve Shifter'ın B girişine ve Data out'a gider
Function unit (mavi alan):
  ALU              G select (4 bit, S2:0 || Cin); bayrak çıkışları V, C, N, Z (Zero Detect)
  Shifter          H select (2 bit); IR ve IL girişlerine 0 bağlı
  MUX F            0: ALU (G), 1: Shifter (H); MF select ile seçilir
MUX D              0: F, 1: Data in; MD select ile seçilir -> Bus D -> yazmaçların veri girişi
```

Arka planı mavi olan kısımlar veri yolunu (datapath) gösterir: saatle çalışan, saatin yükselen kenarında değerleri değişen bölgeler. Bunların dışında MUX'lar gibi kombinasyonel devreler de vardır. Hocanın deyişiyle tasarımlara MUX'lar damgasını vurmuştur.

Bu yapıdan beklenenler: bellekten bilgi getirip yazmaçlara yükleyebilmek, sonuçları dışarı aktarıp store edebilmek, dört yazmaçtan istenen ikisini seçip toplamak, çıkarmak, AND/OR gibi mantık işlemleri yapmak ve kaydırmak.

### 16.2 İki yazmacın toplanması: ADD R0, R1, R2

Her yazmacın n bitlik çıkışı iki MUX'a gider. MUX'ların çıkışı A data ve B data hatlarıdır; bunlar ALU'ya beslenir.

**Soru:** A hattında R1'i görmek için A select'e ne verilmeli? **Cevap:** (Bir öğrenci) 01. Bu durumda MUX'un 1 numaralı girişi çıkışa aktarılır ve R1 A hattında bekler.

**Soru:** B hattına R2'yi çıkarmak için B select ne olmalı? **Cevap:** Bir öğrenci 11 dedi; hoca önce onayladı, sonra düzeltti: 10 verilmelidir. Böylece R2 B hattına çıkar.

Kaynaklar her durumda A ve B kanallarına sırayla çıkarılır; R3 ile R1 ya da R2 ile R1 gibi farklı kombinasyonlar A select ve B select ile seçilir. Bu seçim uçlarını kontrol birimi yönetir: komutu çözen donanım, hangi değerlerin verileceğine mantık kapılarıyla karar verir. Şimdilik bu değerleri biz veriyoruz.

Sabit kullanılmayacağı için MB select = 0 verilir; B data Bus B'ye geçer. ALU'nun G select ucu fonksiyon seçimidir. 4 bit olduğu için ALU $2^4 = 16$ işlem yapabilir: A ile B'yi toplamak, çıkarmak, çıkışa A'yı, B'yi ya da B'nin değilini aktarmak, AND almak gibi. Hangi işlemlerin olacağı tasarıma bağlıdır. İşlem bayrakları etkilediği için bayrak çıkışları ALU'dan alınır. Toplama için uygun G select verilir (hocanın varsayımsal örneği 0001); sonuç ALU çıkışına gelir.

MUX F, ALU'dan mı yoksa kaydırıcıdan mı gelen değerin çıkışa aktarılacağını seçer; ALU sonucu için MF select = 0 verilir.

**Soru:** MUX D neden var? **Cevap:** (Bir öğrenci) Sonucu yazmaca mı yazdıracağımızı yoksa dışarıdan veri mi alacağımızı seçmek için. Hoca doğruladı: MD select = 0 verilirse sonuç yukarı, yazmaçlara geri gider. Data in, bellekten gelen bilgidir ve load işlemi için kullanılır.

Sonuç yazmaçların hepsinin veri girişine gelir. Hangisine yazılacağı 2 bitlik Destination select ile seçilir; R0 için 00 verilir ve dekoderin 0 çıkışı etkin olur. Load enable verildiğinde toplama sonucu R0'a yüklenir.

Load enable'ın bir işlevi daha vardır. CMP gibi bazı komutlar sonucu kaydetmez: R1 − R2 hesaplanır, yalnız bayraklar güncellenir. Bu komutlarda Load enable = 0 olur; hatlara bir değer gelse bile hiçbir yazmaca yüklenmez.

### 16.3 Sabitle toplama: ADD R0, R3, #50

Bu immediate adreslemedir: $R0 \leftarrow R3 + 50$ (ekrandan, 02:20:00). 50 sabiti Constant in üzerinden dışarıdan verilir. MB select = 1 yapılırsa B data dikkate alınmaz, sabit seçilir ve Bus B'ye 50 çıkar. A tarafında R3 seçilidir.

Sabit yalnız B kanalından verilebilir; A kanalında böyle bir özellik yoktur. Komut biçimi de buna göre şekillenir: `#` ile yazılan sabit komutun son operandıdır. Kontrol birimi komutu çözünce `#` gördüğünde MB select'i 1 yapması gerektiğini anlar.

### 16.4 Kaydırma: SHR R2, R1

R1 kaydırılıp R2'ye yazılacak. **Soru:** A ve B hatlarına ne çıkarılmalı? **Cevap:** (Bir öğrenci) R1 bu sefer B hattına konmalı. Hoca bunun kilit nokta olduğunu söyledi, çünkü kaydırıcı B'den beslenir.

- A select önemsizdir (don't care).
- B select = 01: R1 B hattına gelir.
- MB select = 0 (bir öğrenci doğru cevapladı): sabit yükleme yoktur.
- H select ile kaydırma türü seçilir; 2 bit olduğu için örneğin 00 sağa, 01 sola kaydırma olabilir (hocanın varsayımsal kodları). Sağa kaydırma seçilir.
- MF select = 1: kaydırıcının sonucu çıkışa geçer.
- MD select = 0: sonuç yazmaçlara geri döner.
- Destination select = 10: R2 seçilir.
- Load enable verilince sonuç R2'ye yüklenir.

### 16.5 Bellek bağlantısı: Address out, Data out, Data in

**Soru:** Address out ve Data out uçları ne işe yarıyor? **Cevap:** Komutlar yalnız aritmetik, mantık ve kaydırma işlemlerinden ibaret değildir ve yalnız yazmaçlar üzerinde çalışılmaz; yapı bir load/store mimarisidir. Address out, Data out ve Data in bir belleğe bağlanır.

Belleğe yazarken adres (ör. 0x23) ve veri (ör. 0x55) verilir ve belleğin yazma izni de verilince değer RAM'e store edilir. Store edilecek veri B hattına, adres ise A hattına çıkarılmalıdır.

Bellekten okurken adres verilir, o adresteki değer Data in'den gelir; MD select = 1 yapılır ve değer yukarı beslenip istenen yazmaca yüklenir.

### 16.6 Kapalı kutu gösterimi

Mavi yazmaç kısmı bir blok diyagram olarak da çizilebilir; bazı kaynaklar bundan sonra böyle gösterir. Kutunun girişleri D (veri girişi), A select, B select, 2 bitlik destination select ve Load enable; çıkışları A ve B kanallarıdır. Buna register file denir; bütün bağlantılarıyla birlikte datapath olarak da anılır.

Bu kurguda tek çevrimli bilgisayar için birkaç eksik vardır; bunlar ve ALU ile kaydırıcının nasıl tasarlanacağı adım adım tamamlanacak.

## 17. Aritmetik Birim Tasarımı

### 17.1 ALU'nun dış görünüşü

ALU, aritmetik ve mantık işlemlerinin hepsini yapabilen birimdir (ekrandan, 02:35:00). n bitlik A ve B verilerini alır, n bitlik G çıkışı üretir. Ayrıca bir carry input ($C_{in}$) alır, carry output ($C_{out}$) verir; diğer bayrakları da kendisi hesaplayabilir. İşlem seçimi $S_0$, $S_1$ (operation select) ve $S_2$ (mode select) ile yapılır. Hoca 4 bitlik seçimle 16 farklı işlemin nasıl yapıldığının birazdan görüleceğini söyledi.

Tasarımda daha önce olduğu gibi hiyerarşik yol izlenir: küçük bloklar yapılıp birleştirilir. Aritmetik birim ve mantık birimi ayrı tasarlanıp sonra tek bir kılıf altına alınır. Önce aritmetik birim ele alınır.

### 17.2 Aritmetik birimin yapısı

Aritmetik birim (ekrandan, 02:40:00) bir n bitlik paralel toplayıcı ve önündeki "B input logic" bloğundan oluşur:

```text
A ---------------------------------> X  \
B ---> [ B input logic ] ---------> Y   | n-bit parallel adder ---> G = X + Y + Cin
        ^ S0   ^ S1                     |
Cin ------------------------------> Cin /                      ---> Cout
```

Bu tür aritmetik işlemleri yapmanın en kolay yolu bir n bitlik toplayıcıdır. İstenen işlemlerin hepsinde çıkışta A bulunduğu için A, hiçbir işlem yapılmadan doğrudan X girişine beslenir. Bazı işlemlerde A olmasaydı A için de bir giriş mantığı gerekirdi; şimdilik gerek yoktur. B ise bazen olduğu gibi, bazen değili olarak, bazen de onun yerine −1 olarak gelir. Bu yüzden B'nin önüne bir giriş mantığı konur ve bu mantık $S_1 S_0$ ile sürülür. Bütün yük B input logic'in sırtındadır: bu blok iyi ayarlanırsa seçilen fonksiyona göre istenen çıkış elde edilir.

### 17.3 İşlev tablosu

Hoca tabloyu tahtaya yazdı; $C_{in}$'e burada K dedi (ekrandan, 02:45:00 ve 02:50:00). İstenen işlemler ve her işlem için toplayıcı girişleri:

| K ($C_{in}$) | $S_1$ | $S_0$ | $G$ | $X_i$ | $Y_i$ | $C_i$ |
|---|---|---|---|---|---|---|
| 0 | 0 | 0 | $A$ | $A_i$ | 0 | 0 |
| 0 | 0 | 1 | $A + B$ | $A_i$ | $B_i$ | 0 |
| 0 | 1 | 0 | $A + \overline{B}$ | $A_i$ | $\overline{B_i}$ | 0 |
| 0 | 1 | 1 | $A - 1$ | $A_i$ | 1 | 0 |
| 1 | 0 | 0 | $A + 1$ | $A_i$ | 0 | 1 |
| 1 | 0 | 1 | $A + B + 1$ | $A_i$ | $B_i$ | 1 |
| 1 | 1 | 0 | $A + \overline{B} + 1$ | $A_i$ | $\overline{B_i}$ | 1 |
| 1 | 1 | 1 | $A$ | $A_i$ | 1 | 1 |

$A + \overline{B} + 1$, $A - B$'dir. Bu yapıyla ADD, SUB, INC ve DEC komutları desteklenir.

Satırlar şöyle dolduruldu:

- **000:** Öğrenciler $Y_i = 0$ ve $C_i = 0$ dedi; toplayıcı $A + 0 + 0 = A$ verir.
- **001:** $Y_i = B_i$, elde yok: $G = A + B$. Paralel toplayıcı olduğu için bit bit ($B_i$) göstermek daha doğrudur.
- **010:** $Y_i = \overline{B_i}$, elde 0.
- **011 ($A - 1$):** Bir öğrenci $Y_i = B_i$, $C_i = 1$ önerdi ve sonra $\overline{B}$ diye düzeltti; hoca da bir an $A - B$ ile karıştırdı. Doğrusu Y'ye −1 vermektir. Hoca ilk anda $C_i$ için 1 yazdı; bir öğrenci $A - 1$ için $Y_i = 1$ ve $C_i = 0$ olması gerektiğini hatırlattı ve hoca bu düzeltmeyi kabul etti.
- **111:** Bütün bitleri 1 olan sayı (8 bit için $1111\,1111$) ikiye tümleyende −1'dir: değili $0000\,0000$, 1 eklenince 1, negatif olduğu için −1. Yani $Y_i = 1$ demek Y'ye −1 vermektir. Üstüne elde de eklenirse −1 ile +1 birbirini götürür ve $G = A$ olur. Bu satır $Y_i = 0$, $C_i = 0$ ile de yapılabilirdi, ama böyle seçilince $C_i$ her satırda K ile aynı olur. Böylece $C_i$ için ayrı bir mantık gerekmez: $C_i = K$.

**Soru:** Neden böyle bir yapı kullanıldı; B input logic'ten doğrudan $\overline{B} + 1$ verilemez miydi? **Cevap:** Verilebilirdi, öneri doğrudur. Bu tasarım toplayıcının $C_{in}$ girişini kullanmayı tercih eder; böylece B input logic'in ifadesi çok sade çıkar.

### 17.4 Karnaugh haritası ve sonuç

Geriye yalnız $Y_i$ için bir mantık tasarlamak kalır. Karnaugh haritasının satırları $S_1 S_0$, sütunları $B_i K$'dir (ekrandan, 02:55:00). Tablodaki 1'ler haritaya şöyle yerleşir:

- $Y_i = B_i$ olan satırlar ($S_1 S_0 = 01$, K = 0 ve K = 1): $B_i = 1$ olan sütunlara (11 ve 10) 1 yazılır.
- $Y_i = \overline{B_i}$ olan satırlar ($S_1 S_0 = 10$): $B_i = 0$ olan sütunlara (00 ve 01) 1 yazılır.
- $Y_i = 1$ olan satırlar ($S_1 S_0 = 11$): bütün sütunlara 1 yazılır.
- Kalan gözler 0'dır.

| $S_1S_0$ \ $B_iK$ | 00 | 01 | 11 | 10 |
|---|---|---|---|---|
| 00 | 0 | 0 | 0 | 0 |
| 01 | 0 | 0 | 1 | 1 |
| 11 | 1 | 1 | 1 | 1 |
| 10 | 1 | 1 | 0 | 0 |

Hoca, doğrudan mintermlerle yazmanın karmaşık bir ifade çıkaracağını, gruplamanın daha sade olduğunu söyledi. 1'ler iki grupta toplanır ve K ifadeden düşer:

$$Y_i = S_1 \overline{B_i} + S_0 B_i, \qquad C_i = K = C_{in}, \qquad X_i = A_i$$

Bu mantık tablodaki bütün işlemleri yapar (ifade, tablonun her satırı için python ile denetlendi). Hoca kitaptaki çözümün bunun biraz farklı bir versiyonu olduğunu, derste yapılanın daha basit olduğunu belirtti.

> **Hocanın vurgusu:** Tek çevrimli bilgisayarın veri yolu sayfasındaki bütün işleyiş iyi anlaşılmalıdır. Final sınavına dair gelebilecek soruların hepsinde bu kalıp kullanılacak ve çoğunlukla şema verilecektir; ezber gerekmez ama yorumlamak önemlidir.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:11:59): Bir komutun opcode alanı ne işe yarar? Opcode için 4 bit ayrılırsa kümede en çok kaç komut olabilir?

> **Çözüm:** Opcode komutun kimliğidir; hangi işlemin yapılacağını söyler. 4 bit için $2^4 = 16$ komut olabilir.

**Soru 2** (ekrandan, 00:25:00): PC = 300'deki komut "Branch if ACC = 0, direct address, ADRS = 500"dür. ACC = 5 ve ACC = 0 için sonraki PC değeri nedir?

> **Çözüm:** ACC = 5 iken koşul tutmaz, PC kendiliğinden 2 artar: 302. ACC = 0 iken $PC \leftarrow 500$.

**Soru 3** (ekrandan, 00:30:00 – 00:35:00): PC = 250, R1 = 400; 251. gözde 500; M[400] = 700, M[500] = 800, M[752] = 600, M[800] = 300 (M[900] = 200). Load to ACC komutu için her adresleme modunda ACC'ye ne yüklenir?

> **Çözüm:** Direct: $M[500] = 800$. Immediate: 500 (etkin adres 251). Indirect: $M[M[500]] = M[800] = 300$. Relative: $M[500 + 252] = M[752] = 600$. Index: $M[500 + 400] = M[900] = 200$. Register: $R1 = 400$. Register indirect: $M[400] = 700$.

**Soru 4** (derste sözlü, 00:53:09): 8 bitlik R1 yazmacının 3. bitinin (LSB 0. bit) 1 olup olmadığı hangi komutla sınanır?

> **Çözüm:** R1, $0000\,1000_2 = 08H$ maskesiyle AND'lenir; sonuç sıfır değilse bit 1'dir.

**Soru 5** (derste sözlü, 00:57:37): 8 bitlik R1'deki 1'lerin sayısı nasıl bulunur?

> **Çözüm:** R1 8 kez kaydırılır; her kaydırmada en düşük bit C'ye düşer ve ADDC ile bir sayaca eklenir. 8 tur sonunda sayaç 1'lerin sayısını verir.

**Soru 6** (ekrandan, 01:20:00): İşaretli $1100\,0000_2$ kaçtır? Bu sayıya SHRA uygulanınca sonuç ve değeri ne olur?

> **Çözüm:** $1100\,0000_2 = -64$ (değili $0011\,1111$, +1 = $0100\,0000 = 64$). SHRA işaret bitini koruyarak sağa kaydırır: $1110\,0000_2$; değili $0001\,1111$, +1 = $0010\,0000 = 32$, yani $-32$.

**Soru 7** (derste sözlü, 01:28:14): `MOVE R1, #5` ve `CMP R1, 5` sonrasında hangi bayrak kurulur? CMP'nin SUB'dan farkı nedir?

> **Çözüm:** $5 - 5 = 0$ olduğundan Z = 1; N, V, C sıfır kalır. CMP sonucu R1'e yazmaz, yalnız bayrakları günceller.

**Soru 8** (ekrandan, 01:55:00): 8 bitlik işaretli $1100\,0010$ ve $1100\,0101$ toplanınca toplam ve V ne olur?

> **Çözüm:** $-62 + (-59) = -121$; toplam $1000\,0111$, en yüksek iki elde 1 ve 1, $V = 1 \oplus 1 = 0$. $-121 \in [-128, 127]$ olduğundan taşma yoktur.

**Soru 9** (ekrandan, 02:00:00): 4 bitlik işaretli $R1 = 0111$, $R2 = 1110$ için `CMP R1, R2` sonrası V, Z, N ne olur? Ardından gelen BG dallanır mı?

> **Çözüm:** $R1 = +7$, $R2 = -2$; $7 - (-2) = 9$. $0111 + 0010 = 1001$, eldeler $0110$. $V = 0 \oplus 1 = 1$, $Z = 0$, $N = 1$. BG: $(N \oplus V) + Z = (1 \oplus 1) + 0 = 0$, dallanır; gerçekten $7 > -2$.

**Soru 10** (derste sözlü, 02:16:22 ve 02:17:02): `ADD R0, R1, R2` için A select ve B select'e ne verilmelidir?

> **Çözüm:** A select = 01 (R1), B select = 10 (R2). Ayrıca MB select = 0, MF select = 0, MD select = 0, Destination select = 00, Load enable = 1.

**Soru 11** (derste sözlü, 02:26:46): `SHR R2, R1` için seçim uçlarına ne verilmelidir?

> **Çözüm:** R1 B hattına çıkarılır: B select = 01, A select önemsiz, MB select = 0. H select sağa kaydırmayı seçer, MF select = 1, MD select = 0, Destination select = 10, Load enable = 1.

**Soru 12** (ekrandan, 02:45:00 – 02:55:00): Aritmetik birimde $G = X + Y + C_{in}$, $X_i = A_i$ ve işlev tablosu verilmiştir. $Y_i$ ve $C_i$ için mantık ifadesini bulun.

> **Çözüm:** Tablodan $C_i = C_{in}$. Satırları $S_1S_0$, sütunları $B_i C_{in}$ olan Karnaugh haritasında gruplama: $Y_i = S_1 \overline{B_i} + S_0 B_i$.

## Dersin Toparlaması

Bu derste bir komutun opcode, mode ve adres alanlarından oluştuğu, program sayacının komutların sırasını yönettiği ve dallanmanın aslında PC'ye yeni bir değer yazmak olduğu görüldü. Aynı bellek görüntüsü üzerinde doğrudan, anlık, dolaylı, bağıl, indisli, yazmaç ve yazmaç dolaylı adresleme izlendi. CISC ile RISC karşılaştırıldı ve dersin load/store yapısındaki RISC yaklaşımıyla ilerleyeceği belirtildi. Veri transfer, aritmetik, mantık, kaydırma ve program kontrol komutları tanıtıldı. N, Z, C ve V bayraklarının nasıl oluştuğu ve işaretsiz ile işaretli karşılaştırmalarda hangi bayrak birleşimlerine bakıldığı örneklerle çıkarıldı; kesme kısaca anlatıldı.

İkinci bölümde tek çevrimli bilgisayarın veri yolu tanıtıldı: yazmaç dosyası, A/B seçim MUX'ları, sabit için MUX B, ALU ve kaydırıcı, MUX F ve MUX D, hedef dekoderi ve Load enable. Birkaç komutun bu yolda hangi seçim değerleriyle yürütüldüğü izlendi. Son olarak aritmetik birim, bir paralel toplayıcı ve B input logic olarak tasarlandı ve $Y_i = S_1\overline{B_i} + S_0B_i$ bulundu. Hoca bir sonraki derste bu kısmın özetinin geçileceğini ve tasarıma devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
