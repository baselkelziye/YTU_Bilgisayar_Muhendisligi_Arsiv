# Ders 1 Genişletilmiş Notu: Derse Giriş; Sinyal ve Sistem Kavramları, Analog-Sayısal Dönüşüm

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Kapsamı ve Konu Haritası
- 2. Araçlar ve Kaynaklar
- 3. Sinyal ve Sistem Örnekleri
- 4. Zaman ve Frekans Gösterimi
- 5. Uygulama Alanları ve Sayısal Sistem Zinciri
- 6. Sistem Kavramı ve Sistem Modeli
- 7. Sayısal Sistemler ve Dönüştürücüler
- 8. Analog, Ayrık ve Sayısal Sinyaller
- 9. Analog-Sayısal Dönüşüm (ADC)
- 10. Örnekleme ve Nyquist Ölçütü
- 11. Nicemleme ve Kodlama
- 12. Sayısal Verinin Gösterimi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Kapsamı ve Konu Haritası

Ders, sinyal ve sistem kavramlarının ne olduğunu ve matematiksel olarak nasıl tanımlandığını anlatarak başlar. Sonra bu alanda kullanılan sinyal işleme tekniklerine geçilir. Her yöntemin hem arkasındaki temel mantık hem de matematiksel işlemlerin nasıl yürütüldüğü ele alınır. Ders klasik sinyaller ve sistemler derslerine benzer, ama bilgisayar mühendisliğine göre özelleştirilmiştir. Hoca dersin yalnız teoride kalmamasını, uygulamaya ağırlık verilmesini istediğini söyledi.

### 1.1 Sürekli ve ayrık işaretler

Fiziksel bir değişken (gerilim, basınç vb.) sürekli bir işaret olarak tanımlanır. Bir sayısal sistemde, yani bilgisayarda işlem yapılacaksa işaretin ayrık olarak ifade edilmesi gerekir. Sürekli ve ayrık işaretler için kullanılan yöntemler farklıdır. Burada sürekli işaret sabit bir DC değer değil, zamana bağlı değişen bir işaret olarak düşünülür.

### 1.2 Geçici hal ve sürekli hal

Bir sistemin girişleri ikiye ayrılabilir. Bir gerilim kaynağının düğmesi açıldığı anda kısa bir geçici hal vardır, sonra işaret kararlı (stabil) hale geçer. Giriş sabit de olsa zamanla değişen de olsa bağlantı anında bir geçici hal oluşur. Derste bazı araçlar yalnız giriş kararlı hale geldikten sonraki davranışı (sürekli hal) inceler. Bazı araçlar ise hem geçici hali hem de sürekli hali inceleyebilir. Bu nedenle benzer formülasyonlar farklı senaryolar için tekrar tekrar tanımlanacaktır.

### 1.3 Sinüzoidler ve spektrum

Konuların ilki sinüzoidlerdir. Frekansları birbirinin belirli katları olan (örneğin 1 Hz, 2 Hz, 4 Hz, 8 Hz) sinüs ya da kosinüs ailesi düşünülür. Elimizdeki herhangi bir sinyal bu ailenin bileşimi olarak yazılabilir. Bu sayede sinyal içinde hangi frekans bileşenlerinin bulunduğu görülür.

Hoca bunun faydasını konuşma tanıma (speech to text) örneğiyle anlattı. Ses dalgası incelendiğinde sesli harflerin belirli titreşim özellikleri vardır. Bu özellikler, küçük zaman pencerelerinde ilgili frekanslardaki sinüzoidlerin genliği olarak ortaya çıkar. Sinüzoidal çözümleme ile o pencerede hangi harfin söylendiği anlaşılabilir.

Hoca bir benzetme de yaptı: Üç boyutlu uzayda bir vektör $x$, $y$ ve $z$ yönündeki birim vektörlerin birleşimi olarak yazılır. Sinüzoid ailesi de birim vektörler gibi birbirine diktir. Yani iki farklı üyenin çarpımının integrali sıfırdır ve üyeler birbirinden doğrusal bağımsızdır. Bu ileride ispatlanacak.

Sinüzoidlerin parametreleri, toplanması ve çarpılması ile bu işlemleri kolaylaştıran farklı gösterimler sonraki haftalarda incelenecek. Ardından spektrum gösterimi gelir: sinyali zamana göre değil, frekanslara göre çizmek. Ses dalgasında titreşimler farklı zaman aralıklarına yayıldığı için zaman domeninde incelemek her zaman anlamlı değildir. Spektrum gösterimi sinyalin tamamındaki ya da küçük pencerelerdeki frekans güçlerini verir. İkinci araç ise zaman-frekans gösterimidir.

### 1.4 Örnekleme ve örtüşme

Fiziksel dünya analogdur, ama işlem sayısal sistemlerde yapılır. Bu yüzden sinyal sayısallaştırılmalıdır. İlk adım örneklemedir (sampling): belirli zaman aralıklarında sürekli işaretten örnek alınır. Örnekleme sıklığı, sinyalin içerdiği en yüksek frekans bileşeniyle uyumlu olmalıdır. Aksi halde örtüşme (aliasing) oluşur ve örneklemeden sonra farklı bir sinyal elde edilir. Hoca, televizyona çıkan bir kişinin görüntüsünde ekran çözünürlüğüyle uyumsuz bir desen olduğunda ekranda göz alıcı bir tarama (dalgalanma) görülmesini buna örnek verdi.

### 1.5 Diferansiyel denklemler, Fourier, Laplace ve Z

Zamana bağlı, integral ve türev içeren diferansiyel denklemlerle uğraşılırken dersin dönüşüm araçlarının bu denklemleri doğrusal (cebirsel) denklemlere çevirdiği görülecek. Her terim doğrusal bir terime dönüşür ve denklem $aX + bY$ biçiminde çözülebilir.

Periyodik bir sinyal için frekans bileşenlerinden söz etmek doğaldır, çünkü periyodik bir işaret periyodik bileşenlerle (sinüzoidlerle) yazılabilir. Periyodik olmayan (aperiyodik) bir işaret de sanki periyodikmiş gibi ele alınarak frekans çözümlemesine tabi tutulabilir. Bu, sürekli işaretler için Fourier dönüşümünü, ayrık işaretler için ayrık zamanlı Fourier dönüşümünü (DTFT) verir. Fourier serisi periyodik işaretler, Fourier dönüşümü aperiyodik işaretler için kullanılır.

Fourier temelli dönüşümler, girişin kararlı hale geldikten sonraki etkisini (sürekli hal) inceler. Anahtar kapatılıp kaynak bağlandığı andan itibaren davranışı incelemek için sürekli sistemlerde Laplace dönüşümü, ayrık sistemlerde Z dönüşümü kullanılır. Dönemin sonunda ses ve video uygulamalarına da bakılacak.

### 1.6 LTI sistemler

Doğrusal zamanla değişmeyen (Linear Time Invariant, LTI) olmak bir sistemin çok önemli özelliğidir. Böyle bir sistemde girişlerin doğrusal birleşimi ($aX + bY$) verildiğinde çıkış önceden tahmin edilebilir: $X$ tek başına ve $Y$ tek başına verildiğinde çıkışlar biliniyorsa, birleşimin çıkışı sisteme vermeden bulunabilir. LTI sistemler hem sürekli hem ayrık işaretler için tanımlanır ve önce zaman domeninde incelenir.

