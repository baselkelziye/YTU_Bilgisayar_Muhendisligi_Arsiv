# Ders 3 Genişletilmiş Notu: Uygulama 3: Çalışan Veritabanı (Dinamik Dizi ve Bağlı Liste)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Uygulama Problemi
- 2. Kodlamadan Önce Plan
- 3. struct, typedef ve Yapı İşaretçileri
- 4. Dizi Tabanlı Veritabanı Yapısı ve Çift İşaretçi
- 5. main, Dinamik Bellek ve Menü
- 6. Yeni Kişi Oluşturma: initNewPerson
- 7. Kişiyi Yazdırma ve void Fonksiyonlarda return
- 8. Veritabanına Ekleme ve Kapasiteyi İkiye Katlama
- 9. İsme Göre Arama
- 10. Dizi Tabanlı Silme, Listeleme ve Belleği Serbest Bırakma
- 11. Bağlı Liste Kavramı
- 12. Bağlı Liste ile Ekleme: Başa ve Sona
- 13. Bağlı Listede Arama ve Silme
- 14. Bağlı Liste Türleri
- 15. Ek Konu: Kendi Başlık Dosyalarımız ve Makrolar
- Örnek Sorular

## 1. Uygulama Problemi

Bu oturum dersin üçüncü uygulama (problem çözümü) oturumuydu. Çözülecek problemin metni öğrencilerle önceden paylaşılmıştı; oturumda bu metin ekranda okunarak başlandı (ekrandan, 00:15:00). Metin şöyledir:

> Bir şirketin çalışan bilgilerini saklamak ve yönetmek amacıyla iki farklı veri yapısı kullanılarak gerçekleştirilecek bir veritabanı uygulaması geliştiriniz. Program, bir menü üzerinden çalışarak, kullanıcıya çalışan ekleme, isme göre arama, kaydın silinmesi, tüm kayıtların listelenmesi ve en sonda dinamik olarak tahsis edilmiş belleğin serbest bırakılması işlemlerini sunacaktır.
>
> Veritabanında, çalışan bilgilerini tutmak için iki struct kullanılacaktır:
>
> - **Job struct:** Çalışanın meslek bilgisini temsil eden bir karakter dizisini içerecektir.
> - **Person struct:** Çalışanın adını ve yaşını tutmanın yanında, ilgili iş bilgisini saklamak için Job yapısına sahip olacaktır.
>
> **1. Array Tabanlı Yaklaşım (Database ile):** Şirketin çalışanları, Person tipindeki verilerin tutulduğu dinamik bir array içerisinde saklanacaktır. Başlangıçta belirli bir kapasiteyle oluşturulan array, kayıt eklemesi sırasında dolarsa, kapasitesini otomatik olarak iki katına çıkaracak şekilde yeniden boyutlandırılacaktır.
>
> **2. Linked List Tabanlı Yaklaşım:** Aynı işlevselliği, çalışan bilgilerini bir array üzerinde değil de, linked list yapısı kullanarak gerçekleştirin. Bu versiyonda her çalışan bilgisi, Person verisine sahip ayrı bir node ile tutulacaktır. Veri ekleme ya da silme işlemlerinde array tabanlı yönteme göre farklı algoritmik yaklaşımlar gerekecektir.

Metnin devamında dinamik bellek işlemlerinin `malloc`, `calloc`, `realloc` ile, silme ve temizliğin `free` ile yapılması istendiği altyazıdan anlaşılıyor. <!-- BELİRSİZ: metnin ekranda görünmeyen son satırları karelerde okunmadı; altyazıda "malloc, calloc, realloc ... free ile" geçiyor. -->

Özetle bir şirketin çalışanlarının bilgilerini ve iş bilgilerini tutan küçük bir veritabanı yazılacaktır. Aynı işlemler iki kez yapılır: önce dinamik dizi tabanlı bir "veritabanı" yapısıyla, sonra bağlı listeyle. Amaç, aynı işlevi farklı veri yapılarıyla gerçekleştirmenin farkını görmektir.

Oturumda hazır kod Dev-C++ ortamında satır satır anlatıldı. Projede `database.c` (dizi tabanlı çözüm), `linked_list.c` (bağlı liste çözümü) ve ek konu için `menu.h`, `calculation.h`, `header.c` dosyaları vardı (ekrandan, 00:20:00). İşaretçi ilişkileri ayrıca bir hesap tablosunda ve beyaz tahtada çizildi.

## 2. Kodlamadan Önce Plan

Koda geçmeden önce bir tavsiye verildi: önünüze ne tür bir problem gelirse gelsin, karmaşık ya da basit, önce kafanızda bir akış diyagramı kurun. Problemi kabaca hangi adımlarla çözeceğinizi koda geçmeden planlayın.

Bu problem için plan şöyle kuruldu: bir kişi ve bir iş var, bunlar için `struct`'lar oluşturulacak. Kişilerin dinamik bir dizide tutulması isteniyor; o hâlde kişilerin adreslerini tutan bir dizi gerekir, yani `Person*` türünden elemanları olan bir dizi. Sonra her kişinin alanları dinamik bellekle oluşturulacak; kişiler eklenecek, aranacak, silinecek.

## 3. struct, typedef ve Yapı İşaretçileri

### 3.1 struct neden kullanılır?

Bir programda `int`, `char` ya da bunların dizilerini tanımlarız; ama her biri yalnız kendi türünde veri tutar. `struct` ise tek bir yapı içinde farklı türde birçok alanı bir araya getirir: `char*`, `int*`, düz `int`, hatta başka bir yapıya işaretçi. Bütün programlama dillerinde amaç, `main`'i olabildiğince az satırla tutmak ve işleri anlamlı yapılara, fonksiyonlara dağıtmaktır; `struct` bunun araçlarından biridir.

### 3.2 typedef: yapıya lakap takmak

Yapı iki şekilde tanımlanabilir: yalnız `struct job { ... };` yazmak ya da `typedef` kullanmak. `typedef` bir lakap takma gibidir. `typedef` olmadan her değişken tanımında `struct job x;` gibi iki kelime yazmak gerekir. `typedef` ile "her `struct job` yazmam gereken yerde sondaki adı kullan" denir ve yalnız `Job x;` yazılır. Bu hem satırı kısaltır hem okunurluğu artırır.

Ekrandaki tanımlar şöyleydi (ekrandan, 00:20:00):

