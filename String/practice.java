public class practice{
    public static void main(String[] args) {
    student s1 = new student();
    s1.schoolname = "GHRCEM";
    student s2 = new student();
    //s2.schoolname = "JMV";
    System.out.println(s2.schoolname);
    }
    
}
class student{
    String name;
    static String schoolname;
    void setname(String name){
        this.name = name;
    }
    String getname(String name){
        return this.name;
    } 
    
}