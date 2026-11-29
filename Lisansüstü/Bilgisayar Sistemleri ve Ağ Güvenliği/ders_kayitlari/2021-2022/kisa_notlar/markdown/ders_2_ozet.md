# Ders 2 Çalışma Özeti

## Genel Konular

- Dersin bu bölümündeki yaklaşım
  - Ders lisansüstü düzeydedir; kötü amaçlı yazılım, virüs, solucan, bot gibi temel güvenlik kavramlarının bilindiği kabul edilir. Bu yüzden yönetimsel süreçler ve üst düzey konular işlenir.
  - Yönetimsel süreçler sırasıyla şu konuları kapsar: BT güvenlik yönetimi ve risk değerlendirmesi (bu ders), güvenlik kontrolleri, planları ve prosedürleri, fiziksel ve altyapı güvenliği, insan kaynakları güvenliği ve güvenlik denetimi (auditing).
- BT güvenlik yönetimine genel bakış (ekrandan, 00:35:00)
  - BT güvenlik yönetimi üç soruyu yanıtlayan resmi bir süreçtir:
    - Hangi varlıkların korunması gerekir?
    - Bu varlıklar nasıl tehdit edilir?
    - Bu tehditlere karşı ne yapılabilir?
  - Kritik varlıklar maliyet etkin (cost-effective) biçimde, yeterli düzeyde korunmalıdır. Örnek: 10 liralık bir varlık için 20 liralık önlem alınmaz; kasko ya da konut sigortası gibi düşünülebilir.
  - Korunması gereken her varlık için ayrı güvenlik risk değerlendirmesi yapılır. Bu değerlendirme, riskleri azaltmak için hangi yönetimsel, operasyonel ve teknik kontrollerin gerektiğine karar vermeyi sağlar.
  - Varlık örnekleri: kuyumcuda mücevherler, oto tamircisinde değerli aletler, üniversitede kütüphane kitapları, sınav evrakı ve kayıtlar. Tehdit örnekleri: mücevher çalınması, veri tabanındaki verilerin ifşa olması, banka kasasının soyulması.
- ISO/IEC 27000 standart ailesi (ekrandan, 00:45:00)
  - 27000:2016: bilgi güvenliği yönetim sistemlerine genel bakış ve ailede kullanılan terimler.
  - 27001:2013: belgelenmiş bir bilgi güvenliği yönetim sisteminin kurulması, uygulanması, işletilmesi, izlenmesi, gözden geçirilmesi, sürdürülmesi ve iyileştirilmesi için gereksinimler.
  - 27002:2013: bilgi güvenliği yönetimi için uygulama kuralları ve en iyi uygulama kontrolleri listesi; eski adı ISO 17799.
  - 27003:2010: bilgi güvenliği yönetim sistemi uygulama kılavuzu (başlangıçtan uygulama planlarına kadar).
  - 27004:2009: ölçme; yönetim sistemi süreç ve kontrollerinin etkinliğini ölçme ve raporlama.
  - 27005:2011: bilgi güvenliği risk yönetimi; ISO 13335-3/4'ün yerini alır.
  - 27006:2015: bilgi güvenliği yönetim sistemlerini denetleyen ve belgelendiren kuruluşlar için gereksinimler.
- BT güvenlik yönetiminin tanımı ve işlevleri (ekrandan, 00:50:00)
  - Tanım: gizlilik, bütünlük, erişilebilirlik, hesap verebilirlik, özgünlük ve güvenilirlik (reliability) için uygun düzeyleri sağlamak ve sürdürmek amacıyla kullanılan süreç.
  - İşlevleri: kurumsal BT güvenlik amaçlarını, stratejilerini ve politikalarını belirlemek; BT güvenlik gereksinimlerini belirlemek; varlıklara yönelik tehditleri belirleyip analiz etmek; riskleri belirleyip analiz etmek; uygun önlemleri (safeguard) belirlemek; önlemlerin uygulanmasını ve işletilmesini izlemek; güvenlik farkındalık programı geliştirmek ve uygulamak; olayları tespit edip yanıt vermek.
