# Ders 1 Çalışma Özeti

## Genel Konular

- Gereksinim analizinin yeri ve iki aşaması
  - Bilgi sistemi geliştirme sürecinde ön inceleme ve fizibiliteden sonra gelen fazdır. "Problem nedir, nasıl çözülebilir, oluşturulacak sistem nasıl çalışacak?" sorularına cevap aranır.
  - Birinci aşama iş analizidir (business requirements): problemin ne olduğu, hangi işlevlerin, senaryoların ve rollerin gerektiği ortaya çıkarılır. En yaygın modelleme yöntemi kullanım senaryosu (use case) modellemesidir.
  - İkinci aşama işlevsel çözümlemedir (functional specification): iş tarafının dili ve ihtiyaçları teknik tarafa tercüme edilir, çözüm önerisi taslağı oluşturulur ve en uygun çözüm değerlendirilir.
- Gereksinim analizinin çıktıları
  - Kullanıcının sistemdeki bütün ihtiyaçları (gereksinimler).
  - Varsa mevcut sistemin analizi.
  - Çözüm önerisi taslağı ve en uygun çözümün değerlendirmesi.
  - Yeni sisteme gerek yoksa mevcut sistemin birkaç değişiklikle nasıl iyileştirileceğine dair öneriler.
- Gereksinim analizine başlarken yapılacaklar (ekrandan, 00:10:00)
  - Fizibilite raporları gözden geçirilmeli; tüm teknik terimler incelenmeli; ayrıntılı inceleme planı yapılmalı.
  - Proje grubunun görev dağılımı yapılmalı (Gantt): gereksinimler netleşince iş kırılım yapısı değişebilir, Gantt diyagramı güncellenir.
  - Denetleme mekanizması kurulmalı: üretilen çıktının doğruluğu geri beslemeyle denetlenir.
- Mevcut sistemin analizi
  - Sistemin nasıl çalıştığı ve bunun neye mal olduğu anlaşılır.
  - Sorulacaklar: bilgi kaynakları; kullanılan donanım ve yazılım; işlemlerde kullanılan bilgiler ve hacimleri; sistemin içi ve dışıyla bilgi etkileşimleri; iş döngüleri ve süreleri (örnek: öğrenci bilgi sisteminde güz, bahar, yaz dönemleri); arşivleme araçları; üretilen raporlar ve formatları; sistemin tarafları (personel); mevcut maliyetler.
- Sistem analizi yöntemleri (ekrandan, 00:15:00)
  - Gereksinimler önceden müşteri ile saptanmışsa akış diyagramları gösterimi: bilişim alanı, işlevler, ara birimler ve kabul kriterleri belirlenip diyagramlarla gösterilir.
  - Gereksinimler önceden saptanmamışsa prototip oluşturulur: prototip üzerinden müşteri ile tartışılarak gereksinimler kararlaştırılır, prototip güncellenerek büyütülür.
- Yazılım gereksinimleri spesifikasyonu (SRS) ve tanımlama aşaması
  - Analist ve müşterinin birlikte çalışarak bütün gereksinimleri ortaya koyduğu temel belgedir.
  - Sistem geliştirme planı (Gantt) bu belgeyle birlikte gözden geçirilir. Analiz ve planlama iç içe yürütüldüğü ve sistemin işlevleri tanımlandığı için bu aşamaya "tanımlama aşaması" denir.
  - Akış: fizibilite planı idari incelemeden geçer (revize ya da kabul); gereksinimler biliniyorsa iş akışlarıyla, bilinmiyorsa prototip modelle SRS beslenir; gereksinimler teknik incelemeden geçer; SRS yazılım planı ile karşılaştırılır; uyuşursa tasarıma geçilir, uyuşmazsa ilgili kısım revize edilir. <!-- BELİRSİZ: kitaptaki akış diyagramının karesi yok, akış altyazıdan kuruldu -->
- İdari incelemede önemli noktalar (ekrandan, 00:20:00)
  - İhtiyaçların işletme stratejileriyle uyumu; kararlarda bilgi/deneyim ve öngörünün birlikte kullanımı; çekişen gereksinimlerden hangisinin daha çok fayda sağladığı; somut mali fayda; organizasyonda (-/+) değişiklik olasılığı; hızlı/ayrıntılı raporlama; bilgi akışı/güncellemenin planlı olması; yeni çözümün mevcuttan somut biçimde iyi/hızlı olması; teknolojinin bilgi hacmiyle uyumu; kullanıcı etkileşimi ve veri organizasyonunun düzgünlüğü.
