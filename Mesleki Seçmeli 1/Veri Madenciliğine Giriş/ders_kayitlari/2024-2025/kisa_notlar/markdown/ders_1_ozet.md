# Ders 1 Çalışma Özeti

## Genel Konular

- Veri azaltma (data reduction) akışının özeti
  - Veri madenciliğinde veriyi gereksiz bilgiden arındırıp yalnız hedefe götüren parametrelerle çalışmak hem modelin karmaşıklığını hem de çalışma süresini azaltır.
  - Tahtadaki şema (ekrandan, 00:10:00): Data Reduction üç kola ayrılır: Feature Reduction, Sample Reduction, Value Reduction. Feature Reduction, Feature Selection ve Feature Composition olarak ikiye ayrılır. Feature Selection'ın Supervised ve Unsupervised kolları vardır. Value Reduction altında Feature Discretization yer alır.
  - Önceki derslerde işlenenler: denetimli öz nitelik seçimi için sınıf ortalama ve varyanslarıyla kurulan test (mean and variance), denetimsiz taraf için entropi ile öz nitelik sıralama (feature ranking by using entropy), değer azaltma için ChiMerge ile ayrıklaştırma (ekrandan, 00:15:00).
  - Bu dersin konusu Feature Composition: öz nitelik sayısını mevcut uzayda değil, yeni tanımlanan bir koordinat uzayında azaltmak. Kullanılan yöntem Temel Bileşen Analizi (Principal Component Analysis, PCA).
- Gerekli istatistik: ortalama, standart sapma, varyans
  - Ortalama: $\bar{X} = \frac{\sum_{i=1}^{n} X_i}{n}$ (ekrandan, 00:20:00).
  - Örneklem standart sapması: $s = \sqrt{\frac{\sum_{i=1}^{n}(X_i-\bar{X})^2}{n-1}}$. Varyans bunun karekök alınmamış hâlidir ($s^2$).
  - Örnek: $[0, 8, 12, 20]$ ve $[8, 9, 11, 12]$ dizilerinin ikisinin de ortalaması 10'dur, ama standart sapmaları yaklaşık 8.33 ve 1.83'tür. Standart sapma, değişim aralığının genişliğini sayısal olarak verir.
- Kovaryans
  - İki değişkenin birlikte nasıl değiştiğini ölçer: $\mathrm{cov}(X,Y) = \frac{\sum_{i=1}^{n}(X_i-\bar{X})(Y_i-\bar{Y})}{n-1}$.
  - Pozitif kovaryans: biri artarken diğeri de artar. Negatif kovaryans: biri artarken diğeri azalır.
  - Bir değişkenin kendisiyle kovaryansı varyansıdır.
  - Örnek veri: 12 öğrencinin çalışma saati (Hours) ve sınav notu (Mark) (ekrandan, 00:30:00). Ortalamalar 13.92 saat ve 62.42 puan. Kovaryans pozitif çıkar: çok çalışan çoğunlukla yüksek not alır.
- Çok boyutlu veri seti, ortalama vektörü ve kovaryans matrisi
  - $n$ örnek ve $m$ öz nitelikten oluşan veri seti bir $n \times m$ matristir; $x_{i,j}$, $i$. örneğin $j$. öz niteliğidir (ekrandan, 00:35:00).
  - Her sütunun ortalaması alınarak ortalama vektörü (mean vector) $\bar{x} = [\bar{x}_1, \bar{x}_2, \dots, \bar{x}_m]$ elde edilir.
  - Kovaryans matrisi $m \times m$ boyutludur. Köşegende varyanslar ($s_1^2, \dots, s_m^2$), köşegen dışında $\mathrm{cov}(j,k)$ değerleri bulunur. $\mathrm{cov}(1,2)=\mathrm{cov}(2,1)$ olduğu için matris simetriktir (ekrandan, 00:45:00).
