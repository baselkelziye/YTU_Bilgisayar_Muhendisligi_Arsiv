# Ders 5 Çalışma Özeti

## Genel Konular

- Dijkstra algoritmasının öncelikli kuyrukla adım adım izlenmesi (tekrar)
  - Kitap slaytlarındaki 8 düğümlü ağırlıklı grafta başlangıç düğümü 0'dır. Başta bütün uzaklıklar sonsuz kabul edilir. Her adımda henüz işlenmemiş düğümler içinden uzaklığı en küçük olan seçilir ve ondan çıkan kenarlar gevşetilir (ekrandan, 00:10:00).
  - Her düğüm için iki bilgi tutulur: başlangıca olan en kısa uzaklık (`distTo[]`) ve o düğüme hangi kenarla gelindiği (`edgeTo[]`).
  - Kuyruk çizerek izlemek, renklerle izlemekten daha az hataya yol açar.
- Graf boyama problemi
  - Boyanabilecek iki şey vardır: düğümler (köşeler) ve kenarlar. Derste düğüm boyamaya odaklanıldı.
  - Tanım: Bir $G$ grafının komşu iki düğümüne aynı renk verilmeyecek şekilde her düğüme bir renk atanmasına grafın renklendirilmesi denir.
  - Grafı renklendirmek için gereken en az renk sayısına renk sayısı ya da kromatik sayı denir ve $\chi(G)$ ile gösterilir.
  - Uygulama örnekleri: sınav programı (ortak öğrencisi olan iki dersin sınavı aynı saate konamaz), kurul toplantılarının planlanması, harita boyama (en fazla 4 renk).
- Kromatik polinom
  - $P(G,x)$, $G$ grafının $x$ renkle kaç farklı şekilde boyanabileceğini verir. $P(G,x) > 0$ yapan en küçük $x$ değeri kromatik sayıdır.
  - Saymanın çarpma kuralına dayanır: bir düğüme $x$ renk verilirse komşusuna $x-1$ renk kalır.
  - Bilinen graflar (ekrandan, 00:35:00): noktasal graf $x$, çizgisel graf $x(x-1)$, U grafı (yol) $U_n = x(x-1)^{n-1}$, tam graf $K_n=\prod_{k=0}^{n-1}(x-k)$, yıldız graf $x(x-1)^{n-1}$.
  - Kenar sayısı çok olan graflarda (örneğin Petersen grafı) polinom çok karmaşıklaşır; graf büyüdükçe hesap maliyeti üstel artar.
- Kromatik polinomun özellikleri
  - En yüksek dereceli terimin katsayısı 1'dir.
  - Polinomun derecesi düğüm sayısına eşittir.
  - İkinci terimin katsayısının mutlak değeri kenar sayısına eşittir.
  - Katsayıların işaretleri $+,-,+,-,\dots$ diye sırayla değişir.
  - Sabit terim yoktur ($P(G,0)=0$).
- Silme-birleştirme yöntemi (Deletion Contraction Method)
  - $P_k(G) = P_k(G-e) - P_k(G \setminus e)$ (ekrandan, 00:45:00).
  - $G-e$: $e=uv$ kenarı silinmiş graf. $G \setminus e$: $u$ ve $v$ düğümleri tek düğümde birleştirilmiş graf.
  - Kenar silinince $u$ ve $v$ aynı rengi alabilir hale gelir. Bu fazladan sayılan boyamalar birleştirilmiş grafın polinomu çıkarılarak geri alınır. Kümelerdeki içerme-dışlama ilkesine benzer.
  - İşlem, bütün parçalar bilinen graflara dönüşene kadar tekrarlanır. Her adımda yalnız bir kenar silinir.
- Ortak nokta yöntemi
  - Bir graf, noktasal ya da çizgisel bir ortak parçayla iki alt grafa ayrılıyorsa: $P(G) = \dfrac{P(G_1)\,P(G_2)}{P(\text{ortak parça})}$ (ekrandan, 01:05:00).
  - Ortak parça bir tek nokta ya da bir tek kenar olmalıdır. Birden fazla ortak noktası olan graflarda önce kenar silinir.
