# Ders 1 Genişletilmiş Notu: Devre Teorisine Giriş: Birimler, Yük-Akım-Gerilim-Güç ve Devre Elemanları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin kapsamı ve konuların birbirine bağlılığı
- 2. SI birim sistemi ve önekler
- 3. Birim dönüşümünde yapılan hatalar
- 4. Üslü işlemler ve ondalık basamak
- 5. Bilimsel ve mühendislik gösterimi
- 6. Elektrik akımı ve su benzetmesi
- 7. Devre bileşenleri
- 8. Bağımsız kaynaklar ve güç işareti
- 9. Bağımlı kaynaklar
- 10. Pasif elemanlar, anahtar, sigorta ve kablolar
- 11. Teorik kabuller
- 12. Yük ve akım
- 13. DC ve AC
- 14. Gerilim, güç ve enerji
- 15. Güç işareti ve enerjinin korunumu
- 16. Benzetme, Ohm yasası ve sayısal örnekler
- 17. Negatif gerilim ve akım, referans yön

## 1. Dersin kapsamı ve konuların birbirine bağlılığı

Devre teorisi, belirli bir eleman kümesi üzerinde devre analizi yapar. Bu elemanlar direnç, kondansatör (kapasitör), bobin (endüktör, endüktans) ile gerilim ve akım kaynaklarıdır. Devre teorisi ile elektronik devreler aslında tek bir bütünün parçalarıdır; ama ayrı derslere bölünür. Elektronik devrelerde bu elemanlara ek olarak yarı iletken (semiconductor) elemanlar incelenir. Devre teorisinde yarı iletkenlere girilmez.

Hoca konuların sırasını ve aralarındaki bağı vurguladı. İlk haftada temel kavramlar ve Ohm yasası, sonra Kirchhoff'un akım ve gerilim yasaları (KCL, KVL), seri-paralel bağlantı ve gerilim/akım bölücüler gelir. Ardından bu yasalardan çıkan denklemlerle düğüm gerilimleri, süper düğüm, çevre akımları ve süper çevre yöntemleri işlenir. Kaynak dönüşümü ile Thevenin ve Norton eşdeğerlerinde de yine KCL/KVL ve düğüm/çevre yöntemleri kullanılır. Daha sonra işlemsel kuvvetlendirici (op-amp, bu derste DC gerilim analiziyle), kapasitans ve endüktans, RL/RC ve RLC devreleri, sinüzoidal analiz ve frekans düzlemindeki analizler gelir (ekrandan, 00:10:00).

> **Hocanın vurgusu:** KCL ve KVL iyi anlaşılmadan düğüm ve çevre analizleri çok zor anlaşılır. KCL/KVL, düğüm/çevre yöntemleri ve kaynak dönüşümü/Thevenin-Norton önem derecesi yüksek üç haftadır. Alternatif akım konuları daha yoğundur; ilk konularda sağlam temel atmak sonrasını kolaylaştırır.

Sunumlar İngilizce hazırlanmıştır, ders Türkçe anlatılır.

## 2. SI birim sistemi ve önekler

Bilimsel çalışmalarda SI birim sistemi (International System of Units) kullanılır. Bu sistemde birimler arasındaki geçiş 10'un kuvvetleriyle yapılır: uzunlukta metre, desimetre, santimetre, milimetre; elektrikte amper, miliamper, kiloamper ya da volt, hertz gibi.

Slayttaki önek tablosunun tamamı şöyledir; hocanın kırmızıyla işaretleyip özellikle bilinmesini istediği önekler kalın yazılmıştır (ekrandan, 00:20:00):

| Çarpan | Önek | Sembol |
|---|---|---|
| $10^{18}$ | exa | E |
| $10^{15}$ | peta | P |
| $10^{12}$ | tera | T |
| $10^{9}$ | **giga** | G |
| $10^{6}$ | **mega** | M |
| $10^{3}$ | **kilo** | k |
| $10^{2}$ | hecto | h |
| $10$ | deka | da |
| $10^{-1}$ | deci | d |
| $10^{-2}$ | centi | c |
| $10^{-3}$ | **milli** | m |
| $10^{-6}$ | **micro** | $\mu$ |
| $10^{-9}$ | **nano** | n |
| $10^{-12}$ | **pico** | p |
| $10^{-15}$ | femto | f |
| $10^{-18}$ | atto | a |

Önek hangi birimin önüne gelirse gelsin (saniye, hertz, amper) anlamı aynıdır: "piko" dendiğinde $10^{-12}$ anlaşılmalıdır. Slayttaki örnekte aynı uzaklık üç biçimde yazılmıştır: 600 000 000 mm = 600 000 m = 600 km.

Hoca tahtaya şu dönüşümü yazdı: 3 Hz, 3000 mHz ya da 3 000 000 $\mu$Hz olarak da yazılabilir (ekrandan, 00:20:00). Frekansta genellikle Hz'in büyük katları (kHz, MHz, GHz) kullanılır, mili-hertz pek kullanılmaz; ama dönüşümün kendisi doğrudur ve iyi bilinmelidir.

## 3. Birim dönüşümünde yapılan hatalar

Slaytta, bir denkleme sayı koymadan önce emin olunması gerekenler sıralanmıştır (ekrandan, 00:25:00):

