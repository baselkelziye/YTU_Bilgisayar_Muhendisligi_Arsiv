# Ders 7 Genişletilmiş Notu: RecyclerView, Adapter Yapısı ve Android'de Veri Saklama Seçenekleri

> Bu not, ders kaydının altyazısından hazırlanmış ayrıntılı ders notudur. Kısa tekrar için aynı dersin kısa notuna bakın.

## İçindekiler

- 1. Dersin çerçevesi
- 2. Liste gösteren yapılar ve ListView ile RecyclerView karşılaştırması
- 3. RecyclerView ile liste oluşturma
- 4. Adapter ve ViewHolder
- 5. Kod üzerinde RecyclerView: kullanıcı listesi örneği
- 6. Uygulama geliştirme sırasında gelen sorular
- 7. Android'de veri saklama seçenekleri
- Örnek Sorular
- Dersin Toparlaması

## 1. Dersin çerçevesi

Ders, bir önceki haftada kalınan yerden (internet erişiminin nasıl yönetileceği) devam eder. Bu haftanın konuları ListView ve RecyclerView yapıları, kod üzerinde bir RecyclerView örneği ve veri saklama yöntemlerine giriştir.

Hoca dersin amacını şöyle çizer: üç saatlik haftalık derste, her yıl paketleri değişen geniş bir ortamı baştan sona öğretmek gerçekçi değildir. Asıl hedef alanın kritik kavramlarını tanımaktır: dependency nedir, Gradle nedir, ListView ile RecyclerView arasındaki fark nedir, aktiviteler kaç türlüdür, aktiviteler arasında hangi bileşenle gezinilir, bilgi aktiviteler arasında nasıl taşınır. Bu kavramlar, alana ilgi duyanların ileride kendilerini geliştirmesi için temel oluşturur. Konuları derinleştirmek için developer.android.com'daki ilgili bölümlerin ve başka kaynakların okunması önerilir.

## 2. Liste gösteren yapılar ve ListView ile RecyclerView karşılaştırması

Bilgiyi bir arada ve sıralı göstermek için Android'de birden fazla yapı vardır: ScrollView (en eskisi), ListView, GridView ve RecyclerView. ListView bunların içinde en çok kullanılanıydı. Son 4-5 yılda yerini büyük ölçüde RecyclerView aldı. Bunun başlıca iki nedeni RecyclerView'un çok daha fazla özellik sunması ve performansa ciddi katkı sağlamasıdır.

### 2.1 Temel fark: yükleme ve geri dönüşüm

Hoca farkı sınıfa sorar. Bir öğrencinin cevabı: bin kişilik bir listede ListView, aktivite açıldığı anda bütün öğeleri yükler; RecyclerView ise aşağı kaydırdıkça öğeleri yükler. Hoca bunu doğrular ve genişletir.

ListView bütün öğeleri aynı anda telefona almaya çalışır ve bu yükleme sırasında bekleme yaşanır. RecyclerView'da bin öğeden on tanesi gösteriliyorsa sonraki on öğe henüz çekilmemiştir. Yapının adı da buradan gelir: aşağı ilerledikçe bazı öğeler ekrandan çıkar. Ekranda artık görünmeyen bu öğe görünümleri (item view) atılmaz, yeni gelen öğeler tarafından yeniden kullanılır. Eski görünüm çöpe atılmak yerine kaynak olarak kullanılır ve yeni öğe onun içine yerleştirilir. Bu, hem kullanıcı deneyiminde hem de RAM ve pil tüketiminde büyük fark yaratır.

### 2.2 ViewHolder deseni

ViewHolder, iki yapının da kullanabildiği bir tasarım desenidir. RecyclerView'da ViewHolder kullanmak zorunludur; ListView'da isteğe bağlıdır. Hoca, bu konuda yapılan deneylere göre ViewHolder kullanan bir ListView'un performansının RecyclerView'a önemli ölçüde yaklaştığını söyler; yine de RecyclerView daha iyidir. ListView'daki asıl sorun desenin isteğe bağlı olmasıdır: ListView standart biçimiyle, ViewHolder olmadan yazılırsa ciddi kaynak tüketimi ve kullanıcı memnuniyetsizliği ortaya çıkar.

### 2.3 LayoutManager

ListView yalnız dikey bir liste oluşturabilir; başka seçeneği yoktur. RecyclerView ise hem yatay liste oluşturmaya hem de üç farklı düzen yöneticisi kullanmaya izin verir. Hoca bu yöneticileri sorar; bir öğrenci "relative layout" diye tahmin eder, hoca bunun doğru olmadığını söyleyip üçünü sayar:

- `LinearLayoutManager`: doğrusal liste; dikeyin yanında yatay da olabilir.
- `GridLayoutManager`: ızgara düzeni. Özellikle galeri uygulamalarında resimler arasında hızlı gezinmek için uygundur.
- `StaggeredGridLayoutManager`: öğelerin farklı boyutlarda yerleştirildiği düzen. Kimi öğe uzun dikey dikdörtgen, kimi yatay dikdörtgen, kimi kare, kimi küçük, kimi büyüktür. Hocanın verdiği en iyi örnek Pinterest'tir; Windows Phone'un karo (tile) yapısına da benzetilir.

### 2.4 Süsleme, animasyon ve dokunma olayları

Öğeler hem süslenebilir (decoration) hem de canlandırılabilir (animation). ListView bu konuda çok zayıftır: bunları sunmadığı gibi özelleştirme imkânı da vermez. RecyclerView'da `ItemAnimator` ve `ItemDecoration` ile çok farklı öğeler tasarlanabilir, istenirse animasyon ve süsleme tamamen baştan yazılabilir. Bunun bedeli karmaşıklıktır; bu işe girildiğinde belli bir emek harcamak gerekir.

RecyclerView'da `OnItemTouchListener` vardır. Hoca bunu tıklama dinleyicisiyle karşılaştırır: tıklama tek tip bir etkileşim verirken dokunma dinleyicisi birden fazla dokunma türünü destekler, böylece aynı öğe üzerinde farklı hareketler farklı işler yaptırabilir.

### 2.5 `setHasFixedSize`

Yükleme performansında RecyclerView'un üstünlüğünün ilk nedeni ViewHolder desenidir. İkincisi `setHasFixedSize` metodudur; kullanılırsa performans daha da iyileşir. Hoca metodun ne yaptığını sorar. Bir öğrencinin "bütün öğelerin aynı boyutta olması mı?" tahminini hoca "güzel bir tahmin ama değil" diye cevaplar.

