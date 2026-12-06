# Ders 14 Genişletilmiş Notu: JavaFX ile Grafik Kullanıcı Arayüzü (GUI) Örneği

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Neden Grafik Arayüz?
- 2. Projenin Hazırlanması ve JavaFX Kütüphanelerinin Eklenmesi
- 3. Person Sınıfı
- 4. Gui Sınıfının İskeleti: Application, start ve launch
- 5. Label ve Piksel Konumları
- 6. TextField ve DatePicker
- 7. ToggleButton ve ToggleGroup
- 8. ChoiceBox ve Butonlar
- 9. Bileşenleri Pencereye Yerleştirmek: Pane, Scene, Stage
- 10. Olay Yönetimi: setOnAction ve EventHandler
- 11. Uygulamanın Çalıştırılması ve Çıktının Okunması
- Örnek Sorular

## 1. Neden Grafik Arayüz?

Hoca derse, tüm şubelerin ortak işlediği konuların bittiğini, bu son haftada kendi müfredatında yer alan ve projelerde de kullanılabilecek bir konuyu, grafik kullanıcı arayüzünü (GUI) göstereceğini söyleyerek başladı. Şimdiye kadar yazılan programlar girdiyi `Scanner` sınıfıyla komut satırından alıyor, çıktıyı `System.out.println` ile konsola yazıyordu. Hocaya göre GUI olmadan yalnız komut satırıyla işleyen bir program, nesneye yönelik dillerle yazılan gerçek uygulamaların alışılmış biçimi değildir. Bu derste JavaFX kullanılarak bir masaüstü "kayıt ekranı" uygulaması adım adım incelendi.

Hoca örneği yeni baştan yazmadı; hazırladığı iki dosyayı (`Person.java` ve `Gui.java`) açıp satır satır anlattı ve çalıştırarak her bileşenin ekranda nasıl göründüğünü gösterdi. Kendi ifadesiyle konu "derya deniz"dir; bu örnek yalnız temel yapı taşlarını tanıtır.

## 2. Projenin Hazırlanması ve JavaFX Kütüphanelerinin Eklenmesi

Önce Eclipse'te bir proje açılır, `src` altında `gui` adlı bir paket oluşturulur ve `Person.java` ile `Gui.java` bu paketin içine konur (ekrandan, 00:45:00). JavaFX, JDK ile birlikte gelmediği için kütüphaneleri ayrıca projeye eklenmelidir; bunlar olmadan `Gui` sınıfındaki JavaFX sınıfları derlenip çalıştırılamaz.

Kütüphaneleri eklemek için:

- Proje üzerinde sağ tıklanır, Build Path ayarı (Java Build Path) açılır.
- Libraries sekmesinde **Modulepath** seçilir ve "Add External JARs" ile JavaFX klasöründeki `.jar` dosyalarının hepsi seçilir.
- Apply and Close denir; kütüphaneler proje ağacında "Referenced Libraries" altında görünür.

Ekrandaki proje ağacında eklenen kütüphaneler şunlardır: `javafx.base.jar`, `javafx.controls.jar`, `javafx.fxml.jar`, `javafx.graphics.jar`, `javafx.media.jar`, `javafx.swing.jar`, `javafx.web.jar`, `javafx-swt.jar`; proje JRE olarak JavaSE-17 kullanıyor (ekrandan, 00:45:00).

Bazı bilgisayarlarda (Java sürümüne bağlı olarak) program çalıştırılırken JavaFX modüllerinin bulunamadığına dair hatalar alınabilir. Bunun için:

- Projenin Properties penceresinde Run/Debug Settings bölümüne gelinir.
- Çalıştırma yapılandırması seçilir (yoksa bir kez çalıştırmayı denemek onu oluşturur; adı önemli değildir) ve Edit'e tıklanır.
- Arguments bölümüne JavaFX kütüphane klasörünün yolu modül yolu olarak yazılır ve hata veren modüller (örneğin `javafx.controls`, `javafx.fxml`) "add modules" ile virgülle ayrılarak eklenir.