- Her büyüklük, denklemin tanımladığı uygun birimde olmalı.
- Her büyüklüğün doğru büyüklük mertebesi (önek) yerine konmalı.
- Bütün büyüklükler aynı birim sisteminde olmalı.
- Sonucun büyüklüğü, yerine konan değerlerle karşılaştırıldığında makul olmalı.
- Sonuca doğru birim yazılmalı.

**Hız örneği.** Hız $v = d/t$ ile bulunur. Yol 4000 m, süre 1 dakika verilmişse hızı "4000 / 1 = 4000" diye yazmak yanlıştır. Hızın kabul görmüş birimi km/sa'tir. Önce 4000 m = 4 km yazılır. 1 dakika saatin 1/60'ıdır. Böylece

$$v = \frac{4\ \text{km}}{\frac{1}{60}\ \text{sa}} = 240\ \text{km/sa}.$$

"4000 yazdım ama birim yazmadım, o yüzden yanlış değil" savunması da geçersizdir; çünkü bu değer metre/dakika gibi kabul görmemiş bir birimdedir.

**Ohm yasası örneği.** $V = IR$ formülünde akım mA cinsinden verilmişse ve direnç ohm cinsindense çarpım mV verir. Soru volt istiyorsa, örneğin 5 mV bulunduysa sonuç $5\times10^{-3}$ V olarak yazılmalıdır. mA cinsinden akım, $10^{-3}$ ile çarpılarak ampere çevrilebilir.

> **Hocanın vurgusu:** Birinci sınıf devre teorisinde en sık yapılan hatalardan biri birim dönüşümüdür. Hesaba başlamadan önce birimler kontrol edilmeli, sınavda bu dönüşümlere ayrıca dikkat edilmelidir.

## 4. Üslü işlemler ve ondalık basamak

Birim dönüşümleri üslü işlemler gerektirir. Hatırlanması gereken kurallar:

- $\dfrac{1}{10^{n}} = 10^{-n}$ ve $\dfrac{1}{10^{-n}} = 10^{n}$.
- Çarpmada üsler toplanır: $10^{n}\cdot10^{m} = 10^{n+m}$.
- Bölmede üsler çıkarılır: $\dfrac{10^{n}}{10^{m}} = 10^{n-m}$. Sıra önemlidir; $n-m$ olur, $m-n$ değil.
- Üssün üssünde üsler çarpılır: $(10^{n})^{m} = 10^{nm}$.
- Toplama ve çıkarmada 10'un kuvvetleri aynı olmalıdır.
- Çarpımda katsayılar çarpılır, üsler toplanır. <!-- BELİRSİZ: 00:28:41 civarındaki örnek altyazıda bozuk ("3 üzeri çarpı 10 üzeri 3 ... 5 çarpı 5'i yaparken 15 çarpı 10 üzeri 8"); büyük olasılıkla (3×10^3)(5×10^5) = 15×10^8 kastedildi. -->

**Farklı önekli toplama örneği.** İki akım kaynağından biri 3 mA, diğeri 5 $\mu$A olsun. Bunları "8" diye toplamak ya da sonucu mA yazmak yanlıştır. Önce aynı öneke getirilir:

$$3\ \text{mA} + 5\ \mu\text{A} = 3000\ \mu\text{A} + 5\ \mu\text{A} = 3005\ \mu\text{A}.$$

**Ondalık basamak.** Belirli sayıda ondalık basamak kullanılması istenmişse o kadar basamak kullanılmalıdır; örneğin üç basamak istendiyse 3,186 yazılır. Derste genellikle virgülden sonra bir basamak yeterli kabul edilir: 3,2 V kullanmak uygundur, ama 3,2 V'u 3 V olarak göstermek istenmez. Ondalık kısmın atılması fazla veri kaybına yol açar.

## 5. Bilimsel ve mühendislik gösterimi

Slayttaki tanımlar (ekrandan, 00:30:00):

- **Bilimsel gösterim:** ondalık virgül, 1'e eşit ya da büyük ve 10'dan küçük ilk rakamın hemen ardından gelir. Yani virgülün solunda tek bir rakam (1-9) bulunur.
- **Mühendislik gösterimi:** 10'un bütün kuvvetleri 3'ün katı olmalı, mantis (çarpan) 1'e eşit ya da büyük ve 1000'den küçük olmalıdır. Yani virgülün solunda 1 ile 999 arası bir sayı bulunur.

**Örnekler.**

- $953{,}216$: virgülün solunda üç rakam var. Tek rakama indirmek için virgül iki basamak sola kaydırılır: $9{,}53216\times10^{2}$.
- $1/3 = 0{,}333\ldots$: virgülün solunda 0 olamaz. Bilimsel: $3{,}33\times10^{-1}$. Mühendislik: $333{,}33\times10^{-3}$.
- $1/16 = 0{,}0625$: bilimsel gösterimde virgül iki basamak sağa kaydırılır: $6{,}25\times10^{-2}$.

Hoca sınavda dönüşümün bilimsel gösterime göre de yapılabileceğini, önemli olanın yanlış yapmamak olduğunu söyledi.

> **Ek bilgi (derste anlatılmadı):** Mühendislik gösterimi önek tablosuyla doğrudan eşleşir: $10^{-3}$ mili, $10^{-6}$ mikro, $10^{3}$ kilo gibi. Bu yüzden $333{,}33\times10^{-3}$ A doğrudan 333,33 mA diye okunabilir.

## 6. Elektrik akımı ve su benzetmesi

### 6.1 Akım ve elektron akışı

