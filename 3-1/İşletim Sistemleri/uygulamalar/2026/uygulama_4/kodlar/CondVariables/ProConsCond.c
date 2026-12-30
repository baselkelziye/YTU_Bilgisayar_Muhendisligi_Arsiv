#include <stdio.h>
#include <pthread.h>
#include <stdlib.h>
#include <unistd.h>

#define SIZE 10 // Dizi boyutu
int buffer[SIZE]; // Ortak dizi
int in = 0; // Üreticinin ekleme pozisyonu
int out = 0; // Tüketicinin alma pozisyonu

pthread_mutex_t mutex; // Mutex kilidi
pthread_cond_t full;   // Dizi dolu olduðunda bekletmek için
pthread_cond_t empty;  // Dizi boþ olduðunda bekletmek için

// Üretici fonksiyonu
void* producer(void* arg) {
    while (1) {
        int item = rand() % 100; // Rastgele bir sayý üret

        pthread_mutex_lock(&mutex); // Mutex kilidi al

        // Dizi doluysa bekle
        while ((in + 1) % SIZE == out) {
            pthread_cond_wait(&full, &mutex);
        }

        // Üretilen sayýyý diziye ekle
        buffer[in] = item;
        printf("Uretici: %d ekledi\n", item);
        in = (in + 1) % SIZE; // Ekleme pozisyonunu güncelle

        // Tüketiciyi uyandýr
        pthread_cond_signal(&empty);

        pthread_mutex_unlock(&mutex); // Mutex kilidini serbest býrak
        //sleep(1); // Biraz bekle
    }
}

// Tüketici fonksiyonu
void* consumer(void* arg) {
    while (1) {
        pthread_mutex_lock(&mutex); // Mutex kilidi al

        // Dizi bossa bekle
        while (in == out) {
            pthread_cond_wait(&empty, &mutex);
        }

        // Diziden bir öðe tüket
        int item = buffer[out];
        printf("Tüketici: %d tüketti\n", item);
        out = (out + 1) % SIZE; // Alma pozisyonunu güncelle

        // Üreticiyi uyandýr
        pthread_cond_signal(&full);

        pthread_mutex_unlock(&mutex); // Mutex kilidini serbest býrak
        sleep(1); // Biraz bekle
    }
}

int main() {
    pthread_t prod, cons;

    // Mutex ve koþul deðiþkenlerini baþlat
    pthread_mutex_init(&mutex, NULL);
    pthread_cond_init(&full, NULL);
    pthread_cond_init(&empty, NULL);

    // Üretici ve tüketici thread'lerini baþlat
    pthread_create(&prod, NULL, producer, NULL);
    pthread_create(&cons, NULL, consumer, NULL);

    // Thread'lerin bitmesini bekle
    pthread_join(prod, NULL);
    pthread_join(cons, NULL);

    // Mutex ve koþul deðiþkenlerini yok et
    pthread_mutex_destroy(&mutex);
    pthread_cond_destroy(&full);
    pthread_cond_destroy(&empty);

    return 0;
}

