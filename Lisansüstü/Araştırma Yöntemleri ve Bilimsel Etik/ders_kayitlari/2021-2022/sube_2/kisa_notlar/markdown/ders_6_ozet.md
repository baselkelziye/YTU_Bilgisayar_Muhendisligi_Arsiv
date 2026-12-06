# Ders 6 Çalışma Özeti

## Genel Konular

- Proje önerisinde motivasyon
  - Projenin tek motivasyonu "var olan bir ürünü daha ucuza yapmak" olmamalıdır. Piyasadaki firma ürünü 5 liraya satıyor olabilir, ama maliyeti çok daha düşüktür; geliştirme maliyetini yıllar önce çıkarmış, yalnız operasyon maliyeti kalmış olabilir.
  - Siz 3 liraya satıp 1,5-2 liraya mal ediyorsanız rakip fiyatı 2 liraya indirdiğinde ne yapacağınız sorusu ortaya çıkar. Rakip sırf sizi piyasadan çıkarmak için bir süre zararına satıp sonra fiyatı yeniden yükseltebilir.
  - İstisna: işi bambaşka bir yoldan yaptığınız için maliyetiniz rakibin maliyetinin çok altındaysa (ör. rakip 2 liraya mal ederken siz 25 kuruşa) bu güçlü bir motivasyondur; burada zaten bir yenilik ve Ar-Ge vardır.
- Risk planı
  - Her projede risk planı olmalıdır, ama yalnız "çalışanın işten ayrılması", "müşterinin ürünü almaması" gibi beylik risklerle sınırlı kalmamalıdır.
  - Personel riski için tedbirler: ikili çalışma, iş paketlerini kişiler arasında yedekli çalışmayı sağlayacak biçimde dağıtmak.
  - Asıl bakılması gereken teknolojik risklerdir: seçilen yöntem işe yaramazsa B planı ne; hazır veri seti gerçek veriyle örtüşmezse ya da yetersiz kalırsa ne yapılacak; hedeflenen başarım (ör. saniyede 10 bin işlem) tutmazsa buna ne yol açabilir ve nasıl düzeltilecek.
  - "Projede hiç risk yok" demek, ne yapacağının farkında olmayan biri izlenimi verir; yalnız beylik riskler yazmak da benzer bir olumsuz algı oluşturur.
- İş paketlerinin tasarımı
  - Proje bir uygulama gibi düşünülebilir: fonksiyonlara bölünür, birbiriyle ilişkili işler aynı pakette toplanır, modülerlik sağlanır.
  - Her iş paketi için yapılacak işler, girdiler, çıktılar, çıktıların nasıl değerlendirileceği ve başarının nasıl ölçüleceği, paketler arası bağlantılar, zamana yayılım ve çalışan sayısı belirlenmelidir.
- Dış kaynak kullanımı ve bütçe kuralları
  - Danışmanlık ve hizmet alınabilir, malzeme alımı zaten olacaktır; ama her destek programının bu kalemler için kuralları ve üst sınırları vardır.
  - Varsayımsal örnek: bir programda danışmanlık bütçenin %25'ini geçemiyorsa 500 bin liralık bir projede danışmana 200 bin lira ödenemez. Donanım ve hizmet alımı için de genelde ayrı sınırlar bulunur.
  - Gereksiz hizmet ya da danışmanlık alımı göze batar; gerektiği yerde alınmaması da sorun olur; her şeyin dışarıdan alınması ise olumlu karşılanmaz.
- Bütçe rakamlarının gerçekçiliği
  - Rakamlar oldukça gerçekçi olmalıdır: personel gideri, o niteliklerdeki birinin piyasada alacağı ücrete göre; sunucu alımı ya da kiralaması, işe uygun özellikteki bir sunucunun piyasa fiyatına göre; bulut hizmeti, bir sağlayıcıdan aynı hizmetin kiralanma bedeline göre belirlenir.
  - "Yuvarlak 10 bin dolar yazayım" yaklaşımı yerine piyasa araştırması yapılmalıdır.
- Başvuru formunda teknolojik doğrulama bölümü (Bölüm C)
  - Form bölümleri (ekrandan, 00:20:00 ve 00:25:00): "Bölüm C - İş Planı Kapsamında Gerçekleştirilecek Teknolojik Doğrulamaya Ait Bilgiler", altında C.1 Özet, C.2 Çıktılar ve Başarı Kriterleri, C.3 Yöntemler, C.4 İş Zaman Çubuk Grafiği.
  - Bu bölümde ürünün (yazılım, cihaz, cihaz üzerinde yazılım ya da başka bir disiplinde bir ürün) nasıl yapılacağı, çalıştığının nasıl doğrulanacağı ve ürüne nasıl gidileceği anlatılır.
  - 1512 programı bir başlangıçtır: seri üretim beklenmez, sonunda genellikle çalışan bir prototip beklenir. Seri hale getirme sonraki destek programlarıyla yapılır.
  - C.2'de çıktı ve bu çıktının düzgün çalıştığına karar verilecek ölçülebilir kriterler yazılır; C.3'te teknolojik doğrulamada kullanılacak yöntem, uygulamalar, teknik ve araçlar, varsa uyulacak standartlar açıklanır (ekrandan, 00:25:00).
