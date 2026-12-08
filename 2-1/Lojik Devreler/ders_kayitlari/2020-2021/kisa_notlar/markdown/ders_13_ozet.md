# Ders 13 Çalışma Özeti: Saklayıcılar, Sayıcılar ve Bellek Elemanları

## Genel Konular

- Konunun yeri
  - Saklayıcılar (register), sayıcılar (counter) ve bellek elemanları (memory components), bilgisayar donanımı, bilgisayar mimarisi ve gömülü sistemler derslerine temel hazırlayan, tanıtım ağırlıklı bir konudur.
  - Bu elemanlar ardışıl lojik devre tasarımında ve sayısal uygulamalarda verinin bir süre saklanması, üzerinde işlem yapılıp yeniden saklanması ve aktarılması için kullanılır.
- Flip-floplardan saklayıcılara
  - Daha önce görülen dört tip flip-flop ve tutucular (latch) yalnız bir bitlik saklama yapar.
  - Durum sayısı ve devrenin karmaşıklığı arttıkça flip-floplar birleştirilerek daha büyük hafıza elemanları kurulur.
  - Tahtada saklayıcı, hücre adı verilen bit gözlerinden oluşan bir dizi olarak çizildi; bit genişliği 4, 8, 16, 32 ya da 64 olabilir (ekrandan, 00:25:00).
  - 4 bitlik saklayıcı çizimi: dört flip-flop yan yana, en solda MSB, en sağda LSB. Girişler $G_3..G_0$, çıkışlar Ç3..Ç0 ($Q_3..Q_0$). Saat (CLK) bütün flip-floplara ortak; ortak bir Sıfırla/RESET hattı ve ortak bir SET/Yükle hattı vardır (ekrandan, 00:30:00).
  - <!-- BELİRSİZ: 00:23:07–00:28:12 arası altyazı tekrar eden bir satırdan ibaret; bu aralığın sözlü anlatımı kayıp, yalnız tahtadaki çizim aktarıldı. -->
- Saklayıcı (register)
  - n bitlik bir saklayıcının bitleri tek bir değeri tutmak yerine ayrı ayrı görevler için kullanılıyorsa saklayıcı bayrak (flag) yapısı olarak adlandırılır; bitler bazı değişkenlerin varlığını ya da durumunu gösterir.
  - Çıkışlar $Q_3, Q_2, Q_1, Q_0$ gibi adlandırılır.
  - Saklayıcı genel olarak tuttuğu veri üzerinde işlem yapmaz.
- Ötelemeli saklayıcı (shift register)
  - Tuttuğu bitleri sağa ya da sola öteler.
  - Bir bit sola öteleme sayıyı 2 ile çarpar: $101 \to 1010$ ($5 \to 10$). Bir bit sağa öteleme sayıyı 2'ye böler.
  - Öteleme ucu (shift) 1 olduğu sürece her saat çevriminde öteleme sürer.
  - Tahtadaki blok: n bitlik saklayıcı, giriş $G_i$, çıkış Çi, ötele (shift) ucu, CLK ve Sıfırla ucu (ekrandan, 00:35:00).
- Giriş-çıkış biçimine göre saklayıcılar
  - PIPO (parallel input, parallel output): bütün bitler aynı anda yüklenir ve aynı anda okunur.
  - PISO (parallel input, serial output): n bit paralel yüklenir, n saat çevriminde tek tek dışarı çıkar.
  - SISO (serial input, serial output): bitler tek tek girer ve tek tek çıkar.
  - SIPO (serial input, parallel output): bitler tek tek doldurulur, dolunca hepsi bir anda çıkar.
  - Seri bağlamada her flip-flopun çıkışı bir sonrakinin girişine bağlanır, seri çıkış son flip-floptan alınır.
- Üniversal saklayıcı
  - Paralel/seri giriş ve paralel/seri çıkış işlemlerinin hepsini yapabilir.
  - Hangi modda çalışacağı seçme uçlarıyla ($S_1, S_0$) belirlenir. Tahtada paralel giriş $P_i$, paralel çıkış $P_o$, seçme girişi $S$ ve ayrı bir seri çıkış ucu olan bir blok olarak çizildi (ekrandan, 00:35:00).
  - Bit genişliği (8, 16, 32, 64) kullanılan yapıya göre seçilir.
