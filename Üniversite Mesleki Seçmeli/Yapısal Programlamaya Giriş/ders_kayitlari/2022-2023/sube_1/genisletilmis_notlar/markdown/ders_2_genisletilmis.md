# Ders 2 Genişletilmiş Notu: Algoritma Nedir, İyi Algoritma Nedir

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Algoritma kavramı ve günlük hayattaki algoritmalar
- 2. Algoritmalar ve makineler
- 3. Akış diyagramı hatırlatması: for ve while
- 4. Dersin amacı: problemi iyi çözmek
- 5. "Bir algoritma diğerinden daha ...?"
- 6. Kriterler arasındaki ödünleşim
- 7. Ödünleşim örnekleri
- 8. Paralelleştirilebilirlik
- 9. Algoritma geliştirme süreci ve öğrenilmesi
- 10. ChatGPT ve yazılımın geleceği
- 11. Gauss'un toplama hikâyesi
- 12. Daha iyi algoritmanın etkisi: arama motorları
- Örnek Sorular

## 1. Algoritma kavramı ve günlük hayattaki algoritmalar

Ders, algoritma kavramının hatırlanmasıyla başladı. Bir öğrencinin cevabıyla tanım şöyle kuruldu: algoritma, bir problemi çözmek için gerçekleştirilen işlem adımlarıdır. Elimizde bir problem ya da yapılması gereken bir iş vardır; bu işi yapmak için gereken adımlar ve bu adımların birbirleriyle ilişkileri algoritmayı oluşturur. Tanımda bilgisayarla ilgili hiçbir şey geçmez. Bu nedenle algoritma bilgisayara özgü bir kavram değildir.

Hoca öğrencilerden günlük hayattan, bilgisayarla ilgisi olmayan algoritma örnekleri istedi. Gelen örnekler şunlardı:

- Yemek yapmak (yemek tarifi).
- Belirli aşamalardan geçerek hesaplanan matematik, fizik ve kimya formülleri. Hoca, formülün kendisinin tam olarak algoritma sayılmayacağını, ama "önce şunu bul, sonra karesini al, sonra şuna böl" biçiminde adım adım yorumlanırsa algoritma gibi düşünülebileceğini söyledi.
- Şehirde toplu taşımayla aktarma yaparak bir yerden bir yere gitmek: önce şu hatta bin, sonra şuraya geç.
- Araba kullanmak: kırmızı ışıkta dur, sarıda bekle, hız yüksekse yavaşla.
- Arabayı çalıştırmak: önce debriyaja bas, sonra çalıştır. Hoca, birçok makineyi kullanmanın belli bir yöntemi olduğunu ve bunların bu anlamda algoritma olduğunu ekledi.
- Patlayan bir lastiği değiştirmek.

### 1.1 Teşhis ve tedavi süreçleri

Hoca ardından şunu sordu: bir doktorun hastaya teşhis koyma süreci bir algoritma mıdır? Öğrencilerin cevabı evetti. Doktor belirli bir sırayı takip eder: hastanın şikâyetini dinler, sırt ve göğüs dinleme gibi muayeneleri yapar, hastalığı önce dışarıdan anlamaya çalışır, gerekirse kan tahliline gider. Adımların sırası bozulursa doğru sonuca ulaşılamayabilir.

Hoca, salgın döneminde sağlık yetkililerinin zaman zaman "tedavi algoritmasını güncelledik" dediğini hatırlattı. Teşhis süreci de tedavi süreci de birer algoritmadır. Bu tür algoritmalar, özellikle salgın gibi dönemlerde herkesin aynı işi aynı biçimde yapabilmesi için hazırlanıp yayımlanır.

### 1.2 Algoritmayı yazılı hale getirmenin faydası

**Soru:** Bir şeyi algoritma olarak ifade etmenin, insanların önüne koymanın avantajı nedir? Neden bir tedavi algoritması yayımlanır?

**Cevap:** Öğrencilerden iki cevap geldi. Birincisi, kurumlar salgın sırasında bir vaka çıktığında ne yapılacağını adım adım tanımlayan prosedürler uyguladı; bu prosedürler işleyişi düzenlemeye, yani idari olarak yönetmeye yarar. İkincisi, soruna göre doğru yaklaşımı seçip çözüme daha kısa sürede ulaşmayı sağlar. Hoca bunları şöyle toparladı: açık açık, adım adım yazılmış bir süreci takip etmek çok daha kolaydır; ne yapacağından tam emin olmayan biri için de bir güvence sağlar.

Hoca bir de şunu ekledi: doktorlar ya da şoförler işlerini yaparken farkında oldukları ya da olmadıkları algoritmalar kullanırlar. Bu algoritmalar kâğıtta yazılı olabilir ya da zamanla öğrenilip akılda yer etmiş olabilir. İnsanların "şu şöyleyse şöyledir" biçimindeki yargıları da aslında kabaca bir `if`'tir; bir çıkarım yapılır, doğru ya da yanlış olması ayrı bir konudur.

## 2. Algoritmalar ve makineler

Algoritmaları en iyi takip edebilen sistemler insanlar değildir. Algoritmaya sadık kalma anlamında insanlardan çok daha başarılı sistemler vardır: makineler.

