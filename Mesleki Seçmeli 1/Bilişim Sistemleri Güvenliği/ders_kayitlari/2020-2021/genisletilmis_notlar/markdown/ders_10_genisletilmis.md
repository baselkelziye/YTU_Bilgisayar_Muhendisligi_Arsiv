# Ders 10 Genişletilmiş Notu: Protokol Güvenliği Tekrarı ve Servis Engelleme (DoS) Saldırıları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Ağ protokollerinin güvenlik açısından tekrarı
- 2. İnternete bağlı olmak ve TLS ihtiyacı
- 3. Servis engelleme (DoS) saldırılarının tanımı ve türleri
- 4. SYN flood saldırısı
- 5. SYN cookie savunması
- 6. Amplification (kuvvetlendirme) saldırıları
- 7. Flooding ve IoT botnetleri: Mirai
- 8. Savunmalar ve saldırganın cevabı: Project Shield, GitHub saldırısı, istemci bulmacası
- Örnek Sorular

## 1. Ağ protokollerinin güvenlik açısından tekrarı

Dersin ilk bölümü, önceki haftada ağ protokollerine güvenlik açısından yapılan bakışın kısa bir özetidir. Ders boyunca kullanılan slaytların kapağı "Protocol Security and DoS Attacks" başlığını taşır (ekrandan, 00:05:00). Hoca, programlama ortamları, çalışma zamanı ortamları, işletim sistemleri ve web yapılarından sonra ağ yapısına da aynı gözle bakıldığını hatırlattı; bu haftanın asıl konusu ise servis engelleme saldırılarıdır.

### 1.1 Ethernet

Hem yerel ağda (LAN) hem de şehir ölçeğindeki ağlarda (metro Ethernet) veri bağlantı katmanında en çok kullanılan protokol Ethernet'tir. Ethernet, veri bağlantı katmanının içindeki ortam erişim denetimi (Medium Access Control, MAC) alt katmanıdır. Bir hosta IP adresiyle ulaşmak istesek bile paketler fiilen MAC adresi üzerinden gönderilir; katmanlı yapı içinde IP adresleri MAC adreslerine çevrilir.

Eski bus topolojisinde her host diğer bütün hostların trafiğini dinleyebiliyordu. Bunu iyileştirmek için fiziksel tasarım değişikliğiyle anahtarlamalı Ethernet (switched Ethernet) geliştirildi. Ama asıl sorun şudur: Ethernet protokolünün tasarımında güvenliğin üç temel unsuruna yönelik hiçbir tedbir yoktur.

- Gizlilik (confidentiality): çerçevenin içeriği korunmaz.
- Kimlik doğrulama (authentication): çerçeveyi gönderdiğini iddia eden tarafın gerçekten o olduğunu kanıtlayan bir mekanizma yoktur.
- Bütünlük (integrity): gelen çerçevenin değişmediğini kriptografik olarak garanti eden bir mekanizma yoktur.

### 1.2 ARP ve gratuitous ARP

Üst katmandaki ağ adresleriyle Ethernet adresleri arasındaki dönüşümü adres çözümleme protokolü (Address Resolution Protocol, ARP) yapar. Slayttaki örnekte istemci bütün MAC'lere yayın yaparak "Hangi MAC adresinin IP'si 192.168.1.1?" diye sorar (ekrandan, 00:10:00). Doğal olarak yalnız o IP'ye sahip hostun cevap vermesi beklenir; ama hiçbir şey kötü niyetli bir hostun başka bir host adına cevap vermesini engellemez. Önceki derste anlatılan araya girme (man-in-the-middle) saldırısı da buna dayanır. Büyük ağlarda yayının ağa yayılma süresi nedeniyle, ağın ortasında bulunan bir saldırgan gerçek hosttan önce cevap verebilir.

ARP'nin önceki derste konuşulmayan bir özelliği daha vardır: gratuitous ARP, yani hostların "iyilik olsun diye" gönderdiği ARP bilgisi. Normalde MAC adresi ARP sorgusuyla öğrenilir, ama bu ilk iletişimde bir gecikme demektir. Bu gecikmeyi azaltmak için ARP, hostların kendi MAC adreslerini IP adresleriyle birlikte belirli aralıklarla duyurmasını sağlayan bir mekanizmaya da sahiptir. Kötü niyetli bir host farklı IP adresleri için kendi MAC adresini duyurursa, o IP'lerle iletişim kurulacağı zaman hiç yayın yapılmadan önceden gelmiş bu bilgi kullanılır ve paketler doğrudan saldırgana gider. Slaytın özetiyle: ARP'de yerleşik güvenlik yoktur; saldırgan, ARP isteklerine cevap vererek ya da gratuitous ARP duyurusu göndererek bir hostu taklit edebilir.

### 1.3 IP

IP güvenilir bir protokol değildir; paketleri elinden gelen en iyi şekilde (best effort) iletmeye çalışır. Paket aktarımında yalnız hedef IP adresi önemlidir. Kaynak adresi gönderen taraf pakete kendisi yazar; bu yüzden o alana gerçek ya da sahte her adres yazılabilir (IP spoofing).

