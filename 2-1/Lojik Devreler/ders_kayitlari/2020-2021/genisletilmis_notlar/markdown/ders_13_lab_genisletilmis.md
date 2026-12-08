# Ders 13 Lab Genişletilmiş Notu: Flip-Flop ile Desen Yakalama Devresi (Moore Makinesi)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar sorusu: akan veride desen yakalama
- 2. Tasarımda istenen adımlar
- 3. Moore mu, Mealy mi?
- 4. Simülasyon ortamı ve devrenin test edilmesi
- 5. Örnek denetim: JK flip-flop ile Moore tasarımı
- 6. Diğer örnek denetimler ve Moore-Mealy farkı
- Örnek Sorular

## 1. Laboratuvar sorusu: akan veride desen yakalama

Bu oturum bir laboratuvar uygulamasıdır; yeni bir konu anlatılmaz. Soru metni PDF olarak paylaşılır ve sözlü olarak üzerinden geçilir. Ekran paylaşımı oturumun başında çalışmadığı için soru metni kayıtta ekranda görünmez; aşağıdaki tanım hocanın sözlü anlatımından kurulmuştur.

Soru bir önceki laboratuvarın sorusuna çok benzer. Öğrencinin numarasına göre parametrik olarak oluşturulan, 1 ve 0'lardan oluşan 5 bitlik bir bit dizisi (desen, pattern) yakalanacaktır. Devrenin bir bitlik tek bir girişi vardır. Bunun dışında gerektiği kadar flip-flop kullanılır. Flip-floplar bir saatle (clock) çalıştığı için her saat darbesinde girişten bir bit gelir ve desen bu tek bitlik girişte aranır.

Devrenin bir de bir bitlik çıkışı vardır; bu çıkışa örneğin bir LED bağlanabilir. Desen yakalandığında çıkış 1 olur. Ancak bit dizisi bundan sonra da akmaya devam eder. Desen bozulduğunda çıkış 0'a döner ve desen yakalanamadığı sürece çıkış 0 kalır.

Bir önceki laboratuvardan tek fark kullanılacak flip-flop tipidir. Önceki soruda numarası çift olan JK flip-flop, tek olan D flip-flop kullanıyordu; bu oturumda kural tam tersine çevrilmiştir. Önceki soruya bakarak hazırlanmış olanların bu farka dikkat etmesi istenir.

> **Ek bilgi (derste anlatılmadı):** Önceki laboratuvarda desenin beş biti numaranın bazı basamaklarının ve basamak toplamlarının 2'ye göre modundan bulunup ters sırada yan yana yazılıyordu. Bu oturumda da desenin aynı yöntemle kurulduğu büyük olasılıkla doğrudur; örnek denetimlerden birinde öğrencinin deseni "tersten" yazdığı konuşulur (02:45:49).

## 2. Tasarımda istenen adımlar

Hoca kâğıt üzerinde ve simülatörde şu adımların görülmesini ister:

- Numaraya uygun desen.
- Deseni yakalayan durum diyagramı, yani bir durum makinesi (state machine).
- Sistemin doğruluk tablosu. Bu tablo kapsamlı olmalıdır: "flip-flopların önceki durumu şu iken şu giriş geldiğinde sonraki durum ve çıktı şudur" biçiminde bütün satırları içerir.
- Doğruluk tablosuna bakarak flip-flop girişlerine verilecek değerlerin sadeleştirilmesi. Sadeleştirme istenen yöntemle yapılabilir (örneğin Karnaugh haritası), ama hangi yöntemin kullanıldığı kâğıtta belirtilmelidir.
- Deseni yakalayan devrenin gerçeklenmesi.

### 2.1 Kullanılmayan durumlar

5 bitlik bir desen için tasarımda birkaç durum kullanılmaz kalır. Hoca bu durumlar için don't care kullanılabileceğini, yani tabloya $X$ yazılabileceğini söyler. Kullanılmayan durumların sonraki durum ve çıkış değerlerinin 0 ya da 1 olmasının bir önemi yoktur; tabloda bu satırlara bir değer yazmaya gerek yoktur.

> **Ek bilgi (derste anlatılmadı):** Moore makinesiyle 5 bitlik desen için başlangıç durumu ve her doğru bitten sonra bir durum olmak üzere 6 durum gerekir. 3 flip-flop $2^3 = 8$ durum kodlayabildiği için 2 durum kullanılmaz ve sadeleştirmede don't care olarak işe yarar. Mealy makinesinde ise 5 durum yeter.

