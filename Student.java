class Student {
    static final String college="RMK Engineering College";
    private int id;
    private String name;
    private String email;
    public Student(int id,String name,String email){
        this.id=id;
        this.name=name;
        this.email=email;
    }
    public void display(){
        System.out.println(id+" "+name+" "+email+" "+college);
    }

}
