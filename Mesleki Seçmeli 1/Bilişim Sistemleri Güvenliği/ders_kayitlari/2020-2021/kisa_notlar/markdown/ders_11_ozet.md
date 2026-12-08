# Ders 11 Çalışma Özeti: Ağ Saldırılarının Tekrarı ve Ağ Savunması (Ingress Filtering, Firewall, IDS, VPN)

## Genel Konular

- On-path ve off-path saldırgan
  - On-path saldırgan trafiğin aktığı yolun üzerindedir; trafiği izleyebilir, engelleyebilir, değiştirebilir ve olmayan trafik üretebilir.
  - Off-path saldırgan yolun üzerinde değildir. Yol üzerindeki bir sistemi ele geçirerek ya da ARP ve BGP örneklerindeki gibi kötü niyetli paketlerle trafiği kendi üzerinden yönlendirerek on-path olur ve ortadaki adam (MITM) saldırısı yapar (ekrandan, 00:05:00).
- Temel ağ protokollerinde güvenlik garantisi yoktur (ekrandan, 00:05:00)
  - Gizlilik (confidentiality): Ethernet, IP, UDP ve TCP hiçbir gizlilik sağlamaz; bütün trafik açık metindir (cleartext), kriptografi yoktur.
  - Bütünlük (integrity): Trafiğin değiştirilmediğine dair garanti yoktur. Ethernet, IP ve UDP sahte (spoofed) paketlere karşı korumasızdır. TCP, 3 yollu el sıkışmadaki sıra numaralarıyla kaynağın kimliği için yalnız zayıf bir garanti verir.
  - Süreklilik (availability): Port ve sıra numarası tahmin edilirse RST paketi enjekte edilerek mevcut bir TCP bağlantısı sonlandırılabilir.
- Ağın kötü niyetli olduğunu varsaymak (ekrandan, 00:10:00)
  - Kurumsal ağ da internet de her türlü saldırıya açıktır. Dinlenmeye ve değiştirilmeye karşı koruma isteniyorsa her zaman TLS kullanılmalıdır.
  - Yalnız hassas dosyaları TLS ile taşımak yetmez: sayfanın bir kısmı HTTPS, bir kısmı HTTP ile sunulursa sorun çıkar. Kötü niyetli JavaScript ya da zararlı yazılımın web sitelerine enjekte edildiği saldırılar olmuştur.
  - Cookie bayrakları: yerel JavaScript'in okuyup değiştirememesi için `HttpOnly`, sahte benzer bir siteye gönderilmemesi için `Secure`.
- Kendi protokolünü yazmamak
  - Bir protokolün olgunlaşması, açıklarının bulunup çözülmesi uzun süre ve yaygın kullanım ister. Test edilmiş ve onaylanmış protokollerden şaşılmamalıdır.
- DoS ve DDoS tekrarı
  - Saldırgan az efor harcar, kurban ise çok işlemci gücü ve bant genişliği harcar.
  - İki tip: protokoldeki asimetriden doğan hata (bug) tipi ve sel (flood) tipi. Her katmanda (link, ağ, taşıma, uygulama) mümkündür.
  - SYN flood: sunucu yarım bağlantıların bilgisini sınırlı bellekte tuttuğu için sahte SYN paketleriyle dolar (ekrandan, 00:15:00). Zaman aşımını kısaltmak ya da kuyruğu uzatmak çözüm değildir; çözüm el sıkışma bitene kadar durum tutmamak, yani cookie mantığıdır.
  - Amplification (kuvvetlendirme): kısa istek, çok uzun cevap. Botnet, kaynak adresi kurban olan sorguları açık DNS ya da NTP (monlist) sunucularına yollar; cevaplar kurbana yağar.
  - Memcached saldırısında (2018) istek-cevap oranı 1'e 50 bine kadar çıkmış, trafik 1,7 Tbps'ye ulaşmıştır.
- Mirai'nin başarısının nedenleri (ekrandan, 00:20:00)
  - Mirai kötü yazılmış bir yazılımdır, yeni ya da karmaşık teknik kullanmaz. Önceki botnetlerden (BASHLITE, Qbot, Gafgyt, Torlus, LizardStresser, Lizkebab) türemiştir.
  - Başarılı oldu çünkü: IoT güvenlik çıtası çok düşüktür; saldırının basitliği farklı donanımları ele geçirmeye izin verdi; durumsuz (stateless) tarama önceki sürümlere göre bir ilerlemeydi.
