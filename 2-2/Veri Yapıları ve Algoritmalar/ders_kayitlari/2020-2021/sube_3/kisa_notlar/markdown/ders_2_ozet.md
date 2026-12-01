# Ders 2 Çalışma Özeti

## Genel Konular

- Doğrusal (sıralı) arama: Linear / Sequential Search (ekrandan, 00:05:00)
  - Dizi elemanlarına baştan sona tek tek bakılarak bir sayının dizide olup olmadığı ve varsa hangi konumda olduğu bulunur.
  - Sırasız ve tekrarsız dizi (ekrandan, 00:10:00): `5 7 1 2 8 9` dizisinde 1 aranırsa bulunur, 3 aranırsa bulunamaz. Eleman bulunduğu anda arama biter; bulunamazsa dizinin sonuna kadar bakılır.
  - Sırasız ve tekrarlı dizi (ekrandan, 00:10:00): `5 7 1 1 2 8` dizisinde 1'in kaç kez geçtiği ve konumları isteniyorsa, ilk bulunuşta durulamaz, dizinin tamamına bakılmalıdır. Arama stratejisi ve karmaşıklık buna göre değişir.
  - Sıralı dizi (ekrandan, 00:10:00): `1 2 3 5 7 8` dizisinde 4 aranırken 5'e gelindiğinde 4'ün artık bulunamayacağı bilinir; dizinin geri kalanına bakmak anlamsızdır. Algoritma sıralı olmanın bu avantajını kullanacak biçimde tasarlanır.
- Algoritma analizi (ekrandan, 00:10:00)
  - İki temel ölçüt: zaman karmaşıklığı (time complexity) ve yer/bellek karmaşıklığı (space complexity).
  - Zaman karmaşıklığı algoritmanın çalışma süresi ya da adım sayısı üzerinden, yer karmaşıklığı kullandığı bellek üzerinden hesaplanır. Bazı algoritmalar daha hızlıdır ama daha çok bellek kullanır; bazıları az bellekle daha uzun sürede sonuçlanır.
  - Zaman karmaşıklığında üç durum: en iyi durum (best case), ortalama durum (average case), en kötü durum (worst case).
- Doğrusal aramada en iyi ve en kötü durum
  - En iyi durum: aranan eleman ilk adımda bulunur.
  - En kötü durum: $n$ elemanın hepsine bakmak gerekir. Big-O gösterimiyle $O(N)$ (ekrandan, 00:15:00). Bu hem sırasız hem sıralı dizi için geçerlidir.
  - Sırasız dizide bulunmayan bir eleman (ör. 4) her zaman en kötü durumdur. Sıralı dizide 4'ü aramak en kötü durum değildir; sıralı dizide en kötü durum, son elemanı (8) ya da son elemandan büyük bir değeri (9, 10) aramaktır.
- Sıralı dizide doğrusal arama akış diyagramı ve izleme tablosu (ekrandan, 00:20:00 ve 00:25:00)
  - Giriş `N, A[N], X`; `I = 0`; döngü koşulu `I < N AND A[I] < X`, gövdesi `I = I + 1`; döngüden sonra `A[I] = X` kontrolü: doğruysa `I` yazılır, yanlışsa `'Not found'` yazılır; STOP.
  - Sınır hatası: dizinin son elemanından büyük bir değer arandığında `I` değeri `N` olur ve döngü sonrasındaki `A[I] = X` kontrolü dizi dışındaki `A[N]` gözüne erişir.
  - Düzeltme (ekrandan, 00:30:00): döngü koşulu `I < N-1 AND A[I] < X` yapılır. Böylece `I` en çok `N-1` olur ve son eleman döngüden sonraki eşitlik kontrolünde sınanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri setinin özelliğini (sıralı olmasını) algoritmada kullanmak
  - Sıralı dizide aranan değerden büyük bir elemana gelinince durulabilir. Bir milyon elemanlı dizide ilk beş elemandan sonra durulabiliyorsa geri kalanına hiç bakılmaz. En kötü durum karmaşıklığı aynı ($O(N)$) kalsa da pratikte büyük kazanç sağlar. Bu tür "trikleri" yakalayıp kendi algoritmalarında kullanabilmek önemlidir.
- Sınır değerleri ($N$, $N-1$, $N-2$)
  - Döngü sınırları yanlış seçilirse dizinin ayrılmamış gözüne erişilir ve C'de segmentation fault gibi hatalar oluşabilir. Önceki derste selection sort'un sınırları konuşulurken de bu vurgulanmıştı.
- Döngünün nerede bittiği
  - Akış diyagramında döngüden çıkılan noktadan sonraki `A[I] = X` kontrolü döngünün içinde değildir. WHILE kutusunun nerede başlayıp nerede bittiği dikkatle okunmalıdır.
- Önceliğin en kötü durumda olması
  - Ortalama durum daha derin bir analiz gerektirir; şimdilik en iyi ve en kötü durumu bilmek yeterlidir. Derste daha çok en kötü durum üzerinde durulacaktır.
- Big-O ile döngüler
  - Big-O değeri büyük ölçüde döngü sayısıyla ve iç içe döngülerle belirlenir. Ayrıntısı sonraki derslerde verilecektir.

## Kısa Tekrar Notları

