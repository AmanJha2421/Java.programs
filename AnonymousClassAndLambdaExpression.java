interface hehe{
    public void ok();
    public void poke();
    public void choke();
}
interface hoho{
    public void okiw(String hu);
    // public void poke();
    // public void choke();
}

public class AnonymousClassAndLambdaExpression {
    public static void main(String[] args) {
        // Anonymous Class
        hehe yes = new hehe() {
            @Override
            public void ok(){
                System.out.println("ok");
            }
            @Override
            public void poke(){
                System.out.println("Poke");
            }
            @Override
            public void choke(){
                System.out.println("choke");
            }
        };
        yes.ok();
        yes.poke();
        yes.choke();
        // Lambda expression
        hoho no = (hu)->{System.out.println("Ghr wala huu --- "+hu);};
        no.okiw("Bahr wala huu");
    }
}