### 1.7 Ders sonunda beklenen kazanımlar

- Bir sistemin matematiksel modelini ifade edebilmek.
- Sistem ayrıksa ya da sürekliyse hangi araçların kullanılacağını, analiz geçici hal için mi sürekli hal için mi yapılıyor ayırt edebilmek.
- Sinyalin zaman ve frekans tanımları arasında geçiş yapabilmek.
- Ayrık ve sürekli sinyal ve sistemleri ayırt edebilmek, teoriyi uygulamayla ilişkilendirebilmek.
- MATLAB ile özellikle ayrık sinyal işlemede deneyim kazanmak.

Hoca zaman ve frekans çözünürlüğü kavramını da burada açıkladı. Zamana göre çizilmiş bir sinyalde zaman çözünürlüğü çok yüksek, frekans çözünürlüğü sıfırdır. Frekansa göre genlik çizildiğinde frekans çözünürlüğü yüksek, ama zaman bilgisi yoktur. İdeal gösterimde yatayda zaman, dikeyde frekans, üçüncü boyutta genlik bulunur. Bu dersin bilgileri sayısal işaret işleme (DSP) seçmeli dersinde ve makine öğrenmesi içeren derslerde temel olarak kullanılacaktır.

## 2. Araçlar ve Kaynaklar

### 2.1 Yazılım araçları

- **MATLAB:** Komut penceresi (prompt) üzerinden çalışılır. Workspace penceresinde tanımlanan değişkenler ve içerikleri görülür. Command History geçmiş komutları gösterir. Çalışılan klasör ve dosyalar da arayüzde görünür. Komutlar tek tek çalıştırılıp sonucu görülebilir (yorumlanan, interpreted mantık) ya da bir betik dosyası çalıştırılabilir.
- **Scilab:** MATLAB'a benzer; prompt, değişken listesi, dosya listesi ve geçmiş bilgisi vardır.
- **Octave:** Açık kaynak bir MATLAB alternatifidir. Bu dersteki görevler için yeterli kütüphanelere sahiptir.
- **R:** İstatistik amaçlı başlamış, sonra kütüphane zenginliğiyle farklı alanlara yayılmış bir araçtır.
- **Python:** Spyder gibi bir IDE ve Anaconda ortamıyla, kütüphaneler üzerinden orta ve yüksek seviye sinyal işleme yapılabilir.

### 2.2 Kitaplar

- Ana kaynak: *Signal Processing First*.
- Oppenheim, *Signals and Systems*: daha geniş bir bakış için klasik kaynak.
- McGraw-Hill yayını *Signals and Systems*: özellikle MATLAB uygulamaları tarafında yararlı.
- Schaum's serisi *Signals and Systems*: çözümlü problemler kitabı. Hoca bu kitabın konuyu öğrenmekten çok örnek problem çözmek için kullanılmasını tavsiye etti.
- *Signals and Systems for Dummies*: daha genel bir bakış.
- Richard Baraniuk'un çevrim içi e-kitabı *Signals and Systems*.

<!-- BELİRSİZ: Altyazıda "Shams'ın kitabı" (00:55:26) ve "Richard Brunjuk" (00:56:28) geçiyor; Schaum's ve Baraniuk olarak yorumlandı, kitap slaytı karede görülmedi. -->

## 3. Sinyal ve Sistem Örnekleri

Aradan sonra hoca "İşaretler ve Sistemler" başlıklı bir slayt üzerinden üç örnek verdi (ekrandan, 01:25:00).

### 3.1 RC devresi: bir sistem

Slayttaki devrede bir $V_s$ kaynağı, bir $R$ direnci ve bir $C$ kapasitesi seri bağlıdır. Slayttaki tanımlar:

- $i(t)$: devredeki akım işareti
- $v(t)$: kapasite üzerindeki gerilim işareti

Bu basit örnekte bile bir sistemin üç parçası görülür: bir giriş (kaynak gerilimi), bir çıkış (örneğin kapasite gerilimi) ve sistemin dinamiği, yani matematiksel tanımı. DC bir kaynak bağlandığında çıkış üstel bir fonksiyon olabilir. Sinüzoidal bir kaynak bağlanıp bir süre beklendiğinde çıkış yine sinüzoidal olabilir. Yani çıkış hem sistem tanımına hem de girişe bağlıdır.

Bu devre açık çevrim bir sistemdir; belirli bir çıkış üretmek için geri besleme alınmaz. Genel bir sistem tanımında ise giriş, çıkış ve model yanında geri besleme de bulunabilir. Hoca dengede durmaya çalışan iki tekerlekli bir robot örneğini verdi: Robotun üstündeki ivme ölçerden gelen bilgiye göre aracın hangi yöne devrildiği anlaşılır ve ters yönde kuvvet oluşturacak şekilde ivmelenme sağlanır. Bu bilgi kontrolcüye geri besleme olarak gelir.

### 3.2 Uydu görüntüsü: iki boyutlu sinyal

Slayttaki uydu görüntüsü bir kıyı bölgesini gösterir ve "Matematiksel fonksiyon: $I(x,y)$" diye etiketlenmiştir. Görüntüde renk ve belki yükselti bilgisi vardır. Bu, iki boyutlu uzamsal (spatial) bir sinyaldir: her $(x,y)$ noktası o noktadaki genlik değeriyle ifade edilir.

Görüntü ayrıktır, çünkü piksellerden oluşur ve her pikselin bir değeri vardır. Ayrıklık zamanda olabileceği gibi uzamda da olabilir. Sürekli bir sinyalde ise herhangi bir sürekli $x$ değeri için ölçüm alınabilir.

### 3.3 "YES" kelimesinin ses sinyali

Slayttaki grafik "«YES» Kelimesi için Ses Sinyali" başlığını taşır. Yatay eksen zaman (yaklaşık 0-16000 örnek), dikey eksen yaklaşık $-0.2$ ile $0.2$ arası genliktir (ekrandan, 01:25:00). Sesli harflerle ilgili kısımlar daha periyodik görünür; diğer kısımlar daha aperiyodik ve düşük genliklidir.

Ses mikrofondan sürekli bir elektriksel sinyal olarak kaydedilir. Bilgisayarda Audacity gibi bir programla incelendiğinde bir boyutlu ayrık bir işaret olarak görülür. Zamana bağlı bir sinyal denince gözde canlanması gereken yapı budur.

## 4. Zaman ve Frekans Gösterimi

### 4.1 "YES" sinyalinin frekans karşılığı

Hoca öğrencilere, bu ses sinyali frekans domenine geçirilseydi nasıl görüneceğini sordu. Frekans domenine geçirmek, sinyalde 1 Hz, 2 Hz, 4 Hz, 8 Hz, 16 Hz gibi frekanslardaki sinüzoidlerden ne kadar bulunduğunu göstermek demektir.

Hocanın cevabı şu noktalara dayandı:

- Sinyalin ortalaması sıfırdır, yani DC bileşen yoktur. Bu nedenle frekans gösterimi sıfır frekanstan yükselerek başlamaz. DC bileşen olsaydı sinyal sıfırdan farklı bir ortalama etrafında salınırdı ve frekans gösterimi sıfırdan itibaren yükselirdi.
- Düşük frekanslarda (sesli harf "E" kısmı, periyodik ve görece düşük frekanslı) yüksek güç vardır.
- Daha yüksek frekanslarda ("Y" ve "S" sesleri) daha düşük genlikli bileşenler vardır.
- Belirli bir frekansın üstünde bileşen yoktur.

Sonuç olarak frekans gösterimi bir salınım değil, frekans sınırlı bir zarf gibi görünür. Her frekansta sinyalin ne kadar güç taşıdığını gösterir. Hoca çizimin birebir olmadığını, kabaca böyle olacağını belirtti.

### 4.2 Frekansı doğrusal artan sinüzoid

İkinci soru, genliği sabit ama frekansı zamanla giderek artan ve yalnız belirli bir zaman aralığında var olan bir sinüzoid içindi (ekrandan, 01:35:00). Bu aralığın dışında sinyal sıfırdır.

Frekans gösteriminde, belirli bir en düşük frekans ile en yüksek frekans arasında yaklaşık eşit genlikli bir bölge görülür. Ama bu frekansların hangi zamanda bulunduğu bilgisi yoktur; aynı anda da olabilirler, farklı zamanlarda da.

Hoca sonra aynı sinyalin yatayda zaman, dikeyde frekans olan bir gösterimde nasıl görüneceğini sordu. Cevap: zaman ilerledikçe frekans arttığı için, ve artış doğrusal olduğu için, zaman-frekans düzleminde belirli bir aralıkla sınırlı, doğrusal artan bir çizgi görülür (ekrandan, 01:40:00). Hoca sinyalin başına ve sonuna eşit genişlikte iki pencere çizdi: ilk pencerede düşük frekanslı yavaş bir salınım, son pencerede yüksek frekanslı bir salınım vardır. Pencereler yalnız değişimi görünür kılmak içindir; gerçekte $t$ ve $f$ süreklidir.

Bu tür, yalnız belirli bir frekans bandında bileşen içeren sinyallere **bant sınırlı sinyal** denir. "YES" sinyali de böyledir. Teoride kullanılan bir başka sinyal **chirp** (kuş cıvıltısı) sinyalidir; bunda frekans zamanla karesel ($x^2$ biçiminde) değişir.

> **Hocanın vurgusu:** Zaman boyutunda görülen bir sinyalin şekli ile frekans boyutundaki karşılığı doğrudan birbirini gerektirmez. İkisini birbirine benzer hayal etmek yanlış olur.

### 4.3 Bir sinyalin sabit frekanslı bileşenlere ayrışması

Bir sonraki slaytta zamana bağlı bir sinyal ve onun frekans gösterimi yer alıyordu (altyazıdan, 01:47:44; slayt karede görülmedi). Zamana bağlı dalga şekli, sabit frekanslı sinyallerin doğrusal birleşimiyle oluşturulabilir. Tersine, sinyal belirli bir kaybı göze alarak sabit frekanslı sinyallerin toplamına ayrıştırılabilir (decomposition). Frekans gösterimi, orijinal sinyalin her sabit frekanslı bileşenden ne kadar güç taşıdığını verir. Slayttaki örnekte güç düşük frekanstan yüksek frekansa doğru azalır. Çözümleme sürekli değil ayrık frekanslarda yapıldığı için gösterim de ayrık değerlerdedir.

Hoca ek bir slayttaki MATLAB örneğini sona bıraktı, ama ders içinde bu örneğe dönülmedi.

## 5. Uygulama Alanları ve Sayısal Sistem Zinciri

Etrafımızdaki bütün fiziksel değişimler analog işaretlerdir, ama bugünkü kontrol sistemleri sayısal (ayrık) sistemlerdir. Bu yüzden konu radyo ve televizyon yayını, uydu haberleşmesi, veri aktarımı, makine öğrenmesi, görüntü işleme, veri sıkıştırma ve robotik gibi pek çok alanda kullanılır. CD örneğinde veri disk üzerindeki izlere kaydedilir, lazerle okunur, sayısal-analog dönüşümden ve bir kuvvetlendiriciden geçirilerek müzik çalınır.

Slayttaki zincir (ekrandan, 01:45:00):

| Aşama | Ne olur |
|---|---|
| Konuşan kişi ve mikrofon | Ses (basınç dalgası) analog elektriksel işarete çevrilir. Grafik: sürekli $V_{in}(t)$. |
| ADC | Analog işaret sayısal işarete çevrilir. Grafik: 01001101 bit dizisi. |
| Sayısal sistem | İşlem yapılır (örneğin gürültü giderme filtresi). |
| DAC | Sayısal değer tekrar elektriksel işarete çevrilir. Grafik: basamaklı $V_{dac}(t)$. |
| Hoparlör | Elektriksel işaret tekrar ses dalgasına çevrilir. |

Mikrofon basınç dalgasını elektriksel işarete çeviren bir **dönüştürücüdür** (transducer). Elektriksel işarete çevirmek gerekir, çünkü sayısal sistemler transistör ve lojik mantığıyla çalışır ve örneğin 0 V'u lojik 0, 5 V'u lojik 1 olarak değerlendirir. ADC, elektriksel sürekli işareti ayrık işarete çevirir ve sayısal sistemde saklanabilir veri üretir. Sürekli bir değeri sayısal sistemde kayıpsız saklamak teorik olarak mümkün değildir; mutlaka bir ayrıklaştırma gerekir.

Hocanın örneğinde gürültülü bir ortamda konuşmacının sesine sayısal bir gürültü giderme filtresi uygulanır, ses görüntülü görüşme uygulamasıyla karşı bilgisayara gönderilir. Orada ikili değerler DAC ile elektriksel sürekli işarete çevrilir ve hoparlör (yine bir dönüştürücü) basınç dalgası üretir. ADC ve DAC sırasında kaybedilen hassasiyet nedeniyle DAC çıkışı basamaklı görünür.

## 6. Sistem Kavramı ve Sistem Modeli

### 6.1 Sistem tanımı

Endüstri, elektrik ve bilgisayar mühendisliğinde farklı sistem tanımları vardır. Ortak noktaları şudur: belirli bir amacı yerine getirmek için bir araya gelmiş, birbiriyle uyumlu etkileşen alt bileşenlerden oluşan bir bütün. Bu bütünde bir giriş, bir çıkış ve bazen geri besleme bulunur. Slayttaki tanım (ekrandan, 01:55:00):

- Sistemlerin girişleri (inputs), süreçleri (processes) ve çıkışları (outputs) vardır.
- Doğrudan ya da dolaylı geri besleme (feedback) varsa, o bileşen de sistemin işleyişi için önemlidir.
- Bunları açıklamak için sistemler genellikle bir model ile anlatılır.
- Model, ana elemanları ve aralarındaki ilişkiyi gösterir.

