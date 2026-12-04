# Ders 5 Çalışma Özeti

## Genel Konular

- BMP görüntü dosyasının yapısı ve rastgele erişimli dosya olarak okunması
  - Bir BMP dosyası önce sabit uzunlukta bir başlık (header), ardından piksel verisi içerir. Derste kullanılan 24 bitlik dosyada başlık 54 bayttır.
  - PPM/PGM gibi metin tabanlı biçimlerde açınca boyut, en büyük renk değeri ve piksel değerleri doğrudan okunur. BMP ise ikili (binary) bir biçimdir; Not Defteri ile açınca anlamsız karakterler görünür.
  - Dosya, karakter karakter (`getc`) ya da blok halinde (`fread`) okunabilir. Rastgele erişimin özü `fseek`/`ftell` ile dosya konum göstergesini değiştirebilmektir; `fread` kullanmak zorunlu değildir.
- Pikseli temsil eden yapı
  - Her piksel üç kanallıdır: `unsigned char r, g, b;`. İşaretsiz karakter kullanılır, çünkü her kanal 0-255 aralığında bir bayttır.
  - `typedef` ile `PIXEL` türü tanımlanır. `typedef` yazılmazsa tür adı olarak `struct pixel` kullanmak gerekir (derste bu yüzden derleme hatası alındı).
- Başlığın kopyalanması ve başlıktan bilgi çekme
  - İlk 54 bayt `getc` ile bir `unsigned char byte[54]` dizisine okunur ve `fwrite(byte, sizeof(unsigned char), 54, fOut);` ile çıkış dosyasına yazılır.
  - Yükseklik, genişlik ve bit derinliği başlıktaki 18., 22. ve 28. baytlardan, `*(int*)&byte[18]` biçiminde tür dönüşümüyle okunur (ekrandan, 00:25:00).
  - Derste örnek resim 512 x 512 ve 24 bit derinlikte çıktı. Bu değerler dosya özellikleriyle karşılaştırılarak doğrulandı.
- Resmi matrise okuma, 90 derece döndürme ve yeniden yazma
  - Piksel verisi iki boyutlu `PIXEL` matrisine okunur. BMP'de kanal sırası B, G, R'dir. Dosya nasıl yazıldıysa öyle okunur.
  - Döndürme: `dest[j][height-1-i] = source[i][j]` (her kanal için ayrı ayrı; ekrandan, 00:30:00).
  - Hedef matris `putc` ile yine B, G, R sırasıyla dosyaya yazılır. Kanal sırası yanlış yazılırsa (örneğin R, G, B) renkler bozulur; derste bu deneyle mavi kanalın baskın hale geldiği gösterildi.
- Renkli resmi gri seviyeye çevirme
  - Formül: $Gri = 0{,}30\,R + 0{,}59\,G + 0{,}11\,B$ (ekrandan, 00:35:00).
  - Elde edilen tek değer BMP biçimine uymak için üç kanala da aynen yazılır. Bu yüzden gri dosyanın boyutu renkli dosyayla aynı kalır (768 KB).
- Uygulama: bağlı listede dosya okuma, sıralama ve dosyaya yazma
  - Problem: ID, ad ve bölüm bilgilerini virgülle ayrılmış olarak içeren bir txt dosyasını okuyup ID'ye göre büyükten küçüğe ve küçükten büyüğe sıralamak, sonuçları iki farklı txt dosyasına yazmak (ekrandan, 00:40:00).
  - Fonksiyonlar: `File_Read`, `Split_Data`, `Print_List`, `Sort_Data`, `Sort_Ascending`, `Sort_Descending`, `File_Write`, `File_Write_wfprintf`.
  - Düğüm yapısı: `int ID; char Name[50]; char department[20]; struct DATA *next;` ve `typedef ... data;` (ekrandan, 00:50:00).
- `fgets`, `strtok`, `atoi`, `strcpy` ile satır okuma ve ayrıştırma
  - `fgets(buf, 255, fp)` satır okur; dosya sonunda `NULL` döner.
  - `strtok(buf, delimiter)` ilk çağrıda ilk ayırıcıya kadar olan parçayı döndürür; sonraki parçalar için ilk argüman `NULL` verilir.
  - `atoi` metni tam sayıya çevirir. `strcpy` statik dizilere kopyalar; alanlar işaretçi olsaydı önce yer açmak gerekirdi.
