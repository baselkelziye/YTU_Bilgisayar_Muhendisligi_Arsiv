# Ders 2 Lab Çalışma Özeti: Akış Diyagramında Bitiş Sembolü ve Döngü Bağlantıları

## Genel Konular

- Akış diyagramında bitiş (end) sembolü
  - Bu uygulama saati, önceki derste anlatılan akış diyagramlarıyla ilgili soru-cevap biçiminde geçmiştir.
  - Bir öğrenci, diyagramın sonuna konan küçük üçgen biçimli bitiş işaretinin zorunlu olup olmadığını sormuştur; kitaplarda bu işaretin çoğu zaman kullanılmadığını gözlemlemiştir.
  - Hoca, bu işaretin günümüzde pek kullanılmadığını, isteğe bağlı olduğunu söylemiştir. Özellikle bir bitiş noktası göstermek gerekiyorsa kullanılabilir; gerekmiyorsa konmaması hata sayılmaz.
  - Hoca sembolleri göstermek için elindeki bir algoritma çizim şablonunu kameraya tutmuştur. <!-- BELİRSİZ: Şablon üzerindeki semboller kayıtta yalnız kamerada gösterildi; o anın karesi yok, sembollerin tam listesi aktarılamadı. -->
- Döngü ve koşul bağlantılarının doğruluğu
  - Asıl önemli olan, döngünün çıkışının doğru yere bağlanmasıdır.
  - Öğrenci çizimlerinde sık görülen hatalar: `while` döngüsünün çıkışının alakasız yerlere gitmesi, `if` bloğunun bir kolunun hiçbir yere bağlanmaması ya da beklenmedik bir yere geri bağlanması.

## Hocanın Özellikle Vurguladığı Kısımlar

- Bitiş sembolü isteğe bağlıdır, döngünün bitişi değildir.
  - Sembolün konup konmaması diyagramı yanlış yapmaz; ama döngünün gerçekten bittiğinden ve çıkışının doğru yere bağlandığından mutlaka emin olunmalıdır.
- Diyagram baştan sona gözden geçirilmelidir.
  - Akıştaki bütün yolların doğru aktığı, hiçbir dalın açıkta kalmadığı kontrol edilmelidir.

## Kısa Tekrar Notları

- Akış diyagramının sonundaki bitiş (end) işareti zorunlu değildir; gerekiyorsa kullanılır.
- Döngünün çıkış oku, döngüden sonraki doğru adıma bağlanmalıdır.
- `if` kararının iki kolu da (evet/hayır) bir yere bağlanmalıdır.
- Çizim bitince başlangıçtan sona her yol tek tek izlenerek kontrol edilmelidir.

## Detaylı Açıklamalar

Bu kısa uygulama oturumunda yeni bir konu anlatılmamış, önceki derste işlenen akış diyagramları üzerine gelen bir soru cevaplanmıştır. Soru, diyagramın sonuna konan küçük üçgen biçimli bitiş işaretiyle ilgilidir. Öğrenci kaynak kitaplarda bu işarete pek rastlamadığını, bu yüzden işaret konmadığında diyagramın yanlış sayılıp sayılmayacağını merak etmiştir. Hoca, bu işaretin artık çok kullanılmadığını, bir "end" göstermek gerekiyorsa konabileceğini, gerekmiyorsa konmamasının sorun olmayacağını belirtmiştir.

Hocanın asıl uyarısı sembolden çok akışın doğruluğu üzerinedir. Öğrencilerin çizdiği diyagramlarda bir `while` döngüsünün çıkışının bambaşka yerlere gittiği, bir `if` kararının bir kolunun hiçbir yere bağlanmadığı ya da tutarsız biçimde başka bir noktaya geri bağlandığı görülebilmektedir. Bu yüzden diyagram tamamlandıktan sonra başlangıçtan bitişe kadar akıştaki bütün yolların doğru aktığı tek tek gözden geçirilmelidir.

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
