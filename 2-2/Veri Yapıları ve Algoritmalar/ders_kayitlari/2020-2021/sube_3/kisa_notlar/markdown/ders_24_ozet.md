# Ders 24 Çalışma Özeti

## Genel Konular

- Metin arama (string matching / pattern matching) problemi
  - Uzunluğu $N$ olan bir metin ($T$) içinde uzunluğu $M$ olan bir kalıbın ($P$) ilk ya da bütün geçtiği yerleri bulmak. Genelde $N \gg M$ olur (ekrandan, 00:15:00).
  - Slayttaki örnek: kalıp `needle` ($M = 6$), metin `inahaystackaneedleina` ($N = 21$) (ekrandan, 00:15:00).
  - Kullanım alanları: ayrıştırıcılar (parser), spam filtreleri, dijital kütüphaneler, kelime işlemciler (bul / bul-değiştir), web arama motorları, doğal dil işleme, hesaplamalı moleküler biyoloji (DNA dizilimi içinde kalıp arama), görüntülerde öznitelik bulma, konuşma tanıma.
  - Karakter yalnız harf değildir; rakam ve başka semboller de aranabilir. Alfabenin büyüklüğü bazı algoritmalarda önemlidir.
- Kaba kuvvet (brute-force) arama
  - Kalıp metnin her başlangıç konumuna yerleştirilir ve soldan sağa karakter karakter karşılaştırılır. Uyuşmazlık olunca kalıp bir sağa kaydırılır.
  - Son denenecek başlangıç konumu $N - M$'dir.
  - En kötü durum yaklaşık $M \cdot N$ karakter karşılaştırmasıdır. Metin ve kalıp kendini tekrar eden yapıdaysa (ör. `AAAAAAAAAB` içinde `AAAAB`) her konumda kalıbın sonuna kadar gidilip son karakterde başarısız olunur (ekrandan, 00:25:00).
- Daha verimli algoritmalar
  - Literatürdeki başlıca yaklaşımlar: Knuth-Morris-Pratt, Rabin-Karp, Boyer-Moore ve onun basitleştirilmiş hali Boyer-Moore-Horspool (kısaca Horspool). Derste Boyer-Moore ayrıntılı, Horspool örnekle, Rabin-Karp kısaca işlendi; KMP'nin ayrıntısına girilmedi.
- Boyer-Moore algoritması
  - Yalnız kalıp ön işlemden (preprocessing) geçirilir; uzun metin analiz edilmez.
  - Karşılaştırma kalıbın sonundan başlar, sağdan sola ilerler.
  - İki kaydırma kuralı vardır: kötü sembol kaydırması (bad-symbol shift) ve iyi sonek kaydırması (good-suffix shift). İkisinden büyük olanı kullanılır.
- Horspool algoritması
  - Yalnız tek bir kaydırma tablosu kullanır: metinde kalıbın son karakterinin hizasına gelen karakterin tablo değeri kadar kaydırılır.
- Rabin-Karp algoritması
  - Modüler karma (hash) fikrine dayanır: kalıbın karma değeri metindeki her $M$ uzunluklu pencerenin karma değeriyle karşılaştırılır; yalnız değerler eşitse karakter karakter kontrol yapılır.
- Algoritmaların başarım karşılaştırması (grafik üzerinden).

## Hocanın Özellikle Vurguladığı Kısımlar

- Kaba kuvvet çözümü her zaman ilk denenecek çözümdür
  - Uygulaması çok kolaydır ve bazen zaman karmaşıklığı da kötü değildir. Önce o denenir, sonra daha iyisi olup olmadığına bakılır.
- Tekrar eden kalıplar en kötü durumdur
  - Kendi içinde tekrar eden metin/kalıp kaba kuvveti $M \cdot N$'e iter; daha akıllı algoritmaları da yavaşlatabilir.
- Boyer-Moore'da karşılaştırma sağdan başlar
  - Örnek çözümde ilk karşılaştırılacak karakter çifti soruldu: kalıbın son karakteri ile metinde onun hizasındaki karakter.
- Kötü sembol tablosunda kalıbın son karakteri hesaba katılmaz
  - Bir karakterin değeri, kalıbın ilk $m-1$ karakteri içinde sona en yakın geçtiği yerin son karaktere uzaklığıdır. Kalıpta olmayan karakterin değeri $m$'dir.