```c
#include<stdio.h>
#include<stdlib.h>
#include<string.h>

typedef struct job{
    char* Name;
}Job;

typedef struct Person{
    int Age;
    char* Name;
    Job* job;
}Person;

typedef struct database{
    Person** Data;
    int peopleCount;
    int databaseCount;
}Database;
```

`Job` yapısı, problemde istendiği gibi mesleği tutan bir karakter dizisinden (`char* Name`) oluşur. `Person` yapısı ad (`char* Name`) ve yaşın (`int Age`) yanında iş bilgisini tutar. İş bilgisi düz bir karakter dizisi olarak değil, ayrı oluşturulmuş bir `Job` yapısının adresi olarak tutulur: `Job* job`.

### 3.3 İşaretçinin türü ne anlatır?

İşaretçinin türü, gösterdiği adreste ne tür bir veri durduğunu söyler. `int*` "bu adreste bir tamsayı var" demektir. `Job*` de "bu adreste `Job` türünde bir yapı var" demektir. Böylece `Person` içinden bu adres sayesinde kişinin iş bilgisine ulaşılabilir.

## 4. Dizi Tabanlı Veritabanı Yapısı ve Çift İşaretçi

### 4.1 Veritabanı nedir?

Veritabanı kısaca verilerin saklandığı yerdir; bir Excel tablosu ya da bir kayıt defteri gibi düşünülebilir (ayrıntısı ileriki yıllarda ayrı bir derste görülür). Bu veritabanında üç bilgi önemlidir: o an kaç kişi kayıtlı olduğu, veritabanının kapasitesi ve kişilerin kendisi.

Bu anlatım bir hesap tablosunda gösterildi: sütun başlıkları "kaç kişi", "kapasitesi" ve `Person**` idi; `Person**` sütununun altındaki hücrelere örnek adresler olarak `1000` ve `2000` yazıldı (ekrandan, 00:25:00).

### 4.2 Kişiler değil, kişilerin adresleri

Veritabanında kişiler doğrudan (örneğin adlarıyla) tutulmaz. Her kişi ayrı bir `Person` nesnesidir ve bellekte bir yerde durur. Veritabanı bu nesnelerin adreslerini tutar; yani her hücre `Person*` türündedir. Örneğin bir hücre "1000 adresindeki kişi", diğeri "2000 adresindeki kişi" olur. Bu, tabloda `Person* -> 1000` biçiminde işaretlendi (ekrandan, 00:50:00).

### 4.3 Neden çift işaretçi (Person**)?

Bu kısım oturumda "en önemli kısım" olarak vurgulandı ve iki kez anlatıldı.

`Data`, içinde `Person*` değerleri olan bir dizidir. Dizi de dinamik olarak oluşturulacağı için `Data` bu dizinin başını gösteren bir işaretçidir. Böylece iki aşama vardır:

- Birinci aşamada `Data` üzerinden dizideki bir hücreye, yani bir kişinin adresine ulaşılır (`Data[i]`, türü `Person*`).
- İkinci aşamada bu adres üzerinden kişinin alanlarına ulaşılır (`Data[i]->Name`, `Data[i]->Age`).

Bu yüzden `Data`'nın türü `Person**` olarak tanımlanır.

> **Hocanın vurgusu:** `Person**` kullanımı bu çözümün en önemli noktasıdır: ilk işaretçiyle kişinin adresine, ikinci işaretçiyle kişinin verisine gidilir.

Diğer iki alan sayaçtır: `peopleCount` veritabanında o an kaç kişi olduğunu, `databaseCount` veritabanının toplam kapasitesini tutar. Problem metni kapasite dolunca iki katına çıkarılmasını istediği için kapasitenin ayrıca izlenmesi gerekir.

## 5. main, Dinamik Bellek ve Menü

### 5.1 Değişkenler ve başlangıç değerleri

`main` başlangıcı ekranda şöyleydi (ekrandan, 00:30:00):

```c
int main(){
    int peopleCount=0;
    int databaseCount=1;
    Database personDatabase;
    int exitControl=1;
    int cho;
    char Name[100];
    char jobName[100];
    int Age;
    Person* newPerson;
    personDatabase.databaseCount=1;
    personDatabase.peopleCount=0;
    personDatabase.Data=(Person**) malloc(personDatabase.databaseCount*sizeof(Person*));

    while(exitControl){
        printf("Choose Action:\n");
        printf("1 For Adding\n");
        printf("2 For Searching\n");
        ...
```

Başlangıçta veritabanında 0 kişi vardır, kapasite 1'dir. `Name` ve `jobName` kullanıcıdan okunan değerler için geçici dizilerdir; zaten bir kez kullanılıp kişinin kendi dinamik alanlarına kopyalanacakları için bunları ayrıca dinamik açmaya gerek görülmedi. `newPerson`, oluşturulacak kişinin adresini tutacak `Person*` türünden bir değişkendir.

`personDatabase` bir yapı değişkeni olduğu için alanlarına nokta ile erişilir: `personDatabase.Data`, `personDatabase.peopleCount`, `personDatabase.databaseCount`. Sayaçlar tamsayı olduğu için başlangıç değerleri doğrudan atanır.

### 5.2 malloc, calloc ve realloc

`Data` dinamik bellekte açılır: kapasite kadar `Person*` sığacak yer `malloc` ile ayrılır (`databaseCount * sizeof(Person*)`; başlangıçta 1 eleman).

`malloc` ile `calloc` arasındaki fark da kısaca açıklandı. `malloc` istenen kadar yeri ayırır ama içini temizlemez; o alan daha önce kullanılmış olabilir ve hiçbir şey yazmadan okursanız anlamsız değerler görebilirsiniz. `calloc` da yer ayırır ama içini sıfırla doldurur: "sana ayırdım ve içini de boşalttım" gibi. Bu programda alanın içi zaten hemen doldurulacağı için bu fark sorun yaratmaz. `realloc` ise ayrılmış bir alanın boyutunu değiştirmek için kullanılır (Bölüm 8).

> **Ders sonrası not:** Anlatımda `malloc` ile ayrılan yerde "başka bir programın kullanıp bıraktığı veriler" olabileceği söylendi. Büyük olasılıkla doğrusu şudur: modern işletim sistemleri başka süreçlerden gelen bellek sayfalarını sıfırlayarak verir; `malloc` bloğunda görülen rastgele değerler genelde aynı programın daha önce kullanıp serbest bıraktığı bellekten kalır. Pratik sonuç değişmez: `malloc` ile ayrılan yerin içeriğine güvenilmez.

