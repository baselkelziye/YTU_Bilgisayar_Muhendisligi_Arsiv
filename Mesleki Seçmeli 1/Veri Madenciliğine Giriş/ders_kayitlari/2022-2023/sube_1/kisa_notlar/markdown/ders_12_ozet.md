# Ders 12 Çalışma Özeti

<!-- BELİRSİZ: Ders büyük ölçüde İngilizce anlatıldı; altyazının Türkçe kısımlarının çoğu anlamsız Whisper tekrarlarından oluşuyor. Bu yerlerdeki içerik slayt ve tahta karelerinden tamamlandı. -->

## Genel Konular

- Birliktelik kuralı madenciliği (association rule mining) ve pazar sepeti analizi (ekrandan, 00:05:00)
  - Bir alışveriş sepetindeki ürünlerden yola çıkarak hangi ürünlerin birlikte satın alındığını bulmaya çalışır. Pazarlamada bu uygulamaya pazar sepeti analizi (market basket analysis) denir; yöntem aynıdır, fark yalnız uygulama alanıdır.
  - Yanıtlanmak istenen sorular: kim satın alıyor, müşteriler neleri birlikte alıyor, ürünleri hangi sırayla alıyorlar.
  - Girdi yalnız birlikte satılan ürünlerin işlem (transaction) listesidir; müşterinin adı gerekmez. Ayrıca sık öğe kümelerini belirlemek için bir eşik (minimum destek) gerekir.
- Birliktelik kurallarının kullanım amaçları (ekrandan, 00:10:00 ve 00:15:00)
  - Müşteri satın alma davranışını kategorize etmek ve harekete geçirilebilir (actionable) bilgi çıkarmak: satın alma profilleri, her profilin kârlılığı, pazarlamada kullanım (yerleşim ve kataloglar, promosyon için ürün seçimi, raf alanı ayırma ve ürün yerleşimi).
  - Faydalar: promosyon ve ürün stratejisi seçimi (fiyata duyarlı ürünler: İtalyan yemekleri, pizza, turta, Uzak Doğu yemekleri, portakal suyu), tüketici harcama örüntülerini ortaya çıkarma (portakal suyu ve waffle ilişkisi), ortak promosyon fırsatları.
  - Uygulama alanları: perakende (market zincirleri), telekomünikasyon, bankacılık, sigortacılık; tıpta belirti analizi (benzer belirtiler gösteren hastalıkların benzer genetik etkenlerle ilişkili olabilmesi).
  - Kârlı profiller belirlenirse promosyonlar ve iletişim bu müşterilere yöneltilebilir.
- Pazar sepeti analizinde iki strateji (ekrandan, 00:20:00)
  - Yakınlık yerleşimi (affinity positioning): kahve ve kahve makinesi yakın raflarda.
  - Çapraz satış (cross-selling): soğuk algınlığı ilaçları, kâğıt mendil, portakal suyu.
  - İlgisiz görünen ürünler de birlikte alınıyorsa birbirine yakın konumlandırılabilir.
- Walmart örneği (00:20:28)
  - Birliktelik kuralı madenciliğinin bilinen örneği: Walmart'ın analizinde bebek bezi ile bira arasında bir ilişki bulunması.
  - <!-- BELİRSİZ: Hocanın bu örnekte verdiği oran ("60% likelihood", 00:21:41) ve açıklamanın ayrıntısı altyazıda anlaşılmıyor. -->
- Kural biçimi (ekrandan, 00:25:00)
  - Öncül (antecedent) → Sonuç (consequent).
  - Örnekler: `buys(x, "computer") → buys(x, "financial management software")`; `age(x, "30..39") ∧ income(x, "42..48K") → buys(x, "car")`.
- Öğe kümesi kavramları (00:25:55)
  - Öğe kümesi (itemset): bir ya da daha fazla öğenin kümesi. $k$ öğe içerene $k$-öğe kümesi denir (örneğin {Milk, Bread, Diaper} bir 3-öğe kümesidir).
  - Destek sayısı $\sigma$: öğe kümesinin işlemlerde kaç kez geçtiği.
  - Destek $s$: öğe kümesini içeren işlemlerin oranı.
  - Sık öğe kümesi (frequent itemset): desteği minimum destek eşiğine (minsup) eşit ya da büyük olan öğe kümesi.
