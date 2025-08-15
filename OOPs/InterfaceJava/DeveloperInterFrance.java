package OOPs.InterfaceJava;

public class DeveloperInterFrance {
    public static void main(String[] args) {
        developer d1 = new developer();
        laptop lapi = new laptop();
        desktop D1 = new desktop();
        d1.BuildApp(D1);
        d1.BuildApp(lapi);

    }
}

interface computer{
   abstract public void compile();
}
class developer {
    
    public void BuildApp(computer c1){
        System.out.println("Building App");
        c1.compile();
    }
}

class laptop implements computer{
    public void compile(){
        System.out.println("Error!!!!!!!");
    }
}

class desktop implements computer{
    public void compile(){
        System.out.println("Error More Faster !!!!!!!!!!!!");
    }
}