**Soru:** Yaptığınız iş tamamen belli algoritmalarla yürütülüyorsa, o işin makinelerce kopyalanması, sizin yerinize makinelerin geçmesi kolay olabilir mi?

**Cevap:** Bir öğrenci, iş yeterince iyi tarif edilebilirse makineye yaptırmanın kolay olacağını söyledi. Hoca da algoritma belliyse o işi makinelere yaptırmanın mümkün olduğunu söyledi ve konuya dersin ilerleyen kısmında döneceğini belirtti.

## 3. Akış diyagramı hatırlatması: for ve while

Hoca, önceki dönemde akış diyagramlarında kullanılan işaretleri hatırlatmak için çevrim içi beyaz tahtaya basit bir akış diyagramı çizdi (ekrandan, 00:30:00):

```text
Start
  |
[ döngü: i <- 1 ; sınır 10 ; artış 1 ] <-------------+
  |                        |                          |
  | (döngü bitince)        v                          |
  v                    [ çıktı: i ] ---> [ döngü sonu ]
Stop
```

**Soru:** Bu algoritma ne yapıyor?

**Cevap:** 1'den 10'a kadar sayıları ekrana yazıyor. $i$ birden başlar, ekrana yazılır, döngünün başına dönülür, $i$ artırılır, çıkılıp çıkılmayacağı kontrol edilir. Çıkılmayacaksa tekrar içeri girilir; her turda $i$ ekrana yazılır.

Bu algoritmada sınır bellidir: işlemin 10 kez yapılacağı önceden bilinir. Hoca, günlük hayattaki ifadeleri döngü yapılarıyla eşleştirdi (ekrandan, 00:30:00):

| Günlük ifade | Karşılık gelen yapı | Neden |
|---|---|---|
| 10 dakika ısıt | `for` | Tekrar sayısı (süre) önceden belli |
| Pembeleşinceye kadar ısıt | `while` | Şartın ne zaman sağlanacağı önceden belli değil |
| 100 m git | `for` | Adım sayısı belli |
| X'i görene kadar git | `while` | Hedef görülünce biter |

**Soru:** Neden hem `for`'a hem `while`'a ihtiyacımız var? `while` bize ne sağlar?

**Cevap:** Adım sayısı belli olmayan durumlarda kullanılır. Soğanı pembeleşinceye kadar ısıtmak istediğimizde asıl amaç pembeleşmesidir; 10 dakika soğanın türüne göre yetebilir ya da yetmeyebilir. Belli bir şart sağlanana kadar bir işi sürdürmek gerektiğinde ve o şartın ne zaman sağlanacağı önceden kestirilemediğinde `while` kullanılır. Yol tarifinde "camiye kadar yürü" gibi bir hedef belirten ifade de `while`'a karşılık gelir.

## 4. Dersin amacı: problemi iyi çözmek

Hoca dersin temel amacını şöyle tanımladı: bu dersin amacı algoritma geliştirmek değildir, çünkü algoritma zaten geliştiriliyor. Bu dersin amacı iyi algoritma geliştirmektir; yani problemi çözen değil, o problemi iyi, daha iyi çözen bir algoritma geliştirmektir.

> **Hocanın vurgusu:** Bir mühendis olarak bir problemi çözmüş olmanız genelde yeterli olmaz; iyi çözmüş olmanız gerekir.

Bunu göstermek için hoca, 1'den 10'a kadar sayıları ekrana yazdırma işini iki farklı biçimde çözdü. Birincisi yukarıdaki döngülü akış diyagramıdır. İkincisi Start'tan sonra `1`, `2`, ... diye her sayıyı ayrı bir çıktı kutusuyla art arda yazdıran bir akış diyagramıdır. <!-- BELİRSİZ: ikinci akış diyagramı 00:31:41 civarında çizildi; 5 dakikalık karelerde görünmüyor, yapı altyazıdan aktarıldı. -->

**Soru:** Bu iki algoritma aynı şeyi mi yapar? Hangisi tercih edilmeli?

**Cevap:** Çıktı olarak aynı şeyi yaparlar; ikisi de çalıştırıldığında dışarıdan aynı sonuç görülür, ama içleri farklıdır. Tercih edilmesi gereken üstteki döngülü çözümdür. Bir öğrencinin açıklamasıyla: alttaki çözüm genelleştirilebilir değildir. Bir sonraki sefer 15'e kadar yazdırmak istendiğinde altta beş yeni yazdırma adımı eklemek gerekir; üstte ise yalnız 10 yerine 15 yazmak yeter. Hoca, üstteki kodun daha adaptif olduğunu, farklı durumlara daha az emekle uyum sağladığını söyledi. Sınır 1000 olsa alttaki çözüm hiç iyi bir çözüm olmaz.

Hoca, öğrencilerin şimdiye kadar problem çözmeyi öğrendiğini, bu derste ise daha iyi çözümün nasıl geliştirileceğine odaklanılacağını söyledi. Ders boyunca birçok farklı problem türü, birçok farklı çözüm ve bu çözümlerin iyi ve kötü tarafları görülecek.

## 5. "Bir algoritma diğerinden daha ...?"