<!-- BELİRSİZ: Arguments alanına yazılan tam metin karelerde görünmüyor; altyazıda modül yolu ve "add module" ifadeleri geçiyor. -->

> **Ek bilgi (derste anlatılmadı):** Bu alana genellikle `--module-path "<javafx-sdk>/lib" --add-modules javafx.controls,javafx.fxml` biçiminde bir VM argümanı yazılır. `--module-path` JVM'e modüllerin nerede olduğunu, `--add-modules` ise hangi modüllerin yükleneceğini söyler.

## 3. Person Sınıfı

`Person` sınıfı, arayüzden girilecek kişi bilgisini tutan sıradan bir veri sınıfıdır (ekrandan, 00:15:00):

```java
package gui;

import java.time.LocalDate;

public class Person {
    private String isim;
    private String soyisim;
    private LocalDate dogum;
    private boolean cinsiyet;
    private String bolum;

    public Person(String isim, String soyisim, LocalDate dogum, boolean cinsiyet, String bolum) {
        this.isim = isim;
        this.soyisim = soyisim;
        this.dogum = dogum;
        this.cinsiyet = cinsiyet;
        this.bolum = bolum;
    }

    public Person() {

    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    // getSoyisim, setSoyisim ve diğer alanların getter/setter metotları
    // aynı kalıpla devam ediyor.
}
```

Sınıfta isim, soyisim, doğum tarihi (`LocalDate`), cinsiyet ve bölüm alanları vardır. Cinsiyet `boolean` tutulmuştur; hoca bunun, tasarlanan sistemde yalnız iki seçenek olduğu anlamına geldiğini belirtti. Beş parametreli bir kurucu, hiç parametresi olmayan bir varsayılan kurucu ve alanların getter/setter metotları dışında metot yoktur. Dönemin son haftası olduğu için hoca kurucu ve getter/setter ayrıntısına girmedi.

<!-- BELİRSİZ: Getter/setter metotlarının geri kalanı karelerde görünmüyor; çıktıdaki cinsiyet değerine göre boolean alan için bir getter bulunuyor. -->

## 4. Gui Sınıfının İskeleti: Application, start ve launch

`Gui.java` dosyasının başında çok sayıda JavaFX sınıfı içe aktarılır (ekrandan, 00:45:00):

```java
package gui;

import java.time.LocalDate;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.Popup;

public class Gui extends Application {

    private ArrayList<Person> kisiler;

    @SuppressWarnings({ "rawtypes", "unchecked" })
    @Override
    public void start(Stage primaryStage) {
        kisiler = new ArrayList<>();
        ...
    }
}
```

Hoca burada üç noktanın altını çizdi:

- **Kalıtım:** GUI'si olan bir masaüstü uygulaması isteniyorsa sınıf, adı ne olursa olsun, `Application` sınıfından kalıtılmalıdır (`extends Application`).
- **Tek alan:** Sınıfın tek alanı `kisiler` adlı `ArrayList<Person>` listesidir. Arayüzden girilen her kişi `Person` nesnesi olarak oluşturulup bu listeye eklenecektir.
- **start metodu:** `start` metodu override edilir ve içeriğini programcı belirler. Arayüz çalıştırıldığında açılacak pencere, içindeki butonlar ve bu butonların yapacağı işler bu metodun içinde tanımlanır. Metoda bir `Stage` nesnesi parametre olarak geçirilir; bu, açılacak penceredir.

Sınıfın sonunda bir `main` metodu vardır. Java programlarının başlangıç noktası olan `main`, `launch` metodunu çağırır; `launch` çağrıldığında `start` altına yazılan kodlar çalışır.

Kodun başındaki `@SuppressWarnings` notu, çeşitli derleyici uyarılarını bastırmak için konmuştur; hoca bunun önemli olmadığını söyledi.

## 5. Label ve Piksel Konumları

### 5.1 Label