Hocanın açıklaması veri miktarının sabit olmasına dayanır: dünyadaki bütün ülkeler ve şehirleri listelenecekse bu sayı bellidir ve değişmez. Dünyada 200 ülke, her ülkede 100 şehir olduğu varsayılırsa en fazla $200 \times 100 = 20\,000$ öğe vardır. Bunların hepsi aynı anda RecyclerView'a gelmez, ama en fazla bu kadar olacağı ve değişmeyeceği bilindiğinde RecyclerView kaynak planlamasını ve önbelleğini buna göre yapabilir.

> **Ders sonrası not:** Slayttaki kod yorumuna göre bu ayar, içerik değişikliklerinin RecyclerView'un kendi düzen boyutunu değiştirmediği biliniyorsa kullanılır: "use this setting to improve performance if you know that changes in content do not change the layout size of the RecyclerView" (ekrandan, 00:30:00). Yani belirleyici olan öğe sayısının sabitliği değil, RecyclerView'un ekrandaki genişlik ve yüksekliğinin içerik değiştikçe değişmemesidir; bu durumda her değişiklikte bütün düzen yeniden ölçülmez.

### 2.6 RecyclerView her zaman mı kullanılmalı?

Hocanın cevabı açıktır: hayır. Örneğin yalnız Türkiye'nin şehirleri ya da bir bölümdeki öğretim üyelerinin adları gösterilecekse, animasyon ve karmaşık bir öğe tasarımı gerekmiyorsa basit bir ListView yeterlidir.

> **Hocanın vurgusu:** ListView hâlâ kullanılır. Kritik nokta, ListView'u yazarken ViewHolder desenini kullanmaktır. Böylece RecyclerView'un karmaşık kurulumuna gerek kalmaz, performans açısından önemli bir fark oluşmaz ve uygulama daha basit ve hızlı yazılır.

## 3. RecyclerView ile liste oluşturma

### 3.1 Öğe tasarımı ve CardView

RecyclerView öğelerinin tasarımı serbesttir. Hocanın gösterdiği iki örnekten birinde bir gelen kutusu listesi vardır: her öğede alt alta birkaç TextView, sağ tarafta mesajın ne kadar önce geldiğini gösteren küçük bir alan ve e-postayı işaretlemek için bir yıldız simgesi. Öğeleri birbirinden ayırmak için RecyclerView'un süsleme yöntemleri kullanılır. Diğer örnekte CardView ile resimli kartlar vardır. Resim doğrudan öğeye de konabilir, CardView içine de; bu tasarıma bağlıdır.

### 3.2 Slayttaki maddeler (ekrandan, 00:25:00)

Slayt "Create a List with RecyclerView" başlığı altında şunları söyler:

- RecyclerView, ListView'un daha gelişmiş ve esnek bir sürümüdür.
- RecyclerView kendisini, sağlanan bir layout manager'ın verdiği görünümlerle doldurur. Standart yöneticilerden biri (`LinearLayoutManager`, `GridLayoutManager`) kullanılabilir ya da yenisi yazılabilir.
- Listedeki görünümler ViewHolder nesneleriyle temsil edilir.
- RecyclerView, dinamik içeriğin ekranda görünen kısmını göstermeye yetecek kadar, artı birkaç fazla ViewHolder üretir.
- ViewHolder nesneleri, `RecyclerView.Adapter` genişletilerek yazılan bir adapter tarafından yönetilir.

Hoca, ListView'da da RecyclerView'da da mutlaka yazılması gereken yapının ne olduğunu sorar; bir öğrenci "Adapter" der ve hoca doğrular. Adapter bir yanda öğelerin göründüğü ön yüz (ListView, RecyclerView), öbür yanda veri kaynağı (data source) arasında verinin akışını sağlayan parçadır. ViewHolder'ların bir adapter tarafından yönetilmesi gerekir ve bu adapter geliştirici tarafından genişletilerek yazılır.

**Soru:** Tasarım desenlerinde gördüğümüz controller, adapter mı oluyor?
**Cevap:** Hayır, o farklı bir yapı. Controller, ön yüz ile arka plandaki veri modeli arasındaki bağlantıyı kuran bütün kodlara verilen addır. Örneğin sınav soruları sunucudan çekilecekse sunucuya bağlanma, gelen sorular üzerinde yapılan bütün işlemler ve sonuçların ön yüze aktarılması controller'ın işidir. Adapter ise tamamen ListView ve RecyclerView'a özgüdür; listedeki öğelerin veriyle oluşturulmasını sağlar.

### 3.3 XML, bağımlılık ve aktivite kodu (ekrandan, 00:30:00)

Aktivitenin XML dosyasına, daha önce TextView ya da Button eklendiği gibi bir RecyclerView bileşeni eklenir. Bu, listenin gösterileceği ekranın "kıyafeti"dir. Slayttaki XML:

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- A RecyclerView with some commonly used attributes -->
<android.support.v7.widget.RecyclerView
    android:id="@+id/my_recycler_view"
    android:scrollbars="vertical"
    android:layout_width="match_parent"
    android:layout_height="match_parent"/>
