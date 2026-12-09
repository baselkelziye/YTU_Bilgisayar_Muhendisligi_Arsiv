# Ders 5 Çalışma Özeti: Ağlar Arası Bağlantı (Internetworking)

## Genel Konular

- Internetworking (ağlar arası bağlantı)
  - Birden çok ve birbirinden farklı ağı tek, daha büyük bir ağ gibi birleştirmektir (ekrandan, 00:10:00).
  - Slaytta konu beş başlıkta toplanır: ağlar nasıl farklılaşır, ağlar nasıl bağlanır, tünelleme, ağlar arası yönlendirme ve paket parçalama (ekrandan, 00:10:00).
  - Link state ve distance vector gibi yönlendirme algoritmaları tek bir ağın içinde çalışacak biçimde konuşulmuştu. Farklı ağlar arasında geçiş gerektiğinde bu işin nasıl yürüyeceği ayrıca ele alınmalıdır.
- Ağların birbirinden farklılaştığı noktalar
  - Farklar büyük olabilir ve ağları birleştirmeyi zorlaştırır. Slayttaki tablo (ekrandan, 00:20:00):
    - Sunulan servis: bağlantısız ya da bağlantı yönelimli.
    - Adresleme: farklı boyutlar, düz (flat) ya da hiyerarşik.
    - Yayın (broadcast): var ya da yok (multicast da).
    - Paket boyutu: her ağın kendi üst sınırı var.
    - Sıralama: sıralı ya da sırasız teslim.
    - Servis kalitesi (QoS): var ya da yok; çok farklı türleri var.
    - Güvenilirlik: farklı kayıp düzeyleri.
    - Güvenlik: gizlilik kuralları, şifreleme vb.
    - Parametreler: farklı zaman aşımları, akış tanımları vb.
    - Ücretlendirme (accounting): bağlantı süresine, pakete, bayta göre ya da hiç.
  - Ethernet bağlantısızdır; bağlantı yönelimli bir ağdan geçerken paketlerin bir bağlantı (sanal devre) üzerinden taşınması gerekir.
  - Bir ağ en iyi çaba (best effort) ile "olursa olur" mantığıyla çalışırken diğeri QoS garantisi verebilir; ikisi birleştirildiğinde uçtan uca garanti sağlamak zorlaşır.
  - Ağ güvenlik sağlamasa bile üst katmanda şifreleme kullanılarak güvenlik elde edilebilir.
- Ağların bağlanma biçimleri
  - Bridge ve switch gibi cihazlar bağlantı katmanı çerçeveleri üzerinde çalışır; farklı hızlardaki Ethernet bağlantıları arasında geçiş yapabilir.
  - Farklı teknolojideki ağlar ortak bir ağ katmanı (IP) üzerinden router ile bağlanır (ekrandan, 00:25:00).
  - Slayttaki örnek: kaynak 802.11 ağında, ortada MPLS ağı, hedef Ethernet ağında. 802.11 ve Ethernet bağlantısız, MPLS (Multiprotocol Label Switching) bağlantı yönelimlidir. Paket ilk router'da bir sanal devreye (VC) eşlenir; IP baştan sona ortak protokol olarak taşınır.
  - Her router gelen çerçeveden IP paketini çıkarır, sonraki ağın çerçevesine yerleştirir. Ara ağın en büyük paket boyutu daha küçükse paket parçalanmalıdır.
  - IP'den önce IPX, AppleTalk, SNA gibi başka ağ katmanı protokolleri de vardı; zamanla IP baskın hale geldi.
  - IPv4 ile IPv6 bile doğrudan birlikte çalışamaz: IPv4 paketinde IPv6 adresi yazacak bir alan yoktur. Bu yüzden IPv6'ya geçiş uzun yıllardır tamamlanamamıştır.
