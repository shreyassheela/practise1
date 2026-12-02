class cons {
cons(){
System.out.println("This is A");
}
cons(int a){
System.out.println("a: "+a);
}
cons(int b,double c){
System.out.println("b & c: "+b+c);
}
}
public class ConstructorOverloading{
public static void main(String[] args){
cons c1=new cons();
cons c2=new cons(5);
cons c3=new cons(5,2.2);
}
}