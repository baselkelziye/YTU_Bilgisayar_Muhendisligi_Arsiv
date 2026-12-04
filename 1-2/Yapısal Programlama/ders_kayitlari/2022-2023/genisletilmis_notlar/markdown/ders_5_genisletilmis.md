# Ders 5 Genişletilmiş Notu: BMP Görüntü Dosyası İşleme; Uygulama 5: Bağlı Listede Dosya Okuma, Seçmeli Sıralama ve Dosyaya Yazma

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Görüntü Dosyası Biçimleri: BMP, PPM ve PGM
- 2. Piksel Yapısı ve Programın Hazırlığı
- 3. BMP Başlığını Okuma ve Kopyalama
- 4. Resmi Matrise Okuma, 90 Derece Döndürme ve Yazma
- 5. Kanal Sırası Deneyi ve Olası İyileştirmeler
- 6. Renkli Resmi Gri Seviyeye Çevirme
- 7. Uygulama 5: Problem Tanımı
- 8. Düğüm Yapısı ve Dosyadan Bağlı Liste Kurma
- 9. Satırı Ayrıştırma: strtok, atoi, strcpy
- 10. Listeyi Yazdırma
- 11. Özyinelemeli Seçmeli Sıralama ve Fonksiyon İşaretçisi
- 12. Sıralanmış Listeyi Dosyaya Yazma
- Örnek Sorular

## 1. Görüntü Dosyası Biçimleri: BMP, PPM ve PGM

Dersin ilk bölümünde dosya işlemleri bir görüntü işleme örneği üzerinden uygulandı. Amaç, BMP türündeki bir resmi okuyup programda bir matrise almak, 90 derece döndürmek ve yeni bir dosyaya yazmaktı. Ardından aynı mantıkla resmin gri seviyeye çevrilmesi gösterildi.

BMP dosyası Not Defteri ile açıldığında okunamayan karakterler görünür, çünkü ikili (binary) bir dosyadır. Yapısı önce bir başlık (header), ardından veri (data) kısmıdır. Bu nedenle BMP, rastgele erişimli dosya mantığıyla ya da blok okuma/yazma yöntemleriyle daha rahat yönetilir.

Karşılaştırma için PPM dosyası açıldı. PPM metin tabanlıdır: içinde resmin boyutları, en büyük renk değeri ve her pikselin R, G, B değerleri doğrudan sayı olarak görünür. PGM de benzer şekilde açıldığında piksel değerleri görülebilen bir biçimdir. BMP ise "biraz daha karmaşıktır".

Resmi okumak, önce resmin biçimini bilmek demektir. BMP biçimine bakıldığında 24 bitlik bu resim için ilk 54 bayt başlıktır, sonrası piksel verisidir.

## 2. Piksel Yapısı ve Programın Hazırlığı

Her pikseli saklamak için bir yapı tanımlandı. Kanal değerlerini `int` olarak almak dosyadan dönüşümü zorlaştıracağı için her kanal bir karakter olarak, pozitif sayılar kümesinden yani `unsigned char` olarak tutuldu (ekrandan, 00:15:00):

```c
#include <stdio.h>
#include <stdlib.h>

struct pixel{
    unsigned char r, g, b;
}PIXEL;

#define SIZE 600
```

Normalde resmin yatay ve düşey piksel sayısına göre dinamik bellek ayrılmalıdır. Derste "birkaç gereksiz satırla uğraşmamak" için `#define SIZE 600` ile 600 x 600'lük sabit bir matris kullanıldı; 512 x 512'lik resim bunun içinde kullanılacaktı.

> **Hocanın vurgusu:** Normalde bu şekilde olmaz; başlıktan genişlik ve yükseklik okunduktan sonra `malloc` ile tam gereken kadar yer açılır. Burada hızlı iş yapmak için üst sınırdan yer açıldı.

Dosya işaretçileri tanımlanıp iki dosya açıldı: biri okumak için giriş resmi, diğeri yazmak için yeni resim (ekrandan, 00:20:00):

```c
FILE *fIn, *fOut;
fIn = fopen("images/lena_color.bmp","r");
fOut= fopen("images/lena_rotate.bmp","w+");
```

Giriş resmi, görüntü işlemede sıkça kullanılan bir test resmidir. Çıkış dosyası `"w+"` ile açılır; aynı adda bir dosya varsa içeriği silinir.

> **Hocanın vurgusu:** İki dosya açıldıysa ikisi de ayrı ayrı kapatılmalıdır. `fclose`, `free` ile aynı mantıktadır: alınan bir kaynak sisteme geri verilir; yalnız erişim yolu farklıdır.

Dosyanın açılıp açılmadığının (`fIn == NULL`) kontrolü öğrencilere bırakıldı.

