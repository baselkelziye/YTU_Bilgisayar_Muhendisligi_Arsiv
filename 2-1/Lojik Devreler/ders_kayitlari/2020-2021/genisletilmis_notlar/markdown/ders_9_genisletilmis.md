# Ders 9 Genişletilmiş Notu: Ardışıl Devre Temelleri, Durum Diyagramları ve Sonlu Durum Makineleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Kombinezonsal devreden ardışıl devreye
- 2. Mealy ve Moore makineleri
- 3. Asenkron ve senkron ardışıl devreler
- 4. Saat işareti ve tetikleme türleri
- 5. Durumlar, durum diyagramı ve durum tablosu
- 6. Örnek: 1110 şifre çözücü
- 7. Sonlu durum makineleri ve 011010 şifre çözücü
- 8. Ardışıl devrelerin standart tasarım birimleri
- 9. Kenar ve düzey tetiklemenin gösterimi
- 10. Saat işaretinin parametreleri ve zamanlama
- 11. Flip-floplara giriş
- Örnek Sorular

## 1. Kombinezonsal devreden ardışıl devreye

Ders "Ardışıl Devre Temelleri" başlığıyla açıldı (ekrandan, 00:05:00). Hoca önce kombinezonsal devreleri hatırlattı: bu devrelerde $t$ anında gelen bilgi işlenir ve çıkış hemen bu bilgiden oluşturulur. Devrenin geçmişe dair hiçbir bilgisi yoktur.

Ardışıl devrelerde (sequential circuits) ise bir hafıza yapısı bulunur. Devre daha önceki durumlardan ve çıkışlardan yararlanır. Bu yüzden ardışıl devrelerde arka arkaya gelen olaylar dizisi işlenir; sonuca ulaşmak için belli işlerin belli bir sırayla yapılması gerekir.

Kabaca çizilen genel yapıda iki parça vardır. Birincisi girişleri işleyen kombinezonsal devre kısmıdır. İkincisi durum bilgisinin tutulduğu hafıza kısmıdır. Kombinezonsal kısmın ürettiği "bir sonraki durum" bilgisi hafızada saklanır. Hafızadaki durum bilgisi de girişlerle birlikte yeniden kombinezonsal devreye verilir.

Durum bilgisi birkaç bitlikse flip-floplar, saklayıcılar ve sayıcılar yeterlidir. Çok daha fazla bit saklanacaksa ROM, PROM, RAM gibi bellek birimleri kullanılır. Girişlerin sayısı kombinezonsal devreyi, durumların sayısı da bellek ve saklayıcı birimlerini karmaşıklaştırır.

## 2. Mealy ve Moore makineleri

Ardışıl devreler, durum bilgisinin çıkışı üretirken girdi olarak alınıp alınmamasına göre ikiye ayrılır: Mealy makinesi ve Moore makinesi (ekrandan, 00:10:00 ve 00:15:00).

### 2.1 Mealy makinesi

Mealy yapısında tek bir kombinezonsal devre bloğu vardır. Bu bloğa $t$ anındaki girişler $x(t)$ ve hafızadan gelen o anki durumlar $d(t)$ birlikte verilir. Blok iki şey üretir: çıkış $z(t)$ ve hafızaya giden bir sonraki durum $d(t+1)$.

$$z(t) = f\big(x(t),\, d(t)\big), \qquad d(t+1) = f\big(x(t),\, d(t)\big)$$

Yani Mealy makinesinde çıkış hem o anki girişe hem o anki duruma bağlıdır.

### 2.2 Moore makinesi

Moore yapısında iki kombinezonsal blok vardır (ekrandan, 00:15:00). Birinci blok girişleri $x(t)$ ile hafızadan gelen $d(t)$'yi işler ve bir sonraki durumu $d(t+1)$ üretip hafızaya gönderir. İkinci blok yalnız hafızadaki $d(t)$'yi alır ve çıkışı $z(t)$ üretir.

$$z(t) = f\big(d(t)\big), \qquad d(t+1) = f\big(x(t),\, d(t)\big)$$

Moore makinesinde çıkışın o anki girişten hiç haberi yoktur.

> **Hocanın vurgusu:** İki yaklaşımdan hangisinin kullanılacağı problemin tipine göre belirlenir. En temelde dikkat edilecek konu, çıkışın yalnız durumlara mı yoksa durumlarla birlikte o anki girişe mi bağlı olduğudur; yani çıkışın nereden beslendiğidir.

Dersin ilerleyen kısmında (00:52:03) bir öğrenci bu konuyu yeniden sordu (bkz. Bölüm 7.2).

