#include <mpi.h>
#include <stdio.h>
int main(int argc, char *argv[])
{
    int rank, size;
    int array[10] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    int localSum = 0, totalSum = 0;
    MPI_Init(&argc, &argv);
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);
    MPI_Comm_size(MPI_COMM_WORLD, &size);
    int chunk = 10 / size;
    int start = rank * chunk;
    int end = (rank == size - 1) ? 10 : start + chunk;
    for (int i = start; i < end; i++)
    {
        localSum += array[i];
    }
    printf("Process %d intermediate sum: %d\n", rank, localSum);
    MPI_Reduce(&localSum, &totalSum, 1, MPI_INT, MPI_SUM, 0, MPI_COMM_WORLD);
    if (rank == 0)
    {
        printf("Final sum: %d\n", totalSum);
    }
    MPI_Finalize();
    return 0;
}