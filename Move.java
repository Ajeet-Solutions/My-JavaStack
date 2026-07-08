import java.util.Arrays;

public class Move{

public static void moveZerotofont( int arr[]){

int n = arr.length;
int insPos = n-1;

for(int i = n-1; i >= 0; i--){
if(arr[i] != 0){
arr[insPos] = arr[i];
insPos --;

}

}

while (insPos >= 0){
arr[insPos] = 0;
insPos--;
}
}

public static void main(String[] args){

int arr[] = {1,0,2,0,3};

System.out.println("Origenal Array :"+ Arrays.toString(arr));

moveZerotofont(arr);
System.out.println("Move Zero :"+Arrays.toString(arr));

}


}