- Özdeğer ve özvektör
  - Kare bir $A$ matrisi için $A u = \lambda u$ sağlanıyorsa $u$ özvektör, $\lambda$ özdeğerdir.
  - Örnek: $A=\begin{bmatrix}2&3\\2&1\end{bmatrix}$, $u=\begin{bmatrix}3\\2\end{bmatrix}$ için $Au=\begin{bmatrix}12\\8\end{bmatrix}=4u$; özdeğer 4.
  - Hesap: $(A-\lambda I)u=0$, sıfır olmayan çözüm için $\det(A-\lambda I)=0$ (karakteristik denklem) (ekrandan, 01:10:00).
  - Örnek: $A=\begin{bmatrix}2&1\\1&2\end{bmatrix}$ için $(2-\lambda)^2-1=0$, $\lambda_1=3$, $\lambda_2=1$. Özvektörler (yalnız yön önemli): $u_1 \propto (1,1)$, $u_2 \propto (1,-1)$ (ekrandan, 01:15:00).
- PCA adımları
  - Adım 1: veriyi al (örnekte 10 örnek, 2 değişken).
  - Adım 2: her öz niteliğin ortalamasını çıkar, sıfır ortalamalı "Data Adjust" verisini elde et.
  - Adım 3: kovaryans matrisini hesapla ($2\times 2$, simetrik).
  - Adım 4: kovaryans matrisinin özdeğer ve özvektörlerini hesapla. Örnekte özdeğerler 0.0490833989 ve 1.28402771 (ekrandan, 01:30:00).
  - Adım 5: özvektörlerle veriyi yeni eksenlere izdüşür, büyük özdeğerli eksenleri tut.
  <!-- BELİRSİZ: 10 örneklik veri tablosu ve kovaryans matrisinin sayısal değerleri ekranda gösterildi (01:22 ve 01:26 civarı), ancak elde bu anlara ait kare yok; değerler nota alınmadı. -->
- Özdeğer oranı ve boyut seçimi
  - Büyük özdeğerin toplam özdeğere oranı, o eksenin verinin dağılımını ne kadar taşıdığını gösterir: $\frac{1.28}{0.049+1.28} \approx 0.96$ (ekrandan, 01:50:00).
  - Dönüşüm: $\text{DataAdjust}_{10\times 2} \cdot [u_1\; u_2]_{2\times 2} = \text{DataTransformed}_{10\times 2}$ (ekrandan, 01:45:00). Birinci sütun $u_1$, ikinci sütun $u_2$ üzerine izdüşümlerdir. Yalnız $u_2$ sütunu tutularak veri bir boyuta indirgenir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Varyans ve kovaryansta payda $n-1$'dir
  - Uygulamada popülasyonun tamamıyla değil bir örneklemle çalışıldığı için $n$'e değil $n-1$'e bölünür.
- Özvektörde yalnız yön önemlidir
  - $u_1$ için $x_1=y_1$ bulunması yeterlidir; vektörün uzunluğu (magnitude) hesaplanmaz. PCA'de bu vektörler yeni koordinat eksenlerini tanımlar.
- Hangi ekseni tutmalı?
  - Örneklerin izdüşümlerinin daha geniş bir aralığa yayıldığı eksen (büyük özdeğerli eksen) veriyi daha ayrıntılı gösterir. Örnekte $u_2$ ekseni üzerindeki yayılım geniş, $u_1$ üzerindeki dar. Bu yüzden $u_1$ atılır, veri %96 oranında korunarak 2 boyuttan 1 boyuta iner.
- Eşik ile bileşen sayısı seçimi
  - Özdeğerler büyükten küçüğe sıralanır. En büyük özdeğerin toplama oranı istenen eşiğin (ör. %90) altındaysa bir sonraki bileşen eklenir ve kümülatif oran yeniden hesaplanır. Eşik aşıldığında yeterli bileşen sayısı bulunmuştur.