- Kullanım senaryosu modellemesi
  - Sistem kapalı kutu kabul edilir; kullanıcının bakış açısından sistemin fonksiyonel çözümlemesi tanımlanır.
  - Çıktısı: genelde bir kullanım senaryosu diyagramı ve diyagramdaki her senaryo (elips) için bir kullanım senaryosu belgesi (form).
  - Temel bileşenler aktörler ve senaryolardır. Aktör insan, dış sistem, cihaz ya da fiziksel çevre etmeni olabilir.
  - Birincil aktör asıl faydayı sağlayan ve işlemleri başlatan kullanıcıdır; destek aktörü bilgi ve destek sağlar.
  - Semboller (ekrandan, 00:30:00): aktör (çöp adam), ilişki (çizgi), kullanım senaryosu (elips), sistem (dikdörtgen sınır).
- Kullanım senaryosu belgesinin bölümleri (ekrandan, 00:45:00)
  - Önsöz: birincil aktör; ilgililer ve beklentileri; ön koşullar; son koşullar.
  - Ana başarılı senaryo: koşul ve dallanma olmadan, etken cümlelerle adım adım.
  - Alternatif akış (2a, 2b, 2a1 gibi numaralanır), sıra dışı durumlar, özel istekler (hız, güvenlik gibi kalite kısıtları), teknolojik beklentiler (dil, platform).
- Senaryolar arası ilişkiler
  - Bağıntı (association): aktör ile senaryo arasındaki ilişki. Bir aktör en az bir senaryoyla ilişkilidir; bir senaryo birden fazla aktörle bağıntılı olabilir; yönlü ok birincil aktörü, yönsüz çizgi harici aktörü gösterir.
  - Genişletme (extend): belli bir koşulda temel senaryoya ek işlev katan, isteğe bağlı çalışan senaryo.
  - İçerme (include): ortak bir işin (giriş, sıra numarası alma, hesap güncelleme gibi) bir senaryo çalışırken mutlaka çalışması; alt program çağrısına benzer.
  - Özelleştirme / kalıtım (generalization): genel senaryodan özel senaryolar (ödeme → nakit, kart, çek ile ödeme) ya da soyut aktörden özel aktörler türetmek.
- Sözleşmeler (contracts)
  - Karmaşık işlemlerde, ön koşullar sağlandığında sistemin alacağı son durumu daha ayrıntılı açıklamak için yazılır; aktör-sistem etkileşiminin yanında sistem içi nesnelerdeki değişimi belirtir.
  - Önemli olan son koşullardır: nesne yaratma/yok etme, özellik güncelleme, bağlantı oluşturma/koparma. İşin nasıl yapılacağını göstermez, o tasarımın işidir.
- Bilgi toplama yöntemleri (ekrandan, 01:05:00)
  - Gözleme yaklaşımı: mevcut belge-form-dosya örneklemesi, iş ortamının gözlenmesi.
  - Kişisel görüşme yöntemi (toplantı, mülakat, ortak gereksinim planlaması): yapılandırılmış ve yapılandırılmamış görüşme.
  - Anket yöntemi: açık uçlu ve kapalı uçlu sorular.
- İş gereksinimleri dokümanı (BRD)
  - İş analizinin (gereksinim analizinin birinci aşamasının) çıktısıdır. İçeriği: özet, amaç ve hedef, ihtiyaç, kapsam (sınırlar), mali analiz, üst seviyede işlevsel gereksinimler, kaynak ihtiyaçları, Gantt güncellemesi, gerekiyorsa maliyet-fayda analizi güncellemesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Gereksinim analizinde "ne" sorusu cevaplanır
  - Analizde problemin ne olduğu ve hangi işlevlerin gerektiği yazılır; "şöyle çözerim" denmez. Nasıl yapılacağı tasarım aşamasının işidir. Bu ilke kullanım senaryolarında ve sözleşmelerde tekrar vurgulandı.
- Senaryo cümleleri etken olmalı
  - "Rapor hazırlanır", "bilgi girilir" gibi edilgen cümlelerde işi kimin yapacağı belli olmaz. Özne-nesne-yüklem içeren etken cümleler sorumluluğu açıkça gösterir.
- Aktör insan olmak zorunda değil
  - GPS cihazı, harita servisi gibi dış servisler ya da başka bir bilgi sistemi de aktördür. Örnekte tahmini varış süresi bir harita servisinden alınınca bu servis destek aktörü olarak diyagrama eklendi.
- Diyagramdaki her elips için bir senaryo belgesi yazılır
  - Belgenin en önemli kısmı ana başarılı senaryo ve ona bağlı alternatif akışlardır.
