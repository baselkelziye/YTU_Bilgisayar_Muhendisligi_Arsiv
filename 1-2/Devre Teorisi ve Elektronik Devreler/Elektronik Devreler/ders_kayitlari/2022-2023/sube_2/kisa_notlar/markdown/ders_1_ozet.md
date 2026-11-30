# Ders 1 Çalışma Özeti

## Genel Konular

- Elektronik Devreler dersinin kapsamı ve Devre Teorisi ile farkı
  - Devre Teorisi; KCL, KVL, Ohm yasası ($V = I \cdot R$), çevre (mesh) akımı ve düğüm (node) analizi gibi devre çözümleme yöntemlerini ve aktif/pasif devre elemanlarını (gerilim ve akım kaynağı, direnç, kondansatör, bobin) işler.
  - Elektronik Devreler ise yarı iletken elemanları ve bunların devre içindeki cevabını (responsunu) inceler: diyot ve diyot uygulamaları, BJT (çift kutuplu jonksiyon transistörü), FET'ler ve op-amp (işlemsel yükselteç) devreleri.
  - Yarı iletken: normal durumda yalıtkan gibi davranan, küçük bir kutuplama (polarizasyon) farkı uygulandığında iletken duruma geçen malzeme ya da eleman.
  - Ders kitabı olarak Boylestad'ın *Electronic Devices and Circuit Theory* kitabı kullanılır; slaytlar bu kitaptan hazırlanmıştır. Devre Teorisi dersi de aynı kitaptan yararlanır.
- Elektronik sistem kavramı
  - Bir girdiyi (input) alan, bu girdiye göre işlem yapıp bir çıktı (kontrol sinyali) üreten yapıya elektronik sistem denir.
  - Üç aşama: algılama (sense), işleme (process), kontrol (control).
  - Örnekler: yağmuru algılayıp silecekleri çalıştıran sistem, dumanı algılayıp söndürme sistemini (fıskiye vb.) çalıştıran yangın alarmı.
- Sensörler (algılayıcılar)
  - Sensör, fiziksel ortamdaki bir niceliği (sıcaklık, nem, basınç, aydınlık vb.) elektronik sistemin işleyebileceği sayısal bir değere dönüştürür.
  - Gerçek dünyadaki niceliklerin çoğu sürekli (continuous) değişir; sensörler bu değerleri ayrık (discrete) hale getirir.
- Sürekli, ayrık, sayısal ve ikili sinyaller
  - Sürekli nicelikler yumuşak değişir ve sonsuz sayıda değer alabilir; ayrık nicelikler bir değerden diğerine birden atlar (ekrandan, 00:50:00).
  - Ayrık sinyallere genelde sayısal (digital) sinyal denir; yalnız iki değer alan sayısal sinyallere ikili (binary) sinyal denir (ekrandan, 00:55:00).
  - Sayısallaştırma (kuantalama, quantization) sırasında her zaman bir bilgi kaybı olur; ikili sinyalde bu kayıp en büyüktür.
- Eyleyiciler (actuators)
  - Kontrol sinyalini fiziksel bir etkiye çeviren elemanlardır: motor, elektronik/manyetik kilit, ısıtıcı, hoparlör.
- Bozulma (distortion) ve gürültü (noise)
  - Bütün sistemler elektrik sinyalini bir ölçüde bozar: kırpılma (clipping), geçiş (crossover) bozulması, harmonik bozulma (ekrandan, 01:00:00).
  - Bozulma sistematik ve tekrarlanabilirdir; bu yüzden deseni öğrenilip giderilebilir.
  - Gürültü sistematik değildir, sinyale her an farklı oranda biner; geri döndürmek çok daha zordur.
- Sistem tasarımı
  - Sensör ve eyleyici seçilirken dış etkilerden ne kadar etkilendiğine ve veri sayfasındaki (datasheet) ölçüm aralığına bakılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Elektronik Devreler dersi, Devre Teorisinin temel yasalarını yeniden anlatmaz
  - KCL, KVL, Ohm yasası ve devre çözümleme yöntemlerinin bilindiği kabul edilir; iki dersi aynı anda alanların Devre Teorisi konularına ayrıca çalışması gerekir.
