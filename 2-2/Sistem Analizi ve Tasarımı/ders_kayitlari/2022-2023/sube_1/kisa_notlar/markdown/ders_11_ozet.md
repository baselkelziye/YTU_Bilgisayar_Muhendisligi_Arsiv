# Ders 11 Çalışma Özeti

## Genel Konular

- Bilgi sistemi geliştirme sürecinin son aşamaları
  - Süreç adım adım ilerler: problemin belirlenmesi, fizibilite analizi, sistem analizi, sistem tasarımı (veri yapısı ve veri tabanı tasarımı dahil), gerçekleştirme (kodlama ve veri tabanının hazırlanması), test ve sistemin kullanıma hazırlanması. Doğrudan programlamayla başlanmaz.
  - Kodlama ve test süreci (ekrandan, 00:10:00 ve 00:15:00): Sistem Gereksinimleri kabul edilince Kodlama yapılır ve Programlar ortaya çıkar. Kod Denetim'den geçer; uygun değilse Revizyon ile kodlamaya geri dönülür, kabul edilirse Test aşamasına geçilir. Test üç parçadır (Modüller, Genel, Onaylama) ve Test Planı ve İşlemleri belgesini üretir. Test de kabul edilince Sistem Kullanıma Hazır olur.
- Programlama dilinin seçimi ve kodlama
  - Dil seçiminde ölçütler: genel uygulama alanı, algoritmanın karmaşıklığı, veri yapısı, yazılımın kullanılacağı ortam, uygulama koşulları, personelin bilgi düzeyi.
  - Bir dil uygulamaya daha uygun olsa bile ekip o dili bilmiyor ve iş hızlı bitmeliyse ekibin bildiği başka bir dil seçilebilir. Büyük projelerde farklı bölümler farklı dillerle yazılabilir.
  - Yapısal kodlama: kolay okunan, karmaşık dallanmaları olmayan kod. Açıklama satırları (kodu sonra bakım yapacak kişiler için), dilin yazım düzenine uyma, anlamlı isimlendirme okunabilirliği artırır.
- Kaliteli yazılımın özellikleri (ekrandan, 00:20:00 ve 00:50:00)
  - Doğruluk: spesifikasyonlara uygunluk ve müşteri isteklerini karşılama derecesi.
  - Güvenirlik: tasarlanan işlevleri istenilen duyarlıkta yerine getirme olanağı.
  - Verimlilik: programın işlevlerini yerine getirmek için kullandığı bilgi işlem kaynaklarının miktarı.
  - Güvenlik: yetkisiz kişilerin yazılıma müdahalesini ya da veri girişini önleme olanağı.
  - Kullanışlılık: öğrenme, işletme, girdi hazırlama ve çıktı yorumlamada kolaylık derecesi.
  - Hata bulma kolaylığı: hatanın yerini bulma ve düzeltme kolaylığı.
  - Esneklik: yazılımda değişiklik yapma kolaylığı.
  - Sınama kolaylığı: yazılımın doğruluğunun sınanmasındaki kolaylık.
  - Taşınabilirlik: programın farklı donanımlarda ve yazılım sistemi ortamlarında kullanılma olanağı.
  - Tekrar kullanılabilirlik: yazılımın tamamının ya da bir bölümünün farklı bir uygulamada kullanılma olanağı.
  - Bağlanabilirlik (interoperability, birlikte çalışabilirlik): bir sistemin başka sisteme bağlanma ve onunla veri alışverişi yapma olanağı.
- Kalitenin güvence altına alınması
  - Doğrudan programlamayla başlanmaz; gereksinim analizine, tasarıma ve teste önem verilir.
  - Süreç ilerledikçe hata bulma ve giderme maliyeti artar, hatayı bulma olasılığı düşer. Bu yüzden her aşama sonunda (gereksinim analizi, tasarım, kodlama) gözden geçirme yapılır; plan kilometre taşlarına göre kurulur.
- Test basamakları
  - Test basamakları geliştirme süreciyle paralel ilerler: birim testi, bütünlük (bütünleme) testi, sistem testi, onay testi (kullanıcı kabul testi).
  - Birim testi: derleyicinin bulduğu söz dizimi hataları düzeltildikten sonra her modülde algoritma hataları, kod hataları ve program akış yollarındaki hatalar aranır.
  - Bütünlük testi (ekrandan, 00:25:00): modüller birbirine ya da bir donanım öğesine bağlıdır; bağlantı yazılım arabirimi (software interface) ile sağlanır. Birleştirmede veri kaybı, modüllerin birbirini ters etkilemesi, alt fonksiyonların birleşince beklenen ana fonksiyonu vermemesi, göze alınan hata toleranslarının büyümesi ve genel veri yapılarının sorun çıkarması görülebilir. İki biçimi vardır: bütün olarak sınama ve artırmalı sınama (aşağıdan yukarı ya da yukarıdan aşağı).
  - Onay testi: bütünleştirilmiş yazılımın kullanıcı belgelerine göre doğru çalışıp çalışmadığı; işletim sistemi ve veri tabanı çevresiyle uyumu.
  - Sistem testleri: güvenlik testi (dış ortamdaki zararlara karşı koruma), dayanıklılık testi (hacim bakımından ya da anormal yüklenmede dayanıklılık), performans testi (cevap süresi).