Pakette bir kontrol toplamı (checksum) vardır, ama bu kriptografik bir toplam değildir. Yalnız başlık bitlerinin bozulup bozulmadığını sınamak için konur. Saldırgan paketin içeriğini değiştirip kontrol toplamını zorlanmadan güncelleyebilir; hedefe vardığında toplam doğru olacağı için hedef paketi değiştirilmiş başlığa göre işler. Hoca, IP'nin özgün tanımında güvenlikle ilgili bazı öngörüler yapılmış olsa da bugün uygulanan haliyle IP'de güvenlik özelliği olmadığını vurguladı.

> **Ders sonrası not:** Hoca bu kontrol toplamını CRC (Cyclic Redundancy Check) tipi olarak andı. IPv4 başlık kontrol toplamı büyük olasılıkla 16 bitlik birler tümleyeni toplamıdır; CRC (CRC-32) Ethernet çerçevesinin sonundaki FCS alanında kullanılır. Varılan sonuç değişmez: ikisi de kriptografik değildir ve saldırgan tarafından yeniden hesaplanabilir.

### 1.4 BGP

Sınır ağ geçidi protokolü (Border Gateway Protocol, BGP) ile internet servis sağlayıcılar internetteki varlıklarını duyurur; ülkeler ve kıtalar arası bağlantı da bu protokole dayanır. Slayttaki iki nokta şunlardır (ekrandan, 00:15:00): kimlik doğrulama yoktur, başkasının ağını duyurmak mümkündür; ve bu sık olur, çoğu zaman operatör hatasıyla. Önceki derste konuşulan örnekte Pakistan'da yapılan hatalı bir güncelleme bütün dünyada YouTube erişimini kesmişti. Hoca bunun bir saldırıdan çok yanlış yapılandırmanın sonucu olduğunu belirtti. Protokole güvenli bir sürüm (Secure BGP) için güncellemeler yapıldığını, ama BGP'nin kendisinde kimlik doğrulama olmadığını söyledi.

> **Ders sonrası not:** Hoca "şu anda Secure BGP kullanılıyor" dedi. BGP'yi güvenli hale getiren eklentiler (RPKI, BGPsec gibi) büyük olasılıkla vardır, ama internetin tamamında yaygın olarak kullanılmaz; bu yüzden hocanın da söylediği gibi sahte ya da hatalı duyurular hâlâ mümkündür.

### 1.5 TCP

TCP, fiziksel ve veri bağlantı katmanında Ethernet, onun üzerinde IP olduğu düşünülürse, bu güvenilir olmayan yapının üzerinde verinin bir noktadan diğerine sıralı ve düzgün aktarılmasını sağlayan protokoldür. Veri taşıma katmanında segmentlere bölünür, segmentler ağ katmanı üzerinden gönderilir, alıcı ile verici arasında bir onay mekanizması çalışır; alıcıda eksik olan segmentler yeniden gönderilir ve alıcı bunları sırasıyla uygulamaya iletir. Bunun için TCP bağlantı kullanır. Bağlantı, istemci ile sunucu arasında üç paketin alışverişiyle kurulur: üç yollu el sıkışma (3-way handshake).

Slaytlarda bundan sonra DNS rebinding ve ona karşı korumalar ile DNSSEC geliyordu; hoca bu ikisinin bir bütün olduğunu söyleyip bu slaytları atladı ve sonraki derste döneceğini belirtti.

## 2. İnternete bağlı olmak ve TLS ihtiyacı

Hocanın tekrar bölümünden çıkardığı sonuç şudur: internete bağlıysak her an tehdit altındayız. Saldırı yalnız web üzerinden gelmek zorunda değildir; Ethernet, IP, TCP ya da uygulama seviyesinde olabilir. Bütün saldırılardan korunmak mümkün değildir. Ama daha az zarar görmek ve belirli bir güvenlik düzeyini garanti etmek istiyorsak kriptografiden mutlaka yararlanmamız gerekir: taşıma katmanında kriptografik temellere oturan karşılıklı haberleşme kurulmalıdır. Bunun genel adı TLS'dir (Transport Layer Security).

## 3. Servis engelleme (DoS) saldırılarının tanımı ve türleri

### 3.1 Tanım ve kalite ölçütü

Servis engelleme (Denial of Service, DoS) saldırısında bir hizmet sağlayıcı, yani bir sunucu (tek bir fiziksel makine olmak zorunda değil) hedeftir. Siteye doğru ya da siteden dışarı o kadar çok trafik oluşturulur ki site, hizmet vermesi gereken gerçek kullanıcılara hizmet veremez. Slayttaki tanım (ekrandan, 00:20:00):

- Amaç: büyük bir siteyi ağ trafiğiyle boğarak gerçek istekleri işleyemez hale getirmek.
- Yöntem: saldırganın çok emek harcamadığı, ama isteklerin kurban için işlemesi zor ve pahalı olduğu bir mekanizma bulmak.

Hoca burada mekanizmadan çok bir ölçütün önemli olduğunu vurguladı: kaliteli bir DoS saldırısında saldırgan işlemci, bellek ya da ağ kapasitesi olarak çok az kaynak kullanır, buna karşılık kurban noktasında servise erişilemeyecek ölçüde kaynak tüketimini tetikler.

### 3.2 İki kategori: bug ve flood

- **Bug (hata) kategorisi:** genelde uygulama seviyesindeki bir protokolün tasarımından kaynaklanan ve asimetri içeren saldırılar. İstekler kısa, cevaplar uzundur; ya da basit bir istek sunucu tarafında çok fazla işlem gücü veya bellek gerektirir.
- **Flood (sel) kategorisi:** daha fiziksel bir saldırı olarak düşünülebilir. Saldırı altındaki siteye ya da o siteden dışarıya, sitenin bağlantı kapasitesinin çok üstünde trafik oluşturulur. Bu genelde botnet ile yapılır.

