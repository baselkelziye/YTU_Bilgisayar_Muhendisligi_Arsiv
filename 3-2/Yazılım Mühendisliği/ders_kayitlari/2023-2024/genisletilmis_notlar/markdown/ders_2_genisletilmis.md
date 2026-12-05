# Ders 2 Genişletilmiş Notu: Sözleşmeler, Sıralama, Etkinlik ve Durum Şemaları; NextGenPOS Tasarım Modeli

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Tasarım Aşamasına Giriş ve Sözleşme ile Tasarım
- 2. Sıralama Şemaları: Hatırlatma ve Sık Yapılan Hatalar
- 3. Etkinlik Şemaları (UML Activity Diagrams)
- 4. Durum Şemaları (UML State Diagrams)
- 5. NextGenPOS Etkinlik Şeması (Derste Birlikte Çizim)
- 6. NextGenPOS Kasa Durum Şeması (Derste Birlikte Çizim)
- 7. NextGenPOS Tasarım Sınıf Şeması ve Sıralama Şemaları
- Örnek Sorular
- Dersin Toparlaması

## 1. Tasarım Aşamasına Giriş ve Sözleşme ile Tasarım

Bu derste analiz aşamasından tasarım aşamasına geçilmiştir. Tasarım konusu ağırlıklı olarak çeşitli UML şemaları üzerinden işlenir. Analiz aşamasında hazırlanan kullanım senaryoları ve alan modeli (alan sınıf şeması) tasarımın girdisidir. Tasarımda bu sınıf şemasının metotları artık ayrıntılandırılır.

### 1.1 Sözleşmelerin yeri

Hoca, sözleşmelerin (contract) kullanım senaryolarını koda bir adım daha yaklaştıran tasarım ürünleri (artifact) olduğunu anlattı. Deneyimli bir programcı, alan modelini tasarım modeline çevirirken metotlarla ilgili pek çok ayrıntıyı zaten kafasında tasarlar. Ancak bazı ayrıntılar "şöyle de kodlanabilir, böyle de" denecek türdendir. Bunları unutmamak için iki yol vardır:

- Bir iki kelimeyle anlatılabiliyorsa sınıf şemasının ilgili yerine bir UML notu düşülür.
- Daha ayrıntılı anlatmak gerekiyorsa taslak bir sıralama şeması çizilir ya da bir sözleşme yazılır.

Sözleşme disiplinli yazılması gereken bir belgedir ve her sözleşme tek bir metodun ayrıntılandırılmasıdır. Hoca bu tekniğin ülkemizde pek uygulandığını görmediğini, ama genel kültür olarak bilinmesi gerektiğini söyledi.

### 1.2 Örnek sözleşme: Satış kalemi girişi

Slaytta NextGenPOS satış senaryosu için şu sözleşme gösterildi (ekrandan, 00:10:00):

| Alan | İçerik |
|---|---|
| Sözleşme | Sözleşme No: 2 – Satış Kalemi Girişi |
| İşlem | `ürünGir( barkod: String, adet: integer )` |
| Çapraz Başvurular | Satış kullanım senaryosu |
| Ön Koşullar | Süregelen bir satış işleminin olması |
| Son Koşullar | Bir SatışKalemi örneği olan satisKalemi oluşturulmuştur; satisKalemi süregelen satis ile (Satış örneği) ilişkilendirilmiştir; satisKalemi.miktar üyesine o malın satış adedi atanmıştır; satisKalemi, satılan mal ile uyuşan barkod sayesinde bir Urun örneği ile ilişkilendirilmiştir. |

Hoca bu sözleşmede bir eksiklik olduğunu belirtti: metodun adı var ama hangi sınıfa ait olduğu yazılmamış. Kullanım senaryosu metninde "Sistem bir satış kalemi maddesi oluşturur" denmiştir. "Sistem" çok yuvarlak bir ifadedir; işin aslında hangi sınıfta yapılacağına karar vermek gerekir. Ürünün barkodu kasaya okutulur ve barkod okuyucu fiziksel olarak kasaya bağlıdır. Bu yüzden metot Kasa sınıfına eklenir ve işlem alanı "sınıf adı, nokta, metot adı ve parametreler" biçiminde, yani `Kasa.ürünGir(...)` olarak yazılmalıdır. Parametreler UML notasyonunda (`ad: Tür`) yazılır.

Alanların anlamı şöyledir:

- **Çapraz başvurular:** Metodun hangi kullanım senaryosuyla ilgili olduğu.
- **Ön koşullar:** Metodun çağrılabilmesi için sağlanmış olması gereken şartlar. Örneğin süregelen bir satış işlemi yoksa ürünGir metodunu çağırmanın anlamı yoktur.
- **Son koşullar:** Sistemin durumunu etkileyen işlemler: hangi nesneler oluşturuldu, hangileri birbiriyle ilişkilendirildi, nereye ne atandı, nereye ne kaydedildi.

Hoca, son koşullar bu kadar ayrıntılı yazıldığında metodun gövdesinin kabataslak kodlanabileceğini, ama yine de tam kodlanmış olmayacağını söyledi. Sözleşme, kodda durması sakınca yaratabilecek ayrıntıların not edildiği bir alan olarak da düşünülebilir.

## 2. Sıralama Şemaları: Hatırlatma ve Sık Yapılan Hatalar

Sıralama şemaları (sequence diagram) "Nesneye Dayalı Kavramlar" dersinde görülmüştür; burada ayrıntılar hatırlatıldı (ekrandan, 00:15:00). Bu şemalar çalışma anı davranışını anlatır: hangi nesnenin hangi metodu hangi sırada çalıştırılmıştır.

### 2.1 Notasyon

- **Nesne:** Dörtgen içinde `nesne1: Sınıf1` biçiminde, altı çizili yazılır. Nesnenin adı önemli değil de yalnız türü önemliyse `:Sınıf2` yazılır. Nesnenin adından sınıfı belliyse yalnız ad da yazılabilir, ama tür biliniyorsa yazmak en doğrusudur.
- **Mesaj (metot çağırma):** Çağrılan nesnenin yaşam çizgisine doğru giden düz ok. Okun üzerine metodun adı ve parametreleri `param1: Tip` biçiminde yazılır.
- **Dönen değer:** `değişken := birMetot(...)` biçiminde yazılabilir ya da metot bittiğinde çizilen kesikli dönüş okunun üzerine yazılabilir. Geri dönüş oku ihmal edilebilir.
- **Koşullu mesaj (if):** Metot bir koşula bağlı çağrılıyorsa en başa köşeli parantez içinde koşul yazılır: `[koşul]`.
- **Döngülü mesaj (for, while):** Metot birden fazla kez çağrılıyorsa başa yıldız konur. While gibi bir döngüde koşul da köşeli parantez içinde yazılır: `* [koşul]`.
- **Nesne oluşturma:** Kurucu (constructor) metodun adı sınıf adıyla aynı olduğu için yalnız `new` yazılır; parametre varsa parantez içinde verilir.
- **Nesnenin kendi metodunu çağırması:** Nesnenin etkinlik çubuğundan çıkıp yine kendisine dönen bir okla gösterilir.
- **Etkinlik çubuğu (activation bar):** Nesnenin bir metodu çalışırken nesnenin aktif olduğunu gösteren dikdörtgen.
- **Yaşam çizgisi (lifeline):** Nesne geçerli olduğu sürece aşağı inen kesikli çizgi.