- Saydam kutu ve kara kutu testi
  - Saydam kutu (white box): iç yapı test edilir; bir modüldeki bütün bağımsız yolların en az bir kez çalışması garanti edilir. Bütün mantıksal kararların "doğru" ve "yanlış" durumları denenir, döngülerin işlerliği sağlanır, iç veri yapılarının geçerliliği güvence altına alınır (ekrandan, 00:30:00).
  - Temel yollar testi: işlemsel tasarımın mantıksal karmaşıklığı ölçülür, buna göre temel yollar grubu oluşturulur; test programları her deyimi en az bir kez çalıştırır. Döngü testi: başlama, indeksleme ve artırma, sınırlama hataları aranır; döngüler basit, iç içe yuvalanmış, birbirine bağlı ve yapısal olmayan olmak üzere dört biçimdedir (ekrandan, 00:30:00).
  - Kara kutu (black box): iç yapı ve kod görülmeden, yalnız işlevi ve kabul ettiği veri aralıkları bilinerek test edilir. Normal girdilerle birlikte anormal davranışa yol açabilecek girdiler de verilir, çıktılar değerlendirilir. Veri uzayı etkin test için bölünür; ara birim ve performans hataları ortaya çıkarılır.
- Hata ayıklama (debug)
  - Test yalnız hataları bulur; debug hataları giderir.
  - Belirti ile neden programın farklı yerlerinde olabilir; bir hata başka bir hatanın düzeltilmesi yüzünden ortaya çıkabilir. Belirti bir insan hatasından, zamanlama sorunundan ya da kesintili davranıştan kaynaklanabilir; gerçek zamanlı sistemlerde girdi koşullarını yinelemek güçtür (ekrandan, 00:35:00).
  - Neden doğrudan bulunamazsa tümdengelim (deduction), tümevarım (induction) ve geriye dönüş (backtracking) kullanılır. En çok kullanılan geriye dönüşte, hatanın görüldüğü yerden nedeni bulunana kadar kaynak programda geriye gidilir (ekrandan, 00:35:00).
- Kullanıma hazırlık
  - Üç iş: kullanıcıların eğitimi, eski sistemdeki dosyaların ve veri tabanının yeni sisteme dönüştürülmesi, geçiş yönteminin seçilmesi.
  - Eğitim gruplara ayrılır (ekrandan, 00:40:00): sistemle ilgilenecekler (işletim sistemi ve program modüllerinin yapısı), uç kullanıcılar (yapacakları işlemler, kullanacakları modüller ve menülere erişim), üst yönetimdekiler.
- Yeni sisteme geçiş yöntemleri
  - Doğrudan geçiş: belirlenen bir tarihte eski sistem tamamen bırakılır. Eğitim ve veri dönüşümünün çok iyi hazırlanması gerekir.
  - Paralel geçiş: eski ve yeni sistem belirli bir süre birlikte çalışır; her işlem iki sistemde de yapılır. Kuşku kalmaz ama kullanıcıları yorar ve zaman alır.
  - Dereceli geçiş: yeni sistem önce belli işlevleriyle kullanılmaya başlar, diğer işlevler zamanla aktarılır; yeni sistem tüm fonksiyonlarıyla çalışınca eski sistem kaldırılır (ekrandan, 01:00:00).
  - Prototip geçiş: sistemin bir prototipi küçük bir bölümde kullanıma alınır, sonuçlara göre düzenleme yapılır, sonra tamamen yeni sisteme geçilir (ekrandan, 01:00:00).
  - Dağıtılmış geçiş: kurumun her bölümünde aşamalı olarak tek tek geçilir; sistem belirli periyotlarla genel olarak değerlendirilir ve bakımı yapılır (ekrandan, 00:45:00).
- Tekrar: analiz ve tasarımda hangi diyagram
  - Yapısal yaklaşım: analizde veri akış diyagramı, tasarımda (mimari/genel tasarım) yapı diyagramı. Yapı diyagramı veri akış diyagramından dönüştürülerek çizilir.
  - Veri modeli: ER (varlık-ilişki) diyagramı; analizde kabaca, tasarımda ayrıntılı çizilir.
  - Nesneye yönelik yaklaşım: analizde kullanım senaryosu (use case) diyagramları ve belgeleri, veri modeli için kavramsal sınıf diyagramı; tasarımda ardışıl (sequence) diyagramlar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Test süreci sırası ve test tipleri
  - Bilinmesi gereken iki şey: test sürecinin sırası (birim, bütünlük, sistem, kullanıcı kabul testi) ve testlerin hangi tipte yapıldığı (iç yapının bilindiği saydam kutu, dışarıdan bakılan kara kutu).
- Hata maliyeti
  - Hata ne kadar geç bulunursa giderilmesi o kadar pahalıdır ve bulunma olasılığı o kadar düşüktür; her aşama bitiminde gözden geçirme yapılmalıdır.