## 3. BMP Başlığını Okuma ve Kopyalama

İlk 54 bayt, 54 elemanlı sabit bir `unsigned char` dizisine okunur ve aynen çıkış dosyasına yazılır. Döndürülen resmin boyutları (512 x 512) aynı kalacağı için başlık değiştirilmeden kullanılabilir.

Hoca rastgele erişimli dosyalarda `fread` kullanmanın zorunlu olmadığını hatırlattı: rastgele erişimin özü, `fseek` ve `ftell` ile dosya konum göstergesinin (file position indicator) yerini değiştirebilmektir. Derste başlık karakter karakter `getc` ile okundu, sonra toplu olarak `fwrite` ile yazıldı (ekrandan, 00:20:00):

```c
unsigned char byte[54];
for(i=0;i<54;i++){
    byte[i] = getc(fIn);
}

fwrite(byte,sizeof(unsigned char),54,fOut);
```

`fwrite` bir `void` işaretçisi alır: nereden okunacağı (`byte`), bir öğenin boyutu (`sizeof(unsigned char)`), öğe sayısı (54) ve dosya. Aynı iş boyut olarak `54 * sizeof(...)` ve sayı olarak 1 verilerek de yapılabilir. Çıktı açısından fark yoktur; performans farkı ayrıca ölçülmelidir.

Veriyi yazmadan önce resmin yüksekliği, genişliği ve bit derinliği bilinmelidir. Bu bilgiler başlıktadır. Hocaya göre 18. bayt yüksekliği, 22. bayt genişliği, 28. bayt bit derinliğini verir.

> **Hocanın vurgusu:** Bunlar ezberlenecek şeyler değildir. Bir dosya biçiminin belgesine (data sheet) bakılarak bulunur.

Değerler `unsigned char` dizisinde durduğu için tür dönüşümü yapılır: ilgili baytın adresi alınır, `int*` türüne çevrilir ve bu işaretçinin gösterdiği değer okunur (ekrandan, 00:25:00):

```c
height = *(int*)&byte[18];
width = *(int*)&byte[22];
bitDepth = *(int*)&byte[28];

printf("Height %d, Width %d, Depth %d\n",height, width, bitDepth);
```

İlk derlemede değişken adı bir yerde yanlış yazıldığı için hata alındı ve düzeltildi. Çalıştırınca ekranda 512, 512 ve 24 değerleri görüldü. Çıkış dosyası bu noktada yalnız 54 baytlık başlığı içeriyordu; giriş resminin özelliklerine bakıldığında 512 x 512 boyut ve 24 bit derinlik doğrulandı.

> **Ders sonrası not:** Derste 18. baytın yükseklik, 22. baytın genişlik olduğu söylendi; BMP'nin yaygın başlık yapısında büyük olasılıkla 18. bayt genişlik, 22. bayt yüksekliktir. Örnek resim kare olduğu için sonuç değişmedi.

> **Ek bilgi (derste anlatılmadı):** BMP'de bit derinliği 28. bayttan başlayan 2 baytlık bir alandır; `*(int*)` ile okununca sonraki 2 bayt da okunur. Sıkıştırmasız dosyada bu baytlar sıfır olduğu için sonuç 24 çıkar. Ayrıca BMP'de her satır 4'ün katına tamamlanır; 512 x 3 = 1536 bayt zaten 4'ün katı olduğu için bu örnekte dolgu yoktur.

## 4. Resmi Matrise Okuma, 90 Derece Döndürme ve Yazma

Başlıktan sonra piksel verisi okunur. Veri sayı olduğu için `PIXEL` türünde iki matris açılır: kaynak (`source`) ve hedef (`dest`). Hoca, yapısal programlama mantığına daha uygun olsun diye matris tanımını yukarı aldı.

Okuma iç içe iki döngüyle yapılır. Hoca, `fread` ile 512 ya da 512 x 512 pikselin tek seferde okunabileceğini, ama en temel yolu göstermek için karakter karakter okuyacağını söyledi.

> **Hocanın vurgusu:** Geleneksel sıra R, G, B'dir, ama BMP'de önce B, sonra G, sonra R gelir. Dosya nasıl yazıldıysa öyle okunur. Bu yüzden önce `b`, sonra `g`, sonra `r` okunur.

Okuma tamamlandığında sabit diskteki veri RAM'deki matrise gelmiş olur. Bundan sonra istenen her işlem (döndürme, küçültme, büyütme, filtreleme) matris üzerinde yapılır. Döndürme için hoca 2 x 2'lik bir örnek çizdi: 1, 2, 3, 4 elemanlı matrisin devriğini (transpozunu) almak ve satırları ters çevirmek gibi düşünülebilir. Dönüş yönü (saat yönü ya da tersi) önemli değildir.

