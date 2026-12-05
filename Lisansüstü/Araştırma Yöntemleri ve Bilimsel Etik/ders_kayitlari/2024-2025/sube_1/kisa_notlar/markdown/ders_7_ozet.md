# Ders 7 Çalışma Özeti

## Genel Konular

- Dersin yapısı
  - Dersin ilk bölümünde konuk bir anlatıcı Overleaf üzerinde LaTeX ile akademik metin (bildiri ve tez) yazımını uygulamalı gösterdi.
  - İkinci bölümde dersin hocası, akademik metinlerin (çoğunlukla makale, bazen bildiri) gönderim, hakem değerlendirmesi ve karar sürecini; sonra TÜBİTAK proje önerilerinin değerlendirme sürecini anlattı.
- Neden LaTeX?
  - Tez, makale ve bildiri yazımında akla ilk gelen Word ya da Google Dokümanlar'dır; ancak 20-30 sayfayı aşan metinlerde içindekiler, şekil ve tablo listeleri, numaralandırma ve kaynakça elle yönetilemez hale gelir.
  - LaTeX, HTML gibi bir işaretleme dilidir. Derginin ya da enstitünün şablonu hazırdır; yazar yalnız içeriği girer, biçim şablondan gelir.
  - Overleaf, LaTeX kodunun tarayıcıda yazılıp derlendiği ve PDF çıktısının görüldüğü çevrim içi bir ortamdır. Kurumsal (edu uzantılı) e-postayla üye olunması önerildi.
