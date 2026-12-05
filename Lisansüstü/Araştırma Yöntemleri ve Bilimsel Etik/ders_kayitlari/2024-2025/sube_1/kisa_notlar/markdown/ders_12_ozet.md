# Ders 12 Çalışma Özeti

## Genel Konular

- Dersin yapısı
  - Ders, öğrenci gruplarının TÜBİTAK proje önerisi biçiminde hazırladıkları araştırma projelerini sunduğu bir oturumdur. İki grup sunum yaptı; hoca sunumların arasında ve sonunda yöntem, fizibilite ve iş planı üzerine sorular sordu.
  - Sunumlar proje önerisinin standart bölümlerini izledi: giriş ve problem, literatür, özgün değer, amaç ve hedefler, yöntem, proje yönetimi (iş paketleri, iş-zaman çizelgesi, risk yönetimi, araştırma olanakları) ve yaygın etki.
- Birinci proje: hareketli bir kurulumla monoküler görüntü dizilerinden nesnelerin 3B konum tahmini
  - Problem: Kamerası ve GPS alıcısı olan hareketli bir platform (otonom araç, özellikle drone) tek kameradan aldığı ardışık görüntülerle çevresindeki bir nesnenin (insan, araç vb.) konumunu tahmin edecek.
  - Özgün değer: Birden fazla sensör yerine tek kamera kullanmak (düşük maliyet ve enerji), tek görüntü yerine sekans tabanlı (zamansal) bir derin öğrenme modeli kullanmak ve trigonometriye dayalı bir "manuel konum tahmini algoritması"nı karşılaştırma ölçütü (benchmark) olarak geliştirmek.
  - Amaç ve hedefler (ekrandan, 00:10:00): sekans tabanlı derin öğrenme modeliyle sürekli veri akışından güvenilir bir konum belirleme altyapısı kurmak; sistemi doğruluk, hız ve maliyet açısından mevcut teknolojilerle karşılaştırıp farklı çevresel koşullarda test etmek; otonom sistemler için düşük maliyetli, yüksek doğruluklu ve sürdürülebilir bir çözüm geliştirmek.
  - Yöntem dört başlıktan oluşur: veri setinin oluşturulması, sekans tabanlı model mimarisinin kurgulanması, modelin eğitilmesi ve parametre optimizasyonu, manuel konum tahmin algoritmasının geliştirilmesi.
  - Veri seti için zorluğu giderek artan üç senaryo tasarlandı: hareketli kamerayla yerde duran cisim, hareketli kamerayla yerde hareket eden cisim, hareketli kamerayla havada hareket eden cisim (asıl hedef).
  - Model hattı (ekrandan, 00:15:00): görüntü, hazır bir tespit modeline, oradan hazır bir takip modeline girer; takip modeli her nesne için kimlik (ID) ve sınırlayıcı kutu (bounding box) verir. Bu çıktı GPS, açı bilgileri ve görüntüyle birlikte eğitilecek sekans tabanlı modele girer; çıktı nesnenin konumudur. Tespit ve takip modellerine dokunulmaz, yalnız sekans tabanlı model eğitilir.
  - Manuel algoritma: birkaç kare arayla alınan görüntülerde her tespitten 3B uzayda silindir biçiminde bir uzay kesiti oluşturulur; kesitlerin ortak kesişim bölgesi nesnenin tahmini konumudur.
- İkinci proje: İHA tabanlı kargo teslimat sistemi
  - Problem (ekrandan, 00:30:00): büyüyen pazar (e-ticarette artan kullanıcı sayısı), hızlı teslimat (uzun teslimat süreleri), temassız teslimat (salgın sonrası artan talep), bölgelere erişim (lojistik problemi olan bölgeler).
  - Literatür taramasında ticari drone teslimat girişimleri ve akademik çalışmalar incelendi; SWOT analizi yapıldı (ekrandan, 00:35:00).
  - Amaç: tam otonom uçan, görüntü işlemeyle hassas iniş yapabilen, kargo istasyonu ve kullanıcıyla güvenli veri alışverişi yapan, düşük taşıma kapasiteli ve güç tüketimi optimum bir İHA geliştirmek. Hedef, kentsel "son mil" teslimatı için döner kanatlı (dört rotorlu) bir araçtır.
  - Teknik gereksinimler: yaklaşık 20 m/s uçuş hızı, en çok 2000 g taşıma kapasitesi, 25 dakika uçuş süresi (istasyonda batarya değişimi ve şarj olduğu varsayımıyla), internet bağlantısı ve telemetri aktarımı.
  - Tasarım üç parçada ele alındı: mekanik tasarımda hazır bir drone şasesi kullanıldı; elektronik tasarımda STM32F407 tabanlı özel bir uçuş kontrol kartı ve görüntü işleme ile internet bağlantısı için Raspberry Pi 4 (ekrandan, 00:40:00), LTE modülü ve kamera modülü; yazılımda C ile gömülü uçuş kontrol yazılımı, gerçek zamanlı işletim sistemi olarak FreeRTOS, kaskat PID kontrolcüler ve sensör füzyonu için genişletilmiş Kalman filtresi.
  - Rota planlama: A* ve Dijkstra gibi graf tabanlı algoritmalar statik oldukları ve anlık güncelleme yapamadıkları için yerine "Adaptive and Random Exploration (ARE)" yaklaşımı seçildi (ekrandan, 00:45:00).
  - Hassas otonom iniş: GPS ile hedefe yaklaşılır, kamera bir ArUco işaretçisini tespit eder, işaretçiye göre bağıl konum hesaplanır; pozisyon, hız ve irtifa kontrolüyle iniş yapılır.
