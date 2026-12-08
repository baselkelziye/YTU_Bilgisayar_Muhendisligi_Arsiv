# Ders 4 Lab Çalışma Özeti: Öğrenci Numarasından Minterm Fonksiyonu ve Tek Tip Kapıyla Gerçekleme

## Genel Konular

- Laboratuvar çalışmasının amacı
  - Üç girişli bir $F(X,Y,Z)$ fonksiyonu, NOT kapısı ve bunun yanında **tek tip** bir lojik kapı kullanılarak elde edilir ve gerçeklenir (ekrandan, 00:10:00).
  - Hem fonksiyonun ne olduğu hem de kullanılacak kapı tipi, öğrencinin numarasındaki basamaklardan belirlenir; bu yüzden her öğrencinin sorusu farklıdır.
- Fonksiyonun belirlenmesi
  - $F(X,Y,Z)$ çarpımların toplamı (minterm) biçiminde yazılır (ekrandan, 00:10:00).
  - Numaranın birler, onlar ve sonraki basamaklarının sekize göre modu alınır; her sonuç $0$ ile $7$ arasında bir minterm numarası verir. Örnek: birler basamağı $8$ ise $8 \bmod 8 = 0$, yani $m_0$ (ekrandan, 00:10:00).
  - Bu yolla dört değer elde edilir; fonksiyon bu mintermlerin toplamıdır. <!-- BELİRSİZ: Kaç basamağın kullanıldığı ve aynı mod değeri iki kez çıkarsa ne yapılacağı ekranda görünmüyor; altyazıda yalnız "4 farklı değer çıkıyor" deniyor. -->
- Sadeleştirme
  - Fonksiyon istenirse sadeleştirilebilir, ama **yalnız lojik cebir** kullanılarak (ekrandan, 00:10:00).
- Kapı tipine göre gerçekleme
  - Kullanılacak kapı tipi numaranın son basamağına göre seçilir. Seçenekler arasında OR, AND, NOR gibi kapılar sayılıyor. <!-- BELİRSİZ: Altyazıda "or kapısı, and kapısı, nor kapısı ve diğer bir kapı" deniyor; dördüncü kapı ve basamak-kapı eşlemesi ekranda görünmüyor. -->
  - NOT kapısı istenildiği kadar kullanılabilir; bunun dışında yalnız seçilen tek kapı tipi kullanılır.
- Simülasyonla doğrulama
  - Devre Logisim ya da Digital gibi bir simülasyon programında kurulur.
  - Programın analiz özelliğiyle devrenin doğruluk tablosu çıkarılır ve elle hazırlanan doğruluk tablosuyla karşılaştırılır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Minterm ifadesi çarpımların toplamıdır
  - Bir öğrencinin sorusu üzerine açıklandı: her minterm bir çarpım terimidir (ör. $XYZ$ ya da $XY\bar Z$ gibi), terimler arasında toplama (OR) vardır.
- Devre sadeleştirilmiş ifadeye göre kurulmalı
  - Tek tip kapı kullanıldığı için sadeleşmiş ifadenin devresinin çizilmesi isteniyor; dört terimli açık ifadeyi doğrudan çizmek beklenmiyor.
- Çözümde bütün adımlar görünmeli
  - Numaradan minterm değerlerinin nasıl bulunduğu, minterm ifadesi, doğruluk tablosu, seçilen kapı tipi, simülasyondaki devre ve analiz sonucu birlikte gösterilir.

## Kısa Tekrar Notları

- Minterm numarası = giriş kombinasyonunun ikilik değeri ($XYZ$ sırasıyla); $0$-$7$ arası.
- Basamak $\bmod 8$ → minterm numarası.
- $F = \sum m_i$: fonksiyonun $1$ olduğu satırların toplamı.
- Sadeleştirme yalnız Boole cebri kurallarıyla yapılır.
- Yalnız NOT + tek kapı tipi: De Morgan kurallarıyla AND ↔ OR dönüşümü yapılır.
- Simülasyondaki doğruluk tablosu elle bulunan tabloyla aynı olmalıdır.

## Detaylı Açıklamalar

- Bu oturum, dersin ilk laboratuvar çalışmasıdır. Sorunun metni bir PDF olarak paylaşılır ve her öğrenci kendi numarasına göre kendi fonksiyonunu kurar. Örnek olarak ekranda, bir numaranın birler basamağının sekize göre modunun alınması gösterilir: basamak $8$ ise $8 \bmod 8 = 0$ olur ve bu $m_0$ mintermine karşılık gelir. Aynı işlem onlar basamağı ve sonraki basamaklar için tekrarlanır. Çıkan minterm numaraları üç girişli doğruluk tablosunda $F=1$ olan satırları belirler; diğer satırlarda $F=0$'dır.
- Fonksiyon bulunduktan sonra minterm biçiminde yazılır. Bir mintermde üç değişkenin her biri ya düz ya da tümleyen olarak bulunur: o satırda $0$ olan değişken tümlenir. Derste sözlü verilen örnekteki gibi fonksiyon $XYZ + XY\bar Z + \dots$ biçiminde olur: $XYZ$ terimi $m_7$ ($X=Y=Z=1$), $XY\bar Z$ terimi $m_6$ ($X=1, Y=1, Z=0$) satırıdır. Bu terimler OR ile birleştirilir.
- Soru metnine göre sadeleştirme yalnız lojik (Boole) cebir kurallarıyla yapılmalıdır. Sadeleşmiş ifade bazen tek bir terime ya da tek bir değişkene inebilir; bu durumda da devre o sade ifadeye göre kurulur.
- Seçilen kapı tipiyle gerçeklemede NOT kapısı serbesttir. Örneğin yalnız OR kullanılacaksa çarpım terimleri De Morgan ile $AB = \overline{\bar A + \bar B}$ biçimine çevrilir. Yalnız AND kullanılacaksa toplam $A + B = \overline{\bar A \cdot \bar B}$ biçiminde yazılır. Bu dönüşümler derste genel olarak "dönüştürüp sadece o kapıyı kullanacak şekilde getirmek" diye ifade edildi; formüller ajan tarafından eklendi ve doğruluk tablosuyla kontrol edildi.
- Son adımda devre simülasyon programında kurulur, girişler değiştirilerek ya da programın analiz aracıyla doğruluk tablosu üretilir ve elle bulunan tabloyla karşılaştırılır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
