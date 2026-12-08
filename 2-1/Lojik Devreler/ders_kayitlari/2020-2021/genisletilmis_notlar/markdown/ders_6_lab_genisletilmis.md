# Ders 6 Lab Genişletilmiş Notu: Öğrenci Numarasından Maxterm İfadesi ve Karnaugh Haritasıyla Sadeleştirme

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar çalışmasının amacı
- 2. Fonksiyonun öğrenci numarasından belirlenmesi
- 3. Maxterm ifadesinden minterm ifadesine geçiş
- 4. Karnaugh haritasıyla sadeleştirme ve gerçekleme
- 5. Çalışmada istenenler
- Örnek Sorular
- Dersin Toparlaması

## 1. Laboratuvar çalışmasının amacı

Bu oturum, Lojik Devreler dersinin ikinci laboratuvar çalışmasının uygulama oturumudur. Lab metninin başlığı "Lojik Devreler Dersi 2. Laboratuvar Çalışması"dır ve amaç şöyle tanımlanır: bir lojik fonksiyon Karnaugh haritası yöntemiyle sadeleştirilecek ve gerçeklenecektir; fonksiyon öğrenci numarasındaki çeşitli basamaklar kullanılarak belirlenecektir (ekrandan, 00:05:00).

Oturumu yürüten kişi çalışmanın bir önceki labdan daha basit geleceğini söyler, çünkü öğrenciler lojik tasarım programlarını kullanmayı ilk labda öğrenmiştir. Yapı ilk labdakine benzer: fonksiyon yine numaraya bağlı olarak parametrik biçimde kurulur. Farklar şunlardır:

- Fonksiyonun dört parametresi vardır: $F(X, Y, Z, W)$.
- Bir önceki labda mod 8 alınıyordu; bu labda değerler 16'ya göre mod alınarak bulunur.
- Numaradan bulunan sayılar mintermleri değil, maxtermleri, yani toplamların çarpımı biçimindeki ifadeyi verir.

> **Ek bilgi (derste anlatılmadı):** Dört girişli bir fonksiyonun doğruluk tablosunda $2^4 = 16$ satır vardır ve satırlar $XYZW$ sırasıyla okunan ikilik değerle $0$'dan $15$'e numaralanır. Bir sayının 16'ya göre modu her zaman $0$-$15$ aralığına düştüğü için, mod 16 her değeri geçerli bir satır numarasına çevirir.

## 2. Fonksiyonun öğrenci numarasından belirlenmesi

Lab metninde $F(X,Y,Z,W)$'nin numaraya göre nasıl kurulacağı bir örnekle anlatılır (ekrandan, 00:05:00). Dört değer sırasıyla şöyle bulunur:

1. Numaranın birler basamağının değeri.
2. Numaranın onlar basamağının değeri.
3. Numaranın son üç (yüzler, onlar, birler) basamağının 16'ya göre modu.
4. Numaranın binler, yüzler ve onlar basamağının 16'ya göre modu.

Bu dört değer, toplamların çarpımı ifadesinin parametresi olarak kullanılır. Metindeki not şöyledir (ekrandan, 00:15:00): bulunan dört değerden herhangi ikisi aynıysa, dört eleman içinde aynı değere sahip eleman kalmayıncaya kadar aynı elemanlardan biri $+1$ artırılır.

### 2.1 Lab metnindeki örnek

Örnekte son dört basamağı `1766` olan bir numara kullanılır (ekrandan, 00:05:00):

- Birler basamağı: $6$.
- Onlar basamağı da $6$'dır; $6$ daha önce bulunduğu için kullanılacak değer $+1$ artırılır: $6 + 1 = 7$.
- Son üç basamak: $766 \bmod 16 = 14$ (çünkü $766 = 47 \cdot 16 + 14$; ara adım eklendi).
- Binler, yüzler, onlar basamakları: $176 \bmod 16 = 0$ (çünkü $176 = 11 \cdot 16$; ara adım eklendi).

Böylece bu numaraya sahip bir öğrencinin fonksiyonu

$$F(X,Y,Z,W) = \prod M(0, 6, 7, 14)$$

olur.

Oturumun sonlarına doğru geç gelenler için yapılan tekrar açıklamada da aynı sıra özetlenir: numaranın son hanesi, ikinci hanesi, son üç basamağı ve sondan bir önceki üç basamağı kullanılarak maxterm ifadesi kurulur (derste sözlü, 00:31:56).

