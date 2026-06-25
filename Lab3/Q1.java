package Lab3;

public class Q1 {
    public static void main(String[] args) {
        Vol v = new Vol();
        v.setDim(10, 5);
        System.out.println("Volume: " + v.getVolume());
    }
}

class Cuboid{
    public int length;
    public int bredth;

    public void setDim(int l, int b){
        length = l;
        bredth = b;
    }
}

class Area extends Cuboid{
    public int getArea(){
        return length * bredth;
    }
}

interface Height{
    int height = 10; // by default all the variables in interface are final and static
}

class Vol extends Area implements Height{
    public int getVolume(){
        return getArea() * height;
    }
}