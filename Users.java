class User{

private String username;
private String email;

public User(String username, String email){

this.username = username;
this.email = email;
}
public void display(){
System.out.println("userName :" +username+ "| email : " +email);
}

}




public class Users{

public static void main(String[] args){

User user1 = new User("Ajeet Singh", "ajeet@example.com");
        User user2 = new User("Deepak Singh", "deepak@example.com");

        user1.display();
        user2.display();

}

}