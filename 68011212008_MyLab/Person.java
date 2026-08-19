

public class Person {
    public String name;
    public char gender;
    private String telno;
    public Person fan;

    Person(String name)
    {
        this.name = name;
    }
    Person(String name, char gender,String telno)
    {
        this.name = name;
        this.gender = gender;
        this.telno = telno;
    }


    public String toString() {
        return this.name;
    }
    //4.2
    public void setTelno(String telno)
    {
        this.telno = telno;
    }

    //4.3
    public String getPhone(Person requester)
    {
        if(requester.gender != this.gender)
        {
            return this.telno;
        }
        else
        {
            return "Not Yet";
        }
    }

    //5.1

    public Person getFan(){
        return this.fan;
    }

    //6.1

  

    public void setFan(Person fan){
        if(this.gender == fan.gender)
        {
            System.out.println("NO. Dont");
        }
        else
        {
            this.fan = fan;
        }
        
    }

}
