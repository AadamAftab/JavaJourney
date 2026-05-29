class human{
    private int age=10;
    private String name="rahul";
    public int getage(){
        return age;
    }
    public String getname(){
        return name;
    }
    public void setAge(int age){
        this.age=age;
    }
}

public class demo{
    public static void main(String a[]){
        human obj = new human();
        System.out.println(obj.getage() + " " + obj.getname());
    }
}