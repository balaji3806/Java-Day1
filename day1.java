package DAY1;
class Main1 {
    int a;
    byte b;
    short s;
    long l;
    double d;
    float f;
    boolean bo;
    char c;
    String st;

    Main1(int x) {
        a = x;
    }

    public void print() {
        System.out.println(a);
        System.out.println(b);
        System.out.println(s);
        System.out.println(l);
        System.out.println(d);
        System.out.println(f);
        System.out.println(bo);
        System.out.println(c);
        System.out.println(st);
    }

    public static void main(String[] args) {
        Main1 obj = new Main1(10);
        obj.print();
    }
}