- BT güvenlik yönetim süreci
  - Planlama: girdiler kurum politikaları, yasal gereksinimler ve varlıklardır. Risk analizi yaklaşımı (temel, gayri resmi, ayrıntılı, birleşik) seçilir, kontroller seçilir, güvenlik planı ve prosedürler geliştirilir.
  - Kurulum (uygulama): kontroller kurulur, güvenlik farkındalığı ve eğitimi verilir.
  - İzleme: bakım, güvenlik uyumluluğu, değişiklik yönetimi ve olay yönetimi. Güvenlik "kur ve unut" değildir.
- Planla-Uygula-Kontrol Et-Önlem Al (PDCA) modeli (ekrandan, 01:00:00)
  - Girdiler: ilgili taraflar ve bilgi güvenliği ihtiyaçları. Çıktı: ilgili taraflar için yönetilen güvenlik.
  - Döngü: Planla, Uygula, Kontrol Et, Önlem Al ve yeniden Planla. Döngü sürekli tekrar eder.
  - Güvenlik kuralları sıkılaştıkça kullanıcı etkinliğinden ödün verilir. Örnek: yüz tanıma ya da parmak izi sistemlerinde yanlış pozitif ile yanlış negatif arasında en uygun nokta aranır.
- Kurumsal bağlam ve güvenlik politikası (ekrandan, 01:05:00)
  - İlk adım amaçlar (objectives), stratejiler ve politikaların belirlenmesidir. Amaçlar "ne istiyoruz", stratejiler "nasıl ulaşacağız", politikalar "nasıl hayata geçireceğiz" sorusuna karşılık gelir.
  - Politikalar sürekli güncellenmeli ve belli aralıklarla gözden geçirilmelidir; dış firmalara sızma testi yaptırılabilir.
  - Güvenlik politikasının ele alması gerekenler: kapsam ve amaç (iş, yasal ve düzenleyici gereksinimlerle ilişki), BT güvenlik gereksinimleri, sorumlulukların atanması, risk yönetimi yaklaşımı, farkındalık ve eğitim, personel konuları ve yasal yaptırımlar, güvenliğin sistem geliştirmeye entegrasyonu, bilgi sınıflandırma şeması, acil durum ve iş sürekliliği planlaması, olay tespiti ve ele alma süreçleri, politikanın nasıl ve ne zaman gözden geçirileceği ve değişiklik kontrolü.
  - Üst yönetim desteği en önemli unsurdur. Büyük kurumlarda güvenlik ayrı bir birim tarafından yürütülmelidir; küçük firmada tek kişi gayri resmi olarak yürütebilir.
  - Güvenlik sorumlusunun görevleri: genel gözetim ve danışmanlık, yönetimi bilgilendirme, amaç-strateji-politikaları sürdürme, olay yönetimi, farkındalık ve eğitim programları, diğer BT projeleriyle etkileşimi izleme.
- Güvenlik risk değerlendirmesi ve dört yaklaşım (ekrandan, 01:10:00)
  - Sürecin kritik bileşenidir. İdealde kurumun her varlığı incelenir, ancak bu pratikte uygulanabilir değildir; önce işin kritik bileşenleri belirlenir (egzoz emisyon ölçüm firmasında ölçüm cihazı, e-ticaret sitesinde sitenin ayakta kalması ve ödemelerin güvenliği).
  - Temel (baseline) yaklaşım: yaygın tehditlere karşı endüstride kabul görmüş en iyi uygulamalar (kapıyı kilitlemek, antivirüs kurmak). Ucuz, kolay, kolayca çoğaltılabilir; ama kuruma özel risk hesabı yoktur ve genellikle az güvenlik sağlar. Daha yapısal yaklaşımlara bütçesi olmayan kurumlar için uygundur.
  - Gayri resmi (informal) yaklaşım: analistin deneyim ve bilgisine dayanan pragmatik risk analizi. Görece hızlı ve ucuzdur, temel yaklaşımın göremediği zayıflıkları yakalayabilir; ama analiste bağlıdır, bazı riskler gözden kaçabilir. IT işi yapmayan küçük ve orta ölçekli kurumlar için uygundur.
  - Ayrıntılı (formal) risk analizi (ekrandan, 01:35:00): en kapsamlı yaklaşımdır; birden çok aşamalı resmi yapılandırılmış süreç, varlıklara yönelik tehdit ve zayıflıkların ve risklerin olasılık ve sonuçlarının belirlenmesini içerir. Zaman, kaynak ve uzmanlık maliyeti yüksektir. Yasal zorunluluk olabilir (kamu kurumları, büyük işletmeler). BT sistemleri işi için kritik olan büyük kurumlar için uygundur.
  - Birleşik (combined) yaklaşım: makul güvenliği en kısa sürede ve makul maliyetle sağlamayı amaçlar. Önce tüm sistemlere temel önlemler alınır, sonra kritik varlıklar belirlenip bunlar için ayrıntılı analiz yapılır, zamanla iyileştirilir.
