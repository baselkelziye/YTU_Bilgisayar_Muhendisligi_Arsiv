# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kapsamı ve müfredatı (ekrandan, 00:35:00)
  - Ders, lisans düzeyindeki bilgisayar sistemleri güvenliği dersinin üzerine kurulan lisansüstü bir derstir. Önce güvenliğin yönetim boyutu, sonra kriptografi ve ağ güvenliği ayrıntıları işlenir.
  - Temel kaynak: William Stallings ve Lawrie Brown, *Computer Security: Principles and Practice*, 4. baskı.
  - Müfredat (slayttan):
    - Genel bakış (Overview).
    - Yönetim sorunları: BT güvenlik yönetimi ve risk değerlendirmesi; BT güvenlik yönetiminin uygulanması; fiziksel ve altyapı güvenliği; insan kaynakları güvenliği; güvenlik denetimi (auditing); hukuki ve etik boyutlar.
    - Kriptografik algoritmalar: simetrik şifreleme ve mesaj gizliliği; açık anahtarlı kriptografi ve mesaj kimlik doğrulaması.
    - Ağ güvenliği: internet güvenlik protokolleri ve standartları; internet kimlik doğrulama uygulamaları; kablosuz ağ güvenliği.
- Önceden bilinmesi beklenen konular (ekrandan, 00:40:00)
  - Bilgisayar güvenliği teknolojileri ve ilkeleri: kriptografik araçlar, kullanıcı kimlik doğrulama, erişim kontrolü, veri tabanı ve veri merkezi güvenliği, kötü amaçlı yazılımlar, hizmet reddi (DoS) saldırıları, saldırı (sızma) tespiti, güvenlik duvarları ve saldırı önleme sistemleri.
  - Yazılım güvenliği ve güvenilir sistemler: tampon taşması (buffer overflow), yazılım güvenliği, işletim sistemi güvenliği, bulut ve IoT güvenliği.
  - Örneğin virüs ile solucan (worm) arasındaki farkı, nasıl yayıldıklarını ve tampon taşmasının nasıl yapıldığını bilmek beklenir.
- Temel güvenlik hedefleri: CIA üçlüsü ve güvenlik beşgeni (ekrandan, 00:45:00)
  - Korunan şey "veri ve servisler"dir (Data and services). Etrafında beş hedef vardır: Confidentiality, Integrity, Availability, Authenticity, Accountability.
  - Gizlilik (Confidentiality): veri gizliliği ve mahremiyet (privacy). Yetkisiz erişimin ve bilginin ifşasının önlenmesi, kişisel verilerin ve ticari sırların korunması.
  - Bütünlük (Integrity): veri bütünlüğü ve sistem bütünlüğü. Mesajın ya da dosyanın içeriğinin değiştirilmemesi, silinmemesi, araya bir şey eklenmemesi.
  - Erişilebilirlik (Availability): sisteme, bilgiye ya da varlığa zamanında ve güvenilir biçimde ulaşılabilmesi; kabul edilebilir bir yanıt süresi de bunun parçasıdır.
  - Bu üçü CIA üçlüsü olarak bilinir ve temel güvenlik hedefleridir.
  - Özgünlük (Authenticity): hakiki olma, doğrulanabilme ve güvenilir olma özelliği; kullanıcıların iddia ettikleri kişi olduklarının ve sisteme gelen her girdinin güvenilir bir kaynaktan geldiğinin doğrulanması (ekrandan, 00:50:00).
  - Hesap verebilirlik (Accountability): bir varlığın eylemlerinin benzersiz olarak o varlığa kadar izlenebilmesi; inkâr edilemezlik, caydırıcılık, hata izolasyonu, saldırı tespiti ve önleme, olay sonrası kurtarma ve hukuki işlemi destekler (ekrandan, 00:50:00).
