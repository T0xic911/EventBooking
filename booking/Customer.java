package booking;

public class Custmer{
private String name;
private String email;
private int phone;
 public Custmer(String name , String email , int phone){
    this.name =name;
    this.email=email;
    this.phone=phone;
 }
public void setName(String name){
    this.name=name;
}
public String getName (){
    return name;
}
public void setEmail (String email){
    this.email=email;
}
public String getEmail(){
    return email;
}
public void setPhone(int phone){
    this.phone=phone;
}
public int getPhone(){
    return phone;
}
}