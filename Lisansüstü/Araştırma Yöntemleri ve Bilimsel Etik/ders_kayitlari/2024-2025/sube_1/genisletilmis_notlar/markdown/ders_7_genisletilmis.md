# Ders 7 Genişletilmiş Notu: LaTeX ile Akademik Yazım ve Makale Değerlendirme Süreci

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin Yapısı ve Neden LaTeX
- 2. Overleaf'te Temel LaTeX Yapıları
- 3. Tablo Üretme Araçları ve Dokümantasyon
- 4. Bir Konferans Şablonuyla Çalışmak
- 5. Kaynak Gösterme ve BibTeX
- 6. Enstitü Tez Şablonu
- 7. LaTeX ve Enstitü Biçim Kontrolü
- 8. Alternatif Bir İşaretleme Dili: Typst
- 9. Akademik Metnin Gönderimi
- 10. Hakem Değerlendirme Süreci
- 11. Karar Türleri ve Revizyon
- 12. Proje Önerilerinin Değerlendirilmesi
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin Yapısı ve Neden LaTeX

Ders iki bölümden oluştu. İlk yaklaşık kırk dakikada konuk bir anlatıcı, Overleaf üzerinde LaTeX ile bildiri ve tez yazımını ekranda uygulamalı olarak gösterdi. Ardından dersin hocası haftalık konuya, yani akademik metinlerin ve projelerin değerlendirme süreçlerine geçti.

Hoca, LaTeX'e neden ihtiyaç duyulduğunu şöyle açıkladı. Bir tez, makale ya da bildiri yazarken akla ilk gelen araç Word ya da Google Dokümanlar'dır. Ancak metin büyüdükçe, örneğin 20-25 sayfayı aştığında, bu araçlarla içindekiler tablosunu, şekil listesini, tablo listesini oluşturmak ve güncel tutmak çok zorlaşır. Üstelik her derginin ve her tezin kendine özgü bir biçimi vardır ve metnin bu biçime birebir uyması gerekir. Enstitünün yüksek lisans ve doktora tezleri için de bir biçim kuralı vardır; bunun Word şablonu da bulunur, ama uzun metinde yönetimi güçtür.

LaTeX bu işi pratikleştiren bir **işaretleme dilidir**; HTML nasıl bir işaretleme diliyse LaTeX de öyledir. En önemli avantajı, hangi dergiye ya da hangi teze yazılacaksa onun şablonunun baştan hazır olmasıdır. Yazar şablonu açar ve bir metin belgesine veri girer gibi içeriği yazar; biçimi şablon belirler.

**Overleaf**, LaTeX kodunun yazıldığı, derlendiği ve sonucun PDF olarak görüldüğü çevrim içi bir sayfadır. Anlatıcı Google hesabıyla giriş yaptığını gösterdi; hoca ise ileride herkesin kullanacağını, bu yüzden kurumsal (edu uzantılı) e-postayla üye olunmasını tavsiye etti. Tezli programdakiler tez ve makale yazacak, tezsiz programdakiler dönem projesi hazırlayacaktır; her durumda bu araç karşılarına çıkacaktır.

## 2. Overleaf'te Temel LaTeX Yapıları

### 2.1 Bölüm ve alt bölüm

Anlatıcı önce boş bir proje oluşturdu. `\begin{document}` satırının altına bir tez ya da yayında olduğu gibi bölümler açtı: `\section{Introduction}` ve bunun altında `\subsection{Ön inceleme}`. "Recompile" düğmesine basıldıktan sonra sağdaki PDF'te "Introduction" bölüm başlığı ve altında "Ön inceleme" alt başlığı göründü. LaTeX'te biçim ayrıca verilmez; yazının bir bölüm başlığı olduğunu söylemek yeterlidir.

### 2.2 Tablo

Overleaf'in araç çubuğundaki "Insert Table" ile istenen boyutta (örneğin 2x2) bir tablo iskeleti oluşturulur ve hücrelere veriler girilir. Oluşan `tabular` ortamının tanımında iki tane `c` harfi vardı. Anlatıcı bunu şöyle açıkladı:

- Her harf bir sütunu gösterir; iki harf, tablonun iki sütunlu olduğu anlamına gelir.
- `c` (center), o sütundaki hücre değerlerinin ortalanmasını sağlar. Yerine `l` (left) ya da `r` (right) yazılırsa değerler sola ya da sağa yaslanır.
- Hücreler `&` ile ayrılır, her satır `\\` ile biter.

Örnek olarak bir sütuna "İsim", diğerine "Soy isim" başlığı yazıp altına bir ad soyad girdi. İlk derlemede değerler yan yana ama çizgisiz göründü. Tam bir tablo görünümü için:

- Sütun tanımına `|` karakterleri eklenerek (`|c|c|`) dikey çizgiler çizilir.
- Her satır sonuna `\hline` komutu eklenerek yatay çizgiler çizilir.

Böylece kenarlıklı bir tablo elde edildi.

> **Hocanın vurgusu:** Tablolarda başlık (caption) tablonun **üstünde** olmalıdır. Anlatıcı, "Insert Table" ile gelen kodda caption satırını tablonun üstüne taşıdı; tez şablonunda da tablo başlığının yukarıda olduğuna dikkat çekti.

### 2.3 Şekil

Şekil eklemek aynı mantıkla yapılır: "Insert Figure" seçilir ve resim bilgisayardan yüklenir ya da projedeki dosyalardan seçilir.

## 3. Tablo Üretme Araçları ve Dokümantasyon

### 3.1 Tables Generator

