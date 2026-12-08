# Ders 8 Lab Genişletilmiş Notu: Öğrenci Numarasından Maxterm İfadesi, Karnaugh Haritasıyla Sadeleştirme ve Logisim'de Doğrulama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar çalışmasının tanımı
- 2. Fonksiyonun öğrenci numarasından kurulması
- 3. Maxterm ifadesinden minterm ifadesine geçiş
- 4. Karnaugh haritası ve sadeleştirme
- 5. Devrenin lojik devre programında gerçeklenmesi ve doğrulanması
- Örnek Sorular

## 1. Laboratuvar çalışmasının tanımı

Bu oturum bir laboratuvar uygulamasıdır. Ekranda paylaşılan lab metninin başlığı "Lojik Devreler Dersi 2. Laboratuvar Çalışması"dır (ekrandan, 00:10:00). Metne göre bu çalışmada bir lojik fonksiyonun Karnaugh haritası yöntemiyle sadeleştirilmesi ve gerçeklenmesi istenir; fonksiyon öğrenci numarasındaki çeşitli basamaklardan belirlenir. Soru, bir önceki laboratuvardaki soruyla aynı yapıdadır. Bu yüzden çalışmanın asıl ağırlığı Karnaugh haritasındadır.

Çalışmanın akışı dört aşamalıdır:

- Numaradan dört değer hesaplanır ve bunlarla bir maxterm ifadesi kurulur.
- Bu maxterm ifadesinin minterm karşılığı bulunur; asıl kullanılacak ifade bu minterm ifadesidir.
- Minterm ifadesinin doğruluk tablosu ve Karnaugh haritası hazırlanır, harita üzerinde sadeleştirme yapılır.
- Sadeleşmiş fonksiyon herhangi bir lojik devre programında gerçeklenir.

Gösterilmesi istenen her şey sırayla şudur: numaraya uygun fonksiyonun maxterm ve minterm ifadesi, minterm fonksiyonunun doğruluk tablosu, Karnaugh haritasındaki hali, harita üzerinde yapılan sadeleştirmeler ve sadeleşmiş fonksiyonun devresi. Doğruluk tablosu ve Karnaugh haritası bilgisayarda bir programla hazırlanabilir ya da kâğıda çizilip fotoğrafı ekranda gösterilebilir.

> **Hocanın vurgusu:** Sadeleştirme yalnız Karnaugh haritası üzerinde yapılır. Boole cebrinin kurallarını kullanarak harita dışında ek bir sadeleştirme yapılmaz; verilen ifadeler zaten harita ile yeterince sadeleşir.

## 2. Fonksiyonun öğrenci numarasından kurulması

Lab metnine göre $F(X, Y, Z, W)$ dört girişli bir fonksiyondur ve öğrenci numarasına göre belirlenir (ekrandan, 00:05:00). Numaradan şu dört değer çıkarılır:

- Numaranın birler basamağının değeri.
- Numaranın onlar basamağının değeri.
- Numaranın son üç basamağının (yüzler, onlar, birler) 16'ya göre modu.
- Numaranın binler, yüzler ve onlar basamağının 16'ya göre modu.

Bu dört değer, **toplamların çarpımı** (maxterm) ifadesinin parametreleri olarak kullanılır. 16'ya göre mod alındığı için her değer 0 ile 15 arasındadır; bu da dört değişkenli bir fonksiyonun satır indislerine karşılık gelir.

Lab metnindeki not, tekrar eden değerler için kuralı verir: bulunan dört değerden herhangi ikisi aynıysa, dört eleman içinde aynı değere sahip eleman kalmayıncaya kadar aynı elemanlardan biri $+1$ artırılır (ekrandan, 00:05:00).

### 2.1 Lab metnindeki örnek

Örnekte son dört basamağı `1766` olan bir numara kullanılır (ekrandan, 00:05:00):

- Birler basamağı: $6$.
- Onlar basamağı da $6$'dır. Bu değer daha önce bulunduğu için $+1$ artırılır: $6 + 1 = 7$.
- Son üç basamağın 16'ya göre modu: $766 \bmod 16 = 14$ ($766 = 47 \cdot 16 + 14$).
- Binler, yüzler ve onlar basamağının 16'ya göre modu: $176 \bmod 16 = 0$ ($176 = 11 \cdot 16$).

