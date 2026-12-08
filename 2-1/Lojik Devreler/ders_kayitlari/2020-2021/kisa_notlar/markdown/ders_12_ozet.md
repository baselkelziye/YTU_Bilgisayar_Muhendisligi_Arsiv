# Ders 12 Çalışma Özeti: Ardışıl Devre Tasarımı (Sentezi): D ve JK Flip-Floplu Örnekler

## Genel Konular

- Ardışıl devre tasarımı (sentez)
  - Analizin tersidir: bir problem tanımından başlanır, durum diyagramı ve durum tablosu çıkarılır, devre flip-floplar ve kapılarla kurulur.
  - Analizde devreden tabloya gidilirken sentezde tablodan devreye gidilir.
- Tasarım adımları (ekrandan, 00:10:00 ve 00:15:00)
  - 1. Devrenin ne iş yapacağı, yani fonksiyonu belirlenir.
  - 2. Durum tablosu çıkarılır. Tablo doğrudan çıkarılamıyorsa önce durum diyagramı çizilir, tablo diyagramdan kurulur.
  - 3. Durum sayısından durum değişkeni (flip-flop) sayısı belirlenir, flip-flop türü seçilir ve durum kodlaması yapılır.
  - 4. Flip-flopların uyarma tablolarından yararlanarak flip-flop girişlerine ait uyarma bilgileri elde edilir ve durum tablosuna eklenir. Çıkış fonksiyonları da tabloya yazılır. Gerekirse indirgeme yapılarak fonksiyonlar sadeleştirilir.
- Flip-flop sayısı
  - $N$ durum için gereken en az flip-flop sayısı $\lceil \log_2 N \rceil$ değeridir (tavan fonksiyonu, en yakın üst tam sayı).
  - 2 durum için 1, 4 durum için 2, 6 durum için 3 flip-flop gerekir. 3 flip-flop 8 durum kodlar; 6 durum için 2 kod boşta kalır.
- Uyarma tabloları
  - D flip-flop: $QQ^+ = 00, 01, 11, 10$ için $D = 0, 1, 1, 0$, yani $D = Q^+$ (ekrandan, 00:45:00).
  - JK flip-flop: $QQ^+ = 00 \to 0\phi$, $01 \to 1\phi$, $11 \to \phi 0$, $10 \to \phi 1$ (ekrandan, 01:30:00).
- Örnek 1: 1010 dizisini tanıyan devre (D flip-flop)
  - Giriş $X$, çıkış $Z$. Girişe 1010 dizisi geldiğinde $Z=1$, diğer durumlarda $Z=0$ (ekrandan, 00:20:00).
  - 4 durum ($d_0$–$d_3$), 2 D flip-flop. Sonuç: $D_1 = \overline{Q_1} Q_0 \overline{X} + X Q_1 \overline{Q_0}$, $D_0 = X$, $Z = \overline{X} Q_1 Q_0$ (ekrandan, 00:50:00).
- Örnek 2: 0'dan 7'ye sayıcı (JK flip-flop)
  - Girişi ve ayrı çıkışı yoktur; her saat darbesinde bir sonraki sayıya geçer, 7'den sonra 0'a döner.
  - 8 durum, 3 JK flip-flop. Sonuç: $J_2 = K_2 = Q_1 Q_0$, $J_1 = K_1 = Q_0$, $J_0 = K_0 = 1$ (ekrandan, 01:45:00).
