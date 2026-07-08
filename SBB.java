public class SBB{

public static void main(String[] args){

String s  = "java ....";
s.concat("Sutra");

StringBuffer sbuffer = new StringBuffer("JAVA...");
sbuffer.append("Sutra ....");

StringBuilder sbuilder = new StringBuilder("java");
sbuilder.append("Sutra....");

System.out.println("Buffer: "+sbuffer +"| Builder: "+sbuilder);



}


}