## 3. Asenkron ve senkron ardışıl devreler

Ardışıl devreler, girişlerindeki değişikliğin çıkışa yansıma zamanı açısından da ikiye ayrılır.

### 3.1 Asenkron ardışıl devreler

Asenkron ardışıl devrede senkronlama işareti yoktur (ekrandan, 00:20:00). Girişte olan değişiklik beklenmeden, yalnızca kullanılan kapı gibi birimlerin gecikme süresi kadar sonra çıkışa yansır.

Hoca bunu bir kara kutu ve zaman diyagramıyla gösterdi. $x(t)$ 1'den 0'a düştüğünde değişim devredeki katmanlardan (örneğin arka arkaya konmuş toplayıcılardan) sırayla geçer. $z(t)$ çıkışı ancak bir gecikme süresi sonra değişir. Girişte sonra yeniden bir değişim olursa çıkış yine bir gecikme sonra tepki verir.

Asenkron çalışmada birçok değişiklik doğrudan çıkışa yansır. Ancak gecikmeler artmaya başlarsa umulmadık zamanlarda zamanlama hataları oluşur ve devre istenmeyen durumlara geçebilir.

### 3.2 Senkron ardışıl devreler

Bu sorunun çözümünü hoca bir müzik orkestrasına benzetti: bütün devre elemanlarının, entegrelerin aynı ritimle çalışması ve çıkışı belli bir anda hazırlaması gerekir. Bu ritmi veren saat (clock) işaretidir. Böyle devrelere senkron ardışıl devre denir (ekrandan, 00:25:00).

Senkron ardışıl devre bloğunun $x(t)$ girişinin yanında bir de saat girişi vardır. Saat işareti basitçe bir kare dalgadır. Devre kare dalganın yükselen kenarında, düşen kenarında ya da belli bir seviyesinde çalışacak şekilde kurulabilir; derste şimdilik yükselen kenarda tetiklendiği kabul edildi.

Zaman diyagramında saatin her yükselen kenarı bir senkronlama anıdır. $x(t)$ iki kenar arasında değişip oturur; devre bu değeri tam senkronlama anında alır ve çıkışı bir gecikmeyle üretir. Hoca bunu "sanki o anda bir düğmeye basılıyor" diye anlattı. Kenarlar arasındaki ara değişimler alınmaz. Bir saat darbesi içinde devredeki bütün katmanların işlemini tamamlaması beklenir.

> **Hocanın vurgusu:** Giriş işaretinin değişme sıklığı saat işaretinin değişme sıklığından büyükse girişteki bazı değişiklikler hiç algılanmayabilir. Bu yüzden saat frekansı, girişin değişme hızından büyük seçilir.

## 4. Saat işareti ve tetikleme türleri

İdeal saat işareti anlık darbelerden oluşurdu, ama böyle bir işareti üretmek gerçekte mümkün değildir. Bu yüzden kare dalga kullanılır ve kare dalganın neresinde senkronize olunacağı önem kazanır (ekrandan, 00:30:00).

- **Yükselen kenar:** senkronlama anı işaretin 0'dan 1'e geçtiği yerdir.
- **Düşen kenar:** senkronlama anı işaretin 1'den 0'a geçtiği yerdir. Kullanılan çipin saat ucunun hangi tipte olduğuna dikkat etmek gerekir.
- **Düzey tetikleme:** eleman işaretin belli bir düzeyde (örneğin 5 V'u gördüğü anlarda) olduğu sürece tetiklenir. Bunun için kare dalganın darbesi olabildiğince daraltılır. Yüksek düzey (pozitif) tetikleme olduğu gibi düşük düzey (negatif) tetikleme de vardır.

Genel olarak iki tür saat yapısı olduğu bilinmelidir: kenar tetikleme ve düzey tetikleme. Mikroişlemcilerde, mikrodenetleyicilerde ve senkron çalışan lojik elemanlarda bu yapı görülür.

## 5. Durumlar, durum diyagramı ve durum tablosu

### 5.1 Durum kavramı

Durum, ardışıl devrenin kendisine atanan fonksiyonu yerine getirebilmek için bulunabileceği herhangi bir konumdur. En basit ardışıl devrenin iki durumu vardır: başlangıç ve çıkış. Birçok tasarımda ara durumlar da oluşur ve durum sayısı ikiden fazladır.

Hoca durumu 0'dan 7'ye sayma örneğiyle açıkladı (ekrandan, 00:35:00). 5 diyebilmek için daha önce 4 durumunda olmak, 4'e gelebilmek için de 3 durumunda olmak gerekir. Kesin bir başlangıç durumu yoksa ve devre 5'ten başlarsa, durum bir yerde saklandıysa bir sonraki durumun 6 olacağı bilinir; işte bu yüzden hafıza yapısına ihtiyaç vardır.

Sayıcı 7'ye gelince ne olacağı da tanımlanmalıdır: başa (0'a) mı dönecek, yoksa 7'de kendi üzerinde mi kalacak? Durum diyagramlarında bir durumun kendi üzerine dönmesi de mümkündür.

