package util;

public class Main {

    public static void main(String[] args) {
        LSE<String> nombres = new LSE<>();

        nombres.add("Juan");
        nombres.add("Luciana");
        nombres.add("Nicolas");
      //  nombres.remove(0);
        System.out.println(nombres.get(1));
        //System.out.println(nombres.size());
    }
}
