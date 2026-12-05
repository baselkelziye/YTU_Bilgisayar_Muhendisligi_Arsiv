# Ders 2 Çalışma Özeti

## Genel Konular

- Sözleşme ile tasarım (Design by Contract)
  - Sözleşmeler, kullanım senaryolarını koda bir adım daha yaklaştıran tasarım ürünleridir (artifact). Her sözleşme tek bir metodun ayrıntılandırılmasıdır.
  - Örnek sözleşme slaytı (ekrandan, 00:10:00): "Sözleşme No: 2 – Satış Kalemi Girişi". İşlem: `ürünGir( barkod: String, adet: integer )`. Çapraz başvurular: Satış kullanım senaryosu. Ön koşullar: süregelen bir satış işleminin olması. Son koşullar: bir SatışKalemi örneği oluşturulmuştur, süregelen satış ile ilişkilendirilmiştir, miktar üyesine satış adedi atanmıştır, barkod sayesinde bir Ürün örneği ile ilişkilendirilmiştir.
  - Hoca, işlem alanında metodun hangi sınıfa ait olduğunun da yazılması gerektiğini söyledi: barkod okuyucu fiziksel olarak kasaya bağlı olduğu için yazım `Kasa.ürünGir(...)` (sınıf adı, nokta, metot adı ve parametreler) olmalıdır.
- Sıralama şemaları (sequence diagram) hatırlatması
  - Hangi nesnenin hangi metodunun hangi sırada çağrıldığını, yani çalışma anı davranışını gösterir.
  - Notasyon (ekrandan, 00:15:00): nesne kutusu `nesne1: Sınıf1` biçiminde, altı çizili; mesaj `[koşul] değişken := birMetot( param1: Tip, ... )`; kesikli ok geri dönüştür ve ihmal edilebilir; `[koşul]` koşullu mesaj (if); `* [koşul]` döngülü mesaj (for, while); `new` nesne oluşturma; nesnenin kendi metodunu çağırması kendine dönen okla gösterilir.
  - Dikdörtgenler etkinlik çubuğu (activation bar), kesikli dikey çizgiler yaşam çizgisidir (lifeline).
- Etkinlik şemaları (UML activity diagram)
  - Aktörlerin hangi işleri hangi sırada yaptığını, denetim akışını gösterir. Sıralama şemasından farklı olarak paralel işleri de gösterebilir.
  - Bileşenler (ekrandan, 00:25:00): denetim akışı (ok), etkinlik başlangıcı (dolu daire), sinyal alma / olay kabul etme, eylem (kenarları yuvarlatılmış dikdörtgen), karar verme (elmas), eşgüdüm çubuğu, etkinlik sonu (halka içinde dolu daire), sinyal gönderme.
  - Havayolu check-in örneği ve kulvarlı (swimlane) yolcu listesi örneği.
- Durum şemaları (UML state diagram)
  - Problem alanı için önemli bir varlığın içinde bulunabileceği durumları ve bu durumlar arasındaki geçişleri, yani varlığın yaşam döngüsünü anlatır.
  - Geçiş etiketleri `«M» olay adı / komutlar` biçimindedir. M, "mutate" (bir halden başka hale geçme) kelimesinden gelir.
  - Uçak yaşam döngüsü örneği ve genişletilmiş hali (bakım sırası beklemede durumu).
