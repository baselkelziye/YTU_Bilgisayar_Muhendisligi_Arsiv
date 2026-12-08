# Ders 7 Çalışma Özeti: RecyclerView, Adapter Yapısı ve Android'de Veri Saklama Seçenekleri

## Genel Konular

- Dersin genel çerçevesi
  - Amaç Android'i baştan sona öğretmek değil, alanın kritik kavramlarını tanımaktır: dependency, Gradle, ListView ile RecyclerView farkı, aktivite türleri, aktiviteler arası gezinme ve veri taşıma.
  - Konuların ayrıntısı için developer.android.com'daki ilgili bölümlerin okunması önerildi.

- Liste gösteren yapılar: ScrollView, ListView, GridView, RecyclerView
  - ListView uzun süre en çok kullanılan yapıydı. Son 4-5 yılda yerini büyük ölçüde RecyclerView aldı.
  - RecyclerView hem daha fazla özellik sunar hem de performansı belirgin biçimde artırır.

- ListView ile RecyclerView arasındaki farklar
  - Yükleme: ListView bütün öğeleri aynı anda yüklemeye çalışır, bu da açılışta beklemeye yol açar. RecyclerView yalnız ekranda görünen kadarını üretir; kaydırdıkça yenilerini getirir.
  - Geri dönüşüm (recycling): ekrandan çıkan öğenin görünümü (item view) çöpe atılmaz, yeni gelen öğe aynı görünüme yerleştirilir. RAM ve pil tüketimi düşer, kullanıcı deneyimi iyileşir.
  - ViewHolder deseni: RecyclerView'da zorunlu, ListView'da isteğe bağlıdır. ListView ViewHolder ile kullanılırsa performansı RecyclerView'a yaklaşır, ama yine de geride kalır.
  - LayoutManager: ListView yalnız dikey liste verir. RecyclerView üç hazır yöneticiyle çalışır: `LinearLayoutManager` (dikey ya da yatay), `GridLayoutManager` (ızgara, ör. galeri), `StaggeredGridLayoutManager` (farklı boyutlu karolar, Pinterest benzeri görünüm).
  - Öğe süsleme ve animasyon: RecyclerView'da `ItemDecoration` ve `ItemAnimator` ile özelleştirilebilir; ListView bu konuda çok zayıftır.
  - Dokunma olayları: RecyclerView `OnItemTouchListener` ile birden fazla dokunma türünü ayırt edebilir; ListView'da öğe tıklaması tek tiptir.
  - `setHasFixedSize(true)`: içerik değişse de RecyclerView'un boyutu değişmiyorsa performansı artırır.

- RecyclerView'un parçaları (ekrandan, 00:25:00 ve 00:30:00)
  - XML'de bir `RecyclerView` bileşeni, Gradle'da RecyclerView bağımlılığı.
  - Aktivitede üç nesne: `RecyclerView`, `RecyclerView.Adapter`, `RecyclerView.LayoutManager`.
  - Akış: `findViewById` ile bağlama, `setHasFixedSize`, `setLayoutManager`, adaptörü veri kümesiyle oluşturup `setAdapter`.

- Adapter ve ViewHolder (ekrandan, 00:35:00)
  - Adapter, veri kaynağı (data source) ile görünüm (RecyclerView/ListView) arasındaki veri akışını sağlayan parçadır. RecyclerView'da `RecyclerView.Adapter` genişletilerek yazılır.
  - ViewHolder, bir öğenin içindeki görünümlere (TextView, ImageView, buton) başvuruları tutar; `RecyclerView.ViewHolder` genişletilerek yazılır.
  - Adaptörde zorunlu üç metot:
    - `onCreateViewHolder(ViewGroup parent, int viewType)`: `LayoutInflater.from(...).inflate(R.layout.<öğe_xml>, parent, false)` ile öğenin görünümünü üretir, ViewHolder'a verir.
    - `onBindViewHolder(holder, position)`: o konumdaki veriyi görünümün içine yazar.
    - `getItemCount()`: veri kümesinin uzunluğunu döndürür.

