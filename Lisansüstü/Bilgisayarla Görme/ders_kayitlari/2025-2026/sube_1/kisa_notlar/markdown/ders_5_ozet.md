# Ders 5 Çalışma Özeti

## Genel Konular

- Dersin yapısı
  - Ders, Stanford CS231n dersinin "Video Understanding" başlıklı 10. ders slaytları üzerinden bir öğrenci sunumu olarak işlendi (ekrandan, 00:10:00). Sunumun sonunda hoca, dönem projesi kapsamında görüntüden metin üretme (image captioning) ile sınıflandırma arasındaki farkı tartıştı.
- Görüntü görevlerinden videoya geçiş
  - Görüntü sınıflandırma bir görüntünün hangi sınıfa ait olduğunu bulur. Semantik bölütleme her pikseli bir sınıfa atar; nesne tespiti nesneyi bir sınırlayıcı kutu (bounding box) içine alır; örnek bölütleme (instance segmentation) piksel düzeyinde çalışır ama aynı sınıftaki her nesneyi ayrı ayrı ayırt eder.
  - Video, görüntülere zaman ekseninin eklenmiş hâlidir: giriş $T \times 3 \times H \times W$ boyutlu 4 boyutlu bir tensördür (ekrandan, 00:10:00). Video sınıflandırmada amaç videodaki eylemi (koşma, zıplama vb.) tahmin etmektir.
- Videolar büyüktür
  - Videolar yaklaşık 30 fps'dir. Sıkıştırılmamış video (piksel başına 3 bayt): SD (640×480) dakikada yaklaşık 1.5 GB, HD (1920×1080) dakikada yaklaşık 10 GB (ekrandan, 00:10:00).
  - Çözüm: kısa klipler üzerinde eğitmek, düşük fps ile örneklemek (her kareyi almamak). Testte farklı klipler üzerinde tahmin yapılıp tahminlerin ortalaması alınır.
- Video sınıflandırma yaklaşımları
  - Tek kare CNN (single-frame CNN): her kare 2B CNN'e ayrı ayrı verilir, kare tahminleri birleştirilir. Basit ama güçlü bir taban çizgisidir.
  - Geç birleştirme (late fusion): her kareden CNN ile öznitelik çıkarılır, öznitelikler sonra birleştirilir (düzleştirme + MLP ya da ortalama havuzlama). Kareler arasındaki düşük seviyeli hareketleri karşılaştırmak zordur.
  - Erken birleştirme (early fusion): kareler kanal ekseninde birleştirilir ($3T \times H \times W$); ilk 2B konvolüsyon bütün zamansal bilgiyi tek seferde çöker, gerisi standart 2B CNN'dir (ekrandan, 00:15:00).
  - 3B CNN ("slow fusion"): 3B konvolüsyon ve havuzlama ile uzay ve zamanda bilgi yavaş yavaş birleştirilir. Filtre zaman ekseninde de kaydırılır.
- Erken birleştirme, geç birleştirme ve 3B CNN karşılaştırması (ekrandan, 00:20:00)
  - Aynı küçük mimari ($3 \times 20 \times 64 \times 64$ giriş) üç yaklaşımla karşılaştırıldı. Geç birleştirme uzayda yavaş, zamanda en sonda tek seferde; erken birleştirme uzayda yavaş, zamanda en başta tek seferde; 3B CNN hem uzayda hem zamanda yavaş yavaş birleştirir.
  - 2B konvolüsyonun zamansal kaydırmaya karşı değişmezliği yoktur: aynı hareket klibin farklı zamanlarında olunca ayrı filtreler öğrenmek gerekir. 3B konvolüsyonda filtre zamanda kaydığı için aynı hareket hangi anda olursa olsun aynı filtreyle yakalanır.
