SOBEL FİLTRESİ - ÖDEV 1

GEREKLİ ORTAM
Visual Studio 2022, C++ ile Masaüstü Geliştirme bileşeni, x86 (Win32) ve MASM.
SobelHW1.sln dosyasını açın, Debug | Win32 yapılandırmasını seçin ve projeyi derleyin.
Programı Visual Studio üzerinden çalıştırın. Projenin çalışma dizini proje klasörü olarak ayarlanmıştır.
İsterseniz ilk komut satırı parametresi olarak kare biçimli, P2 (ASCII) formatında bir PGM dosyasının yolunu verebilirsiniz.

ÖĞRENCİLERDEN İSTENENLER
1. main.cpp dosyasındaki sobel_c fonksiyonunu tamamlayın.
2. sobel.asm dosyasındaki sobel_asm fonksiyonunu verilen arayüze uygun olarak tamamlayın.
3. Giriş dizisini değiştirmeyin. Görüntünün dış kenar piksellerini çıktı dizisine değiştirmeden kopyalayın.
4. İç bölgelerdeki her piksel için ödev metninde verilen maskelerle Gx ve Gy değerlerini hesaplayın.
5. Sonucu min(255, abs(Gx) + abs(Gy)) olarak çıktı dizisine yazın.

VERİ DÜZENİ VE ÇIKTILAR
Görüntü verileri satır öncelikli düzende, işaretli 16 bit short dizisinde tutulur.
Pikselin dizi indisi: satır * n + sütun.
Giriş görüntüleri P2 PGM biçiminde, 0-255 aralığında gri seviye değerleri içerir.
Hazır okuma fonksiyonu kare olmayan, çok küçük veya geçersiz girişleri reddeder.
Başarılı çalıştırma sonrasında sobel_cpp.png ve sobel_asm.png dosyaları oluşturulur.
Başlangıç şablonundaki Sobel fonksiyonları bilerek tamamlanmamıştır; program bu nedenle eksik/geçersiz çıktı uyarısı verebilir.
image.cpp ve image.h dosyalarını değiştirmeyin.

TESLİM
Tamamlanmış kaynak kodlarını ve en fazla 4 dakikalık açıklama videosunu Teams üzerinde ödev için açılan alana yükleyin.

GÖRÜNTÜ TESTLERİ
- image.pgm: Varsayılan giriş olan 256x256 boyutlu, geometrik şekiller içeren P2 gri seviye görüntüsü.
- sample.pgm: Küçük ölçekli doğrulama için 9x9 boyutlu P2 gri seviye görüntüsü.
- sample.pgm ile test etmek için Proje Özellikleri > Hata Ayıklama > Komut Bağımsız Değişkenleri alanına sample.pgm yazın.
- Başarılı çalıştırmada sobel_cpp.png ve sobel_asm.png çalışma dizinine kaydedilir.
- PNG dosyalarını Windows Fotoğraflar uygulamasıyla açabilirsiniz.
- İkinci bir test önceki çıktı dosyalarının üzerine yazar; gerekiyorsa önce kopyalarını saklayın.

Girişler P2 PGM, çıktılar 8 bit gri seviye PNG biçimindedir.
PNG kaydetme işlemi image.cpp içinde hazırdır; ek kütüphane gerekmez.

GÖRSEL KARŞILAŞTIRMA
- original.png: Filtre uygulanmamış 256x256 görüntünün yalnızca karşılaştırma için verilen PNG kopyasıdır.
- image.pgm: Programın kullandığı asıl giriş dosyasıdır; silmeyin veya yeniden adlandırmayın.
- Başarılı çalıştırmadan sonra original.png dosyasını sobel_cpp.png ve sobel_asm.png ile karşılaştırın.
- original.png program tarafından okunmaz veya yeniden oluşturulmaz.