Döndürme döngüsünde hedefte satır indisi `j`, sütun indisi `height-1-i` olur (ekrandan, 00:30:00). Matris üzerinde çalışılırken kanalların hangi sırayla atandığı önemli değildir; önemli olan her kanalın kendi karşılığına atanmasıdır.

Ardından hedef matris dosyaya yazılır. Okumanın simetriği düşünülür: orada `getc` vardı, burada `putc` kullanılır ve yine B, G, R sırası izlenir. Yazma döngüsünde dış döngü yükseklik, iç döngü genişlik üzerinden döner, çünkü resim devriği alınmış gibidir.

Derleme sırasında "noktalı virgül" hatası alındı. Bir öğrenci `typedef` yazılmadığını hatırlattı. `typedef` olmadan `PIXEL` bir tür adı değil, değişken adı olur; tür olarak `struct pixel` yazmak gerekirdi. `typedef` eklenince program çalıştı ve 512 x 512'lik, döndürülmüş, piksel kaybı olmayan bir resim elde edildi.

Programın derste görülen ve anlatılan parçalardan toplanmış hali aşağıdadır. Döndürme satırları, başlık kısmı ve döngü başlıkları ekrandandır (00:20:00, 00:25:00, 00:30:00); okuma ve yazma döngülerinin gövdeleri anlatımdan kurulmuştur.

<!-- BELİRSİZ: Okuma döngüsünün gövdesi ve yazma döngüsünün gövdesi karelerde görünmüyor; aşağıdaki satırlar anlatımdan (B, G, R sırasıyla getc/putc) kuruldu. Matrislerin tam tanım yeri de karede görünmüyor. -->

```c
#include <stdio.h>
#include <stdlib.h>

typedef struct pixel{
    unsigned char r, g, b;
}PIXEL;

#define SIZE 600
PIXEL source[SIZE][SIZE], dest[SIZE][SIZE];

int main(){
    FILE *fIn, *fOut;
    fIn = fopen("images/lena_color.bmp","r");
    fOut= fopen("images/lena_rotate.bmp","w+");
    int height, width, bitDepth;
    int i, j;
    unsigned char byte[54];
    for(i=0;i<54;i++){
        byte[i] = getc(fIn);
    }
    fwrite(byte,sizeof(unsigned char),54,fOut);
    height = *(int*)&byte[18];
    width = *(int*)&byte[22];
    bitDepth = *(int*)&byte[28];
    printf("Height %d, Width %d, Depth %d\n",height, width, bitDepth);

    for(i=0;i<width;i++){
        for(j=0;j<height;j++){
            source[i][j].b = getc(fIn);   /* anlatımdan */
            source[i][j].g = getc(fIn);
            source[i][j].r = getc(fIn);
        }
    }
    for(i=0;i<width;i++){
        for(j=0;j<height;j++){
            dest[j][height-1-i].r = source[i][j].r;
            dest[j][height-1-i].g = source[i][j].g;
            dest[j][height-1-i].b = source[i][j].b;
        }
    }
    for(i=0;i<height;i++){
        for(j=0;j<width;j++){
            putc(dest[i][j].b,fOut);      /* anlatımdan */
            putc(dest[i][j].g,fOut);
            putc(dest[i][j].r,fOut);
        }
    }
    fclose(fIn);
    fclose(fOut);
    return 0;
}
```

Bu hali `gcc -Wall` ile derlendi ve 4 x 4'lük yapay bir 24 bit BMP ile çalıştırıldı; başlık değerleri doğru okundu ve piksel matrisi 90 derece döndürülmüş olarak yazıldı.

> **Ek bilgi (derste anlatılmadı):** 600 x 600'lük bir `PIXEL` matrisi yaklaşık 1 MB yer tutar. Böyle büyük diziler `main` içinde yerel olarak tanımlanırsa yığın (stack) taşabilir; bu yüzden global tanım ya da `malloc` tercih edilir. İkili dosyalar Windows'ta `"rb"` ve `"wb"` ile açılmalıdır; metin modunda satır sonu dönüşümü ve 0x1A baytı veriyi bozabilir.

## 5. Kanal Sırası Deneyi ve Olası İyileştirmeler

Hoca, yazma sırasını değiştirince ne olacağını göstermek için çıkış dosyasının adını değiştirdi ve veriyi B, G, R yerine R, G, B sırasıyla yazdı. Kırmızı ve mavi kanallar yer değiştirdiği için resim farklı göründü: mavi kanal baskın hale geldi.

> **Hocanın vurgusu:** Verinin biçimi neyse ona dikkat etmek gerekir.