Elektrik akımı, elektronların hareketinin tam tersi yönünde tanımlanır. Elektronlar fazla oldukları taraftan az oldukları tarafa geçer; elektrik akımının yönü bunun tersidir.

### 6.2 Su benzetmesi

Elektrik görülemediği için hoca bir benzetme kullandı: elektrik akışı su akışına benzer. Slayttaki ifade: su yüksek seviyeden düşük seviyeye, elektrik yüksek gerilimden düşük gerilime akar (ekrandan, 00:35:00).

Elinizde iki bardak olduğunu düşünün; birindeki suyu aşağıdaki bardağa döküyorsunuz. Yukarıdaki bardaktaki suyun potansiyel enerjisi vardır; su düşerken bu enerji kinetik enerjiye dönüşür. İki bardak aynı seviyede dururken su birinden ötekine akmaz; ancak bir eğim, yani yükseklik farkı oluşunca akış başlar. Elektrikte de akım oluşması için iki nokta arasında bir potansiyel fark (gerilim farkı) olmalıdır.

Akımın şiddetini iki şey etkiler:

- **Yükseklik farkı ↔ potansiyel fark.** Su daha yukarıdan dökülürse daha hızlı ve güçlü düşer, çünkü potansiyel enerjisi daha büyüktür. Benzer şekilde 2 V ile 0 V arasında oluşan akım, 200 V ile 0 V arasında oluşan akımdan farklıdır.
- **Bardaktaki su miktarı ↔ elektron miktarı.** Aynı yükseklikten daha çok su dökülürse etkisi daha büyük olur. Potansiyel fark aynı kalsa da elektronların daha yoğun olduğu bir yerden daha az olduğu yere daha yüksek akım oluşur.

Barajlar da aynı mantıkla çalışır: barajda biriken su potansiyel enerjiye sahiptir, su bırakılınca kinetik enerjiye dönüşüp türbinleri döndürür. Hazne ne kadar doluysa ve çıkış deliği ne kadar aşağıdaysa debi o kadar yüksek olur (ekrandan, 00:40:00).

### 6.3 Referans noktası

Potansiyel fark her zaman bir referansa göre tanımlanır. Devrede potansiyel farkı oluşturan şeylerden biri gerilim kaynağı, diğeri referans noktasıdır. Örneğin devrede 2 V'luk bir kaynak ve buna ters bağlanmış bir 2 V daha varsa potansiyel fark oluşmaz. Referans genellikle toprak (ground) alınır ve 0 V kabul edilir; ama devredeki başka bir kaynak da referans olabilir.

Su benzetmesinde iki bardağın düşüşünü karşılaştırmak için havada keyfi bir nokta değil, ortak bir referans (yer) kullanırız. Her bardağın 10 cm altını ölçseydik ikisi eşit görünürdü. Elektrikte de ölçüm her zaman bir referans noktasına göre yapılır.

## 7. Devre bileşenleri

Slayttaki sınıflandırma (ekrandan, 00:55:00):

- **Aktif elemanlar**
  - Bağımsız güç kaynakları: gerilim, akım.
  - Bağımlı güç kaynakları: gerilim, akım.
- **Pasif elemanlar:** dirençler, kapasitörler, endüktörler.
- **Ölçü aletleri**
  - Ampermetre: akım ölçer.
  - Voltmetre: gerilim ölçer.
- **Toprak (ground):** referans noktası.
- **Elektrik kablosu**
- **Anahtarlar (switch)**
- **Koruyucu elemanlar:** sigorta.

Ölçü aletlerinde akım ve gerilim ölçme yöntemleri farklıdır. Akım ölçümünden gerilim ölçümüne geçerken gerekli ayar yapılmazsa, aletin içindeki sigorta yanar ve aleti korumak için iletimi keser.

"Gerilim kaynağı" ile "güç kaynağı" (power source) aynı anlamda kullanılabilir; çünkü kaynak, ürettiği gerilim ve içinden geçen akımla birlikte güç üretir.

## 8. Bağımsız kaynaklar ve güç işareti

### 8.1 Semboller

Bağımsız kaynak, kendi başına bir gerilim ya da akım üreten kaynaktır. Örneğin üzerine 5 V yazılmış bir gerilim kaynağı 5 V'luk bağımsız gerilim kaynağıdır.

- **Gerilim kaynağı:** şemada uzun çizgi artı ucu, kısa çizgi eksi ucu gösterir. Artı-eksi kutbu çok önemlidir. Ayrıca daire içinde $+$ ve $-$ işaretiyle de gösterilir. Bu sembol ileride kapasitör sembolüyle karıştırılmamalıdır.
- **Akım kaynağı:** daire içinde bir okla gösterilir. Okun ucu artı tarafı gösterir ve ok akımın yönüdür. Örneğin üzerinde 3 A yazan kaynak, kendinden 3 A akım üreten bir kaynaktır.

### 8.2 Örnek 1: akım kaynağı ve bir eleman

Slayttaki durum: bir elemanın (kırmızı) üzerinde 1 V düşüyor ve elemanın kabloları doğrudan 3 A'lik bağımsız akım kaynağına bağlı (ekrandan, 01:00:00).

```text
Şema (ekrandan, 01:00:00):
  - Sol kol: 3 A bağımsız akım kaynağı, ok yukarı.
  - Sağ kol: kırmızı eleman, üst ucu +, alt ucu -, üzerindeki gerilim 1 V.
  - Üst ve alt kablolar iki elemanı doğrudan birleştirir (tek çevre).
  - Hocanın çizimi: akım kaynağının üstünden çıkıp elemana giden 3 A oku.
```