Elle tablo kodu yazmak zahmetli olduğu için anlatıcı "LaTeX Tables Generator" sitesini gösterdi. Önce tablonun kaç satır ve kaç sütundan oluşacağı seçilir, sonra hücreler bir elektronik tablo gibi doldurulur ve "Generate" ile LaTeX kodu üretilir. Ekrandaki örnekte 7 sütunlu bir tablonun ilk iki satırına 1, 2 ve 3, 4 değerleri girilmişti; üretilen kod şuydu (ekrandan, 00:15:00):

```latex
\begin{table}[]
\begin{tabular}{lllllll}
1 & 2 &   &   &   &   &   \\
3 & 4 &   &   &   &   &   \\
  &   &   &   &   &   &   \\
  &   &   &   &   &   &   \\
  &   &   &   &   &   &   \\
  &   &   &   &   &   &   \\
  &   &   &   &   &   &
\end{tabular}
\end{table}
```

Dolu hücreler değerleriyle, boş hücreler ise bir şablon olarak görünür. Bu kod kopyalanıp Overleaf'e yapıştırılır. Tablo değiştikçe sitede düzenleyip yeniden "Generate" demek yeterlidir.

### 3.2 Excel'den LaTeX'e

"Convert Excel to LaTeX" aracında elde bulunan bir Excel dosyası sayfaya sürüklenir; araç hem tablonun nasıl görüneceğini hem de karşılık gelen LaTeX kodunu verir.

### 3.3 Dokümantasyon

Tez ya da yayın yazarken LaTeX ile ilgili birçok sorunla karşılaşılacaktır. Anlatıcı, çevrim içi LaTeX dokümantasyon sitelerini, özellikle başlangıç düzeyi için ayrıntılı konu anlatımlarını öğrenme kaynağı olarak önerdi.

## 4. Bir Konferans Şablonuyla Çalışmak

### 4.1 Şablonu yüklemek

Anlatıcı, bir konferansın (SIU 2023) LaTeX bildiri şablonunu konferans sitesinden indirdi. Şablon zip dosyası olarak gelir. Overleaf'te "New Project > Upload Project" seçilir ve zip dosyası **açılmadan** yüklenir; şablon proje olarak açılır. Şablonun başındaki tanımlar şablonun genel yapısına aittir, yazarın onlarla bir işi yoktur. Yazar `\begin{document}` altındaki gerekli alanları doldurur.

### 4.2 Başlık, özet ve anahtar kelimeler

Şablonda önce Türkçe bildiri başlığı, sonra "Title of Paper (In English)" alanı vardır. Anlatıcı Türkçe başlığa "Derin öğrenme yöntemleri ile değişim tespiti" yazıp derledi; PDF'teki başlık değişti. Aynısının İngilizcesi ikinci alana yazılır. Bu şablonda yazar adları gizlenmiş olarak ("Yazarlar Gizlenmiştir") çıkar (ekrandan, 00:20:00).

Özet ve anahtar kelimeler şu ortamlara yazılır (ekrandan, 00:20:00):

- Türkçe özet: `\begin{ozet} ... \end{ozet}`
- Türkçe anahtar kelimeler: `\begin{IEEEanahtar} ... \end{IEEEanahtar}`
- İngilizce özet: `\begin{abstract} ... \end{abstract}`
- İngilizce anahtar kelimeler: `\begin{IEEEkeywords} ... \end{IEEEkeywords}`

Şablonların içinde yazara yönelik uyarılar bulunur. Bu şablonda özetin içinde şu uyarı vardı: bildiri başlığında ve özetlerde sembol, özel ve matematiksel karakterler kullanılmamalı, atıf verilmemelidir. Anlatıcı, bu tür uyarıların okunarak alanların ona göre doldurulması gerektiğini söyledi.

### 4.3 Kod ile PDF arasında gezinme

Overleaf'te PDF üzerinde herhangi bir yere çift tıklanınca soldaki kod editörü o yerin kaynağına gider. Tersine, kodda bir yere tıklayıp "go to code location in PDF" okuna basılınca PDF'te o kısmın karşılığı gösterilir. Uzun bir metinde nerede çalışıldığını bulmak için bu çok kullanışlıdır.

### 4.4 Bölümler, listeler ve denklemler

Şablon örnek bir metin içerir: "Giriş" bölümü, "Kullanım" bölümü ve onun altında "Taslak Seçmek" alt bölümü, ardından "Kısaltmalar, Birimler" gibi bölümler. Bunlar `\section` ve `\subsection` ile kurulmuştur. Listeler şöyle oluşturulur:

```latex
\begin{itemize}
  \item birinci eleman
  \item ikinci eleman
\end{itemize}
```

Numaralı denklemler `\begin{equation} ... \end{equation}` ile yazılır. Matematiksel ifadeleri görsel olarak kurup LaTeX kodunu üreten çevrim içi denklem editörleri de vardır.

Şablondaki örnek denklem şuydu (ekrandan, 00:20:00):

$$\lim_{x \to \infty} \exp(-x) = 0$$

Anlatıcı bunun kodunu parça parça açıkladı:

- `\lim` limiti yazar. "x sonsuza giderken" ifadesi limitin altında durduğu için alt simge karakteri `_` kullanılır; alt simge birden fazla karakterden oluştuğu için süslü parantez içine alınır: `\lim_{x \to \infty}`.
- `\to` ok işaretini, `\infty` sonsuz simgesini verir.
- Ardından `\exp(-x)` gelir.

Çok satırlı ve çok sütunlu tablolar `\multicolumn` ile oluşturulabilir; tablo ortamına verilen seçenekler tablonun sayfada nerede duracağını belirler. Şablonda Türkçe karakterlerle ilgili bazı ek tanımlar da bulunur.

## 5. Kaynak Gösterme ve BibTeX

Akademik metinde bir çalışmadan yararlanıldığında, o çalışma tabii ki kendi cümlelerimizle aktarılır ve kaynak gösterilir (cite edilir). LaTeX'te bunun yolu şöyledir:

1. Google Scholar'da kaynak gösterilecek yayın bulunur; "alıntı yap" seçeneğinden **BibTeX** biçimi seçilir.
2. Gelen kayıt kopyalanır ve projedeki `.bib` dosyasına (tez şablonunda `references.bib`) yapıştırılır.
3. Kaydın başındaki etiket (label) kopyalanır.
4. Metinde atıf yapılacak yere `\cite{etiket}` yazılır.

Tez şablonunda giriş bölümündeki bir paragrafın sonuna `\cite{tedesco2015remote}` yazılınca, kaynakçanın ilk sırasında o yayın göründü (ekrandan, 00:40:00).

Önemli nokta, kaynakçadaki numaraların `.bib` dosyasındaki sıradan bağımsız olmasıdır. Yeni kayıt dosyanın en sonuna eklense bile, metinde ilk atıf yapılan kaynak 1 numara, ikincisi 2 numara olur. Sonradan metnin önceki bir yerine yeni bir atıf eklenirse bütün numaralar otomatik olarak kayar. Anlatıcı, Word'de aynı işin numaraları tek tek düzeltmeyi gerektirdiğini hatırlattı.

## 6. Enstitü Tez Şablonu

### 6.1 Şablonu edinmek ve ana dosya

Enstitünün sitesinde mezuniyet ve tez yazım kuralları başlığı altında LaTeX tez şablonunun güncel hâli bulunur. Bu şablon da indirilip "Upload Project" ile Overleaf'e yüklenir.

Ana dosyanın (`main.tex`) başında tez parametreleri yorum olarak açıklanmıştır (ekrandan, 00:25:00):

```latex
\documentclass[a4paper,12pt,oneside,openany]{book}

% Language Option: "tr" or "eng"            (default: "eng")
% Degree Option: "ms" or "phd"              (default: "ms")
% For Thesis Monitoring Committee Report: "tmc"
% Bibliography Option: "ieee" or "authoryear"  (default: "ieee")

% Example:  \usepackage[tr, phd, tmc]{ytuthesis}
%           \usepackage[eng, ms]{ytuthesis}
%           \usepackage[tr, ms, authoryear]{ytuthesis}

\usepackage[tr, phd]{ytuthesis}

\addbibresource{references.bib}

\begin{document}
\input{frontPages.tex}
...
```

Anlatıcı bunu şöyle özetledi: doktora tezi için `phd`, yüksek lisans tezi için `ms` yazılır; tez İngilizce yazılıyorsa `eng`, Türkçe yazılıyorsa `tr` seçilir. Tez izleme komitesi raporu hazırlanıyorsa `tmc` seçeneği eklenir. Kaynakça biçimi numaralı (`ieee`) ya da yazar-yıl (`authoryear`) olabilir.

### 6.2 `information.tex`: tez bilgileri

Ön sayfalar (`frontPages.tex`) ile yazarın bir işi yoktur. Bütün kişisel ve kurumsal bilgiler `information.tex` dosyasına girilir:

- Tez başlığının Türkçesi ve İngilizcesi (örnekte "Değişim Tespiti" ve "Change Detection"),
- Yazarın adı soyadı,
- Anabilim dalı ve program (Türkçe ve İngilizce),
- Tez tarihi,
- Eş danışman bayrağı: yorum satırında açıklandığı gibi eş danışman varsa 1, yoksa 0 yazılır; 0 ise eş danışman alanları hiç doldurulmaz,
- Danışmanın unvanı ve adı,
- Jüri üyeleri: her biri için unvan ve ad (`\memberii`, `\memberiii` gibi) ile üniversite (`\memberiiUni` gibi) (ekrandan, 00:30:00).

Derlendiğinde bu bilgiler kapak sayfasında ve jüri sayfasında görünür; doktora tezi seçildiyse kapakta "Doktora Tezi" yazar (ekrandan, 00:45:00).

Aynı dosyada teşekkür metni (`\acknowledgementText`), İngilizce özet (abstract) ile İngilizce anahtar kelimeler ve Türkçe özet ile Türkçe anahtar kelimeler bulunur. Örnek metin olarak "Lorem ipsum" doldurulmuş alanların yerine yazarın kendi metni yazılır. Tez bir projeyle desteklendiyse destek bilgisi ilgili alana yazılır; destek yoksa o kısım silinir.

### 6.3 Otomatik listeler

İçindekiler sayfası otomatik oluşur; yeni bir bölüm (chapter) ya da alt bölüm (section) eklendikçe kendiliğinden güncellenir. Kısaltma listesi ve simge listesi için yazar kendi kısaltmalarını ilgili yere ekler; PDF'te "Kısaltma Listesi" ve "Simge Listesi" sayfaları alfabetik bir tablo olarak oluşur (ekrandan, 00:30:00 ve 00:35:00).

### 6.4 Bölümler ve ekler

Bölümler `thesisChapters` klasöründedir (`1-chapter.tex` ... `4-chapter.tex`, `A-appendix.tex`). Örneğin birinci bölüm `\chapter{\intro}` ile başlar, altında `\section{Sub-Title}` vardır ve teoremlerin, şekillerin, denklemlerin nasıl yazılacağına dair örnekler içerir. Şablonda yeni paragraf için iki kez Enter'a basılması gerektiği de not edilmiştir (ekrandan, 00:40:00). Denklemler `equation` ortamında otomatik numaralanır.

Yeni bir bölüm eklemek isteyen yazar "New File" ile `5-chapter.tex` gibi bir dosya oluşturur. Ancak dosyaya yazılanlar PDF'te **görünmez**; çünkü ana dosyanın bu dosyayı içermesi gerekir. Ana dosyada diğer bölümlerin yanına

```latex
\input{thesisChapters/5-chapter.tex}
```

