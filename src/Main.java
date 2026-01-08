public class Main {
    public static void main(String[] args) {
        Address address1 = new Address("Tanzania", "Dodoma", "Cive", "223");
        Students std1 = new Students(1, "Emanuel", address1);

        // Just call getInfo() without println since it already prints
        std1.getInfo();

        // OR if you want to return a String instead, change getInfo() to return String
    }
}