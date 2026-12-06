# Ders 6 Çalışma Özeti

## Genel Konular

- Bilimsel yazımın yazılı olmayan kuralları
  - Önceki derste makalenin bölümleri (introduction, related work, material and methods, results, discussion) konuşulmuştu. Bu derste aynı yazıların üç ayrıntısı ele alınır: referanslar, tablolar ve grafikler.
  - Dergiler tablo ve grafiklerin içeriği hakkında çoğu zaman kısıtlayıcı bir şey söylemez; renkli ya da renksiz olması gibi biçimsel istekler olur. İçerikle ilgili kurallar büyük ölçüde yazılı olmayan kurallardır.
- Referans (atıf) neden ve nasıl verilir
  - Referans bir konuyu aydınlatmak için verilir: çalışmada birincil katkı sizin olmayan ama bakılması ya da uygulanması gereken bir yöntemin ayrıntısı, ya da üzerine iş kurduğunuz bir iddianın kaynağı ("ayrıntılar için bakınız").
  - Slayttaki kural: yalnız önemli ve yayımlanmış kaynaklar listelenir (ekrandan, 00:10:00). Yayımlanmış demek hakem sürecinden geçmiş, kabul edilmiş ve camiaya sunulmuş demektir.
  - Kabul edilmiş ama basım aşamasındaki bir makale "In press" ifadesiyle listelenebilir. Başka bir dergiye gönderilmiş, henüz kabul almamış bir makale referans gösterilemez.
  - Yayımlanmamış veri, özet, tez gibi ikincil malzemeler kaynakçayı doldurmamalıdır; gerçekten gerekliyse parantez içinde ya da dipnotta verilebilir (ekrandan, 00:10:00).
  - Web sayfası ve raporlar istisna olarak kabul görür: motivasyon için bir istatistik verirken o raporun gösterilmesi, ya da bir mikrodenetleyicinin yapılandırmasını makalede uzun uzun anlatmak yerine data sheet'ine atıf yapılması. Bütün kaynakları web sayfası ve rapor olan bir yayın ise kabul görmez.
  - Son kontrol: metinde atıf yapılan her kaynak kaynakçada, kaynakçadaki her kaynak da metinde bulunmalıdır (ekrandan, 00:10:00). Kaynakçayı kalabalık göstermek için atıf yapılmamış kaynak eklemek etik dışıdır.
- Atıfta yapılmaması gerekenler (ekrandan, 00:15:00)
  - "Handwaving reference": okuyucuyu "Smith's elegant contribution" gibi bir ifadeyle, Smith'in ne bulduğunu ve bunun sizin sonuçlarınızla ilişkisini söylemeden kaynağa göndermek. Bir kaynak atıf yapmaya değerse okuyucuya nedeni söylenmelidir.
  - Önceki çalışmaların yazarlarını aşağılamamak: "Smith (1997) did not study..." demek uygundur; "Smith (1997) totally overlooked..." ya da "ignored..." demek uygun değildir.
  - Bütün atıfları cümle sonuna yığmamak: her atıf, cümlede ilgili olduğu kısmın yanına konmalıdır.
  - Mühendislikte genellikle sıralı numaralı (ordered decimal) atıf kullanılır: metinde ilk geçen kaynak 1, sonraki 2 olur; daha önce numara almış bir kaynağa yeniden atıf yapılırsa aynı numara kullanılır.
- Tablolar
  - Aynı sonuç hem tabloda hem grafikte hem de metinde uzun uzun verilmez; birini seçmek gerekir. Metinde birkaç cümleyle söylenebilecek bilgi için tablo kullanılmaz.
  - Gereksiz tablo, özellikle sayfa sınırı olan bir konferans bildirisinde yer israfıdır ve hakemde, editörde olumsuz izlenim bırakır.
  - Örnek: Streptomyces türlerinin oksijen ihtiyacı tablosu tek bir cümleyle ifade edilebilir (ekrandan, 00:20:00).
  - İstisna: çok sayıda parametre (örneğin araçlar arası haberleşme simülasyonunda araç sayısı, alan, haberleşme mesafesi, kanal kapasitesi, yayılım modeli gibi 20 kadar parametre) tabloda toplu verilebilir.
