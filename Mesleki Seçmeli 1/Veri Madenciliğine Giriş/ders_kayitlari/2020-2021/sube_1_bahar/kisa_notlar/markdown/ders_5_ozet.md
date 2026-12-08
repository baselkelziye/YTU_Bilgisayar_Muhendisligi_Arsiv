# Ders 5 Çalışma Özeti: Karar Ağaçları, Bilgi Kazancı ve Aşırı Öğrenme

## Genel Konular

- Sınıflama modeli kurmanın genel yaklaşımı
  - Sınıf etiketi bilinen eğitim kümesi (training set) bir öğrenme algoritmasına verilir ve bir model kurulur (induction).
  - Model, sınıf etiketi "?" olarak gösterilen test kümesine uygulanır (deduction). Test kümesinin gerçek etiketleri aslında bilinir; modelin cevabı bu etiketlerle karşılaştırılarak ne kadar doğru sınıfladığı ölçülür.
  - Ekrandaki örnekte 10 örnekli, 3 öz nitelikli (Attrib1-3) bir eğitim kümesi ve 11-15 numaralı 5 örnekli bir test kümesi vardır (ekrandan, 00:20:00).
- Karar ağacının yapısı
  - Akış diyagramına benzeyen ağaç yapısıdır (flow-chart like tree).
  - İç düğümler (internal node) bir öz nitelik üzerinde test yapar; dallar testin sonuçlarıdır; yaprak (leaf / terminal) düğümler sınıf etiketini verir.
  - En tepedeki düğüm kök düğümdür (root node). Köke sınıfları en iyi ayırt eden öz nitelik konur.
- Kredi kartı promosyonu veri setinde kısmi ağaçlar (ekrandan, 00:25:00 ve 00:30:00)
  - Çıktı değişkeni: hayat sigortası promosyonu (Life Insurance Promotion). Girdiler: gelir aralığı, kredi kartı sigortası, cinsiyet, yaş.
  - Kök = gelir aralığı: 20-30K → 2 Yes / 2 No, 30-40K → 4 Yes / 1 No, 40-50K → 1 Yes / 3 No, 50-60K → 2 Yes.
  - Kök = kredi kartı sigortası: No → 6 Yes / 6 No, Yes → 3 Yes / 0 No.
  - Kök = yaş (nümerik): değerler 19-55 arasında; bir bölme değeri (split point) seçilir, örneğin 43 alınırsa $\le 43$ sola, $> 43$ sağa gider.
  - Bu ağaçlar yalnız tek seviyelidir (partial decision tree); öz nitelik sırayla denenmiştir, hesap yapılmamıştır.
- Karar ağacı algoritmasının tarihi
  - 1970'lerin sonunda Ross Quinlan ID3 (Iterative Dichotomiser) algoritmasını geliştirdi; sonra C4.5 olarak genişletildi (ekrandan, 00:35:00).
  - Karar ağaçları temel öğrenici (base learner) sayılır; yeni algoritmalar onunla karşılaştırılır.
  - Random forest: çok sayıda ağaç, her biri rastgele seçilen öz niteliklerle kurulur; nihai karar çoğunluk oyuyla verilir.
- Öz nitelik türüne göre dallanma
  - Ayrık (discrete) değerli: her değer için bir dal (ör. renk, gelir düzeyi low/medium/high).
  - Sürekli (continuous) değerli: iki dal; $A \le$ bölme noktası sola, $A >$ bölme noktası sağa (ör. gelir $\le 42K$ / $> 42K$).
  - Ayrık ve ikili (binary): yalnız evet/hayır dalı (ör. "renk $\in$ {kırmızı, yeşil} mi?").
- Karar ağacı kurma algoritması (ekrandan, 00:40:00)
  - 1: $T$ eğitim örnekleri kümesi olsun.
  - 2: $T$'deki örnekleri en iyi ayırt eden öz niteliği seç.
  - 3: Bu öz nitelikle bir düğüm oluştur; her değeri için bir dal aç ve örnekleri alt kümelere ayır.
  - 4: Her alt küme için: alt küme saf ise ya da kullanılacak öz nitelik kalmadıysa yaprağa sınıf ver; değilse $T$ = alt küme alıp 2. adıma dön.
