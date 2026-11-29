# Ders 9 Çalışma Özeti

## Genel Konular

- Seminer sunumu 1: Mobil robotlar, yol bulma ve engelden sakınma algoritmaları (literatür taraması)
  - Robot kelimesi ilk kez 1921'de Çek yazar Karel Čapek'in "R.U.R. (Rossum's Universal Robots)" oyununda kullanıldı. Webster sözlüğüne göre robot, bilgisayar yardımıyla kontrol edilen ya da otomatik çalışan ve insanların yaptığı işleri yerine getiren araçtır; Oxford sözlüğüne göre karmaşık bir dizi işlevi otomatik olarak yapabilen makinedir.
  - Kendi kendine çalışan makine fikri 13. yüzyılda El Cezeri'nin mekanik cihazlar üzerine kitabında tarif edilmiştir; El Cezeri sibernetiğin öncüsü olarak da anılır. İlk programlanabilir makine patenti 1954'te George Devol tarafından alınmıştır.
  - Mobil robotlar üç biçimde kontrol edilir: uzaktan (insan tarafından), yarı otonom ve tam otonom.
- Mobil robot türleri
  - İnsansız kara araçları: zeminle temas halinde olan, üzerinde insan bulunmadan uzaktan ya da otonom yönetilen araçlar (ekrandan, 00:05:00). İlk çalışmalar askeridir (keşif, mühimmat taşıma, karşı saldırı). Tarihsel örnekler: 1915 Fransız "Torpille Terrestre", 1930'larda Sovyet Teletank, İkinci Dünya Savaşı'nda Matilda ve Goliath, yapay zekâ ile kontrol edilen Shakey.
  - İnsansız hava araçları (İHA): uzaktan kumandayla ya da otonom uçar; otonom modda görev, yol ve hedef tanımlanır, insan müdahalesi olmadan amaca ulaşması beklenir. Dış ortamda GPS, iç ortamda ağ sinyalleri, kamera, lazer, kızılötesi ve LiDAR ile konumlanır.
  - İnsansız deniz araçları: kara ve hava araçlarına göre daha geç ve yavaş gelişti; ilk örnekler 1950'lerde mayın temizleme ve keşif içindi. Bugün bilimsel çalışma, petrol arama ve deniz tabanı haritalamada su üstü ve su altı araçları kullanılır.
  - Bina içi otonom taşıma araçları: yük taşıyan, şarjı bitince kendi kendine şarj olan araçlar; robot süpürgeler bu sınıfa örnektir.
  - Otonom sürü mobil robot sistemleri: aynı özellikteki birden çok robottan oluşan gruplar. Tek robotun maliyet, hareket kısıtı, enerji, işlem yükü ve arıza durumunda görevin kesilmesi gibi sorunlarına çözüm olarak arı, karınca, balık gibi canlıların işbirliğinden esinlenir (ekrandan, 00:10:00). Başlıca sorunları: iletişim, çarpışmadan kaçınma, ortak hareket planlama, görev paylaşımı ve ortam dinamiklerine grup olarak yanıt verme.
- Yol bulma
  - İki nokta arasında en kısa ve en az maliyetli yolun belirlenmesidir. Otonom robot bunun için algılama, lokalizasyon, yol bulma ve engelden sakınma görevlerini birlikte yerine getirmelidir.
  - Lokalizasyon robotun kendi konumunu bilmesidir: dışarıda GPS, içeride robotun çıkardığı harita kullanılır.
  - Izgara tabanlı haritalama: ortam hücrelere bölünür, engeller ve robot bu ızgarada izlenir. Harita ne kadar ayrıntılıysa o kadar doğru ama o kadar maliyetlidir.
  - Öznitelik tabanlı haritalama: nesneler yer gösterici (landmark) olarak kullanılır; kapı, pencere gibi doğal ya da yapay yer göstericiler olabilir.
  - Çevrim dışı yol bulma: çevre ve engellerin konumu önceden tam biliniyor. Çevrim içi yol bulma: bilgi kısıtlı, robot sensörlerine dayanarak yolu bulur.
  - Algoritmalar: Dijkstra (1959, başlangıç düğümünden hedefe en kısa yol; verimsiz sayılır), A* (1968, gerçek mesafeye ek olarak sezgisel mesafeyi kullanır), karınca kolonisi algoritması (ekrandan, 00:15:00; karıncaların feromon izini takip ederek en kısa yolu bulmasından esinlenir), genetik algoritma (Holland, 1975; iyi özelliklerin korunup kötülerin elenmesi). Hangisinin kullanılacağı probleme göre seçilmelidir.