- Tünelleme (tunneling)
  - İki ağı ortadaki farklı bir ağ üzerinden bağlar; paketler ortadaki ağdan geçerken o ağın paketi içine kapsüllenir (ekrandan, 00:40:00).
  - Slayttaki örnek: Paris ve Londra ofisleri IPv6 kullanır, aradaki ağ IPv4'tür. Paris tarafındaki router IPv6 paketini bir IPv4 paketinin içine koyar ve Londra tarafındaki router'ın IPv4 adresine gönderir. Londra router'ı dış IPv4 başlığını çıkarır ve içindeki IPv6 paketini olduğu gibi teslim eder.
  - İçteki paketin kaynak ve hedef adreslerine dokunulmaz. Yapı daha önce konuşulan overlay ağlara benzer.
  - Tünelin üstüne şifreleme eklenirse bugün çokça kullanılan VPN yapısı elde edilir.
- Ağlar arası yönlendirme
  - Her ağ farklı yönlendirme algoritması ve farklı maliyet ölçütü (gecikme, para, atlama sayısı vb.) kullanabilir. Ağlar farklı işletmecilere aittir ve iç bilgilerini (ör. atlama sayısı) birbirleriyle paylaşmak istemeyebilir.
  - Bu yüzden yönlendirme iki seviyelidir:
    - Ağ içi (intradomain) yönlendirme, yani Interior Gateway Protocol: her ağ kendi içinde istediği protokolü kullanır.
    - Ağlar arası (interdomain) yönlendirme, yani Exterior Gateway Protocol: bütün ağların ortak kullanması gerekir. İnternette bu BGP'dir (Border Gateway Protocol).
  - İnternetteki her bağımsız ağa otonom sistem (AS) denir.
- Paket parçalama (fragmentation)
  - Ağların paket boyutu sınırları farklıdır; büyük paketler parçalanarak gönderilir ve yeniden birleştirilir (ekrandan, 00:45:00).
  - IP paketi en çok 65.535 bayt olabilir.
  - Şeffaf (transparent) parçalama: paket her ağın girişinde parçalanır, aynı ağın çıkışında birleştirilir (G1 parçalar, G2 birleştirir; G3 parçalar, G4 birleştirir).
  - Şeffaf olmayan (non-transparent) parçalama: parçalar yollarına parça olarak devam eder, gerekirse daha da küçük parçalara bölünür; yalnız hedef birleştirir. IP bu yöntemi kullanır; başlıkta "do not fragment" biti ve offset alanı vardır.
  - Path MTU discovery: parçalamadan kaçınmak için yol üzerindeki en küçük MTU bulunur ve paketler bu boyutta gönderilir.
- İnternette ağ katmanı (giriş)
  - Sonraki konular: IPv4, IP adresleri, IPv6, internet kontrol protokolleri, label switching ve MPLS, OSPF (Interior Gateway Routing Protocol), BGP (Exterior Gateway Routing Protocol) (ekrandan, 01:00:00).
  - RFC 1958'deki internet tasarım ilkeleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- İki parçalama yönteminin artıları ve eksileri
  - Şeffaf yöntemde çıkış router'ı (G2) bütün parçaları takip etmek, gelenleri bekletmek ve birleştirmek zorundadır; bu ona ek yük getirir.
  - Daha önemlisi, bütün parçalar aynı çıkış router'ından geçmek zorundadır; ağın başka bir çıkışı kullanılamaz. Bu, yönlendirmeyi kısıtlar.
  - Şeffaf olmayan yöntemin en büyük artısı ara birleştirme noktalarından kurtulmaktır.
  - İki yöntemde de her parça kendi başlığını taşır; gönderilen toplam veri artar, hat verimliliği (utilization) düşer.
  - IP başlığındaki "do not fragment" biti ve offset alanı sınavlarda zaman zaman sorulan bir konudur.
- Path MTU discovery
  - Kaynak parçalamaya izin vermeyen paket gönderir. Paket boyutunu taşıyamayan router paketi düşürür ve kaynağa bir hata (uyarı) mesajı döndürür; kaynak boyutu küçültüp yeniden gönderir.
  - Derste anlatılan örnek: kaynak 1400 baytlık paketle başlar, bir router 1200'e izin verir, sonraki bir router 900'e izin verir; kaynak sonunda 900 baytlık paket gönderir. <!-- BELİRSİZ: ilgili slaytın karesi yok; sayılar altyazıdan alındı. -->
  - Başta biraz gecikme yaratsa da parçalamadan kaçınmayı sağlar.