- Temel LaTeX yapıları (Overleaf'te gösterildi)
  - `\section{...}` ve `\subsection{...}` ile bölüm ve alt bölüm açılır; "Recompile" ile PDF güncellenir.
  - Tablo: "Insert Table" ile istenen boyutta `tabular` ortamı oluşur. Sütun belirteci `c` hücreyi ortalar, `l` sola, `r` sağa yaslar; sütun belirteçleri arasına `|` konursa dikey çizgi, satır sonlarına `\hline` konursa yatay çizgi çizilir.
  - Tablolarda başlık (caption) tablonun üstünde olmalıdır. Şekil eklemek de aynı mantıkla "Insert Figure" ile yapılır.
  - Liste `\begin{itemize} ... \item ... \end{itemize}` ile, numaralı denklem `\begin{equation} ... \end{equation}` ile yazılır.
- Yardımcı araçlar
  - Tables Generator: tablo boyutu seçilir, hücreler doldurulur, "Generate" ile LaTeX kodu üretilir (ekrandan, 00:15:00).
  - Convert Excel to LaTeX: bir Excel dosyası sürüklenerek tablo kodu elde edilir.
  - Denklem editörleri matematiksel ifadeyi görsel olarak kurup LaTeX kodunu verir.
  - LaTeX dokümantasyon siteleri (ör. başlangıç rehberleri) takılınan konular için başvuru kaynağıdır.
- Konferans şablonu ile çalışma (SIU 2023 bildiri şablonu)
  - Şablon zip olarak indirilir ve açmadan Overleaf'e "New Project > Upload Project" ile yüklenir.
  - Türkçe başlık, İngilizce başlık, özet, anahtar kelimeler (`IEEEanahtar`), abstract ve keywords alanları doldurulur (ekrandan, 00:20:00).
  - Şablondaki uyarılar okunmalıdır: bildiri başlığında ve özette sembol, özel ve matematiksel karakter kullanılmaz, atıf verilmez.
  - PDF'te bir yere çift tıklamak kodda o yere, koddaki bir yerden "go to code location in PDF" oku da PDF'teki karşılığına götürür.
  - Denklem örneği: $\lim_{x \to \infty} \exp(-x) = 0$; limitin altındaki ifade `\lim_{x \to \infty}` biçiminde, birden fazla karakter olduğu için süslü parantezle yazılır (ekrandan, 00:20:00).
  - Çok satırlı ve çok sütunlu tablolar `\multicolumn` ile kurulur.
- Kaynak gösterme (BibTeX)
  - Google Scholar'da bir yayının "alıntı yap > BibTeX" çıktısı kopyalanır ve `.bib` dosyasına yapıştırılır.
  - Kayıttaki etiket (label) kopyalanır, metinde `\cite{etiket}` ile atıf verilir.
  - Kaynakça, `.bib` dosyasındaki sıraya göre değil, metindeki ilk atıf sırasına göre otomatik numaralanır; araya yeni atıf eklendiğinde numaralar kendiliğinden güncellenir.
- Enstitü tez şablonu
  - Ana dosyada dil (`tr`/`eng`), derece (`ms`/`phd`), tez izleme komitesi raporu (`tmc`) ve kaynakça biçimi (`ieee`/`authoryear`) seçenekleri `\usepackage[tr, phd]{ytuthesis}` biçiminde verilir (ekrandan, 00:25:00).
  - `information.tex` dosyasında tez başlığı (Türkçe ve İngilizce), yazar, anabilim dalı, program, tarih, danışman, eş danışman (varsa 1, yoksa 0), jüri üyeleri, teşekkür, özet ve abstract ile anahtar kelimeler girilir.
  - İçindekiler, şekil listesi ve tablo listesi otomatik oluşur; kısaltma ve simge listeleri ilgili dosyaya eklenir.
  - Bölümler `thesisChapters` klasöründedir. Yeni bölüm dosyası oluşturmak yetmez; ana dosyada `\input{thesisChapters/5-chapter.tex}` gibi eklenmesi gerekir. Ekler de aynı yolla en sona eklenir (ekrandan, 00:35:00).
  - Şekil önce projeye yüklenir, sonra "Insert Figure > From project files" ile eklenir; genişlik (sayfanın tamamı, yarısı, çeyreği) seçilebilir.
  - Tezden üretilen yayınlar bölümü ayrı bir dosyada tutulur.
- LaTeX'e alternatif: Typst
  - Daha az kodla, daha sade yazmayı amaçlayan yeni bir işaretleme dilidir; bazı üniversiteler şablon sağlamaya başlamıştır. Örneğin bölüm başlığı `\section` yerine `=` karakteriyle açılır.
  - Akademide LaTeX hâlâ baskındır; bazı dergiler yalnız Word şablonu kullanır.
- Akademik metnin değerlendirme süreci: gönderim
  - Üç aşama vardır: gönderim (submission), hakem değerlendirmesi (review) ve son karar (acceptance/rejection) (ekrandan, 00:50:00).
  - Merkezi bir gönderim sistemi yoktur; dergiler ve konferanslar kendi yönetim sistemlerini kullanır (ör. ScholarOne Manuscripts / Manuscript Central, EasyChair). Dergi sitesi ya kendi gönderim sayfasına ya da başka bir sisteme yönlendirir.
  - Her sisteme ayrı üye olmak gerekir. ORCID kimliği bu süreci kolaylaştırır: yazar adı dergiden dergiye farklı yazılsa da (ör. kısaltılmış ad) yayınlar tek bir kimlikte birleşir.
- Gönderim hazırlığı (ekrandan, 00:55:00)
  - Giriş bilgileri oluşturulur (ORCID önerilir).
  - Form doldurulur: başlık, yazarlar, özet vb.
  - Dosyalar eklenir: metnin kaynağı ve/veya PDF'i, grafikler, tablolar (ayrı dosyalar olarak istenebilir).
  - Dergiye özgü istekler: örneğin Elsevier dergilerinde "highlights".
  - Kapak mektubu (cover letter): çalışmanın başlığı, ele aldığı konular, katkıları; daha önce bir bölümü bildiri olarak yayımlandıysa burada yeni olanın ne olduğu belirtilir. Editör hakem atamasında bunu dikkate alabilir.
- Değerlendirme süreci
  - Ön kontrol: dergi görevlileri şablona uygunluğu, istenen belgelerin eksiksizliğini ve intihal oranını (ör. Turnitin) kontrol eder; intihal yüksekse editöre bile gitmeden geri dönülür.
  - Editör: kapsamı ve etik durumu inceler; konu derginin kapsamı dışındaysa hızlıca reddedip başka dergi önerebilir. Uygunsa hakemlere gönderir.
  - Hakem önerisi: bazı dergiler yazardan hakem önerisi ister. Çıkar çatışması olan kişiler (danışman, öğrenci, yakın, eş vb.) önerilmez; literatür taramasında öne çıkan uzmanlar önerilir. Editör de bu ilişkileri kontrol eder.
  - Kör değerlendirme (blind review): hakemler yazarlardan gizlidir, ama hakemler yazarları görür. Çift kör (double blind) değerlendirmede iki taraf da birbirini bilmez (ekrandan, 01:00:00). Az kişinin çalıştığı alanlarda tek kör değerlendirme etik sorunlara açıktır.
  - IEEE konferans standartlarından biri, değerlendirmenin çift kör yapılmasıdır.
  - Hakem şunlara bakar: yenilik ve özgünlük, derginin düzeyine uygunluk, sonuçların tutarlılığı ve ikna ediciliği, metodolojinin doğruluğu, sonuçların tekrarlanabilirliği, dil, şekil ve tabloların düzeni.
- Karar türleri (ekrandan, 01:05:00)
  - Minor revision: küçük hatalar var, düzeltilirse kabul edilebilir.
  - Major revision: örneğin metodolojik hata ya da yetersiz yenilik; ek yöntem ve deneyler istenir.
  - Reject: başvurunun dergiyle ilişkisi biter, itiraz hakkı yoktur; ciddi revizyonla başka dergiye (ya da aynı dergiye yeni gönderim olarak) gönderilir.
  - Accept: basıma hazır kopya için biçim kontrolü yapılır.
  - Bazı dergilerde hakemler puan verir ve kararı editör puanlara bakarak verir. Bazı dergiler ikinci revizyon turuna izin vermez.
- Hakem yorumlarına yanıt (ekrandan, 01:10:00)
  - Her turda bir revizyon mektubu yazılır: genel bir yorum ve her hakem ile editörün yorumlarına ayrı ayrı yanıt.
  - Hem metin güncellenir hem de yapılan değişiklikler ayrı bir dosya olarak yüklenir (sol sütunda hakem yorumu, sağ sütunda yanıt).
  - Yorum yanlış ya da ilgisiz görülürse itiraz edilebilir, ama uygun ve nazik bir dille; yorumlar birkaç kez okunmalı, mümkün olduğunca nesnel olunmalıdır.
- Proje önerilerinin değerlendirilmesi
  - TÜBİTAK destekleri akademik programlar (ARDEB, ör. 1001, 1002), sanayi programları (TEYDEB, ör. 1501, 1505, 1507), uluslararası ve kamu programları olarak gruplanır.
  - 1001 paneli: öneri, alanında çalışmaları olan (derste söylendiğine göre beş) panelistlere önceden gönderilir. Panelde her başlık için her panelist görüşünü söyler, tartışılır; sonra kapalı oylamayla puan verilir ve ortalama alınır. Karar "başarılı" ya da "başarısız"dır; gerekçe metni bir raportör tarafından birleştirilir ve panelistlerin uzlaşmasıyla son hâlini alır.
  - KOBİ projelerinde hakem firmayı ziyaret edip teknik olanakları inceler; kabul edilen projeler altı aylık dönemlerle bir izleyici tarafından takip edilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- ORCID kimliği şimdiden alınmalı
  - Yazar adının farklı yazılışlarından doğan karışıklığı önler; tez yazanlar için tez tesliminde de gereklidir (derste söylendiği gibi).
- LaTeX'in asıl kazancı
  - İçindekiler, numaralar, kaynakça ve sayfa numarası kuralları otomatik sağlanır; enstitü biçim kontrolünden genellikle az düzeltmeyle geçilir.
  - Ret alınıp başka dergiye gönderilirken metin sabit kalır, yalnız şablon değişir; bu büyük zaman kazandırır.
  - Biçim kontrolü yapan kişi LaTeX bilmiyorsa Word ölçütleriyle gereksiz düzeltme isteyebilir; teslimde tezin LaTeX şablonuyla yazıldığını belirtmek yararlıdır.
- Tablo başlığı tablonun üstünde, şekil başlığı altında olur.
- Tek denemeyle başarı iddiası bir major revizyon nedenidir
  - Veri setini bir kez %90/%10 bölüp tek denemede %95 başarı raporlamak ikna edici değildir; deneyler tekrarlanmalı (ör. k-katlı çapraz doğrulama) ve sonuçların tutarlı olduğu gösterilmelidir.
- Hakeme itiraz nazik olmalı
  - Sert ifadeler kullanılırsa çalışma editör aşamasında reddedilebilir; ilgisiz yorumlar yumuşatılarak ve gerekçeyle editöre bildirilmelidir.
- Hakeme gitmek iyi işarettir
  - Ön kontrolü ve editörü geçip hakeme atanan çalışma ciddiye alınmış demektir; hakeme gitmeden dönen çalışmada ciddi eksik vardır.
- Yayın sürecinde gecikmeyin
  - Dergilerin ilan ettiği süreler ortalamadır; bazı gönderimler bir yıl ya da daha uzun bekleyebilir. Özellikle doktora öğrencileri yayına erken başlamalıdır.

## Kısa Tekrar Notları

- LaTeX bir işaretleme dilidir; Overleaf çevrim içi LaTeX editörüdür.
- `\section`, `\subsection`, `tabular` (`c`/`l`/`r`, `|`, `\hline`), `itemize`, `equation`, `\multicolumn`.
- Tablo başlığı üstte.
- Şablon zip olarak "Upload Project" ile yüklenir; şablondaki uyarılar okunur.
- Atıf: Google Scholar BibTeX > `.bib` > `\cite{etiket}`; numaralar ilk atıf sırasına göre otomatik.
- Tez şablonu: `tr`/`eng`, `ms`/`phd`, `tmc`, `ieee`/`authoryear`; yeni bölüm `\input` ile eklenir.
- Yayın süreci: gönderim > ön kontrol > editör > hakemler > karar.
- Gönderim: üyelik (ORCID), form, dosyalar, dergiye özgü istekler, kapak mektubu.
- Kör: hakem gizli, yazar görünür. Çift kör: iki taraf da gizli.
- Kararlar: minor revision, major revision, reject, accept.
- Revizyon mektubu: genel yorum + her hakeme ayrı yanıt; nazik itiraz.
- Hakem önerirken çıkar çatışması olan kişiler önerilmez.
- 1001 paneli: görüş > tartışma > kapalı oylama > ortalama > başarılı/başarısız > gerekçe.

## Detaylı Açıklamalar

- Dersin ilk yarısı, akademik yazımın aracı olan LaTeX'e ayrıldı. Uzun bir metin Word'de yazıldığında içindekiler tablosu, şekil ve tablo listeleri, bölüm ve denklem numaraları ile kaynakça numaraları elle tutulmak zorundadır; araya bir bölüm ya da kaynak eklendiğinde her şeyin yeniden düzeltilmesi gerekir. LaTeX'te bunlar derleme sırasında otomatik üretilir. Ayrıca dergiler, konferanslar ve enstitüler hazır şablon sağladığı için yazar yalnız içeriği yazar; biçim şablondan gelir.

- Overleaf'te boş bir projede `\begin{document}` altına `\section{Introduction}` ve `\subsection{...}` yazılıp derlendiğinde başlıklar PDF'te görünür. Tablo eklerken `\begin{tabular}{cc}` gibi bir tanımda her `c` bir sütunu ve o sütundaki hücrelerin ortalanacağını gösterir; `l` ve `r` sola ve sağa yaslar. Hücreler `&` ile ayrılır, satır `\\` ile biter. Dikey çizgiler sütun tanımına `|` eklenerek (`|c|c|`), yatay çizgiler her satır sonuna `\hline` eklenerek çizilir. Tables Generator sitesinde örneğin 7 sütunlu bir tablonun ilk iki satırına 1, 2 ve 3, 4 girildiğinde şu kod üretilir (ekrandan, 00:15:00):

```latex
\begin{table}[]
\begin{tabular}{lllllll}
1 & 2 &   &   &   &   &   \\
3 & 4 &   &   &   &   &   \\
  &   &   &   &   &   &   \\
...
\end{tabular}
\end{table}
```

- SIU 2023 bildiri şablonunda özet `\begin{ozet} ... \end{ozet}`, Türkçe anahtar kelimeler `\begin{IEEEanahtar} ... \end{IEEEanahtar}`, İngilizce özet `\begin{abstract}` ve İngilizce anahtar kelimeler `\begin{IEEEkeywords}` ortamlarına yazılır (ekrandan, 00:20:00). Şablonun kendi örnek denklemi $\lim_{x \to \infty} \exp(-x) = 0$ ifadesidir; LaTeX'te `\lim_{x \to \infty} \exp(-x) = 0` olarak yazılır, `\to` ok işaretini, `\infty` sonsuzu verir.

- Atıf için Google Scholar'da yayının BibTeX kaydı alınır, projedeki `.bib` dosyasına yapıştırılır ve kaydın ilk satırındaki etiket metinde `\cite{...}` içine yazılır. Tez şablonunda örneğin giriş bölümünde `\cite{tedesco2015remote}` yazılınca kaynakçada ilk sırada o yayın çıkar (ekrandan, 00:40:00). `.bib` dosyasında kaydın nerede durduğu önemli değildir; numaralama metindeki ilk geçiş sırasına göre yapılır. Word'de aynı işi yapmak için her numaranın elle güncellenmesi gerekir.

- Enstitü tez şablonunda ana dosyanın başındaki yorumlar seçenekleri açıklar (ekrandan, 00:25:00): dil `tr` ya da `eng` (varsayılan `eng`), derece `ms` ya da `phd` (varsayılan `ms`), tez izleme komitesi raporu için `tmc`, kaynakça biçimi `ieee` ya da `authoryear` (varsayılan `ieee`). Örnek kullanım `\usepackage[tr, phd]{ytuthesis}`. Kaynakça `\addbibresource{references.bib}`, ön sayfalar `\input{frontPages.tex}` ile eklenir. Dosyanın sonunda ekler `\input{thesisChapters/A-appendix.tex}` ile, tezden üretilen yayınlar ise `tmc` seçili değilken (`\ifnum\tmc=0`) `\input{publications.tex}` ile eklenir (ekrandan, 00:35:00). Yeni bir `5-chapter.tex` dosyası açmak tek başına yetmez; ana dosyaya `\input` satırı eklenmeden PDF'te görünmez.

- Dersin ikinci yarısında bir makalenin yolculuğu anlatıldı. Yazar önce derginin şablonuna uygun metni hazırlar, derginin kullandığı gönderim sistemine üye olur ve formu doldurur. Gönderimden sonra dergi görevlileri biçim, belge ve intihal kontrolü yapar. Sonra konu editörü kapsamı ve etik durumu değerlendirir; uygun bulursa derginin politikasına göre iki ile beş arası hakeme gönderir. Hakemlerin genelde bir aylık süresi olur. İlk turda minor ya da major revizyon kararı çıkarsa yazar metni düzeltir, değişiklikleri ve her yoruma yanıtını ayrı bir mektupla yükler ve ikinci tura girilir. Kabul sonrasında basıma hazır kopya için biçim yeniden kontrol edilir. Ret durumunda itiraz yolu yoktur; LaTeX ile yazılmış metin başka derginin şablonuna kolayca taşınıp yeniden gönderilir.

- Major revizyon örnekleri: metodolojik hata (örneğin makine öğrenmesinde veriyi bir kez bölüp tek denemenin sonucunu raporlamak; doğrusu tekrarlı deneyler ve k-katlı çapraz doğrulamayla tutarlılığı göstermek) ve önemli bir konuda yenilik içermeyen, eski çalışmaların bir araya getirilmesinden oluşan metin (hakem ek yöntemler isteyebilir).

- Proje değerlendirmesi akademik yayın değerlendirmesinden farklı işler. TÜBİTAK 1001'de öneri panelistlere önceden gönderilir; panelde başlık başlık her panelistin görüşü alınır ve tartışılır, sonra kapalı oylama yapılır, ortalama puanla "başarılı/başarısız" kararı verilir. Gerekçe metni panelistlerin yorumlarından bir raportörce birleştirilir ve panelistler kelime seçimine kadar uzlaşana dek düzeltilir; tek bir projenin değerlendirmesi bir buçuk-iki saat sürebilir. KOBİ ve KOSGEB gibi programlarda hakem firmayı yerinde ziyaret eder. Kabul edilen projeler altı ayda bir izleyici tarafından denetlenir.

<!-- BELİRSİZ: 1001 panelinde hocanın saydığı beş alt bölüm (özgün değer, yaygın etki, literatür, proje planlaması, fizibilite) altyazıda dağınık; 1001 formunda büyük olasılıkla dört ana ölçüt (özgün değer, yöntem, proje yönetimi, yaygın etki) vardır. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
