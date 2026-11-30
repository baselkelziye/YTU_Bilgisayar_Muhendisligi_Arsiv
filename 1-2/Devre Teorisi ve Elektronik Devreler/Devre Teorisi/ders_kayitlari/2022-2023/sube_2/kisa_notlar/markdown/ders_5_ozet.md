# Ders 5 Çalışma Özeti

## Genel Konular

- Doğrusallık (linearity)
  - Bir $f$ fonksiyonu iki özelliği sağlıyorsa doğrusaldır: ölçekleme (homojenlik), yani $f(kx) = k\,f(x)$, ve toplamsallık, yani $f(x_1 + x_2) = f(x_1) + f(x_2)$.
  - Ohm yasası doğrusal bir fonksiyondur: $V = I \times R$. Akım $k$ katına çıkarsa gerilim de $k$ katına çıkar: $k \times I \times R = k \times V$ (ekrandan, 00:15:00).
  - Slayttaki örnek: 1 kΩ'luk dirence bağlı $V_1$ kaynağının DC taramasında akım-gerilim eğrisi orijinden geçen bir doğrudur (ekrandan, 00:15:00).
  - Toplamsallık: aynı $R$ üzerinden geçen iki akım için $V_1 = I_1 R$ ve $V_2 = I_2 R$ ise $(I_1 + I_2)R = V_1 + V_2$ olur.
- Çevre analizi de doğrusallığa dayanır
  - Ortak koldaki direncin gerilimi iki çevre akımının farkıyla yazılır ve açılabilir: $V_3 = 5\,\text{k}\Omega\,(i_1 - i_2) = 5\,\text{k}\Omega\, i_1 - 5\,\text{k}\Omega\, i_2$ (ekrandan, 00:20:00).
  - Bu açılım, her akımın etkisinin ayrı ayrı yazılıp toplanabildiğini, yani doğrusallığın zaten kullanıldığını gösterir.
- Doğrusal olmayan büyüklükler ve elemanlar
  - Güç doğrusal değildir: $P = I^2 R = V^2/R$. Akım $k$ katına çıkınca güç $k^2$ katına çıkar.
  - Doğrusal elemanlar: direnç, kondansatör, bobin, bağımsız gerilim ve akım kaynakları, doğrusal bir büyüklükle kontrol edilen bağımlı kaynaklar.
  - Doğrusal olmayan elemanlar: diyot, transistör, doğrusal olmayan bir büyüklükle kontrol edilen bağımlı kaynaklar.
  - Diyot belli bir eşik geriliminin altında akım geçirmez, eşik aşılınca akım hızla (üstel biçimde) artar. Akımı gerilimin fonksiyonu olarak bir doğru denklemiyle yazmak mümkün değildir (ekrandan, 00:30:00).
- Doğrusallıkla gerçek değeri bulma (orantı yöntemi)
  - Çıkıştaki akım ya da gerilim için bir değer (örneğin 1 A) varsayılır, devre geriye doğru çözülür, bulunan kaynak değeri gerçek kaynak değeriyle karşılaştırılır. Aradaki oran, bütün akım ve gerilimleri aynı oranda ölçekler.
- Süperpozisyon (toplamsallık ilkesi)
  - Birden çok bağımsız kaynaklı doğrusal devrede bir koldaki akım ya da gerilim, her bağımsız kaynağın tek başına oluşturduğu katkıların cebirsel toplamıdır.
  - Gerilim kaynağı devre dışı bırakılırken kısa devre, akım kaynağı devre dışı bırakılırken açık devre yapılır.
  - Bağımlı kaynaklar hiçbir zaman devreden çıkarılmaz.
  - İlk alt devrede belirlenen akım yönleri ve dirençlerin $+/-$ işaretleri sonraki alt devrelerde değiştirilmez; sonuçlar işaretleriyle not edilip toplanır.
- Kaynak dönüşümü (source transformation)
  - Seri-paralel birleştirme ve Y-Δ dönüşümü gibi bir sadeleştirme aracıdır. Temeli eşdeğerliktir: eşdeğer devrenin $v$-$i$ karakteristiği asıl devreyle aynıdır (ekrandan, 01:30:00).
  - Seri dirençli bir gerilim kaynağı $v_s$ ile aynı değerde paralel dirençli bir akım kaynağı $i_s = v_s/R$ birbirine dönüştürülebilir.
  - Gerçek gerilim kaynağı ideal kaynak ile seri bir iç dirençle, gerçek akım kaynağı ideal kaynak ile paralel bir iç dirençle modellenir (ekrandan, 01:35:00).