- Ingress filtering (ekrandan, 00:25:00)
  - Servis sağlayıcı (ISP), kendi ağından çıkan ve kaynak adresi kendi dağıttığı adreslerden olmayan paketleri dışarı çıkarmaz. Sahte IP kullanımını kaynağında engeller.
  - Küresel koordinasyon gerekir: ağların %10'u bile uygulamazsa savunma kalmaz. ISP'yi zorlayan bir yaptırım yoktur ve ISP için ek işlem yüküdür.
  - 2017 (CAIDA): otonom sistemlerin %33'ü, duyurulan IP adres alanının %23'ü sahteciliğe izin veriyor. 2013'teki 300 Gbps saldırı yalnız 3 ağdan gönderilmiştir.
- Client puzzle
  - İstemciye işlemci ya da bellek yoğun bir soru sorularak istekleri yavaşlatılır. Dezavantajı: saldırgan olmayan istemciler de enerji ve hız kaybeder.
- Sistem servislerini sıkılaştırma
  - Kurulumla açılan servisler (HTTPS 443, SSH 22) gerçekten gerekli mi, internete açılmalı mı, standart portta mı kalmalı diye sorgulanmalıdır.
  - Herkese açık özyinelemeli DNS çözücüler UDP kuvvetlendirmesinin temelidir; yanlış yapılandırma giderilmelidir.
  - Windows dosya paylaşımı yerel ağda çoğu zaman şifresiz kullanılır; içeri giren saldırgan yerel ağda kolayca yayılır.
- Firewall (güvenlik duvarı) (ekrandan, 00:30:00)
  - Yerel ağı internetten ayırır, yalnız izin verilen trafiğin geçmesine izin verir. Router üzerinde kural olarak ya da ayrı bir cihaz olarak; yazılım ya da donanım olarak bulunabilir.
  - Kurallar beşli (five-tuple) üzerinden yazılır: kaynak IP, hedef IP, protokol, kaynak port, hedef port. Örnek: TCP 445 portuna gelen bütün içeri yönlü paketleri at.
  - Durum bilgili (stateful) filtreleme: içeriden başlayan bağlantıların dönüş paketleri de engellenmesin diye firewall dışarı giden paketleri izler ve dönüşteki eşleşen paketleri kabul eder.
  - Port aralıkları: 1-1023 iyi bilinen sistem portları (HTTP 80, SSH 22, HTTPS 443); 1024-49151 kullanıcı uygulamalarına açık kayıtlı portlar; geçici (ephemeral, dinamik/özel) portlar bağlantıların çoğullanması için kullanılır.
  - Host seviyesinde de çalışır; Linux'ta `iptables` örnek verildi (kurulu ve ilişkili bağlantılara ve TCP 22'ye gelen SSH bağlantılarına izin veren kurallar).
  - Uygulama seviyesinde filtreleme: SMTP ile gelen e-postayı parçalarına ayırıp virüs taramasından geçirmek; HTTP POST isteklerinde SQL injection kalıplarını (tek tırnak, noktalı virgül, `or 1=1` gibi) aramak.
  - Dışarı giden trafik de en az içeri gelen kadar önemlidir: kötü niyetli sitelere erişimi engellemek, bilgi sızmasını önlemek, BitTorrent gibi bant genişliği tüketen uygulamaları engellemek.
- NAT (ekrandan, 00:35:00)
  - İki farklı adres uzayı arasında eşleme yapar; çoğu ev router'ı hem NAT hem firewall'dur. İçerideki özel adreslerle dışarıdaki tekil genel adres arasındaki dönüşüm bir tabloda tutulur, iç yapı dışarıya açılmaz.
  - Özel alt ağlar: 10.0.0.0-10.255.255.255, 172.16.0.0-172.31.255.255, 192.168.0.0-192.168.255.255.
- Saldırı tespit sistemleri (IDS)
  - Cihazları ve yazılımları izler, paketleri inceler; kurala uyan ya da normalden sapan durumlarda alarm üretir. Alarmlar ayrıntılı analiz için SIEM (Security Information and Event Management) sistemine aktarılır.
  - İki yaklaşım: imza tabanlı tespit ve normali öğrenip sapmayı yakalayan anomali tespiti (makine öğrenmesi ya da derin öğrenme ile).
  - Açık kaynak IDS'ler: Snort, Zeek, Suricata. Snort kuralı örneği: kaynağı belirli bir iç adres olan ICMP trafiğinde "alert" eylemiyle uyarı üretmek; eylem "block" da olabilir.
