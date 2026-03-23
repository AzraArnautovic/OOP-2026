package week3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;

public class MovieRatingManager {
    public static void addRating(ArrayList<MovieRating> ratings, MovieRating rating){
        ratings.add(rating);
    }

    public static void showRatings(ArrayList<MovieRating> ratings){
        for (MovieRating r : ratings){ System.out.println(r);}
    }

    public static boolean searchStudent(ArrayList<String> list, String name){
        for (String student : list){
            if (student.equals(name)){
                return true;
            }
        }return false;
    }

    public static String getRandomStudent(ArrayList<String> list){
        Random randomizer = new Random();
        int index = randomizer.nextInt(list.size());
        return list.get(index);
    }

    public static ArrayList<Integer> method(ArrayList<Integer> numbers){
        Collections.sort(numbers);

        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            int n = it.next();      // get the next element
            if (n % 2 == 0) {
                it.remove();        // safely remove the current element
            }
        }return numbers;
    }

    public static void main(String[] args) {
       /* ArrayList<MovieRating> ratings = new ArrayList<>();

        // Add ratings
        MovieRatingManager.addRating(ratings, MovieRating.G);
        MovieRatingManager.addRating(ratings, MovieRating.PG13);
        MovieRatingManager.addRating(ratings, MovieRating.R);

        // Show ratings
        MovieRatingManager.showRatings(ratings);*/

        /*ArrayList<String> names = new ArrayList<>();

        names.add("Yara");
        names.add("Zara");
        names.add("Mara");
        names.add("Dara");
        names.add("Lara");
        names.remove("Yara");

        for (String name: names){
            System.out.println(name);
        }
        for (int i=0; i< names.size(); i++){
            System.out.println(names.get(i));
        }
        int i = 0;
        while(i<names.size()){
            System.out.println(names.get(i));
            i++;
        }
    }*/
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(2);
        nums.add(4);
        nums.add(1);
        nums.add(16);
        nums.add(3);

        ArrayList<Integer> result = method(nums);
        System.out.println(result);
    }

}