- Kural değerlendirme ölçütleri: destek, güven, lift (ekrandan, 00:30:00 ve 00:35:00)
  - $s(X\to Y)=\dfrac{\sigma(X\cup Y)}{|T|}$, değeri $[0,1]$ aralığındadır.
  - $c(X\to Y)=\dfrac{\sigma(X\cup Y)}{\sigma(X)}$, değeri $[0,1]$ aralığındadır; $Y$, $X$ geçtiğinde her zaman geçiyorsa 1'e eşittir.
  - $\text{lift}(X\to Y)=\dfrac{c(X\to Y)}{s(Y)}$; sağ tarafın kendi olasılığını da hesaba katar.
  - Örnek: {Milk, Diaper} → {Beer} için $s=2/5=0.4$, $c=2/3\approx 0.67$.
- Lift'in yorumu (00:35:46 - 00:42:23)
  - Lift yüksekse iyidir: öğeler kendi olasılıklarına göre beklenenden daha sık birlikte geçiyor demektir.
  - Lift $[0,1]$ aralığına sığmaz: en küçük değeri 0'dır; $P(Y)$ çok küçükse lift çok büyük olabilir, $P(Y)\to 0$ iken sonsuza gider.
  - Coca-Cola Zero ve Maserati örneği: Maserati seyrek satılır, ama Maserati alanlar hep Coca-Cola Zero alıyorsa güçlü bir ilişki vardır. Yalnız güvene bakılsaydı bu ilişki gözden kaçabilirdi; lift ilginç birliktelikleri bulmaya yardım eder.
- Minimum destek ile sık öğe kümelerini bulma (ekrandan, 00:45:00)
  - 10 işlemlik örnekte minsup %50 (5 işlem): A (8), B (7), C (6) sık; D (1) ve E (4) sık değil; AB (5) ve AC (5) sık.
- Kaba kuvvet ve aday sayısı (ekrandan, 01:05:00)
  - $d$ öğe için $2^d$ olası aday öğe kümesi vardır. Yüzlerce ya da milyonlarca ürünü olan bir market için kaba kuvvet yaklaşımı uygulanamaz.
- Apriori ilkesi (ekrandan, 01:10:00)
  - Bir öğe kümesi sıksa bütün alt kümeleri de sıktır. Tersine, bir öğe kümesi sık değilse bütün üst kümeleri de sık değildir.
  - $\forall X,Y:(X\subseteq Y)\Rightarrow s(X)\ge s(Y)$: bir öğe kümesinin desteği alt kümelerinin desteğini aşamaz. Buna desteğin anti-monoton özelliği denir.
  - Örnek: AB sık değilse ABC, ABD, ABE, ABCD, ... hiçbiri sık olamaz; bu adaylar doğrudan elenir (budama).
- Apriori örneği (01:12:08)
  - Altı öğeli, beş işlemli ekmek-süt-bebek bezi-bira örneğinde 6 tekli + 6 ikili + 1 üçlü = 13 aday incelenir; kaba kuvvette $\binom61+\binom62+\binom63=6+15+20=41$ aday gerekir.
- Dikey veri düzeni ve kesişim algoritması (ekrandan, 01:20:00 ve 01:25:00)
  - Apriori yatay düzen kullanır (her satır bir işlem). Dikey düzende her öğenin içinde geçtiği işlem kimlikleri (TID listesi) tutulur.
  - İki sıralı TID listesinin kesişimi iki işaretçiyle doğrusal zamanda ($O(m+n)$) bulunur; A ∩ C = {4, 8, 9}, destek sayısı 3.
  - Erken sonlandırma: listelerden birinin son elemanı aşıldığında aramaya devam etmeye gerek yoktur.
- ECLAT algoritması (ekrandan, 01:30:00)
  - Bir $k$-öğe kümesinin desteği, iki $(k-1)$-alt kümesinin TID listelerinin kesişimiyle bulunur: A ∧ B → AB = {1, 5, 7, 8}.
  - Üç dolaşma yaklaşımı: yukarıdan aşağı, aşağıdan yukarı, karma.
  - Avantaj: destek sayımı çok hızlıdır. Dezavantaj: ara TID listeleri belleğe sığmayacak kadar büyüyebilir.
