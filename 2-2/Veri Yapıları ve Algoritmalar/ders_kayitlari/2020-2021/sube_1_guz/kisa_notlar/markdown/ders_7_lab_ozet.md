# Ders 7 Lab Çalışma Özeti: İkili Arama Ağacında Ortalama Arama Derinliğinin İncelenmesi

## Genel Konular

- İkili arama ağacında (binary search tree) arama derinliğinin deneysel incelenmesi
  - Uygulamanın amacı, ikili arama ağacının algoritmik karmaşıklığının ağaç boyutu $N$ büyüdükçe gerçekte nasıl değiştiğini ölçmek ve gözlemlemektir.
  - $N$ adet rastgele tamsayı üretilir ve bu değerler üretildikleri sırayla, herhangi bir dengeleme ya da optimizasyon yapılmadan ağaca eklenir (ekrandan, 00:05:00).
  - Aynı değer birden fazla üretilebilir; bu yüzden ağaçtaki düğüm sayısı $\le N$ olur (ekrandan, 00:05:00).
- Arama yolu uzunluğunun (path length) ölçülmesi
  - Üretilen değerlerin içinden rastgele bir eleman seçilir ve kökten başlayarak ağaçta aranır.
  - Arama yolu uzunluğu kökten başlayarak geçilen kenar sayısıdır; kökün yol uzunluğu 0 kabul edilir (ekrandan, 00:05:00).
- Arama süresinin ölçülmesi
  - Arama fonksiyonu çağrılmadan önce ve çağrıldıktan sonra `clock()` alınır, fark `CLOCKS_PER_SEC` ile bölünerek saniye cinsinden süre bulunur (ekrandan, 00:10:00).
- Deney düzeni
  - Deney $N = 100, 101, \dots, 10000$ değerlerinin her biri için yapılır; toplam 9900 farklı $N$ değeri vardır.
  - Her $N$ için deney 100 kez tekrarlanır. Her tekrarda eski ağaç silinir, boş ve yeni bir ağaçla, yeni rastgele sayılarla çalışılır.
  - Her $N$ için 100 tekrarın yol uzunluğu ve süre ortalamaları alınır; sonuçta 9900 elemanlı iki ortalama dizisi elde edilir.
- Logaritmik eğri uydurma
  - Ortalama yol uzunluğu ve ortalama süre dizilerine ayrı ayrı $y = a\ln x \pm b$ biçiminde logaritmik bir fonksiyon uydurulur; $a$ ve $b$ katsayıları hesaplanır.
  - Eğri uydurma için en küçük kareler toplamlarını ($\sum x$, $\sum y$, $\sum xy$, $\sum x^2$) hesaplayan örnek bir C kodu ekranda verildi (ekrandan, 00:10:00).
  - Ek olarak, her $N$ için 100 tekrarın tek tek değerleri ve uydurulan eğri aynı grafikte gösterilebilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Ağaç dizi ile değil, bağlı yapı (çift işaretçili düğüm) ile kurulmalı
  - Derste olduğu gibi, aranan değer küçükse sola, büyükse sağa dallanılarak arama yapılır. Dizi ile de yapılabilir, ama hoca işaretçili yapıyı tercih ettiğini söyledi.
- Her tekrarda yeni ağaç
  - 100 tekrar aynı ağaç üzerinde yapılmaz. Her tekrarda ağaç yok edilir, aynı $N$ için yeniden rastgele sayılar üretilip yeni ağaç kurulur ve yeni rastgele bir eleman aranır.
- Teorideki $\log n$ davranışını görmek
  - Derste ikili arama ağacında arama derinliğinin $\log n$ mertebesinde olduğu söylenmişti; bu deneyin grafiği bu davranışı, sabit bir katsayıyla ölçeklenmiş logaritmik bir eğri olarak gösterir. Eğri $N$ büyüdükçe yavaşlar, doygunluğa yaklaşıyormuş gibi görünür.
- Adım adım ilerlemek
  - Önce tek bir $N$ ve tek bir tekrar için kod doğrulanmalı, sonra 100 tekrara ve bütün $N$ aralığına genişletilmelidir.
- Grafik çiziminde seyreltme
  - 9900 noktanın hepsini çizmek ağır gelirse grafiğe yalnız 100, 200, 300, ... gibi 100'er adımlı $N$ değerleri konabilir.

## Kısa Tekrar Notları

- Rastgele sırayla eklenen $N$ elemanlı ikili arama ağacında ortalama arama yolu uzunluğu $\log N$ ile büyür.
- Yol uzunluğu = kökten hedefe kadar geçilen kenar sayısı; kökte 0.
- Süre ölçümü: `t = clock(); ara(); t = clock() - t; sure = (double)t / CLOCKS_PER_SEC;`
- $N = 100..10000$ (9900 değer), her $N$ için 100 tekrar, her tekrarda yeni ağaç; sonra ortalama.
- Ortalamalara $y = a\ln x + b$ biçiminde eğri uydurulur; $a$ ve $b$ en küçük kareler toplamlarından bulunur.
- Ekrandaki örnek eğri uydurma kodu aslında $\ln y$'yi $\ln x$'e karşı uydurur, yani $y = a\,x^{b}$ (kuvvet) modelini bulur; $y = a\ln x + b$ için $y$'nin logaritması alınmamalıdır (ders sonrası not, aşağıda).

