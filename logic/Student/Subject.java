package logic.Student;

public class Subject {
    public int phy;
    int mat;
    int che;
    public Subject(int phy,int mat, int che){
        this.phy=phy;
        this.mat=mat;
        this.che=che;
    }
    public String toString(){
        return "mat marks: "+mat+" phy marks: "+phy+" che marks: "+che;
    }
    public int getphy(){
        return phy;
    }
    public int total(){
        return phy+mat+che;
    }
}
