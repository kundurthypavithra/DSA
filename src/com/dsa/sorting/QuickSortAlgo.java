package com.dsa.sorting;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class QuickSortAlgo {
    public static int partition(int[] arr, int low, int high){
        int trap = arr[high];
        int i = low-1;

        for(int j = low; j<high; j++){
           if(arr[j] <= trap){
               i++;
               int temp = arr[i];
               arr[i] = arr[j];
               arr[j] = temp;
           }
        }

        int temp = arr[i+1];
        arr[i+1]  = arr[high];
        arr[high] = temp;

        return( i+1);
    }

    public static void quickSort(int[] arr, int low, int high){
        if(low<high) {
            int trapIndex = partition(arr, low, high);
            quickSort(arr, low, trapIndex - 1);
            quickSort(arr, trapIndex + 1, high);
        }
    }

    public static void main(String[] args) {
        int[] arr = {64, 34, 22, 1, 8, 7, 4, 2, 5};
        quickSort(arr, 0, arr.length-1);

        for(int p : arr){
            System.out.print(p + ", ");
        }
    }
}