> **Hocanın vurgusu:** Sistemin davranışı, yani problem iyi tanımlanmalıdır. Hangi durumda olunduğu ve belli bir noktaya varıldıktan sonra nereye geçileceği açıkça belirlenmelidir.

### 5.2 Durum diyagramı ve durum tablosu

Bu davranış iki biçimde gösterilir: grafik biçimindeki durum diyagramı ve durum tablosu. Durum tablosunda devrenin çalışma sistematiği "şimdiki durum, sonraki durum, çıkış" sütunlarıyla tutulur (ekrandan, 00:35:00).

### 5.3 Durum sayısı ve bit sayısı

Durum sayısı, durumu saklamak için kaç bit gerektiğini belirler:

$$\text{bit sayısı} = \lceil \log_2(\text{durum sayısı}) \rceil$$

- 8 durum: $\log_2 8 = 3$, yani 3 bit.
- 9 durum: $\log_2 9 \approx 3{,}17$; tavan fonksiyonu 4 bit verir.
- 10 durum: $\log_2 10 \approx 3{,}32$; yine 4 bit.
- 16 durum: $\log_2 16 = 4$; 9 ile 16 arasındaki bütün durum sayıları 4 bitle saklanır.

### 5.4 Sayıcı için durum tablosu

0'dan 7'ye sayan devrede 8 durum 3 bitle ($A$, $B$, $C$) saklanır. Hoca bu sayıcıya bir çıkış tanımladı: sayı tek olduğunda çıkış lojik 1 olsun. Tablo 000 → 001, 001 → 010 biçiminde 111'e kadar ilerler; 111'den sonra başa dönülüp dönülmeyeceği yine problem tanımına bağlıdır.

Hoca çıkışı önce sonraki duruma göre yazdı. Bir öğrenci çıkışların ters yazıldığını, tek sayılar yerine çift sayılarda 1 yapıldığını fark etti; hoca teşekkür edip tabloyu düzeltti. <!-- BELİRSİZ: Tablonun düzeltilmiş hali karelerde görülemedi; çıkışın şimdiki durumun tek olmasına göre yazıldığı büyük olasılıkla doğrudur. -->

### 5.5 Durum diyagramının gösterimi

Genel gösterimde $d_n$ durumundan $d_{n+1}$ durumuna bir ok çizilir ve okun üzerine "giriş/çıkış" yazılır (ekrandan, 00:40:00). Örneğin $1/0$, "giriş 1 olduğunda çıkış 0 olur ve bu oka göre geçilir" anlamına gelir. Durumlara düğüm de denir. Girişte birden fazla bit varsa eğik çizginin solunda giriş bitleri, sağında çıkış bitleri yazılır.

Aslında her geçiş saatin yükselen ya da düşen kenarında veya belli bir seviyesinde olur. Ancak diyagramda saat işareti gösterilmez; aksi söylenmedikçe devrenin senkron ardışıl devre olduğu kabul edilir.

## 6. Örnek: 1110 şifre çözücü

### 6.1 Problem

Basit bir şifreleme devresi isteniyor (ekrandan, 00:45:00). Devrenin bir girişi $x$ ve bir çıkışı $z$ var. Şifrenin lojik değerlerle girildiği varsayılıyor. Arka arkaya üç tane lojik 1 ve ardından 0 geldiğinde çıkış 1, aksi durumda 0 olmalı. Belli bit dizileri sırayla geldiğinde şifre çözüleceği için hafızada hangi durumların geldiğinin tutulması gerekir; bu da bizi senkron ardışıl devre tasarımına götürür.

Hoca zaman eksenine dikkat çekti. Bit akışı (bit streaming) olarak düşünülürse önce 1 ($t$ anında), sonra 1 ($t+1$), sonra 1 ($t+2$), en son 0 ($t+3$) gelir. Tahtada dizi bazen "0111" biçiminde, zaman sağdan sola akacak şekilde de yazıldı; ikisi aynı diziyi anlatır.

