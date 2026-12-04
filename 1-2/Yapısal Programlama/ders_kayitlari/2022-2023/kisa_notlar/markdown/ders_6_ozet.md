# Ders 6 Çalışma Özeti

## Genel Konular

- Sıralı erişim ve rastgele erişim (random access) dosyalar
  - Sıralı erişimde dosya konum göstergesi (file position indicator) dosyanın başından başlar; her okuma ya da yazma onu okunan/yazılan miktar kadar ileri taşır ve geri alınamaz. Sonraki işlem göstergenin kaldığı yerden devam eder.
  - Sıralı erişimli metin dosyalarında alanları ayırmak için virgül, noktalı virgül gibi ayraçlar gerekir. Güncelleme, silme gibi veri tabanı tarzı işlemler bu düzende zordur.
  - Rastgele erişimde konum göstergesi istenen yere götürülür ve oradan okuma/yazma yapılır. Kayıtlar genelde yapı (struct) ya da karakter dizisi olarak, `sizeof` kadar sabit boyutlu bloklar hâlinde yazıldığı için ayraç gerekmez.
  - Okuma ve yazma yine aynı fonksiyonlarla (`fread`, `fwrite`, `fscanf`, `fprintf` ...) yapılır; fark yalnız konumlandırmadadır.
- `fseek`, `ftell`, `rewind`
  - Slayttaki tanım (ekrandan, 00:15:00): `int fseek(FILE *stream, long int offset, int whence);`
    - `stream`: dosya işaretçisi.
    - `offset`: karakter cinsinden kayma miktarı, negatif olabilir. İkili dosyada bayt sayısıdır; metin dosyasında ya 0 ya da `ftell`'in döndürdüğü bir değerdir.
    - `whence`: kaymanın sayılacağı başlangıç noktası: `SEEK_SET` (dosya başı), `SEEK_CUR` (göstergenin şu anki yeri), `SEEK_END` (dosya sonu). Üçü de `stdio.h` içinde tanımlıdır.
  - `SEEK_SET` ile negatif, `SEEK_END` ile pozitif kayma dosyanın dışına çıkar; kullanılmaz.
  - Konumlar dizi indisleri gibi 0'dan başlar: `fseek(fp, 10, SEEK_SET)` 10 numaralı indise, yani 11. karaktere götürür.
  - `ftell(fp)`: göstergenin dosyanın neresinde olduğunu döndürür. Dosya baştan sona okunduktan sonra döndürdüğü değer dosyanın bayt cinsinden boyutudur.
  - `rewind(fp)`: göstergeyi dosyanın başına getirir; `fseek(fp, 0, SEEK_SET)` ile aynı işi yapar.
  - Asıl iş `fseek` ile yapılır; `ftell` ve `rewind` yardımcı fonksiyonlardır.
- Yapı bloklarıyla okuma ve kayıt işlemleri
  - Bir yapı (`OGR`: `char name[5]; int id;`) kadar bayt okunduğunda dosyadaki baytlar yapının alanlarına sırasıyla kopyalanır; dosyanın ne içerdiğine bakılmaz (ekrandan, 00:25:00).
  - Ad, soyad (`char[10]` + `char[10]`) ve `int id` içeren 24 baytlık yapıdan 10 kayıt dosyaya yazıldı, sonra okundu (ekrandan, 00:40:00).
  - Bütün dosya tek seferde okunabilir: `fread(ptr, N*sizeof(OGR), 1, fp);`. Bu, N kez dosyaya gidip gelmekten daha uygundur.
  - Güncelleme: `fseek(fp, (id-1)*sizeof(OGR), SEEK_SET);` ile kayda gidilir, okunur, alanlar değiştirilir, aynı konuma yeniden gidilip `fwrite` ile üzerine yazılır (ekrandan, 00:45:00).
  - Silme: kayıt yerine `id`'si `-1`, ad/soyad alanları boş bir yapı yazılır. Diğer kayıtlar kaydırılmaz; listelerken `id == -1` olan kayıtlar atlanır.
- İndeksle sıralama
  - Dosyadaki kayıtları yerinde sıralamak, diskte takas çok yavaş olduğu için pahalıdır. Bunun yerine yalnız (indis, anahtar) çiftlerinden oluşan küçük bir indeks dizisi sıralanır (ekrandan, 00:35:00).
  - Örnekte `PERSONALSTAT` (ad, kimlik no, bit alanlı doğum tarihi) kayıtları `records.dat` dosyasına yazıldı, sonra `INDEX` (`int index; char key[NAME_LEN];`) dizisine yalnız adlar okundu (ekrandan, 00:55:00 ve 01:00:00).
  - Dizi `stdlib.h`'deki genel amaçlı `qsort` ile, kullanıcı tanımlı bir karşılaştırma fonksiyonuna göre sıralandı.
  - Yazdırırken her indis için `fseek(data_file, index[j].index*sizeof(PERSONALSTAT), SEEK_SET)` ile kayda gidilip okundu. Kayıtlar ada göre sıralı yazıldı, asıl dosya değişmedi.