- Etki düzeyleri: düşük, orta, yüksek (ekrandan, 00:55:00)
  - Düşük (Low): kaybın kurumun işleyişi, varlıkları ya da bireyler üzerinde sınırlı olumsuz etkisi olur.
  - Orta (Moderate): ciddi olumsuz etki; kurum tolere edebilir ama zarar büyüktür.
  - Yüksek (High): ağır ya da felaket boyutunda olumsuz etki.
  - E-ticaret sitesi örneği: sitedeki görüş anketinin verilerinin değiştirilmesi düşük, müşteri listesinin ele geçirilmesi orta, hesap ve ödeme bilgileri üzerinden para transferi ve sahte fatura kesilmesi yüksek etkidir.
  - Derecelendirme sisteme bağlıdır: varlık sebebi anket olan bir kuruluş için aynı anketin ele geçirilmesi yüksek etkidir.
- Bilgisayar güvenliğinin zorlukları (ekrandan, 01:00:00)
  - Slayttaki on madde: güvenlik acemiye göründüğü kadar basit değildir; mekanizma tasarlanırken olası saldırılar hep düşünülmelidir; belirli servisleri sağlayan prosedürler çoğu zaman sezgiye aykırıdır; fiziksel ve mantıksal yerleşim belirlenmelidir; mekanizmalar birden fazla algoritma/protokol ve gizli bilginin oluşturulması, dağıtılması, korunması sorunlarını içerir; saldırgana tek zayıflık yeter, tasarımcı hepsini bulup kapatmalıdır; güvenlik çoğu zaman tasarımdan sonra düşünülür; düzenli ve sürekli izleme gerekir; kullanıcılar ve yöneticiler bir güvenlik olayı olana kadar yatırımın faydasını görmez; güçlü güvenlik verimli ve kullanıcı dostu çalışmaya engel olarak algılanır.
- Bilgisayar güvenliği terminolojisi, RFC 2828 *Internet Security Glossary*, Mayıs 2000 (ekrandan, 01:05:00)
  - Saldırgan (Adversary, threat agent): zararlı faaliyet yürüten ya da yürütme niyetinde olan birey, grup, kuruluş ya da devlet.
  - Saldırı (Attack): bilgi sistemi kaynaklarını ya da bilginin kendisini toplamaya, bozmaya, engellemeye, zayıflatmaya ya da yok etmeye çalışan her türlü kötü niyetli faaliyet.
  - Karşı önlem (Countermeasure): istenmeyen faaliyetin etkinliğini azaltmayı ya da casusluk, sabotaj, hırsızlık ve yetkisiz erişimi önlemeyi amaçlayan cihaz ya da teknik.
  - Risk: bir varlığın olası bir durum ya da olay tarafından ne ölçüde tehdit edildiğinin ölçüsü; tipik olarak (1) olay gerçekleşirse doğacak olumsuz etkilerin ve (2) gerçekleşme olasılığının fonksiyonudur.
  - Güvenlik politikası (Security Policy): güvenlik servislerinin sağlanmasına yönelik kriterler kümesi.
  - Sistem kaynağı (Asset): uygulama, destek sistemi, kritik sistem, personel, ekipman ya da mantıksal olarak ilişkili sistem grubu.
  - Tehdit (Threat): yetkisiz erişim, yok etme, ifşa, değiştirme ya da hizmet reddi yoluyla kurumu, varlıklarını ya da bireyleri olumsuz etkileme potansiyeli olan her durum ya da olay.
  - Zayıflık (Vulnerability): bilgi sisteminde, güvenlik prosedürlerinde, iç denetimlerde ya da uygulamada bulunan ve bir tehdit kaynağınca istismar edilebilecek zayıflık.
- Güvenlik kavramları arasındaki ilişkiler (ekrandan, 01:10:00)
  - Sahipler (owners) varlıklara değer verir, riski en aza indirmek ister ve bu yüzden karşı önlemler uygular; karşı önlemler riski azaltır.
  - Saldırganlar (threat agents) varlıkları kötüye kullanmak ya da onlara zarar vermek ister; tehditlere yol açar; tehditler riski artırır.
  - Sonuç kapalı bir döngüdür: saldırgan yoksa risk ve önlem gerekmez; saldırgan arttıkça risk ve önlem de artar.
  - Önleme harcanan para varlığın değeriyle orantılıdır.
- Bilgisayar sistemindeki varlıklar
  - Donanım (bilgisayar, işlemci, depolama, iletişim cihazları), yazılım, veri (dosyalar, veri tabanları, şifre ve kural dosyaları gibi güvenlikle ilgili veriler) ve iletişim hatları ile ağlar (WAN bağlantıları, köprüler, yönlendiriciler, anahtarlar, erişim noktaları).
