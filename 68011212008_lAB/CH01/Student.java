class Student{
    String name ="";
    String id;
    Student classMate;

    void setClassMate(Student sm){
        classMate=sm;
    }

    void print(){

        if(classMate== null)
        {
            System.out.println("Name: " + name + " ID: " + id + " Class Mate: " + "No Friend T_T");
        }
        else
        {
            System.out.println("Name: " + name + " ID: " + id + " Class Mate: " + classMate.name);
        }
        
       
    }

    //4.1
    Student(String Name,String Id,Student ClassMate){ //Constructer
        name = Name;
        id  =   Id;
        setClassMate(ClassMate);

    }
}