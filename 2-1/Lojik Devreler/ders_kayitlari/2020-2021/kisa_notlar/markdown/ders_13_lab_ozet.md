# Ders 13 Lab Çalışma Özeti: Flip-Flop ile Desen Yakalama Devresi (Moore Makinesi)

## Genel Konular

- Akan bit dizisinde 5 bitlik desen yakalama
  - Devrenin tek bitlik bir girişi ($X$) ve tek bitlik bir çıkışı ($Z$) vardır. Her saat darbesinde girişten bir bit okunur.
  - Desen öğrenci numarasından parametrik olarak üretilen 5 bitlik bir 0-1 dizisidir.
  - Desen yakalandığında $Z = 1$, yakalanmadığı ve desen bozulduğu sürece $Z = 0$ üretilir.
  - Soru bir önceki laboratuvar sorusunun aynısıdır; tek fark flip-flop tipinin numaraya göre seçimidir. Önceki hafta çift numara JK, tek numara D kullanıyordu; bu oturumda kural tersine çevrilmiştir.
- Tasarımda istenen adımlar
  - Numaraya uygun desen.
  - Deseni yakalayan durum diyagramı (durum makinesi).
  - Kapsamlı doğruluk tablosu: flip-flopların mevcut durumu ve giriş için sonraki durum ve çıkış.
  - Flip-flop girişlerinin sadeleştirilmesi (yöntem serbest, ama kullanılan yöntem belirtilir).
  - Devrenin bir simülatörde gerçeklenmesi ve çalıştırılması.
- Moore makinesi ile tasarım
  - "Desen yakalandığında çıktı üretilmesi" ifadesi Moore makinesini işaret eder. Bu oturumda tasarımın Moore ile yapılması gerektiği açıkça söylenir.
  - Mealy ile yapılan ve doğru çalışan tasarım da kabul görür.
- Simülasyon ortamı
  - Digital programı önerilir; Logisim de kullanılabilir. Digital bir jar dosyasıdır, bilgisayarda Java kuruluysa doğrudan çalışır.
  - Digital, flip-floplu devrelerden de "Analysis" ile doğruluk tablosu üretebilir. Bu tablo, kâğıttaki tabloyla karşılaştırma için kullanılır.
- Öğrenci tasarımlarının denetimi
  - JK flip-floplu bir Moore tasarımında kâğıttaki geçiş tablosu ile programın ürettiği tablo arasında bir geçiş farkı bulunur.
  - D flip-floplu bir Mealy tasarımında çıktının son saat darbesinden önce görüldüğü gösterilir.

## Hocanın Özellikle Vurguladığı Kısımlar

- Devre desen yakalandıktan sonra kilitlenmemelidir
  - Desen yakalanıp 1 üretildikten sonra dizi akmaya devam eder. Desen bozulduğunda başlangıç durumuna dönülür.
  - Desen birden fazla kez gelirse her seferinde yakalanmalıdır. Bir kez yakalayıp durum makinesini kilitlemek istenmez.
- Kullanılmayan durumlar don't care'dir
  - 3 flip-flopla 8 durum vardır; kullanılmayan durumların sonraki durum ve çıkışları $X$ (önemsiz) yazılabilir.
- Giriş ve saat ayrı elemanlardır
  - Giriş ayrı bir bitlik giriş pini (anahtar gibi) olarak konur.
  - Saat ayrı bir eleman olarak bütün flip-flopların saat uçlarına bağlanır.
- Kâğıttaki tablo ile simülasyondaki tablo birebir aynı olmalıdır
  - Tablonun her satırı (durum, giriş → sonraki durum, çıkış) tek tek karşılaştırılır; tek bir geçiş farkı tasarımda gözden kaçan bir hatayı gösterir.
- Simülasyonda saat elle ilerletilir
  - Digital'da saat elemanına iki kez tıklamak bir tam saat periyodudur ve devre bir sonraki duruma geçer.

## Kısa Tekrar Notları