- Zayıflıklar, tehditler ve saldırılar (ekrandan, 01:15:00)
  - Zayıflık kategorileri: bozulmuş (bütünlük kaybı), sızdıran (gizlilik kaybı), erişilemez ya da çok yavaş (erişilebilirlik kaybı).
  - Tehdit: zayıflığı istismar edebilme yeteneği; bir varlığa yönelik olası güvenlik zararı.
  - Saldırı (gerçekleştirilmiş tehdit): pasif (sistem kaynaklarını etkilemeden bilgi öğrenmeye çalışır) ve aktif (kaynakları değiştirmeye ya da işleyişi etkilemeye çalışır).
  - Kaynağına göre: içeriden (insider) ve dışarıdan (outsider).
- Karşı önlemler (ekrandan, 01:20:00)
  - Amaç: önlemek, tespit etmek, kurtarmak.
  - Karşı önlem kendisi yeni zayıflıklar getirebilir; artık zayıflıklar kalabilir; hedef varlıklar üzerindeki artık riski en aza indirmektir.
- Varlıklara göre tehdit örnekleri tablosu (ekrandan, 01:25:00)
  - Satırlar donanım, yazılım, veri, iletişim hatları ve ağlar; sütunlar erişilebilirlik, gizlilik, bütünlük. Tablo ayrıntılı notta verilmiştir.
- Pasif ve aktif saldırı türleri
  - Pasif: mesaj içeriğinin ele geçirilmesi ve trafik analizi. Amaç bilgi toplamak ve bunu sonraki aktif saldırılarda kullanmaktır.
  - Aktif: yeniden gönderme (replay), kılık değiştirme (masquerade), mesajın değiştirilmesi ve hizmet reddi.
- Temel güvenlik tasarım ilkeleri
  - Derste sayılanlar: mekanizma ekonomisi, açık tasarım, yetkilerin ayrılması, en az yetki, en az ortak mekanizma, izolasyon, modülerlik, katmanlama ve en az şaşırtma.
  - <!-- BELİRSİZ: altyazıda "tekrar geriye dönebilme" diye geçen ilkenin hangi ilke olduğu (büyük olasılıkla fail-safe defaults) kareden doğrulanamadı. -->
- Saldırı yüzeyleri (ekrandan, 01:35:00)
  - Sistemdeki erişilebilir ve istismar edilebilir zayıflıklardan oluşur.
  - Örnekler: dışa açık web ve diğer sunuculardaki açık portlar ve bu portları dinleyen kod; güvenlik duvarının içinde sunulan servisler; gelen veriyi, e-postayı, XML'i, ofis belgelerini işleyen kod; arayüzler, SQL ve web formları; hassas bilgiye erişimi olan ve sosyal mühendisliğe açık bir çalışan.
  - Üç kategori: ağ saldırı yüzeyi, yazılım saldırı yüzeyi, insan saldırı yüzeyi.
- Bilgisayar güvenlik stratejisi (ekrandan, 01:40:00)
  - Güvenlik politikası, güvenlik uygulaması (önleme, tespit, yanıt, kurtarma), güvence (assurance) ve değerlendirme (evaluation).
- Standart kuruluşları (ekrandan, 01:45:00)
  - NIST, ISOC, ITU-T ve ISO. İnternet standartları IETF tarafından RFC belgeleri olarak yayımlanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Etkinin doğru seviyelendirilmesi
  - Bir saldırıya doğru tepki verebilmek için etkinin doğru derecelendirilmesi çok önemlidir. Derecelendirme her sistemin kendi varlık sebebine göre değişir.
- Saldırgan ile savunan arasındaki asimetri
  - Saldırgana tek bir zayıflık yeterken sistem yöneticisi bütün olası zayıflıkları bulup kapatmak zorundadır. Önlemler yalnız mantıksal değil fiziksel saldırılara karşı da alınmalıdır.
- Güvenlik "kur ve unut" değildir
  - Sürekli ve düzenli izleme gerektirir. Ayrıca saldırı sonrası sistemin yeniden ayağa kaldırılması ve hukuki adımlar da güvenliğin parçasıdır.
