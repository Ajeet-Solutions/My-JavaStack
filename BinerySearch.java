public class BinerySearch{

public static void main(String[] args){

int[] arr = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};
int high = arr.length - 1;
int low = 0;
int key = 15;
boolean found = false;



while(low <= high){

int mid = low + (high - low) / 2;

if(arr[mid] == key){
System.out.println("Key Match ...."+mid);
found = true;
break;
}
else if(arr[mid] < key){
low = mid+1;
}
else{
high = mid - 1; 

}


}
if(!found){
System.out.println("Element Not Found.....!");
}

}

}