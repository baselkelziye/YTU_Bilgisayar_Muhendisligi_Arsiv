# Ders 23 Çalışma Özeti

## Genel Konular

- Ödev problemi: benzer aramaları gösteren bir arama grafı
  - Her düğümde bir arama metni (string) tutulur; bir düğüme bağlı düğümler o aramayla ilişkili aramalardır.
  - Graf yönsüzdür (undirected): "Türkiye tarihi" ile "Türkiye coğrafyası" bağlıysa ilişki iki yönde de geçerlidir.
  - Amaç, arama motorlarının sonuç sayfasının altında gösterdiği "benzer aramalar" listesine benzer bir yapı kurmaktır.
  - Verilen iki graf, ortak arama metnine sahip düğümler üzerinden tek bir grafta birleştirilir.
- Graf ve düğüm yapısı (ekrandan, 00:20:00)
  - `Node`: `char searchValue[50]` (arama metni), `int searchCount` (kaç kez arandığı), `struct Node *next` (bağlı listedeki sonraki düğüm).
  - `Graph`: `int numOfVertex` (düğüm sayısı), `Node **adjList` (her düğümün komşuluk listesi).
  - Gösterim komşuluk listesidir: `adjList[i]` bağlı listesinin başında düğümün kendisi, ardından komşuları gelir.
- Grafa düğüm ekleme
  - Yeni düğüm oluşturulur, değeri atanır, komşuluk listesi için yer ayrılır.
  - Bağlanacak (ilişkili) düğüm değerine bakılarak grafta bulunur.
  - Yeni düğüm ilişkili düğümün listesine, ilişkili düğüm de yeni düğümün listesine eklenir; `numOfVertex` bir artırılır.
- Grafları birleştirme (Merge)
  - Ayrı bir üçüncü graf oluşturmaya gerek yoktur; ikinci graf birinci grafın içine toplanır.
  - Aynı metne sahip düğüm çifti bulunur; ikinci graftaki düğümün komşuları birinci graftaki düğüme bağlanır.
  - Komşu birinci grafta yoksa yeni düğüm oluşturulur, varsa yalnızca kenar eklenir (tekrarlı düğüm önlenir).
  - İşlenen düğüm ikinci graftan silinir; sonunda ikinci graf boş kalır.
- Arama (search)
  - Bütün düğümler gezilir, aranan metne eşit `searchValue` aranır.
  - Bulunursa komşu sayısı 3'ten fazlaysa liste `searchCount`'a göre sıralanır ve ilk 3 komşu yazdırılır; değilse komşular doğrudan yazdırılır.
  - Bulunan düğümün `searchCount` değeri bir artırılır; bulunamazsa kullanıcıya bulunamadı bilgisi döndürülür.

## Hocanın Özellikle Vurguladığı Kısımlar

- Grafın yönsüz olması
  - Bir kenar eklendiğinde iki düğümün de birbirinin listesine yazılması gerekir.
- Birleştirmede yeni graf açmaya gerek olmaması
  - Birçok öğrenci üçüncü bir graf oluşturmuştu; birinci graf genişletilerek aynı iş daha sade yapılır.
- Tekrarlı düğümden kaçınma
  - Komşu birinci grafta zaten varsa yeni düğüm açılmaz, yalnızca bağlantı eklenir.
- Sözde koddaki düzeltmeler
  - İç döngü sayacı `j`, dış döngünün her turunda sıfırlanmalıdır.
  - `graph1.count` yerine `numOfVertex` kastedilmiştir; silme işlemi `graph2.numOfVertex`'i azaltır.
- Arama sırasında sayaç güncellemesi
  - Aranan düğümün `searchCount`'u artırılmalıdır; benzer aramalar en çok arananlar önce olacak şekilde gösterilir.

## Kısa Tekrar Notları

- Arama grafı yönsüzdür; komşuluk listesiyle tutulur.
- `Node` = metin + arama sayısı + `next`; `Graph` = düğüm sayısı + `adjList`.
- Düğüm ekleme: oluştur, ilişkili düğümü bul, iki listeye de ekle, `numOfVertex++`.
- Merge: ortak düğümü bul, ikinci graftaki komşuları birinci grafa bağla (yoksa düğüm oluştur), düğümü ikinci graftan sil.
- Örnekte birleşik graf: A: B,C,D; B: A,F; C: A,F; D: A; F: B,C,K; K: F.
- Search: düğümü bul, komşu sayısı > 3 ise `searchCount`'a göre sırala ve ilk 3'ü yaz, değilse hepsini yaz; `searchCount++`.

## Detaylı Açıklamalar