### 2.2 Desen yakalandıktan sonra ne olur?

Bir öğrenci, sohbetten "1 gelince (desen yakalanınca) devre kilitlenecek mi?" diye sorar.

**Soru:** Desen yakalanınca devre kilitlenecek mi? **Cevap:** Hayır. Desen yakalanıp 1 çıktısı üretildikten sonra devre çalışmaya devam eder; dizi bozulursa başlangıç durumuna dönülür.

Hoca bunu ilerleyen dakikalarda biraz daha açar (00:19:19 civarı). Doğru desen geldiğinde devre 1 çıktısı verir. Sonra başka bir giriş gelince ilk duruma dönebilir. İlk duruma döndükten sonra aynı desen bir daha gelirse yine yakalanmalı ve yine 1 üretilmelidir. Desen bozulduğunda başlangıç durumuna dönülür. Yani desen birden fazla kez gelirse her seferinde yakalanması beklenir. Önceki laboratuvarda bazı öğrencilerin deseni bir kez yakalayıp durum makinesini o durumda kilitlediğini, bunun istenmediğini söyler.

## 3. Moore mu, Mealy mi?

**Soru:** Tasarımı Moore makinesine göre mi yapacağız? **Cevap:** Soru metninde "desen yakalandıktan sonra gelen bitler için, ilgili desen yakalandığında bir çıktı üretilmesi gerekmektedir" ifadesi vardır. Bu ifadeden aslında Moore makinesi kullanılması gerektiğinin çıkarılması bekleniyordu. Önceki laboratuvarda bu çok yakalanamadığı için bu oturumda Moore ile yapılması gerektiği açıkça söylenir.

Hoca, önceki laboratuvarda Mealy makinesiyle yapmaya çalışanlar olduğunu, ama başarılı bir sonuç görmediklerini ekler. Mealy ile yapılıp gerçekten doğru çalışan bir tasarım gösterilirse ona da bir şey denmeyeceğini söyler. Oturumun sonunda Mealy ile yapılmış bir tasarım denetlenirken iki makine arasındaki fark çıktının görüldüğü an üzerinden gösterilir (bkz. Bölüm 6.2).

> **Ek bilgi (derste anlatılmadı):** Moore makinesinde çıktı yalnız mevcut duruma bağlıdır; desen yakalayıcıda desenin tamamlandığını gösteren ayrı bir durum vardır ve çıktı o durumda 1'dir. Mealy makinesinde çıktı mevcut durum ve girişe birlikte bağlıdır; çıktı geçiş okunun üzerine yazılır. Bu yüzden Mealy çıktısı son bit girişteyken, saat darbesi gelmeden görünür; Moore çıktısı ise son bitin işlendiği saat darbesinden sonra görünür.

## 4. Simülasyon ortamı ve devrenin test edilmesi

### 4.1 Digital programı

Hoca devrenin "Digital" programında kurulmasını tavsiye eder; başka bir program da kullanılabilir. Aynı tasarım Logisim'de de yapılabilir, ancak önceki laboratuvarda Logisim ile bu tasarımı tamamlayabilen olmadığını söyler. Digital'da devre kurulduktan sonra program bir doğruluk tablosu üretir (Analysis menüsü). Bunu flip-floplu tasarımlarda da yapar. Tablo oluşturmak denetimi kolaylaştırdığı için önerilir.

Digital bir jar dosyası olarak indirilir; bilgisayarda Java kuruluysa doğrudan çalışır. İndirme bağlantısı soru PDF'inin içinde "Digital" yazısındadır.

### 4.2 Giriş ve saat bağlantısı

Hoca girişin ayrı bir pin olacağını söyler. Giriş aslında bir bitlik bir anahtardır, ama kullanılan programlarda "switch" adıyla geçmez; önceki laboratuvarlarda giriş için kullanılan eleman kullanılır. Bunun dışında flip-flopların saat uçlarına ayrı bir saat elemanı bağlanır. Yani devrede bir saat elemanı ve giriş için kullanılan bir eleman olmak üzere iki ayrı kaynak bulunur.

### 4.3 Devre nasıl test edilir?

