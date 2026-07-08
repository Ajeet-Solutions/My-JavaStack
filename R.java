public class R{

public static void main(String[] args){

int[] arr ={10,20,30,40,50};
int temp = arr[0];
for(int i = 1; i < arr.length-1; i++){
arr[i-1] = arr[i];
}
arr[i].length - 1 = temp;
System.out.println(arr[i]);

}


}