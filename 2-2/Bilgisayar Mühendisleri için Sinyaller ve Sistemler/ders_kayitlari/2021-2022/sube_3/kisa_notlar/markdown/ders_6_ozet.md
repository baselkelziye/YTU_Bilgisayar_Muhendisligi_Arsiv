# Ders 6 Çalışma Özeti

## Genel Konular

- Sürekli zamanlı konvolüsyonun tekrarı
  - Bir DZD sistemin çıkışı, giriş ile dürtü yanıtının konvolüsyonudur: $y(t)=x(t)*h(t)=\int_{-\infty}^{\infty}x(\tau)\,h(t-\tau)\,d\tau$.
  - Değişme özelliği nedeniyle aynı sonuç $\int_{-\infty}^{\infty}h(\tau)\,x(t-\tau)\,d\tau$ ile de bulunur; integral içindeki ilk sinyal sabit kalır, ikincisi "gezici" sinyaldir (ekrandan, 00:15:00).
  - Grafiksel çözüm adımları: (1) iki sinyali $\tau$'nun fonksiyonu olarak yaz, (2) birini aynala, (3) $t$ kadar kaydır, (4) örtüşme bölgelerini bul, (5) her bölgede çarpımı oluşturup integral al.
- Kaydırılmış sinyalin kenarlarını adlandırma
  - $h(t)$ sıfırdan başlıyorsa $h(t-\tau)$'nun sağ kenarı $t$, sol kenarı $t-$(genişlik) olur.
  - $h(t)$ $[1,2]$ aralığındaysa aynalanmış hali $[-2,-1]$'e düşer, kaydırılmış hâlin kenarları $t-2$ ve $t-1$ olur.
- Bölge analizi ve beş bölge kuralı
  - Belirli bir anda başlayıp belirli bir anda biten iki sinyalin konvolüsyonunda genelde beş bölge vardır: iki örtüşmeyen, iki kısmi örtüşen ve bir tam örtüşen bölge.
  - Örtüşme olmayan bölgelerde integrand sıfır olduğu için çıkış sıfırdır; integral sınırlarının önemi kalmaz.
- Sürekli zaman örneği: dikdörtgen ile dikdörtgen (ekrandan, 00:30:00)
  - $x(t)=2$, $0\le t\le2$; $h(t)=3$, $0\le t\le1$.
  - Sonuç: $y=0$ ($t<0$), $6t$ ($0\le t\le1$), $6$ ($1\le t\le2$), $-6t+18$ ($2\le t\le3$), $0$ ($t>3$).
- Ayrık zamanlı konvolüsyon (konvolüsyon toplamı)
  - $y[n]=\sum_{i=-\infty}^{\infty}x[i]\,h[n-i]=\sum_{i=-\infty}^{\infty}h[i]\,x[n-i]$.
  - Sürekli zamandaki "konvolüsyon integrali"nin karşılığıdır; alan hesabı yerine karşılıklı çarpımların toplamı alınır.
  - Kısa olan sinyalin aynalanıp gezdirilmesi pratik olarak daha kolaydır.
- Ayrık zaman örneği (ekrandan, 00:45:00)
  - $h[i]=3$ ($i=0,\dots,4$), $x[0]=2,\ x[1]=2,\ x[2]=1$; $x$ aynalandı.
  - Sonuç: $y[0..6]=6,\,12,\,15,\,15,\,15,\,9,\,3$; $n<0$ için $y[n]=0$.
  - Aynı değer analitik olarak da bulundu: $y[0]=\sum_i h[i]x[-i]$ açılınca yalnız $h[0]x[0]=6$ terimi kalır.
- Dürtü ile konvolüsyonun özellikleri
  - $\delta[n]*\delta[n-4]=\delta[n-4]$: iki dürtünün konvolüsyonu yine tek bir dürtüdür (ekrandan, 01:00:00).
  - $x[n]*\delta[n]=x[n]$: dürtü yanıtı $\delta[n]$ olan sistem ($y[n]=x[n]$) girişi aynen çıkışa verir.
  - $x[n]*\delta[n-n_0]=x[n-n_0]$: kaydırılmış dürtü ile konvolüsyon sinyali $n_0$ kadar öteler.
  - $\delta[n-2]*\delta[n-4]=\delta[n-6]$: kaymalar toplanır.
