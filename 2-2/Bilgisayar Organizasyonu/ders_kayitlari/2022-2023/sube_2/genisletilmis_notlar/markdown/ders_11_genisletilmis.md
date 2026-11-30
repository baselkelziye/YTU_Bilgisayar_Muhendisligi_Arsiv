# Ders 11 Genişletilmiş Notu: Önbellek Erişim Süresi, Eşleme Türleri ve Yazma Politikaları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bellek hiyerarşisi ve önbelleğin amacı
- 2. Doğrudan eşlemeli önbelleğin tekrarı
- 3. Veri yolu ve adres yolu farklı olduğunda adres bölme
- 4. Ortalama erişim süresi
- 5. İki seviyeli önbellekte erişim süresi
- 6. Tam ilişkili önbellek
- 7. Yerine koyma algoritmaları
- 8. Küme ilişkili önbellek
- 9. Yazma politikaları: write-through ve write-back
- Örnek Sorular

Ders, bir önceki hafta başlanan önbellek (cache) konusunun devamıdır. Önce doğrudan eşlemeli önbellek kısaca tekrar edilir ve veri yolu ile adres yolunun farklı olduğu bir adres bölme örneği çözülür. Ardından ortalama erişim süresi formülü, tek ve iki seviyeli önbellek örnekleriyle işlenir. Sonra doğrudan eşlemeye alternatif olan tam ilişkili (fully associative) ve küme ilişkili (set associative) önbellekler, yerine koyma algoritmalarıyla birlikte anlatılır. Son bölümde yazma politikaları (write-through, write-back) adım adım bir animasyon üzerinden izlenir. Ders slaytlar, bir PowerPoint dosyası ve dijital beyaz tahta üzerinde anlatılır.

## 1. Bellek hiyerarşisi ve önbelleğin amacı

Bilgisayarın hızlı çalışmasının sebeplerinden biri, işlenecek verinin bellekten çekilip CPU'daki yazmaçlara (register) taşınma biçimidir. Tek çevrimli bilgisayar mimarisinde ve alt seviye programlamada görüldüğü gibi bütün işlemler yazmaçlar üzerinden yapılır; ALU yazmaçları kullanır. Veriyi doğrudan ana bellekten yazmaçlara getirmek mümkündür, ama bu çok uzun sürer. Bunu hızlandırmak için zaman içinde bir bellek hiyerarşisi oluşmuştur. Başta tek bir önbellek vardı; bugün üç seviye önbellek olabilir.

Slayttaki "The Tradeoff" şekli hiyerarşiyi gösterir (ekrandan, 00:10:00). Değerler bir DEC Alpha 21264 (700 MHz) içindir:

| Seviye | Boyut | Erişim süresi | Blok boyu |
|---|---|---|---|
| Yazmaçlar | 608 B | 1,4 ns | 4 B |
| L1 önbellek | 128 kB | 4,2 ns | 4 B |
| L2 önbellek | 512 kB – 4 MB | 16,8 ns | 16 B |
| Ana bellek | 128 MB | 112 ns | 4–8 KB |
| Disk | 27 GB | 9 ms | – |

Şekilde sağa doğru gidildikçe birimler büyür, yavaşlar ve ucuzlar ("larger, slower, cheaper"). Önbellek kısmı yazmaçlarla bellek arasını, sanal bellek (virtual memory) kısmı bellek ile disk arasını kapsar. Hoca, doğrudan bellekle çalışılsaydı erişimin 112 ns, yalnız diskle çalışılsaydı 9 ms olacağını, aradaki farkın çok büyük olduğunu vurgular.

Hoca, CPU-Z adlı programla bir bilgisayarın önbellek bilgilerinin görülebileceğini anlatır ve internetten bulduğu bir örnek ekran gösterir. Bu örnekte L1 önbellek 32 KB, L2 önbellek 2 MB'tır ve önbellek türü set associative olarak görünür. Bugün her bilgisayarda en az iki önbellek vardır: biri CPU'nun içinde (L1), diğeri CPU ile bellek arasında (L2). Bunlardan sonra bir seviye daha (L3) olabilir.

Önbelleğin sağladığı şudur: bellekten yazmaca tek bir veri taşımak yerine, gereken veri blok halinde getirilip önbelleğin bir satırına yazılır. CPU bir veriye ulaşmak istediğinde önce kendisine en yakın ve en hızlı erişebildiği önbelleğe bakar. Veri oradaysa doğrudan kullanılır. Yoksa ikinci seviyeye bakılır; oradaki veri önce üst seviyeye getirilir, sonra okunur. Bu yüzden ıskalamada toplam süre artar.

## 2. Doğrudan eşlemeli önbelleğin tekrarı

Önbellek türleri tarihsel olarak önce doğrudan eşlemeli (direct-mapped), sonra tam ilişkili (fully associative), en son küme ilişkili (set associative) olarak gelişmiştir. Doğrudan eşlemeli önbellek önceki hafta işlenmişti; hoca bunu hızlıca hatırlatır.

CPU bir adrese erişmek istediğinde ilk bakılacak yer önbellektir. Veri orada yoksa bellekten önbelleğe getirilir. Getirirken bellekteki bloğun önbellekte hangi satıra yazılacağı bilinmelidir. Doğrudan eşlemede bu sorunun cevabı kesindir; adı da buradan gelir. CPU'daki adres (ör. 32 bitlik) parçalara bölünür: bir kısmı etiket (tag), bir kısmı indeks, kalanı ofsettir. İndeks verinin önbelleğin hangi satırında olduğunu doğrudan söyler, bir dizi indisi gibi düşünülebilir.

Satıra blok halinde birden çok word konduğu için verinin bloğun hangi word'ünde olduğunu word ofseti, word'ün hangi baytında olduğunu byte ofseti gösterir. Adresin geri kalanı etikettir.

