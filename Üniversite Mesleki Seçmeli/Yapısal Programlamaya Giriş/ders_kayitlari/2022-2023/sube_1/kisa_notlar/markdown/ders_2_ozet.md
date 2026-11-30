# Ders 2 Çalışma Özeti

## Genel Konular

- Algoritmanın tanımı ve günlük hayattaki karşılıkları
  - Algoritma, bir problemi çözmek ya da bir işi yapmak için gereken işlem adımlarının ve bu adımlar arasındaki ilişkilerin listesidir. Tanımda bilgisayarla ilgili bir şart yoktur; algoritma bilgisayara özgü bir kavram değildir.
  - Derste öğrencilerden gelen örnekler: yemek tarifi, adım adım uygulanan matematik/fizik formülleri, toplu taşımada aktarma yaparak bir yerden bir yere gitmek, trafik ışıklarına göre araba kullanmak, arabayı çalıştırmak, patlayan lastiği değiştirmek.
  - Bir doktorun teşhis koyma süreci de (önce hastayı dinleme, muayene, gerekirse tahlil) bir algoritmadır. Salgın dönemlerinde yayımlanan "tedavi algoritmaları" teşhis ve tedavi süreçlerinin herkesçe aynı biçimde uygulanabilmesi için yazılır.
  - Algoritmayı açıkça yazmanın faydası: adım adım yazılmış bir süreci takip etmek kolaydır, ne yapacağından emin olmayan biri için güvence sağlar ve süreçlerin yönetilmesini kolaylaştırır.
  - İnsanların "şu şöyleyse şöyledir" türü yargıları da kabaca bir `if` gibidir.
- Algoritmalar ve makineler
  - Algoritmayı en sadık biçimde takip eden sistemler insanlar değil, makinelerdir.
  - Bir iş tamamen belli bir algoritmayla yürütülüyorsa, o işin makinelerce yapılması kolaylaşır.
- Akış diyagramı hatırlatması: `for` ve `while` farkı
  - Tahtadaki akış diyagramı: Start, döngü kutusu ($i \leftarrow 1$, sınır 10, artış 1), çıktı kutusunda `i`, Stop. Bu algoritma 1'den 10'a kadar sayıları ekrana yazar (ekrandan, 00:30:00).
  - Kaç kez tekrar edileceği önceden belli olan işler `for` yapısına karşılık gelir: "10 dakika ısıt", "100 m git" (ekrandan, 00:30:00).
  - Ne zaman biteceği önceden kestirilemeyen, bir şart sağlanana kadar süren işler `while` yapısına karşılık gelir: "pembeleşinceye kadar ısıt", "X'i görene kadar git" (ekrandan, 00:30:00).
- Dersin amacı: iyi algoritma geliştirmek
  - Amaç yalnız problemi çözen bir algoritma değil, problemi iyi ya da daha iyi çözen bir algoritma geliştirmektir. Mühendis için problemi çözmüş olmak genelde yetmez.
  - Örnek: 1'den 10'a kadar sayıları yazdırmak için döngülü akış diyagramı ile on ayrı yazdırma kutusu art arda dizilmiş bir akış diyagramı aynı çıktıyı verir. Döngülü çözüm tercih edilir; sınır 15 ya da 1000 olunca yalnız bir sayı değişir, diğerinde her sayı için yeni bir yazdırma adımı eklemek gerekir.
- "Bir algoritma başka bir algoritmadan daha ...?" sorusu
  - Tahtada toplanan sıfatlar: hızlı, bellek tasarruflu, anlaşılabilir, adaptif, doğru (duyarlı), kullanıcı dostu, tutarlı (ekrandan, 00:45:00). Sonradan buna "paralelleştirilebilir" eklendi.
  - Anlaşılabilirlik algoritmanın kendisinin (geliştirici gözünden) okunabilirliğidir; kullanıcı dostu olmak ise girdi ve çıktının kullanıcı gözünden anlaşılabilirliğidir.
  - Adaptif algoritma, çalıştığı ortamdaki ve problemdeki değişimlere az emekle uyum sağlayabilen algoritmadır.
  - Doğruluk/duyarlılık: örneğin $\pi$ sayısını daha çok basamakla hesaplayan algoritma daha duyarlıdır; hava tahmini gibi sistemlerde daha doğru tahmin üretmek de bu kriterdir.
