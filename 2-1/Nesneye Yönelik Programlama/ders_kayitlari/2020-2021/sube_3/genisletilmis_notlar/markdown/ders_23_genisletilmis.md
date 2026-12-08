# Ders 23 Genişletilmiş Notu: NYP LAB-4 Sınav Oturumu (Serileştirme ile Dosyaya Kayıt)

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

Bu kayıt yaklaşık 7 dakikalık bir laboratuvar sınavı (NYP LAB-4) oturumudur. Oturumu laboratuvar asistanı yürütmüştür. Yeni bir konu anlatılmamış; yalnız sınav sorusu ekranda gösterilip sözlü olarak özetlenmiştir. Bu not, sorunun akademik içeriğini ve sorunun dayandığı serileştirme konusunu toplar.

## İçindekiler

- 1. Sınav sorusunun tanıtımı
- 2. Soruda geçen kavram: serileştirme ve geri okuma
- Örnek Sorular
- Dersin Toparlaması

## 1. Sınav sorusunun tanıtımı

Asistan, sınav PDF'ini ("NYP LAB-4") ekranda açarak soruyu kısaca okumuştur (ekrandan, 00:05:00). Sınav süresi 90 dakikadır ve öğrencilere hazır bir `Test.java` sınıfı verilmiştir. Asistanın vurguladığı nokta şudur: yazılacak kod, verilen test sınıfına uygun olmalıdır. Yani sınıf ve metot adları, parametre tipleri test sınıfındaki çağrılarla birebir uyuşmalıdır.

### 1.1 Görev

Test sınıfında `Customer` nesnelerini tutan bir liste vardır. Bu liste dosya sistemi üzerinden kaydedilecektir. Kaydetme ve okuma işleri serileştirme (serialization) ve geri okuma (deserialization) ile yapılacaktır.

### 1.2 İstenen metotlar

Bir `Management` sınıfı yazılacak ve içinde üç metot olacaktır:

- `saveBookings( )`: listeyi parametre olarak alır ve dosyaya yazar.
- `customerInfo( )`: parametre olarak verilen `Customer` nesnesine ait bilgileri, sınav metnindeki örnek çıktıda görülen bilgileri içerecek şekilde ekrana basar. Bu işlem yapılırken kaydedilen dosyadan okuma yapılması zorunludur (ekranda altı çizili).
- `changeBooking( )`: `Customer` nesnesini ve gün sayısını belirten bir `int` değeri parametre olarak alır. Müşterinin kalacağı gün sayısını değiştirir.

<!-- BELİRSİZ: changeBooking açıklamasının devamı ve örnek çıktı ekranın altında kaldığı için karede görünmüyor. Altyazıya göre müşteri bulunamazsa "müşteri bulunamadı" benzeri bir mesaj basılıyor, değişiklikten sonra ilgili bilgiler değişmiş olarak gösteriliyor. -->

Asistanın sözlü özetine göre örnek çıktıda önce müşteri bilgileri (ad ve rezervasyon bilgileri) basılmakta, değişiklik yapıldıktan sonra değişen bilgiler gösterilmekte, olmayan bir müşteri için ise müşterinin bulunamadığı yazılmaktadır.

## 2. Soruda geçen kavram: serileştirme ve geri okuma

Derste bu konu yeniden anlatılmamıştır; soru, önceki derslerde işlenen serileştirme konusunu uygulatmaktadır.

> **Ek bilgi (derste anlatılmadı):** Serileştirme, bir nesnenin durumunu bayt dizisine çevirip dosyaya ya da ağa yazmaktır; geri okuma, bu baytlardan nesneyi yeniden oluşturmaktır. Java'da bir sınıfın serileştirilebilmesi için `java.io.Serializable` işaretleyici arayüzünü uygulaması gerekir. Yazma `ObjectOutputStream.writeObject(...)`, okuma `ObjectInputStream.readObject()` ile yapılır; okunan nesne uygun tipe dönüştürülür.

> **Ek bilgi (derste anlatılmadı):** Bir liste serileştirilirken içindeki her eleman da serileştirilir. `ArrayList` zaten `Serializable`'dır, ama içindeki `Customer` sınıfı `Serializable` değilse `NotSerializableException` oluşur. `readObject()` hem `IOException` hem `ClassNotFoundException` fırlatabildiği için bu istisnalar yakalanmalı ya da bildirilmelidir.

> **Ek bilgi (derste anlatılmadı):** Soruda `customerInfo` için dosyadan okuma şartı konduğundan, bellekteki listeyi kullanmak yerine dosya her seferinde geri okunmalıdır. Aynı nedenle `changeBooking` değişikliği yaptıktan sonra listeyi dosyaya yeniden yazmalıdır; yoksa sonraki okumada eski değer görünür.