- Girdi: 1 bit $X$, her saatte bir bit; çıktı: 1 bit $Z$.
- 5 bitlik desen için Moore'da 6 durum gerekir; 3 flip-flop yeter, 2 durum don't care kalır.
- Moore: çıkış durumun içinde, yalnız duruma bağlı; son bit girildikten sonraki saatte "yakalandı" durumunda $Z=1$.
- Mealy: çıkış durum ve girişe bağlı; son bit girişteyken, son saat darbesinden önce $Z=1$ görülür.
- Desen bozulunca başa dön; desen tekrar gelirse tekrar yakala.
- JK uyarma tablosu: $0\to0: J=0,K=X$; $0\to1: J=1,K=X$; $1\to0: J=X,K=1$; $1\to1: J=X,K=0$.
- D flip-flopta $D = Q^{n+1}$.
- Digital'da saat elemanına iki tık = bir sonraki durum.
- Kâğıttaki tablo ile programın ürettiği tablo satır satır karşılaştırılır.

## Detaylı Açıklamalar

- **Sorunun yapısı.** Devre, sürekli akan bir bit dizisinden her saat darbesinde bir bit alır. Amaç, öğrencinin numarasından üretilen 5 bitlik deseni bu akışta yakalamaktır. Desen tamamlandığında çıkış 1 olur; desen tamamlanmadığı ya da bozulduğu sürece çıkış 0 kalır. Desen bozulduğunda devre başlangıç durumuna döner, desen yeniden gelirse yine 1 üretir. Tasarım adımları sırasıyla desen, durum diyagramı, doğruluk tablosu (mevcut durum ve giriş için sonraki durum ve çıkış), flip-flop girişlerinin sadeleştirilmesi ve devrenin simülatörde gerçeklenmesidir.
- **Moore ve Mealy.** Soru metnindeki "ilgili desen yakalandığında bir çıktı üretilmesi" ifadesi, çıktının bir duruma ait olduğu Moore makinesine karşılık gelir. Moore tasarımında desenin tamamlandığını gösteren ayrı bir durum vardır ve $Z$ bu durumda 1'dir; çıktı son bitin girildiği saat darbesinden sonra görülür. Mealy tasarımında ise çıktı geçişe aittir: son durumda giriş 1 iken çıktı hemen 1 olur ve devre başa dönmeden önce çıktı görülür. Bir öğrencinin Mealy tasarımı simülasyonda denenirken bu fark gösterilir: Moore yapılsaydı 1 çıktısı son saat darbesinden sonra görülecekti; Mealy'de son tıklamadan önce görülür.
- **Kullanılmayan durumlar.** 5 bitlik desen için Moore makinesinde 6 durum vardır (başlangıç ve her doğru bitten sonra bir durum). Üç flip-flop 8 durum kodlayabildiği için iki durum kullanılmaz. Bu satırlarda sonraki durum ve çıkış önemsizdir ($X$); sadeleştirmede istenildiği gibi 0 ya da 1 alınabilir.
- **Digital ile test.** Giriş $X$ bir bitlik giriş elemanıdır, saat ise ayrı bir elemandır ve bütün flip-flopların saat uçlarına bağlanır. Simülasyon üst menüdeki oynat düğmesiyle başlatılır. Saat elemanına iki kez tıklamak bir saat periyodunu tamamlar (yükselen ve düşen kenar), devre bir sonraki duruma geçer. Desen sırayla girilir: $X$ istenen değere ayarlanır, saate iki kez tıklanır; aynı bit art arda birkaç kez geliyorsa her bit için iki tık yapılır. Digital "Analysis" menüsüyle devrenin doğruluk tablosunu da üretir; bu tablo kâğıttaki tabloyla satır satır karşılaştırılır.
- **Örnek denetim 1: JK ile Moore, desen $10111$** (ekrandan, 02:35:00 ve 02:40:00). Kâğıttaki tasarımda durumlar $d_0=000$'dan $d_5=101$'e kadardır; $d_5$'te $Z=1$'dir. Kâğıtta $d_4 = 100$ durumunda $X=1$ gelince $d_5 = 101$'e geçilir. Programın ürettiği tabloda ise $100$ durumunda $X=1$ geldiğinde devre yine $100$'de kalır, $X=0$'da $010$'a gider. Hoca, iki tablonun bu satırda uyuşmadığını, yani devrede $d_4 \to d_5$ geçişinin kurulmadığını gösterir.
- **Örnek denetim 2: D ile Mealy** (ekrandan, 02:45:00). Desen numaradan ters sırada yazılınca $00101$ olarak kurulmuştur. Tablo satır satır izlenir: $000$'da $X=0$ ile $001$'e, $001$'de $X=0$ ile $010$'a, $010$'da $X=1$ ile $011$'e, $011$'de $X=0$ ile $100$'e geçilir; $100$'de $X=1$ gelince $Z=1$ üretilip $000$'a dönülür.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
