# Ders 1 Çalışma Özeti

## Genel Konular

- Dersin kapsamı ve devre elemanları
  - Devre teorisinin uğraştığı elemanlar: direnç, kondansatör (kapasitör), bobin (endüktör), gerilim kaynakları ve akım kaynakları. Yarı iletken elemanlar bu derste değil, Elektronik Devreler dersinde işlenir.
  - Konular birbirine bağlıdır: Kirchhoff yasaları (KCL, KVL) iyi anlaşılmadan düğüm gerilimleri ve çevre akımları yöntemleri anlaşılamaz; Thevenin ve Norton eşdeğerlerinde de yine KCL, KVL ve düğüm/çevre yöntemleri kullanılır.
  - Sunumlar İngilizcedir, anlatım Türkçedir.
- SI birim sistemi ve önekler
  - Bilimsel çalışmalarda SI (International System of Units) kullanılır. Birimler arası geçiş 10'un kuvvetleriyle yapılır.
  - Ezberlenmesi gereken önekler (ekrandan, 00:20:00): giga (G) $10^{9}$, mega (M) $10^{6}$, kilo (k) $10^{3}$, mili (m) $10^{-3}$, mikro ($\mu$) $10^{-6}$, nano (n) $10^{-9}$, piko (p) $10^{-12}$.
  - Slaytta aynı uzaklığın üç yazımı: 600 000 000 mm = 600 000 m = 600 km (ekrandan, 00:20:00).
  - Hocanın tahtaya yazdığı örnek: 3 Hz = 3000 mHz = 3 000 000 $\mu$Hz (ekrandan, 00:20:00). Mili-hertz pek kullanılmaz, ama dönüşüm doğrudur.
- Birim dönüşümü hataları
  - Formüle sayı koymadan önce her büyüklüğün doğru birimde, aynı birim sisteminde olduğundan emin olunur; sonuç da doğru birimle yazılır (ekrandan, 00:25:00).
  - Hız örneği: 1 dakikada 4000 m gidiliyorsa hız "4000" değildir; 4 km / (1/60 sa) = 240 km/sa olur.
  - Ohm yasasında akım mA cinsindense, akım $\times$ direnç sonucu mV çıkar; soru volt istiyorsa $5\ \text{mV} = 5\times10^{-3}\ \text{V}$ diye yazılır.
  - Farklı önekli büyüklükler toplanmadan önce aynı öneke getirilir: $3\ \text{mA} + 5\ \mu\text{A} = 3000\ \mu\text{A} + 5\ \mu\text{A} = 3005\ \mu\text{A}$.
  - Üslü işlem kuralları: $1/10^{n} = 10^{-n}$, çarpmada üsler toplanır ($10^{n}\cdot10^{m}=10^{n+m}$), bölmede çıkarılır ($10^{n}/10^{m}=10^{n-m}$, sıra önemli), üssün üssünde çarpılır ($(10^{n})^{m}=10^{nm}$). Toplama ve çıkarmada üslerin aynı olması gerekir.
  - Ondalık basamak: virgülden sonra en az bir basamak korunur; 3,2 V bulunmuşsa sonuç 3 V diye yazılmaz. Üç basamak istenmişse 3,186 gibi kullanılır.
- Bilimsel ve mühendislik gösterimi (ekrandan, 00:30:00)
  - Bilimsel gösterimde ondalık virgülün solunda 1 ile 9 arasında tek bir rakam bulunur: $953{,}216 = 9{,}53216\times10^{2}$.
  - Mühendislik gösteriminde 10'un kuvveti 3'ün katıdır ve virgülün solu 1 ile 999 arasındadır.
  - $1/3$: bilimsel $3{,}33\times10^{-1}$, mühendislik $333{,}33\times10^{-3}$. $1/16$: bilimsel $6{,}25\times10^{-2}$.
- Elektrik akımı ve su benzetmesi
  - Elektrik akımının yönü elektron hareketinin tersidir. Elektronlar fazla oldukları yerden az oldukları yere geçer.
  - Akım oluşması için iki nokta arasında potansiyel fark (gerilim) olmalıdır; akım yüksek gerilimden düşük gerilime akar (ekrandan, 00:35:00).
  - Su benzetmesi: bardaklar arasındaki yükseklik farkı potansiyel farka, bardaktaki su miktarı elektron miktarına (akımın büyüklüğüne) karşılık gelir. Barajdaki su da aynı mantıkla potansiyel enerjiyi kinetik enerjiye çevirir (ekrandan, 00:40:00).
  - Potansiyel fark her zaman bir referansa göre tanımlanır. Referans genellikle toprak (ground, 0 V) alınır ama başka bir nokta da olabilir.