- Veri kümeleri ve C3D
  - Sports-1M: yaklaşık 1 milyon YouTube videosu, 487 spor sınıfı. Bu veri kümesinde 3B CNN, tek kare, erken ve geç birleştirmeden daha başarılıdır.
  - C3D, "3B CNN'lerin VGG'si": hep $3 \times 3 \times 3$ konvolüsyon ve $2 \times 2 \times 2$ havuzlama (Pool1 hariç, o $1 \times 2 \times 2$). Sports-1M üzerinde önceden eğitilmiş modeli öznitelik çıkarıcı olarak yaygın kullanıldı. Sorun: çok pahalıdır; AlexNet 0.7 GFLOP, VGG-16 13.6 GFLOP, C3D 39.5 GFLOP (VGG'nin 2.9 katı) (ekrandan, 00:25:00).
- Hareketten eylem tanıma: optik akış ve iki akışlı ağlar
  - Optik akış, ardışık iki kare ($t$ ve $t+1$) arasında her pikselin yer değiştirmesini verir; yatay ve dikey bileşenleri ayrı incelenebilir. Varsayım: iki an birbirine çok yakındır ve sahne değişmemiştir.
  - İki akışlı ağ (two-stream network): uzamsal akış tek kareden görünüşe, zamansal akış üst üste konmuş optik akıştan harekete bakar; iki akışın sınıf skorları birleştirilir. UCF-101 (101 sınıf) üzerinde iki akışın birleşimi tek tek akışlardan daha başarılıdır.
- Uzun süreli zamansal yapı
  - Şimdiye kadarki zamansal CNN'ler yalnız 2-5 saniyelik kısa kliplerdeki yerel hareketi modeller (ekrandan, 00:30:00).
  - CNN + RNN (LSTM): her klipten CNN ile öznitelik çıkarılır, RNN bu öznitelikleri zaman boyunca işler. Çoktan bire (many-to-one) yapıda video sonunda tek tahmin, çoktan çoğa (many-to-many) yapıda her adımda tahmin yapılır.
  - Tekrarlayan CNN (recurrent CNN): her katmandaki her öznitelik hem önceki katmandan hem önceki zaman adımından bilgi alır (ekrandan, 00:35:00). RNN'ler sıralı olduğu için paralelleştirilemez ve yavaştır.
- Öz-dikkat (self-attention) ve yerel olmayan blok
  - Öz-dikkat bütün girdileri aynı anda işler; sorgu (query), anahtar (key) ve değer (value) üzerinden hangi girdiye daha çok dikkat edileceğini hesaplar. Sonuç artık (residual) bağlantıyla girdiye eklenir. Bu yapı yerel olmayan (non-local) blok olarak 3B CNN'lere eklenebilir.
- 2B ağlardan 3B ağlara şişirme (inflating) ve önceden eğitim
  - Görüntüler için çok büyük veri kümeleri ve önceden eğitilmiş modeller vardır; bunları videoda kullanmak faydalıdır. Önceden eğitilmiş modelden başlatmak sıfırdan eğitmekten daha yüksek başarı verir.
- Video için görü dönüştürücüleri (Vision Transformers)
  - Video parçalara (patch) bölünüp konum bilgisiyle sıralı token dizisine çevrilir. Çarpanlarına ayrılmış dikkat (uzay/zaman), token sayısını azaltan havuzlama modülü (MViT) ve video maskeli otokodlayıcılar (VideoMAE) gösterildi (ekrandan, 00:40:00).
- Diğer video görevleri
  - Hareketin görünüş, yavaş ve hızlı bileşenleriyle eylem tanıma; zamansal eylem yerelleştirme (eylemin başladığı ve bittiği anı bulma); uzay-zamansal tespit (eylemi kutu içine alma); görsel-işitsel konuşmacı ve ses kaynağı ayırma (ekrandan, 00:45:00); verimli video modelleri (MoViNets); birinci şahıs (egocentric) çok kipli video anlama ve dil modelleriyle video anlama.
- Görüntüden metin üretme ile sınıflandırma ayrımı (hocanın proje tartışmasından)
  - Sabit bir sınıf kümesinden seçim yapan sistem sınıflandırmadır; cümleyi modelin kendisi üretiyorsa metin üretme (captioning) problemidir.

## Hocanın Özellikle Vurguladığı Kısımlar

- C3D'nin kullanım biçimi
  - Hoca, C3D'nin özellikle önceden eğitilmiş model olarak kullanıldığını vurguladı: ağırlıkları doğrudan alınıp öznitelik çıkarıcı olarak kullanılabilir ya da ince ayar (fine-tuning) ile aktarımlı öğrenme yapılabilir.
- Metin üretme problemi sınıflamaya indirgenmemeli
  - Bir görüntünün sınıfını bulup sabit bir kalıptan cümle seçmek metin üretme sayılmaz. Örneğin kuş türü tanıma 200 sınıflı bir sınıflama problemidir.
  - Kuş görüntülerinin öznitelik açıklamaları (tür, kanat rengi, gaga vb.) varsa, bu bilgiler eğitim verisinde farklı sıralarla karıştırılarak verilir ve çıktı modelin kendi kurduğu bir cümle olursa problem metin üretme olur.
- Veri ve önceden eğitilmiş model
  - Bir proje için önce veri kümesi olup olmadığına, sonra önceden eğitilmiş bir model bulunup ince ayarla işin çözülüp çözülemeyeceğine bakılmalıdır; birkaç GB'lık görüntü veri kümesi sıradan bir bilgisayarı zorlayabilir.
- Aynı veri kümesi, farklı çalışma
  - Aynı veri kümesi kullanılabilir ama çalışmanın dayandığı makale ve uygulama farklı olmalıdır. Uzaktan algılama görüntülerinde, aynı yerin farklı zamanlardaki görüntülerinden farkların yorumlanması (ormanların azalması, çölleşme, gecekondulaşma gibi) daha ilginç bir metin üretme problemidir.

## Kısa Tekrar Notları

- Video girişi: $T \times 3 \times H \times W$.
- Sıkıştırılmamış video: SD ≈ 1.5 GB/dk, HD ≈ 10 GB/dk; çözüm kısa klip ve düşük fps.
- Tek kare CNN: kareleri ayrı sınıfla, ortala. Basit ama güçlü taban çizgisi.
- Geç birleştirme: önce her kareden öznitelik, sonra birleştir (MLP ya da ortalama havuzlama).
- Erken birleştirme: kareleri kanalda birleştir ($3T \times H \times W$), ilk konvolüsyonda zaman çöker.
- 3B CNN: uzayda ve zamanda yavaş birleştirme; zamansal kaydırmaya karşı değişmez.
- C3D: hep $3\times3\times3$ konvolüsyon, $2\times2\times2$ havuzlama; 39.5 GFLOP, VGG-16'nın 2.9 katı.
- Optik akış: ardışık iki kare arasında piksel yer değiştirmesi (yatay ve dikey).
- İki akışlı ağ: görünüş (tek kare) + hareket (optik akış yığını), skorlar birleştirilir.
- Uzun süreli yapı: CNN + LSTM, tekrarlayan CNN; RNN paralelleştirilemez.
- Öz-dikkat: sorgu, anahtar, değer; artık bağlantı; yerel olmayan blok.
- Video ViT: patch token'ları, çarpanlara ayrılmış dikkat, MViT, VideoMAE.
- Diğer görevler: zamansal eylem yerelleştirme, uzay-zamansal tespit, görsel-işitsel ses ayırma.
- Captioning ≠ sınıflama: cümleyi model üretmeli.

## Detaylı Açıklamalar

- Videonun boyutu ve klip örnekleme
  - Bir video, $T$ karenin her biri $3 \times H \times W$ olan dizisidir. 30 fps'lik sıkıştırılmamış SD video dakikada $640 \cdot 480 \cdot 3 \cdot 30 \cdot 60 \approx 1.66 \cdot 10^9$ bayt (≈ 1.5 GiB), HD video ise ≈ $11.2 \cdot 10^9$ bayt (≈ 10.4 GiB) tutar (ders sonrası python ile hesaplandı). Bu boyutta video ile model eğitmek pratik değildir. Bu yüzden ham uzun videodan, düşük fps ile örneklenmiş kısa klipler alınır; ardışık kareler arasında sahne değişimi yoksa her kareyi almak yeni bilgi getirmez. Testte videonun farklı kısımlarından alınan kliplerde tahmin yapılır ve tahminlerin ortalaması nihai sonuç olur.
- Erken, geç ve 3B birleştirme tablosu (ekrandan, 00:20:00)

  | Yaklaşım | Katman | Boyut ($C \times T \times H \times W$) | Alıcı alan ($T \times H \times W$) |
  |---|---|---|---|
  | Geç birleştirme | Giriş | 3×20×64×64 | |
  | | Conv2D(3×3, 3→12) | 12×20×64×64 | 1×3×3 |
  | | Pool2D(4×4) | 12×20×16×16 | 1×6×6 |
  | | Conv2D(3×3, 12→24) | 24×20×16×16 | 1×14×14 |
  | | GlobalAvgPool | 24×1×1×1 | 20×64×64 |
  | Erken birleştirme | Giriş | 3×20×64×64 | |
  | | Conv2D(3×3, 3·20→12) | 12×64×64 | 20×3×3 |
  | | Pool2D(4×4) | 12×16×16 | 20×6×6 |
  | | Conv2D(3×3, 12→24) | 24×16×16 | 20×14×14 |
  | | GlobalAvgPool | 24×1×1 | 20×64×64 |
  | 3B CNN | Giriş | 3×20×64×64 | |
  | | Conv3D(3×3×3, 3→12) | 12×20×64×64 | 3×3×3 |
  | | Pool3D(4×4×4) | 12×5×16×16 | 6×6×6 |
  | | Conv3D(3×3×3, 12→24) | 24×5×16×16 | 14×14×14 |
  | | GlobalAvgPool | 24×1×1 | 20×64×64 |

  - Alıcı alan hesabı (ara adım eklendi): 3×3 konvolüsyon 3 piksel görür; 4×4 havuzlamadan sonra $3 + (4-1) = 6$; havuzlamanın adımı 4 olduğu için sonraki 3×3 konvolüsyon $6 + 2 \cdot 4 = 14$ verir. Geç birleştirmede zaman ekseni ancak global ortalama havuzlamada (20) birleşir; erken birleştirmede ilk katmanda hemen 20 olur; 3B CNN'de zamansal alıcı alan da 3 → 6 → 14 diye yavaş yavaş büyür.
- 3B konvolüsyonun avantajı
  - 2B konvolüsyonda (örneğin 16 karelik klipte) filtre zaman ekseninin tamamını kapsar ve zamanda kaydırılmaz. Alkışlama hareketi klibin başında ya da sonunda olunca filtrenin çıktısı farklı olur, aynı hareket için ayrı filtreler öğrenmek gerekir. 3B konvolüsyonda zamansal boyutu küçük (örneğin 3) olan filtre zamanda kaydırıldığı için hareket nerede olursa olsun aynı filtre onu yakalar. Bedeli hesaplama yüküdür.
- C3D mimarisi (ekrandan, 00:25:00)
  - Giriş 3×16×112×112. Katmanlar: Conv1 (64×16×112×112, 1.04) → Pool1 1×2×2 (64×16×56×56) → Conv2 (128×16×56×56, 11.10) → Pool2 (128×8×28×28) → Conv3a, Conv3b (256×8×28×28; 5.55, 11.10) → Pool3 (256×4×14×14) → Conv4a, Conv4b (512×4×14×14; 2.77, 5.55) → Pool4 (512×2×7×7) → Conv5a, Conv5b (512×2×7×7; 0.69, 0.69) → Pool5 (512×1×3×3) → FC6 4096 (0.51) → FC7 4096 (0.45) → FC8 C (0.05). Parantezdeki ikinci sayılar slaytın son sütunudur.
  - Ders sonrası not: Slaytta sütun "MFLOPs" diye etiketlenmiş, ancak konvolüsyon değerleri çarp-topla sayısının milyar (GFLOP) cinsinden değeridir (örneğin Conv1: $64 \cdot 16 \cdot 112 \cdot 112 \cdot 3 \cdot 27 \approx 1.04 \cdot 10^9$); tablodaki değerlerin toplamı yaklaşık 39.5 GFLOP eder ve sol taraftaki C3D toplamıyla tutarlıdır (python ile kontrol edildi).
- Uzun süreli yapı ve dikkat
  - CNN + LSTM yaklaşımında her klipten çıkarılan öznitelik bir önceki adımın gizli durumuyla birlikte işlenir; böylece kısa kliplerin ötesindeki olaylar ilişkilendirilebilir. Tekrarlayan CNN'de bu fikir her konvolüsyon katmanına taşınır. Sıralı hesap paralelleştirmeyi engeller; öz-dikkat bütün zaman adımlarını aynı anda işleyerek bu sorunu çözer.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