Slayttaki 4 baytlık doğrudan eşlemeli önbellekte (ekrandan, 00:15:00) bellek adresleri 0'dan F'ye kadardır ve önbelleğin 4 satırı vardır. 0, 4, 8 ve C adresleri hep önbelleğin 0. satırına düşer; genel olarak 4'ün katı olan her adres 0. satıra gider. Bu yüzden 0. satırdaki verinin hangi adresten geldiği bilinemez. Bunu etiket çözer: erişilmek istenen adresin etiketi satırdaki etiketle uyuşuyorsa veri o adrese aittir.

### 2.1 0x00000014 adresine erişim

Önceki haftanın slayt örneğinde (16 KB veri, satırda 4 word, 32 bitlik mimari) 32 bitlik mimari şunu söyler: hem veri yolu hem adres yolu 32 bittir, bu yüzden bir word 4 bayttır. Etiket, toplam 32 bitten ofset ve indeks bitleri çıkarılarak bulunur (18 bit). Etiketin ayrıca bir hesabı yoktur.

0x00000014 adresinde 8 onaltılık hane vardır; her hane 4 bit olduğundan $8 \cdot 4 = 32$ bit eder. Slaytta adres şöyle bölünür (ekrandan, 00:30:00): etiket alanı 18 bitlik 0, indeks alanı 0000000001, ofset 0100. Ofsetin üst iki biti (01) word ofseti, alt iki biti (00) byte ofsetidir. Yani etiket 0, indeks 1, word ofseti 1, byte ofseti 0'dır.

