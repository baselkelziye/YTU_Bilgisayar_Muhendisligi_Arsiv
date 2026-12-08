# Ders 5 Lab Çalışma Özeti: Sağ ve Aşağı İşaretçili Bağlı Liste ile Büyüyen Matris

## Genel Konular

- Bağlı listelerde farklı bağlantı yönleri
  - Bağlı liste düğümü yalnız "bir sonrakine" giden işaretçiyle sınırlı değildir.
  - İkili bağlı listedeki ileri ve geri işaretçiler yerine ileri (sağ) ve aşağı işaretçileri kullanılarak iki boyutlu bir yapı kurulabilir.
  - Bir adım ötesinde sağ, sol, aşağı ve yukarı işaretçili dört yönlü bir yapı da kurulabilir; bu durumda yapılması gereken işaretçi kontrollerinin sayısı iki katına çıkar.
- Önceki uygulamada sorulan problem: bağlı listeyle matris
  - Kullanıcı $(x, y)$ koordinatı ve bu koordinata yazılacak $z$ değeri girer; okuma $-1$ gelince biter.
  - Matris dizi ya da sabit boyutlu (örneğin $50 \times 50$) matris olarak değil, her düğümünde sağ ve aşağı işaretçisi bulunan bağlı düğümlerle kurulmalıdır.
  - Girilen koordinat mevcut boyutu aşıyorsa yapı o koordinata kadar büyütülür.
  <!-- BELİRSİZ: Sorunun tam metni kayıtta okunmadı ve ekranda gösterilmedi; problem tanımı hocanın ve öğrencilerin sözlü anlatımından kurulmuştur. -->
- Bir öğrenci kodu üzerinden hata ayıklama
  - Aşağı inen işaretçi (`DP`, down pointer), sağa giden işaretçi (`RP`, right pointer), bir önceki satırı tutan `temp` ve sonucu tutan `res` işaretçileri kullanılan bir çözüm incelendi.
  - Hatalar: işaretçinin `NULL` olup olmadığı denetlenmeden sağa ilerlenmesi ve aynı konum için gereksiz yere ikinci kez düğüm yaratılması.
- Çözüm fikri (hocanın anlatımı)
  - Satır ve sütun maksimumları tutulursa iş, o maksimuma kadar eksik düğümleri yaratıp bağlarını kurmaktan ibarettir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Düğüm tanımı tek bir yapı olmalıdır.
  - "Aşağı düğümü" ve "sağ düğümü" diye iki ayrı düğüm türü tanımlamak hatanın kaynağıdır; her düğümün hem `down` hem `right` işaretçisi olmalıdır.
- Sağa ya da aşağı ilerlemeden önce `NULL` kontrolü yapılmalıdır.
  - `temp = temp->right` gibi bir ilerleme bir noktada `NULL`a ulaşır; bu denetlenmezse döngü bozulur ya da program çöker.
- İki sayacı birlikte tutmak gerekir.
  - Önce sağa, sonra aşağı ya da tersi sırayla gidilebilir; ama her iki yönde de nereye kadar bağlantı kurulduğu ayrı sayaçlarla izlenmelidir.
- Yapı ikili bağlı listeden çok farklı değildir.
  - Maksimum satır ve sütun bilinince geriye yalnız düğüm yaratıp bağlamak kalır.

## Kısa Tekrar Notları

- Düğüm: değer + `right` + `down`.
- Başlangıçta yalnız `head` vardır, boyut $0 \times 0$ kabul edilir (en büyük indisler 0).
- Yeni koordinatın sütunu maksimumdan büyükse her satırın sonuna, aradaki fark kadar düğüm eklenir.
- Yeni koordinatın satırı maksimumdan büyükse alt satırlar eklenir; yeni düğümlerin `down` bağları üst satıra, `right` bağları birbirine kurulur.
- Hedefe `head`'den başlayıp `down` ile satıra, `right` ile sütuna ilerlenir ve değer yazılır.
- Her ilerlemeden önce `NULL` kontrolü yapılır.

## Detaylı Açıklamalar

Bu oturum bir değerlendirme oturumu olarak planlanmıştı, ancak yapılmadı; bunun yerine bir önceki uygulamada sorulan bağlı liste sorusu üzerine konuşuldu. Hocanın amacı, bağlı listelerin yalnız "sonrakini gösteren" tek yönlü bir zincir olmak zorunda olmadığını göstermekti. İkili bağlı listede bir düğümün ileri ve geri işaretçisi vardır; aynı fikirle ileri yerine "sağ", geri yerine "aşağı" işaretçisi koyulursa düğümler satır ve sütunlardan oluşan bir ızgara biçiminde bağlanabilir. Dört yönlü (sağ, sol, aşağı, yukarı) bir yapı da mümkündür; bu durumda bağlantı kurarken ve ilerlerken yapılması gereken kontroller iki katına çıkar.

Problemde kullanıcı bir koordinat çifti ve bir değer girer. Yapı yalnız `head` düğümüyle başlar. Hocanın anlattığı örnekte önce 0. satırın 2. sütununa 5 yazılmak istenir: elde tutulan sütun maksimumu 0 olduğu için sağa doğru, `NULL`a ulaşana kadar iki düğüm yaratılır ve son düğüme 5 yazılır; sütun maksimumu artık 2 olur. Ardından (2, 2) konumuna bir değer yazılmak istenir: sütun olarak 2'ye kadar gidilebilir, ama satır maksimumu 0 olduğu için aşağı inilemez. Bu yüzden mevcut satırdaki bütün düğümlerin `NULL` olan `down` işaretçilerine yeni düğümler bağlanır ve bu işlem iki kez tekrarlanır. Bundan sonra hedef düğüme `right` ve `down` bağlarıyla erişilip değer (hocanın örneğinde 10) yazılır. <!-- BELİRSİZ: Örnekteki koordinatların sırası altyazıda karışık; "ikiye iki" ve "sıfıra iki" ifadeleri birlikte geçiyor. Anlatımın akışına göre ilk değer (0, 2) konumuna yazılıyor gibi görünüyor. -->

İncelenen öğrenci kodunda düğümlerin $x$ ve $y$ koordinatı ile $z$ değeri okunuyordu. Hoca önce düğüm tanımına baktı: ayrı bir aşağı düğümü ve sağ düğümü tanımlandığını düşündü, sonra yapının doğru olduğunu (her düğümde `down` ve `right` bulunduğunu) gördü. Asıl sorun, `temp` işaretçisinin `head`'den başlayıp `temp = temp->right` ile ilerlemesi ve bunun bir noktada `NULL`a gidebileceğinin denetlenmemesiydi. Ayrıca sağa eklenen düğüm yaratıldıktan sonra aşağı satır için yeniden `createNode` çağrılıyordu; hoca bu akışı karışık buldu. Öğrencinin anlattığı sonsuz döngü için hoca iki olası neden gösterdi: döngü indislerinin (`i`, `j`) güncellenmemesi ya da işaretçinin `NULL`a yönlendirilmesi. Kodun kendisi ekranda paylaşıldı, ancak kayıttaki karelerde görünmüyor. <!-- BELİRSİZ: Öğrencinin kodu sohbetten paylaşılıp ekranda büyütüldü; eldeki karelerde kod görünmediği için satırları aktarılamadı. -->

Oturumun sonundaki sonuç şudur: matrisin o ana kadarki en büyük satır ve sütun indisi tutulduğunda, yeni bir koordinat geldiğinde yapılacak iş yalnız o indise kadar eksik düğümleri yaratıp bağlarını kurmaktır. Bu yönüyle yapı, ikili bağlı listeden çok farklı değildir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
