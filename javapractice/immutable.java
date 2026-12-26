package javapractice;

public  final class immutable {
    private final String brand;
    private final int speed;

    public immutable(String brand,int speed){
        this.brand=brand;
        this.speed=speed;
    }

    public String getBrand(){
        return brand;
    }

    public int getSpeed(){
        return speed;
    }

    public static void main(String[] args) {
        immutable i1= new immutable("kaka ",21);

        System.out.println(i1.getBrand());
    }


}
