package DSA;
/*
class vehicle{
    void start() {
        System.out.println("Vehicle is good condition");
    }
}
    class car extends vehicle{
        void drive(){
            System.out.println("car is driving");
        }
    }
    class vehi{
    public static void main(String[] args){
         car ca = new car ();
         ca.start();
         ca.drive();
    }
}



class person{
    void display(){
        System.out.println("I am ranjith");
    }
}
class student extends person{
    void disclg(){
        System.out.println("HICET college");
    }
}
class result extends person{
    void dismark(){
        System.out.println("my mark is 85");
    }
}
class main{
    public static void main(String[] args){
        result ob = new result();
        student op = new student();

        op.display();
        op.disclg();
        ob.display();
        ob.dismark();
    }
}
*/
 class animal{
    void eat(){
        System.out.println("Animal is eating");
    }
 }
interface pet{
    void play();
 }

class dog extends animal implements pet{
     public void play(){
        System.out.println("dog is playing");
    }
    void bark(){
         System.out.println("dog is barking");
    }
    }
class main{
     public static void main(String[] args){
         dog ob =new dog();
         ob.eat();
         ob.play();
         ob.bark();
     }
}





