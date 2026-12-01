# Ders 14 Çalışma Özeti

## Genel Konular

- Dosya sisteminin dizin yapısı bir ağaçtır
  - İşletim sistemindeki dizinler en üstte kök (`/`, root) olan bir ağaç oluşturur. Kökün altında `/home`, `/usr`, `/bin` gibi dizinler, onların altında da kullanıcı dizinleri (`/x`, `/y`, `/z`) bulunur (ekrandan, 00:10:00).
  - Bu yapı program içinde, işletim sistemi komutları kullanılmadan, kendi veri yapısıyla kurulur ve üzerinde gezinilir.
- Dizin komutları
  - `mkdir`: bulunulan dizinin altında yeni dizin yaratır. Aynı adda dizin varsa hata verir.
  - `chdir`: bir alt dizine geçer; ondan sonraki işlemler o dizinde yapılır.
  - `rmdir`: bir dizini siler. Öyle bir dizin yoksa hata verir. Dizinin altında başka dizin varsa silmez, hata verir; yalnız boş dizin silinir.
  - `dir`: bulunulan dizinin hemen altındaki (ilk seviyedeki) dizinlerin adlarını listeler.
  - `count`: bulunulan dizinin ilk seviyesindeki dizin sayısını yazar; daha alt seviyelere inilmez (ekrandan, 00:10:00).
- M-ary tree (M dereceli ağaç)
  - İkili ağaçtan farklı olarak bir düğümün ikiden fazla çocuğu olabilir. Dizin ağacı böyle bir ağaçtır.
  - Ekrandaki örnek: kök A'nın çocukları B, C, D; B'nin çocukları E, F, G, H, I (ekrandan, 00:15:00).
- First child / sibling (ilk çocuk / kardeş) gösterimi
  - Her düğüm yalnız iki işaretçi tutar: ilk çocuğu gösteren `first child` ve kendisinden sonraki kardeşi gösteren `sibling` (ekrandan, 00:15:00).
  - Ebeveyn yalnız ilk çocuğuna bağlanır. Diğer çocuklar ilk çocuktan başlayarak bir bağlı liste gibi birbirine bağlanır: A → B, B → C → D; B → E, E → F → G → H → I.
  - Böylece çocuk sayısı değişken olsa da düğüm boyutu sabit kalır.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kritik soru: kök, alttaki bütün çocuklara tek tek mi bağlanmalı?
  - Cevap: hayır. Ebeveyn ilk çocuğu saklar, kardeşler birbirine bağlanır. Bir öğrencinin önerdiği işaretçi dizisi (pointer array) yerine bu yapı kullanılır.
- Düğümde gerekli bilgiler tutulmalı ama gereksiz veri tutulmamalı
  - Ekranda yalnız iki işaretçi gösterildi. Dizin adı ve ebeveyn bağlantısı gibi ihtiyaç duyulan alanlar da eklenmelidir.
- Saklanan değerler sayı değil dizin adlarıdır
  - Önceki ağaç örneklerindeki gibi tamsayı değil, karakter dizisi (dizin adı) saklanır.
- Kök, bağlı listedeki head gibi düşünülebilir
  - Kökün altında birden fazla bağlantı vardır; düğüm ilk çocuğu temsil eder, yanında da kardeş (side) bağlantıları vardır.
- Verimlilik
  - Hoca, ağacın nasıl kurulacağını, bağlı listenin nasıl bağlanacağını ve daha verimli bir çözüm olup olmadığını kendi başına araştırmayı önerdi.

## Kısa Tekrar Notları

- Dizin yapısı = kökü `/` olan M-ary tree.
- Düğüm: `first child` + `sibling` işaretçileri (+ ad, ebeveyn).
- Ebeveyn → ilk çocuk; ilk çocuk → kardeş → kardeş ... (bağlı liste).
- `mkdir`: aynı ad varsa hata. `rmdir`: yoksa hata, alt dizini varsa hata.
- `dir`: ilk seviyedeki adlar. `count`: ilk seviyedeki sayı.
- `chdir` ile alt dizine inilir; sonraki `mkdir` komutları o dizinin çocuklarını oluşturur.

## Detaylı Açıklamalar

Bu oturum, ağaç veri yapısının bir uygulaması üzerinden ilerledi: işletim sistemindeki dizin hiyerarşisini program içinde bir ağaçla modellemek. Dizinlerde en üstte kök bulunur, her dizinin altında istenen sayıda dizin olabilir. Bu yüzden ikili ağaç yeterli değildir; her düğümün ikiden fazla çocuğu olabilen M-ary tree gerekir.

Her düğümde çocuk sayısı kadar işaretçi tutmak (örneğin bir işaretçi dizisi) çocuk sayısı değişken olduğu için zahmetlidir. Hocanın tahtada gösterdiği çözüm first child / sibling gösterimidir (ekrandan, 00:15:00):

```c
struct node {
    struct node *first_child;
    struct node *sibling;
};
```

Ekrandaki A ağacında A'nın `first_child` işaretçisi B'yi gösterir. B'nin `sibling` işaretçisi C'yi, C'ninki D'yi gösterir. B'nin kendi çocukları için de aynı mantık geçerlidir: B'nin `first_child` işaretçisi E'yi, E'nin `sibling` işaretçisi F'yi gösterir ve zincir G, H, I ile devam eder. Yani her seviyedeki kardeşler bir bağlı liste oluşturur ve bu listenin başı ebeveyne bağlanır. Hoca bu kalıbın tam olmadığını, düğüme dizin adı ve ebeveyn gibi ihtiyaç duyulan alanların da eklenmesi gerektiğini belirtti.

Tahtadaki kullanım örneği şöyle ilerledi (ekrandan, 00:20:00): başlangıçta yalnız kök vardır ve bulunulan konum köktür. `mkdir datastructures` kökün altında ilk çocuğu yaratır. Ardından `mkdir algorithmanalysis` yeni dizini `datastructures` dizininin kardeşi olarak zincirin sonuna ekler. `chdir datastructures` ile bu dizine geçilir; burada `mkdir Queue`, `mkdir Stack`, `mkdir Tree` komutları `datastructures` dizininin altında üç çocuk oluşturur. Bu konumda `dir` komutu `Queue`, `Stack`, `Tree` adlarını, `count` komutu ise 3 sayısını verir. `count` yalnız ilk seviyedeki dizinleri sayar, daha derine inmez.

Silme için yapılan düzeltme önemlidir: `rmdir` ile silinmek istenen dizinin altında başka dizinler varsa hata mesajı verilir ve silme yapılmaz; yalnız altında dizin olmayan bir dizin silinir. Hoca, gerçek işletim sistemlerinde bu davranışın komuta verilen parametrelerle değiştiğini (alt dizinlerle birlikte silme gibi), burada uygulamayı sadeleştirmek için bu seçeneğin alınmadığını söyledi.

> **Ek bilgi (derste anlatılmadı):** First child / sibling gösterimi "left-child, right-sibling" adıyla da bilinir. Herhangi bir genel ağacı ikili ağaç olarak saklamanın standart yoludur: `first_child` sol çocuk, `sibling` sağ çocuk gibi davranır. Bir düğümün $k$. çocuğuna erişim, kardeş listesinde ilerlendiği için $O(k)$ sürer.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
