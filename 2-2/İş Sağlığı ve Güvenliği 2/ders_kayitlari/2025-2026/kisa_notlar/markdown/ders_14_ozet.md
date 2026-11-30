# Ders 14 Çalışma Özeti

## Genel Konular

- Kaynak doküman ve kapsam
  - Ders, İş Sağlığı ve Güvenliği Genel Müdürlüğünün yayımladığı makine emniyeti eğitim modüllerinin beşinci ve son modülüyle tamamlandı (ekrandan, 00:15:00).
  - Modül, makinelerin elektrik donanımına ilişkin IEC 60204-1 standardına dayanır (ekrandan, 00:25:00). Standardın amacı makinelerin elektrikli donanımının güvenli tasarımı, güvenli kullanımı ve bakımıdır.
  - Standart sabit (taşınmaz) makinelerin elektrikli ekipmanına ve programlanabilir elektronik ekipmana, makinenin elektrik beslemesinin bağlandığı noktadan itibaren uygulanır.
- Güç kaynağı ve besleme (ekrandan, 00:15:00)
  - Elektronik ekipmanların beslenmesi gibi nedenlerle farklı voltaj seviyelerine ihtiyaç duyulursa bu seviyeler ana enerji kaynağından türetilmelidir.
  - Enerji beslemesinin yapıldığı kabloların doğrudan ana şaltere bağlanması önerilir.
- Ana şalter (ekrandan, 00:15:00)
  - Makinenin enerjisini kesmek için kullanılan ana şalter kolay erişilebilir bir yere monte edilmelidir.
  - Önerilen montaj yüksekliği 60 cm ile 170 cm arasındadır.
- Ana şalter kapatıldığında enerjili kalması gerekebilen kısımlar (ekrandan, 00:15:00)
  - Bakım onarım çalışmalarında kontrol paneli ve makine aydınlatması için kullanılan devreler.
  - Bakım onarım çalışmalarında araç gereçleri enerjilendirmek için kullanılan fiş-priz devreleri.
  - Otomatik şalterlerde kullanılan düşük gerilim bobinlerinin besleme devreleri.
  - Operasyon amacıyla enerjili bırakılması gereken ısıtıcılar ve sıcaklık kontrollü ölçüm devreleri. <!-- BELİRSİZ: maddenin devamı karede kesik -->
  - Altyazıya göre kilitleme (koruma) amaçlı kontrol devreleri de ana şalter kapalıyken açık kalmalıdır.
  - Bu devrelerde, şalter kapalıyken enerji bulunduğunu belirten bir uyarıcı (gösterge) olmalıdır.
- Elektrik çarpılmasına karşı korunma
  - Çarpılmalar üçe ayrılır: doğrudan temasla oluşan çarpılmalar, yalıtım hatası sonucu enerji altında kalan iletken kısımlara temasla oluşan çarpılmalar ve artık voltaj nedeniyle oluşan çarpılmalar.
  - Elektrik akımının insan vücuduna etkileri: düşük akımda (hissedilme sınırı) elde gıdıklanma; daha yüksek akımda kas kontrolünün kaybı ve akım kesilene kadar süren kas kasılması; ardından kalp durması, bilinç kaybı ve ölüm. <!-- BELİRSİZ: akım eşik değerleri altyazıda bozuk ("1 milyar amper", "2 amper"); kare yok -->
- Gerilim ve akım gereksinimleri
  - Cihazların nominal gerilim değerleri standarda uygun seçilmelidir.
  - Kablolar ve diğer bileşenler, makinenin çalışırken geçireceği akıma uygun seçilmelidir; aksi halde aşırı ısınma ve güvenlik riskleri doğar.
  - Aşırı akım koruması, topraklama ve sıfırlama ekipmanların elektriksel güvenliği için kritiktir. Topraklama ile sıfırlama benzerdir ama aynı şey değildir.
- Tasarım ve montaj
  - Kablo seçimi, kablo yönlendirmesi, kablo renk kodları ve etiketleme.
  - Renk kodları (altyazıdan): düz siyah kablo AC ve DC güç devreleri; turuncu, ana şalter kapatıldığında enerjili kalan devreler; nötr iletken ayrı renktedir; üç faz beslemede L1, L2, L3 için ayrı renkler (L3 gri). <!-- BELİRSİZ: renk kodlarının bir kısmı altyazıda bozuk, kare yok; hoca da kontrol edeceğini söyledi -->