Önerilen iyileştirmeler:

- Başlık 54 kez `getc` yerine tek bir `fread` ile `byte` dizisine okunabilir; döngüye gerek kalmaz.
- Yapının alanları `r, g, b` yerine dosyadaki sırayla `b, g, r` diye tanımlanırsa piksel verisi blok halinde doğrudan yapıya okunabilir.
- Resim küçültülerek daha küçük boyutta saklanabilir; bu durumda başlıktaki boyut bilgileri de güncellenmelidir.

## 6. Renkli Resmi Gri Seviyeye Çevirme

İkinci örnek daha önce hazırlanmış bir koddu ve hızlıca gösterildi. Renkli resmi gri yapmak, üç kanalı tek kanala indirmek demektir. Görüntü işlemede kullanılan formül, bir pikselin kırmızı değerinin yüzde 30'u, yeşilin yüzde 59'u ve mavinin yüzde 11'inin toplamıdır (ekrandan, 00:35:00):

$$Gri = 0{,}30\,R + 0{,}59\,G + 0{,}11\,B$$

```c
struct image_pr{
    unsigned char r;
    unsigned char g;
    unsigned char b;
};
typedef struct image_pr Image;

unsigned char rgb2gray(Image buff){
    return (buff.r*0.3) + (buff.g*0.59) + (buff.b*0.11); //conversion formula
}
```