```

Bağımlılıklar bölümüne RecyclerView kütüphanesi eklenmezse uyarı alınır. Slayttaki satır:

```groovy
dependencies {
    implementation 'com.android.support:recyclerview-v7:28.0.0'
}
```

> **Ek bilgi (derste anlatılmadı):** `android.support` paketleri yerini AndroidX'e bıraktı. Derste çalıştırılan projede de bileşen `androidx.recyclerview.widget.RecyclerView` adıyla kullanılıyor (ekrandan, 02:25:00). AndroidX'te bağımlılık büyük olasılıkla `androidx.recyclerview:recyclerview:<sürüm>` biçimindedir.

Aktivitede üç nesne tanımlanır: RecyclerView bileşeni, adapter ve layout manager. Üçü de RecyclerView'u kurmak için gereklidir. `onCreate` içinde `setContentView` ile XML "giydirilir", sonra `findViewById` ile XML'deki RecyclerView Java değişkenine bağlanır. İçerik değişikliği RecyclerView'un boyutunu etkilemiyorsa `setHasFixedSize(true)` çağrılır. Ardından bir `LinearLayoutManager` oluşturulur (yerine grid ya da staggered de olabilir) ve `setLayoutManager` ile RecyclerView'a verilir. Son olarak `MyAdapter` sınıfından, veri kümesi (`myDataset`) verilerek bir nesne oluşturulur; adapter hangi kaynaktan besleneceğini böylece öğrenir. `setAdapter` ile bu adapter RecyclerView'a bağlanır.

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

Bu noktada eksik kalan tek şey adapter sınıfının kendisidir.

## 4. Adapter ve ViewHolder

### 4.1 Farklı ViewHolder'lar ve slayttaki cümle

**Soru:** Slaytta birkaç farklı ViewHolder tanımlanabildiği yazıyordu. Bu, bir liste öğesinde düğme olup ötekinde olmaması gibi farklı ViewHolder türleri anlamına mı geliyor?
**Cevap:** Hoca slayttaki cümleyi ("creates only as many view holders as are needed to display the on-screen portion of the dynamic content") açar. Öğe tasarımları farklı olabilir: bir öğede bir resim, iki TextView ve bir düğme, ötekinde tek bir TextView bulunabilir; bunun düzeni ViewHolder'da kurulur. Ama cümlenin anlattığı başka bir şeydir: RecyclerView o anda ekranda kaç öğe gerekiyorsa o kadar ViewHolder üretir. Kaydırıldığında bazı öğeler yukarı kayıp çıkar, aşağıdan gelen yeni öğeler eskilerin bıraktığı ViewHolder'ları kullanır. Temel ilke bunun dinamik olarak gerçekleşmesidir.

### 4.2 Slayttaki adapter kodu (ekrandan, 00:35:00)

Adapter `RecyclerView.Adapter`'ı, kendi ViewHolder'ı da `RecyclerView.ViewHolder`'ı genişletir. Bu örnekte her öğe yalnız bir string'dir (ör. Türkiye'nin 81 ilinin adı); bu yüzden ViewHolder'da tek bir TextView vardır. Veri kümesi kurucu üzerinden adapter'daki `mDataset` alanına aktarılır.

```java
public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
    private String[] mDataset;

    // Provide a reference to the views for each data item
    // Complex data items may need more than one view per item, and
    // you provide access to all the views for a data item in a view holder
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        // each data item is just a string in this case
        public TextView textView;
        public MyViewHolder(TextView v) {
            super(v);
            textView = v;
        }
    }

    // Provide a suitable constructor (depends on the kind of dataset)
    public MyAdapter(String[] myDataset) {
        mDataset = myDataset;
    }

    // Create new views (invoked by the layout manager)
    @Override
    public MyAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // create a new view
        TextView v = (TextView) LayoutInflater.from(parent.getContext())
                .inflate(R.layout.my_text_view, parent, false);
        // ...
        MyViewHolder vh = new MyViewHolder(v);
        return vh;
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        // - get element from your dataset at this position
        // - replace the contents of the view with that element
        holder.textView.setText(mDataset[position]);
    }

    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return mDataset.length;
    }
}
```

### 4.3 Üç kritik metot

**`onCreateViewHolder`.** Hoca metodun ne yaptığını sorar. Bir öğrenci, parametre olarak gelen `ViewGroup parent` ve `getContext` üzerinden yeni görünümler üretilip döndürüldüğünü söyler. Hoca özetler: bu metot her çağrıldığında bir öğe üretir; amacı her öğe için bir ViewHolder oluşturmaktır. Üretimi yapan `LayoutInflater.from(...).inflate(...)` metodudur; her turda yeni bir öğenin görüntüsünü üretir.

Öğenin dış "kıyafeti" `R.layout.my_text_view` ile temsil edilir. Yani RecyclerView'un kendisi için olduğu gibi öğe için de ayrı bir XML dosyası gerekir. Öğe yalnız bir TextView'dan oluşabileceği gibi bir resim, bir düğme ve TextView'ların farklı biçimlerde konumlandığı bir tasarım da olabilir. Hoca gelen kutusu örneğindeki öğeyi çözümler: solda alt alta üç TextView, sağda dikey yerleştirilmiş bir TextView ("15 dakika önce" türü yazı) ve altında bir resim; bu iki grup yatayda yan yana. Toplam beş arayüz bileşeni tek bir öğede tasarlanmıştır ve bunun XML'i yazılmalıdır. Üretilen görünüm `MyViewHolder` nesnesine verilir.

**`onBindViewHolder`.** Hoca öğe üretildikten sonra yapılacak işi sorar; bir öğrenci sonraki metodun `onBindViewHolder` olduğunu ve veriyi içine yerleştirdiğini söyler. Tek yaptığı iş budur: oluşturulan görünümün içine veri kaynağından gelen veriyi, öğenin konumuna (`position`) göre yazar. İlk öğe kaynaktaki ilk veriyi alır ve böyle devam eder.

**`getItemCount`.** Veri kümesinin uzunluğunu döndürür. Kaç öğe yükleneceğini bilmek için ilgili sınıf ve metotlar bunu kullanır; mutlaka yazılmalıdır.

Hocanın özetiyle bir adapter'ın standart parçaları: bir kurucu, bir ViewHolder, öğenin görünümünü fiziksel olarak üreten `onCreateViewHolder`, içine veriyi dolduran `onBindViewHolder` ve veri miktarını döndüren `getItemCount`.

### 4.4 Aynı listede farklı öğe tipleri

**Soru:** `onCreateViewHolder` içinde farklı tiplerde öğeler üretmek istersem ne yapmalıyım? Örneğin ilk iki öğe başlık gibi olsun, kalanlar farklı olsun ya da TextView yerine ImageView döndürsün.
**Cevap:** Hoca önce, gerçekten iki ayrı tür gerekiyorsa iki ayrı RecyclerView konabileceğini, başlığın aslında bir öğe olmadığını söyler ve somut bir kullanım örneği ister. Öğrenci arayla bir örnek getirir: bir e-posta uygulamasında her on e-postadan sonra on birinci satır olarak bir afiş reklam gösterilmek isteniyor ve bu satır da listenin bir öğesi olsun isteniyor. Kodda `viewType` diye bir tamsayı parametresi olduğunu da hatırlatır.

Hoca bu örnekte ayrı bir RecyclerView kullanmanın gerçekçi olmadığını kabul eder. Bunun için ayrı bir öğe tasarımı yapılır ve gelecek öğenin sırasına göre koşula bağlı olarak farklı bir öğe tipi inflate edilir. Örneğin `view1`, `view2` gibi birden fazla görünüm üretilip kontrol sonucuna göre ViewHolder kurucusuna biri verilir. `onBindViewHolder`'da da içerik `position`'a göre farklı bilgiyle doldurulur. `position` normalde otomatik gelir ve üzerinde işlem gerekmez; ama "beşinci öğede reklam olsun" gibi bir ihtiyaç varsa bu bilgi kullanılır.

> **Ek bilgi (derste anlatılmadı):** RecyclerView'da bunun standart yolu adapter'da `getItemViewType(int position)` metodunu ezmektir. Bu metodun döndürdüğü değer `onCreateViewHolder`'a `viewType` olarak gelir; böylece her tip için ayrı bir XML inflate edilip ayrı bir ViewHolder sınıfı döndürülebilir.

## 5. Kod üzerinde RecyclerView: kullanıcı listesi örneği

### 5.1 Emülatördeki uygulama (ekrandan, 01:00:00)

Hoca Android Studio ile emülatörü paylaşır. Emülatörde "Sisteme Kayıtlı Kullanıcılar" başlıklı bir liste vardır; kaydırınca öğeler hareket eder. Hoca öğelerde hangi arayüz bileşenleri olduğunu sorar; bir öğrenci birkaç TextView, bir düğme ve bir resim (ImageView) görür. Her öğede bir resim, "Kullanıcı Adı" ve "Parola" alanları ve bir "GİZLE" düğmesi vardır. Düğmeye basınca o öğenin parolası gizlenir, düğme "GÖSTER" olur; tekrar basınca parola görünür (ekrandan, 01:10:00).

Hoca bu yapının öğrencilerin geliştirdiği uygulamaya nasıl uyarlanacağını da anlatır: oluşturulan sorular RecyclerView içinde öğeler olarak gösterilecek, her öğeye soruyu güncellemek ve silmek için düğmeler konacak; silme hem RecyclerView'dan hem veri kaynağından yapılacak.

### 5.2 Aktivitenin XML'i (ekrandan, 02:25:00)

Bir önceki slayt örneğinde XML'de yalnız bir RecyclerView vardı. Bu örnekte ekranın tamamını kaplayan bir RecyclerView yoktur: dikey bir LinearLayout içinde önce, kendi LinearLayout'u içinde "Sisteme Kayıtlı Kullanıcılar" yazan sabit bir TextView, altında da RecyclerView bulunur. Bir öğrenci farkı "yine LinearLayout kullanılmış" diye belirtir.

```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:orientation="vertical"
    android:background="#9cbfe0"
    android:padding="5dp"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".RecylerViewActivity">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:orientation="vertical"
        android:layout_weight="16"
        android:padding="10dp">
        <TextView
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:text="Sisteme Kayıtlı Kullanıcılar"
            android:gravity="center"
            android:textStyle="bold"></TextView>
    </LinearLayout>

    <androidx.recyclerview.widget.RecyclerView
        android:layout_weight="1"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:id="@+id/recyclerview">
    </androidx.recyclerview.widget.RecyclerView>