- Güvenlik sonradan düşünülür
  - Projelerde güvenlik çoğu zaman en sona bırakılır, para kalırsa düşünülür. İyi bir güvenlik sistemi saldırıyı önlediği için getirisi görünmez; sorun çıkınca da ilk suçlanan alan olur.
- Her karşı önlem yeni bir zayıflıktır
  - Eklenen her donanım ve yazılım (örneğin bir güvenlik duvarı) kendi zayıflıklarını da sisteme getirir; bunlar da izlenmelidir.
- Pasif saldırıların fark edilmesi
  - Pasif saldırıda sistem sorunsuz çalıştığı için saldırı fark edilmeyebilir; tespit için ciddi yatırım gerekir.
- İçeriden gelen tehdit
  - Hocaya göre saldırıların büyük kısmı (yaklaşık %80) içeriden gelir: memnuniyetsiz personel ya da sosyal mühendislikle kandırılan çalışanlar.
- İzolasyon
  - İzolasyon, saldırıyı yerelleştirip etkisini sınırlı tutmayı sağladığı için özellikle önemlidir.

## Kısa Tekrar Notları

- CIA üçlüsü: gizlilik, bütünlük, erişilebilirlik. Beşgen: buna özgünlük ve hesap verebilirlik eklenir.
- Etki düzeyleri: düşük (sınırlı), orta (ciddi), yüksek (ağır/felaket).
- RFC 2828 (Mayıs 2000): adversary, attack, countermeasure, risk, security policy, asset, threat, vulnerability.
- Risk = olumsuz etki ve gerçekleşme olasılığının fonksiyonu.
- Sahip riski azaltmak için önlem alır; saldırgan tehdit üretir; tehdit riski artırır.
- Varlıklar: donanım, yazılım, veri, iletişim hatları ve ağlar.
- Zayıflık türleri: bozulmuş, sızdıran, erişilemez/yavaş.
- Saldırı: pasif/aktif (eyleme göre), içeriden/dışarıdan (kaynağa göre).
- Pasif: içerik ele geçirme, trafik analizi. Aktif: replay, masquerade, değiştirme, DoS.
- Karşı önlem: önle, tespit et, kurtar; artık riski en aza indir.
- Saldırı yüzeyi: ağ, yazılım, insan.
- Strateji: politika, uygulama, güvence, değerlendirme.
- Standart kuruluşları: NIST, ISOC, ITU-T, ISO; IETF RFC'leri.

## Detaylı Açıklamalar

- Güvenlik hedefleri ve örnekler
  - Gizlilik, verinin ve özel hayatın gizliliğini kapsar. Hoca kişisel verilerin korunması kanunu (KVKK) örneğiyle, yasanın çıkmasının tek başına yetmediğini, uygulayıcıların yasayı nasıl işleteceğini kavraması ve yönetmeliklerin oturmasının zaman aldığını anlattı.
  - Bütünlük için bir arkadaşa gönderilen e-posta, SMS ya da dosya örneği verildi: içeriğin oynanmamış, silinmemiş, değiştirilmemiş olması gerekir.
  - Erişilebilirlik için 7/24 çalışması gereken bir e-ticaret sitesi örneği verildi. Bir sisteme fiziksel ya da mantıksal zarar vermeden de, yalnız kullanıcıların erişimini engelleyerek zarar verilebilir.
  - Özgünlük, gelen talebin ya da mesajın beklenen ve güvenilir kaynaktan geldiğinin kontrolüdür. Hesap verebilirlik ise gelen mesajın ya da sistemdeki eylemin izlenebilmesi, sızma durumunda hatanın izole edilmesi, sızmanın tespit ve önlenmesi, sistemin yeniden ayağa kaldırılması ve hukuki adımların atılmasını kapsar.
