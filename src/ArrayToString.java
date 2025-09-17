public class ArrayToString {
    public static void main(String[] args) {
        String [] arr = {"Learning" , "java" , "is" , "both" ,
                        "fun" , "and" , "challenging" , "."};
        StringBuilder sb = new StringBuilder();

        for (String str : arr){
            sb.append(str).append(" ");
        }
        System.out.println(sb);
    }
}