satırı eklenince bölüm teze girer. Ekler de aynı yolla eklenir; yeni bir ek için `B-appendix.tex` oluşturulup ana dosyada en sona `\input` ile eklenir ve tezin en sonunda görünür (ekrandan, 00:35:00).

### 6.5 Şekiller ve tezden üretilen yayınlar

Teze görüntü eklemek için resim önce projenin `images` klasörüne yüklenir, sonra "Insert Figure > From project files" ile seçilir. Burada görüntünün PDF'te sayfa genişliğinin tamamını mı, yarısını mı, çeyreğini mi kaplayacağı seçilebilir.

Anlatıcı, yüksek lisans yapanlardan bile tez sürecinde en az bir bildiri yapmalarının istendiğini belirtti. Ana dosyanın sonunda "Publications From Thesis" kısmı vardır: `tmc` seçili değilken (`\ifnum\tmc=0`) `publications.tex` dosyası tezin sonuna eklenir (ekrandan, 00:35:00). Yapılan bildiri ve makaleler buraya yazılır.

## 7. LaTeX ve Enstitü Biçim Kontrolü

Anlatımın sonunda bir öğrencinin sorusu üzerine (bkz. Örnek Sorular) enstitü şablonunun güncellenme sıklığı ve biçim kontrolü konuşuldu. Şablon belirli bir takvime göre değil, düzensiz olarak güncellenir: şablonda bir hata bulununca düzeltilir, enstitü kaynakça biçimi gibi yeni gereksinimler getirince yeni sürüm çıkar, gereksiz olduğu anlaşılan gereksinimler geri alınınca yine sürüm değişir. Bu yüzden her zaman en güncel şablon indirilmelidir.

Hoca, tezlerin teslim sürecini de açıkladı. Yüksek lisans ve doktora tezleri jüriden geçtikten sonra enstitünün çevrim içi sistemine yüklenir ve şablon kontrolü için üniversitede çalışan bir araştırma görevlisine rastgele gönderilir. LaTeX ile yazılmış tezler genellikle çok az düzeltmeyle ya da hiç düzeltme gerekmeden bu aşamayı geçer; çünkü içindekiler ve şekil listeleri elle düzeltilmez. Word ile yazılan tezlerde sorun çıkma olasılığı daha yüksektir. Örneğin ilk sayfalarda sayfa numarası görünmemesi, belirli bir sayfadan sonra Roma rakamlarıyla, ana metinde ise Arap rakamlarıyla numaralandırma gibi kuralları LaTeX şablonu otomatik sağlar.

Ancak kontrol eden kişi LaTeX bilmiyorsa, PDF'i Word şablonuyla karşılaştırıp (örneğin kapakta iki satır arasındaki boşluk miktarının Word şablonuyla birebir tutmaması gibi) çok sayıda gereksiz düzeltme isteyebilir. Hoca, bu nedenle teslim sırasında tezin LaTeX şablonuyla yazıldığının belirtilmesini önerdi.

## 8. Alternatif Bir İşaretleme Dili: Typst

Hoca, LaTeX'in de kendi içinde zorlukları olduğunu belirterek **Typst** adlı daha yeni bir işaretleme dilini gösterdi. Amaç, yazanın daha az kod yazarak daha sade biçimde rapor hazırlayabilmesidir. Son birkaç yılda gelişen bir projedir ve Amerika ve Avrupa'daki bazı üniversiteler şablonlarını bu dilde sağlamaya başlamıştır; sitesinde şablon sayfası bulunur. Örneğin LaTeX'te `\section` ile açılan bir başlık Typst'te satır başına yalnız `=` karakteri konularak açılır.

Hoca, yine de bu alanda LaTeX'in baskın olduğunu, birçok derginin ve kurumun LaTeX şablonunun bulunduğunu söyledi. Bazı dergiler ise eskidir ve yalnız Word şablonu kullanır. Özellikle doktora yapacak ve makale yazacak öğrencilere bu farklı çözümleri araştırmalarını tavsiye etti.

## 9. Akademik Metnin Gönderimi

### 9.1 Neler değerlendirilir?

Hoca konuya değerlendirmeye tabi tutulan metinlerin çeşitliliğiyle başladı. TÜBİTAK destekleri kendi içinde gruplanır: akademik programlar (1001, 1002 gibi; ARDEB), sanayi programları (1501, 1505, 1507 gibi; TEYDEB), uluslararası destek programları ve kamu destekleri. Örneğin 1507 KOBİ'ler için bir başlangıç programı, 1505 üniversite-sanayi iş birliği programı, 1501 ise sanayideki daha gelişmiş Ar-Ge projeleri içindir. Benzer değerlendirme süreçleri KOSGEB, Sanayi Bakanlığı ve kalkınma ajansları için de geçerlidir. Ancak akademisyenlerin en çok uğraştığı değerlendirme akademik metinler, yani bildiri ve makalelerdir. Dersin bu bölümünde "akademik metin" denince büyük çoğunlukla makale düşünülmelidir.

> **Ek bilgi (derste anlatılmadı):** ARDEB, TÜBİTAK Araştırma Destek Programları Başkanlığı; TEYDEB ise Teknoloji ve Yenilik Destek Programları Başkanlığıdır. Hoca kısaltmaları "Ardep" ve "T-DEP" diye andı; kurum adları büyük olasılıkla bunlardır.

### 9.2 Sürecin üç aşaması

Slayttaki ana hat şöyleydi (ekrandan, 00:50:00):

- **Submission (gönderim):** yönetim sistemleri, kullanıcı bilgilerinin yönetimi, hazırlık.
- **Review process (değerlendirme süreci):** süre, revizyon türleri, revizyonların ele alınışı.
- **Final decision (son karar):** kabul, ret.

Gönderimden önce hedef derginin şablonu indirilmiş, metin LaTeX ya da Word'de bu şablona uygun olarak yazılmış ve içerik tamamlanmış olmalıdır.

