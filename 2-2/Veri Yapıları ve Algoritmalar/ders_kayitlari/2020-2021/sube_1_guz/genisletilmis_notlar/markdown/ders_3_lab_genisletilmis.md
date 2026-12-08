# Ders 3 Lab Genişletilmiş Notu: Soru-Cevap Oturumu: Kaynak Kitaplar ve Dersin Kapsamı

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Oturumun Niteliği
- 2. C Dili İçin Kaynaklar
- 3. Algoritma ve Veri Yapıları İçin Kaynak Kitaplar
- 4. Dersin Kapsamı: Veri Yapıları ile Algoritma Tasarımı

## 1. Oturumun Niteliği

Bu kayıt dersin uygulama saatidir ve bu hafta ek bir uygulama çalışması yapılmaz. Oturum, bir önceki teori dersine ve derse dair öğrenci sorularının yanıtlandığı bir soru-cevap saati olarak geçer. Ekranda yalnız dersin kapak slaytı açık kalır; slayt üzerinden konu anlatılmaz (ekrandan, 00:10:00). Sorulan soruların çoğu dersin işleyişine dairdir ve bu nota alınmamıştır. Akademik açıdan kalıcı değeri olan kısım, dersin hangi kaynaklara dayandığı ve hangi konuların bu dersin, hangilerinin başka bir dersin kapsamında olduğudur.

## 2. C Dili İçin Kaynaklar

Dersteki bütün gerçekleştirimler C ile yapıldığı için öğrenciler C dili için de kaynak sorar.

**Soru:** C dili için hangi kitap önerilmişti?
**Cevap:** Hoca, basit olsun diye bir C kitabı önerdiğini hatırlatır <!-- BELİRSİZ: altyazıda "kanun kitabı" geçiyor; büyük olasılıkla Kernighan ve Ritchie'nin "The C Programming Language" kitabı -->. Bunun yanında Deitel ve Deitel'in C kitabını da iyi bir kaynak olarak önerir; ancak kitabın çok kapsamlı ve bu yüzden oldukça kalın olduğunu belirtir.

**Soru:** Rifat Çölkesen'in kitabı bu ders için uygun mu?
**Cevap:** Hoca kitaba baktığını, biraz hafif bulduğunu söyler. Giriş (introductory) düzeyinde bir başlangıç kaynağı olarak kullanılabilir; ancak hoca bunu çok önermez ve derste gösterilen kaynakların kullanılmasını ister.

> **Ek bilgi (derste anlatılmadı):** Kernighan ve Ritchie'nin *The C Programming Language* kitabı, dilin tasarımcılarından birinin ortak yazarı olduğu, kısa ve öz bir C başvuru kitabıdır; bu yüzden "basit" bir başlangıç kaynağı olarak sık önerilir. Derste anılan kitabın bu olup olmadığı altyazıdan kesin anlaşılmamaktadır, büyük olasılıkla budur.

## 3. Algoritma ve Veri Yapıları İçin Kaynak Kitaplar

Bir öğrenci algoritma kaynaklarının tekrar edilmesini ister. Hoca üç kitabı ve her birinin derste hangi amaçla kullanıldığını açıklar.

### 3.1 Sedgewick: Algorithms

Robert Sedgewick'in *Algorithms* kitabı önerilen ilk kaynaktır. Hoca genellikle kırmızı kapaklı 4. baskıyı esas alır. Kitabın örnekleri ve veri yapıları Java temelli anlatılır. Bu derste kitabın Java örnekleri ve veri yapısı gerçekleştirimleri kullanılmaz; çünkü veri yapıları C ile ve öğrencinin kendi tasarımıyla kurulur. Buna karşılık algoritma ve analiz kısımlarından, yani veri yapılarının gerçekleştirimi dışındaki anlatımdan yararlanılır.

### 3.2 Cormen ve Arkadaşları: Introduction to Algorithms