### 2.2 Sık yapılan hatalar

Hoca slayt üzerinde çizerek (ekrandan, 00:20:00) şu hataları gösterdi:

1. Bir nesnenin metodu dönüş yaptıktan sonra denetim akışı o nesneden çıkmıştır. Etkinlik çubuğunun biraz uzun çizilmesi sorun değildir, ama dönüşten sonraki bir noktadan bu nesneden başka bir nesneye çağrı çıkması imkânsızdır. Nesneye yeni bir giriş olmadan nesneden çıkış olamaz.
2. Şemada aşağı inildikçe zamanda da ilerlenir. Bir metodun içinde başka bir nesnenin metodu (örneğin `m3()`) çağrılıyorsa, bu çağrının oku çağıran metodun etkinlik çubuğunun başlangıç ve bitiş hizaları arasından çıkmalı, dönüş oku da yine bu aralığa dönmelidir. Dönüş oku daha aşağıya düşerse, zaten return etmiş bir metoda bilgi dönmüş olur; bu mümkün değildir.
3. İç çağrıyı dıştaki metotla tam aynı hizada başlatmak da çok doğru değildir, çünkü metot başladıktan sonra iç çağrı bir bağlam değişimidir; biraz daha aşağıdan başlatılmalıdır. İç çağrıyı dıştaki metodun başlangıcından yukarıda başlatmak ise zamanda geriye gitmektir ve imkânsızdır.

## 3. Etkinlik Şemaları (UML Activity Diagrams)

### 3.1 Ne işe yarar?

Etkinlik şemaları denetim akışını olaylar (etkinlikler) üzerinden gösterir. Olayların iç mantığının nasıl yürüdüğünü, hangi işin hangi sırada yapıldığını anlatır. Buradaki işler metot değildir. Metotların çağrılma sırasını göstermek için sıralama şeması, çeşitli aktörlerin hangi işleri hangi sırada yaptığını anlatmak için etkinlik şeması kullanılır.

Etkinlik şemalarında paralel yürüyen işler de gösterilebilir. Hoca, UML standardında sıralama şemaları için de çok iş parçacıklı (multi-threaded) gösterimler bulunduğunu, ama bunların ders kapsamında olmadığını söyledi.

### 3.2 Bileşenler

Slayttaki çizim kuralları (ekrandan, 00:25:00):

| Simge | Anlamı |
|---|---|
| Düz ok | Denetim akışı |
| Dolu daire | Etkinlik başlangıcı |
| Bir ucu içe girintili beşgen | Sinyal alma / olay (event) kabul etme |
| Kenarları yuvarlatılmış dikdörtgen | Eylem |
| Elmas | Karar verme (if) |
| Kalın çubuk | Eşgüdüm |
| Halka içinde dolu daire | Etkinlik sonu |
| Bir ucu sivri beşgen | Sinyal gönderme |

Açıklamalar:

- Etkinlik dolu daireyle başlar. Ama süreç belli bir sinyal alınana kadar bekleyip sinyalle başlayacaksa sinyal alma bileşeniyle de başlatılabilir. Büyük olasılıkla başka bir kullanım senaryosundan kaynaklanan başka bir şemada başka bir aktör bu sinyali gönderir. Sinyal gönderme şekli 180 derece çevrildiğinde sinyal alma şekline tam oturur; ikisi birleşince tek uzun bir dörtgen olur.
- Eylem kutusunun kenarları azıcık yuvarlaktır. Çizim aracı desteklemiyorsa düz dikdörtgen de kullanılabilir.
- Denetim akışı bir koşula göre dallanacaksa elmas kullanılır. Koşul elmasın içine yazılmaz, bu işi çok uzatır; elmastan çıkan okların üzerine yazılır.
- Etkinlik sonu bir hedef tahtasına (bullseye) benzer.
- Tek akış paralel işlere ayrılıyorsa ayrılma noktasına bir eşgüdüm çubuğu çizilir. Paralel işler bir noktada birleşip tek akış olacaktır; orada yine bir eşgüdüm çubuğu çizilir ve ondan tek bir ok çıkar.

> **Ders sonrası not:** Hoca eşgüdüm çubuğundan söz ederken bir yerde "activation bar" dedi (00:24:52). Etkinlik çubuğu (activation bar) sıralama şemalarına aittir; etkinlik şemasındaki bu çubuğun adı eşgüdüm (synchronization / fork–join) çubuğudur.

### 3.3 Havayolu check-in örneği

Örnek, bir havayolu firmasının çeşitli iş süreçlerini modelleyen bir senaryodan alınmıştır (ekrandan, 00:25:00):

```text
[Sinyal alma] Yolcu check-in bankosuna gelir.
   -> Yolcu check-in yapar.
   -> <karar>
        [else]                -> etkinlik sonu
        [check-in başarılı]   -> eşgüdüm çubuğu (ayrılma)
              paralel kol 1: Yolcu uçağa biner
              paralel kol 2: Bagajlar uçağa yüklenir
           -> eşgüdüm çubuğu (birleşme)
   -> Uçak piste yönelir
   -> etkinlik sonu
```

Şema bir etkinlik başlangıcıyla başlayıp "yolcunun check-in bankosuna gelmesi" normal bir eylem olarak da çizilebilirdi. Burada check-in memurları oturup yolcuların gelmesini beklediği için sinyal alma (olay kabul etme) olarak çizilmiştir; ikisi de olur.

Check-in başarısız olabilir. Bu yüzden karar elmasına girilir. Çıkış kollarından birine ana senaryonun koşulu (`[check-in başarılı]`) yazılır, diğerine `[else]` yazılır ve o yolcu için süreç biter. Başarılıysa iki iş paralel yürür: yolcu uçağa giderken bagajları da uçağa yüklenir. Bagaj yüklendi ama yolcu binmediyse uçak hemen kalkmaz (son çağrı yapılır; şemada bu ayrıntı yok). İki etkinlik de bitince akış teke döner, uçak piste yönelir ve kalkar.

Bu şemada da görüldüğü gibi birden fazla bitiş noktası olabilir, ama başlangıç noktası bir tane olmalıdır.

### 3.4 Kulvarlar (swimlane) ve aktörler arası bilgi akışı