Her iki tür de her katmanda olabilir: link katmanında, IP ve router seviyesinde, TCP/UDP taşıma katmanında, uygulama katmanında (web sunucusu, DNS sunucusu). Her katmandaki gözden kaçmış, tetiklenebilir tasarım hataları birer DoS saldırısına dönüştürülebilir; ya da bir katmana ayrılmış kapasiteden fazla trafik üretilerek o katman, hatta birden fazla katman devre dışı bırakılabilir. Hoca bunu en sıkıntılı ve en tehlikeli saldırı tiplerinden biri olarak niteledi.

## 4. SYN flood saldırısı

### 4.1 TCP el sıkışmasında sunucunun tuttuğu durum

Bütün TCP bağlantılarının başında istemci ile sunucu arasında üç paketlik bir el sıkışma vardır. Hoca bundan yola çıkan saldırıyı "çok can sıkıcı, günümüzde hâlâ geçerli, karşı taraf tedbir almadıysa onu çökertecek" bir saldırı olarak tanıttı. Bu saldırının bant genişliğiyle bir ilgisi yoktur: gigabitlerce bant genişliği olan bir sunucu bile çok kısa sürede hizmet veremez hale getirilebilir.

Slayttaki diyagram (ekrandan, 00:25:00) şu adımları gösterir:

```text
İstemci (C)                                   Sunucu (S)
                                              Listening
 SYN:      SN_C <- rand_C, AN_C <- 0     -->
                                              Store SN_C, SN_S  (kırmızı kutu)
 SYN/ACK:  SN_S <- rand_S, AN_S <- SN_C  <--
                                              Wait
 ACK:      SN <- SN_C, AN <- SN_S        -->
                                              Established
```

Kırmızı kutudaki kısım, yani $SN_C$ ve $SN_S$, her gelen bağlantı isteği için sunucuda saklanan bilgidir. Bu bilgi küçüktür: iki sıra numarası, yani 64 bit; ek alanlarla birlikte abartılsa bile 128 bit civarındadır.

<!-- BELİRSİZ: altyazıda sıra numarası boyutu "102 bit" diye geçiyor; bu büyük olasılıkla Whisper hatası. TCP sıra numaraları 32 bittir ve hoca toplamı 64 bit dedi, bu yüzden 32 bit olarak yazıldı. -->

### 4.2 Backlog kuyruğunun doldurulması

Sorun, sunucuda üçüncü paketi (ACK) gelmemiş bu kayıtlardan saklanabilecek sayının sınırlı olmasıdır. İlk iki paketi alınıp verilmiş, üçüncüsü beklenen bağlantıların tutulduğu alana backlog kuyruğu denir.

Hocanın örneği adım adım:

- Verilen: sunucuda backlog için 1000 yer ayrılmış, zaman aşımı 3 dakika.
- Saldırgan, her biri farklı ve sahte bir IP adresinden gelen 1001 SYN paketi gönderir. Bu adresler gerçekte bağlantı istememiştir; SYN/ACK onlara gider, bu yüzden üçüncü paket hiçbir zaman gelmez.
- 1000 yer dolar, 1001. istek için yer kalmaz. 1000 SYN göndermek saniyeler içinde yapılabilir.
- Zaman aşımları dakika mertebesindedir; çünkü internetin büyüklüğü, gecikmeleri ve paket kayıpları yüzünden gerçek istemcilerin de uzun süre beklenmesi gerekir.
- 3 dakika sonra bir yer açılır ve o anda şanslı olan bir istemciye verilir; sonra bir sonraki, sonra bir sonraki. Bu 3 dakika boyunca gerçekten erişmeye çalışan bir sürü istemciye cevap verilemez.
- Bu sırada hem gerçek hem sahte istekler gelmeye devam eder. Sunucu inanılmaz yavaşlar ve hoca bunu "çıkışı olmayan bir sarmal" diye tarif etti.

Slayttaki "Core Problem" özeti (ekrandan, 00:30:00): sunucu, istemcinin kimliğini (istemci cevap verdiğinde) doğrulamadan önce kaynak (bellek) ayırır.

### 4.3 Kötü çözümler ve gerçek çözüm

Hoca sınıfa çözümü sordu ve akla gelen iki çözümün neden kötü olduğunu açıkladı:

- **Backlog boyutunu büyütmek:** 1000 yerine 10.000 ya da 100.000 yapmak bir şey değiştirmez; onları doldurmak da sorun değildir.
- **Zaman aşımını kısaltmak:** saldırganın etkisini azaltır, ama internetin yapısı yüzünden uzun bekleme gerektiren gerçek istemciler de bağlanamaz hale gelir.

Gerçek çözüm: üç yollu el sıkışma tamamlanana kadar sunucu o bağlantıyla ilgili hiçbir durum bilgisi tutmamalıdır. Hoca bunu "tavuk-yumurta ilişkisi gibi" diye sundu: bilgiyi istemciye tutturacağız, ama istemcinin bu bilgiyi bize sahte olarak geri göndermesini de engellememiz gerekiyor. Yani işin içine kriptografi girer.

## 5. SYN cookie savunması

### 5.1 Fikir ve formüller

