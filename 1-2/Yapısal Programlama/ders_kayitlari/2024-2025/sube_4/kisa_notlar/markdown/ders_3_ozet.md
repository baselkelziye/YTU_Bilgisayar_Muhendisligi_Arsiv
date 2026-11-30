# Ders 3 Çalışma Özeti

## Genel Konular

- Uygulama problemi: çalışan veritabanı (ekrandan, 00:15:00)
  - Bir şirketin çalışan bilgilerini saklayan ve yöneten bir program yazılır. Program bir menüyle çalışır: çalışan ekleme, isme göre arama, kayıt silme, bütün kayıtları listeleme ve sonunda dinamik olarak ayrılmış belleğin serbest bırakılması.
  - Çalışan bilgisi iki yapıyla tutulur: `Job` yapısı mesleği bir karakter dizisiyle tutar; `Person` yapısı ad ve yaşın yanında iş bilgisini `Job` yapısı üzerinden tutar.
  - Aynı problem iki veri yapısıyla çözülür: (1) dinamik dizi tabanlı "veritabanı" (kapasite dolunca iki katına çıkarılır), (2) her çalışanın ayrı bir düğümde (node) tutulduğu bağlı liste.
- Kodlamaya geçmeden önce plan yapmak
  - Problem gelince önce kaba bir akış/algoritma kurulur: hangi yapılar gerekecek, veriler nerede tutulacak, hangi işlemler yapılacak.
- `struct` ve `typedef`
  - `struct` farklı türdeki verileri (int, `char*`, başka yapıya işaretçi) tek bir yapı altında toplar.
  - `typedef` yapıya bir "lakap" verir; her tanımda `struct job` yazmak yerine `Job` yazılır. Böylece `main` kısa ve okunur kalır.
  - `Person` içinde `Job* job` alanı vardır: işaretçinin türü, gösterdiği adreste ne tür bir veri durduğunu söyler.
- Dizi tabanlı veritabanı yapısı (ekrandan, 00:20:00)
  - `Database` yapısı: `Person** Data`, `int peopleCount` (o an kaç kişi var), `int databaseCount` (kapasite).
  - `Data`, `Person*` (kişi adresleri) tutan dinamik bir dizidir. Bu yüzden türü çift işaretçidir: ilk işaretçiyle kişinin adresine, ikinci adımda kişinin alanlarına ulaşılır.
- Dinamik bellek fonksiyonları
  - `malloc` istenen kadar yer ayırır ama içini temizlemez; `calloc` ayırdığı yeri sıfırla doldurur.
  - `realloc` ayrılmış bir bloğun boyutunu değiştirir; kapasite dolunca dizi büyütmek için kullanılır.
  - `free` işi biten dinamik belleği geri verir.
- Kişi oluşturma: `initNewPerson` (ekrandan, 00:35:00)
  - `Person` ve `Job` için `malloc`, ad ve meslek dizgileri için `strlen(...)+1` baytlık `malloc` (+1, dizgi sonu `'\0'` için), sonra `strcpy` ile kopyalama, `newPerson->job = newJob` ile bağlama ve kişinin adresini döndürme.
  - Yapı değişkeninin alanına `.` ile, yapıya işaretçi üzerinden `->` ile erişilir.
- Ekleme, arama, silme, listeleme (dizi tabanlı)
  - Ekleme: `Data[peopleCount++] = newPerson;` sonra `peopleCount == databaseCount` ise kapasite iki katına çıkarılır ve `realloc` yapılır (ekrandan, 00:40:00).
  - Arama: `for` ile dizi gezilir, `strcmp(Data[i]->Name, Name) == 0` ise kişi yazdırılır ve indis döndürülür; bulunamazsa `-1` döner.
  - Silme: arama ile indis bulunur; silinen kişinin belleği serbest bırakılır, sonraki elemanlar birer sola kaydırılır (`Data[i] = Data[i+1]`) ve `peopleCount` bir azaltılır (ekrandan, 00:55:00).
  - Listeleme: `0`'dan `peopleCount`'a kadar her kişi yazdırılır. Program sonunda bütün veritabanı serbest bırakılır.
