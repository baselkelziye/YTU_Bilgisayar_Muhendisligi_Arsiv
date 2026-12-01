# Ders 13 Çalışma Özeti

## Genel Konular

- Dönem projesi sunumlarının genel yapısı
  - Bu derste öğrenci grupları dönem projelerini rapor ya da slayt üzerinden sundu. Hoca her sunumda analiz ve tasarım diyagramlarının seçilen yaklaşıma (yapısal ya da nesneye yönelik) uygun olup olmadığını sorguladı.
  - Sunulan örnek sistemler: araç çağırma (taksi) uygulaması, vatandaş bilgi sistemi, bulut tabanlı oyun abonelik sistemi, futbol kulübü ve akademisi yönetim sistemi, polis merkezi kayıt sistemi, çevrim içi yemek siparişi sistemi, insan kaynakları yönetim sistemi.
  - Raporların ortak bölümleri: proje ekip yapısı ve organizasyon şeması, müşteri ile toplantı raporları, fizibilite raporları, Gantt ve PERT diyagramları, sistem analizi, sistem tasarımı, gerçekleştirme (fiziksel veri tabanı ve kodlama), test ve müşteri değerlendirmesi.
- Yaklaşıma göre diyagram seçimi
  - Yapısal yaklaşım: analizde veri akış diyagramları (taslak, birinci düzey, ikinci düzey), tasarımda yapı diyagramı ve veri tabanı tasarımı (ER diyagramı).
  - Nesneye yönelik yaklaşım: analizde kullanım senaryosu (use case) diyagramı, tasarımda ardışıl (sequence) diyagram ve sınıf diyagramı; analizde kavramsal sınıf diyagramı da çizilebilir.
  - Hoca: "Ya veri akış diyagramı ya use case diyagramı olacak." Yalnız sınıf ve ardışıl diyagram çizen bir grup tasarımı göstermiş ama analizi göstermemişti.
- Veri akış diyagramı düzeyleri
  - Taslak (bağlam) diyagramı: tek bir sistem kutusu ve onunla veri alışverişi yapan dış kaynaklar.
  - Birinci düzey: bütün sistemin süreçleri, veri depoları ve dış varlıklarla birlikte görüldüğü düzey.
  - İkinci düzey: birinci düzeydeki her sürecin daha fazla ayrıntısı. Birinci ve ikinci düzeyi karıştıran bir diyagram hoca tarafından eleştirildi.
- Yapı diyagramı
  - Modüllerin çalışma sırasını ve aralarındaki veri ve kontrol akışını gösterir. Program her zaman düz akmaz; dallanmalar olur ve bunlar soldan sağa doğru gösterilir.
  - Hoca bir grubun yapı diyagramında döngü olup olmadığını sordu; başka bir grubun diyagramını "normal yapı diyagramından uzak" buldu.
- Fizibilite
  - Teknik (yazılım, donanım, iletişim), ekonomik, zaman, sosyal, yasal ve yönetim fizibilitesi sunuldu.
  - Ekonomik fizibilite yalnız gider değildir: maliyete karşılık fayda (gelir) da düşünülmelidir. Gelir beklemeyen bir kamu sisteminde fayda, örneğin halkın güvenliğidir.
  - Başa baş noktası analizi ve alternatif sistemleri karşılaştıran fizibilite matrisi hoca tarafından olumlu karşılandı.
- Proje yönetimi
  - Gantt diyagramı (MS Project ile), PERT diyagramı, kilometre taşları (milestone), kaynak atamaları.
  - Kilometre taşı: sürecin önemli dönüm noktası; orada durup "buraya kadar nasıl geldim, bundan sonra ne yapacağım" diye bakılır (ör. analiz bitti, tasarıma nasıl başlanacak).
- Gereksinim toplama ve müşteri değerlendirmesi
  - Hoca grupların bilgiyi gerçek kişilerle görüşerek mi aldığını, var olan benzer sistemleri inceleyip incelemediğini ve kendi sistemlerinin farkının ne olduğunu sordu.
  - Müşteri değerlendirmesi, projeyi müşteri konumundaki kişinin sonucu nasıl gördüğüdür; geliştiricinin kendi değerlendirmesi değildir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Analiz ve tasarım diyagramlarının yaklaşıma göre seçimi
  - Hoca final sınavı için şunları çalışmayı söyledi: yapısal yaklaşımda analiz ve tasarım için hangi diyagramlar, nesneye yönelik yaklaşımda analiz ve tasarım için hangi diyagramlar çizilir.
  - Diyagramlar ekip içinde ortak anlaşma dilidir; "şekil olsun diye" değil, anlamlı çizilmelidir.
- Use case ile veri akış diyagramı birlikte gerekmez
  - Yapısal yaklaşımda veri akış diyagramı varsa use case çizilmez. Use case çizildiyse nesneye yönelik çalışmak daha uygundur.
  - Sınıf ve ardışıl diyagram tasarımı gösterir; analiz için ayrıca use case (ya da yapısalda veri akış diyagramı) gerekir.
- Ekonomik fizibilitede fayda
  - Yalnız giderleri hesaplamak eksiktir; "maliyet var ama fayda ne?" sorusu cevaplanmalıdır.
- Kilometre taşının anlamı
  - Kilometre taşı "kilit işlem" ya da "yapılmadan ilerlenemeyen iş" değildir; sürecin dönüm noktasıdır.

## Kısa Tekrar Notları