- Tek doğru model yoktur
  - Analiz modeli işin nasıl anlaşıldığına bağlıdır; aynı problemi çözen farklı kullanım senaryosu modelleri olabilir.
- Gereksinimler biliniyorsa akış diyagramı, bilinmiyorsa prototip.
- Anketlerde kimlik gizliliği
  - Birim, bölüm, unvan, cinsiyet, kıdem gibi sorular birleşince cevaplayanın kimliği fiilen ortaya çıkabilir; bu durumda düşünceler rahat aktarılamaz.

## Kısa Tekrar Notları

- Gereksinim analizi = iş analizi (BRD, use case) + işlevsel çözümleme (functional specification, SRS).
- Gereksinim analizinin temel çıktısı SRS belgesidir; plan ile birlikte gözden geçirildiği için bu aşamaya tanımlama aşaması denir.
- Başlarken: fizibilite raporları, teknik terimler, ayrıntılı inceleme planı, görev dağılımı (Gantt), denetleme mekanizması.
- Use case diyagramı sembolleri: aktör, çizgi/ok, elips, sistem sınırı dikdörtgeni.
- Birincil aktör işi başlatır ve asıl faydayı alır; destek aktörü bilgi sağlar. Yönlü ok birincil aktörü gösterir.
- Senaryo belgesi: önsöz (birincil aktör, ilgililer, ön koşul, son koşul), ana başarılı senaryo, alternatif akış, sıra dışı durumlar, özel istekler, teknolojik beklentiler.
- include = zorunlu ortak alt iş; extend = koşula bağlı, isteğe bağlı ek iş; generalization = soyut aktör/senaryodan özelleştirme.
- Sözleşme: karmaşık işlemlerde son koşulların ayrıntısı; nasıl yapılacağını söylemez.
- Bilgi toplama: gözleme, kişisel görüşme (yapılandırılmış/yapılandırılmamış), anket (açık/kapalı uçlu).
- Yapılandırılmış görüşme: kolay değerlendirilir, az zaman alır, kontrollü, doğruluğu ve güvenilirliği yüksek. Yapılandırılmamış görüşme: esnek, daha geniş ve derin bilgi verir ama daha çok zaman alır.
- Kapalı uçlu soru: hazırlaması zor, analizi kolay. Açık uçlu soru: hazırlaması kolay, analizi zor. Ankette ikisi dengeli kullanılmalı.
- Anket formu genelden özele, basitten zora dizilir; ani konu değişikliği yapılmaz.

## Detaylı Açıklamalar

- Gereksinim analizi fizibiliteden gelen yol haritası üzerine kurulur. Fizibilitede teknik, ekonomik, zaman, sosyal ve yasal açılardan değerlendirilen alternatifler burada gözden geçirilir. Analiz ilerledikçe bütün gereksinimler ortaya çıktığı için iş kırılım yapısı değişebilir; bu durumda Gantt diyagramı ve görev dağılımı güncellenir. Ayrıca yapılan işin doğruluğunu kanıtlamak için bir denetleme mekanizması kurulur. Mevcut bir sistem varsa önce onun durumu özetlenir; böylece yeni sistemin farkları açıkça görülür ya da yeni sistem yerine birkaç değişiklikle mevcut sistemin sürdürülmesine karar verilebilir.

- Sistem analizinde iki yol vardır. Müşteri gereksinimlerini baştan net verebiliyorsa bilişim alanı, işlevler, ara birimler (başka sistemlerle ve insanla etkileşim noktaları) ve kabul kriterleri belirlenip iş akışı diyagramlarıyla gösterilir. Gereksinimler belli değilse ve proje ilerledikçe ortaya çıkacaksa bir prototip oluşturulur, prototip müşteriyle tartışılarak güncellenir ve büyütülür. Her iki yolun çıktısı da yazılım gereksinimleri spesifikasyonunu (SRS) besler. Gereksinimler teknik incelemeden geçer, SRS tamamlanınca yazılım planıyla karşılaştırılır; uyum varsa gereksinimler bulunmuş ve tanımlanmış sayılır ve tasarıma geçilir.

- İdari (yönetim) inceleme, analizin işletme açısından yeterli olup olmadığını sorgular. Örneğin bir sistem işleri hızlandırıp verimi artırırken daha fazla personel gerektirebilir ya da personel ihtiyacını azaltabilir; bu artı ve eksiler değerlendirilir. Bilgi güncellemesinde yasal fizibiliteyle bağlantılı olarak, kişisel verilerin korunması kapsamında müşterinin verisinin silinmesini talep edebilmesi gibi durumların planlanıp planlanmadığına bakılır. Eksik görülen noktalar için revizyon istenir.

