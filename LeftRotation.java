public class LeftRotation{

public static void main(String[] args){

int[] arr = {2,4,5,6,7,8,9};
int n = arr.length;

// pahle element ko safe rakh liya hai.
int temp = arr[0];

// loop cahlow baki element ko kishkane ke liye..

for(int i = 0; i < n-1; i++){
arr[i] = arr[i + 1];
}

// safekiye huwe pahle element ko akhir me dall do.. 
arr[n -1] = temp;

for(int leftr : arr){
System.out.print(" "+ leftr+ " ");
}
}

}