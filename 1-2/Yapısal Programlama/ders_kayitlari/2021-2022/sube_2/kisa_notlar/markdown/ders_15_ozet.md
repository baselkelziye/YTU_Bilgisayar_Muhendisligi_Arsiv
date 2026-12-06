# Ders 15 Çalışma Özeti

## Genel Konular

- Özyinelemeli (recursive) string ters yazdırma
  - `reverse(char *str)` fonksiyonu, `*str` boş karakter (`'\0'`) değilse kendini `str+1` ile çağırır, dönüşte `printf("%c",*str)` ile karakteri yazar (ekrandan, 00:10:00).
  - `"Deneme"` için çıktı `emeneD` olur; string değişmez, yalnız tersten yazdırılır.
  - Çağrılar yığına (stack) sırayla eklenir; her çağrı hangi satırdan çağrıldığını (dönüş adresini) tutar. `'\0'` görülünce en son çağrı biter, yığından çıkar ve geri dönüşte karakterler sondan başa doğru yazılır.
- İkili arama ağacı (Binary Search Tree, BST)
  - Her düğümde ebeveyn ile çocuklar arasında bir sıra ilişkisi vardır: küçük değerler sola, büyük (ve eşit) değerler sağa gider (ekrandan, 00:15:00).
  - Sıralı veri (1, 2, 3, 4, 5) eklenince ağaç tek tarafa uzar, dengesiz hale gelir. BST kurmak, ağacı dengeli hale getirmek demek değildir.
  - İlk eklenen eleman köke (root) yerleşir. Seviyeler bilinirse ağaç dizilerle de tutulabilir.
  - Düğüm yapısı: bir `int data` ve kendi türünden iki işaretçi (`left`, `right`).
  - İşlemler: ekleme (iteratif ve özyinelemeli), gezinme (inorder, preorder, postorder). Silme bu derste anlatılmadı.
- `createNode` yardımcı fonksiyonu
  - `calloc(1,sizeof(NODE))` ile yer açar, `data`'yı yazar, `left` ve `right`'ı `NULL` yapar (ekrandan, 00:25:00).
- İteratif ekleme (`insert`)
  - Kök `NULL` ise yeni düğüm döndürülür; `main`'de `root = insert(root,data);` ile kök güncellenir (ekrandan, 00:20:00 ve 00:25:00).
  - `tmp` ağaçta aşağı iner, `tmp2` bir adım geriden onu izler ("ördek yavrusu gibi"). `tmp->data > data` ise sola, değilse sağa gidilir. `tmp` `NULL` olunca `tmp2`, yeni düğümün ebeveynidir.
  - `tmp2->data < data` ise `tmp2->right`, değilse `tmp2->left` yeni düğüme bağlanır (ekrandan, 00:30:00).
- Özyinelemeli ekleme (`insertR`)
  - Temel durum: kök `NULL` ise düğüm oluşturulup döndürülür.
  - `data >= root->data` ise `root->right = insertR(root->right, data)`, değilse `root->left = insertR(root->left, data)`; sonunda `return root`.
- Ağaç gezinme
  - Inorder (sol, kök, sağ; `a+b`), preorder (kök, sol, sağ; `+ab`), postorder (sol, sağ, kök; `ab+`) (ekrandan, 00:35:00).
  - Üçü de özyinelemeli yazıldı; iteratif yazımları yığın benzeri yapı gerektirdiği için daha uzundur.
  - 5, 8, 3, 1, 7, 9, 4 eklenince: inorder `1 3 4 5 7 8 9`, preorder `5 3 1 4 8 7 9`, postorder `1 4 3 7 9 8 5`.
- Dosyadan yapı dizisine okuma: nokta ve ok operatörü
  - `typedef struct { char isim[20]; char soyisim[20]; int no; } PERSON;` (ekrandan, 00:45:00). Kendine işaret eden yapı kurulmayacaksa `struct` adının verilmesi gerekmez.
  - `fscanf(fp, "%s %s %d\n", ...)` ile her satırdaki "ad soyad sayı" biçimi okunur (ekrandan, 00:50:00).
  - Nokta sürümü: `p[i].isim`, `p[i].soyisim`, `&p[i].no`. Ok sürümü: `p->isim`, `p->soyisim`, `&p->no`, ardından `p++`.
  - `isim` ve `soyisim` dizi olduğu için zaten adrestir, `&` gerekmez; `no` için `&` zorunludur.
  - Her kişinin adıyla ayrı bir dosya açıp içine numarasını yazma örneği gösterildi (ikinci dosya işaretçisi `fp2`, `fopen`, `fprintf`, `fclose`).