- Koruma cihazları (ekrandan, 00:20:00)
  - Koruma röleleri: kısa devre ve aşırı akım durumlarını algılar, sistemin güvenliğini sağlar.
  - Güvenlik röleleri: acil durumlarda makinenin güvenli bir şekilde durmasını sağlar, operatörün güvenliğini artırır.
- Elektrikle çalışan makinelerin güvenli kullanımı (ekrandan, 00:20:00)
  - Eğitim ve bilgilendirme: temel eğitim, güvenlik talimatları, kullanım kılavuzları (kurulum, çalıştırma, bakım ve güvenlik talimatlarını içermeli).
  - Güvenlik prosedürleri: acil durdurma butonları (kolay erişilebilir konumda), acil durum prosedürleri (düzenli gözden geçirilmeli, tatbik edilmeli).
  - Çalışma sırasında güvenlik: kişisel koruyucu donanım, erişim kontrolü (yalnız yetkili kişiler; bariyerler ve kontroller), elektrik çalışmaları için çalışma izin formu.
- Periyodik kontroller, bakım ve arıza tespiti
  - Bakım, onarım ve periyodik kontroller ulusal ve uluslararası standartlarda belirlenen aralık ve kriterlerde, imalatçı verileri ile tekniğin gerekleri dikkate alınarak yapılır.
  - Özel bir durum belirtilmemişse kontrol genellikle yılda birdir; ekipmana göre aralık 1 yıldan 10 yıla kadar değişebilir (İş Ekipmanlarının Kullanımında Sağlık ve Güvenlik Şartları Yönetmeliği).
  - Kontrolü yapan kişinin EKİPNET kayıt numarası bulunmalı; kayıtlar EKİPNET'te tutulur.
  - Elektriksel ekipmanlar için düzenli bakım ve kontrol planı oluşturulmalı; arıza tespitinde kök nedene inen analiz yöntemleri kullanılmalıdır.
  - Sorun giderme ve onarımda eski makinelerin yedek parçasını bulmak zorlaşır; anı kurtaran değil kalıcı çözüm aranmalıdır.
  - Güvenlik kontrolleri: test prosedürleri ekipmanın güvenli çalışıp çalışmadığını belirler; sonuçlar raporlanıp değerlendirilir. <!-- BELİRSİZ: altyazıda "yıldız testleri" geçiyor, test adı anlaşılamadı -->
- Sık yapılan hatalar ve önlemleri (ekrandan, 00:25:00)
  - Yanlış kurulum, izinsiz değişiklikler, yetersiz bakım, yanlış kullanım; her biri için tehlike ve önleme tanımlandı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kaçak akım rölesi ile sigortanın farkı
  - Kaçak akım rölesi insanı, sigorta ise makineyi (cihazı) korur. Hoca "bunu unutmayın" diye vurguladı.
- Enerji uyarıcısının mantığı
  - Kontrol kalemi gibi, uyarıcının amacı elektrik olup olmadığını göstermektir. Elektrik yokken hiçbir şeyin yanmaması yanıltıcıdır: gösterge bozulmuş olabilir. Bu yüzden elektrik varken kırmızı, yokken yeşil gibi her durumda bir şeyin yandığı bir gösterge olmalıdır.
- Prosedürlerin açık ve net olması
  - Prosedür işin en önemli kısmıdır. Karşı tarafa açık ve net aktarılmayan, anlaşılmayan hiçbir talimat tam anlamıyla uygulanmış sayılmaz.
- Çalışma izin formu ve kilitleme
  - Bakım sırasında haberi olmayan yetkili bir kişi şalteri açarsa içerideki çalışan hayatını kaybedebilir. Bu yüzden çalışma izin formu, sorumlu (süpervizör) ve sigortaya/şaltere takılan kilit ve etiket gerekir.
- Periyodik bakımın önemi
  - Kontroller belli bir standart ve sistemle yapılırsa arıza olasılığı düşer ve arızalar daha kolay tespit edilir.

## Kısa Tekrar Notları