### 5.3 Menü

Problem bir menü istediği için akla hemen `switch-case` gelir: kullanıcı 1'i seçerse ekleme, 2'yi seçerse arama, sonra silme, listeleme ve çıkış. Seçim okunur ve `switch` ile ilgili duruma girilir. Veritabanı başta boş olduğu için önce ekleme yapılır: kişinin adı, yaşı ve iş adı kullanıcıdan alınır.

Menünün de bir fonksiyona taşınabileceği, bunun daha şık olacağı söylendi; burada görülmesi amacıyla `main` içinde bırakıldı. Genel ilke yine aynıdır: sürekli yapılan işler `main`'e doldurulmaz, fonksiyonlara konur ve çağrılır.

## 6. Yeni Kişi Oluşturma: initNewPerson

Kişiyi veritabanına kaydetmeden önce kişi nesnesinin oluşturulması, bilgilerinin bellekte bir yere yazılması gerekir. Bunun için `initNewPerson` fonksiyonu yazıldı. Fonksiyona ad, yaş ve iş adı verilir; fonksiyon oluşturduğu kişinin adresini döndürür ve bu adres `main`'deki `newPerson` değişkenine atanır.

Ekrandaki kod (ekrandan, 00:35:00):

```c
Person* initNewPerson(char *Name, int Age, char* jobName){

    Person* newPerson=(Person*) malloc(1*sizeof(Person));
    Job* newJob=(Job*) malloc(1*sizeof(Job));

    newPerson->Name=(char*) malloc((strlen(Name)+1)*sizeof(char));
    strcpy(newPerson->Name,Name);

    newJob->Name=(char*) malloc((strlen(jobName)+1)*sizeof(char));
    strcpy(newJob->Name,jobName);

    newPerson->job=newJob;   /* (ekranda yarı görünüyor, altyazıdan doğrulandı) */

    newPerson->Age=Age;
    ...
    return newPerson;
}
```

### 6.1 Dönüş türü ve return

Fonksiyonun adından önce yazılan tür ne ise `return` ile döndürülen değerin türü de o olmalıdır. Burada `main` bir `Person*` beklediği için fonksiyonun dönüş türü `Person*`'dır ve sonunda `newPerson` döndürülür.

> **Hocanın vurgusu:** Fonksiyonlardaki en önemli kurallardan biri: fonksiyon adından önce yazdığınız tür neyse `return`'de döndürdüğünüz değişkenin türü de o olmalıdır.

### 6.2 Yapı ve işaretçi için bellek

Önce `Person` ve `Job` yapıları için `malloc` ile yer açılır. `sizeof(Person)` ve `sizeof(Job)`, yapının bellekte kapladığı boyut kadar yer ayrılmasını sağlar.

### 6.3 Nokta mı, ok mu?

Yapı alanlarına normalde nokta ile erişildiği hatırlatıldı; burada ise `->` kullanılıyor. Sebebi: yapı doğrudan kendi türünde bir değişken olarak tanımlandıysa alanlarına `.` ile, bir işaretçi üzerinden ulaşılıyorsa `->` ile erişilir. `newPerson` bir `Person*` olduğu için `newPerson->Name` yazılır.

### 6.4 Dizgi için strlen + 1

`Name` alanı bir `char*`'dır, yani dinamik bir karakter dizisi olacaktır. Tek bir karakter için bir bayt yeterlidir ama burada bir kelime saklanır. Bir dizge bellekte harf harf tutulur ve sonunda kelimenin bittiğini gösteren `'\0'` karakteri bulunur. Örneğin dört harfli bir ad için dört harf ve bir de bitiş karakteri gerekir. Bu yüzden `strlen(Name)+1` karakter kadar yer açılır.

### 6.5 strcpy ile kopyalama

Yer açıldıktan sonra içinin doldurulması gerekir. Parametreyle gelen dizi aslında başlangıç adresidir (`char*`). `strcpy(hedef, kaynak)` iki adresi alır ve sağdaki dizgiyi, bitiş karakterine kadar, soldaki adrese karakter karakter kopyalar. Böylece tek tek `[0]`, `[1]` diye atama yapmaya gerek kalmaz. Aynı işlem meslek adı için `newJob->Name` üzerinde tekrarlanır.

> **Ders sonrası not:** Anlatımda `strcpy`'nin "önce string olup olmadığını kontrol ettiği" söylendi. `strcpy` böyle bir denetim yapmaz; kaynağı `'\0'` görene kadar hedefe kopyalar. Hedefte yeterli yer bulunduğunu programcı sağlamalıdır; `strlen(...)+1` ile yer ayrılmasının sebebi budur.

### 6.6 Yaş ve iş bağlantısı

Yaş tek bir değer olduğu için doğrudan atanır: `newPerson->Age=Age;`.

Son adım, oluşturulan işin bu kişiye ait olduğunu göstermektir: `newPerson->job = newJob;`. `Person` yapısı `job` alanında bir `Job*` bekliyordu; `newJob` da bellekte oluşturulan `Job` yapısının adresidir. Artık kişinin adı, yaşı ve kendisine ait işin adresi bilinir; iş bilgisiyle ilgili bir işlem gerektiğinde bu işaretçiyle oraya gidilir.

## 7. Kişiyi Yazdırma ve void Fonksiyonlarda return

Kişinin gerçekten doğru oluşturulduğunu ve adresiyle bilgilerine ulaşılabildiğini görmek için `PrintPerson` yazıldı. Ekrandaki kod (ekrandan, 00:40:00):

```c
void PrintPerson(Person *person){
    if (person == NULL || person->Name == NULL || person->job == NULL || person->job->Name == NULL) {
        printf("Invalid Person data.\n");
        return;
    }
    printf("Name: %s, Age: %d, Job: %s\n",person->Name,person->Age,person->job->Name);
}
```

<!-- BELİRSİZ: if koşulunun son kısmı ekranın sağından taşıyor ("person->jo..."); son terimin person->job->Name == NULL olduğu bağlamdan çıkarıldı. -->

Önce bir denetim yapılır: kişi ya da alanlarından biri `NULL` ise "geçersiz kişi" yazılır. Bu denetimin ne kadar ayrıntılı olacağı programcının tercihidir; yalnız `person == NULL`'a bakmak da düşünülebilir. Sonra ad, yaş ve önce `job`'a, oradan da `job->Name`'e gidilerek meslek yazdırılır.

