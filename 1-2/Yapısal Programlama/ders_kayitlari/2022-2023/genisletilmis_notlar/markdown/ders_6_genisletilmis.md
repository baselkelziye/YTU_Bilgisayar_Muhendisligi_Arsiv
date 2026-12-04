# Ders 6 Genişletilmiş Notu: Rastgele Erişimli Dosyalar (fseek, ftell, rewind), İndeksle Sıralama, Makefile ve İkili Arama Ağacı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Sıralı Erişimden Rastgele Erişime
- 2. fseek, ftell ve rewind
- 3. Yapı Boyutunda Blok Okuma
- 4. Kayıt Dosyası: Yazma, Toplu Okuma, Güncelleme, Silme
- 5. İndeksle Sıralama
- 6. Dosya Yönetim Fonksiyonları
- 7. Makefile ile Derleme
- 8. İkili Arama Ağacı ve Özyineleme
- Örnek Sorular

## 1. Sıralı Erişimden Rastgele Erişime

Derse, dosya konusunun son parçası olan rastgele erişimli (random access) dosyalarla başlandı. Şimdiye kadar kullanılan `fprintf`, `fscanf`, `fgetc`, `fputc`, `fgets` gibi fonksiyonlar dosyadan bir karakter, bir satır ya da bir değer okuyup yazar. Bu işlemler sırasında dosya konum göstergesi (file position indicator) kullanılır. Dosya açıldığında gösterge dosyanın başındadır. Bir satır okununca satırın sonuna, bir dizgi okununca dizginin uzunluğu kadar ileri gider. Bu ilerleme geri alınamaz; bir sonraki okuma ya da yazma göstergenin en son kaldığı yerden devam eder.

Slayttaki ifadeyle (ekrandan, 00:10:00): şimdiye kadar dosyalara sıralı olarak, 1. bayttan başlayıp her baytı sırayla ziyaret ederek erişildi. Bazı uygulamalar için bu yeterlidir. Ancak bazı uygulamalarda dosyanın ortasındaki belirli baytlara erişmek gerekir. Bu durumda `fseek()` ve `ftell()` rastgele erişim fonksiyonları kullanılır.

Hoca, sıralı erişimin ilk başta kolay göründüğünü ama verilerin değiştirilmesi, güncellenmesi, silinmesi gibi veri tabanı tarzı uygulamalarda işi çok zorlaştırdığını anlattı. Ayrıca verileri birbirinden ayırmak için virgül, noktalı virgül gibi ayraçlar kullanmak gerekir. Deneysel veri saklamak gibi durumlarda bu işe yarar, ama veri tabanı tarzı uygulamalarda verimli değildir.

Sıralı erişimde dosyanın başından girilir, önce 1. kayıt, sonra 2. kayıt okunur. Rastgele erişimde ise önce 2. kayda, oradan 5. kayda, oradan 9. kayda gidip yeniden geri gelmek mümkündür. Sıralı erişimde genelde metin biçimli dosyalar ve ayraçlar kullanılır. Rastgele erişimde ise veriler genelde yapılar (struct) ve karakter dizileri olarak saklanır. Her kaydın boyutu `sizeof` ile bilindiği için kayıtlar belli bir düzenle yerleşir ve araya ayraç koymaya gerek kalmaz.

## 2. fseek, ftell ve rewind

### 2.1 fseek

Rastgele erişimin temel fonksiyonu `fseek`'tir; diğer ikisi yardımcı fonksiyonlardır. Slayttaki tanım (ekrandan, 00:15:00):

```c
int fseek(FILE *stream, long int offset, int whence);
```

- `stream`: işlem yapılan dosyanın dosya işaretçisi.
- `offset`: karakter cinsinden ölçülen kayma, negatif olabilir. İkili (binary) dosyada bayt sayısıdır. Metin dosyasında ya 0 ya da `ftell()`'in döndürdüğü bir değerdir.
- `whence`: kaymanın sayılacağı başlangıç noktası. `stdio.h` içinde tanımlı üç seçenek vardır:
  - `SEEK_SET`: dosyanın başı.
  - `SEEK_CUR`: konum göstergesinin şu anki yeri.
  - `SEEK_END`: dosyanın sonu.

Hoca önce offset'i "ne kadar veri okunacağı" diye anlattı, sonra bunu düzeltti: offset okunacak miktar değil, göstergenin nereye gideceğini, yani başlangıç noktasından ne kadar ileri ya da geri kayacağını belirtir. `+5` beş birim ileri, `-8` sekiz birim geri demektir.

`SEEK_SET` ile negatif kayma kullanılamaz, çünkü gösterge zaten dosyanın başındadır, öncesi yoktur; bu durumda hata alınır. `SEEK_END` ile de pozitif kayma kullanılmaz; dosyanın sonundan ancak geriye doğru gidilir. Böylece dosyanın dışına taşılmamış olur.

Konumlar diziler gibi 0'dan başlar. "Dosyanın başından itibaren 10 karakter ileri git" denildiğinde 10 numaralı indise, yani 11. karaktere erişilir.

Slayttaki örneklerin anlamı şöyle anlatıldı:

- `fseek(fp, 0, SEEK_SET)`: dosyanın başına git.
- `fseek(fp, n, SEEK_SET)`: dosyanın başından n bayt ileri, yani n+1. bayta git.
- `fseek(fp, n, SEEK_CUR)`: bulunulan yerden n bayt ileri git.
- `fseek(fp, -n, SEEK_CUR)`: bulunulan yerden n bayt geri git.
- `fseek(fp, -n, SEEK_END)`: dosyanın sonundan n bayt geri git.

<!-- BELİRSİZ: Örnek tablosunun bulunduğu slayt karede okunmadı; maddeler hocanın anlatımından kuruldu. -->

### 2.2 ftell

`ftell(fp)` göstergenin dosyanın neresinde olduğunu döndüren basit bir yardımcı fonksiyondur. Derste bir metin dosyası okuma kipinde açıldı ve önce `ftell` ile konum yazdırıldı (0). Ardından dosya `fread` ile birer karakter (`sizeof(char)` kadar, bir kez) okundu, her beş karakterde bir okunan kısım ve konum ekrana basıldı. Çıktı (ekrandan, 00:20:00):