- Kriterler arasındaki ödünleşim
  - Bu kriterler genelde birbiriyle ters ilişkilidir. Bir algoritmayı hızlandırırken büyük ihtimalle bellekten kaybedilir; az bellek kullandırmak istenirse hızdan kaybedilir; çok hızlı ve az bellekli bir algoritma da büyük ihtimalle doğruluktan ödün verir.
  - Adaptif algoritmalar daha çok duruma uyum sağladığı için daha karmaşık olur; bu yüzden anlaşılabilirlikleri ve hızları düşer.
  - Tahtadaki grafik: yatay eksen hız, dikey eksen bellek. Hız arttıkça "kullanılan bellek" artar (kırmızı çizgi), "bellek tasarrufu" azalır (yeşil çizgi) (ekrandan, 00:50:00).
  - İdeal ama nadir durum: Algoritma 2'nin hızı Algoritma 1'den fazla, bellek kullanımı aynı (ekrandan, 00:50:00). Bir kriteri sabit tutup diğerini iyileştirmek bile büyük bir katkıdır.
  - Hangi kriterin önemli olduğunu uygulama belirler. Kullanıcıları milisaniyeler içinde cevap bekleyen bir uygulamada hıza öncelik verilir, belleğe yatırım yapılır.
  - Diğer örnekler: sıkıştırma programlarında sıkıştırma oranı arttıkça işlem süresi uzar; bilgisayara karşı satrançta zorluk seviyesi arttıkça bilgisayarın düşünme süresi artar.
  - Öneri sistemlerinde (video ve dizi önerileri) çok daha doğru algoritmalar vardır ama çok yavaş oldukları için kullanılamazlar; öneri çok kısa sürede üretilmelidir.
- Paralelleştirilebilirlik
  - Bir algoritmanın işlemleri farklı işlemcilere, GPU'lara ya da ağdaki farklı makinelere dağıtılabiliyorsa o algoritma paralelleştirilebilirdir.
  - Hızlandırmanın iki temel yolu: işlemcinin hızını (ve önbellek boyutunu) artırmak ya da algoritmayı paralelleştirmek.
  - Yapay zekâdaki son büyük ilerlemelerin çoğu, eğitimi paralelleştirilebilen yapay sinir ağlarına dayanır. Paralelleştirilebilirlik "daha hızlı" kriterinin bir alt kolu gibi düşünülebilir.
- Algoritma geliştirme süreci
  - İyi algoritma geliştirmek yinelemeli (iteratif) bir süreçtir: önce bir çözüm bulunur, sonra iyileştirilerek yeni algoritmalara geçilir. Mükemmel algoritma ilk adımda ortaya çıkmaz.
  - Algoritma geliştirmenin belli bir algoritması yoktur; algoritma geliştirme bol bol problem çözerek öğrenilir.