"Daha iyi" ifadesinin içini doldurmak için hoca tahtaya "Bir algoritma başka bir algoritmadan daha ...?" yazdı ve öğrencilerden sıfat istedi (ekrandan, 00:35:00). Toplanan liste şuydu (ekrandan, 00:45:00):

- Hızlı
- Bellek tasarruflu
- Anlaşılabilir
- Adaptif
- Doğru, duyarlı
- Kullanıcı dostu
- Tutarlı

### 5.1 Hız ve bellek

"Verimli" cevabı hocaya göre fazla soyuttu; daha somut cevaplar istendi. Hızlı olmak somut bir ölçüttür. "Az kaynak kullanmak" denince kaynağın ne olduğu soruldu ve bellek tasarrufu listeye eklendi. "Daha az işlem yapmak" da aslında daha hızlı olmak demektir: problem daha az sayıda işlemle çözülüyorsa algoritma daha hızlıdır.

### 5.2 Anlaşılabilirlik ve kullanıcı dostu olmak

Bir öğrenci algoritmanın daha anlaşılabilir olabileceğini söyledi. Bir başkası "kullanıcı dostu" önerdi. Hoca ikisini ayırdı: anlaşılabilirlik algoritmanın kendisinin anlaşılabilmesidir, yani başka bir programcı gördüğünde kolay okunabilmesidir (geliştiricinin gözü). Kullanıcı dostu olmak ise girdilerin kolay verilebilmesi ve çıktıların kullanıcı tarafından kolay anlaşılabilmesidir (kullanıcının gözü).

### 5.3 Adaptiflik

Bir öğrenci "uyumlu" dedi: sorun değiştiğinde algoritmanın ona kolayca adapte olabilmesi. Hoca bunu önce "modüler" diye adlandırmayı düşündü, sonra "adaptif" olarak yazdı: çalıştığı ortamdaki değişimlere daha kolay uyum sağlayabilen algoritma. Bazı durumlar için çalışmayan ya da yalnız tam sayı kabul edip karakter kabul etmeyen bir algoritmaya karşı daha az kısıtlı, daha kapsamlı bir algoritma önerisi de adaptiflik başlığı altında değerlendirildi; hocaya göre daha çok duruma uyum sağlayabilmek adaptif olmaktır.

### 5.4 Doğruluk, duyarlılık ve tutarlılık

"Daha doğru" cevabı tartışıldı. Bir öğrenci matematik işlemi örneğini verdi: örneğin $\pi$ sayısının daha fazla basamağını bulan algoritma daha kesindir, duyarlılığı daha yüksektir. Hoca bunu "doğru, duyarlı" olarak yazdı. Hava tahmini sistemleri de birbirlerine göre daha doğru, daha kesin tahmin üretebilir.

Çeviri programları örneğinde bir öğrenci "tutarlı" dedi: bir kelimenin üç anlamı varsa çeviride cümleye uyan anlamı seçmek. Hoca bu sıfatı da listeye ekledi.

## 6. Kriterler arasındaki ödünleşim

Hoca, bu sıfatlarla ilgili unutulmaması gereken bir nokta olduğunu söyledi: bu kriterler genelde birbiriyle ters ilişkilidir. Ders kapsamında en çok üzerinde durulacak olanlar hız ve bellektir, belki doğruluk da.

Bir algoritmayı hızlandırmak mümkündür, ama hızlandırırken büyük ihtimalle bellekten kaybedilir. Çok az bellek kullansın istenirse büyük ihtimalle hızdan kaybedilir. Tahminlerin hem çok hızlı üretilmesi hem çok az bellek kullanılması istenirse büyük ihtimalle doğruluktan ödün verilir. Bir taraftan kazanırken genelde diğer taraflardan kaybedilir.

Adaptif algoritmalar da buna örnektir: birçok duruma uyum sağladıkları için algoritmaları ister istemez daha kapsamlı ve karmaşık olur. Karmaşıklık yüzünden anlaşılabilirlikleri düşer. İçlerinde çok sayıda `if` bulunduğu için hızları da düşer.

Aynı anda birden fazla kriteri iyileştirmek de mümkündür ama bu nadirdir ve kolay değildir.

> **Hocanın vurgusu:** Bir kriteri sabit tutup diğerini iyileştirmek bile çok iyi bir şeydir; oldukça büyük katkı sağlar.

Hoca, dersin hız, bellek ve doğruluk gibi kavramlarla ilgileneceğini, ama ders içinde çok görülmeyecek kullanıcı dostu olmak gibi kriterlerin de günümüzde, belli uygulamalar için en az bunlar kadar kritik olduğunu belirtti.

### 6.1 Hız-bellek grafiği

Hoca ödünleşimi grafiklerle gösterdi (ekrandan, 00:50:00). Yatay eksende hız, dikey eksende bellek vardır. Bir algoritmanın ilk versiyonu (Algoritma 1) grafikte bir noktadır. Bu algoritma hızlandırılırsa, yani yatay eksende sağa gidilirse, yeni versiyon (Algoritma 2) büyük ihtimalle aynı yükseklikte kalmaz:

- Dikey eksen "kullanılan bellek" olarak alınırsa, hız arttıkça kullanılan bellek de artar; eğri yukarı doğru gider (tahtadaki kırmızı çizgi).
- Dikey eksen "bellek tasarrufu" olarak alınırsa, hız arttıkça tasarruf azalır; eğri aşağı doğru gider (tahtadaki yeşil çizgi).

Hız ve bellek yerine listedeki başka kriter ikilileri de konabilir.

İkinci grafikte ideal durum gösterildi: Algoritma 2'nin hızı Algoritma 1'den fazladır ama bellek kullanımı aynıdır (ekrandan, 00:50:00). Hoca bunun "süper bir şey" olduğunu ve çok sevileceğini söyledi. Genelde olan ise bir kriter iyileşirken diğerinin kötüleşmesidir.

### 6.2 Neden yine de uğraşıyoruz?

Bir şey iyileşirken başka bir şey kötüleşiyorsa toplam fayda açısından algoritmayı iyileştirmenin anlamı ne diye düşünülebilir. Hocanın cevabı: algoritmalar genel şeyler değildir, belirli bir uygulama için yapılırlar. Bir uygulama için bütün kriterler eşit derecede önemli değildir. Örneğin kullanıcılar API isteklerine bir milisaniyede cevap bekliyorsa algoritmanın çok hızlı olması gerekir. O zaman bellek kısmına takılmazsınız, belleğe yatırım yaparsınız; daha hızlı ama daha çok bellek kullanan algoritmalar geliştirir ve buna katlanırsınız. Bu, uygulamanın gereksinimiyle ve kullanıcıların, müşterilerin beklentisiyle ilgilidir. En kritik olan neyse ona odaklanılır. Hoca bunu temelde bir optimizasyon süreci olarak tanımladı: bir kriter ne kadar artırılırsa diğeri ne kadar azalacak.

## 7. Ödünleşim örnekleri

Aradan sonra hoca ödünleşime yeni örnekler verdi.

**Soru:** Bir sıkıştırma (zip) programı ne kadar çok sıkıştırırsa ne olur? (ekrandan, 01:05:00)

**Cevap:** Dosya daha az yer kaplar ama işlem daha yavaş gerçekleşir. Ne kadar büyük sıkıştırma oranı gerekiyorsa işlem o kadar uzun sürer.

**Soru:** Bilgisayara karşı satranç oynarken acemi, uzman, usta gibi seviyeler seçildiğinde, uzmanlık seviyesi arttıkça ne artar?

**Cevap:** Bilgisayarın hamle için aldığı zaman artar; daha çok işlem yapar.

Hoca bir öneri sistemi örneği de verdi. Bir çalışmada mevcut iyi bir öneri algoritmasından belirgin biçimde daha doğru sonuç veren yeni bir algoritma geliştirilmişti, ama çalışma süresine bakıldığında hocanın hatırladığına göre yaklaşık bin kat daha yavaştı. Video sitelerinde ya da dizi platformlarında izlemeye başladığınız anda önünüze yeni öneriler gelir; bu işin çok hızlı yapılması gerekir. Hoca, kullanıcının çok daha hoşuna gidecek öneriler üreten algoritmalar olduğundan emin olunabileceğini, ama bunların kullanılamadığını söyledi. Bir kullanıcı için öneri süresinin örneğin bir milisaniyenin altında olması gerekirken çok daha iyi algoritma bir saniye çalışıyorsa uygulanabilir olmaz; bu kadar bekletirseniz rakipleriniz sizi geçer. Bu yüzden ödünleşimler olmak zorundadır.

## 8. Paralelleştirilebilirlik

Hoca listeye önemli bir kriter daha ekledi: bir algoritma başka bir algoritmadan daha paralelleştirilebilir olabilir, yani paralel hesaplamaya daha uygun olabilir. Bu, algoritmanın işlemlerinin dağıtık biçimde yürütülebilmesi demektir. İşler farklı işlemcilere, grafik kartlarındaki GPU'lara ya da ağ üzerindeki farklı makinelere dağıtılabilir.

Hızı artırmanın iki temel yolu vardır:

- İşlemcilerin hızını artırmak; önbellek (cache) boyutlarını biraz artırmak da epey işe yarayabilir.
- Algoritmayı paralelleştirmek.

Hoca paralelleştirmenin önemini yapay zekâ üzerinden anlattı: son dönemde en büyük ilerlemelerin görüldüğü algoritmaların tamamına yakını yapay sinir ağlarına dayanır ve bu ağların eğitimi paralelleştirilebilir. Öğrenme algoritmaları paralelleştirilebilir süreçler içerdiği için çok büyük veriler dağıtık mimariler üzerinde hızla işlenebilir, bunlardan bilgi çıkarılabilir ya da cevap üretilebilir. Hocaya göre paralelleştirilebilirlik "daha hızlı" kriterinin bir alt kolu gibi düşünülebilir.

