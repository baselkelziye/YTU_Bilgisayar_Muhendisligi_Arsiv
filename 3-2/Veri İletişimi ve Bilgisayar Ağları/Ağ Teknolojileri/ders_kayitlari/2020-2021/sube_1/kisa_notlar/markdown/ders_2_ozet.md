# Ders 2 Çalışma Özeti: Yönlendirme Algoritmaları: Optimallik İlkesi, Distance Vector, Link State ve Hiyerarşik Yönlendirme

## Genel Konular

- Routing (yönlendirme) ve forwarding (iletme) ayrımı
  - Routing, bir ağ cihazının kendisine gelen paketin bir sonraki adımda hangi hatta gönderileceğine karar vermesidir. Bu kararı üreten yapıya routing algoritması denir.
  - Routing, karar için gereken bilginin toplanması ve bu bilgiye göre karar verilmesidir. Forwarding ise kararın uygulanmasıdır: paket bir hattın tamponundan alınır, çıkış hattının tamponuna konur.
  - Hoca bu ilişkiyi işletim sistemlerindeki scheduler ve dispatcher ilişkisine benzetti: scheduler sıradaki prosesi seçer, dispatcher bu seçimi uygular.
  - Slaytta routing "ağ yollarını keşfetme süreci", forwarding "paketlerin bir yol boyunca gönderilmesi" olarak tanımlanır (ekrandan, 00:15:00).
- Routing algoritmasının görevleri ve ölçütleri
  - Ağ, düğümlerden ve bağlantılardan oluşan bir graf olarak modellenir.
  - Neyin optimize edileceğine karar verilir: verimlilik (hat kapasitesinin kullanımı), adalet, maliyet, hız, güvenilirlik vb.
  - ISP'ler arasında IXP'ler (Internet Exchange Point) üzerinden geçişin bir parasal maliyeti olabilir; bu da bir ölçüttür.
  - Algoritma hat bilgilerini toplar ve güncel tutar, seçilen metriğe göre optimizasyon yapar, topolojideki değişikliklere (arızalar) uyum sağlar.
  - Proaktif algoritma yol bilgisini ihtiyaç doğmadan, periyodik olarak toplar. Reaktif algoritma bilgiyi ihtiyaç anında toplar.
- Optimallik ilkesi (optimality principle) ve sink tree
  - En iyi bir yolun her parçası da en iyi yoldur. Bir yönlendiriciye giden en iyi yolların birleşimi sink tree adlı bir ağaçtır (ekrandan, 00:20:00).
  - Slayttaki örnekte B'den M'ye en iyi yol B-C-J-N-M ise, bu yolun J-N ya da N-M gibi parçaları da en iyidir. Öyle olmasaydı daha iyi parça kullanılarak daha iyi bir toplam yol bulunurdu.
  - Topolojideki her yönlendirici ve host kendini kök kabul ederek kendi sink tree'sini oluşturur. Topolojide tek bir sink tree yoktur.
  - Bağlantılar başlangıçta çift yönlü ve iki yönde aynı maliyetli kabul edilir. Gerçekte iki yönün maliyeti farklı olabilir (ör. uyduya gönderim pahalı, uydudan alım ucuz).
- En kısa yol algoritması (Dijkstra)
  - Her bağlantıya negatif olmayan bir ağırlık atanır. En kısa yol, toplam ağırlığı en düşük olan yoldur (ekrandan, 00:25:00).
  - Ağırlık kilometre cinsinden mesafe değil, bir maliyettir: para, gecikme, bant genişliği, güvenilirlik vb.
  - Bütün ağırlıklar 1 alınırsa en kısa yol en az hop sayılı yoldur. Örnekte B'den M'ye yol 4 hop'tur (C 1, J 2, N 3, M 4).
  - Algoritmanın adımları: kaynaktan başla, diğer düğümlerin mesafesini sonsuz yap, mesafeleri gevşet (relax), en düşük mesafeli düğümü ağaca ekle, bütün düğümler ağaca girene kadar tekrarla (ekrandan, 00:25:00).