Hoca, "Bagajlar uçağa yüklenir" yerine "Yer hizmetleri bagajları uçağa yükler" diye özneyi yazmanın daha iyi olacağını söyledi. Kimin ne yaptığını her kutuya ayrı ayrı yazmak yerine her aktör için bir kolon açılabilir. Bu kolonlara teknik terimle swimlane (yüzme kulvarı) denir. Olimpik havuzlarda yüzücülerin şamandıralarla ayrılmış kendi kulvarlarında yüzmesine benzetilmiştir. Bir etkinlik hangi kulvardaysa, o kulvarın başlığındaki aktör tarafından yürütülür.

Slayttaki örnek (ekrandan, 00:30:00):

| Yer Hizmetleri | Müşteri Hizmetleri |
|---|---|
| | (başlangıç) |
| | Yolcu listesini iste |
| Yolcu listesini oluştur | |
| Yolcu listesini gönder | |
| | Yolcu listesini kabul et |
| | Kesinleşmiş yolcu listesini veritabanına kaydet |
| | (bitiş) |

Akış: Müşteri Hizmetleri "Yolcu listesini iste" → Yer Hizmetleri "Yolcu listesini oluştur" → "Yolcu listesini gönder" → (ok üzerinde `[yolcu listesi]`) → Müşteri Hizmetleri "Yolcu listesini kabul et" → "Kesinleşmiş yolcu listesini veritabanına kaydet" → bitiş.

Bu şemadan öğrenilen ikinci yenilik şudur: bir etkinlikten diğerine fiziksel ya da elektronik bir bilgi aktarılıyorsa, bu bilgi okun üzerine köşeli parantez içinde yazılır.

Hoca etkinlik şemalarının hem çizmesinin hem anlamasının kolay olduğunu vurguladı. Problem alanında bilgisi olan biri, örneğin bir alan uzmanı, kısa bir eğitimle bu şemaları rahatça anlar, denetler ve "bu şöyle olmalıydı" diye önemli düzeltmeler yapabilir. Öğrenciler akış şemalarına (algoritma şemalarına) aşina olduğu için bunları daha da kolay anlar.

### 3.5 Violet UML ve kulvarlar

Violet UML'de swimlane bileşeni yoktur. Bu durumda iki yol vardır:

- Bileşenler göz kararı hizalanır, şema resim olarak kaydedilir ve kulvarlar bir resim düzenleme programıyla eklenir.
- Ya da her eylem kutusunun içine özne (aktör) yazılır.

Hoca bunu Paint.NET ile gösterdi (ekrandan, 00:40:00): Görüntü menüsünden tuval boyutu yaklaşık %110–120 büyütülüp şekil ortalanır, sonra içi boş dikdörtgenlerle kulvarlar ve başlık satırı çizilir, başlıklara aktör adları yazılır.

### 3.6 Zincirleme karar (if / else if / else)

Karar elmasının üç ucu vardır: bir giriş ve iki çıkış (if ve else). Zincirleme bir if / else if / else yapısı için birinci elmasın `[else if]` kolu ikinci bir elmasa bağlanır. Hocanın Violet'te çizip Paint.NET'te gösterdiği şema (ekrandan, 00:40:00) şöyledir:

```text
başlangıç -> eylem -> eylem -> <karar 1>
    [true]     -> eylem A -> bitiş
    [else if]  -> <karar 2>
                    [true] -> eylem B -> bitiş
                    [else] -> eylem C -> bitiş
```

Okların birbirinin üstünden atlamaması için yatay ve dikey (dirsekli) çizim tercih edilmelidir.

## 4. Durum Şemaları (UML State Diagrams)

### 4.1 Ne işe yarar?

Durum şemaları bir varlığın içinde bulunabileceği durumları ve bu durumlardan birinden diğerine hangi koşullar altında geçildiğini anlatır. Bir bakıma problem alanı için çok önemli bir varlığın yaşam döngüsünü gösterir. Etkinlik şemalarına göre hem anlaması hem çizmesi daha zordur. Bu yüzden örnek basitten karmaşığa doğru genişletildi.

### 4.2 Bileşenler ve temel örnek

Başlangıç ve bitiş işaretleri etkinlik şemasındakiyle aynıdır. Kutular artık varlığın durumlarını, oklar bir durumdan diğerine geçişi gösterir. Okun üzerindeki yazı, hangi olay gerçekleşince geçişin yapıldığını ifade eder.

Geçiş etiketinin başında stereotip karakterleri içinde `«M»` yazılır. M, "mutate" (mutasyon, bir halden başka hale evrilme) kelimesinden gelir. Ardından olayın adı ve sonunda `/` yazılır.

Havayolu firmasının sahip olduğu yolcu uçaklarının yaşam döngüsü (ekrandan, 00:45:00):

```text
(başlangıç) --«M» Uçağın alım emri verildi /--> Sipariş aşamasında
Sipariş aşamasında --«M» Uçak teslim edildi /--> Bakımda
Bakımda --«M» Bakım tamamlandı /--> Kullanıma hazır
Kullanıma hazır --«M» Arıza bulundu /--> Bakımda
Bakımda --«M» Uçak emekli edildi /--> (bitiş)
```

Bir uçağın üç durumu vardır: sipariş aşamasında, bakımda, kullanıma hazır. Senaryo alım emrinin verilmesiyle başlar ve uçak sipariş aşamasına geçer. Uçak fiziksel olarak havayoluna teslim edilene kadar bu durumda bekler. Teslim edilince havayolu uçağı hemen kullanmaz, önce bakıma alır. Bakım bitince uçak kullanıma hazır olur. Bir arıza bulunursa yeniden bakıma alınır, bakım bitince tekrar kullanıma hazır olur. Bu döngü uçak emekli edilene kadar sürer.

### 4.3 Durumu değiştirmeyen olaylar

Bazı olaylar varlığın durumunu değiştirmez. Örneğin kullanıma hazır bir uçağa uçuş atanması ya da uçağın uçuş yapması uçağı yine kullanıma hazır durumda bırakır; uçuştan sonra uçak tekrar bakıma gitmez. Bu tür olaylar iki şekilde gösterilir:

- Durumdan çıkıp yine aynı duruma giren (kendine dönen) bir okun üzerine yazılır.
- Ya da olay doğrudan durum kutusunun içine yazılır.

### 4.4 Genişletilmiş örnek: Bakım sırası

Slayttaki yorum metni: "Kullanıma hazır bir uçak için bakım isteği gelmişse, uçak önce bakım sırasına alınır. Bu sırada önceden planlanmış uçuşları varsa onları yapar. Planlanan uçuşlar bitince uçak bakıma alınır." (ekrandan, 00:50:00)

Hoca işin zor kısmının bu olduğunu söyledi: böyle bir metni okuyup durum şemasını buna göre güncellemek. Sipariş aşamasında ve bakımda durumları ile "arıza bulundu" geçişi aynı kalır. Değişenler şunlardır (ekrandan, 00:50:00):