> **Ek bilgi (derste anlatılmadı):** Bir algoritmanın paralelleştirilebilmesi için işinin birbirine bağımlı olmayan parçalara bölünebilmesi gerekir. Örneğin büyük bir dizinin elemanlarını toplamak, dizinin parçalarını farklı işlemcilerde toplayıp sonra ara toplamları birleştirerek paralel yapılabilir. Her adımın bir önceki adımın sonucuna bağlı olduğu hesaplamalar ise büyük olasılıkla bu şekilde bölünemez.

## 9. Algoritma geliştirme süreci ve öğrenilmesi

Daha iyi algoritma geliştirmek yinelemeli (iteratif) bir süreçtir. Bir problem üzerinde belli bir süre uğraşınca aklınıza bir çözüm gelir; doğru ya da yanlış olabilir. Sonra bu çözümü iyileştirmeye çalışırsınız ve yeni bir algoritmaya geçersiniz; onu da iyileştirip bir sonrakine geçersiniz. Mükemmel bir algoritma en baştan ortaya çıkmaz; bu tek adımlı bir iş değildir.

**Soru:** Algoritma geliştirmek nasıl öğrenilir?

**Cevap:** Hocaya göre aslında çok az şey başkalarından öğrenilir; diğerleri ancak yardımcı olabilir. Kimse size algoritma geliştirmeyi öğretemez. Algoritma geliştirme, algoritma geliştirerek, yani bol bol problem çözerek öğrenilir. "Algoritma geliştirmenin bir algoritması yoktur" sözü de bunu anlatır.

> **Hocanın vurgusu:** Bol bol problem çözeceksiniz.

Dersin sonunda hoca, algoritma geliştirmenin temellerinde zorlanan öğrencilere code.org sitesindeki alıştırmaları önerdi. Bu alıştırmalar küçük çocuklar için hazırlanmış olsa da algoritmanın nasıl çalıştığı mantığını iyi verir; adım adım ilerler.

## 10. ChatGPT ve yazılımın geleceği

Hoca, algoritma geliştirme konusunda son aylarda ortaya çıkan ChatGPT'yi tartışmaya açtı. Doğal dille "iki sıralı diziyi birleştiren bir algoritma yaz" dendiğinde algoritmayı çıkarır; üç diziyi birleştireni de yazar. İkili arama (binary search) yapan kodu, bir metindeki kelimelerin frekanslarını bulan kodu, istenen özelliklerde bir web sitesinin kodunu yazabilir. Belli hataları olsa da hocaya göre büyük bir sıçramadır. Hoca öğrencilerden ChatGPT ile birkaç saat konuşup neleri yapabildiğini ve neleri yapamadığını incelemelerini istedi.

**Soru:** Bu tür programlar varken yazılımcılara, bilgisayar mühendislerine ne kadar ihtiyaç kalacak?

**Cevap:** Öğrencilerden farklı görüşler geldi. Biri, yalnız kod yazmaya odaklanan meslekler için daha tehlikeli olduğunu, bilgisayar mühendisliğinin donanım ve elektronik tarafı da olduğu için daha az etkileneceğini söyledi; hoca donanım geliştirmeyi de yapıp yapamayacağının denenmesi gerektiğini belirtti. Bir başkası ChatGPT'yi de insanların geliştirdiğini söyledi; hoca bunun doğru olduğunu ama bu tür sistemleri geliştirmek için bugünkü kadar çok mühendise ihtiyaç olmayabileceğini ekledi.

**Soru:** ChatGPT kendisinden daha iyi bir yapay zekâ geliştirebilir mi, insan yardımı olmadan kendini geliştirebilir mi?

**Cevap:** Hoca bu sorunun cevabını şu anda kimsenin tam bilmediğini söyledi. Birkaç ay önce sorulsa cevabının büyük olasılıkla hayır olacağını, ama ortada büyük bir sıçrama olduğu için bunun nereye kadar gideceğinin görüleceğini belirtti. Bu araçların insanların işine yarasın diye geliştirildiğini, kendini geliştiren bir sistemin istenip istenmeyeceğinin de ayrı bir tartışma olduğunu ekledi.

**Soru:** Böyle bir sistem geliştirilse insanlık için iyi olmaz mı?

**Cevap:** Hocaya göre teknoloji tek tarafı değil iki tarafı keskin bir bıçaktır. Nükleer enerji santrallerde enerji üretmek için de kullanılabilir, çok sayıda insanı öldürmek için de. Bu teknolojinin de çok iyi sonuçları da çok kötü sonuçları da olabilir.

Hocanın genel değerlendirmesi şöyleydi: bu araçlar işlerimizi büyük olasılıkla epey hızlandıracak. Excel muhasebecilerin işini korkunç derecede hızlandırdı; aynı anda birkaç müşteri yerine yüzlerce müşteriye bakabilir hale geldiler. Daha eskiye gidilirse, elle dokunan halılar otomatik dokuma tezgâhlarıyla çok daha hızlı üretilir oldu. Tamamen insanın yerini alma noktası ise şimdilik zor görünüyor.

> **Hocanın vurgusu:** Yaptığınız iş bir algoritmayla açık ve net biçimde tarif edilebiliyorsa, işinizi yaparken geliştirmiyor ve sürekli aynı şeyi tekrar ediyorsanız, işiniz tehlikededir; çünkü o işi bir makine gibi yapıyorsunuz demektir. Yazılım da bundan muaf değildir.

