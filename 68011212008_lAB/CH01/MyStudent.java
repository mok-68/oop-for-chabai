class MyStudent {
    public static void main(String[] args) {
        Student st1= new Student("IT", "68011212008", null);
        st1.print();
        Student st2= new Student("ED", "8888", st1);
        st2.print();
        st1.setClassMate(st2);
        st1.print();
    }
}