- Dosya yönetim fonksiyonları
  - Dosya silme, yeniden adlandırma, geçici dosya ve geçici dosya adı oluşturma fonksiyonları vardır. Örneğin bir klasördeki çok sayıda dosyayı programla sistematik olarak yeniden adlandırmakta kullanılır.
- Makefile
  - Çok dosyalı bir projede her `.c` dosyası ayrı derlenip (`.o`) sonra bağlanır (link). Bunu her seferinde elle yazmak zordur.
  - Makefile, hedefin hangi dosyalara bağlı olduğunu ve nasıl üretileceğini anlatan bir kural dosyasıdır. `make` yalnız değişen dosyaları yeniden derler (bağımlılık grafiği).
  - Makro tanımlanabilir (ör. `OBJECTS`), `$(OBJECTS)` ile kullanılır.
  - Dosya adı `Makefile` ya da `makefile` ise `make` onu kendisi bulur; başka adda ise `make -f mymakefile` kullanılır (ekrandan, 01:25:00).
  - CMake bu fikrin farklı diller için genelleştirilmiş hâlidir. IDE kullanılamayan ortamlarda (ör. gömülü sistemler) önem kazanır.
- İkili arama ağacı (binary search tree) ve özyineleme
  - Ağaç dizi ya da bağlı yapı ile kurulabilir. Dizi, dengeli ağaçta mantıklıdır; dengesiz ağaçta çok boşluk kalır. Derste bağlı yapı kullanıldı.
  - Düğüm: `int data; struct treeNode *left; struct treeNode *right;` (`TNODE`) (ekrandan, 01:30:00).
  - `createNode(d)`: düğüm `malloc` ile açılır, veri yazılır, `left` ve `right` `NULL` yapılır, adres döndürülür (ekrandan, 01:35:00).
  - Gezinmeler: preorder (kök, sol, sağ), inorder (sol, kök, sağ), postorder (sol, sağ, kök). Özyinelemeyle birkaç satırda yazılır.
  - `insertNode(root, data)`: kök `NULL` ise yeni düğüm oluşturulup döndürülür; veri kökten büyükse sağ alt ağaca, değilse sol alt ağaca özyinelemeli eklenir, sonra kök döndürülür (ekrandan, 01:55:00).
  - `createBST()`: `-1` girilene kadar sayı alıp ağaca ekler; her eklemeden sonra inorder yazdırma sıralı çıktı verir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Konum göstergesinin geri alınamaması sıralı erişimin temel dezavantajıdır; rastgele erişimin bütün işi `fseek` ile yapılır.
  - Kaydı güncellerken kayıt okunduktan sonra gösterge kaydın sonuna geçmiştir; üzerine yazmak için aynı konuma yeniden gidilmelidir.
- Dosyayı bir bayt dizisi gibi düşünmek gerekir; Not Defteri'nde iki boyutlu görünmesi önemsizdir. İkili veriler editörde anlamsız karakterler olarak görünür, bu normaldir.
- Silme işleminde kayıtlar kaydırılmaz; boş kayıt yazmak eski verinin üzerine yazmaktır.
  - Kaydırma hesaplama açısından pahalıdır; dosyanın biraz büyük kalması sorun değildir.
- Kimlik (ID) alanı genelde benzersizdir ve değiştirilmez; aramada ve konumlandırmada kullanılır.
- Fonksiyon bittikten sonra yaşaması gereken düğüm yerel değişken olamaz; `malloc` ile yığın (heap) bölgesinde açılmalıdır. Yerel değişkenler fonksiyon bitince yok olur (kapsam ve ömür kuralları).
- Ağaç gezinmesini döngüyle yazmak için ziyaret edilen düğümleri bir yığında (stack) saklamak gerekir; özyinelemeli çağrılar bu yığını kendiliğinden kullandığı için kod çok kısalır.
- Ağacın belleğini `free(root)` ile bırakmak yetmez; yapraklara kadar inip her düğüm ayrı ayrı `free` edilmelidir.

## Kısa Tekrar Notları

