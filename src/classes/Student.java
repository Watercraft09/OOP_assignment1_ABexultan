package classes;

public class Student {
    private String name;
    private int bagSize;
    public Student(String name, int bagSize) {
        if(bagSize<1|| bagSize>100){
            System.out.println("Error: a bag size must be of 1-100 l");
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.bagSize = bagSize;
    }


    public String getName(){
        return name;
    }
    public int getBagSize(){
        return bagSize;
    }
    public void setBagSize(int size){
        if (size <= 0 || size > 100){
            throw new IllegalArgumentException();
        }
        bagSize = size;
    }

}

