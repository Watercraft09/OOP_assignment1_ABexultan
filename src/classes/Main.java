package classes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int capacity=0;
        LockerRoom gym = null;
        int size_filler_l = 0;
        String[] var;

        do {
            try {
                capacity = Integer.parseInt(in.nextLine().trim());
                gym = new LockerRoom(capacity);
            }
            catch(NumberFormatException e){
                capacity = 0;
            }
            catch(IllegalArgumentException e){
                gym = new LockerRoom(1);
                capacity = 0;
                continue;
            }
                if (capacity < 1) {
                    System.out.println("Error: invalid input, try again");
                }
        } while(capacity < 1);
        while(in.hasNextLine()){
            var = new String[0];
            var = in.nextLine().trim().split("\\s+");
            size_filler_l = var.length;
            if(size_filler_l != capacity){
                System.out.println("Error: invalid input, try again(need to match the amount of lockers)");
                continue;
            }
            try{
            gym.addLocker(var);}
            catch (NumberFormatException e){
                System.out.println("Error: incorrect input");
                continue;
            }
            catch(IllegalArgumentException e){
                System.out.println("Error: a locker size must be 1-100");
                continue;
            }
            break;}
        while(in.hasNextLine()) {
            String data = in.nextLine().trim();
            if(data.isEmpty()){System.out.println("Error: No input");
                continue;}
            String[] input = data.split("\\s+");

            switch(input[0]){
                case("put"):
                    int bag;
                    Student student;
                    if(input.length != 3){System.out.println("Error: invalid input"); break;}
                    try {
                        bag = Integer.parseInt(input[2]);
                        student = new Student(input[1], bag);
                    }
                    catch(NumberFormatException e){System.out.println("Error: invalid input"); break;
                    }
                    catch(IllegalArgumentException e){
                      break;
                    }
                    gym.put(student);
                    break;
                case("take"):
                    if(input.length != 2){System.out.println("Error: invalid input"); break;}
                    gym.take(input[1]);
                    break;
                case("where"):
                    if(input.length != 2){System.out.println("Error: invalid input"); break;}
                    gym.find(input[1]);
                    break;
                case("status"):
                    if(input.length != 1){System.out.println("Error: invalid input"); break;}
                    gym.commandMessageStatusOrReport(input[0]);
                    break;
                case("report"):
                    if(input.length != 1){System.out.println("Error: invalid input"); break;}
                    gym.commandMessageStatusOrReport(input[0]);
                    break;
                case("exit"):
                    if(input.length != 1){System.out.println("Error: invalid input"); break;}
                    return;
                default:
                    System.out.println("Error: invalid input"); break;
            }
        }//our bar code: 261699
        //so bags are 15 35 10 35 50 50 also extra 40 and 15
    }
}