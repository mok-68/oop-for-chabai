import java.util.Arrays;

class Person{


    // 1 
    public String name;
    public char gender;
    public String telno;
    public Person fan;
    public Person []gig  = new Person[2];

    public Person(String name)
    {
        this.name = name;
    }
    public Person(String name , char gender , String telno)
    {
        this.name = name;
        this.gender = gender;
        this.telno = telno;
    }

    public void setTelno(String telno)
    {
        this.telno=telno;
    }

    public void setGender(char gender)
    {
        this.gender=gender;
    }

    public String setFan(Person fan)
    {
        if(this.gender == fan.gender)
        {
            return "Same gender cant be fan";
        }
        else{
           this.fan=fan;
           fan.fan=this.fan;
           return  "Can be fan";
        }
        
        
    }

    public String setGig(Person name)
    {
        for (int i=0 ; i<=0 ; i++)
        {
            if(this.gig[i]!=null)
            {
                return "Max Gig";
            }
            else
            {
                
                this.gig[i]=name.gig[i];
                
                
                return "Can have gig";
            }
        }
        
    }

    public String getGig(Person ps)
    {
        if(this.gender == ps.gender){
            return Arrays.toString(gig);
        }
        else{
            return "No gig";
        }
    } 


    public String getPhone(Person gender) {
        if(this.gender == gender.gender){
            return "Not Tell";
        }
        else
        {
        return telno;
        }
        
        
    }

    public Person getFan(Person name){
        return fan;
    }

    public String getFAN(Person name)
    {

        if(this.fan == name.fan && this.fan != null){
            return "Cant Change Fan";
        }
        
        else{
            return "No Fan";
        }
    }

    public char getGender(){
        return gender;
    }



    @Override
    public String toString(){

        return name;
    }



}