- Bağlı liste ile aynı problem (ekrandan, 01:10:00 ve 01:15:00)
  - Düğüm iki parçalıdır: veri kısmı (burada `Person*`) ve bir sonraki düğümün adresini tutan `next` işaretçisi. `next` kendi yapı türünü gösterir (`struct node*`).
  - Dizide elemanlar bellekte ardışıktır; bağlı listede düğümler bellekte herhangi bir yerde olabilir, adresleri bilindiği için ulaşılır.
  - `head` işaretçisi listenin ilk düğümünü gösterir; başlangıçta `NULL`'dır. Baş kaybedilirse listeye geri dönülemez.
- Bağlı liste işlemleri
  - Başa ekleme: `newNode->next = *head; *head = newNode;` (head en son güncellenir).
  - Sona ekleme: `newNode->next = NULL`; liste boşsa `head` yeni düğümü gösterir; değilse geçici `current` ile `current->next != NULL` olana kadar ilerlenir ve `current->next = newNode` yapılır.
  - Arama: `current` ile `NULL` olana kadar gezilir, `strcmp` ile adlar karşılaştırılır.
  - Silme: `current` ve `previous` birlikte ilerletilir. Bulunamazsa ileti verilir; `previous == NULL` ise silinen ilk düğümdür ve `*head = current->next`; değilse `previous->next = current->next`. Sonra kişinin ve düğümün belleği serbest bırakılır (ekrandan, 01:35:00).
  - Liste türleri: tek yönlü, çift yönlü (önceki ve sonraki işaretçisi), dairesel (son düğüm başı gösterir).
- Ek konu: kendi başlık dosyalarımız ve makrolar (ekrandan, 01:45:00)
  - `menu.h` ve `calculation.h` adlı iki başlık dosyası `#include "menu.h"` biçiminde eklenir.
  - Başlık dosyası `#ifndef AD` / `#define AD` / `#endif` korumasıyla yazılır; içinde `MENU` gibi bir makro ve toplama, çıkarma, çarpma, bölme yapan makro fonksiyonlar tanımlanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- `main` olabildiğince kısa tutulmalı
  - Tekrarlanan işler fonksiyonlara taşınır; menünün kendisi bile bir fonksiyon olabilirdi.
- Çift işaretçi kullanımının sebebi "en önemli kısım" olarak vurgulandı
  - `Data` kişi adreslerini tutan bir dizidir; bir adımda kişinin adresine, ikinci adımda kişinin verisine gidilir.
- Fonksiyonun dönüş türü ile `return` edilen değerin türü aynı olmalı
  - `void` fonksiyonda `return;` yalnız "fonksiyondan çık" anlamına gelir, değer döndürmez.
- Atamada son ek `++`
  - `Data[peopleCount++] = newPerson;` önce eski indise atar, sonra sayacı artırır. Ön ek (`++peopleCount`) olsaydı önce artırıp sonraki indise atardı.
- Silme en kritik işlemdir
  - C'de işaretçiyle belleğin neredeyse her yerine erişilebilir; dikkatsiz silme istenmeyen bir alanı bozabilir. Silinen veri `free` edilmeli, sayaç güncellenmeli.
- Bağlı listede `head` asla kaybedilmemeli
  - Gezinme ve arama için geçici `current` işaretçisi kullanılır; başa eklemede `head` en son güncellenir.
- Gerçek uygulamalarda arama ad yerine benzersiz bir kimlikle (ID) yapılır
  - Adlar, yaşlar, meslekler aynı olabilir; burada kısalık için ad kullanıldı.

## Kısa Tekrar Notları

- `typedef struct job { char* Name; } Job;` yapıya kısa ad verir.
- `Person` içindeki `Job* job` alanı ayrı oluşturulan `Job` yapısına bağlanır.
- `Database`: `Person** Data`, `peopleCount`, `databaseCount`.
- `malloc` içini temizlemez, `calloc` sıfırlar, `realloc` boyut değiştirir, `free` serbest bırakır.
- Dizgi için `strlen(s)+1` bayt ayrılır, `strcpy` ile kopyalanır.
- Yapı değişkeninde `.`, yapı işaretçisinde `->`.
- Kapasite dolunca: `databaseCount *= 2` ve `realloc(Data, databaseCount*sizeof(Person*))`.
- `strcmp` iki dizge eşitse `0` döndürür.
- Dizide silme: belleği serbest bırak, sola kaydır, sayacı azalt.
- Bağlı liste düğümü: veri + `next`; son düğümün `next`'i `NULL`.
- Başa ekleme: `newNode->next = *head; *head = newNode;`
- Sona ekleme: sona kadar `current` ile git, `current->next = newNode`.
- Silme: `previous == NULL` ise `*head = current->next`, değilse `previous->next = current->next`; sonra `free`.
- Başlık dosyası koruması: `#ifndef` / `#define` / `#endif`.

