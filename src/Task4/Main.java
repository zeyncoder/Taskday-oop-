package Task4;

public class Main {
    public static void main(String[] args) {
        Weather Madrid=new Weather("Madrid",36);
        Weather Baku=new Weather("Baku",27);
        System.out.println(Madrid + " " + Baku);
        System.out.println(Madrid.isHot() ? "hot" : "not hot");
        System.out.println( Baku.isHot() ? "hot" : "not hot");

    }
}
