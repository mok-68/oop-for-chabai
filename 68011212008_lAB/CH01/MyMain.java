
class MyMain {
   
    public static void main(String[] args){
        MyDate date1 = new MyDate();
        //2.2
        date1.setDay(8);
        date1.setMonth(1);
        date1.setYear(2021);
        //2.3
        date1.print();

        //2.4
        date1.setDay(32);
        date1.setMonth(13);
        date1.setYear(2021);
        //2.5
        date1.print();

        MyDate date2= new MyDate( 5, 7, 2025);
        date2.print();

    }
}
