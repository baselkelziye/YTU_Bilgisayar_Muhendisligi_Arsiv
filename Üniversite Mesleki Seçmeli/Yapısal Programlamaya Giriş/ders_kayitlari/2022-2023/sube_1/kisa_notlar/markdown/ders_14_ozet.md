# Ders 14 Çalışma Özeti

## Genel Konular

- Fonksiyon kavramı
  - Fonksiyon, isimlendirilmiş, parametre alabilen ve diğer fonksiyonlar tarafından kullanılan algoritmadır (ekrandan, 00:10:00).
  - Genel çağrı biçimi: `[çıkış parametreleri] = fonksiyon_ismi(giriş parametreleri)`; örnek `A = sirala(B, N)` (B dizi, N dizi uzunluğu) (ekrandan, 00:30:00).
  - Bazı dillerde birden fazla çıkış parametresi olabilir: `[A, K] = sirala(B, N)`. Her dil buna izin vermez.
  - `main` de bir fonksiyondur; `printf` ve `scanf` gibi daha önce kullanılan yapılar da birer kütüphane fonksiyonudur. Fonksiyonlar birleşerek kütüphaneleri oluşturur; standart kütüphane kullanıcıya hazır temel araçlar sunar.
- Fonksiyon kullanmanın faydaları
  - Bir kez yazıp defalarca kullanmak; zaman tasarrufu.
  - Başkalarının da kullanabilmesi; çok kişili projelerde işi parçalara bölmek ve modüler çalışmak.
  - Kolay düzeltme ve güncelleme: hata ya da değişiklik yalnız fonksiyonun kendisinde yapılır; aynı kod programın birçok yerine kopyalanmış olsaydı her kopyada değiştirmek gerekirdi.
  - Belgelendirme: fonksiyonu kullanacak kişi için değişkenlerin ne tuttuğu, fonksiyonun neyi yapıp neyi yapamadığı, bilinen sorunları açıklanmalıdır. Değişken adları uzun olabilir ama ne tuttukları anlaşılmalıdır.
- Akış diyagramında fonksiyon gösterimi
  - Başlangıç kutusunun üst kısmına ad ve giriş parametreleri, alt kısmına çıkış parametreleri yazılır; fonksiyon `return` ile biter (ekrandan, 00:30:00).
  - Giriş parametreleri fonksiyona çağrıyla gelir; fonksiyon içinde yeniden okunmaz.
  - Çağıran taraftaki değişken adları fonksiyondakilerle aynı olmak zorunda değildir; eşleme sıraya göre yapılır: `[K, L] = max_bul(X, M)` çağrısında X → A, M → N, maxD → K, max_ind → L (ekrandan, 00:30:00).
- İlk örnek: dizinin en büyük elemanı (`max_bul(A, N)` → `maxD, max_ind`)
  - `maxD = A[1]`, `max_ind = 1`; i = 2'den N'e: `A[i] > maxD` ise `maxD = A[i]`, `max_ind = i`; sonra `return` (ekrandan, 00:30:00).
  - N'in en az 1 olduğu varsayılır; boş dizi için kontrol eklemek iyi olur.
- Fonksiyon çağrısının zaman maliyeti
  - Çağrıda program o anki durumunu saklar, fonksiyonun koduna atlar, iş bitince kaldığı yere döner. Bu süreyi biraz uzatır ama okunabilirlik ve düzeltilebilirlik için kabul edilebilir bir bedeldir.
- Parametrenin iki amacı
  - Farklı veriler üzerinde çalışmak (dışarıdan gelen diziyi sıralamak).
  - Farklı biçimlerde çalışmak: `A = sirala(B, N, X)`; X = 1 büyükten küçüğe, X = 0 küçükten büyüğe (ekrandan, 00:40:00).
- Parametreye göre en büyük ya da en küçük eleman (`minmax(A, N, bk)` → `D, ind`)
  - `D = A[1]`, `ind = 1`; `bk == 1` ise T dalında en büyüğü bulan döngü, F dalında en küçüğü bulan döngü çalışır (ekrandan, 00:45:00). Bir öğrencinin önerdiği gibi değerleri işaretle çarpan tek döngülü bir hile de mümkündür.
  - İki dallı çözüm karmaşıklığı değiştirmez; her çağrıda yalnız bir dal çalışır.