Hoca, yazılımcı sayısına olan ihtiyacın büyük olasılıkla azalacağını, buna karşılık yapılması beklenen işlerin artacağını; işini standart yapmayan, sürekli aynı şeyi tekrarlamayanların işlerinin bir süre daha güvende göründüğünü söyledi. Bir öğrencinin "ChatGPT'ye derdini en iyi anlatan iş bulur" yorumunu da güzel bir yorum olarak karşıladı. Bir öğrencinin ChatGPT'nin bir tatlı tarifini yazamadığını söylemesi üzerine, bunun büyük olasılıkla o konunun öğrenme verisinde az yer tutmasından kaynaklandığını, veri genişledikçe bunun önünde teknik bir engel olmadığını belirtti.

## 11. Gauss'un toplama hikâyesi

Hoca, algoritmalara dönmek için Carl Friedrich Gauss hakkında sıkça anlatılan bir hikâyeyi aktardı. Hikâyenin gerçek olup olmadığı önemli değildir; anlattığı şey önemlidir.

Gauss'un ilkokul öğretmeni sınıfı meşgul etmek için öğrencilerden 1'den 100'e kadar olan sayıları toplamalarını ister. Sayıları tek tek toplamak sıkıcı, ceza gibi bir iştir. Gauss "bunu daha iyi yapabilir miyim?" diye düşünür. Sayıları yan yana yazar: 1, 2, 3, 4, ..., 96, 97, 98, 99, 100. Sonra kritik bir şeyi fark eder: baştan ve sondan eşlenen sayıların toplamı hep aynıdır, çünkü biri bir artarken diğeri bir azalır (ekrandan, 01:30:00):

$$1 + 100 = 2 + 99 = 3 + 98 = \dots = 101$$

100 sayıdan böyle 50 çift oluşur. Dolayısıyla toplam:

$$101 \times 50 = 5050$$

Genel formül olarak 1'den N'ye kadar sayıların toplamı $1 + 2 + \dots + N = \frac{N}{2}(N+1)$ biçiminde yazılır. $N = 100$ için $\frac{100}{2} \cdot 101 = 50 \cdot 101 = 5050$ (python ile doğrulandı).

### 11.1 İki algoritmanın karşılaştırılması

Hoca iki algoritmayı akış diyagramı olarak yan yana çizdi (ekrandan, 01:30:00):

```text
Sınıf arkadaşlarının algoritması       Gauss'un algoritması
Start                                  Start
N'yi oku                               N'yi oku
T = 0                                  N/2 * (N+1) değerini yaz
döngü: i = 1 .. N (artış 1)            Stop
    T = T + i
T'yi yaz
Stop
işlem sayısı: N                        işlem sayısı: 2
```

**Soru:** Gauss'un algoritması diğerinden daha ne? Ne kadar?

**Cevap:** Daha hızlıdır. Bir öğrencinin açıklamasıyla: soldaki algoritmada N kez kontrol ve toplama yapılır, sağdakinde ise yalnız bir formül hesaplanır. Hoca sol taraf için N işlem, sağ taraf için bir bölme, bir toplama ve bir çarpma ile iki üç işlem (tahtada 2) yazdı. Bu iki algoritma arasındaki hız farkı çok büyüktür; 1'den bir milyona kadar toplandığı düşünülürse fark bariz biçimde ortaya çıkar.

> **Ek bilgi (derste anlatılmadı):** İki algoritmanın C karşılığı aşağıdadır. Bu kod derste yazılmadı; ajan tarafından `gcc -Wall` ile derlenip denendi. $N = 100$ için iki yöntem de 5050, $N = 1000000$ için 500000500000 verdi. Büyük N'de taşma olmaması için `long` kullanıldı.

```c
#include <stdio.h>

int main(void) {
    int n, i;
    long t = 0;
    scanf("%d", &n);
    for (i = 1; i <= n; i++)      /* klasik algoritma: ~n işlem */
        t = t + i;
    printf("Dongu ile: %ld\n", t);
    printf("Gauss ile: %ld\n", (long)n * (n + 1) / 2);   /* ~2 işlem */
    return 0;
}
```

### 11.2 Hikâyenin ikinci versiyonu: hızlı ve hatasız öğrenci

Hoca hikâyenin başka bir versiyonunu anlattı. Gauss'un sınıfında korkunç derecede hızlı toplama yapabilen bir öğrenci olsun. Bu öğrenci 1'den 100'e kadar toplamı, Gauss'un formülü bulması için geçen süreden daha kısa sürede tamamlayabiliyor ve Gauss'tan önce parmak kaldırıp sonucu söyleyebiliyor. Üstelik hiç hata yapmıyor. Gauss ise bölme, çarpma ve toplama işlemlerini yaparken hata yapıp örneğin 5050 yerine 6100 diyebilir (ekrandan, 01:35:00).

**Soru:** Süreç değil de yalnız sonuç açısından değerlendirirsek bu iki öğrenciyi nasıl karşılaştırırsınız?

