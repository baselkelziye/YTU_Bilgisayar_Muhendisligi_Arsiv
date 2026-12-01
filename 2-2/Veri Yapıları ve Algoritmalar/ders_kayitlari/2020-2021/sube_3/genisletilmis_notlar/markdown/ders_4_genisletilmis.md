# Ders 4 Genişletilmiş Notu: Soru-Cevap Oturumu: Algoritma Karşılaştırma Yöntemleri ve Blockchain

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Niteliği ve Bir Sonraki Derse Bağlantı
- 2. Veri Yapısı Seçimi Probleme Bağlıdır
- 3. İki Algoritmayı Karşılaştırma Yöntemleri
- 4. Blockchain Üzerine Kısa Bir Soru
- 5. Algoritmaları Öğrenmek: Ezber Değil Yaklaşım
- 6. Örnek Sorular

## 1. Oturumun Niteliği ve Bir Sonraki Derse Bağlantı

Bu kayıt haftanın kısa uygulama saatidir ve yaklaşık on beş dakika sürmüştür. Ekranda slayt ya da kod paylaşılmamış, oturum boyunca yalnız hocanın kamera görüntüsü yer almıştır (ekrandan, 00:05:00, 00:10:00, 00:15:00). Hoca bu saati yeni konu anlatmak için değil, öğrencilerin dersle ve anlatılan konularla ilgili sorularını yanıtlamak için kullandı.

Hoca bir sonraki teori dersinde algoritma analizinin eksik kalan kısımlarının üzerinden tekrar ve ayrıntılı geçileceğini söyledi: Big O gösterimi, karmaşıklıkta en kötü durum (worst case), en iyi durum (best case) ve ortalama durum (average case), asimptotik gösterim (asymptotic notation). Bunların ardından bağlı listelere (linked list) geçilecek. Bağlı listelerin dizilerle farkı ve neden tercih edildiği, yani böyle bir veri yapısının ne tür avantajlar sağladığı önceki derste kısaca konuşulmuştu.

## 2. Veri Yapısı Seçimi Probleme Bağlıdır

Bağlı liste kurulduktan sonra dizilerle yapılabilen bütün işler bağlı liste üzerinde de yapılabilecek. Ancak bazı işlemlerin bağlı listede daha maliyetli, bazılarının ise daha az maliyetli olduğu görülecek. Hangisinin daha iyi olduğu yapılacak işe bağlıdır.

Hoca buradan genel bir ilke çıkardı: bir veri yapısı için "harikadır, her türlü sorunu çözer" denemez. Veri yapıları probleme bağlı olarak avantajlı ya da dezavantajlı olur; doğru olan probleme uygun veri yapısını kullanmaktır. Dersin amaçlarından biri de öğrencinin gerçek hayattaki bir problem için öğrendiği veri yapılarından hangisini uygulaması gerektiğine karar verebilecek bilgiye sahip olmasıdır. Ders boyunca çok farklı veri yapıları konuşulacağı için hoca öğrencileri "şu gerçek hayat probleminde hangi veri yapısı kullanılıyor?" türünden sorular sormaya da teşvik etti.

> **Hocanın vurgusu:** Unutmayın ki veri yapıları probleme bağlı olarak avantajlı ya da dezavantajlı olabilir; önemli olan probleme uygun veri yapısını seçmektir.

## 3. İki Algoritmayı Karşılaştırma Yöntemleri

Bir öğrenci iki algoritmanın zaman karmaşıklığını karşılaştırmak için hangi yöntemlerin kullanıldığını sordu. Hoca bunun aslında algoritma analizi dersinin konusu olduğunu, ama kısaca bilgi vereceğini söyledi.

### 3.1 Teorik yol: asimptotik gösterim

Teorik olarak iki algoritmayı karşılaştırmanın en iyi yolu asimptotik gösterimdir. Bunun içinde üç gösterim vardır:

- Big O: algoritmanın büyümesine bir üst sınır (upper bound) koyar.
- Big Omega ($\Omega$): bir alt sınır (lower bound) koyar.
- Big Theta ($\Theta$): Big O ile Big Omega'nın aynı olduğu durumlarda kullanılır; buna sıkı sınır (tight bound) denir.

Hoca anlatırken önce Big Omega'yı üst sınır diye söyledi, hemen düzeltip Big O'nun üst sınır, Big Omega'nın alt sınır olduğunu belirtti. Ayrıca bu gösterimlerin en kötü, ortalama ve en iyi durum kavramlarından farklı olduğunu, ikisinin birbirine karıştırılmaması gerektiğini vurguladı.

> **Hocanın vurgusu:** Big O, Omega ve Theta sınırları worst case, average case ve best case'den farklıdır; birbiriyle karıştırmamak lazım.

