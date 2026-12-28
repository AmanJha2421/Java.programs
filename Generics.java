class gene<G1,G2,G3>{
    int def;
    private G1 g1;
    private G2 g2;
    private G3 g3;
    public gene(int def,G1 g1, G2 g2, G3 g3){
        this.def = def;
        this.g1 = g1;
        this.g2 = g2;
        this.g3 = g3;
    }
    public int getdef(){
        return def;
    }
    public G1 getG1(){
        return g1;
    }
    public G2 getG2(){
        return g2;
    }
    public G3 getG3(){
        return g3;
    }
}

public class Generics {
    public static void main(String[] args) {
        gene<Integer,String,Float> hooo = new gene<>(90,45, "Hello", 45.5f);
        int a = hooo.getG1();
        String str = hooo.getG2();
        float c = hooo.getG3();
        System.out.println(a+str+c);
    }
}
