# Ders 12 Çalışma Özeti: Devre ve Paket Anahtarlama, Datagram, Sanal Devreler ve Ağ Cihazları

## Genel Konular

- Geniş alan ağlarında (WAN) anahtarlama ihtiyacı
  - Ev ya da ofis gibi 5-10 bilgisayarlık bir LAN'da bus, star, ring, hatta mesh topolojisi kurulabilir; ama bütün bir ülkeyi kapsayan bir ağ bu topolojilerle birbirine bağlanamaz.
  - Bu yüzden geniş alanlar için anahtarlama (switching) teknikleri geliştirilmiştir. Konu, veri bağı katmanından ağ katmanına geçişte yer alır.
  - Anahtarlamalı servisler temelde connection-oriented (bağlantı yönelimli) ve connectionless (bağlantısız) olarak ikiye ayrılır. Türler: devre anahtarlamalı (circuit switching), paket anahtarlamalı (packet switching) ve mesaj anahtarlamalı servisler. Günümüzde bunlara yazılımsal anahtarlama da eklenmiştir.
  - Mesaj anahtarlama artık neredeyse kullanılmaz: mesajın geçtiği her düğümde bilginin ayrı ayrı tutulması ve verinin her düğümden tümüyle geçmesi gerekir.
- Örnek ağ ve rota seçimi (ekrandan, 00:15:00)
  - Slayttaki bulut ağda 1-6 numaralı santraller vardır. A makinesi 1'e, B makinesi 5'e, C makinesi 6'ya bağlıdır. Bağlantılar: 1-2, 1-3, 2-5, 2-4, 3-4, 3-6, 4-6, 5-6.
  - A'dan B'ye 1-2-5, 1-3-6-5 ya da 1-2-4-3-6-5 gibi farklı yollar vardır.
  - En iyi yol yalnız hop sayısına (aradaki santral/bağ sayısına) bağlı değildir. Hoplar arasındaki mesafe ve hatlardaki trafik yoğunluğu da ölçüttür. Bu kararı ağ katmanındaki yönlendirme (routing) algoritmaları verir.
- Devre anahtarlama (circuit switching)
  - Eski telefon santrali gibi çalışır: A ile B arasında anahtarlama elemanları üzerinden fiziksel bir devre kurulur ve iletişim boyunca bu devre ayrılmış kalır.
  - Ücretlendirme hattın tahsis süresine göredir. Hat kullanılmasa da ücret ödenir. İnternette ise gönderilen/alınan veri miktarına göre ödenir.
  - Hatta ses (bilgi) dışında kontrol sinyalleri de vardır: meşgul tonu, çalma sinyali, bağlantının sürdüğünü denetleyen ton. Kontrol bilgisi bilgiyle aynı kablodan farklı genlikte ya da ayrı kablodan gönderilebilir. Kontrol sinyali yalnız veriyle birlikte (piggyback gibi) ya da hatta sürekli gönderilebilir.
  - Donanımsal anahtarlama olduğu için her santralin kapasitesi sabittir (ör. 15x15 = 225 anahtarlık bir santral 226. cihazı bağlayamaz). Kuyruk yoktur; bağlanan cihaza tam erişim verilir.
  - Bağlantının hızı yol üzerindeki en yavaş bağlantı (zincirin en zayıf halkası) kadardır.
- Üç aşamalı kurulum (ekrandan, 00:30:00)
  - Establishing connection (bağlantı kurma), Transmitting (iletim), Terminating connection (bağlantıyı sonlandırma).
  - Telefon örneği: ahizeyi kaldırma, hat müsait tonu, numara çevirme, meşgul/çalma tonu kurulum aşamasıdır; karşı taraf açınca iletim başlar; ahizeyi kapatmak sonlandırma sinyali gönderir. Sonlandırma tek taraflı ya da eş zamanlı olabilir.
- Space division (alan bölmeli) anahtarlama
  - Crossbar: girişler (A, B, C) satırlarda, çıkışlar (1-4) sütunlardadır; kesişimdeki anahtar kapatılınca (close) bağlantı kurulur (ekrandan, 00:35:00).
  - Teoride her satırda ve sütunda aynı anda tek kapalı anahtar olmalıdır. Aynı satır ya da sütunda ikinci anahtar kapatılırsa üçlü görüşme ya da istenmeyen dinleme oluşur.
  - Multistage: birçok küçük crossbar birbirine bağlanarak daha büyük bir anahtarlama alanı kurulur; iki uç arasında alternatif yollar oluşur, bu yollar kesişebilir.