## Örnek Sorular

**Soru 1** (ekrandan, 00:05:00): Test sınıfında verilen `Customer` nesnelerini tutan liste dosya sistemi üzerinden kaydedilecektir. Serialization-Deserialization kullanarak dosyaya yazma ve okuma işlemleri yapınız. `Management` sınıfında oluşturacağınız `saveBookings( )` metodu listeyi parametre olarak alıp dosyaya yazmalıdır. `customerInfo( )` metodu, parametre olarak verilen `Customer` nesnesine ait bilgileri örnek çıktıdaki bilgileri içerecek şekilde ekrana basmalıdır; bu işlemi yaparken kaydedilen dosyadan okuma yapılmalıdır. `changeBooking( )` metodu `Customer` nesnesi ve gün sayısını belirten bir `int` değeri alarak müşterinin kalacağı gün sayısını değiştirmelidir.

<!-- BELİRSİZ: Test.java içeriği, Customer sınıfının alanları ve örnek çıktı kayıtta görünmüyor. Aşağıdaki çözümde alan adları (ad, gün sayısı), müşteri eşleştirmesi (ada göre) ve çıktı biçimi varsayımdır; gerçek sınavda Test.java'ya uyarlanmalıdır. -->

> **Çözüm (derste verilmedi):** Aşağıdaki kod Java 25 ile çalıştırılarak denendi. `main` içindeki küçük deneme, verilen `Test.java` yerine kullanılmıştır.

```java
import java.io.*;
import java.util.ArrayList;
import java.util.List;

class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;
    private int days;

    Customer(String name, int days) { this.name = name; this.days = days; }
    String getName() { return name; }
    int getDays() { return days; }
    void setDays(int days) { this.days = days; }

    @Override public boolean equals(Object o) {
        return o instanceof Customer c && c.name.equals(name);
    }
    @Override public int hashCode() { return name.hashCode(); }
    @Override public String toString() { return "Müşteri: " + name + ", gün sayısı: " + days; }
}

class Management {
    private static final String FILE = "bookings.dat";

    void saveBookings(List<Customer> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(new ArrayList<>(list));
        } catch (IOException e) {
            System.out.println("Dosyaya yazılamadı: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private List<Customer> loadBookings() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            return (List<Customer>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    void customerInfo(Customer c) {
        for (Customer k : loadBookings()) {
            if (k.equals(c)) { System.out.println(k); return; }
        }
        System.out.println("Müşteri bulunamadı.");
    }

    void changeBooking(Customer c, int days) {
        List<Customer> list = loadBookings();
        for (Customer k : list) {
            if (k.equals(c)) {
                k.setDays(days);
                saveBookings(list);
                return;
            }
        }
        System.out.println("Müşteri bulunamadı.");
    }
}

public class Main {
    public static void main(String[] args) {
        List<Customer> list = new ArrayList<>();
        Customer a = new Customer("Musteri A", 3);
        Customer b = new Customer("Musteri B", 5);
        list.add(a); list.add(b);
        Management m = new Management();
        m.saveBookings(list);
        m.customerInfo(a);
        m.changeBooking(a, 7);
        m.customerInfo(a);
        m.customerInfo(new Customer("Musteri C", 1));
    }
}
```

Denemenin çıktısı:

```text
Müşteri: Musteri A, gün sayısı: 3
Müşteri: Musteri A, gün sayısı: 7
Müşteri bulunamadı.
```

Çözümde dikkat edilen noktalar:

- `Customer` sınıfı `Serializable` arayüzünü uygular; böylece liste bir bütün olarak tek `writeObject` çağrısıyla yazılır.
- `customerInfo` bellekteki listeye değil, dosyadan geri okunan listeye bakar (sorudaki altı çizili şart).
- `changeBooking` değişikliği dosyadan okunan liste üzerinde yapar ve listeyi yeniden kaydeder; müşteri yoksa mesaj basar.
- Dosyadan okunan nesneler bellektekilerden farklı nesneler olduğu için eşleştirme referansla değil `equals` ile (burada ada göre) yapılır.

## Dersin Toparlaması

Bu oturumda yeni bir konu işlenmemiş, dördüncü laboratuvar sınavının sorusu tanıtılmıştır. Soru, nesne listesini serileştirme ile dosyaya yazmayı, dosyadan geri okuyarak bilgi göstermeyi ve bir alanı değiştirip dosyayı güncellemeyi istemektedir. Sorunun özü, `Serializable` arayüzü, nesne akışları (`ObjectOutputStream` ve `ObjectInputStream`) ve verilen bir test sınıfına uygun arayüz tasarlamaktır.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