Sistem kapalı bir kutu (black box) olarak düşünülebilir ve farklı girişlere verdiği çıkışlarla tanımlanır. Sistem bir hidroelektrik barajdaki elektrik üretim süreci kadar büyük ya da bir çalar saat, on vitesli bir bisiklet kadar küçük olabilir. Disipline göre giriş ve çıkış değişir: mekanik bir sistemde giriş tork, çıkış açısal hız olabilir. Sabit gerilimli kaynakla beslenen RC devresinde giriş kaynak gerilimi, çıkış ilgilenilen eleman üzerindeki gerilimdir.

Slayttaki sistem modeli (ekrandan, 02:00:00):

```text
Input -> Process -> Output
  ^                   |
  +---- Feedback <----+
```

### 6.2 Açık çevrim ve kapalı çevrim

Açık çevrim sistemde girişi verdikten sonra çıkış ölçülmez, istenen değere ulaşıldığı varsayılır. Bir kontrol yaklaşımı olarak çok başarılı değildir. Kapalı çevrim sistemde çıkış ayrı bir ölçümle geri beslenir.

**Konveyör bant örneği:** Bandın sabit bir hızda dönmesi istenir. Banda ağır bir yük konursa motorun çekeceği kuvvet artar ve sabit gerilimle hız düşer. Boşken ya da hafif yükte ise beklenenden hızlı dönebilir. Bant hızı bir enkoderle ölçülmüyorsa sistem açık çevrimdir. Hız ölçülüp hedef hız ile gerçekleşen hız arasındaki farka göre gerilim artırılır ya da azaltılırsa sistem kapalı çevrimdir.

**Hız sabitleyici (cruise control) örneği:** Sürücü düğmelerle bir referans hız ayarlar. Düz yolda kontrolcü gerçek hızın referanstan az olduğunu görür ve motoru biraz hızlandırır. Hız sensörüne göre referans ile gerçek hız arasında fark kalmayınca mevcut kontrol sürdürülür. Yokuşa gelince aracın çekişi düşer, gerçek hız azalır ve referansla arasında bir fark oluşur. Bu fark bir hata terimi olarak kontrolcüye verilir. Kontrolcü hatayı azaltmak için gaz miktarını artırır; günümüz araçlarında bu, CAN bus üzerinden gönderilen kontrol işaretleriyle motora daha fazla yakıt gitmesini sağlayarak yapılır.

**Soru:** Kapalı ve açık çevrim arasındaki fark nedir? **Cevap:** Çıkışın ne kadar gerçekleştiği tekrar ölçülmüyorsa açık çevrimdir. Gerçekleşen değer ölçülüp hedefle arasındaki farka göre çıkış değiştiriliyorsa kapalı çevrimdir.

### 6.3 Sistem modeli

Sistemin belirli girişlere belirli çıkışlar vermesini genelleştiren tanıma **model** denir; model sistemin matematiksel tanımıdır. Bir sistemin farklı girişlere ne çıkış vereceğini bulmanın en kompakt yolu çıkış/giriş biçiminde bir fonksiyondur.

- Zaman ($t$) domeninde çıkış/giriş büyük olasılıkla bir diferansiyel denklem olarak karşımıza çıkar.
- Frekans ($\omega$) uzayında, çıkışın frekans karşılığı bölü girişin frekans karşılığı olarak iki polinomun oranı gibi kompakt bir gösterim elde edilir. Kısıtı, yalnız sürekli hali vermesidir.
- En genel model, sürekli sistemlerde çıkışın Laplace uzayındaki karşılığı bölü girişin Laplace uzayındaki karşılığıdır. Laplace uzayı $s$ ile gösterilir ve $s$ bir karmaşık sayıdır.
- Ayrık sistemlerde Z uzayına geçilir.

> **Ek bilgi (derste anlatılmadı):** Bu oran genellikle transfer fonksiyonu diye anılır: sürekli sistemde $H(s) = Y(s)/X(s)$, ayrık sistemde $H(z) = Y(z)/X(z)$. Sürekli hal (frekans) cevabı sürekli sistemde $s = j\omega$ alınarak elde edilir.

Model elde edilince girişe karşılık çıkış matematiksel olarak hesaplanabilir. Sistemler birbirine bağlanabilir; birinin çıkışı diğerinin girişi olabilir.

## 7. Sayısal Sistemler ve Dönüştürücüler

### 7.1 Sayısal sistem

Girişleri ve çıkışları ayrık değerler olan sisteme ayrık sistem denir; işlemler sürekli ise sistem sürekli sistemdir. Bilgisayar örneğinde klavye, fare ya da bir haberleşme aracından gelen girişler işlemcide işlenir, bellek birimleriyle etkileşilir. Örneğin klavyeden girilen sırasız bir dizi belleğe yazılır ve sıralanır. Çıkış ekran ya da bellekte saklanan değerler olabilir.

Bugünkü bilgisayarlar özel bir ayrık yapıya sahiptir: ikili (binary), yani iki durumlu çalışırlar. Lojik 0 elektriksel olarak 0 V, lojik 1 örneğin 5 V'a karşılık gelebilir. Eskiden rölelerle yapılmış mekanik işlem birimleri de vardı ve onlarda giriş-çıkışlar daha çok sürekli değerlerdi.

Slayttaki sinyal tanımı (ekrandan, 02:05:00):

- Sinyal, fiziksel bir büyüklükle temsil edilen bir bilgi değişkenidir.
- Sayısal sistemlerde değişken ayrık değerler alır.
- İki seviyeli, yani ikili değerler sayısal sistemlerde en yaygın olanıdır.
- İkili değerler soyut olarak 0 ve 1 rakamlarıyla, False (F) ve True (T), Low (L) ve High (H) ya da On ve Off sözcükleriyle gösterilir.
- İkili değerler, fiziksel büyüklüklerin değerleri ya da değer aralıklarıyla temsil edilir.

### 7.2 Dönüştürücüler

Fiziksel ortamdaki bir enerji tipi dönüştürücüyle elektriksel enerjiye çevrilir, sonra örneklenip nicemlenerek sayısal sinyal elde edilir. İşlemden sonra süreç ters yönde yürütülür. Dönüştürücü örnekleri:

- Motor: elektriksel enerjiyi açısal hıza (dönme hareketine) çevirir.
- Sıcaklık sensörü: giriş dönüştürücüsüdür.
- Hoparlör: elektriksel işareti basınç dalgasına çevirir.
- Mikrofon: basınç dalgasını elektriksel sürekli işarete çevirir.

Bu ders için önemli olan, sonucun elektriksel olmasıdır; akım ya da gerilim fark etmez. Sayısal sistemde çalışılacaksa bu işaret daha sonra uygun biçimde ayrıklaştırılır.

## 8. Analog, Ayrık ve Sayısal Sinyaller

### 8.1 Dört sinyal tipi

Hoca "Analogue signal" başlıklı slayta dört grafik çizdi; hepsinde dikey eksen genlik (G), yatay eksen zamandır (ekrandan, 02:15:00). Genlik, sinyalin büyüklüğüdür: kaç volt, kaç amper, kaç paskal olduğu gibi. Grafiklerde yatay kesikli çizgiler sinyalin yalnız belirli genlik seviyelerini alabildiğini, aralıklı dikey çubuklar ise yalnız belirli zamanlarda değer alabildiğini gösterir.