Slayttaki fikir (ekrandan, 00:35:00): $SN_C$ ve $SN_S$'yi saklamak yerine istemciye bir "cookie" geri gönder. Sunucu SYN/ACK'teki kendi sıra numarasını rastgele seçmek yerine istemciden gelen bilgilere bağlı olarak kriptografik biçimde hesaplar:

$$L = MAC_{key}(SAddr,\ SPort,\ DAddr,\ DPort,\ SN_C,\ T)$$

$$SN_S = (T \,\|\, mss \,\|\, L)$$

- $SAddr$, $SPort$: istemcinin kaynak adresi ve portu.
- $DAddr$, $DPort$: hedef adres ve port, yani sunucu ve erişilmek istenen hizmet.
- $SN_C$: istemcinin sıra numarası.
- $T$: 64 saniyede bir artırılan 5 bitlik sayaç.
- $mss$: sunucunun belirleyip gönderdiği en büyük segment boyutu (maximum segment size).
- $MAC$: mesaj doğrulama kodu (Message Authentication Code), yani anahtarlı güvenli bir özet. Anahtar açılışta rastgele seçilir (slaytta "picked at random during boot").
- $\|$: birleştirme (concatenation).

Hoca sayacın taşma süresini hesapladı:

- 5 bit, $2^5 = 32$ farklı değer demektir (0'dan 31'e).
- Sayaç $64 = 2^6$ saniyede bir arttığına göre başa dönme süresi $2^5 \cdot 2^6 = 2^{11} = 2048$ saniyedir.
- $2048 / 60 \approx 34{,}1$ dakika; hocanın ifadesiyle "35 dakika civarı".

Anahtarın güzelliği şudur: istemcinin gönderilen değeri açması ya da içine bakması gerekmez, yalnız aynen geri göndermesi gerekir. Bu yüzden anahtarı karşı tarafa aktarma derdi yoktur; anahtarı sunucu kendisi seçer, örneğin işletim sistemi açılırken rastgele.

### 5.2 Doğrulama

Dürüst istemci ACK'i $AN = SN_S$ ve $SN = SN_C + 1$ ile gönderir; sunucu soket için ancak $SN_S$ geçerliyse yer ayırır (ekrandan, 00:35:00). Üçüncü mesajda sunucunun elinde şunlar vardır: istemcinin geri gönderdiği $SN_S$ (içinde $T$ ve $L$), istemcinin sıra numarası, kaynak/hedef adres ve portlar. $mss$ zaten sunucunun kendi belirlediği değerdir. Sunucu aynı anahtarla MAC'i yeniden hesaplar; içinden doğru değerler çıkıyorsa istemci dürüsttür, bağlantı kurulmuş sayılır ve ancak bundan sonra bağlantı durumu tutulmaya başlanır. Slaytın sağ altındaki notta, sunucu durum saklamadığı için bazı TCP seçeneklerinin kaybolduğu da belirtilir.

### 5.3 Bedeli ve pratikte kullanımı

Yöntemin tek sıkıntısı, sunucuda sürekli kriptografik hesap gerektirmesidir; sunucular hiç durmadan bağlantı kurup sonlandıran yapılardır. Bu yüzden genelde şöyle uygulanır: backlog kuyruğundaki boş yer sayısı kritik bir değerin altına düşerse sunucu SYN cookie mantığını başlatır, kuyruk rahatlayınca durdurur. Hocanın örneğinde iki eşik verilir: kuyruk %70 ya da daha fazla doluysa SYN cookie'yi başlat, %30 ya da daha az doluysa durdur. Böylece sunucudaki işlem yükü dengelenir.

> **Hocanın vurgusu:** SYN cookie günümüzde aktif ve etkin olarak kullanılan bir yöntemdir, özellikle bu dinamik eşikli biçimiyle.

## 6. Amplification (kuvvetlendirme) saldırıları

### 6.1 Açık DNS çözücülerle kuvvetlendirme

Hoca bu türü "en tehlikeli saldırı" diye tanıttı. Amplification, kuvvetlendirme ya da artırma demektir. Senaryo şöyledir:

- Saldırgan bir botnet kullanır; slaytta tek bir bot gösterilir, ama binlerce, on binlerce olduğu varsayılır.
- Bot, açık DNS çözücü (open DNS resolver) denen DNS sunucularına "example.com ile ilgili ne var ne yoksa, bütün DNS kayıtlarını göster" diye sorgu gönderir.
- Bu sorgularda kaynak adres olarak kurban bilgisayarın (target victim) adresi yazılır.
- Basit sorgular karşılığında dolu dolu cevaplar kurbana gider; üç değil, otuz, üç yüz, bin tane. Kurbanın ağ bant genişliği sıfıra iner, çünkü gelen paketler büyüktür ve çok farklı kaynaklardan hiç durmadan gelir.

Kurbanın kendisine gelen paketi durdurma şansı yoktur; ancak geldikten sonra çöpe atabilir, yani işlemeyebilir. Bu tür saldırılarda soru ile cevap boyutu arasında 60-70 kat, hatta daha fazla fark olabilir.

### 6.2 Açık DNS çözücü nedir

