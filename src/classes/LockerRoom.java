package classes;

public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom(int capacity){
        if(capacity<1){
            System.out.println("Error: the number of lockers can not be less than 1");
            throw new IllegalArgumentException();
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }
    public void addLocker(String[] input){
        int[] size = new int[lockers.length];
        for(int j=0; j<size.length; j++){
                size[j] = Integer.parseInt(input[j]);
        }
        for(int i=0; i<size.length; i++){
            if(size[i] < 1 || size[i] > 100){throw new IllegalArgumentException();}
        }
        while(count<size.length){
            lockers[count] = new Locker(count+1, size[count]);
            System.out.println("Locker " + (count + 1) + " (" + lockers[count].getSize() + " l): free");
            count++;
        }
    }
    public void put(Student student){
        boolean isitfree;
        int current_min=0;
        int min_index=0;
        boolean have_spot = false;
        for(int j=0; j<count; j++){
            isitfree = lockers[j].isFree();
            if(isitfree){
                continue;
            } else{
                if(student.getName().equals(lockers[j].getOwner().getName())){
                    System.out.println("Error: "+student.getName()+" already has a locker");
                    return;
                }
            }
        }
        for(int k=0; k<count; k++){
            isitfree = lockers[k].isFree();
            if(!isitfree){
                continue;
            } else{
                if(lockers[k].getSize() >= student.getBagSize()){
                    if(current_min == 0) {
                        current_min = lockers[k].getSize();
                        min_index = lockers[k].getNumber();
                        have_spot = true;
                    } // a manual safe I think? Just so these 2 take the first instance of fitting locker
                    if(lockers[k].getSize()<current_min){
                        current_min = lockers[k].getSize();
                        min_index = lockers[k].getNumber();
                    }
                }
            }
        }
        if(have_spot){
                lockers[min_index - 1].put(student);
                return;
        }
        System.out.println("Error: no free locker for " + student.getName());
    }
    public void take(String name){
        commandMessageFindOrTake("take", name);
    }
    public void find(String name){
        commandMessageFindOrTake("where", name);
    }
    private void commandMessageFindOrTake(String command, String name){
        boolean isitfree;

        for(int i=0; i<count; i++){
            isitfree = lockers[i].isFree();
            if(isitfree){
                continue;
            } else{
                if (name.equals(lockers[i].getOwner().getName())){
                    switch(command) {
                        case ("where"):
                            System.out.println(name + ": locker " + lockers[i].getNumber());
                            return;
                        case ("take"):
                            lockers[i].take();
                            System.out.println(name + " took the bag from locker " + lockers[i].getNumber());
                            return;
                    }
                }
            }
        }
        System.out.println("Error: " + name + " has no locker");
        return;
    }
    public void commandMessageStatusOrReport(String command) {
        int occupied = 0;
        int free_volume = 0;
        int occupied_volume = 0;
        int busy_space = 0;
        int empty_space = 0;
        for(int i=0; i<count; i++) {
            if (lockers[i].isFree()) {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
                if (command.equals("report")) {
                    free_volume += lockers[i].getSize();
                    continue;
                }
                continue;
            } else {
                System.out.print("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): ");
                System.out.print(lockers[i].getOwner().getName() + ", bag " + lockers[i].getOwner().getBagSize() + " l");
                if (command.equals("report")) {
                    System.out.print(", empty " + lockers[i].getEmptySpace() + " l");
                    System.out.println();
                    occupied++;
                    occupied_volume += lockers[i].getSize();
                    busy_space += lockers[i].getOwner().getBagSize();
                    empty_space += lockers[i].getEmptySpace();
                    continue;
                }
                System.out.println();
                continue;
            }
        }
        if(command.equals("report")){
            System.out.println("Occupied lockers: "+occupied+" of "+count);
            System.out.println("Free volume: "+free_volume+" l");
            System.out.println("Occupied volume: "+occupied_volume+" l (bags "+busy_space+" l, empty "+empty_space+" l)");
        }
    }
}