- Sayıcılar (counters)
  - n bitlik bilgi tutar ve her saat çevriminde tuttuğu değeri belirli bir sırada değiştirir.
  - Kullanım örneği: bir kapıdan giren kişi sayısını saymak; sayım birer birer ilerler.
- Sayıcıların sınıflandırılması
  - Bit sayısına göre: 4, 8, 32 bitlik.
  - Sayma sırasına göre: yukarı, aşağı ya da özel (ör. 1, 3, 5, 7 ya da 9, 7, 5, 3).
  - Çalışma moduna göre: tek modlu (yalnız yukarı) ya da çift modlu (bir uçla yukarı ya da aşağı).
  - Durum sayısına göre: modulo sayıcı, 5 durumlu sayıcı gibi.
  - Geçiş zamanlamasına göre: senkron ve asenkron.
- Sayıcı türleri
  - İkili sayıcı: n bit için $0$ ile $2^n-1$ arasında sayar; 4 bitlikte 0000'dan 1111'e (15) gider ve başa döner.
  - BCD (ondalık) sayıcı: 4 bitlik, 0000'dan 1001'e (9) sayar, sonra başa döner (ekrandan, 00:45:00).
  - Gray kod sayıcı: n bit için $2^n$ durum tutar, ardışık iki durum arasında yalnız bir bit değişir (0000, 0001, 0011, 0010, 0110, 0111, ...).
  - Halka (ring) sayıcı: yalnız bir basamak 1, diğerleri 0; 1 basamaktan basamağa kayar (8 bitte 00000001'den 10000000'a). Basamakları sırayla denetleme ve maskeleme için kullanılır.
  - Modulo-n sayıcı: ör. 4 bitlik modulo 7 sayıcı 0'dan 6'ya sayıp başa döner; modulo 10, 12 gibi türleri vardır.
  - Ripple sayıcı: asenkron çalışır. Saat yalnız en anlamsız basamağın flip-flopuna uygulanır; diğer flip-floplar bir öncekinin çıkışıyla tetiklenir. Senkron sayıcıda ise saat bütün flip-floplara ortak uygulanır.
- Örnek: hazır sayıcıdan 3–14 sayıcısı (soru metni ekrandan, 00:50:00)
  - Soru: "Hazır 4 bitlik paralel yükleme yapma özelliği olan modulo-16 sayıcı kullanarak 3–14 arasında sayan bir sayıcı tasarlayınız."
  - Tahtada çözüm için şimdiki durum ($Q_3Q_2Q_1Q_0$), sonraki durum ve tetikleme/fonksiyon sütunlu bir tablo açıldı.
  - 4 bitlik, paralel yüklemeli modulo 16 sayıcının paralel girişlerine $D_3D_2D_1D_0 = 0011$ (3) verilir (ekrandan, 00:55:00).
  - Çıkış 14 ($1110$) olduğunda 1 veren bir VE kapısı ($Q_3 Q_2 Q_1 \overline{Q_0}$) yükle (load) ucuna bağlanır.
  - 14'ten sonra 3 yüklenir; sayıcı 3 ile 14 arasında döner.
- Bellek türleri
  - RAM, ROM, PROM, EPROM, EEPROM ($E^2PROM$) ve içerik adreslemeli bellek (CAM) (ekrandan, 00:55:00).
- Bellek düzeni
  - Sözcük (word): bellekte birlikte saklanan anlamlı bit grubu (8, 16, 32 bit).
  - Bellek iki büyüklükle tanımlanır: adreslenebilir göz (daire) sayısı ve sözcük genişliği.
  - $2^k \times n$ bellekte $k$ adres biti ve $n$ bitlik sözcük vardır. $32 \times 8$: 32 göz, 8 bitlik sözcük, 5 adres biti. $512 \times 16$: 9 adres biti. 8 göz için 3 adres biti yeter: 000–111 (ekrandan, 01:00:00).