- Hiç eşleşme yoksa ($k = 0$) iyi sonek tablosuna bakılmaz
  - Bu durumda yalnız $d_1$ kullanılır. Örnekte bu ayrıntının gözden kaçmaması istendi.
- Kaydırma hiçbir zaman 0 ya da negatif olamaz
  - $t_1(c) - k \le 0$ çıkarsa kalıp en az 1 kaydırılır; bu yüzden formülde $\max\{\cdot, 1\}$ vardır.
- Kalıp uzadıkça Boyer-Moore ve Horspool'un avantajı artar.

## Kısa Tekrar Notları

- Problem: $T[0..n-1]$ içinde $P[0..m-1]$'i bul.
- Kaba kuvvet: her konumda soldan sağa karşılaştır, uyuşmazlıkta 1 kaydır; en kötü $\sim MN$.
- Boyer-Moore: sağdan sola karşılaştır; kaydırma için iki tablo.
- Kötü sembol: $d_1 = \max\{t_1(c) - k,\ 1\}$; $c$ uyuşmayan metin karakteri, $k$ o ana kadar eşleşen karakter sayısı.
- $t_1(c)$: $c$ kalıbın ilk $m-1$ karakterinde yoksa $m$; varsa sağdan ilk geçtiği yerin son karaktere uzaklığı.
- `BARBER` için $t_1$: A=4, B=2, E=1, R=3, diğerleri 6.
- İyi sonek: eşleşen son $k$ karakterlik sonek kalıbın içinde başka yerde (soldaki en yakın yerde) geçiyorsa o uzaklık $d_2$ olur; tam geçmiyorsa sonekin bir kısmının kalıbın başıyla örtüştüğü uzaklık alınır.
- `ABCBAB` için $d_2$: $k=1 \to 2$, $k \ge 2 \to 4$. `BAOBAB` için $d_2$: $k=1 \to 2$, $k \ge 2 \to 5$.
- Boyer-Moore kaydırması: $k = 0$ ise $d = d_1$; $k > 0$ ise $d = \max\{d_1, d_2\}$.
- Horspool: kaydırma $= t(T[i])$; $T[i]$ metinde kalıbın son karakterinin hizasındaki karakterdir.
- Rabin-Karp: karma değerleri eşitse karakter kontrolü; çoğu pencere tek bir sayı karşılaştırmasıyla elenir.
- Başarım: Naive en yavaş; KMP ve Shift-Or kalıp boyundan bağımsız orta düzey; Boyer-Moore ve Horspool kalıp uzadıkça hızlanır.

## Detaylı Açıklamalar

### Kaba kuvvet arama

Slayttaki Java kodu her başlangıç konumu `i` için iç döngüde `text.charAt(i+j)` ile `pattern.charAt(j)` karakterlerini karşılaştırır. Uyuşmazlıkta iç döngüden çıkılır; `j == M` olursa kalıp bulunmuştur ve `i` döndürülür. Hiç bulunmazsa `-1` döner (ekrandan, 00:20:00).

```java
public static int search(String pattern, String text)
{
   int M = pattern.length();
   int N = text.length();

   for (int i = 0; i < N - M; i++)
   {
      int j;
      for (j = 0; j < M; j++)
         if (text.charAt(i+j) != pattern.charAt(j))
            break;
      if (j == M) return i;   // pattern start index in text
   }
   return -1;                 // not found
}
```

- **Ders sonrası not:** Slayttaki döngü koşulu `i < N - M` şeklindedir. Hoca anlatımda doğru olarak "metnin boyutundan kalıbın boyutunu çıkardığımız noktaya kadar" gidilmesi gerektiğini söyledi. Kalıp metnin en sonunda olduğunda da bulunabilmesi için koşul `i <= N - M` olmalıdır (python ile denendi: `<` ile metnin sonundaki kalıp kaçırılıyor).

En kötü durum slaytta `AAAAAAAAAB` metni ve `AAAAB` kalıbıyla gösterildi: her konumda dört `A` eşleşir, `B`'de başarısızlık olur. Toplam yaklaşık $M \cdot N$ karşılaştırma gerekir (ekrandan, 00:25:00).

### Boyer-Moore: uyuşmayan karakter sezgisi

Slaytlardaki durumlar (ekrandan, 00:30:00 ve 00:35:00):

