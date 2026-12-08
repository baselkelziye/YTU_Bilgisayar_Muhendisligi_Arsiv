# Ders 11 Çalışma Özeti: Çoklu Dizi Hizalama: Global Yöntemler ve Yerel Hizalamada Profil, Blok ve EM Analizi

## Genel Konular

- Çoklu dizi hizalamanın (MSA) amacı
  - Benzer ya da aynı işlevi gören genler türler arasında korunmuş olabilir; çok sayıda dizi aynı anda hizalanınca hangi bölgelerin evrim boyunca korunduğu, hangilerinin mutasyona uğradığı görülür (ekrandan, 00:15:00).
  - Korunmuş bölgeler bir genin işlevi için kritik bölge ya da domainleri gösterir; dizideki hangi değişikliğin işlev değişikliğine yol açtığı karşılaştırmayla anlaşılabilir.
  - Hedef, en çok sayıda benzer karakterin hizalamanın aynı sütununa gelmesidir; bu, ikili (pairwise) dizi hizalamanın bir uzantısıdır.
  - Global MSA'da bütün diziler baştan sona hizalanır; diziler ortak bir atadan geldiği varsayılırsa hizalanmış uzunlukları aynı olur.
  - Örnek ekran görüntüsünde sekiz immünoglobulin dizisi AlignX adlı bir programla hizalanmıştır; immünoglobulin, bağışıklık sistemi hücrelerinde bulunan ve antikor işlevi gören bir protein sınıfıdır.
- MSA ve filogeni ilişkisi
  - MSA algoritmalarının çoğu filogenetik analize dayanır; filogenetik analiz de MSA sonuçlarını kullanır.
  - Dört kısa dizinin hizalamasından varsayımsal bir evrim ağacı (dallar ve uzaklıklar) üretilebilir; yaşam ağacında bakteriler, arkeler ve ökaryotlar yer alır.
- MSA'nın genel akışı
  - Diziler seçilir; protein dizisiyse doğrudan global hizalama yapılır; DNA/cDNA ise proteine çevrilip hizalanabilir; genomik dizi ve RNA için ayrı yollar vardır.
- Dört yaklaşım (ekrandan, 00:30:00)
  - Kesin yöntem: dinamik programlama (DP).
  - İlerlemeli (progressive) hizalama: yaklaşık, optimum garantisi yok.
  - Yinelemeli (iterative) hizalama: başlangıç hizalaması yinelemelerle iyileştirilir.
  - İstatistiksel / olasılıksal modelleme yöntemleri.
- Dinamik programlama ile MSA
  - İki dizide iki boyutlu matris doldurulur (iki iç içe döngü), sonra geri izleme yapılır.
  - Üç dizide (örnek: VSNS, SNA, AS) iki boyutlu matris yerine üç boyutlu bir küp (kafes) doldurulur (ekrandan, 00:35:00).
  - Her dizi $n$ uzunluğundaysa karşılaştırma sayısı iki dizide $n^2$, üç dizide $n^3$, $k$ dizide $n^k$ olur; üstel büyüme yüzünden DP az sayıda kısa dizide bile pratik değildir (ekrandan, 00:40:00).
- Arama uzayını küçültme
  - Carrillo ve Lipman (1988): MSA uzayı ikili hizalamalarla sınırlanır (sınırlı dinamik programlama); küpün tamamı yerine izdüşümlerle sınırlanmış bir hacim aranır (ekrandan, 00:45:00).
  - MSA programı (Lipman, 1989): genişletilmiş DP kullanır; kafes içindeki çoklu hizalama skorunu ilgili ikili hizalama skorlarını toplayarak hesaplar (ekrandan, 00:50:00).
- Çiftlerin toplamı (sum of pairs, SP) yöntemi
  - Bir sütundaki bütün dizi çiftlerinin skorları toplanır; dört dizide her sütun için 6 çift vardır (ekrandan, 00:55:00).
  - Sorun: birbirine çok yakın diziler skoru fazla etkiler; MSA programı ağaçtan çıkarılan dizi ağırlıklarıyla bunu dengeler.
