# Ders 11 Çalışma Özeti: Böl ve Yönet ile Substring Arama, Tromino Bulmacası ve Quick Sort

## Genel Konular

- Önceki dersin kısa tekrarı
  - Algoritmik çözüm yaklaşımları gözden geçirildi: kaba kuvvet (brute force), açgözlü (greedy), problemin boyutunu azaltarak ilerleme (örneği insertion sort) ve böl ve yönet (divide and conquer).
  - Merge sort'un iki biçimi hatırlatıldı: top-down (rekürsif) ve bottom-up (en küçük parçadan başlayıp birleştirerek büyüten).
- Böl ve yönet ile substring arama yapılabilir mi?
  - Metni (text) bölmek: Metin ortadan ikiye bölünüp iki yarı ayrı ayrı (örneğin paralel olarak) aranırsa, örüntü bölme noktasının üzerine denk geldiğinde kaçırılır.
    - Bu yüzden birleştirme (conquer) aşamasında bölme noktasının çevresindeki, yaklaşık $n/2 - m$ ile $n/2 + m$ arasındaki bölgenin ayrıca kontrol edilmesi gerekir.
  - Örüntüyü (pattern) bölmek: İlk bakışta Big-O açısından kazanç yok gibi görünür; $m \cdot n$ yerine $\frac{m}{2} \cdot n$ elde edilir, mertebe yine $O(mn)$'dir.
  - Ekranda gösterilen yöntem (ekrandan, 00:15:00):
    - Örüntü iki yarıya bölünür: $P_1$ (sol yarı) ve $P_2$ (sağ yarı).
    - $P_2$ metinde Boyer-Moore ile aranır.
    - $P_2$ eşleşince $P_1$, $P_2$'nin hemen soluna yerleştirilip kaba kuvvetle karşılaştırılır.
    - $P_1$ de eşleşirse örüntü bulunmuştur; eşleşmezse Boyer-Moore kaydırmasıyla aramaya devam edilir.
  - Hocanın aktardığına göre bu yöntemi öneren çalışmada gerçek dünya veri setlerinde süre neredeyse yarıya inmiştir (örneğin yaklaşık 5000 ms yerine 2800 ms, 4000 ms yerine 2200 ms).
- Bölme sayısı her zaman iki olmak zorunda değil
  - Merge sort'ta üçe bölmek toplam karşılaştırma sayısının mertebesini düşürmez, kazanç getirmez.
  - Quick sort'ta üçlü (three-way) bölümleme gibi iyileştirmeler daha iyi sonuçlar verebilir.
  - Medyan bulma gibi problemlerde üçerli, beşerli bölmeler literatürde tartışılır.
- Tromino bulmacası (böl ve yönet örneği)
  - $2^n \times 2^n$ boyutunda kare bir pano vardır, yalnız tek bir gözü doludur (ekrandan, 00:20:00).
  - Elimizde üç tane $1\times1$ kareden oluşan L şeklinde karolar (tromino) vardır; karolar her yöne döndürülebilir.
  - Amaç: panonun kalan tüm gözlerini boşluk kalmadan karolarla döşemek.
  - Çözüm: pano X ve Y yönünde ortadan dört çeyreğe bölünür. Merkeze, dolu gözün bulunmadığı üç çeyreğin merkeze bitişik gözlerini kapatan bir tromino konur. Böylece her çeyrekte tam bir dolu göz olur ve her çeyrek aynı problemin küçük bir kopyasına dönüşür. Bu işlem $2\times2$ parçalara inene kadar rekürsif olarak sürer; $2\times2$ parçada bir göz dolu olduğundan karonun yerleşimi tektir.
- Quick sort
  - 1959'da C. A. R. Hoare tarafından tasarlanmış, 1961'de yayımlanmıştır (ekrandan, 00:40:00).
  - Merge sort elemanları dizideki konumlarına göre böler; quick sort elemanları değerlerine göre böler. "Ortadan değil, değere göre bölüm yaratırız."
  - Adımlar: diziden bir pivot seç; diziyi pivottan küçükler ve büyükler olarak iki bölüme ayır (partitioning); bölümleri rekürsif olarak aynı işlemden geçir.
  - Bölümler değere göre oluştuğu için boyutları birbirinden çok farklı olabilir.
- Hoare bölümlemesi (ilk eleman pivot)
  - $i$ soldan sağa pivottan büyük ya da eşit bir eleman bulana kadar, $j$ sağdan sola pivottan küçük ya da eşit bir eleman bulana kadar ilerler; ikisi de bulunca yerleri değiştirilir (swap).
  - $i \ge j$ olunca taramalar kesişmiştir; pivot $j$ konumuna taşınır (exchange). Pivot artık sıralı dizideki kesin yerindedir.