`Label`, açılan pencerenin içine bir etiket yapıştırmak, yani bir yazı yazmak için kullanılan sınıftır. Örnekte `tanim` adlı bir `Label` nesnesi oluşturulur (ekrandan, 00:25:00):

```java
Label tanim = new Label();
tanim.setText("Hoşgeldiniz. Bu bir kayıt ekranıdır.");
tanim.setLayoutX(180);
tanim.setLayoutY(20);
```

Hoca `tanim.` yazıp Eclipse'in kod tamamlama listesini açarak bu sınıfın ne kadar çok metodu olduğunu gösterdi (ekrandan, 00:20:00). Listede `applyCss()`, `autosize()`, `backgroundProperty()`, `blendModeProperty()`, `borderProperty()`, `cacheProperty()` gibi metotlar görünüyor. Bu metotlarla şunlar ayarlanabilir:

- Erişilebilirlikle ilgili özellikler, üzerine tıklandığında bir iş yapıp yapmaması.
- Hizalama (örneğin sağ üste yaslama), otomatik boyutlanma.
- Arka plan rengi ve diğer görünüş özellikleri, kenarlık (köşeli mi, kalın mı).
- Yazı tipi: hem boyutu hem karakter tipi.
- Fare üzerine gelince çıkan açıklama (ipucu). Hoca, birçok uygulamada "Kaydet" gibi bir simgenin üzerine gelince küçük bir açıklama kutusunun açıldığını hatırlattı.

Bu özellikler set edildikten sonra karşılık gelen get metotlarıyla okunabilir. Örnekte yalnız `setText` kullanılmıştır.

### 5.2 Konum ve pencere boyutu

`setLayoutX` ve `setLayoutY`, bileşenin ana pencere içindeki konumunu piksel olarak verir. Hoca önce kodun sonuna inip pencerenin boyutunu gösterdi: 500×500 piksellik bir sahne (scene) oluşturulmuştur.

Program çalıştırıldığında "Kayıt Ekranı" başlıklı pencerede karşılama yazısının yatayda 180, dikeyde 20 pikselden başladığı görüldü (ekrandan, 00:25:00). Hoca ardından X değerini 20 yaparak programı yeniden çalıştırdı; yazı pencerenin sol üst köşesine yakın bir yere kaydı. Böylece koordinatların pencerenin sol üst köşesinden ölçüldüğü ve bileşenin istenen yere yerleştirilebileceği görüldü.

> **Hocanın vurgusu:** Pencereyi 500×500 piksel gibi sabit bir boyutla açmak yalnız örnek içindir. Kullanıcının ekran çözünürlüğü bilinmez. Hoca kendi ekranının genişliğinin yaklaşık 1600 piksel olduğunu, bu durumda pencerenin ekrana yan yana üç kez sığacağını, 4K bir ekranda ise çok küçük kalacağını söyledi. Kullanılabilirliği artırmak için çözünürlük okunmalı, boyutlar (gerekirse yazı boyutları da) oransal olarak hesaplanmalıdır.

## 6. TextField ve DatePicker

### 6.1 TextField

Karşılama etiketinden sonra bir `Label` daha ("İsim") ve onun karşısında bir `TextField` tanımlanır (ekrandan, 00:25:00):

```java
Label isim_tag = new Label();
isim_tag.setText("İsim");
isim_tag.setLayoutX(100);
isim_tag.setLayoutY(105);

TextField isim = new TextField();
isim.setLayoutX(200);
isim.setLayoutY(100);

Label soyisim_tag = new Label();
soyisim_tag.setText("Soyisim");
soyisim_tag.setLayoutX(100);
soyisim_tag.setLayoutY(145);
```

`TextField`, kullanıcının içine bir metin, cümle ya da yalnız karakter veya rakam yazabildiği alandır. Formlarda ad ya da e-posta sorulan kutular genellikle `TextField`'dır. Hoca bunu komut satırı programlarıyla karşılaştırdı: komut satırında girdi `Scanner` ile alınıp çıktı `print` ile yazılıyordu; arayüzde çıktı için `Label`, girdi için `TextField` kullanılabilir.