- Process ve thread kavramları
  - `program.c` derlenir (`program.o`), bağlanır (link) ve `program.exe` olur; çalışan program process'tir ("process is a running program"). Her process'e bellekte bir bölge ve bir PID verilir (ekrandan, 01:10:00).
  - Tek bir yürütme akışı (execution flow) bir thread'dir. Akışın bir kısmının birden çok koldan yürümesi multithreading'dir.
  - Tek çekirdekte işletim sistemi işlemciyi process'lere sırayla, kısa zaman dilimleriyle verir (P1, P2, P3, P4). Çok çekirdekte işler paralel yürüyebilir.
  - Process'ler ayrı bellek bölgeleri kullanır; bir process'in thread'leri aynı bellek bölgesini paylaşır.
  - Sorunlar: bağlam değiştirme (context switching) gecikmesi, paylaşılan değişkende senkronizasyon, açlık (starvation), kilitlenme (deadlock).
- POSIX thread'leri (`pthread`)
  - `#include <pthread.h>`, `pthread_t` türü, `pthread_create(&tid, NULL, &fonksiyon, NULL)`. Thread özellikleri (attribute) bu derste `NULL` geçildi.
  - Thread fonksiyonu `void *` alır ve `void *` döndürür. `pthread_create` başarıda 0, aksi halde hata numarası döndürür.
  - Derlemede thread kütüphanesi eklenmelidir (`-lpthread`).
  - `pthread_self`, `pthread_equal`, `sleep`; `pthread_exit` ile değer döndürme ve `pthread_join` ile thread'in bitmesini bekleme (ekrandan, 01:25:00 ve 01:30:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- `NODE *tmp, tmp2;` yazımı
  - Yıldız yalnız ilk değişkene aittir; ikisi de işaretçi olacaksa `NODE *tmp, *tmp2;` yazılmalıdır.
- Kökün güncellenmesi
  - İlk eklemede kök değişir. Bağlı listelerde çift işaretçi kullanılmıştı; burada kök fonksiyondan döndürülüp `root = insert(root,data)` ile atanıyor. Fonksiyonun içinde yerel `root`'a atama yapmak dışarıdaki kökü değiştirmez, çünkü değer kopyalanır.
- Nokta, ok ve `&` karışıklığı
  - Dizi indisi (`p[i]`) adrese kendisi gittiği için alana nokta ile erişilir; işaretçinin kendisiyle (`p`) alana ok ile erişilir. Karakter dizisi alanlarında `&` gerekmez, `int` alanda gerekir.
- Thread'lerin çalışma sırası belli değildir
  - Aynı program her çalıştırmada farklı karışık çıktı verebilir; bilgisayardan bilgisayara da değişir.
- `main` biterse program biter
  - `main` thread'i diğer thread'ler bitmeden sonlanırsa program kapanır, thread'lerin işi yarım kalır. Bunu önlemek için `pthread_join` kullanılır.

## Kısa Tekrar Notları

- Özyinelemeli ters yazdırma: önce `reverse(str+1)`, sonra `printf("%c",*str)`; dur koşulu `'\0'`.
- BST: küçük sola, büyük ve eşit sağa; ilk eleman kök.
- İteratif eklemede `tmp` ile yer aranır, `tmp2` ebeveyni tutar.
- Özyinelemeli eklemede alt ağacın dönen kökü `root->left` ya da `root->right`'a atanır.
- Inorder sıralı çıktı verir: `1 3 4 5 7 8 9`.
- `fscanf` biçimi dosya biçimiyle aynı olmalıdır: `"%s %s %d\n"`.
- `p[i].alan` ile `(p+i)->alan` aynı yere erişir; ok sürümünde döngüde `p++` yapılır.
- Process = çalışan program; thread = process içindeki yürütme akışı; thread'ler belleği paylaşır.
- `pthread_create` 0 döndürürse başarılıdır; thread fonksiyonu `void *f(void *)` biçimindedir.
- `pthread_join` ile `main`, thread'lerin bitmesini bekler; `pthread_exit` ile thread değer döndürür.

