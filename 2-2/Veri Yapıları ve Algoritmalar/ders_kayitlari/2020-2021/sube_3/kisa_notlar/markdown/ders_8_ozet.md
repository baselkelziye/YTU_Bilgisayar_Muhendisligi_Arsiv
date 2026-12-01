# Ders 8 Çalışma Özeti

## Genel Konular

- Yığıtın (stack) kullanım alanları
  - Yığıt LIFO (son giren ilk çıkar) mantığıyla çalışır.
  - Metin editörlerindeki geri alma (undo) işlemi: yapılan değişiklikler yığıtta saklanır, en son değişiklik ilk geri alınır.
  - Derleyicide parantez denetimi: ifadedeki açma ve kapama parantezlerinin eşleşip eşleşmediği yığıtla kontrol edilir.
- Parantez denetimi algoritması
  - Her açma parantezinde `push`, her kapama parantezinde `pop` yapılır.
  - Kapama parantezi geldiğinde yığıt boşsa (pop edilecek eleman yoksa) hemen hata verilir.
  - İfade bittiğinde yığıt boşsa sözdizimi doğrudur; doluysa eşleşmemiş açma parantezi vardır, hata verilir.
  - Yalnız parantezlere bakılır; operatör ve operandlar bu denetimin konusu değildir.
- Dizi tabanlı yığıtın C ile gerçeklenmesi (ekrandan, 00:30:00 ve 00:40:00)
  - `STACK` yapısı: `int item[MAX]` dizisi ve yığıtın tepesini gösteren `int top` alanı.
  - `initStack`: `s->top = 0`.
  - `isEmpty`: `top == 0` ise 1, değilse 0 döndürür.
  - `isFull`: `top == MAX` ise 1, değilse 0 döndürür.
  - `push`: yığıt doluysa 0 döndürür; değilse önce elemanı `item[top]` konumuna yazar, sonra `top`'u artırır ve 1 döndürür.
  - `pop`: yığıt boşsa 0 döndürür; değilse önce `top`'u azaltır, sonra `item[top]` değerini çıkış parametresine yazar ve 1 döndürür.
  - `peek` (top): en üstteki elemanı okur ama `top`'u değiştirmez; bunun için `adr = s->top - 1` gibi yardımcı bir değişken kullanılır.
- Aritmetik ifade gösterimleri (ekrandan, 00:55:00)
  - Infix: operatör iki operandın arasındadır (`A+B`).
  - Prefix: operatör operandlardan öncedir (`+AB`).
  - Postfix: operatör operandlardan sonradır (`AB+`).
  - Derleyiciler infix ifadeyi genellikle postfix'e çevirip hesaplar.
- İşlem önceliği
  - En yüksekten düşüğe: parantez, `*` ve `/`, `+` ve `-`.
  - Eşit öncelikli işlemler soldan sağa yapılır.
- Infix ifadeden postfix'e dönüşüm (operatör yığıtı)
  - Operandlar doğrudan çıktıya yazılır.
  - Gelen operatörün önceliği yığıtın tepesindeki operatörden yüksekse push edilir.
  - Tepedeki operatörün önceliği gelen operatörden yüksek ya da ona eşitse tepedeki pop edilip çıktıya yazılır; bu, koşul sürdükçe tekrarlanır, sonra gelen operatör push edilir.
  - İfade bitince yığıtta kalan operatörler sırayla pop edilip çıktıya yazılır.
- Postfix ifadenin değerlendirilmesi (operand yığıtı)
  - Sayı görülünce push edilir.
  - Operatör görülünce iki sayı pop edilir, işlem yapılır, sonuç tekrar push edilir.
  - İlk pop edilen sayı işlemin ikinci (sağ) operandı, ikinci pop edilen sayı birinci (sol) operandıdır.
  - İfade bitince yığıtta tek kalan değer sonuçtur.

## Hocanın Özellikle Vurguladığı Kısımlar

- `top` başlangıç değeri bir tasarım tercihidir
  - `top = 0` ile başlanırsa push'ta önce eleman yerleştirilir sonra `top` artırılır; `isFull` için `top == MAX` kontrol edilir.
  - `top = -1` ile başlanırsa push'ta önce `top` artırılır sonra eleman yerleştirilir; boşluk kontrolü `top == -1` olur.
  - İki gerçeklemenin birbirine üstünlüğü yoktur; önemli olan tutarlı biçimde yapılandırılmasıdır.