**Soru:** Devreyi bitirdim ama nasıl test edeceğimi bilmiyorum. **Cevap:** İki yol vardır. Birincisi "Analysis" ile devrenin doğruluk tablosunu üretmektir: tabloda "şu durumda şu giriş geldiğinde şu duruma geçiyor ve şu çıktıyı üretiyor" görülebilir. İkincisi saati elle ilerletip girişleri sırayla vermektir: desen geldiğinde çıkışın 1, gelmediğinde 0 olduğu gösterilir.

Digital'da simülasyon üst menüdeki oynat (play) düğmesiyle başlatılır. Saat elemanına bir kez tıklamak saat sinyalini değiştirir; iki kez tıklamak bir tam saat periyodunu tamamlar ve devre bir sonraki duruma geçer. Hoca bunu öğrencilere tekrar tekrar gösterir: fare ile iki tık, devrenin bir durum ilerlemesi demektir. Bir bit art arda birkaç kez gelecekse her bit için saate iki kez tıklanır; örneğin üç tane 1 girilecekse giriş 1 yapılır ve saate altı kez tıklanır (02:36:38). Simülasyon üstteki durdurma düğmesiyle durdurulup baştan başlatılabilir.

> **Ek bilgi (derste anlatılmadı):** Flip-floplar saatin bir kenarında (genelde yükselen kenarda) durum değiştirir. Saat elemanı 0'dan başladığında ilk tık sinyali 1'e çıkarır, ikinci tık 0'a indirir; böylece her iki tıkta bir etkin kenar oluşur ve devre bir durum ilerler.

## 5. Örnek denetim: JK flip-flop ile Moore tasarımı

Oturumun son bölümünde öğrenciler tasarımlarını ekran paylaşarak gösterir. İlk denetlenen tasarımda numara tek olduğu için JK flip-flop kullanılmıştır. Öğrenci kâğıttaki durum diyagramını, tabloyu ve sadeleştirmeleri ($J_2, K_2, J_1, K_1, J_0, K_0$ ve $Z$ için) gösterir, sonra simülasyonu çalıştırır.

### 5.1 Kâğıttaki tasarım

Kâğıttaki tablodan (ekrandan, 02:40:00) yakalanan desenin $10111$ olduğu anlaşılır: simülasyonda da önce 1, sonra 0, sonra üç kez 1 girilir. Durumlar $d_0 = 000$'dan $d_5 = 101$'e kadardır, $d_6$ ve $d_7$ don't care'dir. $Z$ yalnız $d_5$ durumunda 1'dir, yani tasarım Moore makinesidir.

| Durum | $Q_2Q_1Q_0$ | $X=0$ iken sonraki | $X=1$ iken sonraki | $Z$ |
|---|---|---|---|---|
| $d_0$ | 000 | 000 | 001 | 0 |
| $d_1$ | 001 | 010 | 001 | 0 |
| $d_2$ | 010 | 000 | 011 | 0 |
| $d_3$ | 011 | 010 | 100 | 0 |
| $d_4$ | 100 | 010 | 101 | 0 |
| $d_5$ | 101 | 010 | 001 | 1 |
| $d_6, d_7$ | 110, 111 | $X$ | $X$ | $X$ |

Tablodaki geçişler örtüşen yakalamaya uygundur: örneğin $d_5$'te 1 gelirse son okunan "1" desenin ilk biti sayılarak $d_1$'e, 0 gelirse son okunan "10" desenin ilk iki biti sayılarak $d_2$'ye gidilir. Bu tablo python ile simüle edildi: $10111$ girildiğinde beşinci bitten sonra $Z = 1$ olur, desen ikinci kez gelince yine $Z = 1$ olur (ara adım eklendi).

Her geçiş için JK girişleri, JK uyarma tablosundan bulunur (ara adım eklendi):

| $Q^n \to Q^{n+1}$ | $J$ | $K$ |
|---|---|---|
| $0 \to 0$ | 0 | $X$ |
| $0 \to 1$ | 1 | $X$ |
| $1 \to 0$ | $X$ | 1 |
| $1 \to 1$ | $X$ | 0 |

