public class SPD{

public static void main(String[] args){

String s1 = "Ajeet";
String s2 = "Ajeet";

String s3 = new String("Ajeet");

System.out.println(s1 == s2);
System.out.println(s1 == s3);

s1.concat("Developer");
System.out.println(s1);

}


}