# Ders 10 Çalışma Özeti: Protokol Güvenliği Tekrarı ve Servis Engelleme (DoS) Saldırıları

## Genel Konular

- Ağ protokollerinin güvenlik açısından tekrarı
  - Ethernet (MAC alt katmanı) tasarımında gizlilik (confidentiality), kimlik doğrulama (authentication) ve bütünlük (integrity) için hiçbir tedbir yoktur.
  - ARP, IP adresini MAC adresine çevirir; yerel ağa yayın (broadcast) yapıp "Bu IP kimin?" diye sorar (ekrandan, 00:10:00). Kötü niyetli bir host başka bir host adına cevap verebilir.
  - Gratuitous ARP: hostlar ilk iletişimdeki gecikmeyi azaltmak için kendi IP-MAC eşlemelerini kendiliğinden duyurur. Saldırgan başka IP'ler için kendi MAC adresini duyurursa paketler hiç sorgu yapılmadan ona gider.
  - IP'de yalnız hedef adres yönlendirme için önemlidir; kaynak adresi gönderen yazar, bu yüzden sahte (spoofed) olabilir. Başlıktaki kontrol toplamı kriptografik değildir; saldırgan paketi değiştirip toplamı yeniden hesaplayabilir.
  - BGP ile servis sağlayıcılar ağlarını duyurur; kimlik doğrulama yoktur, başkasının ağını duyurmak mümkündür ve çoğu zaman operatör hatasıyla olur (ekrandan, 00:15:00). Pakistan'daki hatalı güncellemenin YouTube erişimini dünya çapında kesmesi örnek verildi.
  - TCP, güvenilir olmayan IP üzerinde sıralı ve güvenilir aktarım sağlar; bağlantı 3 yollu el sıkışma (3-way handshake) ile kurulur.
  - DNS rebinding ve DNSSEC slaytları sonraki derse bırakıldı.
- İnternete bağlı her sistem her an tehdit altındadır
  - Saldırı Ethernet, IP, TCP ya da uygulama seviyesinde olabilir. Hepsinden korunmak mümkün değildir; zararı azaltmak için taşıma katmanında kriptografiye dayalı haberleşme (TLS, Transport Layer Security) gerekir.
- Servis engelleme (Denial of Service, DoS) saldırıları
  - Amaç: büyük bir siteyi ağ trafiğine boğarak gerçek isteklere cevap veremez hale getirmek (ekrandan, 00:20:00).
  - Ölçüt: saldırgan az kaynak (işlemci, bellek, bant genişliği) harcamalı, ama kurbanın işlemesi pahalı olmalı.
  - İki kategori: tasarım hatasından doğan (bug) saldırılar, örneğin kısa isteğe uzun cevap ya da basit isteğe ağır işlem; ve sel (flood) saldırıları, yani hedefin bant genişliğinin çok üstünde trafik üretmek (genelde botnet ile).
  - Her katmanda (link, IP, TCP/UDP, uygulama) olabilir.
- SYN flood saldırısı
  - TCP el sıkışmasında sunucu SYN aldıktan sonra $SN_C$ ve $SN_S$ değerlerini saklar ve ACK bekler (ekrandan, 00:25:00).
  - Bu yarım açık bağlantıların tutulduğu alana backlog kuyruğu denir. Sahte IP'lerden gelen SYN'ler kuyruğu doldurur; üçüncü paket hiç gelmez, zaman aşımı dakikalar mertebesindedir ve gerçek istemciler bağlanamaz.
  - Kötü çözümler: backlog'u büyütmek (o da kolayca dolar), zaman aşımını kısaltmak (uzak ve yavaş gerçek istemciler bağlanamaz). Gerçek çözüm: el sıkışma bitene kadar durum tutmamak (ekrandan, 00:30:00).
- SYN cookie
  - Fikir: $SN_C$ ve $SN_S$'yi saklamak yerine durumu istemciye bir "cookie" olarak göndermek (ekrandan, 00:35:00).
  - $L = MAC_{key}(SAddr, SPort, DAddr, DPort, SN_C, T)$; anahtar açılışta rastgele seçilir. $T$, 64 saniyede bir artan 5 bitlik sayaçtır. $SN_S = (T \,\|\, mss \,\|\, L)$.
  - Dürüst istemci $AN = SN_S$, $SN = SN_C + 1$ ile ACK gönderir; sunucu ancak $SN_S$ geçerliyse soket için yer ayırır.
  - Bedeli sürekli kriptografik hesaptır; bu yüzden backlog doluluğu bir eşiği geçince açılır, rahatlayınca kapatılır.