</LinearLayout>
```

> **Hocanın vurgusu:** Bir aktivite ekranında RecyclerView'un yanında başka bileşenler de bulunabilir. Dikkat edilmesi gereken ilk nokta budur.

### 5.3 Aktivite kodu (ekrandan, 02:15:00)

Aktivite önceki haftalardaki standart işleri yapar: `findViewById` ile RecyclerView'u bağlar, bir `LinearLayoutManager` oluşturup düzeni belirler, bir `ArrayList` oluşturup kişi verileriyle doldurur. Ardından `PersonAdapter` sınıfından `adp` adlı bir adapter oluşturup `setAdapter(adp)` ile bağlar.

```java
public class RecylerViewActivity extends AppCompatActivity {
    RecyclerView.LayoutManager layoutManager;
    List<Person> persons;
    RecyclerView recyclerView;
    PersonAdapter adp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recyler_view);
        defineVariables();
    }

    public void defineVariables() {
        recyclerView = (RecyclerView) findViewById(R.id.recyclerview);
        layoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(layoutManager);
        persons = new ArrayList<>();
        persons = Person.getPersonsList();
        adp = new PersonAdapter(this, persons);
        recyclerView.setAdapter(adp);
    }
}
```

### 5.4 PersonAdapter: alanlar, kurucu ve ViewHolder (ekrandan, 01:05:00)

Adapter'a `Context` ve kişi listesi kurucu parametresi olarak verilir. `PersonAdapter`, `RecyclerView.Adapter`'ı `PersonAdapter.MyViewHolder` tipiyle genişletir. Kendi ViewHolder'ı `RecyclerView.ViewHolder`'ı genişletir ve bir ImageView, kullanıcı adı için bir TextView, parola için bir TextView ve bir `ToggleButton` içerir. ToggleButton normal düğmeden farklıdır: her basışta iki durum (göster / gizle) arasında geçiş yapar.

```java
Context context;
List<Person> persons;

public PersonAdapter(Context context, List<Person> persons) {
    this.context = context;
    this.persons = persons;
}

public class MyViewHolder extends RecyclerView.ViewHolder {
    ImageView imageView;
    TextView userName;
    TextView password;
    ToggleButton btn;

    public MyViewHolder(View itemView) {
        super(itemView);

        imageView = itemView.findViewById(R.id.personImage);
        userName = itemView.findViewById(R.id.personUsername);
        password = itemView.findViewById(R.id.personPassword);
        btn = itemView.findViewById(R.id.toggleButton);
    }
}
```

**Soru:** Buradaki `itemView` nedir? Kullanılacak tip ImageView ama onun genel hali, yani üst sınıfı mı?
**Cevap:** Hayır. Slayt örneğinde `v` denen parametreyle aynı şeydir, yalnız adı değişmiştir: kurucuya verilen `View` tipindeki parametredir. `itemView.findViewById(...)` ile bu görünümün içindeki bileşenler, öğe XML'indeki kimliklerle eşlenir.

### 5.5 `onCreateViewHolder` ve öğe XML'i (ekrandan, 01:10:00 ve 01:15:00)

`onCreateViewHolder`'a iki parametre gelir: `parent` ve `viewType`. `LayoutInflater` ile öğe mutlaka inflate edilmelidir. Hoca öğenin tasarımını tutan XML'in hangisi olduğunu sorar; bir öğrenci `person_card.xml` der.

```java
@Override
public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(context).inflate(R.layout.person_card, parent, false);
    MyViewHolder holder = new MyViewHolder(view);
    return holder;
}
```

`person_card.xml` içinde (bir CardView altında) sırasıyla ImageView, TextView'lar ve en sonda ToggleButton vardır. Hoca ToggleButton'da daha önce görülenlerden farklı hangi özellikler olduğunu sorar. Bir öğrencinin cevabı: açılıp kapanabiliyor ve açık ile kapalı durum için ayrı metinler veriliyor. Hoca bunu `textOn` ve `textOff` olarak doğrular (ekrandan, 01:10:00):

```xml
<ToggleButton
    android:id="@+id/toggleButton"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_weight="1.6"
    android:text="Button"
    android:textSize="11sp"
    android:textOff="Gizle"
    android:textOn="Göster" />
