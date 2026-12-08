# Ders 6 Lab Çalışma Özeti: Öğrenci Numarasından Maxterm İfadesi ve Karnaugh Haritasıyla Sadeleştirme

## Genel Konular

- Laboratuvar çalışmasının amacı
  - Dört girişli bir lojik fonksiyon $F(X, Y, Z, W)$ öğrenci numarasının basamaklarından belirlenir, Karnaugh haritasıyla sadeleştirilir ve sade hali bir lojik tasarım programında (Logisim, Digital ya da benzeri) gerçeklenir.
  - Bir önceki labdan farkı: fonksiyonun dört değişkeni vardır ve mod işlemi 8'e göre değil 16'ya göre yapılır.
- Fonksiyonun numaradan elde edilmesi (ekrandan, 00:05:00 ve 00:15:00)
  - Dört değer bulunur: birler basamağı, onlar basamağı, son üç basamağın (yüzler, onlar, birler) 16'ya göre modu ve binler-yüzler-onlar basamaklarının 16'ya göre modu.
  - Bu dört değer, toplamların çarpımı (maxterm) ifadesinin parametreleridir: $F = \prod M(\ldots)$.
  - Bulunan değerlerden ikisi aynıysa, dört eleman arasında aynı değer kalmayıncaya kadar aynı olanlardan biri $+1$ artırılır.
- Maxterm ifadesinden minterm ifadesine geçiş
  - Maxterm listesinde olmayan $0$-$15$ arası bütün sayılar mintermdir. Dört maxterm olduğu için minterm ifadesinde $16 - 4 = 12$ eleman bulunur.
  - Karnaugh haritası minterm (çarpımların toplamı) ifadesiyle doldurulur ve sadeleştirme bunun üzerinden yapılır.
- Çalışmada istenenler (ekrandan, 00:15:00)
  - Numaraya uygun maxterm ve minterm ifadesi, minterm fonksiyonunun doğruluk tablosu, Karnaugh haritası, sadeleştirilmiş hal ve gruplamaların açık gösterimi, sade halin devre olarak gerçeklenmesi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Sadeleştirme yalnız Karnaugh haritası üzerinde yapılır.
  - Cebirsel olarak ek sadeleştirme yapılmaz; harita üzerindeki gruplamalarla elde edilen ifade devreye dökülür. Amaç, haritadan bulunan ifadenin programda gerçeklenmesini görmektir.
- Maxterm ile başlayıp minterme geçmenin nedeni
  - Asıl amaç uzun bir minterm ifadesiyle çalışmaktır. Parametrik hesapta az adım olsun diye dört adımda maxterm bulunur, minterme çevrilince on iki elemanlı büyük bir ifade elde edilir.
- Mod sonucunun yorumlanması
  - 16'ya göre mod sonucu zaten $0$-$15$ arasındadır. Tekrar eden bir değer $+1$ artırılırken başa (0'a) dönmeye gerek yoktur; örneğin $9$ tekrar ediyorsa $10$ kullanılır.
- Devrenin çalışır halde gösterilmesi
  - Programın doğruluk tablosu oluşturma özelliği varsa bütün giriş kombinasyonlarını tek tek denemek yerine bu tablo gösterilebilir.

## Kısa Tekrar Notları

- $n$ değişkenli fonksiyonda $2^n$ satır vardır; $n = 4$ için satırlar $0$-$15$ arasıdır, bu yüzden mod 16 alınır.
- $\prod M(\text{liste})$ ile $\sum m(\text{geri kalanlar})$ aynı fonksiyondur.
- Örnek (ekrandan): $F(X,Y,Z,W) = \prod M(0,6,7,14) = \sum m(1,2,3,4,5,8,9,10,11,12,13,15)$.
- Karnaugh haritasında gruplar $1, 2, 4, 8$ hücrelik olur; büyük grup daha çok değişken eler.
- Sade ifade, mantık programında kurulup doğruluk tablosuyla beklenen değerlere karşı doğrulanır.

## Detaylı Açıklamalar

- Fonksiyonun belirlenmesi (ekrandan, 00:05:00): Lab metnindeki örnekte son dört basamağı `1766` olan bir numara kullanılır. Birler basamağı $6$'dır. Onlar basamağı da $6$ olduğundan ve bu değer daha önce bulunduğundan $6 + 1 = 7$ kullanılır. Son üç basamak için $766 \bmod 16 = 14$, binler-yüzler-onlar basamakları için $176 \bmod 16 = 0$ bulunur. Böylece fonksiyon $F(X,Y,Z,W) = \prod M(0,6,7,14)$ olur.
- Minterm ifadesine geçiş: $0$-$15$ arasında $0, 6, 7, 14$ dışındaki sayılar alınır: $F(X,Y,Z,W) = \sum m(1,2,3,4,5,8,9,10,11,12,13,15)$. Karnaugh haritasının hücreleri bu ifadeyle doldurulur: listedeki hücrelere $1$, maxterm hücrelerine $0$ yazılır.
- Sadeleştirme: Haritada bütün $1$'ler mümkün olan en büyük komşu gruplarla kapsanır. Her grup bir çarpım terimi verir; terimlerin toplamı sade ifadedir. Örnek fonksiyonun sadeleştirmesi derste yapılmadı; olası bir çözüm genişletilmiş notta "derste verilmedi" işaretiyle yer alır.
- Gerçekleme ve doğrulama: Sade ifade seçilen lojik programında kapılarla kurulur. Devrenin çıkışı, minterm ifadesinin doğruluk tablosuyla karşılaştırılarak doğrulanır; program doğruluk tablosunu kendisi üretebiliyorsa bu tablo yeterlidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
