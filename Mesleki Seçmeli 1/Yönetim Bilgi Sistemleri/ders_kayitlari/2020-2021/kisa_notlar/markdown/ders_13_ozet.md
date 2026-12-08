# Ders 13 Çalışma Özeti: Proje Sunumları: Sipariş İşleme, Ticari Otomasyon ve İnsan Kaynakları Sistemlerinde Fizibilite ve Tasarım

## Genel Konular

- Dersin yapısı: öğrenci gruplarının yönetim bilgi sistemi proje sunumları
  - Bu derste üç grup kendi geliştirdikleri bilgi sistemini anlattı: bir sipariş işleme sistemi, bir ticari otomasyon (stok, fatura, kasa) sistemi ve bir insan kaynakları yönetim bilgi sistemi.
  - Her sunum aynı iskeleti izledi: piyasadaki benzer hazır yazılımların incelenmesi, fizibilite analizleri (teknik, zaman, ekonomik, yasal, yönetim), risk analizi, gereksinim analizi, UML/veri akış/durum/ER diyagramları ve uygulamanın canlı gösterimi.
- Hazır yazılımların incelenmesi ve alternatif fizibilite
  - Sipariş işleme grubu NetSuite, TradeGecko ve ShipBob'u artı ve eksileriyle karşılaştırdı (ekrandan, 00:05:00).
    - NetSuite: muhasebe, ERP, envanter, e-ticaret gibi birçok kategoriyi kapsar; çok işlevsel ve kişiselleştirilebilir; kurulumu kısa sürer. Eksisi: karmaşık arayüz nedeniyle eğitim ister, küçük işletmeler için pahalıdır.
    - TradeGecko: daha sade arayüz, tam envanter kontrolü, e-ticaret entegrasyonları. Eksisi: POS desteği yok, üretim döngüleri (malzeme listesi) için tasarlanmamış, stoksuz satışı desteklemiyor.
    - ShipBob: sipariş karşılama hizmetiyle teknolojiyi birleştirir, siparişin bütün durumları izlenebilir, e-ticaret platformlarıyla entegredir. Eksisi: satıcıyla iletişim uzun sürebilir.
  - Ticari otomasyon grubu TeamGram, DİA ve Uzman Yazılım'ı inceledi (ekrandan, 00:35:00).
  - İnsan kaynakları grubu Zenefits, BambooHR ve bir üçüncü ürünü kullanım kolaylığı, kapsam, bulut desteği, platform, şirket ölçeği, yazılım desteği ve eğitim ölçütleriyle karşılaştırdı. <!-- BELİRSİZ: üçüncü ürünün adı altyazıda "RipLink" diye geçiyor; kesin adı kareden doğrulanamadı. -->
