class Laptop{
    String brand, processor;
    int ram, storage, price;
    public Laptop(String b, String pr, int r, int s, int p) {
        brand = b;
        processor = pr;
        ram = r;
        storage = s;
        price = p;
    }

    public static void main(String[] args) {
        Laptop l[] = {
            new Laptop("HP", "i3", 8, 512, 45000),
            new Laptop("Dell", "i7", 16, 1024, 65000),
            new Laptop("Lenovo", "i5", 4, 256, 35000)
        };

        int max = 0, min = 0;
        for (int i = 0; i < l.length; i++) {
            System.out.println("\nBrand: " + l[i].brand);
            System.out.println("Processor: " + l[i].processor);
            System.out.println("RAM: " + l[i].ram);
            System.out.println("Storage: " + l[i].storage);
            System.out.println("Price: " + l[i].price);
        }
        for (int i = 0; i < l.length; i++) {
            if (l[i].ram > l[max].ram)
                max = i;
            if (l[i].ram < l[min].ram)
                min = i;
        }
        System.out.println("\nMax RAM: " + l[max].brand);
        System.out.println("Min RAM: " + l[min].brand);

        max = 0;
        min = 0;
        for (int i = 0; i < l.length; i++) {
            if (l[i].storage > l[max].storage)
                max = i;
            if (l[i].storage < l[min].storage)
                min = i;
        }

        System.out.println("Max Storage: " + l[max].brand);
        System.out.println("Min Storage: " + l[min].brand);

        max = 0;
        min = 0;
        for (int i = 0; i < l.length; i++) {
            if (l[i].price > l[max].price)
                max = i;
            if (l[i].price < l[min].price)
                min = i;
        }

        System.out.println("Max Price: " + l[max].brand);
        System.out.println("Min Price: " + l[min].brand);
    }
}