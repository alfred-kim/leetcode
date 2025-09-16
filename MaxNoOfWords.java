public class Main{

    public int canBeTyped(String text , String brokenLetters){

        String [] words = text.split(" ") ;

        boolean[] broken = new boolean [26] ;

        for(char c : brokenLetters.toCharArray()){
             broken[c - 'a'] = true ;
        }

        int count = 0 ;

        for(String word : words){
            boolean canType = true ;

            for(char c : word.toCharArray()){
                if(broken[c - 'a']){
                    canType = false ;
                    break;
                }

                if(canType){

                    count++ ;


                }
            }
        }

        return count ;





    }
    public static void main(String[] args) {

        Main m = new Main() ;


        System.out.println(m.canBeTyped("hello world" , "ad"));







    }
}