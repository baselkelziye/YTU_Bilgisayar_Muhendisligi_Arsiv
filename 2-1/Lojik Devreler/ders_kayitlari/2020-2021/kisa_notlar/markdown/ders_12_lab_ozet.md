# Ders 12 Lab Çalışma Özeti: Flip-Flop ile Desen Yakalama Devresi

## Genel Konular

- Akan veride desen (pattern) yakalama devresi
  - Devreye her saat darbesinde tek bir bit (0 ya da 1) girer. Devre, girişte 5 bitlik belirli bir desen tamamlandığında 1, diğer bütün durumlarda 0 çıktısı üretir (ekrandan, 00:05:00).
  - Desen yakalandıktan sonra gelen bitlerle desen bozulursa çıktı tekrar 0 olur; desen yeniden yakalanınca çıktı yeniden 1 olur.
- Desenin öğrenci numarasından türetilmesi
  - Numaranın birler, onlar ve yüzler basamaklarının 2'ye göre modu, sağdaki 4 basamağın toplamının 2'ye göre modu ve soldaki 4 basamağın toplamının 2'ye göre modu sırayla bulunur.
  - Bulunan 5 bit, son bulunandan ilk bulunana doğru yan yana yazılarak desen elde edilir.
  - Ekrandaki örnek numara yerine burada uydurma bir örnek numara (10001098) kullanılmıştır: bitler sırayla 0, 1, 0, 0, 1 bulunur; desen $10010$ olur (ekrandan, 00:05:00; son satır karede kesik, sonuç python ile doğrulandı).
- Flip-flop tipinin seçimi
  - Numaranın son hanesi $\bmod 2 = 0$ ise JK flip-flop, $\bmod 2 = 1$ ise D flip-flop kullanılır (ekrandan, 00:10:00).
- Tasarım adımları (ekrandan, 00:10:00)
  - Numaraya uygun desen.
  - Deseni yakalayan durum diyagramı.
  - Sistemin doğruluk tablosu: flip-flopların mevcut durumu, giriş biti, flip-flopların sonraki durumu, flip-flopların alması gereken girişler ve devre çıktısı.
  - Flip-flop girişlerinin cebirsel olarak ya da Karnaugh haritalarıyla sadeleştirilmesi; sadeleştirmenin nasıl yapıldığının gösterilmesi.
  - Devrenin seçilen flip-flop tipi ve gerekli kapılarla simülasyon programında gerçeklenmesi; programın ürettiği doğruluk tablosunun elle çıkarılan tabloyla uyumlu olması.

## Hocanın Özellikle Vurguladığı Kısımlar

- Tek girişli sıralı devre
  - Girişte sürekli 0 ve 1 akar; bu yüzden doğruluk tablosunda tek bir giriş değişkeni vardır. Sonraki durum ve çıktı, flip-flopların mevcut durumuna ve bu tek girişe göre belirlenir.
- Çıktı durumla birlikte üretilir
  - Devrenin, desenin tamamlandığı duruma geçildiğinde 1 çıktısı üretmesi beklenir. Hoca, Mealy mi Moore mu bir diyagram çizileceğinin bu tanımdan kestirilebileceğini söyler; tanım, çıktının duruma bağlı olduğu Moore yapısına uyar.
- Kullanılmayan durumlar
  - 3 flip-flop 8 durum verir, ama tasarımın 5-6 durumu olabilir; 2 flip-flopla 3 durum da kullanılabilir. Kullanılmayan durumlar için bir şey yapmak gerekmez, tabloda X (önemsiz) olarak gösterilip sadeleştirmede kullanılabilir.
- Kapsamlı doğruluk tablosu
  - Tablo büyükçe olur; flip-flopların mevcut durumu, giriş, sonraki durum ve çıktı birlikte yazılır.

## Kısa Tekrar Notları

- Desen yakalayıcı: 1 bit giriş, 1 bit çıktı, desen tamamlanınca çıktı 1.
- Desen numaradan 5 bitlik mod-2 değerleriyle türetilir, ters sırada yazılır.
- Son hane çiftse JK, tekse D flip-flop.
- Adımlar: desen, durum diyagramı, durum/doğruluk tablosu, flip-flop giriş tablosu, sadeleştirme (K-haritası ya da cebir), simülasyonda gerçekleme.
- Kullanılmayan flip-flop durumları önemsiz (X) terimdir.
- Simülasyonda devrenin doğruluk tablosu elle çıkarılan tabloyla karşılaştırılır (Logisim ve Digital bu özelliği sunar).

## Detaylı Açıklamalar

- Bu oturum bir laboratuvar uygulamasıdır; hoca yeni konu anlatmaz, flip-flop ile desen yakalama sorusunu açıklar. Soru, sıralı devre tasarımının bütün adımlarını bir arada uygulatır: davranışı durum diyagramına çevirmek, durumları ikili kodlamak, seçilen flip-flop tipinin uyarma (excitation) koşullarına göre giriş fonksiyonlarını çıkarmak, bunları sadeleştirmek ve devreyi kurup doğrulamak.
- Desen yakalayıcıda her durum, o ana kadar desenin ne kadarının doğru geldiğini temsil eder. 5 bitlik bir desen için başlangıç durumu ve desenin 1, 2, 3, 4 ve 5 bitinin tamamlandığı durumlar düşünülebilir; bu da 6 durum, yani 3 flip-flop eder. Desen bozulduğunda devre başa değil, gelen bitlerin desenin başıyla en uzun örtüşen durumuna döner; böylece desen yakalandıktan hemen sonra yeniden yakalanabilir.
- JK flip-flop kullanıldığında tabloya her flip-flop için J ve K sütunları eklenir; D flip-flop kullanıldığında D girişi doğrudan sonraki durumdur. Bu girişler mevcut durum bitleri ve giriş bitinin fonksiyonu olarak Karnaugh haritasıyla sadeleştirilir; kullanılmayan durumlar X olarak haritaya girer.
- Uydurma örnek numara (10001098) için desen $10010$, flip-flop tipi JK'dır. Bu örneğin tam tasarımı derste verilmemiştir; genişletilmiş notta ajan tarafından python ile doğrulanmış bir çözüm yer alır.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
