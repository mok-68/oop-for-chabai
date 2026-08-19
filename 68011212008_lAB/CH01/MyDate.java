 
 
 class MyDate {
    int day = 0;
    int month = 0;
    int year = 0;

    MyDate(){  // Constructer คือ method ที่ชื่อเหมือน class ทุกประการ ไม่มี return type
        day=1;
        month=1;
        year=2025;
    }


    MyDate(int Day, int Month,int Year){
        setDay(Day);
        setMonth(Month);
        setYear(Year);
    }


    void setDay(int d){
        if(d > 31)
        {
            System.out.println("Day Error");
            d=0;
        }
        day = d;
        
    }

    void setMonth(int m){
        if(m > 12)
        {
            System.out.println("Month Error");
            m=0;
        }
        month = m;

    }

    void setYear(int y){
        year = y;

    }

    int getDay(){


        return day;
    }

    int getMonth(){


        return month;
    }

    int getYear(){


        return year;
    }


    void print(){

        System.out.println(getDay() + "/" + getMonth() + "/" + getYear());

    }


   

}