`void` fonksiyonların durumu da açıklandı. Fonksiyon adından önce `void` dışında bir tür yazılırsa o türde bir değer döndürülmelidir. `void` yazılırsa bir değer döndürmeye gerek yoktur. Bu fonksiyonda görülen `return;` bir değer döndürmez; "istenmeyen bir koşul oluştu, fonksiyondan burada çık" anlamına gelir.

`FreePerson` fonksiyonu da aynı dosyada, kişinin bütün dinamik alanlarını serbest bırakacak şekilde tanımlıydı (ekrandan, 00:40:00):

```c
    free(person->Name);
    free(person->job->Name);
    free(person->job);
    free(person);
```

Sıra önemlidir: önce içteki dizgiler ve `job` yapısı, en son kişinin kendisi serbest bırakılır. Kişi önce serbest bırakılsaydı `person->job`'a artık güvenle erişilemezdi.

## 8. Veritabanına Ekleme ve Kapasiteyi İkiye Katlama

Kişi oluşturulup yazdırıldı ama henüz veritabanına eklenmedi. Bunun için `AddNew` fonksiyonu yazıldı. Ekrandaki kod (ekrandan, 00:40:00):

```c
void AddNew(Database *personDatabase,Person* newPerson){
    personDatabase->Data[personDatabase->peopleCount++]=newPerson;
    if (personDatabase->peopleCount==personDatabase->databaseCount){
        personDatabase->databaseCount*=2;
        personDatabase->Data=(Person**)realloc(personDatabase->Data,personDatabase->databaseCount*sizeof(Person*));
    }
}
```

<!-- BELİRSİZ: realloc satırının sonu ekranın sağından taşıyor ("personDatabase->dat..."); ikinci argümanın databaseCount*sizeof(Person*) olduğu altyazıdaki anlatımdan çıkarıldı. -->

### 8.1 Neden adres gönderiliyor?

`main`'de `personDatabase` işaretçi değil, düz bir yapı değişkenidir. Fonksiyon bu yapının üzerinde değişiklik yapacağı için adresi gönderilir: `AddNew(&personDatabase, newPerson)`. Fonksiyon bu adresi `Database*` türünden bir parametreyle alır. `newPerson` ise zaten bir işaretçi olduğu için `&` olmadan gönderilir.

### 8.2 Son ek ++ ile atama

Bu satır oturumda öğrencilere bir soru olarak soruldu: `Data[peopleCount++] = newPerson;` ifadesinde `peopleCount` 0 iken kişi 0. indise mi, 1. indise mi atanır?

Cevap: 0. indise. Atama sırasında son ek `++` görülürse önce mevcut değer (0) kullanılır, `Data[0]`'a `newPerson` atanır, sonra `peopleCount` bir artırılır. `Data[++peopleCount]` yazılsaydı önce sayaç 1 olur, kişi `Data[1]`'e atanırdı; burada bu istenmez. Aynı iş iki ayrı satırla da yapılabilirdi (`Data[peopleCount] = newPerson; peopleCount++;`), ama bu kısa yazım programlamada çok görülür.

### 8.3 Kapasite dolunca

Problem metni, dizi dolarsa kapasitenin iki katına çıkarılmasını istiyordu (ekrandan, 00:45:00). Ekleme sonrasında `peopleCount == databaseCount` ise dizi dolmuştur. Bu durumda `databaseCount` iki katına çıkarılır. Ama yalnız sayıyı ikiyle çarpmak bellekteki alanı büyütmez; `malloc` ile ayrılmış `Data` bloğunun boyutu da artırılmalıdır. Bunun için `realloc` kullanılır: ilk parametre genişletilecek blok (`Data`), ikinci parametre yeni boyuttur (yeni kapasite çarpı `sizeof(Person*)`).

Başlangıçtan izlenirse (kapasite 1): ilk kişi `Data[0]`'a yazılır, sayaç 1 olur, 1 == 1 olduğu için kapasite 2'ye çıkar. İkinci kişi `Data[1]`'e yazılır, sayaç 2 olur, kapasite 4'e çıkar. Üçüncü kişiden sonra sayaç 3, kapasite 4 kalır (ara adım eklendi; ajanın derlediği sürümle doğrulandı).

Ekleme bittikten sonra kişi sayısı ve kapasite `printf` ile yazdırılır ve menünün birinci seçeneği tamamlanır.

## 9. İsme Göre Arama

Gerçek uygulamalarda arama ad ile yapılmaz; her kişiye benzersiz bir kimlik (ID) verilir, tıpkı kimlik numarası ya da okul numarası gibi. Adlar, yaşlar, meslekler aynı olabilir. Burada kısalık için ekstra bir alan açılmadı ve arama adla yapıldı.

`SearchDatabase` fonksiyonu veritabanının adresini ve aranan adı (`char*`) alır. Veritabanında o an kaç kişi varsa (örneğin 3) o kadar dönen bir `for` döngüsüyle her `Data[i]` adresine gidilir, oradan kişinin `Name` alanı alınır ve aranan adla karşılaştırılır.

Karşılaştırma `strcmp` ile yapılır: iki dizgiyi karakter karakter karşılaştırır, aynıysa `0` döndürür. Burada çift işaretçinin anlamı yine görülür: `Data[i]` ilk adımda kişinin adresidir, `Data[i]->Name` ikinci adımda o adresteki kişinin adıdır.

Eşleşme bulunursa kişi `PrintPerson(Data[i])` ile yazdırılır ve bulunduğu indis `i` döndürülür; bulunamazsa `-1` döndürülür. Bu indis bir tür kimlik gibi düşünülebilir ve silmede kullanılır. <!-- BELİRSİZ: SearchDatabase'in kodu karelerde görülmedi; yapı altyazıdaki anlatımdan kuruldu. -->

## 10. Dizi Tabanlı Silme, Listeleme ve Belleği Serbest Bırakma

### 10.1 Silme neden kritik?

Silme işleminin bütün programlamada en önemli işlerden biri olduğu vurgulandı. Veritabanına gereksiz bir kayıt eklemek çoğu zaman ana yapıyı bozmaz, çünkü ekleme genellikle sona yapılır. Ama silmede, özellikle C'de, belleğe doğrudan adresle ulaşıldığı için dikkatli olunmalıdır. C'de işaretçiyle belleğin neredeyse her yerine erişilebilir; bu bir avantajdır ama dikkatsiz davranılırsa istenmeyen bir alana erişip onu değiştirmek ya da silmek mümkündür.

