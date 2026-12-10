class Person{
    int id;
    String name;
    int age;
    
    static int count;
    static{
        count=0;
    }

        Person(int id,String name,int age){
        this.id=id;
        this.name=name;
        this.age=age;
        count++;
    }
    void displayInfo(){
        System.out.println("id: "+ id+", name: "+name+", age: "+age);
    }
    class Main{
        public static void main(String[] args){
            Person p1=new Person(1,"latha",22);
            Person p2=new Person(2,"pradeep",23);
            Person p3=new Person(3,"divya",24);
            System.out.println("Total person count: "+Person.count);
            p1.displayInfo();
            p2.displayInfo();
            p3.displayInfo();
        }
    }
}