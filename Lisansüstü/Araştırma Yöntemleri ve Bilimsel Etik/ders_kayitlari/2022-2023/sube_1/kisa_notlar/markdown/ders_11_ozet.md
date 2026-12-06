# Ders 11 Çalışma Özeti

## Genel Konular

- Ders biçimi: öğrenci proje önerisi sunumları
  - Kayıt bir Zoom oturumudur. Hoca konu anlatmaz; gruplar dönem boyunca hazırladıkları TÜBİTAK tipi araştırma projesi önerilerini ekran paylaşarak sunar. Bu derste dört grup sunum yapar.
  - Sunumlar proje önerisinin bölümlerini izler: konunun önemi ve özgün değeri, literatür, yöntem, proje yönetimi (iş paketleri, iş-zaman çizelgesi, risk yönetimi), yaygın etki ve bütçe.
  - Hocanın sonda yaptığı değerlendirme, iyi bir akademik sunumun nasıl olması gerektiğine dair genel ilkeler içerir.
- Sunum 1: Türkçe sosyal medya gönderilerinden depresyon tespiti ve takip edilen profillerin etkisi
  - Depresyon; bireylerin nasıl hissettiğini, düşündüğünü ve davrandığını olumsuz etkileyen, yaygın ve ciddi ancak tedavi edilebilen bir hastalık olarak tanıtılır; slayta göre DSÖ verisiyle dünya nüfusunun %3,8'ini etkiler (ekrandan, 00:05:00).
  - Klinik tespit ölçek sorularıyla yapılır; literatürde yazılı ifadeler, konuşma kayıtları, EEG sinyalleri ve doğal dil işlemeyle sosyal medya gönderileri de kullanılır.
  - Grubun gördüğü boşluk: incelenen bir derleme çalışmasındaki 97 çalışmanın büyük çoğunluğu İngilizcedir, Türkçe sosyal medya gönderileri üzerine çalışma bulunamamıştır.
  - İkinci özgün değer "depresyon bulaşıcıdır" fikrine dayanır: kişinin takip ettiği hesapların depresifliği, kişinin kendi depresifliğini etkiliyor mu?
  - Literatür bulguları: BERT, NLP çalışmalarında başarılıdır; bağlamı ve sırayı korur; BERTurk medikal metin sınıflandırmada %93 F-skor almıştır; depresyon tespitinde derin öğrenme yöntemleri daha başarılıdır (ekrandan, 00:10:00).
  - Veri: Twitter API ile kendi veri setlerini toplamayı, etiketlemeyi ChatGPT ile yapmayı planlarlar.
  - Ön işleme: noktalama temizliği, küçük harfe çevirme, emojilerin bir sözlükle duygu bildiren kelimelere çevrilmesi.
  - Model: iki aşamalı mimari. Tweet seviyesi sınıflandırıcı BERT gömmeleriyle tweet'i depresif/değil diye sınıflandırır; profil seviyesi sınıflandırıcı bu çıktılardan ve profil özniteliklerinden kişiyi sınıflandırır (ekrandan, 00:15:00). Sınıflandırıcı olarak çok katmanlı algılayıcı (MLP) kullanılacaktır.
  - Değerlendirme: accuracy, precision, recall, F1. İş planı 9 ay, 5 iş paketi (ekrandan, 00:20:00).