Örneğin $d_1$'de $X=0$ ile $001 \to 010$ geçişinde $Q_2$: $0\to0$ ($J_2=0, K_2=X$), $Q_1$: $0\to1$ ($J_1=1, K_1=X$), $Q_0$: $1\to0$ ($J_0=X, K_0=1$) olur. Kâğıttaki tablonun ilgili satırı da bu değerleri gösterir (ekrandan, 02:40:00).

### 5.2 Simülasyon ve hatanın bulunması

Hoca önce simülasyonda deseni girdirir: giriş 1 yapılır, saate iki tık; giriş 0 yapılır, iki tık; giriş 1 yapılır, altı tık (üç tane 1). İlk denemede desen yanlış girildiği için hoca simülasyonu durdurup baştan başlattırır.

Ardından programın ürettiği doğruluk tablosu (ekrandan, 02:35:00) ile kâğıttaki tablo karşılaştırılır. Hoca $d_4$ durumunun satırlarına bakar. Kâğıtta $100$ durumunda $X = 1$ gelince $101$'e ($d_5$) geçilir. Programdaki tabloda ise $100$ durumunda 1 gelince devre yine $100$'de kalır, 0 gelince $010$'a gider. Yani simülasyondaki devrede $d_4 \to d_5$ geçişi kurulmamıştır; kâğıttaki tasarım ile devre bu satırda uyuşmaz. Hoca, $Z$'nin doğru gösterildiğini, sorunun yalnız bu geçişte olduğunu ve öğrencinin bu hatanın farkında olması gerektiğini söyler.

<!-- BELİRSİZ: Kâğıttaki tabloda d4, X=1 satırındaki J0 değeri karede 0 gibi okunuyor, yanında bir düzeltme izi var. -->

> **Ders sonrası not:** $100 \to 101$ geçişinde $Q_0$ $0 \to 1$ olduğundan $J_0 = 1$ olmalıdır. Kâğıttaki tabloda bu satırda $J_0$ büyük olasılıkla 0 yazılmıştır; $J_0 = 0$ ile $Q_2$ ($K_2=0$) 1'de, $Q_1$ ($J_1=0$) 0'da, $Q_0$ 0'da kalır ve devre $100$'de kalır. Programdaki tablonun $100$'de kalması bu hatayla uyumludur.

## 6. Diğer örnek denetimler ve Moore-Mealy farkı

### 6.1 $01000$ deseni

İkinci denetlenen tasarımda öğrenci Mealy makinesi yapmıştır. Desen $01000$'dır. Hoca simülasyonda 0, 1, 0, 0 girişlerini izler ve son 0 ile başa dönülürken $Z$'nin 1 olduğunu görür; tablonun da bunu doğruladığını söyler.

Üçüncü bir öğrencinin deseni de $01000$'dır. Bu tasarımda saat zamanlı olarak verilmez, saate elle tıklanır. Sırayla 0 verilince 1. duruma, 1 verilince 2. duruma, 0 verilince 3. duruma, 0 verilince 4. duruma, son 0 verilince 5. duruma geçilir ve LED yanar. Çıktının yeni duruma geçince görülmesi, bu tasarımın büyük olasılıkla Moore yapısında olduğunu gösterir.

### 6.2 $00101$ deseni ve Moore-Mealy farkı

Son denetlenen tasarımda D flip-flop kullanılmıştır. Desen sözlü olarak $10100$ diye okunur; öğrenci deseni tersten yazdığını, devrenin $00101$'i yakaladığını söyler. Programın ürettiği tablo (ekrandan, 02:45:00):

| $Q_2Q_1Q_0$ | $X$ | $Q_2Q_1Q_0$ sonraki | $Z$ |
|---|---|---|---|
| 000 | 0 | 001 | 0 |
| 000 | 1 | 000 | 0 |
| 001 | 0 | 010 | 0 |
| 001 | 1 | 000 | 0 |
| 010 | 0 | 010 | 0 |
| 010 | 1 | 011 | 0 |
| 011 | 0 | 100 | 0 |
| 011 | 1 | 000 | 0 |
| 100 | 0 | 001 | 0 |
| 100 | 1 | 000 | 1 |
| 101–111 | $X$ | $X$ | $X$ |

