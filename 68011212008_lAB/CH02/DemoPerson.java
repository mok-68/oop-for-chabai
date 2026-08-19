class DemoPerson{

    //2
    public static void main(String[] args) {
        
        Person dome = new Person("dome");
        dome.gender='M';
        dome.telno="123456";
       
        

        Person ken = new Person("ken",'M',"09876");

        Person ploy = new Person("ploy");
        ploy.gender='F';
        ploy.telno ="135790";

        Person may = new Person("may",'F',"24680");
        Person ann = new Person("ann",'F',"1234567890");
        Person fon = new Person("fon",'F',"0987654321");
        
        //3
        //4
        System.out.println(dome.getPhone(ken));
        //5
        System.out.println(dome.getFan(ploy));
        //6
        dome.setFan(ploy);
        System.out.println(dome.getFan(ploy));

        //7
        System.out.println(ken.setFan(dome));
        //8
        
        System.out.println(dome.getFAN(may));
        System.out.println(dome.getFAN(ploy));

        System.out.println(dome.setGig(ann));
        System.out.println(dome.setGig(fon));
    }
}