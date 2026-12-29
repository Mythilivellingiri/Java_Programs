package constructor;

class Box {
    int length;
    int breadth;
    int height;

    Box() {
        length = 1;
        breadth = 1;
        height = 1;
    }

    Box(int side) {
        length = side;
        breadth = side;
        height = side;
    }

    Box(int l, int b, int h) {
        length = l;
        breadth = b;
        height = h;
    }

    void calculateVolume() {
        int volume = length * breadth * height;
        System.out.println("Volume: " + volume);
    }

    public static void main(String[] args) {

        Box b1 = new Box();
        Box b2 = new Box(5);
        Box b3 = new Box(10, 5, 4);

        b1.calculateVolume();
        b2.calculateVolume();
        b3.calculateVolume();
    }
}