`TextField`'ın birçok çeşidi vardır:

- Yalnız sayı girilmesine izin veren alanlar.
- Uzun metinler (örneğin bir şikâyet metni) için boyutu ayarlanabilen `TextArea`.
- Kullanıcıyı belli bir biçime zorlayan özel alanlar; örneğin e-posta adresinin "@" işaretinden önceki ve sonraki kısımlarını ayrı alanlarda isteyen yapılar.

Soyisim için de aynı yapı kullanılır: önce bir `Label`, ardından bir `TextField`.

<!-- BELİRSİZ: Soyisim TextField'ı, doğum tarihi etiketi ve DatePicker satırları (yaklaşık 51-67. satırlar) karelerde görünmüyor; bileşen adları sonraki kodda `soyisim`, `dogum_tag`, `dogum`, `cinsiyet_tag` olarak geçiyor. -->

### 6.2 DatePicker

Doğum tarihi için bir etiket ve JavaFX'in `DatePicker` bileşeni kullanılır. Görünüşü bir `TextField`'a benzer, içine elle metin de yazılabilir; fakat yanındaki düğmeye basınca bir takvim açılır ve tarih buradan seçilir.

Hoca tarih seçicinin önemini günlük örneklerle anlattı: kişisel bilgi alınırken doğum tarihi, uçak bileti rezervasyonunda yolculuk tarihi gerekir. Tarih elle yazdırıldığında programcı eğik çizgi beklerken kullanıcı nokta koyabilir ya da tarihi "31 Mayıs 2023" diye yazıyla girebilir. Tarihi istenen biçimde almanın en güvenli yolu `DatePicker` gibi bir yapı kullanmaktır.

## 7. ToggleButton ve ToggleGroup

### 7.1 ToggleButton

Cinsiyet için iki `ToggleButton` kullanılmıştır (ekrandan, 00:30:00):

```java
cinsiyet_tag.setLayoutX(100);
cinsiyet_tag.setLayoutY(225);

ToggleButton kadin = new ToggleButton();
kadin.setText("Kadın");
kadin.setLayoutX(200);
kadin.setLayoutY(225);

ToggleButton erkek = new ToggleButton();
erkek.setText("Erkek");
erkek.setLayoutX(250);
erkek.setLayoutY(225);
```

Toggle buton, basıldığında arka planı koyulaşarak basılı kaldığını gösteren, tekrar basılınca eski hâline dönen butondur. İki durumu vardır: basılı ya da basılı değil, yani true ya da false. Hoca bunu yanıp sönen bir lambaya benzetti: basıldı, bırakıldı, basıldı, bırakıldı.

### 7.2 ToggleGroup

Hoca toggle butonlarla ilgili özel bir noktayı programı çalıştırarak gösterdi. Gruplanmamış toggle butonların hepsi aynı anda basılı olabilir: pencerede hem "Erkek" hem "Kadın" basılı duruyordu. Cinsiyet gibi birbirini dışlayan seçeneklerde bu istenmez. Toggle butonların birbirine göre de toggle davranması, yani birini seçince diğerinin bırakılması isteniyorsa bir `ToggleGroup` oluşturulur ve seçilen toggle butonlar bu gruba eklenir. Gruba eklendiğinde "Kadın" seçilince "Erkek" pasifleşir, "Erkek" seçilince "Kadın" pasifleşir.

Bazen bu davranış istenmez. Örneğin bir anket verisi toplanırken kullanıcının dört seçeneğin hepsini birden işaretleyebilmesi gerekebilir; o durumda butonlar gruba bağlanmaz.

<!-- BELİRSİZ: ToggleGroup'u kuran satırlar karelerde görünmüyor; `ToggleGroup` sınıfı dosyanın başında içe aktarılmış. -->

> **Ek bilgi (derste anlatılmadı):** JavaFX'te gruplama tipik olarak `ToggleGroup grup = new ToggleGroup();` ve ardından her buton için `kadin.setToggleGroup(grup);` gibi bir çağrıyla yapılır. Seçili buton `grup.getSelectedToggle()` ile okunabilir. Bu satırlar JavaFX kurulu olmadığı için derlenmedi.