- RAM'in uçları
  - Oku/yaz ucu ($R/\overline{W}$): 1 okuma, 0 yazma.
  - k bitlik adres; $k=10$ ise $2^{10}=1024$ (1K) göz; 8 bitlik sözcükle $1K \times 8$ bit (ekrandan, 01:00:00).
  - Etkin (enable) ucu: okuma ve yazmayı etkinleştirir.
  - Ayrı n bitlik veri girişi ve çıkışı ya da çift yönlü ortak veri ucu.
- Statik ve dinamik RAM
  - SRAM: saklama birimi flip-flop ya da tutucudur; pahalı ve hızlıdır, enerji olduğu sürece bilgiyi korur, tazeleme gerekmez.
  - DRAM: saklama birimi kapasitör-transistör ikilisidir; ucuzdur, daha yavaştır, bilgi bir süre sonra kaybolacağı için tazelenir (refresh).
  - Büyük bellek (bilgisayarın ana belleği) DRAM, işlemcinin yanındaki küçük ve hızlı cep bellek (cache) SRAM'dir.
- Bellek hücresi ve RAM iç yapısı
  - Hücre: üstte seçme, solda giriş, sağda çıkış, altta oku/yazma ucu olan 1 bitlik saklama birimi (ekrandan, 01:10:00).
  - n hücre yan yana bir sözcüğü, $2^k$ sözcük alt alta $2^k \times n$ RAM'i oluşturur.
  - k bitlik adres bir kod çözücüye (decoder) girer; $2^k$ çıkıştan yalnız biri 1 olur ve o sözcük seçilir.
  - Örnek $4 \times 2$ RAM: adres $A_1A_0$, etkin uçlu 2'ye 4 kod çözücü, 8 hücre, ortak veri giriş hatları, ortak oku/yaz hattı, iki veri çıkışı.
- Üç durumlu sürücü ve ortak veri yolu
  - Üç durumlu sürücü (tri-state buffer): $E=1$ iken girişini çıkışa aktarır, $E=0$ iken çıkış yüksek empedanstadır, bağlantı yokmuş gibi davranır.
  - Ortak, çift yönlü veri yolunda iki VE kapısı kullanılır (ekrandan, 01:20:00): $e$ ile oku/yaz'ın tümleyeni "yaz" sinyalini üretip giriş denetiminin seçme ucunu sürer; $e$ ile oku/yaz ise üç durumlu sürücünün $E$ ucunu sürer ve hücre dizisinin veri çıkışını $V_0..V_{n-1}$ veri yoluna verir.
- ROM
  - Yalnız okunur. k bit adres, n bit veri çıkışı, $2^k \times n$ yapı.
  - En temel ROM fabrikada bir kez yazılır (ör. anakarttaki sistemi başlatan ROM).
  - PROM: kullanıcı bir programlayıcıyla bir kez yazar.
  - EPROM: üstündeki pencereden morötesi (UV) ışıkla silinip yeniden programlanır (tahtada pencereli yonga çizildi, ekrandan, 01:25:00).
  - EEPROM: elektrikle silinir.
- İçerik adreslemeli (associative) bellek
  - Adres yoktur; aranan sözcüğün içeriğiyle arama yapılır.
  - Tahtadaki örnek (ekrandan, 01:25:00 ve 01:30:00): aranan sözcük 1100 0111, maske 1110 0000. Maske yalnız ilk 3 bite bakılacağını gösterir, yani 110 ile başlayan sözcükler aranır.
  - Bellekte 110 ile başlayan satırların yanındaki etiket (E) bayrağı 1 olur; sırayla karşılaştırma gerekmediği için arama hızlıdır.