Çözüm adımları:

- Akım kaynağındaki ok akımın yönünü verir: akım kaynaktan yukarı çıkar, üst kablodan geçip elemana üst ucundan girer. Kaynak bağımsız olduğu için devredeki akım doğrudan 3 A'dir.
- Akımın pasif bir elemana girdiği uç her zaman artı kutuptur. Bu yüzden elemanın üst ucu artıdır ve üzerindeki gerilim 1 V'tur.
- Devrede başka eleman olmadığından aynı 1 V akım kaynağının uçlarında da vardır.
- Akım kaynağında akım artı uçtan çıktığı için kaynak güç üretir: $P_{\text{kaynak}} = -(3\ \text{A})(1\ \text{V}) = -3$ W.
- Eleman, akımın artı ucundan girdiği tüketicidir: $P_{\text{eleman}} = +3$ W.
- Kontrol: $-3 + 3 = 0$.

Hoca bunu enerjinin korunumuyla açıkladı: kapalı bir devrede üretilen enerjinin tamamı tüketilmelidir. Üretenlerin güçleriyle tüketenlerin güçlerinin toplamı sıfır olmak zorundadır.

> **Hocanın vurgusu:** Artı uçtan çıkan akım, kaynağın üreteç olduğunu gösterir; artı uçtan elemana giren akım, elemanın tüketici olduğunu gösterir. Üretilen güç eksi, tüketilen güç artı yazılır. Ezberlemek yerine mantığını kurmak gerekir.

### 8.3 Kırmızı eleman bir batarya olsaydı

Slaytta aynı devrede kırmızı elemanın yerine 1 V'luk bağımsız bir gerilim kaynağı (batarya) konmuştur (ekrandan, 01:05:00). Bu durumda bağımsız akım kaynağı, bağımsız gerilim kaynağına güç verir; gerilim kaynağı ise güç harcar. Slayttaki açıklamaya göre bu, bağımsız gerilim kaynağı sayılan bir bataryanın şarj edilmesi durumudur.

Hoca bunu şöyle açıkladı: her iki eleman da kaynak olsa bile önemli olan akımın yönüdür. Akım bataryanın artı ucuna giriyorsa batarya tüketici konumundadır. Akım kaynağı akımı dayattığı için burada akım kaynağı üretir, gerilim kaynağı absorbe eder.

## 9. Bağımlı kaynaklar

Bağımlı kaynakların sembolü daire değil, eşkenar dörtgendir (karo). Gerilim kaynağı sembolünde $+/-$, akım kaynağı sembolünde akımın yönünü gösteren bir ok bulunur.

Bağımlı kaynağın değeri devrenin başka bir noktasındaki gerilime ya da akıma bağlıdır. Hocanın örneği: devrede bir R direnci ve değeri $5V_R$ olan bir bağımlı gerilim kaynağı var.

- Kaynak, R'nin üzerindeki gerilimin 5 katı kadar gerilim üretiyorsa **gerilim kontrollü gerilim kaynağıdır**.
- Kaynak, R'den geçen akıma bağlı olarak gerilim üretiyorsa **akım kontrollü gerilim kaynağıdır**.

Bağımlı akım kaynakları da aynı mantıkla tanımlanır. Değeri $3V_R$ olan bir akım kaynağı, R'nin gerilimine bağlı olarak akım üretiyorsa **gerilim kontrollü akım kaynağıdır**; R'nin akımına bağlıysa **akım kontrollü akım kaynağıdır**.

Bağımlı kaynak içeren bir devre, kontrol eden büyüklük bulunmadan çözülemez. Önce o büyüklük bulunur, sonra kaynağın ürettiği değer denkleme yazılır. Bağımlı kaynakların pek çok ince noktası ileride işlenecektir.

## 10. Pasif elemanlar, anahtar, sigorta ve kablolar

### 10.1 Pasif elemanlar

Pasif elemanlar devrenin işleyişine bir kaynak gibi aktif olarak katılmaz. Direnç tüketici (absorbe eden) bir elemandır: üzerinden geçen akım üzerinde bir gerilim düşümü bırakır.

Slayttaki tablo (ekrandan, 01:10:00):

| Eleman | Sembol | Birim |
|---|---|---|
| Direnç (resistor) | zikzak çizgi | Ohm ($\Omega$) |
| Endüktör (inductor, bobin) | ardışık yaylar | Henry (H) |
| Kapasitör (capacitor, kondansatör) | iki paralel çizgi | Farad (F) |

Endüktör ve kapasitör enerji depolayan elemanlardır (hoca slayta "enerji depolayan" diye not düştü). Biri akım, diğeri gerilim biriktirir; biriktirdiğini sonra boşaltır (deşarj) ve yeniden dolar (şarj). Endüktör ve kapasitör ileride ayrı haftalarda işlenecektir.

Fiziksel elektrolitik kapasitörde gövdedeki koyu bant eksi bacağı gösterir; ayrıca bacaklardan biri kısa, biri uzun olabilir ve bu da yönü gösterir.

### 10.2 Toprak, anahtar ve sigorta

