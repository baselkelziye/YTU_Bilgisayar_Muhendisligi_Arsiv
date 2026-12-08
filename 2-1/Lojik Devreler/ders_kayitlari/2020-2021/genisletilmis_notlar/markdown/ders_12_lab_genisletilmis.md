# Ders 12 Lab Genişletilmiş Notu: Flip-Flop ile Desen Yakalama Devresi

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar sorusunun tanımı
- 2. Desenin numaradan türetilmesi
- 3. Flip-flop tipinin seçimi
- 4. Tasarımda istenen adımlar
- 5. Kullanılmayan durumlar
- Örnek Sorular

## 1. Laboratuvar sorusunun tanımı

Bu oturum dönemin son laboratuvar uygulamasıdır. Hoca yeni bir konu anlatmaz; ekranda laboratuvar sorusunu gösterir ve üzerinden geçer. Soru önceki laboratuvarlardan daha uzundur, çünkü sıralı devre tasarımının bütün adımlarını bir arada ister.

Sorunun metni şöyledir (ekrandan, 00:05:00): flip-flop kullanarak 1 bitlik akan veride desen (pattern) yakalama devresi gerçeklenecektir. Devreye her saat darbesinde tek bir bit girer; giriş sürekli bir 0-1 dizisidir. Devre yalnız ilgili desen yakalandığında 1 çıktısı üretmelidir. Desen yakalandıktan sonra gelen bitler için desen bozulursa çıktı tekrar 0 olmalı, desen yeniden yakalandığında devre tekrar 1 çıktısı üretmelidir. Yakalanacak desen ve kullanılacak flip-flop tipi her öğrencinin numarasına göre belirlenir.

Hoca, çıktının nasıl üretileceğini şöyle açıklar: desen yakalandığında, yani desenin tamamlandığı duruma geçildiğinde devre 1 çıktısı üretir, diğer durumlarda 0 üretir. Diyagramın Mealy mi Moore mu olacağını bu tanımdan öğrencilerin kestirebileceğini söyler. Çıktının "duruma geçildiğinde o durumda" üretilmesi, çıktının yalnız duruma bağlı olduğu Moore yapısına karşılık gelir.

> **Ek bilgi (derste anlatılmadı):** Moore makinesinde çıktı yalnız mevcut duruma bağlıdır ve durumun içine yazılır; Mealy makinesinde çıktı mevcut durum ile girişe birlikte bağlıdır ve geçiş oklarının üzerine yazılır. Aynı desen yakalayıcı Moore ile tasarlanınca genelde bir durum fazla olur (desenin tamamlandığını gösteren ayrı bir durum gerekir).

## 2. Desenin numaradan türetilmesi

Desen 5 bitliktir ve 0 ile 1'lerden oluşur. Önceki laboratuvarlarda olduğu gibi öğrenci numarası kullanılarak bulunur. Ekrandaki örnek numara yerine burada uydurma bir örnek numara (10001098) kullanılmıştır (ekrandan, 00:05:00). Beş değer sırayla şöyle hesaplanır:

- Numaranın birler basamağının 2'ye göre modu: $8 \bmod 2 = 0$.
- Numaranın onlar basamağının 2'ye göre modu: $9 \bmod 2 = 1$.
- Numaranın yüzler basamağının 2'ye göre modu: $0 \bmod 2 = 0$.
- Numaranın sağ 4 basamağındaki rakamların toplamının 2'ye göre modu: $(1+0+9+8) \bmod 2 = 18 \bmod 2 = 0$.
- Numaranın sol 4 basamağındaki rakamların toplamının 2'ye göre modu: $(1+0+0+0) \bmod 2 = 1 \bmod 2 = 1$.

Bulunan sayılar, son bulunandan ilk bulunana olacak şekilde yan yana yazılır. Bulunma sırası $0, 1, 0, 0, 1$ olduğundan ters sırada yazılınca desen $10010$ olur. Karede bu sonuç satırı ekranın altında kesik kaldığı için sonuç metindeki kurala göre kuruldu ve python ile doğrulandı (ara adım eklendi).

## 3. Flip-flop tipinin seçimi

Kullanılabilecek iki flip-flop tipi vardır: D flip-flop ve JK flip-flop. Hangisinin kullanılacağı numaranın son hanesine göre belirlenir (ekrandan, 00:10:00):

| Numaranın son hanesinin 2'ye göre modu | Kullanılacak FF tipi |
|---|---|
| 0 | JK |
| 1 | D |