```

Hoca öğrencileri projelerinde bu tür farklı arayüz bileşenlerini uygun yerlerde kullanmaya teşvik eder. Bir tasarım eleştirisi de ekler: kullanıcılar listelenirken parolaların başta açık gelmesi mantıklı değildir; önce gizli gelip düğmeye basınca açılması daha doğru olur.

**Soru:** Öğe XML'inde iç içe bir sürü LinearLayout görüyorum. Buna gerek var mı, bu bileşen iç içe LinearLayout olmadan elde edilemez mi?
**Cevap:** Böyle bir zorunluluk yok; örneğin TableLayout ile de yapılabilir. Aslında en akılcısı ConstraintLayout kullanmaktır, ama öğrenciler için biraz daha zor olduğundan, düzgün görünümü en kolay sağlayan yol iç içe LinearLayout'tur. Bu, kodu yazanın tercihidir. Hoca iç içe LinearLayout'un çok verimli olmadığını, ama öğrencilerin bileşenleri birbirine göre kolayca konumlandırabildikleri için bunu tercih ettiğini ekler. Dersin tasarım konusunda iddiası olmadığını da belirtir.

Bu metottan çıkıldığında bir öğe tipi oluşmuş olur. Metot her çağrıldığında aynı işi yapar ve aynı tipte bir öğe üretir. Farklı tipte öğe gerekiyorsa (bölüm 4.4) burada koşula bağlı olarak farklı bir görünüm üretilir.

### 5.6 `onBindViewHolder` ve `getItemCount` (ekrandan, 01:15:00)

`onBindViewHolder`'a ViewHolder ve `position` gönderilir. `position` öğeler üretildikçe otomatik gelir. Kullanıcı adı ve parola listedeki nesneden alınıp `setText` ile yazılır; resim `setImageResource` ile, nesnenin fotoğraf kimliği verilerek konur. ToggleButton'a anonim bir `OnClickListener` sınıfı verilir: `isChecked()` sonucu `on` değişkenine alınır; `true` ise parola yıldızlarla gizlenir, değilse gerçek parola yeniden yazılır.

```java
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

`onBindViewHolder` her öğe için ayrı çalışır: ikinci öğe için `position` 2, üçüncü için 3 diye gelir ve her ViewHolder tek tek doldurulur. `getItemCount` ise yapının kaç veriye sahip olduğunu bildirir; öğelerin üretimi ve listelenmesi bu sayıya göre yapılır.

> **Ders sonrası not:** Hoca konumları 2, 3, 4 diye saydı; `position` sıfırdan başlar, yani ilk öğe 0, ikinci öğe 1 konumundadır.

### 5.7 Hazır adapter ve hazır öğe düzenleri

Hoca, özel adapter yazmadan Android'in hazır adapter'larının da kullanılabileceğini söyler. Örneğin yalnız şehir adları gösterilecekse, öğelere görsellik ya da konum değişikliği eklemeden olduğu gibi gösteren hazır yapılar `setAdapter` ile doğrudan verilebilir.

**Soru:** Kart gibi değil de çok basit bir bileşen, örneğin her öğede yalnız bir ImageView koymak istesek ve ayrıca XML tasarlamak istemesek `onCreateViewHolder` içinde ne yapmalıyız?
**Cevap:** `R.layout.person_card` yazılan yere kendi öğe XML'inin adı yerine Android'in hazır XML düzenlerinden birinin adı yazılır ve doğrudan hazır bileşenden inflate edilir. `onCreateViewHolder` ve `onBindViewHolder` yine yazılmak zorundadır; kurtulunan şey yeni bir XML tasarımı yapmaktır.

<!-- BELİRSİZ: hoca hazır düzenlerin adını "R.Layout.String1.String2" gibi söyledi; büyük olasılıkla android.R.layout.simple_list_item_1 ve simple_list_item_2 kastedildi. Kare yok. -->

> **Ek bilgi (derste anlatılmadı):** `android.R.layout.simple_list_item_1` tek bir TextView içeren hazır öğe düzenidir; `simple_list_item_2` iki satırlık metin içerir. ListView için hazır adapter örneği `ArrayAdapter`'dır. Hazır düzenler metin içindir; yalnız resim gösterilecekse büyük olasılıkla küçük bir özel XML ya da kodda oluşturulan bir ImageView gerekir.

## 6. Uygulama geliştirme sırasında gelen sorular

### 6.1 Bir öğrencinin uygulaması

Hoca, o güne kadar geliştirdiği uygulamayı göstermek isteyen birini davet eder. Bir öğrenci giriş (login) ve kayıt (sign up) ekranlarını gösterir. Giriş ekranında iki EditText ve iki düğme vardır; düğmelerin dinleyicileri Java dosyasında atanmıştır ve düğmeler sırasıyla hesap aktivitesine ve kayıt aktivitesine geçer. Kayıt ekranında ad, soyad gibi alanlar, avatar seçmek için GridView/GridLayout tabanlı bir diyalog denemesi, doğum tarihi için tıklanınca takvim diyaloğu açan bir TextView ve çok sayıda doğrulama (validation) vardır.

Telefon numarası alanında öğrenci, her metin değişikliğinde numarayı otomatik biçimlendiren bir telefon numarası biçimlendirme `TextWatcher`'ı kullanmıştır. Hoca bunu "basit ama etkili" bir kullanım olarak örnek gösterir: bu tür hazır metotlar ve fonksiyonlar araştırılıp kullanılmalıdır. Hoca ayrıca öğrencinin her düğme için ayrı bir anonim sınıf yazdığını, aktivitede `OnClickListener` arayüzünü uygulamayı tercih etmediğini, dikkat çekmek için not eder.

### 6.2 Soru bankası uygulamasının ekran tasarımı (ekrandan, 01:55:00)

Hoca, öğrencilerin geliştirdiği soru bankası uygulamasının sonraki adımını iPad üzerinde çizdiği bir taslakla anlatır. Taslaktaki yapı:

```text
Menu
  - Add Question
  - List Questions  -> RecyclerView: her öğede
                       [?] resmi | Question, Option, Option, Answer | U (Update), D (Delete) düğmeleri
                       + Attachment simgesi
  - Create Exam     -> RecyclerView: soruların yanında onay kutuları
                       Date [ ]  Type [ ]  Duration [ ]  -> Create
```

- Menüde soru ekle, soruları listele ve sınav oluştur seçenekleri bulunur.
- Soruları listele ekranı bir RecyclerView'dur. Her öğede soruyu temsil eden varsayılan bir resim (ör. soru işareti), sorunun kendisi ve şıklar küçük biçimde ve iki düğme vardır: güncelle ve sil. Silme soruyu kaldırır; güncelle yeni bir ekrana geçip soruyu, şıkları ya da cevabı değiştirmeyi sağlar.
- Soru ekle ekranında soru metni, şıklar ve cevabın yanında soruya bir görsel ya da PDF gibi bir dosya eklenebilmelidir (önceki haftadaki e-posta eki örneğine benzer). Listede bir ek simgesi görünür; tıklanınca dosya, onu açabilecek uygulamaya yönlendirilir.
- Sınav oluştur ekranında sorular onay kutularıyla seçilir; tarih (date/time picker ile), tür ve süre girilerek sınav oluşturulur. Fark şudur: soru havuzunda örneğin 50 soru varken sınav için bunlardan 10'u seçilir. Hoca ileride bir sınavın seçilip süresinin bir ilerleme çubuğu (progress bar) ile başlatılıp bitirilmesinin de simüle edilebileceğini söyler.