- Teorik hesapta gürültü ve bozulma çoğu zaman ihmal edilir, gerçek sistemde ihmal edilemez
  - Yüksek frekansta çalışan devreler (örnek: FM verici) çevredeki Wi-Fi, mikrodalga gibi sinyallerden çok etkilenir; bu tür hassas tasarımlar gürültü modellenmeden zor çalışır.
  - Bir sinyalin frekansı ne kadar yüksekse gürültüden o kadar çok etkilenir.
- Sayısallaştırmada kayıp kaçınılmazdır
  - Hassas hedefleme gibi uygulamalarda çok küçük bir sayısallaştırma hatası büyük sapmalara yol açabilir.
- Sensör seçiminde ölçüm aralığı önemlidir
  - Ortamdaki küçük sıcaklık değişimlerini izlemek için çok geniş aralıklı (örnek: 270 dereceye kadar) sensör yerine dar aralıklı (örnek: 0-35 derece) sensör daha anlamlıdır; ancak hocaya göre dar aralıklı sensörün gürültüden etkilenme oranı daha yüksektir.

## Kısa Tekrar Notları

- Devre Teorisi: devre çözümleme ve iletken/yalıtkan elemanlar. Elektronik Devreler: yarı iletkenler (diyot, BJT, FET, op-amp).
- Elektronik sistem = algıla (sense) + işle (process) + kontrol et (control).
- Sensör: fiziksel nicelik → sayısal değer. Eyleyici: kontrol sinyali → fiziksel etki.
- Gerçek dünya nicelikleri çoğunlukla süreklidir; insan yapımı nicelikler çoğunlukla ayrıktır.
- Sayısal sinyal çok değerli olabilir; ikili sinyal yalnız iki değer (0/1) alır.
- Sayısallaştırmada her zaman bilgi kaybı vardır.
- Bozulma: sistematik, tekrarlanabilir, giderilebilir (clipping, crossover, harmonik).
- Gürültü: rastgele, tekrarlanmaz, giderilmesi zor.
- $1\ \text{MHz} = 10^6\ \text{Hz}$, $1\ \text{GHz} = 10^9\ \text{Hz}$.
- Sistem tasarımı genelde yukarıdan aşağıya (top-down) yaklaşımla yapılır; simülatörler gibi tasarım araçları çok değerlidir (ekrandan, 01:05:00).

## Detaylı Açıklamalar

- **Devre Teorisi ile Elektronik Devreler arasındaki ilişki:** İki ders birbirinin devamıdır. Devre Teorisi bir devrenin nasıl çözümleneceğini anlatır: Kirchhoff akım ve gerilim yasaları, Ohm yasası, çevre ve düğüm analizi, DC devrede direnç hesabı, kondansatörün yapısı gibi. Bu derste bu bağıntılar nedenleriyle yeniden anlatılmaz; örneğin bir akım hesabında akımın neden belli bir yoldan aktığı ayrıntılı açıklanmaz. Elektronik Devreler ise yarı iletken elemanların nasıl çözümlendiğini, devre içinde nasıl cevap verdiğini ve nasıl kullanılması gerektiğini öğretir. İşlenecek ana konular diyot, diyot uygulamaları, BJT, FET ve op-amp devreleridir. Sensörlerin ve eyleyicilerin iç yapısında da bu diyotlu ve transistörlü yapılar bulunur.

- **Elektronik sistem:** Bir elektronik sistem dış dünyayı algılar, algıladığını veri olarak işler ve bir kontrol sinyali üretir. Yağmur sensörü yağmuru okur (girdi), sistem silecekleri çalıştırır (çıktı). Yangın alarmında duman algılanır, sistem bir kontrol sinyali üretir ve söndürme düzeneğini çalıştırır. İşleme aşamasında transistör ya da diyot gibi elemanlarla bir şeyin tetiklenmesi söz konusudur; tetiklenen şey kontrol sinyalidir.

- **Sürekli ve ayrık nicelikler:** Ortam sıcaklığı her an değişir; "burası 25 derece" demek aslında değeri ayrıklaştırmaktır, çünkü gerçek değer 25,28... gibi sürekli değişen bir sayıdır. İnsan vücudu bu sürekli bilgiyi sayısallaştırmadan işleyebilir. Elektronik sistemin kontrol birimi ise karar verebilmek için ayrık değerlere ihtiyaç duyar. Hoca bunun nedenini yağmur sensörüyle açıkladı: yağmur şiddeti her an değiştiği için ayrıklaştırma yapılmazsa silecek sürekli açılıp kapanır ve sistem kararlı (stable) olamaz.