## Detaylı Açıklamalar

- Deneyin kurgusu
  - Bir döngü $N = 100$'den $10000$'e kadar ilerler. Örneğin döngü $N = 5542$ adımındayken 5542 rastgele sayı üretilir, bunlarla ağaç kurulur ve ağaçtaki sayılardan rastgele biri aranır. Bu işlem her seferinde ağacı yok edip yeniden kurarak 100 kez yapılır; 100 yol uzunluğunun ve 100 sürenin ortalaması bu $N$ için kaydedilir. Sonra $N = 5543$'e geçilip aynı işlem tekrarlanır.
  - Böylece her $N$ için tek bir ortalama yol uzunluğu ve tek bir ortalama süre kalır. Tek tek tekrar değerleri de saklanırsa, grafik üzerinde her $N$ için 100 noktalık dağılım (dikey nokta sütunları) ve üzerinden geçen uydurulmuş eğri gösterilebilir. Ekrandaki örnek grafikte $N$ ekseni 100'den 10000'e gider, noktaların ortalamalarının üzerine kırmızı bir logaritmik eğri oturur (ekrandan, 00:05:00).
- Süre ölçümü için ekrandaki örnek kod (ekrandan, 00:10:00):

  ```c
  #include <time.h>
  int main(){
      clock_t t;
      t = clock();
      // ağaçta arama fonksiyonu
      t = clock() - t;
      double sure = ((double)t)/CLOCKS_PER_SEC; // saniye cinsinden süre
      printf("%f \n", sure);
      return 0;
  }
  ```

  - Tek bir arama çok kısa sürdüğü için ölçülen değer küçük bir ondalık sayıdır; her $N$ için 100 tekrarın ortalaması alınır.
  - Kod ekranda `#include <stdio.h>` olmadan verilmiştir; `printf` için bu başlık da eklenmelidir. Bu eklemeyle kod `gcc -Wall` ile uyarısız derlendi ve çalıştırıldı.
- Eğri uydurma için ekrandaki örnek kod (ekrandan, 00:10:00). Örnekte en fazla 20 eleman için tanımlama yapılmıştır ve değerler kullanıcıdan alınır:

  ```c
  #include<stdio.h>
  #include<math.h>

  int main(){
      int n,i;
      float sumx=0,sumy=0,sumxy=0,sumx2=0,x[20],y[20],logx[20],logy[20];
      float a,b;

      printf("\n Enter n:");
      scanf("%d",&n);

      printf("\n Enter x values:");
      for(i=0;i<=n-1;i++){
          scanf("%f",&x[i]);
      }

      printf("\n Enter y values:");
      for(i=0;i<=n-1;i++){
          scanf("%f",&y[i]);
      }

      for(i=0;i<=n-1;i++){
          logx[i]=log(x[i]);
          logy[i]=log(y[i]);
          sumx=sumx +logx[i];
          sumy=sumy +logy[i];
          sumxy=sumxy +logx[i]*logy[i];
          sumx2=sumx2 +logx[i]*logx[i];
      }

      b = (n*sumxy - sumx*sumy)/(n*sumx2 - sumx*sumx);
      a = exp((sumy - b*sumx)/n);

      printf("\nY = %4.3fln(x)-%4.3f\n",a,b);

      return 0;
  }
  ```

  - Kod `gcc -Wall ... -lm` ile uyarısız derlendi. $x = 1,2,3,4$ ve $y = 3,12,27,48$ (yani $y = 3x^2$) girildiğinde `Y = 3.000ln(x)-2.000` yazdı; bu, kodun $a = 3$, $b = 2$ kuvvet modelini bulduğunu gösterir.
  - **Ders sonrası not:** Hoca kodun $a\ln x - b$ biçiminde logaritmik bir eğri bulduğunu söyledi ve kodun çıktı satırı da böyle yazıyor. Oysa kod hem $x$'in hem $y$'nin logaritmasını alıp doğru uydurduğu için $\ln y = \ln a + b\ln x$, yani $y = a\,x^{b}$ modelini bulur. $y = a\ln x + b$ uydurmak için $y$'nin logaritması alınmaz:

    $$a = \frac{n\sum (\ln x_i)\,y_i - \sum \ln x_i \sum y_i}{n\sum (\ln x_i)^2 - \left(\sum \ln x_i\right)^2}, \qquad b = \frac{\sum y_i - a\sum \ln x_i}{n}$$

- Neden logaritmik eğri?
  - Rastgele sırayla eklenen anahtarlardan oluşan bir ikili arama ağacında aranan elemana ulaşmak için geçilen kenar sayısı ortalamada $N$ ile logaritmik büyür. Derste "logaritma $n$ mertebesi" olarak söylenen bu davranış, deneyde katsayılı bir $\ln N$ eğrisi olarak görülür. Grafiğin $N$ büyüdükçe yataylaşması bu logaritmik büyümenin sonucudur.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