Hoca tabloyu satır satır izler. $000$ durumunda 1 gelince yine $000$'da kalınır; ilk beklenen bit 0 olduğu için bu doğrudur. $000$'da 0 gelince bir sonraki duruma ($001$) geçilir. Bir daha 0 gelince $010$'a geçilir. Burada artık 1 beklenir; 1 gelince $011$'e geçilir. Sonra 0 beklenir; 0 gelince $100$'e geçilir. Tablonun en alttaki iki kullanılan satırı son biti işler: $100$'de 1 gelince $000$'a dönülür ve $Z = 1$ üretilir.

D flip-flopta sonraki durum doğrudan D girişine verilir ($D = Q^{n+1}$), bu yüzden tablonun sonraki durum sütunları aynı zamanda $D_2, D_1, D_0$ değerleridir. Tabloda $Z$ yalnız $Q_2 = 1$ ve $X = 1$ iken 1'dir; don't care satırlarıyla $Z = Q_2 X$ olur. Bu ifade ve tablonun $00101$ dizisinde son bitte $Z=1$ verdiği python ile doğrulandı (ara adım eklendi).

Simülasyonda iki 0 girilir (her biri için saate iki tık), sonra giriş 1 yapılıp saate tıklanır, sonra 0, sonra 1. Hoca bu sırada iki makinenin farkını açıklar: Moore makinesi yapılsaydı 1 çıktısı son saat darbesinden sonra görülecekti. Mealy makinesinde son durumda ($d_4$) giriş 1 olduğu anda çıktı 1 olur; devre $d_4$'ten $d_0$'a geçmeden önce, yani son tıklamadan önce çıktı görülür.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:02:01): Öğrenci numarasından üretilen 5 bitlik bir 0-1 desenini, her saat darbesinde bir bit gelen tek bitlik bir girişte yakalayan bir devre tasarlayın. Desen yakalanınca çıkış 1, aksi halde 0 olsun; desen bozulunca başa dönülsün ve desen tekrar gelirse yine yakalansın. Durum diyagramını (Moore), doğruluk tablosunu, flip-flop girişlerinin sadeleştirilmiş ifadelerini verin ve devreyi gerçekleyin.

> **Çözüm (ekrandan, 02:40:00; desen $10111$, JK flip-flop):** Durumlar ve geçişler Bölüm 5.1'deki tablodadır. 6 durum 3 flip-flopla kodlanır, $110$ ve $111$ don't care'dir; $Z$ yalnız $101$ durumunda 1'dir. Her geçişin $J$ ve $K$ değerleri JK uyarma tablosundan bulunur ve Karnaugh haritasıyla sadeleştirilir. Tablonun doğru deseni yakaladığı python ile simüle edilerek doğrulandı.

**Soru 2** (ekrandan, 02:45:00): Yukarıdaki tabloyla verilen D flip-floplu devre hangi deseni yakalar, çıktı hangi anda görülür?

> **Çözüm (derste verildi):** Tablo satır satır izlenince $000 \xrightarrow{0} 001 \xrightarrow{0} 010 \xrightarrow{1} 011 \xrightarrow{0} 100 \xrightarrow{1} 000$ yolu bulunur, yani desen $00101$'dir. $Z$ son geçişte, $100$ durumunda $X=1$ iken 1'dir; çıktı girişe bağlı olduğu için makine Mealy'dir ve 1 çıktısı son saat darbesinden önce görülür. Tablodan $Z = Q_2 X$ bulunur (derste verilmedi, python ile doğrulandı).

## Dersin Toparlaması

Bu laboratuvar oturumunda sıralı devre tasarımının bütün adımları bir desen yakalayıcı üzerinde uygulanır: desenin belirlenmesi, durum diyagramı, kapsamlı doğruluk tablosu, flip-flop girişlerinin uyarma tablosuyla bulunup sadeleştirilmesi ve devrenin simülatörde kurulması. Önemli noktalar devrenin desen yakalandıktan sonra kilitlenmemesi, kullanılmayan durumların don't care olarak kullanılması ve sorunun Moore makinesiyle çözülmesidir.

Öğrenci tasarımlarının denetimi iki pratik ders verir. Birincisi, kâğıttaki tablo ile simülatörün ürettiği tablo satır satır karşılaştırılmalıdır; tek bir yanlış flip-flop girişi bir geçişi bozar. İkincisi, Moore ve Mealy makineleri çıktıyı farklı anlarda verir: Moore çıktısı son bit işlendikten sonraki durumda, Mealy çıktısı ise son bit girişteyken, saat darbesinden önce görülür.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
