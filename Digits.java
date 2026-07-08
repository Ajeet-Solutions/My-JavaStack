public class Digits {

public static void main(String[] args){


int[] arr={10,222,322};
for(int i = 0; i < arr.length; i++){

int d = 0;
int cn = arr[i];
while(cn > 0){

d++;
cn = cn / 10;
}
System.out.println(d);

}

}


}