## Detaylı Açıklamalar

- Bu oturum dersin üçüncü uygulama (problem çözümü) oturumuydu. Önceden paylaşılan problem metni üzerinden çalışan veritabanı uygulaması iki farklı veri yapısıyla, hazır kod üzerinde satır satır anlatıldı. Kodlar Dev-C++ ortamında gösterildi, işaretçi ilişkileri bir tablo ve beyaz tahta çizimleriyle açıklandı.
- Dizi tabanlı çözümde `Database` yapısı bir "kayıt defteri" gibi düşünülür: kaç kişi olduğu, kapasitesi ve kişilerin adresleri. Ekranda gösterilen tabloda sütunlar "kaç kişi", "kapasitesi" ve `Person**` idi; `Person**` sütununun hücrelerinde `1000`, `2000` gibi örnek adresler duruyordu (ekrandan, 00:25:00). Bir hücre `Person* -> 1000` biçiminde, yani "bu hücrede 1000 adresindeki kişiyi gösteren bir `Person*` var" diye işaretlendi (ekrandan, 00:50:00). Başlangıçta kapasite 1, kişi sayısı 0'dır ve `Data` şu satırla ayrılır (ekrandan, 00:30:00):

  ```c
  personDatabase.databaseCount=1;
  personDatabase.peopleCount=0;
  personDatabase.Data=(Person**) malloc(personDatabase.databaseCount*sizeof(Person*));
  ```

- `main` içinde `personDatabase` düz bir yapı değişkeni olduğundan alanlarına `.` ile erişilir. Fonksiyonlara ise `&personDatabase` diye adresi gönderilir; fonksiyon içinde `personDatabase->peopleCount` gibi `->` kullanılır. `newPerson` zaten bir işaretçi olduğu için adres işareti olmadan gönderilir.
- Silme anlatımı beyaz tahtada `1000, 2000, 3000, 4000` adreslerini tutan bir diziyle yapıldı: `2000` silinince `3000` ve `4000` birer sola kayar ve dizi `1000, 3000, 4000` olur (ekrandan, 00:55:00 ve 01:10:00).
- Bağlı liste çiziminde `Data | Next` biçiminde iki bölmeli bir düğüm, ilk düğümün `Next` bölmesinde `2000` yazılı olduğu ve bu adresin ikinci düğümü gösterdiği çizildi; listenin başını gösteren `Head` ayrıca işaretlendi (ekrandan, 01:15:00 ve 01:20:00). Son düğümün `next` alanında `Null` yazar; liste gezilirken bu değer görülünce sona gelindiği anlaşılır (ekrandan, 01:25:00).
- Bağlı liste silme kodu ekranda şöyleydi (ekrandan, 01:35:00):

  ```c
  if (current == NULL) {
      printf("Person Cannot Be Deleted: Not Found\n");
      return;
  }
  if (previous == NULL) {
      *head = current->next;
  } else {
      previous->next = current->next;
  }
  FreePerson(current->person);
  free(current);
  ```

- Ders sonrası not: Anlatımda `malloc`'un ayırdığı yerde "başka bir programın bıraktığı veriler" olabileceği söylendi. Büyük olasılıkla doğrusu şudur: modern işletim sistemleri başka süreçlerden gelen sayfaları sıfırlayarak verir; `malloc` ile alınan blokta görülen rastgele değerler genelde aynı programın daha önce kullanıp serbest bıraktığı bellekten kalır. Pratik sonuç aynıdır: `malloc` ile ayrılan yerin içeriğine güvenilmez.
- Ders sonrası not: `strcpy` için "önce string olup olmadığını kontrol ediyor" dendi. `strcpy` böyle bir denetim yapmaz; kaynağı `'\0'` görene kadar hedefe kopyalar. Hedefte yeterli yer olduğunu programcı sağlamalıdır (burada `strlen(...)+1` ile ayrılmasının sebebi budur).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
