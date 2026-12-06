# Ders 14 Çalışma Özeti

## Genel Konular

- JavaFX ile masaüstü GUI uygulaması
  - Komut satırından `Scanner` ile girdi alıp `System.out.println` ile çıktı vermek yerine, kullanıcıyla pencere üzerinden etkileşen bir arayüz kurulur.
  - Örnek proje iki sınıftan oluşur: `gui` paketinde `Person.java` ve `Gui.java` (ekrandan, 00:15:00 ve 00:45:00).
  - Örnek, bir "Kayıt Ekranı" penceresinde kişi bilgisi alıp bir `ArrayList<Person>` listesine ekler.
- Projeye JavaFX kütüphanelerinin eklenmesi (Eclipse)
  - Proje üzerinde sağ tık → Build Path → Configure Build Path → Libraries → Modulepath → "Add External JARs" ile JavaFX `.jar` dosyaları (`javafx.base`, `javafx.controls`, `javafx.fxml`, `javafx.graphics`, `javafx.media`, `javafx.swing`, `javafx.web`, `javafx-swt`) eklenir (ekrandan, 00:45:00).
  - Çalıştırırken JavaFX modül hatası alınırsa: Properties → Run/Debug Settings → ilgili çalıştırma yapılandırması → Edit → Arguments bölümüne JavaFX kütüphane klasörü modül yolu olarak verilir ve hata veren modüller (örn. `javafx.controls`, `javafx.fxml`) `--add-modules` ile virgülle ayrılarak yazılır.
- `Person` sınıfı (ekrandan, 00:15:00)
  - Alanlar: `private String isim`, `private String soyisim`, `private LocalDate dogum`, `private boolean cinsiyet`, `private String bolum`.
  - Beş parametreli bir kurucu, parametresiz (varsayılan) bir kurucu, getter ve setter metotları vardır; başka metot yoktur.
- `Gui` sınıfının iskeleti
  - `public class Gui extends Application`: GUI'li bir masaüstü uygulaması için sınıf `Application` sınıfından kalıtılır.
  - Tek alanı `private ArrayList<Person> kisiler;` listesidir.
  - `start(Stage primaryStage)` metodu override edilir; pencere açıldığında oluşacak her şey (bileşenler, butonların davranışı) bu metodun içinde tanımlanır.
  - `main` metodu `launch(...)` çağırır; bu çağrı `start` metodundaki kodu çalıştırır.
- Arayüz bileşenleri (kontroller)
  - `Label`: pencereye yazı/etiket koyar. Örnek: `tanim.setText("Hoşgeldiniz. Bu bir kayıt ekranıdır.")`, `setLayoutX(180)`, `setLayoutY(20)` (ekrandan, 00:25:00).
  - `TextField`: kullanıcının metin girdiği tek satırlık alan (isim, soyisim). Uzun metin için `TextArea`, yalnız sayı alan ya da biçim zorlayan özel türleri vardır.
  - `DatePicker`: takvimden tarih seçtirir; kullanıcının tarihi farklı biçimlerde (nokta, eğik çizgi, yazıyla) yazmasının önüne geçer.
  - `ToggleButton`: basılı/basılı değil (true/false) iki durumlu buton. Örnekte "Kadın" ve "Erkek" butonları (ekrandan, 00:30:00).
  - `ToggleGroup`: aynı gruba eklenen toggle butonlardan aynı anda yalnız biri seçili olabilir; gruplanmamış toggle butonların hepsi birlikte seçilebilir.
  - `ChoiceBox`: açılır liste; öğeler `getItems().add(...)` ile eklenir ("Bilgisayar Mühendisliği", "Elektrik Mühendisliği") (ekrandan, 00:30:00).
  - `Button`: "Kaydet" ve "Listedeki Kişiler" butonları.
  - `Popup`: ekrana açılan uyarı/bilgi kutusu.
- Bileşenlerin pencereye yerleştirilmesi
  - Oluşturulan bileşenler bir `Pane` içine eklenmedikçe ekranda görünmez: `Pane root = new Pane();` ve her bileşen için `root.getChildren().add(...)` (ekrandan, 00:35:00).
  - `Pane`, 500×500 boyutlu bir `Scene` içine verilir; sahne `primaryStage.setScene(...)` ile pencereye konur, `setTitle(...)` ile başlık verilir, `show()` ile pencere açılır.
