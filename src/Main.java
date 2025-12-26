import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Sentence: ");
        String sentence=sc.nextLine();
        String[] words=sentence.toLowerCase().split(" ");
        MyHashMap hm=new MyHashMap();
        for(String word:words){
            hm.put(word);
        }
        System.out.println("Word Frequency: ");
        hm.display();
    }
}
