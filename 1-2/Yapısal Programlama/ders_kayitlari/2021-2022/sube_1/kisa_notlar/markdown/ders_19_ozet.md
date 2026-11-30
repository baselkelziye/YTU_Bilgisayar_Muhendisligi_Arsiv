# Ders 19 Çalışma Özeti

## Genel Konular

- Sıralı erişimden rastgele erişime geçiş
  - Önceki derste dosyalara sıralı erişim (bayt bayt ya da blok blok okuma/yazma), binary ve text modları denenmişti. Bu derste dosyanın ortasındaki ya da sonundaki belirli bir kayda doğrudan ulaşmayı sağlayan rastgele erişim (random access) işlendi (ekrandan, 00:10:00).
  - Kayıtların hepsi belleğe sığıyorsa hepsini okuyup bellekte işlemek ve değişiklikleri sonra diske yazmak mantıklıdır; bellekteki işlemler diskteki işlemlerden çok daha hızlıdır. Bu her zaman mümkün olmadığında belirli bir kayda doğrudan erişmek gerekir.
  - Bunun için iki fonksiyon kullanılır: `fseek()` ve `ftell()`.
- Dosya işaretçisi ile dosya konum göstergesi
  - Dosya işaretçisi (`FILE *`) diskteki dosyaya erişimi sağlayan pointer'dır.
  - Dosya konum göstergesi (file position indicator) okuma/yazma yapıldıkça dosyanın içinde nerede kalındığını tutan sayaçtır. `fseek` ve `ftell` bu göstergeyle çalışır.