**Soru:** Menüde soru ekle ve soruları listele ayrı ayrı mı olmak zorunda, yoksa tek bir "Sorular" menüsünde önce liste, altta ekle seçeneği gibi farklı bir tasarım olabilir mi?
**Cevap:** Hepsine açık. Anlatılan, basitçe yapılabilecek bir ekran tasarımıdır; daha profesyonel tasarımlar yapılabilir.

**Soru:** Sorular yerel olarak mı saklanacak?
**Cevap:** Veri saklama henüz anlatılmadı. Önden gidenler veritabanı, dosya ya da nesne biçiminde saklama seçeneklerini değerlendirebilir. Nesne olarak saklamak için `Parcelable` ve `Serializable`'dan bahsetmek gerekir. Firebase dışındaki seçenekler de uygundur.

### 6.3 Farklı XML'lerde aynı kimlik (id)

**Soru:** Bir aktivitenin XML'indeki bileşene, başka bir aktivitedeki bileşenle aynı id'yi versem sorun olur mu? Örneğin hem giriş hem kayıt ekranında aynı adlı EditText var.
**Cevap:** Hoca önce, her aktivite kendi XML'ine başvurduğu ve oradaki id'lere eriştiği için sorun olmayacağını söyler. Öğrenci kodda `R.id.` yazınca öteki aktivitelerin id'lerini de gördüğünü belirtir. Hoca kodu açıp bakar ve `R.id` altında bütün XML'lerdeki kimliklerin göründüğünü, hangi XML'e ait olduklarının ayırt edilmediğini görür; bu yüzden id'lere farklı adlar vermenin daha doğru olduğu sonucuna varır.

**Soru:** Buradan başka bir aktivitedeki bileşene müdahale edip aktiviteler arası veri alışverişini kolaylaştırabilir miyim?
**Cevap:** Aynı etkiyi vermez; her id'nin ilişkisi kendi XML'iyledir ve sayısal değerleri farklıdır. Hoca bu kullanımı hiç denemediğini, kesin yorum yapamayacağını söyler.

> **Ek bilgi (derste anlatılmadı):** `R.id` uygulamanın bütün kaynaklarını kapsayan tek bir sınıftır; aynı ad iki XML'de kullanılırsa tek bir sabit oluşur. `findViewById` yalnız o anda `setContentView` ile yüklenmiş görünüm ağacında arar; bu yüzden başka bir aktivitenin ekranındaki bileşene bu yolla erişilemez, aktiviteler arası veri Intent ekstraları ile taşınır.

### 6.4 Aktivitenin durumunu koruma

**Soru:** Bir aktiviteyi `finish` ettiğimizde tamamen yok ediliyor mu? Yok edilmeden bir önceki aktiviteye dönüp sonra kaldığım halle geri gelmenin yolu var mı? Örneğin kayıt ekranında bir şeyler yazdım, önceki ekrana bakıp geri döndüğümde yazdıklarım kaybolmasın.
**Cevap:** Evet, `finish` aktiviteyi yok eder. Telefonun geri tuşuyla dönüldüğünde de ayrılınan aktivite yok edilir. Kendi geri düğmesiyle önceki aktiviteyi yeniden çağırmak ise ona dönmek değil, yeni bir örnek (instance) oluşturmaktır; öğrencinin belirttiği gibi aktiviteler bir yığın (stack) yapısında üst üste biner. Çözüm veriyi saklamaktır: aktiviteden ayrılırken değerler kaydedilir, aktivite yeniden oluşturulurken geri yüklenir. Formlar için saved instance state `Bundle` nesnesi, küçük ilkel değerler için `SharedPreferences` en hızlı yoldur. Öğrencinin verdiği örnekteki gibi bir sosyal medya uygulamasında akış ekranından arama ekranına geçip dönüldüğünde akıştaki konumun kaybolmaması da bu tür kayıtlarla sağlanır. Hoca ayrıca uygulamalarda kendi geri düğmelerini yazmayı ve bu düğmelerde verinin yeniden yüklenmesini sağlamayı önerir. Daha dinamik bir yol olabileceğini, bulan olursa paylaşmasını ister.

Bir öğrencinin paylaştığı bir bağlantıdaki yöntemin de aktiviteyi yok ettiği görülür; öğrencinin istediği ise yok etmeden geri dönmektir.

### 6.5 ChipGroup ile çoktan seçmeli soru

**Soru:** Soru havuzunu veritabanında oluştururken şıklar için ChipGroup kullandım: bir soruya dört chip koyuyorum ve kullanıcı bunlardan birini işaretlemek zorunda. Tek sayfada bütün sorular var, gönderince hangisinin doğru hangisinin yanlış olduğu görülüyor. Bu uygun mu?
**Cevap:** Hoca bileşeni (Android Studio'nun tasarım panelindeki widget'lar arasında, ek kütüphane gerektiren bir bileşen olarak) bulup inceler ve kullanımın mantıklı olduğunu söyler.

### 6.6 `layout_weight`

**Soru:** XML'de RecyclerView'daki `layout_weight` tam olarak ne işe yarıyor?
**Cevap:** Hoca, bildiği kadarıyla bunun RecyclerView'un oturduğu çerçeveye ne kadar oturduğunu, biraz daha içe mi dışa mı yerleştiğini, ekranı tam kaplayıp kaplamadığını anlatan bir parametre olduğunu söyler.

> **Ders sonrası not:** Hocanın açıklaması doğru değil. `layout_weight`, LinearLayout içindeki alt görünümlerin, yönlendirme doğrultusunda kalan boşluğu ağırlıkları oranında paylaşmasını sağlar. Örnekteki XML'de başlık düzeninin ağırlığı 16, RecyclerView'unki 1'dir (ekrandan, 02:25:00). İkisinin de yüksekliği `match_parent` olduğu için bu durumda ağırlıkların etkisi tersine döner: eksi kalan boşluk ağırlık oranında düşüldüğünden büyük olasılıkla başlık yaklaşık $1/17$, RecyclerView yaklaşık $16/17$ yükseklik alır; yaygın ve daha açık kullanım, yüksekliği `0dp` verip ağırlıkları istenen oranda yazmaktır.

## 7. Android'de veri saklama seçenekleri

### 7.1 Internal, external ve paylaşılan depolama

Android'de internal storage ve external storage kavramları vardır. Uygulamaya özel depolamada (app-specific storage) bilgiler internal storage'a kaydedilir ve başka uygulamalar erişemez. Bu yüzden hassas veriler mümkünse internal storage'da saklanmalıdır.

