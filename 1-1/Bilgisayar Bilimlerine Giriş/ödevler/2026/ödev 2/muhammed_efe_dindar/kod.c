#include <stdio.h>

int main () {
    char Hamdna[301];
    char motif[21];
    char Islenmisdna[301];
    char x;
    int sayA = 0, sayC = 0, sayT = 0, sayG = 0;
    int i = 0, check = 1, k = 0, HataS = 0, HamdnaUzunluk = 0, motifUzunluk = 0, IslenmisdnaUzunluk = 0, eslesmeSayisi = 0, ilkEslesme = -1;
    // Hamdna nın alınnması
    while (i <300 && check ==1) {
        x = getchar();
        if (x == '\n')
            check = 0;
        else {
            Hamdna[i] = x;
            HamdnaUzunluk++;
        }
        i++;
    }
    Hamdna[HamdnaUzunluk] = '\0';

    for (i = 0; i < HamdnaUzunluk; i++) {
        x = Hamdna[i];
        if (x == 'a' || x == 'A') {
            x = 'A';
            Islenmisdna[k] = x;
            k++; sayA++;
        }
        else if (x == 't' || x == 'T') {
            x = 'T';
            Islenmisdna[k] = x;
            k++; sayT++;
        } 
        else if (x == 'g' || x == 'G') {
            x = 'G';
            Islenmisdna[k] = x;
            k++; sayG++;
        }
        else if (x == 'c' || x == 'C') {
            x = 'C';
            Islenmisdna[k] = x;
            k++; sayC++;
        }
        else {
            HataS++;
        }
    }
    Islenmisdna[k] = '\0';
    IslenmisdnaUzunluk = k;
    //motif alınması
    i = 0; check = 1;
    while (i <20 && check == 1) {
        x = getchar();
        if (x == '\n')
            check = 0;
        else {
            motif[i] = x;
            motifUzunluk++;
        }
        i++;
    }
    motif[motifUzunluk] = '\0';
    //motif aranması
    for (i = 0; i <= IslenmisdnaUzunluk - motifUzunluk; i++) {
        int eslesme = 1;
        for (k = 0; k < motifUzunluk; k++) {
            if (Islenmisdna[i + k] != motif[k])
            eslesme = 0;
        }
        if (eslesme == 1) {
            eslesmeSayisi++;
            if (ilkEslesme == -1) {
                ilkEslesme = i;
            }
        }
    }
    //son
    printf("Temizlenmis Saf DNA Dizisi: %s \n", Islenmisdna);
    printf("Temizlenen Hatali Karakter Sayisi: %d \n", HataS);
    if (eslesmeSayisi > 0)
        printf("Motif Arama Sonucu: %s motifi saf dizide %d defa bulundu, Ilk bulunma: %d\n", motif, eslesmeSayisi, ilkEslesme + 1);
    else 
        printf("Motif Arama Sonucu: %s motifi saf dizide bulunamadi.\n", motif);
    //baskın baz belirlenmesi
    int MaxBaz = sayA;
    if (sayT > MaxBaz)
        MaxBaz = sayT;
    if (sayG > MaxBaz)
        MaxBaz = sayG;
    if (sayC > MaxBaz)
        MaxBaz = sayC;
    
    printf("Baz Dagilimi ve Baskin Baz: A: %d, T: %d, G: %d, C: %d (Baskin Baz: ", sayA, sayT, sayG, sayC);
    int yazildi = 0;
    if (MaxBaz > 0) {
        if (MaxBaz == sayA) {
            printf("A");
            yazildi = 1;
        }
        if (sayT == MaxBaz) {
            if (yazildi == 1) 
                printf(" veya ");
            printf("T");
            yazildi = 1;
        }
        if (sayG == MaxBaz) {
            if (yazildi == 1) 
                printf(" veya ");
            printf("G");
            yazildi = 1;
        }
        if (sayC == MaxBaz) {
            if (yazildi == 1) 
                printf(" veya ");
            printf("C");
        }
    } 
    else 
    printf("Yok");

    printf(")\n");
return 0;
}
