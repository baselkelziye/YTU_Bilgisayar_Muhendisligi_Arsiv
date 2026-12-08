# Ders 6 Çalışma Özeti: Intent'ler, Aktiviteler Arası Geçiş ve Sonuç Alma; Login ve Menü Kodlarının İncelenmesi

## Genel Konular

- Intent bileşeninin görevi
  - Intent, bir aktiviteden başka bir aktiviteye geçişi sağlayan ve bu geçiş sırasında bilgi taşıyan bileşendir.
  - Hem kendi uygulamanız içindeki aktiviteler arasında gezmeyi hem de yapılmak istenen işi o işi yapabilen başka bir uygulamaya devretmeyi sağlar.
- Explicit ve implicit intent
  - Explicit intent: gidilecek aktivitenin sınıf adı ya da paket adı doğrudan verilir; hedef nettir. Genelde component name alanı set edilir.
  - Implicit intent: yalnızca yapılmak istenen iş (aksiyon) ve veri belirtilir; component name boş bırakılır. İşletim sistemi bu işi yapabilecek uygulamaları listeler (ör. arama için telefon uygulaması, web adresi için tarayıcılar).
  - Slayttaki ayrım (ekrandan, 00:10:00): implicit intent örnekleri harita/konum gösterme, numara arama, web sitesi açma; explicit intent örnekleri aktivite başlatma, arka plan servisi başlatma, broadcast receiver başlatma.
- Intent oluşturma ve bilgi ekleme
  - Aksiyon ve veri constructor'a verilebilir ya da `setAction`, `setData`, `setType`, `setComponent` metotlarıyla eklenebilir.
  - Veri genelde URI (Uniform Resource Identifier) olarak, `Uri.parse(...)` ile verilir.
  - Ek bilgiler `putExtra` ile, aksiyona ait sabitlerle eklenir: `EXTRA_EMAIL`, `EXTRA_SUBJECT`, `EXTRA_TEXT`, `EXTRA_STREAM` (ekrandan, 00:15:00).
  - Birden fazla öğe (ör. birden fazla ek) bir URI `ArrayList`'i ile gönderilebilir.
  - Takvime etkinlik ekleme örneği: `ACTION_INSERT` ve `Events.CONTENT_URI`, başlangıç/bitiş zamanı, başlık ve konum `putExtra` ile verilir (ekrandan, 00:15:00).
- Intent'i karşılayan uygulamanın varlığını doğrulama
  - Package manager üzerinden intent'e cevap verebilecek aktiviteler sorgulanır; liste boşsa kullanıcı bilgilendirilir, aksi halde uygulama hata verir.
  - `intent.resolveActivity(getPackageManager()) != null` kontrolünden sonra `startActivity` çağrılır (ekrandan, 00:25:00).
- Uygulama seçici (chooser)
  - Varsayılan seçimde sistem "Just once / Always" seçeneklerini sunar; "Always" seçilirse aynı uygulama hep açılır.
  - `Intent.createChooser(intent, title)` ile oluşturulan seçici kullanıcıyı her seferinde seçim yapmaya zorlar.
- `startActivity` ve `startActivityForResult`
  - Gidilen aktiviteden bilgi alınmayacaksa `startActivity`, bilgi alınacaksa `startActivityForResult` kullanılır.
  - Örnek: rehberden kişi seçme, `ACTION_PICK` ile `content://contacts` URI'si ve istek kodu (`PICK_CONTACT_REQUEST = 1`) (ekrandan, 00:30:00).
  - Sonuç, çağıran aktivitede `onActivityResult(requestCode, resultCode, data)` metodunda alınır; dönen içerik cursor ile okunur.
  - AndroidX ile `startActivityForResult`/`onActivityResult` yerine önerilen yeni bir Activity Result API'si gelmiştir.
- Başka uygulamaların sizin aktivitenizi başlatması
  - Uygulamanızın yetenekleri manifestte aktiviteye `intent-filter` (action, category, data/mimeType) olarak yazılır; böylece sistem sizin uygulamanızı da listeler (ekrandan, 00:35:00).
  - Kısıtlama action üzerinden değil, data/mimeType ve kategori üzerinden yapılır.
- Gelen intent'i aktivitede karşılama
  - `setContentView`'dan sonra `getIntent()` ve `getData()` ile gelen intent alınır, tipine göre (`image/`, `text/plain`) işlem yapılır (ekrandan, 00:40:00).
  - Karşılama kodu yazılmazsa gelen intent yok sayılır.
  - Sonuç döndürmek için bir sonuç intent'i oluşturulur, `setResult(Activity.RESULT_OK, result)` ve `finish()` çağrılır.
- Login ekranı kodunun incelenmesi
  - `onCreate` içinde `setContentView` ile layout bağlanır; `defineVariables` içinde `findViewById` ile arayüz bileşenleri kodla ilişkilendirilir, `Person.getPersonsList()` ile geçici veri modeli (ArrayList) alınır.
  - `checkPerson` kullanıcı adı/parolayı listedeki kişilerle karşılaştırır; doğruysa explicit intent ile `MenuActivity`'ye geçilir ve `putExtra("userId", ...)` ile kullanıcı adı taşınır (ekrandan, 01:05:00).
  - Hatalı girişte deneme sayısı artırılır; 3 ve üstünde Toast gösterilip `finish()` çağrılır.