- Engelden sakınma algoritmaları
  - Böcek (Bug) algoritmaları: Bug1 engelin çevresini tam tur dolaşır, sonra hedefe en uygun ayrılma noktasından hedefe gider. Bug2 başlangıçtan hedefe çizilen doğruyu izler, engel etrafında dönerken bu doğruya yeniden ulaşınca engelden ayrılır. DistBug daha kısa bir yol bulduğunda o yoldan devam eder.
  - Potansiyel alan yöntemi: hedef çekici, engeller itici bir alan oluşturur. En zayıf noktası U biçimli engellerde tuzağa (yerel minimum) düşmesidir.
  - Vektör alan histogramı (VFH): sensör verisinden yönlere göre engel yoğunluğu histogramı çıkarılır; bir eşik değerinin altında kalan yönler geçilebilir kabul edilir.
  - Kabarcık bandı tekniği: kabarcık, robotun çarpmadan serbestçe ilerleyebileceği boş alandır; robotun izdüşümü kabarcığın büyüklüğünü belirler ve kabarcıklar başlangıçtan hedefe ilerletilerek serbest alanlar bulunur (ekrandan, 00:20:00).
  - Dinamik pencere yaklaşımı: robotun kinematiğini dikkate alır; kısa zaman aralıklarında robotun dairesel yaylar üzerinde hareket ettiği varsayılır ve bir sonraki örnekleme periyodunda ulaşılabilir hızlar değerlendirilir.