- Olay yönetimi (event handling)
  - Butona basıldığında çalışacak kod `kaydet.setOnAction(new EventHandler<ActionEvent>() { ... })` ile verilir; bu, önceki derslerde anlatılan iç (anonim) sınıf yapısıdır (ekrandan, 00:40:00).
  - İç sınıfta `handle(ActionEvent event)` metodu override edilir; butona tıklandığında ne olacaksa buraya yazılır.
  - "Kaydet" işleyicisi: isim ya da soyisim boşsa (`compareTo("") == 0`) `Popup` içinde "EKLEYEMEDIM" yazısı gösterilir; değilse yeni bir `Person` oluşturulup alanları doldurulur ve `kisiler.add(theKisi)` ile listeye eklenir.
  - "Listedeki Kişiler" işleyicisi listedeki kişileri konsola yazar.

## Hocanın Özellikle Vurguladığı Kısımlar

- Mutlak piksel konumu ve boyut kullanmanın sakıncası
  - Pencereyi 500×500 piksel ve bileşenleri sabit piksel konumlarıyla vermek hızlı bir örnek içindir; ekran çözünürlüğü değiştikçe uygulamanın kapladığı alan çok farklı olur (yüksek çözünürlüklü ekranda pencere küçük kalır).
  - Kullanılabilirlik için çözünürlük okunup boyutlar (gerekirse yazı boyutları da) oransal hesaplanmalıdır.
- Bileşen oluşturmak yetmez, panele eklemek gerekir
  - Bir `ArrayList`'e `add` ile eklenmeyen nesnenin listeye girmemesi gibi, `root.getChildren().add(...)` ile eklenmeyen bileşen de pencerede görünmez.
- Toggle butonlarda gruplama
  - Cinsiyet gibi birbirini dışlayan seçeneklerde toggle butonlar bir `ToggleGroup`'a eklenmelidir; birden fazla seçeneğin işaretlenebileceği durumlarda gruplama yapılmaz.
- Buton olayları iç sınıflarla yazılır
  - `EventHandler` iç sınıfının `handle` metodu override edilir; buton nesnesinin kendisine dokunulmaz.
- JavaFX bileşenlerinin çok sayıda metodu vardır
  - IDE'nin kod tamamlama listesi (`tanim.` yazınca) arka plan, kenarlık, hizalama, yazı tipi, ipucu (tooltip) gibi ayarların hepsini gösterir (ekrandan, 00:20:00).

## Kısa Tekrar Notları

- GUI sınıfı `Application`'dan kalıtılır; `start(Stage)` override edilir; `main` içinde `launch` çağrılır.
- `Label` çıktı, `TextField` girdi içindir; `DatePicker` tarih, `ChoiceBox` listeden seçim, `ToggleButton` iki durumlu seçim sağlar.
- Birbirini dışlayan toggle butonlar `ToggleGroup` ile bağlanır.
- Bileşenler `Pane` → `Scene` → `Stage` zinciriyle görünür olur; `stage.show()` pencereyi açar.
- `setLayoutX` / `setLayoutY` bileşenin panel içindeki piksel konumunu verir (sol üst köşe başlangıç).
- Buton davranışı: `setOnAction(new EventHandler<ActionEvent>() { public void handle(ActionEvent e) {...} })`.
- `DatePicker.getValue()` ve `ChoiceBox.getValue()` seçim yapılmamışsa `null` döner; kodda bu kontrol edilir.
- Sabit piksel boyutları çözünürlüğe göre kötü görünür; oransal boyut tercih edilmelidir.

## Detaylı Açıklamalar

