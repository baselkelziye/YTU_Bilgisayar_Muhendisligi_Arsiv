# Ders 2 Çalışma Özeti

## Genel Konular

- Diyot: iki uçlu devre elemanı
  - Diyot iki bacaklı (2-terminal) bir devre elemanıdır. Sembolü bir üçgen ve ucundaki çizgiden oluşur; çizginin olduğu taraf eksi uç (katot), diğer taraf artı uçtur (anot). Diyot üzerindeki gerilim $V_D$, üzerinden geçen akım $I_D$ ile gösterilir (ekrandan, 00:10:00).
  - İdeal diyot akımı yalnız bir yönde iletir. $V_D > 0$ iken kısa devre gibi davranır; akımı diyot değil, devrenin geri kalanı belirler ("limited by circuit"). $V_D < 0$ iken açık devre gibi davranır ve $I_D = 0$ olur (ekrandan, 00:10:00).
- İdeal diyot karakteristiği
  - Diyot ve transistör gibi elemanların karakteristiği, devredeki değişkenlerle ($I_D$ ve $V_D$) çizilir. İdeal diyotta grafik "yatık L" biçimindedir: negatif bölgede akım sıfır, pozitif bölgede gerilim sıfır ve akım dikey eksen boyunca yükselir (ekrandan, 00:20:00).
  - İletim bölgesinde (conduction region) diyot üzerindeki gerilim 0 V'tur, diyot kısa devre gibidir; ileri yön direnci $R_F = V_F / I_F$ diye tanımlanır. İletim olmayan bölgede (non-conduction region) gerilimin tamamı diyotun üzerindedir, akım 0 A'dır, diyot açık devre gibidir; ters yön direnci $R_R = V_R / I_R$ diye tanımlanır (ekrandan, 00:20:00).
  - İki nokta arasındaki gerilim $V_{AB} = V_A - V_B$'dir. Kısa devrede iki nokta arasında gerilim düşümü olmadığından $V_D = 0$ olur.
- Yarı iletken temelleri
  - Yarı iletkenler çoğunlukla silisyum (Si), germanyum (Ge) ve galyum arsenit (GaAs) ile yapılır.
  - Doping (katkılama): saf silisyum ya da germanyuma çok küçük miktarda başka bir madde eklenerek elektriksel özelliklerinin değiştirilmesidir. Böylece n tipi ve p tipi malzeme elde edilir.
  - n tipi malzemede elektronlar çoğunluktadır; hareketli negatif yükler (elektronlar) vardır. p tipi malzemede valans bandında delikler (hole) çoktur; elektron bir delikten diğerine atlayabildiği için deliklere hareketli pozitif yükler denir.
  - n tipinde çoğunluk taşıyıcıları elektronlar, azınlık taşıyıcıları deliklerdir; p tipinde tersi geçerlidir.
- pn eklemi ve fakirleşmiş bölge
  - p ve n tipi malzeme yan yana getirildiğinde, n tarafındaki iletim bandı elektronları eklemi geçip p tarafındaki deliklere çekilir. Bu göç p tarafında eklem yakınında negatif, n tarafında pozitif yük oluşturur (ekrandan, 00:25:00).
  - Eklem çevresinde oluşan bu yüklü bölgeye fakirleşmiş bölge (depletion region) ya da uzay yükü katmanı (space charge layer) denir (ekrandan, 00:25:00).
  - Bu bölge bir potansiyel bariyer oluşturur. Bariyer çoğunluk taşıyıcılarının akışına karşı koyar, yalnız az sayıda taşıyıcı onu aşabilir; bu küçük bir difüzyon akımı oluşturur. Azınlık taşıyıcılarının akışını ise kolaylaştırır; bu küçük bir sürüklenme (drift) akımı oluşturur. Yalıtılmış bir eklemde iki akım birbirini dengeler, net akım sıfırdır (ekrandan, 00:30:00).
- İleri ve ters kutuplama (bias)
  - Kutuplama (bias), elemana belirli bir gerilim uygulamaktır.
  - İleri kutuplama (forward bias): p tarafına (anot) pozitif, n tarafına (katot) negatif gerilim uygulanır. Fakirleşmiş bölge daralır, bariyer düşer, akım rahatça akar (ekrandan, 00:35:00).
  - Ters kutuplama (reverse bias): p tarafına negatif, n tarafına pozitif gerilim uygulanır. Fakirleşmiş bölge genişler, bariyer yükselir; yalnız ihmal edilebilir küçüklükte bir ters akım ($I_s$) akar (ekrandan, 00:35:00).
  - Hiç gerilim uygulanmazsa (no bias) akım da yoktur.
