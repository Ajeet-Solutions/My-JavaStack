public class selection{

public static void main(String[] args){

int[] arr = {10,15,9,4,2};
for(int i = 0; i < arr.length; i++){
int max_idx = i;
for(int j = i + 1; j< arr.length; j++){
if(arr[j] < arr[max_idx]){
max_idx = j;
}

}

int temp = arr[i];
arr[i] = arr[max_idx];
arr[max_idx] = temp;

}
for(int num:arr){
System.out.println(num);
}




}



}