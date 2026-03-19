public class HelloWorld {

    public String helloWorld() {
        return "Hello World !";
    }

    // Le main est optionnel si tu ne veux que la fonction, 
    // mais il est utile pour tester ton code.
    public static void main(String[] args) {
        HelloWorld hw = new HelloWorld();
        System.out.println(hw.helloWorld());
    }
}