```text
(başlangıç) --«M» Uçağın alım emri verildi /--> Sipariş aşamasında
Sipariş aşamasında --«M» Uçak teslim edildi /--> Bakımda
Bakımda --«M» Bakım tamamlandı /--> Kullanıma hazır
Kullanıma hazır --«M» Arıza bulundu /--> Bakımda
Kullanıma hazır --(kendine) «M» Uçuş ata / «M» Uçuş yap /
Kullanıma hazır --«M» Bakım isteği geldi--> Bakım sırası beklemede
Bakım sırası beklemede [durum içinde: «M» Uçuş yap [atanmış uçuş varsa] /]
Bakım sırası beklemede --«M» Uçuş yap [atanmış uçuş kalmamışsa] /--> Bakımda
Bakımda --«M» Uçak emekli edildi /--> (bitiş)
```

Bakım isteği gelince yeni bir durum olan "Bakım sırası beklemede" eklenir. Bu sırada uçuş yap olayı gerçekleşirse ve atanmış uçuş varsa uçak bu durumda kalır. Burada köşeli parantez içinde ek bir koşul (guard) yazılır. Bir uçuş yapıldıktan sonra başka atanmış uçuş kalmamışsa uçak bakımda durumuna geçer. Bakım bitince yine kullanıma hazır olur ve döngü sürer.

Hoca birkaç noktaya dikkat çekti:

- Üç kısa cümle şemayı epey karıştırdı; zorluğun bir kısmı bu.
- Diğer zorluk, nelerin durum, nelerin olay olduğunu ayırt etmektir. Örneğin şemaya "uçak uçuşta" diye bir durum eklenmedi; "uçuş yap" bir olaydır. Metin "uçak uçuştayken acil durum olursa yere iner" gibi bir şey deseydi, "uçuşta" diye bir durum eklemek gerekebilirdi.
- "Uçuş yap" olayı şemada üç ayrı yerde, üç farklı biçimde geçmektedir. Bu yüzden bir olayın etkilerini bu şemada takip etmek zordur.
- Uçaklar, personelle birlikte bir havayolunun en önemli varlıklarındandır. Bu yüzden yaşam döngülerini incelemek önemlidir. Her varlık için durum şeması çizilmez, ama önemli varlıklar için çizmek yararlıdır.

### 4.5 Geçişlerde komutlar ve `/` işaretinin görevi

Bir olay gerçekleştiğinde yürütülecek komutlar da gösterilmek isteniyorsa, `/` işaretinden sonra serbest biçimde bir tür sahte kod (pseudo code) yazılır. Bunlar veritabanında yürütülecek SQL komutları ya da çağrılacak saklı yordam (stored procedure) adları da olabilir. Uçak örneğinde:

- Uçağın alım emri verildiğinde önce veritabanında bu uçak için bir kayıt oluşturulur, ardından uçağın kayıt numarası kullanıcıdan girdi olarak alınıp kayda atanır.
- Uçak teslim edildiğinde teslim tarihi kullanıcıdan alınır.
- Uçak emekli edildiğinde kayıt veritabanından silinir. Alternatif olarak kayıt silinmeyip durumu "emekli" yapılabilir. Emeklilikten sonra uçağın satılıp satılmadığı gibi bilgiler de saklanmak isteniyorsa bu yol tercih edilir.

<!-- BELİRSİZ: Komutlu durum şeması slaytı karelerde yok; komutların tam yazımı (ör. "set kayıt numarası = input" benzeri ifadeler) altyazıdan çıkarıldı. -->

`/` işareti burada gereklidir: olay adının nerede bittiğini ve o olayda yürütülecek komutların nerede başladığını ayırır. Bir geçişe birden fazla olay yazılacaksa, yeni olay yine `«M»` ile başlar; bu durumda `«M»` işareti bir önceki olayın komutlarının bittiği ve yeni olayın başladığı yeri gösterir.

## 5. NextGenPOS Etkinlik Şeması (Derste Birlikte Çizim)

Slayttaki görev (ekrandan, 00:55:00): "Kullanım senaryosu metni ve alan modelinden yola çıkarak tasarım modelini oluşturalım. Bu amaçla bir etkinlik, bir durum ve bir sınıf şeması çizelim. Belki bu sırada keşfedeceğimiz yeni ayrıntılar olacaktır. Tasarım modelindeki sınıf şemasının farkı, artık yönsüz ilişki bırakılmaması ve sınıfların metotlarının da eklenmesidir."

Kullanılan satış kullanım öyküsü (ekrandan, 02:15:00), ana öykü:

1. Müşteri kasaya alacağı ürünlerle gelir.
2. Kasiyer yeni bir satış işlemi başlatır.
3. Kasiyer ürünün barkodunu girer.
4. Sistem bir satış kalemi maddesi oluşturur. Bu maddede ürün tanımı, fiyatı ve toplam bedel (aynı maldan birden fazla alınmış olabilir) yer alır.
5. Kasiyer 3. ve 4. adımları müşterinin alacağı tüm ürünler için tekrarlar.
6. Sistem toplam bedeli KDV ile birlikte hesaplar.
7. Kasiyer müşteriye toplamı bildirir ve ödeme ister.
8. Müşteri ödemeyi yapar ve sistem ödemeyi tahsil eder.
9. Sistem tamamlanan işlemin kaydını tutmayı tamamlar ve harici envanter ile mali sistemlere gerekli bilgileri gönderir.
10. Sistem fiş verir.
11. Müşteri ürünlerle birlikte ayrılır.

### 5.1 Çizim adımları

- Ön koşulları şemaya katmak zorunlu değildir; ama senaryo başlangıcından itibaren yapılan işler olarak gösterilebilir. Bu yüzden şema başlangıçtan sonra "Kasiyer login" eylemiyle başlar. Ardından bir karar elmasıyla login başarılıysa devam edilir, değilse (`[else]`) senaryo biter.
- "Müşteri kasaya geldi" bir eylem olarak eklendi. Hoca, ön koşul gösterilmek istenmiyorsa şemanın doğrudan "müşteri kasaya geldi" sinyal alma bileşeniyle başlatılabileceğini de söyledi.
- Swimlane kullanılmadığı için özneler eylem kutularına yazıldı: "Kasiyer yeni satış başlatır", "Kasiyer ürün barkodu girer", "Sistem bir satış kalemi maddesi oluşturur".
- 5. adım ("3. ve 4. adımları tüm ürünler için tekrarlar") bir döngüdür. Satış kalemi oluşturulduktan sonra "başka ürün var mı?" kararı konur: `[evet]` ise barkod girişine geri dönülür, `[hayır]` ise akış "Sistem toplam bedel ve KDV hesaplar" eylemine geçer. Hoca, kararın koşulunun giren okun üzerine soru biçiminde ("başka ürün var mı?") yazılıp çıkış kollarına evet/hayır konabileceğini, bunun da farklı bir notasyon olduğunu belirtti.
- Ardından "Ödeme tahsili" eylemi gelir.
- Alternatif senaryolar da unutulmamalıdır. Barkodun geçerli olup olmaması 3. ve 4. adımlar arasına bir karar olarak eklendi: `[barkod geçerli]` ise satış kalemi oluşturulur, `[barkod geçersiz]` ise yeni bir barkod girilmesi için geri dönülür.