- **Toprak (ground):** ölçüm yaparken referans alınan noktayı gösterir. Simülatörlerde birkaç farklı sembolü vardır.
- **Anahtar (switch):** açık/kapalı konumlu anahtarlar, kumanda gibi kızılötesi anahtarlar, manyetik ve solenoid anahtarlar. Hoca bunları devreye fiziksel bir etki ileten algılayıcılara benzetti.
- **Sigorta:** bir tüpün içinde ince bir telden oluşur. Yüksek akımda tel kopar, devre kesilir ve devrenin geri kalanı zarar görmez. Sigorta değiştirilince devre yeniden tamamlanır. Özellikle hassas elektronik devrelerde kullanılır.

### 10.3 Kablolar ve AWG

Teoride kabloların direnci sıfır kabul edilir; ısı, havadaki gürültü ve dış manyetik dalgaların etkileri ihmal edilir. Gerçekte kablolar kalitesine ve iletkenliğine göre farklıdır. Kablonun çapı arttıkça direnci azalır ve daha iyi iletken olur.

American Wire Gauge (AWG) standardı, kablolara çaplarına göre numara verir. Numara büyüdükçe kablo incelir; numara küçüldükçe kablo kalınlaşır ve direnci azalır. Ev tipi bakır kablolar yaklaşık 12-14, ince telefon kabloları 22-24 numaradır.

Slayttaki tablodan bazı değerler (yaklaşık bakır tel direnci; ekrandan, 01:15:00):

| AWG | m$\Omega$/ft | m$\Omega$/m |
|---|---|---|
| 0 | 0,1 | 0,32 |
| 12 | 1,6 | 5 |
| 14 | 2,5 | 8 |
| 22 | 16 | 50 |
| 24 | 25 | 80 |

AWG 12 kablonun metre başı direnci 5 m$\Omega$, AWG 24'ün ise 80 m$\Omega$'dur; yani telefon kablosu ev kablosunun yaklaşık 16 katı direnç gösterir ($80/5 = 16$). Bunun sebebi kablonun incelmesidir; bağıntısı ilgili haftada verilecektir.

> **Ders sonrası not:** Hoca bir yerde telefon kablolarının iletkenliğinin bakır kablolardan daha yüksek olduğunu söyledi; tablo ve hocanın kendi açıklaması tersini gösterir: ince telefon kablosunun direnci daha yüksek, iletkenliği daha düşüktür. Hoca AWG 0 için "yüzey alanı 10 mm, bir santimden fazla" dedi; büyük olasılıkla çap kastedildi ve AWG 0 bir iletkenin çapı yaklaşık 8,3 mm'dir.

## 11. Teorik kabuller

Soru çözerken şu kabuller yapılır:

- Kablonun metre başı bir direnci olsa bile, kablonun bir ucuna verilen gerilim diğer ucundan aynen alınır; kablo boyunca kayıp yoktur.
- Gerçek bir gerilim kaynağı 12 V'a ayarlansa da uçlarından biraz daha düşük bir değer verebilir; teoride üzerinde yazan değeri tam verdiği kabul edilir. Akım kaynağı için de aynısı geçerlidir.
- Toprak tam 0 V kabul edilir; gerçekte sıfırdan çok az farklı olabilir.
- Direnç ısındıkça değeri yazan değerden sapabilir; bu etki ihmal edilir.
- Elektrik akımı her zaman yüksek gerilimli noktadan düşük gerilimli noktaya akar; akım oluşması için potansiyel fark gerekir.

## 12. Yük ve akım

Akım, yüklerin hareketiyle oluşur. A noktasında yüksek, B noktasında düşük gerilim olsun. Gerilim, aslında A ve B'deki elektrik yükü miktarlarının farkıyla ilgilidir. Yükler A'dan B'ye geçtikçe birim zamanda bir yük aktarımı olur; bu aktarımın hızı akımdır.

Slayttaki tanım: akım, bir kesit alanından birim zamanda geçen yük, yani yükün zamana göre değişim hızıdır; sembolü $I$ ya da $i$'dir (ekrandan, 01:20:00):

$$i = \frac{dq}{dt}, \qquad Q = \int_{t_1}^{t_2} i\,dt.$$

Örneğin $t = 0$ ile $t = 5$ s arasında geçen yük miktarındaki değişim, o aralıktaki akımı verir. Tersinden, akımın belirli bir zaman aralığındaki integrali o sürede aktarılan toplam yükü verir.

> **Hocanın vurgusu:** $i = dq/dt$ bağıntısı unutulmamalıdır. Akım yüklerin değişimiyle oluşur; yükler ancak potansiyel fark olduğunda değişir.

## 13. DC ve AC

**DC (direct current, doğru akım):** zamandan bağımsız olarak her an aynı değeri veren kaynaktır. Örneğin 12 V'luk bir DC kaynak R direnci üzerinden devreyi tamamladığında, ölçülen gerilim her zaman 12 V'tur.

**AC (alternating current, alternatif akım):** zamanla değişen bir işaret üretir. Slayttaki grafikte DC işaret sabit bir doğru, AC işaret ise 0 etrafında salınan bir sinüstür. Hoca AC kaynağın tepe değerini 12 V alarak grafiğe $+12$ ve $-12$ V yazdı ve işareti $12\sin(\ldots)$ biçiminde gösterdi (ekrandan, 01:25:00). Sinüsün içindeki ifade işaretin ne sıklıkla tekrarlandığını, yani frekansını belirler. Aynı tepe değerli iki sinüs, parantez içindeki ifadeye göre daha yüksek ya da daha düşük frekanslı olabilir. AC işarette ölçülen değer zamana göre değişir; aynı değeri tekrar tam olarak tutturmak mümkün değildir.