```text
Position pointer in the beginning : 0
5--> Bu bi
10--> r tes
15--> t dos
20--> yas..
Upon reading, position pointer is : 24
Size of file in bytes is : 24
```

Dosyanın tamamı okunduktan sonra `ftell` 24 döndürdü; bu da dosyanın kaç bayt olduğunu gösterir. Türkçe karakterler bu okumada bozuk göründü, çünkü dosya bayt bayt (ikili biçimde) okunmaktadır.

### 2.3 rewind

`rewind(fp)`, `fseek`'in özelleşmiş bir hâlidir: göstergeyi nerede olursa olsun dosyanın başına getirir. Başa dönmek için `fseek(fp, 0, SEEK_SET)` yazmaya gerek yoktur. Derste karakterler okunup gösterge 24'e geldikten sonra `rewind` çağrıldı; ardından okunan ilk karakter dosyanın ilk harfi oldu ve gösterge 0'dan 1'e geçti.

## 3. Yapı Boyutunda Blok Okuma

### 3.1 Bir metin dosyasını yapı olarak okumak

Hoca, dosyanın ne içerdiğinden bağımsız olarak, programdaki veri yapısına göre veri okunabileceğini göstermek için şu örneği yaptı (ekrandan, 00:25:00):

```c
#include<stdio.h>
typedef struct ogr{
    char name[5];
    int id;
}OGR;
int main()
{
    FILE *fp;
    OGR t;
    fp = fopen("test.txt","r");
    if(!fp){
        printf("Error: File cannot be opened\n");
        return 0;
    }
    fseek(fp, 0, 0); //rewind(fp);
    fread(&t,sizeof(OGR),1,fp);
    printf("%s -- %d",t.name,t.id);
    fread(&t,sizeof(OGR),1,fp);
    printf("%s -- %d",t.name,t.id);
```