- Maksimal ve kapalı sık öğe kümeleri (01:33:01 - 01:39:23)
  - Maksimal sık öğe kümesi: kendisi sık, hiçbir doğrudan üst kümesi sık değil (sık öğe kümelerinin sınır çizgisi). Örnekte AD, ACE ve BCDE maksimaldir; AC maksimal değildir, çünkü üst kümesi ACE sıktır.
  - Kapalı öğe kümesi: hiçbir doğrudan üst kümesi kendisiyle aynı desteğe sahip değil (ekrandan, 01:35:00).
  - Her maksimal sık öğe kümesi kapalıdır; tersi her zaman doğru değildir. Maksimal ⊆ Kapalı ⊆ Sık öğe kümeleri.

## Hocanın Özellikle Vurguladığı Kısımlar

- Lift'in neden gerekli olduğu
  - Güven, sık satılan ürünler için iyi çalışır, ama sağ tarafın olasılığı düşük olduğunda güçlü ilişkileri gözden kaçırabilir. Lift bu durumu yakalar.
- Lift'in değer aralığı
  - Destek ve güven $[0,1]$ arasındadır, lift değildir: en az 0'dır, üst sınırı yoktur.
- Apriori ilkesinin önemi
  - Sık olmayan bir öğe kümesinin bütün üst kümeleri otomatik olarak elenir; bu, aday sayısını büyük ölçüde azaltan basit ama çok önemli bir fikirdir.
- Kesişim algoritmasının karmaşıklığı
  - Aynı elemana iki kez bakılmaz: küçükse ilerlenir, eşitse alınır, büyükse diğer liste ilerletilir. Bu yüzden algoritma doğrusaldır.
- İlginç öğe kümeleri
  - İlginç örüntüler genelde maksimal ve kapalı öğe kümeleri incelenerek aranır.

## Kısa Tekrar Notları

- Pazar sepeti analizi = perakendeye uygulanmış birliktelik kuralı madenciliği.
- Kural biçimi: $X\to Y$, $X$ ve $Y$ öğe kümeleri.
- $s=\sigma(X\cup Y)/|T|$, $c=\sigma(X\cup Y)/\sigma(X)$, $\text{lift}=c/s(Y)$.
- {Milk, Diaper} → {Beer}: $s=0.4$, $c=0.67$.
- Sık öğe kümesi: $s\ge$ minsup.
- $d$ öğe → $2^d$ aday; kaba kuvvet pratik değil.
- Apriori ilkesi: sık kümenin alt kümeleri sık; sık olmayanın üst kümeleri sık değil (anti-monoton destek).
- Dikey düzen: her öğe için TID listesi; kesişim $O(m+n)$.
- ECLAT: TID listesi kesişimiyle destek; hızlı ama bellek yoğun.
- Maksimal: sık ve hiçbir doğrudan üst kümesi sık değil. Kapalı: hiçbir doğrudan üst kümesi aynı desteğe sahip değil.
- Her maksimal kapalıdır; her kapalı maksimal değildir.

## Detaylı Açıklamalar

- **Destek, güven ve lift üzerine.** Ders slayttaki beş işlemlik tabloyla ilerledi (ekrandan, 00:30:00): 1: Bread, Milk; 2: Bread, Diaper, Beer, Eggs; 3: Milk, Diaper, Beer, Coke; 4: Bread, Milk, Diaper, Beer; 5: Bread, Milk, Diaper, Coke. {Milk, Diaper, Beer} 3. ve 4. işlemde birlikte geçtiği için $\sigma=2$, destek $2/5=0.4$ olur. {Milk, Diaper} üç işlemde geçtiğinden güven $2/3\approx0.67$'dir. Güven, kuralın sol tarafı görüldüğünde sağ tarafın da görülme oranıdır; destek sayısı sıfırsa işlem sayısı ne olursa olsun destek 0, öğe kümesi bütün işlemlerde geçiyorsa destek tam 1 olur. Hoca tahtaya lift'i $\text{lift}=\dfrac{\text{conf}(X,Y)}{\sigma(Y)}$ biçiminde yazdı (ekrandan, 00:35:00). Aynı örnekte $s(\text{Beer})=3/5$ olduğundan lift $0.67/0.6\approx1.11$ çıkar (python ile kontrol edildi; bu sayı derste hesaplanmadı).
  - Ders sonrası not: Tahtada lift paydasında destek sayısı ($\sigma$) ve sağdaki eşitlikte $\dfrac{\sigma(X\cap Y)}{\sigma(X)\,\sigma(Y)}$ yazıyor. Sayılarla (count) bu oran doğru değildir; büyük olasılıkla kastedilen göreli destekler, yani $\text{lift}=\dfrac{s(X\cup Y)}{s(X)\,s(Y)}=\dfrac{|T|\,\sigma(X\cup Y)}{\sigma(X)\,\sigma(Y)}$ biçimidir. Ayrıca tahtadaki $X\cap Y$ gösterimi, "X ve Y'nin birlikte geçtiği işlemler" anlamında kullanılmıştır; öğe kümesi olarak $X\cup Y$ yazılır.
