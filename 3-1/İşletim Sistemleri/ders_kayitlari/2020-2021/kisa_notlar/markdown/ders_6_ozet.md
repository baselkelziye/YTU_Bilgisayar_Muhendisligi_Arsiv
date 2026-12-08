# Ders 6 Çalışma Özeti: Shell Programlama: Temel Komutlar, Dosya İzinleri, Değişkenler ve Pipe

## Genel Konular

- Kernel ve shell
  - İşletim sistemi donanımın üzerinde çalışan ve onu yöneten temel programlardır. Bütün temel bileşenlerin bulunduğu çekirdeğe kernel denir.
  - Kernel'in görevleri: dosya yönetimi, proses yönetimi, I/O yönetimi, bellek yönetimi ve aygıtların yönetimi.
  - Katmanlar en alttan: donanım, onun üzerinde kernel, kernel'in çevresinde kabuk (shell).
  - Shell, kernel üzerinde çalışan ve işletim sistemi servislerine erişmeyi sağlayan program parçasıdır; aynı zamanda bir programlama dilidir.
  - Türleri: Bash, C Shell, Korn Shell; Windows'ta PowerShell.
  - Shell dışında yardımcı (utility) programlar da kullanılır: `nano` (terminal metin editörü), `cat`, `ls` gibi.
- Temel klasör ve dosya işlemleri (ekrandan, 00:20:00)
  - `mkdir <klasör adı>`: klasör oluşturur.
  - `cd <yol/klasör adı>`: klasör değiştirir. `cd ~` home klasörüne, `cd ..` bir üst klasöre götürür.
  - `ls`: bulunulan klasördeki dosya ve klasörleri listeler.
  - `rmdir <klasör adı>`: yalnız boş klasörü siler. Dolu klasörde "Directory not empty" hatası verir.
  - `touch <dosya adı>`: boş bir dosya oluşturur.
  - `rm <dosya adı>`: dosyayı siler. `rm -rf <klasör>` klasörü içindekilerle birlikte özyinelemeli (recursive) ve zorla (force) siler.
  - `mv <dosya> <yeni konum>`: taşır (ve yeniden adlandırır). `cp <dosya> <yeni konum>`: kopyalar.
  - `cat <dosya>`: dosya içeriğini terminale yazar. `nano <dosya>`: dosyayı terminalde düzenler.
  - Tab tuşu dosya ve klasör adlarını tamamlar; birden çok aday varsa ortak kısma kadar tamamlar.
- Kılavuz sayfaları
  - `man ls` komutun bütün seçeneklerini gösterir; `q` ile çıkılır.
  - Örnek: `ls -a` noktayla başlayan (gizli) girdileri de listeler. `ls -l` izinleri, sahibi, grubu, boyutu ve tarihi gösterir.
- Kullanıcı ve grup yönetimi
  - Kullanıcı eklemek yönetici yetkisi ister: `sudo useradd <kullanıcı adı>`.
  - `usermod`: kullanıcının yetkilerini ve gruplarını değiştirir.
  - `userdel`: kullanıcıyı siler; seçeneklerle kullanıcının dosyalarının da silinip silinmeyeceği seçilir.
  - `groupadd`, `groupdel`: grup ekler ve siler. Kullanıcılar gruplara üye olabilir.
- Dosya sahipliği, izinler ve dosya türleri (ekrandan, 00:25:00)
  - Sahiplik: `chown` ile dosyanın sahibi olan kullanıcı ve grup değiştirilir.
  - İzinler: `chmod 777 dosya`. Üç rakam sırayla dosya sahibi (user), dosyanın grubu (group) ve diğerleri (others) içindir.
  - Her rakam 3 bittir: okuma 4, yazma 2, çalıştırma 1. Toplamları 0 ile 7 arasında bir değer verir; 7 bütün haklardır.
  - `ls -l` çıktısının ilk karakteri dosya türüdür: `-` normal dosya, `d` directory, `c` character device, `l` symlink, `p` named pipe, `s` socket, `b` block device, `D` door.
  - "Permission denied" hatasında dosyanın ilgili izni yoktur; `chmod` ile verilir.
