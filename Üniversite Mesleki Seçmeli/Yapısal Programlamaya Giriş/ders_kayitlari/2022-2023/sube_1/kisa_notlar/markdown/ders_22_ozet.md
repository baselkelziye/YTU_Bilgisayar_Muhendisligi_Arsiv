# Ders 22 Çalışma Özeti

## Genel Konular

- Sepet analizi: en çok birlikte satılan ürünler
  - Problem: marketlerdeki ya da e-marketlerdeki çok sayıda sepetten hangi ürünlerin en çok birlikte satıldığını bulmak. Bu bilgi müşterilerin gerçek davranışından çıkarıldığı için pazarlama açısından değerlidir.
  - Veri `S` tablosu olarak verilir: $N \times 2$ boyutlu, her satırda (sepet ID, ürün ID) çifti bulunur. Örnek satırlar: (195, 3), (195, 5), (192, 13) (ekrandan, 00:15:00).
  - $N$, satılan ürünlerin toplam adedidir (her sepetteki ürün sayılarının toplamı), müşteri ya da çeşit sayısı değildir.
- `S` tablosundan `A` matrisine dönüşüm
  - `A`, ürün$N$ $\times$ sepet$N$ boyutunda 0/1 matrisidir: satırdaki ürün sütundaki sepette varsa 1, yoksa 0 (ekrandan, 00:30:00).
  - ürün$N$ tekil ürün sayısı, sepet$N$ tekil sepet sayısıdır (S'nin ilgili sütununun tekil değerleri).
  - Dönüşüm: önce `A` iki döngüyle sıfırlanır, sonra tek döngüyle `S`'nin her satırı için `A(S(i,2), S(i,1)) = 1` yapılır. Örneğin (192, 13) satırı `A(13,192) = 1` demektir.
- Birlikte satılma matrisi `T`
  - `T`, ürün$N$ $\times$ ürün$N$ boyutludur; `T(i,j)`, i ve j ürünlerinin kaç sepette birlikte bulunduğunu gösterir.
  - `A`'nın i. ve j. satırları sütun sütun taranır; ikisinin de 1 olduğu her sepet için `T(i,j)` bir artırılır.
  - `T` simetrik olduğu için yalnız köşegenin üstü hesaplanır: `i = 1..ürünN-1`, `j = i+1..ürünN`, `k = 1..sepetN` (ekrandan, 00:50:00). Alt üçgen, k döngüsü bittikten sonra `T(j,i) = T(i,j)` ile tek adımda doldurulur.
  - `if` kullanmadan: `T(i,j) = T(i,j) + A(i,k) * A(j,k)`. Çarpım yalnız ikisi de 1 iken 1 olur.
- Ürün üçlülerine genelleme
  - `T` üç boyutlu olur (ürün$N$ $\times$ ürün$N$ $\times$ ürün$N$); `T(i,j,k) = T(i,j,k) + A(i,m)*A(j,m)*A(k,m)`, sepetleri gezen indis `m`'dir (ekrandan, 01:10:00).
  - Üç iç içe ürün döngüsü kurulur: `j` `i+1`'den, `k` `j+1`'den başlar. Mimari çok az değiştiği için çözüm ölçeklenebilirdir.
  - Bu kaba kuvvet çözümde ürün sayısının küpü kadar hücre işlenir; gerçek uygulamalarda Apriori gibi, az satılan ürünleri baştan eleyen daha verimli algoritmalar kullanılır (ders kapsamı dışında).
- Şifreleme ve Sezar şifresi
  - A noktasındaki kişi B'ye mesaj gönderir; mesaj şifrelenir (kripto metin), yolda ele geçirilse de okunamamalı, B'de deşifre edilip mesaj geri elde edilmelidir (ekrandan, 01:20:00).
  - Sezar şifresi: her karakter alfabede k sonraki harfle değiştirilir; sona taşan kısım başa döner (k = 2 için A → C, Z → B). Genel kural: (harfin sırası + k) mod 26.
  - C'de karakterler arka planda sayı (ASCII kodu) olarak tutulur: `'A'` 65, `'B'` 66. Bu yüzden şifreleme tek satırda yazılır: `c[i] = 'A' + (metin[i] - 'A' + k) % 26;` (ekrandan, 01:25:00). Deşifrede k eklenmez, çıkarılır.
  - Bu aritmetik yalnız İngilizce harfler için doğrudur; Türkçe harfler (ç, ğ, ı, ö, ş, ü) ASCII tablosunda alfabe sırasıyla ardışık değildir.
- Tablo ile sayıya dönüştürme şifresi ve frekans analizi
  - Harfler, boşluk, noktalama ve rakamlar bir matrise yerleştirilir; her harf satır ve sütun indisinden `i*10 + j` koduna çevrilir (ARABA → 46 73 46 70 46 gibi) (ekrandan, 01:35:00). Deşifre için alıcı hem tabloyu hem kuralı bilmelidir.
  - Şifreli metin uzadıkça kırılması kolaylaşır: sayıların frekansları dildeki harf frekanslarıyla (Türkçede en sık harf A) eşlenir, önce sık harfler, sonra kelimeler ortaya çıkar.
  - Önlem: bir harf, frekansıyla orantılı sayıda farklı hücreye yazılır (A, B'den 10 kat sıksa 10 kat fazla hücre); şifrelerken bu hücrelerden biri rastgele seçilir. Böylece şifreli metindeki sayı frekansları düzleşir ve frekans eşlemesi işe yaramaz; bunun bedeli daha büyük bir tablodur.
- Metinde ardışık kelime ikilileri
  - Kelimeler bir sözlükle sayılara çevrilmiştir (Ali 1, bugün 15, okula 46, giderken 12, yolda 33); metin bir sayı dizisi `m` olarak verilir (ekrandan, 01:55:00).
  - Tek bir diziyle sayım yapılamaz; kelime$N$ $\times$ kelime$N$ boyutlu bir `T` matrisi gerekir (kelime$N$: tekil kelime sayısı, sözlük büyüklüğü).
  - Tek döngü yeter: `i = 1..n-1` için `T(m[i], m[i+1])++`.
- Pencere içinde birlikte geçme (±k)
  - Her kelimenin solundaki ve sağındaki k kelimeyle birlikteliği sayılır. k = 2 ve metin 46, 33, 15, 16, 26, 23, 33 için 15 merkezli pencerede (15,46), (15,33), (15,16), (15,26) artırılır; pencere kaydırılınca 16 ve 26 için de aynısı yapılır (ekrandan, 02:00:00).
  - Dış döngü merkez kelimeyi `k`'dan `n-k`'ya kadar gezer, iç döngü `j = -k..k` ile `T(m[i], m[i+j])++` yapar (ekrandan, 02:05:00). `j = 0` durumundaki kendisiyle eşleşme sonradan bir azaltılarak geri alınabilir.
- Uygulama: hesaplamalı anlambilim
  - Altı kelimelik örnek birlikte geçme (benzerlik) matrisi: akbaba–baykuş 20, ayı–baykuş 33, araba–limuzin 38, akbaba–ayı 0 (ekrandan, 02:10:00).
  - Harris'in görüşü: birlikte (ya da dolaylı olarak, aynı kelimelerle) sık geçen kelimelerin anlamları birbirine yakındır.
  - Çok boyutlu ölçekleme (multidimensional scaling, MDS) ile her kelimeye, aralarındaki uzaklıklar bu matrisle uyumlu olacak koordinatlar verilir. Yer, hayvan ve taşıt adlarından oluşan 30 kelimelik deneyde iki boyutlu haritada aynı gruptaki kelimeler kümelenmiştir; kategori bilgisi hiç verilmemiştir (ekrandan, 02:15:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Verinin nasıl tutulacağına önce karar verilmeli
  - Aynı bilgi `S` (çift listesi), `A` (ürün-sepet 0/1 matrisi) ve `T` (ürün-ürün sayım matrisi) biçimlerinde tutulabilir; problemi çözen, uygun dönüşümleri sırayla yapmaktır.
- S'den A'ya geçiş için iç içe iki döngü gerekmez
  - Her `S` satırı `A`'da tek bir hücreyi 1 yapar; tek döngü yeterlidir. Sıfırlama ayrı bir çift döngüdür.
- Simetriyi kullanmak
  - `T(i,j) = T(j,i)` olduğu için yalnız üst üçgen hesaplanır; köşegen anlamsızdır.
- `if` yerine çarpım
  - İki 0/1 değerin ikisinin de 1 olması çarpımla denetlenir. Bu performansta çok az şey kazandırır ama ifadeyi sadeleştirir.
- Karakter aritmetiği C'ye özgüdür
  - Algoritma "(sıra + k) mod 26"dır; `'A'` ile toplama/çıkarma, C'nin karakterleri sayı olarak tutmasına dayanan bir uygulamadır, başka dillerde aynı şekilde çalışmayabilir.
- Uzun şifreli metin, frekans analizine açıktır
  - Frekansa göre çok hücreli tablo, frekans eşlemesini boşa çıkarır.
- Birlikte geçme sayımı, hesaplamalı anlambilimin temelidir
  - Kelimeleri ve cümleleri vektörlere/koordinatlara dönüştürüp onlar üzerinde işlem yapmak, günümüzdeki birçok gelişmenin temelindedir.

## Kısa Tekrar Notları

- `S`: $N \times 2$, (sepet ID, ürün ID); $N$ = satılan toplam ürün adedi.
- `A`: ürün$N$ $\times$ sepet$N$, 0/1; `A(S(i,2), S(i,1)) = 1`.
- `T`: ürün$N$ $\times$ ürün$N$; `T(i,j) += A(i,k)*A(j,k)`, `j = i+1`'den başlar, sonra `T(j,i) = T(i,j)`.
- Üçlüler: üç boyutlu `T`, `T(i,j,k) += A(i,m)*A(j,m)*A(k,m)`; maliyet ürün sayısının küpüyle büyür; verimli alternatif Apriori.
- Sezar: `c[i] = 'A' + (metin[i] - 'A' + k) % 26`; deşifrede k çıkarılır; yalnız İngilizce harfler.
- `'A'` = 65; `'A' + 'C'` bir `int`'e atanırsa 132.
- Tablo şifresi: harf → `i*10 + j`; frekans analizi; çözüm: frekansla orantılı sayıda hücre + rastgele seçim.
- Ardışık kelime ikilisi: `T(m[i], m[i+1])++`, `T` kelime$N$ $\times$ kelime$N$.
- ±k pencere: `for i = k..n-k`, `for j = -k..k`, `T(m[i], m[i+j])++`; kendisiyle eşleşme düzeltilir.
- Birlikte geçme matrisi + MDS → kelime haritası; anlamca yakın kelimeler yakın düşer (Harris).

## Detaylı Açıklamalar

- Sepet analizinde ilk adım, satış verisinin `S` tablosundan ürün-sepet ilişkisini doğrudan gösteren `A` matrisine çevrilmesidir. `S`'nin her satırı "şu sepette şu ürün var" bilgisidir; bu, `A`'da tek bir hücreye karşılık gelir. Bu yüzden `A` önce iki iç içe döngüyle sıfırlanır, ardından `S` üzerinde tek bir döngüyle `A(S(i,2), S(i,1)) = 1` yazılır. `A`'da satır indisleri ürün ID'leri, sütun indisleri sepet ID'leridir; iki ID uzayı birbirinden farklıdır.
- Derste tahtaya akış diyagramı olarak çizilen algoritma şöyle özetlenebilir (ekrandan, 00:30:00; 00:50:00):

```text
oku N, urunN, sepetN
i = 1..N icin: oku S(i,1), S(i,2)
i = 1..urunN, j = 1..sepetN icin: A(i,j) = 0
i = 1..N icin: A(S(i,2), S(i,1)) = 1
i = 1..urunN, j = 1..urunN icin: T(i,j) = 0
i = 1..urunN-1 icin
  j = i+1..urunN icin
    k = 1..sepetN icin
      T(i,j) = T(i,j) + A(i,k) * A(j,k)
    T(j,i) = T(i,j)
```

- Tahtada ilk yazılan biçimde koşul `A(i,k) == 1 and A(j,k) == 1` idi ve doğru dalda `T(i,j)` güncelleniyordu. Hoca güncellemeyi önce yanlışlıkla `= 1` olarak yazdı; bir öğrencinin uyarısıyla `T(i,j) + 1` olarak düzeltildi. Ardından `if` kaldırılarak çarpımlı biçime geçildi. Bir öğrencinin önerdiği `(A(i,k) + A(j,k)) div 2` de doğru sonuç verir (1+1=2 → 1; 1+0 ve 0+0 → 0), ancak çarpım daha basittir.
- `T` elde edildikten sonra en büyük değerli hücreler (örneğin en büyük K eleman) en çok birlikte satılan ürün ikililerini verir; bu kısım derste öğrencilere bırakıldı.
- Ürün üçlülerinde yalnız `T`'nin boyutu ve döngü sayısı artar. Hoca bunun "ölçeklenebilir bir mimari" olduğunu vurguladı. Ancak bir markette ürün sayısı yüz binler mertebesinde olabildiği için tüm üçlüleri denemek çok pahalıdır. Apriori gibi algoritmalar, en çok birlikte satılanların zaten kendisi de çok satılan ürünler arasında olacağı gözleminden yararlanarak arama uzayını kısıtlar. <!-- BELİRSİZ: hoca karmaşıklık için sayısal bir örnek verdi ("10 üzeri 5 ... 10 üzeri 3"), altyazıda bozuk. -->
- Sezar şifresinde `metin[i] - 'A'` harfin alfabedeki sırasını (0'dan başlayarak) verir, `+ k` kaydırmadır, `% 26` sondan taşanı başa sarar, `'A' +` ise sırayı tekrar karaktere çevirir. Deşifre aynı formülde k'nin çıkarılmasıyla yapılır; alıcının k değerini bilmesi gerekir. Ajan tarafından yazılıp derlenen (derste yazılmadı) küçük bir denemede `ARABAXYZ`, k = 2 ile `CTCDCZAB` olur ve geri çevrilince aynı metin elde edilir. Deşifrede negatif kalanı önlemek için `(c[i] - 'A' - k + 26) % 26` kullanılmıştır.
- Frekans tabanlı tablo şifresinde amaç, şifreli metindeki her sayının yaklaşık aynı sıklıkta görünmesidir. Bir öğrencinin araya tabloda karşılığı olmayan "gürültü" sayılar ekleme önerisi tartışıldı; hoca alıcının bu gürültüyü nasıl ayıklayacağı sorusunu sordu ve asıl çözüm olarak frekansla orantılı çok hücreli tabloyu anlattı.
- Kelime ikilileri ve pencere sayımı, sepet analizindeki `T` matrisinin metne uyarlanmış biçimidir: "aynı sepette olmak" yerine "arka arkaya gelmek" ya da "aynı pencerede bulunmak" sayılır. Pencere web sayfası büyüklüğünde alınırsa sayım, iki kelimenin kaç sayfada birlikte geçtiğine denk gelir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
