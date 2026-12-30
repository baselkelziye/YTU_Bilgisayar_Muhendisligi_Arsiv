#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>
#include <stdlib.h>
#include <unistd.h>

#define SIZE 10 // Tampon boyutu
int buffer[SIZE]; // Paylasilan tampon
int in = 0; // Üreticinin ekleme pozisyonu
int out = 0; // Tüketicinin alma pozisyonu

// Semaforlar
sem_t empty; // Tampondaki bos yer sayisini tutar
sem_t full;  // Tampondaki dolu yer sayisini tutar
sem_t mutex; // Tampona erisim için ikili semafor

// Üretici fonksiyonu
void* producer(void* arg) {
    while (1) {
        int item = rand() % 100; // Rastgele bir veri üret

        sem_wait(&empty); // Bos yer var mi kontrol et
        sem_wait(&mutex); // Tampona erisim hakki al

        // Tampona veri ekle
        buffer[in] = item;
        printf("Üretici: %d ekledi\n", item);
        in = (in + 1) % SIZE; // Ekleme pozisyonunu güncelle

        sem_post(&mutex); // Tampona erisimi birak
        sem_post(&full);  // Dolu yer sayisini artir

        //sleep(1); // Biraz bekle
    }
    return NULL;
}

// Tüketici fonksiyonu
void* consumer(void* arg) {
    while (1) {
        sem_wait(&full);  // Dolu yer var mi kontrol et
        sem_wait(&mutex); // Tampona erisim hakki al

        // Tampondan veri al
        int item = buffer[out];
        printf("Tüketici: %d tüketti\n", item);
        out = (out + 1) % SIZE; // Alma pozisyonunu güncelle

        sem_post(&mutex); // Tampona erisimi birak
        sem_post(&empty); // Bos yer sayisini artir

        //sleep(1); // Biraz bekle
    }
    return NULL;
}

int main() {
    pthread_t prod, cons;

    // Semaforlari baslat
    sem_init(&empty, 0, SIZE);  // Baslangiçta tampon tamamen bos
    sem_init(&full, 0, 0);      // Baslangiçta tampon tamamen bos
    sem_init(&mutex, 0, 1);     // Mutex için ikili semafor

    // Üretici ve tüketici is parçaciklarini baslat
    pthread_create(&prod, NULL, producer, NULL);
    pthread_create(&cons, NULL, consumer, NULL);

    // Is parçaciklarinin bitmesini bekle
    pthread_join(prod, NULL);
    pthread_join(cons, NULL);

    // Semaforlari yok et
    sem_destroy(&empty);
    sem_destroy(&full);
    sem_destroy(&mutex);

    return 0;
}