- `fseek(fp, offset, whence)`; `whence` = `SEEK_SET` / `SEEK_CUR` / `SEEK_END`.
- `fseek(fp, 0, SEEK_SET)` ≡ `rewind(fp)`.
- `ftell(fp)` = göstergenin konumu; sona gelindiyse dosya boyutu.
- `i`. kayda (1'den sayılırsa) gitmek: `fseek(fp, (i-1)*sizeof(KAYIT), SEEK_SET)`.
- Bir kayıt geri gelmek: `SEEK_CUR` ile kayıt boyutunun negatifi kadar kayma.
- Silme = `id = -1` olan boş kayıtla üzerine yazma; listelerken atla.
- İndeksleme: dosyayı değil, (indis, anahtar) dizisini `qsort` ile sırala, sonra `fseek` ile sırayla eriş.
- `make` yalnız değişen dosyaları derler; adı farklıysa `make -f dosya`.
- BST ekleme: büyükse sağa, değilse sola, `NULL`'da yeni düğüm.
- Preorder: kök-sol-sağ; inorder: sol-kök-sağ; postorder: sol-sağ-kök. BST'de inorder sıralı verir.

## Detaylı Açıklamalar

- `ftell` örneğinde (ekrandan, 00:20:00) 24 baytlık bir metin dosyası 1'er karakter `fread` ile okundu ve her 5 karakterde bir konum yazıldı. Başta konum 0, okuma bitince 24 çıktı; dosya boyutu da 24 bayt olarak raporlandı. Türkçe karakterler bu okuma biçiminde bozuk göründü.
- `OGR` yapısı (`char name[5]; int id;`) ile metin dosyasından blok okumada (ekrandan, 00:25:00 ve 00:30:00) dosyanın baytları yapının alanlarına doğrudan kopyalandı: ad alanına ilk baytlar, `id` alanına sonraki 4 baytın tamsayı karşılığı geldi. Ekranda `Bu bir test -- 544502629` gibi bir çıktı görüldü.
  - Ders sonrası not: Hoca yapının boyutunu 5 + 4 = 9 bayt olarak söyledi. Derleyici `int` alanını 4'ün katına hizaladığı için araya 3 bayt dolgu (padding) girer ve `sizeof(OGR)` 12 olur (gcc ile denendi). Ekrandaki `544502629` değeri de `"est "` baytlarının küçük sonlu (little-endian) tamsayı karşılığıdır, yani `id` alanı 5 numaralı bayttan değil, dolgudan sonra 8 numaralı bayttan başlamıştır (python ile doğrulandı).
- Aynı dosyada karakter atlama denemesi (ekrandan, 00:30:00):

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

  - `x` her adımda büyüdüğü için önce 1, sonra 2, sonra 3 karakter atlanır; okunan karakter sayısı azalır. Sabit atlama için `fseek(fp, 1, SEEK_CUR)` gibi sabit kayma kullanılır.
- Kayıt güncelleme kodu (ekrandan, 00:45:00):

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
```

  - Bu sürümde 10 harflik dizgi, sonlandırıcı `'\0'` ile 11 bayt tutar ve 10 baytlık alana sığmaz; hoca taşmayı görünce harf sayısını bire indirdi. Çalıştırınca 7. kayıt `AAAAAAAAA BBBBBBBBB 7` olarak güncellendi (ekrandan, 00:50:00).
  - Hoca ikinci `fseek` yerine `SEEK_CUR` ile kayıt boyutunun negatifi kadar geri gelmeyi de gösterdi. Ders sonrası not: `-sizeof(OGR)` işaretsiz (`size_t`) bir ifade olduğu için derleyici taşma uyarısı verebilir; büyük olasılıkla ekrandaki `overflow in implicit constant conversion` uyarısı da bundandır. Güvenli yazım `fseek(fp, -(long)sizeof(OGR), SEEK_CUR)` biçimidir.
- İndeksle sıralama örneğinde `PERSONALSTAT` yapısı (ekrandan, 00:55:00):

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
```

  - Doğum tarihi bit alanlarıyla tutulur (5 + 4 + 11 bit). Bu yapının boyutu gcc ile 36 bayt çıktı. Kayıtlar `records.dat` dosyasına `"wb"` kipinde yazıldı. Ad alanı 19 karakter olduğu için kısa adlardan sonra dosyada boş baytlar görünür.
  - `get_records`, ilk kaydın adını (`NAME_LEN` bayt) okur, `INDEX` dizisine anahtar olarak kopyalar, `offset += sizeof(PERSONALSTAT)` ile bir sonraki kaydın başına `fseek` yapar ve okunan kayıt sayısını döndürür (ekrandan, 01:00:00).
  - `sort_index`, indisleri 0, 1, 2, ... diye atayıp diziyi `qsort` ile sıralar. Ekranda karşılaştırma fonksiyonu `INDEX*` parametreli yazıldığı için `qsort` uyumsuz işaretçi uyarısı verdi (ekrandan, 01:05:00); `qsort` karşılaştırma fonksiyonunun `const void *` parametreli olmasını bekler.
  - Dört kayıt girildikten sonra çıktı ada göre Ali, Ayşe, Hasan, Merve sırasında geldi; `records.dat` içindeki sıra değişmedi.
- Makefile'da hedef `project1`'in `data.o`, `main.o`, `io.o` dosyalarına bağlı olduğu, her `.o` dosyasının da kendi `.c` ve `.h` dosyalarından `gcc` ile üretildiği anlatıldı. Yalnız bir dosya değişirse yalnız onun `.o` dosyası yeniden üretilir. <!-- BELİRSİZ: Makefile'ın satırları karede okunmadı; dosya adları altyazıdan alındı. -->
- İkili arama ağacı örneğinde önce elle kurulan üç düğümlü ağaç (10 kök, 5 sol, 15 sağ) gezildi. Çıktılar: preorder `10 5 15`, postorder `5 15 10`, inorder `5 10 15`. Ardından `createBST` ile 8, 4, 18, 6, 2, 10, 15 girildi; her eklemeden sonra inorder çıktı sıralı kaldı. Kodun tam hâli gcc ile derlenip bu girdiyle çalıştırıldı (genişletilmiş nota bakın).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