- Fizibilite türleri
  - Teknik fizibilite: yazılım (ör. MVC çatısı, Visual Studio, MS SQL, C#) ve donanım (geliştirici bilgisayarlarının işlemci, bellek, disk özellikleri) uygunluğu.
  - Zaman fizibilitesi: Gantt diyagramıyla iş paketleri ve süreleri (inceleme, veritabanı tasarımı, ön yüz, arka yüz, rapor ve test).
  - Ekonomik fizibilite: lisans ücretleri ve maliyet tablosu (ekrandan, 00:10:00; 00:40:00).
  - Yasal fizibilite: kullanılan programların lisanslı olması, fikri hakların ihlal edilmemesi.
  - Yönetim fizibilitesi: yönetimin desteğini almak için yöneticiye özel yetkili hesap tasarımı.
  - İletişim fizibilitesi: uzaktan çalışmada çevrim içi iletişim araçlarının kullanılması.
- Risk analizi
  - Riskler adı, etkisi ve olasılığıyla tabloya dökülür; zaman, bütçe, yönetim, yasal, araçlar, organizasyon ve personel riskleri sayıldı (ekrandan, 00:40:00).
  - İnsan kaynakları grubu kullanışlılığı en öncelikli risk olarak seçti, çünkü incelenen ürünlerin kullanım kolaylığı orta ve kötü çıkmıştı (ekrandan, 01:10:00).
- Gereksinim analizi ve tasarım modelleri
  - Sipariş işleme sisteminde işlevsel gereksinimler "… görüntülenebilir olmalıdır", "… eklenmelidir" kalıbıyla yazıldı (ekrandan, 00:15:00).
  - UML sınıf diyagramında ilişkilendirme (association) ve bileşim (composition) ilişkileri gösterildi.
  - Veri akış diyagramı bağlam (context) düzeyinden alt düzeye inildi; 0. düzey diyagramda 2.0-2.9 numaralı süreçler, kullanıcı dış varlıkları ve sipariş veritabanı yer aldı (ekrandan, 00:20:00).
  - Durum diyagramı normal kullanıcı ve yönetici akışlarını ayırdı (ekrandan, 00:25:00).
  - ER diyagramında ürün-tedarikçi çoka çok, kategori-ürün bire çok, müşteri-sipariş bire çok ilişkiyle modellendi.
  - İnsan kaynakları sisteminde kullanım durumu diyagramında beş aktör (çalışan, başvuran, İK, muhasebeci, bölüm yöneticisi) ve işe başvurudan maaş ödemesine giden durum diyagramı gösterildi (ekrandan, 01:15:00).
- Uygulama gösterimleri
  - Sipariş işleme: yetkili ve yetkisiz kullanıcı, sipariş oluşturma, iptal, tedarikçi silme, sipariş numarasıyla arama.
  - Ticari otomasyon: kritik stok listesi (10 adet sınırı), ajanda, son 10 hareket, Merkez Bankası döviz kurları, ürün/stok/müşteri/firma/personel/kasa/fatura modülleri, raporlama (ekrandan, 00:45:00).
  - İnsan kaynakları: boş pozisyon ve aday ekleme, işe alma, maaş aralığına göre bordro, izin hakkı ve izin atama.

## Hocanın Özellikle Vurguladığı Kısımlar

- Alternatif fizibilite tablosuna kendi sistemini de ekle
  - Hoca projeyi verirken üç hazır ürünü bir alternatif fizibilite tablosunda karşılaştırmayı ve dördüncü bir sütun ya da satır olarak kendi geliştirilecek yazılımı koymayı istediğini tekrarladı.
  - Kendi ürün profesyonel olmayacaktır, ama aynı ölçütlere göre neyi kapsayıp neyi kapsamadığı tabloda görünmelidir.
- Kendi sistemin güçlü ve kısıtlı yanlarını açıkça yaz
  - Kendi sistem hazır ürünlere göre elbette daha kısıtlıdır; önemli olan bu kısıtların nerede olduğunu belirtmektir.
- Hazır ürünlerin incelemesi kendi ürünün tasarımına bağlanmalı
  - İnsan kaynakları grubunun yaptığı gibi, incelenen ürünlerdeki eksiklikler (kullanım kolaylığı, bordro modülü yokluğu) kendi sistemin hedeflerine dönüştürülmelidir.

## Kısa Tekrar Notları

- Bir YBS projesinin iskeleti: sistemin amacı → benzer sistemler → fizibilite → risk analizi → gereksinimler → tasarım diyagramları → uygulama.
- Alternatif fizibilite: hazır ürünler ve kendi ürün aynı tabloda, aynı ölçütlerle karşılaştırılır.
- Fizibilite türleri: teknik (yazılım + donanım), zaman, ekonomik, yasal, yönetim, iletişim.
- Risk tablosu: risk adı, türü, etkisi, olasılığı.
- İşlevsel gereksinim sistemin ne yapacağını, işlevsel olmayan gereksinim (performans, güvenilirlik, sürdürülebilirlik, taşınabilirlik, kullanılabilirlik, yasal) nasıl olacağını söyler.
- UML sınıf diyagramında association ve composition ilişkileri; ER diyagramında bire çok ve çoka çok ilişkiler.
- Veri akış diyagramı bağlam diyagramından başlar, alt düzeylere ayrıştırılır.
- Durum diyagramı kullanıcının ekranlar arası geçişlerini koşullarla (normal kullanıcı, yönetici, çıkış) gösterir.
- Kapsamlı bir hazır ürün her kurum için en iyi seçim değildir; küçük işletmeye pahalı ve karmaşık gelebilir.

## Detaylı Açıklamalar

- **Hazır ürün karşılaştırması.** Sipariş işleme grubu önce piyasadaki ürünleri artı-eksi listeleriyle inceledi, sonra bir teknik fizibilite tablosu ve bir ekonomik fizibilite tablosu kurdu. Ekonomik tabloda aylık lisans ücretleri şöyleydi (ekrandan, 00:10:00):

  | Ürün | Küçük işletme (aylık) | Büyük işletme (aylık) |
  |---|---|---|
  | NetSuite | \$999 + \$99 kullanıcı başı | \$999 + \$99 kullanıcı başı |
  | TradeGecko | \$199 | \$599 |
  | ShipBob | \$1499 | \$1499 |

  Hoca bu karşılaştırmayı beğendi ama kendi ürünün de aynı ölçütlerle karşılaştırılıp karşılaştırılmadığını sordu.

- **Sipariş işleme sisteminin tasarımı.** Sistem MVC çatısıyla, Visual Studio ortamında ve MS SQL veritabanıyla geliştirildi. Gereksinimler arasında kullanıcı adı ve şifreyle giriş, müşteri ve tedarikçi bilgilerini görüntüleme, tedarikçi silme, sipariş ekleme/görüntüleme/iptal ve sipariş numarası, tedarikçi, müşteri ve ürüne göre filtreleme vardı (ekrandan, 00:15:00). 0. düzey veri akış diyagramında "Kullanıcıyı Kontrol Et" (2.0) geçersiz kullanıcıyı geri çevirir; geçerli kullanıcı "Arayüzü Göster" (2.1) sürecinden siparişler (2.2), satıcılar (2.3), ürünler (2.4) ve alıcılar (2.5) ekranlarına gider; yeni sipariş (2.6), satıcı silme (2.7), çıkış (2.8) ve sipariş reddetme (2.9) süreçleri veritabanını günceller (ekrandan, 00:20:00). Durum diyagramında giriş sonrası bir karar düğümü kullanıcıyı normal kullanıcı (yalnız sipariş listesi) ya da yönetici (siparişler, yeni sipariş, durum düzenleme, ürün/alıcı/satıcı listeleri, satıcı askıya alma) akışına yollar (ekrandan, 00:25:00). Canlı gösterimde 10 TL'lik bir üründen 2 adet ve 10 TL kargo ile oluşturulan siparişin toplamı sistem tarafından 30 TL hesaplandı.

- **Ticari otomasyon sisteminin fizibilitesi.** Grup C# ve MS SQL ile Windows 10 üzerinde, Visual Studio 2019'da çalıştı. Maliyet tablosu proje yöneticisi, uygulama geliştirici ve sistem analisti için gün başı ücretlerle, bilgisayar ve yazılım lisanslarıyla kuruldu (ekrandan, 00:40:00). Risk tablosunda zaman, bütçe, yönetim, yasal, araçlar, organizasyon ve personel riskleri etki ve olasılıkla puanlandı. Hoca bu grupta alternatif fizibilite tablosu göremeyince, benzer sistemleri ve kendi sistemi aynı tabloda karşılaştırmanın istendiğini vurguladı. Grup, hedefin küçük işletmeler olduğunu ve kapsamlı ürünlerden seçilmiş küçük modüller geliştirdiklerini açıkladı.

  > **Ders sonrası not:** Ekrandaki maliyet tablosunun satırları toplandığında (8.600 + 4.300 + 4.300 + 15.000 + 600 + 480) 33.280 ₺ çıkıyor; tabloda ve sunumda toplam 18.295 ₺ yazıyor. Toplam satırı büyük olasılıkla hatalıdır (ekrandan, 00:40:00).

- **İnsan kaynakları sisteminin tasarımı.** Sistem işe alım, maaş bordrosu ve izin yönetimi alt sistemlerinden oluştu. İncelenen ürünlerde kullanım kolaylığının orta-kötü olduğu, bazılarında bordro modülü bulunmadığı ve mobil uygulamaların eksik olduğu görüldü; bu eksiklikler kendi sistemin hedefi yapıldı. Risk tablosu (ekrandan, 01:10:00):

  | Risk ID | Adı | Türü | Etkisi | Olasılık |
  |---|---|---|---|---|
  | 1 | Kullanışlılık | Teknik | Büyük | Orta |
  | 2 | Araçlar | Teknik | Orta | Orta |
  | 3 | Organizasyon | Proje | Büyük | Düşük |
  | 4 | Personel | Proje | Büyük | Yüksek |

  Durum diyagramı: İşe Başvuru → İşe Alım → (Bölüme Yerleştirme → Proje Ekibe Katılma / İzin İstemi → İzin Oluşturma) ve (Maaş Hesabı → Maaş Ödemesi) (ekrandan, 01:15:00). Uygulamada boş pozisyon açılıp aday eklendi, mülakat sonrası "işe al" eylemiyle aday çalışan listesine geçti; "mühendis" unvanı için tanımlı 4000-6000 aralığında bir maaş atandı; 10 günlük izin hakkı olan çalışana 2 gün izin verilince kalan hak 8 gün olarak göründü.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