- VPN (ekrandan, 00:40:00)
  - Problem: TLS kullanmayan protokoller için açık internette güvenli iletişim. VPN, kriptografiyle şifrelenmiş sanal bir ortak ağ (overlay) kurar.
  - İki tip: uzaktaki istemcinin (ör. dizüstüyle seyahat eden çalışan) kurum ağına bağlanması ve iki uzak ağın internet üzerinden bağlanması.
  - Protokoller: PPTP, L2TP, IPsec, OpenVPN; günümüzde en yaygınları IPsec (IETF) ve OpenVPN (açık kaynak).
- Sıfır güven (zero trust)
  - Bulut ortamında gerçek bir intranet yoktur. İnternet de intranet de güvenilmez kabul edilir; ağı korumak yerine uygulama korunur.

## Hocanın Özellikle Vurguladığı Kısımlar

- Temel ağ protokolleri güvenliğin üç unsurunun hiçbirini sağlamaz
  - Bu yüzden ağ her zaman kötü niyetli kabul edilir ve gizlilik ile bütünlük için TLS şarttır.
- TLS yalnız hassas içerik için değildir
  - Sayfanın bir parçası bile HTTP ile gelirse saldırı yüzeyi oluşur.
- Kendi güvenlik protokolünü yazma
  - Tek kişinin analizinde güvenli görünen protokol, başkaları baktığında pek çok açık verir.
- Ingress filtering etkili ama küresel koordinasyon ister
  - Az sayıda ağın uymaması bile sahte IP ile saldırıyı mümkün kılar.
- Mirai'nin basitliği
  - Basit bir yapı, düşük IoT güvenliğiyle birleşince çok büyük saldırılar üretebilir.
- Dışarı giden trafik de denetlenmelidir
  - Kurumlar çoğu zaman yalnız içeri gelen trafikle uğraşır.

## Kısa Tekrar Notları

- On-path saldırgan her şeyi yapabilir; off-path saldırgan ARP/BGP ile on-path olabilir.
- Ethernet, IP, UDP, TCP: gizlilik yok, bütünlük yok, TCP'de yalnız zayıf kaynak doğrulama; RST enjeksiyonu süreklilik sorunu.
- Çözüm: her zaman TLS; cookie için `HttpOnly` ve `Secure`.
- DoS: bug tipi (asimetri) ve flood tipi; SYN flood'un çözümü durum tutmamak (SYN cookie).
- Amplification: açık DNS çözücüler, NTP monlist, memcached (1:50 bin, 1,7 Tbps).
- Mirai: düşük IoT güvenliği, basit saldırı, durumsuz tarama.
- Ingress filtering: ISP sahte kaynaklı paketi çıkarmaz; 2017'de AS'lerin %33'ü, adres alanının %23'ü sahteciliğe açık.
- Client puzzle: istemciyi yavaşlatır, dürüst istemcilere de maliyet çıkarır.
- Firewall: beşli kural, stateful filtreleme, port aralıkları, iptables, uygulama seviyesi filtreleme, çıkış trafiği filtreleme.
- NAT: özel alt ağlar 10/8, 172.16/12, 192.168/16.
- IDS: imza tabanlı ve anomali tabanlı; Snort, Zeek, Suricata; alarmlar SIEM'e.
- VPN: uzaktan erişim ve ağdan ağa; IPsec ve OpenVPN.
- Zero trust: ağı değil uygulamayı koru.

## Detaylı Açıklamalar

- Protokollerin güvenlik açığı neden temel bir sorundur?
  - Ağ protokolleri tanımlandıkları ve gerçekleştirildikleri haliyle gizlilik, bütünlük ve süreklilik için kendi içinde bir mekanizma taşımaz. Trafik açık metin olduğundan yol üzerindeki saldırgan her şeyi okuyabilir ve değiştirebilir. Kaynak adres sahte olabilir; TCP'nin sıra numaraları yalnız el sıkışmayı başlatanla tamamlayanın aynı taraf olduğunu anlamaya yarar. Bu yüzden bilgi önemliyse taşıma katmanında kriptografi (TLS) kullanılmalıdır. Kriptografi gizliliğin yanında paketin değiştirilip değiştirilmediği, yeniden ya da fazladan üretilip üretilmediği sorularına da belirli bir noktaya kadar cevap verir.