Böylece bu numaraya ait fonksiyon

$$F(X,Y,Z,W) = \prod M(0, 6, 7, 14)$$

olur. Hesaplar python ile kontrol edildi.

## 3. Maxterm ifadesinden minterm ifadesine geçiş

Maxterm ifadesindeki indisler fonksiyonun 0 olduğu satırlardır. Fonksiyon geri kalan bütün satırlarda 1'dir. Bu yüzden minterm listesi şöyle bulunur: 0'dan 15'e kadar olan bütün sayılar alınır, içlerinden maxterm listesindekiler çıkarılır. Dört farklı maxterm varsa geriye 12 elemanlı bir minterm ifadesi kalır.

Örnekte $\prod M(0, 6, 7, 14)$ ifadesinin minterm karşılığı lab metninde şöyle verilir (ekrandan, 00:05:00):

$$F(X,Y,Z,W) = \sum m(1, 2, 3, 4, 5, 8, 9, 10, 11, 12, 13, 15)$$

Lab metni, Karnaugh haritasındaki hücreleri doldururken kullanılacak ifadenin bu minterm ifadesi olduğunu ve sadeleştirmelerin çarpımların toplamı (minterm) üzerinden yapılacağını belirtir.

Değişken sırası $F(X, Y, Z, W)$ olduğu için $X$ en anlamlı bit, $W$ en az anlamlı bittir. Örneğin $m_9$ satırı $XYZW = 1001$'dir.

## 4. Karnaugh haritası ve sadeleştirme

Doğruluk tablosu hazırlandıktan sonra minterm ifadesi dört değişkenli Karnaugh haritasına yerleştirilir. Kontrollerde ilk sorulan şey, haritada grupların nasıl alındığıdır.

Kontrol edilen bir çalışmada (maxterm listesi $0, 2, 5, 9$ olan bir fonksiyon) gruplama şöyle anlatıldı: 8'li bir grup kurulamadığı için 4'lülerden başlanmış; haritanın üçüncü satırının tamamı bir 4'lü grup olarak alınmış, başka bölgelerden de 4'lü gruplar seçilmiş, kalan hücre bir 2'li grupla kapatılmıştır. Yani gruplamada mümkün olan en büyük grup (önce 8'li, sonra 4'lü, sonra 2'li) aranır. <!-- BELİRSİZ: Öğrencinin haritası karelerde görünmüyor; grupların tam listesi altyazıdan çıkmıyor. Bu fonksiyonun harita üzerinden sadeleştirmesi Örnek Sorular bölümünde ayrıca verildi (derste verilmedi). -->

> **Ek bilgi (derste anlatılmadı):** Dört değişkenli Karnaugh haritasında satırlar ve sütunlar Gray kodu sırasıyla ($00, 01, 11, 10$) dizilir; böylece komşu hücreler yalnız bir bitte farklıdır. Haritanın kenarları da birbirine komşudur, bu yüzden en sağ ve en sol sütun (ya da en üst ve en alt satır) birlikte gruplanabilir. Her grup 1, 2, 4, 8 ya da 16 hücre içermelidir ve gruplar büyüdükçe terimdeki değişken sayısı azalır.

## 5. Devrenin lojik devre programında gerçeklenmesi ve doğrulanması

Sadeleşmiş fonksiyon herhangi bir lojik devre programında gerçeklenebilir; çevrimiçi bir araç, Logisim ya da Digital kullanılabilir. Önemli olan, programın kurulmuş devreden **otomatik doğruluk tablosu** çıkarabilmesidir. Bu özellik varsa kontrol çok hızlanır; girişlere tek tek değer verip çıkışa bakmaya gerek kalmaz. Logisim ve Digital bu özelliğe sahiptir.

### 5.1 Logisim'de girişler ve çıkış

Kontroller sırasında Logisim kullanımıyla ilgili şu noktalar gösterildi:

- Girişler sol paneldeki Wiring grubunda yer alan kare **Pin** elemanlarıyla verilmelidir (ekrandan, 01:50:00). Başka bir eleman giriş olarak kullanılmışsa silinip yerine pin konur.
- Bir elemanı doğrudan başka bir elemanın üstüne koymak bağlantıyı kurmayabilir; kablonun yeniden çekilmesi gerekebilir.
- Çıkışa toprak (Ground) ya da başka bir sembol bağlanmaz. Onun yerine üst araç çubuğundaki yuvarlak çıkış pini konur ve devrenin çıkışına bağlanır.
- Giriş pinlerinin değerini elle değiştirmek için araç çubuğunun sol üstündeki el işaretli araç (Poke) kullanılır.

### 5.2 Analyze Circuit ile doğruluk tablosu

Devrenin doğruluk tablosu Project menüsündeki **Analyze Circuit** ile açılır. Açılan Combinational Analysis penceresinde Inputs, Outputs, Table, Expression ve Minimized sekmeleri vardır (ekrandan, 01:50:00). Table sekmesi bütün giriş birleşimleri için çıkışı listeler.

Doğrulama şöyle yapılır: tablodaki çıkışın 0 olduğu satırlar fonksiyonun maxterm listesiyle aynı olmalı, diğer bütün satırlarda çıkış 1 olmalıdır.

### 5.3 Giriş sırasının önemi

Kontrol edilen bir devrede ($\prod M(0, 2, 5, 9)$) çizimde $W$ girişi $Z$ girişinin üstüne yerleştirilmişti. Bu yüzden Analyze Circuit tablosu girişleri $X, Y, W, Z$ sırasıyla aldı ve tablo ilk bakışta maxterm listesiyle uyuşmuyormuş gibi göründü. Fonksiyon $X, Y, Z, W$ sırasına göre kurulduğu için Inputs sekmesinde ilgili giriş seçilip **Move Down** ile bir alt sıraya indirildi. Tablo yeniden açıldığında çıkışın 0 olduğu satırlar tam olarak $0, 2, 5, 9$ oldu, diğer satırların hepsi 1 çıktı; yani devre doğruydu (ekrandan, 01:50:00).

Bu karışıklığın önüne geçmenin yolu pinlere etiket (label) vermektir. Etiket verilmezse Analyze Circuit penceresi girişleri $a, b, c, d$ gibi varsayılan adlarla gösterir. Pinlere devredeki değişken adları verilirse tabloda bu adlar görünür ve sıra karışmaz.

**Soru:** Pinlere verilen etiketler Analyze Circuit penceresindeki input kısmında mı görünür? **Cevap:** Evet; pinlere isim verilirse tabloda ve giriş listesinde bu isimler görünür, sıra karışmaz.

### 5.4 İkinci bir doğrulama örneği

Başka bir kontrolde maxterm listesi $1, 3, 7, 9$ olan fonksiyonun devresi gösterildi. Analyze Circuit > Table açıldığında çıkışın 0 olduğu satırlar maxterm listesiyle aynı çıktı ve devrenin doğru çalıştığı görüldü. Bu tür devreler sonraki laboratuvarlarda da kullanılacağı için programın bu özelliklerinin bilinmesi gerekir.

## Örnek Sorular

### Soru 1 (ekrandan, 00:05:00)

Son dört basamağı `1766` olan bir numara için $F(X,Y,Z,W)$ fonksiyonunun maxterm ve minterm ifadesini bulun, Karnaugh haritasıyla sadeleştirin.

**Çözüm (fonksiyon kısmı derste ekranda verildi):** Birler basamağı $6$; onlar basamağı da $6$ olduğu için $7$; $766 \bmod 16 = 14$; $176 \bmod 16 = 0$. Buradan $F = \prod M(0, 6, 7, 14)$ ve $F = \sum m(1, 2, 3, 4, 5, 8, 9, 10, 11, 12, 13, 15)$ bulunur.