`fseek(fp, 0, 0)` dosyanın başına konumlanır (`SEEK_SET` değeri 0'dır); bunun yerine `rewind(fp)` de yazılabilirdi. Sonra `sizeof(OGR)` kadar bayt bir kez okunur. Dosyanın ilk baytları ad alanına, sonraki baytlar `id` alanına kopyalanır. İkinci `fread` göstergenin kaldığı yerden bir yapı daha okur. Hiçbir yerde virgül ya da nokta kontrolü yapılmadı; yalnız bayt okundu.

**Soru:** Bu mantıklı bir şey mi? **Cevap:** Amaç anlamlı veri elde etmek değil; dosya ne olursa olsun, kullanılan veri yapısına göre okuma yapılabildiğini göstermek. Yazarken de aynısı geçerlidir.

Çalıştırınca ekranda şu çıktı görüldü (ekrandan, 00:30:00):

```text
Bu bir test -- 544502629
dosyasidirt -- 544502377
```

Ad alanına metnin ilk harfleri geldi, `id` alanına ise dört karakterin baytlarından oluşan bir tamsayı yazıldı. Hoca bunun "o 0 ve 1'lerin sayısal karşılığı" olduğunu söyledi.

> **Ders sonrası not:** Hoca yapının boyutunu 5 + 4 = 9 bayt olarak hesapladı ve ilk 5 baytın ada, sonraki 4 baytın `id`'ye gideceğini söyledi. Derleyici `int` alanını 4'ün katı olan bir adrese hizaladığı için ad alanından sonra 3 bayt dolgu (padding) girer ve `sizeof(OGR)` 12 olur (gcc ile denendi). Ekrandaki `544502629` sayısı `"est "` baytlarının küçük sonlu (little-endian) tamsayı karşılığıdır (`0x20747365`, python ile doğrulandı); yani `id`, dosyanın 5 numaralı baytından değil 8 numaralı baytından başlayan dört bayttır. Ad dizisi `'\0'` ile bitmediği için `%s` ad alanının ötesindeki baytları da yazdırır; bu yüzden ekranda "Bu bi" yerine "Bu bir test" görünmüştür.

### 3.2 fseek ile atlayarak okuma

Aynı programda dosya başa sarılıp karakter karakter okundu, her okumadan sonra `fseek` ile bulunulan yerden ileri gidildi (ekrandan, 00:30:00):

```c
rewind(fp);
char ch;
printf("\n");
while(fread(&ch,sizeof(ch),1,fp)==1){
    printf("%c",ch);
    x+=1;
    fseek(fp,x,SEEK_CUR);
}
```

`x` başta 0 olan bir tamsayıdır. Hoca önce `x+=2` ile denedi, sonra `x+=1` yaptı. `x` her turda büyüdüğü için önce 1, sonra 2, sonra 3 karakter atlanır; ilerledikçe daha az karakter görülür. Ekranda yalnız birkaç harf çıktı (`B rssi` gibi). Hoca, sabit aralıkla atlamak için kaymanın sabit tutulması gerektiğini (örneğin her seferinde `+1` ya da `+2`) söyledi.

> **Ders sonrası not:** Kodu "Bu bir test dosyasidir." metniyle gcc'de çalıştırınca da çıktı `B rssi` oldu; ekrandaki sonuçla uyumludur. Sabit `fseek(fp, 1, SEEK_CUR)` ile her ikinci karakter okunur.

## 4. Kayıt Dosyası: Yazma, Toplu Okuma, Güncelleme, Silme

### 4.1 Kayıtların yazılması

Daha anlamlı örnekte her kaydın adı, soyadı ve kimlik numarası olan bir yapı kullanıldı: ad için 10, soyad için 10 karakter ve bir `int id`. Bu yapının boyutu 24 bayttır. Dosyaya önce 24 bayt, onun peşine 24 bayt daha yazılır; her kaydın ilk 10 baytı ad, sonraki 10 baytı soyad, son 4 baytı `id` olur. Yapı alanları bellekte nasıl peş peşe geliyorsa dosyada da öyle yerleşir. 10 kayıt yazıldığında dosya 240 bayt olur. Hoca bunu slaytın üzerine iki yan yana "24 byte" kutusu çizerek gösterdi (ekrandan, 00:35:00).

Program `N = 10` kişilik yer açar (bellekte bir dizi), dosyayı hem okuma hem yazma için açar. Ad ve soyadı kullanıcıdan almak uzun süreceği için rastgele harflerden oluşan bir `tmp` dizgisi üretilir. Kayıt yazan döngünün sonu şöyledir (ekrandan, 00:40:00):

```c
        tmp[j] = '\0';
        strcpy(temp.name,tmp);
        strcpy(temp.surname,tmp);
        temp.id = i+1;
        fwrite(&temp,sizeof(OGR),1,fp);
    }
    writeList("State 0",fp,N);
    rewind(fp);
    fread(ptr,N*sizeof(OGR),1,fp);
    yaz(ptr,N);
```

### 4.2 Listeleme ve dosyanın bayt dizisi olarak düşünülmesi

`writeList` bir başlık dizgisi, açık bir dosya işaretçisi ve kayıt sayısı alır. Önce göstergeyi başa getirir, çünkü yazma bittiğinde gösterge dosyanın sonundadır. Sonra baştan itibaren her seferinde bir yapı kadar okur ve okunan `tmp` yapısının ad, soyad, `id` alanlarını yazdırır. Okunan kayıt artık programdadır; ekrana basılabilir, değiştirilebilir, üzerinde hesap yapılabilir, ada ya da soyada göre sıralanabilir.

Hoca listeleme döngüsüne bir koşul eklemenin (örneğin `id`'si 4'ten büyük kayıtları yazdırmak) bir filtreleme yolu olduğunu gösterdi. Bir kütüphane uygulamasında "rafta olan kitapları listele" gibi işler bu tür koşullarla yapılabilir.

Dosya Not Defteri gibi bir editörde açıldığında anlamsız karakterler görünür, ama hepsinin bir anlamı vardır: ikili veri yazılmıştır. Editör dosyayı iki boyutlu gösterse de dosyayı 0. bayttan başlayan ve dosya sonu işaretiyle biten bir bayt dizisi gibi düşünmek gerekir.

Hoca ayrıca bir önceki laboratuvardaki görüntü işleme örneğini hatırlattı: BMP dosyasında renkler RGB değil BGR sırasında saklandığı için piksel yapısı da BGR sırasında tanımlanmalıydı. Yapı tanımı dosyadaki düzenle birebir aynı olmalıdır.

### 4.3 Bütün dosyayı tek seferde okumak

`fread(ptr, N*sizeof(OGR), 1, fp);` satırında `N*sizeof(OGR)` boyutunda tek bir blok bir kez okunur; yani bütün dosya tek seferde `ptr`'nin gösterdiği diziye alınır. Dosyaya N kez gidip gelmek yerine tek erişimle bütün kayıtlar elde edilir. Aynı iş `fread(ptr, sizeof(OGR), N, fp)` ile de yapılabilir; hoca ilkini daha derli toplu buldu. Yazarken de kayıtlar bir diziye doldurulup tek `fwrite` ile yazılabilirdi. `yaz` fonksiyonu diziyi gezerek yazdırır (ekrandan, 00:50:00):

```c
for(i=0;i<N;i++){
    printf("%s\t%s\t%d\n",ptr->name,ptr->surname,ptr->id);
    ptr++;
}
```

### 4.4 Kayıt güncelleme

Güncellemek için önce kaydı bulmak gerekir. `id` ile arama en kolayıdır, çünkü `id`'ler 1, 2, 3 ... diye sıralıdır ve doğrudan konuma çevrilebilir. Kod (ekrandan, 00:45:00):

```c
rewind(fp);
printf("Enter ID to update, ID must be > 0");
scanf("%d",&id);
fseek(fp,(id-1)*sizeof(OGR),SEEK_SET);
fread(&temp,sizeof(OGR),1,fp);
printf("%s\t%s\t%d\n",temp.name,temp.surname,temp.id);
strcpy(temp.name,"AAAAAAAAAA");
strcpy(temp.surname,"BBBBBBBBBB");
fseek(fp,(id-1)*sizeof(OGR),SEEK_SET);
fwrite(&temp,sizeof(OGR),1,fp);
printf("test");
writeList("State 1",fp,N);
```

Adımlar:

- Dosyanın başından `(id-1)*sizeof(OGR)` bayt ileri gidilir; bu, o `id`'ye sahip kaydın başıdır.
- Kayıt okunur. Okuma bitince gösterge kaydın sonuna geçmiştir, ama kaydın bütün alanları elimizdedir.
- Alanlar değiştirilir.
- Aynı kaydın üzerine yazmak için gösterge yeniden kaydın başına getirilir. Bu, `SEEK_SET` ile aynı hesapla ya da `SEEK_CUR` ile bir kayıt boyu geri gelerek yapılabilir.
- Yapı `fwrite` ile yazılır.

İlk denemede 10 harflik dizgiler 10 baytlık alanlara sığmadı ve karakter taşması görüldü; hoca harf sayısını bire indirdi. Hoca ayrıca yazılan yapının `id` alanının okunan kayıttan (`tmp.id`) korunması gerektiğini, aksi hâlde kayda 0 yazılacağını belirtti. 7. kayıt güncellendiğinde liste şöyle oldu (ekrandan, 00:50:00):

```text
State 1
Name    Surname ID
======================
...
AAAAAAAAA       BBBBBBBBB       7
...
```

Hoca alan uzunluklarının sınırlarına dikkat edilmesi gerektiğini söyledi. Veri tabanlarında bir ad alanına en fazla kaç karakter girilebileceği önceden belirlenir; az kullanılırsa sistem bunu kendi içinde optimize eder. `id` alanı da değiştirilebilir (derste bir kaydın `id`'si 888 yapıldı), ama `id` genellikle benzersiz ve otomatik artan bir değer olduğu için değiştirilmesi tavsiye edilmez.

> **Hocanın vurgusu:** Kaydı okuduktan sonra gösterge kaydın sonundadır. Güncel kaydı aynı yere yazmak için mutlaka geri gelinmelidir.

> **Ders sonrası not:** `strcpy(temp.name,"AAAAAAAAAA")` 10 harf ve sonlandırıcı `'\0'` ile 11 bayt yazar; 10 baytlık alana sığmaz ve komşu alanı bozar. Hocanın düzeltmesindeki gibi en fazla 9 harf kullanılmalıdır. Ayrıca `SEEK_CUR` ile geri gelirken `-sizeof(OGR)` yazılırsa ifade işaretsiz (`size_t`) olduğu için derleyici taşma uyarısı verebilir; büyük olasılıkla ekranda görülen `overflow in implicit constant conversion` uyarısı bundandır. Güvenli yazım `fseek(fp, -(long)sizeof(OGR), SEEK_CUR)` biçimidir.

### 4.5 Kayıt silme

Bir kaydı silmek, o konumdaki verileri yok etmektir. Silinen kaydın yerine önceki ya da sonraki kayıtlar kaydırılmaz. Kaydırma hesap açısından çok pahalıdır; dosyanın biraz büyük kalması sorun değildir. Bunun yerine o konuma boş bir kayıt yazılır: `id`'si `-1`, ad ve soyad alanları boş bir `empty` yapısı. Listelerken `id == -1` olan kayıtlar atlanır.

```c
printf("Enter ID to delete, ID must be > 0");
scanf("%d",&id);
fseek(fp,(id-1)*sizeof(OGR),SEEK_SET);
fwrite(&empty,sizeof(OGR),1,fp);
writeList("State 2",fp,N);
```

(ekrandan, 00:45:00; kodun bu kısmı ekranda yorum satırı içindeydi, sonra açıldı)

**Soru:** Boş kayıt yazınca oradaki eski kayıt bir yana kaydırılır mı? **Cevap:** Hayır. Yazma, bulunulan yerdeki eski verinin üzerine yapılır; böylece eski veri silinmiş olur.

Derste önce 7. kayıt güncellendi, sonra 8. kayıt silindi. Listede 8. kayıt görünmedi. Hoca bunun "kayıt hiç yok" anlamına gelmediğini, dosyada boş bir kaydın durduğunu ama yazdırırken dikkate alınmadığını vurguladı. Program bitmeden dosya kapatıldı.

## 5. İndeksle Sıralama

### 5.1 Problem

Slayttaki örnek (ekrandan, 00:35:00): her kaydı `PERSONALSTAT` yapısı olan büyük bir veri dosyası vardır. Kayıtlar rastgele dizilmiştir ama alfabetik sırayla yazdırılmak istenir. Önce kayıtları sıralamak gerekir. Ancak dosyadaki kayıtları sıralamak çok zaman ve G/Ç (I/O) işlemi ister. Sıralamanın kendi maliyeti ($O(n^2)$ gibi) bir yana, bir kaydı alıp başka yere taşımak sabit diskte RAM'e göre çok daha yavaştır. Çözüm: dosyayı sıralamak yerine bir indeks oluşturup yalnız indeksi sıralamak.

Hoca indekslemeyi veri tabanında anlatılan bir konu olarak tanıttı ve sıralamanın özel bir türü gibi düşünülebileceğini söyledi. Verilere 0, 1, 2 ... diye bir indis sütunu eklenir, ama bu sütun başka bir yapıda tutulur. Bu küçük yapı ada göre sıralanınca indisler de yer değiştirir (örneğin ada göre başa gelen kaydın indisi 1 ise sıralı dizinin başında 1 durur). Yazdırırken önce bu indisteki kayda `fseek` ile gidilir. Bu, önceki örnekteki `id`'ye göre konumlandırmanın aynısıdır.

> **Ders sonrası not:** Slayt soyadına göre sıralamadan söz eder; derste çalıştırılan kod ada (`ps_name`) göre sıraladı.

### 5.2 Kayıt dosyasının oluşturulması

Birinci program kayıtları oluşturur (ekrandan, 00:55:00):

```c
typedef struct {
    unsigned int day : 5;
    unsigned int month : 4;
    unsigned int year : 11;
} DATE;
typedef struct {
    char ps_name[19], ps_tcno[11];
    DATE ps_birth_date;
} PERSONALSTAT;

int main(){
    int j;
    FILE *fp;
    unsigned int val;
    PERSONALSTAT ps2[4];

    fp=fopen("records.dat", "wb");

    for(j=0; j<4; j++){
        printf("Enter name of the %d-th person:\n", j+1);
        scanf("%s", ps2[j].ps_name);
        printf("Enter tcno of the %d-th person:\n", j+1);
        scanf("%s", ps2[j].ps_tcno);
        printf("Enter the birth-date (day) of the %d-th person:\n", j+1);
```

Doğum tarihi bit alanlarıyla saklanır: gün 5 bit, ay 4 bit, yıl 11 bit. Program dört kişinin adını, kimlik numarasını ve doğum tarihini alır, kayıtları `records.dat` dosyasına yazar ve kapanır. Derste örnek olarak Ayşe, Ali, Hasan, Merve adları ve 1234, 4321 gibi kısa numaralar girildi.

<!-- BELİRSİZ: Doğum tarihi alanlarının okunduğu satırlar (ekranda `NOT ALLOWED: scanf("%u", &ps2[j].ps_birth_date.day)` yorumu ve `val` değişkeni görünüyor) ve dosyaya yazma satırı karede tam okunmadı. -->

> **Ek bilgi (derste anlatılmadı):** Bit alanının adresi alınamadığı için `scanf` ile doğrudan bit alanına okunamaz; bu yüzden değer önce `val` gibi sıradan bir değişkene okunup sonra alana atanır. Bu yapının boyutu gcc'de 36 bayt çıktı (19 + 11 karakter, 2 bayt dolgu, 4 baytlık tarih).

Dosya editörde açıldığında ilk kaydın adından sonra boşluklar görüldü. Ad 4 harfli olsa da ad alanı 19 karakterlik olduğu için kalan baytlar da dosyaya yazılır.

### 5.3 İndeks yapısı ve kayıtların okunması

İkinci program aynı `PERSONALSTAT` yapısını ve bir indeks yapısını kullanır (ekrandan, 01:00:00):

```c
// structure definition for the index files for our records:
typedef struct {
    int index;
    char key[NAME_LEN];
} INDEX;

int get_records(FILE* data_file, INDEX names_index[], int max_rec_num){
    int offset = 0, counter = 0, k, nm = NAME_LEN;
    char namei[NAME_LEN];

    // get only the name of the 1st PERSON: (the first 19 chars is for name field)
    nm=fread(namei, 1, NAME_LEN, data_file);
    for (k = 0; counter < max_rec_num && nm== NAME_LEN; k++){
        strcpy(names_index[k].key, namei);
        // jump into the beginning of the next person's (next record's) starting point:
        offset += sizeof(PERSONALSTAT);
        fseek(data_file, offset, SEEK_SET);
        counter++;
        // get only the name of the i-th PERSON: (the first 19 chars for each person/record)
        nm=fread(namei, 1, NAME_LEN, data_file);
```

Hoca bu yapıyı anahtar-değer (key-value) yapısı olarak tanıttı; ileride Java'daki HashMap gibi yapılarda da aynı fikrin kullanıldığını söyledi. `get_records` her kaydın yalnız ilk `NAME_LEN` baytını (adı) okur, indeks dizisine anahtar olarak koyar, `offset`'i bir kayıt boyu artırıp sonraki kaydın başına `fseek` yapar ve okunan kayıt sayısını döndürür. En fazla kayıt sayısı `MAX_REC_NUM` (derste 1000) ile sınırlanır.

`main` içinde (ekrandan, 01:10:00):

```c
num_recs_read = get_records(data_file, index, MAX_REC_NUM ) ;
printf("num_recs_read: %d\n", num_recs_read);

sort_index(index, num_recs_read);

printf("After the sorting\n");
print_indexed_records (data_file, index, num_recs_read);

fclose(data_file);
return 0;
```

Program çalışınca önce veri dosyasının adını ister (ekranda `Error: must enter index filename` ve `Filename:` görüldü, ekrandan, 01:05:00).

### 5.4 qsort ile indeks sıralama

`sort_index` önce indeks dizisindeki her elemana 0, 1, 2 ... diye indis atar; sonra `stdlib.h` içindeki `qsort` fonksiyonunu çağırır. Hoca `qsort`'un genel (jenerik) tanımlandığını anlattı: sıralama ölçütü kullanıcının yazdığı karşılaştırma fonksiyonuyla belirlenir. Çağrıya sıralanacak dizi, eleman sayısı, eleman boyutu (`sizeof(INDEX)`) ve karşılaştırma fonksiyonu verilir. Karşılaştırma fonksiyonu iki elemanın anahtarlarını (adlarını) karşılaştırır. Sıralama yalnız bellekteki indeks dizisinde yapılır; asıl veriye dokunulmaz.

Derleme sırasında `qsort`'un 4. argümanı için uyumsuz işaretçi uyarısı görüldü (ekrandan, 01:05:00): `qsort` `int (*)(const void *, const void *)` türünde bir fonksiyon beklerken verilen fonksiyonun türü `int (*)(struct INDEX *, struct INDEX *)` idi. Program yine çalıştı.

> **Ek bilgi (derste anlatılmadı):** Uyarısız bir karşılaştırma fonksiyonu şöyle yazılabilir; bu sürüm derste yazılmadı, ajan tarafından gcc ile denendi:
>
> ```c
> int compare(const void *p, const void *q){
>     return strcmp(((const INDEX*)p)->key, ((const INDEX*)q)->key);
> }
> /* qsort(index, index_count, sizeof(INDEX), compare); */
> ```

### 5.5 Kayıtların indeks sırasıyla yazdırılması

`print_indexed_records` veri dosyasını, indeks dizisini ve kayıt sayısını alır. Her `j` için indeksin `j`. elemanındaki indis değeri kayıt boyutuyla çarpılır ve `fseek(..., SEEK_SET)` ile o kaydın başına gidilir. Örneğin sıralı indeksin ilk elemanı 2 ise önce 2 numaralı kayda gidilir. `fseek` başarısız olursa hata yazılıp `exit(1)` ile çıkılır; değilse kayıt `fread` ile okunup yazdırılır.

Çalıştırınca kayıtlar Ali, Ayşe, Hasan, Merve sırasıyla, ada göre sıralı yazıldı. Ardından `records.dat` yeniden açıldı ve kayıtların dosyadaki ilk sırada (Ayşe, Ali, Hasan, Merve) kaldığı görüldü. Hoca bunun daha maliyetsiz bir sıralama mantığı olduğunu vurguladı.

## 6. Dosya Yönetim Fonksiyonları

Slayttaki son konu dosya yönetim fonksiyonlarıydı: bir dosyayı silmek, yeniden adlandırmak, geçici bir dosya ya da geçici bir dosya adı oluşturmak. Bunlar işletim sistemine göre değişebilen basit fonksiyonlardır. Örneğin bir klasörde adları karmaşık bin tane dosya varsa adlar bir diziye alınıp bir programla `dosya0`, `dosya1` ... gibi sistematik adlara çevrilebilir; yeniden adlandırma fonksiyonu eski ve yeni adı alır.

> **Ek bilgi (derste anlatılmadı):** Standart C'de bu işler `stdio.h` içindeki `remove`, `rename`, `tmpfile` ve `tmpnam` fonksiyonlarıyla yapılır.

## 7. Makefile ile Derleme

Aradan sonra Makefile anlatıldı. Önce programı parçalara bölmekle ilgili bir slayt hatırlatma olarak gösterildi (ekrandan, 01:20:00): genel (global) değişkenler kullanılıyorsa yalnız bir dosya onları tanımlamalı, `.h` dosyasında `extern int globalvar;` biçiminde bildirilmelidir. Tanım (`int globalvar;`) değişkeni oluşturur; bildirim (`extern int globalvar;`) değişkenin başka bir yerde tanımlandığını söyler. Her tanım aynı zamanda bir bildirimdir.

Programlar büyüdükçe kod parçalara bölünür; böylece aynı kod tekrar tekrar yazılmaz ve modülerlik sağlanır. Ancak bir `main` dosyası, on tane başka `.c` dosyası ve bunların başlık dosyaları olan bir projeyi derlemek zorlaşır. Tek dosyada derleyici kaynak kodu nesne dosyasına (`.o`) çevirir, bağlayıcı (linker) da örneğin `printf`'in derlenmiş hâlini bağlayarak çalıştırılabilir dosyayı üretir. Çok dosyalı projede her `.c` dosyası ayrı derlenip sonra hepsi birbirine bağlanmalıdır. Bunu her seferinde elle yazmak yönetilemez hâle gelir.

Makefile bir makro ya da emir dosyası gibidir; C ile değil, projenin inşa edilmesiyle (build) ilgilidir. İçinde projenin hangi dosyalardan oluştuğu, bunların nasıl derleneceği ve nasıl birleştirileceği yazılır. Derste anlatılan örnekte:

- `project1` hedefi `data.o`, `main.o` ve `io.o` dosyalarına bağlıdır; bu üçü `gcc` ile bağlanarak `project1` üretilir.
- `data.o`, `data.c` ve `data.h` dosyalarına bağlıdır; `data.c` derlenerek üretilir.
- `main.o`, `main.c`, `data.h` ve `io.h` dosyalarına bağlıdır.
- `io.o`, `io.c`'nin derlenmesiyle üretilir.

<!-- BELİRSİZ: Makefile slaytının satırları karede okunmadı; yukarıdaki bağımlılıklar altyazıdan kuruldu. -->

`make` çağrılınca önce bağımlılıklar sırayla üretilir, sonra bağlama yapılır. Yalnız bir kaynak dosya değiştiyse yalnız onun `.o` dosyası yeniden üretilir; diğerleri hazır olduğu için dokunulmaz. Projenin hangi dosyaya bağlı olduğunu gösteren bu yapıya bağımlılık grafiği (dependency graph) denir. Makefile'da makro da tanımlanabilir: uzun dosya listesi büyük harfle `OBJECTS` gibi bir ada atanır ve `$(OBJECTS)` ile kullanılır; böylece dosya daha kısa ve derli toplu olur.

Slayttaki kullanım (ekrandan, 01:25:00): Makefile ve kaynak dosyalar hazırlanınca `make` kullanılabilir. Dosyanın adı `Makefile` ya da `makefile` ise `make` komutu onu tanır. Başka bir ad kullanılmak istenirse `make -f mymakefile` yazılır.

Hoca bu yaklaşımın farklı diller için CMake olarak genelleştirildiğini söyledi. "Zaten IDE kullanıyoruz" itirazına cevabı şuydu: IDE'nin kullanılamadığı ortamlar olabilir (örneğin gömülü sistemler); orada kodu elle derlemek gerekir ve inşa ortamını Makefile ya da CMake ile önceden tasarlamak gerekir.

## 8. İkili Arama Ağacı ve Özyineleme

### 8.1 Ağacı dizi ya da bağlı yapı ile kurmak

Dersin son bölümünde ayrık matematikte görülen ikili ağaçların C'de nasıl kurulacağı ve özyinelemeli fonksiyonların kullanımı gösterildi. İkili ağaç iki yolla oluşturulabilir: bağlı yapı (bağlı liste mantığı) ya da dizi. Dizi ile kurmak, ağacın seviyesine göre $2^n$'e varan yer açmayı gerektirir; ağaç dengeli ise mantıklıdır. Dengesiz ağaçta çok boşluk kalır ve dizi verimli olmaz. Derste ağacın dengeli olmayacağı varsayılarak yapılarla çalışıldı.

Düğüm yapısı (ekrandan, 01:30:00):

```c
#include <stdio.h>
typedef struct treeNode{
    int data;
    struct treeNode *left;
    struct treeNode *right;
}TNODE;
```

Düğümde şimdilik tek bir tamsayı tutulur. Hoca, verinin ad, soyad gibi alanlardan oluşması durumunda ayrı bir yapı tanımlayıp düğümde ona işaretçi tutmanın mantıklı olduğunu söyledi. Bağlı listelerdeki gibi düğüm kendi türünden iki işaretçi tutar: sol ve sağ çocuk. Ağacın en tepedeki düğümüne kök (root) denir; kök bilindiğinde bütün düğümlere erişilebilir.

Hoca ağacın kuruluşunu çizerek hatırlattı: 4, 7, 6, 8, 15, 2 sırasıyla gelen verilerde ilk eleman 4 köktür. 7, 4'ten büyük olduğu için sağa gider; 6 sağa gidip 7'nin soluna yerleşir; 8 ve 15 sağ tarafta yerlerini bulur; 2 ise 4'ün soluna gider.

### 8.2 createNode

```c
TNODE* createNode(int d){
    TNODE* temp = (TNODE*) malloc(sizeof(TNODE));
    temp->data = d;
    temp->left = temp->right = NULL;
    return temp;
}
```

(ekrandan, 01:35:00)

Fonksiyon `TNODE*` döndürür, çünkü kök de bir işaretçidir. Oluşturulan düğüm fonksiyon bittikten sonra da yaşamalıdır; bu yüzden `malloc` kullanılır. `malloc` `void*` döndürür, `TNODE*` türüne dönüştürülür. İstenirse `calloc` da kullanılabilir. Yeni düğümün iki çocuğu başta `NULL` olur.

`main` içinde elle küçük bir ağaç kuruldu:

```c
int main(){
    TNODE* root;

    root = createNode(10);
    root->left = createNode(5);
    root->right = createNode(15);
```

Önceden `NULL` olan sol ve sağ işaretçiler artık yeni düğümleri gösterir.

Derlemede `createNode` için "conflicting types" hatası ve "assignment makes pointer from integer without a cast" uyarıları çıktı (ekrandan, 01:45:00). Fonksiyon `main`'den sonra tanımlandığı için önce bildirilmemişti; prototip (`TNODE* createNode(int d);`) eklendi. Kalan uyum hatası da `malloc` için `stdlib.h` eklenmemesinden kaynaklanıyordu.

> **Hocanın vurgusu:** Fonksiyon bittikten sonra yerel değişkenler yok olur. Düğümün yaşamasını garanti etmenin yolu, yeri yığın (heap) bölgesinde açmaktır; burada `static` kullanmak mümkün değildir, `malloc` şarttır. Bağlı listelerde de aynısı yapıldı.

### 8.3 Ağaçta gezinme

Bilinen üç gezinme (traversal) vardır: preorder, inorder ve postorder. Kökten başlayıp ya sola ya sağa gidilir; hangi yöne önce gidildiğine ve kökün ne zaman yazıldığına göre sıra değişir. Hoca, ayrık matematikteki ifade ağacıyla bağlantı kurdu: aynı ağaçta `A + B` inorder, `+ A B` preorder, `A B +` postorder yazılıştır.

- Preorder: kök, sol, sağ. Önce kökteki düğüm yazılır, sonra sol alt ağaç yeni bir ağaçmış gibi gezilir, sonra sağ alt ağaç.
- Inorder: sol, kök, sağ. Gidilebildiği kadar sola gidilir, en son noktadaki veri yazılır, sonra sağa geçilir.
- Postorder: sol, sağ, kök. Önce gidilebildiği kadar sola, sonra sağa gidilir; çocuğu kalmayan düğümün verisi yazılır.

Preorder için yalnız köke ihtiyaç vardır. Bu tür algoritmalarda özyineleme işi çok kolaylaştırır. Döngüyle gezmek de mümkündür, ama sola inildikten sonra geri gelebilmek için geride kalan düğümleri saklamak gerekir. Hoca internette yinelemeli (iterative) preorder koduna baktı: bulunulan düğümün verisi yazılır, düğüm bir yığına (stack) itilir, sola gidilir; gidilecek yer boşsa yığından çekilir (pop) ve sağa gidilir. Bunun için `push` ve `pop` da yazılmalıdır. Özyinelemeli çağrılar arka planda zaten yığın kullandığı için bu uzun kod gereksiz kalır.

Kök `NULL` ise ağaç boştur ve fonksiyon hiçbir şey yapmadan döner. Derste yazılan üç fonksiyon şöyledir (preorder'ın başlığı ekrandan, 01:40:00; gövdeler hocanın yazdığı sırayla anlatımdan, gcc ile derlendi):

```c
void preOrder(TNODE* root){
    if(root != NULL){
        printf("%d ", root->data);
        preOrder(root->left);
        preOrder(root->right);
    }
}
void postOrder(TNODE* root){
    if(root != NULL){
        postOrder(root->left);
        postOrder(root->right);
        printf("%d ", root->data);
    }
}
void inOrder(TNODE* root){
    if(root != NULL){
        inOrder(root->left);
        printf("%d ", root->data);
        inOrder(root->right);
    }
}
```

Hoca ilk denemede preorder kodunu kopyalayıp adlarını değiştirdiği için yanlış sıra aldı, sonra satırların yerini değiştirerek düzeltti. 10 kök, 5 sol, 15 sağ olan ağaç için çıktılar şunlardır:

```text
preorder : 10 5 15
postorder: 5 15 10
inorder  : 5 10 15
```

### 8.4 İkili arama ağacına ekleme

Elle "sağa ekle, sola ekle" demek mantıklı değildir; ağaç ikili arama ağacının kuralına göre kurulmalıdır. Kural: eklenen veri bulunulan düğümdeki veriden büyükse sağa, değilse sola gidilir. `createBST` fonksiyonu kökü `NULL` olan yeni bir ağaçla başlar, kullanıcı `-1` girene kadar veri alır ve her veriyi `insertNode` ile ekler. İlk girilen verinin `-1` olmadığı kabul edilir.

Kök yalnız bir kez, ilk eklemede değişir. Bu yüzden `insertNode` kökü döndürür ve çağıran tarafta `root = insertNode(root, data)` yazılır; işaretçinin adresini göndermeye gerek kalmaz.

```c
TNODE* insertNode(TNODE* root, int data){
    if(root == NULL){
        root = createNode(data);
        return root;
    }
    else if(data > root->data){
        root->right = insertNode(root->right, data);
    }
    else{
        root->left = insertNode(root->left, data);
    }
    return root;
}
```

(ilk satırlar ekrandan, 01:55:00; özyinelemeli çağrılar ve son `return` anlatımdan)

Burada `root`, ana ağacın kökü olarak düşünülmemelidir: her alt ağacın da bir kökü vardır ve aynı fonksiyon alt ağaçlar için de çalışır. Bir yerde mutlaka `NULL`'a ulaşılır ve yeni düğüm orada oluşturulup bir üst düğümün ilgili işaretçisine bağlanır. Hoca yinelemeli ekleme yolunun çok karmaşık olduğunu, özyinelemeli düşünmenin daha kolay olduğunu söyledi.

`createBST` her eklemeden sonra ağacı inorder yazdırır. Inorder bir ikili arama ağacında verileri her zaman sıralı verir. Derste girilen 8, 4, 18, 6, 2, 10, 15 değerleriyle çıktı her adımda sıralı kaldı. Aşağıdaki program ekrandaki parçalarla anlatımdan birleştirildi; `createBST`'nin gövdesi karede tam görünmediği için anlatımdan kuruldu. Program `gcc -Wall` ile uyarısız derlendi ve bu girdiyle çalıştırıldı:

```c
#include <stdio.h>
#include <stdlib.h>
typedef struct treeNode{
    int data;
    struct treeNode *left;
    struct treeNode *right;
}TNODE;
TNODE* createNode(int d);
void preOrder(TNODE* root);
void postOrder(TNODE* root);
void inOrder(TNODE* root);
void createBST();
TNODE* insertNode(TNODE* root, int data);
int main(){
    TNODE* root;
    root = createNode(10);
    root->left = createNode(5);
    root->right = createNode(15);
    preOrder(root); printf("\n");
    postOrder(root); printf("\n");
    inOrder(root); printf("\n");
    createBST();
    return 0;
}
void createBST(){
    TNODE* root = NULL;
    int data;
    do{
        printf("Enter data: ");
        scanf("%d", &data);
        if(data != -1){
            root = insertNode(root, data);
            inOrder(root); printf("\n");
        }
    }while(data!=-1);
}
/* insertNode, createNode, preOrder, postOrder ve inOrder yukarıdaki gibidir. */
```

Çalıştırma sonucu (girdiler sırayla 8 4 18 6 2 10 15 -1):

```text
10 5 15
5 15 10
5 10 15
Enter data: 8
Enter data: 4 8
Enter data: 4 8 18
Enter data: 4 6 8 18
Enter data: 2 4 6 8 18
Enter data: 2 4 6 8 10 18
Enter data: 2 4 6 8 10 15 18
Enter data:
```

### 8.5 Ağacın belleğini bırakmak ve alıştırma önerisi

`-1` girilip çıkıldığında ağacın belleği temizlenmelidir. `free(root)` demek işe yaramaz, çünkü kök başka düğümleri, onlar da başka düğümleri gösterir. Eklemenin tersi gibi en uçtaki düğüme kadar inilir ve `NULL` görülene kadar her düğüm ayrı ayrı `free` edilir. Hoca bunu silme işlemiyle aynı mantıkta düşünmeyi önerdi.

Hoca alıştırma olarak `insertNode`'un değer döndürmeyen (`void`) bir sürümünün yazılmasını önerdi: bu durumda kökün adresi gönderilir ve fonksiyon çift işaretçi (`TNODE **`) alır.

> **Ek bilgi (derste anlatılmadı):** Belleği bırakmak için postorder sırası uygundur: önce iki alt ağaç bırakılır, sonra düğümün kendisi. Böylece bir düğüm bırakıldıktan sonra onun çocuklarına erişmek gerekmez.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:39:46): `fread(ptr, N*sizeof(OGR), 1, fp);` satırı ne yapar?

> **Çözüm:** `N*sizeof(OGR)` baytlık tek bir blok bir kez okunur; yani dosyadaki N kaydın tamamı tek seferde `ptr`'nin gösterdiği bellek alanına kopyalanır. Dosyaya N kez gidip gelmekten daha uygundur. `fread(ptr, sizeof(OGR), N, fp)` da aynı sonucu verir.

**Soru 2** (derste sözlü, 01:31:06): `createNode` fonksiyonunun prototipi nasıl olmalıdır?

> **Çözüm:** Fonksiyon bir tamsayı alır ve yeni düğümün adresini, yani `TNODE` türünden bir işaretçi döndürür: `TNODE* createNode(int d);`. Kök de bir işaretçi olduğu için dönen değer doğrudan köke atanabilir.

**Soru 3** (derste sözlü, 01:31:57): Fonksiyonda oluşturulan düğümün fonksiyon bittikten sonra da yaşaması için ne kullanılmalıdır?

> **Çözüm:** `return` tek başına yetmez. Düğümün yeri `malloc` ile yığın (heap) bölgesinde açılmalıdır; yerel değişkenler fonksiyon bitince yok olur.

**Soru 4** (derste sözlü, 01:39:11): `createNode` içinde hangi değişkenler tanımlıdır? Fonksiyon bittikten sonra `d`'ye erişilebilir mi?

> **Çözüm:** Tanımlı değişkenler parametre `d` ve yerel işaretçi `temp`'tir. `temp->left` ve `temp->right` değişken değil, gösterilen yapının üyeleridir. `d` ve `temp` yereldir; fonksiyon bitince yok olurlar ve erişilemezler. Yaşamaya devam eden, `malloc` ile açılan alandır; adresi `return temp` ile dışarı verilir.

**Soru 5** (derste sözlü, 01:34:42): Bir ağaçta gezinme kaç farklı biçimde yapılır?

> **Çözüm:** En bilinen üç biçim: preorder (kök, sol, sağ), inorder (sol, kök, sağ), postorder (sol, sağ, kök). 10 kök, 5 sol, 15 sağ olan ağaçta sırasıyla `10 5 15`, `5 10 15`, `5 15 10` çıkar.

**Soru 6** (derste sözlü, 01:36:32): Bütün ağacı preorder gezmek için fonksiyona ne verilmelidir?

> **Çözüm:** Yalnız kök (`root`). Kökten bütün düğümlere erişilebilir; fonksiyon alt ağaçlar için kendini yeniden çağırır.

## Dersin Toparlaması

Derste rastgele erişimli dosyalar tamamlandı. Konum göstergesi `fseek` ile istenen yere götürülür, `ftell` ile yeri öğrenilir, `rewind` ile başa sarılır. Kayıtlar sabit boyutlu yapılar olarak yazıldığında `(id-1)*sizeof(KAYIT)` hesabıyla herhangi bir kayda doğrudan gidilir; böylece kayıt okuma, yerinde güncelleme ve boş kayıt yazarak silme yapılır. Bütün dosya tek bir `fread` ile belleğe alınabilir. Büyük dosyaları sıralamak yerine yalnız (indis, anahtar) çiftlerinden oluşan küçük bir indeks dizisi `qsort` ile sıralanır ve kayıtlara bu sırayla `fseek` yapılır; asıl dosya değişmez.

Ardından çok dosyalı projelerin Makefile ve `make` ile derlenmesi anlatıldı: bağımlılıklar tanımlanır, yalnız değişen dosyalar yeniden derlenir. Son bölümde ikili arama ağacı yapılarla kuruldu; düğümler `malloc` ile açıldı, gezinmeler ve ekleme özyinelemeyle birkaç satırda yazıldı. Inorder gezinmenin ikili arama ağacında sıralı çıktı verdiği görüldü. Hoca bağlı listelerle ilgili daha kapsamlı örneklerin (başa, araya, sona ekleme) sonraki derse kaldığını söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