- Gerçek diyot karakteristiği
  - Gerçek diyotta iletim için bariyeri aşacak bir eşik gerilimi gerekir: Si için 0,7 V, Ge için 0,3 V, GaAs için 1,2 V. Derste esas olarak 0,7 V kullanılır.
  - Gerçek eğri sıfırdan sonra yavaş, eşik civarında hızla yükselir. Ters yönde sıfıra çok yakın bir doyma akımı $I_s$ akar (grafikte $\mu$A düzeyinde) (ekrandan, 00:40:00).
  - Ters gerilim çok artırılırsa belirli bir $V_Z$ noktasından sonra ters akım hızla artar. Bu bölgeye Zener bölgesi, bu gerilime Zener gerilimi denir.
  - Sıcaklık arttıkça diyota ek enerji verilmiş olur ve gerekli ileri kutuplama gerilimi düşer.
- Diyot direnci
  - DC (statik) direnç: belirli bir DC çalışma noktasında $R_D = V_D / I_D$ (ekrandan, 00:45:00).
  - AC (dinamik) direnç, karakteristiğin o bölgedeki değişimlerinden (diferansiyel olarak) bulunur. <!-- BELİRSİZ: AC direnç formülünün gösterildiği slayt karelerde yok. -->
- Gerçek diyotun eşdeğer devresi
  - Gerçek diyot, seri bağlı üç parçayla modellenir: malzemeye bağlı eşik gerilimi (Si için 0,7 V), küçük bir iç direnç ve ideal diyot. Böylece "yatık L" karakteristiği 0,7 V'a kaydırılmış ve eğimli hale gelmiş olur.
- Diyot türleri, kılıflar ve test
  - Anot artı uç, katot eksi uçtur. Kılıf üzerinde katot tarafı bir çizgiyle işaretlenir. Güç diyotları için farklı kılıflar, yüzeye monte (SMD, Surface Mounted Device) diyotlar vardır.
  - Diyot, devre dışındayken düşük ohm kademesindeki bir ohmmetreyle test edilir: kırmızı uç (V$\Omega$) anoda, siyah uç (COM) katoda bağlanınca görece düşük direnç; uçlar ters çevrilince görece yüksek direnç okunur (ekrandan, 00:50:00).
  - Zener diyot: ters yönde belirli bir gerilimde iletime geçecek şekilde kullanılır; sembolünün katot çizgisi kıvrıktır. Zener gerilimleri 1,8 V ile 200 V arasında değişir.
  - LED (Light Emitting Diode): üzerinden akım geçince ışık yayan diyottur; ekranlarda yaygın kullanılır.
  - Diyot dizileri: birden çok diyot tek bir çipte toplanır; uçlar anottan birleşirse ortak anotlu, katottan birleşirse ortak katotlu dizi olur.
- Seri diyot devresi (ileri kutuplama)
  - Bir $E$ kaynağı, bir Si diyot ve bir $R$ direnci seridir (ekrandan, 00:55:00).
  - Analiz: $V_D = 0{,}7$ V (ya da $E < 0{,}7$ V ise $V_D = E$), $V_R = E - V_D$, $I_D = I_R = I_T = V_R / R$ (ekrandan, 00:55:00).
  - Ters kutuplamada akım akmaz, direnç üzerinde gerilim düşmez ve kaynağın gerilimi tamamen diyotun üzerine düşer: $V_D = E$.
