# Ders 1 Çalışma Özeti: Sinyaller, Kanal Kapasitesi ve Sinyal Kodlama Teknikleri

## Genel Konular

- OSI modelinden fiziksel iletime geçiş
  - Mesaj, uygulama katmanından fiziksel katmana inerken her katmanda bir başlık (header) alır; veri bağı katmanı hata kontrolü için mesajın sonuna bir kuyruk (trailer) ekler.
  - Paketlenen verinin karşı tarafa ulaşması için fiziksel ortamda sinyal olarak gönderilmesi gerekir.
- Analog (sürekli) ve dijital (ayrık) sinyaller
  - Analog sinyal zamanın her anında tanımlıdır; genliği de sürekli değerler alabilir.
  - Dijital sinyalde değerler birbirinden ayrık ve sınırlı sayıdadır.
  - Her iki tür de periyodik ya da periyodik olmayan olabilir. Periyodik sinyal aynı örüntüyü tekrar ettiği için az bilgi taşır; veri iletiminde periyodik olmayan sinyaller kullanılır.
- Analog sinyalin parametreleri (ekrandan, 00:20:00)
  - Basit analog sinyal: $f(t) = A\sin(2\pi f t + \phi)$.
  - Karmaşık analog sinyal, sinüslerin toplamıdır: $f(t) = \sum_{n=1,3,5,\dots}^{\infty} \frac{1}{n}\sin(2\pi n f t)$.
  - Genlik (V): volt, amper ya da watt ile değişir. Frekans (f): bir saniyedeki tekrar sayısı, birimi Hz (cycle). Faz ($\phi$): sinyalin başlangıç kayması, birimi derece ya da radyan.
  - Frekans arttıkça periyot kısalır: Hz–s, kHz–ms, MHz–µs, GHz–ns, THz–ps.
  - Bilgi; genlik, frekans ya da faz değiştirilerek sinyale yüklenir.
- Bit hızı ve bit aralığı
  - Bit hızı (bit rate): bir saniyede gönderilen bit sayısı (bps).
  - Bit aralığı (bit interval): tek bir bitin gönderilmesi için geçen süre (saniye).
- İletişimi olumsuz etkileyen unsurlar (ekrandan, 00:45:00)
  - Zayıflama (attenuation, dB): sinyal kaynaktan uzaklaştıkça güç kaybeder. Çözüm yükselteçtir (amplifier).
  - Gürültü: hat boşta iken bile vardır. Isıl gürültü (thermal noise) atomların hareketinden, darbe gürültüsü (impulse noise) rastgele elektromanyetik sinyallerden doğar.
  - Karışma (cross talk): aynı kanalı çok sayıda vericinin kullanması.
  - Gecikme ve yayılma (propagation): sinyalin iletim hattındaki hızı; büyük ölçüde altyapıya bağlıdır.
- Veri taşıma kapasitesi
  - Nyquist (gürültüsüz): $C = 2H\log_2 V$ bit/s. $H$ bant genişliği, $V$ ayrık voltaj (seviye) sayısıdır.
  - SNR: $SNR_{dB} = 10\log_{10}(S/N)$. $S$ sinyal gücü, $N$ gürültü gücüdür.
  - Shannon–Hartley (gürültülü): $C = H\log_2(1 + S/N)$ bit/s.
  - Önce Shannon–Hartley ile hız bulunur, sonra Nyquist ile o hız için gereken ayrık seviye sayısı bulunur.
- Sinyal kodlama türleri (ekrandan, 01:50:00)
  - Dijital–dijital (bilgisayar–yazıcı), analog–dijital (mikrofon–bilgisayar), dijital–analog (bilgisayar–iletişim hattı), analog–analog (radyo yayını).
- Dijital–dijital kodlama
  - Unipolar: 1 için pozitif voltaj, 0 için voltaj yok. İki sorunu vardır: DC bileşen ve senkronizasyon.
  - Polar: NRZ-L, NRZ-I, RZ, Manchester, Differential Manchester.
  - Bipolar: 0 için 0 V, 1 için sırayla + ve −. AMI, B8ZS, HDB3.
