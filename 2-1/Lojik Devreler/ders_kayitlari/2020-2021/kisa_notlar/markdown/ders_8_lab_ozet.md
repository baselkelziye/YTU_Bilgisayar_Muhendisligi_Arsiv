# Ders 8 Lab Çalışma Özeti: Öğrenci Numarasından Maxterm İfadesi, Karnaugh Haritasıyla Sadeleştirme ve Logisim'de Doğrulama

## Genel Konular

- Laboratuvar çalışmasının amacı (ekrandan, 00:10:00)
  - Dört girişli bir lojik fonksiyon $F(X, Y, Z, W)$ öğrenci numarasının basamaklarından belirlenir, Karnaugh haritasıyla sadeleştirilir ve sade hali bir lojik devre programında (Logisim, Digital ya da benzeri) gerçeklenir.
  - Çalışma, bir önceki laboratuvardaki soruyla aynı yapıdadır; bu oturumun en kritik noktası Karnaugh haritasıdır.
- Fonksiyonun numaradan elde edilmesi (ekrandan, 00:05:00)
  - Numaradan dört değer çıkarılır: birler basamağı, onlar basamağı, son üç basamağın (yüzler, onlar, birler) 16'ya göre modu ve binler-yüzler-onlar basamaklarının 16'ya göre modu.
  - Bu dört değer çarpımların toplamı değil, **toplamların çarpımı** (maxterm) ifadesinin parametreleridir: $F = \prod M(\dots)$.
  - Dört değerden ikisi aynı çıkarsa, dört eleman birbirinden farklı olana kadar tekrar eden değerlerden biri $+1$ artırılır.
- Maxterm ifadesinden minterm ifadesine geçiş
  - 0'dan 15'e kadar olan sayılardan maxterm listesindekiler çıkarılır; kalanlar minterm listesidir.
  - Dört farklı maxterm varsa elde 12 elemanlı bir minterm ifadesi olur. Karnaugh haritası bu minterm ifadesiyle doldurulur, sadeleştirme de bunun üzerinden yapılır.
- Çalışmada gösterilmesi istenenler
  - Numaraya uygun maxterm ve minterm ifadesi, minterm fonksiyonunun doğruluk tablosu, Karnaugh haritası, harita üzerinde yapılan gruplamalar, sadeleşmiş fonksiyon ve bu fonksiyonun lojik devre programındaki gerçeklemesi.
  - Sadeleştirme yalnız Karnaugh haritası üzerinde yapılır; Boole cebri kurallarıyla ek bir sadeleştirme yapılmaz.
- Devrenin Logisim'de doğrulanması (ekrandan, 01:50:00)
  - Project menüsündeki Analyze Circuit penceresinin Table sekmesi devrenin doğruluk tablosunu otomatik çıkarır. Tablodaki 0 satırlarının maxterm listesiyle aynı olması devrenin doğru olduğunu gösterir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Karnaugh haritası çalışmanın merkezidir
  - Gruplamaların nasıl yapıldığı açıkça gösterilmelidir. Kontrolde de öncelikle haritadaki grupların nasıl alındığı sorulmuştur.
- Harita dışında sadeleştirme yapılmaz
  - Verilen fonksiyonlar Karnaugh haritasıyla zaten yeterince sadeleşir; ek cebirsel sadeleştirme beklenmez.
- Programın doğruluk tablosu çıkarma özelliği
  - Kullanılan programın devreden otomatik doğruluk tablosu üretebilmesi kontrolü çok hızlandırır; girişlere tek tek değer verip çıkışa bakmaya gerek kalmaz. Logisim ve Digital bu özelliğe sahiptir.
- Giriş sırası tablonun okunuşunu değiştirir
  - Fonksiyon $X, Y, Z, W$ sırasına göre kurulduğu için doğruluk tablosundaki giriş sırası da böyle olmalıdır. Sıra farklıysa doğru bir devre bile yanlış görünebilir.

## Kısa Tekrar Notları

