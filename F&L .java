public class FandL {

public class ff(int[] arr, int key){
int low = 0, high = arr.length-1;
int ans = -1 ;

while(low <= high){

int mid = low +(high - low) / 2;
if(arr[mid] == key){

ans = mid;
high = mid- 1;
}
else if(arr[mid] < key){

low = mid + 1;
}
else{

high = mid - 1;
}

}

return ans; 


}

public class fe(int[] arr, int key){

int low = 0, high = arr.;ength-1;
int ans = -1; 

while(low <= high){

int mid = low + (high - low) / 2;

if(arr[mid] == key){

ans = mid; 
low = mid + 1;

}
else if(arr[mid] < key){

low = mid + 1;
}
else{

high = mid - 1; 
}

}
return ans;

}
 
 



public static void main(String[] args){

int arr = {1,2,3,3,3,3,3,4};
int key = 5;

int first = ff(arr,key);
int last = fe(arr,key);
System.out.println("first Occurrence . "+ff);
System.out.println("Last Occurrence .."+fe);

}


}