- Analog–dijital kodlama
  - PAM: analog sinyal belirli anlarda örneklenip darbelere bölünür.
  - PCM (kuantalama): her darbe bir tamsayı seviyeye yuvarlanır (örneğin −127…127), sonra ikili sayıya çevrilip bir dijital kodlamayla gönderilir.
  - Nyquist örnekleme: örnekleme frekansı en yüksek frekans bileşeninin en az iki katı olmalıdır.
- Dijital–analog kodlama
  - ASK (genlik), FSK (frekans), PSK (faz) kaydırmalı anahtarlama; QAM (genlik ve faz birlikte).
  - Bit hızı ve baud hızı ayrımı: bit hızı ≥ baud hızı.
- Analog–analog kodlama
  - AM, FM, PM.

## Hocanın Özellikle Vurguladığı Kısımlar

- Analog ve dijital sinyalin yükseltilmesi arasındaki fark
  - Analog sinyal yükseltilirken içine karışan gürültü de yükseltilir.
  - Dijital sinyalin alabileceği değerler bilindiği için yükseltme sırasında gürültüden arındırılır. Hoca bunu dijital sinyalin bugün yaygın kullanılmasının en önemli nedeni olarak gösterdi ve "unutmayalım" dedi.
- Gürültüsüz hat yoktur
  - Hiçbir şey gönderilmezken bile hatta ısıl ve darbe gürültüsü vardır. Sinyal seviyeleri (frekanslar ya da voltajlar) birbirinden yeterince uzak seçilmelidir; 10, 9, 8, 7 Hz gibi yakın frekanslar hataya açıktır.
- Wi-Fi sinyalinin tam çekmesi verinin hatasız geleceğini göstermez
  - Paket hatalı gelirse veri bağı katmanı kuyruktaki hata kontrolüyle bunu fark eder ve paket yeniden istenir.
- Shannon–Hartley ve Nyquist birlikte kullanılır
  - Bant genişliği $H$ iki formülde de aynı olduğu için sadeleşir; ayrık seviye sayısı $H$ bilinmeden bulunabilir.
- Gönderici ve alıcı aynı kodlamayı kullanmalıdır
  - Örneğin bir taraf NRZ-L, diğeri NRZ-I kullanırsa birbirlerini anlayamazlar.
- Terimler birikerek ilerler
  - NRZ, Manchester, Differential Manchester gibi her terim duyulduğunda akla dalga biçimi gelmelidir.

## Kısa Tekrar Notları

- Analog: sürekli; dijital: ayrık. Veri iletiminde periyodik olmayan sinyaller kullanılır.
- Sinyalin üç parametresi: genlik, frekans, faz.
- Bit hızı: bit/saniye. Bit aralığı: bir bitin süresi.
- Bozulma kaynakları: zayıflama, gürültü (ısıl, darbe), karışma, gecikme, yayılma hızı.
- Analog yükseltmede gürültü de büyür; dijitalde temizlenir.
- Nyquist: $C = 2H\log_2 V$. Shannon–Hartley: $C = H\log_2(1+S/N)$. $SNR_{dB} = 10\log_{10}(S/N)$.
- 24 dB SNR → $S/N \approx 251$ → $C \approx 8H$ bit/s → $V = 16$.
- Unipolar: 1 = +V, 0 = 0 V; DC bileşen ve senkronizasyon sorunu.
- NRZ-L: 1 = +, 0 = −. NRZ-I: her 1'de seviye tersine döner, 0'da değişmez.
- RZ: bitin ikinci yarısında sinyal sıfıra döner.
- Manchester: bit ortasında geçiş; 1 = negatiften pozitife, 0 = pozitiften negatife.
- Differential Manchester: her bit ortasında geçiş; 1 gelince geçişin yönü değişir, 0 gelince aynı kalır.
- AMI: 0 = 0 V, 1'ler sırayla + ve −.
- B8ZS: 8 ardışık sıfır `000VB0VB` ile değiştirilir (V: son darbeyle aynı işaret, B: zıt işaret).
- HDB3: 4 ardışık sıfır; son değiştirmeden sonraki 1 sayısı tekse `000V`, çiftse `B00V`.
- PCM: PAM ile örnekle, kuantala, ikiliye çevir, dijital kodlamayla gönder.
- Nyquist örnekleme: $f_s \ge 2 f_{max}$; 4 kHz'lik bileşen için 8000 örnek/s.
- QAM: $M$ farklı (genlik, faz) bileşimi ile her sinyalde $\log_2 M$ bit; bit hızı = baud hızı × bit/baud.

