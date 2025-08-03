//class A {
//    int i,j;
//    A(){
//       i = 0;
//       j = 0;
//    }
//
//    A(int a, int b) {
//         i = a;
//         j = b;
//    }
//
//    void showij() {
//        System.out.println("i oraz j: " + i + " " + j);
//    }
//}
//
//class B extends A {
//    int k;
//
//    B(){
//        super();
//        k = 0;
//    }
//
//    B(int a, int b, int c) {
//        super(a,b);
//        k = c;
//    }
//
//    void showk() {
//        System.out.println("k: " + k);
//    }
//
//    void sum() {
//        System.out.println("i+j+k: " + (i+j+k));
//    }
//}
//
//public class SImpleInheritance {
//    public static void main(String[] args){
//        A superOb = new A(10, 20);
//        B subOb = new B();
//
//        superOb.i=30;
//        superOb.j=40;
//        System.out.println("Zawartość superOb: ");
//        superOb.showij();
//        System.out.println();
//
//        subOb.i = 7;
//        subOb.j = 8;
//        subOb.k = 9;
//
//        System.out.println("Zawartość subOb: ");
//        subOb.showij();
//        subOb.showk();
//        System.out.println();
//
//        System.out.println("Suma i, j, k w subOb: ");
//        subOb.sum();
//    }
//}