- Ayrıntılı risk değerlendirme süreci (ekrandan, 01:40:00)
  - Adım 1: Değerlendirmeye hazırlık (kurumsal yönlerden türetilir).
  - Adım 2: Risk analizinin yapılması: tehdit kaynaklarını ve olaylarını belirle, zayıflıkları ve hazırlayıcı koşulları belirle, gerçekleşme olasılığını belirle, etkinin büyüklüğünü belirle, riski belirle.
  - Adım 3: Sonuçların iletilmesi. Adım 4: Değerlendirmenin sürdürülmesi (güncel tutulması).
- Bağlamın (context) belirlenmesi
  - Risk değerlendirmesinin temel parametreleri ve incelenecek varlıklar belirlenir.
  - Kurumun içinde çalıştığı yasal ve düzenleyici kısıtlar belirlenir (örnek: KVKK, hiçbir şey yapılmasa da uyulması gereken yasal zorunluluktur).
  - Risk iştahı (risk appetite, risk kaldırma kapasitesi): kurumun kabul edebileceği risk düzeyi.
  - Sektöre göre genel kurumsal risk bağlamı (ekrandan, 01:45:00): tarım, inşaat, eğitim, medya daha az savunmasız uçtadır; iletişim, perakende, imalat, kamu hizmetleri ortadadır; ulaşım, sağlık, bankacılık ve finans, devlet daha savunmasız uçtadır.
- Varlıkların belirlenmesi
  - Korunmaya ihtiyaç duyan her şey varlıktır. Temizlik hizmeti veren taşeron için iş gücü, bankada para, iletişim firmasında iletişim hizmeti, barındırma firmasında CPU ve bant genişliği.
  - Varlığı kim, ne amaçla, nasıl kullanıyor sorusu için ilgili personelle görüşülür.
- Temel terimler
  - Varlık (asset): korunması değerli kaynak.
  - Tehdit (threat): varlığa zarar verebilecek olası güvenlik ihlali.
  - Zayıflık (vulnerability): tasarımda, uygulamada ya da süreçlerde bir tehdit tarafından kötüye kullanılabilecek kusur.
  - Risk: bir tehdidin bir zayıflığı kullanarak varlığa zarar verme olasılığı ve sonucunun birleşimi; bir sayı ya da düzey olarak ifade edilir.
- Tehdit kaynakları (ekrandan, 01:55:00)
  - Doğal ("acts of God": yıldırım, sel, buzda kayıp düşme), insan kaynaklı, kazara ya da kasıtlı.
  - İnsan kaynaklı tehdit değerlendirmesinde: motivasyon (mali, politik), yetenek, kaynaklar, saldırı olasılığı ve caydırıcılık. Kurumun daha önce yaşadığı saldırılar da dikkate alınır.
- Zayıflıkların belirlenmesi (ekrandan, 02:00:00)
  - Kurumun BT sistemlerinde ya da süreçlerinde kötüye kullanılabilecek kusurlar belirlenir; bu, tehdidin kurum için uygulanabilirliğini ve önemini belirler.
  - Bir varlık için risk oluşması için tehdit ve zayıflığın birlikte bulunması gerekir.
  - Çıktı: tehdit ve zayıflıkların, nasıl ve neden gerçekleşebileceklerine dair kısa açıklamalarla listesi.