## Detaylı Açıklamalar

Ders, önceki haftanın OSI katmanlı mimarisinin kısa bir hatırlatmasıyla başladı (ekrandan, 00:10:00). Mesaj uygulama katmanından aşağı inerken her katman paketin önüne kendi başlık bilgisini ekler, veri bağı katmanı da hata kontrolü için sona bir kuyruk koyar. Ancak bu paketin karşı tarafa ulaşması için fiziksel ortamda bir sinyale dönüştürülmesi gerekir; dersin konusu bu sinyallerin yapısı ve nasıl kodlandığıdır.

Sinyaller sürekli (analog) ve ayrık (dijital) olarak ikiye ayrılır. Analog sinyal zamanın her anında tanımlıdır ve genliği, frekansı, fazı zamanla değişebilir. Dijital sinyalde ise değerler birbirinden ayrıktır; bu yüzden bilgisayar verisini taşımak için uygundur. Her iki tür de periyodik ya da periyodik olmayan olabilir (ekrandan, 00:15:00). Periyodik sinyal her periyotta aynı dalgayı tekrar ettiğinden taşıyabileceği bilgi sınırlıdır; verinin 1 ve 0'larını istenen sırayla gönderebilmek için periyodik olmayan sinyaller kullanılır.

Analog sinyalin üç temel parametresi slaytta verildi (ekrandan, 00:20:00): genlik, frekans ve faz. Basit bir analog sinyal $f(t) = A\sin(2\pi f t + \phi)$ biçimindedir; gerçek sinyaller ise farklı frekans ve genlikteki sinüslerin toplamı olarak yazılabilir. Faz için slaytta 0° ve 90° ($\pi/2$) ile başlayan iki sinüs gösterildi. Hoca 0°, 90°, 180° ve 270° fazlarıyla dört farklı simge gönderilebileceğini, aynı şeyin dört farklı frekansla da yapılabileceğini anlattı (ekrandan, 00:30:00). Önemli olan, kullanılan değerlerin gürültüye rağmen ayırt edilebilecek kadar birbirinden uzak olmasıdır.

> **Ders sonrası not:** Hoca 4 farklı faz ya da frekans için "$2^4 = 16$ karakter", 10 frekans için "$2^{10} = 1024$ değer" dedi. Doğrusu, $M$ farklı simgeyle bir sinyalde $M$ farklı değer, yani $\log_2 M$ bit gönderilir: 4 simge 2 bit, 10 simge yaklaşık 3,32 bit taşır. Hoca dersin sonunda PSK ve QAM anlatırken bu doğru ilişkiyi ($2^x = 4 \Rightarrow x = 2$, $2^x = 8 \Rightarrow x = 3$) kullandı.

Bir öğrenci 0 Hz'lik bir sinyalin ne anlama geldiğini sordu. Hoca, alıcı ile gönderici senkron çalıştığı için alıcının o zaman diliminde bir sinyal beklediğini, hiç sinyal gelmemesinin de dört değerden biri olarak yorumlanabileceğini anlattı.