- Menü aktivitesi ve tek `onClick` ile olay yönetimi
  - Aktivite `View.OnClickListener` arayüzünü uygular; tek bir `onClick(View v)` içinde `switch (v.getId())` ile hangi butona basıldığı bulunur ve ilgili aktiviteye explicit intent ile geçilir (ekrandan, 01:20:00).
- Galeriden dosya alıp e-posta ile gönderme örneği
  - Ek butonu: `setType("image/*")`, `ACTION_GET_CONTENT`, `startActivityForResult(Intent.createChooser(...), PICK_FROM_GALLERY)` (ekrandan, 02:50:00).
  - `onActivityResult` içinde istek kodu ve `RESULT_OK` kontrol edilip `data.getData()` URI'ye atanır (ekrandan, 02:45:00).
  - Gönder butonu: `ACTION_SEND`, `EXTRA_EMAIL`, `EXTRA_SUBJECT`, `EXTRA_TEXT`, URI varsa `EXTRA_STREAM`; `resolveActivity` kontrolünden sonra seçici ile başlatılır.
- MIME tipleri
  - Multipurpose Internet Mail Extensions; tip/alt tip biçimindedir: `text/plain`, `image/png`, `image/*`, `*/*`, `audio/...`, `video/mp4`.
  - `setType` ile intent'in hangi veri tipleriyle ilgilendiği belirtilir; `image/jpeg` denirse yalnız JPEG'ler gösterilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Hedef belliyse explicit intent kullanılmalı
  - Implicit intent sistem seviyesine çıkıp geri iner; uygulama içinde kalmak performans açısından daha iyidir.
- Intent metotlarının hepsini ezberlemek gerekmez
  - `setComponent`, `setType`, `putExtra`, `setData`, `setAction` metotlarının varlığını ve ne işe yaradığını bilmek yeterlidir; ayrıntı ihtiyaç duydukça öğrenilir.
- Intent'i gönderen kadar karşılayan da önemlidir
  - Karşı aktivitede `getIntent` ile karşılama kodu yoksa gelen intent hiçbir etki yaratmaz.
- `startActivityForResult` kullanılıyorsa `onActivityResult` mutlaka tanımlanmalı
  - Geri dönüldüğünde gelen bilgi yalnız bu metotta alınabilir.
- Request code ile result code farkı
  - Request code isteği tanımlar (birden fazla istek ayırt edilir); result code isteğin karşı tarafta yapılıp yapılmadığını bildirir (`RESULT_OK`, `RESULT_CANCELED`).
- Intent'e cevap verecek uygulama olup olmadığı kontrol edilmeli
  - Kontrol yapılmazsa uygun uygulama bulunmadığında uygulama hata verir.
- Parolalar hash fonksiyonundan geçirilerek saklanmalı

## Kısa Tekrar Notları

- Explicit intent: `new Intent(context, HedefActivity.class)`; implicit intent: `new Intent(Intent.ACTION_VIEW, uri)`.
- Bilgi taşımak için `putExtra`, karşı tarafta `getIntent().getStringExtra(...)`.
- `resolveActivity(getPackageManager()) != null` ile cevap verecek uygulama kontrol edilir.
- `Intent.createChooser` her seferinde seçim ekranı gösterir.
- Sonuç bekleniyorsa `startActivityForResult` + `onActivityResult`; dönen intent'ten `getData()`.
- Sonuç döndüren taraf: `setResult(RESULT_OK, intent)` + `finish()`.
- Kendi uygulamanızın yeteneği manifestte `intent-filter` ile duyurulur.
- MIME tipi `tip/alt_tip` biçimindedir; `*` joker karakterdir.
- `startActivity` çağrıldığında çağıran aktivite yok edilmez, durdurulmuş (stopped) duruma geçer.
- Butonu devre dışı bırakmak: `setEnabled(false)`, `setClickable(false)` ya da görünürlüğü değiştirmek (`setVisibility`).
- `setOnClickListener` yerine layout XML'inde `android:onClick` ile çağrılacak metot verilebilir.
- Uygulamaya özgü açık tema: manifestte `android:theme="@style/Theme.AppCompat.Light"` (uygulama ya da aktivite düzeyinde).

## Detaylı Açıklamalar

