package syncronization;

public class Restaurant {
int value = 0;
boolean isValueEmpty=true;
synchronized void put(int x) {
    if(isValueEmpty==false){
        try{
        wait();
        }catch(InterruptedException e){
    e.printStackTrace();
        }
    }else{
    this.value = x;
    System.out.println("Produced value is:" + value);
    isValueEmpty=false;
    notify();
    }
}
synchronized void get() {
    if(isValueEmpty==true){
        try {
            wait();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }else{
    System.out.println("Consumed value is:" + value);
    isValueEmpty=true;
    notify();
    }
}
}