- NextGenPOS tasarım modeli (derste birlikte uygulama)
  - Kullanım senaryosu metni ve alan modelinden yola çıkılarak bir etkinlik, bir durum ve bir sınıf şeması çizildi, iki sıralama şeması eklendi.
  - Tasarım modelindeki sınıf şemasının alan modelinden farkı: yönsüz ilişki bırakılmaz ve sınıfların metotları eklenir (ekrandan, 00:55:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sıralama şemalarında zamanın aşağı doğru aktığını unutmayın.
  - Bir metot dönüş yaptıktan sonra o nesnenin etkinlik çubuğundan yeni bir çağrı çıkamaz.
  - Bir metodun içinden yapılan çağrının oku, çağıran metodun etkinlik çubuğunun başlangıç ve bitiş hizaları arasında başlamalı, dönüşü de bu aralıkta olmalıdır. Daha aşağıda dönmek ya da yukarıdan başlatmak zamanda geriye gitmek demektir.
  - İç çağrıyı çağıran metotla aynı hizada değil, biraz aşağıdan başlatmak daha doğrudur.
- Etkinlik şemalarında if koşulu elmasın içine yazılmaz, elmastan çıkan okların üzerine `[koşul]` / `[else]` olarak yazılır.
- Etkinlik şemasında birden fazla bitiş olabilir ama başlangıç yalnız bir tanedir.
- Durum ile olayı ayırt etmek durum şemalarının en zor kısmıdır. Kısa bir metin bile şemayı epey karmaşıklaştırabilir.
- Her varlık için durum şeması çizilmez, yalnız önemli varlıklar için çizilir.
- Bir işin sorumluluğu, o işle ilgili en çok veriye sahip sınıfa verilmelidir (alt toplam hesabının SatışKalemi'ne verilmesi).
- Karmaşık tek bir şema yerine daha az karmaşık iki şema hem çizen hem okuyan (programcı, müşteri) için kolaylıktır (ürün iptali için ayrı etkinlik şeması).

## Kısa Tekrar Notları

- Sözleşme alanları: işlem, çapraz başvurular, ön koşullar, son koşullar. Son koşullar sistem durumunu değiştiren işlemleri (nesne oluşturma, ilişkilendirme, atama) yazar.
- Sıralama şeması: nesne kutusu altı çizili `ad: Sınıf`; ad önemsizse `:Sınıf`. Kurucu çağrısı `new`, koşul `[ ]`, döngü `*`.
- Etkinlik şeması: başlangıç tek, bitiş birden çok olabilir; paralel kollar eşgüdüm çubuğuyla ayrılır ve birleşir; kulvar (swimlane) her aktörün işini ayırır; aktörler arası aktarılan bilgi okun üzerine köşeli parantez içinde yazılır.
- Violet UML'de kulvar yoktur: bileşenler hizalanıp resim olarak kaydedilir, kulvarlar bir resim düzenleyiciyle eklenir ya da aktör adı her eylemin içine yazılır.
- Durum şeması: kutular durum, oklar geçiş; durumu değiştirmeyen olaylar kendine dönen oka ya da durumun içine yazılır; `/` olay adının bittiği ve komutların başladığı yeri ayırır.
- Tasarım sınıf şeması: yönlü ilişkiler, üye alanların türleri, metotlar ve gerekirse açıklayıcı notlar.

## Detaylı Açıklamalar

- Sözleşmeler (00:07:35 – 00:12:45)
  - Tasarım aşamasında analizde çıkan sınıf şemasının metotları ayrıntılandırılır. Bazı ayrıntılar farklı biçimlerde kodlanabilecekse, bunlar ya sınıf şemasına not olarak düşülür ya da taslak bir sıralama şeması veya sözleşme ile yazılır.
  - Son koşullar alanına yazılanlar o kadar ayrıntılıdır ki metodun gövdesi kabataslak kodlanabilir. Hoca sözleşmelerin ülkemizde pek kullanılmadığını gözlemlediğini söyledi.
- Sıralama şemaları (00:12:53 – 00:20:36)
  - Nesne kutusuna nesne adı, iki nokta ve sınıf adı yazılıp altı çizilir. Nesne adı önemli değilse yalnız `:Sınıf2` yazılır.
  - Mesajın üstüne metot adı ve parametreleri (`ad: Tür`) yazılır. Dönen değer `değişken :=` ile ya da kesikli dönüş okunun üzerine yazılabilir.
  - Bir kullanım senaryosu için kodun hangi sınıfların hangi metotlarıyla yürütüleceğine karar verildikten sonra bu karar sıralama şemasıyla belgelenir.
- Etkinlik şemaları (00:20:52 – 00:41:30)
  - Check-in örneği (ekrandan, 00:25:00): "Yolcu check-in bankosuna gelir" sinyal alma ile başlar → "Yolcu check-in yapar" → karar: `[else]` ise bitiş, `[check-in başarılı]` ise eşgüdüm çubuğu → paralel olarak "Yolcu uçağa biner" ve "Bagajlar uçağa yüklenir" → eşgüdüm çubuğunda birleşme → "Uçak piste yönelir" → bitiş.
  - Memurlar yolcuyu beklediği için başlangıç sinyal alma olarak çizilmiştir. Normal başlangıç ve bir eylem olarak da çizilebilirdi.
  - Kulvarlı örnek (ekrandan, 00:30:00): Müşteri Hizmetleri "Yolcu listesini iste" → Yer Hizmetleri "Yolcu listesini oluştur" → "Yolcu listesini gönder" → `[yolcu listesi]` bilgisiyle Müşteri Hizmetleri "Yolcu listesini kabul et" → "Kesinleşmiş yolcu listesini veritabanına kaydet" → bitiş.
  - Karar elmasının üç ucu vardır. Zincirleme if / else if / else için ikinci bir elmas `[else if]` kolundan bağlanabilir (ekrandan, 00:40:00).
- Durum şemaları (00:42:46 – 00:54:57)
  - Temel örnek (ekrandan, 00:45:00): başlangıç → `«M» Uçağın alım emri verildi /` → Sipariş aşamasında → `«M» Uçak teslim edildi /` → Bakımda → `«M» Bakım tamamlandı /` → Kullanıma hazır → `«M» Arıza bulundu /` → Bakımda; Bakımda → `«M» Uçak emekli edildi /` → bitiş.
  - Genişletilmiş örnek (ekrandan, 00:50:00): Kullanıma hazır durumunda `«M» Uçuş ata / «M» Uçuş yap /` kendine dönen oktadır. `«M» Bakım isteği geldi` ile "Bakım sırası beklemede" durumuna geçilir. Bu durumun içinde `«M» Uçuş yap [atanmış uçuş varsa] /` yazılıdır. `«M» Uçuş yap [atanmış uçuş kalmamışsa] /` ile Bakımda durumuna geçilir.
  - "Uçuşta" diye bir durum eklenmemiştir, çünkü metin bunu gerektirmiyor. Uçuş yap olayı şemada üç ayrı yerde geçtiği için bir olayın etkisini izlemek zordur.
  - Komutlu gösterim: olaydan sonra `/` konup sahte kod, SQL komutu ya da saklı yordam adı yazılır. Alım emrinde veritabanında kayıt oluşturulup kayıt numarası kullanıcıdan alınır, teslimde teslim tarihi kullanıcıdan alınır, emeklilikte kayıt silinir. Kayıt silinmeyip durumu "emekli" yapılabileceği de söylendi. <!-- BELİRSİZ: komutlu durum şeması slaytı karelerde yok; komutların tam yazımı altyazıdan çıkarıldı. -->
- NextGenPOS etkinlik şeması (01:10:10 – 01:30:54)
  - Derste çizilen şema (ekrandan, 01:25:00): başlangıç → Kasiyer login → karar (`[else]` bitiş, `[başarılı]` devam) → müşteri kasaya geldi → Kasiyer yeni satış başlatır → Kasiyer ürün barkodu girer → karar: `[barkod geçersiz]` barkod girişine dönüş, `[barkod geçerli]` → Sistem bir satış kalemi maddesi oluşturur → "başka ürün var mı?" kararı: `[evet]` barkod girişine dönüş, `[hayır]` → Sistem toplam bedel ve KDV hesaplar → Ödeme tahsili.
  - Violet UML'de dirsekli ok çizilemediği için geri dönüş okunun bir resim düzenleyiciyle çizilmesi önerildi.
  - Ders notundaki şema (ekrandan, 01:30:00): Satış işlemi başlat → Barkod gir → "barkod geçerli mi?" `[hayır]` geri, `[evet]` → Satış kalemi oluştur → "alınacak mal kaldı mı?" `[evet]` geri, `[hayır]` → Toplamı bildir → Ödeme al → Makbuz ver → bitiş. Ürün iptali için bir bölge çizilip "Bkz. Ürün iptali senaryosu" notu düşülmüş, ayrı bir etkinlik şemasına gönderme yapılmıştır.
- NextGenPOS kasa durum şeması (01:31:41 – 01:46:15)
  - Kasiyerin durumu değil, kasanın durumu çizilir. Önce durumlar düşünülüp sonra geçişlerin eklenmesi önerildi.
  - Derste çizilen (ekrandan, 01:45:00): `«M» Güç açıldı /` → Boşta bekleme → `«M» Kasiyer login /` → Satış kaydetme (kendine `«M» Barkod oku /`) → `«M» Kasiyer ürün silme tuşuna bastı /` → Ürün silme → `«M» Barkod oku / DELETE ürün FROM satışKalemi` → Satış kaydetme → `«M» Kasiyer ödeme ister /` → Ödeme tahsili (kendine `«M» Tahsilat başarısız /`) → `«M» Tahsilat başarılı` → Fiş verme → etiketsiz geçişle Satış kaydetme.
  - Ders notundaki (ekrandan, 01:45:00): `«M» Güç açıldı /` → Boşta bekleme → `«M» Satış başlatıldı / [Kasiyer login olmuş ise]` → Satış kaydetme (kendine `«M» Barkod girildi /`) → `«M» Ürün iptal düğmesine basıldı` → Satıştan tek ürün silme → `«M» Barkod girildi /` → Satış kaydetme → `«M» Alınacak ürün kalmadı /` → Ödeme bekleme → `«M» Ödeme alındı /` → Makbuz verme → Boşta bekleme; Boşta bekleme → `«M» Kapatma düğmesine basıldı /` → bitiş.
  - Gün sonu durumu, senaryoda gün sonu raporu kullanım durumu olmadığı için eklenmedi.
- NextGenPOS tasarım sınıf şeması ve sıralama şemaları (02:00:32 – 02:42:52)
  - Alan modeli (ekrandan, 02:05:00) Violet'te yeniden çizilip tasarım modeline çevrildi. Kasa'ya `kasiyer : Kasiyer`, `satışlar : LinkedList<Satış>`, `aktifSatis : Satış`, `şube : Şube` alanları eklendi. Kasiyer ilişkisi 0..1 ve "Kasa.kasiyer null ise login olunmamıştır" notu (ekrandan, 02:25:00).
  - Satışlar dizi yerine bağlı listede tutulur, çünkü dizinin kapasitesini genişletmek zordur. Üzerinde çalışılan satış ayrı bir `aktifSatis` alanında tutulur, bitince listenin sonuna eklenir.
  - Şube, ürünleri anahtarı barkod (String), değeri Ürün olan bir `Hashmap<String, Ürün>` içinde tutar ve `ürünBul( barkod:String ) : Ürün` metodunu sunar.
  - `barkodGir( barkod : String, adet : int )`: aynı üründen birkaç tane alındığında kasiyerin adet girebilmesi için ikinci parametre eklendi.
  - Sıralama şeması 1 (ekrandan, 02:35:00): `yeniSatışBaşlat()` → `:Kasa` → `new` → `aktifSatış`; `barkodGir( barkod : String, adet : int )` → `:Kasa` → `ürünBul( barkod )` → `şube`, dönüş `ürün`; `[ürün!=null] yeniKalemOluştur( ürün , adet )` → `aktifSatış`.
  - Sıralama şeması 2 (ekrandan, 02:30:00): `toplamBedelHesapla()` → `:Kasa` → `toplamBedelHesapla()` → `aktifSatış` → `toplam += * altToplamHesapla()` → `:SatışKalemi` → `getFiyat()` → `:Ürün`, dönüş `fiyat`; SatışKalemi `adet * fiyat` döndürür; dönüşler `toplam` olarak geri çıkar.
  - Fiş basma da aynı sorumluluk dağılımıyla tasarlanır: SatışKalemi tek satırlık fiş metnini oluşturur, Satış bu satırları birleştirir, Kasa başlık bilgilerini ekleyip fişi basar.
  - Ders notundaki tasarım modeliyle (ekrandan, 02:40:00) karşılaştırmada: orada Vector kullanılmış (thread-safe), burada LinkedList; ürünSil için barkod alan ve barkod ile adet alan iki aşırı yüklenmiş (overloaded) metot olabilir; satıştaki "kalemAra" ve "ürünEksilt" işleri tek bir metotta toplanabilir; `miktarArttır`/`miktarAzalt` yerine tutarlılık kontrollü bir `setMiktar` da olabilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