- **Intent ve iki temel türü.** Android'de ekranlar (aktiviteler) arası geçiş ve bilgi taşıma intent ile yapılır. Explicit intent'te hangi sınıfa gidileceği açıkça yazılır; login başarılı olduktan sonra menü ekranına geçmek bunun tipik örneğidir. Implicit intent'te ise yalnızca yapılacak iş söylenir: "bu numarayı ara", "bu adresi haritada göster", "bu sayfayı aç". İşletim sistemi, manifestlerinde bu işi `intent-filter` ile duyurmuş uygulamaları bulur ve kullanıcıya listeler. Implicit intent sistem seviyesine çıktığı için, hedef belliyse explicit intent tercih edilir. Büyük uygulamalarda uygulama içinde de implicit intent kullanıldığı olur, ama sık değildir.
- **Intent'e veri ve ek koyma.** Slayttaki e-posta örneğinde (ekrandan, 00:15:00) `ACTION_SEND` ile bir intent oluşturulur, `setType` ile düz metin MIME tipi bildirilir, alıcılar `EXTRA_EMAIL` ile bir `String[]` olarak, konu `EXTRA_SUBJECT`, metin `EXTRA_TEXT`, ek ise `EXTRA_STREAM` ile `Uri.parse(...)` sonucu olarak verilir. Bu bilgiler verilmezse açılan e-posta uygulamasında ilgili alanlar boş kalır. Birden fazla ek için bir URI `ArrayList`'i gönderilebilir; bu, JSON'da tek değer yerine dizi göndermeye benzer. URI, her veriyi (telefon numarası, e-posta, dosya) web adresindeki URL gibi tek ve belirli bir biçimde temsil eder; böylece farklı gösterimlerin karışıklık yaratması önlenir.
- **Cevap verecek uygulama ve seçici.** Intent göndermeden önce package manager'a bu intent'e cevap verebilecek aktivite olup olmadığı sorulur. Slayttaki biçim (ekrandan, 00:25:00):

  ```java
  Intent intent = new Intent(Intent.ACTION_SEND);
  String title = getResources().getString(R.string.chooser_title);
  Intent chooser = Intent.createChooser(intent, title);
  if (intent.resolveActivity(getPackageManager()) != null) {
      startActivity(chooser);
  }
  ```

  Seçici kullanılmazsa sistem "Just once / Always" sorar; "Always" seçilirse sonraki seferlerde de aynı uygulama açılır. Seçici bu varsayılanı devre dışı bırakır.
- **Aktiviteden sonuç alma.** Kendi uygulamanızdan rehbere gidip bir kişi seçmek, galeriden resim almak ya da SMS içeriğini getirmek gibi durumlarda karşı aktiviteden veri dönmesi gerekir. Bu durumda `startActivityForResult(intent, REQUEST_CODE)` çağrılır (ekrandan, 00:30:00). Geri dönüldüğünde `onActivityResult(requestCode, resultCode, data)` çalışır: önce istek kodu (hangi istek döndü) ve sonuç kodu (`RESULT_OK` mi) kontrol edilir, sonra `data` içindeki URI üzerinden içerik okunur. Rehber örneğinde sonuç `getContentResolver().query(...)` ile dönen bir cursor'dan `Phone.NUMBER` sütunu okunarak alınır (ekrandan, 00:35:00).
- **Karşı tarafta intent'i işleme ve sonuç döndürme.** Çağrılan aktivite `onCreate` içinde `getIntent()` ile intent'i, `getData()` ile URI'yi alır; `getType()` değeri `image/` içeriyorsa resim, `text/plain` ise metin olarak işler. Sonuç döndürmek için `new Intent("com.example.RESULT_ACTION", Uri.parse("content://result_uri"))` gibi bir sonuç intent'i oluşturup `setResult(Activity.RESULT_OK, result)` ve `finish()` çağırır (ekrandan, 00:40:00).
- **Login ve menü kodu.** Login ekranında `checkPerson` metodu listedeki her `Person` için kullanıcı adı ve parolayı karşılaştırır. Başarılı girişte `new Intent(v.getContext(), MenuActivity.class)` ile explicit intent oluşturulur, `putExtra("userId", ...)` ile kullanıcı adı eklenir, metin kutuları temizlenir ve `startActivity` çağrılır (ekrandan, 01:05:00). Menü aktivitesi `getIntent().getStringExtra("userId")` ile bu bilgiyi alıp "Hoşgeldin ..." Toast'u gösterir. Menüde her ImageButton için ayrı anonim sınıf yazmak yerine aktivite `View.OnClickListener`'ı uygular ve tek `onClick` içinde `switch (v.getId())` ile yönlendirme yapar; bu kod tekrarını azaltır (ekrandan, 01:20:00).
- **Galeri ve e-posta örneği.** `MailActivity`'de ek butonuna basınca `image/*` tipinde ve `ACTION_GET_CONTENT` aksiyonlu bir intent, `PICK_FROM_GALLERY = 101` istek koduyla `startActivityForResult` ile başlatılır. Dönen URI `onActivityResult`'ta saklanır. Gönder butonunda `ACTION_SEND` intent'ine alıcı, konu, metin ve varsa URI eklenir; `resolveActivity` kontrolünden sonra `createChooser(intent, "Send Email")` ile başlatılır (ekrandan, 02:50:00). Emülatörde hem e-posta uygulaması hem bulut depolama uygulaması `ACTION_SEND` yeteneğini duyurduğu için ikisi de listede çıkar.
- **MIME tipleri.** `setType` ile verilen MIME tipi intent'in ilgilendiği veri türünü bildirir. `image/*` tüm resim biçimlerini, `image/jpeg` yalnız JPEG'leri, `*/*` tüm veri türlerini kapsar. E-posta örneğinde kodda `text/html` yazıldığı, bunun aslında pek doğru olmadığı belirtildi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
