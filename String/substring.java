import java.util.*;
public class substring {
public static String substring(String str,int si,int ei){
    String substr = "";
    for(int i = si ; i < ei; i++){
        substr = substr + str.charAt(i);
    }
    return substr;
}


    public static void main(String args[]){
        String str = "HEllOWORLD";
        System.out.println(substring(str, 0, 5));
        System.out.print(str.substring(0,5)); 

    }
}