- Function overloading: matrisin en büyük/en küçük elemanı
  - Aynı adla, farklı sayıda ya da tipte parametre alan ikinci bir fonksiyon: `[D, ind] = minmax(Matris, M, N, bk)` (ekrandan, 01:05:00).
  - Çözüm, dizi sürümünü kullanır: her satır bir A dizisine kopyalanır, `[K[i], ind] = minmax(A, N, bk)` ile satırın en büyüğü/en küçüğü K dizisine yazılır; sonra `[D, ind] = minmax(K, M, bk)` çağrılır (ekrandan, 01:05:00).
  - Buradaki `ind` yalnız satırı gösterir, sütun bilgisi yoktur. Alternatif: matrisi M·N elemanlı tek diziye çevirip bir kez çağırmak.
- Birbirine en yakın nokta çifti
  - Bir boyut: `[ind1, ind2] = enyakin(A, N)`; `min_dist = |A[1] − A[2]|`, `ind1 = 1`, `ind2 = 2`; i = 1..N−1, j = i+1..N; `|A[i] − A[j]| < min_dist` ise güncelle (ekrandan, 01:25:00).
  - Dizi sıralıysa yalnız ardışık elemanları karşılaştırmak yeter (doğrusal); sıralı değilse her eleman kendinden sonrakilerle karşılaştırılır.
  - İki boyut: A, N×2 matristir. Manhattan uzaklığı $|A[i,1]-A[j,1]| + |A[i,2]-A[j,2]|$, Öklid uzaklığı $\sqrt{(A[i,1]-A[j,1])^2 + (A[i,2]-A[j,2])^2}$ (ekrandan, 01:35:00).
  - K boyut: `enyakin(A, N, K)`; üçüncü bir döngü (k = 1..K) ile `dist = dist + |A(i,k) − A(j,k)|` toplanır; başlangıçta `min_dist` çok büyük bir değer, `ind1 = ind2 = 0` (ekrandan, 01:40:00). Karmaşıklık $N^2 \cdot K$ mertebesindedir.