- Sunum 2: 112 Acil Çağrı Merkezine gelen aramaların otomatik yönlendirilmesi
  - Sorun: çağrıların ilk operatör tarafından insan eliyle yönlendirilmesi; aynı anda çok çağrı, tekrar anlatma ve asılsız çağrılar (ekrandan, 00:30:00).
  - 112'nin işleyişi üç adımdır: çağrı alma, çağrı yönlendirme, sevk ve yönlendirme (ekrandan, 00:35:00).
  - Önerilen sistem üç işlev sunar: asılsız çağrı tespiti, çoklu dil desteği, afet tespiti (ekrandan, 00:45:00).
  - Yöntem: konuşmayı metne çevirme (çok dilli, Türkçe için ince ayar yapılacak bir model), konu sınıflandırma, adres tespiti için adlandırılmış varlık tanıma (NER), gürültü azaltma için spektral çıkarma tabanlı Kalman filtresi, FFT ile frekans bileşenleri.
  - Sahte çağrı filtresi: çok kısa aramalar ve anlamsız konuşmalar; gürültü temizliğinden sonra transkript çıkarılamayan çağrı sahte etiketlenir ama yine de bir operatöre aktarılır.
  - Çağrı analizi: konu tespiti, adres tespiti, büyük ölçekli olay tespiti (ekrandan, 00:50:00). Olay türüne göre komşu bölgelerdeki aynı konulu çağrılar birleştirilerek olayın boyutu kestirilir (deprem için ilçe, silahlı saldırı için mahalle ölçeği).
- Sunum 3: Olası İstanbul depreminde afet koordinasyonu
  - Amaç: dünyadaki geçmiş deprem verileriyle depremi tehlikeli/tehlikesiz diye sınıflandıran bir model kurmak ve İstanbul'daki riskli bölgeleri belirleyerek ilgili kurumlara karar desteği sağlamak.
  - Özgün değer slaytı: proje, derin öğrenme ve makine öğrenmesi teknikleriyle tahminleme modeli geliştirmeyi ve acil durum ekipleri arasındaki koordinasyonu hedefler (ekrandan, 00:55:00).
  - Veri: açık veri kaynakları ve kurum verileri; deprem kayıtlarının enlem-boylamı üzerinden jeolojik (toprak yapısı) bilgisinin eklenmesi.
  - Yöntem: literatürde SVM, evrişimsel ve hibrit sinir ağları kullanılmıştır; grup ikili sınıflandırma için lojistik regresyonu seçer; çıktılar Matplotlib ve Seaborn ile görselleştirilecektir.
  - Proje yönetimi: iş-zaman çizelgesi, iş paketleri, risk yönetim planı, araştırma olanakları (ekrandan, 01:00:00); 7 iş paketi, 18 ay.
  - Riskler: proje süresinin uzaması ve kaynak yetersizliği, düşük model performansı, mevsim farklılıkları.