Hoca AC'nin tarihine ve kullanım alanına da değindi: günlük hayatta kullanılan cihazların çoğu AC şebekeden beslenir; cep telefonu gibi küçük cihazlar bile şebekeden aldığı AC'yi kendi içinde DC'ye çevirir. Hocaya göre DC uzak mesafeye taşınırken etkilere karşı "kırılgan"dır; AC ise belirli bir frekansla kendini yenilediği ve üç fazlı olarak gönderilebildiği için uzak noktalara tepe değeri korunarak ulaştırılabilir. DC çoğunlukla küçük cihazların bataryalarında kullanılır.

> **Ders sonrası not:** Hoca alternatif akımın Nikola Tesla tarafından bulunduğunu söyledi. Büyük olasılıkla daha doğru ifade, Tesla'nın çok fazlı AC sistemlerini ve AC motorunu geliştirerek AC'nin yaygınlaşmasında öncü olduğu, Edison'un ise DC sistemlerini savunduğudur.

> **Ek bilgi (derste anlatılmadı):** AC'nin uzak mesafe iletiminde tercih edilmesinin temel sebebi, transformatörlerle geriliminin kolayca yükseltilip düşürülebilmesidir. Aynı güç yüksek gerilimde daha küçük akımla taşınır; kablolardaki kayıp $I^2R$ ile orantılı olduğu için kayıp azalır.

## 14. Gerilim, güç ve enerji

5 V'luk bir gerilim kaynağı demek, kaynağın uçları arasında yere (0 V'a) göre 5 V'luk potansiyel fark var demektir. Gerilim göreceli bir kavramdır. Hoca bunu sayı sistemlerine benzetti: 5 dediğimizde aslında 0'a göre 5'i kastederiz; başka bir referansa göre aynı sayı farklı okunur.

Gerilim, bir yükü bir yerden başka bir yere hareket ettirmek için gereken enerjidir:

$$v = \frac{dw}{dq}.$$

Akım ise $i = dq/dt$ idi. İkisi çarpıldığında $dq$'lar sadeleşir ve birim zamanda harcanan enerji, yani güç elde edilir:

$$p = \frac{dw}{dt} = \frac{dw}{dq}\cdot\frac{dq}{dt} = v\,i.$$

Fizikte de güç, birim zamanda yapılan iştir. Gücün sembolü $P$, birimi watt'tır (ekrandan, 01:45:00).

## 15. Güç işareti ve enerjinin korunumu

### 15.1 Kutuplama kuralı

Bir devre şemasında akımın yönü elemanların kutuplarını belirler. Kutup bilgisi verilmemiş bir pasif elemanda akımın girdiği uç artı, çıktığı uç eksidir. Bu durumdaki eleman enerji harcar ve gücü artı yazılır. Kaynakta akım artı uçtan çıkıyorsa kaynak enerji üretir ve gücü eksi yazılır.

Slayttaki gösterim (ekrandan, 01:45:00):

- Akım elemana artı ucundan giriyor: güç absorbe edilir, $P = VI$ artıdır.
- Akım elemana eksi ucundan giriyor (artı ucundan çıkıyor): güç üretilir, $P$ eksidir.

Bir önceki slaytta aynı fikir sayısal olarak gösterilmiştir: 1 A akım artı uçtan giriyor ve elemanın üzerinde 1 V var; ya da 1 A ters yönden geliyor ve kutuplar da ters. İki durumda da eleman güç tüketir: $P = +1$ W (ekrandan, 01:30:00).

Dirençler her zaman güç absorbe eder; bu yüzden direncin üzerindeki gerilim, akımın yönüne göre yüksekten düşüğe doğru (girişte artı, çıkışta eksi) yazılır.

### 15.2 Enerjinin korunumu örneği

Kapalı bir devrede bütün elemanların güçlerinin toplamı enerjinin korunumu gereği sıfırdır: üretenler tüketenleri tam karşılar.

Hocanın örneğinde (derste sözlü, 01:31:31) bir elemanın gücü $-2$ W'tır, yani üreteçtir. Tüketicilerin toplam gücü 8 W'tır. O hâlde bilinmeyen elemanın da $6$ W üretmesi gerekir:

$$-2 + 8 + P_x = 0 \;\Rightarrow\; P_x = -6\ \text{W}.$$

<!-- BELİRSİZ: Bu örneğin şeması 5 dakikalık karelerde yok; tüketicilerin tek tek değerleri altyazıda geçmiyor. -->

**Soru:** Akımın yönü saat yönündeyse mi pozitif olur?
**Cevap:** Saat yönüyle bir ilgisi yoktur. Kaynaktan akım artı uçtan çıkıyorsa kaynak gücü üretir; akım pasif elemana girdiği uçta artı, çıktığı uçta eksi kutup oluşturur. İşaret bu kurala göre belirlenir.

## 16. Benzetme, Ohm yasası ve sayısal örnekler

### 16.1 Benzetme sorusu

Slaytta 1 V'luk DC kaynak ve 1 $\Omega$'luk dirençten oluşan bir devre ve yanında iki su haznesinin arasındaki dar kanal çizilmiştir (ekrandan, 01:35:00). Sorular: gerilimi artırmak neye benzer, direnci artırmak neye benzer?

