# Ders 9 Lab Genişletilmiş Notu: Seçici (MUX) ile Lojik Fonksiyon Gerçekleme ve Simülasyon Programında Doğrulama

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Laboratuvar Çalışmasının Yapısı
- 2. MUX ile Fonksiyon Gerçekleme: Seçme ve Veri Girişleri
- 3. Simülasyon Programında MUX Kurulumu
- 4. Doğruluk Tablosunun Programda Doğrulanması
- Örnek Sorular
- Dersin Toparlaması

## 1. Laboratuvar Çalışmasının Yapısı

Bu oturum bir uygulama (laboratuvar) oturumudur; yeni bir konu anlatılmaz. Öğrencilere bir soru dağıtılır, öğrenciler soruyu kendi başlarına çözer ve bitirenlerin çözümü sırayla kontrol edilir. Soru, daha önceki laboratuvar sorularına benzer biçimde oluşturulmuştur; farkı, bu kez fonksiyonun bir seçici (multiplexer, MUX) kullanılarak gerçeklenmesidir. MUX konusu daha önce teorik derste anlatılmıştır.

<!-- BELİRSİZ: Soru PDF olarak dağıtıldı ve ekranda gösterilmedi; kayıttaki kareler yalnız kamerası kapalı katılımcıların ad etiketlerini gösteriyor. Fonksiyonun tam tanımı ve istenen MUX'un boyutu metin olarak bulunmuyor. Altyazıdan çıkan bilgi: dört değişkenli bir $F$ fonksiyonu, üç seçme ucu olan (sekiz veri girişli) bir MUX ile kuruluyor. -->

Çözüm iki parçadan oluşur:

- **Kâğıt üzerindeki çözüm:** soruda istenenler (doğruluk tablosu ve MUX girişlerinin belirlenmesi için gereken analiz) kâğıda düzgün biçimde yazılır.
- **Programdaki çözüm:** aynı devre bir lojik devre simülasyon programında kurulur. Programın devreden ürettiği doğruluk tablosu ve analiz de gösterilir, çünkü kontrolde kâğıttaki doğruluk tablosu ile programdaki doğruluk tablosu aynı anda karşılaştırılır.

> **Hocanın vurgusu:** Soru açık ve nettir, ama dikkatli okunmalıdır. Yanlış anlama kaynaklı hatalar sık görülür; kontrole gelmeden önce çözüm iyice gözden geçirilmelidir.

## 2. MUX ile Fonksiyon Gerçekleme: Seçme ve Veri Girişleri

### 2.1 Seçme değişkenlerinin belirlenmesi

Dört değişkenli fonksiyonun üç değişkeni MUX'un seçme (select) uçlarına bağlanır. Kalan değişken, veri girişlerine ne verileceğinin belirlenmesinde rol oynar. Hangi üç değişkenin seçici olacağına doğruluk tablosu incelenerek karar verilir: önce $F$ çıkışı bulunur, sonra seçme değişkenlerinin her bileşimi için çıkışın değerine bakılır ve çıkışın kalan değişkene göre değişip değişmediği incelenir. Bu analize göre her veri girişine verilecek değer ortaya çıkar.

**Soru:** Değişkenlerden hangilerini seçici olarak alacağım bana mı kalmış?
**Cevap:** $F$ çıkışını bulup değerlerine bakmak gerekir. Değişkenlerden üçü seçim ucu, biri de veri tarafında kullanılır; hangisinin nereye gideceği tablo analiz edilerek, seçme bileşimlerinde çıkışın değişip değişmediğine bakılarak değerlendirilir. Cevabın ayrıntısı sorunun çözümünü vereceği için derste açılmadı.

