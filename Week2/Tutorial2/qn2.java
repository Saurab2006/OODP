package Week2.Tutorial2;
class GrandParent {
    void displayGrant() {
        System.out.println("I am Grandparent");
    }
}
class Parent extends GrandParent {
	void displayParent() {
        System.out.println("I am Parent");
    }
}
class Child extends Parent {

    void displayChild() {
        System.out.println("I am Child");
    }
}

public class qn2 {

	public static void main(String[] args) {
		Child c = new Child();
        c.displayGrant();
        c.displayParent();
        c.displayChild();
	}

}