Önbellek başlangıçta boştur, bu yüzden veri bellekten getirilmelidir. Getirilirken yalnız istenen word değil, bütün blok (a, b, c, d word'leri) önbelleğin 1. satırına konur. Ardından satırın valid biti 1 yapılır ve etiket alanına 0 yazılır. Böylece daha sonra b'ye ya da a'ya erişilmek istendiğinde önbellek kullanılabilir. Erişilmek istenen veri bloğun 1. word'üdür (0'dan sayınca a, b, c, d sırasında b); bu word içindeki 4 bayttan ilkine (byte ofseti 0) erişilir.

**Soru:** Burada veri yolu 4 bayt mı oluyor? **Cevap:** Evet. Mimari 32 bit olduğu için veri yolu 4 bayttır.

## 3. Veri yolu ve adres yolu farklı olduğunda adres bölme

Hoca, önceki haftanın sorusunu tekrar çözmemek ve veri yolu ile adres yolunun etkisini ayrı ayrı göstermek için yeni bir soru yazar (ekrandan, 00:25:00). Bazı mimarilerde adres yolu ile veri yolunun genişliği farklıdır.

**Soru:** 64 baytlık doğrudan eşlemeli bir önbellek var. Blok genişliği 4 word'tür. CPU'nun veri yolu 16 bit, adres yolu 10 bittir. Adres nasıl bölünür?

Adres 10 bittir; bunun bir kısmı etiket, bir kısmı indeks, bir kısmı word ofseti, bir kısmı byte ofseti olacaktır. Soru bunların kaçar bit olduğudur.

- **Word ofseti:** Bir satırda 4 word vardır. Bunlar 00, 01, 10, 11 diye indislenir; 4 word 2 bitle seçilir. Word ofseti 2 bittir.
- **Byte ofseti:** Veri yolu 16 bittir, yani 2 bayttır. Veri yolunun genişliği word'ün boyunu belirler; bir word 2 bayttır. Word içindeki iki bayt 0 ve 1 ile seçilir, byte ofseti 1 bittir.
- **Satır sayısı ve indeks:** Bir satırda $4 \cdot 2 = 8$ bayt vardır. Önbellek 64 bayt olduğundan $64 / 8 = 8$ satır vardır. 8 satır $\log_2 8 = 3$ bitle (000'dan 111'e) indislenir; indeks 3 bittir.
- **Etiket:** $3 + 2 + 1 = 6$ bit kullanıldı. $10 - 6 = 4$ bit kalır; etiket 4 bittir.

Sonuç olarak adres bölmesi: etiket 4 bit, indeks 3 bit, word ofseti 2 bit, byte ofseti 1 bittir.

**Soru:** Veri yolu 16 bit ise önbellekte 8 bite erişmek mümkün mü, her zaman 16 bite erişmek gerekmez mi? Byte ofseti 0 bit olsaydı yalnız 16 bite erişilebilirdi. **Cevap:** Mümkündür. Alt seviye programlamada 8 bitlik çalışan kısımlar vardı; bilgi düşük ve yüksek kısım olarak ayrı ayrı getirilebiliyordu. CPU içindeki komutlara göre word'ün düşük ya da yüksek anlamlı kısmı ayrı ayrı alınabilir.

**Soru:** Veri yolu okunabilecek en büyük değeri mi söyler? **Cevap:** Veri yolu bellekteki bilginin biçimini söyler. Bellekteki her göz, veri yolunun taşıdığı biçimde tutulur. Veri yolu 16 bit olduğunda belleğe 16 bit birden yazılır.

**Soru:** Etikete hiç bit kalmaması mümkün mü? **Cevap:** Mümkün değildir. Önbellek her zaman ana bellekten çok daha küçüktür, bu yüzden mutlaka bir etiket alanı olmalıdır.

> **Hocanın vurgusu:** Etiket doğrudan hesaplanmaz. "Şu kadar biti etikete ayırayım" denemez; toplam adres uzunluğundan diğer alanlar çıkarılarak bulunur.

## 4. Ortalama erişim süresi

Hoca durumu şöyle canlandırır: CPU, tek bir önbellek ve bir bellek vardır. CPU önce önbelleğe gidip ilgili indise bakar; veri varsa getirir. Yoksa veri bellekten önbelleğe, sonra önbellekten CPU'ya taşınır. Önbellekte arama kısa sürer. İsabette (hit) yalnız küçük bir önbellek erişim süresi harcanır. Iskalamada (miss) ise bellek erişim süresi ile önbellek erişim süresi üst üste biner.

İsabet oranı $h$, ıskalama oranı $m$ ile gösterilir ve $h + m = 1$'dir. $h$, erişilmek istenen verilerin yüzde kaçının önbellekte bulunduğunu gösterir. Hoca formülü şöyle kurar:

$$t_a = h \cdot t_c + (1-h)\,(t_m + t_c)$$

İsabet oranıyla önbellek süresi, ıskalama oranıyla da hem bellekten önbelleğe hem önbellekten CPU'ya getirme süresi çarpılır. Bu ifade sadeleşince slayttaki formül çıkar (ekrandan, 00:35:00):

$$t_a = t_c + (1-h)\,t_m$$

Hoca iki formülden birinin kullanılabileceğini söyler. Slayt bu formülün, ilk erişimin her zaman önbelleğe yapıldığı ve yalnız okuma isteklerinin dikkate alındığı varsayımıyla geçerli olduğunu belirtir.

### 4.1 Tek seviyeli örnek

**Soru:** İsabet oranı 0,85, ana bellek erişim süresi 50 ns, önbellek erişim süresi 5 ns ise ortalama erişim süresi nedir? (ekrandan, 00:35:00)

İsabet oranı %85 demek, 100 veriye erişilmek istendiğinde 85'inin önbellekte bulunması demektir.

- Verilen: $t_c = 5$ ns, $t_m = 50$ ns, $h = 0{,}85$, yani $1 - h = 0{,}15$.
- İşlem: $t_a = 5 + 0{,}15 \cdot 50$.
- Ara sonuç: $0{,}15 \cdot 50 = 7{,}5$ ns.
- Sonuç: $t_a = 12{,}5$ ns.

Hoca hesabın ortasında yanlışlıkla 12,5 ile çarpar, sonra 50 ile çarpılması gerektiğini söyleyerek düzeltir. Önbellek olmasaydı her erişim 50 ns sürecekti. Önbellekle ortalama 12,5 ns sürer; ortalama erişim 4 kat hızlanmış olur ($50 / 12{,}5 = 4$).

## 5. İki seviyeli önbellekte erişim süresi

Hoca slayttaki ikinci örneği (Example-2) çözer (ekrandan, 00:40:00). Tahtaya CPU'nun içinde L1 önbelleği, CPU'nun hemen dışında L2 önbelleği ve en uçta belleği çizer. CPU önce L1'e bakar; bulamazsa L2'ye, orada da bulamazsa belleğe gider. Adresi bölüp satırı bulmak, valid bitine ve etikete bakmak mantık devreleriyle hızlıca yapılır. Asıl zaman alan iş verinin bellekten L2'ye, L2'den L1'e getirilmesidir.

> **Hocanın vurgusu:** Hesap hiyerarşik yapılır ve en uzak uçtan başlanır. Önce L2'nin ortalama erişim süresi bulunur, sonra bu değer L1'e taşınır.

**Soru:** L1 isabet süresi 1 çevrim, L1 ıskalama oranı %5, L2 isabet süresi 5 çevrim, L2 ıskalama oranı %15 (L1 ıskalamalarından L2'de de ıskalananların oranı), L2 ıskalama cezası 100 çevrim. Ortalama bellek erişim süresi nedir?

Süreler nanosaniye değil çevrim (cycle) cinsinden verilmiştir; bu bir sorun değildir.

- **L2'nin ortalama erişim süresi (L1'in ıskalama cezası):** $T_{L2} = t_{L2} + (1-h)\,t_m = 5 + 0{,}15 \cdot 100 = 5 + 15 = 20$ çevrim.
- **L1'in ortalama erişim süresi:** $T_{L1} = t_{L1} + (1-h)\,T_{L2} = 1 + 0{,}05 \cdot 20 = 1 + 1 = 2$ çevrim.

Hoca tahtada önce L2 için yanlışlıkla 2 çevrim yazar, sonra $100 \cdot 0{,}15 = 15$, $15 + 5 = 20$ çevrim diye düzeltir. Sonuç: önbellek olmasaydı erişim 100 çevrim, yalnız L2 kullanılsaydı 20 çevrim, iki önbellek birlikte kullanılınca 2 çevrim sürer. Sistemlerde L1, L2, L3 gibi birden çok önbellek seviyesinin bulunmasının sebebi budur.

## 6. Tam ilişkili önbellek

Hoca bu kısımda slaytların eksik kaldığını düşündüğü için David Harris ve Sarah Harris'in "Digital Design and Computer Architecture" kitabındaki şekillerden de yararlanır.

### 6.1 Doğrudan eşlemenin sorunu

Hoca sınıfa doğrudan eşlemenin sorununu sorar. Bir öğrenci boş yerler varken dolu yerin üzerine yazılabildiğini söyler; hoca bunu doğrular. 0 adresine erişilip blok 0. satıra getirildikten sonra 4 adresine erişilmek istenirse 4'ün gideceği yer de 0. satırdır. 1, 2, 3. satırlar boşken 0. satırdaki veri hemen değiştirilir. Bu, doğrudan eşlemenin mantığından gelen bir sorundur.

### 6.2 Tam ilişkili yerleşim

Tam ilişkili önbellekte bellekteki bir bloğun önbellekte nereye gideceği tamamen bazı politikalarla belirlenir.

> **Hocanın vurgusu:** Önbellek yapısı aynıdır, yalnız eşlemenin nasıl yapılacağı değişir. Doğrudan eşlemeli önbelleğin donanımı farklı, diğerininki farklı diye düşünülmemelidir. Toplam kapasite, blok boyu ve word ofseti hepsinde vardır; yalnız verinin nerede olabileceğine dair ilişki tam ilişkili önbellekte yoktur.

Doğrudan eşlemede adres bölünür, indeksin gösterdiği satıra bakılır, orada yoksa veri önbellekte yok denirdi. Tam ilişkili önbellekte ise bütün önbellek dolaşılmalıdır. Elde bir etiket vardır; bu etiket ilk satırla karşılaştırılır, yoksa bir alttakine geçilir ve bu böyle sürer. Doğrudan eşlemede erişim hızlıydı ama sorunları vardı. Tam ilişkili önbellek bu sorunu çözer, ancak karşılaştırmalar yüzünden biraz daha yavaştır.

> **Ek bilgi (derste anlatılmadı):** Gerçek tam ilişkili önbelleklerde etiketler genellikle her satır için ayrı bir karşılaştırıcıyla aynı anda karşılaştırılır. Bu, aramayı hızlandırır ama satır sayısı kadar karşılaştırıcı gerektirdiği için donanım maliyetini ve güç tüketimini büyük olasılıkla artırır. Bu yüzden tam ilişkili yapı daha çok küçük önbelleklerde kullanılır.

Kitaptaki tam ilişkili önbellek şeklinde bir satırda 8 blok yan yana durur. Verinin hangi satırda olduğu da, satır seçildiğinde hangi sütunda olduğu da bilinmez.

### 6.3 Tam ilişkili adres bölme örneği

Hoca bir sayısal örnek yazar (ekrandan, 00:50:00). Bu örnekte de doğrudan eşlemedeki bilgilere çok benzer bilgilerle hareket edilir.

**Soru:** 16 KB'lık tam ilişkili bir önbellek var. Blok boyu 16 bayt, mimari 32 bittir. Adresi böl.

Doğrudan eşlemede adres kabaca etiket, indeks, word ofseti, byte ofseti diye bölünüyordu ve indeks satırı gösteriyordu. Tam ilişkili önbellekte indeks bir satır gösteremez, çünkü veri yerine koyma politikasına göre herhangi bir yere yazılabilir. Bu yüzden adres yalnız etiket, word ofseti ve byte ofsetinden oluşur.

- Bir satırda toplam 16 bayt tutulur.
- Mimari 32 bit olduğundan bir word 32 bit, yani 4 bayttır. Satırda 4 word vardır (word 0, 1, 2, 3).
- 4 word'ü seçmek için $\log_2 4 = 2$ bit: word ofseti 2 bittir.
- Bir word'de 4 bayt vardır, $\log_2 4 = 2$ bit: byte ofseti 2 bittir.
- İndeks hesaplanmaz. Toplam 32 bitten 4 bit ofsete ayrıldığı için kalan 28 bit etikettir.

Bu yüzden tam ilişkili önbellekte adres bölmek doğrudan eşlemeye göre daha kolaydır.

> **Ders sonrası not:** Hoca anlatırken bir word'ün "32 bayta" denk geldiğini söyler, hemen ardından 4 bayt der. Doğrusu 1 word = 32 bit = 4 bayttır; tahtada da böyle yazılıdır.

Ardından 0x00000004 adresi bölünür. Her onaltılık hane 4 bit olduğundan 28 bitlik etiket ilk 7 haneye karşılık gelir; hepsi 0 olduğu için etiket 0'dır. Son hane 4 bitle 0100 diye yazılır: word ofseti 01 = 1, byte ofseti 00 = 0.

Hoca bu veriyi bellekte bulduktan sonra önbellekte nereye yazacağını sorar. Doğrudan eşlemede indeks bunu söylüyordu; burada henüz bir kural konmamıştır, bu yüzden sınıfın sessiz kalması doğaldır. Cevap, bir sonraki bölümdeki yerine koyma kurallarıdır.

## 7. Yerine koyma algoritmaları

Tam ilişkili önbellekte doğrudan bir matematiksel eşleme olmadığı için bloğun hangi satıra yazılacağı konulan kurallara göre belirlenir. Slayt (ekrandan, 00:55:00) algoritmaları şöyle sıralar:

- **Optimal algoritma:** En uzun süre kullanılmayacak bloğu çıkarır. Geleceği bilmeyi gerektirir.
- **Kullanıma dayalı algoritmalar:** LRU (least recently used), en uzun süredir başvurulmayan bloğu çıkarır. Uygulaması zordur.
- **Kullanıma dayanmayan algoritmalar:** FIFO (first-in first-out), kümeyi dairesel bir kuyruk gibi ele alıp kuyruğun başını çıkarır; uygulaması kolaydır. Rastgele (RAND), kümeden rastgele bir blok çıkarır; uygulaması daha da kolaydır.

LRU çok sık kullanılır. Önbellekte bazı satırlar sürekli kullanılıyor olabilir ve gelecekte de sık kullanılmaları beklenir. LRU bunlara dokunmaz; uzun süredir kullanılmayan satırın yerine yeni bilgiyi getirir.

Önbellek başlangıçta boştur ve dolana kadar yeni bloklar boş satırlara yazılır. Böylece doğrudan eşlemedeki sorun ortadan kalkar; bu bütün politikalar (FIFO, rastgele, LRU) için geçerlidir. Bütün satırlar dolduktan sonra yeni bir blok gelince hangi satırın çıkarılacağına politika karar verir. FIFO'da ilk getirilen blok, satırlar sırayla doldurulduysa ilk satır, ilk çıkarılır.

**Soru:** LRU ile FIFO arasındaki fark nedir? **Cevap (bir öğrenci):** FIFO'da bir blok ilk konmuş olsa bile yakın zamanda yeniden kullanıldıysa LRU onu çıkarmaz; FIFO ise en eski konulan bloğu doğrudan çıkarır. Hoca bunu doğrular ve en elverişli politikanın LRU olduğunu söyler.

Hoca LRU'yu şöyle örnekler: bloklar sırayla önbelleğe konmuştur. CPU işlem yaparken bir satırdaki bilgiyi kullanır, birkaç işlem sonra yine aynı satırı kullanır. Bu satır sık kullanıldığı için LRU onu silmez. Silinecek olan, en uzun süredir erişilmeyen, az kullanılan satırdır. Rastgele politikada ise önbellek dolunca bir rastgele sayı üretilir ve denk gelen satır çıkarılır.

### 7.1 Politikaların donanımda uygulanması

Seçilen algoritmaya göre bir donanım yapısı gerekir (ekrandan, 01:00:00).

- **FIFO:** Her küme için bir modulo E sayacı tutulur. Hoca bunu şöyle anlatır: satırdaki valid bitinin yanında bir alan daha olduğunu düşünün ve sayacın değerini buraya yazın. İlk satıra yazınca sayaç 1, ikinci satıra yazınca 2 olur. Önbellek dolunca sayaç değeri en küçük olan satır, yani ilk yazılan, kaldırılır.
- **Rastgele:** Tek bir modulo E sayacı tutulur; sayaç her saat çevriminde, her bellek başvurusunda ya da her yerine koymada artırılır. Donanımda bir rastgele sayı üretecine ihtiyaç vardır.
- **LRU:** Her küme için bir durum makinesi gerekir. Kümedeki elemanların kullanım sırası birkaç bitle kodlanır; $E!$ olasılık yaklaşık $E \log E$ bit durum gerektirir.

Hoca bu aşamada arka plan için bu kadarının yeterli olduğunu, önemli olanın politikaların nasıl işlediğini canlandırabilmek olduğunu söyler.

**Soru:** Önbelleğe bir şey yazarken etiket ve ofset değerleri nereye yazılır, verinin yanına mı? **Cevap:** Önbellek satırının bir valid biti, bir etiket alanı ve bir veri alanı vardır. Valid ve etiket alanları önbelleğin içinde bulunur ama önbelleğin kapasitesine dahil değildir. Örneğin "16 baytlık önbellek" denince yalnız gerçek veriler kastedilir. Önbellek donanımı bir tablo gibi tasarlanmıştır; veri alanının yanında bu bilgilerin yazılacağı yerler de vardır. Bu alanlara veri yazılamaz, çoğunlukla CPU tarafından değiştirilir. Veri kısmı ise doğrudan veri yoluna bağlı bir kısım gibi düşünülebilir.

## 8. Küme ilişkili önbellek

Doğrudan eşlemede bellekteki bir bloğun önbellekte hangi satıra yazılacağı belliydi. Tam ilişkili önbellekte ise yeri yerine koyma politikaları belirler ve önceden bilinmez. Küme ilişkili önbellek bu ikisinin iyi özelliklerini birleştirir (ekrandan, 01:05:00).

- Doğrudan eşlemenin avantajı: nerede arayacağımı biliyorum.
- Tam ilişkilinin avantajı: boş yerleri kullanabiliyorum ve LRU gibi verimli bir kuralı uygulayabiliyorum.

Küme ilişkili önbellek, yan yana konmuş birkaç doğrudan eşlemeli önbellek gibi düşünülebilir. Tahtada iki doğrudan eşlemeli önbellek yan yana çizilir; bu yapıya 2-way set associative denir. Bellekten getirilen bir bloğun hangi satıra yazılacağı doğrudan eşleme mantığıyla bellidir. O satırda hangi yola (sütun, blok) yazılacağı ise tam ilişkili mantıkla (LRU, FIFO ya da başka kurallarla) belirlenir. Hoca "associative" kelimesinin matematikteki gibi değişme özelliğine işaret ettiğini söyler.

Bu, günümüzde en sık kullanılan önbellek yapısıdır; dersin başında gösterilen CPU-Z örneğinde de 8-way set associative önbellek vardır. Kitaptaki 2-way şekilde her yolun kendi valid biti, etiket alanı ve verisi vardır; gerçekten iki doğrudan eşlemeli önbellek yan yana konmuş gibidir. Etiket alanı ve valid biti her yolda mutlaka bulunur.

### 8.1 Küme ilişkili adres bölme örneği

Hoca farkı göstermek için öncekilerle aynı bilgileri kullanır (ekrandan, 01:15:00).

**Soru:** 16 KB büyüklüğünde, 4-way (4 kümeli de denir) bir küme ilişkili önbellek var. Blok boyu 16 bayt, sistem mimarisi 32 bittir. Adresi böl.

4-way demek, yan yana konmuş 4 doğrudan eşlemeli önbellek çizmek demektir.

> **Hocanın vurgusu:** Blok boyu (16 bayt) tek bir doğrudan eşlemeli önbelleğin, yani tek bir yolun bloğunu anlatır. Dört yol yan yana olduğu için bir satır toplam 64 bayt yer kaplar.

- **Satır başına bayt:** $4 \cdot 16 = 64 = 2^6$ bayt.
- **Satır sayısı:** $\dfrac{16\ \text{KB}}{64\ \text{B}} = \dfrac{2^4 \cdot 2^{10}}{2^6} = 2^8 = 256$. Satırlar 0'dan 255'e kadar gider. Sağlama: $256 \cdot 64$ bayt toplam önbellek boyutunu verir.
- **İndeks:** $\log_2 2^8 = 8$ bit.
- **Word ofseti:** Tek bir yol düşünülür. Bir blokta 16 bayt, bir word 4 bayt olduğundan 4 word vardır; word ofseti 2 bittir.
- **Byte ofseti:** Word'de 4 bayt, byte ofseti 2 bittir. Mimari aynı olduğu için ofsetler önceki örnekle aynı çıkar.
- **Etiket:** $32 - 8 - 2 - 2 = 20$ bit.

Bölmelerin karşılaştırması:

| Önbellek türü | Etiket | İndeks | Word ofseti | Byte ofseti |
|---|---|---|---|---|
| Doğrudan eşlemeli (önceki haftanın örneği) | 18 | 10 | 2 | 2 |
| Tam ilişkili | 28 | – | 2 | 2 |
| 4-way küme ilişkili | 20 | 8 | 2 | 2 |

### 8.2 Bir adresin önbellekte aranması

Her yolun içinde valid biti, etiket ve veri alanları vardır. Tahtaya 0x00000222 adresi yazılır (ekrandan, 01:15:00). CPU bu adrese erişmek istiyor ama önce önbelleğe bakıyor.

- **Etiket:** 20 bit, yani ilk 5 onaltılık hane (her hane 4 bit, $5 \cdot 4 = 20$). Hepsi 0 olduğundan etiket 0'dır. Hoca önce 4 haneye bakar; bir öğrencinin uyarısıyla 5 hane olması gerektiğini düzeltir.
- **İndeks:** Sonraki 8 bit, yani 0x22. Veri bu satırda aranır.
- **Ofset:** Son hane 0010: word ofseti 00 = 0, byte ofseti 10 = 2.

Derste bir öğrenci indeksin ondalık karşılığını 68 olarak söyler ve hoca 68. satırı kullanır.

> **Ders sonrası not:** 0x22'nin ondalık karşılığı $2 \cdot 16 + 2 = 34$'tür; doğru indeks 34'tür (python ile kontrol edildi). 68, 0x44'ün karşılığıdır.

Hoca, verinin satırın hangi yolunda olduğunun bilinip bilinmediğini sorar. Cevap: bilinmez. Buraya kadar doğrudan eşleme mantığıyla gelinmiştir; yol seçimi tam ilişkili mantıkla yapılır. CPU satırdaki yolları sırayla dener:

- 1. yol: valid biti 1, yani geçerli bir veri var; ama etiketi 22, aranan 0 değil. Geçilir.
- 2. yol: valid biti 0, burada geçerli veri yok. Atlanır.
- 3. yol: valid biti 1 ve etiketi 0. Hem geçerli veri var hem etiket uyuşuyor; veri buradadır.

Bloğun hangi word'üne ve hangi baytına erişileceğini ofset söyler: 0. word'ün 2 numaralı baytı (0'dan sayınca üçüncü bayt).

## 9. Yazma politikaları: write-through ve write-back

### 9.1 Yazmada tutarlılık sorunu

Aradan sonra hoca şu assembly parçasını tahtaya yazar (ekrandan, 01:30:00):

```text
LD   R2, 0x0000...
ADD  R2, R5, 1
ST   R2, ....
```

LD komutunda önceki bölümlerde anlatılan her şey olur. Adrese önce önbellekte bakılır. Doğrudan eşlemede ilgili satıra, tam ilişkilide bütün etiketlere, küme ilişkilide bilinen satırdaki yolların etiketlerine bakılır. Veri yoksa bellekten önbelleğe, oradan yazmaca getirilir. Ama load işleminden sonra genellikle aritmetik işlemler yapılır; örneğin R5'e bir değer eklenip sonuç R2'ye yazılır. R2'nin değeri yalnız yazmaçta değişmiştir. Sonra R2'nin belleğe store edilmesi gerekir. Yazmaçtaki değer değiştikten sonra önbellekte de, bellekte de değiştirilmeli midir? Şimdiye kadar hep okuma konuşulmuştu; bu soru yazma için önemlidir.

Slayt (ekrandan, 01:30:00) önbelleğin ana bellekle tutarlı tutulması gerektiğini söyler. Okumalar kolaydır, değişiklik gerektirmez. Yazmalarda güncellemenin ne zaman yapılacağı sorusu vardır.

- **Write-through:** Önbelleğe yazıldığında ana bellek de her zaman güncellenir. En basit yaklaşımdır. Dezavantajı, belleğe gidip yazmanın ek süre almasıdır. Bunun sebebi şudur: değişiklik bellekte yapılmasaydı, aynı önbellek gözüne başka bir veri getirildiğinde değişiklik kaybolurdu.
- **Write-back:** Önbelleğe yazıldığında yalnız bloğun değiştiği (dirty) hatırlanır. Bunun için satırda valid biti gibi bir kirli bit (dirty bit) tutulur ve 1 yapılır. Kirli blok önbellekten çıkarılacağı zaman ana bellek güncellenir. Slayta göre bazen önbelleğin boşaltılması (flush) gerekir; örneğin giriş/çıkış ya da çok işlemcili sistemlerde.

Write-back slaytına göre (ekrandan, 01:35:00) işlemcinin store'u yalnız önbellek satırını günceller. Değişmiş satır yalnız önbellekten çıkarılırken belleğe yazılır. Bunun için her satırda bir kirli bit gerekir; satır değişince kurulur ve bellekteki kopyanın eskidiğini gösterir. Bellek her zaman önbellekle tutarlı değildir. Aynı yere tekrarlanan yazmalar belleğe tek tek yazılmaz.

Performans açısından bir ödünleşim (trade-off) vardır. Write-back daha hızlıdır, çünkü her seferinde belleğe gidilmez. Ama ek bir kontrol (kirli bit) gerektirir.

### 9.2 Write-through örneği

Hoca slayttaki animasyonu adım adım yürütür (ekrandan, 01:40:00). Önbelleğin yapısı slaytta yazılı olmadığı için hoca kendi notlarına bakarak tahtaya yazar:

- Önbellek tam ilişkilidir, satır sayısı 2'dir.
- Her satırda 2 word vardır.
- Her word 1 bayttır. Bellekteki sayılar 255'i geçmediği için 8 bitle, yani 1 baytla ifade edilir.
- Bellekte 16 göz vardır (0–15), adres 4 bittir (0000'dan 1111'e).
- Yerine koyma politikası LRU'dur.

Adres bölmesi: satırda 2 word olduğundan en düşük anlamlı 1 bit word ofsetidir. Her gözde tek bayt olduğundan byte ofseti yoktur. Kalan 3 bit etikettir. (Hoca anlatırken bir an byte ofsetinin 3 bit olduğunu söyler, hemen düzeltip byte ofseti olmadığını, 3 bitin etiket olduğunu belirtir.)

Belleğin başlangıç içeriği:

| Adres | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 | 13 | 14 | 15 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Değer | 78 | 29 | 120 | 123 | 71 | 150 | 162 | 173 | 18 | 21 | 33 | 28 | 19 | 200 | 210 | 225 |

Komutlar:

```text
Ld  R1 <- M[1]
Ld  R2 <- M[7]
St  R2 -> M[0]
St  R1 -> M[5]
Ld  R2 <- M[10]
```

1. **Ld R1←M[1]:** Önbellek boştur, bu yüzden ıskalama olur. İlk erişimde ıskalama her zaman doğaldır. Blok halinde getirildiği için etiketi aynı olan 0 ve 1 adresleri (0000, 0001; etiket 000 = 0) birlikte getirilir: {78, 29}. Satırın etiketine 0, valid bitine 1 yazılır. R1 = 29. Diğer satır şimdi LRU olur, bir sonraki blok oraya gelecektir. Iskalama: 1.
2. **Ld R2←M[7]:** 7 = 0111; son bit ofset, etiket 011 = 3. Valid biti 1 olan satırın etiketi 3 değildir, diğer satırın valid biti 0'dır; ıskalama. 6 (0110) ve 7 (0111) adreslerinin etiketi aynıdır: {162, 173} etiket 3 ile ikinci satıra getirilir (ekrandan, 01:45:00). R2 = 173. LRU artık birinci satırı gösterir. Iskalama: 2.
3. **St R2→M[0]:** 0 = 0000, etiket 0. Valid biti 1 ve etiketi 0 olan satır vardır; isabet. 173 o satırın ilk word'üne yazılır. Write-through olduğu için değişiklik hemen bellekte de yapılır: M[0] = 173. Böylece önbellekteki satıra başka veri gelirse bellekte eski değer kalmaz. İsabet: 1. Birinci satır en son kullanılan olur.
4. **St R1→M[5]:** 5 = 0101, etiket 2. Etiketi 2 olan satır yoktur; ıskalama. Hoca, yazarken bile bloğun önce önbelleğe getirildiğini vurgular. LRU satırına (ikinci satır) {71, 150} getirilir. Ardından R1'deki 29, M[5]'e karşılık gelen word'e yazılır ve write-through gereği bellekte de M[5] = 29 olur. Iskalama: 3.
5. **Ld R2←M[10]:** 10 = 1010, etiket 101 = 5. Böyle bir etiket önbellekte yoktur; ıskalama. 10 ve 11 adreslerindeki {33, 28} LRU satırına (birinci satır) etiket 5 ile getirilir. R2 = 33. Iskalama: 4.

Sonuç durumu (ekrandan, 01:50:00): önbellekte {etiket 5: 33, 28} ve {etiket 2: 71, 29}; R1 = 29, R2 = 33; bellekte M[0] = 173, M[5] = 29; 4 ıskalama, 1 isabet.

Hoca bu örneğin basit olsa da tam ilişkili önbelleğin çalışmasını, isabet ve ıskalama durumlarını ve write-through'da store'un nasıl işlendiğini birlikte gösterdiğini söyler.

### 9.3 Write-back örneği

Aynı örnek write-back mantığıyla çalıştırılır (ekrandan, 01:55:00). Load'larda iki politika arasında fark yoktur. Tek fark, her satıra bir kirli bit (d) sütunu eklenmesidir.

1. **Ld R1←M[1]:** {78, 29} etiket 0 ile getirilir, kirli bit 0 olarak başlatılır. R1 = 29.
2. **Ld R2←M[7]:** {162, 173} etiket 3 ile getirilir. R2 = 173.
3. **St R2→M[0]:** Etiket 0, valid biti 1 olan satır vardır; isabet. 173 önbellekteki word'e yazılır ve satırın kirli biti 0'dan 1'e geçer. Asıl fark buradadır: bellekteki M[0] hemen değiştirilmez, 78 olarak kalır.
4. **St R1→M[5]:** 5 = 0101, etiket 2; böyle bir satır yoktur, ıskalama (ıskalama sayısı 2'den 3'e çıkar). LRU satırına önce {71, 150} getirilir, sonra 29 ilgili word'e yazılır, kirli bit 1 olur. Write-through'da bellekteki M[5] de değişirdi; write-back'te bu yapılmaz. Artık iki satırın da kirli biti 1'dir, yani iki blok da değişmiştir.
5. **Ld R2←M[10]:** Etiket 5, ıskalama. Çıkarılacak satır {173, 29} bloğunun bulunduğu satırdır. Satır kaldırılmadan önce kirli bitine bakılır: 1 olduğu için blok önce belleğe yazılır (M[0] = 173, M[1] = 29). Sonra {33, 28} satıra getirilir. Önbellekteki blok artık bellektekiyle aynı olduğundan kirli bit sıfırlanır. R2 = 33.

Sonuçta yine 4 ıskalama ve 1 isabet vardır. Fark, bellek yazmalarının sayısındadır. Kirli bit sayesinde her yazmada belleğe gidilmez; yalnız değişmiş bir satırın önbellekten çıkarılması gerektiğinde bellek güncellenir.

> **Ek bilgi (derste anlatılmadı):** Örnekteki gibi yazma ıskalamasında bloğun önce önbelleğe getirilmesine "write allocate" denir. Alternatifi olan "no-write allocate" yaklaşımında yazma ıskalamasında blok önbelleğe getirilmez, yalnız bellek güncellenir. Write-back genellikle write allocate ile, write-through ise büyük olasılıkla her iki yaklaşımla da kullanılabilir.

Slaytta "Siz hangisini seçersiniz?" diye bir soru vardır. Hoca bunun bir tasarım tercihi olduğunu söyler. Write-back hız açısından avantajlıdır, ama ek karmaşıklık da getirir.

## Örnek Sorular

**Soru 1** (ekrandan, 00:25:00): 64 baytlık doğrudan eşlemeli bir önbelleğin blok genişliği 4 word'tür. CPU'nun veri yolu 16 bit, adres yolu 10 bittir. Adresi etiket, indeks, word ofseti ve byte ofseti olarak böl.

> **Çözüm (derste verildi):** 1 word = 16 bit = 2 bayt, byte ofseti 1 bit. Satırda 4 word, word ofseti 2 bit. Satır 8 bayt, $64/8 = 8$ satır, indeks 3 bit. Etiket $10 - 3 - 2 - 1 = 4$ bit.

**Soru 2** (ekrandan, 00:30:00): 32 bitlik mimaride, 16 baytlık bloklu ve 1024 satırlı doğrudan eşlemeli önbellekte 0x00000014 adresine erişiliyor. Etiket, indeks, word ofseti ve byte ofseti nedir? Önbellek boşken ne olur?

> **Çözüm (derste verildi):** Etiket 0 (18 bit), indeks 0000000001 = 1, ofset 0100: word ofseti 1, byte ofseti 0. Önbellek boş olduğu için ıskalama olur; blok (a, b, c, d) 1. satıra getirilir, valid biti 1 ve etiket 0 yazılır.

**Soru 3** (ekrandan, 00:35:00): İsabet oranı 0,85, ana bellek erişim süresi 50 ns, önbellek erişim süresi 5 ns ise ortalama erişim süresi nedir?

> **Çözüm (derste verildi):** $t_a = 5 + 0{,}15 \cdot 50 = 12{,}5$ ns.

**Soru 4** (ekrandan, 00:40:00): L1 isabet süresi 1 çevrim, L1 ıskalama oranı %5, L2 isabet süresi 5 çevrim, L2 ıskalama oranı %15, L2 ıskalama cezası 100 çevrim. Ortalama bellek erişim süresi nedir?

> **Çözüm (derste verildi):** L1 ıskalama cezası $= 5 + 0{,}15 \cdot 100 = 20$ çevrim. Ortalama erişim süresi $= 1 + 0{,}05 \cdot 20 = 2$ çevrim.

**Soru 5** (ekrandan, 00:50:00): 16 KB'lık tam ilişkili önbelleğin blok boyu 16 bayt, mimari 32 bittir. Adresi böl. 0x00000004 adresinin alanları nedir?

> **Çözüm (derste verildi):** Word ofseti 2, byte ofseti 2, etiket 28 bit. 0x00000004 için etiket 0, word ofseti 1, byte ofseti 0.

**Soru 6** (ekrandan, 01:15:00): 16 KB'lık, 4-way küme ilişkili önbelleğin blok boyu 16 bayt, mimari 32 bittir. Adresi böl. 0x00000222 adresi önbellekte nerede aranır?

> **Çözüm (derste verildi, indeks düzeltildi):** Satır sayısı $2^{14}/2^6 = 256$; indeks 8, word ofseti 2, byte ofseti 2, etiket 20 bit. 0x00000222 için etiket 0, indeks 0x22, word ofseti 0, byte ofseti 2. Derste indeks 68 olarak kullanılır; doğru değer 0x22 = 34'tür. Satırdaki 4 yolun valid bitleri ve etiketleri karşılaştırılarak veri bulunur.

**Soru 7** (ekrandan, 01:40:00 ve 01:55:00): 2 satırlı, satırında 2 word (her word 1 bayt) bulunan, LRU kullanan tam ilişkili bir önbellek ve 4 bitlik adresli bir bellek var (başlangıç değerleri 9.2 bölümündeki tabloda). Ld R1←M[1], Ld R2←M[7], St R2→M[0], St R1→M[5], Ld R2←M[10] komutlarını önce write-through, sonra write-back için izleyin. Iskalama/isabet sayıları ve belleğin değişen gözleri nedir?

> **Çözüm (derste verildi):** İki politikada da 4 ıskalama, 1 isabet; sonunda R1 = 29, R2 = 33. Write-through'da M[0] = 173 üçüncü komutta, M[5] = 29 dördüncü komutta belleğe yazılır. Write-back'te bu iki yazma önbellekte kalır ve kirli biti 1 yapar. Beşinci komutta {173, 29} bloğu çıkarılırken M[0] = 173 ve M[1] = 29 belleğe yazılır. {71, 29} bloğu önbellekte kirli olarak kalır, bu yüzden bellekte M[5] hâlâ 150'dir.

**Soru 8** (derste sözlü, 01:55:05): Write-through ile write-back arasında hangisini seçersiniz?

> **Cevap (derste verildi):** Bu bir tasarım tercihidir. Write-back her yazmada belleğe gitmediği için daha hızlıdır, ama kirli bit kontrolü yüzünden daha karmaşıktır.

## Dersin Toparlaması

Bu derste önbellek konusu tamamlanır. Bellek hiyerarşisinin neden gerektiği, erişim sürelerindeki büyük farklarla gösterilir. Ortalama erişim süresi formülü $t_a = t_c + (1-h)\,t_m$ tek ve iki seviyeli önbellek örnekleriyle uygulanır. İki seviyeli hesapta en uzak seviyeden başlanır; örnekte erişim 100 çevrimden 2 çevrime iner. Adres bölmenin mantığı üç önbellek türünde aynıdır: word ofseti satırdaki word sayısından, byte ofseti word boyundan, indeks satır sayısından gelir; etiket kalan bitlerdir. Doğrudan eşlemede indeks satırı kesin olarak gösterir, tam ilişkilide indeks yoktur ve yerine koyma politikası (LRU, FIFO, rastgele) gerekir. Küme ilişkili önbellek ise satırı indeksle bulup yolu etiket karşılaştırmasıyla seçerek ikisinin avantajlarını birleştirir.

Son bölümde yazmada önbellek ile belleğin nasıl tutarlı tutulacağı işlenir. Write-through her yazmada belleği günceller. Write-back kirli biti kullanır ve belleği yalnız değişmiş satır önbellekten çıkarılırken günceller. Böylece daha hızlıdır ama daha karmaşıktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