- Amplification (kuvvetlendirme) saldırıları
  - Botlar açık DNS çözücülere (open DNS resolver) kaynak adresi kurbanın adresi olan sahte sorgular yollar; büyük cevaplar kurbana yağar. Soru ile cevap arasında 60-70 kat fark olabilir.
  - Açık DNS çözücü: gelen her isteği kontrol etmeden cevaplayan DNS sunucusu.
  - UDP'de bağlantı kurulumu olmadığından kuvvetlendirme kolaydır. DNS'te ANY sorgusu bir alan adının bütün kayıtlarını, NTP'de MONLIST son 600 istemcinin listesini döndürür (ekrandan, 00:40:00).
  - Büyüklük örnekleri: 2013'te DNS ile 300 Gbps, 2014'te 4500 NTP sunucusuyla 400 Gbps; Memcached'de istek ile cevap arasında 50 bin kata kadar fark.
- Flooding ve IoT botnetleri (Mirai)
  - Router, yazıcı, kamera, set üstü kutu gibi internete bağlı cihazlar ele geçirilip SYN, ACK, UDP, GRE seli için kullanılır.
  - Akış: internet taranır, cihazlar raporlanır, cihaza göre ele geçirme betiği üretilir, ele geçirilenlere saldır/dur, hedef IP, saldırı tipi ve süre komutları gönderilir.
  - Ele geçirme fabrika çıkışı varsayılan şifreler ve yaygın şifrelerden oluşan büyük bir veritabanıyla yapılır (ekrandan, 00:50:00). Yaklaşık 600 bin cihaz ele geçirildi.
  - Yönetim portunu değiştirmek (22 yerine 2222, 23 yerine 2323 gibi) çözüm değildir; portlar cihaz kılavuzunda yazar ve port taramasıyla bulunur.
  - Hedeflerden biri, Mirai ayrıntılarını yayımlayan bir güvenlik blogu oldu; DDoS içerik sansürü için kullanılır.
- Savunmalar
  - Google Project Shield: önde güçlü proxy'ler el sıkışmanın tamamlanıp tamamlanmadığını kontrol eder, yalnız ACK gönderenleri siteye iletir (ekrandan, 00:55:00).
  - Saldırganlar bunun üzerine gerçek IP ile tam bağlantı kurup HTTPS üzerinden büyük dosyaları tekrar tekrar ister; ama bu kez botların gerçek adresi görünür ve engellenebilir ya da hızı sınırlanabilir.
  - GitHub saldırısı (1,35 Tbps): kullanıcıların tarayıcısına enjekte edilen bir JavaScript, bu tarayıcıları GitHub'a trafik üreten bir orduya çevirdi.
  - İstemci bulmacası (client puzzle): sunucu $C$ gönderir, istemci $LSB_n(\text{SHA-1}(C \| X)) = 0^n$ olacak $X$'i bulur (ekrandan, 01:00:00). İstemci için yaklaşık $2^n$ iş, sunucu için tek SHA-1.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ethernet, ARP, IP ve BGP'de tasarımdan gelen güvenlik yoktur
  - Kimlik doğrulama ve bütünlük olmadığından taklit, araya girme ve sahte duyuru mümkündür; güvenlik ancak üst katmanda kriptografiyle sağlanır.
- İyi bir DoS saldırısı saldırgana ucuz, kurbana pahalıdır
  - Bir saldırıyı DoS saldırısı olarak değerlendirmenin temel kriteri bu asimetridir.
- SYN flood bant genişliğinden bağımsızdır
  - Gigabitlerce bant genişliği olan bir sunucu bile kısa sürede hizmet veremez hale gelebilir; tedbir alınmamışsa bugün de geçerlidir.