- Başarı kriterlerinin seçimi
  - Hocanın uç örneği: beyin dalgalarıyla televizyonu uzaktan kontrol eden bir cihaz.
  - "Televizyonla bağlantı kuruldu mu" başarı kriteri olmaz; bu, olmazsa olmaz ve çok ilkel bir koşuldur.
  - Ölçülebilir kriterler: beyin dalgası algılama doğruluğunun en az %98 olması; en az iki farklı bağlantı yönteminin (ör. Wi-Fi, kızılötesi) desteklenmesi; 20-30 olay (sesi aç/kapat, kanal değiştir vb.) tanımlanıp bunların belirli bir kısmının başarıyla gerçekleştirilmesi; sinyal kişiden kişiye ya da dilden dile değişiyorsa belirli sayıda farklı dil ya da bölgenin desteklenmesi.
  - Kriter literatür taramasına dayanmalıdır: dalgalar dilden bağımsızsa dil desteği kriteri anlamsız olur.
- Test grubunda memnuniyetin başarı kriteri olarak kullanılması
  - Kullanılabilir, ama subjektif olduğu için "sulandırılmamalıdır"; hoca daha nesnel kriterleri tercih eder.
  - Hissedilen sıcaklık örneği: kişiler farklı sıcaklık, nem ve rüzgâr koşullarına sokulup ne hissettikleri sorulur, ortalamalardan büyük bir tablo kurulur; subjektif ama ölçümlenmiş bir değerdir.
  - İndirme sayısı gibi ölçütler uygulamanın kalitesine olduğu kadar reklam bütçesine de bağlıdır; reklama çok para harcanmış kötü oyunlar yüksek indirme sayısına ulaşabilir.
  - Gerçek kullanıcı geri bildirimi zaman alır ve olumsuz yönde yanlıdır (memnun olmayan kullanıcı yorum yazmaya daha yatkındır); bu yüzden proje süresinde ölçmek zordur.
  - Kullanıcı deneyiminin kritik olduğu bir projede test grubu zaten geliştirme sürecinde kullanılmalı, geri bildirime göre iyileştirme yapılmalıdır.
- Kelime sınırları
  - Formdaki kelime sınırları kesin sınırdır: başvuru sistemdeki metin alanına yapılır ve sınırı aşan kısım alınmaz ya da kaydedilmez.
  - Sınırı doldurmak zorunlu değildir, ama 3.000 kelimelik alana 50-100 kelime yazmak soru işareti doğurur; alanı doldurmak için alakasız şeyler de yazılmamalıdır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Proje başvurusu son dakikada ya da son haftada yazılabilecek bir iş değildir
  - Yazmaya başlandığında kafadaki fikir bulanıklaşır, nereye ne yazılacağı soruları çıkar; ne kadar erken başlanırsa o kadar avantajlıdır.
- Tek motivasyon "daha ucuz" olmamalıdır
  - Maliyet avantajı ancak işi bambaşka bir yoldan yapmaktan kaynaklanıyorsa sağlamdır.
- Risk analizi beylik risklerle geçiştirilmemelidir
  - Teknolojik riskler ve B planları yazılmalıdır; "hiç risk yok" demek olumsuz izlenim bırakır.
- Başarı kriterleri ölçülebilir ve sayısal olmalıdır
  - "Bağlandı / bağlanmadı" gibi keskin, ilkel kriterler yerine sayısal hedefler verilmelidir.
- Bütçe rakamları piyasa araştırmasına dayanmalıdır
  - Programın danışmanlık, hizmet ve donanım sınırlarına uyulmalıdır.

## Kısa Tekrar Notları

- Fiyat rekabetine dayalı motivasyon zayıftır; rakibin gerçek maliyeti fiyatının çok altında olabilir.
- Risk planı: personel riski için yedekli çalışma; asıl önemli olan yöntem, veri seti ve başarım hedefiyle ilgili teknolojik riskler ve B planları.
- İş paketleri modüler tasarlanır: işler, girdi, çıktı, başarı ölçümü, paketler arası bağlantı, zaman ve personel.
- Danışmanlık, hizmet ve donanım kalemlerinin program kuralları ve üst sınırları vardır.
- Bütçe gerçekçi olmalı; personel, sunucu, bulut hizmeti piyasa fiyatına göre yazılır.
- Bölüm C: C.1 Özet, C.2 Çıktılar ve Başarı Kriterleri, C.3 Yöntemler, C.4 İş Zaman Çubuk Grafiği.
- 1512'de beklenen çıktı genellikle çalışan bir prototiptir, seri üretim değildir.
- Başarı kriteri olmazsa olmaz bir koşul olmamalı; doğruluk oranı, desteklenen yöntem sayısı, başarılı olay sayısı gibi ölçülebilir hedefler olmalıdır.
- Test grubundaki memnuniyet subjektiftir; kullanılabilir ama tek kriter olarak zayıftır.
- Formdaki kelime sınırları kesindir; ama alanın çok az kullanılması da soru işareti doğurur.