Yani son hane çiftse JK, tekse D flip-flop kullanılır. Örnekteki numaranın son hanesi 8 olduğundan bu öğrenci JK flip-flop kullanır.

## 4. Tasarımda istenen adımlar

Ekranda "Çalışma kapsamında öğrenciden istenenler" başlığıyla şu adımlar sıralanır (ekrandan, 00:10:00), hoca da bunları tek tek açıklar:

- Numaraya uygun desen.
- Deseni yakalayan durum diyagramı.
- Sistemin doğruluk tablosu. Flip-flopların mevcut durumu ile girişin farklı kombinasyonları için flip-flopların bir sonraki durumu, flip-flopların alması gereken girişler ve devrenin çıktı değeri kapsamlı bir tabloda verilir.
- Flip-flop girişlerinin sadeleştirilmesi. Sadeleştirme cebirsel olarak (lojik cebriyle) ya da Karnaugh haritalarıyla yapılabilir; nasıl yapıldığı açıkça gösterilmelidir.
- Deseni yakalayan devrenin, numaraya uygun tipteki flip-floplardan gerekli sayıda ve gerekli kapılarla gerçeklenmesi.

### 4.1 Doğruluk tablosu

Hoca, tabloyu kurarken devrenin tek bir girişi olduğunu vurgular, çünkü girişe sürekli 0 ya da 1 gelir. Tablonun her satırında flip-flopların mevcut durumu ve giriş bitine göre flip-flopların bir sonraki değerinin ne olacağı ve devrenin çıktısının ne olacağı yazılır. Bu yüzden tablo "kapsamlı, büyükçe" bir tablodur. JK flip-flop kullanan öğrenci her flip-flop için J ve K sütunlarını, D flip-flop kullanan öğrenci D sütunlarını ekler.

> **Ek bilgi (derste anlatılmadı):** JK flip-flop uyarma tablosu: $Q \to Q^+$ geçişi $0\to0$ için $J=0, K=X$; $0\to1$ için $J=1, K=X$; $1\to0$ için $J=X, K=1$; $1\to1$ için $J=X, K=0$. D flip-flopta $D = Q^+$ olur.

### 4.2 Sadeleştirme ve gerçekleme

Flip-flop girişleri devreye kapılarla bağlanacağı için önce sadeleştirilir. Sadeleştirilmiş devre bir simülasyon programında kurulur. Önceki haftalarda olduğu gibi devrenin doğruluk tablosu kullanılan programdan da çıkarılmalı ve elle çıkarılan tabloyla uyumlu olmalıdır. Ekranda önerilen programlar Logisim ve onun daha gelişmiş sürümü olan Digital'dir; ikisinde de devreden doğruluk tablosu üretme özelliği vardır. Başka bir lojik tasarım programı da kullanılabilir.

## 5. Kullanılmayan durumlar

Laboratuvar sırasında bir öğrencinin sorusu üzerine hoca kullanılmayan durumları açıklar.

**Soru:** 3 flip-flop kullanmak gerekiyor ama 5 durum var; boş kalan mintermlere ne yapmak gerekir?

**Cevap:** Boş kalan yerlerin değerinin bir önemi yoktur; bunlar önemsiz (X) olarak kabul edilebilir. 3 flip-flop kullanılınca illa 8 durum olması gerekmez, 5 ya da 6 durum olabilir. 2 flip-flop kullanılınca da 4 durum olması gerekmez, 3 durum olabilir. Kullanılmayan durumlar için bir şey yapmaya gerek yoktur; tabloda X ile gösterilir, 0 ya da 1 olmalarının önemi yoktur.

> **Ek bilgi (derste anlatılmadı):** Karnaugh haritasında X ile işaretli hücreler, daha büyük gruplar oluşturmaya yarıyorsa 1, yaramıyorsa 0 kabul edilir. Bu, sadeleştirilmiş ifadeyi kısaltır.

## Örnek Sorular

### Soru 1: Laboratuvar sorusu (ekrandan, 00:05:00 ve 00:10:00)

Flip-flop kullanarak 1 bitlik akan veride 5 bitlik desen yakalayan bir devre tasarlayın. Devre yalnız desen yakalandığında 1 çıktısı üretsin; desen bozulunca çıktı 0 olsun, desen yeniden yakalanınca tekrar 1 olsun. Desen numaradan Bölüm 2'deki kurala göre, flip-flop tipi Bölüm 3'teki tabloya göre belirlenir. Durum diyagramını, doğruluk tablosunu, sadeleştirilmiş flip-flop giriş ifadelerini ve devreyi verin. Ekrandaki örnek numara için (19011098) desen $10010$, flip-flop tipi JK'dır.

