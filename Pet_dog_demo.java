class Dog{
    String name;
    int age;
    String breed;
    Dog(String name,int age,String breed){
        this.name=name;
        this.age=age;
        this.breed=breed;
    }

    void spin(){
        System.out.println(this.name+" is a dog. It spin around its master");
    }
    void run(){
        System.out.println(this.name+" is a dog. It can run so fast");
    }
    void displaydoginfo(){
        System.out.println("name : "+this.name);
        System.out.println("age :"+this.age);
        System.out.println("breed : "+this.breed);
    }
}
public class Pet_dog_demo {
    public static void main(String[] args) {
        Dog d1=new Dog("minto",1,"bulldog");
        d1.displaydoginfo();

    }
}