- `s->item[s->top++] = x` kısaltması
  - Karmaşıklık değişmez; yalnız `top`'a bir kez erişilir. Büyük fark yaratmaz ama gömülü ya da kaynakları kısıtlı sistemlerde işe yarayabilir.
- Fonksiyonların dönüş değeri işlemin başarısını gösterir
  - `pop` ve `peek` okunan değeri döndürmez; değeri adres ile gönderilen değişkene yazar, 1 (başarılı) ya da 0 (başarısız) döndürür.
- Postfix değerlendirmesinde operand sırası
  - Çıkarma ve bölmede sıra önemlidir: `6 3 /` için ilk pop edilen 3 sağa, ikinci pop edilen 6 sola yazılır ve $6/3 = 2$ elde edilir.
- Bu notasyonların öğrenilmesi önemlidir; birkaç kez tekrar edilince oturur.

## Kısa Tekrar Notları

- Yığıt: LIFO; temel işlemler `push`, `pop`, `peek`/`top`, `isEmpty`, `isFull`.
- Parantez denetimi: `(` → push, `)` → pop; boş yığıttan pop → hata; sonda yığıt boş değil → hata; sonda boş → doğru.
- Bu derste `top = 0` ile başlanan gerçekleme yazıldı: push'ta önce yaz sonra artır, pop'ta önce azalt sonra oku.
- `peek` `top`'u değiştirmez.
- Bu dizi tabanlı gerçeklemede pop edilen eleman bellekte kalır (sabit boyutlu dizi). Dinamik bellek (`realloc`) ya da bağlı liste ile yığıt küçültülebilir.
- Öncelik: `(` > `*`, `/` > `+`, `-`; eşit öncelikte soldan sağa.
- `A+B*C` → prefix `+A*BC`, postfix `ABC*+`.
- `A+B*C+D` → prefix `++A*BCD`, postfix `ABC*+D+`.
- `a+b*c-d/e*f` → postfix `abc*+de/f*-`.
- $a=7, b=2, c=4, d=6, e=3, f=5$ için `724*+63/5*-` değerlendirilince sonuç 5'tir.
- Parantezli ifadelerin infix-postfix dönüşümü bu derste ele alınmadı; algoritmada ek düzenleme gerekir.

## Detaylı Açıklamalar

- **Undo örneği.** Editörde "The weather is very beautiful" yazıldıktan sonra önce "beautiful", sonra "very" silinsin. Silinen kelimeler sırayla yığıta konur. Geri alma yapıldığında önce en son silinen "very" geri gelir ("The weather is very"), ikinci geri almada "beautiful" gelir. Daha eski değişikliklere dönmek için yığıtın altına doğru inilir.

- **Parantez denetimi örnekleri (ekrandan, 00:15:00).** Tahtada beş ifade yazıldı:
  - 1: `(a+b(` hata; iki açma parantezi push edilir, ifade bitince yığıt dolu kalır. <!-- BELİRSİZ: Karede ifadenin başında bir işaret daha görünüyor (`-(a+b(` gibi); ilk karakter tam okunamadı. -->
  - 2: `)a+b(` hata; ilk karakter kapama parantezi, boş yığıttan pop yapılamaz, doğrudan hata.
  - 3: `a*(b+c(` hata; iki push, bir pop; sonda yığıtta bir `(` kalır.
  - 4: `a)*(b+c(` hata.
  - 5: `((a+b)*c)` doğru; iki push, iki pop; sonda yığıt boş.
  - Hoca, C'de parantez unutulduğunda derleyicinin "missing parenthesis" türü bir hata verdiğini hatırlattı. Gerçek dillerde birden fazla parantez tipi vardır; aynı yığıt yaklaşımı onlara da genişletilebilir. Yığıt bu iş için zorunlu değildir ama çok uygun bir örnektir.

