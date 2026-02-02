public class Main {
    public static <T> String justReturn(T a) {
        return a.getClass().toGenericString();
    }
    public static void main(String[] args) {
        System.out.println(new Pair<>("null", "null"));
    }
}