## 3. Maxterm ifadesinden minterm ifadesine geçiş

Numaradan bulunan ifade maxterm biçimindedir, ama öğrenciler çalışırken minterm ifadesini kullanacaktır. Maxterm listesindeki sayılar fonksiyonun $0$ olduğu satırlardır; geri kalan bütün satırlarda fonksiyon $1$'dir. Oturumu yürüten kişi bunu örnek üzerinden sayarak gösterir: $0$ kullanılmaz; $1, 2, 3, 4, 5$ alınır; $6$ ve $7$ kullanılmaz; $8, 9, 10, 11, 12, 13$ alınır; $14$ kullanılmaz; $15$ alınır. Lab metnindeki sonuç (ekrandan, 00:05:00):

$$F(X,Y,Z,W) = \sum m(1,2,3,4,5,8,9,10,11,12,13,15)$$

Dört maxterm olduğu için minterm ifadesinde $16 - 4 = 12$ eleman vardır. Karnaugh haritasının hücreleri doldurulurken kullanılacak ifade budur ve sadeleştirmeler çarpımların toplamı (minterm) üzerinden yapılır.

> **Hocanın vurgusu:** Asıl amaç uzun bir minterm ifadesiyle çalışmaktır. On iki ayrı basamak işlemi tanımlamak yerine, öğrenciyi yormamak için dört adımda bir maxterm ifadesi kurulur ve bu ifade minterme çevrilir. Sonuçta elde on iki elemanlı büyük bir minterm ifadesi olur.

## 4. Karnaugh haritasıyla sadeleştirme ve gerçekleme

Minterm ifadesi Karnaugh haritasına yerleştirilir ve sadeleştirilmiş hali bulunur. Oturumu yürüten kişiye göre labın asıl konusu budur; bunun dışında büyük bir zorluk yoktur.

> **Hocanın vurgusu:** Karnaugh haritası ile yapılan sadeleştirmeler dışında sadeleştirme yapılmaz. Cebirsel olarak ek sadeleştirme yapılmasın; bazı fonksiyonlar bu yolla çok sadeleşebilir, ama aşırı sade bir sonuç istenmez. Çünkü Logisim, Digital ya da kullanılan başka bir lojik programında haritadan bulunan sade halin gerçeklenmesi görülmek istenir.

Haritada yapılan gruplamalar açıkça gösterilir: harita nasıl çıktı, hangi gruplar seçildi, sade ifade nasıl bulundu. Ardından sade ifade programda kapılarla kurulur ve devre çalışır halde gösterilir.

Devrenin doğrulanması için bütün giriş kombinasyonlarını tek tek denemek gerekmez. Programların çoğunda doğruluk tablosu oluşturma özelliği vardır; bu özellik varsa programın ürettiği doğruluk tablosunu göstermek yeterlidir. Bu tablo, minterm ifadesinden elde edilen doğruluk tablosuyla aynı olmalıdır.

> **Ek bilgi (derste anlatılmadı):** Karnaugh haritasında satır ve sütunlar Gray kod sırasıyla ($00, 01, 11, 10$) dizilir; böylece komşu iki hücre yalnız bir değişkende farklıdır. Komşu $1$'ler $1, 2, 4, 8$ hücrelik dikdörtgen gruplar halinde birleştirilir; $2^k$ hücrelik bir grup $k$ değişkeni eler. Haritanın kenarları da birbirine komşudur.

## 5. Çalışmada istenenler

Lab metnindeki "Çalışma kapsamında öğrenciden istenenler" listesi şöyledir (ekrandan, 00:15:00):

- Numaraya uygun $F(X,Y,Z,W)$ fonksiyonunun maxterm ve minterm ifadesi.
- Minterm fonksiyonunun doğruluk tablosu.
- Minterm fonksiyonunun Karnaugh haritası, sadeleştirilmiş hali ve harita üzerinde sadeleştirmelerin nasıl yapıldığının açık bir şekilde gösterimi (Karnaugh haritasında yapılan sadeleştirmeler dışında sadeleştirme yapılmaz).
- Fonksiyonun sade halinin gerçeklenmesi.

