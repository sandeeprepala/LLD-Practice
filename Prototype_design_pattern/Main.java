class Student implements Cloneable{
    private String name;
    private String college;
    private int year;
    private int marks;
    Student(String name,String college,int year,int marks){
        this.name = name;
        this.college = college;
        this.year = year;
        this.marks = marks;
    }
    
    public Student clone() throws CloneNotSupportedException{
        return (Student) super.clone(); // Shallow copy
    }
    
    public void viewInfo(){
        System.out.println(this.name+" "+this.college+" "+this.year+" "+this.marks);
    }
    
    public Student setName(String name){
        this.name = name;
        return this;
    }
    public Student setCollege(String college){
        this.college = college;
        return this;
    }
    public Student setYear(int year){
        this.year= year;
        return this;
    }
    public Student setMarks(int marks){
        this.marks = marks;
        return this;
    }
}

public class Main
{
	public static void main(String[] args) {
		Student s1 = new Student("Sandeep","RVR",4,100);
		try {
            Student s2 = s1.clone();
            s2.setName("Sand");
    		s2.setCollege("CBIT");
    		s1.viewInfo();
    		s2.viewInfo();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
		
		
	}
}