- İki farklı küme arasında en uyumlu çift
  - M erkek, N kadın, D soru; `E` (M×D) ve `K` (N×D) cevap matrisleri (ekrandan, 01:45:00).
  - `en_uygun(E, M, K, N, D)`: i = 1..M, j = 1..N (her ikisi de 1'den başlar), k = 1..D ile `dist = dist + |E[i,k] − K[j,k]|`; `dist < min_dist` ise güncelle (ekrandan, 02:00:00).
  - Aynı küme içindeki en benzer çift (örneğin en benzer iki erkek) istenirse önceki `enyakin` çözümü kullanılır.
- Fonksiyonları yeniden kullanma: doktor-hasta teşhis örneği
  - D doktor, H hasta; `T` (D×H) teşhis matrisi; teşhis kodları 1-100; `G` (H elemanlı) gerçek hastalıklar (ekrandan, 02:15:00).
  - Kodlar sayısal yakınlık taşımaz: 88 ile 89 da, 89 ile 1 de yalnız "farklı"dır.
  - En başarılı doktor: `basarilar = kisisel_basari(T, D, H, G)` (D elemanlı), sonra `[deg, ind] = minmax(basarilar, D, max)` (ekrandan, 02:15:00).
  - En benzer iki doktor: `enyakin2(T, D, H)`; uzaklıkta mutlak fark yerine `T(i,k) ≠ T(j,k)` ise `dist = dist + 1` (ekrandan, 02:15:00).
  - En benzer iki hasta: `TT = transpose(T, D, H)`, sonra `enyakin2(TT, H, D)` (ekrandan, 02:25:00).
  - En nadir teşhis: `A = diziye_cevir(T, D, H)`, `frekanslar = frekans_bul(A, D*H)` (100 elemanlı), `[deg, ind] = minmax(frekanslar, 100, min)` (ekrandan, 02:25:00).
  - "Demokrasi usulü" yanlış teşhis: `yanlis_teshis(T, D, H, G)` → `KL`; her hasta i için i. sütun `Teshis` dizisine kopyalanır, `frekans_bul(Teshis, D)` ve `minmax(frekanslar, 100, max)` ile en çok konan teşhis (secim) bulunur; `secim ≠ G[i]` ise `KL[i] = 1` (ekrandan, 02:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Fonksiyona gelen giriş parametreleri yeniden okunmamalı
  - Parametre çağrıyla gelir; fonksiyon içinde başka bir diziyi okumak büyük olasılıkla yanlış bir harekettir.
- Fonksiyon bir kez yazılır, defalarca kullanılır
  - Dersin son bölümündeki doktor-hasta örneğinin amacı buydu: `minmax`, `enyakin`, `frekans_bul` gibi önceden yazılmış fonksiyonlar farklı problemlerde tekrar tekrar çağrıldı.
- C'de bir fonksiyon iki ayrı değeri doğrudan `return` edemez
  - Akış diyagramında birden fazla çıkış parametresi yazılabilir; C'de ise `return` tek değer döndürür. Hoca, değerleri bir diziye koyup dışarı göndermeyi genel yol olarak gösterdi (bkz. ders sonrası not).
- Kullanıcının gönderdiği veri yapısını bozmamak
  - Matrisin son sütununu ya da son satırını ara sonuç için kullanmak mümkündür ama istenmez; çağıran o matrisi sonra başka işlerde kullanabilir ve tipinin değişmesini beklemez.
- Kodlanmış (kategorik) değerlerde mutlak fark anlamsızdır
  - Teşhis kodlarında yalnız eşit/eşit değil karşılaştırması yapılır; bu yüzden `enyakin` yerine `enyakin2` yazıldı.

## Kısa Tekrar Notları

- Fonksiyon: isimlendirilmiş, parametre alabilen, başka fonksiyonlarca çağrılan algoritma.
- Faydalar: yeniden kullanım, birlikte çalışma, kolay düzeltme/güncelleme; iyi belgelendirme gerekir.
- Parametre ile eşleme sıraya göredir, adlar aynı olmak zorunda değildir.
- Fonksiyon çağrısı az da olsa zaman maliyeti getirir; okunabilirlik için kabul edilir.
- Parametre hem farklı veri hem farklı davranış (büyükten küçüğe / küçükten büyüğe) sağlar.
- Overloading: aynı ad, farklı parametre sayısı/tipi (C++ gibi dillerde; C'de yok).
- Matris min/max = satır başına dizi min/max + K dizisinin min/max'ı.
- En yakın çift: i = 1..N−1, j = i+1..N; K boyutta üçüncü döngü; karmaşıklık $N^2 K$.
- İki küme arası en uyumlu çift: i = 1..M, j = 1..N.
- Kategorik veride uzaklık = farklı olan konum sayısı.
- Transpoz ile satır/sütun rolleri değiştirilip aynı fonksiyon yeniden kullanılır.
- Frekans dizisi + min/max ile en nadir ya da en sık değer bulunur.

## Detaylı Açıklamalar

Ders Zoom üzerinden, beyaz tahta paylaşılarak yürütüldü ve bütün algoritmalar akış diyagramıyla çizildi. Derste C kodu yazılmadı; hoca, konuların C karşılıkları için dersin sayfasındaki kaynaklara bakılmasını istedi. Akış diyagramlarında fonksiyonun başlangıç kutusu iki katlıdır: üst katta ad ve giriş parametreleri (örneğin `max_bul(A, N)`), alt katta çıkış parametreleri (`maxD, max_ind`) yazılır. `for` döngüsü kutusu "değişken ← başlangıç | adım" ve altında bitiş değeriyle gösterilir.

İlk örnekte bir dizinin en büyük elemanı ve indisi bulundu. Ana programda `[K, L] = max_bul(X, M)` yazıldığında akış fonksiyonun koduna atlar, X dizisi A'ya, M de N'e eşlenir; fonksiyon `return` ile bittiğinde maxD K'ye, max_ind L'ye aktarılır ve ana program kaldığı yerden devam eder. Hoca bu atlama ve dönme işleminin süreyi biraz uzattığını, ama örneğin `printf`'in uzun kodunu her kullanıldığı yere kopyalamanın okunabilirliği ve düzeltilebilirliği bozacağını söyledi; hızdan bir miktar feragat edilir.

> **Ders sonrası not:** Hoca çağrı sırasında "Program Counter'da bütün değişkenlerin değerleri depolanır" dedi. Doğrusu: program sayacı (PC) yalnız sıradaki komutun adresini tutar; çağrıda dönüş adresi ve gerekli yazmaç/yerel değişken bilgileri genellikle yığında (stack) saklanır.

Sonra parametrenin davranışı değiştirmek için de kullanılabileceği gösterildi. `minmax(A, N, bk)` fonksiyonunda `bk == 1` ise en büyük, değilse en küçük eleman bulunur. Bir öğrenci tek döngüde değerleri işaretle çarpma hilesini önerdi; hoca bunun da olabileceğini, ama iki dallı (T dalında bir döngü, F dalında bir döngü) çözümün daha anlaşılır olduğunu ve her çağrıda yalnız bir dal çalıştığı için karmaşıklığı artırmadığını söyledi.

Matris sürümü için hoca aynı adı kullandı: `minmax(Matris, M, N, bk)`. Önce K dizisi sıfırlanır; her satır i için j = 1..N ile `A[j] = Matris(i, j)` kopyalanır ve `[K[i], ind] = minmax(A, N, bk)` çağrılır; son olarak `[D, ind] = minmax(K, M, bk)` ile sonuç bulunur ve `return` edilir. bk parametresine hiç dokunulmadan iletildiğine dikkat çekildi. Bir öğrenci K için ayrı dizi açmak yerine matrise bir satır/sütun eklemeyi sordu; hoca bunun matrisin tipini (M×N'den M×(N+1)'e) değiştirmeyi gerektireceğini ve kullanıcının gönderdiği yapıyı değiştirmenin tercih edilmediğini söyledi.

> **Ders sonrası not:** Hoca function overloading'i "C tarafından ya da programlama dili açısından" fonksiyonların parametre sayısı ve tipiyle ayırt edilmesi olarak anlattı. C dili overloading'i desteklemez; aynı adlı iki fonksiyon C'de derleme hatası verir. Overloading C++, Java gibi dillerde vardır.

En yakın nokta çifti probleminde önce tek boyut ele alındı. Dizi sıralıysa yalnız ardışık elemanlar karşılaştırılarak doğrusal sürede çözülebilir; sıralı değilse her eleman kendisinden sonraki bütün elemanlarla karşılaştırılır. İki boyutta A, N×2'lik bir matris olur ve uzaklık Manhattan ya da Öklid formülüyle hesaplanır. K boyutta ise uzaklığı bulmak için üçüncü bir döngü gerekir; bu yüzden karmaşıklık $N^2 \cdot K$ mertebesindedir (en içteki satırdan geçiş sayısı). Erkek-kadın uyum probleminde fark, karşılaştırmanın iki ayrı matris arasında yapılmasıdır: dış döngüler 1..M ve 1..N'dir, ikincisi i+1'den başlamaz.

> **Ders sonrası not:** Tahtadaki `en_uygun` diyagramında iç satır `dist = dist + |E[i,k] − K[i,k]|` diye yazıldı (ekrandan, 02:00:00). Kadın indisi j olduğu için doğrusu `|E[i,k] − K[j,k]|`'dir.

Dersin son bölümünde doktor-hasta teşhis matrisi üzerinden fonksiyonların yeniden kullanımı gösterildi. Teşhis kodları kategorik olduğu için uzaklık "farklı teşhis sayısı" olarak hesaplandı (`enyakin2`). En benzer iki hasta için T'nin transpozu alınıp aynı fonksiyon çağrıldı. En nadir teşhis için matris diziye çevrildi, 1-100 arası kodların frekansı bulundu ve `minmax` ile en küçük frekans seçildi. Son soruda her hastaya konan teşhisler arasında en çok tekrarlanan seçilip gerçek hastalıkla karşılaştırıldı; tutmayan hastalar `KL` dizisinde 1 ile işaretlendi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
