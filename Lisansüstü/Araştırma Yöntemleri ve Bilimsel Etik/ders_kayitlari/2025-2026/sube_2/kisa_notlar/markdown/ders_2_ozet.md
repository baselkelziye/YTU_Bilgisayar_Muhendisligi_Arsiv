# Ders 2 Çalışma Özeti

## Genel Konular

- Bilgiye ve veriye erişim: üniversite kütüphanesi
  - Araştırmada veriye ve yayınlara erişim büyük ölçüde paraya bağlıdır; üniversite bünyesinde olmak bu erişimi kütüphane üzerinden sağlar.
  - Kütüphaneler uzun zamandır çevrim içi yapıdadır; hem kendi kaynaklarını sunar hem de başka kütüphanelere, indekslere ve yayınevlerine üye olarak çalışır.
  - Slayttaki 2015 verisi: kütüphanede 130.301 kitap; üniversitede yapılmış toplam 9754 tez (1.508 doktora, 8.082 yüksek lisans) (ekrandan, 00:10:00). Kitap sayısı her yıl toplanan isteklerle artmaktadır.
  - Tezler YÖK'ün çevrim içi veri tabanına taşınmıştır, ancak bir kısmının yalnız özeti çevrim içidir; geri kalanı için fiziksel olarak kütüphaneye gitmek ya da tezi talep etmek gerekir.
- Konuma dayalı abonelik ve kampüs dışından erişim
  - Dijital kütüphane ve indeks abonelikleri genellikle konuma dayalıdır (location based subscription): yayınevi, üniversitenin sabit IP aralığından gelen isteklere erişimi açar.
  - Kampüs dışından erişim için iki resmi yol vardır: (1) üniversitenin ters vekil sunucusu (reverse proxy), (2) kütüphane sayfasından kayıt olunan ayrı bir uzaktan erişim hizmeti. <!-- BELİRSİZ: hizmetin adı altyazıda "VETIS/Betis" diye geçiyor, doğru adı okunamadı. -->
  - Proxy kullanıldığında trafik önce kampüse gelir, oradan dışarı çıkar; köken adresi kampüs içi göründüğü için abonelikli içeriğe erişilir. Sistem genelinde ya da yalnız tarayıcıda ayarlanmasına bağlı olarak zaman zaman sorun çıkabilir.
  - Üniversitenin Elsevier e-kitaplar, Springer Lecture Notes in Computer Science, IEEE gibi pek çok aboneliği vardır; ACM aboneliğinin durumu dönem dönem değişmiştir.