> **Hocanın vurgusu:** Silme işlemi çok önemlidir; C'de yanlış bir adrese erişmek istenmeyen verileri bozabilir.

### 10.2 Silme adımları

`DeletePerson` yine veritabanının adresini ve silinecek kişinin adını alır. Önce `SearchDatabase` ile kişinin indisi bulunur (kodda bu değişkenin adı "konum" anlamında bir addır). Arama `-1` döndürdüyse böyle bir kişi yoktur, ileti verilip `return` ile çıkılır.

Kişi bulunduysa beyaz tahtadaki örnek kullanıldı (ekrandan, 00:55:00): dizide `1000, 2000, 3000, 4000` adresleri olsun ve `2000` adresindeki kişi silinsin. Silinen yer boş kalamaz; `3000` onun yerine, `4000` de `3000`'in yerine kayar. Sonuç `1000, 3000, 4000` olur (ekrandan, 01:10:00). Bu kaydırma, bulunan konumdan başlayan bir `for` döngüsüyle `Data[i] = Data[i+1]` atamasıyla yapılır.

Silinen kişi dinamik bellekte saklandığı için `free` edilmelidir; yoksa bellekte kullanılmayan ama geri verilmemiş bir alan kalır. Son olarak `peopleCount` bir azaltılır; bu adımın unutulmaması özellikle hatırlatıldı.

> **Ek bilgi (derste anlatılmadı):** Kaydırma döngüsü silinen kişinin adresinin üzerine yazdığı için, `free` işlemi kaydırmadan önce yapılmalı ya da adres önceden bir değişkende saklanmalıdır. Aksi hâlde silinen kişinin adresi kaybolur ve bellek sızıntısı oluşur.

### 10.3 Listeleme ve program sonu

`ListDatabase`, arama gibi tek bir kişiyi değil, o an veritabanında kim varsa hepsini yazdırır: 0'dan `peopleCount`'a kadar her kişi için `PrintPerson` çağrılır. Çıkış seçeneğinde `exitControl` 0 yapılır ve döngüden çıkılır; geçersiz seçimde (`default`) bir uyarı yazılır. En önemli kısım olarak, iş bittikten sonra bütün veritabanı `free` edilir ve ayrılan bütün alanlar belleğe geri verilir.

### 10.4 Dizi tabanlı çözümün tamamı (ajan tarafından birleştirildi)

Aşağıdaki program, ekranda görülen parçalarla altyazıda anlatılan ama ekranda görülmeyen kısımların (`SearchDatabase`, `DeletePerson`, `ListDatabase`, menünün devamı) birleştirilmesiyle ajan tarafından kurulmuştur; derste gösterilen dosyanın birebir kopyası değildir. `gcc -Wall` ile derlendi ve küçük bir girdiyle çalıştırıldı.

```c
#include<stdio.h>
#include<stdlib.h>
#include<string.h>

typedef struct job{ char* Name; }Job;
typedef struct Person{ int Age; char* Name; Job* job; }Person;
typedef struct database{ Person** Data; int peopleCount; int databaseCount; }Database;

Person* initNewPerson(char *Name, int Age, char* jobName){
    Person* newPerson=(Person*) malloc(1*sizeof(Person));
    Job* newJob=(Job*) malloc(1*sizeof(Job));
    newPerson->Name=(char*) malloc((strlen(Name)+1)*sizeof(char));
    strcpy(newPerson->Name,Name);
    newJob->Name=(char*) malloc((strlen(jobName)+1)*sizeof(char));
    strcpy(newJob->Name,jobName);
    newPerson->job=newJob;
    newPerson->Age=Age;
    return newPerson;
}

void FreePerson(Person* person){
    free(person->Name); free(person->job->Name);
    free(person->job);  free(person);
}

void PrintPerson(Person *person){
    if (person == NULL || person->Name == NULL || person->job == NULL || person->job->Name == NULL){
        printf("Invalid Person data.\n");
        return;
    }
    printf("Name: %s, Age: %d, Job: %s\n",person->Name,person->Age,person->job->Name);
}

void AddNew(Database *personDatabase,Person* newPerson){
    personDatabase->Data[personDatabase->peopleCount++]=newPerson;
    if (personDatabase->peopleCount==personDatabase->databaseCount){
        personDatabase->databaseCount*=2;
        personDatabase->Data=(Person**)realloc(personDatabase->Data,
                              personDatabase->databaseCount*sizeof(Person*));
    }
}

int SearchDatabase(Database *personDatabase, char* Name){
    int i;
    for(i=0;i<personDatabase->peopleCount;i++)
        if(strcmp(personDatabase->Data[i]->Name,Name)==0){
            PrintPerson(personDatabase->Data[i]);
            return i;
        }
    return -1;
}

void DeletePerson(Database *personDatabase, char* Name){
    int i, position=SearchDatabase(personDatabase,Name);
    if(position==-1){ printf("Person not found\n"); return; }
    FreePerson(personDatabase->Data[position]);
    for(i=position;i<personDatabase->peopleCount-1;i++)
        personDatabase->Data[i]=personDatabase->Data[i+1];
    personDatabase->peopleCount--;
}

void ListDatabase(Database *personDatabase){
    int i;
    for(i=0;i<personDatabase->peopleCount;i++) PrintPerson(personDatabase->Data[i]);
}

int main(){
    Database personDatabase;
    int exitControl=1, cho, Age, i;
    char Name[100], jobName[100];
    Person* newPerson;
    personDatabase.databaseCount=1;
    personDatabase.peopleCount=0;
    personDatabase.Data=(Person**) malloc(personDatabase.databaseCount*sizeof(Person*));
    while(exitControl){
        printf("Choose Action:\n1 For Adding\n2 For Searching\n3 For Deleting\n4 For Listing\n0 For Exit\n");
        if(scanf("%d",&cho)!=1) break;
        switch(cho){
        case 1:
            printf("Name: ");  scanf("%99s",Name);
            printf("Age: ");   scanf("%d",&Age);
            printf("Job: ");   scanf("%99s",jobName);
            newPerson=initNewPerson(Name,Age,jobName);
            PrintPerson(newPerson);
            AddNew(&personDatabase,newPerson);
            printf("People: %d, Capacity: %d\n",personDatabase.peopleCount,personDatabase.databaseCount);
            break;
        case 2:
            printf("Name: "); scanf("%99s",Name);
            if(SearchDatabase(&personDatabase,Name)==-1) printf("Not found\n");
            break;
        case 3: printf("Name: "); scanf("%99s",Name); DeletePerson(&personDatabase,Name); break;
        case 4: ListDatabase(&personDatabase); break;
        case 0: exitControl=0; break;
        default: printf("Wrong choice\n");
        }
    }
    for(i=0;i<personDatabase.peopleCount;i++) FreePerson(personDatabase.Data[i]);
    free(personDatabase.Data);
    return 0;
}
```