- Time division (zaman bölmeli) anahtarlama
  - MUX, A, B, C, D girişlerini zaman dilimlerine sırayla yerleştirir; karşı taraftaki DEMUX bunları W, X, Y, Z çıkışlarına dağıtır (ekrandan, 00:40:00).
  - TSI birimi (slaytta ve derste "Time Slot Interface" diye geçer; standart adı büyük olasılıkla Time-Slot Interchange) dilimlerin sırasını değiştirebilir: ekranda D C B A sırası TSI'dan sonra B A D C olur (ekrandan, 00:45:00).
  - Kapasiteden fazla istek kuyrukta bekletilir ama her istek kabul edilir; space division'da ise bütün devreler doluysa yeni bağlantı hiç kurulamaz.
- Hibrit ve yazılımsal anahtarlama (ekrandan, 00:50:00)
  - Hibrit yapılar: TST (Time-Space-Time), TSST (Time-Space-Space-Time), STTS (Space-Time-Time-Space).
  - Software switching: VoIP gibi üst katmanlarda yapılan anahtarlama.
- Paket anahtarlama (packet switching)
  - Ani veri patlamalarının (bursty trafik) olduğu ağlar için uygundur. Devre anahtarlama düşük ve sabit hızlı trafik (telefon) için iyidir ama patlamalı trafiği kaldıramaz.
  - Artıları (ekrandan, 01:15:00): ücretlendirme (billing) gönderilen paket miktarına göredir, yoğun anlarda ek kapasite sağlanabilir, adaptiftir (paketler müsait rotadan gidebilir).
- Datagram
  - Posta sistemine benzer: paketlerin hangi yoldan ve ne kadar sürede gideceği belli değildir; her paket o an en müsait rotadan gider.
  - Paketlerin varış sırası gönderim sırasından farklı olabilir (ör. 1-5 numaralı paketlerden önce 3 ulaşabilir).
  - Her pakette gönderici ve alıcı adresi bulunur; yönlendiriciler adres tablolarına bakarak her paket için ayrı karar verir.
- Sanal devre (virtual circuit, VC) (ekrandan, 01:20:00)
  - Fiziksel devre yoktur; paketler gönderilmeden önce bir rota belirlenir ve bağlantı sonlanana kadar bütün paketler bu sanal devreden gider.
  - Switched VC (SVC): rotayı ilk paket belirler; rota üzerindeki düğümler VCI (Virtual Channel Identifier) değerleriyle tutulur.
  - Permanent VC (PVC): rotayı servis sağlayıcı belirler; CI (Channel Identifier) değerlerini o verir.
  - Bağlantı kopup yeniden kurulursa yeni bir sanal devre oluşturulur.
- Çerçeve boyutunun iletim süresine etkisi (ekrandan, 01:25:00)
  - Veri X > A > B > Y yolundan düğüm düğüm iletilir. Bir düğüm bir çerçeveyi bitirmeden sonrakine geçemez.
  - Veri daha küçük çerçevelere bölünürse bir düğüm çerçeveyi iletirken önceki düğüm bir sonrakini gönderebilir; toplam süre kısalır.
  - Bölme sürekli kazanç sağlamaz: her çerçevede başlık (header) sabit kalır, veri küçüldükçe başlık payı artar ve süre yeniden uzar. Bu yüzden en uygun çerçeve boyutu hesaplanmalıdır.
- Datagram ile sanal devrenin karşılaştırılması (ekrandan, 01:30:00 ve 01:35:00)
  - Ayrıntılar aşağıdaki "Detaylı Açıklamalar" bölümündedir.
- Ağ cihazları ve OSI katmanları (ekrandan, 01:40:00)
  - Repeater (hub): fiziksel katman; zayıflayan sinyali yeniden güçlendirir.
  - Bridge/switch: veri bağı katmanı; MAC/LLC işlevleri, seçmeli yönlendirme ve filtreleme yapar.
  - Router: ağ katmanı; rota tablolarını komşu yönlendiricilerle paylaşır ve rota hesaplar.
  - Gateway: üst katmanlara kadar çıkar; farklı ağ mimarileri ve protokoller arasında dönüşüm yapar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Devre anahtarlamada hız en zayıf halkaya bağlıdır
  - Yol üzerindeki bir bağlantı yavaşsa (ör. A'dan C'ye 1-2-4-6 yolunda 2-4 arası) bütün bağlantı o hızda çalışır.
  - Bunun nedeni kuyruk ya da tampon taşması değil, donanımsal kapasitedir.
