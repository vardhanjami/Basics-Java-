package logic.Student;

public class Students {
    String name;
    String branch;
    Subject sub;
    public Students(String name,String branch,int phy,int mat,int che){
        this.name=name;
        this.branch=branch;
        this.sub=new Subject(phy, mat, che);
    }
    public String toString(){
        return "name: "+name+" branch: "+branch+" "+sub.toString();
    }
    public String getname(){
        return name;
    }
    
}