- Kullanım senaryosu modellemesinde terimler sinema ve tiyatrodan alınmıştır: senaryo bir olay akışıdır ve onu oynayacak aktörler gerekir. Derste gösterilen örnek diyagramda (ekrandan, 00:35:00) sistem sınırı içinde üç senaryo vardır: "Report location", "Find arrival times" ve "Report error". "GPS System" aktörü "Report location" senaryosuna, "Operator" aktörü ise "Find arrival times" ve "Report error" senaryolarına bağlıdır. Hoca bunu bir öğrenci servisi takip uygulaması olarak yorumladı: araçlardaki GPS sistemi periyodik olarak koordinatlarını gönderir; operatör araçların kampüse tahmini varış süresini (ETA) hesaplatır ve hataları raporlar. Varış süresi bir harita servisinin API'sinden (yol durumu ve kazaları da hesaba katan rota ve süre) alınacaksa bu servis "Find arrival times" senaryosuna destek aktörü olarak eklenir. Böylece birincil aktör operatör, destek aktörü harita servisi olur (ekrandan, 00:40:00).

- Kullanım senaryosu belgesi, diyagramdaki her elips için ayrı yazılan bir formdur. "Find arrival times" için hoca belgeyi şöyle kurdu: birincil aktör operatör; ilgili aktör harita servisi (verilen koordinatlar arasındaki mesafeyi dakika cinsinden sağlar); ön koşul olarak örneğin GPS sisteminin çalışıyor olması; son koşul olarak servis araçlarının güzergâha bağlı tahmini geliş sürelerinin hesaplanmış olması. Ardından ana başarılı senaryo numaralı etken cümlelerle yazılır. Alternatif akışlar dallanma olan adıma göre numaralanır (2a, 2b, 2a1). Sıra dışı durumlar hata anında yapılacakları, özel istekler kalite kısıtlarını (örneğin SHA-256 gibi bir güvenlik gereksinimi ya da raporun 10 milisaniyede üretilmesi), teknolojik beklentiler dil, platform ve kütüphane isteklerini içerir.

- İlişkiler: Bağıntı ilişkisinin örnek diyagramında (ekrandan, 00:50:00) "Hastane Bilgi Sistemi" sınırı içinde "Tahlil Ver" ve "Tahlil Sonucu Al" senaryoları vardır. Hasta iki senaryoya yönlü oklarla bağlıdır (birincil aktör), Laboratuvar yalnız "Tahlil Ver" senaryosuna yönsüz çizgiyle bağlıdır (destek/harici aktör). Analiz ilerledikçe hastaya kısa mesaj atılması "Tahlil Ver" senaryosunu genişleten, isteğe bağlı bir senaryo olarak; sonuçlar çıktığında istenirse e-postayla gönderilmesi "Tahlil Sonucu Al" senaryosunu genişleten koşullu bir senaryo olarak eklenir. Sıra numarası almak ise tahlil verirken mutlaka yapılması gereken ortak bir iş olduğundan "Tahlil Ver" senaryosuna include edilir. <!-- BELİRSİZ: extend/include örnek diyagramının karesi yok; senaryo adları altyazıdan alındı -->

- Kalıtım (genelleştirme) örneğinde (ekrandan, 00:55:00) "Hastane" sınırı içinde "Tahlil Sonucu Al", "Kayıt Ol" ve "Muayeneye Al" senaryoları vardır. Laborant "Tahlil Sonucu Al" senaryosuna, Doktor "Muayeneye Al" senaryosuna, Hasta "Kayıt Ol" senaryosuna bağlıdır. Doktor ve Hasta, içi boş üçgen uçlu oklarla Laborant'a bağlanmıştır; yani Laborant soyut (temel) aktördür. Bu yüzden doktor ve hasta da laborant kimliği üzerinden tahlil sonucu alabilir. Slayttaki not: sistem sınırı, sistemin adının yazıldığı ve önceki bileşenlerin tümünü kapsayan bir dörtgendir.

- Banka örneğinde üç aktör ve altı senaryo vardır. Banka çalışanı yalnız hesap açma senaryosuyla, müşteri hesap açma, para yatırma ve para çekme senaryolarıyla ilişkilidir. Yabancı uyruklu müşteri, müşteriden kalıtım aldığı için bu senaryoları da işletebilir ve ek olarak döviz çevirme senaryosuna sahiptir. Para yatırma, belli bir tutarın üstünde ya da belli bir yaşın üstündeki müşteriler için "bonus hesapla" senaryosuyla genişletilir; para yatırma ve para çekme ise hesaptaki tutarın güncellenmesi senaryosunu içerir (include). <!-- BELİRSİZ: banka diyagramının karesi yok; aktör ve senaryo adları ile koşul değerleri (altyazıda "10 bin doların üzeri veya yaş 55 üzeri") doğrulanamadı -->