> **Çözüm (derste verilmedi):** Karnaugh haritası (satırlar $XY$, sütunlar $ZW$, Gray sırası):
>
> ```text
>          ZW=00  ZW=01  ZW=11  ZW=10
> XY=00      0      1      1      1
> XY=01      1      1      0      0
> XY=11      1      1      1      0
> XY=10      1      1      1      1
> ```
>
> Gruplar: $XY'$ (alt satır, 8-9-11-10), $XW$ (13-15-9-11), $Y'Z$ (3-2-11-10), $Y'W$ (1-3-9-11), $YZ'$ (4-5-12-13). Sonuç:
>
> $$F = XY' + XW + Y'Z + Y'W + YZ'$$
>
> Beş terim ve on değişkenli bu çözüm en küçük çözümlerden biridir; $XY'$ yerine $XZ'$ alınan çözüm de aynı maliyettedir. Sonuç python ile bütün 16 satırda kontrol edildi.

### Soru 2 (derste sözlü, 01:45:29)

Maxterm listesi $0, 2, 5, 9$ olan fonksiyonda Karnaugh haritasında gruplar nasıl alınır?

Derste yalnız gruplamanın sözlü anlatımı verildi: 8'li grup kurulamadığı için 4'lülerden başlanmış, üçüncü satırın tamamı ve başka bölgeler 4'lü gruplar olarak alınmış, bir de 2'li grup kullanılmıştır. Devrenin doğruluk tablosunda 0 satırları $0, 2, 5, 9$ çıkmıştır (ekrandan, 01:50:00).

> **Çözüm (derste verilmedi):** Minterm listesi $\sum m(1, 3, 4, 6, 7, 8, 10, 11, 12, 13, 14, 15)$'tir.
>
> ```text
>          ZW=00  ZW=01  ZW=11  ZW=10
> XY=00      0      1      1      0
> XY=01      1      0      1      1
> XY=11      1      1      1      1
> XY=10      1      0      1      1
> ```
>
> Gruplar: $XY$ (üçüncü satırın tamamı), $XW'$ (8-10-12-14), $YW'$ (4-6-12-14), $ZW$ (3-7-15-11) ve 2'li grup $X'Y'W$ (1-3). Sonuç:
>
> $$F = XY + XW' + YW' + ZW + X'Y'W$$
>
> Sonuç python ile bütün 16 satırda kontrol edildi.

### Soru 3 (derste sözlü, 01:54:28)

Maxterm listesi $1, 3, 7, 9$ olan fonksiyonun Karnaugh haritasında gruplama nasıl yapılır?

Derste gruplama ayrıntısıyla anlatılmadı; yalnız devrenin doğruluk tablosunda 0 satırlarının maxterm listesiyle aynı olduğu görüldü.

> **Çözüm (derste verilmedi):** Minterm listesi $\sum m(0, 2, 4, 5, 6, 8, 10, 11, 12, 13, 14, 15)$'tir.
>
> ```text
>          ZW=00  ZW=01  ZW=11  ZW=10
> XY=00      1      0      0      1
> XY=01      1      1      0      1
> XY=11      1      1      1      1
> XY=10      1      0      1      1
> ```
>
> Gruplar: $W'$ (8'li grup: $ZW=00$ ve $ZW=10$ sütunlarının tamamı), $YZ'$ (4-5-12-13), $XZ$ (15-14-11-10). Sonuç:
>
> $$F = W' + YZ' + XZ$$
>
> Sonuç python ile bütün 16 satırda kontrol edildi.

## Dersin Toparlaması

Bu laboratuvarda öğrenci numarasından dört değer çıkarılarak dört girişli bir fonksiyonun maxterm ifadesi kuruldu, bu ifade 0-15 aralığındaki tamamlayıcısı alınarak 12 elemanlı bir minterm ifadesine çevrildi ve Karnaugh haritası bu minterm ifadesiyle dolduruldu. Sadeleştirme yalnız harita üzerinde, mümkün olan en büyük gruplar seçilerek yapıldı; sadeleşmiş fonksiyon bir lojik devre programında gerçeklendi.

Doğrulama aşamasında Logisim'in Analyze Circuit penceresi öne çıktı: doğru giriş ve çıkış pinleri kullanıldığında program devrenin doğruluk tablosunu kendisi üretir ve çıkışın 0 olduğu satırlar maxterm listesiyle karşılaştırılarak devre kontrol edilir. Giriş sırasının fonksiyonun değişken sırasıyla aynı olması ve pinlere etiket verilmesi, bu karşılaştırmanın yanlış sonuç vermemesi için gereklidir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