- Seminer sunumu 2: URL tabanlı oltalama (phishing) tespiti
  - 2018-2023 arasında internet kullanıcı sayısı yaklaşık 3,9 milyardan 5,3 milyara çıktı (ekrandan, 00:25:00). Pandemi, e-ticaret, 5G ve IoT bu büyümeyi hızlandırdı; büyüyen saldırı yüzeyi saldırıları da artırdı.
  - URL üç parçadan oluşur: protokol (HTTP ya da HTTPS), alan adı (hostname; DNS kaydıyla IP adresine çözülür) ve dosya yolu/uzantı.
  - HTTPS yalnızca kanalın şifreli olduğunu gösterir; gidilen adresin güvenilir olduğu anlamına gelmez. Sahte (spoof) bir URL, gerçek adrese tek harf farkıyla benzeyebilir. Tipik senaryo: e-posta ya da SMS ile "kupon tanımlandı" gibi bir bağlantı gönderilir, kullanıcı giriş yapınca hesap bilgileri ele geçirilir.
  - Savunma yöntemleri (ekrandan, 00:30:00): kara liste (blacklist) tespiti (bildirilen adreslere erişim engellenir ya da uyarı verilir; ilk kurbanı ve sıfırıncı gün saldırılarını önleyemez), kural tabanlı tespit (ör. URL'de tire varsa ya da alan adı 50 karakterden uzunsa şüpheli say; saldırganlar kurallara göre kendini günceller), makine öğrenmesi tabanlı tespit (bugün en çok kullanılan ve en verimli yaklaşım).
  - Makine öğrenmesi akışı: veri seti, öznitelik çıkarımı, makine öğrenmesi, sonuç (ekrandan, 00:35:00). Veri seti: zararlı URL'ler PhishTank'ten, temiz URL'ler Yandex Search API ile toplanmış, yaklaşık %50-%50 dağılımlı yaklaşık 73.000 URL.
  - Öznitelikler: 8'i doğrudan URL metninden, 11'i URL'nin işlenmesiyle olmak üzere 19 öznitelik. İşleme örnekleri: WHOIS sorgusuyla alan adının ne zaman ve ne kadar süreliğine alındığı (kısa süreli alınan alan adı saldırıya daha yatkın olabilir), URL'yi parçalayıp özel karakter ve kelimeleri ayıklama, kelimeleri sözlükle eşleştirme ve sözlükteki kelimelere benzerlik oranı.
  - Öznitelik sütunları 0/1 ya da dar aralıklı sayılardan oluştuğu için encoding gerekmedi, yalnız StandardScaler ile ölçekleme yapıldı. Verinin 1/4'ü test, kalanı eğitim için ayrıldı. Random Forest, Decision Tree, XGBoost ve derin öğrenme ile denetimli öğrenme yapıldı.
  - Accuracy tek başına yeterli sayılmadı; precision, F-measure ve sensitivity ile birlikte değerlendirildi. Sunumda doğruluğun %90'ı aştığı, başka yaklaşık 20 bin örneklik bir veri setinde ise %88'in üzerinde sonuç alındığı söylendi.
- Seminer sunumu 3: NLP için graf oluşturma yöntemleri (derleme çalışması)
  - Graf, verileri düğümler ve kenarlar arasındaki ilişkilerle temsil eden, karmaşık sistemleri modelleyebilen genel bir dildir. NLP'de graf kullanımı makine öğrenmesi algoritmalarının metni daha iyi anlamasına ve analiz etmesine yardım eder.
  - Örnek: kişiler, kurumlar, şehirler ve dersler arasında "works at", "lives in", "teaches", "located in" gibi ilişkilerle kurulmuş bir bilgi grafı gösterildi (ekrandan, 00:40:00).
  - Kullanım alanları: sosyal ağlar, biyolojik ağlar, finansal işlemler, biyomedikal, dolandırıcılık tespiti, trafik tahmini, konuşma tanıma, tavsiye sistemleri. NLP'de: anlamsal rol etiketleme, ilişki çıkarımı, duygu analizi ve benzeri metin analizi görevleri.
  - Graf oluşturma zorlukları: metin gibi verileri grafa dönüştürmek zordur; yüksek kaliteli ve göreve özgü graf, alan uzmanlığı ve insan çabası ister (ekrandan, 00:45:00). Ayrıca veri bütünlüğü, veri boyutu (bellek ve hesaplama), veri karmaşıklığı, düzgün olmayan veri formatları ve optimal graf yapısının seçimi.
  - NLP için GNN'leri dört eksende düzenleyen bir taksonomi: graf oluşturma, graf temsili öğrenme, kodlayıcı-çözücü modeller (graph-to-sequence, graph-to-tree, graph-to-graph) ve uygulamalar. Sunum graf oluşturma eksenine odaklandı.
  - Statik graf oluşturma: manuel tanımlanmış kurallarla, ön işleme sırasında, veri kümesinin bir anlık görüntüsünden graf kurulur; graf zamanla değişmez. Sınırlamaları: yoğun insan çabası ve uzmanlık, hataya eğilim, graf oluşturma ile graf temsili öğrenme ayrı aşamalar olduğundan hataların sonraki aşamalara birikmesi (ekrandan, 00:50:00). Sabit ya da yavaş değişen veri kümeleri için uygundur.
  - Dinamik graf oluşturma: insan uzmanlığına gerek duymadan graf yapısını öğrenir ve veri değiştikçe günceller. Örnek: sosyal ağa yeni kullanıcı eklenmesi; konuşma anlamada önceki cümlelerin bağlamının kullanılması. Büyük ve değişen veri kümelerine uygundur.
  - Hibrit graf oluşturma: önce statik yöntemle temel bir graf kurulur, sonra dinamik yöntemle güncellenir. Son yıllardaki çalışmalarda iyi sonuçlar verdiği bildirilmektedir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Çalışmanın katkısı
  - Hoca literatür taraması niteliğindeki bir sunumdan sonra araştırmada ne yapılmak istendiğini sordu: yeni bir yaklaşım mı, yeni bir algoritma mı, yoksa mevcut algoritmaların bir birleşimi mi? Seminerde algoritmaları sıralamanın ötesinde önerilecek katkının netleşmesi gerekir.
- URL tabanlı özniteliklerin yeterliliği
  - Hoca yalnız URL içeriğinden makine öğrenmesi yapmanın zor olduğunu söyledi: URL'de anlamlı kelime bulunması gerekmez, uzunluk sınırlı bilgi verir ve URL kısaltma servisleri (short URL) URL'yi başka bir alan adı altında gizleyebilir. Başka öznitelik kaynaklarına ihtiyaç vardır.
  - Modelin yeni türdeki URL desenlerinde çalışıp çalışmadığı ve ne tür hatalar yaptığı (hata analizi) incelenmelidir.
- Graf temsilinin gerekçesi
  - Graf verisinde en temel sorun verinin grafa dönüştürülmesidir. Hoca verinin graf yerine başka bir biçimde tutulmasına göre graf temsilinin ne kazandırdığının açıkça ortaya konmasını istedi.

## Kısa Tekrar Notları

- Mobil robot türleri: kara, hava, deniz, bina içi taşıma, sürü robotlar.
- Lokalizasyon: robotun konumunu bilmesi. Izgara tabanlı harita ayrıntılı ama maliyetli; öznitelik tabanlı harita yer göstericiler kullanır.
- Çevrim dışı yol bulma çevreyi önceden bilir, çevrim içi yol bulma sensörlere dayanır.
- Dijkstra 1959, A* 1968 (sezgisel mesafe ekler), karınca kolonisi (feromon), genetik algoritma (Holland 1975).
- Bug1 tam tur, Bug2 hedef doğrusunu izler, DistBug kısa yol bulunca ayrılır.
- Potansiyel alan: hedef çeker, engel iter; U biçimli engelde yerel minimuma takılır.
- VFH: yön histogramı ve eşik. Kabarcık bandı: serbest alan kabarcıkları. Dinamik pencere: kinematik ve dairesel yaylar.
- HTTPS güvenli kanal demektir, güvenilir site demek değildir.
- Oltalama savunması: kara liste (sıfırıncı günü kaçırır), kural tabanlı (atlatılabilir), makine öğrenmesi tabanlı (en yaygın).
- URL öznitelikleri: doğrudan metinden olanlar ve WHOIS, sözlük eşleştirme gibi işlemeyle elde edilenler; tek başına anlamsız öznitelikler birlikte güçlü olabilir.
- Accuracy tek başına yetmez; precision, recall (sensitivity), F-ölçüsü de raporlanmalı.
- NLP için GNN taksonomisi: graf oluşturma, graf temsili öğrenme, kodlayıcı-çözücü, uygulamalar.
- Statik graf: kurallarla, anlık görüntüden, değişmez. Dinamik graf: öğrenilir, güncellenir. Hibrit: statik temel + dinamik güncelleme.

## Detaylı Açıklamalar

- Yol bulma ile engelden sakınma birbirini tamamlar. Yol bulma algoritmaları (Dijkstra, A*, karınca kolonisi, genetik algoritma) genelde graf teorisine ya da yapay zekâ/optimizasyon yöntemlerine dayanır ve çevre biliniyorsa önceden bir rota üretir. Robot hareket ederken önceden bilinmeyen bir engelle karşılaştığında ise LiDAR, kamera gibi sensörlerle engeli algılayıp ona çarpmadan ilerlemesini sağlayan engelden sakınma algoritmaları devreye girer. Böcek algoritmaları en basit yerel yöntemlerdir ve aralarındaki fark engelden ne zaman ayrılınacağı kuralıdır: Bug1 tam tur atıp en iyi noktayı seçtiği için uzun yol yürür, Bug2 hedef doğrusuna dönüldüğü anda ayrılır, DistBug ise mesafe bilgisini kullanarak daha erken ayrılabilir. Potansiyel alan yönteminde robot, hedefin çekici ve engellerin itici kuvvetlerinin bileşkesi yönünde ilerler; U biçimli bir engelin içinde bu kuvvetler birbirini dengeleyebileceğinden robot sıkışır.
- Kabarcık bandı ve dinamik pencere yöntemleri robotun fiziksel özelliklerini hesaba katar. Kabarcık bandında robotun şeklinin izdüşümü kabarcığın büyüklüğünü belirler; böylece yol boyunca robotun sığabileceği serbest alanlar tespit edilir. Dinamik pencere yaklaşımında robotun ivme sınırları gibi kinematik özellikleri kullanılarak bir sonraki kısa zaman aralığında ulaşılabilecek hızlar belirlenir ve bu hızlar dairesel yay biçimindeki yörüngeler üzerinden değerlendirilir.
- URL tabanlı oltalama tespitinde temel fikir, tek başına kesin kanıt olmayan çok sayıda ipucunu bir arada değerlendirmektir. Tire ya da özel karakter kullanımı, alan adının kısa süreliğine alınmış olması veya URL'deki kelimelerin sözlükteki bir marka adına çok benzemesi tek başına sahtelik kanıtı değildir, ama her biri makine öğrenmesi modelinde bir sütun olarak birlikte kullanıldığında yüksek doğruluk sağlayabilir. Kara liste ve kural tabanlı yöntemler tepkiseldir: kara liste ancak bir kurban bildirdikten sonra işe yarar, kurallar ise saldırganlar tarafından öğrenilip atlatılır. Hocanın belirttiği gibi yalnız URL metnine dayanan bir model, URL kısaltma servisleri ve anlamlı kelime içermeyen adresler karşısında zayıf kalabilir; bu yüzden dış kaynaklardan (WHOIS gibi) gelen öznitelikler ve yeni URL desenlerinde hata analizi önemlidir. Sunumda yanlış pozitiflerin kaçınılmaz olduğu ve uygulamada ikinci bir kontrol (double check) ile geri besleme yapılabileceği belirtildi.
- NLP'de graf oluşturmanın üç yolu, grafın ne zaman ve kim tarafından kurulduğuyla ayrılır. Statik yaklaşımda graf, ön işleme sırasında el ile tanımlanmış kurallarla bir kez kurulur ve sonraki öğrenme aşamasından bağımsızdır; bu yüzden ilk aşamadaki hata düzeltilemeden sonraki aşamalara taşınır. Dinamik yaklaşımda graf yapısı öğrenme sürecinin parçası olur ve veri değiştikçe güncellenir. Hibrit yaklaşım ikisini birleştirir: statik yöntemle kurulan temel graf, dinamik yöntemle iyileştirilir. Sunumdaki önerilere göre sabit veride statik, büyük ve değişen veride dinamik ya da hibrit yöntem uygundur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
