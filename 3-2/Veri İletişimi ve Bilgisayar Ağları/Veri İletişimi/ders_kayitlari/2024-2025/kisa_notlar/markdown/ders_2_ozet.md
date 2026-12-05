# Ders 2 Çalışma Özeti

## Genel Konular

- Dersin kapsamı ve OSI katmanları
  - OSI referans modelinin yedi katmanından bu derste temel olarak ilk dördü işlenir: fiziksel katman (physical), veri bağı katmanı (data link), ağ katmanı (network) ve taşıma katmanı (transport).
  - Uygulama (application), sunum (presentation) ve oturum (session) katmanları günümüzde tek bir uygulama katmanı altında temsil edilir.
  - Bu katmanlarda hem yazılımsal hem donanımsal protokoller vardır. Bu derste fiziksel katmana başlanır.
- Sinyaller: analog ve dijital
  - Veri, kablolu ya da kablosuz ortamda analog veya dijital sinyallerle iletilir. Slaytta sürekli (continuous) analog sinyal ile ayrık (discrete) dijital sinyal, genliğin (v) zamana (t) göre değişimiyle karşılaştırılır (ekrandan, 00:10:00).
  - Sinyaller periyodik ya da periyodik olmayan (non-periodic) olabilir. Periyot, sinyalin kendini tekrar ettiği süredir.
  - Analog sinyalin bir anlam taşıması için bir örüntüsü olmalıdır. Rastgele değişen, gürültü gibi bir sinyal veri taşıyamaz.
- Analog sinyalin parametreleri (ekrandan, 00:15:00)
  - Basit analog sinyal: $f(t) = A\sin(2\pi f t + \phi)$. Karmaşık analog sinyal: $f(t) = \sum_{n=1,3,5,\dots}^{\infty} \frac{1}{n}\sin(2\pi n f t)$.
  - Genlik (amplitude, v): volt (V), amper (A) ya da watt (W) ile ifade edilir. Bu derste genelde akım sabit, voltaj değişken kabul edilir.
  - Frekans (f): saniyedeki tekrar (cycle) sayısı, birimi hertz (Hz). Periyot ile ters orantılıdır.
  - Faz ($\phi$): derece ya da radyan ile ölçülür. Sinyallerde genelde radyan kullanılır (ör. $\pi/2$ = 90°).
  - Frekans ve zaman birimleri tablosu: Hz–s, KHz–ms, MHz–µs, GHz–ns, THz–ps.
  - Genlik, frekans ve faz değişimlerinin her biri farklı bir ikili koda eşlenebilir. Örneğin 16 farklı frekans kullanılırsa her frekans $\log_2 16 = 4$ bitlik bir diziyi temsil edebilir.
- Dijital sinyaller (ekrandan, 00:20:00)
  - Genelde periyodik değildir (non-periodic).
  - Bit hızı (bit-rate): bir saniyede aktarılan bit sayısı.
  - Bit aralığı (bit-interval): tek bir bitin iletilmesi için geçen süre (saniye).
- İletişimi olumsuz etkileyen öğeler: bozulma (distortion) (ekrandan, 00:25:00 ve 00:30:00)
  - Zayıflama (attenuation): sinyal gücünün ortamda ilerledikçe düşmesi. Birimi desibel (dB). Çözümü yükseltme (amplifying), yani belirli aralıklarla güçlendirici koymak.
  - Gürültü (noise): hat boşta (idle mode) iken bile vardır. Isıl gürültü (thermal noise) atom altı parçacıkların hareketinden, darbe gürültüsü (impulse noise) rastgele elektromanyetik sinyallerden kaynaklanır.
  - Çapraz konuşma (crosstalk): yan yana ya da üst üste gelen hatların birbirinin sinyalini etkilemesi.
  - Gecikme: gerçek zamanlı iletimde verinin geç gelmesi de bir bozulma sayılır.
  - Yayılım (propagation): sinyalin hat içinde ya da havada ilerleyişi.
- Veri taşıma kapasitesi (data carrying capacity)
  - Nyquist teoremi (ekrandan, 00:50:00): $data_{vel} = 2H\log_2 V$ bit/sn. $H$ bant genişliği, $V$ ayrık voltaj seviyesi sayısıdır. Gürültüyü hesaba katmaz.
  - Sinyal-gürültü oranı: $SNR_{dB} = 10\log_{10}(S/N)$.
  - Shannon-Hartley formülü gürültüyü hesaba katar: $data_{vel} = H\log_2(1 + S/N)$ bit/sn. İki formül aynı hıza eşitlenerek kullanılabilecek seviye sayısı bulunur.
- Kodlama türleri
  - Gönderici ve alıcının dijital ya da analog olmasına göre dört grup vardır: dijital–dijital, analog–dijital, dijital–analog, analog–analog.