Üç kişi eklenip biri silindiğinde ekleme sonrası çıktılarda kapasitenin 1 → 2 → 4 diye büyüdüğü, silmeden sonra listede kalan iki kişinin sırasının korunduğu görüldü.

## 11. Bağlı Liste Kavramı

Aradan sonra aynı problem bağlı listeyle çözüldü. Önce öğrencilere bağlı listeyi derste ne kadar gördükleri soruldu; konuya kısa bir giriş yapıldığı anlaşılınca kavram baştan, tekrar niteliğinde anlatıldı.

### 11.1 Diziden bağlı listeye

Dizi tabanlı çözümde `Person*` adresleri (`1000`, `2000`, `3000` ...) bir dizide tutuluyordu ve 0., 1., 2. eleman diye indisle ulaşılıyordu. Bağlı listede ise her eleman bir **düğüm** (node) içinde tutulur. Düğüm iki parçadan oluşur (ekrandan, 01:10:00):

- Veri kısmı (`Data`): ne saklanmak isteniyorsa; bir yapı, tamsayı, karakter. Bu problemde her düğüm bir kişiyi temsil eder.
- `Next` kısmı: bir sonraki düğümün adresini tutar.

Beyaz tahtada ilk düğümün `Next` bölmesine `2000` yazıldı ve bu adresin sağdaki ikinci düğümü gösterdiği bir okla çizildi (ekrandan, 01:15:00). Sağa doğru böyle birçok düğüm sıralandığında bir bağlı liste elde edilir. Bir sonraki düğüme gitmek, kabaca "`next`'teki adrese git" demektir.

### 11.2 Bağlı listenin avantajı

Dizide elemanlar bellekte hep ardışık durur: 0., 1., 2. eleman arka arkaya. Bağlı listede düğümlerin ardışık olması gerekmez; biri belleğin bir köşesinde, diğeri başka bir yerinde olabilir. Her düğüm bir sonrakinin adresini bildiği için düğüm nerede saklanırsa saklansın bulunabilir.

### 11.3 Düğüm yapısı

Dizi çözümünde `Person**` kullanılmıştı, çünkü kişi adreslerini tutan bir dizi vardı. Bağlı listede düğümler ayrı bir dizide tutulmaz; her düğümün veri kısmında doğrudan bir `Person*` bulunması yeterlidir. Bir sonraki düğüme `next` ile gidilir, ek bir işaretçi düzeyine gerek yoktur.

`next` bir adres tutar; o adreste bir düğüm, yani bir yapı vardır. Bu yüzden `next`'in türü düğümün kendi türüne işaretçidir: `struct node*`. Yapının kendi içinde kendi türünden bir işaretçi tanımlanabilmesi `struct`'ın güzel bir özelliği olarak vurgulandı. Altyazıdaki anlatıma göre yapı şu biçimdedir (karelerde görülmedi, alan adları koddaki kullanımlardan alındı):

```c
typedef struct node{
    Person* person;
    struct node* next;
}Node;
```

### 11.4 head işaretçisi

Dizide dizinin adı ve 0. indis bilindiği için ilk elemana her zaman ulaşılır. Bağlı listede düğümler birbirinden bağımsız oluşturulur ve sonradan `next` değerleri atanarak bağlanır. Bu yüzden listenin ilk düğümünün adresi ayrıca bir yerde tutulmalıdır. Bunun için `head` adlı bir işaretçi kullanılır (adı değişebilir ama genelde böyle kullanılır). Türü düğüm işaretçisidir ve başlangıçta liste boş olduğu için `NULL` yapılır (ekrandan, 01:20:00).

Baş bilindiği sürece `next`, `next` diyerek bütün düğümlere gidilebilir. Ama baş kaybedilirse listeye geri dönülemez.

> **Hocanın vurgusu:** `head`'i asla kaybetmeyin; listenin geri kalanına ulaşmanın tek yolu odur.

## 12. Bağlı Liste ile Ekleme: Başa ve Sona

Menü ve `initNewPerson` dizi çözümündekiyle aynıdır. Fark, kişinin veritabanına eklenme biçimindedir. Dizide her yeni kişi sona ekleniyordu. Bağlı listede iki ekleme fonksiyonu gösterildi: başa ekleyen `AddNew` ve sona ekleyen `AddNewLast`. Başa ekleme dizide de yapılabilirdi; burada çeşit göstermek amacıyla bağlı listede gösterildi.

### 12.1 Neden head'in adresi gönderiliyor?

`head` bir `Node*`'dır. Ekleme fonksiyonu `head`'in gösterdiği yeri değiştirebileceği için fonksiyona `head`'in adresi gönderilir (`&head`). İşaretçinin adresi alındığı için parametre çift işaretçidir: `Node** head`. Fonksiyon içinde `*head` yazmak, `main`'deki `head` değişkeninin kendisine erişmek demektir.

### 12.2 Başa ekleme

Önce `malloc` ile yeni bir düğüm için yer açılır; düğümde `Person*` ve `struct node*` olmak üzere iki alan vardır. Yeni düğümün `person` alanına `initNewPerson`'ın döndürdüğü kişi adresi atanır. Beyaz tahtada bu, düğümün veri bölmesine örnek bir adres (`1500`) yazılarak gösterildi.

İlk düğüm eklenirken liste boştur, `head` `NULL`'dır. Yeni düğümün `next`'i `head`'in değeri olan `NULL` olur, sonra `head` yeni düğümü gösterecek şekilde güncellenir: `*head = newNode`.

İkinci düğüm başa eklenirken iki adım gerekir:

- Yeni düğümün `next`'i eski ilk düğümü göstermelidir. Eski ilk düğümün adresi şu an yalnız `head`'te tutulduğu için `newNode->next = *head;` yazılır. Örneğin eski ilk düğüm `2000` adresindeyse yeni düğümün `next`'i artık `2000` olur.
- Sonra `head` yeni düğümü göstermelidir: `*head = newNode;`.

```c
newNode->person = newPerson;
newNode->next = *head;
*head = newNode;
```

Sıra önemlidir: `head` her zaman en son güncellenir. Önce `head` değiştirilseydi eski ilk düğümün adresi kaybolurdu. (Altyazıda bu kodun yapısı anlatıldı; satırlar karelerde görülmedi.)

> **Ders sonrası not:** Başa ekleme anlatılırken bir yerde "sona ekliyorum" dendi; anlatılan işlem başa eklemedir.

### 12.3 Sona ekleme

Sona eklenen düğüm listenin son düğümü olacağı için `next`'i `NULL` yapılır. Son düğümün `next`'inin `NULL` olması listenin bittiğini gösterir; liste gezilirken "`next` `NULL` olana kadar git" denir (ekrandan, 01:25:00).

İlk olarak liste boş mu diye bakılır: `*head == NULL` ise başka düğüm yoktur ve yeni düğüm aynı zamanda baş düğüm olur, `head` onu gösterir. Bu denetimin başa eklemede de yapılabileceği belirtildi.

Liste boş değilse son düğüm bulunmalıdır. Bunun için `head` ile ilerlenmez, çünkü `head`'i `next`'in `next`'ine taşırsak başı kaybederiz ve geri dönemeyiz; tek yönlü listede bir önceki düğümü tutan bilgi yoktur. Bu yüzden `head`, dizide arama yaparken kullanılan bir `temp` değişkeni gibi geçici bir `current` işaretçisine kopyalanır. Döngü şöyledir:

```c
current = *head;
while (current->next != NULL)
    current = current->next;
current->next = newNode;
```

Beyaz tahtada dört düğümlü bir liste üzerinden adım adım izlendi (ekrandan, 01:30:00): ilk düğümün `next`'i `NULL` mı? Değil, `current` bir sonrakine geçer. İkincinin `next`'i `NULL` mı? Değil, geçilir. Sonuncunun `next`'i `NULL`, yani sona gelindi. Artık son düğümün `next`'i `NULL` yerine yeni düğümün adresini (örnekte `1000`) gösterir ve yeni düğümün `next`'i `NULL` olduğu için yeni son düğüm odur.

## 13. Bağlı Listede Arama ve Silme

### 13.1 Arama

Aramada yalnız okuma yapılır, ama yine de `head` kaybedilmesin diye geçici bir `current` kullanılır. `current` `NULL` olmadığı sürece, yani incelenecek bir düğüm olduğu sürece döngü devam eder. Her düğümde `current->person` ile kişinin adresine, oradan `current->person->Name` ile adına gidilir ve `strcmp` ile aranan adla karşılaştırılır. Eşleşme varsa kişinin bilgileri yazdırılır.

Dizi çözümündeki aramayla gezinme mantığı aynıdır: orada indis üzerinden, burada düğümler üzerinden gezilir.

### 13.2 Silme: current ve previous

Silme yine en önemli kısım olarak anlatıldı. Beyaz tahtaya beş düğümlü bir liste çizildi ve dördüncü düğüm silinmek istendi.

Dizide silinen elemanın indisi biliniyordu ve `Data[i] = Data[i+1]` ile sonraki elemanlar geri alınıyordu. Bağlı listede böyle bir indis yoktur. Silinen düğümden önceki düğümün `next`'i, silinen düğümden sonraki düğümü gösterecek şekilde değiştirilmelidir. Bunun için iki işaretçi birlikte tutulur: `current` (o an incelenen düğüm) ve `previous` (bir önceki düğüm).

Başlangıçta `current` `head`'i gösterir, `previous` `NULL`'dır. Döngü, `current` `NULL` olmadığı ve ad eşleşmediği sürece devam eder. Her adımda önce `previous = current` yapılır (bir önceki kaybolmasın diye), sonra `current = current->next` ile ilerlenir:

```c
while (current != NULL && strcmp(current->person->Name, Name) != 0) {
    previous = current;
    current = current->next;
}
```

(Bu döngü altyazıdaki anlatıma göre yazılmıştır; karelerde görülmedi.)

Beyaz tahtadaki izlemede `current` ve `previous` düğüm düğüm ilerler; dördüncü düğümde ad eşleşir. Düğümde aslında adın kendisi değil, kişinin adresi durur; ad o adresteki yapıdadır.

Döngüden sonraki kısım ekrandaydı (ekrandan, 01:35:00):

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

- `current == NULL` ise liste sonuna kadar gidilmiş ve kişi bulunamamıştır.
- `previous == NULL` ise döngü hiç ilerlememiştir, yani aranan kişi ilk düğümdedir. Bu durumda baş düğüm silinecektir ve `head` artık ikinci düğümü göstermelidir: `*head = current->next`.
- Aksi hâlde aradaki ya da sondaki bir düğüm silinir: `previous->next = current->next` ile önceki düğüm, silinenin sonrakine bağlanır. Böylece silinen düğüm zincirden çıkarılır ama bağlantı kopmaz. `current` henüz serbest bırakılmadığı için `current->next` hâlâ okunabilir.

Son olarak hem kişinin bellekteki alanları (`FreePerson`) hem de düğümün kendisi (`free(current)`) serbest bırakılır.

Listeyi yazdırma da aynı mantıktadır: `current` `NULL` olana kadar ilerlenir ve her düğümün kişisi `PrintPerson` ile yazdırılır. Program sonunda `head`'den başlanarak bütün bağlı liste serbest bırakılır.

### 13.3 Bağlı liste çözümünün denenmesi (ajan tarafından)

Yukarıdaki parçalar, dizi çözümündeki `Person`, `Job`, `initNewPerson`, `FreePerson`, `PrintPerson` tanımlarıyla birleştirilip ajan tarafından küçük bir `main` ile `gcc -Wall` altında derlendi ve çalıştırıldı (bu `main` derste yazılmadı). İki kişi başa, bir kişi sona eklendiğinde liste "ikinci eklenen, birinci eklenen, sona eklenen" sırasıyla yazdırıldı; listede olmayan bir ad silinmek istendiğinde "Person Cannot Be Deleted: Not Found" iletisi alındı; baştaki ve sondaki düğümler silindikten sonra listede yalnız ortadaki kişi kaldı.