## Hocanın Özellikle Vurguladığı Kısımlar

- Süperpozisyon önemli bir konudur
  - Hoca bu konunun ara sınavlarda da sorulduğunu, çok önemli olduğunu söyledi.
- Kaynakları çıkarma kuralı
  - Gerilim kaynağı kısa devre, akım kaynağı açık devre yapılır. Bu iki kural süperpozisyonda her zaman uygulanır.
- Bağımlı kaynak çıkarılmaz
  - Bağımlı kaynak doğrusal olsa bile süperpozisyonda devreden çıkarılmaz, her alt devrede kalır. Kontrol eden büyüklük de her alt devrede kendi değeriyle ($i_o'$, $i_o''$ gibi) yazılır.
- Polarite sabit kalır
  - İlk alt devrede seçilen akım yönleri ve gerilim işaretleri değiştirilirse alt devre sonuçları toplanamaz. Negatif çıkan değerler işaretleriyle toplanır; gerçek yön en sonda yorumlanır.
- Çevre denklemlerinde işaret
  - Ortak koldaki direncin terimi $i_1 - i_2$ ya da $i_2 - i_1$ biçiminde yazılabilir, ama işaret seçilen polariteye uygun olmalıdır. Sorulan akımın yönü çevre akımının tersiyse ($I_o$ yukarı doğru gibi) sonuç ters işaretle alınır.
- Denklemleri kâğıda yazarak çalışmak
  - KVL ve KCL denklemlerini düzgün kurabilmek ilerideki bütün konuların temelidir. Slayttaki sorular cevaba bakmadan kâğıt üzerinde çözülmelidir.

## Kısa Tekrar Notları

- Doğrusallık = homojenlik + toplamsallık.
- $V = IR$ doğrusal; $P = I^2R$ doğrusal değil.
- Diyot ve transistör doğrusal değil; R, L, C ve bağımsız kaynaklar doğrusal.
- Orantı yöntemi: çıkış değerini varsay, kaynağı geriye doğru bul, gerçek kaynakla oranla.
- Süperpozisyon: her bağımsız kaynak için ayrı alt devre; gerilim kaynağı kısa devre, akım kaynağı açık devre; bağımlı kaynak kalır; sonuçlar cebirsel olarak toplanır.
- Alt devrelerde akım yönleri ve polariteler değişmez.
- Kaynak dönüşümü: $v_s = i_s R$; seri $R$'li gerilim kaynağı ↔ paralel $R$'li akım kaynağı.
- Akım kaynağının ok yönü, dönüşümde gerilim kaynağının $+$ ucunu belirler (ok hangi uca doğruysa $+$ o uçtadır).

## Detaylı Açıklamalar

- Doğrusallık ve süperpozisyonun ilişkisi
  - Süperpozisyon, doğrusallığın toplamsallık özelliğinin devreye uygulanmasıdır. Bir girdi $x = x_1 + x_2$ biçiminde parçalara ayrılıp her parça ayrı ayrı uygulandığında elde edilen çıktıların toplamı, $x$'in tamamı uygulandığındaki çıktıya eşittir. Devrede girdiler bağımsız kaynaklardır; her kaynak tek başına bırakılarak çözülür ve sonuçlar toplanır.
- Ders içi çevre analizi örneği (ekrandan, 00:40:00 - 00:50:00)
  - Devre: sol çevrede 6 Ω, üstte 2 Ω (üzerindeki gerilim $v_x$), iki çevrenin ortak kolunda 4 Ω ile $v_s$ kaynağı, sağ çevrede üstte 8 Ω, sağ kolda 4 Ω ve $3v_x$ değerli bağımlı gerilim kaynağı. $I_o$ sağ koldaki 4 Ω'dan aşağı doğru akar.
  - Denklemler: $12i_1 - 4i_2 + v_s = 0$ ve $-4i_1 + 16i_2 - 3v_x - v_s = 0$, $v_x = 2i_1$ ile $-10i_1 + 16i_2 - v_s = 0$.
  - Toplanınca $2i_1 + 12i_2 = 0 \Rightarrow i_1 = -6i_2$, yerine konunca $i_2 = v_s/76$.
  - $I_o = i_2$: $v_s = 12$ V için $12/76 \approx 0{,}158$ A, $v_s = 24$ V için $24/76 \approx 0{,}316$ A (python ile doğrulandı).
  - Bu devre bir süperpozisyon sorusu değildir; bağımlı kaynak olduğu için çevre analiziyle çözülür.
- Orantı yöntemi örneği (ekrandan, 00:55:00)
  - $I_s = 15$ A'lik akım kaynaklı merdiven devresinde sağdaki 5 Ω'dan geçen $I_o = 1$ A varsayılır. Seri 3 Ω + 5 Ω üzerinde 8 V oluşur; paralel 4 Ω'da $I_1 = 2$ A akar; $I_2 = 3$ A; 2 Ω'da 6 V düşer, $V_2 = 8 + 6 = 14$ V; 7 Ω'da $I_3 = 2$ A; $I_4 = 5$ A.
  - Gerçek kaynak 15 A, varsayımla bulunan 5 A'in 3 katıdır. Bu yüzden bütün değerler 3 ile çarpılır ve gerçek $I_o = 3$ A olur.
- Süperpozisyon örneği: üç kaynaklı devre (ekrandan, 01:00:00 - 01:10:00)
  - Devre: 3 V kaynak, seri $R_1 = 50$ Ω, düğümden toprağa $R_3 = 20$ Ω, düğümden sağdaki düğüme 2 A akım kaynağı ve ona paralel $R_2 = 30$ Ω, sağdaki düğümden toprağa 1 A akım kaynağı.
  - Alt devre 1 (yalnız 3 V): $I_1 = I_3 = 3/70 \approx 0{,}0429$ A, $V_1 = 2{,}14$ V, $V_3 = 0{,}857$ V (gerilim bölücü).
  - Alt devre 2 (yalnız 1 A): $R_{eq} = R_2 + R_1 \parallel R_3 = 44{,}3$ Ω; $I_2 = -1$ A (yön soruda verilenin tersine seçildi); $V_2 + V_3 = -44{,}3$ V; $V_3 = -14{,}3$ V; $I_3 = -0{,}714$ A; $V_1 = 14{,}3$ V; $V_2 = -30$ V; $I_1 = 0{,}286$ A.
  - Alt devre 3 (yalnız 2 A): 2 A'in tamamı $R_2$ üzerinden geri döner: $I_2 = 2$ A, $V_2 = 60$ V. $R_1$ ve $R_3$ farklı değerde olup aynı akımı taşıdığı ve KVL $V_1 + V_3 = 0$ gerektirdiği için $I_1 = I_3 = 0$, $V_1 = V_3 = 0$.
  - Sonuçlar alt devreler boyunca toplanır. Örneğin $V_3 = 0{,}857 - 14{,}3 + 0 \approx -13{,}4$ V, $I_3 \approx -0{,}671$ A; negatif işaret, $I_3$'ün gerçek yönünün başta seçilenin tersi olduğunu gösterir (düğüm analiziyle python'da doğrulandı).