**Cevap:** Sonuç açısından hızlı ve hatasız toplayan öğrenci daha başarılıdır; Gauss'un sonucu ise o kadar iyi görünmez. Yalnız çıktıya bakarak karar verilirse bu öğrencinin daha başarılı bir kariyeri olacağı söylenebilir. Ama çıktının yanında bir de çıktının üretilme süreci vardır ve sürecin de büyük değeri vardır.

Hoca günümüz dünyasının sonuç odaklı olduğunu söyledi: bir satışçının performansı ne kadar sattığıyla, bir öğrencinin başarısı notuyla ölçülür. Yalnız rakamlara ve sonuçlara odaklanmak sürecin önemini gözden kaçırır. Algoritma temelde bir süreç geliştirme işidir.

**Soru:** Gauss'un bu hızlı ve hatasız sınıf arkadaşı neyi temsil ediyor?

**Cevap:** Bir hesap makinesini, bir bilgisayarı, yani bir makineyi. Makineler insanlardan hızlıdır ve daha doğru işlem yapar; sonuçlar açısından karşılaştırıldığında birçok durumda bu böyle kalacaktır. Sayıları 1, 2, 3, 4 diye art arda toplayan öğrencilerin yerini makine her zaman alabilir. Ama "bu işi nasıl daha iyi yaparım, mevcut çözümlerden daha iyisini nasıl geliştiririm" diye kafa yoranların geleceği daha iyidir.

## 12. Daha iyi algoritmanın etkisi: arama motorları

Hoca son olarak daha iyi bir algoritma geliştirilince ne olabileceğini bir hikâyeyle anlattı. Google'dan önce Yahoo ve AltaVista adlı iki büyük arama motoru vardı. Çalışma biçimleri birbirine benziyordu ve kullanıcılar bir eksiklik hissetmiyordu; çünkü internetteki adreslerin listesi olsa bile aranan sayfayı bulmak çok uzun sürerdi ve arama motoru bunu çözmüştü. Sonra Google adlı yeni bir arama motoru duyuldu. Kullanıcılar onu denedi ve büyük ölçüde eski arama motorlarına geri dönmedi.

**Soru:** Google'ın diğerlerinden farkı neydi?

**Cevap:** Algoritması. Google'ın PageRank arama algoritması vardı ve bunu paralelleştirilebilir yapıda çalışabilen bir algoritma haline getirdiler. Bu sayede çok daha büyük miktarda sayfayı çok daha hızlı indeksleyip aratabildiler. Hocaya göre Google'ı Google yapan şey en başta algoritma geliştirmekti; yatırım stratejileri ve şans gibi faktörler sonradan geldi.

> **Ek bilgi (derste anlatılmadı):** PageRank, bir web sayfasının önemini ona bağlantı veren sayfaların sayısına ve bu sayfaların kendi önemine göre hesaplayan bir yöntemdir. Önemli sayfalardan çok bağlantı alan sayfa daha üst sıralarda gösterilir. Hesap, büyük bir bağlantı matrisi üzerinde tekrarlanan işlemlerle yapıldığı için büyük olasılıkla çok sayıda makineye dağıtılarak paralel yürütülmeye uygundur.

**Soru:** Bu hikâye algoritmanın öneminden başka neyi anlatıyor?

**Cevap:** Öğrencilerden gelen cevaplar: ihtiyaçlar zamanla değişir; birçok sektörde ilk girenler değil, işi sonradan daha iyi yapanlar öne çıkar; bir şeyi bulmaktan çok onu geliştirebilmek önemlidir. Hoca son cevabı vizyonla ilişkilendirdi: o dönemde yazılım dünyasına hâkim dev firmaların yerini başka birinin alabileceği hayal bile edilemiyordu, ama Google bunu başardı. Bir şeyi gördüğünüzde onu bitmiş, "bundan iyisi olmaz" diye görmemek gerekir. Bilgiye erişimde arama motoru çok iyi bir yoldur, ama ChatGPT bilgiye çok farklı bir yoldan da başarıyla erişilebileceğini gösterdi.

> **Hocanın vurgusu:** Hiçbir şey bitmiş değildir, her şey yapılmış değildir. Önümüzde iyileştirilmesi ve çözülmesi gereken dünya kadar problem var. "Herkes böyle yapıyor, bilinen en iyi yol bu" diye mevcut algoritmada kalmak yerine, çözümü daha iyiye doğru ittirecek insanlara ihtiyaç var.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:07): Günlük hayatta, bilgisayarla ilgisi olmayan hangi süreçler algoritmadır?

> **Çözüm (derste verildi):** Yemek tarifi, toplu taşımada aktarma yaparak bir yere gitmek, trafik kurallarına göre araba kullanmak, arabayı çalıştırmak, lastik değiştirmek, doktorun teşhis ve tedavi süreci. Ortak noktaları, bir işi yapmak için sıralı ve birbirine bağlı adımlar içermeleridir.

**Soru 2** (ekrandan, 00:30:00): Start, döngü kutusu ($i \leftarrow 1$, sınır 10, artış 1), çıktı kutusunda `i` ve Stop'tan oluşan akış diyagramı ne yapar?

> **Çözüm (derste verildi):** 1'den 10'a kadar sayıları sırayla ekrana yazar. Tekrar sayısı önceden belli olduğu için bu bir `for` döngüsüdür.

