# Ders 11 Çalışma Özeti

## Genel Konular

- Oturumun yapısı
  - Bu kayıt, Zoom üzerinden ekran paylaşılarak yapılan bir uygulama (problem çözümü) oturumudur. Oturumu dersin asistanı yürüttü. Kodlar Dev-C++ (TDM-GCC) ortamında canlı yazıldı ve çalıştırıldı.
  - Üç problem çözüldü: bir önceki laboratuvarın kayan yazı (reklam tabelası) sorusu, kare ikili (binary) matrisin simetrik hale gelmesi için gereken en az değişiklik sayısı ve bir dizideki elemanların sıralanıp kaç kez tekrar ettiğinin bulunması.
- Kayan yazı (reklam tabelası) problemi: `do-while` ile dizi döndürme
  - Kullanıcıdan bir kelime alınır; kelimenin ilk harfi sona atılıp diğer harfler bir indis sola kaydırılır. Bu işlem kelimenin uzunluğu kadar tekrar edilir ve her adım ekrana yazdırılır; son adımda kelime ilk haline döner.
  - Kelime `char arr[MAX_SIZE]` dizisinde tutulur, `MAX_SIZE` `#define` ile 100 olarak tanımlanır (ekrandan, 00:20:00).
  - Kelimenin uzunluğu `strlen` kullanılmadan, `'\0'` karakterine kadar sayılarak bulunur: `n=0; do{ n++; }while(arr[n]!='\0');` (ekrandan, 00:25:00).
  - Her adımda `temp = arr[0];` alınır, iç `do-while` ile `arr[j]=arr[j+1];` kaydırması `j<n-1` olana kadar yapılır, döngüden sonra `arr[n-1]=temp;` yazılır (ekrandan, 00:25:00).
  - En dıştaki `do-while`, kullanıcının cevabı `'E'` ya da `'e'` olduğu sürece yeni kelime ister: `while(devam=='E' || devam=='e')`. Karakter okunurken `scanf(" %c", &devam);` kullanılır (ekrandan, 00:20:00).
  - "muhendislik" girildiğinde 11 adımda `u h e n d i s l i k m`, `h e n d i s l i k m u`, ... , `m u h e n d i s l i k` çıktısı elde edildi (ekrandan, 00:30:00).
- Kare ikili matrisin simetrikliği ve en az değişiklik sayısı
  - Bir matris, transpozu kendisine eşitse simetriktir: her $i, j$ için $A_{ij} = A_{ji}$.
  - Matris boyutu `n`, `#define N 10` sınırını aşmayana kadar `do { ... } while(n>N);` ile tekrar tekrar istenir; elemanlar iç içe iki `for` ile `A[i][j]` olarak okunur ve `%3d` ile satır satır yazdırılır (ekrandan, 00:50:00, 01:00:00).
  - Birinci çözüm: transpoz ayrı bir `T` matrisine alınır (`T[i][j]=A[j][i];`), sonra `T[i][j] != A[i][j]` olan hücreler `flip` sayacında sayılır (ekrandan, 00:40:00).
  - Sonuç `flip/2` olarak yazdırılır, çünkü farklı olan her çift $(i,j)$ ve $(j,i)$ iki kez sayılır ama simetri için ikisinden yalnız birini değiştirmek yeter (ekrandan, 00:55:00).
  - İkinci çözüm: transpoz matrisi gereksizdir; doğrudan `if(A[i][j] != A[j][i]) flip++;` karşılaştırması yapılır. Böylece fazladan bir iç içe döngü ve ikinci matrisin belleği harcanmaz.
