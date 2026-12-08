# Ders 11 Lab Çalışma Özeti: En Uzun Tekrar Eden Alt Dizginin C ile Bulunması (Naif Arama, Rabin-Karp, Bağlı Liste)

## Genel Konular

- Problem: bir genom dizisinde en uzun ve birden fazla tekrar eden alt dizgiyi bulmak
  - Girdi, A, C, G, T harflerinden oluşan uzun bir gen dizisidir (bir virüs genomu). Alfabe yalnız 4 harftir.
  - İstenen: birden fazla geçen alt dizgiler içinde en uzununu, kaç kez geçtiğini ve geçtiği indisleri bulmak.
  - Bir kez geçen alt dizgi önemsizdir; aday olmak için sayaç $> 1$ olmalıdır.
- Çözüm stratejisi: bütün alt dizgileri üret, her birini metinde ara ve say
  - $n$ uzunluklu bir dizinin $\frac{n(n+1)}{2}$ alt dizgisi vardır. Kısa uzunluktan uzuna doğru gidilir.
  - Her alt dizgi bulunduğu anda işlenir (aranır, sayılır); hepsini bir dizide saklamak bellek harcar.
  - Gelişmiş yol: trie ya da suffix tree. Özellikle alfabe kısaysa çok etkilidir, ama bu ödevde beklenmiyordu.
- Naif (brute force) dizgi arama
  - Örüntü metin üzerinde birer birer kaydırılır ($i = 0 \dots N-M$), her konumda $M$ karakter karşılaştırılır.
  - İç döngü `break` olmadan bittiyse ($j == M$) tam eşleşme vardır; sayaç artırılır.
  - Birer kaydırma örtüşen eşleşmeleri de sayar. Örtüşmeyenler için eşleşme bulununca $i$, $M$ kadar ilerletilir.
- Rabin-Karp ile arama
  - Asal sayı olarak $q = 101$ kullanıldı (derste slaytta 97 ile çalışılmıştı). $d = 4$ (alfabe boyu).
  - Örüntünün ve metin penceresinin hash'i hesaplanır; pencere birer kaydırılarak hash yeniden hesaplanır (rolling hash).
  - Hash eşitse çakışma olabilir; $M$ karakter tek tek karşılaştırılarak tam eşleşme doğrulanır.
  - Yeni hash negatif çıkarsa $q$ eklenerek $[0, q-1]$ aralığına getirilir.
- Tekil sonuçları tutan bağlı liste (opsiyonel)
  - Düğüm: tekrar sayısı, uzunluk, `next` göstericisi ve değişken uzunluklu alt dizgi.
  - `findNode` ile alt dizgi listede var mı bakılır; yoksa `insert_top` ile listenin başına eklenir ($O(1)$ ekleme, $O(n)$ arama).
  - Kısadan uzuna gidildiği için en son eklenen, yani `head`, en uzun tekrar eden alt dizgidir.
- İndislerin yazdırılması
  - `indices` fonksiyonu naif aramanın kopyasıdır; saymak yerine her eşleşmede indisi yazdırır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Değişken uzunluklu eleman yapının sonunda olmalı
  - Düğümdeki dizgi uzunluğu dinamik olduğu için `char string[0]` alanı struct'ın en sonuna konur.
  - Bellek ayrılırken yapının boyutuna dizginin karakter sayısı kadar yer eklenir; böylece her düğüm farklı boyutta olur. Önemli olan `next` göstericisinin doğru adresi tutmasıdır.
- Bağlı liste ve tekilleştirme zorunlu değildi
  - Ödev için sayaçları ekrana yazdırıp en uzununu bulmak yeterliydi. Liste yalnız çıktıyı düzenli göstermek için sonradan eklendi.
- Aynı alt dizgiyi tekrar tekrar aramak verimsiz
  - Bir alt dizgi metinde kaç kez geçiyorsa o kadar kez yeniden aranır. Alt dizgileri önce tekil bir kümede (set mantığı) toplamak ciddi hız kazandırır.
- Kısa süreli ödevlerde aşırı optimizasyon beklenmez
  - Akılcı bir mantıkla en hızlı şekilde sonuca ulaşmak beklenir. Uzun süreli bir ödevde ise tekilleştirme gibi bütün optimizasyonlar beklenir.
- Karmaşıklığı deneyle görmek
  - Çok sayıda tekrar içeren deneylerde (ör. $10\,000 \times 100$ deneme) iç içe döngülerin maliyeti ve en kötü durum çalışma süresinde açıkça görülür.

## Kısa Tekrar Notları

- $n$ karakterlik dizide $\frac{n(n+1)}{2}$ alt dizgi vardır.
- Naif arama: $i = 0 \dots N-M$, iç döngü $j = 0 \dots M-1$; `j == M` ise eşleşme.
- Örtüşen sayım: $i$ birer artar. Örtüşmeyen sayım: eşleşmede $i$, $M$ kadar atlar.
- Rabin-Karp: $d$ = alfabe boyu, $q$ = asal; hash eşitse karakterleri doğrula; negatif hash'e $q$ ekle.
- `strcmp` eşit dizgilerde 0 döndürür; ilk dizgi küçükse negatif, büyükse pozitif değer döndürür.
- Başa ekleme $O(1)$, listede arama $O(n)$.
- `ATATAT` örneği: birden fazla geçen en uzun alt dizgi `ATAT`, 2 kez, 0 ve 2 indislerinde (örtüşmeli).
- Daha iyi çözümler: alt dizgileri tekilleştirmek, trie/suffix tree kullanmak.

