# Ders 3 Çalışma Özeti

## Genel Konular

- Sonlu durum makinesinin (finite-state machine, FSM) sezgisel tanımı
  - Sonlu sayıda duruma (state) sahip, verilen girişe göre bir durumdan başka bir duruma geçen ve bu sırada çıkış üretebilen bir yapıdır.
  - Günlük hayattaki örnek metro ya da vapur turnikesidir: turnikenin yalnız iki durumu vardır (kapalı ve açık). Kapalıyken jeton atılır ya da kart okutulur, turnike açık duruma geçer; yolcu geçince yeniden kapalı duruma döner (ekrandan, 00:05:00).
  - İki durumla sınırlı değildir; aynı girişe karşılık farklı çıkışlar ve farklı durumlar olabilir.
  - Kullanım alanları: konuşma tanıma, dil modelleme. Örneğin bir kelimenin heceleri ayrılırken her hece bir durumdur, bir heceden sonra gelebilecek hecelerin olasılıkları vardır; anlamsız bir diziye gidilirse bir önceki duruma dönülür.
- Biçimsel tanım: $M = (I, O, S, f, g, \sigma)$ altılısı (ekrandan, 00:10:00)
  - $I$: giriş sembollerinin sonlu kümesi.
  - $O$: çıkış sembollerinin sonlu kümesi.
  - $S$: sonlu durumlar kümesi.
  - $f: S \times I \to S$: gelecek durum fonksiyonu.
  - $g: S \times I \to O$: çıkış fonksiyonu.
  - $\sigma$ (ya da $\sigma_0$): başlangıç durumu.
- Durum tablosu ve geçiş diyagramı
  - $f$ ve $g$ bir tabloyla verilirse geçiş diyagramı çizilebilir; diyagram verilirse tablo çıkarılabilir.
  - Diyagramda her ok "giriş/çıkış" ile etiketlenir. Başlangıç durumu "start" okuyla gösterilir; belirtilmemişse $S_0$ başlangıç kabul edilir.
  - Çift halkalı durum, işlemin sonlandığı (kabul) durumudur. Sonlanma durumu yoksa girişler geldikçe makine durumlar arasında dönmeye devam eder.
- Örnekler
  - Tablodan diyagram çizme ($I=\{a,b\}$, $O=\{0,1\}$, $S=\{\sigma_0,\sigma_1\}$).
  - Verilen bir makinede bir giriş dizisinin çıkışını bulma (giriş 101011, çıkış 001000).
  - Diyagramı verilen makinenin ne işlem yaptığını bulma: sağa kaydırma, yani ikiye bölme.
  - Seri toplama yapan makine (elde yok / elde var durumları).
  - Arka arkaya üç tane 1 gelince "hata" olarak 1 çıkışı veren makine.
  - Asansör ve değişken adı denetimi gibi günlük problemlerin durum diyagramıyla modellenmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Minimum sayıda durum kullanmak
  - Aynı problemi 6 durumla çözen bir çözüm ile 5 durumla çözen bir çözüm varsa, az durumlu olan daha iyidir (daha az zaman harcar).
  - Üç tane 1 örneğinde fazladan bir $S_3$ durumu eklemek gereksizdir; üçüncü 1'den sonra $S_2$ üzerinde dönmek yeter.
- Başlangıç durumu modelin önemli bir parçasıdır; verilmemişse $S_0$ alınır.
- Giriş bitlerinin hangi uçtan verildiği problemin tanımına bağlıdır. Soldan ya da sağdan verilmesine göre sonuç değişir.
- Bilinmeyen bir makinenin ne yaptığını anlamak için kendi giriş dizini seçip makinede çalıştırmak ve çıkışları yorumlamak gerekir. Tek bir deneme tesadüf olabilir; ikinci bir girişle doğrulanmalıdır.
- Bu makinelerin nasıl tasarlandığı lojik dersinde daha ayrıntılı işlenir.

## Kısa Tekrar Notları

- FSM: $M=(I,O,S,f,g,\sigma)$; $f$ sonraki durumu, $g$ çıkışı verir, ikisi de $S\times I$ üzerinde tanımlıdır.
- Diyagramda ok etiketi: giriş/çıkış (ya da "giriş,çıkış").
- Başlangıç verilmemişse $S_0$. Çift halka: sonlanma durumu.
- Örnek 1 tablosu: $\sigma_0$'da $a \to \sigma_0/0$, $b \to \sigma_1/1$; $\sigma_1$'de $a \to \sigma_1/1$, $b \to \sigma_1/0$.
- Bölme makinesi: giriş 1000 (8) için çıkış 0100 (4); giriş 0100 (4) için çıkış 0010 (2). Makine bir bit gecikmeli çıkış verir, yani sayıyı sağa kaydırır.
- Sağa kaydırma ikiye bölme, sola kaydırma ikiyle çarpmadır.
- Seri toplayıcı: $S_0$ elde yok, $S_1$ elde var. $S_0$'da 11/0 ile $S_1$'e geçilir; $S_1$'de 00/1 ile $S_0$'a dönülür. Diğer girişlerde aynı durumda kalınır.
- Üç tane 1 makinesi: $S_0$ (1 yok), $S_1$ (bir tane 1), $S_2$ (en az iki tane 1). 0 gelince her durumdan $S_0$'a dönülür; $S_2$'de 1 gelince çıkış 1 olur ve $S_2$'de kalınır.
- Arka arkaya dokuz tane 1, örtüşen üçlüler sayıldığı için 7 hata çıkışı üretir.
- Bir bitlik iki sayıyı çıkaran makine de aynı mantıkla iki durumla kurulur: borç yok / borç var.