- PCA görselleştirmeyi de kolaylaştırır
  - 5 boyutlu veri 2 boyuta indirildiğinde görsel olarak incelenebilir hâle gelir.

## Kısa Tekrar Notları

- Data Reduction: Feature Reduction (Selection, Composition), Sample Reduction, Value Reduction (Discretization).
- PCA bir Feature Composition (yeni öz nitelik uzayı kurma) yöntemidir.
- Örneklem varyansı: $s^2 = \frac{\sum (X_i-\bar{X})^2}{n-1}$; standart sapma $s=\sqrt{s^2}$.
- Kovaryans: $\frac{\sum (X_i-\bar{X})(Y_i-\bar{Y})}{n-1}$; işareti birlikte değişimin yönünü verir.
- $m$ öz nitelikli veride kovaryans matrisi $m\times m$, simetrik, köşegeni varyanslar.
- $Au=\lambda u$; $\det(A-\lambda I)=0$ ile $\lambda$, sonra $(A-\lambda I)u=0$ ile $u$ bulunur.
- $\begin{bmatrix}2&1\\1&2\end{bmatrix}$: $\lambda=3 \to (1,1)$, $\lambda=1 \to (1,-1)$.
- PCA: ortalamayı çıkar, kovaryans matrisi, özdeğer/özvektör, sırala, ilk $k$ özvektörle izdüşür.
- Korunan bilgi oranı: seçilen özdeğerlerin toplamı / tüm özdeğerlerin toplamı.
- $150\times 5$ veri, ilk iki bileşen %90 eşiğini geçerse $150\times 2$'ye indirgenir.

## Detaylı Açıklamalar

- Veri azaltma ve PCA'nin yeri
  - Önceki derslerde öz nitelik seçimi (feature selection) işlendi: denetimli tarafta her sınıfın ortalama ve varyansıyla bir test denklemi kurulup eşiğin altında kalan öz nitelikler silindi; denetimsiz tarafta sınıf etiketi olmadan entropiyle öz nitelikler sıralandı. Değer azaltma tarafında ise ChiMerge ile sürekli değerler aralıklara dönüştürüldü.
  - Bu derste öz nitelik sayısı yine azaltılıyor, ama var olan öz niteliklerden bazılarını seçerek değil, veriyi yeni bir koordinat sistemine taşıyıp o sistemin bazı eksenlerini atarak. Buna öz nitelik birleştirme (feature composition) denir ve PCA bu işin temel yöntemidir.
  - Ders, PCA üzerine yazılmış eski ama açık bir İngilizce öğretici doküman üzerinden ilerledi. Doküman PCA'ya geçmeden önce istatistik (standart sapma, varyans, kovaryans) ve matris cebiri (özdeğer, özvektör) temellerini hatırlatıyor.
- Standart sapma örneği
  - $[0,8,12,20]$ dizisi için sapmalar $-10,-2,2,10$, kareleri $100,4,4,100$, toplam 208. $208/3 \approx 69.33$, karekökü $\approx 8.33$.
  - $[8,9,11,12]$ için sapmalar $-2,-1,1,2$, kareleri toplamı 10. $10/3 \approx 3.33$, karekökü $\approx 1.83$.
  - İki dizinin ortalaması aynı olduğu hâlde standart sapma birincinin çok daha geniş yayıldığını gösterir.