Açık DNS çözücü, kendisine gelen her isteği kontrol etmeden cevaplayan DNS sunucusudur. Normalde DNS sunucuları hizmet verdikleri alan adına bağlı istemcilere hizmet verir; DNS hizmetini kurum kendisi kurar. Hocanın örneği Google'ın genel DNS sunucularıdır: teknik olarak bunlar da açık çözücüdür, çünkü yalnız Google alanındaki hostlara değil herkese hizmet verir. Google bu senaryoya karşı dışarıdan gelen sorgu tiplerini kuvvetlendirmeye yol açmayacak şekilde kısıtladığını söyler. Ama ANY gibi "her şey" sorguları olmasa bile bazı sorguların cevapları yine çok uzun olabilir; yani her şeyi kurala göre yaptığınızda bile cevap, sorudan kat kat büyük olabilir.

> **Ders sonrası not:** Hoca Google DNS adreslerini "4444 veya 8888" diye söyledi; doğru adresler 8.8.8.8 ve 8.8.4.4'tür.

### 6.3 UDP kuvvetlendiricileri: DNS ve NTP

UDP'de kuvvetlendirme yapmak daha kolaydır, çünkü TCP'deki gibi bağlantı kurma ve üç yollu el sıkışma yoktur; UDP paketi gelir ve olduğu gibi değerlendirilir. UDP üzerine kurulu iki temel uygulama protokolü öne çıkar (ekrandan, 00:40:00):

- **DNS:** ANY sorgusu, sunucunun bir alan adı hakkında bildiği bütün kayıtları döndürür. Önceki örnekteki gibi çok tehlikelidir.
- **NTP:** internette zaman senkronizasyonu sağlar. Servisin nasıl çalıştığını ve performansını izlemek için konmuş MONLIST komutu, yakın zamanda zaman soran son 600 istemcinin listesini döndürür. Çok basit bir komut karşılığında 600 istemcinin bilgisi dökülür; adlarla birlikte dökülürse her biri 10, 30, 40 bayt olabilen çılgın büyüklükte bir liste gelir ve bu hiç durmadan tekrarlanır.

Slaytın son satırı koşulu açıkça söyler: bu saldırı ancak tek bir paket göndererek büyük bir cevap alınabiliyorsa işe yarar; aksi halde adres sahteciliği bir şey kazandırmaz.

### 6.4 Gerçek saldırı büyüklükleri

Hocanın verdiği örnekler:

- **2013, DNS:** 300 Gbps'lik dağıtık DoS. 31 bin yanlış yapılandırılmış açık çözücü kullanıldı; bunlar üç farklı servis sağlayıcı ağına dağılmıştı ve bu sağlayıcılar IP sahteciliğine izin veriyordu. Sunucuların her birinin bağlantısı 10 Mbps civarındaydı; toplam yaklaşık $31.000 \times 10\ \text{Mbps} = 310\ \text{Gbps}$, yani 300 Gbps mertebesi (ara adım eklendi).
- **2014, NTP:** yalnız 4500 NTP sunucusuyla, kuvvetlendirme faktörü daha yüksek olduğu için 400 Gbps'lik saldırı. Hocanın karşılaştırması: bir yıl içinde yüzde 30 daha yüksek kapasite ($400/300 \approx 1{,}33$), neredeyse yedide bir sunucuyla ($4500/31.000 \approx 1/6{,}9$).

> **Hocanın vurgusu:** Yanlış yapılandırma çok ciddi sıkıntılara yol açabilir.

### 6.5 Memcached

Hoca Memcached'i statik web içeriğinin önbelleğe alınması için tasarlanmış bir sistem olarak anlattı: her seferinde dosya sisteminden dosyayı açıp okuyup gönderme yükünü ortadan kaldırmak için. Basın sektöründe duyulan bir ihtiyaçtan doğmuştur; gazete ve magazin sayfalarında çok sayıda görüntü, animasyon, video gibi içerik vardır. Ayrıca sayfalarda kontrolsüz biçimde çok büyük belgeler (5, 10, 100 MB) yayımlanabilir.

Saldırı şöyle anlatıldı: önce ilk isteklerle büyük belgenin Memcached'e girmesi sağlanır; sonra farklı hostlardan hiç durmadan aynı belge istenir ve Memcached'den çok hızlı servis edilir. Analizlere göre istek ile geri gönderilen belge arasında boyut olarak 50 bin kata kadar fark olabilir. Hoca bunu "ölümcül bir durum" diye niteledi.

Bunun ardından ekranda The Wall Street Journal'ın "Cyberattack Knocks Out Access to Websites" haberi (21 Ekim 2016) ve ABD haritası üzerinde kesinti yoğunluğu gösterildi (ekrandan, 00:45:00). Haritada ne kadar kırmızıysa o kadar yoğun trafik vardır; Twitter, Amazon Web Services, PayPal, Netflix, SoundCloud, Spotify, GitHub, Reddit ve New York Times etkilenmiştir. Hoca bu 2016 sonu saldırısının tam analizinin netleşmediğini, ama 1,2 Tbps mertebesinde trafik oluşturduğunun düşünüldüğünü söyledi ve büyüme hızına dikkat çekti: 300 Gbps'den 400 Gbps'ye, oradan 1,2 Tbps'ye.

