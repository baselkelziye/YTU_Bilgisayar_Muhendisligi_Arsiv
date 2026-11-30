# Ders 7 Çalışma Özeti

## Genel Konular

- Uygulama oturumunun yapısı
  - Bu kayıt bir uygulama (problem çözümü) oturumudur. Üç problem Dev-C++ üzerinde C dilinde adım adım yazıldı, bazıları farklı sürümlerle tekrar çözüldü ve sürümler karşılaştırıldı.
  - Sorular PowerPoint slaytından okundu, kod `.c` uzantılı bir dosyada yazıldı (ekrandan, 00:20:00 ve 00:40:00).
- Soru 1: Kullanıcıdan alınan bir sayıyı tersine çevirmek
  - Sayının basamak sayısı önceden bilinmez; 3 basamaklı da 4 basamaklı da olabilir.
  - Matematiksel çözüm: her adımda son basamak `sayi % 10` ile alınır, ters sayı `ters_sayi = ters_sayi * 10 + sayi % 10` ile büyütülür, sayı `sayi /= 10` ile kısaltılır (ekrandan, 00:25:00).
  - `ters_sayi` başlangıçta 0 yapılmalıdır.
  - Döngü koşulu `sayi > 0` iken negatif sayılarda sonuç 0 çıktı; koşul `sayi != 0` yapılınca negatif sayılar da çalıştı: 123 için 321, -123 için -321 (ekrandan, 00:30:00).
  - Dizili çözüm: önce rakamlar `rakamlar[]` dizisine sırayla yazılır (123 için 3, 2, 1), sonra bir `for` döngüsüyle aynı formül uygulanarak ters sayı kurulur (ekrandan, 00:35:00).
  - Dizinin boyutu `#define MAX 50` ile makro olarak verildi; boyutu değiştirmek gerekirse tek yerden değiştirilir.
- Soru 2: Derecesi kullanıcıdan alınan tek değişkenli bir polinomun değerini hesaplamak
  - Kullanıcıdan derece `N`, değişken değeri `x` ve her terimin katsayısı alınır; N. dereceden bir polinomun N + 1 terimi, dolayısıyla N + 1 katsayısı vardır.
  - Döngü `for(i=0; i<=N; i++)` biçimindedir; `i` 0'dan başladığı için `<= N` yazılır.
  - Hesap için `tmp` adlı bir geçici değişken x'in kuvvetlerini tutar: `toplam += katsayi * tmp; tmp *= x;` ve başlangıçta `tmp = 1`, `toplam = 0` olmalıdır (ekrandan, 00:50:00 ve 00:55:00).
  - Örnek: $3x^2 + 2x + 1$, $x = 3$ için sonuç 34 (ekrandan, 00:45:00); slayttaki örnek $3x^2 + 2x + 4$, $x = 4$ için sonuç 60 (ekrandan, 00:40:00).
  - Katsayılar bir diziye alınarak da çözüldü.
  - `do-while` ile program, kullanıcı "E" ya da "e" girdiği sürece yeni bir polinom için tekrar çalıştırıldı.
- Soru 3: Diziyi bir X değerine göre ikiye ayırmak
  - X'ten küçük elemanlar dizinin başına, büyükler sonuna yerleştirilir; iki grup kendi içinde sıralı olmak zorunda değildir (ekrandan, 01:00:00).
  - İki indeksle çalışılır: `bas = 0`, `son = n - 1`. `while(bas < son)` döngüsünde `dizi[bas] > x` ise baştaki eleman sondakiyle yer değiştirir ve `son--` yapılır, değilse `bas++` yapılır (ekrandan, 01:10:00 ve 01:15:00).
  - Yer değiştirmede baştaki eleman kaybolmasın diye `yedek` adlı geçici değişken kullanılır.
  - Örnek: 8 3 4 9 7 dizisi ve X = 5 için sonuç 4 3 9 7 8.

## Hocanın Özellikle Vurguladığı Kısımlar

- Kodu doğrulayarak ilerlemek
  - Döngü içinde ara değerleri `printf` ile yazdırmak ya da analiz tablosu tutmak (her adımda değişkenlerin değeri), kodun nerede doğru nerede yanlış çalıştığını görmeyi kolaylaştırır.
  - Kod yalnız tek bir girdiyle (örneğin 123) denenmemeli; negatif sayılar gibi farklı koşullar da denenmelidir, çünkü kod her koşulda çalışmayabilir.
- Başlangıç değeri vermek
  - `toplam`, `ters_sayi` ve `tmp` gibi değişkenlere başlangıç değeri verilmezse sonuç yanlış çıkar; derste de `tmp = 1` unutulduğu için ilk çalıştırma hatalı oldu.