- Kovaryans örneği (çalışma saati ve not)
  - Tablo (ekrandan, 00:30:00): Hours = 9, 15, 25, 14, 10, 18, 0, 16, 5, 19, 16, 20; Mark = 39, 56, 93, 61, 50, 75, 32, 85, 42, 70, 66, 80. Toplamlar 167 ve 749, ortalamalar 13.92 ve 62.42.
  - Birinci öğrenci ortalamadan az çalışmış (9 saat) ve ortalamadan düşük not almış (39); iki fark da negatif, çarpımları pozitif: $(-4.92)(-23.42)=115.23$ (ekrandan, 00:30:00). İkinci öğrenci 15 saat çalışıp 56 almış, kurala uymayan bir istisnadır. Üçüncü öğrenci 25 saat çalışıp 93 almış, kurala uyuyor.
  - Çarpımların toplamı $n-1=11$'e bölünerek kovaryans bulunur; sonuç pozitiftir, yani iki değişken aynı yönde değişir.
  - Ders sonrası not: Derste kovaryans 104 olarak söylendi. Ekrandaki tablo değerleriyle python'da hesaplanan çarpımlar toplamı yaklaşık 1352.42, kovaryans ise $1352.42/11 \approx 122.95$ çıkıyor. 104 değeri büyük olasılıkla kullanılan dokümandaki bir hesap hatasıdır. Kovaryansın pozitif olduğu yorumu değişmez.
- Kovaryans matrisi
  - Üç değişkenli ($x,y,z$) bir veri için kovaryans matrisi $3\times 3$'tür: köşegende $\mathrm{cov}(x,x), \mathrm{cov}(y,y), \mathrm{cov}(z,z)$ yani varyanslar, köşegen dışında çiftler arası kovaryanslar bulunur.
  - Genel $m$ boyutlu veride $\mathrm{cov}(1,2) = \frac{\sum_{i=1}^{n}(x_{i,1}-\bar{x}_1)(x_{i,2}-\bar{x}_2)}{n-1}$ (ekrandan, 00:45:00).
- Özvektörlerin bulunuşu
  - $A=\begin{bmatrix}2&1\\1&2\end{bmatrix}$, $\lambda_1=3$ için: $2x_1+y_1=3x_1$ ve $x_1+2y_1=3y_1$, ikisinden de $x_1=y_1$. Yön vektörü $(1,1)$.
  - $\lambda_2=1$ için: $2x_2+y_2=x_2$, yani $x_2=-y_2$. Yön vektörü $(1,-1)$.
  - Python ile doğrulandı: özdeğerler 3 ve 1, birim özvektörler $(0.707, 0.707)$ ve $(-0.707, 0.707)$ (işaret keyfîdir).
- PCA örneğinin yorumu
  - Ortalama çıkarıldıktan sonra veri orijin etrafında, sağ yukarı uzanan bir şerit hâlinde dağılır (ekrandan, 01:25:00).
  - Özdeğerler $\lambda_1 \approx 0.049$, $\lambda_2 \approx 1.284$. Hocanın okuduğu özvektörler: $u_1 \approx (-0.735, 0.678)$, $u_2 \approx (0.678, 0.735)$. Grafikte iki özvektör birbirine dik iki kesikli doğru olarak çizilmiştir; $u_2$ verinin uzandığı doğrultudadır (ekrandan, 01:40:00).
  - Her nokta yeni eksenlere izdüşürüldüğünde $u_2$ üzerindeki izdüşümler geniş bir aralığa, $u_1$ üzerindekiler dar bir aralığa yayılır. Bu, $\lambda_2/(\lambda_1+\lambda_2)\approx 0.96$ oranıyla uyumludur (python: 0.963).
  - Bu yüzden $u_1$ ekseni atılır; veri tek boyuta indirilirken bilginin yaklaşık %96'sı korunur.
- Genel durum: 5 boyutlu veri
  - $150\times 5$ bir veri için ortalama çıkarılır, $5\times 5$ kovaryans matrisi hesaplanır, 5 özdeğer ve 5 özvektör bulunur ve özdeğerler büyükten küçüğe sıralanır.
  - En büyük özdeğerin toplam içindeki payı eşiğin (ör. %90) altındaysa ikinci bileşen eklenir. İlk iki bileşenin payı eşiği geçerse (ör. %92) veri yalnız $u_1$ ve $u_2$ üzerine izdüşürülür ve $150\times 2$ boyutuna indirgenir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