- Örnek uygulamanın akışı
  - Uygulama açıldığında "Kayıt Ekranı" başlıklı bir pencerede üstte karşılama etiketi, altında İsim, Soyisim, Doğum Tarihi, Cinsiyet ve Bölüm etiketleri ile bunların karşısındaki `TextField`, `DatePicker`, iki `ToggleButton` ve `ChoiceBox` yer alır; en altta "Kaydet" ve "Listedeki Kişiler" butonları vardır (ekrandan, 00:25:00 ve 00:30:00).
  - Etiketler `setLayoutX(100)` hizasında, giriş bileşenleri `setLayoutX(200)` hizasındadır; satırlar `setLayoutY` değerleriyle (100–105, 145, …, 225, 265, 325, …) alt alta dizilir (ekrandan, 00:25:00 ve 00:30:00).
  - Hoca karşılama etiketinin konumunu (180, 20)'den (20, 20)'ye değiştirerek etiketin pencerenin sol üstüne kaydığını gösterdi; böylece koordinatların sol üst köşeden ölçüldüğü görüldü.
- "Kaydet" butonunun işleyicisi (ekrandan, 00:40:00)

  ```java
  kaydet.setOnAction(new EventHandler<ActionEvent>() {
      @Override
      public void handle(ActionEvent event) {
          if (isim.getText().toString().compareTo("") == 0 || soyisim.getText().toString().compareTo("") == 0) {
              state.setText("EKLEYEMEDIM");
              popup.getContent().add(state);
              if (!popup.isShowing())
                  popup.show(primaryStage);
              else
                  popup.hide();
          } else {
              Person theKisi = new Person();
              theKisi.setIsim(isim.getText());
              theKisi.setSoyisim(soyisim.getText());
              if (dogum.getValue() != null)
                  theKisi.setDogum(dogum.getValue());
              else
                  theKisi.setDogum(LocalDate.MIN);

              if (!kadin.isSelected() && !erkek.isSelected())
                  theKisi.setCinsiyet(true);
              else
                  theKisi.setCinsiyet(kadin.isSelected());

              if (bolum.getValue() != null)
                  theKisi.setBolum(bolum.getValue().toString());
              else
                  theKisi.setBolum("Bölümsüz");

              kisiler.add(theKisi);
              System.out.println(kisiler.size());
          }
      }
  });
  ```

  - Son satırdaki `System.out.println(kisiler.size());` ekranda önce yorum satırıydı; hoca derste açtı ve her kayıttan sonra liste boyutu konsola yazıldı.
  - İsim ya da soyisim boşsa kişi eklenmez, açılır kutuda "EKLEYEMEDIM" yazısı çıkar. Derste bu uyarı görüldü ama konumu iyi ayarlanmadığı için pencerede düzgün yerleşmedi; hoca uyarının konum ve boyutunun doğru verilmesi gerektiğini söyledi.
- Programın çıktısı
  - Ad ve soyad girilip tarih ve bölüm seçilmeden, "Erkek" seçili kaydedilen bir kişi için "Listedeki Kişiler" çıktısı: ad ve soyad bitişik, `-999999999-01-01`, `Bölümsüz`, `false` (ekrandan, 00:45:00).
  - `-999999999-01-01`, `LocalDate.MIN` değerinin yazdırılmış hâlidir (Java ile çalıştırılarak doğrulandı). Yani tarih seçilmezse "şu anki tarih" değil, `LocalDate` türünün en küçük değeri atanır.
  - Cinsiyet alanı `kadin.isSelected()` değerini aldığı için "Kadın" seçilirse `true`, "Erkek" seçilirse `false` saklanır; hiçbiri seçilmezse kod `true` atar.
- Ders sonrası not
  - Hoca kodu anlatırken doğum tarihi seçilmezse "şu anki zamanın" yerleştirildiğini ve "erkekse true, kadınsa false" olduğunu söyledi. Ekrandaki kod `LocalDate.MIN` atıyor ve cinsiyeti `kadin.isSelected()` ile belirliyor; hoca da çıktıda erkek için `false` göründüğünü fark etti.
- Geliştirme önerisi
  - Hoca, "Listedeki Kişiler" butonunun kişileri konsola yazmasının yalnız kontrol amaçlı olduğunu, normalde kişilerin arayüzde bir tablo (`TableView` benzeri) içinde ya da ayrı bir sayfada gösterilmesi gerektiğini söyledi ve bunu denemeyi önerdi. <!-- BELİRSİZ: "Listedeki Kişiler" işleyicisinin kodu karelerde görünmüyor; çıktı sırası ad+soyad, doğum tarihi, bölüm, cinsiyet biçiminde. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