- İndeksler
  - Eskiden dergiler ve konferanslar posta ile işlerdi: makale basılıp gönderilir, editör hakemlere dağıtır, hakem yorumları editörde toplanıp yazara mektupla iletilirdi. Yayınlanan dergiler abonelere gazete gibi gönderilirdi.
  - Dergi sayısı arttıkça tek tek dergileri takip etmek imkânsızlaştı; indeksler bu sorunu çözer.
  - Bir dergi bir veri tabanında indekslendiği anda o veri tabanının bütün kullanıcılarına açılır. Bazı veri tabanları yalnız başlığı, bazıları tam metni, bazıları yalnız özeti ve/veya kaynakçayı indeksler (ekrandan, 00:15:00).
  - Bazı indeksler kurumlara, bazıları yayıncılara bağlıdır (örn. IEEE ve Elsevier'in kendi indeksleri); hangisi olursa olsun dergi indekse girmek için resmî başvuru yapmalıdır.
  - Örnek indeksler: EMBASE, PubMed, BIOSIS Citation Index, DOAJ, Ovid, BioOne (ekrandan, 00:20:00). PubMed en eski ve en bilinenlerdendir; tıp alanı İkinci Dünya Savaşı sonrası bilimsel üretimin patladığı alan olduğu için indeksler ilk orada gelişmiştir.
  - Bilgisayar mühendisliği açısından bilinen indeksler: Science Citation Index (SCI), SCI Expanded (SCIE) ve Scopus.
- Neden indekse ihtiyaç duyarız? (ekrandan, 00:25:00)
  - Yazar açısından: makalelerinin kaç kez atıf aldığını bulmak, h-indeksini belirlemek, önceki bir makaleye atıf yapan sonraki makaleleri bulmak (atıf indeksleme, literatürde belirli bir makaleden ileriye doğru bakmanın yoludur).
  - Dergi açısından: geniş kitleye erişilebilir olmak, alanında güvenilir bir kaynak olarak itibar kazanmak ve okuyucu sayısını artırmak; araştırmacılar araştırmaya bilinen veri tabanlarında arama yaparak başlar.
  - Araştırmacı açısından: onlarca dergiyi ve eski sayılarını tek tek taramak yerine tek bir indekste anahtar kelimeyle arama yapmak.
- SCI ve SCIE
  - SCI ilk indekstir; SCIE onun genişletilmiş halidir. Türkiye'de SCI daha prestijli kabul edilir.
  - Thomson Reuters'ın 2010 tarihli mektubuna göre SCI'daki bütün dergiler SCIE'de de vardır; değerlendirme ve kabul ölçütleri aynıdır, tek fark depolama ortamıdır: SCI yalnız CD/DVD biçiminde, SCIE çevrim içi sunulmuştur (ekrandan, 00:30:00).
  - İndeksi yöneten kuruluşun bugünkü adı Clarivate'tir.
- Doğru dergiyi bulmak (ekrandan, 00:35:00)
  - Indeks ve yayıncı araçları: Master Journal List, Journal Citation Reports, Elsevier Journal Finder, Springer Journal Suggester, ScienceDirect ve ACM'in arama araçları.
  - Derginin amaç ve kapsamı (Aims and Scope) dikkatle okunmalı; öneri araçlarının sonucu her zaman doğru değildir, son kararı editör verir.
  - Dergide benzer konuda yayın olup olmadığı anahtar kelimelerle kontrol edilmelidir.
  - Doğru dergi hem araştırma sırasında kaynağın güvenilirliğini değerlendirmek hem de kendi yayınının kabul edilmesi için önemlidir.
- Sahte dergiler, oltalama e-postaları ve WASET örneği (ekrandan, 00:45:00)
  - Akademik yükselme ve kurum değerlendirmelerinde yayın şartı olduğu için fırsatçı, sahte dergi ve konferanslar ortaya çıkmıştır.
  - Sahte dergiler indekste değilken indeksteymiş gibi görünür ya da yanıltıcı adlar kullanır (örneğin "SCI" adındaki büyük "I" yerine küçük "l" yazarak "SCl").
  - WASET örneği: aynı web sayfası şablonuyla aynı gün farklı şehirlerde, birbiriyle alakasız onlarca alanda "konferans" düzenlenmiş görünür; bir yazarın bu konferanslarda onlarca yayını olduğu haberlere yansımıştır.
- Açık erişim (Open Access) (ekrandan, 00:50:00)
  - Tanım: erişim ücreti gibi kısıtlamalardan ve birçok kullanım kısıtından arınmış çevrim içi araştırma çıktıları. Slaytta yeşil ve altın açık erişim türleri geçer.
  - Ana fikir makuldür: dergi yayın masrafını abonelik yerine yazardan alarak makaleyi herkese açar; görünürlük ve atıf artar.
  - Bilinen yayıncılar genellikle hibrit çalışır: kabulden sonra yazara ücret ödeyip açık erişim isteyip istemediği sorulur.
  - Kötü örnek: bilimsel açıdan ciddi kusurlar içeren bir makale 304 açık erişim dergisine gönderilmiş ve yarısından fazlası kabul etmiştir.
- Dergi kalitesinin ölçülmesi (ekrandan, 00:55:00)
  - Ölçütler: etki faktörü (impact factor), Eigenfactor, Article Influence Score, Scopus CiteScore, Q1-Q4 çeyrek (quartile) değerleri.
  - Etki faktörü Eugene Garfield (Thomson ISI) tarafından ortaya atılmıştır; bir dergideki "ortalama makalenin" belirli bir yılda kaç kez atıf aldığını ölçer.
  - 1992 etki faktörü: $B$ = 1992'de 1990-91'de yayımlanmış makalelere yapılan atıflar, $C$ = 1990-91'de yayımlanan makale sayısı, $D = B/C$.
  - Beş yıllık etki faktörü: $A$ = 1992'de 1987-91 makalelerine yapılan atıflar, $B$ = 1987-91'de yayımlanan makale sayısı, $C = A/B$. Popüler konuların yarattığı yıllık dalgalanmayı yumuşatır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bütün dergi ölçütleri manipüle edilebilir
  - Etki faktörü, Eigenfactor, Article Influence Score, CiteScore gibi ölçütlerin hiçbiri yüzde yüz güvenilir değildir; ama hiç yoktan iyidir ve bir ölçüdür.
  - Manipülasyon yolları: editörün kabul eşiğindeki yazardan dergideki makalelere atıf istemesi, dergide yayın yapanların derginin eski makalelerine gereksiz atıf yapması (formüldeki $B$'yi şişirir), popüler araştırmacıları özel sayılarla dergiye çekmek, derginin kapsamını her yıl popüler konulara kaydırmak.
  - Karar verirken sayılarla birlikte arkadaki yayıncıya ve alanın süregelen prestij algısına da bakılmalıdır.
- Açık erişim dergilerine temkinli yaklaşmak
  - Özellikle Q3-Q4 bazı açık erişim dergilerinde "parayı gönder, yayınlayalım" yaklaşımı vardır; yayın haftalar içinde çıkar.
  - Hem yayın göndermek hem de içerik okumak için açık erişim dergisi kullanırken dikkatli olunmalıdır.
- Gelen dergi davet e-postaları
  - Yeni bir yayından sonra gelen "şu indeksteyiz, makalenizi bize gönderin" e-postaları genellikle para koparmaya yöneliktir; gönderici adresleri, indeks adları ve web sayfaları kontrol edilmelidir.
- Dergiyi Journal Citation Reports üzerinden doğrulamak
  - Bir derginin gerçekten hangi indekste olduğu Clarivate'in Journal Citation Reports hizmetinden (kütüphane üzerinden erişilebilir) kontrol edilmelidir; indekslerin sahteleri de vardır.
- Yayın yerinin seçimi yaklaşıma bağlıdır
  - Örnek: retina görüntülerinde derin öğrenmeyle anomali tespiti. Katkı derin öğrenme yöntemindeyse bilgisayar mühendisliği/görüntü işleme dergisi; tıbbi etkisi ön plandaysa tıp dergisi uygundur, ama o zaman içerik yalnız model parametrelerinden ibaret olmamalıdır.

## Kısa Tekrar Notları

- Kampüs dışından abonelikli yayınlara ters proxy ya da kütüphanenin uzaktan erişim hizmetiyle erişilir.
- İndeks: dergileri tek noktada aranabilir kılar; yazara atıf ve h-indeks takibi, dergiye görünürlük sağlar.
- SCI ve SCIE arasında kalite farkı yoktur; tek fark depolama ortamıdır (CD/DVD ve çevrim içi).
- Doğru dergi: araçlar + Aims and Scope + dergide benzer yayın kontrolü.
- Sahte dergi/konferans işaretleri: yanıltıcı indeks adları, aynı şablonla her hafta birçok şehirde konferans, genel e-posta adresleri.
- Açık erişim: fikir makul, uygulama yer yer sorunlu; 304 dergiye gönderilen kusurlu makaleyi yarıdan fazlası kabul etti.
- Etki faktörü $= B/C$ (son iki yılın makalelerine o yıl yapılan atıf / son iki yılın makale sayısı); beş yıllık sürümü daha kararlıdır.
- Bütün ölçütler manipüle edilebilir; yayıncıya ve alan prestijine de bakılmalı.

## Detaylı Açıklamalar

Ders, bir önceki derste kurulan araştırma süreci sıralamasında bilgiye ve veriye erişim adımını ele alır. Araştırma için paraya, veriye erişim için de büyük ölçüde paraya ihtiyaç vardır; üniversite ise bu erişimi kütüphane üzerinden sağlar. Hoca, kütüphane denince eski usul raflar düşünülmemesi gerektiğini, kütüphanelerin uzun süredir çevrim içi çalıştığını ve başka indeks ve yayınevlerine üyelikler üzerinden geniş bir kaynak havuzu sunduğunu anlatır. Bu üyelikler genellikle üniversitenin sabit IP aralığına bağlıdır. Kampüs dışındaysanız ters proxy ile trafiğinizi kampüsten geçirebilir ya da kütüphanenin kayıtla kullanılan uzaktan erişim hizmetini kullanabilirsiniz; ikisi de resmî, yasal yöntemlerdir.

İndekslerin ortaya çıkışı yayın sürecinin tarihine bağlanır. Posta ile yürüyen hakemlik ve abonelik düzeninde dergi sayısı çoğaldıkça araştırmacının her dergiyi ayrı ayrı izlemesi imkânsızlaştı. İndeksler hem araştırmacının işine yarar (çok sayıda dergiyi tek yerden aramak) hem dergiye (daha geniş kitleye ulaşmak) hem de yazara (atıfları ve etkisini izlemek). İndeksler yalnız yayınları değil, yayınların birbirine yaptığı atıfları da tutar. Bir makale yazarken konunun temelini ve önceki yöntemleri anlatmak için atıf yapılır; örneğin araçlar arası haberleşmede Sybil saldırısı tespiti üzerine bir çalışmada saldırının nasıl yapıldığını ve önceki tespit yöntemlerini anlatan çalışmalara atıf yapılır ki yeni yöntemin onlara göre konumu gösterilebilsin. Bir yayın ne kadar çok atıf alıyorsa o kadar faydalı kabul edilir, ama atıf tek ölçüt değildir ve kötüye kullanılabilir. Hoca h-indeksi bir yöntem olarak anar, ama çok makul bir sistem olduğunu düşünmediğini, ayrıntısına girmeyeceğini söyler.

SCI ve SCIE konusunda Türkiye'de SCI'nın daha üstün görüldüğünü, bunun SCI'daki dergilerin daha eski ve köklü olmasından kaynaklandığını, ama iki indeks arasında aslında değerlendirme farkı olmadığını anlatır. Thomson Reuters'ın 2010 tarihli bir mektubu, tek farkın depolama ortamı olduğunu açıkça söyler. SCIE zamanla güncel konulardaki dergileri kapsadıkça prestiji de artmaktadır.

Doğru dergiyi bulmak, kendi yayınının kabul şansı için de kaynakların güvenilirliğini değerlendirmek için de kritiktir. Öneri araçları eskiden kural tabanlıyken bugün özetinizi derginin yayınlarıyla karşılaştıran daha dinamik araçlara dönüşmüştür; yine de dergi kapsamını değiştirmiş olabilir, bu yüzden Aims and Scope okunmalıdır. Bazı kapsam açıklamaları ("bunlarla sınırlı değildir" diyerek her şeyi sayan) yanıltıcıdır; bu durumda derginin benzer bağlamda yayın yapıp yapmadığına bakılır. Örneğin araçlar arası haberleşme dergisinde hiç güvenlik makalesi yoksa güvenlik çalışmasını oraya göndermeyi düşünmek gerekir.

Dergi kalitesi için en eski ölçüt etki faktörüdür. Belirli bir yıldaki etki faktörü, o yıl derginin önceki iki yılda yayımladığı makalelere yapılan atıfların, o iki yılda yayımlanan makale sayısına oranıdır; yani makale başına ortalama atıftır. Bir konuda patlama olduğunda etki faktörü bir yıl hızla yükselip sonra düşebildiği için beş yıllık etki faktörü tanımlanmıştır. Hoca bütün bu ölçütlerin manipüle edilebildiğini çeşitli yollarla anlatır ve kararın yalnız sayılara değil, yayıncıya ve alandaki süregelen prestij algısına da dayanması gerektiğini vurgular.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