- Flooding (taşkın)
  - Gelen paket, geldiği hat dışındaki bütün hatlardan gönderilir (ekrandan, 00:30:00).
  - Paketi topolojideki herkese, her türlü arıza ve çökmeye rağmen ulaştıran en güvenilir yöntemdir; ama en verimsizdir, ağı aşırı yükler.
  - Yeni routing algoritmalarının teslim oranı gibi ölçütlerle kıyaslandığı temel referans algoritmadır.
  - Optimizasyon 1: paket geldiği hatta geri gönderilmez.
  - Optimizasyon 2: düğümler daha önce gönderdikleri paketleri bir tamponda tutar, aynı paket tekrar gelirse göndermez. Bunun için her pakette benzersiz bir kimlik (sıra numarası) olmalıdır.
  - Yerel ağlardaki karşılığı broadcast storm'dur. Akıllı routing algoritmalarının çoğu kontrollü bir flooding ile başlar, sonra daha seyrek mesajlaşmaya geçer.
- Distance vector routing (Bellman-Ford)
  - İnternetin ilk tasarım döneminde ortaya atıldı; Bellman ve Ford birbirinden bağımsız ve benzer zamanda çalıştığı için Bellman-Ford adıyla bilinir.
  - Dağıtık (distributed) bir algoritmadır: en kısa yol hesabı düğümler arasında bölünür (ekrandan, 00:45:00).
  - Adımlar: her düğüm komşularına olan bağlantı mesafelerini bilir; bildiği en düşük mesafelerden oluşan vektörü bütün komşularına duyurur; gelen vektörlerle kendi vektörünü günceller; bu işlem periyodik olarak tekrarlanır.
  - Merkezi routing ile karşılaştırma: merkezde bütün topoloji bilinir ve her düğümün sink tree'si hesaplanıp dağıtılır. Küçük ve sabit topolojide uygundur; büyük ve sık değişen topolojide ölçeklenmez ve geç tepki verir. Dağıtık yaklaşımda ise düğüm yalnız çevresini görür.
- Count-to-infinity sorunu
  - Düğüm, komşusundan gelen vektördeki değerlerin hangi yol üzerinden oluştuğunu bilmez; yalnız doğrudan komşularıyla ilgili değerlerden emindir.
  - İyi haber hızlı yayılır, kötü haber yavaş yayılır (ekrandan, 00:50:00).
  - Pratikteki çözüm: hop sayısı 16 olursa hedef erişilemez (sonsuz) kabul edilir.
  - Bu sorun yüzünden distance vector bir kenara konuldu ve link state routing geliştirildi.
- Link state routing
  - Distance vector'a alternatiftir: daha çok hesaplama, ama daha basit dinamikler. İnternette OSPF ve IS-IS olarak kullanılır (ekrandan, 01:15:00).
  - Her düğüm komşularıyla ilgili bilgiyi LSP'lerle (Link State Packet) kontrollü flooding ile yayar; bütün düğümler ağ grafının tamamını öğrenir. Sonra her düğüm Dijkstra'yı çalıştırıp kendi sink tree'sini hesaplar.
  - LSP'de düğümün komşuları ve bağlantı ağırlıkları ile sequence ve age alanları bulunur (ekrandan, 01:20:00).
  - Sequence numarası eski ve yeni paketlerin karışmasını önler; age (TTL) alanı paketin ağda sonsuza kadar dolaşmasını engeller.
  - Yeni LSP'ler geldikleri hatta onaylanır (acknowledge) ve diğer hatlara iletilir: güvenilir ve kontrollü flooding.
  - Her düğüm topolojinin tamamını bildiği için count-to-infinity oluşmaz; hesaplama yükü düğümlere dağıtılmıştır.
  - Güncelleme sıklığı kritik bir ayardır: çok sık güncelleme flooding'e dönüşür, çok seyrek güncelleme değişiklikleri kaçırır.
