package OOPs.Bike;

public class Bike{
    final String Company = "kawasaki";
    private float cc;
    private double price;
    private StringBuilder model;

    public void manufacturing (){
        this.cc = 998.49f;
        this.price = 1800000;
        this.model = new StringBuilder("zx10r");
    }
    public Bike(){
        
    }

    public Bike(StringBuilder model,float cc,double price){
        this.model = new StringBuilder(model);
        this.cc = cc;
        this.price = price;
    }

    public String getcompany(){
        return Company;
    }

    public float getcc(){
        return cc;
    }

    public double getprice(){
        return price;
    }

    public StringBuilder getmodel(){
        return model;
    }
}