### 6.2 Durum diyagramı

Şifre gelmediği sürece $z = 0$'dır. Durumlar şöyle kuruldu:

- $d_0$: bir 1 bekleme durumu. 0 gelirse çıkış 0 ve $d_0$'da kalınır ($0/0$). 1 gelirse çıkış 0 ve $d_1$'e geçilir ($1/0$).
- $d_1$: bir tane 1 gelmiş. 1 gelirse $d_2$'ye geçilir ($1/0$). 0 gelirse düzen bozulur; yeniden bir 1 beklemek gerektiği için $d_0$'a dönülür ($0/0$).
- $d_2$: iki tane 1 gelmiş. 1 gelirse $d_3$'e geçilir ($1/0$).
- $d_3$: üç tane 1 gelmiş, şimdi 0 bekleniyor. 0 gelirse çıkış 1 olur ($0/1$).

Hoca her durumdan bütün giriş değerleri için bir çıkış oku çıkması gerektiğini hatırlattı ve $d_3$'te 1 gelirse ne olacağını sordu. Dördüncü bir 1 gelirse son üç bit yine 1'dir; ilk gelen 1'in artık bir anlamı kalmaz. Devre başa dönmez, $d_3$'te kendi üzerinde kalır ve 0 beklemeye devam eder ($1/0$). Hafızada tutulan bilgi aslında "son gelen üç değer 1" bilgisidir.

> **Ders sonrası not:** $d_2$'de 0 gelmesi durumu derste ayrıca söylenmedi. Son iki bit "10" olur, bu da şifrenin hiçbir başlangıcıyla örtüşmez; bu yüzden $d_0$'a dönülür ($0/0$). Bu geçiş ajan tarafından eklendi ve python ile doğrulandı.

### 6.3 Şifre bulunduktan sonra ne olacak?

$1,1,1,0$ geldikten sonra iki tasarım mümkündür:

- Devre başa döner ve yeniden şifrenin gelmesini bekler.
- Beşinci bir durum ($d_4$, "1110 gelmiş") eklenir. Bu durumda ne gelirse gelsin çıkış 1 kalır; devre kilitlenir.

> **Hocanın vurgusu:** Burada problemi iyi tanımlamak gerekir, çünkü bu karar durum sayısını değiştirir.

4 durum varsa $\log_2 4 = 2$ bit yeterlidir; durumlar hafızada 00, 01, 10 ve 11 olarak saklanır ve kombinezonsal devre bunları okur. Beşinci durum eklenirse $\lceil \log_2 5 \rceil = 3$ bit gerekir.

## 7. Sonlu durum makineleri ve 011010 şifre çözücü

### 7.1 Tanım

Sonlu durum makinesi (finite state machine), çıkışı elde etmek için belli sayıda geçmiş bilgisine ihtiyaç duyan ardışıl devre uygulamasıdır (ekrandan, 00:50:00). Bazı ardışıl devrelerde çıkış hemen o anki durum bilgisinden üretilebilir; bazılarında ise geçmişte kalan belli sayıda durum bilgisine dayanılarak üretilir. Şifre çözme devreleri bu ikinci türdendir.

Hoca 1110 örneğine geri dönerek açıkladı: $d_3$'te bir 1 daha geldiğinde "dizi dağıldı" denmez; son üç bitin 1 olduğu bilgisi korunur. Belli sayıda geçmişe bakmak tam olarak budur.

### 7.2 Soru-cevap: diyagram hangi makine tipine ait?

**Soru:** Çizilen diyagramların hangi makine tipine (Mealy ya da Moore) ait olduğu fark etmiyor mu?

**Cevap:** Hoca, sonraki derslerde durum bilgileri ve girişlere göre devre kurulurken bunun ortaya çıkacağını söyledi. Çıkış yalnız durum bilgisiyle oluşuyorsa Moore, o anki girişe de bağlıysa Mealy makinesidir. Şifre devresinde çıkış hem girişe hem duruma bağlıdır. Hoca ardından 0'dan 7'ye sayıcıda giriş bilgisinin işlenmesine gerek olmadığını belirtti ve bunun Mealy makinesi olduğunu söyledi; konunun ilerideki derslerde ayrıntılı görüleceğini ekledi.

> **Ders sonrası not:** Hoca girişi olmayan sayıcı için "Mealy makinesi" dedi; doğrusu Moore makinesidir. Hocanın kendi tanımına göre de çıkışı yalnız duruma bağlı olan makine Moore makinesidir. Şifre devrelerinde okların üzerine "giriş/çıkış" yazıldığı için bu diyagramlar Mealy biçimindedir.