- **Sayısal ve ikili sinyal:** Ekrandaki birinci grafikte sürekli bir gerilim eğrisi ve onu izleyen basamaklı, çok değerli bir sayısal sinyal vardı; ikinci grafikte yalnız iki seviye arasında değişen ikili sinyal gösterildi (ekrandan, 00:55:00). Basamaklı sinyalde her zaman aralığında değer sabittir ve sistem bu sabit değeri işleyebilir. Ancak sürekli sinyaldeki küçük dalgalanmalar basamaklar arasında kaybolur. İkili sinyalde bir eşik (threshold) belirlenir; eşiğin üstü 1, altı 0 yapılır. Hoca klimayı örnek verdi: yalnız aç/kapa diye çalışan klima ikili, kademeli çalışan klima çok değerli sayısal bir sisteme karşılık gelir.

- **Eyleyiciler ve ses örneği:** Eyleyici, kontrol sinyalinin çalıştırdığı kısımdır (motor, kilit, ısıtıcı, hoparlör). Hoca eski pikapları örnek verdi: bunlar plaktaki analog sinyali doğrudan analog yükselteçlerle büyütür. CD çalarda ise sayısal veri okunur, analoga çevrilir ve yükseltilir; bu dönüşümde de kayıp vardır. Saniye başına bit sayısı (bit hızı) yüksek olan kayıt daha pürüzsüz ses verir. Bu örnekte çıkış tarafındaki hoparlör eyleyicidir, çünkü elektrik sinyalini fiziksel sese çevirir.

- **Bozulma ve gürültü:** Ekrandaki slaytta bir sinüs dalgası ve bunun kırpılmış (tepeleri düzleşmiş), geçiş bozulmalı (sıfır geçişlerinde kayma olan) ve harmonik bozulmalı (dalga üzerinde ek tepecikler olan) biçimleri vardı (ekrandan, 01:00:00). Bozulmalar sistematik ve tekrarlanabilir olduğu için deseni öğrenilir ve sinyal işlemeyle düzeltilebilir. Hoca eski kasetlerden aktarılan kayıtlardaki düzenli tıkırtı seslerini örnek verdi: tıkırtının aralığı hep aynı olduğundan kolayca giderilebilir. Gürültü ise ortamdan gelir (Wi-Fi, mikrodalga, güneş ışığı gibi kaynaklar) ve sinyale her an farklı oranda biner. Ortalama almak gibi yöntemlerle azaltılabilir ama veri kaybı olur.

- **Yüksek frekans ve gürültü:** 86,2 MHz'lik bir FM kanalı, saniyede $86{,}2 \times 10^6$ periyot yapan bir sinyaldir. Hoca, sinyalin frekansı arttıkça gürültüden daha çok etkilendiğini söyledi; bu yüzden FM verici gibi yüksek frekanslı projeler, gürültü hesaba katılmadan uygulamada zor çalışır. Uzaktan kumanda gibi daha düşük frekanslı uygulamalar daha az etkilenir.

- **Sistem tasarımında eleman seçimi:** Sensör seçilirken veri sayfasına bakılır. Ortamdaki hassas sıcaklık değişimlerini izlemek isteyen biri için 270 dereceye kadar ölçen bir sensör çok geniş bir ölçek sunar; 0-35 derece aralığında ölçen sensör daha uygundur. Hoca bunun bedeli olarak dar aralıklı sensörün gürültüden daha çok etkilendiğini belirtti.

- **Ders sonrası notlar:**
  - Hoca "akım aktif bir devre elemanıdır" dedi; doğrusu akım kaynağının aktif eleman olduğudur. Direnç, kondansatör ve bobin pasif; gerilim ve akım kaynakları aktif elemanlardır.
  - Hoca BJT'nin Türkçe adını hatırlayamadı; BJT (bipolar junction transistor) Türkçede "çift kutuplu jonksiyon transistörü" olarak geçer.
  - Hoca müzik kalitesi için "512 kilobyte" dedi; bit hızı kilobit/saniye (kbps) ile ölçülür. Bit hızı örnekleme frekansı ve kuantalama çözünürlüğüne bağlıdır ama onlarla aynı şey değildir.
  - Hoca kuantum bilgisayarların sayısallaştırma kaybını önlemek için geliştirildiğini söyledi; kuantum bilgisayarların temel amacı büyük olasılıkla bu değildir, kuantum mekaniği ilkeleriyle bazı problemleri daha hızlı çözmeyi hedefler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