- Hiyerarşik routing
  - Ağ bölgelere (region) ayrılır. Düğüm kendi bölgesindeki her düğüm için bir kayıt, diğer bölgelerin her biri için tek bir kayıt tutar.
  - Slayttaki örnekte 5 bölgede 17 yönlendirici vardır; 1A'nın düz tablosu 17, hiyerarşik tablosu 7 kayıttır (ekrandan, 01:30:00).
  - Hesaplama işi ve tablo boyu küçülür, ama yollar düz routing'e göre biraz uzayabilir.
- Broadcast, multicast ve anycast routing
  - Broadcast: bilgi bütün düğümlere gönderilir. Reverse path forwarding'de yayın ileri yönde yapılır, yol bilgisi geri yönde kurulur.
  - Multicast: bilgi grup adı verilen bir alt kümeye gönderilir. Yoğun (dense) durumda her kaynak ve her grup için ayrı ağaç kurulur (ekrandan, 01:35:00); seyrek (sparse) durumda core-based tree adlı ortak bir omurga ağacı kullanılır.
  - Anycast: paket grubun herhangi bir (en yakın) üyesine gönderilir (ekrandan, 01:40:00). Araçlar arası haberleşmede (coğrafi anycast), DNS gibi eşdeğer sunucularda yük dengeleme ve hata toleransı için kullanılır.
- Ad hoc ağlar ve distance vector'ın yeniden kullanımı
  - Ad hoc ağ önceden tasarlanmamış, düğümlerin açılmasıyla kablosuz bağlantılarla kendiliğinden oluşan ağdır.
  - Distance vector'ın basitliği nedeniyle kablosuz sensör ağlarında AODV (Ad hoc On-demand Distance Vector) gibi biçimleri kullanılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Topolojide birden fazla sink tree vardır
  - Her düğüm kendini başlangıç kabul ederek kendi ağacını kurar; hoca "bunu hiçbir zaman unutmayın" dedi.
- Ağırlık bir maliyettir, fiziksel mesafe değildir
  - Hoca bunu "kesinlikle ve kesinlikle" kilometre cinsinden düşünmeyin diye vurguladı. Maliyet para, gecikme, bant genişliği, hata oranı olabilir; en temel ölçü hop sayısıdır.
- Flooding önemli bir algoritmadır
  - Hem en güvenilir yöntemdir, hem karşılaştırma için temel algoritmadır, hem de akıllı algoritmaların başlangıç aşamasıdır. Basit dokunuşlarla kontrollü hale getirilebilir.
- Distance vector'da komşudan gelen vektördeki değerlerin çoğu güvenilir değildir
  - Örnekte A'nın gönderdiği vektörde yalnız kendine (0) ve doğrudan komşularına olan değerler güvenilirdir; geri kalanı komşulardan gelen bilgiyle hesaplanmıştır.
- Distance vector algoritmasını "nasıl düzeltirim" diye uğraşmayın
  - Algoritma tasarlandığı haliyle, hatalarıyla anlatılır; düzeltmeler sonraki algoritmalarda görülür. Yine de ad hoc ve sensör ağlarında yeniden karşınıza çıkar.
- Eski, kenara konmuş algoritmalar yeni koşullarda tekrar kullanılabilir
  - Distance vector'ın sensör ağlarında yeniden kullanılması buna örnektir.

## Kısa Tekrar Notları

- Routing karar verir, forwarding kararı uygular (scheduler/dispatcher benzetmesi).
- Routing algoritması bilgiyi toplar, metriğe göre optimize eder, değişikliğe uyum sağlar; proaktif ya da reaktif olabilir.
- Optimallik ilkesi: en iyi yolun her parçası da en iyi yoldur; bir hedefe giden en iyi yolların birleşimi sink tree'dir.
- Dijkstra: negatif olmayan ağırlıklar; ağırlıklar 1 ise en kısa yol en az hop'lu yoldur.
- Flooding: en güvenilir, en verimsiz; geldiği hatta geri göndermeme ve benzersiz kimlikle tekrarları eleme ile kontrol edilir.
- Distance vector: dağıtık; komşulara vektör duyurulur, gelen vektörlerle güncellenir; count-to-infinity sorunu vardır, sonsuz = 16 hop.
- Link state: LSP ile kontrollü flooding, herkes bütün grafı öğrenir, herkes Dijkstra çalıştırır; OSPF ve IS-IS.
- LSP'de sequence (eski/yeni ayrımı) ve age/TTL (sonsuz dolaşmayı önleme) alanları vardır.
- Hiyerarşik routing: kendi bölgen için ayrıntılı, diğer bölgeler için tek kayıt; örnekte 17 kayıt yerine 7.
- Broadcast herkese, multicast gruba, anycast grubun herhangi bir (en yakın) üyesine gönderir.