- Devre bileşenleri (ekrandan, 00:55:00)
  - Aktif elemanlar: bağımsız kaynaklar (gerilim, akım) ve bağımlı kaynaklar (gerilim, akım).
  - Pasif elemanlar: direnç, kapasitör, endüktör.
  - Ölçü aletleri: ampermetre akımı, voltmetre gerilimi ölçer. Ayrıca toprak (referans noktası), kablo, anahtar ve koruyucu eleman (sigorta).
- Bağımsız ve bağımlı kaynaklar
  - Bağımsız kaynak kendi başına sabit bir gerilim ya da akım üretir. Gerilim kaynağı sembolünde uzun çizgi artı, kısa çizgi eksi uçtur; daire içinde $+/-$ ile de gösterilir. Akım kaynağı daire içinde okla gösterilir; ok akımın yönüdür.
  - Bağımlı kaynak eşkenar dörtgen (karo) sembolüyle çizilir ve değeri devrenin başka bir noktasındaki gerilime ya da akıma bağlıdır: gerilim kontrollü gerilim kaynağı, akım kontrollü gerilim kaynağı, gerilim kontrollü akım kaynağı, akım kontrollü akım kaynağı. Örnek: değeri $5V_R$ olan gerilim kaynağı, R direncinin gerilimine bağlıdır.
- Pasif elemanlar (ekrandan, 01:10:00)
  - Direnç (birimi ohm, $\Omega$), endüktör (henry, H), kapasitör (farad, F). Endüktör ve kapasitör enerji depolayan elemanlardır.
  - Elektrolitik kapasitörde gövdedeki bant ve kısa bacak eksi ucu gösterir.
- Kablolar ve AWG
  - Kablonun çapı büyüdükçe direnci azalır. AWG numarası büyüdükçe kablo incelir (ekrandan, 01:15:00).
  - Tablodan değerler: AWG 0: 0,32 m$\Omega$/m; AWG 12: 5 m$\Omega$/m; AWG 24: 80 m$\Omega$/m. Ev tipi bakır kablolar yaklaşık 12-14, telefon kabloları 22-24 numaradır; AWG 24'ün metre başı direnci AWG 12'nin 16 katıdır.
- Yük, akım, gerilim ve güç
  - Akım, birim zamanda geçen yük miktarıdır: $i = \dfrac{dq}{dt}$; tersinden $Q = \int_{t_1}^{t_2} i\,dt$ (ekrandan, 01:20:00).
  - Gerilim, birim yükü hareket ettirmek için gereken enerjidir: $v = \dfrac{dw}{dq}$.
  - Güç, birim zamanda harcanan enerjidir: $p = \dfrac{dw}{dt} = \dfrac{dw}{dq}\cdot\dfrac{dq}{dt} = v\,i$.
- DC ve AC
  - DC (doğru akım/gerilim) zamanla değişmez; AC (alternatif) zamanla, sinüs biçiminde değişir. Hocanın örneği: tepe değeri 12 V olan AC gerilim $12\sin(\ldots)$ biçiminde yazılır, parantez içi frekansı belirler (ekrandan, 01:25:00).
- Güç işareti ve enerjinin korunumu
  - Akım bir elemana artı ucundan giriyorsa eleman güç tüketir (absorbe eder), güç artı yazılır. Akım artı uçtan çıkıyorsa eleman güç üretir, güç eksi yazılır (ekrandan, 01:45:00).
  - Kapalı bir devrede bütün elemanların güçlerinin toplamı sıfırdır: $\sum P = 0$.
- Negatif gerilim ve akım (ekrandan, 01:40:00)
  - Uçları ters çevrilmiş $-2$ V, $+2$ V ile aynıdır; ters yöndeki $-1$ A, $+1$ A ile aynıdır.
  - Hesapta akım negatif çıkarsa, seçilen referans yön gerçek yönün tersidir; büyüklük aynıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Birim dönüşümleri
  - Birinci sınıf devre teorisinde en sık yapılan hata budur. Sonuç, istenen birimde ve doğru önekle yazılmalıdır; "birim yazmadım" demek hatayı ortadan kaldırmaz.
