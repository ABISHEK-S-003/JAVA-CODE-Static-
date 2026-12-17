class Student1 {
    int id;
    String name;
    static int count;
    Student1(int id,String name){
        this.id=id;
        this.name=name;
        count++;
    }
    void display(){
        System.out.println("ID:"+id);
        System.out.println("Name:"+name);
    }
    static void dcount(){
        System.out.println("Total Count:"+count);
    }
}
public class static1{
    public static void main(String[] args){
        Student1 s1=new Student1(12,"Ran");
        Student1 s2=new Student1(63,"Bal");
        Student1 s3=new Student1(34,"Abin");
        Student1 s4=new Student1(22,"YOu");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        Student1.dcount();

    }

}