- Ağaçlar
  - Ağaç, döngü içermeyen bağlantılı (basit) graftır. İki düğüm arasında her zaman bir yol vardır.
  - Köklü ağaç, düğüm seviyesi, ağacın yüksekliği (en büyük seviye), kök, kenar, ebeveyn (parent), çocuk (child), ata (ancestor), torun (descendant), kardeş (sibling), yaprak/uç düğüm (terminal), ara düğüm (internal), alt ağaç, derece (çocuk sayısı), yol.
  - Teorem: $n$ düğümlü $T$ grafı ağaçtır $\iff$ bağlantılı ve döngüsüzdür $\iff$ bağlantılı ve $n-1$ kenarlıdır $\iff$ döngüsüz ve $n-1$ kenarlıdır. Bağlantısız ağaçlar topluluğuna orman denir.
- İkili ağaçlar
  - Her düğümün en fazla iki çocuğu (0, 1 ya da 2) vardır. Yapı yinelemelidir (recursive): her alt ağaç da ikili ağaçtır.
  - Tam ikili ağaç (full binary tree): uç düğümler dışındaki her düğümün tam iki çocuğu vardır. $i$ ara düğüm varsa $i+1$ uç düğüm ve toplam $2i+1$ düğüm vardır.
  - Dengeli ağaç: yüksekliği $h$ olan ağacın bütün yaprakları $h$ ya da $h-1$ seviyesindeyse ağaç dengelidir.
- Matematiksel ifadelerin ağaçla gösterilmesi
  - Operatörler ara düğümlerde, işlenenler (operand) yapraklarda durur.
  - In-order okuma infix, pre-order okuma prefix, post-order okuma postfix ifadeyi verir. İfade hangi biçimde verilirse verilsin ağaç aynıdır.