- Algoritma analizi: zaman karmaşıklığı ve yer karmaşıklığı.
- Zaman karmaşıklığında üç durum: best, average, worst case.
- Doğrusal aramada en iyi durum 1 adım, en kötü durum $O(N)$.
- Tekrarlı dizide bütün geçişler isteniyorsa her zaman dizinin tamamına bakılır.
- Sıralı dizide aranan değerden büyük elemana gelince "yok" denip durulur.
- Sıralı dizide en kötü durum: son elemanı ya da en büyükten büyük bir değeri aramak.
- Sıralı dizi için koşul: `I < N-1 AND A[I] < X`; döngü sonrası `A[I] = X` ise `I`, değilse `'Not found'`.
- `I < N` koşuluyla en büyükten büyük değer arandığında `A[N]` gözüne erişilir; `I <= N` daha da kötüdür, döngünün içinde `A[N]` okunur.

## Detaylı Açıklamalar

- **Doğrusal aramanın üç senaryosu.** Doğrusal arama, dizi elemanlarını sırayla aranan değerle karşılaştırır. Dizi sırasız ve elemanları tekrarsızsa, aranan değer bulunduğu anda iş biter; bulunamazsa dizinin sonuna kadar gidilir. Dizi sırasız ama tekrarlı elemanlar içeriyorsa ve aranan değerin kaç kez, hangi konumlarda geçtiği isteniyorsa, ilk bulunuşta durmak yetmez; her durumda bütün dizi taranır. Dizi sıralıysa, aranan değerden büyük bir elemana gelindiğinde aranan değerin dizinin geri kalanında olamayacağı bilinir ve arama erken bitirilir.

- **En iyi ve en kötü durum.** Bir arama algoritması nasıl tasarlanırsa tasarlansın, aranan değerin ilk elemanda bulunma olasılığı vardır; bu en iyi durumdur ve tek adımda biter. En kötü durumda $n$ elemanın hepsi kontrol edilir ve karmaşıklık $O(N)$ olur. Sırasız dizide `5 7 1 2 8 9` için 9'u aramak ya da dizide olmayan 4'ü aramak en kötü durumdur. Sıralı dizi `1 2 3 5 7 8` için 4'ü aramak en kötü durum değildir, çünkü 5'e gelindiğinde durulur. Sıralı dizide en kötü durum 8'i ya da 8'den büyük bir değeri aramaktır. İki dizinin en kötü durum karmaşıklığı aynıdır; sıralı olmanın avantajı ortalamada ve pratikte görülür.

- **Akış diyagramı (sıralı dizi için).** Derste öğrencilerle birlikte kurulan diyagram şöyledir (ekrandan, 00:25:00):

  ```text
  START
    -> giriş: N, A[N], X
    -> I = 0
    -> WHILE (I < N AND A[I] < X)
          I = I + 1        (döngü başa döner)
    -> IF A[I] = X
          T: I yazdır
          F: 'Not found' yazdır
    -> STOP
  ```

- **İzleme tablosu.** Dizi `1 2 3 5 7 8` (indisler 0-5), $N = 6$:
  - $X = 4$: $A[0]=1$, $A[1]=2$, $A[2]=3$ değerleri 4'ten küçük olduğu için `I` 3'e kadar artar. $A[3]=5$ olduğunda $5 < 4$ yanlıştır, döngüden çıkılır. $A[3] = 4$ yanlış, çıktı `'Not found'`.
  - $X = 8$ (ekrandan, 00:25:00): `I` 0'dan 5'e kadar artar ($A[4]=7 < 8$). $I = 5$ iken $A[5]=8 < 8$ yanlıştır, çıkılır. $A[5] = 8$ doğru, çıktı `5`.
  - $X = 9$: $A[5]=8 < 9$ olduğu için `I` 6 olur. $6 < 6$ yanlış olduğu için döngüden çıkılır, ama ardından `A[6] = X` kontrolü dizi dışındaki gözü okur. Hocaya göre ANSI C'ye uygun bir ortamda bu segmentation fault ile sonuçlanır, bazı platformlar ise bunu görmezden gelebilir.

- **Sınır hatasının düzeltilmesi.** Önerilen ilk düzeltme `I <= N` koşuluydu; bu durumda $I = 6$ iken döngü koşulunun ikinci kısmı `A[6] < X` yine dizi dışını okuduğu için çözüm olmadı. Kabul edilen çözüm koşulu `I < N-1 AND A[I] < X` yapmaktır (ekrandan, 00:30:00). $X = 9$ için `I` 5'e ulaşınca $5 < 5$ yanlış olur, döngüden çıkılır ve $A[5] = 9$ kontrolü yanlış döner, çıktı `'Not found'`. $X = 8$ için de `I` 5'te çıkılır ve $A[5] = 8$ doğru olduğu için `5` yazılır. Böylece son eleman döngüde değil, döngüden sonraki eşitlik kontrolünde sınanır.

> **Ders sonrası not:** Hoca, sınır dışı erişimin ANSI C'ye uygun bir kodda segmentation fault vereceğini söyledi. C standardına göre dizi dışına erişim tanımsız davranıştır (undefined behavior); dizinin hemen bir sonrasındaki göz okunduğunda program çoğu zaman çökmez, yalnız rastgele bir değer okur. Hatanın her zaman görünür olmaması onu daha tehlikeli kılar.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