- SYN cookie bugün aktif olarak kullanılır
  - İstemci tarafında değişiklik gerektirmez, işletim sistemi güncellemesiyle eklenebilir; işlem yükünü dengelemek için eşiklerle açılıp kapatılır (ör. %70 dolulukta aç, %30'da kapat).
- Amplification en tehlikeli saldırı türüdür
  - Yanlış yapılandırılmış sunucular ve IP sahteciliğine izin veren ağlar küçük kaynakla dev trafik üretilmesine yol açar.
- Port değiştirmek güvenlik sağlamaz
  - Cihaz kılavuzları çevrimiçidir ve port taraması açık portu SYN/SYN-ACK ile bulur.
- İstemci bulmacası iyi fikir ama pratikte kullanılmıyor
  - Hem istemci hem sunucuda protokol değişikliği ister ve pille çalışan mobil istemcilerin enerjisini tüketir.

## Kısa Tekrar Notları

- Ethernet: gizlilik, kimlik doğrulama, bütünlük yok.
- ARP: broadcast sorgu + gratuitous ARP; doğrulama yok, taklit kolay.
- IP: kaynak adres sahte olabilir; başlık toplamı kriptografik değil.
- BGP: kimlik doğrulama yok; başkasının ağı duyurulabilir (YouTube-Pakistan örneği).
- Güvenlik için taşıma katmanında TLS.
- DoS = saldırgana ucuz, kurbana pahalı; bug tipi ve flood tipi; her katmanda olabilir.
- SYN flood: sahte IP'li SYN'ler backlog'u doldurur; büyütmek ya da zaman aşımını kısaltmak çözüm değil.
- SYN cookie: $SN_S = (T \| mss \| L)$, $L = MAC_{key}(\ldots, SN_C, T)$, $T$ 5 bit, 64 s'de bir artar; durum ancak geçerli ACK ile tutulur.
- Amplification: sahte kaynak = kurban; DNS ANY, NTP MONLIST, Memcached; UDP'de kolay.
- Mirai: IoT cihazları varsayılan şifrelerle ele geçirilir; port değiştirmek işe yaramaz.
- Project Shield: el sıkışmayı tamamlayanları ileten proxy; saldırgan tam bağlantıya geçerse gerçek IP görünür.
- Client puzzle: $LSB_n(\text{SHA-1}(C\|X)) = 0^n$; istemciye $2^n$, sunucuya 1 hash; pratikte kullanılmıyor.

## Detaylı Açıklamalar

- Ders, önceki haftada işlenen ağ protokollerinin güvenlik açısından kısa bir tekrarıyla başladı. Ethernet'te bütün hostların trafiği dinleyebildiği bus yapısı, anahtarlamalı Ethernet ile kısmen iyileştirilmişti; ama protokol tasarımında gizlilik, kimlik doğrulama ve bütünlük için hiçbir mekanizma yoktur. ARP'de "Bu IP adresinin sahibi kim?" sorusu herkese yayınlanır ve yalnız sahibinin cevap vermesi beklenir; kötü niyetli bir host da cevap verebilir ve araya girme (man-in-the-middle) saldırısı yapabilir. Gratuitous ARP ise hostların IP-MAC eşlemelerini kendiliğinden duyurmasıdır; saldırgan başka IP'ler için kendi MAC adresini duyurursa iletişim sorgusuz ona yönlenir.
- IP'de yönlendirme için yalnız hedef adres kullanılır; kaynak adres alanına gönderen istediğini yazabilir. Başlıktaki kontrol toplamı yalnız bit bozulmasını yakalamak içindir; saldırgan başlığı değiştirip toplamı güncelleyebilir. BGP'de servis sağlayıcıların ağ duyuruları doğrulanmadığından, bir operatörün hatası bütün internetteki yönlendirmeyi etkileyebilir.
- DoS saldırısında saldırgan küçük bir kaynak harcar, kurbanda büyük kaynak tüketimi tetikler. "Bug" tipinde protokol tasarımındaki asimetriden (kısa istek, uzun cevap ya da ağır işlem) yararlanılır; "flood" tipinde hedefin bağlantı kapasitesinin çok üstünde trafik, genelde botnetlerle, üretilir.
- SYN flood'da sunucu her SYN için küçük bir kayıt (iki sıra numarası) tutar, ama bu kayıtların sayısı sınırlıdır. Örneğin 1000 yer varsa sahte IP'lerden gelen 1001 SYN kuyruğu doldurur; zaman aşımı dakikalar mertebesinde olduğundan (örnekte 3 dakika) her 3 dakikada bir yer açılır, bu sırada hem sahte hem gerçek istekler gelmeye devam eder ve sunucu fiilen hizmet veremez.
- SYN cookie'de sunucu sıra numarasını $SN_S = (T \| mss \| L)$ olarak kurar; $L$, istemciden gelen adres/port bilgileri, $SN_C$ ve zaman sayacı $T$ üzerinden yalnız sunucunun bildiği bir anahtarla hesaplanan mesaj doğrulama kodudur (MAC). İstemci bu değeri açmaz, yalnız ACK'te geri gönderir; bu yüzden anahtarı paylaşmaya gerek yoktur. Üçüncü paket gelince sunucu aynı hesabı tekrarlar; değerler tutarsa istemci dürüsttür ve ancak o zaman bağlantı durumu tutulur. 5 bitlik sayaç 64 saniyede bir arttığı için $2^5 \cdot 64 = 2048$ saniyede (yaklaşık 34 dakika) başa döner.
- Amplification saldırısında bot, açık DNS çözücülere "example.com'un bütün kayıtları" gibi küçük bir sorgu gönderir ve kaynak adres olarak kurbanın adresini yazar. Çok sayıda sunucudan gelen büyük cevaplar kurbanın bant genişliğini tüketir; kurban paketleri ancak geldikten sonra atabilir, gelişini engelleyemez. 2013'teki 300 Gbps'lik DNS saldırısında 31 bin yanlış yapılandırılmış açık çözücü kullanıldı; 2014'te yalnız 4500 NTP sunucusuyla 400 Gbps'e çıkıldı, yani yaklaşık yedide bir sunucuyla yüzde 30 daha büyük saldırı.
- Mirai botnetinde saldırganlar internetteki IoT cihazlarını tarayıp varsayılan şifrelerle ele geçirdi ve yönettikleri bu cihazlara saldırı tipi, hedef ve süre komutları gönderdi. Cihazların yönetim portunu değiştirmek işe yaramaz, çünkü portlar kılavuzlarda yazar ve taranarak bulunur.
- Google Project Shield, önde duran yüksek kapasiteli proxy'lerle yalnız el sıkışmasını tamamlayan bağlantıları siteye iletir; sahte IP'li botlar üçüncü paketi gönderemez. Saldırganlar gerçek IP ile tam bağlantı ve HTTPS üzerinden büyük içerik istemeye geçince bu kez botların adresleri ortaya çıkar ve engellenebilir. Hoca bunu "hırsız-polis oyunu" diye niteledi.
- İstemci bulmacasında sunucu her istekte yeni bir $C$ gönderir; istemci $C\|X$'in SHA-1 özetinin son $n$ biti sıfır olacak bir $X$ bulmalıdır. Bu, istemci için yaklaşık $2^n$ deneme (1 GHz çekirdekte 0,3 s) sürer, sunucu ise tek bir SHA-1 ile kontrol eder; $n$ saldırının şiddetine göre ayarlanabilir. Protokol değişikliği gerektirmesi ve mobil istemcilerin pilini tüketmesi yüzünden pratikte kullanılmaz.
- Ders sonrası notlar (büyük olasılıkla):
  - Hoca IP başlık kontrol toplamını CRC tipi olarak andı; IPv4 başlık toplamı büyük olasılıkla 16 bitlik birler tümleyeni toplamıdır, CRC Ethernet çerçevesinde (FCS) kullanılır. Sonuç değişmez: ikisi de kriptografik değildir.
  - Hoca Google DNS sunucularını "4444 veya 8888" diye söyledi; doğru adresler 8.8.8.8 ve 8.8.4.4'tür.
  - Hoca Ekim 2016'daki büyük kesintiyi (1,2 Tbps) Memcached'e bağladı; ekrandaki Wall Street Journal haberi (21 Ekim 2016) büyük olasılıkla Mirai botnetiyle DNS sağlayıcısı Dyn'a yapılan saldırıdır. Memcached kuvvetlendirmesi büyük olasılıkla 2018'deki 1,35 Tbps'lik GitHub saldırısında kullanıldı; hocanın anlattığı JavaScript enjeksiyonlu GitHub saldırısı büyük olasılıkla 2015'teki ayrı bir olaydır.
  - GRE'nin açılımı Generic Routing Encapsulation'dır; büyük olasılıkla bir tünelleme protokolüdür, yönlendirme bilgisini yayan bir protokol değildir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
