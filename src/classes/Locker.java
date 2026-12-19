package classes;

public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if(size<1|| size>100){
            System.out.println("Error: a locker size must be of 1-100 l");
            throw new IllegalArgumentException();
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public int getNumber(){
        return number;
    }
    public int getSize(){
        return size;
    }
    public Student getOwner(){
        return owner;
    }
    public boolean isFree(){
        return(owner==null);
    }
    public void take(){
        owner = null;
    }

    public void put(Student student){
        if(!isFree()){
            return;
        }
        owner = student;
        System.out.println(student.getName() + " -> locker " + number + " (" + size + " l)");
    }

    public int getEmptySpace(){
        if(owner == null) {
            return size;
        } else {
            return (size - owner.getBagSize());
        }
    }

}