## Detaylı Açıklamalar

- Problem ve veri
  - Ödevde bir gen dizisi verildi. Diziler adenin, guanin, sitozin ve timin harflerinden (A, G, C, T) oluşur. Amaç, metinde birden fazla kez geçen en uzun alt dizgiyi, tekrar sayısını ve konumlarını bulmaktır. Örtüşen tekrarlar sayılabilir; örtüşmeyen sürüm bonus olarak bırakılmıştı.
  - Hoca kodu önce kısa dizilerle (6 karakter, birkaç on karakter, yüz küsur karakter) denedi, sonra genomun tamamıyla çalıştırdı. Uzun girdide tek fark çalışma süresidir; algoritma aynıdır.
- Naif arama fonksiyonu (ekrandan, 00:10:00)

  ```c
  void naiveSearch(char pat[], char txt[])
  {
      int i;
      int cnt = 0;
      int M = strlen(pat);
      int N = strlen(txt);
      /* A loop to slide pat[] one by one */
      for (i = 0; i <= N - M; i++) {
          int j;
          /* For current index i, check for pattern match */
          for (j = 0; j < M; j++)
              if (txt[i + j] != pat[j])
                  break;
          if (j == M) // if pat[0...M-1] = txt[i, i+1, ...i+M-1]
          {   //printf("Pattern found at index %d \n", i);
              cnt++;
          }
      }
      // for each substring with freq>1
      if (cnt>1){
          // create unique node:
          if (findNode(pat, head)==NULL){
              //no such string in list, add it
              head = insert_top(pat, cnt, head);
              printf("%s: %d \n", pat, cnt);
          }
      }
  }
  ```

  - `M` örüntünün, `N` metnin uzunluğudur. Dış döngü örüntüyü birer kaydırır; iç döngü ilk uyuşmazlıkta `break` ile çıkar. Döngüden `break` ile mi yoksa sonuna kadar giderek mi çıkıldığı `j == M` ile anlaşılır.
- Bağlı liste fonksiyonları (ekrandan, 00:20:00)

  ```c
  NODE * findNode(char pat[], NODE *head){
      NODE *curr = head;
      if (curr == NULL)
          return NULL;
      while(curr != NULL) { //assuming the last node's next pointer is NULL
          if(strcmp(curr->string, pat)==0){
              return curr;
          }
          curr = curr->next;
      }
      return curr;
  }

  /* Add a new node to the top of a list */
  NODE * insert_top(char pat[], int cnt, NODE *head) {
      NODE *new_node;
      new_node = (NODE*)malloc(sizeof(NODE*) + sizeof(char) * strlen(pat) );
      new_node->next = head;
      new_node->count = cnt;
      new_node->len = strlen(pat);
      strcpy(new_node->string, pat);
      head = new_node;
      return head;
  }
  ```

  - Ders sonrası not: Ekrandaki `malloc` satırı `sizeof(NODE*)` (göstericinin boyutu) ve `strlen(pat)` kullanıyor; dizginin sonundaki `'\0'` için de yer yok. Derste bir öğrenci de `malloc` satırında hata olduğunu söyledi ve hoca örüntü uzunluğuyla ilgili sorunu kabul etti. Doğrusu `malloc(sizeof(NODE) + sizeof(char) * (strlen(pat) + 1))` olmalıdır. Bu düzeltmeyle eksik parçaları tamamlanmış bir sürüm ajan tarafından `gcc -Wall` ile derlenip `ATATAT` girdisiyle çalıştırıldı.
  - Ders sonrası not: Hoca `strcmp`'nin $-1$, $0$, $1$ döndürdüğünü söyledi. C standardı yalnız işareti garanti eder: eşitse 0, ilk dizgi küçükse negatif, büyükse pozitif bir değer.
- Ana program ve örnek çıktı (ekrandan, 00:05:00 ve 00:25:00)
  - `main` içinde dizi `str` olarak verilir, `n = strlen(str)` hesaplanır, `head = NULL` yapılır, `substrings(str, n)` çağrılır. Sonunda `head->string` ve `head->count` "Longest repeating string" diye yazdırılır, `indices(head->string, str)` ile konumlar basılır.
  - `ATATAT` girdisinde çıktı: `ATA` 2, `TAT` 2, `ATAT` 2 kez; en uzun tekrar eden alt dizgi `ATAT`, 0 ve 2 indislerinde. (Listede `A`, `T`, `AT` 3 kez ve `TA` 2 kez de yer alır.)
- Uzun genomda çalışma süresi
  - Hocanın bilgisayarında bütün alt dizgileri tarayan çalışma naif aramayla yaklaşık 232 saniye, Rabin-Karp ile yaklaşık 562 saniye sürdü. Rabin-Karp'ın daha yavaş çıkması hash hesabına ve aynı anda çalışan diğer programlara bağlandı. <!-- BELİRSİZ: süreler ve bulunan indisler altyazıdan alındı, çıktı ekranı karelerde görünmüyor. -->
  - Daha büyük bir asal sayı seçmenin mod aritmetiğinde ancak birkaç saat çevrimi kazandıracağı, belirgin bir fark yaratmayacağı söylendi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