- RFC 1958 tasarım ilkeleri
  - Hoca bu belgenin okunmasını önerdi.
  - Çalıştığından emin olmadan (test edilip onaylanmadan) bir standardı kesinleştirme.
  - Her şeyi olabildiğince basit tut (Occam'ın usturası: birden çok çözüm varsa basit olanı seç).
  - Aynı işi yapmanın birden fazla yolunu koyma; bu, sorunlara davetiye çıkarır.
  - Modüler ol: katmanlar arasındaki servis sınırları temiz olmalı, bir katman değiştirilebilmeli.
  - Çeşitliliği (farklı iletim teknikleri, farklı uygulamalar) beklemek ve ölçeklenebilir olmak gerekir.
  - Gönderirken kurala sıkı uy, alırken toleranslı ol: gelen verinin her zaman kurala uygun olacağını varsaymak büyük hatadır.
- Gelen veriyi kontrol etmenin önemi
  - Örnek: bir IoT akıllı ev uygulamasında REST API uç noktaları gelen parametrelerin doğru olacağını varsaydığı için en ufak hatalı parametrede sistem çöküyordu. Hata, sürüm farkı ya da kötü niyet her zaman olabilir.

## Kısa Tekrar Notları

- Internetworking: farklı ağları tek büyük ağ gibi birleştirmek; ortak katman IP'dir.
- Ağlar servis türü, adresleme, broadcast, paket boyutu, sıralama, QoS, güvenilirlik, güvenlik, parametreler ve ücretlendirmede farklılaşır.
- Bridge ve switch bağlantı katmanında, router ağ katmanında ağları birleştirir.
- 802.11 ve Ethernet bağlantısız, MPLS bağlantı yönelimli; paket MPLS girişinde sanal devreye eşlenir.
- IPv4 paketi IPv6 adresi taşıyamaz; geçiş için tünelleme kullanılır.
- Tünelleme: paket ortadaki ağın paketine kapsüllenir, tünel sonunda çıkarılır. Tünelleme ve şifreleme birlikte VPN olur.
- Yönlendirme iki seviyelidir: ağ içinde IGP (ör. OSPF), ağlar arasında EGP (internette BGP).
- Şeffaf parçalama: her ağda parçala ve birleştir; bütün parçalar aynı çıkıştan geçmek zorunda.
- Şeffaf olmayan parçalama: yalnız hedef birleştirir; IP bunu kullanır.
- Parçalama başlık yükünü artırır ve verimliliği düşürür.
- Path MTU discovery: parçalamaya izin verilmeyen paket gönderilir, hata mesajıyla boyut küçültülür.
- RFC 1958: çalıştığından emin ol, basit tut, tek yol, modülerlik, çeşitliliği bekle, ölçeklenebilirlik, gönderirken sıkı alırken toleranslı ol.

## Detaylı Açıklamalar

- Farklı ağları birleştirmenin temel sorunu, ağların neredeyse her özelliğinde farklılaşabilmesidir. Bir ağ bağlantısız çalışırken diğeri bağlantı yönelimli olabilir; adresleri farklı uzunlukta ve düz ya da hiyerarşik olabilir; bir ağ broadcast desteklerken diğeri desteklemeyebilir. En sık karşılaşılan sorunlardan biri en büyük paket boyutudur. QoS tarafında bir ağ garanti verirken diğeri yalnız en iyi çabayla çalışıyorsa, bu iki ağdan geçen akış için uçtan uca garanti sağlanamaz. Güvenlik ağ tarafından sağlanmıyorsa haberleşmenin üst katmanında şifreleme kullanılabilir.
- Bu farklılıklara rağmen ağları bağlamanın yolu, her ağın üstünde ortak bir ağ katmanı protokolü çalıştırmaktır. Slayttaki örnekte kaynak 802.11 ağına bağlıdır. Taşıma katmanından gelen veri bir IP paketine konur, bu da 802.11 çerçevesine yerleştirilir. Birinci router çerçeveyi açar, IP paketini çıkarır, onu MPLS ağının çerçevesine koyar; paket burada bir sanal devreye eşlenir. İkinci router IP paketini yeniden çıkarır ve bir Ethernet çerçevesine koyar. Hedefte Ethernet çerçevesinden IP paketi, ondan da taşıma katmanı verisi çıkar. 802.11 çerçevesi Ethernet'in izin verdiğinden büyükse paket bu aşamada parçalanır; slaytta Ethernet tarafında iki küçük paket görülür (ekrandan, 00:25:00).
- IP'nin ortak katman olması bütün sorunları çözmez. IPv4 ile IPv6 bile aynı ailedendir ama birlikte çalışamaz, çünkü IPv4 başlığında bir IPv6 adresini yazacak alan yoktur. Farklı ağ katmanı protokolleri arasında çeviri yapmak her geçiş noktasında ayrı ve karmaşık bir yazılım gerektirir.
- Tünelleme bu sorunu çeviri yapmadan çözer. Paris'teki IPv6 bilgisayarı Londra'daki IPv6 bilgisayarına paket göndermek ister, ama arada yalnız IPv4 ağı vardır. Paris tarafındaki router, IPv6 paketini hiç değiştirmeden bir IPv4 paketinin yük kısmına koyar ve hedef olarak Londra'daki router'ın IPv4 adresini yazar. Ortadaki ağ bu paketi sıradan bir IPv4 paketi gibi iletir. Londra router'ı dış başlığı atar ve IPv6 paketini kendi ağına verir. Aynı yöntemle bir kullanıcı uzaktaki bir ağa bağlanıp trafiğini oradan çıkarabilir; tünele şifreleme eklenince bu bir VPN olur.
- Ağlar arası yönlendirmede her ağın kendi algoritması ve maliyet tanımı olabilir: biri gecikmeyi, biri parayı, biri atlama sayısını maliyet sayabilir. Ayrıca ağlar farklı işletmecilere aittir (ör. farklı mobil operatörler) ve iç yapılarını birbirlerine açmak istemezler. Bu nedenle yönlendirme iki seviyeye ayrılır: her ağın içinde serbestçe seçilen bir Interior Gateway Protocol, ağlar arasında ise herkesin ortak kullandığı bir Exterior Gateway Protocol. İnternette ağlar arası protokol BGP'dir; her bağımsız ağa otonom sistem denir.
- Paket parçalamada iki strateji vardır. Şeffaf parçalamada (slaytın üst kısmı) Network 1'in giriş router'ı G1 paketi yedi parçaya böler, çıkış router'ı G2 bunları birleştirip tek paket olarak sonraki ağa verir; Network 2'de G3 yeniden parçalar, G4 birleştirir. Bu yöntemde G2 her paketin bütün parçalarını takip etmeli, eksikler gelene kadar gelenleri tutmalıdır. Ayrıca bütün parçalar aynı çıkış router'ından geçmek zorundadır. Şeffaf olmayan parçalamada (slaytın alt kısmı) parçalar ağdan parça olarak çıkar, sonraki ağda gerekirse daha da bölünür ve yalnız hedefte birleştirilir (ekrandan, 00:45:00). IP bu yöntemi kullanır ve başlıktaki "do not fragment" biti ile offset alanı sayesinde parçaları hedefte doğru sıraya koyar. Her iki yöntemde de her parçaya ayrı başlık eklendiğinden taşınan toplam veri artar ve verimlilik düşer.
- Path MTU discovery parçalamadan kaçınmanın akılcı yoludur. Kaynak, parçalamaya izin vermeyen bir paket gönderir. Paket boyutunu taşıyamayan router paketi düşürür ve kaynağa bir hata mesajı döndürür. Kaynak boyutu küçültüp yeniden dener. Derste anlatılan örnekte 1400 baytlık paket önce 1200'e, sonra 900'e indirilir ve yol boyunca parçalanmadan iletilir.
- RFC 1958, internetin tasarım ilkelerini anlatır. Hoca bu ilkelerin bugünkü sistemlerde yüzde yüz uygulanmadığını da belirtti: örneğin TCP/IP'nin yeterince modüler olup olmadığı tartışılır ve ICMP'nin hangi katmana ait olduğu sorusuna net cevap vermek zordur. Bu ilkelerin en pratik olanı "gönderirken kurallara sıkı uy, alırken toleranslı ol" ilkesidir. Gelen her verinin doğruluğu kontrol edilmelidir; aksi halde küçük bir hatalı parametre bütün sistemi çökertebilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