> **Ek bilgi (derste anlatılmadı):** $n$ değişkenli bir fonksiyon $2^{n-1}\times1$ MUX ile kurulurken $n-1$ değişken seçme uçlarına bağlanır. Seçme değişkenlerinin her bileşimi doğruluk tablosunda iki satıra karşılık gelir; bu iki satırda kalan değişken $D$ önce 0 sonra 1'dir. İki satırdaki çıkış $0,0$ ise ilgili veri girişine $0$, $1,1$ ise $1$, $0,1$ ise $D$, $1,0$ ise $\bar{D}$ bağlanır. Bu yüzden veri girişlerinde yalnız $0$, $1$, $D$ ve $\bar{D}$ kullanılır.

### 2.2 Seçme ucu sayısı

Seçme ucu sayısı öğrencinin seçimine bırakılmış değildir. MUX'un kaça bir olduğu bellidir ve seçme ucu sayısı buna göre sabittir: $2^n$ veri girişli bir MUX'ta $n$ seçme ucu bulunur. Sekiz veri girişli MUX için bu sayı üçtür.

**Soru:** Seçme ucu olarak kaç değişken alacağımız bize mi kalmış?
**Cevap:** Hayır. MUX'un kaça bir olduğu belli olduğu için seçme ucu sayısı sabittir.

### 2.3 Hazır MUX bileşeni olmayan programlar

**Soru:** Kullandığım simülasyon programında MUX bileşeni yoksa MUX'u kapılarla elle kurabilir miyim?
**Cevap:** Böyle bir durumda MUX'un seçicileri yine bulunmalıdır. Ancak yaygın programların neredeyse hepsinde hazır MUX bileşeni vardır; Digital'de de vardır ve sorunun cevap anahtarı bu programla hazırlanmıştır. Bileşen yoksa başka bir program kullanılabilir.

## 3. Simülasyon Programında MUX Kurulumu

### 3.1 Çok bitli seçme ucu

Öğrencilerin en çok zorlandığı nokta, programlardaki MUX bileşeninin seçme ucuydu. Digital'de MUX'un ayarlarında veri bit genişliği (data bits) 1, seçme bit sayısı (number of selector bits) 3 yapıldığında bileşen sekiz veri girişli hale gelir, fakat altta yine tek bir seçme ucu görünür. Bu uç tek bitlik değil, 3 bitlik bir uçtur. Bu yüzden üç ayrı 1 bitlik giriş bu uca doğrudan bağlanamaz.

> **Ders sonrası not:** Bir öğrenci, seçme bit sayısı 3 iken bileşenin "8'e 1" olduğunu, "8'e 3" olması gerektiğini söyledi; oturumu yürüten de buna katıldı. Doğrusu, sekiz veri girişli, üç seçme uçlu ve tek çıkışlı MUX'un adı zaten $8\times1$ MUX'tur; buradaki sorun MUX'un boyutu değil, üç seçme bitinin programda tek bir 3 bitlik uçtan verilmesidir.

### 3.2 Splitter/Merger ile seçme yolunun kurulması

Çözüm, seçme olarak kullanılacak üç girişi (soruya göre $X, Y, Z$ ya da $A, B, C$ gibi) bir yolda (bus) birleştirip bu yolu MUX'un seçme ucuna vermektir. Digital'de bileşenler listesinde bunun için bir ayırma ve birleştirme bileşeni (Splitter/Merger) bulunur. Bileşenin giriş tarafı üç tane 1 bitlik parçaya (virgülle ayrılmış biçimde, "1,1,1" gibi), çıkış tarafı da 3 bite ayarlanır. Ayarlar her programda farklıdır; kullanılan programda bu bileşenin yeri ve ayarları öğrenilmelidir.