İkinci kaynak Thomas H. Cormen ve arkadaşlarının dört yazarlı *Introduction to Algorithms* kitabıdır. Hoca kitabın kapağını açık beyazdan açık yeşile giden, altta kırmızı çiçek benzeri bir desenle tarif eder. Bu kitap derste veri yapıları konusunda en çok yararlanılan kaynaktır; algoritmalarda da ondan faydalanılır.

**Soru:** Bu kitabı alırsam hem algoritmalar hem veri yapıları için yeterli olur mu?
**Cevap:** Evet, hem algoritmalar hem veri yapıları için kullanılabilir.

### 3.3 Levitin: Introduction to the Design and Analysis of Algorithms

Üçüncü kaynak Anany Levitin'in *Introduction to the Design and Analysis of Algorithms* kitabıdır. Kitabın kapağında klasik problemlerden biri, kurt ile kuzunun bir kayıkla nehrin karşısına geçirilmesi bulmacası resmedilmiştir. Bu kitap algoritmaları tasarım yöntemlerine göre düzenler ve derste en çok bu yöntemler için kullanılır:

- greedy (açgözlü) yaklaşım,
- divide and conquer (böl ve yönet),
- decrease and conquer (azalt ve yönet),
- bu yöntemlerin uygulamaları <!-- BELİRSİZ: altyazıda "merge şeyleri" geçiyor; hangi yöntem ya da uygulama kastedildiği net değil -->,
- graf uygulamaları.

Hoca, ders içeriğinin bu üç kitaptan karışık olarak oluşturulduğunu vurgular.

> **Ek bilgi (derste anlatılmadı):** Nehirden geçirme bulmacasının bilinen biçiminde bir çiftçi kurt, keçi (ya da kuzu) ve lahanayı tek kişilik yer kalan bir kayıkla karşıya geçirmelidir; kurt keçiyle, keçi lahanayla yalnız bırakılamaz. Bu problem durum uzayı araması ve graf üzerinde yol bulma ile çözülebilen klasik bir örnektir.

## 4. Dersin Kapsamı: Veri Yapıları ile Algoritma Tasarımı

Hoca, önerilen kitaplarda algoritma analizinin, dinamik programlamanın ve özyinelemenin (recursion) ayrıntılı olarak işlendiğini, ancak bu dersin oralara ayrıntılı girmediğini belirtir. Bu konular Algoritma Analizi dersinde daha çok görülür. Bu dersin ağırlığı veri yapıları tarafındadır: veri yapılarının kendisi ve veri yapılarıyla birlikte algoritma tasarlamak. Bu yüzden kitaplardan, özellikle veri yapılarının mantığı ve tasarım yöntemleriyle ilgili kısımlar izlenir.

> **Hocanın vurgusu:** Bu dersin ağırlığı veri yapıları ve veri yapılarıyla birlikte algoritma tasarlamaktır; dinamik programlama, özyineleme ve ayrıntılı algoritma analizi Algoritma Analizi dersinde daha çok görülür.

## Dersin Toparlaması

Bu uygulama saati yeni bir konu anlatmaz; dersin kaynak çerçevesini netleştirir. Sedgewick'in kitabı algoritma ve analiz anlatımı için (Java gerçekleştirimleri hariç), Cormen ve arkadaşlarının kitabı veri yapıları ve algoritmalar için ana başvuru olarak, Levitin'in kitabı ise greedy, böl ve yönet, azalt ve yönet gibi tasarım yöntemleri ve graf uygulamaları için kullanılır. C dili için bir başlangıç kitabı ve kapsamlı bir başvuru olarak Deitel ve Deitel önerilir. Dersin odağı veri yapıları ve onlarla algoritma tasarımıdır; ayrıntılı analiz ve dinamik programlama başka bir dersin konusudur. Bir sonraki teori dersinde bağlı (linkli) listelerle devam edilecektir.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