Derste çizilen şemanın o andaki hali (ekrandan, 01:25:00):

```text
başlangıç -> Kasiyer login -> <karar>
    [else]     -> bitiş
    [başarılı] -> müşteri kasaya geldi
               -> Kasiyer yeni satış başlatır
               -> Kasiyer ürün barkodu girer
               -> <karar>
                    [barkod geçersiz] -> Kasiyer ürün barkodu girer (geri dönüş)
                    [barkod geçerli]  -> Sistem bir satış kalemi maddesi oluşturur
                                      -> <başka ürün var mı?>
                                           [evet]  -> Kasiyer ürün barkodu girer
                                           [hayır] -> Sistem toplam bedel ve KDV hesaplar
                                                   -> Ödeme tahsili
```

Violet UML'de oklar dirsekli çizilemediği için geri dönüş okunu düzgün çizmek zordur. Hoca bu durumda okun bir resim düzenleme programıyla ayrıca çizilmesini ve üzerine `[barkod geçersiz]` ya da `[else]` yazılmasını önerdi; ekranda bu ok kırmızı kalemle elle çizilmiştir.

Devamında 7. adımdan önce "çıkartılacak ürün var mı?" diye bir karar daha eklendi: çıkarılacak ürün varsa kasiyer satıştan çıkarılacak ürünün barkodunu okutur ve sistem toplam bedeli günceller; yoksa ödeme tahsiline geçilir. Ödeme tahsilinden sonra fiş basma ve senaryonun sonu gelir. Hoca elmasların şemayı karmaşıklaştırabildiğini ve aracın çok esnek olmadığını söyledi.

### 5.2 Ders notundaki şema ile karşılaştırma

Ders notundaki etkinlik şeması (ekrandan, 01:30:00):

```text
başlangıç -> Satış işlemi başlat
          -> Barkod gir
          -> <barkod geçerli mi?>
               [hayır] -> Barkod gir
               [evet]  -> Satış kalemi oluştur
                       -> <alınacak mal kaldı mı?>
                            [evet]  -> Barkod gir
                            [hayır] -> Toplamı bildir
          -> Ödeme al -> Makbuz ver -> bitiş
```

"Barkod gir"den "Toplamı bildir"e kadar olan adımlar bir dikdörtgen bölgeyle çevrelenmiş ve bölgenin köşesine "Bkz. Ürün iptali senaryosu" notu düşülmüştür. Bu, bölgenin kapsadığı adımlar sırasında herhangi bir anda ürün iptali olabileceğini ve bunun için ayrı bir etkinlik şemasına bakılması gerektiğini anlatır. Bölge, UML'deki not bileşeni gibi standartta genellikle kesikli kenarlı çizilir.

> **Hocanın vurgusu:** Daha karmaşık tek bir şema yerine daha az karmaşık iki şema yapmak hem çizen için hem de şemayı anlayacak olanlar (programcılar, müşteriler) için daha kolaydır.

## 6. NextGenPOS Kasa Durum Şeması (Derste Birlikte Çizim)

### 6.1 Hangi varlığın durumu?

Burada kasanın durumu çizilir. Kasiyerin içinde bulunduğu durumlar yoktur, kasiyerin yaptığı etkinlikler vardır. Kasa ise önce kasiyerin login olmasını bekler, sonra yeni bir satışın başlatılmasını bekler, satış başlayınca her barkod okundukça gerekli işlemleri yapar. Ürün iptal tuşuna basılırsa ürün silme moduna geçer. Alışveriş tamamlanınca ödeme tahsili moduna geçer.

Hoca, önce durumların düşünülmesini, olay geçişlerinin sonra eklenmesini tavsiye etti. Ama durumları tek başına düşünmek her zaman mümkün olmayabilir; geçişlerle birlikte düşünmek de olur.

### 6.2 Derste çizilen şema

Ekrandaki son hali (ekrandan, 01:45:00):

```text
(başlangıç) --«M» Güç açıldı /--> Boşta bekleme
Boşta bekleme --«M» Kasiyer login /--> Satış kaydetme
Satış kaydetme --(kendine) «M» Barkod oku /
Satış kaydetme --«M» Kasiyer ürün silme tuşuna bastı /--> Ürün silme
Ürün silme --«M» Bakod oku / DELETE ürün FROM satışKalemi--> Satış kaydetme
Satış kaydetme --«M» Kasiyer ödeme ister /--> Ödeme tahsili
Ödeme tahsili --(kendine) «M» Tahsilat başarısız /
Ödeme tahsili --«M» Tahsilat başarılı--> Fiş verme
Fiş verme --(etiketsiz)--> Satış kaydetme
```

Açıklamalar:

- Barkod okundukça kasa satış kaydetme durumunda kalır; bu yüzden kendine dönen ok kullanıldı. Barkodun geçersiz olması bir durum değişikliği yaratmadığı için burada gösterilmesine gerek yoktur; geçersiz barkod basitçe kaydedilmez.
- Ürün silme tuşuna basılınca kasa ürün silme moduna geçer. İlk barkod okunduğunda o ürünü satış kaleminden siler ve hemen satış kaydetme moduna döner. Silme işi, `/` işaretinden sonra yazılan SQL benzeri bir komutla gösterildi (ekranda "Bakod oku" yazım hatasıyla yer alıyor). Hoca, istenirse "gerçekten silme eylemini yapıyor" anlamında ayrı bir durum da konabileceğini söyledi.
- Fiş verme bittikten sonra kasiyer logoff olmadığı için kasa doğrudan yeni satış için satış kaydetme moduna döner; bu yüzden okun üzerine bir şey yazılmadı.
- Tahsilat başarısızsa kasa beklemeye devam eder (örneğin kartla denendi olmadı, nakit verildi).

### 6.3 Ders notundaki şema ile karşılaştırma

Ders notundaki "Kasa ile ilgili durum şeması" (ekrandan, 01:45:00):

```text
(başlangıç) --«M» Güç açıldı /--> Boşta bekleme
Boşta bekleme --«M» Satış başlatıldı / [Kasiyer login olmuş ise]--> Satış kaydetme
Satış kaydetme --(kendine) «M» Barkod girildi /
Satış kaydetme --«M» Ürün iptal düğmesine basıldı--> Satıştan tek ürün silme
Satıştan tek ürün silme --«M» Barkod girildi /--> Satış kaydetme
Satış kaydetme --«M» Alınacak ürün kalmadı /--> Ödeme bekleme
Ödeme bekleme --«M» Ödeme alındı /--> Makbuz verme
Makbuz verme --> Boşta bekleme
Boşta bekleme --«M» Kapatma düğmesine basıldı /--> (bitiş)
```

Hocanın karşılaştırması:

- Ders notunda boşta beklemeden satış kaydetmeye geçiş "satış başlatıldı" olayı ve "kasiyer login olmuş ise" koşuluyla gösterilmiştir; hoca bu kısmın ders notunda daha güzel olduğunu söyledi.
- Makbuz verildikten sonra ders notunda boşta beklemeye dönülür; derste ise doğrudan satış kaydetmeye dönüldü. İkisi de kabul edilebilir.
- Ders notunda kasa kapatıldığında biten bir senaryo sonu vardır. Durum şemasına bitiş çizmek yararlı olabilir.
- "Gün sonu hesaplama" gibi bir durum da eklenebilirdi. Ancak gün sonu raporuyla ilgili bir kullanım durumu yazılmadığı için, olmayan bir kullanım durumunu şemaya eklemek doğru olmaz.
- Ürün silme kısmını ders notundaki şema daha üstü kapalı anlatıyor; derste çizilen, silme komutuyla birlikte gösterdiği için daha net.

## 7. NextGenPOS Tasarım Sınıf Şeması ve Sıralama Şemaları

### 7.1 Başlangıç: Alan modeli

Ders notundaki örnek alan modeli (ekrandan, 02:05:00) Violet'te yeniden çizildi. Sınıflar ve ilişkiler:

| Sınıf | Üye alanlar |
|---|---|
| SatışKalemi | `miktar : int` |
| Ürün | `tanim, barkod : String`; `fiyat, KDV : double` |
| Satış | `tarih : Date` |
| Ödeme | `miktar : double` |
| Şube | `ad, adres : String` |
| Kasa | (alan modelinde üye yok) |

İlişkiler: SatışKalemi 1 —"içerir"→ 1 Ürün; Satış 1 ◆— 1..* SatışKalemi (bileşim); Satış 1 —"içerir"→ 1 Ödeme; Şube 1 — * Ürün ("stoklar"); Şube 1 ◆— 1..* Kasa; Kasa —"kaydeder"→ Satış. Ödeme miktarının ayrıca saklanması, her seferinde yeniden hesaplamaktan kaçınmak içindir (geçen derste konuşulmuştu).

<!-- BELİRSİZ: Alan modelindeki Şube–Ürün ilişkisinin etiketi karede kısmen kesik ("sto..."); "stoklar" olduğu varsayıldı. -->

### 7.2 Kasa sınıfının alanları

Ön koşul olan login işlemi için Kasiyer sınıfı eklendi. Kasa ile Kasiyer arasındaki ilişki 0..1'dir: o anda kasiyer login olmamışsa 0, olmuşsa 1. Kasa'ya `kasiyer : Kasiyer` alanı eklendi ve Kasiyer'e bağlı bir not düşüldü: "Kasa.kasiyer null ise login olunmamıştır" (ekrandan, 02:25:00).

Satışları tutmak için `satışlar : LinkedList<Satış>` alanı eklendi. Hoca bunun dizi olarak tutulmamasını önerdi: dizide kapasite vardır, kapasiteyi genişletmek zor bir iştir. Bağlı liste daha uygundur. Ayrıca üzerinde çalışılan satış için `aktifSatis : Satış` alanı eklendi. Her seferinde listenin sonuna gidip son elemanla çalışmak doğru bir çözüm olmadığından, aktif satış ayrı tutulur; satış bitince listenin sonuna eklenir ve yeni satış başlatılırken `new` ile yeniden ilklendirilir.

Hoca, sınıf adları Türkçe yazıldığı için üye ve metot adlarını da Türkçe yazdığını, ama kodda Türkçe karakterlerin İngilizce harflere çevrilmesi gerektiğini söyledi.

### 7.3 Senaryo adımlarından metotlara

- **Adım 2 – Kasiyer yeni bir satış işlemi başlatır:** Bir tuşa basılarak yapılır ve kasa satış kaydetme durumuna geçer. Kasa'ya parametresiz `yeniSatisBaslat()` metodu eklenir. Bu metot bir Satış nesnesi oluşturup aktif satış yapar.
- **Adım 3 – Kasiyer ürünün barkodunu girer:** Kasa'ya `barkodGir( barkod : String, adet : int )` metodu eklenir. Okunan barkod String olarak aktarılır. Hoca adet parametresini şöyle gerekçelendirdi: elinde bir kalem olduğunu, bundan 3 tane alındığını düşünelim. Kasiyer bazen üç kez ayrı ayrı okutur, bazen 3'e basıp bir kez okutur. Tek okutmada adet 1 geçer, çoklu girişte girilen sayı geçer.
- **Adım 4 – Sistem bir satış kalemi maddesi oluşturur:** Satış kalemlerini Satış tutar. Ama barkodun hangi ürüne ait olduğunu ancak kasa (şubesi aracılığıyla) bilebilir, çünkü ürünler şubede tutulur. Şube ürünleri anahtarı barkod (String), değeri Ürün olan bir hash tablo yapısında tutar: `Hashmap<String, Ürün>`. Şube'ye `ürünBul( barkod:String ) : Ürün` metodu eklenir. Kasa'ya `şube : Şube` alanı eklenir. `barkodGir` önce şubesinin `ürünBul` metodunu çağırarak ürünü bulur, sonra satışa iletir.
- Satış'a `satışKalemleri : LinkedList<SatışKalemi>` alanı ve `yeniKalemOluştur( ürün : Ürün, adet : int )` metodu eklenir.
- SatışKalemi mutlaka bir ürünle ilişkili olacağı ve mutlaka bir adedi olacağı için ona parametreli bir kurucu eklenir: `SatışKalemi( ürün : Ürün, miktar : int )`. Satış'ın ise parametresiz varsayılan kurucusu yeterlidir: tarih `new Date` ile alınır, bağlı liste ilklendirilir. Varsayılan kurucu şemada gösterilmediyse zaten var demektir.

### 7.4 Sıralama şeması 1: Yeni satış ve barkod girişi

Derste çizilen şema (ekrandan, 02:35:00):

```text
Nesneler: (aktör) | :Kasa | aktifSatış | şube

(aktör) -> :Kasa        : yeniSatışBaşlat( )
:Kasa   -> aktifSatış   : new
:Kasa   <-- aktifSatış  (dönüş)
(aktör) <-- :Kasa       (dönüş)

(aktör) -> :Kasa        : barkodGir( barkod : String, adet : int )
:Kasa   -> şube         : ürünBul( barkod )
:Kasa   <-- şube        : ürün
:Kasa   -> aktifSatış   : [ürün!=null] yeniKalemOluştur( ürün , adet )
:Kasa   <-- aktifSatış  (dönüş)
(aktör) <-- :Kasa       (dönüş)
```

Açıklamalar:

- `:Kasa` nesnesinin adı önemli değildir, yalnız türü önemlidir. `aktifSatış` ve `şube` nesnelerinin adlarından türleri belli olduğu için tür adı yazılmadı.
- `new` için varsayılan kurucu yeterli olduğundan yalnız `new` yazıldı. Satış'ın kendi içinde bağlı listesini ilklendirmesi gösterilmedi.
- Okun üzerine sınıfta olmayan bir metot adı yazılırsa tutarsızlık olur; ok etiketleri sınıf şemasıyla kontrol edilmelidir.
- `ürünBul`'a gelen barkod parametresi doğrudan iletilir; türü belli olduğu için tekrar yazılmadı. Şube ürün nesnesini döndürür.
- Alternatif senaryo (geçersiz barkod): Ürün bulunamazsa yeni kalem oluşturulmamalıdır. Hoca bunu, `yeniKalemOluştur` çağrısının başına `[ürün!=null]` koşulu yazarak gösterdi. Böylece alternatif senaryo da karşılanmış olur.
- `aktifSatış` yeni kalemi oluşturup doğrudan listenin sonuna ekleyebilir. Kasada aktif satışı ayrı tutmak yararlıydı, ama satışta son kalemi ayrıca tutmaya gerek yoktur; bu da ayrıca gösterilmedi. Çok önemli bir ayrıntı varsa şemaya not olarak eklenebilir.

### 7.5 Sıralama şeması 2: Toplam bedelin hesaplanması

Adım 6 (Sistem toplam bedeli KDV ile birlikte hesaplar) için Kasa'ya `toplamBedelHesapla() : double` ve `toplamKDVHesapla() : double` metotları eklendi. KDV hesabı çok benzer olacağı için yalnız toplam bedelin sıralama şeması çizildi (ekrandan, 02:30:00):

```text
Nesneler: (aktör) | :Kasa | aktifSatış | :SatışKalemi | :Ürün

(aktör)      -> :Kasa         : toplamBedelHesapla( )
:Kasa        -> aktifSatış    : toplamBedelHesapla( )
aktifSatış   -> :SatışKalemi  : toplam += * altToplamHesapla( )
:SatışKalemi -> :Ürün         : getFiyat( )
:SatışKalemi <-- :Ürün        : fiyat
aktifSatış   <-- :SatışKalemi : adet * fiyat
:Kasa        <-- aktifSatış   : toplam
(aktör)      <-- :Kasa        : toplam
```

Metodun parametreye ihtiyacı yoktur, çünkü kasa sahip olduğu nesneler, onlar da kendi sahip oldukları nesneler üzerinden işi yürütür. Kasa işi aktif satışa sorar; asıl işi Satış'taki aynı adlı metot yapar.

Satış, listesindeki tüm satış kalemlerini dolaşıp her birinin ürününün fiyatını ve miktarını alarak hesabı kendisi de yapabilirdi. Ama bu işi satış kaleminin yapması daha mantıklıdır.

> **Hocanın vurgusu:** Bir işin sorumluluğunu, o sorumlulukla ilgili en fazla verinin bulunduğu sınıfa (nesneye) atamak en doğrusudur. Alt toplam için gereken bilgi en çok SatışKalemi'nde olduğundan `altToplamHesapla()` SatışKalemi'ne verilir.

> **Ek bilgi (derste anlatılmadı):** Bu ilke nesneye yönelik tasarımda GRASP örüntülerinden "Bilgi Uzmanı" (Information Expert) olarak bilinir: sorumluluk, onu yerine getirmek için gereken bilgiye sahip sınıfa verilir.

Döngü içinde her satış kalemi için çağrıldığından mesajın başına `*` konur. Satış bir `toplam` değişkeninde `+=` ile kümülatif toplam biriktirir. SatışKalemi alt toplamı bulmak için sahip olduğu ürünün `getFiyat()` metodunu çağırır ve `adet * fiyat` değerini döndürür. Satış biriktirdiği toplamı kasaya, kasa da çağırana döndürür.

Bu sırada hoca getter metotlarının (getBarkod, getFiyat, getKDV, ödemenin miktarı için getter vb.) eklenmediğini fark etti ve sınıf şemasına "getter/setter metotları ayrıca gösterilmemiştir" notunu düştü (ekrandan, 02:25:00).

### 7.6 Ödeme tahsili, fiş ve ürün silme metotları

- Adım 8 için Kasa'ya `ödemeTahsil()` metodu eklendi. Ödemenin teknik ayrıntıları (kart, provizyon vb.) bilinmediği için şeması çizilmedi.
- Adım 10 için Kasa'ya `fişBas()` metodu eklendi. Toplam hesabındaki sorumluluk dağılımı burada da kullanılır: Satış'ın `fişMetniOluştur() : String` metodu, her satış kaleminin `fişSatırıOluştur()` metodunu çağırır. SatışKalemi ürünün adı, adedi, barkodu, tutarı gibi bilgilerle tek satırlık bir String oluşturur. Satış bu satırları alt alta birleştirip kasaya döndürür. Kasa başa fiş başlık bilgilerini ekleyip fişi basar.
- Alışverişten ürün çıkarmak için Kasa'ya `ürünSil( barkod : String, adet : int )` metodu eklendi; bir ürünün birkaç adedinin ya da hepsinin silinebilmesi için adet parametresi konur.
- Satış'a ürün silme karşılığı olarak `kalemdenÜrünEksilt( ürün : Ürün, adet : int )` metodu eklendi ve şu not düşüldü: "o ürün örneğinin hepsi silinecekse kalemi komple sil, aksi halde adedini azalt" (ekrandan, 02:40:00).

Derste ulaşılan tasarım sınıf şeması (ekrandan, 02:25:00 ve 02:40:00):

