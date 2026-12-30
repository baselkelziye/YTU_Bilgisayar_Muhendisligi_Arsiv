#include <sys/types.h>
#include <sys/ipc.h>
#include <sys/shm.h>
#include <stdio.h>
#include <semaphore.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <unistd.h>
#include <stdlib.h>
#include <sys/time.h>

#define SHMSZ 27
char SEM_NAME[]= "vik";


   
int main()  {

  int i=0;
  sem_t *bin_sem;
  
  struct timeval t0;
  struct timeval t1;
  float elapsed;

  //create & initialize semaphore
  bin_sem = sem_open(SEM_NAME,O_CREAT,0644,1);
  if(bin_sem == SEM_FAILED)  {
      perror("unable to create semaphore");
      sem_unlink(SEM_NAME);
      exit(-1);
  }

  while(i<10)  {

	sem_wait(bin_sem);
        gettimeofday(&t0, 0);
	printf("Process A enters the critical section at %ld \n",(t0.tv_sec*1000+t0.tv_usec/1000)%10000000);
	long sum = 0;
	for (long j = 0; j<100000000; j++){
		sum+=j;
		}
        gettimeofday(&t1, 0);
	printf("Process A leaves the critical section at %ld \n",(t1.tv_sec*1000+t1.tv_usec/1000)%10000000);
	
	sem_post(bin_sem);
	i++;
	sleep(2);
  }
  sem_close(bin_sem);
  sem_unlink(SEM_NAME);


  exit(0);
}
