public class rightrotationO{

public class static void main(String[] args){

int[] arr = {3,4,5,6,7,8};
int temp = arr.length-1;

for(int i = arr.length-1; i > 0; i--){
arr[i] = arr[i -1];

}
arr[0] = temp;
System.out.println(arr);

}



}