- Dijital–dijital kodlama (ekrandan, 01:00:00)
  - Ağaç: Unipolar; Polar (NRZ: NRZ-L, NRZ-I; RZ; Biphase: Manchester, Dif-Manchester); Bipolar (AMI, B8ZS, HDB3).
  - Unipolar: 1 için pozitif gerilim, 0 için gerilim yok. İki ana sorunu vardır: DC bileşen ve senkronizasyon.
  - NRZ-L: 1 pozitif, 0 negatif. DC bileşen sorununu çözer, senkronizasyonu çözmez.
  - NRZ-I: her 1 geldiğinde kutup değişir, 0'da değişmez. 1'ler için senkronizasyon sağlanır, 0'lar için sağlanmaz.
  - RZ: 1 için pozitif, 0 için negatif gerilim yalnız bit aralığının ilk yarısında verilir, ikinci yarıda gerilim yoktur.
  - Biphase (en iyi dijital–dijital teknik): Manchester ve Differential Manchester. Bit ortasında kutup değişir, DC bileşen ve senkronizasyon sorunu birlikte çözülür.
  - Bipolar: üç seviye (+, −, 0). 0 V ⇒ 0, + ya da − ⇒ 1. AMI, B8ZS ve HDB3.
- Analog–dijital kodlama
  - PAM (Pulse Amplitude Modulation): analog sinyalden belirli aralıklarla örnek alınır.
  - Örnekler en yakın ayrık seviyeye yuvarlanır (nicemleme, quantization) ve ikili koda çevrilir; bu PCM'dir (ekrandan, 01:50:00).
- Dijital–analog kodlama
  - ASK (Amplitude Shift Keying), faz kaydırmalı kodlama ve QAM. Bit ile baud farkı.
  - Taşıyıcı sinyal (carrier signal).
- Analog–analog kodlama (ekrandan, 02:05:00)
  - AM (Amplitude Modulation), FM (Frequency Modulation), PM (Phase Modulation).

## Hocanın Özellikle Vurguladığı Kısımlar

- Ders terminoloji yoğundur
  - Kavramların yalnız sözlük karşılığı değil, teknik anlamı da bilinmelidir.
- Dijital–dijital kodlama ayrıntılı bilinmelidir
  - Hoca fiziksel katmanda en çok bu kısımla uğraşılacağını, her kategorinin çok ayrıntılı bilinmesini istediğini söyledi.
  - Manchester ve Differential Manchester'ın DC bileşen ve senkronizasyon sorununu birlikte çözdüğü sınavlarda sıkça soruluyor.
  - AMI'de 1'lerde kutup değiştirmenin (inversion) amacının senkronizasyon olduğu soruluyor.
  - Sinyal grafiği verilip hangi tekniğin kullanıldığı ya da gönderilen bit dizisinin ne olduğu soruluyor (B8ZS/HDB3 dahil).
- Hız hesaplarında gürültülü formül kullanılır
  - Hatta gürültü olmaması mümkün olmadığı için önce Shannon-Hartley ile hız bulunur, sonra Nyquist ile seviye sayısı hesaplanır.
- Tek baud'da gönderilen bit sayısı
  - Faz, genlik ve frekans seçenekleri çarpılır, toplam sembol sayısının $\log_2$'si bir baud'daki bit sayısını verir. Bu tür sorular sınavda sorulur.
- Bu teknikler güncel
  - Manchester ve Differential Manchester bugün de kablolu iletişimde kullanılır. Bazı tekniklerin bir arada var olmasının sebebi patent ve üretici tercihleri olabilir.

## Kısa Tekrar Notları