- Riskin analiz edilmesi
  - Risk = tehdidin gerçekleşme olasılığı × kuruma maliyeti. Örnek: maliyet 100.000 TL, olasılık %10 ise risk 10.000 TL'dir.
  - Kesin sayısal değer bulmak zor olduğu için genellikle nitel (kalitatif) ölçekler kullanılır: nadiren, bazen, olası, büyük olasılıkla, neredeyse kesin.
  - Mevcut yönetimsel, operasyonel ve teknik kontroller bir kontrol listesiyle incelenir, kilit personelle görüşülür.
  - Olasılık 1-5 arası beş düzeyle (Likert ölçeğine benzer), sonuç altı düzeyle derecelendirilir.
  - Sonuç (consequence) düzeyleri (ekrandan, 02:05:00): 1 önemsiz (insignificant), 2 küçük (minor), 3 orta (moderate), 4 büyük (major), 5 felaket (catastrophic), 6 kıyamet (doomsday).
  - Risk düzeyi: düşük, orta, yüksek, aşırı (extreme). Olasılık ve sonuç birlikte risk düzeyini verir.
- Risk kaydı (risk register) ve önlemler
  - Her varlık için tehdit/zayıflık, mevcut kontroller, olasılık, sonuç, risk düzeyi ve risk önceliği yazılır, risk düzeyine göre sıralanır.
  - Risk ele alma kararı (ekrandan, 02:10:00): risk düzeyi yüksek ve önlem maliyeti düşükse önlem uygulanır; risk düşük ve önlem pahalıysa ekonomik olmadığından risk kabul edilir; arada yargı gerekir.
  - Risk ele alma seçenekleri (ekrandan, 02:15:00): riski kabul etme, riskten kaçınma, riski transfer etme, sonucu azaltma, olasılığı azaltma.
- Örnek olay: Silver Star Mines (ekrandan, 02:20:00 ve 02:25:00)
  - Kurgusal küresel maden firması; ortak ve özel yazılımlardan oluşan büyük BT altyapısı, bir kısmı doğrudan sağlık ve güvenlikle ilgili, eskiden yalıtık olan sistemler artık ağa bağlı.
  - Birleşik yaklaşım seçilmiş; madencilik daha az riskli uçta ama yasal ve düzenleyici gereksinimlere tabi; yönetim orta ve düşük riski kabul ediyor.

## Hocanın Özellikle Vurguladığı Kısımlar

- Güvenlik yönetimi üç sorunun yanıtından ibarettir: hangi varlıklar, hangi tehditler, hangi önlemler. Bunlar maliyet etkin olmalıdır.
- Güvenlik "kur ve unut" değildir; sürekli izleme, güncelleme ve olay sonrası tepki planı gerekir. Olay anında kimin aranacağı, kayıpların nasıl azaltılacağı, hangi yasal adımların atılacağı önceden çıkarılmalıdır.
- En büyük yatırım farkındalıktır. Sistem %100 güvenli kurulsa bile kullanıcı zayıf parola kullanırsa ya da zararlı yazılım indirirse yatırım boşa gider; zincir en zayıf halkası kadar güçlüdür.
- Üst yönetimin ikna edilmesi güvenlik politikasının işlemesi için ilk koşuldur.
- ISO 27000 standartları ezberlenecek belgeler değil, kullanılacak kılavuzlardır; serinin genel içeriğini bilmek yeterlidir. Standartlara uyum ihalelerde istenir ve kuruma disiplin getirir.
- Risk iştahı ve kabul edilebilir risk düzeyi analiz başlamadan belirlenmelidir.
- Bütçe sınırlıysa önce en yüksek riskler en az parayla giderilmelidir.

## Kısa Tekrar Notları