- Tablo mu figür mü, hangi grafik tipi
  - Kesin bir kural yoktur; verinin tipi ve kullanım amacı belirleyicidir. Ölçek doğrusal ya da logaritmik yapıldığında neyin değiştiği gibi ölçütlerle karar verilir.
  - Excel gibi araçlarda çok sayıda grafik tipi vardır (ekrandan, 00:25:00); farklı tipleri denemek serbesttir.
  - Çizgi grafiği zamansal bir ilişki varsa anlamlıdır; birbirinden ayrı durumları çizgiyle göstermek yanıltıcıdır.
  - 3B grafiklere (Line 3D, Step Line 3D, Spline 3D, 3D bar stack, Manhattan bar) mesafeli olmak gerekir.
- Grafik biçimi ve özellikleri
  - Dergiler sıkıştırılmamış ve yüksek çözünürlüklü grafik ister; JPEG önerilmez, PNG (uygun PPI ile) ya da LaTeX ile çalışırken EPS kullanılır. Derginin isterlerine bakılmalıdır.
  - Grafik basılı hâlde de okunabilir olmalıdır: renkli grafik siyah beyaz basılacaksa renk seçimi önemlidir; çizgi kalınlıkları önemlidir.
  - Two column formatta grafik yarım sayfadan dar bir alana sığar; bazı formatlar iki kolona yayılmaya izin verir ama sayfa sınırı yüzünden her grafik böyle verilmez.
  - Bir grafikte çizgiler farklı işaretlerle (yuvarlak, çarpı, kare, üçgen) ayrılır; önemli konferans ve dergilerde bir grafikte altıdan fazla çizgi pek görülmez. Yedi çizgi gerekiyorsa bir şey çıkarılmalı ya da grafik bölünmelidir.
  - Eksen ölçeği algıyı yanıltacak biçimde seçilmemelidir (gazete tirajı örneği).
  - Eksen gereğinden fazla uzatılmaz: veri 0-78 arasındaysa üst sınır 80 olmalıdır, yüzde diye 100'e uzatılmamalıdır (ekrandan, 00:30:00).
  - Başlık boş bırakılabilir ama en azından kısa bir açıklama (çoğunlukla caption) ve mutlaka legend olmalıdır; birkaç çizgi varsa legend grafik içindeki boş alana konabilir.
- Grafikleri birleştirmek (ekrandan, 00:35:00)
  - İlişkili figürler (örneğin önce/sonra) tek bir bileşik figürde (a), (b), (c), (d) alt figürleri olarak verilir. Bu yer kazandırır ve okuyucu ilişkili öğeleri yan yana görür. LaTeX'te bunun için alt figür kütüphaneleri vardır.
  - Basımda genişlik önemli olduğu için figürleri yan yana değil alt alta birleştirmek çoğu zaman daha uygundur; özellikle two column formatta tek sütun hâlinde dizmek daha iyi olabilir.