| Grafik | Zaman | Genlik | Adı |
|---|---|---|---|
| 1 (sol üst, düzensiz sürekli eğri) | sürekli | sürekli | Analog (sürekli) sinyal |
| 2 (sağ üst, basamaklı eğri) | sürekli | ayrık | Zamanda sürekli, genlikte ayrık |
| 3 (sol alt, dikey çubuklar) | ayrık | sürekli | Ayrık zamanlı sinyal |
| 4 (sağ alt, seviyelere oturan çubuklar) | ayrık | ayrık | Sayısal (ayrık, discrete) sinyal |

Analog bir sinyal herhangi bir $t$ anında değere sahip olmalıdır: $t=1$ ve $t=2$ yanında $t=1.5$, $t=1.25$, $t=1.125$ anlarında da. Ayrıca sonsuz küçük aralıklardaki her genlik değerini alabilmelidir. Bu iki şart birlikte sağlanıyorsa sinyal sürekli işarettir (continuous signal).

İkinci sinyalde genlikler ayrıktır; her genlik seviyesine bir kod verilebilirmiş gibi görünür. Ama zaman çözünürlüğü sonsuzdur; sonsuz sayıda değeri saklayacak bellek yoktur. Bu yüzden bu da sayısal sistemde saklanamaz.

Üçüncü sinyal ayrık zamanlıdır: örnekleme frekansına ya da periyoduna bağlı olarak belirli aralıklarla orijinal sinyalden örnek alınmıştır. Ama genlik herhangi bir değeri alabildiği için bu da kayıpsız saklanamaz.

Dördüncü sinyal hem zamanda hem genlikte ayrıktır. Gerçek ayrık (sayısal) işaret budur. Her genlik seviyesine bir kod verilebilir ve sonlu sayıda örnek olduğu için sınırlı bellekte saklanabilir. Sayısal sistemlerde saklanan sinyaller mutlaka bu biçimde ayrıklaştırılmıştır.

### 8.2 Gösterim

- Sürekli (analog) işaretler normal parantezle yazılır: $x(t) = f(t)$.
- Ayrık işaretler köşeli parantezle ve örnek indisi $n$ ile yazılır: $x[n]$.

Slayttaki gösterim (ekrandan, 02:20:00): sürekli (analog) sinyal $x(t) = f(t)$, analog-sayısal dönüşümle ayrık sinyal $x[n] = x[1], x[2], x[3], \dots$ biçimine geçer.

### 8.3 Sayısallaştırma örneği

Slayttaki örnekte (ekrandan, 02:20:00) 0-10 saniye arasında, 0 ile 10 arasında değişen sürekli bir $x(t)$ vardır. Sinyal birer saniye aralıklarla örneklenir (zamanda ayrıklaştırma). Bu tek başına ayrık zamanlı bir işaret verir; sayısal olması için genlik de ayrıklaştırılmalıdır. Burada genlik birer birimlik (örneğin birer voltluk) seviyelere yuvarlanır.

Örneğin $t=2$ anındaki ölçüm 2,7'dir. Bu bir seviyeye tam denk gelmez, ama en yakın seviye 3'tür; bu nedenle 3 ile kodlanır. Hoca bunu 3 bitle 011 olarak gösterdi. Karede okunan değerler:

| $t$ | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 |
|---|---|---|---|---|---|---|---|---|---|---|
| $x[n]$ | 0 | 2 | 3 | 2 | 1 | 0 | 1 | 2 | 5 | 8 |

> **Ders sonrası not:** Hoca 3 değerini 3 bitle 011 diye kodladı. 0-10 aralığında birer birimlik 11 seviye kullanılıyorsa $\lceil \log_2 11 \rceil = 4$ bit gerekir ve 3 değeri büyük olasılıkla 0011 olarak kodlanmalıdır.

Süreç: zamanda örnekleme, genlikte nicemleme, kodlama. Ayrık işaret, uçlarında nokta bulunan dikey çubuklarla çizilir. Uçtaki nokta, bunun sürekli zamanda tanımlı impuls fonksiyonundan farklı olduğunu gösterir. Ayrık işaret $n$ indisine göre çizilir.

Hoca ayrıca 8 bitlik bir örnek verdi: 0-10 aralığı 8 bitle ifade edilecekse $2^8 = 256$ seviye kullanılır ve aralık 256'ya bölünür; her ölçüm en yakın seviyeye yuvarlanır.

Analogdan sayısala geçişte kayıp olabilir: örnekleme anlarıyla ilgili hatalar ve genliği ayrıklaştırırken oluşan hatalar. Bu yüzden iki yönlü dönüşüm her zaman birebir olmayabilir.

## 9. Analog-Sayısal Dönüşüm (ADC)

### 9.1 Dört adım

Slayttaki tanım (ekrandan, 02:25:00):

1. Filtreleme (Filtering)
2. Örnekleme (Sampling)
3. Nicemleme (Quantization)
4. İkili kodlama (Binary encoding)

Slayttaki açıklamalar: Örneklemeden önce sinyal, en yüksek frekansını sınırlamak için filtrelenmelidir, çünkü bu frekans örnekleme hızını etkiler. Filtreleme sinyali bozmamalıdır; yani sinyalin şeklini etkileyen yüksek frekans bileşenlerini kaldırmalıdır.

### 9.2 Filtreleme neden gerekli?

Hoca konuyu henüz görülmemiş araçlarla hızlıca sezdirdi (ekrandan, 02:30:00). Bir sinyal frekans boyutuna geçirildiğinde belirli bir spektrum görülür. Belirli aralıklarla örnekleme, frekans uzayında belirli aralıklarla yerleşmiş impulslara karşılık gelir. Örnekleme, sinyalin bu impulslarla çarpılmasıdır ve sonuçta sinyalin spektrumu her impulsun merkezine kopyalanır.

Kopyaların kuyrukları üst üste binerse örtüşme (aliasing) oluşur: sinyal orijinal frekanslarından farklı algılanır ve bozulur. Örnekleme frekansı sabitse ve değiştirilemiyorsa sinyal önce bir filtreden geçirilir. Bant sınırlayıcı filtreden geçen sinyal aynı impuls dizisiyle örneklendiğinde kopyalar artık üst üste binmez. Bu nedenle ADC'nin başında sinyali bant sınırlayan bir filtre bulunur.

Sonraki adımlar: sinyalin belirli aralıklarla genlik değerlerini almak (ayrık zamanlı işaret), sonra genliği nicemlemek. Nicemleme, eşit ya da farklı aralıklarla ayrık seviyeler belirleyip her örneği en yakın seviyeye atamaktır. Son adım ikili kodlamadır.

### 9.3 Kodlama üzerine