- `fseek` (ekrandan, 00:15:00)
  - İmza: `int fseek(FILE *stream, long int offset, int whence);`
  - `stream`: dosya işaretçisi. `offset`: başlangıç noktasına göre uzaklık; binary modda bayt sayısı, text modda ya 0 ya da `ftell()`'in döndürdüğü bir değer. Negatif olabilir.
  - `whence`: uzaklığın sayılacağı başlangıç noktası. `stdio.h`'ta üç sabit vardır: `SEEK_SET` (dosyanın başı), `SEEK_CUR` (göstergenin şu anki konumu), `SEEK_END` (dosya sonu).
  - Dönüş değeri başarıda 0, başarısızlıkta sıfırdan farklıdır (main'in çıkış kodu gibi).
  - Örnek: `fseek(fp, 10, SEEK_SET)` göstergeyi dosya başından 10 bayt ileri taşır; sonraki okuma ya da yazma bu konumdan başlar.
- `ftell`
  - Tek parametre alır (dosya işaretçisi) ve göstergenin o anki konumunu her zaman dosyanın başından ölçerek verir.
- İndeksle sıralama fikri (ekrandan, 00:20:00 ve 00:25:00)
  - Kayıtlar dosyaya rastgele sırayla girilmiş, ama ada (ya da soyada) göre sıralı gösterilmek isteniyor. Dosyayı fiziksel olarak sıralamak zaman ve G/Ç açısından pahalıdır.
  - Bunun yerine her kaydın dosyadaki sırası (indeks) ile anahtar alanı bir yapıda tutulur ve yalnız bu indeks dizisi sıralanır. Sonra indeks sırasıyla gezilip her kayda `fseek` ile doğrudan gidilir.
  - Slayttaki örnek: Jordan (0), Bird (1), Erving (2), Thomas (3), Johnson (4) kayıtları soyada göre sıralanınca indeks dizisi 1, 2, 4, 0, 3 olur.
  - Avantajlar: dosya fiziksel olarak sıralanmaz; aynı dosya için birden çok indeks (ad, doğum tarihi, sicil no vb.) tutulup her istekte ilgili sıraya hızla erişilebilir. Bu yöntem veri tabanlarında da arka planda kullanılır.
- Örnek program: kayıt yapısı ve veri dosyası (ekrandan, 01:00:00)
  - `DATE` yapısı bit alanlarıyla tanımlandı: `day : 5`, `month : 4`, `year : 11`. `PERSONALSTAT` yapısında `char ps_name[19], ps_tcno[11]` ve `DATE ps_birth_date` alanları var.
  - Kullanıcıdan dört çalışanın ad, kimlik no ve doğum tarihi alınıp `fwrite` ile binary yazma modunda açılmış dosyaya sırayla yazıldı. Bit alanları doğrudan `scanf` ile okunamadığı için önce geçici bir değişkene okunup sonra alana atandı.
- Örnek program: indeks oluşturma, sıralama, sıralı yazdırma (ekrandan, 00:30:00, 00:35:00, 00:40:00, 01:15:00)
  - `INDEX` yapısı: `int index; char key[NAME_LEN];` (ekrandan, 01:35:00).
  - `get_records`: her kaydın yalnız ilk 19 karakterini (ad alanını) okuyup indeks dizisine `strcpy` ile kopyalar, sonra `offset += sizeof(PERSONALSTAT)` ve `fseek(data_file, offset, SEEK_SET)` ile sonraki kaydın başına atlar. Döngü `counter < max_rec_num && nm == NAME_LEN` koşuluyla döner; okunan kayıt sayısını döndürür.
  - `compare_func`: iki `INDEX`'in `key` alanlarını `strcmp` ile karşılaştırır.
  - `sort_index`: her elemanın `index` alanına sırasını yazar, sonra `qsort(names_index, index_count, sizeof(INDEX), pf)` çağırır; `pf`, `compare_func`'u gösteren fonksiyon işaretçisidir.
  - `print_indexed_records`: her `j` için `fseek(data_file, sizeof(PERSONALSTAT) * index[j].index, SEEK_SET)` ile kayda gider (başarısızsa `exit(1)`), `fread` ile okur ve `printf` ile yazdırır.
  - `main`: dosya adı komut satırından (`argv[1]`) alınır; verilmezse kullanıcıdan istenir. Dosya `"rb"` ile açılır, açılamazsa hata verilip çıkılır.
- Dosya yönetim fonksiyonları (ekrandan, 01:25:00)
  - `int remove(const char *szFileName);` dosyayı siler. `int rename(const char *szOldFileName, const char *szNewFileName);` dosyanın adını değiştirir. İkisi de başarıda 0, başarısızlıkta (yetki yok, dosya yok vb.) sıfırdan farklı değer döndürür; göreli ya da tam yol verilebilir.
  - `FILE *tmpfile();` adı rastgele üretilen geçici bir binary dosya açar ve dosya işaretçisini döndürür; oturum süresince kullanılacak geçici dosyalar içindir.
  - `char *tmpnam(char caName[]);` geçici dosya adı olarak kullanılabilecek bir katar üretir; güvensiz karakterler içerebileceği için temizlenmesi (sanitize) gerekir.
- Tarihe göre sıralama denemesi (ekrandan, 01:30:00)
  - İkinci bir karşılaştırma fonksiyonu `compare_by_date` yazılmaya başlandı: önce yıl, eşitse ay, eşitse gün karşılaştırılır; hepsi eşitse 0 döner. Kayıtlar zaten artan tarih sırasıyla girildiği için azalan sıralama tercih edildi.
  - `INDEX` yapısında doğum tarihi alanı olmadığı için derleyici "structure has no member named ps_birth_date" hatası verdi (ekrandan, 01:35:00). Düzeltme beklenenden büyük olduğundan derste tamamlanmadı.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kayıt boyutunu elle yazmak yerine `sizeof` kullanmak
  - Yapı değişirse elle yazılan bayt sayısının geçtiği her yeri düzeltmek gerekir ve bu unutulabilir. Örnek kodda `sizeof(PERSONALSTAT)` hem `fseek` hem `fread` çağrısında geçiyor; elle yazılsaydı düzeltilecek fazladan yerler olurdu.
- Dosya sınırlarının dışına çıkmamak
  - Dizilerde indisi tanımlı aralıkta tutmak gibi, rastgele erişimde de konum dosya boyutunun dışına taşınmamalıdır. `fseek`'in dönüş değeri kontrol edilmeli; sıfırdan farklıysa sorun vardır.
- Döngüde iki koşulu birlikte denetlemek
  - `get_records` döngüsünde hem en çok kayıt sayısına ulaşılmadığı hem de `fread`'in tam ad uzunluğu kadar okuduğu denetlenir. Fazla kayıt sayısı verilirse dosya sonu koşulu, dosyada beklenenden çok kayıt varsa kayıt sınırı programı korur.
- Fonksiyon işaretçisinin neden gerektiği
  - Hazır `qsort` her tür sıralamaya izin verir; neye göre karşılaştıracağını bilmesi için bir karşılaştırma fonksiyonu yazılır ve bu fonksiyon `qsort`'a fonksiyon işaretçisiyle verilir. Ada göre sıralamak için ad karşılaştıran, tarihe göre sıralamak için tarih karşılaştıran fonksiyon verilir.
- Küçük de olsa ayrı karşılaştırma fonksiyonu yazmak
  - Yalnız `strcmp` çağırsa bile ayrı fonksiyon, ileride (örneğin Türkçe karakterler için) karşılaştırmayı geliştirmeye ve açıklama yazmaya yer bırakır.
- Katarları `strcpy` ile kopyalamak
  - Okunan adı indeks yapısının anahtar alanına atama ile değil `strcpy` ile kopyalamak gerekir.
- Global değişken kullanmamak
  - Kayıt sayısı gibi bilgiler global değişkenle değil fonksiyon parametresiyle aktarılmalıdır.
- Açılan her dosya kapatılmalıdır.

## Kısa Tekrar Notları

- Rastgele erişim: `fseek` göstergeyi taşır, `ftell` konumu söyler.
- `fseek(fp, offset, whence)`; `whence` ∈ {`SEEK_SET`, `SEEK_CUR`, `SEEK_END`}; başarıda 0 döner.
- Binary modda offset bayt sayısıdır; text modda 0 ya da `ftell` değeri kullanılır.
- `ftell` konumu her zaman dosyanın başından ölçer.
- n'inci kayda gitmek: `fseek(fp, n * sizeof(KAYIT), SEEK_SET)` (n sıfırdan başlar).
- İndeks yöntemi: dosyayı değil, (sıra, anahtar) çiftlerinden oluşan diziyi sırala; aynı dosyaya birden çok indeks tutulabilir.
- `qsort(dizi, eleman_sayisi, eleman_boyutu, karsilastirma_fonksiyonu)`; karşılaştırma fonksiyonu negatif/0/pozitif döndürür.
- Bit alanlarının adresi alınamaz; geçici değişkene okuyup ata.
- `fread` okuduğu öğe sayısını döndürür; dosya sonunda 0 okur.
- Dosya yönetimi: `remove`, `rename`, `tmpfile`, `tmpnam`.
- IDE'den çalıştırınca göreli yol, çalıştırılabilir dosyanın klasörüne değil IDE'nin çalışma klasörüne göre çözülebilir.

## Detaylı Açıklamalar

- `fseek` ile konumlandırma. Ders, dosyayı 0'dan n'inci bayta uzanan bir çizgi olarak çizerek başladı (ekrandan, 00:15:00). `whence` bu çizgi üzerinde bir başlangıç noktasıdır; offset bu noktanın gerisinde kalan bir konum için negatif, ilerisinde kalan bir konum için pozitiftir. Binary modda uzaklık bayt, text modda karakter cinsindendir; birçok platformda bir karakter bir bayt olduğu için ikisi aynı sonuca çıkar. `fseek` başarısız olabilir: `SEEK_END`'den dosya boyutundan büyük negatif bir değer verilirse dosyanın başından da geriye gidilmek istenmiş olur.
  - Ders sonrası not: Hoca yalnız okuma moduyla açılmış dosyada dosya sonunun ötesine konumlanmanın mümkün olmadığını söyledi. C standardı ve POSIX'te `fseek` ile dosya sonunun ötesine konumlanmak büyük olasılıkla başarılı olur; o konumdan okuma veri döndürmez (0 okunur), yazma modunda ise o konuma yazınca aradaki boşluk sıfırla doldurulur. Dosya başından geriye gitmek ise gerçekten hata verir.
- İndeks neden kazandırır? Kayıtlar dosyada 0, 1, 2, ... konumlarındadır; bu konumlar bir dizinin indisleri gibi düşünülebilir. Slayttaki beş kayıtta en küçük soyad 1 numaralı kayıttadır (Bird), sonra 2 (Erving), 4 (Johnson), 0 (Jordan) ve 3 (Thomas) gelir. İndeks dosyası sıralı okunur; her okunan sayı ana dosyada okunacak sonraki kaydın numarasıdır ve o kayda `fseek` ile doğrudan gidilir. Kullanıcı önce ada, sonra sicil numarasına göre sıralama isterse dosya her seferinde yeniden sıralanmaz; her ölçüt için ayrı bir indeks hazırlanır.
- Kayıt yapısı ve boyutu. `PERSONALSTAT` 19 + 11 = 30 baytlık iki karakter dizisi ve 5 + 4 + 11 = 20 bitlik bit alanlarından oluşan bir `DATE` içerir. `DATE` bir `unsigned int` (4 bayt) içine sığar; hizalama nedeniyle 30 bayttan sonra 2 bayt dolgu eklenir, kayıt boyutu 36 bayt olur (gcc ile denendi: `sizeof(PERSONALSTAT) = 36`, dört kayıtlık dosya 144 bayt). Bu boyut derleyiciye ve platforma bağlı olduğundan elle hesaplamak yerine `sizeof` kullanılır.
- `get_records` neden yalnız adı okur? İndeks için her kaydın yalnız ad alanı gerekir. Fonksiyon her kayıttan ilk 19 baytı okur, sonra `fseek` ile sonraki kaydın başına atlar. Hoca bunun hem rastgele erişime örnek olduğunu hem de daha az okuma yaptığını söyledi; ancak standart giriş/çıkış arka planda tamponlu (buffered) çalıştığından modern sistemlerde kazanç küçük olabilir. Eski teyp (tape) sistemlerinde ise sıralı okumak yerine ileri atlamak işi belirgin biçimde hızlandırırdı.
- `qsort` ve fonksiyon işaretçisi. `qsort` dört parametre alır: sıralanacak dizi, sıralanacak eleman sayısı (dinamik bellekle ayrılmış alanlar da sıralanabildiği için gereklidir), bir elemanın bayt boyutu ve karşılaştırma fonksiyonunu gösteren işaretçi. Karşılaştırma fonksiyonu `strcmp` gibi davranır: ilk eleman küçükse negatif, eşitse 0, büyükse pozitif döndürür.
  - Ders sonrası not: Slayttaki `int (*pf)(); pf = compare_func;` ve `compare_func(INDEX *p, INDEX *q)` biçimi eski C kurallarına dayanır. gcc 15 varsayılan olarak C23 kullandığından bu kod "incompatible pointer type" hatasıyla derlenmez; `-std=c99` ile derlenir ve doğru çalışır (denendi). Taşınabilir yazım, karşılaştırma fonksiyonunu `int compare_func(const void *a, const void *b)` biçiminde tanımlayıp içeride `INDEX *` türüne çevirmektir.
- Programın çalıştırılması. Hoca kodu Dev-C++'ta derledi. Veri dosyasını oluşturan programı IDE'den çalıştırınca dosya, göreli yol kullanıldığı için çalıştırılabilir dosyanın klasörüne değil IDE'nin çalışma klasörüne yazıldı; bu yüzden ikinci program komut satırından çalıştırıldı. Dosya adı verilmeden çalıştırınca program dosya adı istedi; var olmayan bir dosya adı verilince "Error opening file" deyip güvenle sonlandı. Doğru dosya adıyla çalıştırınca okunan kayıt sayısını (4) yazdı ve kayıtları ada göre doğru sıralı listeledi; kimlik numaraları kısa girildiği için `%12s` biçimi önlerine boşluk koydu.
- İndeksi dosyaya saklamak. Bu örnekte indeks yalnız bellekte tutuldu. Hoca bir alıştırma fikri olarak şunu önerdi: indeksi oluşturmak zaman alıyorsa indeks de dosyaya yazılabilir; program açılışta indeks dosyasının varlığına bakar, varsa onu okur, yoksa indeksi oluşturup diske yazar. Kayıtlarda değişiklik olursa indeks hem bellekte hem diskte yeniden oluşturulmalıdır; dosyayı yazma modunda açmak eski içeriği zaten sıfırlar.
- Geçici dosyalar. Her uygulama geçici dosya olarak örneğin `tmp.dat` adını kullanırsa birden çok uygulama aynı dosyaya erişip beklenmeyen kayıt yapısı, eksik ya da fazla kayıt gibi hatalarla karşılaşabilir. `tmpfile` benzersiz adlı geçici dosyayı açıp işaretçisini döndürerek bu sorunu önler.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
