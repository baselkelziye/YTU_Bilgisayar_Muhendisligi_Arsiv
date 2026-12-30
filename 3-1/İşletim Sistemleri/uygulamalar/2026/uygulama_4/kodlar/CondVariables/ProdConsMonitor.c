#include <stdio.h>
#include <pthread.h>
#include <stdlib.h>
#include <unistd.h>

#define SIZE 10 // Tampon boyutu
int buffer[SIZE]; // Tampon (ortak kaynak)
int in = 0; // Üreticinin ekleme pozisyonu
int out = 0; // Tüketicinin alma pozisyonu

// Monitor yapisi
typedef struct Monitor {
    pthread_mutex_t mutex;       // Kaynaga erisim kontrolü için mutex
    pthread_cond_t not_full;     // Tampon doluyken üreticiyi bekletmek için kosul
    pthread_cond_t not_empty;    // Tampon bosken tüketiciyi bekletmek için kosul
} Monitor;

Monitor monitor; // Monitor nesnesi

// Monitor içindeki kaynak islemleri
void produce(int item) {
    pthread_mutex_lock(&monitor.mutex); // Monitor'ün kilidini al

    // Tampon doluysa bekle
    while ((in + 1) % SIZE == out) {
        pthread_cond_wait(&monitor.not_full, &monitor.mutex);
    }

    // Üretilen ögeyi tampona ekle
    buffer[in] = item;
    printf("Üretici: %d ekledi\n", item);
    in = (in + 1) % SIZE;

    // Tüketiciyi uyandir
    pthread_cond_signal(&monitor.not_empty);

    pthread_mutex_unlock(&monitor.mutex); // Monitor'ün kilidini birak
}

int consume() {
    pthread_mutex_lock(&monitor.mutex); // Monitor'ün kilidini al

    // Tampon bossa bekle
    while (in == out) {
        pthread_cond_wait(&monitor.not_empty, &monitor.mutex);
    }

    // Tampondan ögeyi al
    int item = buffer[out];
    printf("Tüketici: %d tüketti\n", item);
    out = (out + 1) % SIZE;

    // Üreticiyi uyandir
    pthread_cond_signal(&monitor.not_full);

    pthread_mutex_unlock(&monitor.mutex); // Monitor'ün kilidini birak
    return item;
}

// Üretici thread fonksiyonu
void* producer(void* arg) {
    while (1) {
        int item = rand() % 100; // Rastgele bir sayi üret
        produce(item);          // Monitor üzerinden üretim islemi
        sleep(1);               // Biraz bekle
    }
    return NULL;
}

// Tüketici thread fonksiyonu
void* consumer(void* arg) {
    while (1) {
        int item = consume();   // Monitor üzerinden tüketim islemi
        sleep(1);               // Biraz bekle
    }
    return NULL;
}

int main() {
    pthread_t prod, cons;

    // Monitor'ü baslat
    pthread_mutex_init(&monitor.mutex, NULL);
    pthread_cond_init(&monitor.not_full, NULL);
    pthread_cond_init(&monitor.not_empty, NULL);

    // Üretici ve tüketici thread'lerini baslat
    pthread_create(&prod, NULL, producer, NULL);
    pthread_create(&cons, NULL, consumer, NULL);

    // Thread'lerin bitmesini bekle
    pthread_join(prod, NULL);
    pthread_join(cons, NULL);

    // Monitor kaynaklarini serbest birak
    pthread_mutex_destroy(&monitor.mutex);
    pthread_cond_destroy(&monitor.not_full);
    pthread_cond_destroy(&monitor.not_empty);

    return 0;
}

