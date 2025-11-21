class Geeks {
    public static void main(String[] args) {
        try{
            int a = 5/0;
        } catch(Exception e) {
            System.err.println(e.getMessage());
        }
    }
}