### 7.3 Problem

Kendisine $0,1,1,0,1,0$ bit dizisi olarak gelen şifreyi çözen ve şifre bulunduğunda çıkışını lojik 1 yapan, bir girişli bir çıkışlı sonlu durum makinesinin durum diyagramını çiziniz ve durum tablosunu oluşturunuz (ekrandan, 00:55:00). Zaman soldan sağa akar: sisteme önce 0, sonra 1, 1, 0, 1 ve en son 0 girer. Durumlara istenen ad verilebilir; burada 0, 1, 2, ... kullanıldı.

### 7.4 Durum diyagramının adım adım kurulması

Durum diyagramı tahtada aşağıdaki gibi kuruldu (ekrandan, 01:00:00 ve 01:10:00):

- **Durum 0 (ilk 0 bekleniyor):** 1 gelirse çıkış 0 ve 0'da kalınır ($1/0$). 0 gelirse çıkış 0 ve 1'e geçilir ($0/0$).
- **Durum 1 ("0" gelmiş, 1 bekleniyor):** bir daha 0 gelirse kendi üzerine döner ($0/0$); öncekiler silinir, yeni gelen 0 desenin başı olur. 1 gelirse 2'ye geçilir ($1/0$).
- **Durum 2 ("01" gelmiş):** 1 gelirse 3'e geçilir ($1/0$). 0 gelirse "0 gelmiş, 1 bekleniyor" durumuna, yani 1'e dönülür ($0/0$).
- **Durum 3 ("011" gelmiş, 0 bekleniyor):** 0 gelirse 4'e geçilir ($0/0$). Bir daha 1 gelirse bütün desen bozulur; ilk 0'ı bekleme durumuna, yani 0'a dönülür ($1/0$).
- **Durum 4 ("0110" gelmiş):** 1 gelirse 5'e geçilir ($1/0$). 0 gelirse düzen bozulur, ama son gelen 0 desenin başıdır; 1'e dönülür ($0/0$).
- **Durum 5 ("01101" gelmiş):** 0 gelirse şifre tamamlanır, çıkış 1 olur ve 6'ya geçilir ($0/1$). 1 gelirse çıkış 0'dır; son üç bit "011" olduğu için 3'e dönülür ($1/0$).
- **Durum 6 (şifre çözüldü):** bu tasarımda devre kilitlenir; ne gelirse gelsin 6'da kalınır ve çıkış 1'dir ($-/1$).

Hoca kurarken bazı geçişleri atladığını fark edip geri döndü (3'te 1 gelmesi, 2'de 0 gelmesi) ve bir öğrencinin uyarısıyla durum 2'deki eksik geçişi tamamladı.

> **Hocanın vurgusu:** Her düğümden girişin bütün kombinasyonları için bir ok çıkmalıdır. Bir bitlik girişte 0 ve 1 için, iki bitlik girişte 00, 01, 10 ve 11 için ne olacağı yazılmalıdır; böylece devre hiçbir düğümde takılmaz.

> **Hocanın vurgusu:** Durum 5'te 1 gelmesi, "belli sayıda geçmiş bilgisine ihtiyaç duyulur" sözünün tam karşılığıdır. Gelen "011011" dizisinin sonundaki "011", desenin başıyla örtüştüğü için başa değil 3'e dönülür.

> **Ders sonrası not:** Hoca, ders kitabındaki diyagramda durum 5'ten 0 ile çıkan geçişin çıkışının 0 yazıldığını, oysa dizi tamamlandığı anda çıkışın 1 olması gerektiğini söyledi. Hocanın düzeltmesi doğrudur; diyagram python ile benzetilerek doğrulandı.

### 7.5 Durum tablosu

Durum tablosunun sütunları: durum etiketi, durum ($d_2 d_1 d_0$), giriş, bir sonraki durum ($d_2^+ d_1^+ d_0^+$) ve çıkış (ekrandan, 01:10:00). 7 durum olduğu için $\lceil \log_2 7 \rceil = 3$ bit kullanılır. Her durum için iki satır yazılır, çünkü giriş hem 0 hem 1 olabilir. Durum etiketleri sıralı olarak ikili kodlanır; hafızada saklanan bu koddur.

Hoca tablonun ilk satırlarını (durum 0 ve 1) ve son satırlarını (durum 6) yazdı; aradaki satırlar diyagramdan aynı yolla doldurulur. Tam tablo:

| Etiket | $d_2 d_1 d_0$ | Giriş | $d_2^+ d_1^+ d_0^+$ | Çıkış |
|---|---|---|---|---|
| 0 | 000 | 0 | 001 | 0 |
| 0 | 000 | 1 | 000 | 0 |
| 1 | 001 | 0 | 001 | 0 |
| 1 | 001 | 1 | 010 | 0 |
| 2 | 010 | 0 | 001 | 0 |
| 2 | 010 | 1 | 011 | 0 |
| 3 | 011 | 0 | 100 | 0 |
| 3 | 011 | 1 | 000 | 0 |
| 4 | 100 | 0 | 001 | 0 |
| 4 | 100 | 1 | 101 | 0 |
| 5 | 101 | 0 | 110 | 1 |
| 5 | 101 | 1 | 011 | 0 |
| 6 | 110 | 0 | 110 | 1 |
| 6 | 110 | 1 | 110 | 1 |

Durum 2–5 satırları derste tahtaya yazılmadı; diyagramdan ajan tarafından dolduruldu ve python ile doğrulandı.

## 8. Ardışıl devrelerin standart tasarım birimleri

Aradan sonra hoca, kombinezonsal devrelerde olduğu gibi ardışıl devrelerde de hangi standart birimlerin kullanıldığına geçti (ekrandan, 01:25:00 ve 01:30:00). Ardışıl devrenin kombinezonsal kısmı ve hafıza (durum) kısmı vardır.

### 8.1 Kombinezonsal kısım

Bilinen lojik kapılarla tasarım yapılır. Karmaşıklığa göre PLA ve PAL'lar da kullanılır.

### 8.2 Hafıza kısmı

- **Flip-floplar:** 1 bitlik saklama birimleridir ve ardışıl devre tasarımında temel saklama birimi olarak çok kullanılır. $n$ tane flip-flop yan yana konursa $n$ bitlik saklama birimi elde edilir. Örneğin önceki şifre devresinde 6-7 duruma ihtiyaç vardı ve bunlar 3 flip-flopla saklanabilir. Dört temel flip-flop tipi vardır.
- **Tutucular (latches):** flip-floplar gibi 1 bitlik saklama için kullanılır. Flip-flopların tasarımı tutuculara dayanır. Yalın bir tutucu iki NAND ya da iki NOR kapısıyla tasarlanabilir.
- **Saklayıcılar (registers):** mikroişlemcide anlık durumları saklayan registerlarla aynı yapıdadır. Yan yana dizilmiş flip-flop kümeleridir; her bit için bir flip-flop kullanılır. 8, 16, 32 ve 64 bitlik olabilir. Bilginin giriş ve çıkışına göre dört tipte tasarlanır: paralel giriş-paralel çıkış, paralel giriş-seri çıkış, seri giriş-seri çıkış ve seri giriş-paralel çıkış.
- **Sayıcılar (counters):** saklayıcılar gibi $n$ bitlik bilgi tutar, ayrıca her saat çevriminde çıkış uçlarındaki değeri belli bir sırayla değiştirir. Örneğin 4 bitlik bir sayıcı 0'dan başlayıp birer artarak 15'e kadar sayar. Aşağıdan yukarı ya da yukarıdan aşağı saydırılabilir. Durum bilgisinin sıralı olarak artıp azaldığı yerlerde kullanılır. Temel ikili sayıcının yanında halka sayıcı, modülo sayıcı ve ripple sayıcı gibi tipler vardır.
- **Bellekler:** durum bilgisi çok sayıdaysa ve küçük boyutlu devreden orta ve büyük devrelere geçildiyse RAM, ROM, PROM, EPROM ve EEPROM kullanılır (ekrandan, 01:35:00).
  - PROM: programlanabilir ROM.
  - EPROM: baştaki E "erasable" (silinebilir) anlamındadır; PROM'dan farklı olarak yeniden silinebilir. Eski EPROM'ların çipin üzerinde pencere gibi bir yapısı vardı; bitlerin silinmesi için çip mor bir ışığın altında tutulurdu.
  - EEPROM ($E^2PROM$): "electrically erasable" programlanabilir ROM; iki kelime E ile başladığı için "E kare" denir.
  - CAM: içerik adreslenebilir bellek (content addressable memory).
- **Programlanabilir ardışıl diziler (PSA):** kombinezonsal devrelerde kullanılan PLA'lara benzer. Farkı, yapıda bilgiyi tutan flip-flop ve saklayıcıların da bulunmasıdır.

