package Week2.Workshop2;
interface A {
    default void show() {
        System.out.println("Interface A.");
    }
}
interface B {
    default void show() {
        System.out.println("Interface B.");
    }
}
class C implements A, B {
    @Override
    public void show() {
        A.super.show();
        B.super.show();
        System.out.println("Conflict resolved in class C.");
    }
}
public class qn12 {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}