> **Çözüm (derste verilmedi):** Örnek numara için çözüm ajan tarafından kuruldu ve python ile doğrulandı. Çıktı durumda üretildiği için Moore yapısı kullanıldı; desen bozulunca devre, gelen son bitlerin desenin başıyla en uzun örtüşen durumuna döner (örtüşmeli yakalama).
>
> Durumlar: $S_0$ (desenden bir şey yok), $S_1$ ("1"), $S_2$ ("10"), $S_3$ ("100"), $S_4$ ("1001"), $S_5$ ("10010", çıktı 1). 6 durum olduğu için 3 flip-flop ($A, B, C$) gerekir; kodlama $S_0=000, \dots, S_5=101$; $110$ ve $111$ kullanılmaz (X).

Durum tablosu ($X$ giriş biti, $Z$ çıktı):

| Mevcut ($ABC$) | $X=0$ sonraki | $X=1$ sonraki | $Z$ |
|---|---|---|---|
| $S_0$ = 000 | $S_0$ = 000 | $S_1$ = 001 | 0 |
| $S_1$ = 001 | $S_2$ = 010 | $S_1$ = 001 | 0 |
| $S_2$ = 010 | $S_3$ = 011 | $S_1$ = 001 | 0 |
| $S_3$ = 011 | $S_0$ = 000 | $S_4$ = 100 | 0 |
| $S_4$ = 100 | $S_5$ = 101 | $S_1$ = 001 | 0 |
| $S_5$ = 101 | $S_3$ = 011 | $S_1$ = 001 | 1 |

Geçişlerin gerekçesi: örneğin $S_3$ ("100") durumunda 0 gelirse "1000" oluşur; bunun hiçbir soneki desenin başıyla örtüşmez, devre $S_0$'a döner. $S_5$ ("10010") durumunda 0 gelirse "100100" oluşur; soneki "100" desenin ilk üç biti olduğundan devre $S_3$'e geçer.

JK uyarma tablosu kullanılarak ve 110, 111 durumları X alınarak Karnaugh haritalarıyla sadeleştirilen giriş ifadeleri (python ile tüm durum ve girişler için doğrulandı):

$$J_A = BCX, \quad K_A = C + X$$
$$J_B = C\overline{X}, \quad K_B = C + X$$
$$J_C = A + B + X, \quad K_C = \overline{A}\,\overline{X} + B$$
$$Z = AC$$

Karşılaştırma için aynı desen D flip-flopla yapılsaydı: $D_A = A\overline{C}\,\overline{X} + BCX$, $D_B = \overline{B}C\overline{X} + B\overline{C}\,\overline{X}$, $D_C = A + \overline{B}X + B\overline{C}$ olurdu. Rastgele 30 bitlik 2000 dizi üzerinde yapılan simülasyonda devrenin çıktısı, dizinin o ana kadarki kısmının $10010$ ile bitip bitmediğiyle her adımda aynı çıktı.

### Soru 2: Kullanılmayan durumlar (derste sözlü, 01:09:14)

3 flip-flop gerekiyor ama yalnız 5 durum var; kullanılmayan mintermlere ne yazılmalı?

Cevap derste verildi: kullanılmayan durumlar önemsiz (X) kabul edilir, 0 ya da 1 olmalarının önemi yoktur (ayrıntı Bölüm 5'te).

## Dersin Toparlaması

Bu laboratuvar oturumunda sıralı devre tasarımının bütün zinciri tek bir problemde uygulanır: tek bitlik akan veride numaradan türetilen 5 bitlik bir deseni yakalayan devre. Desen numaranın basamaklarının ve basamak toplamlarının 2'ye göre modundan bulunur ve ters sırada yazılır; flip-flop tipi son hanenin tek ya da çift olmasına göre JK ya da D seçilir. Öğrenci durum diyagramını çizer, mevcut durum ve girişe göre sonraki durum, flip-flop girişleri ve çıktıyı içeren kapsamlı tabloyu kurar, girişleri cebirle ya da Karnaugh haritasıyla sadeleştirir ve devreyi simülasyonda kurup programın ürettiği tabloyla doğrular. Kullanılmayan flip-flop durumları önemsiz terim olarak sadeleştirmede kullanılır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