> **Ders sonrası not:** Hoca ROM için "read only access" dedi; doğrusu "read only memory" (salt okunur bellek). Ayrıca EPROM'un "elektriksel olarak mor bir ışığın altında" silindiğini söyledi; eski EPROM'lar büyük olasılıkla morötesi (UV) ışıkla silinir, elektrikle silinebilen tür EEPROM'dur.

## 9. Kenar ve düzey tetiklemenin gösterimi

Hoca kitabın "kenar ve düzey" kısmına geçerek senkron devrelerdeki saat ihtiyacını yeniden ele aldı. Hafıza devreleri yükselen ya da düşen kenarda çıkış üretecek şekilde tetiklenebilir. Bazen de işaret belli bir eşiğin (threshold, örneğin 5 V) üstüne çıktığında tetiklenme olur; buna pozitif düzey tetikleme denir. İşaret belli bir eşiğin altındayken tetiklenen elemanlar negatif düzey tetiklemelidir.

Saat darbeleri hafıza birimlerine girer. Blok şemada saat girişi bir üçgenle çizilir (ekrandan, 01:35:00). Örnek olarak bir flip-flop (FF) çizildi: D girişi, üçgenli saat girişi ve birbirinin tümleyeni olan $Q$ ve $\overline{Q}$ çıkışları.

- Saat girişinde üçgen: yükselen kenarda tetikleme.
- Üçgenin önünde bir yuvarlak (değil işareti): düşen kenarda tetikleme.
- Üçgen yok, düz saat girişi: pozitif düzey tetikleme.
- Üçgen yok, yuvarlak var: negatif düzey tetikleme.

## 10. Saat işaretinin parametreleri ve zamanlama

### 10.1 Darbe ve boşluk

Saat işaretleri alternatif olarak değişen işaretlerdir (ekrandan, 01:40:00). Periyot $T$ ile gösterilir. İşaretin 1 olduğu kısma darbe, 0 olduğu kısma boşluk denir. Darbe süresi $t_d$, boşluk süresi $t_b$ ile gösterilir.

İdealde darbenin çok kısa ($t_d \approx 0$), boşluğun ise geniş olması beklenir. Darbe/boşluk oranı $t_d / t_b$ saatin yapısını belirlemede önemlidir ve uygulamaya göre değişir. Saatin genliği de (darbe sırasında alınan değer: 5 V, 12 V gibi) kullanılan tüm devreye bağlıdır.

> **Ders sonrası not:** Hoca saat işaretlerini "AC, yani sinüzoidal işaretler gibi" diye tanıttı; tahtada çizilen ve kullanılan işaret kare dalgadır. Benzetme büyük olasılıkla yalnız işaretin periyodik olarak değiştiğini anlatmak içindir.

### 10.2 Yerleşme ve tutma zamanı

Saatin yükselen kenarında giriş okunacaksa, girişin o anda kararlı bir değerde olduğu garanti edilmelidir (ekrandan, 01:40:00).

- **Yerleşme zamanı (setup time, $t_y$):** saat darbesinin alındığı andan belli bir süre önce girişin $x(t)$ sisteme verilmiş olması gerekir.
- **Tutma zamanı (hold time, $t_t$ ya da $t_h$):** saat kenarından sonra da belli bir süre girişin varlığını koruması gerekir.

Yani işaret kenardan $t_y$ kadar önce yerleştirilmeli ve kenardan $t_t$ kadar sonrasına kadar girişte bulundurulmalıdır. Girişte 0 bilgisi varsa onun da aynı süreler boyunca korunması gerekir.

### 10.3 Geçiş gecikmesi

Kenar tetiklemesinden sonra çıkışın ($z$) değişmeye başlamasına kadar geçen süreye geçiş gecikmesi (transition delay) denir (ekrandan, 01:45:00). Sistem uyaranı alıp girişi okuduktan belli bir süre sonra çıkış oluşur. Bu süre çipe bağlıdır ve 0'dan 1'e (low-high, $t_{dLH}$) ve 1'den 0'a (high-low, $t_{dHL}$) geçişler için farklı olabilir. En yüksek geçiş gecikmesi devrenin karakteristiğini belirler.

## 11. Flip-floplara giriş

Saklayıcı birimlere flip-floplarla başlandı (ekrandan, 01:45:00). Flip-floplar 1 bitlik saklama birimleridir. Genel gösterimde bir saat girişi, veri girişi ve birbirinin tümleyeni olan $Q$ ve $\overline{Q}$ çıkışları vardır. Tümlenmiş çıkış da bazı devre uygulamalarında doğrudan çıkış olarak kullanılır.

