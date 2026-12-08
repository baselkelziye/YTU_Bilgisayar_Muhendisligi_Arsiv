# Ders 5 Lab Çalışma Özeti: Öğrenci Numarasından Minterm Fonksiyonu ve Numaraya Göre Seçilen Kapılarla Gerçekleme

## Genel Konular

- Laboratuvar sorusunun yapısı
  - Oturum, önceki laboratuvardaki soruya benzeyen tek bir sorunun çözülüp gösterilmesiyle geçer.
  - Soru iki bölümden oluşur ama tek bir sorudur: önce fonksiyon bulunur, sonra bu fonksiyon belirli kapılarla gerçeklenir.
  - Her iki bölüm de öğrencinin kendi numarasından türetildiği için her öğrencinin sorusu farklıdır.
  - Soru metni (PDF) kayıtta ekranda görünmüyor; kural ve örnekler yalnız sözlü anlatımdan aktarılmıştır.
- Fonksiyonun minterm kümesinin bulunması
  - Numaranın belirli basamaklarının sekize göre modu alınır; her sonuç $0$ ile $7$ arasında bir minterm numarasıdır.
  - Üç değişkenli ($x, y, z$) bir fonksiyonda $2^3 = 8$ satır olduğu için mod 8 her basamağı geçerli bir minterme düşürür.
  - Aynı minterm ikinci kez çıkarsa, sonradan çıkan değer $1$ artırılır; yine çakışırsa bir kez daha $1$ artırılır.
  - Artırma sonucu $8$ olursa, oturumu yürüten kişi bu değerin $1$'e çevrilebileceğini söyler. <!-- BELİRSİZ: Soru metnindeki kesin kural ekranda görünmüyor; bu yalnız sözlü bir cevap. -->
- Minterm ifadesi ve doğruluk tablosu
  - Bulunan mintermlerle fonksiyon $F(x,y,z) = \sum m(\dots)$ biçiminde yazılır.
  - Bu ifadenin $x, y, z$ girişlerine göre doğruluk tablosu kağıda çizilir.
- Kullanılacak kapıların seçilmesi
  - İkinci bölümde hangi kapı türünün kullanılacağı, numaranın son basamağının dörde göre moduna bakılarak bir tablodan seçilir.
  - Birinci bölümdeki mod 8 ile ikinci bölümdeki mod 4 karıştırılmamalıdır. <!-- BELİRSİZ: Mod 4 sonucuna karşılık gelen kapı tablosu kayıtta görünmüyor. -->
- Simülasyonla doğrulama
  - Kapılarla kurulan son devre bir simülasyon programında kurulur ve girişler değiştirilerek çalışır halde gösterilir.
  - Derste "Digital" adlı, Java ile çalışan (tek bir `.jar` dosyasından açılan) bir simülatör anılır. <!-- BELİRSİZ: Altyazıda geçen ikinci program adı bozuk yazılmış (büyük olasılıkla Logisim). -->

## Hocanın Özellikle Vurguladığı Kısımlar

- Soru tek bir sorudur, iki ayrı soru değildir.
  - Önceki grubun bir kısmı soruyu iki ayrı soru sanmıştır; oysa ikinci bölüm birinci bölümde bulunan fonksiyonu gerçekler.
- İkinci bölümdeki kapı türü bu soruda değişmiştir.
  - Bu yüzden başka birinin önceki çözümü aynen kullanılamaz.
- Mod 8 fonksiyon için, mod 4 kapı seçimi içindir.
  - Bir öğrencinin "PDF'te yalnız mod 8 var" sorusuna, mod 4'ün "kullanılacak eleman" kısmındaki tabloda olduğu cevabı verilir.
- Devre çalışır halde gösterilmelidir.
  - Programın ekran görüntüsü yeterli değildir; elle yapılan işlemler (mod alma, minterm ifadesi, doğruluk tablosu) kağıtta, devre ise programda canlı gösterilir.
  - Devre elle çizilmez; elle yapılan kısım hesaplamalardır, devrenin son hali programda kurulur.

## Kısa Tekrar Notları

- Basamak $\bmod 8$ → minterm numarası ($0$-$7$).
- Çakışan minterm: sonradan çıkan değer $+1$ (gerekirse tekrar $+1$).
- Örnek (derste sözlü): basamaklar $1, 0, 9$ → mod 8 değerleri $1, 0, 1$ → üçüncü değer çakışır, $2$ olur → mintermler $1, 0, 2$.
- $F = \sum m(\dots)$ yaz, $x, y, z$ doğruluk tablosunu çiz.
- Son basamak $\bmod 4$ → kullanılacak kapı türü.
- Devreyi simülatörde kur, girişleri değiştirip doğruluk tablosuyla karşılaştır.

## Detaylı Açıklamalar

- Bu laboratuvar oturumunda yeni bir konu anlatılmaz; minterm (çarpımların toplamı) gösterimi, doğruluk tablosu ve kapılarla gerçekleme konuları öğrenciye özgü bir soru üzerinden uygulanır. Sorunun iki aşaması vardır. Birinci aşamada öğrenci kendi numarasının basamaklarından bir minterm kümesi elde eder. Her basamağın sekize göre modu alınır, çünkü üç girişli bir fonksiyonun doğruluk tablosunda $0$ ile $7$ arasında numaralanan sekiz satır vardır. Elde edilen her değer, fonksiyonun $1$ olduğu bir satırı gösterir.
- Mod alma sonucunda iki basamak aynı değeri verebilir. Bu durumda fonksiyonun satırlarının farklı olması için sonradan çıkan değer $1$ artırılır; ilk çıkan değer değiştirilmez. Artırılan değer yine daha önce çıkmış bir değere eşitse bir kez daha artırılır. Bir öğrencinin sorusundaki örnekte basamaklar sırasıyla $1, 0, 9$ olarak verilir: $1 \bmod 8 = 1$, $0 \bmod 8 = 0$, $9 \bmod 8 = 1$. Üçüncü değer birinciyle çakıştığı için $2$ yapılır ve mintermler $1, 0, 2$ olur. İki basamak da $7$ verirse artırma $8$'e çıkar; minterm numarası en fazla $7$ olabildiği için oturumu yürüten kişi bu değerin $1$'e çevrilebileceğini söyler.
- Mintermler bulunduktan sonra fonksiyon $\sum m$ biçiminde yazılır ve doğruluk tablosu çizilir. İkinci aşamada numaranın son basamağının dörde göre modu alınır ve soru metnindeki "kullanılacak eleman" tablosundan hangi kapı türüyle gerçekleme yapılacağı bulunur. Fonksiyon bu kapı türüne uygun biçime getirilir ve devre bir simülatörde kurulur. Doğrulama, devrenin girişleri tek tek değiştirilerek çıkışın doğruluk tablosuyla karşılaştırılmasıdır; bu yüzden durağan bir ekran görüntüsü yerine çalışan devre istenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
