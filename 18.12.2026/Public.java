class Parent {
    public void show() {
        System.out.println("Parent Class");
    }
}
class Child extends Parent {
    @Override
    public void show() {
        System.out.println("Child Class");
    }
}
class Public {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
    }
}