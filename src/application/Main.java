package application;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static final int CURRENT_YEAR = 2026;
    public static void main(String[] args){

        final String GREATING_MESSAG = "Hola Binevenido/a";
        final int CURRENT_YEAR = 2026;

        String[] studientName = {"Ana", "Luis", "Maria", "Carlos", "Sofia"};

        int[] birthYears = {2000, 1998, 2001, 1999, 2002};

        List<Integer> agelist= new ArrayList<>();



        showMessage(GREATING_MESSAG);
        showMessage("-----------------");

        agelist = filAgeslist(birthYears);

        for (int i = 0; i < studientName.length; i++){
            showMessage(studientName[i]  +  " tiene "  +  agelist.get(i) + " años ");
        }



    }
    public static void showMessage(String message){
        System.out.println(message);

    }

    public static int calculateAge(int brithYear){
        return CURRENT_YEAR - brithYear;


    }
    public static List<Integer> filAgeslist(int[]brithYears){
        List<Integer>ages =new ArrayList<>();
        for(int birthYear: brithYears){
            ages.add(calculateAge(birthYear));
        }
        return ages;
    }
}