- D ve T flip-floplarında tek veri girişi vardır.
- JK ve SR flip-floplarında iki giriş vardır.
- Set ve reset uçları çıkışı dışarıdaki girişe bağlı olmadan doğrudan belirler. Türkçede set "birle", reset "sıfırla" girişi diye çevrilir. Set uygulanınca $Q = 1$, reset uygulanınca $Q = 0$ olur; $\overline{Q}$ her zaman bunun tersidir.

Dört flip-flop tipinin ayrıntıları, devre analizi yöntemleriyle birlikte bir arada görülmek üzere sonraki derse bırakıldı.

## Örnek Sorular

**Soru 1** (ekrandan, 00:45:00): Bir girişli ($x$) ve bir çıkışlı ($z$) basit bir şifre devresi tasarlanacaktır. Arka arkaya üç tane lojik 1 ve ardından 0 geldiğinde çıkış 1, aksi durumda 0 olsun. Durum diyagramını çiziniz.

> **Çözüm (derste verildi, $d_2$'deki 0 geçişi ajan tarafından eklendi):**
>
> | Durum | Giriş 0 | Giriş 1 |
> |---|---|---|
> | $d_0$ | $d_0$, $z=0$ | $d_1$, $z=0$ |
> | $d_1$ | $d_0$, $z=0$ | $d_2$, $z=0$ |
> | $d_2$ | $d_0$, $z=0$ | $d_3$, $z=0$ |
> | $d_3$ | $d_0$, $z=1$ | $d_3$, $z=0$ |
>
> 4 durum 2 bitle saklanır. Şifreden sonra çıkışın 1'de kilitlenmesi istenirse beşinci bir durum eklenir ve 3 bit gerekir.

**Soru 2** (ekrandan, 00:55:00): Kendisine $0,1,1,0,1,0$ şeklinde bit dizisi olarak gelen şifreyi çözen ve şifre bulunduğunda çıkışını lojik 1 yapan bir girişli bir çıkışlı sonlu durum makinesine ait durum diyagramını çiziniz ve durum tablosunu oluşturunuz.

> **Çözüm (derste verildi):** Durum diyagramı Bölüm 7.4'te, tam durum tablosu Bölüm 7.5'tedir. Kısaca: 0 →(0) 1 →(1) 2 →(1) 3 →(0) 4 →(1) 5 →(0, çıkış 1) 6 ve 6'da kilit. Geri dönüşler: 0'da 1 → 0; 1'de 0 → 1; 2'de 0 → 1; 3'te 1 → 0; 4'te 0 → 1; 5'te 1 → 3. Tablonun durum 2–5 satırları ajan tarafından dolduruldu.

**Soru 3** (derste sözlü, 00:52:03): Çizilen durum diyagramlarının Mealy ya da Moore makinesine ait olması fark eder mi?

> **Cevap:** Çıkış yalnız durum bilgisinden oluşuyorsa Moore, o anki girişe de bağlıysa Mealy makinesidir. Okların üzerine "giriş/çıkış" yazılan şifre diyagramları Mealy biçimindedir. (Hocanın sayıcı için verdiği "Mealy" cevabının düzeltmesi Bölüm 7.2'dedir.)

## Dersin Toparlaması

Bu derste ardışıl devrelerin temelleri kuruldu. Ardışıl devrenin kombinezonsal kısım ve hafıza kısmından oluştuğu, çıkışın nereden beslendiğine göre Mealy ve Moore makinelerinin ayrıldığı, saat işaretinin varlığına göre de asenkron ve senkron devrelerin ayrıldığı görüldü. Saat işaretinde kenar ve düzey tetikleme, bunların sembolleri, darbe/boşluk oranı, yerleşme ve tutma zamanları ile geçiş gecikmesi tanıtıldı.

Dersin merkezinde durum kavramı vardı: durum diyagramı ve durum tablosu, gereken bit sayısının $\lceil \log_2 N \rceil$ ile bulunması ve iki şifre çözücü sonlu durum makinesi örneği. Örnekler, desen bozulduğunda her zaman başa dönülmediğini, geçmiş bilgisinin desenin başıyla örtüşen kısmının korunduğunu gösterdi. Son olarak ardışıl devrelerin standart birimleri (flip-flop, tutucu, saklayıcı, sayıcı, bellekler, PSA) sıralandı ve flip-floplara giriş yapıldı. Dört flip-flop tipi sonraki derste ayrıntılı işlenecek; ardından ardışıl devrelerin analiz ve sentez (tasarım) yöntemlerine geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