## 8. ChoiceBox ve Butonlar

### 8.1 ChoiceBox

Öğrencinin bölümü için bir etiket ve bir `ChoiceBox` yerleştirilmiştir (ekrandan, 00:30:00):

```java
Label bolum_tag = new Label();
bolum_tag.setText("Bölüm");
bolum_tag.setLayoutX(100);
bolum_tag.setLayoutY(265);

ChoiceBox bolum = new ChoiceBox();
bolum.setLayoutX(200);
bolum.setLayoutY(265);
bolum.getItems().add("Bilgisayar Mühendisliği");
bolum.getItems().add("Elektrik Mühendisliği");
```

`ChoiceBox` açılır bir listedir; `getItems().add(...)` ile eklenen her öğe listede görünür ve kullanıcıdan bunlardan birini seçmesi beklenir. Başka arayüzlerde "selection box" adıyla da karşılaşılabilir. Hoca bu bileşenin de birçok çeşidi olduğunu anlattı:

- İç içe geçmiş seçim kutuları.
- Örneğin 30 seçenekten en fazla 7 tanesinin ya da istenen sayıda seçeneğin seçilebildiği, öğelerin yanında onay kutusu (checkbox) bulunan listeler.
- Açıldığında en üstte bir arama alanı bulunan, liste içinde arama yapmayı sağlayan sürümler.

Bunların hepsi JavaFX'in sağladığı GUI modülleridir.

### 8.2 Butonlar

İki buton tanımlanmıştır (ekrandan, 00:30:00):

```java
Button kaydet = new Button();
kaydet.setText("Kaydet");
kaydet.setLayoutX(200);
kaydet.setLayoutY(325);

Button tumkisiler = new Button();
tumkisiler.setText("Listedeki Kişiler");
tumkisiler.setLayoutX(200);
// ...
tumkisiler.setLayoutY(425);
```

Hoca, butonun nesne adı (`kaydet`) ile üzerinde yazan metnin ("Kaydet") ayrı şeyler olduğuna dikkat çekti; bu örnekte ikisi aynı seçilmiştir. İkinci buton `tumkisiler` adlı, üzerinde "Listedeki Kişiler" yazan butondur.

<!-- BELİRSİZ: `tumkisiler.setLayoutX(...)` satırından sonraki 100-104. satırlar karelerde tam görünmüyor; Y konumu 425 olarak okundu. -->

### 8.3 Durum etiketi ve Popup

Butonlardan sonra bir `Label` ve bir `Popup` daha tanımlanır (ekrandan, 00:35:00):

```java
Label state = new Label();
state.setLayoutX(200);
state.setLayoutY(365);

Popup popup = new Popup();
```

Bu etiketin içine başlangıçta bir şey yazılmamıştır. `Popup`, ekrana açılan bir uyarı ya da bilgi kutusudur. Bu ikisi, aşağıda "Kaydet" butonunda ad veya soyad boş bırakıldığında uyarı göstermek için kullanılır.

## 9. Bileşenleri Pencereye Yerleştirmek: Pane, Scene, Stage

### 9.1 Pane

Bütün bu etiketler, butonlar, seçim kutuları oluşturuldu ama bir panele eklenmedikçe "havada" dururlar ve pencerede görünmezler. Hoca bunu `ArrayList` ile karşılaştırdı: `insanlar` adlı bir listeniz ve `Person` sınıfından beş nesneniz olsa bile, bu nesneleri `add` ile eklemediğiniz sürece listeye girmezler. Aynı şekilde bileşenlerin konumunu vermek de onları pencereye eklemez; bunu ayrıca yapmak gerekir.

Bunun için bir `Pane` tanımlanır. `Pane`, açılan pencerenin içinde bileşenlerin yerleştirileceği alandır. Her bileşen `getChildren()` metodunun döndürdüğü listeye `add` ile tek tek eklenir (ekrandan, 00:35:00):