- ChatGPT ve yazılımın geleceği
  - ChatGPT gibi araçlar doğal dille anlatılan bir isteğin kodunu yazabilir (iki sıralı diziyi birleştirme, ikili arama, metindeki kelime frekansı, web sitesi gibi). Hataları olsa da büyük bir sıçramadır.
  - Hocanın değerlendirmesi: bu araçlar işleri çok hızlandıracak (Excel'in muhasebeye, otomatik dokuma tezgâhlarının halıcılığa etkisi gibi). Bir algoritmayla açıkça tarif edilebilen, sürekli aynı biçimde tekrarlanan işler makinelerce yapılmaya en açık işlerdir; yazılım da bundan muaf değildir.
  - Teknoloji iki tarafı keskin bir bıçaktır (nükleer enerji örneği).
- Gauss'un toplama hikâyesi
  - 1'den 100'e kadar sayıların toplamı istenince sınıftaki öğrencilerin yolu sayıları tek tek toplamaktır. Gauss baştan ve sondan eşlenen sayıların toplamının hep 101 olduğunu ($1+100$, $2+99$, ...) ve 50 çift olduğunu fark eder: $101 \times 50 = 5050$ (ekrandan, 01:30:00).
  - Klasik algoritma: Start, N'yi oku, $T = 0$, $i = 1$'den N'ye kadar $T = T + i$, T'yi yaz, Stop. Yaklaşık N işlem yapar (ekrandan, 01:30:00).
  - Gauss'un algoritması: Start, N'yi oku, $\frac{N}{2}(N+1)$ değerini yaz, Stop. N'den bağımsız olarak 2-3 işlem yapar (ekrandan, 01:30:00).
  - Hikâyenin ikinci versiyonu: sınıfta çok hızlı ve hiç hata yapmadan toplayan bir öğrenci olsun. Sonuca bakılırsa bu öğrenci daha başarılıdır; Gauss ise bir hesap hatası yapıp örneğin 6100 diyebilir (ekrandan, 01:35:00). Bu hızlı ve hatasız öğrenci aslında bir makineyi (hesap makinesini, bilgisayarı) temsil eder.
  - Ders: makineler sonuç bakımından insanlardan hızlı ve doğrudur. İnsanın değeri, işi daha iyi yapmanın yolunu arayan, standart dışı bir süreç geliştirmesindedir. Algoritma bir süreç geliştirme işidir.
- Daha iyi algoritmanın etkisi: arama motorları
  - Google'dan önce Yahoo ve AltaVista vardı ve kullanıcılar bir eksiklik hissetmiyordu. Google'ı farklı kılan PageRank algoritması ve bunun paralelleştirilebilir biçimde çalıştırılmasıydı; daha büyük miktarda sayfa daha hızlı indekslenip aranabildi.
  - Hikâyenin mesajları: daha iyi algoritma çok değerlidir; hiçbir şey bitmiş değildir; en güçlü görünen çözümler de daha iyileriyle yer değiştirebilir (bilgiye erişimde ChatGPT'nin gösterdiği farklı yol gibi).

## Hocanın Özellikle Vurguladığı Kısımlar

- Dersin amacı algoritma geliştirmek değil, iyi algoritma geliştirmektir
  - Bir problemi çözmek yetmez; daha hızlı, daha az bellekli, daha anlaşılır ya da daha adaptif çözüm aranır. Dersin tamamı farklı problemler ve çözümlerin iyi ve kötü taraflarını karşılaştırmak üzerine kuruludur.
- Kriterler genelde birbiriyle çatışır
  - Bir taraftan kazanırken genelde başka bir taraftan kaybedilir. Hangi kritere öncelik verileceğini uygulamanın ve kullanıcının beklentisi belirler; bu temelde bir optimizasyon sürecidir.
- Dersin temel kriterleri hız ve bellektir, belki doğruluk da
  - Kullanıcı dostu olmak gibi kriterler bu derste az işlense de günümüz uygulamalarında en az onlar kadar kritiktir.
- Algoritma geliştirme ancak problem çözerek öğrenilir
  - Kimse algoritma geliştirmeyi başkasına öğretemez; bol bol problem çözmek gerekir. Temelde sorun yaşayan öğrencilere code.org'daki alıştırmalar önerildi.
- Süreç, sonuç kadar değerlidir
  - Yalnız sonuca ve rakamlara bakmak süreci gözden kaçırır. Standart ve tekrarlanan işleri makineler yapabilir; mevcut çözümü nasıl iyileştireceğini düşünenlerin geleceği daha iyidir.

## Kısa Tekrar Notları

- Algoritma: bir problemi çözmek için gereken işlem adımlarının listesi; bilgisayara özgü değildir.
- Tekrar sayısı belli ise `for` ("10 dk ısıt"), bir şart sağlanana kadar ise `while` ("pembeleşinceye kadar ısıt").
- Aynı çıktıyı veren iki algoritmadan genelleştirilebilir, kolay değiştirilebilir olan tercih edilir.
- "Daha" kriterleri: hızlı, bellek tasarruflu, anlaşılabilir, adaptif, doğru/duyarlı, kullanıcı dostu, tutarlı, paralelleştirilebilir.
- Kriterler genelde ters ilişkilidir: hız ↑ ise kullanılan bellek ↑; sıkıştırma oranı ↑ ise süre ↑.
- Bir kriteri sabit tutup diğerini iyileştirmek çok değerlidir.
- Uygulamanın gereksinimi hangi kritere öncelik verileceğini belirler.
- Hızlandırma: daha hızlı işlemci/önbellek ya da paralelleştirme.
- İyi algoritma geliştirmek yinelemeli bir süreçtir.
- Gauss: $1+2+\dots+N = \frac{N(N+1)}{2}$; döngüyle yaklaşık N işlem, formülle 2-3 işlem. $N=100$ için $5050$.
- Google'ın üstünlüğü PageRank algoritması ve paralel çalıştırılmasıydı.

## Detaylı Açıklamalar

- Dersin girişinde algoritmanın tanımı bilgisayardan bağımsız olarak kuruldu. Bir problem ya da yapılacak bir iş vardır; bunu yapmak için gereken adımlar ve aralarındaki ilişkiler algoritmayı oluşturur. Yemek tarifi, yol tarifi, araba kullanma, lastik değiştirme gibi günlük işler de bu tanıma uyar. Doktorun teşhis süreci de belirli bir sırayla yürüyen bir algoritmadır; sıra bozulursa doğru sonuca ulaşılamayabilir. Bu tür süreçlerin yazılı hale getirilmesinin amacı herkesin aynı işi aynı biçimde yapabilmesi ve emin olmayan birinin adımları takip ederek doğru sonuca ulaşabilmesidir. Algoritmaları en sadık biçimde uygulayan sistemler makineler olduğu için, tamamen belli bir algoritmayla yürüyen işler makinelere devredilmeye en açık işlerdir.

- Akış diyagramı hatırlatmasında hoca tahtaya şu yapıyı çizdi (ekrandan, 00:30:00):

```text
Start
  |
[ döngü: i <- 1 ; sınır 10 ; artış 1 ] <-------+
  |                       |                     |
  | (döngü bitti)         v                     |
  v                   [ çıktı: i ] ---> [döngü sonu]
Stop
```

  Algoritma $i$ değerini 1'den başlatır, her turda ekrana yazar, artırır ve sınırı kontrol eder; 10'u geçince döngüden çıkar. Tekrar sayısı (10) önceden bilindiği için bu bir `for` yapısıdır. "Soğanı pembeleşinceye kadar ısıt" ise ne kadar süreceği önceden bilinmeyen, bir şart sağlanınca biten bir iştir ve `while` yapısına karşılık gelir. Yol tarifinde "100 metre git" `for`, "camiyi görene kadar yürü" ise `while` örneğidir.

- Dersin amacı tartışılırken iki algoritma karşılaştırıldı: biri döngüyle 1'den 10'a kadar yazdırıyor, diğeri `1`, `2`, ..., `10` değerlerini ayrı ayrı yazdıran ardışık kutulardan oluşuyor. Dışarıdan bakıldığında ikisi de aynı çıktıyı üretir. Ancak sınır 15 ya da 1000 olunca döngülü algoritmada yalnız sınır değeri değişirken, diğerinde her yeni sayı için ayrı bir adım eklemek gerekir. Döngülü çözüm daha genel ve daha az emekle değiştirilebilir olduğu için tercih edilir. <!-- BELİRSİZ: ikinci akış diyagramı 00:31:41 civarında çizildi; 5 dakikalık karelerde görünmüyor, yapı altyazıdan aktarıldı. -->

- "Daha iyi" kavramı öğrencilerle birlikte somutlaştırıldı. Hız ve bellek tasarrufu en somut kriterlerdir; daha az işlem yapmak daha hızlı olmak demektir. Anlaşılabilirlik başka bir programcının algoritmayı kolay okuyabilmesidir; kullanıcı dostu olmak ise girdilerin ve çıktıların kullanıcı açısından anlaşılır olmasıdır. Adaptiflik problemdeki ve ortamdaki değişimlere kolay uyum sağlamaktır; daha çok durumu kapsamak da bu başlık altında düşünüldü. Doğruluk/duyarlılık hesaplanan değerin kesinliğidir; çeviri programlarında bir kelimenin bağlama uygun anlamını seçmek ise tutarlılık olarak adlandırıldı.

- Kriterlerin çatışması dersin ana mesajlarından biridir. Hız-bellek grafiğinde hız arttıkça kullanılan bellek de artar; eksen "bellek tasarrufu" olarak alınırsa eğri ters yönde iner (ekrandan, 00:50:00). Daha hızlı bir algoritma genelde daha çok bellek ister; daha az bellek kullanan algoritma genelde yavaşlar; hem hızlı hem az bellekli bir tahmin algoritması büyük ihtimalle doğruluktan ödün verir. Bu durumda algoritmayı iyileştirmenin anlamı şudur: algoritmalar belirli bir uygulama için geliştirilir ve o uygulamada bütün kriterler eşit önemde değildir. Kullanıcılar çok kısa sürede cevap bekliyorsa hız öne alınır ve bellek maliyetine katlanılır. Öneri sistemlerinde daha doğru ama çok daha yavaş algoritmalar bu yüzden kullanılamaz.

- Paralelleştirilebilirlik, hızlandırmanın ikinci temel yolu olarak anlatıldı. İşlemci hızını ve önbelleği artırmak bir yoldur; diğeri işi birçok işlemciye, GPU'ya ya da makineye dağıtmaktır. Yapay sinir ağlarının eğitimi paralelleştirilebildiği için çok büyük veriler dağıtık sistemlerde hızlıca işlenebilir. Google'ın arama motorundaki başarısı da PageRank algoritmasını paralel çalışabilir hale getirmesine bağlandı.

- Gauss örneği iki algoritmanın hızını karşılaştırır (ekrandan, 01:30:00):

```text
Klasik algoritma                 Gauss'un algoritması
Start                            Start
N'yi oku                         N'yi oku
T = 0                            N/2 * (N+1) yaz
döngü i = 1 .. N (artış 1)       Stop
    T = T + i
T'yi yaz
Stop
~N işlem                         ~2 işlem
```

  Soldaki algoritma N kez karşılaştırma ve toplama yaptığı için işlem sayısı N ile büyür; sağdaki ise N ne olursa olsun bir bölme, bir toplama ve bir çarpma yapar. $N = 100$ için ikisi de 5050 verir; $N$ bir milyon olduğunda fark çok belirginleşir. Hikâyenin ikinci versiyonu, hızlı ve hatasız toplayan öğrencinin bir makineyi temsil ettiğini gösterir: sonuç bakımından makineler insanlardan hızlı ve doğrudur, ama işi daha iyi yapmanın yolunu bulan süreç insanın katkısıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