- İki boyutlu konvolüsyon ve CNN
  - Görüntü gibi iki eksenli sinyallerde $3\times3$ bir çekirdek görüntü üzerinde soldan sağa, sonra bir satır aşağı kaydırılarak karşılıklı çarpımlar toplanır (ekrandan, 01:20:00).
  - Derin öğrenmedeki konvolüsyonel sinir ağları (CNN) art arda konvolüsyon katmanlarından oluşur; el yazısı rakam sınıflandırma örneği verildi.
- Sürekli zaman örneği: dikdörtgen ile üçgen (ekrandan, 01:30:00)
  - $x(t)=2$, $-1\le t\le1$; $h(t)=-2t+2$, $0\le t\le1$.
  - Bölgeler: $t<-1$ örtüşme yok; $-1\le t\le0$ kısmi; $0\le t\le1$ tam; $1\le t\le2$ kısmi; $t>2$ örtüşme yok.
  - $-1\le t\le0$ için $y(t)=4\int_{-1}^{t}(1-t+\tau)\,d\tau=2(1-t^2)$; $0\le t\le1$ için $y(t)=2$.
- Ayrık zaman örneği: analitik ve grafiksel yöntem (ekrandan, 01:55:00)
  - $x[n]=\delta[n]+\delta[n-1]+\delta[n-2]+\delta[n-3]$, $h[n]=\delta[n]+\delta[n-1]+\delta[n-2]$.
  - Analitik: $y[n]=x[n]+x[n-1]+x[n-2]$; dürtüler gruplanınca $y[0..5]=1,2,3,3,2,1$.
  - Grafiksel: $h[-i]$ kaydırılarak $y[0]=1$, $y[1]=2$, $y[2]=3$ bulundu (ekrandan, 02:00:00).
- Diferansiyel denklemlerle sistem modelleme (6. hafta slaytları)
  - İki bilgisayar arasındaki uzun kablo, direnç ve kapasite içerir (bükümlü çift için tipik değerler $100\ \Omega/\text{km}$, $50\ \text{nF/km}$) ve bir RC devresiyle modellenir (ekrandan, 02:05:00).
  - Kaynak gerilimi, direnç ile kondansatör gerilimlerinin toplamıdır; bu bağıntı bir diferansiyel denklem verir.
  - Kare dalga giriş, basamak bileşenlerinin toplamı olarak yazılır; doğrusallık (süperpozisyon) sayesinde çıkış, her basamağın üstel yanıtlarının toplamıdır. Sonuçta kare dalga karşı tarafta yumuşamış görünür (ekrandan, 02:10:00).
  - Otomobil süspansiyon sistemi gibi mekanik sistemler de (örnekte dördüncü dereceden) diferansiyel denklemlerle modellenir.
- Doğrusal sabit katsayılı diferansiyel denklemler ve sıfır giriş yanıtı
  - Denklemin derecesi en yüksek türevin derecesidir. Derste ele alınan denklemler doğrusal ve sabit katsayılıdır; homojen hâlde sağ taraf sıfırdır.
  - $\frac{d^k y}{dt^k}$ gösterimi $D^k y$ olarak da yazılır.
  - Karakteristik polinom: $Q(\lambda)=\lambda^n+a_{n-1}\lambda^{n-1}+\dots+a_1\lambda+a_0$; sıfır giriş çözümü $y_{zi}(t)=c_1e^{\lambda_1 t}+\dots+c_ne^{\lambda_n t}$; katsayılar başlangıç koşullarından bulunur (ekrandan, 02:15:00).
  - Katlı kök varsa terimler $c_{1}e^{\lambda t}+c_{2}te^{\lambda t}+\dots$ biçiminde $t$ çarpanıyla tekrar eder.
  - Örnek: $y''+3y'+2y=\frac{dx}{dt}$; $\lambda^2+3\lambda+2=0$, $\lambda_1=-1$, $\lambda_2=-2$.
- Kararlılık ve salınım
  - Kökleri gerçel ve negatif olan sistemlerde modlar ve sıfır giriş yanıtı salınımsız sıfıra söner (ekrandan, 02:20:00).
  - Bazı sistemler önce salınım yapıp sonra söner. Kararlı bir sistemde salınım sonsuza kadar sürmez.
  - Tacoma Köprüsü (1940) örneği: sınırlı bir rüzgar girişine karşı salınım giderek büyüdü ve köprü yıkıldı. Bu, rezonans ve sınırlı giriş-sınırlı çıkış (BIBO) kararlılığının yitirilmesiyle ilişkilendirildi.

## Hocanın Özellikle Vurguladığı Kısımlar