- Neden yeni bir güvenli protokol yazmıyoruz?
  - Teoride doğru bir fikirdir, ama protokolün olgunlaşması uzun ve yoğun kullanım gerektirir. Kendi bakış açınızla güvenli gördüğünüz bir protokolde başkaları farklı analizlerle pek çok açık bulabilir. Temel kural, güvenliği test edilmiş ve onaylanmış protokolleri uygulamanın özelliğine göre kullanmaktır.
- Ingress filtering nasıl çalışır?
  - Bir ISP adresleri kendisi dağıttığı için iç ağında hangi adreslerin kullanıldığını bilir. Kaynak adresi bu kümenin dışında olan bir paket dışarı çıkmak isterse ISP onu durdurur. Böylece sahte IP'li SYN flood ve amplification saldırıları kaynağında kesilir. Ancak bütün dünyadaki ISP'lerin bunu uygulaması gerekir; küçük bir kısmının uymaması yeter. ISP'yi zorlayan bir yaptırım olmadığı ve her çıkan paketin kaynağını denetlemek işlem gücü gerektirdiği için ISP'ler bu yatırımı yapmak istemez.
- Firewall ve stateful filtreleme
  - Firewall, dışarıdan gelen her paketi bir kural dizisinden geçirip izin ya da ret kararı verir. Kurallar kaynak/hedef IP, protokol ve kaynak/hedef port beşlisi üzerinden yazılır. Yalnız içeri yönlü kural yazılırsa, içeriden başlatılan bir bağlantının dönüş paketleri de bloklanabilir. Stateful firewall dışarı giden her paketi kaydeder; giden paketin hedef portunun dönüşte kaynak port olacağını bildiği için dönüş paketini kabul eder. Kendi kullanımınız için açtığınız bir servisi (ör. SSH) standart port yerine kayıtlı port aralığındaki başka bir porta taşıyabilirsiniz.
- NAT
  - İç ağdaki özel adresler her evde aynı olabilir (ör. 192.168.1.1 varsayılan ağ geçidi), dışarıdaki adresler ise tekil olmak zorundadır. Router iç adresle dış adres arasındaki dönüşümü bir arama tablosunda tutar. Slayttaki örnekte 192.168.100.3, .4 ve .5 adresli makineler 192.168.1.1 ağ geçidi üzerinden tek bir genel adresle (145.12.131.7) internete çıkar (ekrandan, 00:35:00).
- IDS ve SIEM
  - IDS, kurallara göre (imza) ya da normal davranıştan sapmaya göre (anomali) alarm üretir. İmza tabanlı yaklaşım virüs taramasına benzer; anomali tabanlı yaklaşımda yapay zekâ kullanılır. Ticari ürünlerin çoğu Snort, Zeek ve Suricata gibi açık kaynak sistemlerin üzerine kurulur.
- VPN ve sıfır güven
  - VPN, açık internet üzerinde kiralık hat varmış gibi şifreli bir sanal ağ kurar. Bulut platformlarında intranet de servis sağlayıcının altyapısı üzerinde sanal olarak kurulduğu için ayrı bir güvenli iç ağ kavramı zayıflar. Sıfır güven yaklaşımında hiçbir ağa güvenilmez, bütün servisler internet üzerinden sunulur ve koruma uygulamanın kendisine yapılır.
- Ders sonrası notlar
  - Hoca kuvvetlendirmede 30-40 baytlık isteğe 3000-4000 baytlık cevabı "10 katı" ve "60-80 katı" diye andı; bu sayılarla oran yaklaşık 100 kattır.
  - Hoca 1,35 Tbps'lik GitHub saldırısını JavaScript enjeksiyonuyla anlattı. Büyük olasılıkla iki olay karışmıştır: 2018'deki 1,35 Tbps saldırı memcached kuvvetlendirmesiyle yapılmıştır; enjekte edilen JavaScript ile GitHub'a trafik yöneltilmesi 2015'teki ayrı bir saldırıdır.
  - Hoca Mirai için yaklaşık 200 bin IoT cihazı dedi; önceki derste yaklaşık 600 bin cihazdan söz edilmişti. Büyük olasılıkla 200 bin bir andaki etkin bot sayısına, 600 bin en yüksek toplam sayıya karşılık gelir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