## Detaylı Açıklamalar

- Bu ders, proje önerisi yazım sürecine yönelik bir soru-cevap oturumudur. Hoca, öğrencilerin proje başvurularını yazarken karşılaştıkları sorunları derste konuşmayı tercih eder; bir öğrencinin sorusunun cevabı başkalarının da aklındaki soruyu çözebilir. Dersin ilk kısmında hoca proje önerisiyle ilgili daha önce değinilen noktaları vurgular, ikinci kısmında öğrencilerin sorularını cevaplar.
- Motivasyon konusunda hoca birim fiyat örneğini verir. Piyasadaki firma bir ürünü 5 liraya satıyorsa bunun maliyeti 5 lira değildir, büyük olasılıkla 4, 3 hatta 2 lira bile değildir; firma geliştirme maliyetini yıllar önce çıkarmış olabilir ve yalnız operasyon maliyeti kalmıştır, bu da 1 liraya inebilir. Siz ürünü 3 liraya satıp 1,5-2 liraya mal etmeyi planlarsanız, rakip fiyatı 2 liraya indirdiğinde zor durumda kalırsınız. Rakip sırf sizi piyasadan çıkarmak için bir yıl boyunca düşük fiyattan satıp, siz battıktan sonra fiyatı yeniden yükseltebilir. Ancak siz işi bambaşka bir yoldan yaptığınız için maliyetiniz 25 kuruşa düşüyorsa, bu sağlam bir avantajdır ve içinde zaten bir yenilik vardır.
- Risk planında personel riski gerçek bir risktir (daha yüksek maaş teklif edilen çalışan ayrılabilir), ama asıl bakılması gereken teknolojik risklerdir. Yaptığınız iş benzerlerinden farklıdır ya da bilinen bir yöntemi yeni bir alana uyguluyorsunuzdur; seçtiğiniz yöntem işe yaramazsa ne yapacağınızı yazmalısınız. Hazır bir veri setiyle gerçek verinin örtüşmemesi ya da hedeflenen başarımın (ör. saniyede 10 bin işlem) tutturulamaması da bu tür risklerdir; her biri için neyin buna yol açabileceği ve alternatifin ne olduğu belirtilmelidir.
- İş paketleri, bir yazılımı fonksiyonlara bölmeye benzer biçimde modüler kurulmalıdır. Her paketin işleri, girdi ve çıktıları, çıktıların başarısının nasıl ölçüleceği, diğer paketlerle bağlantısı, zamana yayılımı ve çalışan sayısı belirlenir. Projedeki her işi ekip kendisi yapmak zorunda değildir; danışmanlık ve hizmet alınabilir, ama programın üst sınırlarına uyulmalı ve dışarıdan alınan kalemler gerekçeli olmalıdır.
- Bölüm C'deki teknolojik doğrulama, yapılacak ürünün nasıl yapılacağını ve çalıştığının nasıl doğrulanacağını anlatır. Hoca uç bir örnekle beyin dalgalarıyla televizyon kumandası yapan bir cihazı ele alır: projenin sonunda kablosu sarkan, elle ya da birkaç adet üretilmiş, kafaya takılan ve bir kanalı düşününce o kanalı açan bir prototip beklenir. Başarı kriteri olarak "televizyonla bağlantı kuruldu mu" yazmak yetersizdir, çünkü bağlantı olmadan cihaz hiç çalışmıyor demektir. Bunun yerine algılama doğruluğu (ör. en az %98), desteklenen bağlantı yöntemi sayısı, tanımlanan olaylardan başarıyla gerçekleştirilenlerin sayısı gibi ölçülebilir hedefler verilmelidir. Kanal adları ülkeden ülkeye değiştiği için "belli bir kanalı açma" yerine genel olaylar tanımlamak daha mantıklıdır.
- Test grubunda memnuniyet oranı subjektif bir ölçüttür. Hoca bunu hissedilen sıcaklık örneğiyle açıklar: farklı koşullar altında kişilere ne hissettikleri sorulur ve ortalamalar bir tabloya dönüştürülür; değer subjektif olsa da ölçümlenmiştir. Kullanıcı deneyimi elbette önemlidir, ama indirme sayısı gibi ölçütler reklam bütçesinden de etkilenir; ayrıca gerçek kullanıcı geri bildirimi proje bittikten sonra zaman ister ve olumsuz yorumlar olumlulardan daha sık yazılır. Kullanıcı deneyiminin kilit olduğu bir projede test grubu, geliştirme sırasında geri bildirim alıp iyileştirme yapmak için kullanılmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
