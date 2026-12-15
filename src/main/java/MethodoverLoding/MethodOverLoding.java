
package MethodoverLoding;

public class MethodOverLoding {

    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    double addition(float a, float b) {
        return (double)(a + b);
    }

    public static void main(String[] args) {

        MethodOverLoding obj = new MethodOverLoding();

        System.out.println("Addition of two numbers: " + obj.addition(10, 20));

        System.out.println("Addition of three numbers: " + obj.addition(10, 20, 30));

        System.out.println("Addition of float numbers: " + obj.addition(10.5f, 20.5f));
    }
}