- İlerlemeli hizalama
  - Önce en yakın diziler DP ile hizalanır, sonra giderek daha uzak diziler ve gruplar eklenir; sıra bir kılavuz ağaçtan (guide tree) gelir (ekrandan, 01:00:00).
  - Akış: bütün ikili skorlar → benzerlik matrisi (5 dizi için 5×5) → skorlardan uzaklıklara → kılavuz ağaç → çoklu hizalama.
  - PileUp ve ClustalW bu yaklaşımı kullanır; PileUp kılavuz ağacı UPGMA ile kurar. Kılavuz ağaç bir evrim ağacı değil, yalnız bir rehberdir.
  - ClustalW dizilere ağaçtaki uzaklıklardan ağırlık verir (ekrandan, 01:05:00).
  - Zayıf yanı: sonuç ilk ikili hizalamaların kalitesine bağlıdır; erken yapılan hata sonraki adımlara taşınır.
- Yinelemeli yöntemler
  - Bütün diziler baştan hizalanır, sonra hizalama yinelemelerle iyileştirilir; amaç global skoru artırmaktır, bir durma ölçütü vardır (ekrandan, 01:10:00).
  - MultAlin: ikili skorlar yeniden hesaplanır, ağaç yeniden kurulur, hizalama iyileştirilir. PRRP: ilk ikili hizalama ağacı tahmin eder, ağaç ağırlıkları üretir (ekrandan, 01:15:00).
  - Genetik algoritma: rastgele boşluklu hizalama popülasyonu, mutasyonlar (boşluk ekleme/kaydırma) ve iki ebeveynin birleştirilmesiyle yeni nesil; yüzlerce ya da binlerce kez yinelenir (ekrandan, 01:20:00).
  - Benzetimli tavlama (simulated annealing): bir başlangıç hizalaması olasılıksal değişikliklerle iyileştirilir; yerel optimuma takılma riski vardır.
  - Grup ve ağaç yaklaşımları: diziler benzer gruplara ayrılır, grup uzlaşı (consensus) dizisi çıkarılır, gruplar arası hizalama yapılır.
- Yerel çoklu dizi hizalama
  - İlgi bütün diziyle değil, korunmuş belirli bölgelerledir; örneğin genlerin yukarı akış (upstream) bölgelerindeki transkripsiyon faktörü bağlanma yerleri ya da ilişkisiz proteinlerdeki korunmuş domainler.
  - Yaklaşımlar: profil analizi, blok analizi, istatistiksel yöntemler (beklenti-maksimizasyon ve Gibbs örnekleyici).
- Profil analizi
  - Diziler hizalanır, en korunmuş bölgeler belirlenir ve bu bölgeler için bir skorlama matrisi kurulur: her kalıntı için bir sütun, ekleme/silme sütunları, her korunmuş konum için bir satır (ekrandan, 02:15:00).
  - Her hücre log-odds skorudur; profil bir hedef diziyi ya da veritabanını taramak için kullanılır.
  - Profil yalnız eğitim kümesindeki çeşitlilik kadar temsil gücüne sahiptir; eğitim verisine doğru yanlıdır.
  - Entropi tabanlı evrimsel profil: her sütunun gözlenen çeşitliliği, bir evrim modeline göre beklenen çeşitlilikle karşılaştırılır; $H$ küçükse sütun daha korunmuştur (ekrandan, 02:20:00).
- Blok analizi
  - Bloklar MSA içindeki boşluksuz (ungapped) korunmuş bölgelerdir; yalnız eşleşme ve uyuşmazlık içerir, ekleme/silme içermez (ekrandan, 02:25:00).
  - Önce global çoklu hizalama yapılır, sonra boşluksuz bölgeler bloklara ayrılır.
- Beklenti-maksimizasyon (EM)
  - Hizalanmamış proteinlerde korunmuş domainleri ve hizalanmamış DNA'da protein bağlanma yerlerini bulmak için kullanılır (ekrandan, 02:30:00).
  - Motif uzunluğu verilir, her dizide motif yeri rastgele seçilir; E adımı frekansları ve her konumun olasılığını hesaplar, M adımı her dizide motife en iyi uyan yeri seçer; yakınsayana kadar tekrarlanır.

## Hocanın Özellikle Vurguladığı Kısımlar

- DP kuramsal olarak optimumdur ama pratik değildir
  - Verilen diziler ve skorlama şeması için optimum hizalamayı verir; ancak zaman ve bellek $n^k$ ile büyüdüğü için çok sayıda uzun dizide uygulanamaz.
  - Bu yüzden MSA'da kullanılan yöntemler çoğunlukla sezgisel (heuristic) yaklaşımlardır; optimumu garanti etmezler, hız ve bellek için iyileştirilmişlerdir.
