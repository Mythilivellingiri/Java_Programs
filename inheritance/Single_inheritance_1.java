package inheritance;

class Father {
    double money = 2000.00;

    void showMoney() { 
        System.out.println("Dad has money : " + money);
    }
}

class Son extends Father {
    void useMoney() {
        System.out.println("Son is using the money");
    }
}

public class Single_inheritance_1 { 
    public static void main(String[] args) { 
        Son s = new Son();
        s.showMoney();
        s.useMoney();
    }
}