- **Yığıt kodu (ekrandan, 00:30:00 ve 00:40:00; push gövdesi altyazıdan).** Tahtada yazılan fonksiyonlar:

  ```c
  #define MAX 10

  typedef struct {
      int item[MAX];
      int top;
  } STACK;

  void initStack(STACK *s) {
      s->top = 0;
  }

  int isEmpty(STACK *s) {
      if (s->top == 0)
          return 1;
      else
          return 0;
  }

  int isFull(STACK *s) {
      if (s->top == MAX)
          return 1;
      else
          return 0;
  }

  int push(int x, STACK *s) {
      if (isFull(s))
          return 0;
      else {
          s->item[s->top++] = x;   /* önce yerleştir, sonra artır */
          return 1;
      }
  }

  int pop(STACK *s, int *x) {
      if (isEmpty(s))
          return 0;
      else {
          --s->top;
          *x = s->item[s->top];    /* kısaca: *x = s->item[--s->top]; */
          return 1;
      }
  }

  int peek(STACK *s, int *x) {     /* top olarak da adlandırılır */
      int adr;
      if (isEmpty(s))
          return 0;
      else {
          adr = s->top - 1;
          *x = s->item[adr];
          return 1;
      }
  }
  ```

  - Yığıtın adresi fonksiyonlara işaretçi ile gönderilir; böylece yalnız adres kopyalanır.
  - Yapıda yığıtın o anki tepesini tutmak için bir göstergeye (`top`) ihtiyaç vardır; bu, Assembly'deki yığıt işaretçisinin (stack pointer) karşılığıdır.
  - `peek` ilk yazıldığında gövdede `top` azaltılmıştı; bu yığıtın tepesini kaybettirir. Çözüm ya `top`'u yeniden artırmak ya da `adr` gibi geçici bir değişken kullanmaktır; tahtadaki son sürüm geçici değişkenlidir.
  - Ders sonrası not: Kod tahtada parça parça yazıldı; ajan bu fonksiyonları kısa bir `main` ile `gcc -Wall` altında derleyip çalıştırdı (10 push başarılı, 11. push 0 döndü; peek tepeyi değiştirmedi).

- **Infix, prefix, postfix (ekrandan, 00:55:00).** `A+B*C` ifadesinde önce `B*C` yapılır. Prefix'te önce çarpma operatörü yazılır (`*BC`), sonra toplanacak `A` ve toplama işareti öne gelir: `+A*BC`. Postfix'te operatörler sona gelir: `ABC*+`. `A+B*C+D` için önce `B*C`, sonra `A` ile toplama, sonra `D` ile toplama yapılır (eşit öncelik soldan sağa): prefix `++A*BCD`, postfix `ABC*+D+`.

- **Infix'ten postfix'e dönüşüm örneği (ekrandan, 01:00:00 ve 01:15:00).** İfade `a+b*c-d/e*f`. İşlem sırası: (1) `b*c`, (2) sonucun `a` ile toplanması, (3) `d/e`, (4) sonucun `f` ile çarpılması, (5) iki tarafın birbirinden çıkarılması. Yığıtla adımlar:

  ```text
  Okunan  Yığıt (alt→üst)  Çıktı
  a       -                a
  +       +                a
  b       +                ab
  *       + *              ab        (* > + → push)
  c       + *              abc
  -       -                abc*+     (* pop, + pop: eşit öncelik de pop edilir; sonra - push)
  d       -                abc*+d
  /       - /              abc*+d    (/ > - → push)
  e       - /              abc*+de
  *       - *              abc*+de/  (/ ile * eşit → / pop; sonra * push)
  f       - *              abc*+de/f
  son     -                abc*+de/f*-
  ```

  Sonuç: `abc*+de/f*-` (ajan python ile doğruladı).

- **Postfix değerlendirme örneği (ekrandan, 01:10:00).** $a=7, b=2, c=4, d=6, e=3, f=5$ için ifade `724*+63/5*-` olur.

  ```text
  Okunan  İşlem                 Yığıt (alt→üst)
  7,2,4   push                  7 2 4
  *       2*4 = 8  (iş 1)       7 8
  +       7+8 = 15 (iş 2)       15
  6,3     push                  15 6 3
  /       6/3 = 2  (iş 3)       15 2
  5       push                  15 2 5
  *       2*5 = 10 (iş 4)       15 10
  -       15-10 = 5 (iş 5)      5
  ```

  Sonuç 5'tir; doğrudan hesap $7 + 2\cdot 4 - (6/3)\cdot 5 = 5$ ile aynıdır (ajan python ile doğruladı).

- **Eksik kalan durum.** Bu derste yapılan dönüşüm parantez içermeyen ifadeler içindir. Açma ve kapama parantezlerinin algoritmada nasıl ele alınacağı konuşulmadı; hoca bunu öğrencilerin düşünmesine bıraktı. Ayrıca derleyicinin dönüşüm ve değerlendirmeyi iki ayrı aşamada değil tek bir işlemde yaptığını gösteren örneğin sonraki derste çözüleceği söylendi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