- Formüle uydurma
  - Önce iki sinyal $\tau$ (ya da $i$) cinsinden yazılmalı, sonra biri aynalanıp kaydırılmalıdır. Formüldeki ilk terim $t$'ye bağlı olmadığı için sabit kalır.
- Kısa olan sinyali gezdirmek
  - Değişme özelliği sayesinde hangisinin aynalanacağı seçilebilir; kısa olanı gezdirmek işi kolaylaştırır.
- Kaydırılmış sinyalin kenarları
  - Sınırları ($t$, $t-1$ gibi) doğru belirlemek, bölgeleri ve integral sınırlarını bulmanın anahtarıdır.
- Beş bölge
  - Sonlu süreli iki sinyalde iki örtüşmeyen, iki kısmi ve bir tam örtüşen bölge beklenir; örtüşmeyen bölgelerle uğraşmaya gerek yoktur.
- Alan ile integral
  - Basit şekillerde alan geometriyle (dikdörtgen, üçgen, yamuk) bulunabilir; ama integralle çözmeyi öğrenmek her fonksiyonda işe yarar.
  - Tam örtüşmede yalnız $h$'nin alanı değil, $x(\tau)h(t-\tau)$ çarpımının alanı hesaplanır.
- Dürtü özellikleri
  - $x*\delta=x$ ve $x*\delta[n-n_0]=x[n-n_0]$ "çok hayati" özellikler olarak vurgulandı; bunlar uzun grafiksel işlemleri kısaltır.
- Diferansiyel denklemler
  - Fiziksel sistemlerin çoğu diferansiyel denklemlerle modellenir; hoca bu bölümü sınav sorusu açısından değil, arka plan için dinlemeyi önerdi.

## Kısa Tekrar Notları

- $y(t)=\int x(\tau)h(t-\tau)d\tau$; $y[n]=\sum_i x[i]h[n-i]$.
- Adımlar: $\tau$'ya geç → aynala → kaydır → bölgeleri bul → çarp ve integral al (ya da topla).
- $h(t)$ $[0,1]$'de ise $h(t-\tau)$ $[t-1,t]$'de; $[1,2]$'de ise $[t-2,t-1]$'de olur.
- Dikdörtgen $2\cdot[0,2]$ ile $3\cdot[0,1]$: $0,\ 6t,\ 6,\ 18-6t,\ 0$.
- $[2,2,1]*[3,3,3,3,3]=[6,12,15,15,15,9,3]$.
- $[1,1,1,1]*[1,1,1]=[1,2,3,3,2,1]$.
- $\delta[n-a]*\delta[n-b]=\delta[n-a-b]$; $x[n]*\delta[n-n_0]=x[n-n_0]$.
- Dikdörtgen $2\cdot[-1,1]$ ile üçgen $h(t)=2-2t$ ($0\le t\le1$): $-1\le t\le0$ için $2(1-t^2)$, $0\le t\le1$ için $2$.
- Karakteristik denklem: $\frac{d^k}{dt^k}\to\lambda^k$; $y_{zi}=\sum c_ie^{\lambda_i t}$.
- Gerçel negatif kökler → salınımsız sönüm; kararlı sistemde salınım sürekli büyümez.

## Detaylı Açıklamalar