Fonksiyonun devre üzerinde gerçeklenmesi için online ya da bilgisayara kurulan herhangi bir lojik tasarım programı kullanılabilir; bütün istenenlerin ve devrenin çalışır halde gösterilmesi gerekir (ekrandan, 00:15:00). Oturumu yürüten kişi ayrıca maxterm ifadesinin de "şöyle buldum" diye kısaca yazılmasını ister, minterm ifadesi kullanılacak olsa bile.

## Örnek Sorular

### Soru 1: Lab metnindeki örnek fonksiyon (ekrandan, 00:05:00 ve 00:15:00)

Son dört basamağı `1766` olan numara için $F(X,Y,Z,W)$'nin maxterm ve minterm ifadesini bulun, doğruluk tablosunu yazın, Karnaugh haritasıyla sadeleştirin.

Derste verilen kısım: $F = \prod M(0,6,7,14) = \sum m(1,2,3,4,5,8,9,10,11,12,13,15)$ (hesap 2.1 ve 3. bölümde).

> **Çözüm (derste verilmedi):** Doğruluk tablosunda $F$ yalnız $0, 6, 7, 14$ satırlarında $0$, diğer on iki satırda $1$'dir. Karnaugh haritası (satırlar $XY$, sütunlar $ZW$, Gray sırası):
>
> ```text
>           ZW=00  ZW=01  ZW=11  ZW=10
> XY=00       0      1      1      1
> XY=01       1      1      0      0
> XY=11       1      1      1      0
> XY=10       1      1      1      1
> ```
>
> Dörtlü gruplar: $XW$ ($m9, m11, m13, m15$), $\overline{Y}Z$ ($m2, m3, m10, m11$), $Y\overline{Z}$ ($m4, m5, m12, m13$). Bu üç grup zorunludur: $m15$ yalnız $XW$ ile, $m2$ yalnız $\overline{Y}Z$ ile, $m4$ yalnız $Y\overline{Z}$ ile kapsanabilir. Açıkta $m1$ ve $m8$ kalır; ikisini birlikte kapsayan $\overline{Y}\,\overline{Z}$ grubu $m0$'ı içerdiği için kullanılamaz. $m8$ için $X\overline{Y}$ ya da $X\overline{Z}$, $m1$ için $\overline{Y}W$ ya da $\overline{Z}W$ seçilir. Bir en sade sonuç:
>
> $$F = XW + \overline{Y}Z + Y\overline{Z} + X\overline{Z} + \overline{Z}W$$
>
> Beş terimin her biri iki değişkenlidir; diğer seçimler de aynı maliyettedir. Bu ifadelerin $\sum m(1,2,3,4,5,8,9,10,11,12,13,15)$ ile bütün 16 girişte aynı sonucu verdiği python ile denetlendi.

### Soru 2: Tekrar eden değer artırılınca sınır aşılır mı? (derste sözlü, 00:12:27)

**Soru:** Bir öğrencinin numarasında bir değer 16'ya göre mod alınınca $9$ çıkıyor ve $9$ daha önce bulunmuş. $9 + 1 = 10$ mu kullanılmalı, yoksa başa ($0$'a) mı dönülmeli?

**Cevap:** 16'ya göre mod ne çıkıyorsa o kullanılır. $9$ daha önce bulunduysa bir artırılıp $10$ yapılır; $0$'a dönmeyi gerektiren bir durum yoktur, çünkü değerler $0$-$15$ aralığında kalmaktadır.

## Dersin Toparlaması

Bu lab oturumunda dört değişkenli bir fonksiyonun öğrenci numarasından nasıl kurulacağı anlatıldı: numaranın birler ve onlar basamağı ile iki üç basamaklı grubun 16'ya göre modu, toplamların çarpımı ifadesinin dört maxtermini verir; tekrar eden değerler $+1$ artırılır. Bu maxterm ifadesi on iki elemanlı bir minterm ifadesine çevrilir ve Karnaugh haritasına yerleştirilir.

Çalışmanın özü, minterm ifadesini yalnız Karnaugh haritası üzerindeki gruplamalarla sadeleştirmek ve bulunan sade ifadeyi Logisim ya da Digital gibi bir programda devre olarak kurup doğruluk tablosuyla doğrulamaktır. İlk labdaki minterm ve doğruluk tablosu becerileri burada harita ile sadeleştirme adımıyla birleştirilir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
