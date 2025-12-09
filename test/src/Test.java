class A {
    void methodA() {
        System.out.println("A class method");
    }
    public  void add() {
    	System.out.println("add method");
    }
}

class B extends A {
    void methodB() {
        System.out.println("B class method");
    }
}

class C extends B {
    void methodC() {
        System.out.println("C class method");
    }
}

public class Test {
    public static void main(String[] args) {
        C obj = new C();
        B obj1 = new C();
        obj.methodA();  // from A
        obj.methodB();  // from B
        obj.methodC();  // own
        obj1.methodA();
        
        
    }
}