## Detaylı Açıklamalar

Sonlu durum makinesi, belli sayıda durumu olan ve her adımda bir giriş sembolü okuyan bir sistemdir. Okunan giriş ile o anki durum birlikte iki şeyi belirler: makinenin geçeceği yeni durum ($f$) ve dışarıya verilen çıkış ($g$). Turnike örneğinde durumlar "kapalı" ve "açık"tır; jeton atmak kapalı durumdan açık duruma geçirir, geçiş yapmak açık durumdan kapalı duruma döndürür.

İlk örnekte $I=\{a,b\}$, $O=\{0,1\}$, $S=\{\sigma_0,\sigma_1\}$ ve şu tablo verildi (ekrandan, 00:15:00):

| Durum | $f(\cdot,a)$ | $f(\cdot,b)$ | $g(\cdot,a)$ | $g(\cdot,b)$ |
|---|---|---|---|---|
| $\sigma_0$ | $\sigma_0$ | $\sigma_1$ | 0 | 1 |
| $\sigma_1$ | $\sigma_1$ | $\sigma_1$ | 1 | 0 |

Diyagramda $\sigma_0$ üzerinde "a/0" etiketli bir döngü, $\sigma_0$'dan $\sigma_1$'e "b/1" oku, $\sigma_1$ üzerinde "a/1" ve "b/0" döngüleri vardır. Başlangıç $\sigma_0$'dır.

İkinci örnekte beş durumlu ($S_0$-$S_4$) bir makineye 101011 girişi verildi. Adımlar: $S_0 \xrightarrow{1/0} S_3 \xrightarrow{0/0} S_1 \xrightarrow{1/1} S_2 \xrightarrow{0/0} S_3 \xrightarrow{1/0} S_0 \xrightarrow{1/0} S_3$. Çıkış 001000'dır. <!-- BELİRSİZ: bu makinenin diyagramı karelerde yok; geçişler yalnız anlatımdan alındı. -->

Üçüncü örnekte şu diyagramın ne işlem yaptığı soruldu (ekrandan, 00:20:00): $S_0 \xrightarrow{1,0} S_1$, $S_0 \xrightarrow{0,0} S_2$, $S_1$ üzerinde $1,1$ döngüsü, $S_1 \xrightarrow{0,1} S_2$, $S_2 \xrightarrow{1,0} S_1$, $S_2$ üzerinde $0,0$ döngüsü. 1000 girişi (8) 0100 çıkışını (4), 0100 girişi (4) 0010 çıkışını (2) verdi (ekrandan, 00:25:00). Makine her biti bir adım geciktirerek çıkışa verir; bu, sayının sağa kaydırılması yani ikiye bölünmesidir. Sola kaydırma ise ikiyle çarpmaya karşılık gelir.

Seri toplama makinesinde iki ikilik sayının aynı basamaktaki bitleri çift olarak girilir (00, 01, 10, 11). Bir bitlik toplamada sonuç ve elde oluştuğu için iki durum yeter: $S_0$ "elde yok", $S_1$ "elde var" (ekrandan, 00:30:00). $S_0$'da 00/0, 01/1, 10/1 döngüleri, 11/0 ile $S_1$'e geçiş; $S_1$'de 01/0, 10/0, 11/1 döngüleri, 00/1 ile $S_0$'a dönüş vardır.

Üç tane 1 makinesinde durumlar o ana kadar arka arkaya gelen 1 sayısını tutar (ekrandan, 00:40:00): $S_0 \xrightarrow{1,0} S_1 \xrightarrow{1,0} S_2$, $S_2$ üzerinde $1,1$ döngüsü, her durumdan 0 ile $0,0$ çıkışıyla $S_0$'a dönüş, $S_0$ üzerinde $0,0$ döngüsü. Bazı çözümlerde üçüncü 1 için ayrı bir $S_3$ durumu eklenir; minimum durum ilkesine göre buna gerek yoktur, çünkü aynı iş $S_2$ üzerinde yapılır.

Son olarak asansöre binme ve değişken adı denetimi (en fazla dört karakter, ilk karakter rakam olamaz) gibi problemlerin de durumlar ve geçişlerle modellenebileceği gösterildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