- Kullanılmaması istenen komutlar
  - Bu derste `goto` ve `continue` kullanılmaması istendi; `break` yalnızca `switch-case` içinde kullanılabilir.
- Dosya uzantısı
  - Dev-C++'ta dosya `.c` uzantılı açılmalı, `.cpp` kullanılmamalı.
- `do-while` ile `while` farkı
  - `do-while` gövdeyi koşula bakmadan en az bir kez çalıştırır; `while` ise koşul baştan yanlışsa gövdeye hiç girmez.

## Kısa Tekrar Notları

- Sayı ters çevirme: `ters = ters * 10 + sayi % 10; sayi /= 10;` döngüsü, koşul `sayi != 0` olursa negatiflerde de çalışır.
- Tam sayı bölmesinde ondalık kısım atılır: `1 / 10` sonucu 0'dır ve döngü bu yüzden biter.
- Polinom değeri: `tmp = 1` ile başla, her terimde `toplam += katsayi * tmp; tmp *= x;`.
- N. dereceden polinomun N + 1 katsayısı vardır; `i` 0'dan başlıyorsa koşul `i <= N`.
- Dizi boyutunu `#define MAX 50` gibi bir makroyla vermek değişikliği kolaylaştırır.
- `do-while` en az bir kez çalışır; "devam etmek istiyor musunuz" tarzı menüler için uygundur.
- X'e göre ayırma: iki uçtan indeks, baştaki büyükse sondakiyle değiştir ve `son--`, değilse `bas++`.
- Yer değiştirme için geçici değişken (`yedek`) gerekir.

## Detaylı Açıklamalar

- **Soru 1, matematiksel çözüm (ekrandan, 00:25:00 ve 00:30:00).** Ekranda yazılan kod şöyledir:

  ```c
  #include<stdio.h>
  //sayi:123  tersi:321
  int main(){
      int sayi, ters_sayi=0;
      printf("Lutfen tersini elde etmek istediginiz sayiyi giriniz\n");
      scanf("%d",&sayi);
      while(sayi!=0)
      {
          ters_sayi=ters_sayi*10+sayi%10;
          sayi/=10;
      }
      printf("Tersi->%d\n",ters_sayi);
      return 0;
  }
  ```

  123 için izleme: 123 % 10 = 3, ters = 0·10 + 3 = 3, sayı 12 olur; 12 % 10 = 2, ters = 3·10 + 2 = 32, sayı 1 olur; 1 % 10 = 1, ters = 32·10 + 1 = 321, sayı 0 olur ve döngü biter. Kod `gcc -Wall` ile derlendi; 123 için 321, -123 için -321 verdi. Negatif sayıda C'de `%` ve `/` sıfıra doğru yuvarladığı için `-123 % 10 = -3`, `-123 / 10 = -12` olur; bu yüzden `sayi != 0` koşuluyla sonuç doğrudan -321 çıkar.

- **Soru 1, dizili çözüm (ekrandan, 00:35:00).** Rakamlar önce diziye toplanır, sonra ikinci bir döngüyle ters sayı kurulur:

  ```c
  #include<stdio.h>
  #define MAX 50
  //sayi:123  tersi:321
  int main(){
      int sayi, ters_sayi=0, rakamlar[MAX],i=0,j,kalan;
      printf("Lutfen tersini elde etmek istediginiz sayiyi giriniz\n");
      scanf("%d",&sayi);
      while(sayi!=0)
      {
          kalan=sayi%10;
          rakamlar[i]=kalan;
          i++;
          sayi/=10;
      }
      for(j=0;j<i;j++){
          ters_sayi=ters_sayi*10+rakamlar[j];
      }
      printf("Tersi->%d\n",ters_sayi);
      return 0;
  }
  ```

  123 için dizi 3, 2, 1 olur ve `i` 3'te kalır; `for` döngüsü 3, 32, 321 değerlerini üretir. Kod derlendi ve 123 için 321 verdi. Bir öğrencinin önerisiyle, ters sayıyı hesaplamak yerine dizinin elemanlarını sırayla yan yana yazdırmanın da aynı görüntüyü verdiği denendi. <!-- BELİRSİZ: bu yazdırma sürümünün tam kodu karelerde görünmüyor. -->