- Diziyi sıralama ve her elemanın tekrar sayısını bulma
  - Kullanıcıdan dizi boyutu ve elemanları alınır, dizi yazdırılır, sonra sıralanıp tekrar yazdırılır (ekrandan, 01:10:00).
  - Kodda "Bubble Sort" diye adlandırılan sıralama şöyledir: `for(i=0;i<n;i++) for(j=i+1;j<n;j++) if(dizi[i]>dizi[j])` ise `temp` ile yer değiştirme (ekrandan, 01:20:00). 5 3 7 8 10 14 1 9 6 20 dizisi 1 3 5 6 7 8 9 10 14 20 olarak sıralandı (ekrandan, 01:15:00).
  - İlk akla gelen iç içe iki `for` (her eleman için bütün diziyi tarayıp saymak) aynı sayıyı her geçtiği yerde tekrar yazdırdığı için istenen çıktıyı vermedi (ekrandan, 01:25:00).
  - Doğru çözüm: her `dizi[i]` için önce önceki indislere (`j<i`) bakılır; sayı daha önce geçmişse atlanır. Geçmemişse (`count == 0`) sonraki indislerde (`j=i+1..n-1`) kaç kez geçtiği sayılır ve `count+1` yazdırılır (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- `do-while` ile `while` arasındaki seçim
  - Laboratuvar sorusunda `do-while` kullanılması istenmişti, ama aynı problem `while` döngüsüyle de çözülebilir.
- Gereksiz işlemden kaçınmak
  - Simetri kontrolünde transpozu ayrı bir matriste tutmak hem fazladan iç içe döngü (işlem gücü) hem fazladan bellek demektir; `A[i][j]` ile `A[j][i]` doğrudan karşılaştırılabilir.
- Neden `flip/2`
  - Birbirinden farklı her eleman çifti iki kez sayılır; en az değişiklik sayısı için toplam ikiye bölünür.
- Sayacı sıfırlamak ve yazdırmayı doğru yere koymak
  - Tekrar sayacı her dış döngü adımında sıfırlanmalıdır. Yazdırma `if(count == 0)` bloğunun içinde yapılır; dışarıda yapılırsa aynı sayı için birden çok satır yazılır.
- Algoritmaları kağıt üzerinde yazarak çalışmak
  - Sıralama gibi algoritmalar ilk görüşte anlaşılmayabilir; kodu kağıt üzerinde adım adım izlemek ve kendi başına yeniden yazmak önerildi.

## Kısa Tekrar Notları

- Bir dizideki karakter sayısı, `'\0'` görülene kadar sayaç artırılarak bulunabilir.
- Diziyi bir sola döndürmek: `temp = arr[0]`, `arr[j] = arr[j+1]` (j = 0..n-2), `arr[n-1] = temp`. n kez döndürünce dizi ilk haline gelir.
- `scanf(" %c", &c)`: baştaki boşluk, önceki girişten kalan satır sonu karakterini atlar.
- Simetrik matris: $A = A^T$, yani her $i, j$ için $A_{ij} = A_{ji}$.
- En az değişiklik sayısı = (farklı $(i,j)$ hücre sayısı) / 2.
- Transpoz matrisi olmadan: `A[i][j] != A[j][i]`.
- Yer değiştirme (swap) için geçici değişken: `temp = a; a = b; b = temp;`.
- Tekrar sayma: önce öncekilere bak, yoksa sonrakileri say, yalnız ilk görüldüğünde yazdır.

## Detaylı Açıklamalar

- Kayan yazı programı üç iç içe `do-while` ile kurulur. En dıştaki döngü kullanıcı devam etmek istedikçe yeni kelime ister. Ortadaki döngü (`i = 0..n-1`) döndürme adımlarını sayar ve her adımda "Adim %d : " yazar. En içteki döngü harfleri bir sola kaydırır; kaydırmadan önce ilk harf `temp`'e alınır, kaydırmadan sonra dizinin son hücresine yazılır. Ardından ayrı bir `do-while` ile o anki dizi harf harf, aralarında boşluk bırakılarak yazdırılır. Kelimenin uzunluğu bilinmediği için önce `'\0'` sonlandırıcısına kadar sayılır; `MAX_SIZE` yalnız dizinin en büyük kapasitesidir. Derste ilk derlemede `i++` satırındaki noktalı virgül unutulduğu için derleyici hata verdi; düzeltilince program çalıştı. Kodun tamamı scratchpad'de `gcc -Wall` ile derlenip "muhendislik" girdisiyle denendi, ekrandaki 11 adımlık çıktı aynen elde edildi. Derleme için kullanılan sürümde döngünün sonu (son harfi yerine koyma, yazdırma ve `i++`) altyazıdan kuruldu, çünkü o kısım karede tam görünmüyordu.

- Simetri probleminde amaç, $n \times n$ ikili bir matrisin ana köşegene göre simetrik olması için en az kaç elemanın değiştirilmesi gerektiğini bulmaktır. Önce boyut doğrulanır (`n > N` ise tekrar sorulur), elemanlar okunur ve matris yazdırılır. İlk çözümde transpoz `T[i][j] = A[j][i]` ile ayrı bir matrise alınır; sonra iki matris hücre hücre karşılaştırılır ve farklı her hücre `flip`'i bir artırır. Asistan derste neden `flip/2` yazdırdığını sordu; bir öğrencinin cevabı doğruydu: farklı olan iki elemandan yalnız birini değiştirmek yeter. Sonra asistan bir işlemin gereksiz olduğunu sordu; bir öğrenci transpozu almadan `A[i][j]` ile `A[j][i]`'nin doğrudan karşılaştırılabileceğini söyledi. Transpoz döngüsü yorum satırına alınıp karşılaştırma bu şekilde değiştirildi ve aynı sonuç elde edildi. Her iki sürüm de derlenip 1 1 0 / 1 0 0 / 1 1 1 matrisiyle denendi; ikisi de 2 sonucunu verdi.

- Sıralama ve tekrar sayma örneğinde dizi önce iki `for` ile sıralandı. Derste bu kod "Bubble Sort" diye adlandırıldı. İlk sayma denemesinde her `i` için bütün dizi (`j = 0..n-1`) tarandı. Bir öğrenci sayacın her döngüde sıfırlanmadığını fark etti; `count = 0` dış döngünün içine taşındı. Buna rağmen aynı sayı her geçtiği yerde tekrar yazdırıldı. Ayrıca yazdırırken `count+1` kullanıldığı için eleman kendisini de saydığından bir fazla çıktı (örneğin üç kez geçen 2 için "4 kadar"). Doğru çözümde her eleman için önce `j < i` döngüsüyle daha önce görülüp görülmediğine bakılır. Görülmemişse (`count == 0`) `j = i+1..n-1` döngüsüyle sonraki tekrarlar sayılır ve sonuç `count+1` olarak yalnız bir kez yazdırılır. 12 12 12 6 6 6 7 7 8 8 girdisiyle 6 için 3, 7 için 2, 8 için 2, 12 için 3 sonucu alındı. Kod derlenip bu girdiyle denendi ve aynı sonuç elde edildi.

- Ders sonrası not: Kodda "Bubble Sort" diye adlandırılan sıralama aslında her `dizi[i]`'yi kendisinden sonraki bütün elemanlarla karşılaştırır ve büyükse yer değiştirir; bu yönteme genelde "değiştirerek sıralama" (exchange sort) denir. Asistanın sözlü anlatımı (her elemanın yanındaki elemanla karşılaştırılması) ise asıl kabarcık sıralamasını (bubble sort) tarif eder; orada iç döngü `dizi[j] > dizi[j+1]` karşılaştırması yapar. İki yöntem de diziyi doğru sıralar.

- Ders sonrası not: Bir öğrenci, sıralı dizide tekrarları saydıktan sonra `i = i + count - 1` ile aynı elemanların atlanabileceğini önerdi; asistan bunun her durumda çalışmayabileceğini söyledi. Dizi sıralı olduğu için aynı değerler yan yana durur. Bu nedenle, sayaç 1'den başlatılıp yalnız sonraki elemanlar sayıldığında bu atlama doğru çalışır. 2 2 2 3 3 4 4 6 6 7 dizisiyle derlenip denendi ve her sayı için bir kez doğru tekrar sayısı yazıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