```java
Pane root = new Pane();
root.getChildren().add(tanim);
root.getChildren().add(kaydet);
root.getChildren().add(isim);
root.getChildren().add(isim_tag);
root.getChildren().add(soyisim);
root.getChildren().add(soyisim_tag);
root.getChildren().add(dogum);
root.getChildren().add(dogum_tag);
root.getChildren().add(cinsiyet_tag);
root.getChildren().add(kadin);
root.getChildren().add(erkek);
root.getChildren().add(bolum);
root.getChildren().add(bolum_tag);
root.getChildren().add(tumkisiler);
```

Bileşenler eklendiğinde artık bütün yapı bir arada ve her birinin birbirine göre konumu belli olur.

### 9.2 Scene ve Stage

Ardından ana ekran, yani 500×500'lük `Scene` oluşturulur ve `Pane` ona verilir (`new Scene(...)`). Böylece göreli konumları belirlenmiş bütün bileşenler, kapatma düğmesi vb. bulunan bir pencere içeriğine yerleştirilmiş olur.

`start` metoduna parametre olarak geçirilen `Stage` nesnesi burada kullanılır:

- `setTitle(...)` ile uygulamanın (pencerenin) başlığı verilir; örnekte pencere başlığı "Kayıt Ekranı"dır (ekrandan, 00:25:00).
- Oluşturulan sahne bu `Stage`'in içine konur.
- `show()` metodu çalıştırıldığı anda pencere açılır ve uygulama çalışır.

<!-- BELİRSİZ: `Scene` oluşturma ve `primaryStage` satırları ile `main` metodu karelerde görünmüyor; altyazıya göre anlatıldı. -->

> **Ek bilgi (derste anlatılmadı):** Bu satırlar genellikle `Scene scene = new Scene(root, 500, 500); primaryStage.setTitle("Kayıt Ekranı"); primaryStage.setScene(scene); primaryStage.show();` ve `public static void main(String[] args) { launch(args); }` biçimindedir.

Hoca kodun her sınıfının ayrıntılı metotlarına tek tek bakmadı; kodu paylaştığını, öğrencilerin bileşenlerin diğer metotlarını kendilerinin inceleyebileceğini söyledi.

## 10. Olay Yönetimi: setOnAction ve EventHandler

### 10.1 İç sınıfla olay işleyici

Hocanın bu derste asıl vurgulamak istediği nokta butonların davranışıdır. "Kaydet" ve "Listedeki Kişiler" butonlarına basıldığında bir işlem gerçekleşmeli, bir fonksiyon çalışmalıdır. Bunun için butonun `setOnAction` metodu kullanılır ve ona bir `EventHandler` nesnesi verilir. Hoca bunun, daha önce anlattığı iç sınıf (inner class) yapısı olduğunu hatırlattı: `new EventHandler<ActionEvent>() { ... }` ifadesi yerinde tanımlanan bir sınıftır.

Bu yapı bir olayın (event) gerçekleşmesini bekler; butona basılmadıkça çalışmaz. Hoca bir ayrıntıya da değindi: butona basmak ile basılan butonu bırakmak farklı olaylar olarak değerlendirilebilir; işlem ya basıldığında ya da bırakıldığında çalıştırılabilir.

İç sınıfın içinde `handle` adlı bir metot vardır. Butonun kendisine hiç dokunulmaz; yalnız `handle` metodu override edilir. Bu metodun içine yazılan kod, butona tıklandığı anda ne olması isteniyorsa odur.

### 10.2 "Kaydet" butonunun işleyicisi