**Soru:** Gerilimi artırmak su benzetmesinde neye karşılık gelir?
**Cevap (bir öğrenci):** Yüksekliği artırmaya. Hoca bunu onayladı: kaynağın bir ucu toprak (0 V) iken 1 V, $1 - 0$'dan doğan potansiyel farktır. Kaynak 5 V yapılırsa $5 - 0$'dan doğan daha büyük bir fark oluşur; su daha yüksekten dökülmüş gibi, akım daha güçlü olur. Hoca slayttaki 1 V'u 5 V'a çevirip alt kabloya 0 yazdı.

**Soru:** Direnci artırmak neye karşılık gelir?
**Cevap (bir öğrenci):** Kaplar arasındaki kanalı daraltmaya. Hoca bunu da onayladı: kanal daralınca geçen su azalır; gerilim sabitken direnç artarsa akım azalır.

### 16.2 Ohm yasası

Buradan Ohm yasasına geçilir:

$$V = I\,R.$$

Gerilim sabitken direnç artarsa akım azalmalıdır:

- 5 V, 1 $\Omega$: $I = 5/1 = 5$ A.
- 5 V, 5 $\Omega$: $I = 5/5 = 1$ A.

Tersinden: 2 $\Omega$'luk direnç üzerinden 2 A geçiyorsa direncin üzerinde $2\cdot2 = 4$ V düşer. Girişteki gerilim $X + 4$ V ise çıkışta $X$ V kalır; 4 V direncin üzerinde harcanır (disipe edilir). Direnç absorbe eden bir eleman olduğu için gücü artı gösterilir.

1 V'luk kaynak ve 1 $\Omega$'luk direnç: $I = 1/1 = 1$ A. Kaynağın alt ucu toprağa (0 V) bağlıysa üst ucu 1 V'tur. Alt uca $X$ gerilimi denirse üst uç $X + 1$ olur. Bir ölçü aleti bu noktayla 0 referansı arasına bağlanırsa 1 V okur.

### 16.3 10 V ve 4 k$\Omega$ örneği

Hocanın örneği (derste sözlü, 01:43:14): 10 V'luk kaynak 4 k$\Omega$'luk dirence bağlı.

- Verilenler: $V = 10$ V, $R = 4\times10^{3}\ \Omega$.
- Akım: $I = \dfrac{10}{4\times10^{3}} = 2{,}5\times10^{-3}\ \text{A} = 2{,}5$ mA.
- Akım kaynağın artı ucundan çıkar ve dirence girdiği uçta artı kutup oluşturur.
- Kaynak (üreteç): $P_{\text{gen}} = -10\cdot2{,}5\times10^{-3} = -25$ mW.
- Direnç (tüketici): $P_{\text{abs}} = +10\cdot2{,}5\times10^{-3} = +25$ mW.
- Kontrol: $-25 + 25 = 0$.

Akım ters yönde de gösterilebilir; o zaman $-2{,}5$ mA yazılır ve anlamı aynıdır.

### 16.4 5 V ve 1 $\Omega$

5 V'luk kaynak 1 $\Omega$'luk dirence bağlı. Akım kaynağın artı ucundan çıkar; $I = 5/1 = 5$ A. Akımın yönü ters seçilmek istenirse $-5$ A yazılmalıdır. Akımın işareti, kaynağa göre seçilen referans yöne bağlıdır.

## 17. Negatif gerilim ve akım, referans yön

### 17.1 Ters çevirme

Slayttaki eşdeğerlikler (ekrandan, 01:40:00):

- Üst ucu $+$, alt ucu $-$ olan 2 V, üst ucu $-$, alt ucu $+$ olan $-2$ V ile aynıdır.
- Sağa doğru 1 A, sola doğru $-1$ A ile aynıdır.

Hoca tahtaya şunu çizdi: 2 V kaynaklı bir devre ile kaynağı ters çevrilmiş ve değeri $-2$ V yazılmış devre aynıdır. Girişteki gerilim ters çevrilip değeri de negatif alınırsa hiçbir şey değişmez. Akım kaynağı için de aynısı geçerlidir: 1 A'lik akım kaynağı ters çevrilip $-1$ A yazılırsa aynı devre elde edilir.

### 17.2 Ölçü aletiyle örnek

Ölçü aletinde kırmızı prob pozitif, siyah prob negatif (toprak) probdur. Kırmızı prob akımın girdiği tarafa, siyah prob diğer tarafa bağlanırsa alet 1 A gösterir. Problar ters bağlanırsa $-1$ A gösterir; çünkü akım alete ters yönden girmiştir. Buradaki artı-eksi işareti akımın yönünü gösterir.

### 17.3 Negatif sonuç ne demek?

Birden fazla kaynak ve dirençten oluşan bir devrede akımın yönünü baştan kestirmek zordur. Bu yüzden bir referans yön kabul edilir ve kutuplar buna göre yazılır. Hocanın örneğinde akım için bir yön kabul edilmiş, dirençlerin kutupları buna göre artı-eksi yazılmış ve hesap sonunda $i = -5$ A bulunmuştur. Bu sonuç, gerçek akımın kabul edilen yönün tersine aktığını, bütün kutupların da aslında ters olduğunu ve akımın büyüklüğünün 5 A olduğunu gösterir. Hesapta çıkan negatif akım ya da gerilim, kaynağın ters bağlandığı ya da yönün ters kabul edildiği anlamına gelir.

