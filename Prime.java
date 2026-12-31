
class Prime {
    void display() {
        for (int n = 1; n <= 47; n++) {
            int c = 0;

            for (int i = 1; i <= n; i++) {
                if (n % i == 0)
                    c++;
            }

            if (c == 2)
                System.out.print(n + " ");
        }
    }

    public static void main(String[] args) {
        Prime p = new Prime();
        p.display();
    }
}