Kod şöyledir (ekrandan, 00:35:00 ve 00:40:00):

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
//          System.out.println(kisiler.size());
        }
    }
});
```

Adım adım:

- **Boş alan kontrolü:** `isim` alanının metni `getText()` ile alınır ve boş metinle karşılaştırılır. `compareTo("")` sonucu 0 ise alan boştur. İsim ya da soyisim boşsa `state` etiketine "EKLEYEMEDIM" yazılır, etiket `popup`'ın içeriğine eklenir; açılır kutu görünmüyorsa gösterilir, görünüyorsa gizlenir. Yani kişinin adını ve soyadını mutlaka girmesi gerekir.
- **Yeni kişi:** Ad ve soyad girildiyse `else` kısmına düşülür. Varsayılan kurucuyla yeni bir `Person` oluşturulur; ad ve soyad `TextField`'lardan `getText()` ile alınıp setter'larla konur.
- **Doğum tarihi:** `DatePicker`'da bir tarih seçildiyse (`getValue()` `null` değilse) o tarih konur; seçilmediyse `LocalDate.MIN` konur.
- **Cinsiyet:** Hiçbir toggle buton seçilmediyse `true` atanır; aksi hâlde `kadin.isSelected()` değeri atanır. Yani "Kadın" seçiliyse `true`, "Erkek" seçiliyse `false` saklanır.
- **Bölüm:** `ChoiceBox`'ta bir öğe seçildiyse `getValue().toString()` ile o bölüm, seçilmediyse "Bölümsüz" yazılır.
- **Listeye ekleme:** Oluşturulan `theKisi` nesnesi `kisiler` listesine eklenir. Bu işleyicinin yaptığı temel iş budur.

Son satırdaki `System.out.println(kisiler.size());` ekranda yorum satırıydı. Hoca bu satırı derste açtı; böylece her kişi eklendiğinde listenin o anki boyutu konsola yazılır. Hoca bilgilerin arayüze de yazdırılabileceğini, kontrol kolaylığı için konsolu kullandığını söyledi.

> **Ders sonrası not:** Hoca kodu anlatırken doğum tarihi seçilmezse "şu anki zamanın" konduğunu ve cinsiyette "erkekse true, kadınsa false" olduğunu söyledi. Ekrandaki kodda tarih seçilmezse `LocalDate.MIN` konur; cinsiyet de `kadin.isSelected()` olduğu için kadın `true`, erkek `false` olur. Hoca çıktıyı incelerken erkek için `false` yazıldığını kendisi de fark etti.

### 10.3 "Listedeki Kişiler" butonunun işleyicisi

İkinci buton için de aynı yapı kullanılır: `tumkisiler.setOnAction(...)` ile bir iç sınıf verilir ve `handle` metodu override edilir. Bu işleyici `kisiler` listesindeki her kişinin bilgilerini konsola yazar. Hoca bunu büyük olasılıkla kişilerin listeye eklenip eklenmediğini kontrol etmek için yazdığını söyledi.

<!-- BELİRSİZ: "Listedeki Kişiler" işleyicisinin kodu karelerde görünmüyor; konsol çıktısına göre her kişi için ad ve soyad (bitişik), doğum tarihi, bölüm ve cinsiyet alt alta yazılıyor. -->

Hoca, normalde bu bilgilerin konsola değil arayüze yazılması gerektiğini söyledi: "Listedeki Kişiler"e tıklandığında ayrı bir sayfada bir tablo açılabilir ve eklenen kişiler orada görülebilir. Bunu öğrencilerin denemesini önerdi (aşağıda Örnek Sorular).

## 11. Uygulamanın Çalıştırılması ve Çıktının Okunması

Hoca uygulamayı çalıştırıp birkaç kayıt girdi:

- Ad ve soyad yazıp bir doğum tarihi seçti, "Erkek" ve "Bilgisayar Mühendisliği"ni seçip "Kaydet"e bastı. Konsolda liste boyutu olarak 1 yazıldı.
- İkinci bir kişiyi "Kadın" ve "Elektrik Mühendisliği" seçerek kaydetti; konsolda 2 yazıldı.
- Ad ya da soyad yazmadan "Kaydet"e bastığında "EKLEYEMEDIM" uyarısı çıktı. Ancak uyarının konumu iyi verilmediği için pencerede düzgün yerleşmedi; hoca açılır kutunun konum ve boyutlarının doğru ayarlanması gerektiğini söyledi.
- "Listedeki Kişiler"e bastığında iki kişinin bilgileri konsola yazıldı. Erkek seçilen kişi için cinsiyet `false` göründü.

Son olarak "bölüm seçilmezse ne yazılacağını" görmek için programı yeniden başlattı; ad ve soyad girip yalnız "Erkek"i seçti, tarih ve bölüm seçmeden kaydetti. "Listedeki Kişiler" çıktısı şöyleydi (ekrandan, 00:45:00):

```text
1
<Ad><Soyad>
-999999999-01-01
Bölümsüz
false
```

(Ad ve soyad yerine burada yer tutucu konmuştur.)

- İlk satırdaki `1`, "Kaydet" işleyicisinin yazdığı liste boyutudur.
- Ad ve soyad arada boşluk olmadan bitişik yazılmıştır.
- `-999999999-01-01`, `LocalDate.MIN` değerinin metin hâlidir. Bu değer Java'da `System.out.println(LocalDate.MIN)` çalıştırılarak doğrulandı. Tarih seçilmediğinde atanan budur.
- Bölüm seçilmediği için "Bölümsüz" yazılmıştır.
- "Erkek" seçildiği için `kadin.isSelected()` `false` döndürmüş ve cinsiyet `false` olmuştur.

Hoca böylece ilk GUI örneğinde kullanılan bileşenleri ve olay yönetimini göstermiş oldu; kodu paylaştığını, öğrencilerin üzerinde deneme yapabileceğini söyledi.

## Örnek Sorular

### Soru 1 (derste sözlü, 00:42:22)

"Listedeki Kişiler" butonuna basıldığında kişileri konsola yazmak yerine, arayüzde (ayrı bir sayfada) eklenen kişileri gösteren bir tablo açın.

> **Çözüm (derste verilmedi):** Fikir düzeyinde bir çözüm: "Listedeki Kişiler" işleyicisinin `handle` metodunda yeni bir `Stage` oluşturulur. İçine bir tablo bileşeni (JavaFX'te `TableView<Person>`) konur; ad, soyad, doğum tarihi, cinsiyet ve bölüm için birer sütun (`TableColumn`) tanımlanır ve her sütun `Person`'ın ilgili getter'ına bağlanır. Tablonun öğeleri `kisiler` listesinden doldurulur (örneğin `FXCollections.observableArrayList(kisiler)`). Tablo bir `Scene` içine verilir, yeni `Stage`'e konur ve `show()` ile açılır. Bu çözüm kodu JavaFX ortamı kurulu olmadığı için derlenip denenmedi.

## Dersin Toparlaması

Bu derste JavaFX ile basit bir masaüstü kayıt uygulaması incelendi. Önce JavaFX kütüphanelerinin Eclipse projesine modül yolu üzerinden eklenmesi ve gerekirse çalıştırma ayarlarına modül argümanlarının yazılması gösterildi. Ardından veri sınıfı `Person` ve `Application`'dan kalıtılan `Gui` sınıfı ele alındı: `start` metodu içinde `Label`, `TextField`, `DatePicker`, `ToggleButton`, `ChoiceBox`, `Button` ve `Popup` bileşenleri oluşturuldu, piksel konumlarıyla yerleştirildi, `Pane` → `Scene` → `Stage` zinciriyle pencereye konup `show()` ile görünür yapıldı.

Dersin ana fikri olay yönetimiydi: butonların davranışı `setOnAction` ile verilen `EventHandler` iç sınıfının `handle` metodu override edilerek yazılır. "Kaydet" butonu boş alan kontrolü yapıp yeni bir `Person` nesnesini listeye ekledi; "Listedeki Kişiler" butonu listeyi konsola yazdı. Hoca ayrıca sabit piksel boyutlarının farklı çözünürlüklerde sorun çıkaracağını ve birbirini dışlayan seçeneklerde `ToggleGroup` kullanılması gerektiğini vurguladı.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