- Entropi ve bilgi kazancı (ekrandan, 00:45:00 ve 00:50:00)
  - İki sınıf için: $Entropy(S) = -(p_+ \log_2 p_+ + p_- \log_2 p_-)$. Entropi, bir örnek kümesinin saf olmama (impurity) ölçüsüdür.
  - $p_i = |C_{i,D}| / |D|$; $Info(D) = -\sum_{i=1}^{m} p_i \log_2(p_i)$, $m$ sınıf sayısı.
  - $A$ öz niteliği $D$'yi $v$ parçaya ayırırsa: $Info_A(D) = \sum_{j=1}^{v} \frac{|D_j|}{|D|} \times I(D_j)$.
  - $Gain(A) = Info(D) - Info_A(D)$; kazancı en yüksek öz nitelik seçilir.
- Bilgisayar alma (buys_computer) örneği (ekrandan, 01:10:00 ve 01:20:00)
  - 14 örnek, 9 yes, 5 no. $Info(D) = I(9,5) = 0.940$.
  - Yaş: $\le 30$ → (2,3), 31-40 → (4,0), $> 40$ → (3,2). $Info_{age}(D) = \frac{5}{14}I(2,3) + \frac{4}{14}I(4,0) + \frac{5}{14}I(3,2) = 0.694$, $Gain(age) = 0.246$.
  - Gelir: high (2,2), medium (4,2), low (3,1); $Gain(income) = 0.029$ (tahtada, ekrandan, 01:30:00).
  - $Gain(student) = 0.151$, $Gain(credit\_rating) = 0.048$. En yüksek kazanç yaşta olduğu için kök = yaş.
  - Tam ağaç: 31-40 → yes (4 örnek); $\le 30$ → student (no → no, 3 örnek; yes → yes, 2 örnek); $> 40$ → credit_rating (fair → yes, 3 örnek; excellent → no, 2 örnek).
- Dört sınıflı hafta sonu örneği (ekrandan, 01:50:00 - 02:00:00)
  - 10 hafta sonu; öz nitelikler hava (weather), ebeveyn (parents), para (money); karar: sinema, tenis, evde kalma, alışveriş.
  - Sınıf dağılımı 6/2/1/1 → $H(T) = 1.571$.
  - Hava: sunny (1 sinema, 2 tenis), windy (3 sinema, 1 alışveriş), rainy (2 sinema, 1 evde) → $Gain(T, weather) = 0.70$.
- Nümerik öz nitelik için bölme noktası (ekrandan, 02:15:00)
  - A2 değerleri sıralanır, karşılarına sınıflar yazılır; her olası kesme değeri için bilgi kazancı hesaplanır, en yüksek olan seçilir.
  - $A2 \le 80$: 7 Class1, 2 Class2; $A2 > 80$: 2 Class1, 3 Class2; kazanç yaklaşık 0.103.
  - $Gain(A1) = 0.246$, $Gain(A3) = 0.048$ olduğu için kök = A1.
- Aşırı öğrenme (model overfitting)
  - Sentetik veri: 5200 "+" (5000'i (10,10) merkezli Gauss, 200'ü gürültü), 5200 "o" (düzgün dağılım); %10 eğitim, %90 test (ekrandan, 02:25:00).
  - Düğüm sayısı arttıkça eğitim hatası düşer; 4 düğümlü ağaçta eğitim hatası yaklaşık 0.1'dir, sonra çok yavaş azalır (ekrandan, 02:30:00).
  - 50 düğümlü ağaç gürültü noktalarını da ayırmaya çalışır: veriyi ezberler. Eğitim hatası küçük, test hatası büyük olur.
  - Yetersiz öğrenme (underfitting): model gerekenden basit kalır.
  - Eğitim verisi az (under-representative) ise düğüm arttıkça test hatası artar; eğitim verisi iki katına çıkarılınca iki hata arasındaki fark kapanır (ekrandan, 02:35:00).
- Genelleştirme hatası ve doğrulama kümesi
  - Eğitim kümesi ikiye bölünür: eğitim ve doğrulama (validation). Doğrulama kümesi, örneğin ağacın düğüm sayısını seçmek için kullanılır; test kümesine bakarak parametre seçilmez.
  - Kötümser hata tahmini: $err_{gen}(T) = err(T) + \Omega \times \frac{k}{N_{train}}$; $k$ yaprak sayısı, $N_{train}$ eğitim örneği sayısı, $\Omega$ yaprak eklemenin göreli maliyeti (ekrandan, 02:45:00).
  - Örnek: $T_L$: hata 4/24, 7 yaprak → $err_{gen} = 0.458$; $T_R$: hata 6/24, 4 yaprak → $err_{gen} = 0.417$ ($\Omega = 1$). Daha basit $T_R$ tercih edilir (ekrandan, 02:50:00).