- Fiziksel katmanda veri bir bit dizisi olarak bir sonraki düğüme (hop) gönderilir.
- $f(t) = A\sin(2\pi f t + \phi)$: $A$ genlik, $f$ frekans, $\phi$ faz.
- Bit hızı = saniyedeki bit sayısı; bit aralığı = bir bitin süresi. Bitler eşit aralıklıysa bit aralığı $= 1/\text{bit hızı}$.
- Bozulma türleri: zayıflama (dB, çözüm yükseltme), gürültü (ısıl, darbe), çapraz konuşma, gecikme.
- Nyquist: $2H\log_2 V$ (gürültüsüz). Shannon-Hartley: $H\log_2(1+S/N)$ (gürültülü). $SNR_{dB} = 10\log_{10}(S/N)$.
- Örnek: 3–4 KHz kanal, SNR 24 dB ⇒ $S/N \approx 251$, hız ≈ 8000 bit/sn, seviye sayısı 16 (ekrandan, 00:55:00).
- Unipolar: DC bileşen + senkronizasyon sorunu.
- NRZ-L: DC çözülür. NRZ-I: 1'lerde senkronizasyon. RZ: yarım bit darbe.
- Manchester (derste): 1 = negatiften pozitife, 0 = pozitiften negatife geçiş.
- Differential Manchester (derste): 1 geldiğinde geçiş yönü değişir, 0 geldiğinde önceki geçiş yönü tekrarlanır.
- AMI: 0 = 0 V, 1'ler sırayla +, −, +, ...
- B8ZS: 8 ardışık 0 yerine `000VB0VB` kalıbı konur. Önceki darbe + ise `0 0 0 + − 0 − +`, − ise `0 0 0 − + 0 + −` (ekrandan, 01:25:00).
- HDB3: 4 ardışık 0 değiştirilir. Son değişimden beri gelen 1 sayısı tekse `000V` (önceki + ise `000+`), çiftse `B00V` (önceki + ise `−00−`, önceki − ise `+00+`) (ekrandan, 01:45:00).
- PAM → nicemleme → ikili kod = PCM. Daha çok seviye, analog sinyale daha yakın sonuç.
- Baud ≥ bit sayısı ilişkisi: bir baud bir ya da daha çok bit taşır. 4 faz ⇒ 2 bit/baud; 4 faz × 2 genlik ⇒ 3 bit/baud; 256 sembol ⇒ 8 bit/baud.
- Analog–analog: AM, FM, PM.

## Detaylı Açıklamalar