- Modül 5: makinelerin elektrik donanımı, IEC 60204-1.
- Farklı voltajlar ana kaynaktan türetilir; besleme kabloları doğrudan ana şaltere bağlanır.
- Ana şalter kolay erişilebilir, montaj yüksekliği 60–170 cm.
- Ana şalter kapalıyken enerjili kalabilen devreler: bakım aydınlatması ve kontrol paneli, fiş-priz devreleri, düşük gerilim bobin beslemeleri, operasyon için gerekli ısıtıcılar ve ölçüm devreleri.
- Kaçak akım rölesi insanı, sigorta cihazı korur.
- Çarpılma türleri: doğrudan temas, yalıtım hatası sonucu temas, artık voltaj.
- Kablolar geçecek akıma göre seçilir; aşırı akım koruması, topraklama, sıfırlama.
- Koruma rölesi: kısa devre ve aşırı akımı algılar. Güvenlik rölesi: acil durumda güvenli duruş.
- Güvenli kullanım: eğitim, talimat, kılavuz, acil durdurma, KKD, erişim kontrolü, çalışma izin formu.
- Periyodik kontrol genellikle yılda bir (1–10 yıl arası değişebilir); kontrolcünün EKİPNET kayıt numarası olmalı.
- Sık hatalar: yanlış kurulum, izinsiz değişiklik, yetersiz bakım, yanlış kullanım.

## Detaylı Açıklamalar

- IEC 60204-1 standardı, makinelerin elektrikli ekipmanlarının güvenliği ve performansı için bir kılavuzdur. Elektrik tasarımı, güvenli kullanım ve bakım konularında standarda uyum hem iş güvenliğini hem makine performansını artırır. Eğitim, doğru kurulum, düzenli bakım ve güvenlik prosedürleri makinenin güvenli ve verimli çalışması için kritiktir. Periyodik kontrol ve bakımlar, İş Ekipmanlarının Kullanımında Sağlık ve Güvenlik Şartları Yönetmeliği'ne uygun şekilde yetkili kişilerce yapılmalıdır (ekrandan, 00:25:00).
- Ana şalter makinenin enerjisini keser, ama bazı devrelerin bakım sırasında ya da işletme gereği enerjili kalması gerekir: bakım yapılırken çalışma alanını aydınlatan lambalar, kontrol paneli, el aletlerini besleyen prizler, otomatik şalterlerin düşük gerilim bobinleri, sürekli çalışması gereken ısıtıcılar ve ölçüm devreleri. Bu durumda şalter kapalı olsa da devrede enerji bulunduğunu açıkça gösteren bir uyarıcı şarttır. Hoca bunu kontrol kalemine benzetti: gösterge yalnız elektrik varken yanarsa, yanmaması elektriğin yokluğunu mu yoksa göstergenin bozukluğunu mu gösterdiği anlaşılmaz; bu yüzden her iki durumda da farklı renkte yanan bir gösterge daha güvenlidir.
- Elektrik çarpılmaları üçe ayrılır: doğrudan temasla oluşanlar, yalıtım hatası sonucu enerji altında kalan iletken kısımlara temasla oluşanlar ve artık voltaj nedeniyle oluşanlar. Akım arttıkça etkiler gıdıklanmadan kas kasılmasına, kalp durmasına, bilinç kaybına ve ölüme kadar ilerler.
- Bakım çalışmasında erişim kontrolü tek başına yeterli değildir: yetkili bir kişi bile bakımdan haberdar olmayabilir, makinenin çalışmadığını görüp şalteri açabilir. Bu nedenle çalışma izin formu düzenlenir, bir sorumlu atanır ve şaltere ya da sigortaya kilit ve etiket takılır. Böylece kimse şalteri açamaz, açmaya kalkan da çalışma olduğunu görür ve içerideki kişi bakımını rahatça yapabilir.
- Periyodik kontrollerde aralık ekipmana göre değişir; özel bir durum yoksa genellikle yılda bir yapılır, bazı ekipmanlarda 10 yıla kadar uzayabilir. Kontrolü yapan kişinin EKİPNET kayıt numarası olmalıdır. İş ekipmanı ve bileşenlerine yapılan revizyon, tamir gibi işlemler bakım kapsamındadır.
- Sık yapılan hatalar (ekrandan, 00:25:00):
  - İzinsiz değişiklikler: elektriksel sistemlerde izinsiz değişiklik güvenlik sorunlarına yol açar, performansı etkiler. Önleme: tüm değişiklikler yetkili personelce onaylanmalı ve standarda uygun olmalı.
  - Yetersiz bakım: ekipman arızaları ve güvenlik açıkları doğar, ekipman ömrü kısalır. Önleme: düzenli bakım ve kontrol programları uygulanmalı.
  - Yanlış kullanım: talimatlara uyulmaması iş kazalarına yol açar. Önleme: operatörler makineleri talimatlara uygun kullanmalı ve prosedürlere uymalı.
  - Yanlış kurulum: elektriksel arızalar ve güvenlik risklerine yol açar. Önleme: kurulum standartlara ve talimatlara uygun, eğitimli personelce yapılmalı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