- Varlık, risk ve önlem döngüsü
  - Varlık verilen hizmete göre değişir: e-ticaret sitesi için sitenin erişilebilirliği, ağ sağlayıcısı (ISP) için ağın kendisi, bulut sağlayıcısı için CPU, RAM ve disk kaynakları varlıktır.
  - Önleme harcanan para varlığın değerine göre belirlenir: 100 liralık bir varlığa 200 lira harcanmaz, ama 1000 liralık bir varlık için 100 lira makul görülür.
  - Hocanın şifreleme örneği: amaç asla çözülemeyecek bir şifre değil, şifre çözüldüğünde bilginin artık değerinin kalmamasıdır. Bir orduya gönderilen şifreli emir, ancak emir uygulanmadan önce çözülürse karşı taraf için değerlidir.
  - Saldırganlar arasında devletler de vardır; güvenlik artık ağ üzerinden yürüdüğü için devletler arası çatışmalar da dijital ortama taşınmıştır.
- Pasif ve aktif saldırının ayrımı
  - Ağı dinleyen (sniffing) saldırgan veri akışına zarar vermez; amacı mesajlar, şifreler, erişim bilgileri gibi bilgileri toplamaktır, bu pasif saldırıdır. Ağa paket yağdırıp ağı işgal eden ve diğerlerinin veri göndermesini engelleyen saldırgan ise aktif saldırı yapar.
- Tehdit eylemleri
  - Hoca tehdit sonuçlarını yetkisiz ifşa (kişisel ya da duyarlı verinin yetkisiz kişilere açılması ya da onlarca erişilmesi) ve hizmetin bozulması (disruption: incapacitation, corruption, obstruction) üzerinden özetledi; tablonun geri kalanını slayttan incelemeyi önerdi. <!-- BELİRSİZ: tehdit sonuçları tablosunun karesi yok; tablonun tamamı kareden doğrulanamadı. -->
- Dağıtık çok kullanıcılı sistemler
  - Bilgisayarlar tek görevli tek kullanıcılı sistemlerden çok görevli tek kullanıcılı, sonra çok görevli çok kullanıcılı ve bugün dağıtık sistemlere evrildi. Böyle bir sistemde kullanıcıların erişimi (user access control), verilerin sisteme girişi, süreçlerin verilere erişimi ve sistemler arasındaki bağlantıların güvenliği ayrı ayrı denetlenmelidir; güvenlik çok katmanlı bir kavramdır.
- Varlıklara göre tehditler
  - Donanım: çalınma ya da devre dışı bırakılma erişilebilirliği, şifrelenmemiş CD/DVD'nin çalınması gizliliği tehdit eder; hocaya göre donanımın bütünlüğüne özgü bir tehdit yoktur, donanım ya çalışır ya çalışmaz.
  - Yazılım: silinmesi erişilebilirliği, yetkisiz kopyalanması gizliliği, değiştirilmesi bütünlüğü tehdit eder. Değiştirme iki biçimde olabilir: program çalışamaz hale gelir ya da beklenen işi yapmaya devam ederken arka planda başka bir iş de yapar (örneğin verileri şifrelerken bir kopyasını başka bir yere gönderir).
  - İletişim: mesajın yok edilmesi erişilebilirliği, okunması ve trafik deseninin çıkarılması gizliliği, değiştirilmesi, geciktirilmesi, yeniden sıralanması, çoğaltılması ya da sahte mesaj üretilmesi bütünlüğü tehdit eder.
- Saldırı yüzeyi ve katmanlı savunma
  - İnsan saldırı yüzeyi örneği olarak Stuxnet anlatıldı: SCADA sistemine bir kullanıcının flash belleğiyle sızan zararlı yazılım motorları farklı hızda döndürürken kontrol panelinde normal değerler gösterilmesini sağladı ve tesisi fiziksel olarak çalışamaz hale getirdi.
  - Katman sayısı azsa (örneğin herkese yönetici yetkisi verilmişse) küçük saldırı yüzeyi bile ciddi risk oluşturur, büyük yüzey yüksek risktir. İyi bir katmanlı yapıda, en az yetki ve izolasyonla küçük yüzey düşük, büyük yüzey orta risk oluşturur.
- Güvenlik stratejisi
  - Kullanıcı kimlik doğrulamadan erişim kontrolüne kadar politikaların önceden belirlenmesi ve geri dönüş için gereken sürenin planlanması stratejinin kapsamındadır. Değerlendirme (evaluation) hem riskin hem varlığın değerlendirilmesini içerir ve sonraki konu olan BT güvenlik yönetiminin temelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