- Çapraz doğrulama (cross-validation)
  - 3 katlı örnek: 75 örnek 25'erlik üç parçaya bölünür; her turda bir parça test, iki parça eğitim olur; başarı ölçülerinin ortalaması alınır (ekrandan, 02:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kök düğüm seçimi
  - Ağacın en önemli kararı, köke hangi öz niteliğin konacağıdır; bu karar sezgiyle değil, bilgi kazancı hesabıyla verilir.
- Sürekli öz nitelikte dal kuralı
  - Bölme noktasına eşit ve küçük olanlar her zaman sol dala, büyük olanlar sağ dala konur; hoca bunu standart bir kural olarak vurguladı.
- Pozitif sınıfın seçimi
  - Pozitif sınıf, bulmaya odaklanılan sınıftır (bilgisayar alanlar, müşteri kaybı analizinde ayrılacak müşteriler). Çalışmaya başlarken buna dikkat edilmelidir.
- $I(p, n)$ kısaltması ve sağlama
  - Sınıf dağılımını $I(9,5)$ gibi yazmak hesabı kolaylaştırır. $I(2,3) = I(3,2)$, eşit dağılımda $I(2,2) = 1$, saf kümede entropi 0'dır.
  - $m$ sınıflı veride entropi en fazla $\log_2 m$ olur (4 sınıfta 2 bit). Sonuç bu sınırı aşıyorsa hesapta hata vardır.
- Aşırı öğrenme
  - Eğitim hatasının düşmesi test başarısının da iyi olacağını göstermez. Çok karmaşık ağaç gürültüyü öğrenir.
  - Çözüm: eğitim verisini artırmak; mümkün değilse ağacın karmaşıklığını düşürmek (daha az düğümde durmak).

## Kısa Tekrar Notları

- Karar ağacı denetimli bir sınıflama modelidir: iç düğüm = test, dal = test sonucu, yaprak = sınıf.
- $Info(D) = -\sum p_i \log_2 p_i$; $Info_A(D) = \sum \frac{|D_j|}{|D|} I(D_j)$; $Gain(A) = Info(D) - Info_A(D)$.
- Saf kümede entropi 0, iki sınıf eşitse 1, $m$ sınıf eşitse $\log_2 m$.
- Hesap makinesinde $\log_2 a = \log_{10} a / \log_{10} 2$.
- buys_computer: $Info(D) = 0.940$; kazançlar age 0.246, student 0.151, credit_rating 0.048, income 0.029 → kök yaş.
- Alt kümede ayrım bitmezse o alt küme için kazançlar yeniden hesaplanır; önceki sıralama kullanılmaz.
- Nümerik öz nitelikte bütün aday kesme noktaları denenir, kazancı en yüksek olan seçilir.
- Aşırı öğrenme: eğitim hatası düşer, test hatası artar; neden gereğinden karmaşık model ve az eğitim verisi.
- $err_{gen}(T) = err(T) + \Omega \cdot k / N_{train}$; karmaşıklık cezası basit ağacı öne çıkarabilir.
- Doğrulama kümesi parametre (ör. düğüm sayısı) seçimi içindir; test kümesi yalnız son değerlendirme içindir.
- $k$ katlı çapraz doğrulamada her örnek bir kez test kümesine girer.

## Detaylı Açıklamalar