**Soru 3** (ekrandan, 00:30:00): "10 dakika ısıt", "pembeleşinceye kadar ısıt", "100 m git" ve "X'i görene kadar git" ifadeleri hangi döngü yapılarına karşılık gelir?

> **Çözüm (derste verildi):** "10 dakika ısıt" ve "100 m git" `for`'a (tekrar sayısı belli), "pembeleşinceye kadar ısıt" ve "X'i görene kadar git" `while`'a (şartın ne zaman sağlanacağı belli değil) karşılık gelir.

**Soru 4** (derste sözlü, 00:31:57): 1'den 10'a kadar sayıları yazdırmak için döngülü bir algoritma ile her sayıyı ayrı bir adımda yazdıran bir algoritma aynı şeyi mi yapar? Hangisi tercih edilmelidir?

> **Çözüm (derste verildi):** Çıktıları aynıdır ama döngülü algoritma tercih edilir. Sınır değiştiğinde (15, 1000) yalnız bir değeri değiştirmek yeter; diğerinde her sayı için yeni bir adım eklemek gerekir. Döngülü çözüm genelleştirilebilir ve daha adaptiftir.

**Soru 5** (ekrandan, 00:35:00): Bir algoritma başka bir algoritmadan daha ...? Boşluğa hangi sıfatlar gelebilir?

> **Çözüm (derste verildi):** Hızlı, bellek tasarruflu, anlaşılabilir, adaptif, doğru/duyarlı, kullanıcı dostu, tutarlı (ekrandan, 00:45:00); ayrıca paralelleştirilebilir. Bu kriterler genelde birbiriyle ters ilişkilidir.

**Soru 6** (derste sözlü, 01:02:46): Bir sıkıştırma programında sıkıştırma oranı arttıkça işlem süresi nasıl değişir?

> **Çözüm (derste verildi):** Dosya daha az yer kaplar ama işlem daha uzun sürer. Bu, kriterler arasındaki ödünleşime bir örnektir.

**Soru 7** (ekrandan, 01:30:00): 1'den N'ye kadar sayıları toplayan döngülü algoritma ile $\frac{N}{2}(N+1)$ formülünü kullanan algoritma arasındaki fark nedir? $N = 100$ için sonuç kaçtır?

> **Çözüm (derste verildi):** Döngülü algoritma yaklaşık N işlem, formül kullanan algoritma N'den bağımsız olarak 2-3 işlem yapar; formüllü algoritma çok daha hızlıdır. $N = 100$ için sonuç $101 \times 50 = 5050$'dir.

**Soru 8** (derste sözlü, 01:36:07): Gauss'un çok hızlı ve hiç hata yapmadan toplayan sınıf arkadaşı neyi temsil eder?

> **Çözüm (derste verildi):** Bir hesap makinesini ya da bilgisayarı, yani bir makineyi. Makineler sonuç bakımından hızlı ve doğrudur; insanın katkısı işi daha iyi yapmanın yolunu bulan süreçtir.

**Soru 9** (derste sözlü, 01:40:41): Google'ı o dönemin büyük arama motorlarından ayıran neydi?

> **Çözüm (derste verildi):** PageRank arama algoritması ve bu algoritmanın paralelleştirilebilir biçimde çalıştırılması; böylece çok daha büyük miktarda sayfa çok daha hızlı indekslenip aranabildi.

## Dersin Toparlaması

Bu derste algoritma kavramı bilgisayardan bağımsız olarak, bir işi yapmak için gereken adımların listesi diye tanımlandı ve günlük hayattan, tıptan ve trafik gibi alanlardan örneklerle somutlaştırıldı. Akış diyagramı hatırlatmasıyla `for` (tekrar sayısı belli) ve `while` (şart sağlanana kadar) yapılarının farkı gündelik ifadeler üzerinden gösterildi. Dersin asıl amacı olarak problemi çözmenin değil, problemi iyi çözmenin hedeflendiği vurgulandı ve "daha iyi"nin anlamı hız, bellek, anlaşılabilirlik, adaptiflik, doğruluk, kullanıcı dostu olmak, tutarlılık ve paralelleştirilebilirlik kriterleriyle dolduruldu. Bu kriterlerin genelde birbiriyle çatıştığı, hangisine öncelik verileceğini uygulamanın gereksiniminin belirlediği ve bir kriteri sabit tutup diğerini iyileştirmenin bile büyük katkı olduğu anlatıldı.

Gauss örneği, aynı problemi N işlemle ve 2 işlemle çözen iki algoritma arasındaki farkı somut olarak gösterdi; hikâyenin ikinci versiyonu ise makinelerin sonuç bakımından üstünlüğünü ve insanın asıl katkısının daha iyi süreç geliştirmek olduğunu vurguladı. ChatGPT tartışması ve arama motorları hikâyesi, tekrarlanan standart işlerin makinelerce yapılabileceğini, daha iyi algoritmaların ise yerleşik çözümlerin yerini alabileceğini gösterdi. Dersin geri kalanında farklı problem türleri için çözümler geliştirilip bu çözümlerin iyi ve kötü tarafları karşılaştırılacak.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