| Sınıf | Alanlar | Metotlar |
|---|---|---|
| Kasa | `kasiyer : Kasiyer`, `satışlar : LinkedList<Satış>`, `aktifSatis : Satış`, `şube : Şube` | `yeniSatisBaslat()`, `barkodGir( barkod : String, adet : int )`, `toplamBedelHesapla() : double`, `toplamKDVHesapla() : double`, `fişBas()`, `ödemeTahsil()`, `ürünSil( barkod : String, adet : int )` |
| Satış | `tarih : Date`, `satışKalemleri : LinkedList<SatışKalemi>` | `yeniKalemOluştur( ürün : Ürün, adet : int )`, `toplamBedelHesapla() : double`, `toplamKDVHesapla() : double`, `fişMetniOluştur() : String`, `kalemdenÜrünEksilt( ürün : Ürün, adet : int )` |
| SatışKalemi | `miktar : int`, `ürün : Ürün` | `SatışKalemi( ürün : Ürün, miktar : int )`, `altToplamHesapla() : double`, `fişSatırıOluştur()` |
| Ürün | `tanim, barkod : String`, `fiyat, KDV : double` | (getter'lar gösterilmedi) |
| Şube | `Hashmap<String, Ürün>` | `ürünBul( barkod:String ) : Ürün` |
| Ödeme | `miktar : double` | |
| Kasiyer | | |

### 7.7 Ders notundaki tasarım modeli ile karşılaştırma

Ders notundaki "NextGenPOS Tasarım Modeli" (ekrandan, 02:40:00) ile karşılaştırıldığında:

- Kasa: ders notunda `sonSatis` adı kullanılmış (derste `aktifSatis`). Kasiyer ayrıca gösterilmemiş, onun yerine `bostaBeklemede : boolean` alanı eklenmiş; derste ise kasiyer gösterilip "null ise login olunmamıştır" notu düşüldü. İkisi de aynı kapıya çıkar.
- Ders notunda Kasa'da `satisBaslat()`, `urunGir( barkod : String, adet : int ) : boolean`, `urunSil( barkod : String ) : boolean`, `makbuzVer() : String` gibi metotlar vardır. Ürün silme için yalnız barkod alan ve hem barkod hem adet alan iki aşırı yüklenmiş (overloaded) metot olabilir; barkod girişi için de aynısı geçerlidir.
- Satış: ders notunda kalemler `Vector<SatisKalemi>` ile tutulmuş, derste LinkedList kullanıldı. Hoca Vector'ün thread-safe olduğunu, yani çok iş parçacıklı kullanılabileceğini hatırlattı. Ders notunda bir private `kalemAra( barkod : String ) : SatisKalemi` metodu ve `urunEksilt( Urun ) : boolean` metodu vardır. Hoca bu iki işin, silme amaçlı tek bir kalem güncelleme metodunda toplanabileceğini, o kadar alt metoda bölmeye gerek olmadığını söyledi.
- SatışKalemi: ders notunda aşırı yüklenmiş iki kurucu vardır: `SatisKalemi( urun : Urun, miktar : int )` ve `SatisKalemi( urun : Urun )`. Tek ürün alınmışsa adet 1 geçer. Ayrıca `miktarArttir( int )` ve `miktarAzalt( int )` vardır. Hoca, kasiyerin aynı ürünü tek tek okutması durumunda bunları birlikte görmek zorunlu olmadığından doğrudan bir `setMiktar` metodunun da kullanılabileceğini söyledi. Ancak bu durumda miktarın negatife düşmemesi gibi tutarlılık kontrolleriyle kodlanması gerekir.
- Ders notunda ayrıca bir Katalog sınıfı (`ürünler : Hashtable<String, Ürün>`, `ürünBul( barkod : String ) : Ürün`) ve şu not vardır: "Katalog sınıfının eklenmesi tasarım kararıdır. Ürün stok yönetimi sorumluluğunun Şube sınıfında kalması uyumu düşürür." Hoca derste bu ek sınıfı eklemeyeceğini söyledi.

Böylece NextGenPOS satış senaryosunun tasarım aşaması etkinlik, durum, sınıf ve sıralama şemalarıyla tamamlanmıştır.

## Örnek Sorular

**Soru 1** (ekrandan, 00:50:00): Aşağıdaki uçak yaşam döngüsü durum şemasını verilen yoruma göre güncelleyin. Mevcut şema: Sipariş aşamasında → (Uçak teslim edildi) → Bakımda → (Bakım tamamlandı) → Kullanıma hazır → (Arıza bulundu) → Bakımda; Bakımda → (Uçak emekli edildi) → bitiş. Yorum: "Kullanıma hazır bir uçak için bakım isteği gelmişse, uçak önce bakım sırasına alınır. Bu sırada önceden planlanmış uçuşları varsa onları yapar. Planlanan uçuşlar bitince uçak bakıma alınır."

> **Çözüm (derste verildi):** Yeni bir "Bakım sırası beklemede" durumu eklenir. Kullanıma hazır → `«M» Bakım isteği geldi` → Bakım sırası beklemede. Bu durumun içine `«M» Uçuş yap [atanmış uçuş varsa] /` yazılır (durum değişmez). Bakım sırası beklemede → `«M» Uçuş yap [atanmış uçuş kalmamışsa] /` → Bakımda. Ayrıca Kullanıma hazır durumunda kendine dönen okla `«M» Uçuş ata / «M» Uçuş yap /` gösterilir. "Uçuşta" durumu eklenmez, çünkü metin uçuş sırasında olan bir olaydan söz etmez.

**Soru 2** (ekrandan, 00:55:00): NextGenPOS satış kullanım senaryosu metni ve alan modelinden yola çıkarak tasarım modelini oluşturun: bir etkinlik, bir durum ve bir sınıf şeması çizin. Tasarım sınıf şemasında yönsüz ilişki bırakmayın ve sınıfların metotlarını ekleyin.

> **Çözüm (derste verildi):** Etkinlik şeması Bölüm 5.1'de, kasa durum şeması Bölüm 6.2'de, tasarım sınıf şeması Bölüm 7.6'daki tabloda verilmiştir. Derste ayrıca `yeniSatışBaşlat`/`barkodGir` (Bölüm 7.4) ve `toplamBedelHesapla` (Bölüm 7.5) için iki sıralama şeması çizilmiştir.

**Soru 3** (ekrandan, 00:10:00): "Sözleşme No: 2 – Satış Kalemi Girişi" sözleşmesinde işlem alanı `ürünGir( barkod: String, adet: integer )` olarak yazılmıştır. Bu yazımda eksik olan nedir ve nasıl düzeltilmelidir?

> **Çözüm (derste verildi):** Metodun hangi sınıfa ait olduğu yazılmamıştır. Barkod okuyucu fiziksel olarak kasaya bağlı olduğundan metot Kasa sınıfına aittir ve işlem alanı `Kasa.ürünGir( barkod: String, adet: integer )` biçiminde, yani sınıf adı, nokta, metot adı ve parametrelerle yazılmalıdır.

## Dersin Toparlaması

Bu derste tasarım aşamasına geçildi. Önce kullanım senaryolarını koda yaklaştıran sözleşmeler örnek bir satış kalemi girişi sözleşmesiyle tanıtıldı. Ardından sıralama şemalarının notasyonu hatırlatıldı ve zamanın aşağı doğru aktığı kuralına aykırı düşen yaygın çizim hataları gösterildi. Yeni şema türü olarak etkinlik şemaları (başlangıç, sinyal alma/gönderme, eylem, karar, eşgüdüm, bitiş, kulvarlar) ve durum şemaları (`«M» olay / komut` biçimindeki geçişler, durumu değiştirmeyen olaylar, koşullu geçişler) havayolu örnekleri üzerinden anlatıldı.

Dersin ikinci yarısında NextGenPOS satış senaryosu için birlikte bir etkinlik şeması, bir kasa durum şeması, tasarım sınıf şeması ve iki sıralama şeması çizildi; her biri ders notundaki karşılığıyla karşılaştırıldı. Sınıf şemasını tasarım modeline çevirirken veri yapısı seçimleri (bağlı liste, hash tablo), alternatif senaryoların `[koşul]` ile gösterilmesi ve sorumluluğun en çok veriye sahip sınıfa verilmesi ilkesi öne çıktı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