- **Ağacın kökü neden önemli?** Kredi kartı promosyonu verisinde köke rastgele öz nitelik konduğunda dalların çoğu karışık kalır. Gelir aralığında yalnız 50-60K dalı saftır (2 Yes); 20-30K dalı eşit (2/2) olduğu için etiket verilemez, 30-40K dalına çoğunluk etiketi "Yes", 40-50K dalına "No" verilir. Kredi kartı sigortasında "Yes" dalı saf (3 Yes) ama yalnız 3 örnek taşır; "No" dalı 6/6 ile hiç ayırt edici değildir. Bu deneme, köke hangi öz niteliğin konacağına matematiksel bir ölçüyle karar verme ihtiyacını gösterir.
- **Bilgi kazancının mantığı.** $Info(D)$ bölmeden önceki karışıklığı, $Info_A(D)$ ise $A$ ile bölündükten sonra dalların ağırlıklı ortalama karışıklığını ölçer. Dallar ne kadar saf olursa $Info_A(D)$ o kadar küçük, kazanç o kadar büyük olur. Bu yüzden kazancı en büyük öz nitelik en ayırt edici olandır.
- **buys_computer adım adım.** 14 örnekte 9 yes, 5 no vardır: $I(9,5) = -\frac{9}{14}\log_2\frac{9}{14} - \frac{5}{14}\log_2\frac{5}{14} = 0.940$. Yaş için $I(2,3) = I(3,2) = 0.971$, $I(4,0) = 0$; $Info_{age} = \frac{10}{14} \cdot 0.971 = 0.694$, kazanç $0.940 - 0.694 = 0.246$. Gelir için $I(2,2) = 1$, $I(4,2) = 0.918$, $I(3,1) = 0.811$; $Info_{income} = 0.911$, kazanç 0.029. Kök yaş olduktan sonra her dalın alt kümesi yazılır. 31-40 dalı saf olduğu için yaprak olur. $\le 30$ dalında student, $> 40$ dalında credit_rating sınıfları tam ayırır; ağaç eğitim verisini hatasız sınıflar.
- **Alt seviyede ne yapılır?** Bir öğrenci, alt kümede ayrım olmasaydı kökteki kazanç sıralamasının mı kullanılacağını sordu. Hoca, her alt küme için entropi ve kazancın yeniden hesaplanması gerektiğini, çünkü koşulların değiştiğini söyledi.
- **Çok sınıflı entropi.** Hafta sonu örneğinde dört sınıf olduğu için toplam $i = 1..4$ üzerinden alınır: $H(T) = -(0.6\log_2 0.6 + 0.2\log_2 0.2 + 2 \cdot 0.1\log_2 0.1) = 1.571$. Bu değer 4 sınıfın en büyük entropisi olan 2'yi aşmadığı için hesabın makul olduğu görülür. Hava için dal entropileri sunny 0.918, windy 0.811, rainy 0.918; ağırlıklı toplam 0.875, kazanç yaklaşık 0.70'tir.
- **Nümerik öz nitelik.** A2 değerleri küçükten büyüğe sıralanır (65, 70, 70, 70, 75, 78, 80, 80, 80, 85, 90, 90, 95, 96). Gözle bakıldığında 80'de kesmek solda Class1, sağda Class2 çoğunluğu verir. Algoritma bunu gözle değil, her aday değer için kazanç hesaplayarak yapar; en yüksek kazanç 80'de çıkar (yaklaşık 0.10). A2'nin kazancı A1'inkinden (0.246) küçük olduğu için kök A1 olur.
- **Aşırı öğrenme ve genelleştirme.** Sentetik veride "+" sınıfının ortadaki yoğun bölgesi 4 düğümlü bir ağaçla iyi ayrılır ($x_1 < 6.46$ → o; $x_1 \ge 13.11$ → o; arada $x_2 < 7.04$ → o, $7.04 \le x_2 < 14.31$ → +, üstü o). Daha fazla düğüm, yalnız dağınık gürültü noktalarını ayırmaya yarar ve modeli veriye "uydurur". Eğitim verisi yalnız %10 olduğu için veri dağılımı iyi temsil edilmez; eğitim verisi iki katına çıkınca test hatası eğitim hatasına yakın kalır. Genelleştirme hatası formülü bu karmaşıklığı yaprak sayısıyla cezalandırır: daha çok hata yapan ama daha az yapraklı $T_R$ (0.417), $T_L$'den (0.458) daha iyi bulunur. $T_L$'de iki test düğümünün iki dalına da aynı etiket verildiğine dikkat çekildi; bu düğümler gereksizdir.
- **Ders sonrası notlar.**
  - Hoca kredi kartı sigortası "No" dalı için "6 evet, 3 hayır" dedi; ekrandaki ağaçta ve tabloda doğrusu 6 Yes, 6 No'dur.
  - Hoca saf dal için "bu fark minimum çıkar" dedi, hemen ardından "kazanç yüksek çıkar" dedi. Doğrusu: saf dalların entropisi 0 olduğundan $Info_A(D)$ küçülür, $Info(D) - Info_A(D)$ farkı yani kazanç büyür.
  - Çapraz doğrulama örneğinde hoca "yüzde 25'le test ediyoruz" dedi; test parçası 25 örnektir, yani verinin üçte biri (yaklaşık %33).
  - Nümerik örnekte A2 = 80 kesmesi için python ile hesaplanan kazanç 0.102'dir; hocanın verdiği 0.103 yuvarlama farkıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