- Makale gönderimi ve hakem süreci
  - Gönderim sistemleri (örneğin Elsevier'in kullandığı sistemler, ScholarOne, IEEE) ORCID ile entegre olabilir; hesap ORCID ile ilişkilendirilince bilgiler otomatik gelir.
  - Gönderimde PDF ya da kaynak dosyanın yanında başlık, yazarlar, özet gibi bilgiler ayrıca girilir; dergiye özgü istekler olabilir (Elsevier'in "Highlights" istemesi gibi).
  - Cover letter: editöre mümkünse adıyla hitap edilir; çalışma daha önce bir yerde (örneğin konferansta) yayımlandıysa bu belirtilir ve yapılan ana değişiklikler sıralanır, yayımlanmadıysa motivasyon ve katkı anlatılır; derginin kapsamı ve anahtar kelimelerle uyum da belirtilebilir (ekrandan, 00:40:00).
  - Blind review: hakem yazarları bilir, yazar hakemi bilmez. Double blind review: kimse kimseyi bilmez.
  - Akış: gönderim, editoryal kontrol (biçimsel kontrol ve baş editörün ya da alan editörünün kapsam ve nitelik değerlendirmesi), alan editörüne atama, hakem bulma (derginin hakem havuzu, yazarın önerdiği ve kara listeye aldığı hakemler), hakem değerlendirmesi, editör kararı.
  - Dört karar: minor revision, major revision, reject, accept. İlk gönderimde doğrudan accept pek olmaz.
  - Kabulden sonra yayına hazırlık için son bir editoryal kontrol (proofreading) yapılır: dilbilgisi, figür ve tablo düzeni, teşekkür kısmı, tutarsızlıklar (ekrandan, 00:45:00).
- Hakem yorumlarına cevap (ekrandan, 00:50:00)
  - Her revizyon adımında bir revision letter yazılır: genel bir yorum, ardından her hakemin ve editörün yorumlarına ayrı ayrı cevap.
  - Yorum yanlış ya da ilgisiz görünüyorsa itiraz edilebilir, ama uygun ve nazik bir dille.
  - Yorumlar birkaç kez okunmalıdır: hakemin ne demek istediğini daha iyi anlamak ve olabildiğince nesnel olmak için.
- Destek başvurusu (TÜBİTAK 1512) üzerine soru-cevaplar
  - Başvuru formu erkenden indirilip doldurulmaya başlanmalıdır; formdaki sorular uydurularak ya da bir sohbet botuna yazdırılarak doldurulduğunda laf kalabalığına döner.
  - Zayıf başvuru örnekleri: ne yapılacağı ve nasıl yapılacağı söylenmemiş, kapsam ve literatür taraması yok, dayanaksız satış öngörüleri, bölümler arası tutarsız rakamlar, somut ve ölçülebilir olmayan başarı kriterleri, yalnız yönetimsel riskler.
  - Satış hedefi başarı kriteri olamaz; ekonomik öngörü kısmında kullanılır. Başarı kriteri projenin teknik, Ar-Ge tarafıyla ilgili olmalıdır.
  - Çok genel bir proje konusu (örneğin "tıbbi görüntülerin yapay zekâyla yorumlanması") kapsam daraltılarak somut başarı kriterlerine bağlanabilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kaynakçadaki her kaynağa metinde atıf yapılmalıdır
  - Aksi, kaynakçayı kalabalık göstermek için yapılmış etik olmayan bir hareket olarak görülür.
- Yayımlanmamış (henüz kabul almamış) çalışma referans gösterilmez
  - Tek istisna kabul edilmiş ve basımda olan makaledir ("In press").
- Aynı bilgi iki kez verilmez
  - Tablo, grafik ve metinden yalnız biri seçilir; birkaç cümleyle söylenebilecek şey için tablo yapılmaz.
- Grafik basılı hâlde okunabilir olmalıdır
  - Renk, çizgi kalınlığı, işaret türü ve çizgi sayısı (en çok altı civarı) buna göre seçilir.
- Eksen ölçeği algıyı çarpıtmamalı ve gereksiz boş alan bırakmamalıdır
  - 0-78 aralığındaki veri için üst sınır 80 olur, 100 değil.
- Major revision ardından yine major revision almak çoğu zaman reject anlamına gelir
  - Major ardından minor revision ise kabule çok yakın olunduğunu gösterir.
- Hakem yorumlarına sakin ve nazik cevap verilir
  - Yorumlar ana dili İngilizce olmayan kişilerce yazıldığında yanlış anlaşılabilir; birkaç kez okumak, başka birine de okutmak faydalıdır.
- Somut ve ölçülebilir başarı kriteri
  - Kriterin parametreleri ve kısıtları açıkça yazılmalıdır; yalnız sunucu sayısını ya da işlemci hızını artırarak tutturulabilecek bir hedef başarı kriteri olmaz.

## Kısa Tekrar Notları

- Yalnız önemli ve yayımlanmış kaynaklar listelenir; kabul edilmiş ama basılmamış makale "In press" ile verilir.
- Yayımlanmamış veri, özet, tez gerekirse parantez içinde ya da dipnotta verilir.
- Web sayfası ve data sheet istisnai olarak atıf alabilir; bütün kaynakların böyle olması kabul görmez.
- Metindeki her atıf kaynakçada, kaynakçadaki her kaynak metinde olmalıdır.
- "Handwaving reference" yapılmaz; atıfın nedeni söylenir.
- Önceki yazarlar aşağılanmaz: "did not study" uygun, "totally overlooked" uygun değil.
- Atıflar cümle sonuna yığılmaz; ilgili ifadenin yanına konur.
- Mühendislikte sıralı numaralı atıf yaygındır.
- Tablo, grafik ve metinden yalnız biri; gereksiz tablo yer israfıdır.
- Çok sayıda simülasyon parametresi tabloda toplu verilebilir.
- Çizgi grafiği zamansal ilişki için; 3B grafiklerden kaçınılır.
- JPEG yerine PNG ya da EPS; derginin isterlerine bakılır.
- Bir grafikte altıdan fazla çizgi verilmez; işaret ve çizgi kalınlığı basılı okunabilirlik için seçilir.
- Eksen veri aralığına göre sınırlanır (0-78 için 80).
- Legend zorunlu; başlık yerine caption olabilir.
- İlişkili figürler (a)-(d) alt figürleriyle birleştirilir; çoğu zaman alt alta dizmek daha iyidir.
- Gönderimde cover letter yazılır; önceki yayın varsa değişiklikler sıralanır.
- Blind review: hakem yazarı bilir. Double blind: kimse kimseyi bilmez.
- Kararlar: minor revision, major revision, reject, accept.
- Revision letter: genel yorum ve her hakeme ayrı cevap; itiraz nazikçe yapılır.
- Satış hedefi başarı kriteri değildir; başarı kriteri teknik ve ölçülebilir olmalıdır.

## Detaylı Açıklamalar

- **Referansın işlevi ve yayımlanmış olma şartı.** Bir makalede referans, okuyucuyu çalışmanın dayandığı ama ayrıntısı başka yerde anlatılmış bir yönteme ya da bir iddianın ilk ortaya atıldığı yere yönlendirir. Bu yüzden kaynağın kendisinin güvenilir, yani hakem sürecinden geçip kabul edilmiş ve yayımlanmış olması beklenir. Henüz değerlendirmede olan bir makale kabul edilip edilmeyeceği bilinmediği için referans gösterilemez. Kabul edilmiş ama basımda olan makale ise "In press" diye listelenir. Web sayfaları, raporlar ve data sheet'ler bilimsel yayın değildir; yine de bir motivasyon istatistiğinin kaynağı ya da bir donanım yapılandırmasının bütün ayrıntılarını içeren belge olarak istisnai durumlarda atıf alabilir. Hoca bütün kaynakları bu türden olan bir yayının normal şartlarda kabul görmemesi gerektiğini söyler.
- **Atıf üslubu.** Slayttaki örneklerle (ekrandan, 00:15:00) üç hata gösterilir. Birincisi okuyucuyu "Smith's elegant contribution" gibi bir övgüyle kaynağa göndermek ama Smith'in ne yaptığını ve bunun bu çalışmayla ilişkisini söylememektir. İkincisi önceki çalışmayı aşağılamaktır; bir çalışmanın bir kısıtı ele almadığını söylemek olağandır, ama "tamamen gözden kaçırdı" gibi iğneleyici ifadeler bilim camiasındaki genel nezakete aykırıdır. Üçüncüsü atıfları cümle sonunda "[1][2]" ya da "1-10" gibi yığmaktır. Slayttaki doğru örnekte çoklu erişimli haberleşmeyle ilgili kısım [1]'in, sayısal mobil radyotelefonla ilgili kısım [2]'nin yanına konmuştur; böylece okuyucu cümlenin hangi parçasının hangi kaynaktan geldiğini aramak zorunda kalmaz.
- **Tablo kullanımı.** Eskiden tablo ve grafik dizgisi editoryal tarafta zahmetli bir iş olduğu için gereksiz tablolar sevilmezdi; bugün de sayfa sınırlı bir bildiride birkaç cümlelik bilgiyi büyük bir tabloya dökmek hem yer israfıdır hem de "söyleyecek bir şeyi yok, yer dolduruyor" izlenimi verir. Hoca, dört kolonun ikisinin hiç değişmediği bir tablo örneğinden ve Streptomyces türlerinin oksijen ihtiyacı tablosundan söz eder: bu tablo, aerobik koşulda dört türün, anaerobik koşulda iki türün büyüdüğünü söyleyen tek bir cümleye indirgenebilir (ekrandan, 00:20:00). Buna karşılık bir simülasyonun onlarca parametresini metinde tek tek saymak yerine tabloda toplamak okuyucunun işini kolaylaştırır. <!-- BELİRSİZ: 00:21:49 civarında gösterilen hasta yan etkileri tablosu karelerde yok; içeriği aktarılamadı. -->
- **Grafik tipi ve okunabilirlik.** Grafik tipi verinin yapısına göre seçilir; zamansal ilişki yoksa çizgi grafiği yanıltıcı olur. Gösterişli 3B grafikler çoğu zaman okunabilirliği bozar. Grafik, yalnız ekranda değil basılı sayfada da okunabilir olmalıdır; renkler siyah beyaz baskıda ayırt edilebilmeli, çizgiler yeterince kalın olmalı, çizgiler farklı işaretlerle ayrılmalıdır. Bir grafikte altıdan fazla çizgi verilmesi neredeyse hiç görülmez. Two column formatta grafik çok dar bir alana sığmak zorundadır.
- **Eksen ölçeği.** Hoca bir gazete tiraj grafiği örneği verir: bir gazetenin yaklaşık bir milyon, diğerlerinin 800 bin ve 600 bin tirajı varken ölçek, aradaki yaklaşık yüzde 20'lik farkı çok büyük gösterecek biçimde seçilmişti. Ölçek algıyı yanıltmamalıdır. Öte yandan eksen veriye göre sınırlanmalıdır: veriler 0 ile 78 arasındaysa üst sınır 80 olmalıdır; yüzde olduğu için 100'e uzatmak yüksekliğin beşte birini boşa harcar (ekrandan, 00:30:00). <!-- BELİRSİZ: Hoca örnekte logaritmik ölçek dedi; anlattığı etki (küçük farkın büyük görünmesi) daha çok eksenin sıfırdan başlatılmamasıyla oluşur. Kayıttaki grafik görülmedi. --> Derste gösterilen dokuz çizgili bir grafikte 100'den 120'ye uzanan boş alanın kaldırılmasıyla alt kısmın daha net görüldüğü bir önce/sonra karşılaştırması yapılır. <!-- BELİRSİZ: Bu grafiğin karesi yok. -->
- **Bileşik figürler.** İlişkili grafikler tek bir figürde alt figürler olarak birleştirilir; slayttaki örnekte dört alt figür (a)-(d) ve tek bir ana başlık vardır, metinde "Fig. 1(a)" gibi atıf yapılır (ekrandan, 00:35:00). Basımda genişlik önemli olduğu için alt alta birleştirme çoğu zaman yan yana birleştirmeden iyidir.
- **Gönderim ve hakem süreci.** Gönderim sistemi makaleyi tek bir dosya olarak almaz; başlık, yazar, özet bilgileri ayrıca girilir, dergiye özgü ek belgeler istenebilir ve bir cover letter yazılır. Ardından editoryal kontrol hem biçim hem kapsam açısından yapılır; makale bu aşamada kapsam dışı, o türden yayın sayısı fazla ya da yeterli derinlikte değil gerekçeleriyle geri çevrilebilir. Geçerse alan editörü hakem bulur; yazarın önerdiği ve çıkar çatışması nedeniyle kara listeye aldığı hakemler de dikkate alınır. Her turda dört karardan biri gelir. Kabulden sonra son bir editoryal kontrol ve proofreading yapılır; düşük çözünürlüklü figürlerin değiştirilmesi ya da kopmuş figür atıflarının düzeltilmesi gibi istekler gelebilir.
- **Hakem yorumlarına cevap.** Hakem yorumları bazen kırıcı gelebilir; dergi uygun olmayabilir, hakem çalışmayı tam anlamamış olabilir ya da yazar, kendi zihni boşlukları doldurduğu için anlaşılır yazdığını sanmış olabilir. Cevap sakin ve nazik bir dille, her yoruma ayrı ayrı verilir; katılınmayan noktalar gerekçesiyle açıklanır. Yorumları birkaç kez okumak ve başka birine okutmak yanlış anlamayı azaltır.
- **Başarı kriteri ve risk.** Başarı kriteri somut ve ölçülebilir olmalıdır; "açık kaynak sistemlerle entegrasyon %100" gibi neyin ölçüleceği belli olmayan ifadeler kriter değildir. Parametreler ve kısıtlar belirtilmezse, örneğin saniyede karşılanan istek sayısı sunucu eklenerek tutturulabilir. Risk analizinde herkesin yazdığı yönetimsel riskler (ekipten birinin ayrılması) yerine teknik riskler (veri seti oluşturulamaması, hizmet alınamaması, beklenen başarıya ulaşılamaması) ve bunlar için B ve C planları yazılmalıdır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