- İkili arama ağacı (Binary Search Tree, BST)
  - İlk gelen veri köke yerleşir. Sonraki her veri kökten başlanarak küçükse sola, büyükse sağa gönderilir. Dengeleme yapılmaz.
  - Sıralı veri eklenirse ağaç bir diziden farksız, dümdüz bir yapıya dönüşür. Bunu önleyen dengeli türler: AVL ağacı, kırmızı-siyah ağaç.
  - Dizi gösterimi (indisler 1'den başlarsa): kök 1. indiste, $i$. düğümün sol çocuğu $2i$, sağ çocuğu $2i+1$ indisindedir. $j$. düğümün ebeveyni $\lfloor j/2 \rfloor$ indisindedir.
- Ağaçlarda gezinme (tree traversal)
  - Pre-order: $r\,T_1\,T_2\dots T_n$. In-order: $T_1\,r\,T_2\dots T_n$. Post-order: $T_1\,T_2\dots T_n\,r$. Kural her alt ağaca yinelemeli uygulanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kromatik polinomda her adımda tek hamle yapılmalı
  - Bir adımda yalnız bir kenar silinir ya da yalnız bir ortak nokta ayrılır. Birden fazla kenarı aynı anda silmek en sık yapılan hatadır.
  - Soru metin olarak (senaryo) verilebilir. Önce senaryodan graf çıkarılır, sonra adım adım indirgenir.
- Polinomun doğruluğu beş özellikle kontrol edilir
  - Baş katsayı 1 değilse bir yerde hata yapılmıştır.
  - "Polinomu test edin/ispat edin" denirse polinom açık halde yazılıp beş özelliğin her biri gösterilmelidir. Yalnız en az renk sayısı sorulursa çarpanlı hal yeterlidir.
- Yıldız grafında boyamaya göbekten başlanmalı
  - Göbeğe $x$ verilirse uçların hepsine $x-1$ kalır. Uçlara $x-2$ yazmak sık yapılan bir hatadır, çünkü uçlar birbirine komşu değildir ve aynı rengi alabilir.
  - U grafında da bir düğüme verilen renk iki adım sonra yeniden kullanılabilir. Bu yüzden her düğüm $x-1$ alır, $x-2$ değil.
- Infix, prefix, postfix için ezber yerine tek örnek
  - "Kök-sol-sağ" gibi kalıpları ezberlemek yerine $a+b$, $ab+$, $+ab$ biçimleri akılda tutulmalı, operatörler ara düğüme yerleştirilip kural yinelemeli uygulanmalı.
- Dijkstra yayılarak ilerleyen bir algoritmadır ve sonraki derslerde de karşılaşılacaktır.

## Kısa Tekrar Notları

- $\chi(G)$: en az renk sayısı. $K_4$ için 4, ortasında düğüm olan kare (tekerlek) ve altıgen tekerlek için 3.
- $P(G,x)$: $x$ renkle boyama sayısı. $P(G,x)>0$ yapan en küçük $x$ = $\chi(G)$, o değerdeki $P$ = en az renkle boyama sayısı.
- $K_4$: $x(x-1)(x-2)(x-3) = x^4-6x^3+11x^2-6x$, $P(4)=24$.
- Ortak kenarlı iki üçgen: $\dfrac{x^2(x-1)^2(x-2)^2}{x(x-1)} = x(x-1)(x-2)^2 = x^4-5x^3+8x^2-4x$, en az 3 renk, 6 boyama.
- Ortak noktalı iki üçgen (kum saati): $\dfrac{x^2(x-1)^2(x-2)^2}{x} = x^5-6x^4+13x^3-12x^2+4x$, en az 3 renk, 12 boyama.
- Silme-birleştirme: $P(G)=P(G-e)-P(G\setminus e)$. Ortak nokta: $P(G)=P(G_1)P(G_2)/P(\text{ortak})$.
- Ağaç: bağlantılı + döngüsüz; $n$ düğüm $\Rightarrow$ $n-1$ kenar.
- Tam ikili ağaç: $i$ ara düğüm $\Rightarrow$ $i+1$ yaprak, $2i+1$ düğüm.
- BST dizi gösterimi: sol $2i$, sağ $2i+1$, ebeveyn $\lfloor j/2\rfloor$.
- Gezinmeler: pre-order = prefix, in-order = infix, post-order = postfix.

## Detaylı Açıklamalar

- **Graf boyama ve sınav programı.** A dersini 1, 2, 3; B dersini 6, 2, 7; C dersini 11, 18, 7 numaralı öğrenciler alıyor olsun. Ortak öğrencisi olan dersler bir kenarla bağlanır: A-B (2 numaralı öğrenci) ve B-C (7 numaralı öğrenci). A ile C arasında ortak öğrenci yoktur. Bu grafı boyarsak A ve C aynı renk, B farklı renk olur. Yani A ile C'nin sınavı aynı saate konabilir, iki saat yeterlidir. Ders sayısı yüzlerce olduğunda en az renk sayısı en az oturum (sınıf, gözetmen) maliyetini verir. Aynı mantık 10 kurulun haftalık toplantılarının çakışmasız planlanmasında da kullanılır. Derste gösterilen büyük bir örnek grafın 4 renkle boyanabildiği görüldü (ekrandan, 00:30:00).
- **Kromatik polinomun çarpma kuralıyla kurulması.** $A=\{1,2,3\}$ ile üç basamaklı sayı yazma örneğinden başlanır: rakam tekrarı serbestse $3^3$, rakamlar farklıysa $3\cdot2\cdot1$ sayı yazılır. Renk sayısı $x$ olduğunda $K_4$'ün ilk düğümüne $x$, ikincisine $x-1$, üçüncüsüne $x-2$, dördüncüsüne $x-3$ renk kalır. $P(x)=x(x-1)(x-2)(x-3)$ polinomu $x=0,1,2,3$ için 0, $x=4$ için $4\cdot3\cdot2\cdot1=24$ verir. Yani en az 4 renk gerekir ve 4 renkle 24 farklı boyama vardır.
  <!-- BELİRSİZ: 00:27:19-00:28:16 arasında beş düğümlü bir graf için hoca x^2(x-1)^2(x-2) polinomunu yazıp P(3)=36 buldu; hangi graf olduğu karelerden doğrulanamadı. Bu polinomun ikinci katsayısı -4'tür, bağlantılı 5 düğümlü bir graf için kromatik polinom olamaz. -->
- **Polinomun özelliklerinin kontrolü.** $x(x-1)^2 = x^3-2x^2+x$ (üç düğümlü U grafı) için: derece 3 = düğüm sayısı, $|-2|=2$ = kenar sayısı, işaretler sırayla değişiyor, sabit terim yok. $K_4$ için $(x^2-x)(x^2-5x+6) = x^4-6x^3+11x^2-6x$: 4 düğüm, 6 kenar. Hoca çarpımı katsayı dizileriyle de gösterdi: $1\;5\;6$ ile $1\;1$ dizileri kaydırılarak toplanınca $1\;6\;11\;6$ elde edilir, işaretler $+,-,+,-$ diye eklenir (ekrandan, 01:25:00).
- **$K_4$'ün silme-birleştirmeyle çözümü.** (ekrandan, 01:00:00) $K_4$'ten bir köşegen silinir; birleştirilmiş parça bir üçgendir ($a$). Kalan graftan diğer köşegen silinir; birleştirilmiş parça üç düğümlü bir yoldur ($b$). Kalan kareden bir kenar silinince dört düğümlü yol ($c$) ve birleştirilmiş parça olarak bir üçgen ($d$) kalır. Sonuç:
  - $P(K_4) = c - d - b - a = x(x-1)^3 - x(x-1)(x-2) - x(x-1)^2 - x(x-1)(x-2)$.
  - Ortak çarpan alınınca $(x-1)^2\,[x(x-1)-x] - 2x(x-1)(x-2)$.
  - $x=3$ için $12-12=0$, $x=4$ için $72-48=24$. Açılınca yine $x^4-6x^3+11x^2-6x$ bulunur (python ile doğrulandı).
- **Ortak nokta yöntemi.** Ortak kenarlı iki üçgende (düğümler 1, 2, 3, 4; ortak kenar 2-4) her üçgenin polinomu $x(x-1)(x-2)$, ortak çizgisel grafın polinomu $x(x-1)$'dir. Bölüm $x(x-1)(x-2)^2$ olur. $x=3$ için $81-135+72-12=6$ (ekrandan, 01:05:00). Kum saati grafında ortak parça tek bir noktadır ($P=x$); $x=3$ için $243-486+351-108+12=12$ (ekrandan, 01:20:00).
- **Küp grafı (çalışma sorusu).** Slaytta küp grafının en az kaç renkle boyanabileceği soruldu ve bir polinom verildi (ekrandan, 01:30:00). Küpte dört ayrı direk iki kareyi bağladığı için tek ortak nokta yoktur; önce kenar silinerek ilerlenmelidir.
  - Ders sonrası not: Slayttaki polinomun bazı katsayıları büyük olasılıkla hatalıdır. Küp grafının kromatik polinomu $x^8-12x^7+66x^6-214x^5+441x^4-572x^3+423x^2-133x$'tir (python ile sayılarak doğrulandı). Küp iki parçalı bir graf olduğu için en az 2 renk yeter ve 2 renkle 2 farklı boyama vardır.
- **İfade ağaçları.** $a-b$: postfix $ab-$, prefix $-ab$. $a-b/c$: postfix $abc/-$, prefix $-a/bc$. $(a-b)*c$: postfix $ab-c*$, prefix $*-abc$ (ekrandan, 01:45:00). Prefix ifade sağdan, postfix ifade soldan okunarak ağaç kurulabilir. $+\;\hat{}\;+\;4\;2\;2\;-\;/\;9\;3\;1$ prefix ifadesi $(4+2)^2+(9/3-1)=36+2=38$ değerini verir (ekrandan, 02:40:00).
- **BST dizi gösterimi örneği.** 23, 13, 19, 47, 11, 43, 7, 29, 52 sırasıyla eklenince dizi (1'den 15'e) şöyle olur: 23, 13, 47, 11, 19, 43, 52, 7, 0, 0, 0, 29, 0, 0, 0 (boş yerler 0) (ekrandan, 02:25:00). Hoca önce sağ çocuğu $2i$ diye söyledi, sonra düzeltti: sol çocuk $2i$, sağ çocuk $2i+1$.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
