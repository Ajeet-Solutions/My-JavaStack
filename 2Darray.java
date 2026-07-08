public class twoDarray{

public static void main(Sring[] args){

int[] n = {11,22,33,44,50};
int[] m = {10,20,30,40,50};

int idx = 0;
int[][] arr = new int[n][m];
for(int i = 0; i < n.length; i++){

for(int j = 0; j < m.length; j++){

arr[n][m] = idx;
}

}
for(int i = 0; i < n.length; i++){

for(int j = 0; j < m.length; j++){
System.out.print(arr[i][j]);
}
}

System.out.println();

}




}