<!-- BELİRSİZ: Yapının ilk satırları ve main fonksiyonunun gövdesi karede görünmüyor; yukarıdaki yapı başı (struct image_pr{ ve r alanı) anlatımdan tamamlandı. -->

Ana programda yine aynı mantıkla başlık okunup `fwrite` ile yazılır, yükseklik ve genişlik alınır. Her piksel `rgb2gray` fonksiyonuna gönderilir ve dönen değer (`tmp`) yeni dosyaya üç kez yazılır: `tmp, tmp, tmp`. Böylece B, G, R kanallarının üçü de aynı değeri alır. Kodda işlemin ne kadar sürdüğü de ölçülüyordu.

Gri resmin boyutu renkli resimle aynı çıktı (768 KB). Hoca bunun sebebini açıkladı: aynı değeri üç kez yazmadan da gri resim saklanabilirdi, ama BMP biçimi buna izin vermediği için değer üç kanala da yazılmak zorundadır.

Doğrulama: $512 \cdot 512 \cdot 3 + 54 = 786\,486$ bayt; bu da $786\,486 / 1024 \approx 768$ KB eder.

Hoca bu mantığın genelliğini vurguladı: Paint gibi bir programda "farklı kaydet" ile BMP dosyasını PNG ya da TIFF gibi sıkıştırılmış bir biçime çevirmek de arka planda aynı işi yapar. Dosya okunur, veri matrise alınır, istenen algoritma uygulanır ve başka biçimde yazılır. Filtreleme, büyütme ve küçültme de aynı yoldan yapılır.

## 7. Uygulama 5: Problem Tanımı

Dersin ikinci bölümü bir uygulama oturumuydu ve "Yapısal Uygulama 5" başlıklı sunumla başladı. Problem slaytta şöyle verildi (ekrandan, 00:40:00):

İçerisinde ID bilgisi, Name ve Department bilgilerini içeren bir dataset txt dosyasını okuyup ID'ye göre büyükten küçüğe ve küçükten büyüğe sıralayarak bunları 2 farklı txt dosyasına yazan program.

Yazılacak fonksiyonlar slaytta listelendi:

- `File_Read`: txt dosyasını okur.
- `Split_Data`: txt dosyasındaki bilgileri ID, Name ve Department olarak ayırır.
- `PrintList`: bağlı listeyi yazdırır.
- `Sort_Data`: seçmeli sıralama (selection sort) ile verileri ID'ye göre sıralar.
- `Sort_Ascending`: küçükten büyüğe sıralama için.
- `Sort_Descending`: büyükten küçüğe sıralama için.
- `File_Write`: dosyaya `fputs` ile biçimli yazar.
- `File_Write_wfprintf`: dosyaya `fprintf` ile yazar.

Veri dosyasında her satırda virgülle ayrılmış bir ID, bir ad ve bir bölüm kısaltması vardı ve ID'ler karışık sıradaydı (ekrandan, 01:30:00):

```text
4,Ali,BLM
200,Ahmet,ELM
21,Mehmet,KOM
2,Ayse,EHM
```

## 8. Düğüm Yapısı ve Dosyadan Bağlı Liste Kurma

Önce bağlı listenin düğüm yapısı tanımlandı (ekrandan, 00:50:00). Ad en fazla 50, bölüm en fazla 20 karakterlik statik dizilerde tutulur. `next` işaretçisi her düğümü bir sonrakine bağlar.

```c
typedef struct DATA{
    int ID;
    char Name[50];
    char department[20];
    struct DATA *next;
}data;
```

`main` içinde `data* head;` tanımlandı. Listenin başı kaybedilmemelidir; arama ve sıralama gibi işlemler başlık üzerinden yapılacağı için `head` `main`'de tutulur.

`File_Read`, `data` türünde işaretçi döndüren ve iki parametre alan bir fonksiyondur: dosya adı ve ayırıcı (delimiter). Ayırıcı, satırlar virgülle ayrıldığı için `Split_Data` içinde kullanılacaktır. Fonksiyon dosyayı `fopen` ile `"r"` modunda açar; bu mod var olan bir dosyayı okumak içindir. Okunan satırlar 255 karakterlik bir tampona (`buf`) alınır.

`fgets(buf, 255, fp)` bir satırı okur; dosya bittiğinde `NULL` döner. İlk satır `head` düğümüne yazılır; dosya boşsa fonksiyon `NULL` döndürür. Sonraki satırlar için döngüde her seferinde `malloc` ile yeni düğüm açılır, önceki düğümün `next`'ine bağlanır, `Split_Data` ile doldurulur ve "önceki düğüm" ilerletilir. Döngü bitince son düğümün `next`'i `NULL` yapılır ki gezinirken listenin sonu belli olsun. Dosya okunduğu için `fclose` ile kapatılır (ekrandan, 01:00:00 ve 01:05:00).

```c
data* File_Read(char *File_Name,char delimiter[2]){
    FILE *fp=fopen(File_Name,"r");
    char buf[255];

    data* head=(data*)malloc(sizeof(data));
    data* curr_data;
    data* prev_data;

    if(fgets(buf,255,fp)!=NULL){
        printf("%s",buf);
        Split_Data(head,buf,delimiter);
    }
    else{
        return NULL;
    }
    prev_data=head;
    while(fgets(buf,255,fp)!=NULL){
        printf("%s",buf);
        curr_data=(data*)malloc(sizeof(data));
        prev_data->next=curr_data;
        Split_Data(curr_data,buf,delimiter);
        prev_data=curr_data;
    }
    prev_data->next=NULL;
    fclose(fp);
    return head;
}
```

İlk çalıştırmada yalnız bir satır okundu. Bir öğrenci `main` içinde fonksiyona verilen ayırıcı argümanının virgül olması gerektiğini söyledi; düzeltildikten sonra bütün satırlar okundu.

<!-- BELİRSİZ: Düzeltmeden önceki main satırı karede `head=File_Read("Dataset.txt",",\0");` gibi görünüyor; hatanın tam olarak hangi karakterde olduğu kareden kesinleşmiyor. -->

## 9. Satırı Ayrıştırma: strtok, atoi, strcpy

`Split_Data`, okunan satırı alanlarına ayırıp verilen düğüme yazar. Bunun için `string.h` kütüphanesi eklenir.

**Soru (asistan sınıfa):** `strtok` ne yapar? **Cevap:** Virgülle ayrılmış bir diziyi bölmemizi sağlar; ilk çağrıda ilk ayırıcıdan önceki kısmı döndürür.

İlk parça ID'dir. Metin olduğu için `atoi` ile tam sayıya çevrilir. Sonraki parçalar için `strtok`'a tampon yerine `NULL` verilir; `NULL` ile çağrıldığında aynı dizinin kalan kısmından okumaya devam eder. Tampon yeniden verilirse her seferinde ilk parça okunur.

Ad ve bölüm `strcpy` ile kopyalanır. Asistan burada bir noktaya dikkat çekti: `strcpy` yer açmaz. Yapıdaki ad ve bölüm alanları işaretçi olarak tanımlansaydı `strcpy`'den önce onlara yer açmak gerekirdi; burada statik diziler kullanıldığı için gerek yoktur.

Bölüm satırın sonunda olduğu için okunan parçanın sonunda satır sonu karakteri (`\n`) de gelir. Bu karakterin yerine `'\0'` yazılarak dizi sonlandırılır.

```c
void Split_Data(data* holder, char buff[255],char delimiter[2]){
    char *token;
    token=strtok(buff,delimiter);
    holder->ID=atoi(token);
    token=strtok(NULL,delimiter);
    strcpy(holder->Name,token);          /* anlatımdan */
    token=strtok(NULL,delimiter);        /* anlatımdan */
    token[strlen(token)-1]='\0';         /* anlatımdan */
    strcpy(holder->department,token);
}
```

<!-- BELİRSİZ: İlk dört satır ve son strcpy satırı ekrandan (00:55:00, 01:00:00); ortadaki üç satır karede görünmüyor, "token - 1" ve satır sonunu '\0' yapma anlatımından kuruldu. -->

> **Ek bilgi (derste anlatılmadı):** Dosyanın son satırı satır sonu karakteriyle bitmiyorsa `token[strlen(token)-1]='\0'` son harfi siler. Daha güvenli yol, ayırıcıya `"\n"` eklemek ya da `strcspn` ile satır sonunu bulup silmektir.

## 10. Listeyi Yazdırma

`Print_List`, `head` `NULL` olana kadar listeyi gezer ve her düğümü yazdırır (ekrandan, 01:10:00). `head` burada fonksiyonun yerel kopyası olduğu için `main`'deki baş işaretçisi değişmez.

```c
void Print_List(data* head){
    while (head!=NULL){
        printf("ID: %d, Name: %s, Department: %s\n",head->ID,head->Name,head->department);
        head=head->next;
    }
}
```

Çalıştırınca liste yapı biçiminde, dosyadaki sırayla yazıldı.

## 11. Özyinelemeli Seçmeli Sıralama ve Fonksiyon İşaretçisi

### 11.1 Fikir

Asistan seçmeli sıralamayı bir şekil üzerinden anlattı. Listedeki ID'ler 3, 6, 4, 2 olsun. Önce bütün liste gezilip en büyük eleman (6) bulunur, listeden çıkarılır ve başa yazılır. Kalan 3, 4, 2 arasında yeniden en büyük bulunur ve ikinci sıraya konur. Bu işlem her seferinde bulunan eleman çıkarılıp kalanlar arasında arama yapılarak sürer.

Karşılaştırma ölçütü fonksiyon işaretçisiyle dışarıdan verilir. Böylece aynı `Sort_Data` fonksiyonu hem artan hem azalan sıralama yapar: "en büyük" yerine "koşulu en iyi sağlayan" eleman aranır.

### 11.2 Kod

Asistanın önceden hazırladığı çalışan sürüm aşağıdadır (ekrandan, 01:25:00 ve 01:40:00):

```c
data* Sort_Data(data* head,int (*Sort_Condition)(int,int)){
    if(head == NULL || head->next == NULL)
        return head;

    int max = head->ID;
    data *prev = head;
    data *to_move = NULL;
    data *tmp = head->next;

    //find maximum value in rest(head->next)
    while(tmp != NULL) {
        if(Sort_Condition(tmp->ID,max)){
            max=tmp->ID;
            to_move=prev;
        }
        prev=tmp;
        tmp=tmp->next;
    }
    if(to_move==NULL){
        head->next=Sort_Data(head->next,Sort_Condition);
        return head;
    }
    prev=to_move;
    to_move=prev->next;
    prev->next=prev->next->next;
    to_move->next=Sort_Data(head,Sort_Condition);
    return to_move;
}
```

<!-- BELİRSİZ: Hazır sürümün 99. satırdan sonrası 01:40:00 karesinde görünmüyor; döngü sonrası satırlar 01:25:00 karesindeki derste yazılan sürümden ve 01:32:27'deki parantez düzeltmesinden alındı. -->

Adım adım:

- Liste boşsa ya da tek düğümlüyse sıralanacak bir şey yoktur; `head` döner.
- `max` başlangıçta `head->ID` kabul edilir.
- `prev`, gezilen düğümden bir öncekini tutar. `to_move`, koşulu sağlayan düğümün bir öncekini tutar; bir düğümü tek yönlü listeden çıkarmak için öncekine erişmek gerekir. `tmp` listeyi gezer; böylece `head` kaybedilmez.
- Döngüde `Sort_Condition(tmp->ID, max)` doğruysa `max` güncellenir ve `to_move = prev` yapılır.
- `to_move` `NULL` kaldıysa en uç değer zaten baştadır. Baş yerinde bırakılır ve kalan liste (`head->next`) özyinelemeli olarak sıralanır.
- Değilse bulunan düğüm listeden çıkarılır: `prev->next = prev->next->next` ile önceki düğüm sonrakine bağlanır. Asistan bunu üç düğümlü bir şekille gösterdi: ortadaki silinecekse birinci doğrudan üçüncüye bağlanır.
- Çıkarılan düğüm başa konur ve `next`'ine kalan listenin sıralanmış hali bağlanır: `to_move->next = Sort_Data(head, Sort_Condition)`. Fonksiyon kendini çağırdığı için özyinelemelidir (recursive).

**Soru:** `to_move`'u tam olarak ne için kullandık? **Cevap:** Listeyi bir kez gezip en uç elemanı bulduktan sonra onu listeden çıkarmak için. Tek yönlü listede bir düğümü çıkarmak için önceki düğüm gerekir; `to_move` bu önceki düğümü tutar.

Karşılaştırma fonksiyonları derste `Sort_Ascending` ve `Sort_Descending` adlarıyla yazıldı. Gövdeleri karede görünmedi.

<!-- BELİRSİZ: Sort_Ascending ve Sort_Descending gövdeleri karelerde yok; aşağıdaki hal programın davranışından çıkarıldı. -->

```c
int Sort_Ascending(int a, int b){ return a < b; }
int Sort_Descending(int a, int b){ return a > b; }
```

`Sort_Descending` ile her adımda en büyük ID başa gelir ve liste büyükten küçüğe dizilir. `Sort_Ascending` ile en küçük ID başa gelir.

> **Ek bilgi (derste anlatılmadı):** Derste yazılan ilk sürümde parametre `int(Sort_Condition)(int,int)` biçimindeydi (ekrandan, 01:15:00); hazır sürümde `int (*Sort_Condition)(int,int)`. C'de fonksiyon türünde bir parametre otomatik olarak fonksiyon işaretçisine dönüştürüldüğü için ikisi de aynı anlama gelir.

### 11.3 Derste Yaşanan Hata

İlk çalıştırmada azalan sıralama doğru çıktı (200, 21, 4, 2), ama artan sıralama yanlış çıktı (21, 4, 2, 200) (ekrandan, 01:30:00). Asistan hazır sürümle yan yana karşılaştırdı. Bir öğrenci `while` döngüsünün olması gerekenden büyük bir kısmı kapsadığını fark etti: `if (to_move == NULL)` ile başlayan blok ve sonrası döngünün içine yazılmıştı (ekrandan, 01:20:00 ve 01:25:00). Bu yüzden fonksiyon listenin yalnız ilk karşılaştırmasından sonra karar veriyordu. Süslü parantez döngünün sonuna taşınınca sıralama doğru çalıştı.

Bu davranış derleyiciyle de denetlendi: hatalı sürüm aynı veriyle önce azalan, sonra artan sıralandığında tam olarak ekrandaki 21, 4, 2, 200 sırasını üretir; düzeltilmiş sürüm 2, 4, 21, 200 sırasını üretir. Azalan sıralamanın doğru çıkması tesadüftür: ilk karşılaştırmada bulunan eleman bu veride zaten en büyük elemandı.

## 12. Sıralanmış Listeyi Dosyaya Yazma

Kalan yazma fonksiyonları vakit kazanmak için hazır kod üzerinden anlatıldı. Küçükten büyüğe sıralanmış liste `fputs` ile, büyükten küçüğe sıralanmış liste `fprintf` ile yazdırıldı (ekrandan, 01:35:00 ve 01:40:00).

```c
void File_Write(data* head, char *File_Name,char delimiter ){
    FILE *fp=fopen(File_Name,"w");
    char tmp[20];
    while(head!=NULL){
        itoa(head->ID,tmp,10);
        fputs(tmp,fp);
        fputc(delimiter,fp);
        fputs(head->Name,fp);
        fputc(delimiter,fp);
        fputs(head->department,fp);
        fputc('\n',fp);
        head=head->next;
    }
    fclose(fp);
    return ;
}

void File_Write_wfprintf(data* head, char *File_Name,char delimiter ){
    FILE *fp=fopen(File_Name,"w");
    char tmp[20];
    while(head!=NULL){
        fprintf(fp,"%d,%s,%s\n",head->ID,head->Name,head->department);
        head=head->next;
    }
    fclose(fp);
    return ;
}
```

Yukarıda okuma modu kullanıldığı gibi burada yazma modu (`"w"`) kullanılır. Bu adda bir dosya zaten varsa içi boşaltılır. `File_Write` döngüde `itoa` ile ID'yi 10 tabanında metne çevirir, `fputs` ile yazar; ayırıcıyı ve satır sonunu `fputc` ile tek karakter olarak ekler. `File_Write_wfprintf` aynı çıktıyı tek `fprintf` çağrısıyla üretir; bu fonksiyonda `tmp` dizisi ve `delimiter` parametresi kullanılmaz.

Hoca, sayıyı metne çevirme ihtiyacının projede de çıkabileceğini, `itoa`'nın bu amaçla kullanılabileceğini ekledi. Çalıştırınca yeni txt dosyaları oluştu; biri çalışma klasörünün dışına yazıldığı için ilk bakışta klasörde görünmedi.

Asistan aynı işlerin farklı fonksiyonlarla yapılmasının bilinçli olduğunu, çeşitliliği görmek için farklı yolların denendiğini belirtti. Virgülle ayrılmış veri ayrıştırma ve yazma kısımları projelerde de yol gösterici olacak şekilde tasarlanmıştı.

> **Ek bilgi (derste anlatılmadı):** `itoa` standart C kütüphanesinde yoktur; Windows derleyicilerinde bulunur ama Linux'taki `gcc`/glibc ile derlenmez. Taşınabilir karşılığı `sprintf(tmp, "%d", head->ID);` ya da `snprintf`'tir.

Düzeltilmiş program bütün olarak (`Sort_Ascending`/`Sort_Descending` gövdeleri ve `Split_Data`'nın kurulan satırları dahil) `gcc -Wall` ile derlendi ve yukarıdaki dört satırlık veriyle çalıştırıldı; azalan sırada 200, 21, 4, 2, artan sırada 2, 4, 21, 200 çıktı ve `fprintf` sürümü dosyaya aynı satır biçiminde yazdı. `File_Write` ise `itoa` yüzünden Linux'ta derlenmediği için denetlenmedi.

## Örnek Sorular

### Soru 1 (ekrandan, 00:40:00)

İçerisinde ID bilgisi, Name ve Department bilgilerini içeren bir dataset txt dosyasını okuyup ID'ye göre büyükten küçüğe ve küçükten büyüğe sıralayarak bunları 2 farklı txt dosyasına yazan programı `File_Read`, `Split_Data`, `PrintList`, `Sort_Data` (selection sort), `Sort_Ascending`, `Sort_Descending`, `File_Write` (fputs) ve `File_Write_wfprintf` (fprintf) fonksiyonlarıyla yazınız.

**Çözüm (derste verildi):** Bölüm 8-12'deki fonksiyonlar. Özet akış:

```text
head = File_Read("Dataset.txt", ",")      -> satırları bağlı listeye al
Print_List(head)
head = Sort_Data(head, Sort_Descending)   -> 200, 21, 4, 2
File_Write_wfprintf(head, ...)            -> fprintf ile dosyaya
head = Sort_Data(head, Sort_Ascending)    -> 2, 4, 21, 200
File_Write(head, ...)                     -> fputs/fputc ile dosyaya
```

### Soru 2 (derste sözlü, 00:52:50)

`strtok` fonksiyonu ne yapar? Sonraki çağrılarda ilk argüman olarak neden `NULL` verilir?

**Cevap (derste verildi):** Diziyi verilen ayırıcıya göre parçalar; ilk çağrıda ilk ayırıcıdan önceki parçayı döndürür. `NULL` ile çağrıldığında aynı dizinin kaldığı yerden devam eder. Tampon yeniden verilirse her seferinde ilk parça döner.

### Soru 3 (derste sözlü, 01:23:57)

Seçmeli sıralamada `to_move` değişkeni ne için kullanılır?

**Cevap (derste verildi):** Bulunan en uç düğümün bir öncekini tutar. Tek yönlü listede düğüm, öncekinin `next`'i değiştirilerek (`prev->next = prev->next->next`) çıkarılır; bu yüzden önceki düğüm gereklidir.

### Soru 4 (derste sözlü, 00:26:07)

BMP piksel verisi okunurken neden önce mavi (B) kanal okunur?

**Cevap (derste verildi):** Çünkü BMP biçiminde kanallar B, G, R sırasıyla yazılmıştır. Dosya nasıl yazıldıysa öyle okunur.

## Dersin Toparlaması

Bu derste dosya işlemleri iki uygulamayla pekiştirildi. İlk bölümde ikili bir dosya olan BMP resmi ele alındı: 54 baytlık başlık kopyalandı, başlıktan tür dönüşümüyle boyut ve bit derinliği okundu, piksel verisi B, G, R sırasıyla bir yapı matrisine alındı, matris 90 derece döndürülüp yeniden dosyaya yazıldı. Kanal sırasının yanlış yazılmasının renkleri nasıl bozduğu ve gri seviye dönüşümünün $0{,}30R + 0{,}59G + 0{,}11B$ formülüyle yapıldığı gösterildi.

İkinci bölümde metin dosyasından okunan virgülle ayrılmış kayıtlar bağlı listeye alındı. `fgets`, `strtok`, `atoi` ve `strcpy` ile satırlar ayrıştırıldı; fonksiyon işaretçisi alan özyinelemeli bir seçmeli sıralama ile liste hem artan hem azalan sıraya kondu ve sonuçlar `fputs`/`fputc` ile ve `fprintf` ile iki farklı dosyaya yazıldı. Derste yaşanan parantez hatası, döngü sınırlarının algoritmanın doğruluğunu nasıl etkilediğini de gösterdi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
