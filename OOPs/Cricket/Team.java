package OOPs.Cricket;

public class Team {
    private StringBuilder name;
    StringBuilder team;
    private int run;
    private float over;

    public Team(){
        System.out.println("IPL");
    }

    public Team(StringBuilder name, StringBuilder teeam, int run, float over){
        this.name = new StringBuilder(name);
        this.team = new StringBuilder(teeam);
        this.run = run;
        this.over = over;
    }

    public void Data(){
        this.name = new StringBuilder("Mahendra Singh Dhoni");
        this.team = new StringBuilder("Chenai Super Kings");
        this.run = 99;
        this.over = 5.3f;
    }

    public StringBuilder getname (){
        return name;
    }
    public StringBuilder getteam(){
        return team;
    }
    public int getrun(){
        return run;
    }
    public float getover(){
        return over;
    }
}