- Space division ile time division arasındaki temel fark
  - Space division'da kapasite dolana kadar bağlanan her cihaza devrenin en zayıf halkası hızında hız ve bağlantı garantisi verilir; kapasite dolunca yeni istek hiç kabul edilmez (çalma tonu bile yoktur).
  - Time division'da her istek kabul edilir ama kapasiteyi aşan istekler kuyrukta bekler (ör. saniye 4 dilime bölünmüş ve 17 kaynak bağlıysa kuyruk oluşur).
  - Hoca bunu bankanın telefon sırasına benzetti: kaçıncı sırada olduğunu bilirsin ama ne kadar bekleyeceğini bilemezsin.
- Çerçeveyi küçültmenin bir sınırı vardır
  - Başlık sabit kaldığı için veriyi çok küçük parçalara bölmek toplam süreyi yeniden uzatır; en küçük uygun boyut hesaplanmalıdır.
- Datagram ile SVC ve PVC arasındaki farklar
  - Bağlantı kurulumu, rota belirleme, adres bilgisinin taşınması, paket sırası ve değişen durumlara uyum ölçütlerinde karşılaştırılmalıdır.

## Kısa Tekrar Notları

- Anahtarlama türleri: devre, paket, mesaj (artık neredeyse kullanılmaz) ve yazılımsal (VoIP).
- Devre anahtarlama: ayrılmış fiziksel devre, süreye göre ücret, kuyruk yok, hız en zayıf halka kadar, kapasite donanımla sınırlı.
- Üç aşama: bağlantı kurma, iletim, sonlandırma.
- Space division: crossbar ve multistage. Time division: MUX/DEMUX ve TSI.
- Hibrit: TST, TSST, STTS.
- Paket anahtarlama: bursty trafiğe uygun, pakete göre ücret, ek kapasite, adaptif.
- Datagram: bağlantı yok, her paket için rota ayrı belirlenir, her pakette adres var, sıra garantisi yok, değişikliklere hemen uyar.
- SVC: rotayı ilk paket belirler, VCI ile izlenir. PVC: rotayı servis sağlayıcı belirler, CI ile izlenir. İkisinde de paketler sıralı ulaşır.
- Küçük çerçeve iletimi hızlandırır ama sabit başlık yüzünden bir en uygun boyut vardır.
- Repeater: katman 1. Bridge/switch: katman 2. Router: katman 3. Gateway: üst katmanlar.

## Detaylı Açıklamalar

- Devre anahtarlamanın mantığı
  - Eski telefon santrallerinde A telefonu B'yi aradığında, aradaki santrallerin anahtarlama elemanları kapatılarak iki uç arasında fiziksel bir devre tamamlanır. Bu devre görüşme boyunca yalnız bu iki uca aittir. Bu yüzden ücret, hattın kullanılıp kullanılmamasından bağımsız olarak tahsis süresine göre alınır.
  - Hatta yalnız ses taşınmaz. Santraller meşgul tonu, çalma sinyali ve bağlantının sürdüğünü gösteren kontrol tonlarıyla hattı yönetir. Kontrol bilgisi verinin içine yüklenerek (yalnız konuşma varken) ya da konuşma olsun olmasın sürekli gönderilebilir.
  - Avantajı, bağlanan cihaza tam erişim verilmesi ve kuyruk gecikmesi olmamasıdır. Dezavantajı, santral kapasitesinin donanımla sınırlı olması ve bağlantı hızının yoldaki en yavaş halka tarafından belirlenmesidir.
- Crossbar ve multistage
  - Crossbar ekranında A girişi 1. sütuna, B girişi 2. sütuna, C girişi 4. sütuna kapalı anahtarlarla bağlıdır; diğer kesişimler açıktır (ekrandan, 00:35:00).
  - Aynı satırda ya da sütunda birden fazla anahtar kapanırsa üçüncü bir taraf konuşmaya katılabilir. Eski ev telefonlarında duyulan başka konuşmalar, eskiyen anahtar elemanlarının akım kaçırmasından ya da multistage yapılarda kesişen yollar ile zaman dilimlerinin doğru yönetilmemesinden kaynaklanabilir.
