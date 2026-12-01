# Ders 4 Çalışma Özeti

## Genel Konular

- Veri yapısı seçimi ve probleme bağlılık
  - Bu kayıt yaklaşık on beş dakikalık kısa bir soru-cevap oturumudur; yeni konu anlatılmamış, öğrencilerin soruları yanıtlanmıştır.
  - Dizilerle yapılabilen bütün işlemler bağlı listelerle (linked list) de yapılabilir; ancak bazı işlemler bağlı listede daha maliyetli, bazıları daha az maliyetlidir.
  - Hiçbir veri yapısı "her sorunu çözen" yapı değildir. Bir veri yapısı probleme göre avantajlı ya da dezavantajlı olur; amaç gerçek hayattaki probleme uygun veri yapısını seçebilmektir.
- İki algoritmanın zaman karmaşıklığını karşılaştırma yöntemleri
  - Teorik yol: asimptotik gösterim. Big O üst sınırı (upper bound), Big Omega alt sınırı (lower bound) verir. Big O ile Big Omega aynı olduğunda Big Theta (sıkı sınır, tight bound) kullanılır.
  - Asimptotik gösterim en kötü, ortalama ve en iyi durum (worst/average/best case) kavramlarından farklıdır; bunlar karıştırılmamalıdır.
  - Deneysel yol: iki algoritmanın kodu yazılır ve çalışma süreleri ölçülür. Kodun başına ve sonuna zaman ölçümü konur.
  - Ölçüm aynı girdiyle, aynı donanımda (aynı CPU ve bellek koşullarında) yapılmalıdır; arka planda çalışan süreçlerin etkisi ayrılmalıdır.
  - Farklı girdi boyutları için ölçülen süreler grafiğe dökülünce algoritmanın $O(n)$, $O(n^2)$, $O(\log n)$ ya da $O(n \log n)$ gibi hangi büyüme sınıfında olduğu görülür.
- Blockchain hakkında kısa bilgi (öğrenci sorusu, dersin kapsamı dışında)
  - Hoca blockchain'i bilgiyi birden fazla bilgisayar üzerinde dağıtık biçimde saklayan bir yapı olarak tanımladı; güvenliği bu dağıtık yapıdan aldığını söyledi.
  - Dezavantajı yüksek enerji tüketimidir; kripto paralar için bu en büyük sorunlardan biri sayılır ve çözüm aranmaktadır.
  - "Bir nevi bağlı liste mi?" sorusuna hoca "bir bakıma öyle denebilir ama doğrudan benzetmek uygun olmaz" diye cevap verdi.
  - Enerji ve kaynakları verimli kullanmayı inceleyen alan olarak "green computing" adı geçti.

## Hocanın Özellikle Vurguladığı Kısımlar

- Veri yapısı probleme bağlıdır
  - Dersin amaçlarından biri, gerçek hayattaki bir problem için hangi veri yapısının kullanılacağına karar verebilecek bilgiye sahip olmaktır.
- Asimptotik gösterim ile durum analizi farklı şeylerdir
  - Big O / Omega / Theta sınırları ile worst / average / best case birbirine karıştırılmamalıdır.
- Deneysel karşılaştırmada koşullar aynı olmalı
  - Aynı girdi ve aynı donanım koşulları sağlanmazsa ölçülen süreler karşılaştırılamaz.
- Ezberden kaçının
  - Her algoritmanın ezberlenmesi beklenmez; önemli olan çözüm yaklaşımını ve hangi veri yapısının neden kullanıldığını anlamak, bunu başka problemlere uygulayabilmektir. Ezber, soru küçük bir değişikliğe uğradığında esneklik göstermeyi engeller.

## Kısa Tekrar Notları

- Dizide yapılan her işlem bağlı listede de yapılabilir; maliyetler işleme göre değişir.
- Big O: üst sınır. Big Omega: alt sınır. İkisi eşitse Big Theta: sıkı sınır.
- Asimptotik sınırlar ≠ worst/average/best case.
- Deneysel karşılaştırma: kodu yaz, aynı girdi ve aynı donanımda süreyi ölç, sonuçları grafiğe dök.
- Blockchain: dağıtık saklama, yüksek güvenlik, yüksek enerji tüketimi.
- Algoritma ezberlenmez, yaklaşımı öğrenilir.

## Detaylı Açıklamalar

- Bu oturumda hoca, bir sonraki teori dersinde asimptotik gösterim, en kötü / en iyi / ortalama durum ve Big O konularının üzerinden tekrar ayrıntılı geçileceğini, ardından bağlı listelere başlanacağını söyledi. Bağlı listelerin dizilere göre farkı ve avantajları önceki derste kısaca konuşulmuştu. Bu yapı kurulduktan sonra dizilerde yapılan bütün işler bağlı listede de yapılabilecek, fakat bazı işlemlerin daha pahalı, bazılarının daha ucuz olduğu görülecek. Buradan çıkan genel ilke şudur: veri yapısının iyi ya da kötü olması probleme bağlıdır.
- İki algoritmayı karşılaştırmak için teorik yol asimptotik gösterimdir. Big O algoritmanın büyümesine bir üst sınır, Big Omega bir alt sınır koyar. Bu iki sınır aynı fonksiyon olduğunda Big Theta kullanılır ve buna sıkı sınır denir. Bu sınırlar, bir algoritmanın en kötü, ortalama ve en iyi durumlarından ayrı kavramlardır: her bir durumun (ör. en kötü durumun) kendisi için ayrıca üst ve alt sınır konuşulabilir.
- Uygulamada en sık kullanılan deneysel yöntem, iki algoritmayı da kodlayıp çalışma sürelerini ölçmektir. Kodun başına ve sonuna zaman ölçümü konur; iki algoritma aynı girdiyle, aynı donanım, bellek ve CPU koşullarında çalıştırılır, arka planda çalışan süreçlerin etkisi ayrılır. Farklı girdi boyutları için ölçülen süreler grafiğe dökülünce eğrinin biçimi algoritmanın büyüme sınıfını ($O(n)$, $O(n^2)$, $O(\log n)$, $O(n \log n)$) gösterir.
- Blockchain sorusuna hoca dersin kapsamı dışında olduğunu belirterek kısa bir cevap verdi: bilgi birden fazla bilgisayarda dağıtık biçimde saklanır, bu da güvenliği artırır; buna karşılık bu bilgisayarların harcadığı enerji çok yüksektir ve hem çevreye hem maliyete yük getirir.
  - Ders sonrası not: Hoca, bilginin parçalara bölünüp farklı bilgisayarlarda saklandığını ve bilgisayarlardan birine erişilemezse bilginin oluşturulamayacağını söyledi. Doğrusu büyük olasılıkla şudur: blockchain'de her düğüm defterin (zincirin) tam bir kopyasını tutar; güvenlik her bloğun bir öncekinin özetini (hash) içermesinden ve ağın çoğunluğunun uzlaşmasından gelir. Bazı düğümlere erişilememesi bilgiyi kaybettirmez. Yüksek enerji tüketimi de dağıtık saklamanın kendisinden değil, büyük olasılıkla iş kanıtı (proof of work) uzlaşma yönteminden kaynaklanır.
  - Bağlı listeyle benzerlik: hoca "bir bakıma öyle denebilir" dedi ama doğrudan benzetmenin uygun olmadığını ekledi. Ders sonrası not: benzerlik büyük olasılıkla her bloğun bir önceki bloğa (onun özetiyle) bağlanmasından gelir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