### 9.3 Gönderim sistemleri

Makalelerin gönderileceği merkezi bir sistem yoktur. Her derginin üye olduğu bir yönetim sistemi vardır ve yükleme genellikle oraya yapılır. Konferanslar da benzer sistemler kullanır; örneğin ulusal bir konferans önceden EasyChair sistemi üzerinden yönetilirken o yıl Microsoft'un bir sistemine geçmişti. Birçok dergi ortak bir sistem kullanır. Bunlardan biri Manuscript Central'dır: yazarın çalışmasını yüklediği, çalışmanın önce editöre sonra hakemlere atandığı, karar sonucunun görüldüğü ve karşılıklı yazışmaların yapıldığı çevrim içi bir sistemdir. Hoca bir başka örnek olarak ScholarOne Manuscripts'i andı ve IEEE'nin de bunu kullandığını söyledi.

> **Ders sonrası not:** Hoca Manuscript Central'ı Thomson Reuters'ın, ScholarOne Manuscripts'i Clarivate Analytics'in sistemi olarak iki ayrı sistem gibi anlattı. Büyük olasılıkla ScholarOne Manuscripts, Manuscript Central'ın sonraki adıdır; sistem önce Thomson Reuters'a aitti, 2016'da bu birimin ayrılmasıyla Clarivate'e geçti. Altyazıda "Tyler Francis" diye geçen yayınevi Taylor & Francis'tir.

Bir dergiye gönderim yapmak isteyen yazar ya derginin kendi sitesindeki çevrim içi gönderim bölümüne ya da başka bir web sayfasına yönlendirilir.

### 9.4 Kullanıcı bilgileri ve ORCID

Gönderim sistemine önce üye olmak gerekir. Hoca bunu alışveriş sitelerine benzetti: her birine ayrı ayrı üye olmak gerekir. Üstelik bir yayını kabul ettirmek için bazen birkaç farklı yere göndermek gerekir; bir yerden ret alınır, başka bir yere gönderilir. Bu meşakkatli bir süreçtir.

Bu süreci kolaylaştıran **ORCID** kimliğidir (ekrandan, 00:55:00, "Using ORCID simplifies the process"). Dünyanın her yerinde kullanılan bir sistemdir. Hoca, tez yazan yüksek lisans ve doktora öğrencilerinin tezlerini teslim etmeden önce bu kimliği alıp YÖK sistemine kaydetmeleri gerektiğini, tez yazmayacakların da ileride yayınlarını kolayca yönetebilmek için şimdiden kayıt olmalarını söyledi.

Hoca bunu iki adlı bir kişi örneğiyle açıkladı: bir dergi şablonu gereği adın baş harfiyle ("A. Soyad"), başka bir dergi tam adla yazılmasını isteyebilir. Ad nasıl yazılırsa yazılsın gönderimle birlikte yazarın ORCID kimliği de dergiye iletildiği için sonraki süreç bu kimlik üzerinden sağlıklı yürür.

### 9.5 Gönderim formunun hazırlanması

Slayttaki hazırlık adımları şunlardı (ekrandan, 00:55:00):

- Giriş bilgileri oluşturulur (ORCID kullanmak süreci kolaylaştırır).
- Formlar doldurulur: başlık, yazarlar, özet vb.
- Dosyalar eklenir: metnin kaynağı ve/veya PDF'i, grafikler, tablolar.
- Dergiye özgü istekler karşılanır; örneğin Elsevier dergilerinde "highlights".
- Kapak mektubu (cover letter) hazırlanır.

Sisteme giriş yapıldıktan sonra çoğu dergide bir form çıkar. Çalışmanın başlığı yazılır; yazarlar ayrı ayrı metin kutularına, kaç yazar varsa o kadar eklenir. İngilizce özet (Türkçe dergide özet) ayrı bir alana kopyalanır. Form ne istiyorsa eksiksiz doldurulmalıdır. Ek olarak metnin kendisi (Word ya da PDF hâli) yüklenir. Bazı dergiler metindeki görselleri ve tabloları ayrı dosyalar olarak da ister; bu durumda metindeki her görsel ayrıca bir resim dosyası olarak kaydedilip zip ya da istenen biçimde yüklenir. Bazı dergiler çalışmanın öne çıkan noktalarını (highlights) ayrı bir ek dosya olarak ister.

### 9.6 Kapak mektubu

Bazı dergiler bir kapak mektubu (cover letter) ister; bu tamamen derginin yayın politikasına bağlıdır. Mektupta "derginize şu başlıklı çalışmayı gönderiyorum" denir, çalışmanın ele aldığı konular, içindeki figür sayısı gibi bilgiler ve hangi bölümde nelerden bahsedildiği kısaca özetlenir.

Çalışmanın bir kısmı daha önce bir yerde, örneğin bir konferans bildirisi olarak yayımlandıysa bu mektupta belirtilmelidir: "Bu çalışmanın bir alt kümesini daha önce şurada yaptım; burada yeni olan şudur." Çalışma ilk kez sunuluyorsa katkıları kısaca yazılır. Editör, hakem atarken ya da ilk değerlendirmeyi yaparken bu "özetin özetini" dikkate alabilir. Her dergi kapak mektubu istemez, ama istenirse böyle bir kapsam mektubu yazılmalıdır.

## 10. Hakem Değerlendirme Süreci

### 10.1 Ön kontrol

Gönderilen çalışma "under review" sürecine girer ve bu süreç kendi içinde basamaklıdır. Derginin başındaki editör gelen her makaleye anında bakmaz; önce dergi görevlileri biçimsel bir eleme yapar:

- Yayın şablona uygun yüklenmiş mi?
- İstenen ek belgeler yüklenmiş mi?
- Turnitin gibi bir sistemle ölçülen intihal oranı kabul edilebilir sınırlar içinde mi?