- Sözleşme örneğinde "çalışan çıkartma" işlemi ele alındı. İşlem bir çalışan parametresi alır ve "bölüm kapama" senaryosuyla ilgilidir; ön koşul bölüm kapama senaryosunun çalışmış olmasıdır. Bölüm kapatılırken çalışanlar uygun bölümlere dağıtılır; başka bölüme atanamayan çalışan kalırsa son koşullar şunlardır: bütün çalışanların tazminatı hesaplanmış olmalı ve uygun bölüme atanamayanların iş yeriyle bağlantısı kesilmelidir. Sözleşme işin nasıl yapılacağını değil, işlem sonunda sistemin hangi durumda olacağını söyler. Hoca bunun küçük projelerde çoğunlukla gerekmeyeceğini, senaryoların yetmediği büyük projelerde kullanılacağını belirtti. <!-- BELİRSİZ: sözleşme örneği slaytının karesi yok -->

- Kişisel görüşmede analist randevu alarak hazırlıklı gider, amacı ve konuları belirten bir açılış konuşması yapar, görüşme boyunca not alır, hitap ve duruşa dikkat eder. Görüşme sonunda başlıca noktalar, sonra konuşulacaklar, hiç konuşulmayanlar ve sonraki görüşme planı belirlenir. Yapılandırılmış görüşmede amaçlar saptanmış, kimle görüşüleceği, zamanı ve yeri belli, taraflara amaç, süre ve gerekli dokümanlar bildirilmiş, sorular belirlenmiştir; görüşmeden sonra en kısa zamanda sonuçlar değerlendirilip yorumlanır ve formal olarak yazılıp tüm ilgililere dağıtılır (ekrandan, 01:10:00). Yapılandırılmamış görüşmede katılımcılar, zaman, yer ve sorular esnektir; müşterinin kendini rahat ifade etmesi gereken genel konular konuşulur. Görüşme soruları tümevarımla (ayrıntılı kapalı sorulardan açık sorulara; görüşülen kişi konuya yavaş yavaş ısınır) ya da tümdengelimle (açık uçludan kapalı uçluya; görüşülen kişi istekliyse ve fikirlerini serbestçe söylüyorsa) dizilebilir.

- Anket yöntemi özellikle son kullanıcıya açılacak sistemlerde ve çok büyük kurumsal sistemlerde kullanılır (ekrandan, 01:15:00). Sorular tam ve açık olmalı; bilgi istenen olaydan geçen zaman ve olayın cevaplayan için önemi dikkate alınarak hatırlatma yapılmalı; özel yaşamla ilgisiz, kolay ve ilgi çekici sorularla cevap arzusu oluşturulmalı; hatayı önlemek için eleme soruları, çoktan seçmeli cevaplar ve kontrol soruları kullanılmalı; görsel öğelerle ifade kolaylaştırılmalı; cevaplayıcı şartlandırılmamalıdır. Avantajları: çok kişiden, hızlı, düşük maliyetle veri toplanır; kimlik gizli kalırsa düşünceler rahat aktarılır; analiz hızlıdır. Dezavantajları: düşük cevaplama oranı, eksik ya da özensiz cevaplar (hep aynı şıkkı işaretlemek), esnekliğin az olması, beden dilinin görülememesi ve bulanık soruların bulanık cevap üretmesi. Açık uçlu sorular (ekrandan, 01:20:00) önceden hazırlanmış cevaplarla alınamayacak bilgiyi ve cevaplayıcının gerçek görüşünü verir ama zahmetli ve analizi zordur; sayısal bilgi için "en iyi ve en kötü üç madde" gibi sıralama istenebilir. Kapalı uçlu sorular kolay ve hızlı işaretlenir, kodlanması ve analizi kolaydır, hatırlamayı kolaylaştırır; ama seçenekler iyi hazırlanmalı, gerçek duyguyu yansıtmayabilir, "fikrim yok" seçeneği eklenmelidir ve yalnız kapalı uçlu sorular cevaplayıcıyı engellenmiş hissettirir. Anket formunda sorular genelden özele (direnç olmasın diye tercih edilen) ya da özelden genele sıralanır, basitten zora dizilir, önceki soru sonrakine hazırlık yapar ve ani konu değişikliği yapılmaz (ekrandan, 01:25:00).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