> **Ders sonrası not:** Hoca bu saldırıyı "tamamen Memcached üzerine kurulu" diye anlattı. 21 Ekim 2016 kesintisi büyük olasılıkla Mirai IoT botnetiyle DNS sağlayıcısı Dyn'a yapılan saldırıdır. Memcached kuvvetlendirmesi ise büyük olasılıkla 2018'de görüldü; burada saldırgan, sahte kaynak adresli küçük UDP istekleri internete açık Memcached sunucularına gönderir ve büyük cevaplar kurbana gider (bölüm 8.2'deki 1,35 Tbps'lik GitHub saldırısı büyük olasılıkla budur). Memcached de büyük olasılıkla genel amaçlı bir bellek içi anahtar-değer önbelleğidir; yalnız statik web sayfaları için değildir.

## 7. Flooding ve IoT botnetleri: Mirai

### 7.1 IoT cihazlarıyla sel saldırısı

Bu saldırıda kuvvetlendirme yoktur, sel (flooding) vardır: ağı paketlerle doldurmak. Asıl önemli olan, internet bağlantısı olan IoT cihazlarının kullanılmasıdır: router'lar, switch'ler, yazıcılar, telefonlar, kameralar, set üstü kutular. Bu cihazlar çok yüksek kapasitede trafik üretmek için kullanılır: SYN paketleri, ACK paketleri, UDP paketleri ve GRE paketleri gönderirler.

> **Ders sonrası not:** Hoca GRE'yi "Generalized Routing Encapsulation", yönlendirme bilgisini yayın mantığıyla yayan bir Cisco protokolü diye anlattı. Doğru açılım Generic Routing Encapsulation'dır; Cisco tarafından geliştirilmiştir, ama büyük olasılıkla yönlendirme bilgisi yayan bir protokol değil, paketleri başka paketlerin içine koyan bir tünelleme protokolüdür.

### 7.2 Saldırının hedefi ve botnetin çalışma mantığı

Saldırı, Mirai'nin ayrıntılarını yayımlayan bir güvenlik blogunu (KrebsOnSecurity) hedef aldı; saldırganlar bu ayrıntıların yayımlanmasından hoşlanmıyordu. Hoca bunu bir karartma girişimi olarak yorumladı.

Botnetin çalışma mantığı şöyle anlatıldı:

- İnternet taranır, cihazlar tespit edilir.
- Bu cihazlarla ilgili raporlar oluşturulur.
- Raporlara göre hangi cihazın nasıl ele geçirileceğine dair stratejiler belirlenir ve buna göre paketler, betikler üretilir.
- Betiklerle cihazlara saldırılır; ele geçirilenler bir listede tutulur.
- Ele geçirilen cihazlara komut gönderilir: saldırıyı başlat ya da durdur; hedef IP (kaynak adres olarak mı, hedef adres olarak mı yerleştirilecek, yani yansıtmalı mı doğrudan mı); saldırı tipi (UDP DNS flood, TCP, GRE); saldırının süresi.

### 7.3 Şifre tahmini

Saldırganların internetteki belgelerden yararlanarak çok büyük bir şifre veritabanı oluşturduğu anlaşıldı. Ekrandaki "Password Guessing" tablosu şifre ile cihaz tipini eşleştirir (ekrandan, 00:50:00): DVR'lar, IP kameralar, yazıcılar, router'lar, VoIP telefonlar gibi cihazların fabrika çıkışındaki varsayılan şifreleri, ve cihaz tipi "Unknown" olan, basit sayı dizileri ile "admin", "root", "guest", "password" gibi yaygın kelimelerden oluşan genel şifreler. Bu veritabanıyla şifre denenerek IoT cihazlarına girilmeye çalışılır.

Hoca bunu iki hafta önceki web saldırıları konusuyla bağladı: yerel ağdaki bir yazıcının şifresini kimsenin tahmin edemeyeceğini ya da bilse bile dışarıdan giremeyeceğini düşünerek gönül rahatlığı içinde olunabilir; ama kötü niyetli bir sayfaya erişildiğinde yerel sistemin betiklerle ele geçirilebileceği gibi, bu cihazlar da ele geçirilebilir. Üstelik bazıları (örneğin evi, garajı uzaktan izlemek için kullanılan kameralar) doğrudan internete bağlıdır.

Ekrandaki zaman grafiğine göre (Ağustos 2016'dan Şubat 2017'ye) ele geçirilen cihaz sayısı 2016'nın son aylarında tepe yaptı; sonuçta yaklaşık 600 bin cihaz ele geçirildi.

### 7.4 Port değiştirmek çözüm değil

Bazı cihazlarda yönetim portları değiştirilmiştir: standart SSH portu 22 yerine 2222, ayrıca 6789, 8080; Telnet için 23 yerine 2323. Hocaya göre bu çözüm değildir:

- Bu portların değeri cihazların kullanım kılavuzunda yazar ve kılavuzlar çevrimiçi yayımlanır. Şifreleri toplamak için böyle bir tarama yapan saldırgan, hangi cihaza hangi porttan erişildiği bilgisini de toplar.
- Ağ taraması (network scanning) ile portlar bulunur: porta SYN gönderilir, SYN/ACK gelirse port aktif demektir ve bağlantının devamı getirilmeye çalışılır.

### 7.5 Saldırının büyüklüğü

Hedef blog o sırada Akamai'den hizmet alıyordu. Hocaya göre Akamai'nin o güne kadar bir DDoS saldırısında gördüğü en yüksek bant genişliği 363 Gbps iken bu saldırıda oluşan trafik 555 Gbps oldu.

<!-- BELİRSİZ: 00:54:09-00:54:32 arası altyazı Whisper tarafından bozulmuş; 555 Gbps değeri ve blogun ardından Google Project Shield'e geçtiği bilgisi bu bozuk bölümden çıkarıldı. -->

