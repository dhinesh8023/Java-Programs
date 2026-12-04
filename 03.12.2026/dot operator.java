class Example { 
    public String a;
    void print() {
        System.out.println(a);
    }
}
public class Main {
    public static void main(String[] args) {
        Example obj = new Example();
        obj.a = "Welcome JD !";
        obj.print();
    }
}