- Shell script yazma ve çalıştırma
  - Çalıştırılabilir bir script bulunulan klasörde `./script_adi.sh` ile çalıştırılır.
  - `clear` ekranı temizler; `echo` C'deki `printf` gibi ekrana yazar. Shell sözdizimi parantez ve noktalı virgül yükü olmadan sadedir.
  - `#` ile başlayan satırlar açıklamadır. `;` aynı satırda birden çok komutu ayırır.
- `echo` ve kaçış karakterleri
  - `echo -e` metindeki ters bölü ile başlayan belirteçleri yorumlar: `\a` uyarı sesi, `\b` bir önceki karakteri siler, `\n` yeni satır, `\t` sekme, `\\` ters bölünün kendisi.
  - Ters bölü özel karakterdir; metne ters bölü yazmak için C'deki gibi ikinci bir ters bölü ile kaçış yapılır.
- Shell değişkenleri (ekrandan, 00:35:00)
  - Sistem değişkenleri büyük harflidir, sistemde hazır bulunur: `SHELL`, `COLUMNS`, `LINES`, `HOME`, `USER`, `OSTYPE`, `PATH`, `PWD`.
  - Kullanıcı değişkenleri kullanıcı tanımlar; küçük harfle yazmak zorunluluk değil alışkanlıktır.
  - Değişkenin değerine `$` ile erişilir (`$USER`). Atamada `=` sağı boş bırakılırsa değişken boş (null) olur. Metin tırnaklı da tırnaksız da atanabilir.
  - Programlar ortam değişkenlerinden yararlanır (ör. Eclipse hangi Java sanal makinesini, Anaconda hangi Python sürümünü kullanacağını bunlardan öğrenir).
  - Kalıcı bir değişken `/etc/environment` dosyasına yazılarak tanımlanabilir; derste bir klasör yolu böyle tanımlanıp `cd` ile kullanıldı.
