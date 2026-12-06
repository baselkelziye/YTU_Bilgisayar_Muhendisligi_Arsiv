# Ders 12 Genişletilmiş Notu: Bağlı Liste ve Fonksiyon İşaretçisi Uygulaması, Yapı Hizalama, Bit Alanları, Yapı Kopyalama, Birlikler; Karakter, String ve Biçimli Giriş/Çıkış Fonksiyonları

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Bağlı Liste ve Fonksiyon İşaretçisi Uygulaması
- 2. Yapı Hizalama (Structure Alignment)
- 3. Bit Alanları (Bit Fields)
- 4. Yapıların Kopyalanması
- 5. İç İçe Yapılar
- 6. Birlikler (Union)
- 7. Karakterler ve Stringler
- 8. Biçimli Giriş/Çıkış
- Örnek Sorular

## 1. Bağlı Liste ve Fonksiyon İşaretçisi Uygulaması

Ders, önceki haftada işlenen bağlı listelerin kısa bir uygulamayla tekrarıyla başladı. Hoca, önceki derste yazılan çalışan (employee) örneğini iki farkla yeniden yazdı: `head` global değişken olarak değil `main` içinde tanımlanacak ve kayıtları yazdıran fonksiyon, yazdırma biçimini bir fonksiyon işaretçisiyle alacaktı. Kod Dev-C++ üzerinde canlı yazıldı.

### 1.1 Düğüm yapısı ve fonksiyon prototipleri

Düğüm yapısında ad, soyad ve kimlik numarası karakter dizisi olarak tutulur; `next` alanı bir sonraki düğümü gösterir (ekrandan, 00:20:00):

```c
typedef struct Employee{
    char name[20];
    char surname[20];
    char id[12];
    struct Employee *next;
}EMPLOYEE;

int addRecord(EMPLOYEE **head);
int removeRecord(EMPLOYEE **head);
void printRecords(EMPLOYEE *head, void(*fptr) (EMPLOYEE*));
void printNameFirst(EMPLOYEE *employee);
void printIDFirst(EMPLOYEE *employee);
```

Ekleme ve silme fonksiyonları `head`'i değiştirebileceği için `head`'in adresini, yani çift işaretçi (`EMPLOYEE **head`) alır. Kayıtları listeleyen `printRecords` ise bir ana fonksiyondur; altında hangi sırayla yazdırılacağını belirleyen ikinci bir fonksiyon çalışır. Bu ikinci fonksiyon, parametre olarak bir `EMPLOYEE` işaretçisi alan bir fonksiyon işaretçisiyle (`void (*fptr)(EMPLOYEE*)`) verilir. Hoca önce adı yazan `printNameFirst`'ü, ikinci olarak da kimlik numarasını önce yazan `printIDFirst`'ü tanımladı.

Bir öğrenci "yazdırma biçimi"nden adın mı soyadın mı yazılacağının kastedildiğini sordu. Hoca, burada kastedilenin alanların yazılış sırası olduğunu açıkladı: önce ad, sonra soyad, sonra kimlik; ya da önce soyad, sonra ad, sonra kimlik gibi. Üç alan altı farklı sırayla yazılabilir.

### 1.2 Menü

`main` içinde basit bir menü kuruldu. `option` başta 0'dır, 3 çıkış seçeneğidir (ekrandan, 00:25:00 ve 00:30:00):

```c
int main(){
    EMPLOYEE *head=NULL;
    int option=0;
    while(option!=3){
        printf("1-Add\n2-Remove\n3-Exit\n");
        scanf("%d",&option);
        switch(option){
            case 1: addRecord(&head); printRecords(head,printNameFirst);break;
            case 2: removeRecord(&head); printRecords(head,printIDFirst);break;
        }
    }
}
```

Ekleme sonrası kayıtlar ad önce, silme sonrası kimlik önce yazdırılır. İlk derlemede `head` tanımlanmadığı için "'head' undeclared" hatası alındı; hoca `head`'i işaretçi olarak ve başlangıçta hiçbir yeri göstermeyecek şekilde (`NULL`) tanımladı (ekrandan, 00:25:00).

### 1.3 Başa ekleme: `addRecord`

Soruda ekleme yeri için bir kısıt olmadığından kayıt listenin başına eklendi. Hoca başa eklemenin mantığını şöyle hatırlattı: önce yeni bir düğüm oluşturulur; yeni düğümün `next` alanının, şu anda `head`'in gösterdiği ilk düğümü göstermesi gerekir, bu bilgi `head`'den öğrenilir. Sonra `head`, yeni düğümün adresiyle güncellenir.

Düğümün fonksiyon bittikten sonra da yaşaması gerektiği için `malloc` ile oluşturulur. Ekrandaki kod (ekrandan, 00:30:00):

```c
int addRecord(EMPLOYEE **head){
    EMPLOYEE *tmp;
    tmp = (EMPLOYEE*) malloc(sizeof(EMPLOYEE));
    if(tmp==NULL){
        return -1;
    }
    printf("Enter name, surname, and id respectively");
    scanf("%s %s %s",&tmp->name, tmp->surname,tmp->id);
    tmp->next = *head;
    *head = tmp;
    return 0;
}
```

Fonksiyonun `int` döndürmesinin nedeni bu kontroldür: bellek ayrılamazsa `-1` dönülür, çağıran taraf bu değere bakıp "kayıt eklenemedi" diyebilir. Her şey yolunda giderse `0` döner.

Üç alan da karakter dizisi olduğu için `scanf`'te dizi adları doğrudan adres gibi kullanılabilir. Hoca, `tmp` bir tamsayı değişken olsaydı adresinin `&` ile verilmesi gerektiğini, ama `tmp->surname`'ın zaten adres verdiğini, bu yüzden stringlerde `&` yazılsa da yazılmasa da olacağını söyledi (ekrandaki kodda ilk alanda `&` var, diğerlerinde yok).

> **Ek bilgi (derste anlatılmadı):** `&tmp->name` ifadesinin türü `char (*)[20]`'dir, `%s` ise `char *` bekler. Adres değeri aynı olduğu için pratikte çalışır, ancak `gcc -Wall` bunun için uyarı verir. Doğru biçim `&` kullanmamaktır.