External storage, özellikle SD kart üzerinden hem fiziksel olarak çıkarılabilir hem de internal storage'a göre daha fazla alan sunar. Herkesin erişebileceği dosyaları saklamak için uygundur. Gizli bilgi içermeyen uygulamalar, örneğin büyük dosyaları olan oyunlar, bu dosyaları küçük olan internal storage yerine external storage'da saklamayı tercih edebilir.

Paylaşılan alanda daha çok multimedya belgeleri saklanır; bunun için bir medya API'si vardır. Resim, video ve ses dosyaları bütün uygulamaların ortak erişebildiği bir yerde tutulur.

Daha ilkel veriler (integer, boolean, string, float) için preferences tercih edilir. Uygulamayla ilgili kişisel tercihler burada saklanabilir. Dosya yazmanın daha maliyetli olduğu, anahtar-değer biçiminde saklamanın daha hızlı olduğu bütün veriler shared preferences ile tutulur. İlişkisel veritabanı da kullanılabilir; genelde SQLite kullanılır ve Room kütüphanesinden yararlanılır.

### 7.2 Saklama yerini seçerken sorulacak sorular

- Ne kadar alan gerekiyor? Uygulama için internal storage'da belli bir sınır vardır.
- Veri ne kadar kritik, ne kadar gizli, ne kadar erişilmez olmalı? Böyle bir kısıt yoksa external storage rahatlıkla kullanılabilir.
- Ne tür veri saklanacak? Medya içeriği için paylaşılan depolama; yapılandırılmış veri için veritabanı ya da shared preferences daha mantıklıdır.
- Veri ne kadar kişiye özel? Hassas veri external storage'a konmamalı; küçükse shared preferences'ta, değilse gerekli önlemlerle veritabanında ya da internal storage'da saklanmalıdır. Android bu kontrolü işletim sistemi düzeyinde verir ve son sürümlerle daha ayrıntılı izinler getirmiştir.

### 7.3 Genel bakış tablosu (ekrandan, 02:35:00)

Uygulamaya özel dosyalar için `getFilesDir()` ve `getCacheDir()`, external storage için `getExternalFilesDir()` ve `getExternalCacheDir()` kullanılır. Internal storage için izin gerekmez, zaten koruma altındadır. Android 4.4 ve üstünde uygulamaya özel external dizin için de ek izin gerekmez. Internal storage'daki dosya ve dizinlere dışarıdan erişilemez; external storage'daki dosyalar ise erişime açıktır. Medya dosyaları `MediaStore` API ile erişilir ve `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE` izinleri beklenir. Slayttaki tablo:

| Tür | İçerik | Erişim yöntemi | Gereken izin | Başka uygulama erişebilir mi? | Kaldırınca silinir mi? |
|---|---|---|---|---|---|
| Uygulamaya özel dosyalar | Yalnız uygulamanın kullandığı dosyalar | Internal: `getFilesDir()`, `getCacheDir()`; external: `getExternalFilesDir()`, `getExternalCacheDir()` | Internal için hiç gerekmez; external için uygulama Android 4.4 (API 19) ve üstünde çalışıyorsa gerekmez | Internal dizindeyse hayır; external dizindeyse evet | Evet |
| Medya | Paylaşılabilir medya (resim, ses, video) | `MediaStore` API | Android 10 (API 29) ve üstünde başka uygulamaların dosyalarına erişirken `READ_EXTERNAL_STORAGE` ya da `WRITE_EXTERNAL_STORAGE`; Android 9 (API 28) ve altında bütün dosyalar için izin gerekir | Evet, ama öteki uygulamanın `READ_EXTERNAL_STORAGE` izni olmalı | Hayır |
| Belgeler ve diğer dosyalar | İndirilen dosyalar dahil diğer paylaşılabilir içerik | Storage Access Framework | Yok | Evet, sistem dosya seçicisi üzerinden | Hayır |
| Uygulama tercihleri | Anahtar-değer çiftleri | Jetpack Preferences kütüphanesi | Yok | Hayır | Evet |
| Veritabanı | Yapılandırılmış veri | Room kalıcılık kütüphanesi | Yok | Hayır | Evet |

Hoca yeni sürümlerle dosyalar üzerinde daha ayrıntılı izin yönetimi geldiğini söyler: önceden internal ve external ayrımı üzerinden bir kontrol vardı, external'da özel bir denetim yoktu; yeni sürümlerle bütün dosyalar üzerinde denetim mümkün hale geliyor. Shared preferences'ın ötesinde uygulamaya özgü ayarları saklamak için Jetpack Preferences kütüphanesi vardır. Ağdan indirilenler dahil herkesin paylaşabileceği türde dosyalar Storage Access Framework ile saklanır; bu dosyalara başka uygulamaların da erişebildiği unutulmamalıdır. Hoca ayrıca yeni sürümle, makine öğrenmesinin yaygınlaşmasıyla artan veri kümesi paylaşımı için veri kümelerinin uygulamalar arasında ortak erişimini sağlayan bir yapının geldiğini anlatır.

### 7.4 Dört temel seçenek ve özellikleri (ekrandan, 02:40:00)

Slayttaki dört temel seçenek:

- Internal file storage: uygulamaya özel dosyaları cihazın dosya sisteminde saklar.
- External file storage: dosyaları paylaşılan external dosya sisteminde saklar; genellikle fotoğraf gibi paylaşılan kullanıcı dosyaları içindir.
- Shared preferences: özel ilkel verileri anahtar-değer çiftleri halinde saklar.
- Databases: yapılandırılmış veriyi özel bir veritabanında saklar.

Medya ve "documents and other files" (Storage Access Framework) başlıkları bu dört temelin altında ayrışır. Slayttaki maddeler ve hocanın açıklamaları:

1. Uygulamanın verisi başka uygulamalara açılmak isteniyorsa ContentProvider kullanılır. Hoca, rehber bilgilerinin ve mesajların paylaşılmasında ContentProvider'dan yararlanıldığını daha önce anlattığını hatırlatır.
2. Varsayılan olarak internal storage'a kaydedilen dosyalar uygulamaya özeldir, başka uygulamalar erişemez.
3. Kullanıcı uygulamayı kaldırdığında internal storage'daki dosyalar silinir. External storage'a kaydedilenler ise kaldırılsa da silinmez; hoca burada dizinin hangi seçenekle açıldığına bağlı iki durum olduğunu söyler: uygulamaya özel seçenekle açılmışsa silinebilir, genel bir seçenekle açılmışsa dosya external storage'da kalır. Bu, örneğin uygulamayla çekilen fotoğrafların uygulama kaldırıldıktan sonra da kalması isteniyorsa önemlidir; o zaman external tarafta ya da medya deposunda saklamak daha akıllıcadır.
4. Bazı veriler kalıcı değil geçici tutulacaksa özel önbellek (cache) dizini kullanılmalıdır.
5. External storage'daki dosyalar herkes tarafından okunabilir ve kullanıcı USB yığın depolamayı açtığında bilgisayara aktarılıp değiştirilebilir. SD kart fiziksel olarak müdahaleye açık olduğundan uygulamanın kritiklik düzeyine göre external storage kullanılıp kullanılmayacağına programcı karar vermelidir.