- Kılavuz ağacın rolü
  - İlerlemeli yöntemlerde hizalama sırası ağaçtan okunur; ağaç sağdan sola izlenir ve her birleşme noktası bir hizalama adımıdır.
  - Ağırlık hesabı için formülü hatırlamak gerekir: yaprağa giden dal uzunluğu + paylaşılan dalın uzunluğu / o dalı paylaşan dizi sayısı.
- Kategorik veriden sayısal veriye
  - EM gibi istatistiksel yöntemler sayısal veriyle çalışır; harf dizileri frekanslar aracılığıyla sayısal değerlere çevrilir.
- Sıfır sayımlar ve sahte sayımlar
  - Sıfır sayım bölmede ve çarpımda sorun çıkarır; bunu önlemek ve aşırı uyumu azaltmak için sahte sayımlar (pseudo-counts) eklenir. Örnek tablodaki sahte sayım şemasının hangisi olduğu derste çözülememiştir; bu tablo karıştırılmamalıdır.

## Kısa Tekrar Notları

- MSA: üç ya da daha çok diziyi, benzer karakterler aynı sütuna gelecek şekilde hizalamak.
- DP karmaşıklığı: 2 dizi $n^2$, 3 dizi $n^3$, $k$ dizi $n^k$. Uzunluk 300 için $300^2 = 9\times10^4$, $300^3 = 2{,}7\times10^7$.
- Carrillo-Lipman (1988): ikili hizalamalarla sınırlı arama hacmi. MSA programı (Lipman, 1989): SP skoru, genişletilmiş DP.
- SP: $k$ dizide sütun başına $\binom{k}{2}$ çift; 4 dizide 6 çift. Örnek toplam skor $-1$.
- İlerlemeli: ikili skorlar → benzerlik matrisi → uzaklık → kılavuz ağaç → hizalama. ClustalW, PileUp (UPGMA).
- ClustalW ağırlığı: $w = \text{yaprak dalı} + \text{paylaşılan dal}/\text{paylaşan sayısı}$; örnek A 0,35, B 0,25, C 0,5.
- Yinelemeli: MultAlin, PRRP, genetik algoritma, benzetimli tavlama.
- Yerel MSA: profil (log-odds matrisi), blok (boşluksuz korunmuş bölge), EM, Gibbs örnekleyici.
- Normalize genetik uzaklık: iki dizide de boşluk olmayan konumlarda farklı harf sayısı / bu konumların sayısı.
- EM: konum frekans tablosu (0 = arka plan), motif yeri skoru = konum olasılıklarının çarpımı; arka plana oranı ile karşılaştırılır.

## Detaylı Açıklamalar