- Time division ve TSI
  - MUX girişleri sırayla zaman dilimlerine koyar, DEMUX karşı tarafta ayırır. TSI, dilimlerin sırasını değiştirerek hangi kaynağın hangi çıkışa gideceğini belirler; ekrandaki örnekte D C B A sırası B A D C olur (ekrandan, 00:45:00).
  - Bu ek kontrol esneklik sağlar ama her araya giren karar mekanizması zamansal bir yük (gecikme) getirir.
- Hibrit anahtarlama örneği
  - Hocanın örneğinde 100 anahtarlık bir birimin 50 anahtarı time division ile çok sayıda ekonomik aboneye paylaştırılır, kalan 50 anahtar ise doğrudan (space division) iş hatlarına ayrılır; bu abonelere hat beklemeden verilir.
- Paket anahtarlama: datagram ve sanal devre
  - Datagram'da bağlantı kurma aşaması yoktur; her paket her düğümde o anki duruma göre yönlendirilir. Bu yüzden tıkanıklığa, çakışmaya ya da bir düğümün devre dışı kalmasına hemen uyum sağlar. Bedeli: her pakette alıcı ve gönderici adresi taşınır, her düğümde ayrı yol kararı gecikme getirir ve paket sırası garanti değildir.
  - Paket sayısı azken datagram hızlı ve basittir. Paket sayısı çoğaldığında (ör. sliding window kullanırken) sıranın bozulması ve beklenen paketin gelmemesi sorun olur.
  - Sanal devrede rota paketlerden önce kurulur. Paketlerde tam adres yerine kısa sanal devre tanımlayıcısı taşınır, ara düğümlerde yeniden rota hesaplanmaz, fiziksel hat birden çok sanal devre tarafından paylaşılır. Paketler sıralı ulaşır, hata kontrolü ve tekrar iletim kolaydır, servis kalitesi (QoS) yüksektir.
  - Sanal devrenin dezavantajı, sonradan oluşan tıkanıklıklara uyum gösterememesidir. Rotadaki bir düğüm devre dışı kalırsa o düğümden geçen bütün sanal devreler etkilenir; bağlantı koparılıp yeni bir sanal devre kurulmalıdır.
  - Sıranın önemi için hocanın örneği: torrent ile indirilen bir dosyada paket sırası önemli değildir, ama aynı film çevrim içi izlenirken sıra önemlidir.
- Karşılaştırma tablosu (ekrandan, 01:35:00)

| Özellik | Datagram | SVC | PVC |
|---|---|---|---|
| Bağlantı kurulumu | Bağlantı kurulması gerekmez | İlk paket iletimi sırasında kurulur | Servis sağlayıcı tarafından kurulmuştur |
| Rota belirleme | Her paket için düğümlerde belirlenir | İlk paket geçişinde bir kere belirlenir | Servis sağlayıcının belirlediği rota izlenir; düğümler rota belirlemez |
| Adres bilgisi | Her pakette taşınır | Yalnız ilk pakette taşınır; sonrakiler VCI ile hedefe ulaşır | Rota ve VCI iletimden önce belirlenir, hizmet süresince değişmez |
| Paket sırası | Korunmaz | Sıralı ulaşır | Sıralı ulaşır |
| Değişen durumlara uyum | Hemen uyum sağlar | Bağlantı yeniden kurulana kadar kısıtlıdır | Servis sağlayıcı yeni rota belirlemedikçe mümkün değildir |

- Ağ cihazları
  - Repeater, sinyalin zayıflaması (attenuation) yüzünden ulaşamayacağı mesafelere veriyi taşımak için sinyali aynı güçte yeniden üretir; hatalı ya da hatasız ayırt etmeden her şeyi tekrarlar.
  - Switch içinde kontrol yazılımı çalışır; paketleri seçmeli olarak ilgili yere iletir ya da filtreler.
  - Router komşularıyla adres ve mesafe tablolarını paylaşır, rotayı hesaplar, sorunlu rotaları diğer yönlendiricilere bildirir. Katman yükseldikçe cihazın içinde daha fazla yazılım çalışır.
  - Gateway, farklı işletim sistemleri ve protokollerle çalışan uçlar arasında mesajları dönüştürür, gerekirse başlığı değiştirir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