- Programlanabilir ardışıl devreler
  - Tek bir tümdevre içinde VE/VEYA dizileri, sigortalar ve durum saklamak için flip-floplar bulunur; ardışıl devreler bu yapıyla gerçeklenir. Tahtada başlık "Programlanabilir Ardışıl Devre (PSA)" olarak yazıldı (ekrandan, 01:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Flip-flop ve tutucular bir bit saklar; büyük bellekler bunların birleştirilmesiyle kurulur.
  - Saklayıcılar, sayıcılar ve bellekler bilgisayar mimarisi derslerinin temelidir.
- Sola öteleme 2 ile çarpma, sağa öteleme 2'ye bölmedir.
  - $101 \to 1010$ örneğiyle gösterildi.
- Gray kod sayıcıda ardışık iki durum arasında yalnız bir bit değişir.
  - 0001'den sonra 0010 gelmez, çünkü iki bit değişir; 0011 gelir.
- Hazır paralel yüklemeli sayıcı ve bir VE kapısıyla istenen aralıkta sayan sayıcı kurulabilir.
- Saklayıcılar pahalı, hızlı ve az bitlidir; RAM daha çok bilgi tutar.
  - SRAM pahalı ve hızlı, DRAM ucuz, yavaş ve tazeleme gerektirir.
- RAM'de kod çözücü yalnız adreslenen sözcüğü seçer; seçilmeyen gözler ne okunur ne yazılır.
- Ortak veri yolu üç durumlu sürücülerle kurulur.

## Kısa Tekrar Notları

- Register: flip-floplardan oluşan n bitlik saklama elemanı; bitler ayrı görevlerdeyse bayrak saklayıcı.
- Shift register: sola öteleme ×2, sağa öteleme ÷2.
- PIPO, PISO, SISO, SIPO; üniversal saklayıcıda mod $S_1S_0$ ile seçilir.
- Sayıcı sınıfları: bit sayısı, sayma sırası, mod, durum sayısı, zamanlama.
- İkili: $0..2^n-1$; BCD: 0..9; Gray: tek bit değişimi; halka: tek 1 kayar; modulo-n: 0..n-1.
- Ripple = asenkron, saat yalnız LSB'ye; senkron = ortak saat.
- 3–14 sayıcı: yükleme girişi 0011, $Q_3Q_2Q_1\overline{Q_0}$ → LOAD.
- $2^k \times n$ bellek: k adres biti, n bitlik sözcük; $32\times 8$ → 5, $512\times 16$ → 9 adres biti.
- RAM uçları: adres, $R/\overline{W}$, etkin, veri giriş/çıkış.
- SRAM: flip-flop, hızlı, pahalı, cache. DRAM: kapasitör, ucuz, refresh, ana bellek.
- Üç durumlu sürücü: $E=0$ iken yüksek empedans.
- ROM → PROM (bir kez) → EPROM (UV ile silinir) → EEPROM (elektrikle silinir).
- CAM: adres yerine içerikle arama; maske ve etiket bayrağı.

## Detaylı Açıklamalar

- Saklayıcılar ve öteleme
  - Bir flip-flop bir bit saklar. Bir sayıyı ya da birden çok durumu tutmak için flip-floplar yan yana konur ve n bitlik saklayıcı elde edilir. Saklayıcı veriyi değiştirmez, yalnız tutar. Bitler tek bir sayı yerine ayrı durumları gösteriyorsa (bir bit bir görev, başka bir bit başka bir görev için) bu saklayıcıya bayrak saklayıcı denir. Ötelemeli saklayıcı ise bitleri her saat çevriminde bir basamak kaydırır; ikilik sayıda sola kaydırma basamak değerlerini ikiye katladığı için 2 ile çarpma, sağa kaydırma 2'ye bölmedir.
  - Verinin giriş ve çıkış biçimine göre dört yapı vardır. Paralel giriş tüm bitlerin aynı saatte yüklenmesi, seri giriş bitlerin her saatte birer birer girmesidir. Seri bağlantıda her flip-flopun çıkışı bir sonrakinin girişine bağlanır; son flip-flopun çıkışı seri çıkıştır. Üniversal saklayıcı bu modların hepsini içerir ve seçme uçlarıyla hangisinin çalışacağı belirlenir.
- Sayıcılar
  - Sayıcı, değeri her saatte belirli bir sıraya göre değişen bir saklayıcıdır. Sıra ikili sayma, BCD, Gray kod, halka ya da modulo-n olabilir. Gray kodda ardışık değerler arasında tek bit değiştiği için geçişlerde ara değerler oluşmaz. Halka sayıcıda tek bir 1 dolaşır, bu yüzden basamakları sırayla seçmek ve maskelemek için uygundur.
  - Senkron sayıcıda bütün flip-floplar aynı saatle tetiklenir. Ripple sayıcıda saat yalnız en anlamsız basamağa gelir, her flip-flop bir öncekinin çıkışındaki değişimle tetiklenir; bu yüzden asenkron bir yapıdır.
  - Derste çözülen örnekte, hazır 4 bitlik paralel yüklemeli modulo 16 sayıcıdan 3 ile 14 arasında sayan bir sayıcı kuruldu. Paralel girişlere sürekli 0011 bağlanır. Sayıcı 14'e (1110) ulaştığında $Q_3=Q_2=Q_1=1$, $Q_0=0$ olur; $Q_3 Q_2 Q_1 \overline{Q_0}$ VE kapısı 1 verir ve yükle ucunu etkinleştirir. Sonraki saatte sayıcıya 3 yüklenir ve sayım 3, 4, ..., 14, 3, ... diye sürer (python ile simüle edildi).
- Bellekler
  - Bellek bir bina gibi düşünülebilir: adres kat (daire) numarasıdır, sözcük genişliği her dairenin genişliğidir. $2^k$ daire için $k$ adres biti gerekir. $32 \times 8$ bellekte 32 daire ve her dairede 8 bit vardır, adres 5 bittir.
  - RAM'in iç yapısında adres bitleri bir kod çözücüye girer. Kod çözücü $2^k$ çıkışından yalnız adreslenen satırı 1 yapar; o satırdaki hücrelerin seçme ucu etkinleşir ve okuma ya da yazma yalnız o sözcükte olur. Veri girişleri bütün satırlara ortak hatlarla, oku/yaz ucu da bütün hücrelere ortak olarak bağlanır.
  - Giriş ve çıkış tek bir çift yönlü veri yolunu paylaşacaksa üç durumlu sürücüler kullanılır. Okuma sırasında çıkış sürücüleri açılır ve hücre verisi yola verilir. Yazma sırasında çıkış sürücüleri yüksek empedansta kalır, giriş denetimi yoldaki veriyi hücrelere aktarır.
  - SRAM hücresi flip-flop olduğundan enerji olduğu sürece bilgiyi tutar, hızlıdır ama pahalıdır; cep bellekte kullanılır. DRAM hücresi kapasitördür, yük zamanla boşaldığından belirli aralıklarla tazelenir; ucuz olduğu için büyük ana bellekte kullanılır.
  - ROM'lar yalnız okunur ve sabit bilgiyi tutar. Teknoloji fabrikada yazılan ROM'dan bir kez programlanabilen PROM'a, UV ışıkla silinebilen EPROM'a ve elektrikle silinebilen EEPROM'a doğru gelişmiştir. İçerik adreslemeli bellekte adres verilmez; maskelenen bitler bütün sözcüklerle karşılaştırılır ve eşleşenlerin bayrağı kalkar.

> **Ders sonrası not:** Hoca 4 bitlik Gray kod sayıcının "1111'den sonra 1110 ile tamamlandığını" söyledi. 1111'den sonra 1110 gelir, ama 4 bitlik yansımalı Gray kod dizisinin son değeri 1000'dir (0000, 0001, 0011, 0010, 0110, 0111, 0101, 0100, 1100, 1101, 1111, 1110, 1010, 1011, 1001, 1000; python ile üretildi).

> **Ders sonrası not:** Hoca ROM'u çizerken "veri girişi için n bit" ve "oku/yaz ucu" dedi. ROM normal çalışmada yazılmadığı için büyük olasılıkla n bit veri çıkışı ve yalnız etkin (seçme) ucu kastedilmiştir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