## Detaylı Açıklamalar

- Özyinelemede yığının rolü
  - Program başladığında `main` yığına konur. `reverse("Deneme")` çağrılınca yeni bir çerçeve eklenir ve çağrının yapıldığı satır dönüş noktası olarak saklanır. Her özyinelemeli çağrı `str`'yi bir karakter ilerletir. `'\0'`'a gelindiğinde fonksiyon hiçbir şey yapmadan biter ve yığından çıkar; kontrol bir alttaki çerçevede `reverse(str+1)` satırından sonraki `printf`'e döner. O çerçevedeki `str` son karakteri (`e`) gösterdiği için önce o yazılır, sonra sırasıyla `m`, `e`, `n`, `e`, `D` yazılır. Tersini başka bir dizide saklamak da istenirse karakterler yazdırmak yerine bir diziye aktarılabilir.
- BST'ye ekleme örneği
  - 5, 8, 3, 1, 7, 9, 4 sırasıyla eklenir: 5 kök olur; 8 sağına; 3 soluna; 1, 3'ün soluna; 7, 8'in soluna; 9, 8'in sağına; 4, 3'ün sağına yerleşir (ekrandan, 01:00:00). Her eklemeden sonra inorder yazdırılırsa liste her seferinde sıralı çıkar: `5`, `5 8`, `3 5 8`, `1 3 5 8`, `1 3 5 7 8`, `1 3 5 7 8 9`, `1 3 4 5 7 8 9`.
  - Preorder: kök 5, sol alt ağaçta 3, 1, 4, sağ alt ağaçta 8, 7, 9 → `5 3 1 4 8 7 9`. Postorder: sol alt ağaç `1 4 3`, sağ alt ağaç `7 9 8`, en sonda kök → `1 4 3 7 9 8 5`. Bu çıktılar ajan tarafından `gcc -Wall` ile derlenen programla doğrulandı.
- Gezinmenin özyinelemeli düşünülmesi
  - Inorder, `a+b` biçimindeki infix yazıma karşılık gelir: kökte işleç, solda `a`, sağda `b`. Alt ağaçlar da birer ağaç olarak düşünülür: en sola kadar inilir, o alt ağacın kökü yazılır, sonra sağına geçilir. Preorder `+ab` (prefix), postorder `ab+` (postfix) yazımına karşılık gelir.
- Dosya örneği
  - Metin dosyasında her satırda ad, soyad ve bir sayı vardır (ör. `AD1 SOYAD1 5`). Satır `fgets` ile okunup `sscanf` ile ayrıştırılabilir ya da doğrudan `fscanf` ile biçimli okunabilir. Veriler yapı dizisine alınır, çünkü amaç verileri işlemektir (ör. isme göre sıralayıp yeniden yazmak). Ok sürümünde `p` her kayıttan sonra `p++` ile ilerletilir; `(p+i)->isim` biçimi de aynı sonucu verir.
- Neden multithreading?
  - Tarayıcıda birden çok sayfanın aynı anda kullanılması, kelime işlemcide yazarken yazım denetiminin arka planda çalışması, oyunlarda oyuncu ile rakiplerin aynı anda hareket edip ateş edebilmesi multithreading sayesindedir. Matris çarpımında farklı satır-sütun çarpımları farklı thread'lerde yürütülebilir. Görev Yöneticisi'nde process'lerin PID'leri ve kullandıkları thread sayıları görülebilir.
- Senkronizasyon sorunu
  - Aynı process'in thread'leri bir global değişkene (ör. bir banka hesabı: biri para yatırır, biri çeker, biri bakiye sorgular) erişiyorsa, biri erişirken diğerlerinin erişmemesi gerekir. Senkronizasyon araçları da açlık (bir thread'in kaynağa hiç ulaşamaması) ve kilitlenme (birden fazla kaynakta karşılıklı bekleme) sorunlarına yol açabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