- Altı güvenlik hedefi: gizlilik, bütünlük, erişilebilirlik, hesap verebilirlik, özgünlük, güvenilirlik.
- 27001: gereksinimler; 27002: uygulama kuralları (eski ISO 17799); 27005: risk yönetimi (ISO 13335-3/4 yerine).
- Süreç: planlama (risk analizi, kontrol seçimi, plan), kurulum (kontroller, eğitim), izleme (bakım, uyumluluk, değişiklik, olay yönetimi).
- PDCA: Planla, Uygula, Kontrol Et, Önlem Al.
- Dört yaklaşım: temel (ucuz, az güvenlik), gayri resmi (analiste bağlı), ayrıntılı (kapsamlı, pahalı, yasal zorunluluk olabilir), birleşik (temel önlemler + kritik varlıklara ayrıntılı analiz).
- Ayrıntılı değerlendirme dört adım: hazırlık, risk analizi, sonuçları iletme, sürdürme.
- Risk = olasılık × sonuç (maliyet). Olasılık 5 düzey, sonuç 6 düzey, risk 4 düzey.
- Risk ele alma: kabul, kaçınma, transfer, sonucu azaltma, olasılığı azaltma.

## Detaylı Açıklamalar

- BT güvenlik yönetimi, kurumun neyi neden koruduğunu açıklayan bir yönetim sürecidir. Önce korunacak varlıklar çıkarılır, sonra bu varlıklara yönelik tehditler en küçüğünden en büyüğüne kadar listelenir. Saldırganın bunlardan yalnız birini kullanması yeterlidir, bu yüzden güvenlik sorumlusu tüm olası tehditleri değerlendirmelidir. Son adımda önlemler seçilir. Varlıkların değeri ve tehditleri farklı olduğu için koruma kademeli olmalıdır: bir kuyumcuda kasadaki ziynet eşyası ile vitrindekinin tehditleri aynı değildir.
- Güvenlik hedeflerinin önemi işin türüne bağlıdır. Bir e-ticaret sitesi için erişilebilirlik, güvenilirlik ve gizlilik öne çıkar; ödeme aşamasında özgünlük sorumluluğu bankaların güvenlik altyapısına bırakılabilir. Bu yüzden yönetilecek risk, kurumun varlıklarına göre şekillenir.
- Güvenlik politikası yalnız kurumu korumayı değil, yasal ve düzenleyici zorunlulukları karşılamayı da amaçlar; örneğin verilerin kayıt altına alınması (loglama) ile ilgili düzenleyici kurumların istekleri politikada yer almalıdır.
- Risk değerlendirme yaklaşımları maliyet ve kapsam bakımından bir yelpaze oluşturur. Temel yaklaşımda herkese aynı önlem uygulanır: 10 liralık malzemesi olan dükkan ile değerli beyaz eşya satan dükkan aynı kilidi kullanır, oysa riskleri farklıdır. Gayri resmi yaklaşımda bir uzmana "hangi antivirüsü kurayım" diye danışmak gibi deneyime dayanılır. Ayrıntılı yaklaşımda varlıkların değeri, olası tehditler, gerçekleşme olasılıkları ve sonuçları resmi bir süreçle hesaplanır. Birleşik yaklaşım acil önlemleri hemen alıp kritik varlıklara zamanla ayrıntılı analiz uygular.
- Bağlamın belirlenmesinde risk iştahı belirleyicidir. Bankacılıkta para kaybı hiçbir zaman sıfır değildir; verilen her kredi geri dönmez. Eğitim sektöründe uzaktan derse kayıtsız birinin katılması ya da ders kayıtlarının internette açık hale gelmesi istenmez ama kabul edilebilir bir risk olarak görülebilir. Sektör savunmasızlık yelpazesinde sağa gittikçe (sağlık, finans, devlet) kabul edilebilir risk düşer.
- Risk, tehdidin zayıflığı kullanarak varlığa zarar verme olasılığının hesabıdır. Gizli bilginin ifşası, telefon görüşmelerinin dinlenmesi gizliliğe; mesajın ya da sırasının değiştirilmesi, veriye başka veri eklenmesi bütünlüğe; bir sitenin erişilemez olması erişilebilirliğe yönelik tehdittir.
- İnsan kaynaklı tehditlerde motivasyon (mali, politik), yetenek ve finansman önemlidir; finansman varsa yetenekli kişiler de bulunabilir. Politik motivasyona örnek olarak televizyon yayınlarının ve devlet sitelerinin ele geçirildiği güncel siber saldırılar anıldı.
- Risk düzeyinin yorumu (derste sözlü): neredeyse kesin olasılık ile kıyamet sonucu "aşırı" risk verir. Olasılık neredeyse kesinse küçük sonuçlarda bile risk yüksek olabilir. Nadir olasılıkta yalnız kıyamet düzeyi aşırı, diğerleri yüksek ya da düşük sınıflandırılabilir. Sınıflandırma kurumun belirlediği kısıtlara bağlıdır.
  <!-- BELİRSİZ: Olasılık-sonuç risk düzeyi matrisinin tamamı karelerde görünmüyor; yalnız hocanın sözlü yorumu aktarıldı. -->