İletişimi bozan etkenler slaytta listelendi (ekrandan, 00:45:00). Zayıflama, sinyalin kaynaktan uzaklaştıkça güç kaybetmesidir. Hoca bunu modeme ya da baz istasyonuna uzaklıkla, radyo yayınlarının aradaki röle istasyonlarında yükseltilmesiyle örnekledi. Analog sinyal yükseltilirken yol boyunca aldığı gürültü de yükselir; radyodaki cızırtının her rölede büyümesi bundandır. Dijital sinyalde ise alınabilecek değerler bilindiği için sinyal yeniden üretilir ve gürültü taşınmaz. Gürültü hat boşta iken bile vardır: atom altı parçacıkların hareketinden doğan ısıl gürültü ve rastgele elektromanyetik sinyallerden doğan darbe gürültüsü. Karışma (cross talk), aynı kanalı çok sayıda vericinin kullanmasıdır; hoca bunu yüzlerce modemin aynı 5 GHz kanalında yayın yaptığı bir fuar alanına ve herkesin bağırdığı bir kalabalıkta konuşmaya benzetti. Gecikme ve yayılma hızı da iletimi etkiler; yayılma hızı büyük ölçüde iletim hattına bağlıdır.

Veri taşıma kapasitesi için önce Nyquist teoremi verildi (ekrandan, 00:50:00). Slayttaki formülde fazladan bir "A" vardı; hoca bunu düzeltti ve formülün $C = 2H\log_2 V$ bit/s olduğunu söyledi. Burada $H$ bant genişliği, $V$ ayrık voltaj seviyesi sayısıdır. Bu formül gürültüyü hesaba katmaz. Gürültü, sinyal gücünün gürültü gücüne oranıyla ölçülür: $SNR_{dB} = 10\log_{10}(S/N)$. Shannon–Hartley formülü gürültüyü de içerir (ekrandan, 00:55:00): $C = H\log_2(1 + S/N)$ bit/s. Uygulamada önce Shannon–Hartley ile ulaşılabilecek hız bulunur, sonra bu hız Nyquist formülüne eşitlenerek kaç ayrık seviye gerektiği hesaplanır.

Bu iki formül derste bir örnekle birlikte kullanıldı (ekrandan, 01:00:00 ve 01:05:00). Bant genişliği 3–4 kHz ve SNR 24 dB olan bir kanalda $10\log_{10}(S/N) = 24$ olduğundan $S/N = 10^{2,4} \approx 251$ bulunur. Shannon–Hartley ile $C = H\log_2(252) \approx 8H$ bit/s olur. Nyquist'e eşitlenince $2H\log_2 V = 8H$, yani $\log_2 V = 4$ ve $V = 16$ seviye çıkar. Hoca bant genişliğini yaklaşık 1000 Hz alınca hızın yaklaşık 8000 bit/s olacağını söyledi.

Kodlama türleri gönderici ve alıcının analog ya da dijital olmasına göre dörde ayrılır (ekrandan, 01:50:00). Dijital–dijital kodlamada unipolar yöntem 1 için pozitif voltaj, 0 için hiç voltaj kullanmaz (ekrandan, 01:55:00). Uygulaması basittir, ama iki sorunu vardır. Birincisi, ortalama voltaj sıfır olmadığından bir DC bileşen oluşur; alıcı, gelen düşük seviyenin uzaklıktan dolayı zayıflamış bir sinyal mi yoksa DC bileşen mi olduğunu ayırt edemez. İkincisi, uzun 0 dizilerinde hattan hiçbir şey geçmediği için senkronizasyon kurmak zordur.