**Soru:** Akımın işaretini eksi yapıp yönünü ters göstermek zorunlu mu?
**Cevap:** Hayır. Bu bir gösterim tercihidir. Hesapta akım negatif çıkıyorsa tanımlanan yön gerçek yönün tersidir; bu konu ilerleyen derslerde daha net anlaşılacaktır.

> **Hocanın vurgusu:** Bu haftanın kritik noktaları: $V = IR$; $i = dq/dt$; $v = dw/dq$; $p = vi$ ve bunun $\frac{dq}{dt}\cdot\frac{dw}{dq}$ ile ilişkisi. Ayrıca akım kaynağında yönün ok ile belirtildiği, birden fazla kaynakta ise bir yön kabul edilip negatif sonucun yorumlanması gerektiği.

## Örnek Sorular

**Soru 1** (ekrandan, 00:20:00): 3 Hz'i mHz ve $\mu$Hz cinsinden yazın.

> **Çözüm:** $1\ \text{mHz} = 10^{-3}$ Hz olduğundan 3 Hz = 3000 mHz; $1\ \mu\text{Hz} = 10^{-6}$ Hz olduğundan 3 Hz = 3 000 000 $\mu$Hz.

**Soru 2** (derste sözlü, 00:20:40): Bir araç 1 dakikada 4000 m yol alıyor. Hızı km/sa cinsinden nedir?

> **Çözüm:** $4000$ m $= 4$ km, $1$ dk $= 1/60$ sa. $v = 4 / (1/60) = 240$ km/sa.

**Soru 3** (derste sözlü, 00:27:44): 3 mA ve 5 $\mu$A'lik iki akım toplanırsa sonuç nedir?

> **Çözüm:** $3\ \text{mA} = 3000\ \mu\text{A}$; toplam $3005\ \mu$A.

**Soru 4** (derste sözlü, 00:30:13 ve 00:30:43): 953,216 ve $1/3$ sayılarını bilimsel gösterimle, $1/3$'ü ayrıca mühendislik gösterimiyle yazın.

> **Çözüm:** $953{,}216 = 9{,}53216\times10^{2}$; $1/3 = 3{,}33\times10^{-1}$ (bilimsel) $= 333{,}33\times10^{-3}$ (mühendislik).

**Soru 5** (ekrandan, 01:00:00): 3 A'lik bağımsız akım kaynağına doğrudan bağlı bir elemanın üzerinde 1 V düşüyor (akım elemana artı ucundan giriyor). Kaynağın ve elemanın gücü nedir?

> **Çözüm:** Akım kaynağın artı ucundan çıktığı için kaynak üreteçtir: $P = -3\cdot1 = -3$ W. Eleman tüketicidir: $P = +3$ W. Toplam sıfırdır.

**Soru 6** (ekrandan, 01:05:00): Aynı devrede eleman 1 V'luk bağımsız bir gerilim kaynağı (batarya) olsaydı hangisi güç verir, hangisi harcar?

> **Çözüm:** Akım bataryaya artı ucundan girdiği için batarya güç harcar (+3 W), akım kaynağı güç verir (−3 W). Bu, bataryanın şarj edilmesi durumudur.

**Soru 7** (derste sözlü, 01:31:31): Bir devrede bir eleman $-2$ W üretiyor, tüketicilerin toplam gücü 8 W. Kalan elemanın gücü nedir?

> **Çözüm:** $\sum P = 0 \Rightarrow -2 + 8 + P_x = 0 \Rightarrow P_x = -6$ W (6 W üretir).

**Soru 8** (ekrandan, 01:35:00): 1 V'luk kaynak ve 1 $\Omega$'luk direnç devresinde gerilimi artırmak ve direnci artırmak su benzetmesinde neye karşılık gelir?

> **Çözüm:** Gerilimi artırmak hazneler arasındaki yükseklik farkını artırmaya, direnci artırmak aradaki kanalı daraltmaya karşılık gelir. Gerilim artınca akım artar, direnç artınca akım azalır.

**Soru 9** (derste sözlü, 01:43:14): 10 V'luk kaynak 4 k$\Omega$'luk dirence bağlı. Akımı ve iki elemanın gücünü bulun.

> **Çözüm:** $I = 10/(4\times10^{3}) = 2{,}5$ mA. Kaynak $-25$ mW üretir, direnç $+25$ mW harcar.

## Dersin Toparlaması

Bu ilk derste devre teorisinin temel dili kuruldu. Önce SI önekleri, birim dönüşümleri, üslü işlemler ve bilimsel/mühendislik gösterimi üzerinde duruldu; birim hatalarının birinci sınıfta en sık yapılan hata olduğu vurgulandı. Ardından elektrik akımı su benzetmesiyle anlatıldı: akım için potansiyel fark gerekir, gerilim bir referansa göre tanımlanır. Aktif ve pasif devre elemanları, bağımsız ve bağımlı kaynakların sembolleri, kablolar ve teorik kabuller tanıtıldı.

Son bölümde $i = dq/dt$, $v = dw/dq$, $p = vi$ ve $V = IR$ bağıntıları kuruldu. Akım yönüne göre kutuplama, tüketilen gücün artı ve üretilen gücün eksi yazılması, kapalı devrede güçlerin toplamının sıfır olması ve negatif sonuçların ters referans yön anlamına geldiği örneklerle gösterildi. Sonraki derste bu temeller üzerine Kirchhoff'un akım ve gerilim yasaları, seri-paralel bağlantı ve gerilim/akım bölücüler işlenecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