- $F(X,Y,Z,W) = \prod M(a, b, c, d)$: dört maxterm numaradan gelir, değerler 0-15 aralığındadır.
- Tekrar eden değer varsa biri $+1$ artırılır.
- Minterm listesi = $\{0, \dots, 15\}$ eksi maxterm listesi; 4 maxterm için 12 minterm.
- Harita minterm ifadesiyle doldurulur; önce mümkün olan en büyük gruplar (8'li, yoksa 4'lü, sonra 2'li) alınır.
- Logisim: girişler kare **Pin**, çıkış yuvarlak çıkış pini olmalıdır; Project > Analyze Circuit > Table doğruluk tablosunu verir.
- Inputs sekmesinde Move Down/Move Up ile giriş sırası düzeltilir; pinlere etiket verilirse tabloda bu adlar görünür.

## Detaylı Açıklamalar

- Fonksiyonun belirlenmesi (ekrandan, 00:05:00): Lab metnindeki örnekte son dört basamağı `1766` olan bir numara kullanılır. Birler basamağı $6$'dır. Onlar basamağı da $6$ olduğundan ve bu değer daha önce bulunduğu için $6 + 1 = 7$ kullanılır. Son üç basamak için $766 \bmod 16 = 14$, binler-yüzler-onlar basamakları için $176 \bmod 16 = 0$ bulunur. Böylece fonksiyon $F(X,Y,Z,W) = \prod M(0,6,7,14)$ olur. Aynı fonksiyonun minterm karşılığı $F(X,Y,Z,W) = \sum m(1,2,3,4,5,8,9,10,11,12,13,15)$'tir. Karnaugh haritasındaki hücreler bu ifadeyle doldurulur.
- Maxterm-minterm dönüşümü: Bir maxterm ifadesinde listelenen indisler fonksiyonun 0 olduğu satırlardır. Geri kalan bütün satırlarda fonksiyon 1'dir; bu yüzden minterm listesi, 0'dan 15'e kadar olan sayılardan maxterm indisleri çıkarılarak bulunur. Doğruluk tablosu ve Karnaugh haritası bu minterm listesine göre hazırlanır.
- Karnaugh haritasında gruplama: Kontrol edilen bir çalışmada (maxterm listesi $0, 2, 5, 9$ olan fonksiyon) 8'li grup kurulamadığı için 4'lülerden başlanmış; haritanın üçüncü satırının tamamı ve başka bölgeler 4'lü gruplar olarak alınmış, kalan hücreler bir 2'li grupla kapatılmıştır. <!-- BELİRSİZ: Harita karede görünmüyor; grupların tam listesi altyazıdan çıkmıyor. -->
  - Bu oturumda Karnaugh haritasındaki önceliğin sırası, mümkün olan en büyük grubu (8'li, 4'lü, 2'li) almak olarak uygulanmıştır. Harita ve gruplar bilgisayarda bir programla ya da kâğıt üzerinde hazırlanıp fotoğrafla gösterilebilir.
- Logisim'de devre kurma ve doğrulama (ekrandan, 01:50:00):
  - Girişler, sol paneldeki Wiring grubundaki kare **Pin** elemanlarıyla verilmelidir. Başka elemanlar giriş olarak kullanılırsa Analyze Circuit girişleri tanımaz. Pin değiştirildikten sonra kablo bağlantısı kopmuş olabilir, kablonun yeniden çekilmesi gerekebilir.
  - Çıkışa toprak (Ground) ya da başka bir eleman değil, yuvarlak çıkış pini bağlanır.
  - Girişlerin değerini elle değiştirmek için araç çubuğunun sol üstündeki el (Poke) aracı kullanılır.
  - Project > Analyze Circuit açılır; Table sekmesi doğruluk tablosunu, Inputs sekmesi giriş sırasını gösterir. Kontrol edilen devrede girişlerden biri diğerinin üstüne yerleştirildiği için tablo yanlış sırayla çıkmış, Inputs sekmesinde Move Down ile sıra düzeltilince 0 satırları tam olarak $0, 2, 5, 9$ olmuştur.
  - Pinlere etiket (label) verilirse Analyze Circuit penceresinde varsayılan $a, b, c, d$ adları yerine bu etiketler görünür ve sıra karışmaz.
- Başka bir kontrolde maxterm listesi $1, 3, 7, 9$ olan fonksiyonun devresi Analyze Circuit tablosuyla doğrulanmış; tablodaki 0 satırları maxterm listesiyle aynı çıkmıştır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