- Fiziksel katmanda iş bitlerin sinyale dönüştürülmesidir. Üst katmanlarda hata kontrolü, rota ve taşıma biçimi belirlendikten sonra elde bir bit dizisi kalır. Bu dizi kablolu ya da kablosuz ortamda bir sonraki düğüme (ör. modem ya da baz istasyonu) iletilir. Hoca, cep telefonuyla başka bir şehre gönderilen bir mesajın yalnız baz istasyonuna kadar kablosuz gittiğini, istasyonlar arasındaki yolun büyük ölçüde kablolu olduğunu örnek verdi.
- Analog sinyalin genlik, frekans ve faz parametreleri veri taşımak için kullanılır. Yalnız frekans değiştirilerek de veri gönderilebilir: 16 farklı frekans varsa her biri 4 bitlik bir diziye karşılık gelebilir. Gerçek tekniklerde genelde genlik, frekans ve faz birlikte değiştirilir. Birden çok analog sinyal toplanarak karmaşık bir sinyal elde edilebilir; bunları ayırmak için Fourier dönüşümü gibi araçlar vardır, ama bu ders sinyal işleme dersi olmadığı için ayrıntıya girilmedi.
- Bit hızı ve bit aralığı: Slayttaki temsili çizimde bir saniyelik aralıkta 6 bit vardır, bu 6 bit/sn hız demektir. Bir öğrenci bit aralığının $1/6$ saniye olup olmadığını sordu. Hoca bunun teorik olarak, bitler eşit aralıklarla (senkron) gidiyorsa doğru olduğunu, ama bitler arasındaki boşluklar yoldaki bozulmalar yüzünden farklılaşabileceği için her zaman doğrudan bölmenin anlamlı olmayabileceğini söyledi.
- Zayıflama: Bakır kabloda elektronların hareketindeki direnç yüzünden örneğin 15 V ile çıkan sinyal belirli bir mesafe sonra 10, 5, 2 volta düşebilir. Kablo üreticisi belirli bir mesafede ne kadar zayıflama olacağını verir, güçlendirici bu mesafeden önce konur; sinyal okunur, tekrar yükseltilip gönderilir. Kablosuzda zayıflama daha hızlıdır. Hoca, Wi-Fi kaynağından uzaklaştıkça zayıflamanın mesafenin karesiyle arttığını (3 kat uzaklıkta 9 kat) söyledi. Zayıflama yalnız genlikte değil, faz ve frekansta da bozulma olarak görülebilir.
- Gürültü: Hiç veri gönderilmezken bile vardır. İletkendeki atomların ve atom altı parçacıkların hareketi bir ısıl gürültü yayar. Kabloların birbirine yakın durması, kablonun üstüne cihaz konması ya da güneş patlamaları gibi rastgele elektromanyetik etkiler darbe gürültüsü oluşturabilir.
- Çapraz konuşma: Eski analog ev telefonlarında konuşurken arkadan başka bir konuşmanın duyulması bunun örneğidir. Hatlar birbirine yakın geçtiğinde bir hattaki sinyal diğerine yayılır ve onu bozar.
- Gecikme de bir bozulmadır: Canlı bir maçı internet üzerinden izlerken komşudan gol sesinin birkaç saniye önce gelmesi, verinin tam ama geç gelmesinin gerçek zamanlı uygulamada kabul edilemeyeceğini gösterir.
- Kapasite hesabı: Nyquist formülü gürültüsüz ideal kanal içindir. Shannon-Hartley gürültüyü $S/N$ oranıyla hesaba katar. Hoca iki formülün aynı veri hızını verdiğini, bu yüzden önce Shannon-Hartley ile ulaşılabilecek en yüksek hızın, sonra Nyquist ile bu hız için gereken ayrık seviye sayısının bulunabileceğini anlattı. Ayrıntılı çözüm genişletilmiş nottadır.
- Unipolar kodlamanın sorunları: DC bileşen sorunu, gerilimin 0'a anında inememesinden doğar. Hoca bunu gaz pedalından ayağını çeken bir arabanın hemen durmamasına benzetti. Sinyal hiç negatife inmediği için 0 bitinde de hatta bir miktar gerilim kalır; zayıflamayla birlikte alıcı bunun 0 mı 1 mi olduğunu ayırt edemeyebilir. Senkronizasyon sorunu ise ardışık aynı bitlerde (ör. 25 tane 1) hattın sürekli aynı seviyede kalmasıdır; alıcı kaç bit geldiğini (24, 25, 26) karıştırabilir, yani bitin nerede başlayıp bittiğini kaybeder.
- NRZ-L'de 0 için negatif gerilim verildiğinden ("gazdan ayağı çekmek yerine geri vitese takmak") DC bileşen sorunu ortadan kalkar, ama ardışık aynı bitlerde senkronizasyon sorunu sürer. Bu yüzden ya çok küçük çerçeveler gönderilir ya da başka teknik kullanılır. NRZ-I'de her 1'de kutup değiştiği için 1 ağırlıklı verilerde elverişlidir. Hoca, teknik karmaşıklaştıkça gönderici ve alıcının yaptığı hesap arttığı için hızın düştüğünü, verinin tipine göre teknik seçilmesi gerektiğini vurguladı.
- RZ'de her bit bir darbe olarak geldiği için senkronizasyon iyileşir, ama sürekli 1 geldiğinde sıfıra dönüş anlarında yine DC bileşen oluşabilir; bu yüzden Manchester kadar başarılı değildir.
- Manchester'da bit ortasında mutlaka kutup değişir. Hoca Manchester'ın Türkiye dahil Avrupa'da, Differential Manchester'ın Asya'da daha yaygın olduğunu söyledi. İki teknik arasındaki tercihin teknik üstünlükten çok patent ve üretici kararlarına bağlı olabileceğini ekledi.
- B8ZS: AMI'de ardışık 0'lar senkronizasyon sorunu yaratır. Donanım testlerinde 8 ardışık 0'da senkronizasyonun kaybolduğu görüldüğü için 8 sıfır yerine yapay bozulma (corruption) içeren bir kalıp konur. Alıcı, AMI kuralına göre ters kutupta gelmesi gereken bir darbenin aynı kutupta geldiğini görünce bunun yapay bozulma olduğunu, aslında 0 olduğunu anlar.
- HDB3: En fazla 3 ardışık 0'a izin verilir; dördüncü 0 ile birlikte 4'lü grup değiştirilir. Değiştirme kalıbı, son değişimden beri gelen 1 sayısının tek ya da çift olmasına göre seçilir (bir tür eşlik sayımı).
- PCM: Analog ses belirli aralıklarla örneklenir (PAM), örnekler ayrık seviyelere yuvarlanır ve ikili koda çevrilir. Seviye sayısı arttıkça ses analog orijinaline yaklaşır; az seviyede ses "robotik" duyulur. Hoca, müzik uygulamalarındaki yüksek kalite ayarının dosya boyutunu büyütmesini bu seviyelerin sıklaşmasıyla açıkladı.
- Bit ve baud: Baud, bölünemeyen en küçük sinyal birimidir. Bir baud bir ya da daha çok bit taşıyabilir, bu yüzden baud sayısı hiçbir zaman bit sayısından fazla olamaz. 4 farklı fazla (0, $\pi/2$, $\pi$, $3\pi/2$) her baud 2 bit taşır. 4 faz ve 2 genlik birlikte kullanılırsa 8 sembol, yani 3 bit/baud olur. QAM'ın 256 sembollü sürümünde bir baud 8 bit taşır; 128, 64, 32 ve 16'lık sürümleri de vardır.
- Taşıyıcı sinyal: Veri bir taşıyıcı sinüs sinyalinin üzerine bindirilerek gönderilir. Alıcı taşıyıcıyı bildiği için onu çıkarıp veriyi elde eder. Taşıyıcı, hat boştayken de senkronizasyon ve bağlantı kontrolü için vardır; eski telefonlarda ahize kaldırılınca duyulan çevir sesi buna benzetildi.
- Analog–analog iletime radyo örnek verildi: FM yakın, AM uzak mesafede daha elverişlidir. Faz üzerinden modülasyon (PM) da vardır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