- Paralel diyot devresi
  - $E = 10$ V, $R = 0{,}33$ k$\Omega$ ve paralel iki Si diyot için $V_R = 9{,}3$ V, $I_R = 28$ mA, $I_{D1} = I_{D2} = 14$ mA bulunur (ekrandan, 01:00:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Diyot sembolünde çizginin olduğu taraf eksi uçtur (katot)
  - Hoca bunu "aklınızda öyle kalsın" diye iki kez tekrarladı; devre çözerken diyotun yönünü bu çizgiden okumak gerekir.
- Silisyum diyot için 0,7 V
  - Derste esas olarak bu değer kullanılacaktır. İletimdeki bir Si diyotun üzerinde her zaman yaklaşık 0,7 V kalır; geri kalan gerilim devredeki dirençlere düşer.
- İleri ve ters kutuplamanın fakirleşmiş bölgeye etkisi
  - İleri kutuplamada bölge daralır ve bariyer düşer; ters kutuplamada bölge genişler ve bariyer yükselir. Hoca bu sezgiyi bilmenin yeterli olduğunu söyledi; akım denklemlerindeki fiziksel sabitlere girmedi.
- Gerilim yönü bir referanstır
  - Kaynağın üzerine yazılan artı ve eksi işaretleri bir referanstır. Gerilim negatif çıkarsa, gerçek polaritenin referansın tersi olduğu anlaşılır.

## Kısa Tekrar Notları

- İdeal diyot: ileri yönde kısa devre ($V_D = 0$), ters yönde açık devre ($I_D = 0$).
- Doping ile n tipi (elektron fazlası) ve p tipi (delik fazlası) malzeme elde edilir.
- pn ekleminde eklem çevresinde fakirleşmiş bölge (depletion region) ve potansiyel bariyer oluşur.
- Yalıtılmış eklemde difüzyon ve sürüklenme akımları birbirini dengeler, net akım sıfırdır.
- İleri kutuplama: anoda artı, katoda eksi; bölge daralır, akım akar.
- Ters kutuplama: anoda eksi, katoda artı; bölge genişler, yalnız $I_s$ akar.
- Eşik gerilimleri: Si 0,7 V, Ge 0,3 V, GaAs 1,2 V.
- Ters gerilim $V_Z$'yi aşınca ters akım hızla artar (Zener bölgesi).
- DC direnç: $R_D = V_D / I_D$.
- Gerçek diyot modeli: eşik gerilimi + iç direnç + ideal diyot.
- Ohmmetre testi: bir yönde düşük, diğer yönde yüksek direnç sağlam diyotu gösterir.
- Seri devre: $V_R = E - V_D$, $I = V_R / R$.
- Paralel özdeş diyotlar akımı eşit paylaşır.

## Detaylı Açıklamalar

Diyot, akımın yalnız bir yönde akmasını sağlayan iki uçlu bir elemandır. İdeal modelde anot katoda göre pozitif olduğunda diyot bir iletken tel gibi davranır; üzerinde gerilim düşmez ve akımın değerini devredeki diğer elemanlar belirler. Anot katoda göre negatif olduğunda ise diyot bir boşluk gibi davranır ve akım akmaz. Bu iki durumun grafiği, $V_D$ yatay ve $I_D$ dikey eksende olmak üzere "yatık L" biçimindedir: negatif $V_D$ değerlerinde akım sıfır, $V_D$ sıfırı geçtiği anda ise akım dikey olarak yükselir.

Bu davranışın fiziksel kaynağı pn eklemidir. Saf silisyuma çok az miktarda katkı maddesi eklenerek (doping) elektron fazlası olan n tipi ya da delik fazlası olan p tipi malzeme elde edilir. Hoca p tipi malzemedeki hareketi bir "sandalye kapma oyunu"na benzetti: elektron boş bir yere (deliğe) oturur, arkasında yeni bir delik bırakır. İki malzeme birleştirildiğinde n tarafındaki elektronlar eklemi geçerek p tarafındaki deliklere dolar. Böylece eklemin p tarafında negatif, n tarafında pozitif bir yük katmanı oluşur. Bu katman fakirleşmiş bölgedir (depletion region) ve elektronların karşıya geçmek için aşması gereken bir potansiyel bariyer yaratır.

Dışarıdan gerilim uygulamak (kutuplama) bu bariyeri değiştirir. İleri kutuplamada anoda artı, katoda eksi uygulanır; fakirleşmiş bölge daralır, bariyer alçalır ve elektronlar devreyi rahatça tamamlar. Ters kutuplamada polarite tersine çevrilir; bölge genişler, bariyer yükselir ve yalnız ihmal edilebilecek kadar küçük bir ters doyma akımı $I_s$ akar. Ters gerilim çok büyütülürse belirli bir $V_Z$ değerinden sonra ters akım aniden artar; buna Zener bölgesi denir. Normal diyotlar bu bölgeden uzakta, güvenli bölgede kullanılır; Zener diyotlar ise tam bu davranıştan yararlanmak için tasarlanır.

Gerçek bir diyotta bariyer yüzünden akım 0 V'ta değil, malzemeye bağlı bir eşik geriliminden sonra hızla artar: silisyumda 0,7 V, germanyumda 0,3 V, galyum arsenitte 1,2 V. Örneğin bir Si diyota 0,6 V ya da 0,69 V uygulanırsa kayda değer akım akmaz, 0,7 V'u geçince akım hızla artar. Bu yüzden gerçek diyot; eşik gerilimi, küçük bir iç direnç ve bir ideal diyotun seri bağlanmasıyla modellenir. Belirli bir çalışma noktasındaki DC direnç $R_D = V_D / I_D$ ile hesaplanır.

Seri diyot devresinde Kirchhoff gerilim yasasından $E = V_D + V_R$ yazılır. Si diyot iletimdeyse $V_D = 0{,}7$ V'tur, kalan gerilim dirence düşer: $V_R = E - 0{,}7$. Devrede tek bir kol olduğu için diyot, direnç ve toplam akım eşittir: $I = V_R / R$. Kaynak ters çevrilirse akım akmaz, direnç üzerinde gerilim oluşmaz ve kaynak gerilimi tamamen diyotun üzerine düşer. Paralel bağlı iki özdeş Si diyotun her biri üzerinde 0,7 V vardır. $E = 10$ V ve $R = 0{,}33$ k$\Omega$ için $V_R = 9{,}3$ V, $I_R = 9{,}3 / 0{,}33 \approx 28$ mA ve her diyottan $14$ mA akar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