- Sunum 4: Yapay zekâ ile özel sektörde liderlik araştırmasında nedensel ilişkilerin belirlenmesi
  - Özgün değer: bu konunun yapay zekâ yöntemleriyle ilk kez incelenecek olması (ekrandan, 01:10:00).
  - Yöntem beş adımdır: anketle veri toplama, verinin işlenmesi (R ve Python), açık uçlu cevaplar için NLP (BERT tabanlı bir dil modeli), Random Forest ile denetimli sınıflandırma, sonuçların yorumlanması.
  - Değerlendirme: en az %80 doğruluk hedefi; SPSS'te tek yönlü ANOVA ve anlamlı fark varsa post-hoc Tukey testi; %95 güven düzeyinde $p < 0{,}05$ ise fark anlamlı.
  - Proje yönetimi: 5 iş paketi, toplam 9 ay (ekrandan, 01:15:00); beş risk ve tedbirleri.
  - Yaygın etki: çalıştay çıktısı (12-18 ay), araştırmacı yetiştirme, toplumsal ve ekonomik etki (ekrandan, 01:20:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Sunuma başlarken konuşmacının kendini ve grup arkadaşlarını tanıtması
  - Hocaya göre sunanların çoğu kendini ya da ekibini düzgün tanıtmamıştır; sunum teknikleri dersinde anlatılan bu ilke uygulanmalıdır.
- Süre kullanımı ve konuşma süresinin ekip içinde dengeli paylaşılması
  - Sunumun süresi bellidir ve süre aşıldığında sunum kesilir. Dört kişilik bir ekipte kişi başı yaklaşık beş dakika, üç kişilik bir ekipte altı-yedi dakika beklenir; birinin dokuz-on dakika, diğerinin bir dakika konuşması makul değildir.
- Birbirinden alakasız, yoğun slaytlardan kaçınmak
  - Hoca, önceki derste "nasıl olmaz" örneği olarak gösterdiği sunuma benzeyen slaytları görmekten rahatsız olduğunu söyler.
- Teknik hazırlık
  - Bağlantı, kamera, mikrofon gibi olası sorunlar sunumdan önce, kullanılacak aynı düzenle denenip giderilmelidir; sunum sırasında bu tür aksaklıklar geçerli bir mazeret sayılmaz.
- Sunumun etkileşimli olması
  - Dinleyenlerin başka grupların sunumlarını dinleyip soru sorması, sunanların da soruya uydurma olmayan, ayakları yere basan cevaplar vermesi beklenir.

## Kısa Tekrar Notları

- Bir proje önerisi sunumu genelde şu sırayı izler: konunun önemi, özgün değer, literatür, yöntem, proje yönetimi (iş paketleri, iş-zaman çizelgesi, risk planı), yaygın etki, bütçe.
- Özgün değer, literatürdeki boşluğa dayanmalıdır (ör. Türkçe veri üzerinde çalışma yokluğu, yeni bir öznitelik önerisi).
- İş paketi tablosunda her paketin süresi, kimin yapacağı ve projenin başarısındaki payı (yüzde) yazılır; paylar toplamı %100'dür.
- Risk tablosunda her riskin karşısına bir B planı (tedbir) yazılır.
- Hipotez testi örneği: gruplar arası karşılaştırma için tek yönlü ANOVA, anlamlı fark çıkarsa hangi gruplar arasında olduğunu bulmak için post-hoc Tukey; $p < 0{,}05$ anlamlı.
- Sunumda: kendini ve ekibi tanıt, süreyi dengeli kullan, kameranı açık tut, teknik hazırlığı önceden yap, sorulara gerçekçi cevap ver.

## Detaylı Açıklamalar

- **Depresyon tespiti projesinin mimarisi.** Grubun mimari şemasında (ekrandan, 00:15:00) iki blok vardır. Birinci blok "Tweet Seviyesi Sınıflandırıcı"dır: takip edilen her bir kişinin tweetleri BERT modelinden geçirilip tweet gömmelerine (öznitelikler) çevrilir, bunlar "Tweet Depresyon Sınıflandırıcı"ya verilir ve çıktı "Tweet depresif / depresif değil" olur. İkinci blok "Profil Seviyesi Sınıflandırıcı"dır ve şu öznitelikleri birleştirir: attığı tweet sayısı, takip ettiği kişi sayısı, takipçi sayısı, kendi tweetlerindeki depresif tweet sayısı, kendi tweetlerinin depresiflik oranı, kendi tweetlerinin gömmeleri, takip ettiği kişilerin depresiflik oranı ve takip ettiği depresif kişi sayısı. Son iki öznitelik birinci bloğun çıktısından hesaplanır ve grubun özgün katkısıdır; ilk altısı literatürde de kullanılmaktadır. Bütün öznitelikler "Profil Depresyon Sınıflandırıcı"ya verilir ve çıktı "Kişi depresif / depresif değil" olur. Araştırma sorusu şöyle sınanacaktır: yalnız BERTurk öznitelikleriyle elde edilen sınıflandırma başarısı ile takip edilen profillere ait öznitelikler eklendiğinde elde edilen başarı karşılaştırılır; başarı artarsa takip edilen kişilerin depresifliğinin kişiyi etkilediği, artmazsa etkilemediği yorumu yapılacaktır.
- **BERT ve ince ayar.** BERT, 2018'de Google'ın duyurduğu, cümleyi iki yönden ele alan bir dil modelidir; böylece bir cümledeki ilk ve son kelime arasındaki bağlantıyı da yakalar. Model önce büyük bir derlemle önceden eğitilir (pre-training), sonra daha küçük bir veriyle farklı problemlere uyarlanır (fine-tuning). Grup Türkçe metin için BERTurk'ü kullanacaktır; sunuma göre BERTurk'ün eğitim derlemi yaklaşık 35 GB ve 4,5 milyara yakın token içerir.
- **Etiketleme maliyeti.** Grup, 2023 tarihli bir çalışmaya göre ChatGPT ile yapılan etiketlemenin Amazon Mechanical Turk'teki insan etiketlemesinden daha doğru ve yaklaşık 20 kat daha ucuz olduğunu aktarır. Risk planında, etiketlerin dengesiz dağılması durumunda yeni veri toplama ya da mevcut veriden dengeli seçim, etiketlemenin düzgün olmaması durumunda Mechanical Turk ile etiketleme, gömmelerin başarısız olması durumunda fastText ya da word2vec (CBOW) gibi farklı gömme modelleri, sınıflandırıcının başarısız olması durumunda başka bir sınıflandırıcı denenmesi yer alır.
- **Depresyon projesinin iş takvimi** (ekrandan, 00:20:00):

| İP | İş paketi | Başarıdaki payı | Aylar |
|---|---|---|---|
| 1 | Sosyal medya üzerinden veri toplanması | %10 | 1-3 |
| 2 | Verilerin ön işlemesi | %20 | 3-5 |
| 3 | Tweet seviyesinde sınıflandırma modeli eğitimi | %30 | 4-7 |
| 4 | Profil seviyesinde sınıflandırma modeli eğitimi | %30 | 5-8 |
| 5 | Bir web servisi geliştirilmesi | %10 | 9 |

- **112 projesinde sorunun büyüklüğü.** Sunuma göre ilk operatöre gelen çağrıların bölgeye göre %70-90'ı asılsızdır; sekiz ayda gelen yaklaşık 5 milyon çağrıdan yalnız 550 bini gerçektir, yani gerçek çağrılar yaklaşık %11'dir. Grup bunu, karşılaştırdığı bir Almanya çalışmasındaki %3-4 asılsız çağrı oranıyla kıyaslar. Asılsız çağrılar ilk operatör katmanını ve personel ihtiyacını büyütür; grup bu katmanı bankalardaki sesli asistanlara benzer bir sistemle otomatikleştirmeyi önerir.
- **112 projesinde büyük ölçekli olay tespiti.** Deprem ya da terör saldırısı gibi küçük bir alanda çok kişiyi etkileyen olaylarda kısa sürede çok sayıda arama gelecektir. Çağrılar konuya ve adrese göre etiketlenir; olayın türüne göre bir adım büyüklüğü seçilir. Deprem için ölçek ilçedir: bir ilçeden ve komşu ilçelerden deprem konulu çağrılar geliyorsa bunlar birleştirilerek olayın etki alanı büyütülür. Silahlı saldırı için ölçek mahalledir ve yalnız komşu mahallelerden gelen çağrılar birleştirilir; farklı ilçelerden gelen aynı konulu çağrılar birbirine bağlanmaz.
- **Liderlik projesinde istatistiksel değerlendirme.** Model sonuçları SPSS'te gruplar arası karşılaştırmayla yorumlanacaktır: önce tek yönlü ANOVA, anlamlı fark varsa hangi gruplar arasında olduğunu bulmak için post-hoc Tukey testi. Testler %95 güven düzeyinde yapılır; $p$ değeri $0{,}05$'ten küçükse fark anlamlı kabul edilir. Modelin doğruluğu için %80 alt sınır belirlenmiştir.
- **Liderlik projesinin iş-zaman çizelgesi** (ekrandan, 01:15:00): bütün paketleri bursiyerler yürütecektir. İlk üç paket (örneklem grubunun belirlenmesi, verilerin alınması, bilgisayar programlarının kurulumu) toplam 5 ay, NLP ve makine öğrenimi uygulaması 2 ay, modelleme 2 aydır. Başarı ölçütleri sırasıyla %20, %15, %15, %30 ve %20'dir; en büyük pay NLP ve makine öğrenimi paketindedir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