## Detaylı Açıklamalar

- Routing ve forwarding
  - Ağ birbirine bağlı cihazlardan oluşur ve her cihaz, kendisine gelen paketin bir sonraki adımda nereye gideceğine karar vermek zorundadır. Bu karar verme işi routing, kararın uygulanması forwarding'dir. Routing algoritması hangi metriği optimize ettiğini bilmelidir; slayttaki notta adalet ile verimliliğin çatışabileceği belirtilir (ekrandan, 00:15:00). Algoritma ayrıca topolojideki arızalara uyum sağlamalıdır.
- Optimallik ilkesi
  - Slayttaki ağda A'dan O'ya kadar adlandırılmış düğümler vardır ve B'ye giden en iyi yolların sink tree'si çizilmiştir (ekrandan, 00:20:00). İlkenin kanıtı çelişkiyle yapılır: en iyi yolun bir parçası en iyi değilse, o parçanın yerine daha iyisi konarak daha iyi bir toplam yol elde edilirdi. Bu ilke sayesinde iki nokta arasında en iyi yol bulunduğunda, yol üzerindeki ara düğümlerin yönlendirmesi de bulunmuş olur. A, C, J ya da E kök alınsaydı sink tree farklı olurdu.
- Dijkstra ve hop sayısı
  - Ağırlıklar eşitse B'den M'ye yol C (1 hop), J (2 hop), N (3 hop), M (4 hop) üzerinden 4 hop'tur. Kavramsal tasarımda önce hop ile başlanır, sonra güvenilirlik, güvenlik ve tek yönlü maliyet farkları (uydu yukarı bağlantısı pahalı, aşağı bağlantısı ucuz) gibi ağırlıklar işin içine katılır. Dijkstra'nın adımlarının ayrıntısı algoritma derslerinden bilindiği varsayılarak geçildi.
- Flooding'in optimizasyonu
  - Optimallik ilkesi slaytındaki ağ üzerinden anlatıldı: B'nin iki, D'nin dört komşusu vardır. Kontrolsüz flooding'de D her geleni dört yöne gönderir. Paket geldiği hatta geri gönderilmezse D, E'den gelen paketi yalnız diğer komşularına gönderir. Ama paket topolojide dolaşıp başka bir yoldan tekrar D'ye gelebilir; bu yüzden düğüm daha önce gönderdiği paketleri tamponda tutar ve tekrar gelen paketi göndermez. Bunun için paketin benzersiz bir kimliği olmalıdır. Slayttaki not, hop sınırı kullanılsa bile flooding'in üstel biçimde büyüyebileceğini belirtir (ekrandan, 00:30:00).
- Merkezi ve dağıtık routing
  - Merkezi yaklaşımda bir koordinatör bütün topoloji bilgisini toplar, her düğüm için sink tree'yi çevrim dışı hesaplar ve dağıtır. Topoloji küçük ve seyrek değişiyorsa uygundur; bazı sabit topolojilerde yollar tasarım sırasında (by design) elle bile belirlenebilir. İnternet ölçeğinde bu mümkün değildir: topoloji bilgisini merkeze taşımak için bile routing gerekir ve dağıtım bitmeden topoloji değişir. Çözüm böl ve yönet yaklaşımıyla dağıtık routing'dir. Hoca bunu İstanbul'dan Ankara'daki bir adrese gitmeye benzetti: yola çıkarken Ankara'daki sokağı değil, Ankara'ya nasıl çıkılacağını sorarsınız.