Polar kodlamada pozitif ve negatif voltaj kullanılır. NRZ-L'de 1 pozitif, 0 negatif seviyedir; 1 ve 0 sayıları eşitse ortalama sıfıra yaklaşır ve DC bileşen ortadan kalkar, ama senkronizasyon sorunu sürer. NRZ-I'da seviye her 1 geldiğinde tersine döner, 0 geldiğinde aynı kalır (ekrandan, 02:10:00). Slayttaki $1\,0\,1\,1\,0\,1$ dizisi için seviyeler $+, +, -, +, +, -$ olur. RZ'de her bitin ikinci yarısında sinyal sıfıra döner: 1 için önce pozitif, 0 için önce negatif seviye gönderilir (ekrandan, 02:25:00). Biphase yöntemleri (Manchester ve Differential Manchester) slaytta "en iyi dijital–dijital teknik" olarak gösterildi. Manchester'da her bitin ortasında bir geçiş vardır: 1 negatiften pozitife, 0 pozitiften negatife geçiştir. Differential Manchester'da da her bit ortasında geçiş olur; 1 geldiğinde geçişin yönü bir öncekine göre değişir, 0 geldiğinde aynı kalır (ekrandan, 02:30:00). Hoca, deneylerde seviyeyi yakalamaktansa geçişi yakalamanın zayıflama ve gürültüde daha güvenilir olduğunun görüldüğünü söyledi.

Bipolar kodlamada 0 her zaman 0 V'tur; 1 ise sırayla pozitif ve negatif darbelerle gösterilir (AMI). Uzun 0 dizileri senkronizasyonu bozduğu için B8ZS, 8 ardışık sıfırı bilinçli kural ihlalleriyle değiştirir (ekrandan, 02:40:00 ve 02:45:00). Son darbe pozitifse $00000000 \to 000{+}{-}0{-}{+}$, negatifse $000{-}{+}0{+}{-}$ olur. Slayttaki $1\,1\,0\,0\,0\,0\,0\,0\,0\,0\,0\,1\,0\,1\,0$ dizisinin kodu $+,-,0,0,0,-,+,0,+,-,0,+,0,-,0$ olarak çizilmişti. HDB3 aynı fikri 4 ardışık sıfıra uygular (ekrandan, 02:50:00): son değiştirmeden beri gönderilen 1 sayısı tekse $000V$, çiftse $B00V$ kullanılır.

Analog–dijital dönüşümde sinyal önce PAM ile darbelere bölünür, sonra PCM ile her darbe bir tamsayı seviyeye yuvarlanır (ekrandan, 02:55:00). Slayttaki örnekte seviyeler −127 ile 127 arasındadır; 8 bitlik bir örnekte ilk bit işareti, kalan 7 bit 128 seviyeyi gösterir. Bulunan sayılar ikiliye çevrilip bir dijital kodlamayla gönderilir. Seviye sayısı arttıkça elde edilen sinyal analog sinyale daha çok benzer. Nyquist'e göre örnekleme frekansı sinyaldeki en yüksek frekansın iki katı olmalıdır; 1–4 kHz aralığındaki bir sinyal için saniyede 8000 örnek gerekir.

Dijital–analog dönüşümde ASK genliği, FSK frekansı, PSK fazı değiştirir (ekrandan, 03:00:00). PSK, ASK gibi dış ortamın eklediği voltajdan ve FSK gibi bant genişliği sorunlarından etkilenmez. Hoca 0°, 90°, 180°, 270° fazlarını 00, 01, 10, 11 bit çiftlerine eşledi. QAM genlik ve fazı birlikte değiştirir: 2 genlik ve 4 faz 8 bileşim, yani simge başına 3 bit verir. Slayttaki tabloda (ekrandan, 03:05:00) baud hızı $N$ iken bit hızı ASK/FSK/2PSK için $N$, 4PSK/4QAM için $2N$, 8PSK/8QAM için $3N$, 16QAM için $4N$ ve 256QAM için $8N$ olarak verildi. Taşıyıcı (carrier) sinyal, iki tarafın veri göndermeden önce senkronize olmasını sağlar; ayrıntısı sonraki haftalara bırakıldı.

Analog–analog iletimde AM, FM ve PM kullanılır (ekrandan, 03:10:00). FM radyoda genlik sabittir, bilgi frekanstaki değişimle taşınır. AM ise daha uzak mesafelere ulaşabildiği için uzun mesafeli yayınlarda kullanılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