- Kod örneği: kullanıcı listesi (ekrandan, 01:05:00, 01:10:00, 01:15:00, 02:15:00)
  - Her öğede bir resim, kullanıcı adı, parola ve göster/gizle düğmesi (ToggleButton) olan bir RecyclerView.
  - Öğe tasarımı ayrı bir XML (`person_card.xml`) dosyasındadır. ToggleButton'un `textOn` ve `textOff` özellikleri iki durumun yazısını belirler.
  - Aktivite ekranında RecyclerView dışında başka bileşenler de (ör. başlık TextView'u) olabilir.

- Farklı öğe tipleri (viewType)
  - Aynı listede farklı tasarımlı öğeler (ör. her birkaç e-postada bir reklam satırı) `viewType` ve `position` kullanılarak koşula göre farklı XML'ler inflate edilerek gösterilebilir.

- Hazır öğe düzenleri
  - Özel XML tasarlamak istenmezse Android'in hazır öğe düzenleri kullanılabilir (büyük olasılıkla `android.R.layout.simple_list_item_1` ve `simple_list_item_2`) <!-- BELİRSİZ: altyazıda düzen adları "R.Layout.String1.String2" diye bozuk geçiyor. -->. `onCreateViewHolder` ve `onBindViewHolder` yine yazılır, yalnız XML tasarımından kurtulunur.

- Aktivite durumunu koruma (soru-cevap)
  - Geri tuşuyla dönülen aktivite yok edilir (destroy). Formdaki veriyi korumak için ayrılırken veriyi `Bundle` (saved instance state) ya da `SharedPreferences`'a kaydedip aktivite yeniden oluşturulurken geri yüklemek gerekir.

- Android'de veri saklama seçenekleri (ekrandan, 02:35:00, 02:40:00)
  - Dört temel seçenek: internal file storage, external file storage, shared preferences, veritabanı (SQLite, Room kütüphanesi).
  - Uygulamaya özel dosyalar: `getFilesDir()`, `getCacheDir()` (internal); `getExternalFilesDir()`, `getExternalCacheDir()` (external).
  - Medya (resim, ses, video): `MediaStore` API; diğer uygulamaların dosyalarına erişirken `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE` izni.
  - Belgeler ve indirilen dosyalar: Storage Access Framework.
  - Anahtar-değer ayarları: Jetpack Preferences kütüphanesi; yapılandırılmış veri: Room.
  - Uygulamalar arası veri paylaşımı: ContentProvider.
  - Internal storage'daki dosyalar uygulamaya özeldir ve uygulama kaldırılınca silinir. External storage'daki dosyalar herkes tarafından okunabilir, USB ile bilgisayara aktarılabilir.
  - Manifest'te `installLocation` ile uygulamanın external storage'a kurulması önerilebilir.
  - Android Studio'da View > Tool Windows > Device File Explorer ile cihazdaki dosyalara erişilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- ListView ile RecyclerView farkı
  - Sınav kapsamındaki temel sorulardan biri olarak anıldı. En temel fark yükleme biçimi ve görünümlerin geri dönüştürülmesidir.
- RecyclerView her zaman gerekli değildir
  - Basit bir liste (ör. Türkiye'nin şehirleri, bir bölümdeki öğretim üyelerinin adları) için animasyon ya da süsleme gerekmiyorsa ListView yeterlidir. Kritik nokta ListView'da ViewHolder desenini kullanmaktır; böylece performans farkı önemsizleşir ve uygulama daha basit kalır.
- Adapter her iki yapıda da zorunludur
  - Veri kaynağı ile görünüm arasındaki köprüdür. MVC'deki controller ile karıştırılmamalıdır: controller veri işleme ve arayüze aktarma işlerinin hepsini yapar, adapter ise yalnız liste öğelerini veriyle eşler.
- `onCreateViewHolder` görünümü üretir, `onBindViewHolder` içini doldurur
  - Görünüm üretimi ile veri doldurma ayrıdır; `position` bilgisi otomatik gelir.
- Hassas veri nerede saklanmalı?
  - Hassas veri external storage'a konmamalıdır; internal storage, shared preferences ya da gerekli önlemlerle veritabanı tercih edilmelidir.
- İç içe LinearLayout
  - Öğe tasarımında iç içe LinearLayout kolay ama verimsizdir; ConstraintLayout daha akılcıdır.

## Kısa Tekrar Notları

- RecyclerView = ViewHolder (zorunlu) + Adapter + LayoutManager.
- LayoutManager türleri: Linear (dikey/yatay), Grid, StaggeredGrid.
- Adapter'ın üç metodu: `onCreateViewHolder` (üret), `onBindViewHolder` (doldur), `getItemCount` (say).
- Öğe görünümü `LayoutInflater.from(context).inflate(R.layout.x, parent, false)` ile üretilir.
- `setHasFixedSize(true)`: RecyclerView'un boyutu içerikle değişmiyorsa performans için.
- Farklı öğe tipleri için `viewType` ve `position` kullanılır.
- ToggleButton: `textOn` / `textOff`.
- Veri saklama: internal, external, shared preferences, veritabanı (Room); medya için MediaStore, belgeler için Storage Access Framework, paylaşım için ContentProvider.
- Internal dosyalar uygulamayla birlikte silinir; external dosyalar herkese açıktır.
- Aktivite durumu: `Bundle` ya da `SharedPreferences` ile kaydedip geri yükle.

## Detaylı Açıklamalar

- **Neden RecyclerView?** Bin kişilik bir listede ListView bütün öğeleri aktivite açılırken yüklemeye çalışır. RecyclerView ise ekranda on öğe görünüyorsa yaklaşık o kadar ViewHolder üretir (slayttaki ifadeyle "ekranda görünen kısmı gösterecek kadar, artı birkaç fazla"). Kaydırma sırasında yukarıdan çıkan öğenin ViewHolder'ı aşağıdan giren öğeye verilir. Görünüm yeniden üretilmediği için bellek ve işlemci yükü azalır.

- **`setHasFixedSize` üzerine.** Hoca, gösterilecek veri miktarının sabit olduğu bir örnek verdi: 200 ülke ve her birinde 100 şehir, yani en fazla 20 000 öğe. Veri miktarı değişmeyecekse RecyclerView kaynak planlamasını buna göre yapabilir.
  - Ders sonrası not: Slayttaki kod yorumuna göre bu ayar, içerik değişikliklerinin RecyclerView'un kendi düzen boyutunu (genişlik/yükseklik) değiştirmediği biliniyorsa kullanılır (ekrandan, 00:30:00). Yani belirleyici olan öğe sayısı değil, RecyclerView'un ekrandaki boyutunun içerikle değişmemesidir.

- **Slayttaki temel kurulum (ekrandan, 00:30:00).**

  ```java
  public class MyActivity extends Activity {
      private RecyclerView recyclerView;
      private RecyclerView.Adapter mAdapter;
      private RecyclerView.LayoutManager layoutManager;

      @Override
      protected void onCreate(Bundle savedInstanceState) {
          super.onCreate(savedInstanceState);
          setContentView(R.layout.my_activity);
          recyclerView = (RecyclerView) findViewById(R.id.my_recycler_view);

          // use this setting to improve performance if you know that changes
          // in content do not change the layout size of the RecyclerView
          recyclerView.setHasFixedSize(true);

          // use a linear layout manager
          layoutManager = new LinearLayoutManager(this);
          recyclerView.setLayoutManager(layoutManager);

          // specify an adapter (see also next example)
          mAdapter = new MyAdapter(myDataset);
          recyclerView.setAdapter(mAdapter);
      }
      // ...
  }
  ```

  - Slayttaki bağımlılık `implementation 'com.android.support:recyclerview-v7:28.0.0'`, XML bileşeni `android.support.v7.widget.RecyclerView` biçimindedir. Derste çalıştırılan projede ise `androidx.recyclerview.widget.RecyclerView` kullanıldı (ekrandan, 02:25:00).

- **Slayttaki adaptör (ekrandan, 00:35:00).** Her öğe tek bir string'dir (ör. 81 il adı):

  ```java
  public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
      private String[] mDataset;

      public static class MyViewHolder extends RecyclerView.ViewHolder {
          public TextView textView;
          public MyViewHolder(TextView v) {
              super(v);
              textView = v;
          }
      }

      public MyAdapter(String[] myDataset) {
          mDataset = myDataset;
      }

      @Override
      public MyAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
          TextView v = (TextView) LayoutInflater.from(parent.getContext())
                  .inflate(R.layout.my_text_view, parent, false);
          // ...
          MyViewHolder vh = new MyViewHolder(v);
          return vh;
      }

      @Override
      public void onBindViewHolder(MyViewHolder holder, int position) {
          holder.textView.setText(mDataset[position]);
      }

      @Override
      public int getItemCount() {
          return mDataset.length;
      }
  }
  ```

- **Derste incelenen PersonAdapter (ekrandan, 01:05:00 ve 01:15:00).** ViewHolder'da bir `ImageView`, iki `TextView` (kullanıcı adı, parola) ve bir `ToggleButton` vardır. Kurucuda `itemView.findViewById(R.id.personImage)` gibi çağrılarla bu alanlar öğe XML'indeki bileşenlere bağlanır. Buradaki `itemView`, `onCreateViewHolder`'da inflate edilip ViewHolder kurucusuna verilen görünümün parametre adıdır.

  ```java
  @Override
  public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
      View view = LayoutInflater.from(context).inflate(R.layout.person_card, parent, false);
      MyViewHolder holder = new MyViewHolder(view);
      return holder;
  }

  @Override
  public void onBindViewHolder(@NonNull final MyViewHolder holder, final int position) {
      holder.userName.setText(persons.get(position).getUserName());
      holder.password.setText(persons.get(position).getPassword());
      holder.imageView.setImageResource(persons.get(position).getPhotoId());
      holder.btn.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              boolean on = ((ToggleButton) v).isChecked();
              if (on) {
                  holder.password.setText("****");
                  // ON durumunda yapılacaklar
              } else {
                  // OFF durumunda yapılacaklar
                  holder.password.setText(persons.get(position).getPassword());
              }
          }
      });
  }

  @Override
  public int getItemCount() { return persons.size(); }
  ```

  - Aktivitede (ekrandan, 02:15:00) `LinearLayoutManager` oluşturulur, `persons` listesi doldurulur, `new PersonAdapter(this, persons)` ile adaptör kurulup `recyclerView.setAdapter(adp)` çağrılır.
  - Hoca, parolaların başta gizli gelip düğmeyle açılmasının daha mantıklı olacağını belirtti.

- **Veri saklama tablosu (ekrandan, 02:35:00).** Slayttaki tablo şöyledir:

  | Tür | İçerik | Erişim yöntemi | Gereken izin | Başka uygulama erişebilir mi? | Kaldırınca silinir mi? |
  |---|---|---|---|---|---|
  | Uygulamaya özel dosyalar | Yalnız uygulamanın kullandığı dosyalar | `getFilesDir()`, `getCacheDir()`; `getExternalFilesDir()`, `getExternalCacheDir()` | Internal için hiç; external için Android 4.4 (API 19) ve üstünde gerekmez | Internal'de hayır, external'de evet | Evet |
  | Medya | Paylaşılabilir resim, ses, video | `MediaStore` API | Başka uygulamanın dosyalarına erişirken `READ_EXTERNAL_STORAGE` ya da `WRITE_EXTERNAL_STORAGE` (Android 10, API 29 ve üstü); Android 9 (API 28) ve altında bütün dosyalar için izin gerekir | Evet, ama diğer uygulamanın `READ_EXTERNAL_STORAGE` izni olmalı | Hayır |
  | Belgeler ve diğer dosyalar | İndirilen dosyalar dahil paylaşılabilir içerik | Storage Access Framework | Yok | Evet, sistem dosya seçicisiyle | Hayır |
  | Uygulama tercihleri | Anahtar-değer çiftleri | Jetpack Preferences kütüphanesi | Yok | Hayır | Evet |
  | Veritabanı | Yapılandırılmış veri | Room kalıcılık kütüphanesi | Yok | Hayır | Evet |

- **Saklama yeri seçerken sorulacak sorular.** Ne kadar alan gerekiyor (internal storage sınırlıdır)? Veri ne kadar gizli? Ne tür veri (medya mı, yapılandırılmış veri mi, küçük ilkel değerler mi)? Uygulama kaldırıldığında kalması gerekiyor mu (ör. çekilen fotoğraflar external ya da medya deposunda kalmalı)?

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