- Üç diziyle DP. İki dizide hücre sayısı $(|s_1|+1)(|s_2|+1)$ olan iki boyutlu bir matris doldurulur. Üç dizide (VSNS, SNA, AS) her hücre üç boyutlu bir kafeste yer alır ve bir hücreye yedi yönden gelinebilir: üç kalıntının üçü de hizalanır, ikisi hizalanıp üçüncüsünde boşluk olur (üç durum) ya da yalnız biri kalıntı, diğer ikisi boşluk olur (üç durum). Ders, bu çok boyutlu yapının hesap yükünü üstel olarak büyüttüğünü vurgulamıştır. <!-- BELİRSİZ: 00:35-00:38 arası altyazı bozuk; yedi durumun listesi büyük olasılıkla slayttaki anlatımdır, karede görülmedi. -->
- Karmaşıklık örneği. Uzunluğu 300 olan iki dizide $300^2 = 9\times10^4$, üç dizide $300^3 = 2{,}7\times10^7$ karşılaştırma gerekir; dört dizide bu $300^4 = 8{,}1\times10^9$ olur. <!-- BELİRSİZ: dört dizili değer altyazıda bozuk ("4 over 4"); hesap python ile yapıldı. Altyazıda "1000 uzunlukta dizi" örneği de geçiyor ama dizi sayısı anlaşılmıyor. -->
- Çiftlerin toplamı örneği (ekrandan, 00:55:00). Dört dizi: (1) ECSQ, (2) SNSG, (3) SWKN, (4) SCSN; skorlama PAM250. Birinci sütunun çift skorları 1-2 E-S 0, 1-3 E-S 0, 1-4 E-S 0, 2-3 S-S 2, 2-4 S-S 2, 3-4 S-S 2; toplam 6. İkinci sütun C-N −4, C-W −8, C-C 12, N-W −4, N-C −4, W-C −8; toplam −16. Üçüncü sütun S-S 2, S-K 0, S-S 2, S-K 0, S-S 2, K-S 0; toplam 6. Dördüncü sütun Q-G −1, Q-N 1, Q-N 1, G-N 0, G-N 0, N-N 2; toplam 3. Hizalamanın SP skoru $6 - 16 + 6 + 3 = -1$.
- ClustalW ağırlık örneği (ekrandan, 01:05:00). Ağaçta A ve B bir düğümde birleşir (A dalı 0,2, B dalı 0,1), bu düğüm köke 0,3 uzunlukta bir dalla bağlanır, C'nin dalı 0,5'tir. Ağırlıklar: $w_A = 0{,}2 + 0{,}3/2 = 0{,}35$, $w_B = 0{,}1 + 0{,}3/2 = 0{,}25$, $w_C = 0{,}5$. İki hizalamanın birer sütunu birleştirilirken (A: K, B: I; C: L, D: V) skor $[a c\,s(K,L) + a d\,s(K,V) + b c\,s(I,L) + b d\,s(I,V)]/4$ olur.
- Örnek 8: genetik uzaklık ve ağaç (ekrandan, 01:50:00; 01:55:00). Dört hizalanmış dizi için normalize Hamming uzaklıkları: $d_{12} = 3/11 \approx 0{,}27$, $d_{13} = 0{,}6$, $d_{14} = 0{,}8$, $d_{23} = 0{,}5$, $d_{24} = 0{,}8$, $d_{34} \approx 0{,}89$ (python ile doğrulandı). En küçük uzaklık 1-2 olduğundan 1 ve 2 önce birleşir, sonra 3, en son 4 eklenir.
- Örnek 9: kılavuz ağaçtan hizalama sırası (ekrandan, 02:00:00). Ağaç sağdan sola izlenir: önce Gen1-Gen2 (A1) ve Gen3-Gen4 (A2) hizalanır; sonra A1 ile A2 hizalanarak MS1 elde edilir; en son MS1, Gen5 ile hizalanır.
- Örnek 10: kümeleme ile ağaç (ekrandan, 02:05:00; 02:10:00). ATCC, ATGC, TTCG, TCGG için normalize edilmemiş Hamming uzaklık matrisi: ATCC-ATGC 1, ATCC-TTCG 2, ATCC-TCGG 4, ATGC-TTCG 3, ATGC-TCGG 3, TTCG-TCGG 2. En küçük değer 1 olduğu için ilk küme {ATCC, ATGC}; küme ile TTCG uzaklığı $(2+3)/2 = 2{,}5$, TCGG ile $(4+3)/2 = 3{,}5$. Sonraki en küçük değer 2 olduğundan {TTCG, TCGG} ikinci kümedir; iki küme birleşir. Slayttaki ağaçta yaprak dalları 0,5, 0,5, 1, 1 ve üst dallar 1,5'tir; hoca ağırlıkları ATCC ve ATGC için $0{,}5 + 1{,}5/2$, TTCG ve TCGG için $1 + 1{,}5/2$ diye vermiştir.
  - Ders sonrası not: İki küme arasındaki ortalama uzaklık $(2+4+3+3)/4 = 3$'tür; kök yüksekliği 1,5 olur. Standart UPGMA'da kümelerden köke giden dallar büyük olasılıkla 1,0 ve 0,5 olmalıdır; slayttaki 1,5 değerleri kök yüksekliğini gösteriyor olabilir.
- EM örneği (ekrandan, 02:35:00; 02:40:00; 02:45:00). 29 DNA dizisinde 6 uzunluklu bir motif için rastgele başlangıç yerleri seçilir. Arka plan (konum 0) ve motifin 6 konumu için yedi frekans kümesi hesaplanır; frekans = o sütundaki $a$ nükleotidi sayısı / o sütundaki bütün nükleotidler. Sahte sayımlı formül $q_{c,a} = (n_{c,a} + b_{c,a})/(N_c + B_c)$ biçimindedir; $B_c = 1$ ve eşit olasılıkta her nükleotide $1/4$ düşer. 41 kalıntılı birinci dizide $41 - 6 + 1 = 36$ olası yer vardır. Sekizinci yer CAGTTA için skor $0{,}263 \times 0{,}296 \times 0{,}246 \times 0{,}261 \times 0{,}241 \times 0{,}263 \approx 0{,}000317$ olur; bu değer arka plan olasılığının yaklaşık 1,23 katıdır (python ile doğrulandı). M adımında en yüksek skorlu yer yeni motif yeri olarak seçilir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