- Ondalık basamağı atmamak
  - Virgülden sonra en az bir basamak tutulmalıdır; aksi hâlde veri kaybı olur.
- Kritik konular zinciri
  - KCL/KVL, düğüm ve çevre yöntemleri, kaynak dönüşümü ve Thevenin/Norton birbirinin üzerine kurulur. İlk konuları iyi öğrenmek sonraki AC analiz konularını kolaylaştırır.
- Akımın yönü ve kutuplama
  - Akım, pasif elemana girdiği uçta artı, çıktığı uçta eksi kutup oluşturur. Kaynakta akım artı uçtan çıkıyorsa kaynak üretendir. Akım yönünün saat yönüyle bir ilgisi yoktur.
- Bu dersin temel bağıntıları
  - $V = IR$, $i = dq/dt$, $v = dw/dq$ ve $p = vi$ bu haftanın en önemli bağıntılarıdır.

## Kısa Tekrar Notları

- Önekler: G $10^{9}$, M $10^{6}$, k $10^{3}$, m $10^{-3}$, $\mu$ $10^{-6}$, n $10^{-9}$, p $10^{-12}$.
- Toplamadan önce önekleri eşitle: $3\ \text{mA} + 5\ \mu\text{A} = 3005\ \mu\text{A}$.
- Bilimsel gösterim: virgülün solunda tek rakam. Mühendislik gösterimi: üs 3'ün katı, mantis 1-999.
- Akım yönü elektron akışının tersidir; akım için potansiyel fark gerekir.
- Bağımsız kaynak daire, bağımlı kaynak karo sembolüyle çizilir.
- R ($\Omega$), L (H), C (F); L ve C enerji depolar.
- AWG numarası büyüdükçe kablo incelir, direnç artar.
- $i = dq/dt$, $Q=\int i\,dt$, $v = dw/dq$, $p = vi$.
- Tüketilen güç $+$, üretilen güç $-$; $\sum P = 0$.
- Negatif sonuç: seçilen referans yön ters.
- Teorik kabuller: kablo dirençsiz, kaynaklar ideal, toprak 0 V, sıcaklık etkisi yok.

## Detaylı Açıklamalar

- **Birim dönüşümü neden önemli?** Bir formül, içindeki her büyüklüğün belirli bir birimde verildiğini varsayar. Hız formülü $v = d/t$ ile 4000 m ve 1 dakika verildiğinde "4000" yazmak birimi belirsiz (metre/dakika) bir sonuç verir. Kabul görmüş birim km/sa ise önce 4000 m = 4 km, 1 dk = 1/60 sa yazılır ve $4 / (1/60) = 240$ km/sa bulunur. Aynı durum devrelerde de geçerlidir: mA ile $\Omega$ çarpılırsa mV elde edilir ve soru volt istiyorsa sonuç $\times10^{-3}$ ile yazılmalıdır. Farklı önekli akımlar toplanırken de önekler eşitlenir; 3 mA ile 5 $\mu$A'yı toplayıp "8" demek yanlıştır, doğrusu 3005 $\mu$A'dır.

- **Bilimsel ve mühendislik gösterimi.** Bilimsel gösterimde virgülün solunda 1-9 arasında tek bir rakam bulunur; sayı bu hâle getirilene kadar virgül kaydırılır ve kaydırma miktarı 10'un kuvveti olarak eklenir. Örneğin 953,216 sayısında virgül iki basamak sola kaydırılır: $9{,}53216\times10^{2}$. $1/3 = 0{,}333\ldots$ sayısında virgülün solunda 0 olamayacağı için $3{,}33\times10^{-1}$ yazılır. Mühendislik gösteriminde üs 3'ün katı olmak zorundadır, virgülün solu 1 ile 999 arasında olabilir; bu yüzden $1/3 = 333{,}33\times10^{-3}$ olur. Mühendislik gösterimi doğrudan önekle okunabilir ($10^{-3}$ = mili).

- **Su benzetmesi.** Yukarıdaki bardaktan aşağıdakine dökülen su, potansiyel enerjisini kinetik enerjiye çevirir. Bardaklar aynı seviyedeyse su akmaz; akış için bir seviye farkı gerekir. Elektrikte bu farkın karşılığı potansiyel farktır: 2 V ile 0 V arasındaki akım ile 200 V ile 0 V arasındaki akım farklıdır. Bardağın ne kadar dolu olduğu, yani akan kütle, elektron miktarına karşılık gelir; daha çok elektron daha büyük akım demektir. Ölçüm için bir referans gerekir: suyun etkisini yere göre ölçeriz, elektrikte de gerilimi toprağa (0 V) ya da seçilen başka bir referansa göre ölçeriz.