- Lomuto tarzı bölümleme (son eleman pivot)
  - $i$ ve $j$ baştan başlar; $A[p..i]$ pivottan küçük ya da eşit, $A[i+1..j-1]$ pivottan büyük, $A[j..r-1]$ henüz incelenmemiş bölgedir.
  - Döngü bitince pivot $A[i+1]$ ile yer değiştirir ve $i+1$ döndürülür.
- Rekürsif çağrı ağacı ve rekürsiyonsuz quick sort
  - Her çağrı bir bölme noktası $s$ bulur ve $[l, s-1]$ ile $[s+1, r]$ için kendini çağırır; bu, ikili bir çağrı ağacı oluşturur.
  - Derleyicinin oluşturduğu çağrı yığını (call stack) elle bir yığınla (stack) taklit edilirse quick sort rekürsiyonsuz da yazılabilir.
- Karmaşıklık
  - Pivot hep sabit bir konumdan (ilk ya da son eleman) seçilirse kötü durumda $O(n^2)$'ye çıkılabilir.
  - Pivot rastgele seçilirse $O(n \log n)$ beklenir.
  - Ders sonrası not: Hoca rastgele pivotla $n \log n$'in "garanti" edildiğini söyledi; doğrusu rastgele pivotla beklenen (ortalama) sürenin $O(n \log n)$ olmasıdır, kötü durum çok düşük olasılıkla da olsa yine $O(n^2)$'dir.
- C kodu ve bir C uyarısı
  - Derste son elemanı pivot alan bir C uygulaması gösterildi (ayrıntı genişletilmiş notta).
  - Fonksiyona parametre olarak geçirilen dizi aslında bir işaretçidir (pointer); fonksiyon içinde `sizeof` ile dizi boyutu hesaplanamaz. Boyut ayrıca parametre olarak gönderilmelidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Böl ve yönet uygulanmadan önce problemin ve girdinin buna uygun olup olmadığı düşünülmelidir.
  - Bölmenin gerçekten hızlandırıp hızlandırmayacağı ya da işi basitleştirip basitleştirmeyeceği ilk adımda sorgulanmalıdır.
- Big-O her şey değildir.
  - Pattern'i bölmek mertebeyi değiştirmese de gerçek veride neredeyse iki kat hız kazandırabilmiştir; rastgele ve gerçek dünya girdilerindeki ortalama davranışa da bakmak gerekir.
- Tromino bulmacasında anahtar nokta tek dolu gözdür.
  - Her alt parçada hangi gözün dolu olduğu bilindiği için karonun nereye konamayacağı hemen görülür.
  - Kaba kuvvetle de çözülebilir, ama bütün yerleşim kombinasyonlarını denemek gerekeceği için makul sürede çözülmez.
- Quick sort'un hem gücü hem zayıf noktası değere göre bölmesidir.
  - Akıllıca bir fikirdir, ama pivot kötü seçilirse kötü durum senaryosu kolayca oluşur.
- Küçük parçalarda quick sort pahalıdır.
  - Literatürdeki öneri: büyük dizilerde iki ya da üç yollu bölümlemeyle quick sort çalıştırılır; bölüm boyutu 10-15 civarına inince parçalar insertion sort ile sıralanır.
- Rekürsiyon her zaman en iyi seçenek değildir.
  - Kodlama kolaylığı ile bellek (space) verimliliği arasında bir ödünleşim (trade-off) vardır. Örnek: Fibonacci sayılarını rekürsif hesaplamak üstel mertebeye çıkar, dinamik programlamayla $n$ mertebesinde çözülür.
- C'de dinamik dizileri fonksiyona geçirirken boyutu da parametre olarak gönderin.
  - 64 bitlik bir sistemde fonksiyon içinde `sizeof a / sizeof *a` işlemi $8/4 = 2$ verir; dizinin yalnız ilk iki elemanı işlenir.

## Kısa Tekrar Notları