- Kalite özelliklerinin kime göre önemli olduğu
  - Doğruluk, güvenirlik, verimlilik, güvenlik ve kullanışlılık uç kullanıcı için; hata bulma kolaylığı, esneklik ve sınama kolaylığı bakımı yapacak yazılımcılar için; taşınabilirlik, tekrar kullanılabilirlik ve bağlanabilirlik büyük kurumlarda sistemi işletenler ve bakımcılar için önemlidir.
- Diyagramların amacı
  - Diyagramları yalnız şekil olarak değil, ne anlattıkları, hangi süreçte (analiz mi tasarım mı) ve hangi yaklaşımda (yapısal mı nesneye yönelik mi) kullanıldıklarıyla birlikte öğrenmek gerekir.
- Dereceli ve dağıtılmış geçiş farkı
  - Dereceli geçişte yeni sisteme fonksiyonlar tek tek eklenir; dağıtılmış geçişte kurumun bölümleri tek tek yeni sisteme geçer.

## Kısa Tekrar Notları

- Kodlama öncesi: problem belirleme, fizibilite, analiz, tasarım. Sonrası: denetim, test, kullanıma hazırlık.
- Dil seçimi: uygulama alanı, algoritma karmaşıklığı, veri yapısı, ortam, koşullar, personel bilgisi.
- 11 kalite özelliği: doğruluk, güvenirlik, verimlilik, güvenlik, kullanışlılık, hata bulma kolaylığı, esneklik, sınama kolaylığı, taşınabilirlik, tekrar kullanılabilirlik, bağlanabilirlik.
- Test sırası: birim, bütünlük, sistem (güvenlik, dayanıklılık, performans), onay/kabul.
- Saydam kutu: iç yapı, temel yollar testi, döngü testi. Kara kutu: girdi-çıktı davranışı, anormal girdiler.
- Test hatayı bulur, debug giderir; geriye dönüş en çok kullanılan yöntemdir.
- Kullanıma hazırlık: eğitim, veri dönüşümü, geçiş yöntemi.
- Geçiş yöntemleri: doğrudan, paralel, dereceli, prototip, dağıtılmış.
- Yapısal: analizde DFD, tasarımda yapı diyagramı. Veri: ER. Nesneye yönelik: analizde use case ve kavramsal sınıf, tasarımda ardışıl diyagram.

## Detaylı Açıklamalar

- Kodlama, analiz ve tasarımdan sonra gelir ve ortaya programlar çıkar. Yazılan kod bir denetimden geçer: uygun görülmezse revizyonla kodlamaya dönülür, uygun görülürse test edilir. Test modüller, genel (bütünlük) ve onaylama düzeylerinde yapılır ve sonucunda test planı ve işlemleri belgelenir. Testi geçen sistem kullanıma hazır hale gelir; bunun için kullanıcılar eğitilir, eski veriler dönüştürülür ve bir geçiş yöntemi seçilir.
- Kalite özelliklerini kullanıcı gözüyle düşünmek kolaydır: satın alınan bir oyunun hatasız (doğru) çalışması, mühendislik hesaplama programının belli bir hassasiyetle (güvenilir) sonuç vermesi, kısa cevap süresi ve az bellek kullanımı (verimlilik), başkalarının sızamaması (güvenlik), girdi hazırlamanın ve raporları yorumlamanın kolay olması (kullanışlılık) beklenir. Hata bulma kolaylığı, esneklik ve sınama kolaylığı ise bakım yapacak geliştiriciler içindir. Kurum içinde başka (ör. ERP) yazılımlarla veri alışverişi yapabilmek bağlanabilirliktir. Bu kalite faktörleri ileride yazılım mühendisliği dersinde McCall modeliyle ayrıntılı görülecektir; faktörlerin ölçümüne ilişkin formül bu derste işlenmedi.
- Saydam kutu testinde test verisi, algoritmanın bütün akış yollarından en az bir kez geçilecek şekilde hazırlanır; döngülerin başlangıç ve bitiş noktaları ve birbirine bağlı döngüler ayrıca denenir. Kara kutu testinde sistem bir kutu gibi düşünülür: yalnız ne iş yaptığı ve hangi veri aralıklarında girdi aldığı bilinir; dışarıdan giriş sınama verisi verilir, anormal davranışa yol açabilecek veriler de denenir ve hangi girdiye hangi çıktının alındığı değerlendirilir.
- Geçiş yöntemleri arasındaki seçim risk ve iş yükü dengesidir. Doğrudan geçişte bir T gününde eski sistem bırakıldığı için hazırlık kusursuz olmalıdır. Paralel geçiş en güvenli ama en yorucu olandır, çünkü her işlem iki kez yapılır. Dereceli geçişte örneğin bir öğrenci bilgi sistemi önce yalnız öğrenci kaydı ve not girişi gibi temel işlevlerle başlar, sonra belge üretimi gibi işlevler eklenir. Prototip geçişte prototip bir bölümde eski sistemle birlikte çalışır, deneyimden sonra yeni sisteme geçilir. Dağıtılmış geçişte kurumun bölümleri sırayla geçer.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