> **Ek bilgi (derste anlatılmadı):** Biçimsel tanımla $f(n) = O(g(n))$, yeterince büyük her $n$ için $f(n) \le c \cdot g(n)$ olacak şekilde pozitif bir $c$ sabiti bulunması demektir; $f(n) = \Omega(g(n))$ ise $f(n) \ge c \cdot g(n)$ demektir. İkisi birden sağlanırsa $f(n) = \Theta(g(n))$ olur. En kötü, ortalama ve en iyi durum ise hangi girdinin incelendiğini belirler; her durumun süre fonksiyonu için ayrıca O, Ω ve Θ sınırı yazılabilir. Örneğin insertion sort'un en kötü durumu $\Theta(n^2)$, en iyi durumu $\Theta(n)$'dir.

### 3.2 Deneysel yol: kodlayıp süre ölçmek

En sık kullanılan deneysel yöntem iki algoritmanın da kodunu yazıp çalışma sürelerini ölçmektir. Hoca bu yöntemde dikkat edilmesi gerekenleri şöyle sıraladı:

- İki kod aynı girdiyle (input) çalıştırılmalıdır.
- Kodun başlangıcına ve bitişine zaman ölçümü konur.
- Arka planda çalışan süreçlerin etkisi ölçümden ayrılmalıdır.
- Algoritmalar aynı donanım üzerinde, yani aynı CPU ve bellek koşullarında çalıştırılmalıdır. Bu çok önemlidir; farklı makinelerdeki süreler karşılaştırılamaz.

Ölçülen süreler grafiğe döküldüğünde (farklı girdi boyutları için) algoritmanın $O(n)$ mi, $O(n^2)$ mi, $O(\log n)$ mi, $O(n \log n)$ mi olduğu grafiğin biçiminden görülür. Yani deneysel ölçüm, teorik büyüme sınıfını da doğrulamaya yardımcı olur.

## 4. Blockchain Üzerine Kısa Bir Soru

Hoca gerçek hayatla ilgili soruların da sorulabileceğini söyleyince bir öğrenci blockchain'in ne olduğunu sordu. Hoca bunun dersin çok ötesinde ve ayrıntılı anlatılması gereken bir konu olduğunu belirterek kısa bir cevap verdi.

Hocanın anlatımına göre blockchain, bir bilgiyi birden fazla bilgisayar üzerinde saklamaya yarayan bir yapıdır. Hoca, bilginin dağıtık yapıdaki bütün parçalara erişilip bunlar bir araya getirilmeden oluşturulamayacağını, tek noktada saklanan bir bilginin aksine bir saldırıda tek bir noktayı ele geçirmenin yetmediğini, bu yüzden güvenliğin çok arttığını ve kriptografi alanında kullanıldığını söyledi.

> **Ders sonrası not:** Hoca, bilginin parçalara bölünüp farklı bilgisayarlarda saklandığını ve bilgisayarlardan birine erişilemezse bilginin oluşturulamayacağını söyledi. Doğrusu büyük olasılıkla şudur: blockchain'de her düğüm defterin (zincirin) tam bir kopyasını tutar; güvenlik, her bloğun bir önceki bloğun özetini (hash) içermesinden ve değişikliklerin ağın çoğunluğunun uzlaşmasıyla kabul edilmesinden gelir. Bazı düğümlere erişilememesi bilgiyi kaybettirmez; geçmiş bir kaydı değiştirmek ise sonraki bütün blokların ve ağın çoğunluğunun ele geçirilmesini gerektirir.

Hoca yapının dezavantajı olarak yüksek enerji tüketimini gösterdi: dağıtık yapıda çalışan bilgisayarlar, özellikle şifreleme işlemleri için önemli miktarda enerji harcar. Bu, kripto paralar için şu anki en büyük tehditlerden biridir ve çözüm aranmaktadır; herkes kendi kripto parasını oluşturmaya kalksa hem çevreye zarar hem de maliyet açısından ciddi bir sorun ortaya çıkar.

> **Ders sonrası not:** Yüksek enerji tüketimi büyük olasılıkla dağıtık saklamanın kendisinden değil, bazı blockchain'lerde kullanılan iş kanıtı (proof of work) uzlaşma yönteminden kaynaklanır; bu yöntemde düğümler blok eklemek için çok sayıda özet hesaplar.

**Soru:** Blockchain bir nevi bağlı liste mi? **Cevap:** Bir bakıma öyle denebilir, ama doğrudan benzetmek uygun olmaz. Blockchain, asıl bilgiyi oluşturmak için bir araya getirilmesi gereken alt parçalardan oluşan bir yapı olarak düşünülebilir.

> **Ek bilgi (derste anlatılmadı):** Benzerlik, her bloğun bir önceki bloğa bağlı olmasından gelir; bağlı listede her düğüm bir sonrakinin adresini tutarken, blockchain'de her blok bir öncekinin özet değerini tutar. Bu yüzden yapıya bazen "hash ile bağlanmış liste" denir.