- Durum 1: uyuşmayan metin karakteri kalıpta yok (metinde `T`, kalıpta `NEEDLE`). Kalıp tümüyle `T`'nin bir sağına kaydırılır.
- Durum 2a: uyuşmayan karakter kalıpta var (ör. `N`). Kalıp, içindeki o karakter metindeki karakterle hizalanacak şekilde kaydırılır.
- Durum 2b: uyuşmayan karakter kalıpta var ama sağdaki en yakın geçişiyle hizalamak kalıbı geri (sola) götürür (`E`). Geri kaydırma yapılmaz; kalıp 1 sağa kaydırılır ("increment i by 1").

### Kötü sembol kaydırması

Slayttaki formül ve örnekler (ekrandan, 00:40:00):

- $d_1 = \max\{t_1(c) - k,\ 1\}$
- `S E R` metninde `BARBER`: `R` ve `E` eşleşir ($k=2$), `S` kalıpta yok: $t_1(S) - 2 = 6 - 2 = 4$.
- `A E R` metninde `BARBER`: $k=2$, $t_1(A) - 2 = 4 - 2 = 2$.

### İyi sonek kaydırması

`ABCBAB` kalıbı için tablo (ekrandan, 01:00:00):

| $k$ | eşleşen sonek | $d_2$ |
|---|---|---|
| 1 | `B` | 2 |
| 2 | `AB` | 4 |
| 3 | `BAB` | 4 |
| 4 | `CBAB` | 4 |
| 5 | `BCBAB` | 4 |

Slayttaki iki örnekte (`DBCBAB` ve `ABCBAB` kalıpları, metinde `c B A B`) eşleşen `BAB`'den önce gelen küçük `c` kalıpta bulunmadığı için kalıp tümüyle uyuşmazlığın sağına kaydırılmıştır (ekrandan, 01:00:00).

### Boyer-Moore'un birleşik kararı

Kalıp ön işlenir ($t_1$ ve $d_2$ tabloları), sonra kalıp metnin başına konur ve sağdan sola karşılaştırılır. Uyuşmazlıkta $k = 0$ ise $d_1$, $k > 0$ ise $\max\{d_1, d_2\}$ kadar kaydırılır. Büyük olan seçilir, çünkü her iki değer de o aralıkta eşleşme olamayacağını garanti eder.

### Horspool algoritması

Kaydırma tablosu (ekrandan, 01:35:00):

$$t(c) = \begin{cases} m, & c \text{ kalıbın ilk } m-1 \text{ karakteri arasında yoksa} \\ \text{ilk } m-1 \text{ karakterdeki en sağdaki } c\text{'nin son karaktere uzaklığı}, & \text{aksi halde} \end{cases}$$

Algoritmanın sözde kodu (ekrandan, 02:00:00):

```text
ALGORITHM HorspoolMatching(P[0..m-1], T[0..n-1])
  ShiftTable(P[0..m-1])          // kaydırma tablosunu oluştur
  i <- m - 1                     // kalıbın sağ ucunun konumu
  while i <= n - 1 do
      k <- 0                     // eşleşen karakter sayısı
      while k <= m - 1 and P[m-1-k] = T[i-k] do
          k <- k + 1
      if k = m
          return i - m + 1
      else i <- i + Table[T[i]]
  return -1
```

### Rabin-Karp

Slayttaki örnekte rakamlar sayı olarak okunur ($R = 10$), karma fonksiyonu $\text{hash}(s) = s \bmod 997$'dir. Kalıp `26535` için $26535 \bmod 997 = 613$. Metin `3141592653589793...` üzerinde pencereler 508, 201, 715, 971, 442, 929 verir; $i = 6$'daki `26535` penceresi 613 verir ve eşleşme döner (ekrandan, 02:05:00). Değerler python ile doğrulandı.

### Başarım karşılaştırması

Grafikte (zaman–kalıp uzunluğu, $m = 2..20$) Naive yaklaşık 85-87 sn ile en yavaştır ve kalıp boyundan bağımsızdır. Shift-Or ve Knuth-Morris-Pratt yaklaşık 40 sn civarında sabit kalır. Simplified-Boyer-Moore ve Boyer-Moore kalıp uzadıkça hızla düşer ($m = 20$'de yaklaşık 20 sn). Boyer-Moore-Horspool en düşük eğridir ($m = 20$'de yaklaşık 10 sn) (ekrandan, 02:10:00). Hoca, bazı kaynakların büyük alfabelerde ve uzun kalıplarda Boyer-Moore'u daha iyi gösterdiğini, bu grafiğin bu yönüyle onlarla ayrıştığını söyledi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
