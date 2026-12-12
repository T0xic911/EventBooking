package booking;

public class BookingItem{
private int quantity;
private Event event;
public BookingItem(int quantity,Event event){
this.quantity = quantity;
this.event = event; 
}
public void setEvent(String Event){
    this.event = event;
}
public Event getEvent(){
    return event;
}
public void setQuantity(int quantity){
    this.quantity = quantity;
}
public int getQuantity(){
    return quantity;
}
}