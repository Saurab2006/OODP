package Week1.Workshop1;

public class qn12 {

    double width;
    double height;

    qn12(double width, double height) {
        this.width = width;
        this.height = height;
    }
    @Override
    public String toString() {
        return "Rectangle Width: " + width +
               ", Height: " + height;
    }

    public static void main(String[] args) {
        qn12 r1 = new qn12(10.5, 5.5);
        System.out.println(r1);
    }
}