## 8. Savunmalar ve saldırganın cevabı

### 8.1 Google Project Shield

Hedef blog bunun üzerine Google'ın Project Shield hizmetine geçti. Slayttaki açıklama (ekrandan, 00:55:00): DDoS saldırıları sık sık içeriği sansürlemek için kullanılır; Mirai örneğinde bir blog saldırı altındaydı. Google Project Shield, Google'ın bant genişliğini haber siteleri, bloglar ve insan hakları kuruluşları gibi savunmasız web sitelerini korumak için kullanır.

Diyagramdaki akış:

```text
Botlar   --- çok sayıda SYN --->      Project Shield Proxy
Botlar   <-- çok sayıda SYN/ACK ---   Project Shield Proxy
Botlar   --- az sayıda ACK --->       Project Shield Proxy  --- siteye ilet --->  Web sitesi
```

Hocanın anlatımıyla: web sitelerinin önünde donanımı çok güçlü cihazlar vardır ve tek görevleri TCP el sıkışmasının yapılıp yapılmadığını, yani üç mesajın gerçekleşip gerçekleşmediğini garanti altına almaktır. Botnetlerden gelen saldırılarda sahte IP adresleri kullanıldığı için iki mesaj vardır, üçüncüsü gelmez. Üçüncü paket (ACK) geliyorsa bu gerçekten bağlantı kurmak isteyen bir istemcidir ve Google'ın barındırdığı ilgili siteye yönlendirilir. Ayrıca SYN flood benzeri saldırılara karşı SYN cookie kullanılabilir; Google bundan da yararlanır.

### 8.2 Saldırganın cevabı: tam bağlantı ve GitHub saldırısı

Bu kez saldırganlar yöntemi değiştirir: gerçek IP adresi kullanır, üçüncü paketi de gönderir (SYN, SYN/ACK, ACK), bağlantıyı kurar, üzerine TLS ile HTTPS'e geçer ve saldırılan siteden olabildiğince büyük bir görüntü, dosya ya da animasyonu hiç durmadan ister. Böylece sel saldırısına karşı korumaların tamamı atlatılmış olur. Ama bu kez saldırıyı yapan botun gerçek adresi ortaya çıkar; site bu adresleri engelleyebilir ya da onlardan gelen trafiği sınırlayabilir. Hoca bu karşılıklı hamleleri "tam bir hırsız-polis oyunu" diye niteledi.

Hocanın örneği 1,35 Tbps'lik GitHub saldırısıdır. Web isteklerine bir JavaScript enjekte edildi. O dönem bir devlet aktörüne atfedildiği çok konuşuldu, ama belgelenemedi; hoca bizim açımızdan önemli olanın saldırının kendisi olduğunu söyledi. İşleyiş:

- Kullanıcı gerçek bir siteye normal bir istek gönderir ve bağlantı kurar.
- Sayfadaki reklam gibi bileşenlere yapılan saldırı sonucunda, sayfa kullanıcıya geldiğinde kullanıcı fark etmeden arka planda kötü niyetli bir sunucuya bağlantı açar.
- Oradan kullanıcıya bir JavaScript dosyası enjekte edilir. 100.000 kullanıcı varsa 100.000 tarayıcı bu dosyayı alır ve dosya GitHub'a inanılmaz bir trafik üretir.
- Her şey kurala uygundur: TCP bağlantısı düzgün kurulmuş, HTTPS'li içerik gelmektedir. Bu trafikle başa çıkmak pek mümkün değildir.

<!-- BELİRSİZ: enjekte edilen dosyanın adı altyazıda "imageflat.js" diye geçiyor; kare yok, ad doğrulanamadı. -->

### 8.3 İstemci bulmacası (client puzzle)

İstemcilerden gelen trafiği sınırlama fikrinden doğan yöntemlerden biri istemci bulmacasıdır. Gerekçe: istemcinin işlemcisi daha yavaş, belleği daha az ve bellek erişimi daha yavaştır. O halde istemciye bellek ya da işlemci yoğun bir hesap gönderilir ve cevabı bulmadan geri dönmesine izin verilmez. Slayttaki örnek (ekrandan, 01:00:00):

- Fikir: her istemciyi her bağlantı için orta düzeyde iş yapmaya zorlamak.
- Sunucu $C$ gönderir.
- İstemci, $LSB_n(\text{SHA-1}(C \,\|\, X)) = 0^n$ olacak bir $X$ bulur; yani $C$ ile $X$'in birleşiminin SHA-1 özetinin en düşük anlamlı $n$ biti sıfır olmalıdır.
- Varsayım: bulmaca istemci için $2^n$ iş alır (1 GHz çekirdekte 0,3 s); çözümü kontrol etmek sunucu için önemsizdir (tek bir SHA-1).

Hocanın yorumu: 1 GHz'lik işlemcide çözüm 300 ms sürdüğüne göre, arka arkaya hiç durmadan istek yapmak isteyen bir saldırganın istekleri arasında en az 300 ms olmak zorundadır; her istekte sunucudan gelen $C$ değiştiği için her seferinde yeniden hesap gerekir. Sunucu için kontrol çok kolaydır. Bellek hızının istemcide düşük olmasından yola çıkan bellek yoğun bulmacalar da vardır. $n$ değeri saldırının şiddetine göre artırılıp azaltılarak hesaplanması gereken iş ayarlanabilir.