- Aritmetik işlemler ve okuma
  - `expr` ile toplama, çıkarma, çarpma ve mod alınır. `*` joker karakter olduğu için çarpmada `\*` yazılır.
  - Ters tırnak (backquote) içindeki komut çalıştırılır ve çıktısı yerine konur: `` echo `expr 3 + 4` `` 7 yazar.
  - `read` komutu kullanıcıdan okuma yapar (C'deki `scanf` gibi).
- Eşleştirmeler (joker karakterler) (ekrandan, 00:40:00)
  - `ls *` hepsini, `ls a*` a ile başlayanları, `ls *.py` uzantısı .py olanları, `ls deneme_*.py` belirli kalıba uyanları listeler.
  - `?` tek bir karakterin yerini tutar (`ls ?`, `ls deneme?`).
- Dosyaya yazma ve yönlendirme
  - `>` dosyayı baştan yazar (eski içerik silinir). `>>` dosyanın sonuna ekler (append).
  - `sort` satırları sıralar.
- Pipe ve arama (ekrandan, 00:45:00)
  - `|` (pipe) bir komutun çıktısını sonraki komuta girdi olarak verir.
  - `ps aux` bütün kullanıcıların çalışan proseslerini listeler. `htop` aynı bilgiyi görsel olarak gösterir (Windows'taki görev yöneticisine benzer).
  - `egrep` (grep'in genişletilmiş biçimi) ifadeyi içeren satırları getirir: `egrep 1 deneme2`, `ps aux | egrep root`.

## Hocanın Özellikle Vurguladığı Kısımlar

- `rm -rf` çok tehlikelidir
  - En üst dizinde çalıştırılırsa bütün dosyalar silinir. Klasör silerken çok dikkatli kullanılmalıdır.
- Sunumdan kopyalanan tırnaklar çalışmayabilir
  - Sunumdaki tırnaklar terminalin beklediği düz tırnaklardan farklıdır. Kod sunumdan kopyalanırsa tırnaklar düzeltilmelidir; derste bu yüzden "unexpected EOF while looking for matching" hatası alındı.
- chmod rakamlarının anlamı
  - Neden 7 sorusuyla bitlerin okuma, yazma ve çalıştırma haklarını gösterdiği anlatıldı.
- Pipe'ı bilmek gerekir
  - Unix tabanlı kütüphaneleri ve programları kurarken pipe ve shell komutları sürekli karşıya çıkar; kurulumda çıkan sorunları çözmek için anlamını bilmek gerekir.
- Shell işi kolaylaştırır
  - C'de 100 satır tutan bir işin shell'de çok daha kısa yazılabildiği söylendi. Komutların çok sayıda parametresi vardır, `man` ile incelenmelidir.

## Kısa Tekrar Notları

- Donanım, kernel, shell: shell kernel servislerine erişen kabuk ve programlama dilidir.
- `mkdir`, `cd`, `ls`, `rmdir` (yalnız boş klasör), `touch`, `rm`, `rm -rf`, `mv`, `cp`, `cat`, `nano`.
- `cd ~` home, `cd ..` üst klasör; `ls -a` gizli dosyalar, `ls -l` ayrıntılı liste.
- `sudo useradd`, `usermod`, `userdel`, `groupadd`, `groupdel`.
- `chmod 777`: user, group, others; r = 4, w = 2, x = 1.
- `ls -l` ilk karakteri: `-` dosya, `d` klasör, `l` symlink, `c`, `b`, `p`, `s`, `D`.
- Script: `./ad.sh` ile çalışır, `echo` yazar, `read` okur, `#` açıklama.
- `echo -e` ile `\a`, `\b`, `\n`, `\t`, `\\`.
- Sistem değişkenleri büyük harf (`HOME`, `USER`, `PATH`, `PWD`), değere `$` ile erişilir.
- `expr` ile aritmetik, çarpmada `\*`; ters tırnak komut çıktısını yerine koyar.
- `*` ve `?` joker karakterleri.
- `>` üzerine yazar, `>>` ekler, `sort` sıralar.
- `ps aux | egrep root`: pipe çıktıyı sonraki komuta verir.

## Detaylı Açıklamalar

- Shell'in yeri ve önemi
  - İşletim sisteminin çekirdeği (kernel) dosya, proses, I/O, bellek ve aygıt yönetimini yapar. Kullanıcı bu servislere doğrudan değil, çekirdeği saran kabuk (shell) üzerinden erişir. Shell hem komut yorumlayıcısı hem de bir programlama dilidir. Ubuntu kurulumunda shell hazır gelir. Windows'ta sanal makineye Ubuntu kurulabilir ya da Windows 10'daki Linux alt sistemi kullanılabilir; ancak alt sistemde derste kullanılan bazı yardımcı programlar bulunmayabilir.
- Klasör işlemleri örneği (ekrandan, 00:20:00)
  - Derste bir klasör oluşturuldu, içine girildi, `touch` ile iki dosya oluşturuldu ve `nano` ile birine metin yazılıp `cat` ile okundu. Üst klasöre çıkıp `rmdir` denendiğinde "Directory not empty" hatası alındı. İçerideki dosyalar `rm` ile silinince `rmdir` çalıştı.
  - Dolu klasörü silmek için ikinci bir klasörde `rm rf klasör` yazıldı; seçenek işaretsiz yazıldığı için `rf` bir dosya adı sanıldı ve hata verdi. Doğrusu `rm -rf klasör/` biçimidir: klasörü açıp içindekileri en alttan başlayarak tek tek siler, sonra klasörü kaldırır.
- İzinlerin okunması (ekrandan, 00:25:00)
  - `ls -l` çıktısında `-rwxrwxrwx` gibi bir dizi görülür. İlk karakter türü, sonraki üç üçlü sırayla sahip, grup ve diğerleri için `r`, `w`, `x` haklarını gösterir. Derste haklarında `x` olmayan bir dosyaya `sudo chmod 777` ile bütün haklar verildi, sonra çalıştırma hakkı yalnız bazı aktörlerde kalacak biçimde başka bir mod verildi. <!-- BELİRSİZ: ikinci chmod komutunda verilen rakamlar karelerde görünmüyor. -->
  - 7 ikilikte 111'dir: üç hak birden. Okuma ve çalıştırma 4 + 1 = 5, okuma ve yazma 4 + 2 = 6 olur.
  - Ders sonrası not: slaytta izinler "4 - read, 3 - write, 1 - execute" diye yazıyordu (ekrandan, 00:25:00); yazma hakkının değeri 3 değil 2'dir. Derste sözlü anlatılan 3 bitlik yapı da bunu verir.
- İlk scriptler (ekrandan, 00:30:00)
  - İlk script ekranı temizleyip "hello world" yazdı.
  - "Info echo" scriptinde `clear` sonrası `echo "Merhaba $USER"` kullanıcı adını, `echo "Bugun \c" ; date` tarih ve saati yazar. Script ayrıca oturum açmış kullanıcı sayısını ve `cal` ile ay takvimini yazdırmayı amaçlar. Derste tırnak hatası düzeltildi, ancak takvim çıktısı alınamadı.
  - Ders sonrası not: Bash'te `echo` seçeneksiz kullanılırsa `\c` yorumlanmaz ve ekrana olduğu gibi basılır; karede "Oturum acmis kullanici sayisi : \c" çıktısı bunu gösteriyor. `\c` gibi belirteçler için `echo -e` gerekir.
- Değişkenler (ekrandan, 00:35:00)
  - Slayttaki tabloda sistem değişkenleri ve anlamları vardır: `SHELL` (/bin/bash, shell adı), `COLUMNS` (terminal sütun sayısı), `LINES` (satır sayısı), `HOME` (home klasörü), `USER` (kullanıcı adı), `OSTYPE` (linux-gnu), `PATH`, `PWD` (bulunulan klasör).
  - Değişkenler script içinde `$` ile kullanılır. Derste `$` için "değişken bir pointer'dır, içindeki değere `$` ile erişilir" benzetmesi yapıldı.
  - Değişken scriptinde boş bir değişken, 10 değerli bir değişken ve tırnaklı ve tırnaksız atanmış iki metin değişkeni yazdırıldı; tırnaklı ve tırnaksız metin aynı çıktıyı verdi. `pwd` komutu bulunulan klasörü yazar.
- Aritmetik ve okuma
  - Derste 1 + 2 = 3, 3 × 4 = 12, 2 − 1 = 1 işlemleri ve bir mod işlemi (sonuç 1) gösterildi, ters tırnaklı `expr 3 + 4` ile 7 yazdırıldı. <!-- BELİRSİZ: aritmetik scriptinin satırları ve mod işleminin işlenenleri karelerde yok. -->
  - `read` ile klavyeden okunan değer bir değişkene alınıp ekrana yazdırıldı.
- Dosya işlemleri scripti
  - Script bir klasör oluşturup içine girer, `touch` ile `deneme` dosyası oluşturur, `ls` ile listeler, `mv` ile adını değiştirir; eski adla `ls` artık hata verir çünkü dosya kopyalanmadı, taşındı.
  - Sonra `echo 1 > deneme2` ve `echo 3 > deneme2` ile dosya baştan yazılır (yalnız 3 kalır), `>>` ile sonuna yeni değerler eklenir ve `sort` ile sıralanır. <!-- BELİRSİZ: scriptin tam satırları ve eklenen değerler karede görünmüyor; altyazıda 5 geçiyor. --> Derste script, tırnaklar ve önceden kalan klasör yüzünden hata verdi; düzeltmesi öğrencilere bırakıldı.
- Pipe ve egrep (ekrandan, 00:45:00)
  - `ps aux` bütün prosesleri sütunlar hâlinde listeler. `ps aux | egrep root` yalnız root kullanıcısına ait satırları getirir; eşleşen kısım renkli gösterilir.
  - Derste bir metin dosyasına `abcd`, `1234` ve harf ve rakam içeren başka satırlar yazıldı. `egrep 1 dosya` yalnız içinde 1 geçen satırları, `egrep a dosya` yalnız içinde a geçen satırları getirdi.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