- Süperpozisyon örneği: bağımlı kaynaklı devre (ekrandan, 01:20:00 - 01:25:00)
  - 4 A akım kaynağı, 20 V gerilim kaynağı ve $5i_o$ bağımlı gerilim kaynağı vardır. Alt devre 1'de 20 V kısa devre edilir: $i_o' = 52/17$ A. Alt devre 2'de 4 A açık devre edilir: $i_o'' = -60/17$ A.
  - $i_o = i_o' + i_o'' = -8/17 \approx -0{,}4706$ A (python ile doğrulandı).
- Kaynak dönüşümü örneği (ekrandan, 01:40:00)
  - 3 A ‖ 4 Ω → 12 V ile seri 4 Ω; 4 Ω + 2 Ω = 6 Ω; 12 V ile seri 6 Ω → 2 A ‖ 6 Ω; 12 V ile seri 3 Ω → 4 A ‖ 3 Ω.
  - 2 A aşağı ve 4 A yukarı birleşince net 2 A yukarı; 6 Ω ‖ 3 Ω = 2 Ω.
  - Akım bölücü: $i = \dfrac{2}{2+8}(2) = 0{,}4$ A, $v_o = 8i = 3{,}2$ V (python ile doğrulandı).

* **Not:** İsterseniz bu dersin altyazı (.srt) dosyasını Gemini Notebook gibi bir yapay zeka aracına yükleyerek ders hakkında daha detaylı soru-cevaplar yapabilir ve dersi verimli çalışabilirsiniz.