- Özyinelemeli seçmeli sıralama (selection sort) ve fonksiyon işaretçisi
  - `Sort_Data(data* head, int (*Sort_Condition)(int,int))`: listede koşula göre "en uç" düğümü bulur, onu listeden çıkarır, başa koyar ve kalan liste için kendini yeniden çağırır.
  - Karşılaştırma fonksiyonu parametre olarak verildiği için aynı fonksiyon hem artan hem azalan sıralama yapar.
- Dosyaya yazma: `fputs`/`fputc` ve `fprintf`
  - `File_Write` sayıyı `itoa` ile metne çevirip `fputs` ve `fputc` ile alan alan yazar; `File_Write_wfprintf` aynı işi tek `fprintf` ile yapar (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Dosya nasıl yazıldıysa öyle okunur
  - BMP'de kanallar B, G, R sırasıyla saklanır. Okurken de yazarken de bu sıraya uyulmalıdır. Matris üzerinde işlem yaparken kanal adlarının sırası önemli değildir.
- Biçimin "veri sayfasına" bakmak
  - Başlıktaki hangi baytın hangi bilgiyi tuttuğu ezberlenmez; dosya biçiminin belgesine bakılır.
- Açılan her dosya ayrı ayrı kapatılmalı
  - `fclose`, alınan kaynağı sisteme geri vermek bakımından `free` ile aynı mantıktadır.
- Normalde `malloc` ile yer açılmalı
  - Derste hız için 600 x 600'lük sabit matris kullanıldı; doğrusu başlıktan okunan genişlik ve yüksekliğe göre dinamik bellek ayırmaktır.
- `strtok` ile `NULL` kullanımı
  - İkinci ve sonraki çağrılarda yine tampon verilirse her seferinde ilk parça okunur.
- Fonksiyonların çeşitliliği
  - Aynı iş farklı fonksiyonlarla (`fputs` ve `fprintf`, `getc` ve `fread`) yapılabilir; uygulamada bu çeşitliliği göstermek amaçlandı.

## Kısa Tekrar Notları

- 24 bit BMP: 54 bayt başlık + piksel verisi; piksel başına 3 bayt, sıra B, G, R.
- Başlıktan alan okumak: `*(int*)&byte[k]`.
- 512 x 512 x 3 + 54 = 786486 bayt, yaklaşık 768 KB.
- 90 derece döndürme: `dest[j][height-1-i] = source[i][j]`.
- Gri seviye: $0{,}30R + 0{,}59G + 0{,}11B$; sonuç üç kanala aynen yazılır.
- `typedef` olmadan tanımlanan yapı türü `struct ad` diye kullanılır.
- `fgets` dosya sonunda `NULL` döner; `strtok` sonraki çağrılarda `NULL` alır.
- Selection sort: en uç elemanı bul, çıkar, başa koy, kalan için tekrarla.
- Fonksiyon işaretçisi ile karşılaştırma ölçütü dışarıdan verilir: artan için `a < b`, azalan için `a > b`.
- Listeden düğüm çıkarma: `prev->next = prev->next->next;`.

## Detaylı Açıklamalar

- BMP okuma ve döndürme programı
  - Program iki dosya açar: okumak için giriş resmi, yazmak için yeni bir dosya. İlk 54 bayt döngüyle `getc` ile okunup tek `fwrite` ile çıkışa kopyalanır; döndürülmüş resim kare olduğu için başlık aynen kullanılabilir.
  - Başlıktan yükseklik, genişlik ve bit derinliği alınıp ekrana yazdırılır. Derste çıktı "512, 512, 24" oldu ve dosya özellikleriyle karşılaştırıldı.
  - İç içe iki döngüyle her piksel için üç `getc` çağrısı yapılır: önce `b`, sonra `g`, sonra `r`. Bu adımdan sonra sabit diskteki veri RAM'deki matristedir ve istenen işlem (döndürme, küçültme, filtreleme) matris üzerinde yapılır.
  - Döndürme matrisin devriğini (transpozunu) alıp satırları ters çevirmek gibi düşünülebilir. Ardından hedef matris yine B, G, R sırasıyla `putc` ile yazılır ve dosyalar kapatılır.
  - Yazma sırası R, G, B yapılınca kırmızı ile mavi kanal yer değiştirir ve resim mavimsi görünür.
  - Okuma `getc` yerine `fread` ile tek seferde yapılabilir. Yapı alanları `b, g, r` sırasıyla tanımlanırsa piksel verisi blok halinde doğrudan yapıya okunabilir.
  - <!-- BELİRSİZ: Okuma döngüsü ve yazma döngüsünün tam hali karelerde görünmüyor; yalnız döndürme satırları ve başlık kısmı ekrandan okundu. -->
- Gri seviye programı
  - `unsigned char rgb2gray(Image buff)` fonksiyonu $0{,}3R + 0{,}59G + 0{,}11B$ değerini döndürür. Ana program başlığı kopyalar, her pikseli bu fonksiyondan geçirir ve sonucu üç kanala da yazar.
  - Paint gibi programların "farklı kaydet" ile biçim dönüştürmesi de arka planda aynı mantıkla yapılır: dosya okunur, matris işlenir, başka bir biçimde yazılır.
- Bağlı liste uygulaması
  - `File_Read`, dosyayı `"r"` modunda açar, ilk satırı `head` düğümüne ayrıştırır, sonra `while (fgets(...) != NULL)` döngüsünde her satır için `malloc` ile yeni düğüm açar, önceki düğümün `next`'ine bağlar ve `Split_Data` ile doldurur. Döngü bitince son düğümün `next`'i `NULL` yapılır, dosya kapatılır ve `head` döndürülür (ekrandan, 01:05:00).
  - `Split_Data`, `strtok` ile ID'yi alıp `atoi` ile sayıya çevirir, adı ve bölümü `strcpy` ile kopyalar. Bölüm satırın sonunda olduğu için okunan parçanın sonundaki satır sonu karakteri `'\0'` ile silinir.
  - `Print_List`, `head != NULL` olduğu sürece her düğümü "ID: ..., Name: ..., Department: ..." biçiminde yazar.
  - `Sort_Data`: liste boşsa ya da tek elemanlıysa olduğu gibi döner. `max = head->ID` ile başlar, `tmp` ile listeyi gezer; koşul sağlanınca `max` ve bir önceki düğümü tutan `to_move` güncellenir. `to_move` `NULL` kalırsa en uç eleman zaten baştadır: `head->next = Sort_Data(head->next, ...)`. Değilse bulunan düğüm listeden çıkarılır, başa konur ve `to_move->next = Sort_Data(head, ...)` ile kalan liste sıralanır.
  - Derste ilk çalıştırmada artan sıralama yanlış çıktı (21, 4, 2, 200). Sebep, `if (to_move == NULL)` ile başlayan bloğun `while` döngüsünün içine yazılmasıydı; süslü parantez düzeltilince sıralama doğru çalıştı (ekrandan, 01:30:00 ve 01:25:00).
  - `File_Write`, `itoa(head->ID, tmp, 10)` ile sayıyı metne çevirip `fputs` ve `fputc` ile ayırıcı ve satır sonuyla yazar. `"w"` modu, aynı adda dosya varsa içini boşaltır.
  - Bu ayrıştırma ve yazma fonksiyonları virgülle ayrılmış verilerle çalışan projelerde de kullanılabilir.
- Ders sonrası not: Derste başlıkta 18. baytın yüksekliği, 22. baytın genişliği verdiği söylendi; BMP biçiminde büyük olasılıkla 18. bayt genişlik, 22. bayt yüksekliktir. Kare resimde (512 x 512) sonuç değişmez.
- Ders sonrası not: İkili dosyalar Windows'ta `"r"`/`"w+"` yerine `"rb"`/`"wb"` ile açılmalıdır; metin modunda bazı bayt değerleri (satır sonu dönüşümü, 0x1A) veriyi bozabilir. `itoa` standart C kütüphanesinde yoktur; taşınabilir kod için `sprintf` kullanılabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
