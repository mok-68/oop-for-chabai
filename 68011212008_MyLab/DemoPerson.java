public class DemoPerson {
    public static void main(String[] args){

        Person p1 = new Person("dome");
        p1.gender='M';
        //p1.telno="0123456789";
        p1.setTelno("0123456789");

        Person p2 = new Person("ken",'M',"0123456789");

        Person p3 = new Person("ploy");
        p3.gender='F';
        //p3.telno="0987654321";

        Person p4 = new Person("may",'F',"0987654321");

        Person p5 = new Person("ann",'F',"01234342");

        Person p6 = new Person("fon",'M',"0123456789");

        System.out.println(p1.getPhone(p2));
        System.out.println(p1.getFan());

        p1.setFan(p2);

        System.out.println(p1.getFan());


    }
}