- Distance vector örneği
  - Slayttaki topolojide A'dan L'ye 12 düğüm vardır; hesap J açısından yapılır. J'nin komşuları A, I, H ve K'dır; J'nin ölçtüğü gecikmeler JA = 8, JI = 10, JH = 12, JK = 6'dır. A'dan gelen vektör hoca tarafından okunmuştur: A 0, B 12, C 25, D 40, E 14, F 23, G 18, H 17, I 21, J 9, K 24, L 29. J, B'ye yolu şöyle hesaplar: A üzerinden 12 + 8 = 20, I üzerinden 36 + 10 = 46, H üzerinden 31 + 12 = 43, K üzerinden 28 + 6 = 34; en küçüğü 20 (A üzerinden). C için: 25 + 8 = 33, 18 + 10 = 28, 19 + 12 = 31, 36 + 6 = 42; en küçüğü 28 (I üzerinden).
  - <!-- BELİRSİZ: Bu örneğin slaytı (I, H, K vektörleri ve J'nin yeni tablosunun tamamı) eldeki karelerde yok; değerler altyazıdan alındı. -->
  - Ders sonrası not: Hoca B'nin I üzerinden maliyetini "36 artı 8, 44" diye okudu; J'nin I'ya gecikmesi 10 olduğu için doğrusu 36 + 10 = 46'dır. En küçük değer (20, A üzerinden) değişmez.
- Count-to-infinity
  - Slayttaki doğrusal topolojide A-B-C-D-E sırayla bağlıdır (ekrandan, 00:50:00). A ağa katıldığında haber her değişimde bir hop ilerler; 4 değişimden sonra B, C, D, E'nin A'ya uzaklıkları 1, 2, 3, 4 olur. A'nın bağlantısı koptuğunda ise B, C'nin bildirdiği 2'ye güvenip uzaklığı 3 yapar; ardından C 4, B 5, C 6, B 7 diye değerler yavaşça artar. Slayttaki tablo (B, C, D, E): başlangıç 1 2 3 4; 1. değişim 3 2 3 4; 2. değişim 3 4 3 4; 3. değişim 5 4 5 4; 4. değişim 5 6 5 6; 5. değişim 7 6 7 6; 6. değişim 7 8 7 8. Ağın kaç hop genişliğinde olduğu bilinmediği için sonsuz, o dönemin topoloji boyutları düşünülerek 16 hop olarak sabitlenmiştir.
- LSP örneği
  - Slayttaki ağda A, B, C, D, E, F düğümleri ve bağlantı ağırlıkları vardır: A-B 4, A-E 5, B-C 2, B-F 6, C-D 3, C-E 1, D-F 7, E-F 8. Her düğümün LSP'si sequence, age ve komşu-ağırlık listesinden oluşur; örneğin B'nin LSP'si A 4, C 2, F 6'dır (ekrandan, 01:20:00).
  - Sequence olmazsa düğüm eski ve yeni LSP'leri karıştırıp yanlış bir sink tree hesaplayabilir. Age alanı ise paketin döngüde sonsuza kadar dolaşmasını önler. Hoca TTL değeri sıfıra inen paketin işlenmeden bırakılmasının teknik olarak "drop" olduğunu açıkladı.
- Hiyerarşik routing örneği
  - Slayttaki ağda Region 1'de 3, Region 2'de 4, Region 3'te 2, Region 4'te 3, Region 5'te 5 yönlendirici vardır. 1A'nın düz tablosunda 17 kayıt, hiyerarşik tablosunda 1A, 1B, 1C ile 2, 3, 4, 5 bölgeleri için 7 kayıt bulunur (ekrandan, 01:30:00). Region 5'e en iyi çıkış 1C'dir (4 hop); ama düz tabloda 5C'ye 1B üzerinden gidilir. Hiyerarşik tabloda 5C'ye de 1C üzerinden gidildiği için yol biraz uzayabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