### 7.5 Kurulum yeri ve Device File Explorer

Programcı, manifest'te `installLocation` ile uygulamanın external storage'a kurulmasını kullanıcıya önerebilir; kullanıcının onayıyla uygulama external storage'a yüklenir. Böylece özellikle büyük görsel içerik barındıran uygulamaların internal storage'da çok yer kaplaması önlenir.

Bağlı cihazdaki dosyalara erişmek için Android Studio'da View menüsü altındaki Tool Windows'tan Device File Explorer açılır. Bununla cihazdaki klasörler gezilebilir ve üretilen bir dosya telefondan bilgisayara aktarılabilir.

Hoca, dosyalarla çalışmanın ayrıntılarını bir sonraki derste anlatacağını, ardından sensörlere ve broadcast receiver'lara geçileceğini söyler.

## Örnek Sorular

**Soru 1** (derste sözlü, 00:07:20): ListView ile RecyclerView arasındaki fark nedir?

> **Çözüm (derste verildi):** ListView bütün öğeleri aynı anda yüklemeye çalışır; RecyclerView yalnız ekranda görünen kadar (artı birkaç) ViewHolder üretir ve ekrandan çıkan öğelerin görünümlerini yeni öğeler için yeniden kullanır. Ayrıca RecyclerView'da ViewHolder zorunludur, üç LayoutManager (Linear, Grid, StaggeredGrid) ve yatay liste desteği vardır, `ItemDecoration` ve `ItemAnimator` ile özelleştirme yapılabilir.

**Soru 2** (derste sözlü, 00:11:30): RecyclerView'da seçenek olarak sunulan düzenler (layout manager'lar) nelerdir?

> **Çözüm (derste verildi):** `LinearLayoutManager` (dikey ya da yatay), `GridLayoutManager` (ızgara, ör. galeri), `StaggeredGridLayoutManager` (farklı boyutlu karolar, ör. Pinterest). "Relative layout" cevabı yanlıştır.

**Soru 3** (derste sözlü, 00:16:45): `setHasFixedSize` metodu ne yapar?

> **Çözüm:** Derste verilen cevap veri miktarının sabit olmasına dayandı. Slayttaki kod yorumuna göre ise içerik değişikliklerinin RecyclerView'un kendi düzen boyutunu değiştirmediği biliniyorsa `setHasFixedSize(true)` ile performans artırılır (ekrandan, 00:30:00). "Bütün öğelerin aynı boyutta olması" cevabı doğru değildir.

**Soru 4** (derste sözlü, 00:23:20): ListView'da da RecyclerView'da da mutlaka yazılması gereken yapı nedir?

> **Çözüm (derste verildi):** Adapter. Veri kaynağı ile görünüm arasında veri akışını sağlar; RecyclerView'da `RecyclerView.Adapter` genişletilerek yazılır.

**Soru 5** (derste sözlü, 00:34:21 ve 00:37:52): `onCreateViewHolder`'ın görevi nedir? Öğe üretildikten sonra hangi metot çalışır, ne yapar?

> **Çözüm (derste verildi):** `onCreateViewHolder`, `LayoutInflater.from(...).inflate(R.layout.<öğe_xml>, parent, false)` ile öğenin görünümünü üretir ve bir ViewHolder'a sarıp döndürür. Ardından `onBindViewHolder(holder, position)` çalışır ve o konumdaki veriyi görünümün içine yazar. `getItemCount()` veri kümesinin uzunluğunu döndürür.

**Soru 6** (derste sözlü, 01:06:27): Örnekte öğenin tasarımını tutan XML hangisidir?

> **Çözüm (derste verildi):** `person_card.xml`; `onCreateViewHolder` içinde `R.layout.person_card` ile inflate edilir.

**Soru 7** (derste sözlü, 01:07:30): ToggleButton'da daha önce görülen bileşenlerden farklı olarak hangi özellikler vardır?

> **Çözüm (derste verildi):** İki durum arasında geçiş yapar ve her durum için ayrı metin tanımlanır: `android:textOn` ve `android:textOff` (örnekte "Göster" ve "Gizle"). Durum kodda `isChecked()` ile okunur.

**Soru 8** (derste sözlü, 00:39:21): Aynı RecyclerView'da farklı tipte öğeler (ör. her on e-postada bir reklam satırı) nasıl gösterilir?

> **Çözüm (derste verildi):** `viewType` ve `position` kullanılarak koşula göre farklı bir XML inflate edilir ve `onBindViewHolder`'da içerik konuma göre doldurulur. Standart yol `getItemViewType(position)` metodunu ezmektir (ek bilgi, bölüm 4.4).

## Dersin Toparlaması

Bu derste listelerin Android'de nasıl gösterildiği ele alındı. RecyclerView, ekrandan çıkan öğelerin görünümlerini yeniden kullanarak ListView'a göre çok daha az kaynakla çalışır; ViewHolder deseni onda zorunludur, üç farklı LayoutManager ile dikey, yatay, ızgara ya da farklı boyutlu karo düzenleri kurulabilir. Basit listelerde ise ViewHolder ile yazılmış bir ListView hâlâ yeterlidir. RecyclerView kurmak için XML'de bileşen, aktivitede layout manager ve adapter gerekir. Adapter'ın üç metodu iş bölümünü tanımlar: `onCreateViewHolder` öğe görünümünü XML'den üretir, `onBindViewHolder` veriyi konuma göre yazar, `getItemCount` öğe sayısını verir. Kod örneğinde resim, kullanıcı adı, parola ve ToggleButton içeren kartlarla bu yapı somutlaştırıldı.

Dersin son bölümünde veri saklama seçeneklerine giriş yapıldı: internal ve external dosya depolama, shared preferences ve veritabanı (Room). Seçimi verinin boyutu, gizliliği, türü ve uygulama kaldırıldığında kalıp kalmaması belirler. Hoca bir sonraki derste dosyalarla çalışmayı ayrıntılı anlatacağını, ardından sensörlere ve broadcast receiver'lara geçileceğini söyledi.

**Not:** İsterseniz bu kayıtları Gemini Notebook gibi bir araca atıp daha istifadeli hale getirebilirsiniz.