## 14. Bağlı Liste Türleri

Bu oturumda tek yönlü liste kullanıldı. Diğer türlerden kısaca söz edildi:

- **Çift yönlü bağlı liste:** Her düğümde bir sonrakini gösteren `next` ve bir öncekini gösteren `previous` işaretçisi, ortada da veri bulunur. Böylece hem önceki hem sonraki düğüm bilinir; silmede ayrıca `previous` izlemeye gerek kalmaz.
- **Dairesel bağlı liste:** Son düğümün `next`'i `NULL` yerine baş düğümü gösterir.

Bu türlerin ileride daha ayrıntılı görüleceği söylendi.

## 15. Ek Konu: Kendi Başlık Dosyalarımız ve Makrolar

Problemden bağımsız kısa bir ek bilgi verildi. Programlarda `stdio.h` gibi hazır başlık (header) kütüphaneleri kullanılır; içlerinde ne olduğunu çoğu zaman bilmeyiz ama içlerindeki hazır fonksiyonları kullanırız. Benzer şekilde kendi başlık dosyalarımızı oluşturup içlerinde tanımladıklarımızı başka bir `.c` dosyasından çağırabiliriz.

Örnekte `menu.h` ve `calculation.h` adlı iki başlık dosyası vardı. `header.c` bunları şöyle ekliyordu (ekrandan, 01:45:00):

```c
#include <stdio.h>
#include <stdlib.h>
#include "menu.h"
#include "calculation.h"

int main(int argc, char *argv[]) {
    int x, y;
    int selection;
    int run=1;
    int result;
    int i;

    while(run){
        MENU;
        scanf("%d", &selection);
        ...
```

Başlık dosyalarında üç yönerge mutlaka kullanılmalıdır: `#ifndef` ("eğer tanımlı değilse"), `#define` ve `#endif`. `#ifndef` ile `#define`'da aynı ad kullanılmalıdır. `menu.h` içinde `MENU` adında bir makro tanımlanır; `main`'de `MENU;` yazıldığında menü satırları yazdırılır. `calculation.h` içinde de aynı korumayla toplama, çıkarma, çarpma ve bölme yapan makro fonksiyonlar tanımlanır; `main`'de bunlar `x` ve `y` gönderilerek çağrılır. <!-- BELİRSİZ: menu.h ve calculation.h dosyalarının içeriği karelerde görülmedi; makro adları ve tam tanımlar bilinmiyor. -->

Amaç, hazır kütüphanelerin içinde de bu tür yapılar bulunduğunu ve herkesin kullanacağı fonksiyonları her seferinde yeniden yazmak yerine kendi kütüphanemizi oluşturabileceğimizi göstermekti.

> **Ek bilgi (derste anlatılmadı):** `#ifndef` / `#define` / `#endif` korumasına "include guard" denir. Aynı başlık dosyası bir derleme biriminde birden fazla kez (örneğin dolaylı olarak) eklendiğinde içindeki tanımların ikinci kez işlenmesini ve "yeniden tanımlama" hatalarını önler.

## Örnek Sorular

**Soru 1** (ekrandan, 00:15:00): Bir şirketin çalışan bilgilerini saklayan bir veritabanı uygulaması geliştiriniz. Menüyle çalışan ekleme, isme göre arama, kayıt silme, tüm kayıtları listeleme ve sonunda dinamik belleği serbest bırakma işlemleri sunulacaktır. `Job` yapısı mesleği bir karakter dizisiyle, `Person` yapısı ad, yaş ve bir `Job` yapısıyla iş bilgisini tutacaktır. (1) Çalışanları kapasitesi dolunca iki katına çıkan dinamik bir dizide saklayınız. (2) Aynı işlevi her çalışanın ayrı bir düğümde tutulduğu bağlı listeyle gerçekleştiriniz.

> **Çözüm:** Derste verildi. Dizi tabanlı çözüm Bölüm 4-10'da, tam program Bölüm 10.4'te; bağlı liste çözümü Bölüm 11-13'te.

**Soru 2** (derste sözlü, 00:42:57): `peopleCount` 0 iken `personDatabase->Data[personDatabase->peopleCount++] = newPerson;` satırı çalıştırılırsa `newPerson` dizinin kaçıncı elemanına atanır, satırdan sonra `peopleCount` kaç olur?

> **Çözüm:** Son ek `++` önce mevcut değeri kullanır: `newPerson`, `Data[0]`'a atanır; sonra `peopleCount` 1 olur. `Data[++peopleCount]` yazılsaydı önce sayaç 1 olur ve atama `Data[1]`'e yapılırdı.

**Soru 3** (ekrandan, 00:55:00 ve 01:10:00): Kişi adreslerini tutan dizi `1000, 2000, 3000, 4000` iken `2000` adresindeki kişi silinirse dizi ne olur ve hangi işlemler yapılmalıdır?

> **Çözüm:** Dizi `1000, 3000, 4000` olur. Silinen kişinin belleği serbest bırakılır, ondan sonraki elemanlar `Data[i] = Data[i+1]` ile birer sola kaydırılır ve `peopleCount` bir azaltılır.

## Dersin Toparlaması

Bu uygulama oturumunda aynı çalışan veritabanı problemi iki veri yapısıyla çözüldü. Dizi tabanlı çözümde `Job` ve `Person` yapıları `typedef` ile tanımlandı; kişilerin adresleri `Person**` türündeki dinamik bir dizide tutuldu. Kişiler `malloc` ve `strcpy` ile oluşturuldu, son ek `++` ile diziye eklendi, kapasite dolunca `realloc` ile iki katına çıkarıldı; arama `strcmp` ile, silme `free` ve sola kaydırmayla yapıldı. Bağlı liste çözümünde her kişi veri ve `next` alanı olan bir düğümde tutuldu; `head` işaretçisinin korunması, başa ve sona ekleme, `current` ve `previous` ile silme adım adım beyaz tahtada izlendi.

Oturum, kendi başlık dosyalarımızı `#ifndef` / `#define` / `#endif` korumasıyla yazıp içlerindeki makroları başka bir dosyadan kullanmayı gösteren kısa bir ek örnekle bitti. Bağlı listelerin, çift yönlü ve dairesel türleriyle birlikte, derste daha ayrıntılı işleneceği belirtildi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