- Metni bölerek substring arama yapılırsa bölme sınırındaki eşleşmeler için ayrı kontrol gerekir.
- Pattern'i $P_1$, $P_2$ diye bölüp $P_2$'yi Boyer-Moore, $P_1$'i kaba kuvvetle arayan yöntem mertebeyi değiştirmez, pratikte hızlanma sağlamıştır.
- Tromino: $2^n \times 2^n$ pano, tek dolu göz, L karolar; dörde böl, merkeze bir L koy, her çeyrekte rekürsif devam et.
- Quick sort değere göre böler, merge sort konuma göre.
- Pivot partition sonrasında kesin yerindedir: solundakiler küçük, sağındakiler büyüktür.
- Hoare: ilk eleman pivot, iki uçtan tarama, swap, kesişince pivotu $j$'ye koy.
- Lomuto tarzı: son eleman pivot, tek yönlü tarama, sonunda pivot $i+1$'e.
- Sabit pivot seçimi kötü durumda $O(n^2)$; rastgele pivotla beklenen süre $O(n \log n)$.
- Küçük bölümlerde (10-15 eleman) insertion sort'a geçmek pratikte daha hızlıdır.
- Quick sort açık bir yığın (stack) ile rekürsiyonsuz yazılabilir.
- C'de diziyi fonksiyona geçirirken boyutu da parametre olarak geçirin.

## Detaylı Açıklamalar

Ders, böl ve yönet yaklaşımının her probleme mekanik biçimde uygulanamayacağını göstermek için substring arama problemiyle başladı. Metin ikiye bölünüp iki yarı ayrı işlemcilerde aranırsa, örüntü tam bölme noktasının üzerine denk geldiğinde iki yarıdan hiçbiri onu bulamaz. Bu nedenle birleştirme aşamasında bölme noktasının iki yanında örüntü uzunluğu kadar bir bölgenin ayrıca taranması gerekir. Örüntüyü bölmek ise kuramsal olarak mertebeyi değiştirmez. Buna karşın ekranda gösterilen yöntemde örüntü $P_1$ ve $P_2$ diye ikiye ayrılır. $P_2$ Boyer-Moore ile aranır, $P_2$ eşleştiğinde $P_1$ hemen solunda kaba kuvvetle denetlenir. Hocanın aktardığı deneysel sonuçlara göre bu yöntem gerçek veri setlerinde neredeyse iki kat hızlı çalışmıştır. Buradan çıkan ders, yalnız Big-O'ya değil, gerçek girdilerdeki ortalama davranışa da bakmak gerektiğidir.

Tromino bulmacası böl ve yönetin güçlü bir örneğidir. $2^n \times 2^n$ boyutundaki pano, sürekli ikiye bölünebilsin diye bu boyuttadır. Pano X ve Y'de ortadan bölünür; dolu göz dört çeyrekten birindedir. Merkeze konan bir L karo, öteki üç çeyreğin merkeze bitişik birer gözünü kapatır. Böylece her çeyrek "tek gözü dolu bir pano" olur ve problem kendi küçük kopyalarına indirgenir. $2\times2$ boyutuna inildiğinde dolu göz dışında kalan üç göz tek bir L karo ile kapatılır. Merge sort'ta dizinin ortadan bölünmesi gibi, burada da problem uzayı bölünür ve parçalar çözülerek bütün pano döşenir.

Quick sort, merge sort'tan farklı olarak diziyi değere göre böler. Seçilen pivottan küçük elemanlar sola, büyük elemanlar sağa toplanır ve pivot aradaki kesin yerine oturur. Daha sonra sol ve sağ parçalar aynı şekilde rekürsif olarak işlenir. İşin asıl yükü bölümleme (partition) aşamasındadır. Hoare bölümlemesinde ilk eleman pivottur; $i$ soldan pivottan büyük ya da eşit, $j$ sağdan pivottan küçük ya da eşit eleman arar ve bulunan çiftler yer değiştirir. İndisler kesişince pivot $j$ konumuna konur. Örneğin `5 3 1 9 8 2 4 7` dizisinde önce 9 ile 4, sonra 8 ile 2 yer değiştirir; indisler kesişince 5, 2 ile değiştirilir ve `2 3 1 4 5 8 9 7` elde edilir (ekrandan, 01:15:00). Son elemanı pivot alan biçimde ise iki indis baştan başlar. $i$'nin solu küçükleri, $i$ ile $j$ arası büyükleri tutar; döngü bitince pivot $i+1$ konumuna taşınır.

Pivot hep ilk ya da son eleman seçilirse, her bölümlemenin çok dengesiz olduğu girdilerde quick sort $O(n^2)$'ye çıkar. Pivotun rastgele seçilmesi bu kötü durumu bilinçli olarak oluşturmayı engeller ve beklenen $O(n \log n)$ süreyi sağlar. Küçük bölümlerde çok sayıda karşılaştırma ve takas boşa yapıldığından, bölüm boyutu 10-15'e inince insertion sort'a geçmek pratikte daha hızlıdır. Quick sort'un rekürsif çağrıları ikili bir ağaç oluşturur. Derleyicinin çağrı yığını yerine sınırlar ($l$, $r$) elle bir yığına itilip çekilerek aynı algoritma rekürsiyonsuz da yazılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