Hoca enerji tüketimi konusunu kaynakların verimli kullanılması gerektiği fikrine bağladı: bilgisayarların çektiği enerji, üretimde kullanılan su gibi kaynakları da tüketir. Bu alanla ilgilenenler için "green computing" (yeşil hesaplama) adlı bir araştırma alanı bulunduğunu, yenilenebilir enerji gibi konuların da bu kapsamda ele alındığını söyledi. Blockchain'in uzun vadede ilgilenmeye değer bir konu olduğunu, proje konusu olarak bile düşünülebileceğini ekledi.

## 5. Algoritmaları Öğrenmek: Ezber Değil Yaklaşım

Oturumun sonunda bir öğrenci algoritmaların ezberlenmesinin beklenip beklenmediğini sordu. Hoca her algoritmanın ezberde tutulmasının beklenmediğini söyledi. Önemli olan, bir algoritmanın nasıl çözüldüğü konusunda fikir sahibi olmak ve bu yaklaşımı başka algoritmalara yansıtabilmektir. Hoca, defalarca anlattığı bir konuyu bile kafadan yeniden çözerken ufak hatalar yapabildiğini örnek verdi; bu yüzden asıl öğrenilmesi gereken şey problemin nasıl çözüldüğü ve hangi veri yapısıyla çözülmeye çalışıldığıdır. Bu yaklaşım belli bir süre sonra kendiliğinden oturur ve üzerinde düşünmeden uygulanır.

> **Hocanın vurgusu:** Ezberden kaçının. Ezber en tehlikelisidir; çünkü soru ufak bir değişikliğe uğradığında ezber yaptıysanız o esnekliği gösteremezsiniz.

## 6. Örnek Sorular

Bu oturumda ekranda soru gösterilmedi; aşağıdaki sorular derste sözlü olarak soruldu.

**Soru 1** (derste sözlü, 00:04:47): İki algoritmanın zaman karmaşıklığını karşılaştırmak için hangi yöntemler kullanılır?

> **Cevap (derste verildi):** Teorik olarak asimptotik gösterim kullanılır: Big O üst sınır, Big Omega alt sınır verir; ikisi aynıysa Big Theta (sıkı sınır) yazılır. Deneysel olarak iki algoritma kodlanır, aynı girdiyle ve aynı donanım koşullarında çalışma süreleri ölçülür; farklı girdi boyutları için süreler grafiğe dökülünce büyüme sınıfı ($O(n)$, $O(n^2)$, $O(\log n)$, $O(n \log n)$) görülür.

**Soru 2** (derste sözlü, 00:07:03): Blockchain nedir?

> **Cevap (derste verildi):** Bilgiyi birden fazla bilgisayarda dağıtık biçimde saklayan, bu sayede güvenliği artıran bir yapıdır; dezavantajı yüksek enerji tüketimidir. (Hocanın anlatımındaki saklama biçimiyle ilgili düzeltme için 4. bölümdeki ders sonrası nota bakın.)

**Soru 3** (derste sözlü, 00:09:24): Blockchain bir nevi bağlı liste midir?

> **Cevap (derste verildi):** Bir bakıma öyle denebilir ama doğrudan benzetmek uygun olmaz; asıl bilgiyi oluşturmak için bir araya getirilmesi gereken parçalardan oluşan bir yapı olarak düşünülebilir.

**Soru 4** (derste sözlü, 00:16:15): Algoritmaların ezberlenmesi bekleniyor mu?

> **Cevap (derste verildi):** Hayır. Algoritmanın nasıl çözüldüğünü ve hangi veri yapısının neden kullanıldığını anlamak, bu yaklaşımı başka problemlere uygulayabilmek önemlidir. Ezber, soru küçük bir değişikliğe uğradığında esneklik göstermeyi engeller.

## Dersin Toparlaması

Bu kısa soru-cevap oturumunda yeni bir konu anlatılmadı; öğrenci soruları üzerinden algoritma analizinin temel fikirleri hatırlatıldı. İki algoritma teorik olarak asimptotik gösterimle (Big O üst sınır, Big Omega alt sınır, Big Theta sıkı sınır), deneysel olarak da aynı girdi ve aynı donanım koşullarında süre ölçülerek karşılaştırılır; asimptotik sınırlar en kötü / ortalama / en iyi durum kavramlarıyla karıştırılmamalıdır. Veri yapılarının hiçbiri her probleme uygun değildir; seçim problemin gerektirdiği işlemlere göre yapılır. Blockchain sorusu üzerinden dağıtık saklamanın güvenlik avantajı ve enerji maliyeti konuşuldu.

Bir sonraki teori dersinde asimptotik gösterim ile en kötü / en iyi / ortalama durum analizi ayrıntılı olarak ele alınacak, ardından dizilerle aynı işlemleri farklı maliyetlerle yapan bağlı listelere geçilecek.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