İntihal oranı çok yüksekse çalışma editöre ya da hakemlere atanmadan geri döner ve yeniden yüklenmesi istenir. Unutulan bir belge varsa tamamlanması istenir.

### 10.2 Editör

Ön kontrolü geçen çalışma, derginin o konudan sorumlu editörüne gönderilir; editör hakemlerin üstünde bir denetleyici gibidir. İlk metni teslim alan görevliler biçimi ve intihali kontrol etmiştir ama içeriği değerlendirecek uzmanlıkta değildir. Editör ise çalışmanın kapsamına ve etik bir sorun olup olmadığına bakar; biçimi de kendi açısından yeniden ve biraz da içerik yönünden inceler.

Sık rastlanan bir durum şudur: bir dergiye gönderilen çalışmaya editörden kısa sürede "bu çalışma derginin konusuyla ilgili değildir, şu şu dergilere gönderebilirsiniz" yanıtı gelir. Hoca bunu, süreci uzatmayan iyi bir uygulama olarak niteledi. Editör çalışmayı hızlıca reddedebilir ya da derginin politikasına göre iki, üç, dört ya da beş hakeme gönderir.

> **Hocanın vurgusu:** Bir çalışmanın hakeme atanması, birçok kontrolden geçtiğini ve ciddi biçimde değerlendirileceğini gösterir; bu iyi bir işarettir. Hakeme gitmeden geri dönüyorsa çalışmada ciddi eksikler vardır.

### 10.3 Hakem önerisi ve çıkar çatışması

Bazı dergiler yazardan olası hakemleri önermesini ister, çünkü uzman bulmak her zaman kolay değildir. Editör, önerilen hakemlere (suggested reviewers) ya da yazarın istemediği kişilere (blacklist) bakarak çalışmayı farklı kişilere de gönderebilir.

Hakem önerirken dikkat edilmesi gereken şey çıkar çatışmasıdır: yazarın yakını, danışmanı, öğrencisi gibi ilişkisi olan kişiler önerilmemelidir. Önerilecek kişiler literatür taramasından çıkar; o alanda yayınları olan yazarlar zaten bellidir ve literatür taramasıyla uyumlu olarak onlar önerilir. Editörler de önerilen hakemle yazar arasında danışmanlık, evlilik ya da başka bir organik bağ olup olmadığına bakar; böyle bir durumda o kişi hakem olarak atanmaz.

### 10.4 Kör ve çift kör değerlendirme

Hoca, eskiden bazı sistemlerde hakem atamalarının yazar tarafından görülebildiğini, bunun etik kurallara aykırı olduğu için zamanla değiştirildiğini anlattı. Bugün iki yaklaşım vardır (ekrandan, 01:00:00):

| Yaklaşım | Hakemler yazardan gizli mi? | Yazarlar hakemden gizli mi? |
|---|---|---|
| Kör değerlendirme (blind review) | Evet | Hayır, hakemler yazarları görür |
| Çift kör değerlendirme (double blind review) | Evet | Evet, yazar adları da gizlenir |

Hakemlerin yazardan gizlenmesi olması gereken en temel şeydir: yazar, çalışmasını kimin değerlendireceğini bilirse çok sorunlu durumlar ortaya çıkabilir. Kör değerlendirme açık değerlendirmeden iyidir, ama hakemler yazarları gördüğü için sorunlu tarafları vardır. Özellikle çok az kişinin çalıştığı dar bir alanda etik olmayan durumlarla karşılaşma olasılığı artar. Çift kör değerlendirmede kimse kimseyi bilmez.

IEEE'nin bir konferansın bildirilerinin IEEE'de yayımlanıp yayımlanmayacağına dair standartları vardır; bunlardan biri, bütün değerlendirme sürecinin çift kör yapılmasıdır. Diğer şartlar da sağlanıyorsa konferans IEEE standartlarına uygun sayılır. Dersin başında görülen konferans şablonunda yazar adlarının "Yazarlar Gizlenmiştir" diye çıkması da bununla ilgilidir.

### 10.5 Hakem neye bakar?

İlk değerlendirme turunda çalışmanın özetinden sonucuna kadar tüm içeriği şu açılardan incelenir:

- Bir yenilik içeriyor mu? Ele alınan problem ya da önerilen yöntem özgün mü?
- Bu dergide yayımlanmaya değer mi?
- Elde edilen sonuçlar tutarlı ve ikna edici mi?
- Kullanılan yöntemin metodolojisi doğru mu, çalışma düzgün yapılmış mı?
- Önerilen yöntem yeniden denendiğinde aynı ya da benzer sonuçlar elde edilebilir mi (tekrarlanabilirlik)?
- Dil bilgisi, şekillerin ve tabloların düzeni.

Hakemlere belirli bir süre verilir; örneğin değerlendirmenin bir ay içinde bitirilmesi istenir. Genellikle üç hakem olur; çok ciddi dergilerde ya da konferanslarda beş ya da yedi kişilik komiteler olabilir.

## 11. Karar Türleri ve Revizyon

### 11.1 Dört temel karar

Slayttaki temel karar türleri şunlardı (ekrandan, 01:05:00):

- **Minor revision:** Çalışmada çok küçük hatalar vardır; bunlar düzeltilirse kabul edilebilir. Bu bir ara karardır. Amacı çalışmayı tamamen "öldürmemek", yazarların emeğini boşa çıkarmamak ve süreci kısaltmaktır.
- **Major revision:** Ciddi eksikler vardır ama çalışma kurtarılabilir (örnekler aşağıda).
- **Reject:** Yüklenen çalışmanın dergiyle bir ilişkisi kalmaz. İtiraz hakkı yoktur. Ya başka bir dergiye gönderilir ya da ciddi bir revizyondan sonra aynı dergiye yeni bir gönderim yapılır.
- **Accept:** Çalışma kabul edilmiştir; basım sürecine geçilir.