- **Lift'in aralığı.** Bir öğrenci lift'in olasılıklardan oluştuğu için 0 ile 1 arasında olacağını söyledi. Hoca, olasılığın kendisinin $[0,1]$ arasında olduğunu ama $P(Y)$ paydada bulunduğu için küçük $P(Y)$ değerlerinde lift'in çok büyüyebileceğini, en az 0 olup üstten sınırsız olduğunu açıkladı.
- **Sık öğe kümesi örneği.** 10 işlem (100: A,B,E; 200: B,D; 300: A,B,E; 400: A,C; 500: B,C; 600: A,C; 700: A,B; 800: A,B,C,E; 900: A,B,C; 1000: A,C,E) ve minsup %50 ile (ekrandan, 00:45:00) tekli kümelerden A (8), B (7), C (6) sık; D (1) ve E (4) elenir. İkililerde AB ve AC 5'er kez geçer ve eşiğe eşit oldukları için sıktır; BC 3 kez geçer. Python kontrolüne göre bu veride başka sık öğe kümesi yoktur.
- **Apriori sayımı.** Ekmek-süt örneğinde (minsup 3) tekli öğelerden Bread 4, Coke 2, Milk 4, Beer 3, Diaper 4, Eggs 1 kez geçer; Coke ve Eggs elenir. Kalan dört öğenin 6 ikilisinden 4'ü sıktır; bunlardan üretilebilen tek üçlü aday {Bread, Milk, Diaper}'dir. Toplam aday sayısı $6+6+1=13$, kaba kuvvette ise 41'dir (ekrandan, 01:15:00).
  - Ders sonrası not: Hoca üçlü aşamada "minsup'a eşit ya da büyük tek bir seçenek" kaldığını söyledi. Python kontrolüne göre bu verideki tek üçlü aday {Bread, Milk, Diaper}'in destek sayısı 2'dir, yani minsup 3'ün altındadır. Doğru ifade büyük olasılıkla "tek bir üçlü aday üretilir"dir.
- **Kesişim algoritması.** Tahtada yazılan mantık (ekrandan, 01:25:00): iki sıralı dizi için `i` ve `j` sayaçları 0'dan başlar; `A[i] == C[j]` ise eleman sonuç dizisine eklenir ve iki sayaç da artar; `A[i] > C[j]` ise `j` artar; değilse `i` artar. A = {1,4,5,6,7,8,9} ve C = {2,3,4,8,9} için sonuç {4, 8, 9}, destek sayısı 3'tür. Karmaşıklık $O(m+n)$, yani doğrusaldır. E = {1,3,6} ve B = {1,2,5,7,8,10} örneğinde B'de 7'ye gelindiğinde 7 > 6 olduğu için kalan elemanlar budanabilir.
- **ECLAT.** Apriori'deki mantık aynen geçerlidir; fark, her sık öğe kümesi için TID listesinin tutulması ve desteğin liste kesişimiyle bulunmasıdır. Sık olmayan öğe kümeleri genişletilmez.
- **Maksimal ve kapalı.** Kapalı öğe kümesi slaydında (ekrandan, 01:35:00) beş işlem vardır: 1: {A,B}, 2: {B,C,D}, 3: {A,B,C,D}, 4: {A,B,D}, 5: {A,B,C,D}. Destekler: A 4, B 5, C 3, D 4, AB 4, AC 2, AD 3, BC 3, BD 4, CD 3, ABC 2, ABD 3, ACD 2, BCD 3, ABCD 2. Python ile tanım uygulandığında kapalı kümeler B, AB, BD, ABD, BCD ve ABCD çıkar (bu liste derste okunmadı).
  - Ders sonrası not: Hoca önce maksimal olup kapalı olmayan bir küme olamayacağını söyledi (doğru), ardından "her kapalı küme maksimaldir" dedi. Doğrusu tersidir: her maksimal sık öğe kümesi kapalıdır, ama her kapalı küme maksimal değildir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