- Yapısal: analizde VAD (taslak, 1. düzey, 2. düzey); tasarımda yapı diyagramı ve ER diyagramı.
- Nesneye yönelik: analizde use case (ve kavramsal sınıf diyagramı); tasarımda ardışıl diyagram ve sınıf diyagramı.
- VAD ile use case aynı projede birlikte çizilmez.
- Taslak VAD: tek sistem + dış kaynaklar. 1. düzey: bütün sistem. 2. düzey: her sürecin ayrıntısı.
- Yapı diyagramında dallanmalar soldan sağa gösterilir.
- Ekonomik fizibilite = maliyet + fayda (gelir ya da toplumsal fayda); başa baş noktası.
- Fizibilite matrisi alternatif sistemleri fizibilite türlerine göre karşılaştırır.
- Kilometre taşı: sürecin dönüm noktası, geriye bakılan yer.
- Müşteri değerlendirmesi müşterinin gözünden yapılır.

## Detaylı Açıklamalar

- **Yaklaşım ile diyagram uyumu.** Hoca her gruba önce yazılımı hangi yaklaşımla hazırladığını sordu. Bir grup nesneye yönelik çalışmış, iki sınıflı bir sınıf diyagramı ve bir ardışıl diyagram hazırlamış ama use case ve veri akış diyagramı çizmemişti. Hoca bunların tasarımı gösterdiğini, analizin görülemediğini söyledi. Başka bir grup yapısal yaklaşımla kodlamış olmasına rağmen use case de çizmişti; hoca bu durumda yalnız veri akış diyagramları, yapı diyagramı ve veri tabanı tasarımının verilmesi gerektiğini, use case çiziliyorsa nesneye yönelik yaklaşımın daha uygun olduğunu belirtti. Nesneye yönelik bir grubun use case, kavramsal sınıf diyagramı, sınıf diyagramı ve ardışıl diyagramlardan oluşan seti ise doğru kabul edildi.
- **Ardışıl diyagram örneği (ekrandan, 00:10:00).** Taksi uygulamasında aktör "Book Taxi" düğmesine basar, `:TaxiAppGUI` nesnesi `bookTaxi()` ve koordinat girdisiyle `findBestMatch(x, y)` çağırır, `:Taxi` nesnesine `isAvailable()` sorar, uygunluk durumu döner, en iyi eşleşme "unavailable" yapılır ve aktöre onay mesajı ile ücret döner. Ardından `calculateFare()`, bahşiş girdisi ve `calculateDistance()` ile toplam tutar hesaplanıp aktöre gösterilir.
- **Birinci düzey VAD örneği (ekrandan, 00:20:00).** Vatandaş bilgi sisteminde dış varlık Vatandaş; süreçler 1.0 Üye Girişi, 2.0 Modül Görüntüleme, 3.0 Vergi Ödeme, 4.0 Tecil Bozma, 5.0 İkamet Değişme, 6.0 Eğitim Belgesi Sorgulama; veri depoları D1 Vatandaşlar, D2 Vergiler, D3 Askerlik Durumu, D4 İkametgah, D5 Eğitim Durumu. Örneğin Vatandaş TC kimlik numarasını 1.0'a gönderir, 1.0 D1'e bakar ve Vatandaş'a üye girişi onayı döner. Hoca birinci ve ikinci düzey farkını sordu: birinci düzeyde bütün sistem görülür, her sürecin ayrıntısı ikinci düzeydedir. Hoca ayrıca vergi ödemesi gibi işlemleri takip edecek bir görevli ya da yönetici aktörünün eksik olduğunu belirtti.
- **Yapı diyagramı örneği (ekrandan, 00:35:00).** Oyun abonelik sisteminde ana modülün altında Giriş Ekranı ve Ana Pencere vardır. Giriş Ekranı altında Kayıt Olma Penceresi ve Kullanıcı Kaydı Veritabanı; Ana Pencere altında Oyun Seçme Penceresi (Oyunlar Listesi Veritabanı) ve Arkadaş Ekleme Penceresi (Arkadaş Listesi Veritabanı) bulunur. Oklar üzerinde veri (kullanıcı bilgileri, oyun bilgisi, arkadaş bilgisi) ve kontrol (doğrulama, onay, kayıt onayı, ekleme onayı) akışları gösterilir.
- **Kavramsal sınıf diyagramı (ekrandan, 00:50:00).** Futbol akademisi sisteminde Coach, Player, Takim, Trainer, Medic ve Manager sınıfları vardır. Takım ile oyuncu arasında 1'e çok, takım ile antrenör ve sağlıkçı arasında 1'e çok ilişki; Coach takıma oyuncu ekleyip çıkarır ve oyuncunun pozisyonunu belirler; Manager koç ve sağlıkçı atar, sözleşme uzatır ve giderleri görüntüler. Kavramsal sınıf diyagramı iç tasarım ayrıntısı olmadan sınıfları, niteliklerini ve sınıflar arası bağlantıları gösterir.
- **Fizibilite değerlendirme tablosu (ekrandan, 01:05:00).** Bir grup fizibilite türlerine puan verdi: teknik 8, ekonomik 7, zaman 4, sosyal 6, yönetim 3, yasal 5; ayrıca gereksinim analizi 40, sistem tasarımı 30. Aynı grubun maliyet hesabı: aylık yaklaşık 20 dolar bulut ve 25 dolar veri tabanı, yaklaşık 10.000 dolar geliştirme; iki yıllık toplam $10000 + 24 \times 45 = 11080$ dolar. Hoca gelir ya da fayda kısmının eksik olduğunu belirtti.
- **Kilometre taşı benzetmesi.** Hoca kilometre taşını hayattaki dönüm noktalarıyla anlattı: liseye giriş, üniversiteye başlama, mezuniyet. Her birinde "buraya kadar ne yaptık, bundan sonra ne yapacağız" diye bakılır. Sistem geliştirmede de analiz bitince durulur, iyi bir yerde olunup olunmadığına bakılır ve tasarıma nasıl başlanacağı planlanır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