- **Soru 2, polinom değeri (ekrandan, 00:50:00 ve 00:55:00).** Ekrandaki ilk sürüm:

  ```c
  #include<stdio.h>
  //3x^2+2x+1 x=3 ise sonuc=34  N DENKLEMIN DERECESI
  int main(){
  int N,x,katsayi,toplam=0,i,tmp;
  printf("N degeri ?");
  scanf("%d",&N);
  printf("X degeri ?");
  scanf("%d",&x);
  tmp=1;
  for(i=0;i<=N;i++)
  {
  printf("%d dereceli terimin katsayisi ?",i);
  scanf("%d",&katsayi);
  toplam+=katsayi*tmp;
  tmp *=x;
  }
  printf("Sonuc=%d",toplam);
  return 0;
  }
  ```

  Katsayılar küçük dereceden başlayarak girilir: önce sabit terim, sonra x'in, sonra $x^2$'nin katsayısı. N = 2, x = 3 ve katsayılar 1, 2, 3 için $1 + 2 \cdot 3 + 3 \cdot 9 = 34$ bulunur. Kod derlendi ve 34 verdi; slayttaki $3x^2 + 2x + 4$, $x = 4$ örneği için de 60 verdi.

  - Ders sonrası not: Dizili sürümde ekranda `scanf("%d",&katsayilar[MAX]);` ve `toplam+=katsayilar[MAX]*tmp;` yazılıydı (ekrandan, 00:55:00). `MAX` boyutlu bir dizinin son geçerli indeksi `MAX - 1`'dir; `katsayilar[MAX]` dizi sınırının dışına yazar ve tanımsız davranıştır. Doğrusu `katsayilar[i]` kullanmaktır.

- **Soru 2, do-while ile tekrar.** Program bir hesap makinesi gibi düşünüldü: kullanıcı istediği sürece yeni bir polinom girip sonucu görsün. Önce sonsuz bir `while` döngüsü önerildi; en az bir kez çalışması istendiği için `do-while` seçildi. `char` türünde `devam` değişkeni tanımlandı, döngü sonunda kullanıcıya "Tekrar denemek için E ya da e'ye basın" gibi bir mesaj yazdırıldı ve `while` koşulunda büyük ya da küçük E kontrol edildi. <!-- BELİRSİZ: do-while sürümünün tam kodu karelerde görünmüyor; aşağıdaki biçim anlatıma göre ajan tarafından kuruldu, katsayilar[i] düzeltmesiyle derlendi ve denendi. -->

  ```c
  #include<stdio.h>
  #define MAX 50
  int main(){
      int N,x,katsayilar[MAX],toplam,i,tmp;
      char devam;
      do{
          toplam=0;
          printf("N degeri ?");
          scanf("%d",&N);
          printf("X degeri ?");
          scanf("%d",&x);
          tmp=1;
          for(i=0;i<=N;i++){
              printf("%d dereceli terimin katsayisi ?",i);
              scanf("%d",&katsayilar[i]);
              toplam+=katsayilar[i]*tmp;
              tmp*=x;
          }
          printf("Sonuc=%d\n",toplam);
          printf("Tekrar denemek icin E ya da e basin\n");
          scanf(" %c",&devam);
      }while(devam=='E' || devam=='e');
      return 0;
  }
  ```

- **Soru 3, X'e göre ayırma (ekrandan, 01:05:00, 01:10:00 ve 01:15:00).** Ekrandaki koda dizi yazdırma döngüsü eklenmiş hâli:

  ```c
  #include<stdio.h>
  #define MAX 50
  // 8 3 4 9 7   x=5
  int main(){
  int dizi[MAX];
  int bas,son;
  int x,n,i,yedek;
  printf("Dizinin Eleman Sayisi :");
  scanf("%d",&n);
  for(i=0;i<n;i++){
  printf("Dizinin %d Elemani :",i);
  scanf("%d",&dizi[i]);
  }
  printf("X:");
  scanf("%d",&x);
  bas=0,son=n-1;
  while(bas<son){
      if(dizi[bas]>x)
      {
          yedek=dizi[bas];
          dizi[bas]=dizi[son];
          dizi[son]=yedek;
          son--;
      }else{
          bas++;
      }
  }
  for(i=0;i<n;i++){
  printf("%d ",dizi[i]);
  }
  return 0;
  }
  ```

  Son yazdırma döngüsü karelerde tam görünmüyor; burada eklenen hâli ajan tarafından derlendi ve 8 3 4 9 7, X = 5 için 4 3 9 7 8 verdi, bu derste ekranda görülen çıktıyla aynıdır. İzleme: 8 > 5 olduğu için 8 ile 7 yer değiştirir (7 3 4 9 8), `son` 3 olur; 7 > 5 olduğu için 7 ile 9 değişir (9 3 4 7 8), `son` 2 olur; 9 > 5 olduğu için 9 ile 4 değişir (4 3 9 7 8), `son` 1 olur; 4 > 5 değil, `bas` 1 olur ve `bas < son` sağlanmadığı için döngü biter.

  - Ders sonrası not: Derste bu işlem için "bubble sort" denildi. Yapılan iş komşu elemanları karşılaştıran kabarcık sıralaması değildir; diziyi bir eşik değerine göre iki uçtan ikiye ayıran bir bölümleme (partition) işlemidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