Bu birleştirme yapılmazsa programın devre analizi çok bitli girişi işleyemediğini bildirir (Logisim'de "cannot handle multi bit inputs" benzeri bir uyarı) ve programın kendi doğruluk tablosu çıkmaz.

### 3.3 Sabit 0 ve 1 değerleri

Logisim kullanan bir öğrenci aynı sorunu şöyle çözdüğünü anlattı: MUX'un veri girişlerine verilen sabit 0 ve 1 değerlerini giriş pini (Pin) olarak eklemişti. Devre analizi bu pinleri de birer giriş saydığı için doğruluk tablosunda fazladan değerler çıkıyordu. Wiring grubundaki **Constant** bileşeniyle sabit değer verildiğinde tablo düzeldi.

## 4. Doğruluk Tablosunun Programda Doğrulanması

Kontrolün amacı, kâğıtta bulunan doğruluk tablosuyla programın kurulan devreden ürettiği doğruluk tablosunun aynı olduğunu göstermektir. Program tabloyu çıkaramazsa iki yol konuşuldu:

- Programın analiz özelliği çalışmıyorsa girişlere tıklayarak değerleri tek tek değiştirip çıkışı izlemek ve tabloyu elle kontrol etmek mümkündür.
- Tablo gösterilemese bile devrenin mantığının doğru biçimde açıklanması da kontrolde dikkate alınır.

Programların kullanımı konusunda vurgulanan nokta şuydu: hangi program seçilirse seçilsin (Digital, Logisim ya da başka bir program) MUX, Splitter ve analiz araçlarının kullanımını öğrenmek öğrenciye kalır. Bu programların temel kullanımı kısa videolarla kısa sürede öğrenilebilir; Digital açık kaynaklı olduğu için hemen indirilip denenebilir.

## Örnek Sorular

1. (derste sözlü, 00:16:13) Dört değişkenli bir fonksiyon MUX ile gerçeklenirken değişkenlerden hangilerinin seçme ucuna verileceğine nasıl karar verilir?

   > **Çözüm (derste verilmedi):** Derste yalnız yön gösterildi: $F$ bulunur, doğruluk tablosu analiz edilir. Genel yöntemde üç değişken seçme uçlarına verilir; seçme değişkenlerinin her bileşimine karşılık gelen iki satırda çıkış, kalan değişken $D$'ye göre incelenir ve veri girişine $0$, $1$, $D$ ya da $\bar{D}$ bağlanır. Herhangi üç değişken seçici olarak alınabilir; seçim yalnız veri girişlerinde hangi değerlerin çıkacağını değiştirir.

2. (derste sözlü, 00:19:59) Seçme ucu sayısını öğrenci belirleyebilir mi?

   Cevap derste verildi: hayır. MUX'un kaça bir olduğu bellidir; $2^n$ veri girişli bir MUX'ta $n$ seçme ucu vardır. Sekiz girişli MUX için $n = 3$.

3. (derste sözlü, 00:45:51) Digital'de seçme bit sayısı 3 yapıldığında altta tek bir seçme ucu kalıyor; üç seçme girişi bu uca nasıl bağlanır?

   Cevap derste verildi: seçme ucu 3 bitliktir. Üç ayrı giriş bir Splitter/Merger bileşeniyle tek 3 bitlik yolda birleştirilir ve bu yol seçme ucuna verilir; bileşenin giriş tarafı üç tane 1 bitlik parçaya, çıkış tarafı 3 bite ayarlanır.

## Dersin Toparlaması

Bu laboratuvar oturumunda dört değişkenli bir lojik fonksiyonun MUX ile gerçeklenmesi çalışıldı. Çözüm, doğruluk tablosunun kurulması, üç değişkenin seçme ucuna verilip kalan değişkene göre veri girişlerinin belirlenmesi ve devrenin bir simülasyon programında kurulup programın doğruluk tablosuyla karşılaştırılması adımlarından oluşur. Seçme ucu sayısı MUX'un boyutuyla sabittir; sekiz girişli MUX'ta üç seçme ucu vardır.

Programda karşılaşılan iki pratik sorun ve çözümü öne çıktı: MUX'un seçme ucu tek bir çok bitli uç olduğundan üç giriş Splitter/Merger ile tek yolda birleştirilmeli, sabit 0 ve 1 değerleri de giriş pini yerine Constant bileşeniyle verilmelidir. Aksi halde programın analiz aracı doğruluk tablosunu çıkaramaz ya da tabloya fazladan sütunlar ekler.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