- Örnek 3: Havuz atlama platformu (JK flip-flop)
  - Sensör girişi $P$ (1: platforma bir kişi girdi), çıkış $Z$ (1: platform açılıp kişileri havuza boşaltır). Dördüncü kişi geldiğinde platform açılır ve başa döner.
  - 4 durum, 2 JK flip-flop. Sonuç: $J_1 = K_1 = P Q_0$, $J_0 = K_0 = P$, $Z = Q_1 Q_0 P$ (ekrandan, 02:25:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Durum sayısının doğru ve en az sayıda belirlenmesi
  - Durum sayısı, kullanılacak hafıza elemanı (flip-flop) sayısını doğrudan belirler.
- Her durumdan her giriş değeri için bir geçiş çizilmeli
  - Durum diyagramında bir durumdan çıkan okların bütün giriş kombinasyonlarını kapsaması gerekir; eksik geçiş bırakılmamalıdır.
  - 2 girişli devrede her durumdan 4, 3 girişli devrede 8 geçiş yazılır.
- Problemin doğru anlaşılıp durum diyagramının doğru kurulması en önemli kısımdır
  - Sonraki adımlar (uyarma tablosu, Karnaugh haritası, devre) bu diyagrama dayanır.
- Uyarma tablolarını iyi bilmek gerekir
  - Tabloyu doldururken satırlar düzgün tutulmalı, $0$ ile $\phi$ birbirine karıştırılmamalıdır. $\phi$ yerine $0$ yazmak devrenin sadeleşmesini engeller ve yapısını değiştirir. Karışmaması için $\phi$ yerine $X$ de yazılabilir. <!-- BELİRSİZ: altyazıda "fi yerine k yı da yazabilirsiniz" geçiyor; harfin X olduğu bağlamdan tahmin edildi. -->
- Karnaugh haritasında bütün $\phi$'ler 1 yapılmak zorunda değildir
  - Amaç 1'leri kapsayan en büyük komşuluğu bulmaktır. Gereksiz $\phi$ grupları eklemek fazladan terim ekler ve devrenin maliyetini artırır.
- Karmaşık kablolama yerine kapı girişlerine ifade yazılabilir
  - Kapı girişlerine $\overline{Q_1}, Q_0, \overline{X}$ gibi gelen sinyalleri yazmak yeterlidir. Ortak saat için de flip-flopların yanına `CLK` yazılması yeterlidir.

## Kısa Tekrar Notları

- Sentez sırası: problem, durum diyagramı, durum tablosu, flip-flop sayısı ve türü, durum kodlaması, uyarma tablosu, Karnaugh haritası, devre.
- Flip-flop sayısı $= \lceil \log_2 N \rceil$.
- Durum kodlamasında indisi ikilik koda çevirmek ($d_2 \to 10$) karışıklığı önler. En yüksek anlamlı bit (MSB) en büyük indisli flip-flopta tutulur.
- Durum tablosunda satırlar, şimdiki durum bitleri ve giriş birlikte yazılarak açılır: 2 durum biti ve 1 giriş için 8 satır.
- D flip-flopta $D_i = Q_i^+$; giriş fonksiyonu doğrudan sonraki durum sütunudur.
- JK uyarma: $00 \to 0\phi$, $01 \to 1\phi$, $11 \to \phi 0$, $10 \to \phi 1$.
- JK ile sayıcıda $J = K$ çıkar; $J_0 = K_0 = 1$ olan flip-flop her darbede tersine döner.
- Çıkış yalnız tek bir satırda 1 ise Karnaugh haritasına gerek yoktur; o satırın değişkenleri VE'lenir.
- Flip-flopların asenkron set ve reset uçları başlangıç durumunu kurmak için kullanılır.

## Detaylı Açıklamalar

- **1010 dizisi tanıyıcı.** Başlangıç durumu $d_0$, ilk 1'in beklendiği durumdur. $d_0$'da 0 gelirse kalınır, 1 gelirse $d_1$'e geçilir. $d_1$ (1 geldi) durumunda 1 gelirse kalınır, 0 gelirse $d_2$'ye geçilir. $d_2$ (10 geldi) durumunda 0 gelirse dizi bozulduğu için $d_0$'a dönülür, 1 gelirse $d_3$'e geçilir. $d_3$ (101 geldi) durumunda 0 gelirse dizi tamamlanır, $Z=1$ üretilir ve $d_0$'a dönülür. 1 gelirse elde bir 1 bulunduğu için $d_1$'e geçilir. Kodlama $d_0=00$, $d_1=01$, $d_2=10$, $d_3=11$ alınır. D flip-flopta giriş, sonraki durum bitine eşit olduğundan $D_1$ ve $D_0$ sütunları doğrudan $Q_1^+$ ve $Q_0^+$ sütunlarıdır. $D_1$ haritasında iki 1 birbirine komşu olmadığı için iki ayrı terim kalır, $D_0$ haritasında $X=1$ satırı tamamen 1'dir (ekrandan, 00:50:00). Devrede iki adet üç girişli VE kapısı ve bir VEYA kapısı $D_1$'i, doğrudan $X$ hattı $D_0$'ı, üç girişli bir VE kapısı da $Z$'yi üretir (ekrandan, 00:55:00).
- **0–7 sayıcı.** Durum diyagramı 0'dan 7'ye bir halkadır, 7'den sonra 0'a dönülür. Problem "7'de kilitlensin" deseydi 7'den yine 7'ye geçiş çizilirdi. Üç flip-flopun her biri için $J$ ve $K$ sütunları uyarma tablosundan doldurulur ve $Q_2 Q_1 Q_0$'a göre altı Karnaugh haritası kurulur. $J_2$ haritasında tek 1 ($011$) en büyük komşulukla $Q_1 Q_0$ olarak alınır. Devrede $J_2$ ve $K_2$'ye $Q_1 Q_0$'ın VE'si, $J_1$ ve $K_1$'e $Q_0$, $J_0$ ve $K_0$'a lojik 1 (5 V) bağlanır. Çıkışlara LED bağlanırsa her saat darbesinde LED'ler ikilik sayıyı gösterir: $000$, $001$, $010$, $011$, ...
- **Platform problemi.** Durumlar platformdaki kişi sayısıdır: 0, 1, 2, 3 ($00$, $01$, $10$, $11$). $P=0$ iken durum korunur, $P=1$ iken bir sonraki duruma geçilir. 3 durumunda $P=1$ gelirse $Z=1$ olur ve $00$'a dönülür (ekrandan, 02:15:00). $Z$ tek satırda 1 olduğu için doğrudan $Z = Q_1 Q_0 P$ yazılır. $J_1$ haritasında 1'ler $P Q_0$ ile kapsanır; $K_1$ aynı çıkar, $J_0 = K_0 = P$ olur.
- **Birden fazla giriş.** Girişler $X$ ve $Y$ ise her durum için $XY = 00, 01, 10, 11$ ayrı ayrı incelenir; 4 durumlu bir devrede tablo 16 satıra çıkar. $X$ başka kapılarla başka sinyallerden üretiliyorsa devrenin girişi yine yalnız $X$'tir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