Sorunları:

- Hem sunucu hem istemci tarafında protokol değişikliği gerekir. Oysa SYN cookie'de istemci tarafında hiçbir değişiklik gerekmez; işletim sistemi çekirdeğine bir güncelleme ile rahatça eklenir ve uygulamalar etkilenmez.
- Kötü niyetli olmayan, pille çalışan mobil istemcilerin performansını ciddi biçimde düşürür: daha fazla enerji harcar, pil daha çabuk biter.

Bu yüzden istemci bulmacası iyi bir çözüm olmasına rağmen günümüzde gerçek hayatta kullanılmaz; hoca belki ondan daha iyi bir çözümün ortaya çıkabileceğini söyledi.

> **Ek bilgi (derste anlatılmadı):** $X$'i bulmanın SHA-1'in yapısından yararlanan kısa bir yolu olmadığı varsayılır; istemci farklı $X$ değerlerini tek tek dener. Rastgele bir özetin son $n$ bitinin sıfır olma olasılığı $2^{-n}$ olduğundan beklenen deneme sayısı $2^n$'dir. Bu fikir, büyük olasılıkla daha sonra blokzincirlerdeki iş ispatı (proof of work) mekanizmasının da temeli olmuştur.

## Örnek Sorular

### Soru 1

(derste sözlü, 00:13:28) IP paketlerinde başlığı koruyan kontrol toplamı hangi tiptir ve neden güvenlik sağlamaz?

Derste verilen cevap: Hoca bunu CRC tipi bir kontrol toplamı olarak cevapladı. Kriptografik değildir; yalnız bit bozulmasını yakalar. Saldırgan başlığı değiştirip toplamı yeniden hesaplayabilir ve hedef paketi geçerli sayar.

> **Ders sonrası not:** IPv4 başlık kontrol toplamı büyük olasılıkla 16 bitlik birler tümleyeni toplamıdır; CRC Ethernet çerçevesinde kullanılır. Güvenlik sağlamama gerekçesi aynıdır.

### Soru 2

(derste sözlü, 00:29:32) SYN flood saldırısında backlog kuyruğu dolduğunda çözüm ne olabilir?

Derste verilen cevap:

- Backlog'u büyütmek işe yaramaz; 10.000 ya da 100.000 yer de kolayca doldurulur.
- Zaman aşımını kısaltmak kötü bir çözümdür; uzun bekleme gerektiren gerçek istemciler de bağlanamaz.
- Gerçek çözüm, el sıkışma tamamlanana kadar sunucunun durum tutmamasıdır; bu SYN cookie ile sağlanır.

### Soru 3

(derste sözlü, 00:31:58) SYN cookie'deki $T$ sayacı 5 bitlik ve 64 saniyede bir artıyorsa ne kadar sürede başa döner?

Derste verilen çözüm:

- 5 bit: $2^5 = 32$ değer (0-31).
- Artış aralığı: $64 = 2^6$ saniye.
- Başa dönme süresi: $2^5 \cdot 2^6 = 2^{11} = 2048$ saniye $\approx 34$ dakika (hoca "35 dakika civarı" dedi).

### Soru 4

(ekrandan, 01:00:00) İstemci bulmacasında sunucu $C$ gönderiyor; istemci $LSB_n(\text{SHA-1}(C\|X)) = 0^n$ olacak bir $X$ bulmalı. İstemcinin ve sunucunun yaptığı iş nedir?

Derste verilen cevap: İstemci için iş yaklaşık $2^n$ hesaptır (1 GHz çekirdekte 0,3 s); sunucu çözümü tek bir SHA-1 ile kontrol eder. Bu yüzden bir saldırganın ardışık istekleri arasında en az 300 ms geçmek zorundadır ve $n$ büyütülerek iş artırılabilir.

## Dersin Toparlaması

Ders, Ethernet, ARP, IP, BGP ve TCP'nin tasarımda gizlilik, kimlik doğrulama ve bütünlük sağlamadığını hatırlatarak başladı ve buradan iki sonuç çıkardı: internete bağlı her sistem her katmanda saldırıya açıktır ve zararı azaltmanın yolu taşıma katmanında kriptografidir (TLS). Ardından servis engelleme saldırıları tanımlandı: iyi bir DoS saldırısı saldırgana ucuz, kurbana pahalıdır ve bir protokolün tasarım hatasından (bug) ya da salt trafik hacminden (flood) doğabilir. SYN flood'un backlog kuyruğunu nasıl tükettiği, SYN cookie'nin durumu kriptografik bir cookie olarak istemciye taşıyarak bunu nasıl çözdüğü, DNS, NTP ve Memcached ile yapılan kuvvetlendirme saldırıları ve Mirai gibi IoT botnetleriyle yapılan sel saldırıları gerçek büyüklükleriyle incelendi.

Savunma tarafında Project Shield gibi el sıkışmayı denetleyen proxy'ler, saldırganların gerçek IP ile tam bağlantıya geçmesi ve JavaScript enjeksiyonlu GitHub saldırısı üzerinden "hırsız-polis oyunu" gösterildi; istemci bulmacası ise iyi ama pratikte kullanılmayan bir fikir olarak ele alındı. Hoca DoS konusuna ve atlanan DNS rebinding ile DNSSEC slaytlarına sonraki derste devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