- Proje yönetimi ve yaygın etki
  - İş paketleri ve iş-zaman çizelgesi, risk yönetimi tablosu (risk ve B planı), kuruluşta bulunan araştırma olanakları tablosu, çıktılar ve yayılım tablosu, öngörülen etkiler (bilimsel, ekonomik, toplumsal, ulusal güvenlik) tablosu her iki sunumda da yer aldı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Risk tedbirlerinin fizibilitesi
  - Birinci gruba, "hesaplama kaynakları yetersiz kalırsa bulut tabanlı GPU kullanılacak" tedbiri için bir fizibilite (maliyet) düşünülüp düşünülmediğini sordu; grup düşünmediğini söyledi. Risk tablosundaki B planının da gerçekçi ve hesaplanmış olması gerekir.
- Alternatif model ve yöntem gerekçesi
  - "Model mimarisinin yeniden tasarımı" tedbiri için raporda alternatif bir model yazılıp yazılmadığını sordu. Grup, sekans tabanlı yaklaşımı koruyup mimarinin katmanlarını değiştirmeyi kastettiğini açıkladı.
  - Önerilen ağın klasik bir evrişimli sinir ağından farkının, neden diğer yöntemlerin değil de bu yöntemin seçildiğinin ve ağ yapısını gösteren ayrıntılı bir görselin yöntem bölümünde olması gerektiğini vurguladı.
- İş-zaman çizelgesinde paralellik
  - İkinci grubun çizelgesinde bütün iş paketlerinin uç uca sıralandığını, hiçbirinin paralel yürümediğini eleştirdi. Bu, zamanın kötü kullanılması demektir; örneğin hassas iniş algoritması tasarımı ile rota planlama algoritması tasarımı birlikte yürütülebilir. Gantt diyagramı konusunu araştırmalarını önerdi.

## Kısa Tekrar Notları

- Proje önerisi bölümleri: problem, literatür, özgün değer, amaç ve hedefler, yöntem, proje yönetimi, yaygın etki.
- Yöntem bölümü, seçilen yaklaşımın neden diğerlerine tercih edildiğini ve mimarinin ayrıntısını göstermelidir.
- Risk tablosu her risk için bir B planı içerir; B planının da fizibilitesi düşünülmelidir.
- İş-zaman çizelgesinde bağımsız iş paketleri paralel planlanmalıdır; peş peşe dizmek zamanı israf eder.
- Birinci projede hazır tespit + takip modellerinin çıktısı (ID, bounding box), GPS ve açı bilgisiyle sekans tabanlı modele girer; çıktı konumdur.
- İkinci projede rota planlama için statik A*/Dijkstra yerine öğrenen ve tuzaktan kaçan ARE yaklaşımı, iniş için ArUco işaretçili kamera destekli iniş seçildi.
- ArUco işaretçisi 5x5 bitlik, yani 25 bitlik bir kimlik taşır (sunumda söylendiği biçimiyle).

## Detaylı Açıklamalar

- **Birinci proje: model hattı.** Sunumda gösterilen hat (ekrandan, 00:15:00) şöyledir:

  ```text
  görüntü --> [Tespit modeli] --> [Takip modeli] --(ID, bounding box)--> [Sekans tabanlı model] --> konum
                                                     GPS, açılar, görüntü --^        ^
                                                                    (eğitim geri bildirimi)
  ```

  Tespit ve takip modelleri hazır seçilir ve değiştirilmez. Araştırılacak konular; benzer problemleri çözen farklı mimarilerin denenmesi, zamansal özellikleri vurgulayan eklentiler ve takip modelinin çıktısının sekans modeline hangi biçimde verilmesinin en uygun olduğudur. Grubun gerekçesi, video kareleri arasındaki küçük farkları işleyip anlamlı bilgi çıkarabilen model türünün sekans tabanlı modeller olduğu ve konum tahmini alanında genellikle tek görüntüyle çalışıldığıdır. Hoca transformer tabanlı zamansal modelleri sorduğunda grup, bunların genelde sabit kamerayla 3B sınırlayıcı kutu çizdiğini, kendi problemlerinin ise hareketli kamerayla tek bir nokta (konum) tahmin etmek olduğunu söyledi.