- **Kaynaklar ve güç işareti (Örnek 1).** 3 A'lik bağımsız akım kaynağına bağlı bir elemanın üzerinde 1 V düşüyor (ekrandan, 01:00:00). Akım kaynağının oku akımın yönünü gösterir; akım elemana artı ucundan girer. Devrede yalnız iki eleman olduğu için aynı 1 V akım kaynağının uçlarında da vardır. Akım kaynağında akım artı uçtan çıktığı için kaynak üretendir: $P = -3\cdot1 = -3$ W. Eleman ise tüketir: $P = +3$ W. Toplam sıfırdır. Kırmızı eleman bağımsız bir gerilim kaynağı (batarya) olsaydı da aynı sonuç geçerli olurdu: akım kaynağı bataryaya güç verir, batarya güç tüketir. Bu, bataryanın şarj edilmesi durumudur (ekrandan, 01:05:00).

- **Bağımlı kaynaklar.** Bağımlı kaynağın değeri devredeki başka bir büyüklüğe bağlıdır. Değeri $5V_R$ olan bir gerilim kaynağı R direncinin gerilimine bağlıysa gerilim kontrollü gerilim kaynağıdır; R'den geçen akıma bağlıysa akım kontrollü gerilim kaynağıdır. Değeri $3V_R$ olan bir akım kaynağı gerilim kontrollü akım kaynağıdır; akıma bağlı olsaydı akım kontrollü akım kaynağı olurdu. Bağımlı kaynak içeren devrelerde önce kontrol eden büyüklük bulunur, sonra kaynağın değeri denkleme yazılır.

- **Kablolar, sigorta ve teorik kabuller.** Sigorta, ince bir telin yüksek akımda kopmasıyla devreyi korur. Gerçek kablolar dirence sahiptir; AWG tablosunda numara büyüdükçe kablo incelir ve metre başı direnç artar (AWG 12 için 5 m$\Omega$/m, AWG 24 için 80 m$\Omega$/m). Soru çözerken şu kabuller yapılır: kablolar dirençsizdir, kaynaklar üzerlerinde yazan değeri tam verir, toprak tam 0 V'tur ve direncin ısınması gibi etkiler ihmal edilir.

- **Yük, akım, gerilim ve güç.** Akım, bir kesitten birim zamanda geçen yük miktarıdır: $i = dq/dt$. Belirli bir zaman aralığında aktarılan toplam yük, akımın integraliyle bulunur: $Q = \int_{t_1}^{t_2} i\,dt$. Gerilim, bir yükü bir noktadan diğerine taşımak için gereken enerjidir: $v = dw/dq$. İkisi çarpıldığında $dq$ sadeleşir ve birim zamandaki enerji, yani güç elde edilir: $p = dw/dt = v\,i$.

- **DC ve AC.** DC kaynak zamandan bağımsız sabit bir değer verir (örneğin 12 V). AC kaynak zamanla sinüs biçiminde değişen bir işaret verir; tepe değeri 12 V ise işaret $+12$ V ile $-12$ V arasında salınır ve sinüsün içindeki ifade işaretin frekansını belirler (ekrandan, 01:25:00). Günlük hayattaki şebeke elektriği AC'dir; küçük cihazlar bu gerilimi kendi içlerinde DC'ye çevirir.

- **Ohm yasası ve işaret örnekleri.** 10 V'luk kaynak 4 k$\Omega$'luk dirence bağlıysa $I = 10/(4\times10^{3}) = 2{,}5$ mA olur. Kaynak $P = -10\cdot2{,}5\times10^{-3} = -25$ mW üretir, direnç $+25$ mW tüketir. 5 V'luk kaynak 1 $\Omega$'luk dirence bağlıysa akım 5 A'dir; akım yönü ters seçilirse $-5$ A yazılır. Hesapta $-5$ A bulunması, gerçek akımın seçilen yönün tersine 5 A olarak aktığını gösterir.

<!-- BELİRSİZ: 00:28:41 civarında hocanın üslü çarpma örneği altyazıda bozuk ("3 üzeri çarpı 10 üzeri 3 ... 15 çarpı 10 üzeri 8"); büyük olasılıkla (3×10^3)(5×10^5) = 15×10^8 kastedildi. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
