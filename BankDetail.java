abstract class Bank {

    abstract void interest();
}

class Canera extends Bank {

    void interest() {
        System.out.println("Canera Interest Rate: 7%");
    }
}
class TMB extends Bank {
    void interest() {
        System.out.println("TMB Interest Rate: 8%");
    }
}
class BOI extends Bank {
    void interest() {
        System.out.println("BOI Interest Rate: 9%");
    }
}
public class BankDetail{
    public static void main(String[] args) {
        Canera C = new Canera();
        TMB T = new TMB();
        BOI B = new BOI();
        C.interest();
        T.interest();
        B.interest();
    }
}