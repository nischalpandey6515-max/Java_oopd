package Week1;

class Rectangle {

    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Width: " + width + ", Height: " + height;
    }
}

public class Q12 {

    public static void main(String[] args) {

        Rectangle R1 = new Rectangle(10, 5);

        System.out.println(R1);
    }
}