- Bu oturum bir laboratuvar saatidir; asistan, üçüncü ödevin çözüm yöntemini slaytlar üzerinden anlattı. Ödevde her düğümü bir arama metni olan iki yönsüz graf verilir. Bir düğümün komşuları, o metni arayanların aradığı diğer metinlerdir. Hedef, iki grafı ortak metinler üzerinden birleştirmek ve bir arama yapıldığında benzer aramaları, en çok arananlar önce gelecek biçimde göstermektir.
- Yapılar şöyledir (ekrandan, 00:20:00):

  ```c
  typedef struct Node {
  char searchValue[50];
  int searchCount;
  struct Node *next;
  } Node;

  typedef struct Graph {
  int numOfVertex;
  Node **adjList;
  } Graph;
  ```

  Slayttaki örnek grafta A; B, C ve D'ye bağlıdır. Komşuluk tablosu A: B,C,D; B: A; C: A; D: A biçimindedir. Bellekte `adjList[0]` bağlı listesi A → B → C → D, `adjList[1]` B → A, `adjList[2]` C → A olur; her listenin başı (head) düğümün kendisidir (ekrandan, 00:25:00).
- Düğüm ekleme: yeni düğüm oluşturulup değeri atanır, listesi için yer ayrılır. Grafta en az bir düğüme bağlı olacağı varsayılır. Bağlanacak "ilişkili düğüm" metin karşılaştırmasıyla grafta bulunur. Yeni düğüm ilişkili düğümün listesine, ilişkili düğüm de yeni düğümün listesine eklenir ve düğüm sayısı bir artırılır. Örneğin önce A ile B bağlanır, sonra C de A'ya bağlanırsa A'nın listesinde B ve C bulunur, C'nin listesinde yalnızca A bulunur.
- Birleştirme örneği (ekrandan, 00:25:00): Graf 1 yukarıdaki A-B-C-D grafıdır. Graf 2'de F; B, C ve K'ye bağlıdır (F: B,C,K; B: F; C: F; K: F). Graf 1 sırayla gezilir. B bulunduğunda Graf 2'deki B'nin komşusu F, Graf 1'de olmadığından yeni düğüm olarak oluşturulur ve B ile bağlanır; B Graf 2'den silinir. C bulunduğunda komşusu F artık Graf 1'de olduğundan yalnızca C-F kenarı eklenir. F'ye gelindiğinde Graf 2'deki komşusu K Graf 1'de yoktur; K oluşturulup F'ye bağlanır. K'nin Graf 2'deki listesinde başka komşu kalmadığından bir şey yapılmaz. Sonuçta Graf 2 boşalır, Graf 1 altı düğümlü olur: A: B,C,D; B: A,F; C: A,F; D: A; K: F; F: B,C,K (ekrandan, 00:35:00).
- Sözde kod (ekrandan, 00:30:00):

  ```text
  Merge(graph1,graph2):
  i <- 0
  j <- 0
  while i<graph1.numOfVertex
      n1 <- graph1.adjList(i)
      while j<graph1.numOfVertex
          n2 <- graph1.adjList(j)
          if n2 has the same value with n1:
            while graph2.adjList(n2) is not NULL and element is not in graph1.adjList(n1)
              addToGraph(element.searchValue,graph1.count,n1)   //graph1.numOfVertex++
            delete n2 from graph2      // graph1.numOfVertex--
          j <- j+1
      i <- i+1
  Return graph1
  ```

  Asistan derste düzeltmeler yaptı: `j <- 0` ataması dış döngünün içinde, iç döngüye girmeden önce yapılmalıdır; `graph1.count` yerine `numOfVertex` olmalıdır; silme satırındaki yorum `graph2.numOfVertex--` olmalıdır. `addToGraph`, eklenen her yeni düğümde birinci grafın düğüm sayısını kendiliğinden bir artırır.
- Ders sonrası not: slaytta iç döngü `graph1.numOfVertex` ve `n2 <- graph1.adjList(j)` ile yazılmıştır. Anlatıma göre `n2` ikinci graftaki düğümdür; büyük olasılıkla iç döngünün `graph2.numOfVertex` ve `graph2.adjList(j)` üzerinden dönmesi kastedilmiştir. Örnek, python ile birleştirme adımları izlenerek doğrulandı ve slayttaki son tabloyla aynı sonucu verdi.
- Arama: birleşik grafın bütün düğümleri gezilir. Düğümün metni aranan metinle aynıysa, listesinde 3'ten fazla eleman varsa liste (arama sayısına göre) sıralanıp ilk 3 eleman, değilse bütün komşular yazdırılır. Ardından bulunan düğümün `searchCount`'u bir artırılır ve çağıran fonksiyona bilgi döndürülür. Hiç eşleşme yoksa böyle bir aramanın bulunmadığı bilgisi döndürülür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
