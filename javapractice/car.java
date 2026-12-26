package javapractice;

public  record  car(int speed,String name){

    public static void main(String[] args) {
        car c1=new car(120,"tesla");
        System.out.println(c1.getClass());
        System.out.println(c1.name());
    }

}