Bu dört karar türü her dergide aynen bulunmaz. Bazı dergiler hakemlerden yüzlük ölçekte puan ister; editör bu puanlara bakarak minor revision, major revision, kabul ya da ret kararını kendisi verir.

Minor ya da major revizyon kararı çıkarsa düzeltilen çalışma ikinci kez değerlendirmeden geçer. Bazı dergilerin üçüncü ya da daha fazla tura tahammülü yoktur: yalnız bir revizyon hakkı verilir ve istenenler yapılmamışsa ikinci tura bile izin vermeden doğrudan ret verilebilir.

Kabul edilen çalışma için basıma hazır kopya hazırlanırken derginin biçimine uyum daha ayrıntılı kontrol edilir; ufak tefek hatalar mutlaka olur ve editör düzeltmeleri yapılır.

Ret alan bir çalışma ciddi revizyonla aynı dergiye yeniden gönderilirse dergi buna bazen önyargıyla bakabilir ("bunu zaten daha önce reddetmiştik"); hakeme atamadan önce dikkatli bir inceleme yapıp yeniden reddedebilir.

### 11.2 Major revizyon örnekleri

Hoca iki örnek verdi:

1. **Metodolojik hata.** Makine öğrenmesinde veriler alınır, eğitim ve test olarak bölünür, k-katlı çapraz doğrulama yapılır, yöntemler uygulanır ve sonuçlar belirli ölçütlerle karşılaştırılır. Bu işlemlerde ciddi bir hata revizyon nedenidir. Çok yapılan bir hata şudur: veri seti bir kez %90 eğitim, %10 test olarak ayrılır ve tek denemeyle "%95 başarı bulundu" denir. Elde edilen başarı tek bir denemeyle ikna edici biçimde gösterilemez; deneyin tekrarlı yapılması ve deneyler arasında tutarlı sonuç bulunduğunun gösterilmesi gerekir.
2. **Yetersiz yenilik.** Çok eski çalışmalar bir araya getirilmiş, hiçbir yenilik içermeyen bir çalışma gönderilmiştir, ama ele alınan konu önemlidir. Hakemler "şu şu yöntemler de eklenirse belki kabul edilebilir" diyebilir.

> **Ek bilgi (derste anlatılmadı):** k-katlı çapraz doğrulamada veri k eşit parçaya bölünür; her turda bir parça test, kalanlar eğitim için kullanılır ve k turun sonuçlarının ortalaması ile yayılımı raporlanır. Böylece sonucun tek bir rastgele bölmeye bağlı olmadığı gösterilir.

### 11.3 Hakem yorumlarına yanıt

Slayttaki öneriler şunlardı (ekrandan, 01:10:00):

- Her değerlendirme turu için bir revizyon mektubu yazılmalıdır: genel bir yorum yazılır ve her hakemin ve editörün yorumlarına ayrı ayrı yanıt verilir.
- Bir yorumun doğru ya da ilgili olmadığı düşünülüyorsa itiraz etme şansı her zaman vardır; ancak bu uygun ve nazik bir şekilde yapılmalıdır.
- Yorumları birkaç kez okumak her zaman iyidir: hakemin ne demek istediği daha iyi anlaşılır ve mümkün olduğunca nesnel olunur.

Minor ya da major revizyonda hakemler "şu eksik", "bu neden böyle", "burada yanlış yazılmış", "şu yazılabilirdi, neden yazılmamış" gibi yorumlar yapar. Yazar hem metnin aslını düzeltir hem de yaptığı değişiklikleri ayrı bir PDF ya da Word dosyası olarak sisteme yükler. Hoca, daha önceki bir derste gösterdiği bir tabloyu hatırlattı: sol sütunda hakemlerin yorumu, sağ sütunda bunlara verilen yanıt bulunur. Her yorum yerli yerince yanıtlanmalıdır.

Yorumlar yanlış ya da ilgisiz görüldüğünde genellikle fazla şans yoktur, ama itiraz edilebilir. Ancak "bu hakem konuyu bilmiyor" tarzında sert ifadeler kullanılırsa çalışma bu yüzden editörde takılıp hakemlere bile gitmeden reddedilebilir. İlgisiz yorumlar yumuşatılarak, gerekçeleriyle ve olabildiğince nazik bir dille editöre iletilmelidir. Örneğin bir hakem metinde açıklanmış bir konuyu "hiç açıklanmamış" diye eleştirmişse ve diğer hakemlerden böyle bir eleştiri gelmemişse, bu durum uygun bir dille editöre aktarılabilir; konuya hakim bir editör o değerlendirmenin etkisini azaltabilir.

### 11.4 Ret sonrası ve süreler

Ret alındığında çalışma başka bir dergiye gönderilir. LaTeX'in kolaylığı burada ortaya çıkar: yazılan metin sabittir, yalnız biçim değişir. Kod parçaları yeni derginin şablonuna taşınıp uygun hâle getirilir ve süreç yeniden başlar.

> **Hocanın vurgusu:** Özellikle doktora öğrencileri yayın konusunda gecikmemelidir. Dergiler sitelerinde bir ya da iki ayda yanıt vereceklerini, yayınların ne kadar sürede basıma hazır hâle geldiğini ve DOI aldığını yazar; ama bunlar ortalamalardır. Örneğin bin gönderimin dokuz yüzü gerçekten bir ay içinde sonuçlansa bile kalan yüzün içinde bir yıl ya da daha uzun bekleyenler vardır. Hakemlerin ve editörlerin karar vermek için yeterince vakit ayıramaması gibi insan kaynaklı etkenler çok belirleyicidir.