`head` fonksiyona çift işaretçiyle geldiği için `next` alanına `*head` (head'in gösterdiği yerdeki değer) atanır, güncelleme de `*head = tmp` ile yapılır.

> **Hocanın vurgusu:** Kod yazarken sık sık derleyip kaydedin. Yaptığınız işin sağlıklı olup olmadığını erken görün; işin sonunda sözdizimi hatalarını bulmak zorlaşır.

Bu tavsiyeye uygun olarak hoca, `removeRecord`'un gövdesini boş bırakıp derledi. "has no member" hatası alan adının yanlış yazılmasından, "undefined reference to printReport" hatası da fonksiyon adının sonundaki `s` harfinin unutulmasından geliyordu. Düzeltmeden sonra program çalıştırıldı; başa ekleme yapıldığı için son eklenen kayıt her zaman ilk sırada görüldü.

### 1.4 Listeyi yazdırma: `printRecords`

Yazdırma sırasında `head`'de değişiklik yapılmayacağı için `head` yalnız giriş olarak, tek işaretçiyle alınır. Liste `tmp` ile gezilir ve her düğüm için kendisine verilen fonksiyon çağrılır:

```c
void printRecords(EMPLOYEE *head, void (*fptr) (EMPLOYEE *)){
    EMPLOYEE *tmp=head;
    while(tmp!=NULL){
        fptr(tmp);
        tmp=tmp->next;
    }
}
void printNameFirst(EMPLOYEE *employee){
    printf("%s %s %s\n",employee->name,employee->surname,employee->id);
}
void printIDFirst(EMPLOYEE *employee){
    printf("%s %s %s\n",employee->id,employee->name,employee->surname);
}
```

<!-- BELİRSİZ: printRecords ve yazdırma fonksiyonlarının gövdesi ekrana gelmedi; anlatıma (fptr(tmp), tmp->next, printf %s %s %s) göre yazıldı. -->

İki yazdırma fonksiyonunun gövdesi neredeyse aynıdır; yalnız alanların sırası farklıdır. Hangi fonksiyon gönderildiyse o çalışır.

### 1.5 Ekranı temizleme

Hoca, menü her döndüğünde önceki çıktıların ekrandan silinmesini isteyebileceğimizi söyledi. Bunun için `system` fonksiyonuyla işletim sistemine bir komut gönderilebilir; Windows ve Linux/Unix ortamlarında farklı komutlar vardır. Denemede ekran hemen temizlendiği için eklenen kayıtlar görülemedi, hoca bu satırı kapattı.

> **Ek bilgi (derste anlatılmadı):** `system` `<stdlib.h>` içindedir; Windows'ta ekranı temizlemek için büyük olasılıkla `system("cls")`, Linux'ta `system("clear")` kullanılır.

### 1.6 Kimlik numarasına göre silme: `removeRecord`

Silinecek kaydın kimlik numarası kullanıcıdan 12 karakterlik bir diziye okunur. Kayıt listenin başında, ortasında ya da sonunda olabilir. Bulunduğunda aramayı durdurmak için `found` adlı bir bayrak değişkeni kullanılır. Döngü, liste bitene ya da kayıt bulunana kadar döner.

Hoca, bu karakter dizisi için de `scanf`'te `&` yazmadığını tekrarladı ve bunun sık yapılan bir hata olduğunu söyledi.

> **Hocanın vurgusu:** İki string `==` operatörüyle karşılaştırılamaz. `==` yalnız iki dizinin adreslerini karşılaştırır. İçeriği karşılaştırmak için `strcmp` kullanılır; `strcmp` arka planda bütün karakterleri karşılaştırır.

Silmede önemli nokta, silinen düğümün bir öncekiyle bir sonrakinin birbirine bağlanmasıdır. Arama `tmp` ile yapıldığı için (`tmp->next->next` gibi bir yol izlenmediği için) bir önceki düğümü tutan ayrı bir değişken gerekir. Bu `prev` değişkenidir ve başta `NULL`'dır, çünkü `head`'in bir önceki düğümü yoktur. Ekrandaki kodun başı (ekrandan, 00:35:00):

```c
int removeRecord(EMPLOYEE **head){
    char id[12];
    int found=0;
    EMPLOYEE *tmp=*head;
    EMPLOYEE *prev=NULL;
    printf("Enter id to remove a record from list");
    scanf("%s",&id);
    while(tmp!=NULL && !found){
        if(strcmp(tmp->id,id)==0){
            found=1;
            if(prev==NULL)
```

Hocanın anlatımına göre fonksiyon şöyle tamamlanır:

- Kayıt bulunduğunda `prev` `NULL` ise bulunan düğüm ilk düğümdür; `*head = tmp->next;` ile `head` doğrudan bir sonraki kayda bağlanır.
- Değilse düğüm arada bir yerdedir; `prev->next = tmp->next;` ile öncekinin sonrakisi, silinenin sonrakine bağlanır.
- Düğüm böylece devreden çıkar ama bellekte hâlâ yaşar; `tmp` hâlâ onu gösterir. Bu yüzden `free(tmp)` ile bellek geri verilir.
- Kayıt bulunamadıysa aramanın sürmesi için önce `prev = tmp;` sonra `tmp = tmp->next;` yapılır. Önce mevcut `tmp` saklanmalıdır, yoksa önceki düğüm kaybolur.
- Fonksiyon `found` değerini döndürür; 0 dönerse çağıran taraf "aradığınız kayıt bulunamadı" diyebilir.

```c
            if(prev==NULL)
                *head=tmp->next;
            else
                prev->next=tmp->next;
            free(tmp);
        }
        else{
            prev=tmp;
            tmp=tmp->next;
        }
    }
    return found;
}
```

<!-- BELİRSİZ: Ekranda yalnız 54. satıra kadarki kısım görüldü; devamı hocanın anlatımına göre yazıldı. -->

Ekrandaki ve anlatımdaki parçalar birleştirilip `<string.h>` eklenerek oluşturulan tam program (ilk alandaki `&` kaldırılarak) `gcc -Wall` ile derlendi ve derste denenen girdiyle çalıştırıldı.

### 1.7 Test

Hoca a b c, x y z ve m n p kayıtlarını ekledi. Başa ekleme yapıldığı için liste m n p, x y z, a b c sırasındadır. Sonra kimlik numarası `z` olan kayıt silindi. Silme sonrası kayıtlar kimlik önce yazdırıldığından ekranda şu görülür:

```text
p m n
c a b
```

Ortadaki kayıt listeden çıkmış, öncesi ve sonrası birbirine bağlanmıştır. Yerel derlemede de aynı çıktı elde edildi.

## 2. Yapı Hizalama (Structure Alignment)

Ardından slayta dönülerek yapılar konusuna devam edildi. Normalde bir yapının boyutu üyelerinin boyutlarının toplamı gibi düşünülür. Ancak bazı bilgisayarlar daha fazla yere ihtiyaç duyabilir; üyelere bellekte yer açılırken araya boşluklar girebilir. Yapının düzgün tasarlanması bu boşlukları azaltır ve daha az bellek kullanılmasını sağlar.

Slayttaki örnek (ekrandan, 00:40:00):

```c
struct ALIGN_EXAMP { char mem1; short mem2; char mem3; } s1;
```

- Bilgisayarın hizalama kısıtı yoksa `s1` dört bayta yerleşir: 1000 adresinde `mem1` (1 bayt), 1001-1002'de `mem2` (2 bayt), 1003'te `mem3` (1 bayt).
- Bilgisayar `char`'dan büyük nesnelerin çift adreslerde saklanmasını istiyorsa yerleşim şöyle olur: 1000'de `mem1`, 1001'de boşluk (hole), 1002-1003'te `mem2`, 1004'te `mem3`, 1005'te boşluk. Bu düzen `mem1` ile `mem2` arasında ve `mem3`'ten sonra 1 baytlık boşluk oluşturur.

Böylece yapı 4 baytı aşar, 5-6 bayta çıkar. Bu tür durumlarda aynı türdeki verileri art arda koymak (önce iki karakter, sonra `short`) daha iyi bir çözüm olabilir.

## 3. Bit Alanları (Bit Fields)

### 3.1 Tanım ve kurallar

Bellek alanlarını daha verimli kullanmak için bit alanları kullanılır. Bir karakter değişkeni 8 bittir; ama bazı veriler için bu bitlerin hepsine ihtiyaç yoktur. Örneğin yalnız 0 ya da 1 saklanacak bir değişken için bir bit yeterlidir. Bunun için üye adından sonra iki nokta konup bit sayısı yazılır:

```c
char id : 1;
```

Tanımda önce tür (base type), sonra ad, sonra iki nokta ve bit uzunluğu yazılır. Tür olarak genellikle `int`, `unsigned int` ve `signed int` kullanılır. İşaret biti de değerlendirilmek istenebilir; ancak yalnız pozitif sayılar saklanacaksa `unsigned` kullanmak daha uygundur.

Bit alanlarının iki önemli kısıtı vardır:

- Bit alanının adresi alınamaz. Örneğin `scanf("%c", &t.id)` yazılamaz.
- Bit alanlarından dizi tanımlanamaz; `char id:1[10]` gibi bir şey olmaz.

Bu yüzden değer önce geçici bir değişkene okunur, sonra bit alanına kopyalanır.

Saklanacak verinin aralığını kontrol etmek programcının sorumluluğudur. Hoca 5 bitle 0'dan $2^5-1 = 31$'e kadar değer saklanabileceğini söyledi.

> **Ders sonrası not:** Hoca bu aralığı "işaretli sayı" için söyledi; 0-31 aralığı işaretsiz (`unsigned`) 5 bitlik alanın aralığıdır. İşaretli 5 bitlik alan büyük olasılıkla -16 ile 15 arasını tutar.

Bit alanının uzunluğu türünün uzunluğunu geçemez. Örneğin makinede `int` 16 bit (2 bayt) ise 16'dan uzun bir `int` bit alanı tanımlanırsa derleyici hata verir.

Slayttaki örnekte `a` 3 bit, `b` 7 bit, `c` 2 bit uzunluktadır. `int` 4 bayt kabul edilirse üç ayrı `int` $3 \times 32 = 96$ bit yer kaplardı; bit alanlarıyla 12 bit yeterlidir.

Bit alanlarının kullanım yerlerine örnek olarak kimlik numarası gibi ya da gün, ay, yıl gibi sınırlı aralıktaki veriler verildi. Gün 1-31 arasında olduğu için 5 bit, ay 1-12 arasında olduğu için 4 bit yeterlidir; yıl için de 11-12 bit yeter. 32 bitlik bir `int`'e gerek yoktur.

### 3.2 Bellek sınırı ve derleyici farkları

Bit alanları genelde art arda yerleştirilir. Bir alan, `int` biriminin sınırını aşıyorsa derleyiciye göre yeni bir bellek alanı açılabilir. Slayttaki örnekte (ekrandan, 00:45:00):

```c
struct {
    int a : 10;
    int b : 10;
} s;
```

16 bitlik bir birim düşünüldüğünde `a` 0-9. bitlere yerleşir; kalan 6 bit (10-15) `b` için yetmez. Bu yüzden `b` için 1002 adresinde yeni bir 16 bitlik alan açılır ve iki birimin sonunda boşluklar (gap) kalır.

Bazı derleyiciler ise alanı sınırın ötesine taşıyarak (span) yerleştirebilir. Slayttaki gün (5 bit), ay (4 bit), yıl (11 bit) tarih yapısında iki farklı yerleşim gösterildi: birinde derleyici bitleri en yakın karakter birimine göre paketleyip alanı sınırın ötesine taşıyor ve boşlukları değerlendiriyor; diğerinde `short` birimine göre hizalıyor, boşlukları bırakıyor ve yıl alanını aşağı kaydırmıyor. Hoca bunların tamamen derleyiciye bağlı olduğunu vurguladı.

<!-- BELİRSİZ: Tarih yapısının iki yerleşimini gösteren slayt karelerde yer almadı; anlatım altyazıdan aktarıldı. -->

### 3.3 Uygulama: tarih yapısının boyutu

Hoca iki tarih yapısı yazıp boyutlarını karşılaştırdı (ekrandan, 00:50:00):

```c
typedef struct {
    unsigned int d, m, y;
}date; //4*3 = 12 byte = 96 bit

typedef struct{
    unsigned int d:5;
    unsigned int m:4;
    unsigned int y:11;
}date1; // 20 bit

int main(){
    printf("Size of date=%d\n",sizeof(date));
    printf("Size of date1=%d\n",sizeof(date1));
}
```

İlk derlemede `struct` yerine yanlış bir sözcük yazıldığını bir öğrenci fark etti, düzeltildi. Çıktıda `date` için 12, `date1` için 4 bayt görüldü. Hoca 20 bitlik bir yapı için 4 bayt ayrıldığını, derleyicinin bir optimizasyon yaptığını ama ayrıntısını bilmediğini söyledi.

> **Ders sonrası not:** Hoca sonucu "16 bitlik yer ayırdı" diye yorumladı; 4 bayt 32 bittir. 5 + 4 + 11 = 20 bitin hepsi tek bir 32 bitlik `unsigned int` biriminin içine sığdığı için boyut 4 bayttır. Bu kod yerelde gcc ile derlendiğinde de 12 ve 4 sonuçları alındı.

### 3.4 Uygulama: bit alanlarına değer okuma

Normal `date` yapısında değer okumak sorunsuzdur: `scanf("%d %d %d", &d.d, &d.m, &d.y);` ile okunup `printf` ile yazdırılır (5 12 28 gibi). Aynı şey `date1` türündeki `D1` için denendiğinde derleyici "cannot take address of bit-field" hatası verdi; hoca bu satırı "illegal" diye yorum satırı yaptı.

Çözüm, değerleri geçici değişkenlere okumaktır:

```c
int day, year, month;
scanf("%d %d %d", &day, &month, &year);
if(day>=1 && day<=31)
    D1.d = day;
if(month>=1 && month<=12)
    D1.m = month;
D1.y = year;
printf("%d %d %d\n", D1.d, D1.m, D1.y);
```

<!-- BELİRSİZ: Bu kısım karelerde tam görülmedi; ekranda yalnız int day, year, month; satırı göründü (ekrandan, 00:55:00). Kod anlatıma göre yazıldı. -->

Hoca bu kontrolleri "iş mantığı" (business logic) olarak adlandırdı. 05 12 2008 girişi sorunsuz okundu. 08 14 2009 girişinde gün 8 ve yıl 2009 alındı; ay 14 kontrolden geçemediği için atanmadı ve ekranda 0 görüldü.

> **Ders sonrası not:** Hoca ayın "otomatik olarak sıfırlandığını" söyledi. Atama yapılmayan alan, değişken başlatılmadıysa sıfır olmak zorunda değildir; yerel değişkenlerde büyük olasılıkla rastgele bir değer görülebilir. Güvenli olan yapıyı başta sıfırlamaktır.

### 3.5 Bit alanlarında dizi yok

Hoca normal yapıda `unsigned int d[10]` gibi bir dizi alan tanımlanabildiğini, ama bit alanından dizi tanımlanamadığını gösterdi; derleyici buna izin vermez (ekrandan, 00:55:00). Buna karşın bit alanlı yapı türünden dizi tanımlanabilir: `date1 D2[10];` sorunsuzdur.

## 4. Yapıların Kopyalanması

### 4.1 Sıralamada yapı takası

Hoca, önceki derste ve laboratuvarda yapılan sıralamaları hatırlattı. Öğrencileri bir ölçüte göre sıralarken dizi elemanları takas (swap) edilir; elemanlar yapı olduğunda bu, bir yapının içeriğinin diğeriyle yer değiştirmesi demektir. Her üye tek tek takas edilebilir; ama yapıda 30 üye olsaydı her biri için üç satırdan 90 satırlık takas kodu yazmak gerekirdi.

Yapılar üzerinde `=` operatörü tanımlı olduğu için takas, tamsayı takası gibi tek bir geçici yapı değişkeniyle yapılır. Hoca hazır bir kodu açtı: oyuncu adı, takım adı ve ortalama tutan bir kriket oyuncusu yapısından beş elemanlı bir dizi (`struct cricket player[5], temp;`) kullanıcıdan okunur, takım adına göre kabarcık sıralamasıyla sıralanır (ekrandan, 01:00:00). Sıralama koşulu sağlandığında `temp`'e `j`. eleman alınır, `j`. elemana `j+1`. eleman, `j+1`. elemana `temp` atanır.

Hoca, kodda alanların ayrı ayrı takas edilmesinin (yalnız takımları, sonra yalnız adları değiştirmek) sağlıklı olmadığını, yapı değişkeni üzerinden takasın daha doğru olduğunu söyledi.

İlk çalıştırmada ortalama alanına harf girildiği için anlamsız değerler çıktı (örneğin 4204096; ekrandan, 01:00:00). Ortalama sayısal girilince kayıtlar takım adına göre sıralandı. Hoca, oyuncu adı okunduktan sonra Enter karakterinin girişte kaldığını, bu nedenle standart girişin temizlenmesi gerektiğini, tamsayı okunan yerde ise gerek olmadığını belirtti.

> **Hocanın vurgusu:** Bir yapıyı başka bir yapıya atarken içinde işaretçi olup olmadığına dikkat edin. Örneğin `int *p` alanı `malloc` ile açılmış bir diziyi gösteriyorsa, atama ya da takas yalnız adresi kopyalar ve yanlış sonuçlara yol açabilir.

### 4.2 `=` operatörüyle kopyalama

İkinci örnekte `id`, `name` ve `percentage` alanlı bir öğrenci yapısı kullanıldı. Hoca bu kodu bir kaynaktan aldığını ve orijinalinde bir işaretçi hatası olduğunu, onu düzelttiğini söyledi. Kodda `record1` değerleriyle birlikte alanlarının adresleri de yazdırılır, sonra `record2 = record1;` ile bütün yapı kopyalanır ve `record1`'in adının ikinci karakteri `X` yapılır.

Çıktıda (ekrandan, 01:05:00) `record1`'in adı "Raju"dan "RXju"ya dönerken `record2` "Raju" olarak kalır. Alan adresleri de farklıdır: `record1` için `...62FDF0`, `...62FDF4`, `...62FE14`; `record2` için `...62FDC0`, `...62FDC4`, `...62FDE4`. Demek ki `=` operatörü yapıyı başka bir yere birebir kopyalar; değerler çoğaltılır ve kopyadan sonra orijinalde yapılan değişiklik kopyayı etkilemez.

### 4.3 `memcpy` ile kopyalama

İkinci yöntem `memcpy` fonksiyonudur. Hedef işaretçi, kaynak işaretçi (ikisi de `void *`, yani her türle çalışır) ve kopyalanacak bayt sayısını alır; boyut `sizeof` ile bulunur. Orijinal kodda hedef olarak bir yeri göstermeyen bir işaretçi verildiği için hoca hedefi `record3`'ün adresi olarak düzeltti. `ptr1`'in gösterdiği yerden, yani `record1`'den, `record1`'in boyutu kadar veri blok halinde `record3`'e kopyalanır. Kopyalanan alanlara işaretçi üzerinden ya da doğrudan `record3.percentage` gibi erişilebilir. Çıktıda `memcpy` ile kopyalanan kaydın değişiklik sonrası içerikle ("RXju") geldiği görüldü (ekrandan, 01:05:00).

> **Ders sonrası not:** Hoca `memcpy`'nin `stdlib` içinde olduğunu söyledi; `memcpy` `<string.h>` başlığında bildirilir. Slayttaki fonksiyon tablosu da string kütüphanesine aittir.

### 4.4 Üyeleri tek tek kopyalama

Üçüncü yol üyeleri tek tek kopyalamaktır. Bu bazen yapılır ama pek tercih edilmez: üye sayısı çok olabilir ve string alanlar için `strcpy` kullanmak gerekir. Genelde `=` ya da `memcpy` kullanılır; ikisinde de yapıda işaretçi olup olmadığına dikkat edilmelidir.

Hoca, bağlı listede iki düğümün takasını bir çalışma sorusu olarak verdi (bkz. Örnek Sorular).

### 4.5 Slayttaki bit alanlı kişi örneği

Slayttaki kişi kaydı örneğinde doğum tarihinin gün, ay ve yıl alanları bit alanı olarak saklanır; başka bir fark yoktur. Hoca burada `typedef`'in başka bir kullanımını da gösterdi: yapı `typedef` olmadan tanımlanıp program başlamadan önce `typedef struct personalstat ELEMENT;` gibi ayrı bir satırla yeni ad verilebilir. Listenin yazdırılması, eleman ekleme, arama gibi fonksiyonlar önceki örnekle aynıdır; tek değişiklik okuma kısmındadır: değerler önce `unsigned` bir `value` değişkenine okunur, sonra bit alanına kopyalanır, çünkü bit alanlarının adresine erişilemez.

## 5. İç İçe Yapılar

Hoca iç içe yapıların tasarımındaki birkaç farkı gösterdi (ekrandan, 01:10:00):

```c
typedef struct{
    int gun;
    int ay;
    int yil;
}TARIH;

typedef struct{
    TARIH g;
    int x;
}DENEME;
```

`TARIH` ayrı tanımlandığı için başka yerlerde de, başka bir yapının içinde de kullanılabilir. Tarih yapısı başka bir yerde kullanılmayacaksa tanım doğrudan `DENEME`'nin içine yazılabilir. Bu durumda iç içe isimsiz bir yapı olur ve yapıdan üretilen değişkenin adını (örneğin `tarih`) yazmak zorunludur. Önce yapı tanımlanır, sonra ondan bu adla bir değişken üretilir.

Bu kullanım bir defalıktır: içerideki yapı türü başka bir yerde değişken üretmek için kullanılamaz. Hoca `main` içinde bu türden ayrı bir değişken üretmeyi denedi; erişim denemesinde anlamlı bir şey dönmedi. Kullandığı geliştirme ortamının bunu kısmen görebildiğini, ancak normalde böyle bir şey yapılmaması gerektiğini, başka ortamların buna izin vermediğini söyledi.

## 6. Birlikler (Union)

### 6.1 Kavram

Yapılarda her üye bellekte ayrı bir yerde tutulur. Örneğin `struct { char c; int x; int y; }` için `x` ve `y`'ye ayrı yerler ayrılır. Birlikte (union) ise bütün üyeler aynı bellek bölgesini kullanır; ya biri ya diğeri kullanılacaksa iki ayrı yere gerek yoktur. Bu, aynı bellek bölgesinin farklı şekillerde yorumlanması demektir.

Örnek: bir kayıt sisteminde kişi T.C. vatandaşıysa kimlik numarası, değilse pasaport numarası alınır. İkisi için fiziksel olarak ayrı yer ayırmaya gerek yoktur; bir birlik altında aynı yeri gösteren iki farklı değişken tutulabilir.

### 6.2 Slayttaki örnek

Tanım, yapı tanımı gibidir; yalnız `struct` yerine `union` yazılır (ekrandan, 01:15:00):

```c
typedef union
{
    struct
    {
        char c1, c2;
    } s;
    long j;
    float x;
} U;

U example;
```

Birlik 1000'den 1003'e kadar 4 baytlık bir alan kaplar; `c1` 1000'de, `c2` 1001'dedir, `j` ve `x` dört baytın tamamını kullanır.

**Soru (hoca sordu):** Yapının boyutu üyelerin boyutlarının toplamıydı. Birliğin boyutu neye göre belirlenir? **Cevap (bir öğrenci):** En büyük üyesine göre. Hoca bunu onayladı: birlik kendisini en büyük boyutlu üyesine göre ayarlar. Burada `j` ve `float` 4 bayttır, birlik de 4 bayt olur. İçerideki karakterli yapı 2 bayttır.

Kullanım: `example.s.c1 = 'a';` ile `a` 1000 adresine, `example.s.c2 = 'b';` ile `b` 1001 adresine yerleşir; `b` yerleşirken `a`'yı bozmaz, kalan iki bayt boş kalır. Ama `example.j = 5;` yapılırsa dört baytın tamamı 5 değerini saklamak için kullanılır ve iki karakterin üzerine yazılır; eski veriler gider.

### 6.3 Uygulama

Hoca benzer bir birlik yazdı: içinde iki karakterli bir yapı (`c`, alanları `a` ve `b`), bir `int x` ve bir `double y`. Önce temel türlerin ve birliğin boyutları yazdırıldı, sonra üyelere sırayla değer atanıp her adımda bütün üyeler yazdırıldı (ekrandan, 01:55:00 ve 02:15:00):

```c
printf("%c %c %d %lf\n",element.c.a,element.c.b,element.x,element.y);
element.y=4.4;
printf("%c %c %d %lf\n",element.c.a,element.c.b,element.x,element.y);
```

Bu sırada okulun internet bağlantısı kesildiği için derse ara verildi; ders aradan sonra aynı örnekle sürdü.

Ekrandaki çıktı (ekrandan, 02:15:00):

```text
Sizeof(char)=1
Sizeof(int)=4
Sizeof(double)=8
Sizeof(u)=8
a b 25185 0.000000
♣   5 0.000000
Ü Ö -1717986918 4.400000
```

- Birliğin boyutu en büyük üye olan `double`'a göre 8 bayttır.
- `a` ve `b` atanınca bu iki bayt `x` olarak okunduğunda 25185 çıkar (ara adım eklendi: `'a'` = 0x61, `'b'` = 0x62; küçük uçlu (little-endian) bellekte `x` = 0x6261 = 25185).
- `x = 5` atanınca karakterlerin üzerine yazılır; `a` alanı 5 kodlu karakter olarak görünür.
- `y = 4.4` atanınca `y`, `a`, `b` ve `x`'in üzerine yazılır; yalnız `y` doğru okunur, diğerleri anlamsız değerler verir.

Hoca bunun nedenini, oradaki bit değerlerinin her üyenin türüne göre (bayt, tamsayı) yorumlanması olarak açıkladı. Bu değerler yerelde gcc ile de aynı çıktı.

### 6.4 Gerçek hayat örneği: yapı içinde birlik

Slayttaki örnekte (ekrandan, 01:45:00) önceki kişi kaydına (`ps_name`, `ps_tcno`, doğum tarihi) ek bilgi eklenmek istenir: kişi T.C. vatandaşı mı, vatandaşsa hangi şehirde doğdu, değilse uyruğu nedir?

```c
typedef struct {
    unsigned int day : 5;
    unsigned int month : 3;
    unsigned int year : 11;
} DATE;

typedef struct {
    char ps_name[20], ps_tcno[11];
    DATE ps_birth_date;
    // Bit field for TC citizenship:
    unsigned int TCcitizen : 1;
    char nationality[20];
    char city_of_birth[20];
} PERSONALSTAT;
```

Bu tanım her kayıtta ya uyruk ya da doğum yeri alanını boşa harcar, çünkü ikisinden yalnız biri kullanılır. Vatandaşlık bilgisi için tek bitlik bir bit alanı yeterlidir; uyruk ve doğum yeri ise bir birliğin içine konarak aynı yeri paylaşabilir. Böylece kayıt daha verimli kullanılır.

> **Ders sonrası not:** Slayttaki `unsigned int month : 3;` alanı en çok 7 değerini tutar; 1-12 arası aylar için büyük olasılıkla 4 bit gerekir (derste yazılan örnekte de ay 4 bitti).

## 7. Karakterler ve Stringler

Hoca, projede işe yarayacak fonksiyonları göstermek için karakterler ve stringler bölümüne geçti ve bu slaytları ayrıca paylaşacağını söyledi.

### 7.1 Karakter ve string

Karakterler aslında sabit sayılardır; tek tırnak arasında yazıldığında tamsayı karşılığını verir. Stringler karakter dizileridir. Farkları şudur: string çift tırnakla yazılır ve sonuna otomatik olarak `'\0'` eklenir. `%s` ile yazdırılan bir string ilk karakterden başlar ve `'\0'` görülene kadar yazılır.

Bir string `char color[] = "blue";` biçiminde dizi olarak ya da `const char *colorPtr = "blue";` biçiminde işaretçi olarak tanımlanabilir; ikisi de aynı anlama gelir. Dizi, sondaki `'\0'` da dahil 5 elemanlıdır.

<!-- BELİRSİZ: Slayttaki örnek string karelerde görülmedi; "color" adlı dizi ve 5 eleman altyazıdan, "blue" değeri ve tanım biçimi büyük olasılıkla slayttaki örnektir. -->

### 7.2 `<ctype.h>` fonksiyonları

Karakter işleme kütüphanesindeki fonksiyonlar bir karakterin türünü sınar: rakam mı (`isdigit`), harf mi (`isalpha`), rakam ya da harf mi (`isalnum`), onaltılık rakam mı (`isxdigit`), küçük ya da büyük harf mi (`islower`, `isupper`), boşluk karakteri mi (`isspace`; boşluk, `'\n'`, `'\t'` gibi). Ayrıca büyük harfe ve küçük harfe çevirme (`toupper`, `tolower`) vardır. Kontrol karakteri mi (`iscntrl`), noktalama işareti mi (`ispunct`), yazdırılabilir karakter mi (`isprint`), grafik karakter mi (`isgraph`) diye de bakılabilir. Sınanan koşul sağlanıyorsa doğru (sıfırdan farklı), sağlanmıyorsa yanlış (0) döner.

### 7.3 `<stdlib.h>` dönüşüm fonksiyonları

Bu fonksiyonlar string bir argümanı başka türlere çevirir: `atof` (double'a), `atoi` (int'e), `atol` (long'a); `strtod`, `strtol`, `strtoul` de string'i double, long ve unsigned long'a çevirir. Hoca bunları daha önce `main` argümanlarında kullandıklarını hatırlattı. Çevrilen ifadenin doğru yazılmış olması programcının sorumluluğundadır; örneğin "99.xyz" gibi bir giriş beklenen sonucu vermez.

### 7.4 `<stdio.h>` fonksiyonları

Slayttaki tablo (ekrandan, 01:50:00):

- `int getchar(void);` standart girişten bir sonraki karakteri okur ve tamsayı olarak döndürür.
- `char *gets(char *s);` satır sonu ya da dosya sonu görülene kadar karakterleri `s` dizisine okur ve sonuna `'\0'` ekler.
- `int putchar(int c);` `c` karakterini yazdırır.
- `int puts(const char *s);` stringi yazdırır ve ardından satır sonu ekler.
- `int sprintf(char *s, const char *format, ...);` `printf` gibidir, ama çıktı ekrana değil `s` dizisine yazılır.
- `sscanf` ise bir stringten biçimli okuma yapar.

`scanf` ile "abc xyz" gibi boşluklu bir giriş okunduğunda yalnız "abc" alınır, çünkü boşlukta durur. `gets` ise satır sonuna kadar her şeyi alır.

> **Ek bilgi (derste anlatılmadı):** `gets` hedef dizinin boyutunu denetlemediği için taşmaya açıktır ve C11 standardından çıkarılmıştır. Yerine `fgets(s, boyut, stdin)` kullanılması önerilir.

### 7.5 `sprintf` ve `sscanf` uygulaması

Hoca `sprintf`'i birlik örneğinin kodunda denedi (ekrandan, 01:55:00):

```c
sprintf(name,"%d %d %c abc %s %lf",3,x,'A',"deneme",element.y );
puts(name);
```

Burada `name` 50 elemanlı bir karakter dizisi, `x` 5'tir. Oluşan string `puts` ile yazdırıldığında `3 5 A abc deneme 4.400000` görülür (ekrandan, 02:15:00).

Ardından bu string `sscanf` ile değişkenlere ayrıştırıldı:

```c
int y;
char c;
char s[50];
char s1[50];
double yy;
sscanf(name,"%d %d %c %s %s %lf",&x,&y,&c,&s,&s1,&yy);
printf("%lf",yy);
```

İlk denemede değişkenlerin adresleri verilmediği için `scanf`'teki gibi segmentasyon hatası alındı. Sayısal ve karakter değişkenlerin adresleri verilmelidir; stringler zaten adres tuttuğu için onlarda `&` gerekmez. Sonuçta `yy` için 4.4 elde edildi. Yerelde `&s` ve `&s1` yerine `s` ve `s1` yazılarak derlenen kod 3, 5, A, abc, deneme ve 4.4 değerlerini doğru ayrıştırdı.

Hoca bunun proje için kullanımını gösterdi: dosyadaki virgülle ayrılmış veriler `fscanf` ile alan alan okunabilir; ya da satırın tamamı bir string'e okunup (satır okuma fonksiyonuyla) `sscanf` ile değişkenlere parçalanabilir.

### 7.6 String işleme fonksiyonları

- Kopyalama: `strcpy(s1, s2)` `s2`'yi `s1`'e kopyalar; ilk birkaç karakter için `strncpy` kullanılır.
- Ekleme: `strcat` bir stringin sonuna diğerini ekler; ilk `n` karakteri eklemek için `strncat`.
- Karşılaştırma: `strcmp` iki string eşitse 0, `s1` küçükse negatif, büyükse pozitif değer döndürür. Karşılaştırma karakter karakter kodlara göre yapılır; örneğin büyük A, küçük a'dan küçüktür. Yalnız ilk `n` karakter için `strncmp`.

> **Hocanın vurgusu:** Stringler kesinlikle `==` ile karşılaştırılmaz.

- Arama fonksiyonları: bir karakterin ya da alt stringin ilk geçtiği yeri bulan, bir stringin başındaki yalnız belirli karakterlerden oluşan kısmın uzunluğunu veren fonksiyonlar vardır; slaytta örnekleri ve çıktıları yer alır.
- Parçalama: `strtok` stringi verilen ayırıcıya göre parçalara (token) ayırır. Slayttaki örnekte bir cümle boşluklara göre ayrılır; ilk çağrı ilk kelimeyi verir, sonraki çağrılar sıradaki kelimeleri verir. Ayırıcı olarak virgül de verilebilir; proje dosyasındaki virgülle ayrılmış veriler bu yolla ayrılabilir. Her parça ayrı bir değişkende saklanabilir.

> **Hocanın vurgusu:** `strtok` çok önemli ve çok kullanılabilecek bir fonksiyondur.

<!-- BELİRSİZ: Hoca strtok örneğini çalıştırmayı denedi, program çöktü; ardından gelen konuşma anlaşılmıyor. -->

### 7.7 Bellek fonksiyonları

Slayttaki tabloda (ekrandan, 02:00:00) "nesne" bir veri bloğu anlamına gelir. Parametreler genellikle `void *` türündedir; bu, fonksiyonun her türle çalışabileceğini gösterir.

- `void *memcpy(void *s1, const void *s2, size_t n);` `s2`'nin gösterdiği nesneden `n` karakteri `s1`'e kopyalar ve sonucu gösteren işaretçiyi döndürür.
- `void *memmove(void *s1, const void *s2, size_t n);` aynı işi, karakterler önce geçici bir diziye, oradan `s1`'e kopyalanıyormuş gibi yapar.
- `int memcmp(const void *s1, const void *s2, size_t n);` iki nesnenin ilk `n` karakterini karşılaştırır; eşitse 0, küçükse negatif, büyükse pozitif döner.
- `void *memchr(const void *s, int c, size_t n);` `c`'nin `s`'nin ilk `n` karakterinde ilk geçtiği yeri bulur.
- `memset` bir bellek bölgesini belirli bir karakterle belirli uzunlukta doldurur.

Hoca `strcpy`'yi `memcpy`'nin stringler için özelleşmiş hali olarak niteledi. Slaytta `memmove` örneğinde "Home Sweet Home" stringinin bir kısmı başa taşınır. Ayrıca `strerror` hata numarasına karşılık gelen önceden tanımlı mesajı verir (örneğin "No such file or directory"), `strlen` stringin uzunluğunu verir. En sık kullanılanlar `memcpy` ve `memset`'tir.

## 8. Biçimli Giriş/Çıkış

### 8.1 Akışlar ve dönüşüm belirteçleri

Biçimli giriş/çıkış yalnız klavye ve ekranla sınırlı değildir; dosyalar da akışın (stream) bir parçasıdır, aynı biçimler dosya okuma ve yazmada da kullanılır.

- `%d`, `%i` tamsayı; `%o` sekizlik, `%x` onaltılık yazdırır. Slayttaki örnekte 455 sayısının sekizlik ve onaltılık halleri basılır.
- Kayan noktalı sayılarda üstel gösterim için `%e` (ya da `%E`), normal gösterim için `%f` kullanılır. `%g` (ya da `%G`) sondaki gereksiz sıfırları yazmaz.
- `%c` karakter, `%s` string (sondaki `'\0'`'a kadar), `%p` adres yazdırır.
- `%n` o noktaya kadar yazdırılan karakter sayısını verilen tamsayı değişkene (adresine) yazar. Slayttaki örnekte bir satırda 28 karakter yazdırıldığı bu yolla bulunur; `printf`'in dönüş değeri de yazdırılan karakter sayısıdır.
- `%%` yüzde işaretini yazdırır.

> **Ek bilgi (derste anlatılmadı):** 455'in sekizlik karşılığı 707, onaltılık karşılığı 1c7'dir (yerelde `printf("%o %x", 455, 455)` ile doğrulandı).

### 8.2 Alan genişliği ve hassasiyet

Alan genişliği (`%4d`, `%5d` gibi) ayrılacak karakter sayısını belirler; dosyadan okuma yazmada da kullanılır. Hassasiyet nokta ve bir sayıyla verilir: `%.3f` noktadan sonra üç basamak yazar; genişlikle birleştirilebilir: `%5.3f` (ekrandan, 02:05:00). Genişlik ve hassasiyet `*` ile bir tamsayı ifadesinden alınabilir. Negatif genişlik sola, pozitif genişlik sağa hizalar; hassasiyet her zaman pozitiftir. Slayttaki örnekte 873 gibi bir tamsayı 9 basamak hassasiyetle yazılır, ondalıklı sayılar belirtilen basamak sayısına göre ayarlanır.

### 8.3 Bayraklar

Varsayılan hizalama sağa dayalıdır (right justified). Önüne `-` konunca sola hizalanır; slayttaki örnekte her değer için 10 karakterlik yer ayrılıp önce sağa, sonra sola hizalı yazılır. `+` ve boşluk bayrakları işaret yazımını düzenler.

`#` bayrağı sekizlik ve onaltılık değerleri önekleriyle yazar: `%#x` sayının onaltılık karşılığını `0x` önekiyle yazdırır. Slayttaki örnek 1427 sayısıdır. Hoca 256'nın onaltılık karşılığının 100 olduğunu söyledi (onaltılık basamak değerleri 1, 16, 256).

> **Ders sonrası not:** Hoca önce 1024'ün onaltılık karşılığını 100 diye düşünüp sonra 256 ile düzeltti. 256 = `0x100`, 1024 = `0x400`'dür (yerelde doğrulandı).

### 8.4 Kaçış dizileri

Tek tırnak (`\'`), çift tırnak (`\"`), soru işareti (`\?`) ve ters bölü (`\\`) yazdırmak için kaçış dizileri kullanılır. `\a` ses çıkarır, artık pek kullanılmaz. `\b` bir pozisyon geri gider, `\n` alt satıra, `\r` satır başına götürür. `\t` yatay sekme, `\v` dikey sekmedir.

### 8.5 `scanf` ile tarama kümeleri

`scanf`'te `%[^...]` biçimi bir tarama kümesidir; şapka (`^`) "kümedeki karakterlerden biri görülene kadar oku" demektir. Hoca bunun düzenli ifadelerde (regular expression) de çok kullanılacağını söyledi:

```c
scanf("%[^aeiou]", s1);
```

"tlkjgmnp..." gibi bir giriş verildiğinde okuma, kümedeki ilk sesli harfe kadar sürer; o karakter alınmaz. Yerelde `sscanf("tlkjgmnpaxyz", "%[^aeiou]", t)` ile `t` = "tlkjgmnp" bulundu.

`%[^\n]` ise satır sonuna kadar okur; böylece bir string boşluklarıyla birlikte alınabilir. `gets` bu işi arka planda kendisi yapar.

### 8.6 Karakter okuma ve atlama

Slayttaki örnekte (ekrandan, 02:10:00) `scanf("%c%s", &x, y);` ile ilk karakter `x`'e, kalanı `y` dizisine okunur; "Sunday" girildiğinde `x` = `S`, `y` = "unday" olur.

`*` atama bastırma işaretidir: `%*c` bir karakteri okur ama hiçbir değişkene atamaz. Slayttaki örnekte tarih "ay-gün-yıl" ya da "ay/gün/yıl" biçiminde okunurken ayıraçlar `%*c` ile atlanır; böylece ayıracın tire mi bölü mü olduğunu ayrıca denetlemek gerekmez.

Hoca bunu bir örnekle karşılaştırdı:

```c
scanf("%d-%d", &x, &y);
printf("\n%d %d", x, y);
```

`5-8` girildiğinde iki sayı da alınır. Ama `6*8` gibi tire dışında bir ayıraç girilirse `-` eşleşmediği için ikinci sayı alınamaz. Bunun yerine:

```c
scanf("%d%*c%d", &x, &y);
```

kullanılırsa aradaki karakter ne olursa olsun atlanır ve iki sayı da okunur. Derste ilk denemede programın yukarısındaki başka `scanf` çağrıları girişi karıştırdı; hoca onları kapatınca `4-5` girişi doğru okundu. Yerel denemede `6*8` girdisinde `"%d-%d"` biçimi yalnız 6'yı aldı (dönüş değeri 1), `"%d%*c%d"` biçimi 6 ve 8'i aldı (dönüş değeri 2).

## Örnek Sorular

**Soru 1** (derste sözlü, 00:15:48): `addRecord` ve `removeRecord` fonksiyonları neden `int` döndürür?

> **Cevap:** Bellek ayrılamazsa (`malloc` `NULL` dönerse) `addRecord` `-1` döndürür, başarılıysa `0` döner. `removeRecord` ise `found` bayrağını döndürür. Çağıran taraf bu değere bakarak "kayıt eklenemedi" ya da "kayıt bulunamadı" mesajı verebilir.

**Soru 2** (derste sözlü, 00:26:01): `printRecords` fonksiyonu `head`'i neden çift işaretçiyle değil tek işaretçiyle alır?

> **Cevap:** Yazdırma sırasında `head`'de değişiklik yapılmaz, liste yalnız okunur. `head`'i giriş olarak vermek yeterlidir. Çift işaretçi yalnız `head`'in değişebileceği ekleme ve silme gibi işlemlerde gerekir.

**Soru 3** (derste sözlü, 00:32:44): `scanf` ile kimlik numarası okunurken neden `&` yazılmadı?

> **Cevap:** `id` bir karakter dizisidir; dizinin adı zaten ilk elemanın adresidir, yani işaretçiyle aynı şeydir. Bu yüzden `&` gerekmez. Diğer (dizi olmayan) değişkenlerde `&` zorunludur.

**Soru 4** (ekrandan, 00:40:00): `struct ALIGN_EXAMP { char mem1; short mem2; char mem3; } s1;` yapısı, `char`'dan büyük nesnelerin çift adreste saklanmasını isteyen bir bilgisayarda belleğe nasıl yerleşir?

> **Cevap:** 1000'de `mem1`, 1001'de 1 baytlık boşluk, 1002-1003'te `mem2`, 1004'te `mem3`, 1005'te 1 baytlık boşluk. Kısıt olmasaydı 1000-1003 arasındaki 4 bayt yeterliydi.

**Soru 5** (derste sözlü, 01:14:53): Bir birliğin (union) boyutu neye göre belirlenir?

> **Cevap:** En büyük boyutlu üyesine göre. Slayttaki örnekte `long` ve `float` 4 bayt olduğu için birlik 4 bayttır; derste yazılan örnekte `double` olduğu için 8 bayttır.

**Soru 6** (derste sözlü, 01:05:54; çalışma sorusu): Tek yönlü bir bağlı listede herhangi iki düğümü, içeriklerini değil düğümlerin kendisini yer değiştirerek takas eden kodu yazın. Düğüm doğrudan başka yere taşınırsa `next` alanı eski sonrakini göstermeye devam eder, liste bozulur; bağlantılar düzeltilmelidir.

> **Çözüm (derste verilmedi):** İki düğüm ve her birinin önceki düğümü bulunur. Öncekilerin `next` alanları (ya da düğüm baştaysa `head`) karşı düğüme yönlendirilir, sonra iki düğümün `next` alanları takas edilir. Aşağıdaki kod `gcc -Wall` ile derlendi; 1 2 3 4 5 listesinde 2 ile 4 takas edilince 1 4 3 2 5, ardından 1 ile 5 takas edilince 5 4 3 2 1, ardından komşu 3 ile 4 takas edilince 5 3 4 2 1 elde edildi.

```c
typedef struct node{
    int data;
    struct node *next;
}NODE;

void swapNodes(NODE **head, int x, int y){
    NODE *prevX=NULL, *currX=*head, *prevY=NULL, *currY=*head, *tmp;
    if(x==y) return;
    while(currX!=NULL && currX->data!=x){ prevX=currX; currX=currX->next; }
    while(currY!=NULL && currY->data!=y){ prevY=currY; currY=currY->next; }
    if(currX==NULL || currY==NULL) return;
    if(prevX!=NULL) prevX->next=currY; else *head=currY;
    if(prevY!=NULL) prevY->next=currX; else *head=currX;
    tmp=currX->next;
    currX->next=currY->next;
    currY->next=tmp;
}
```

**Soru 7** (ekrandan, 02:15:00; derste çalıştırıldı): `union u { struct {char a, b;} c; int x; double y; }` için `element.c.a='a'; element.c.b='b';` atamalarından sonra `element.x` neden 25185 yazdırır?

> **Cevap:** Üyeler aynı belleği paylaşır. `'a'` (0x61) ilk bayta, `'b'` (0x62) ikinci bayta yazılır. `x` bu baytları tamsayı olarak okur; küçük uçlu bellekte değer 0x6261 = 25185 olur (ara adım eklendi). Diğer iki bayt o anda 0 olduğu için sonuç budur.

**Soru 8** (derste gösterildi, 02:11:17): `scanf("%d-%d", &x, &y)` ile `6*8` girildiğinde ne olur, nasıl düzeltilir?

> **Cevap:** Biçimdeki `-` girişteki `*` ile eşleşmediği için yalnız `x` = 6 okunur, `y` okunmaz. `scanf("%d%*c%d", &x, &y)` kullanılırsa aradaki tek karakter ne olursa olsun atlanır ve `y` = 8 de okunur.

## Dersin Toparlaması

Ders, bağlı listelerin global `head` kullanmadan ve fonksiyon işaretçisiyle yeniden yazıldığı bir uygulamayla başladı: başa ekleme, `prev` işaretçisiyle silme ve yazdırma biçimini parametre olarak alan bir listeleme fonksiyonu kodlandı. Ardından yapıların bellek kullanımına odaklanıldı: hizalama boşlukları, bit alanlarıyla yer tasarrufu ve bit alanlarının adres alınamama ve dizi tanımlanamama kısıtları, yapıların `=` ve `memcpy` ile kopyalanması ve işaretçi alanların yarattığı tehlike, iç içe yapılar ve aynı belleği paylaşan birlikler örneklerle gösterildi.

Dersin son bölümünde projede işe yarayacak karakter ve string fonksiyonlarına (`ctype.h`, `stdlib.h` dönüşümleri, `sprintf`/`sscanf`, `strtok`, bellek fonksiyonları) ve biçimli giriş/çıkışa (alan genişliği, hassasiyet, bayraklar, tarama kümeleri, `%*c` ile karakter atlama) değinildi. Hoca bir sonraki derste dosya işlemleriyle devam edileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
