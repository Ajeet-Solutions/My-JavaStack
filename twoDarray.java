public class twoDarray{

public static void main(String[] args){

int n = 3;
int m = 4;

int idx = 0;
int[][] arr = new int[n][m];
for(int i = 0; i < n; i++){

for(int j = 0; j < m; j++){

arr[i][j] = idx;
idx++;
}

}
for(int i = 0; i < n; i++){

for(int j = 0; j < m; j++){
System.out.print(arr[i][j] + " ");
}
}

System.out.println();

}




}