Hoca, çoğu web sitesinde "Submit manuscript" gibi bir menü bulunacağını ve ilk gönderimlerde danışmanların yardımcı olacağını da ekledi.

## 12. Proje Önerilerinin Değerlendirilmesi

### 12.1 TÜBİTAK 1001 paneli

Hoca son olarak proje değerlendirmesini sözel olarak anlattı ve 1001 projesini örnek aldı. Öneri TÜBİTAK sistemine yüklenir; TÜBİTAK önerinin konusuna göre o alanda ya da yakın alanlarda çalışmaları olan hakemler bulur. Hoca, 1001 kapsamında yanılmıyorsa beş hakem (panelist) bulunduğunu söyledi. Panelistlere başvuru formu panelden önce, örneğin 10-15 gün önce ulaştırılır ve panelistler önceden hazırlık yapar.

Panel (çevrim içi de yapılabilir) şöyle işler:

1. Önerinin her bölümü sırayla ele alınır. Hoca bölümleri özgün değer, yaygın etki, literatür, proje planlaması ve fizibilite gibi alt başlıklar olarak andı.
2. Özgün değerle başlanır. Her panelist görüşünü söyler: "şu açılardan yeterli, şu açılardan yetersiz." Panelistler karşılıklı tartışır.
3. Bir sonraki bölüme (örneğin literatür analizine) geçilir ve aynı işlem tekrarlanır.
4. Bütün başlıklar tartışıldıktan sonra oylamaya geçilir: her panelist önerinin her bölümüne kapalı oylamayla puan verir ve ortalama puanlar ortaya çıkar.
5. Karar iki türlüdür: proje başarılı ya da başarısız.
6. Karara gerekçe yazılır. TÜBİTAK'ın bir raportörü panelistlerin önceden hazırladığı görüşleri bir Word belgesinde birleştirir. Panelistler birleştirilen metni yeniden gözden geçirir, gerekli yerleri düzeltir; bazen kelime seçimine bile özen gösterilir. Uzlaşma (konsensüs) sağlanınca işlem sonuçlanır.

Hoca, tek bir 1001 önerisinin beş panelist tarafından baştan sona değerlendirilmesinin yaklaşık bir buçuk-iki saat sürebildiğini söyledi.

> **Ders sonrası not:** Hoca 1001'in "beş alt bölümünü" özgün değer, yaygın etki, literatür, proje planlaması ve fizibilite olarak saydı. Önceki derste incelenen 1001 başvuru formunda büyük olasılıkla dört ana değerlendirme ölçütü vardır: özgün değer, yöntem, proje yönetimi ve yaygın etki; literatür özgün değer bölümünün, fizibilite ve planlama ise proje yönetimi bölümünün içinde ele alınır.

### 12.2 KOBİ projeleri ve izleme

KOBİ projelerinde hakem firmayı ziyaret eder: firmanın yerinde teknik olanakların yeterli olup olmadığını inceler, sorular sorar ve başvuru sahibinden bir sunum bekler. KOSGEB gibi sistemlerde de bu uygulama vardır.

Bunlar başvuru aşamasıyla ilgilidir. Kabul edilen bir projede sonraki süreçte proje altı aylık dönemlerle, genellikle "izleyici" denen ayrı bir hakem tarafından takip edilir. İzleyici, o dönemde beklenen çıktıların düzgün elde edilip edilmediğini ve eksik olup olmadığını kontrol eder.

Hoca dersin sonunda, proje ekibinin yeterliliğinin (kaç kişinin çalışacağı, çalışanların eğitim durumu ve konuya uygunluğu) 1001 değerlendirmesinde ayrı bir değerlendirme kalemi olduğunu da hatırlattı.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:40:23): Enstitünün web sitesindeki LaTeX tez şablonu her yıl mı güncelleniyor, yoksa daha seyrek mi?

> **Cevap (derste verildi):** Güncelleme yıllık bir takvime bağlı değildir, düzensizdir; bazen iki ayda bir bile güncellenebilir. Şablonda bir hata bulununca düzeltilir, enstitü yeni gereksinimler (örneğin kaynakça biçimi) getirince yeni sürüm çıkar, gereksiz olduğu anlaşılan gereksinimler geri alınınca yine değişir. Bu yüzden tez yazarken her zaman en güncel şablon indirilmeli; teslimde de tezin LaTeX şablonuyla yazıldığı belirtilmelidir.

## Dersin Toparlaması

Bu derste akademik yazımın aracı ve akademik metnin yolculuğu birlikte ele alındı. İlk bölümde LaTeX'in uzun akademik metinlerde neden Word'e üstün olduğu, Overleaf'te bölüm, tablo, şekil, liste ve denklemlerin nasıl yazıldığı, tablo üretme araçları, bir konferans şablonunun ve enstitü tez şablonunun nasıl doldurulduğu, BibTeX ile atıf verildiğinde kaynakça numaralarının nasıl otomatik oluştuğu gösterildi. Ardından daha sade yazmayı hedefleyen Typst gibi alternatiflerden söz edildi.

İkinci bölümde bir makalenin gönderimden karara kadar geçtiği aşamalar izlendi: gönderim sistemine üyelik ve ORCID, gönderim formu, ek dosyalar ve kapak mektubu; ön kontrol, editör incelemesi, hakem önerisi ve çıkar çatışması, kör ve çift kör değerlendirme; minor ve major revizyon, ret ve kabul kararları; hakem yorumlarına nazik ve gerekçeli yanıt verme. Son olarak TÜBİTAK 1001 panelinin işleyişi, KOBİ projelerinde yerinde inceleme ve kabul edilen projelerin altı aylık izlenmesi anlatıldı. Hoca, sonraki derste kalan iki konuyu tamamlayacağını ve sunum tekniklerini anlatacağını belirtti.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
