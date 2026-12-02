class Student {
    String name;
    int age;

  
    Student() {
        name = "Unknown";
        age = 0;
    }

  
    Student(String studentName) {
        name = studentName;
        age = 18; // Default age
    }

   
    Student(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
       
        Student s1 = new Student();
        Student s2 = new Student("Aarav");
        Student s3 = new Student("Priya", 21);

        s1.display();
        s2.display();
        s3.display();
    }
}