- Risk kaydı örneği (derste sözlü, 02:07): üniversitenin internet yönlendiricisi için tehdit dış saldırgan, mevcut kontrol yalnız yönetici parolası (ya da yönetimin ayrı bir VLAN'dan yapılması), olasılık "olası", sonuç "orta", risk "yüksek", öncelik 1. Veri merkezi için tehdit kazara yangın ya da sel, felaket kurtarma planı yok, olasılık "pek olası değil", sonuç "büyük", risk "yüksek".
- Risk ele alma seçenekleri günlük örneklerle anlatıldı. Kabul: bir banka kredilerin bir kısmının dönmeyeceğini kabul edip maliyeti diğer müşterilerin fiyatlarına yansıtır (elektrikte kayıp-kaçak bedeli de benzerdir). Kaçınma: riskin en büyük kaynağı olan faaliyetten vazgeçmek. Transfer: arabayı otoparka çekmek, altını evde değil bankada saklamak, veri tabanını barındırma hizmetine taşımak. Sonucu azaltma: yapısal ya da kurumsal değişiklik; örneğin bütçe yoksa sunucuyu kullanılmayan saatlerde erişime kapatmak ve her gün elle yedek almak. Olasılığı azaltma: kullanıcı eğitimi ve sıkı politikalar.
- Silver Star Mines örneğinde asansör, havalandırma ve cevher taşıyan trenlerin yazılımları ağa bağlıdır; bunlara müdahale can kaybına yol açabilir. Varlıklar: SCADA düğümleri ve ağının güvenilirliği ve bütünlüğü, saklanan dosya ve veri tabanı bilgilerinin bütünlüğü, finans, tedarik ve bakım/üretim sistemlerinin erişilebilirliği ve bütünlüğü, e-posta hizmetinin erişilebilirliği, bütünlüğü ve gizliliği. Risk kaydı (ekrandan, 02:25:00):

| Varlık | Tehdit/Zayıflık | Mevcut kontroller | Olasılık | Sonuç | Risk düzeyi | Öncelik |
|---|---|---|---|---|---|---|
| SCADA düğümleri ve ağının güvenilirliği ve bütünlüğü | Kontrol sisteminin yetkisiz değiştirilmesi | Katmanlı güvenlik duvarları ve sunucular | Nadir | Büyük | Yüksek | 1 |
| Saklanan dosya ve veri tabanı bilgilerinin bütünlüğü | Bozulma, hırsızlık, bilgi kaybı | Güvenlik duvarı, politikalar | Olası | Büyük | Aşırı | 2 |
| Finans sisteminin erişilebilirliği ve bütünlüğü | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, politikalar | Olası | Orta | Yüksek | 3 |
| Tedarik sisteminin erişilebilirliği ve bütünlüğü | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, politikalar | Olası | Orta | Yüksek | 4 |
| Bakım/üretim sisteminin erişilebilirliği ve bütünlüğü | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, politikalar | Olası | Küçük | Orta | 5 |
| E-posta hizmetinin erişilebilirliği, bütünlüğü ve gizliliği | Sistemi etkileyen saldırılar/hatalar | Güvenlik duvarı, dış e-posta ağ geçidi | Neredeyse kesin | Küçük | Yüksek | 6 |

- Ders sonrası not: Hoca veri tabanı satırında olasılığı "likely" diye okudu; slaytta "Possible" (olası) yazıyor. Tabloda slayttaki değer kullanıldı.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
