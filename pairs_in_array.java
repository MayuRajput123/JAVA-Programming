public class pairs_in_array {
    
    public static void pairs_in_array(int array[]){
        int tp  = 0;
        for(int i = 0; i < array.length; i++){
            int current = array[i];
            for(int j = i + 1; j < array.length; j++){
                System.out.print("("+current+","+array[j]+") ");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total no. of pairs :"+tp);
    }
    public static void main(String args[]){
    int array[] = { 2,4,6,8};
    pairs_in_array(array);
    }
}