İkili kodlama, eşit uzunluklu kodlarla yapılabilir. Ama bilgi teorisi açısından başka bir yaklaşım da vardır: Bazı genlik değerleriyle karşılaşma olasılığı yüksek, bazılarıyla düşükse, hepsine eşit uzunlukta kod vermek verimli olmayabilir. Seyrek görülen genliklere daha uzun, sık görülenlere daha kısa kodlar verilerek veri verimliliği sağlanabilir. Kodlama teknikleri sayısal haberleşmenin çalışma alanlarından biridir.

Slayttaki blok diyagramda (karede görülmedi) her aşamanın çıkışı gösteriliyordu. PAM (darbe genlik modülasyonu) adı, herhangi bir ayrık zaman anındaki genlik örneğine karşılık gelen çıkış işaretidir. Ardından nicemleme ve kodlama adımları gelir.

## 10. Örnekleme ve Nyquist Ölçütü

### 10.1 Örnekleme yöntemleri

Örnekleme bir örnekleme periyoduna $T_s$ (sampling period) ya da örnekleme frekansına bağlıdır. Örnekleme frekansı periyodun çarpmaya göre tersidir:

$$f_s = \frac{1}{T_s}$$

Üç yöntem vardır:

- **İdeal (impuls) örnekleme:** Her $T_s$ adımında analog sinyalden anlık genlik alınır. Sayısal bir sistemde işlemler anlık yapılamayabileceği için pratikte her zaman mümkün değildir.
- **Doğal örnekleme (natural sampling):** Her örnekleme aralığında sinyalin zarfı izlenir. Aralıktaki en büyük ve en küçük değerler ya da ortalamaları dikkate alınabilir. Düz tepeli örneklemede kaybolan yükselme ve alçalma bilgisi kabaca korunur.
- **Düz tepeli tut-örnekle (flat-top sample and hold):** Örnekleme tetiklemesi geldiğinde işaretin o anki değeri belirli bir süre tutulur. Bu, nicemleme ve kodlama için zaman kazandırır. Bu sürede değer değişmediği için pratik bir karşılığı vardır.

### 10.2 Farklı örnekleme hızlarında sinüsün geri elde edilmesi

Slayttaki üç durum (ekrandan, 02:35:00):

| Durum | Örnekleme frekansı | Sonuç |
|---|---|---|
| a. Nyquist hızında örnekleme | $f_s = 2f$ | Her tepe ve çukurdan bir örnek alınır; örnekler birleştirildiğinde aynı frekansta üçgen benzeri bir dalga elde edilir. |
| b. Aşırı örnekleme | $f_s = 4f$ | Tepe, çukur ve sıfır geçişlerinden örnek alınır; sinyal daha ayrıntılı temsil edilir. |
| c. Düşük örnekleme | $f_s = f$ | Örnekler çok seyrektir; birleştirilen dalga orijinalden çok farklı, daha düşük frekanslı görünür. |

Hoca $f_s = f$ durumunda elde edilen sayısal değerin orijinal sinyalin yarı frekansında görüldüğünü ve bilgi kaybı olduğunu söyledi. $f_s = 2f$ ile örnekleme yapıldığında ayrık işaret kabaca orijinal sinyalle aynı frekanstadır ve orijinal analog değere ilişkin bilginin geri elde edilmesi (recovery) mümkündür. Daha yüksek frekansta örneklenirse sinyal bozulmadan daha ayrıntılı sayısallaştırılır.

> **Ders sonrası not:** Hoca $f_s = f$ durumunda sonucun yarı frekansta göründüğünü söyledi. Tam olarak $f_s = f$ alındığında her örnek aynı fazdan alındığı için örnekler büyük olasılıkla sabit bir değer (sıfır frekans) verir; slayttaki çizim, örneklerin tam periyotla hizalanmadığı ($f_s$'nin $f$'den biraz farklı olduğu) bir durumu gösteriyor olabilir.

### 10.3 Nyquist ölçütü

Sınır şudur: analog işaret, en yüksek frekansının en az iki katı ile örneklenmelidir.

$$f_s \ge 2 f_{max}$$

Bu değere Nyquist örnekleme frekansı denir. Sinyali bozmadan geri dönüştürülebilir bilgi elde etmek için gereken en düşük örnekleme frekansını belirler. Hoca, örneklemenin sinyalin bir impuls dizisiyle çarpılması olduğu bilgisinden yola çıkarak bunun ileride açıklığa kavuşacağını söyledi.

> **Hocanın vurgusu:** Nyquist frekansı önemli bir konudur.

### 10.4 Kayıp kaynakları

1. Örnekleme yalnız belirli aralıklarla yapıldığı için sinyaldeki bazı ayrıntılar kaybolur.
2. Örnekleme anında genlik ölçülürken hata yapılabilir.
3. Nicemlemede orijinal genlik ile nicemlenmiş değer arasındaki fark hata yaratır.

### 10.5 Alçak geçiren ve bant geçiren sinyaller

DC bileşen ve ona yakın frekanslarda bileşenler içeren, sıfırdan belirli bir $f_{max}$'a kadar uzanan sinyale **alçak geçiren sinyal** (low pass signal) denir. Bunu örneklemek için $2f_{max}$ kullanılır; en az $2f_{max}$ ile örnekleme örtüşmesiz örnekleme sağlar.

**Bant geçiren sinyalde** (band pass) DC ve çok düşük frekanslar yoktur; bileşenler belirli bir frekanstan başlayıp $f_{max}$'a kadar uzanır. Burada Nyquist değeri için $2f_{max}$'tan farklı bir değer, $f_{max}$ ile $f_{min}$ arasındaki farka bağlı bir hesap kullanılır. Daha düşük frekanslarda örnekleme ile de sonuç elde edilebilir. Hoca bunun ilerleyen derslerde görüleceğini söyledi.

## 11. Nicemleme ve Kodlama

### 11.1 Nicemleme bölgeleri

Belirli bir genlik aralığı $L$ seviyeye bölünür. Bölge genişliği:

$$\Delta = \frac{V_{max} - V_{min}}{L}$$

Her bölgenin en iyi temsil noktası bölgenin tam ortasıdır.

Slayttaki örnek (ekrandan, 02:40:00):

- Genliği $V_{min} = -20$ V ile $V_{max} = +20$ V arasında değişen bir gerilim sinyali vardır.
- $L = 8$ nicemleme seviyesi kullanılacaktır.
- Bölge genişliği: $\Delta = (20 - (-20))/8 = 5$.
- Sekiz bölge: $-20$ ile $-15$, $-15$ ile $-10$, $-10$ ile $-5$, $-5$ ile $0$, $0$ ile $+5$, $+5$ ile $+10$, $+10$ ile $+15$, $+15$ ile $+20$.
- Orta noktalar: $-17.5$, $-12.5$, $-7.5$, $-2.5$, $2.5$, $7.5$, $12.5$, $17.5$.

Sekiz seviyeyi ikili kodlamak için $\log_2 8 = 3$ bit gerekir. On seviye kullanılsaydı 4 bit gerekirdi; ama 4 bitle 16 seviye kodlanabildiğinden 6 kod kullanılmadan kalırdı.

### 11.2 Nicemleme örneği