- **Birinci proje: iş paketleri ve riskler.** 24 aylık proje dört iş pakete bölündü: veri toplama ve hazırlama (10 ay; videolar toplanıp GPS verileriyle eşleştirilir, kalite ve tutarlılık kontrolü yapılır; başarı ölçütü yaklaşık 200 video), manuel konum algoritmasının geliştirilmesi (4 ay), sekans tabanlı modelin geliştirilmesi (kalan süre) ve iki yöntemin karşılaştırılması (3. paketle eş zamanlı). Son paketin başarı ölçütü, sekans tabanlı modelin manuel algoritmadan daha düşük hata vermesidir. <!-- BELİRSİZ: altyazıda veri paketinin "proje başarısındaki önemi" ve videoların uzunluk/kare birimi bozuk; slayt karesi yok. --> Risk tablosu (ekrandan, 00:20:00):

  | İP | Risk | Alınacak tedbir (B planı) |
  |---|---|---|
  | İP3 | Model eğitimi sırasında hesaplama kaynaklarının yetersiz kalması | Bulut tabanlı GPU kaynaklarının kullanılması |
  | İP4 | Sekans tabanlı modelin manuel algoritmaya göre daha düşük performans göstermesi | Model mimarisinin yeniden tasarımı ve model eğitimi için farklı veri setleri kullanılması |

  Araştırma olanakları tablosunda veri etiketleme yazılımı (görüntülerin etiketlenmesi), bilgisayar laboratuvarı (algoritma geliştirme, model eğitimi), GPS donanımları (koordinat verisi) ve GPU (modelin eğitimi ve testi) yer aldı.

- **İkinci proje: SWOT analizi** (ekrandan, 00:35:00).

  | Güçlü yönler | Zayıf yönler | Fırsatlar | Tehditler |
  |---|---|---|---|
  | Hız ve verimlilik; çevre dostu; düşük işletme maliyetleri; ulaşılması zor bölgelere erişim; görüntü izleme ve aktarma | Güvenlik sorunları; pil ömrü kısıtları; düşük manevra kabiliyeti; tehlikeyi algılama kabiliyeti | E-ticaretin hızla büyümesi; çevre dostu teslimatlara artan ilgi | Güvenlik açıkları ve siber saldırılara karşı savunmasızlık; artan ilginin rekabete yol açması; maliyet artışları |

  Zayıf yönler ve tehditler, sunumun sonundaki risk yönetimi tablosunda tedbirlerle eşleştirildi (donanım arızasına karşı simülasyon ve stres testi, pil sorunlarına karşı sürekli izleme, bağlantı kaybına karşı acil durum algoritmaları, görüntü işlemeyi etkileyen çevresel koşullara karşı yüksek çözünürlüklü kamera, engeller için gerçek zamanlı harita güncellemesi).

- **İkinci proje: ARE rota planlama.** Sunumdaki şemada (ekrandan, 00:45:00) bir "Arrangement" (düzenleme) mekanizması, ortam bilgisine göre riskleri değerlendirip "Trap-escape" (tuzaktan kaçış) ya da "Learning" (öğrenme) modülünü etkinleştirir; ikisi de "Action" (eylem) modülünü besler. Engel ya da tuzak yoksa öğrenme modülü, takviyeli öğrenmeyle Q değerlerini (sinir ağını) günceller; engel varsa tuzaktan kaçış stratejisi çalışır ve döngü yeni durumla sürer. Grup, yöntemin Rapidly-exploring Random Trees (RRT) ile Monte Carlo yöntemlerinin karışımı olduğunu ve rastgele aramayla yerel minimumlara saplanmayı önlediğini söyledi.

- **İkinci proje: hassas iniş.** Hedefe GPS ile otonom uçulur; yaklaşınca kamera ArUco işaretçisini arar. İşaretçi bulununca drone ile işaretçi arasındaki bağıl konum hesaplanıp dünya eksenine çevrilir ve pozisyon kontrolcülerine verilir. Üç kontrol aşaması vardır: işaretçinin üstüne gelene kadar pozisyon kontrolü, üstünde sabit durmak (hover) için hız kontrolü, alçalmak için irtifa kontrolü.

- **İş-zaman çizelgesi örneği ve hocanın eleştirisi.** İkinci grubun 36 aylık çizelgesinde (ekrandan, 00:50:00) her biri %20 öneme sahip beş iş paketi tamamen ardışıktır: İP1 İHA güç ve kontrol donanımlarının tasarımı (1-5. aylar), İP2 tam otonom uçuş kontrol yazılımı (6-11. aylar), İP3 rota planlama algoritması (12-17. aylar), İP4 hassas iniş algoritması (18-22. aylar), İP5 üretim ve saha testleri (23-36. aylar). Hoca, birbirine bağımlı olmayan paketlerin (örneğin İP3 ve İP4) paralel yürütülebileceğini, her şeyin uç uca dizilmesinin zaman açısından iyi bir planlama olmadığını belirtti.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