- Sürekli zamanda konvolüsyonun grafiksel çözümünde $x(\tau)$ sabit tutulur, $h(t-\tau)$ ise $t$ değiştikçe eksen üzerinde soldan sağa kayar. $h(-\tau)$ aslında $h(0-\tau)$'dur; bu yüzden sıfırdan başlayan bir $h$ aynalandığında sağ kenarı $t$ olarak adlandırılır. Bir öğrencinin sorusu üzerine hoca, $h$ sıfırdan başlamıyorsa kenarların buna göre değiştiğini gösterdi: $h(t)$ $1\le t\le2$ aralığında 1 değerindeyse $h(-\tau)$ $-2\le\tau\le-1$ aralığına düşer ve kaydırılmış hâlin kenarları $t-2$ ile $t-1$ olur. Gecikme ancak bu şekilde doğru gösterilir.
- İlk örnekte $x(t)=2$ ($0\le t\le2$), $h(t)=3$ ($0\le t\le1$) alındı (ekrandan, 00:30:00). $t<0$ iken $h(t-\tau)$ tamamen sıfırın solundadır, çarpım sıfırdır. $0\le t\le1$ iken çarpım $[0,t]$ aralığında $6$'dır, $y(t)=\int_0^t6\,d\tau=6t$. $1\le t\le2$ iken $h(t-\tau)$ tamamen $x$'in içindedir, genişlik 1 olduğundan $y=6$. $2\le t\le3$ iken örtüşme $[t-1,2]$'dir, $y=\int_{t-1}^{2}6\,d\tau=6(3-t)=-6t+18$; aynı sonuç dikdörtgen alanından (yükseklik $6$ × genişlik $2-(t-1)$) da çıkar. $t>3$ iken yine örtüşme yoktur.
- Ayrık zamanda aynı mantık toplamla uygulanır. Slayt örneğinde (ekrandan, 00:45:00) $h[i]=3$ ($0\le i\le4$) sabit tutuldu, kısa olan $x$ ($x[0]=2$, $x[1]=2$, $x[2]=1$) aynalandı. $n=0$'da yalnız $i=0$ noktası çakışır, $y[0]=2\cdot3=6$. Bir sağa kaydırınca iki eleman çakışır, $y[1]=2\cdot3+2\cdot3=12$. Bir daha kaydırınca üç eleman çakışır, $y[2]=6+6+3=15$. Tam çakışma $n=4$'e kadar sürer ($y[3]=y[4]=15$), sonra $y[5]=9$, $y[6]=3$ ve sonrası sıfırdır. Hoca $y[0]$'ı ayrıca toplamı açarak analitik olarak da gösterdi: $\dots+h[-1]x[1]+h[0]x[0]+h[1]x[-1]+\dots$ terimlerinden yalnız $h[0]x[0]=6$ sıfırdan farklıdır.
- Dürtü örneğinde $h[n]=\delta[n]$, $x[n]=\delta[n-4]$ alındı (ekrandan, 01:00:00). $h[n-i]$ kaydırıldığında yalnız $n=4$ için iki dürtü üst üste gelir; bu yüzden $y[n]=\delta[n-4]$ olur. Buradan iki genel kural çıkarıldı: dürtü yanıtı $\delta[n]$ olan sistem girişi değiştirmeden çıkışa verir ($x*\delta=x$); kaydırılmış dürtüyle konvolüsyon sinyali kaydırır ($x[n]*\delta[n-5]=x[n-5]$). Her sinyal dürtülerin toplamı olarak düşünülebildiği için her dürtünün 5 birim kayması tüm sinyalin 5 birim kaymasıdır.
- Üçgenli örnekte (ekrandan, 01:30:00) $h(t-\tau)=-2(t-\tau)+2=2(1-t+\tau)$ olup $[t-1,t]$ aralığında tanımlıdır, tepe değeri ($2$) sağ kenarda ($\tau=t$) bulunur. $-1\le t\le0$ için örtüşme $[-1,t]$'dir: $y(t)=\int_{-1}^{t}2\cdot2(1-t+\tau)\,d\tau=2(1-t^2)$. Bu alan bir yamuk olarak da hesaplanabilir. $0\le t\le1$ için üçgen tamamen $x$'in içindedir; çarpım tepe değeri $4$, tabanı $1$ olan bir üçgendir, $y=4\cdot1/2=2$. Bir öğrenci sonucu $1$ (yalnız $h$'nin alanı) sandığında hoca, konvolüsyonda $x(\tau)$ ile çarpımın alanının alınması gerektiğini vurguladı.
- Diferansiyel denklem bölümünde RC kablo modeliyle başlandı. Giriş kare dalgası $\pm5$ V'luk basamakların toplamı olarak yazıldı; her basamağa sistem üstel bir yanıt verir ve çıkış bu yanıtların toplamıdır (ekrandan, 02:10:00). Kablonun direnci ve kapasitesi büyükse karşı taraf bitleri yumuşamış, gecikmiş olarak görür; mühendis bu modele bakarak daha uygun bir kablo seçer ya da parametreleri değiştirir. Sıfır giriş yanıtı için $y=ce^{\lambda t}$ denenir, türev $\lambda^n e^{\lambda t}$ verdiğinden karakteristik polinomun kökleri bulunur (ekrandan, 02:15:00). $y''+3y'+2y=\frac{dx}{dt}$ örneğinde kökler $-1$ ve $-2$'dir, $y_{zi}=c_1e^{-t}+c_2e^{-2t}$; $c_1,c_2$ iki başlangıç koşulundan iki denklemle bulunur. <!-- BELİRSİZ: Başlangıç koşullarının değerleri ($y(0)=0$, $y'(0)=-5$) yalnız altyazıdan alındı; o anın karesi yok. -->

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