Hoca bir sonraki slaytta, örneklenmiş bir sinyalin her örneği için tablo halinde normalize genlik, nicemlenmiş değer, seviye numarası, nicemleme hatası ve kodu gösterdi. <!-- BELİRSİZ: Tablonun tamamı karede görülmedi; aşağıdaki tek satır altyazıdan kurulup python ile hesaplandı. -->

Altyazıdan kurulan satır (ara adımlar eklendi):

- Örnek değeri: $-6.1$ V. Hoca "6.1" dedi, ama atandığı seviyenin $-7.5$ olduğunu söyledi; bu nedenle değer negatiftir.
- Normalize genlik: $-6.1 / 5 = -1.22$.
- En yakın orta nokta: $-7.5$ V (bölge $-10$ ile $-5$). Normalize nicemlenmiş değer: $-7.5/5 = -1.50$.
- Seviye numarası: alttan sayınca $-17.5 \to 0$, $-12.5 \to 1$, $-7.5 \to 2$. Yani seviye 2.
- Kod: 8 seviye 3 bitle kodlanır; seviye 0 $\to$ 000, seviye 7 $\to$ 111. Seviye 2 $\to$ 010.
- Normalize nicemleme hatası: $-1.50 - (-1.22) = -0.28$.

> **Ders sonrası not:** Altyazıda hatanın 0,38 olduğu söyleniyor (02:42:47). $1.50$ ile $1.22$ arasındaki fark $0.28$'dir; hoca büyük olasılıkla tablodaki başka bir satırı okudu ya da altyazı rakamı yanlış yazdı.

Yani gerçekte $-6.1$ olan bir değer $-7.5$ olarak ifade edilir. Çözünürlük 5 V olduğundan 5 V'tan küçük farklar ayırt edilemez; hata 5'e bölünerek normalize ifade edilir.

**Soru:** Normalize değer 1,22 neden 1'e değil de 1,5'e yuvarlandı? **Cevap:** Nicemleme seviyeleri bölge sınırları değil, her bölgenin tam ortasıdır. Normalize ölçekte orta noktalar $\pm 0.5$, $\pm 1.5$, $\pm 2.5$, $\pm 3.5$'tir; 1,22'ye en yakın olan 1,5'tir.

### 11.3 Nicemleme hatası

Slayttaki noktalar (ekrandan, 02:45:00):

- Bir sinyal nicemlendiğinde bir hata oluşur; kodlanmış sinyal gerçek genliğin yaklaşık değeridir.
- Gerçek değer ile kodlanmış değer (orta nokta) arasındaki farka nicemleme hatası denir.
- Bölge sayısı arttıkça $\Delta$ küçülür ve hata azalır.
- Ama bölge sayısı arttıkça örnekleri kodlamak için daha çok bit gerekir; veri hızı (bit rate) artar.

### 11.4 ADC çözünürlüğü

Hocanın örneği: 12 bitlik bir ADC yalnız en düşük anlamlı bitte hata yapabiliyor (1 yerine 0 ya da 0 yerine 1). Analog aralık 0-10 V'tur. Bir bitlik hatanın analog karşılığı:

$$\frac{10\ \text{V}}{2^{12}} = \frac{10}{4096} \approx 0.0024\ \text{V}$$

Bu değer ADC'nin çözünürlüğüdür: dijital çıkışta en az bir bitlik değişim olması için analog değerin en az ne kadar değişmesi gerektiğini gösterir. Örneğin giriş 0 V'tan 0,0024 V'a çıktığında dijital çıkış 0'dan 1'e geçer.

### 11.5 Sayısal-analog dönüşüm (DAC)

ADC adımlarının özeti: örtüşmeyi önlemek için bant sınırlayıcı filtre, belirli bir örnekleme frekansıyla örnekleme (nicemleme ve kodlama için zaman kazanmak amacıyla flat-top ya da natural yöntemler), belirlenen bölgelere göre nicemleme ve her seviyeye bir kod verilmesi.

DAC'ta ise elimizdeki sayısal değerin analog karşılığı devre elemanlarıyla oluşturulur ve bir sonraki örneğe kadar aynı değer tutulur. DAC çıkışındaki basamaklı görüntü buradan gelir. Hoca bunun ayrıntısına ileride bakılacağını söyledi.

## 12. Sayısal Verinin Gösterimi

### 12.1 Bit, nibble, byte, word

Slayttaki tanımlar (ekrandan, 02:50:00):

- Bit: en küçük sayısal bilgi, ikili 1 ya da 0 (binary digit).
- Nibble: 4 bit.
- Byte: 8 bit, 2 nibble.
- Word: 16 bit, 2 byte, 4 nibble.
- Bazı terimler: tamsayı, işaretli tamsayı, uzun tamsayı, ikiye tümleyen, onaltılık, sekizlik, kayan nokta.

### 12.2 İkiye tümleyen

Bugünkü bilgisayarlarda işaretli sayılar ikiye tümleyen ile gösterilir. En yüksek anlamlı bit sayının işaretini verir:

- En yüksek anlamlı bit 0 ise sayı pozitiftir ve değeri kalan bitlerin değeridir.
- En yüksek anlamlı bit 1 ise sayı negatiftir; değeri, saklanan dizinin ikiye tümleyeninin negatifidir.

İkiye tümleyen alınırken önce bire tümleyen alınır (1'ler 0, 0'lar 1 yapılır), sonra 1 eklenir.

**Örnek:** 8 bit ikiye tümleyende 11111111 dizisi kaçtır?

- En yüksek bit 1, yani sayı negatiftir.
- Bire tümleyen: 00000000.
- 1 ekle: 00000001, yani büyüklük 1.
- Sonuç: $-1$.

### 12.3 Kayan nokta

Kayan noktalı sayı 32 bitle ifade edilirse tek duyarlıklı (single precision), 64 bitle ifade edilirse çift duyarlıklı (double precision) olur. C dilinde `float` değişken 32 bitlik, `double` değişken 64 bitlik duyarlıktadır.

### 12.4 Birimler

Frekansın birimi Hertz'tir (Hz, $1/\text{s}$): bir sinyalin ya da olayın saniyede kaç kez tekrarlandığı. Frekans birimleri metrik katlarla ilerler: 1 MHz $= 10^6$ Hz, 1 GHz $= 10^9$ Hz.

Bellek birimleri ise ikinin kuvvetleriyle ilerler:

| Birim | Byte |
|---|---|
| 1 kilobyte | $2^{10} = 1024$ |
| 1 megabyte | $2^{20} = 1\,048\,576$ |
| 1 gigabyte | $2^{30} = 1\,073\,741\,824$ |

Birimler arası dönüşümde bu fark dikkate alınmalıdır.

### 12.5 Gerekli bit sayısı

Slayttaki tanım (ekrandan, 02:55:00): $M$ elemanı ikili kodla göstermek için gereken en az bit sayısı $n$ şu ilişkiyi sağlar:

$$2^n \ge M > 2^{(n-1)}$$

$$n = \lceil \log_2 M \rceil$$

Burada $\lceil x \rceil$ tavan fonksiyonudur, $x$'ten büyük ya da eşit en küçük tamsayıyı verir.

Slayttaki örnek: Ondalık rakamları ikili kodla göstermek için kaç bit gerekir? Slayta göre $n = \lceil \log_2 9 \rceil = 4$ bit. Hoca bunu "9 ayrı değer" diye anlattı: 3 bit yalnız 8 değer gösterebildiği için yetmez, 4 bit gerekir; 4 bit 16 değer gösterdiğinden 7 kod kullanılmaz.

> **Ders sonrası not:** Ondalık rakamlar 0-9 arası 10 değerdir; doğru hesap $\lceil \log_2 10 \rceil = 4$ bittir ve 6 kod boşta kalır. Slayttaki $\log_2 9$ ifadesi ve "9 değer" anlatımı da 4 bit sonucunu verir, ama boşta kalan kod sayısı 10 değer için 6'dır.

## Örnek Sorular

### Soru 1 (ekrandan, 02:15:00; derste sözlü, 02:12:36)

Dikey ekseni genlik, yatay ekseni zaman olan dört grafik veriliyor: (1) düzensiz sürekli bir eğri, (2) yalnız belirli genlik seviyelerini alan basamaklı bir eğri, (3) belirli zamanlarda değer alan dikey çubuklar, (4) hem belirli zamanlarda hem belirli genlik seviyelerinde değer alan çubuklar. Bunlardan hangisi gerçek bir analog sinyaldir? Diğerleri nedir?

> **Çözüm (derste verildi):** Analog sinyal 1'dir; hem zamanda hem genlikte süreklidir. 2 zamanda sürekli, genlikte ayrıktır. 3 ayrık zamanlı, genlikte sürekli bir işarettir. 4 hem zamanda hem genlikte ayrıktır ve gerçek sayısal (ayrık) işarettir. Yalnız 4 sınırlı bellekte kayıpsız saklanabilir.

### Soru 2 (derste sözlü, 01:28:11)

"YES" kelimesinin ses sinyali frekans domenine geçirilseydi kabaca nasıl görünürdü?

> **Çözüm (derste verildi):** Bir salınım değil, frekansa göre güç dağılımını gösteren bir zarf görülür. Sinyalde DC bileşen olmadığından gösterim sıfır frekanstan başlamaz. Düşük frekanslarda (sesli harf) yüksek güç, daha yüksek frekanslarda ("Y" ve "S" sesleri) düşük güç vardır ve belirli bir frekansın üstünde bileşen yoktur (bant sınırlı).

### Soru 3 (ekrandan, 01:35:00 ve 01:40:00; derste sözlü, 01:34:13 ve 01:36:45)

Genliği sabit, frekansı zamanla doğrusal artan ve yalnız belirli bir zaman aralığında var olan bir sinüzoidin (a) frekans gösterimi, (b) zaman-frekans gösterimi kabaca nasıldır?

> **Çözüm (derste verildi):** (a) En düşük ve en yüksek frekans arasında yaklaşık sabit genlikli bir bant; hangi frekansın ne zaman olduğu bilgisi yoktur. (b) Zaman ekseninde sinyalin var olduğu aralıkla sınırlı, frekansı zamanla doğrusal artan bir çizgi.

### Soru 4 (ekrandan, 02:40:00; derste sözlü, 02:39:50 ve 02:41:42)

$-20$ V ile $+20$ V arasında değişen bir sinyal $L = 8$ seviyeyle nicemleniyor. Bölge genişliğini, orta noktaları ve $-6.1$ V'luk bir örneğin seviye numarasını, kodunu ve normalize nicemleme hatasını bulun.

> **Çözüm (derste kısmen verildi, python ile doğrulandı):** $\Delta = 40/8 = 5$ V. Orta noktalar $-17.5, -12.5, -7.5, -2.5, 2.5, 7.5, 12.5, 17.5$. $-6.1$ V'a en yakın orta nokta $-7.5$ V, seviye 2, kod 010. Normalize değer $-1.22$, normalize nicemlenmiş değer $-1.50$, normalize hata $-0.28$.

### Soru 5 (derste sözlü, 02:45:27)

12 bitlik, 0-10 V aralığında çalışan bir ADC yalnız en düşük anlamlı bitte hata yapabiliyor. Bir bitlik hatanın analog karşılığı (ADC çözünürlüğü) nedir?

> **Çözüm (derste verildi):** $10/2^{12} = 10/4096 \approx 0.0024$ V.

### Soru 6 (derste sözlü, 02:40:37)

8 nicemleme seviyesini ve 10 nicemleme seviyesini kodlamak için kaç bit gerekir?

> **Çözüm (derste verildi):** 8 seviye için $\log_2 8 = 3$ bit. 10 seviye için $\lceil \log_2 10 \rceil = 4$ bit; 16 koddan 6'sı kullanılmaz.

### Soru 7 (derste sözlü, 02:51:13)

8 bit ikiye tümleyen gösteriminde 11111111 dizisinin ondalık değeri nedir?

> **Çözüm (derste verildi):** En yüksek bit 1, sayı negatif. Bire tümleyen 00000000, 1 eklenince 00000001. Değer $-1$.

### Soru 8 (ekrandan, 02:55:00; derste sözlü, 02:54:57)

9 farklı değeri ikili kodlamak için kaç bit gerekir? Kaç kod kullanılmadan kalır?

> **Çözüm (derste verildi):** $\lceil \log_2 9 \rceil = 4$ bit; 3 bit yalnız 8 değer gösterir. 4 bitle 16 kod olduğundan $16 - 9 = 7$ kod kullanılmaz.

## Dersin Toparlaması

Bu ilk derste dersin konu haritası çıkarıldı: sinyal ve sistem kavramları, sinüzoidler ve spektrum, örnekleme, LTI sistemler, Fourier serisi ve dönüşümü (sürekli hal), Laplace ve Z dönüşümü (geçici hal dahil). Sinyal ve sistem kavramları RC devresi, uydu görüntüsü ve "YES" ses sinyali üzerinden somutlaştırıldı. Zaman ve frekans gösterimlerinin farklı bilgiler taşıdığı, frekans gösteriminin bir dalga şekli değil bir güç dağılımı olduğu, zaman-frekans gösteriminin ikisini birleştirdiği vurgulandı. Sistem bir giriş-süreç-çıkış-geri besleme modeliyle tanımlandı; açık ve kapalı çevrim ayrımı konveyör bant ve hız sabitleyici örnekleriyle anlatıldı.

Dersin ikinci yarısı analog-sayısal dönüşüme ayrıldı. Analog sinyalin zamanda ve genlikte sürekli, sayısal sinyalin her ikisinde de ayrık olduğu; ADC'nin filtreleme, örnekleme, nicemleme ve kodlama adımlarından oluştuğu; örtüşmeyi önlemek için örneklemeden önce bant sınırlama ve $f_s \ge 2f_{max}$ ölçütü gerektiği görüldü. Nicemleme bölgeleri, nicemleme hatası ve ADC çözünürlüğü sayısal örneklerle hesaplandı, ardından bit, byte, ikiye tümleyen, kayan nokta ve gerekli bit sayısı hatırlatıldı. Örnekleme, örtüşme ve bant geçiren sinyallerin örneklenmesi sonraki derslerde ayrıntılı ele alınacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
