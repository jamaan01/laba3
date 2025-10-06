package ad241.pinyazenko;



public class Main {


    public static boolean stringEndsWithEd(String str){
        return str.endsWith("ed");
    }


    public static int getDigitsSum(String str){
        int sum = 0;
        for(int i = 0; i < str.length(); i++){
            char testString = str.charAt(i);
            if(Character.isDigit(testString)){
                sum += testString - '0';
            }
        }
        return sum;
    }

    public static int getLongestBlock(String str){
        int blockLength = 1;
        int finallyLength = 1;
        for(int i = 0; i < str.length() - 1; i++){
            if(str.charAt(i) == str.charAt(i + 1)){
                blockLength++;
            }else{
                if(blockLength > finallyLength){
                    finallyLength = blockLength;
                }
                blockLength = 1;
            }

        }
        return Math.max(blockLength, finallyLength);
    }

    public static void splitBySpaces(String str){
        String[] s = str.trim().split("\\s+");
        for(int i = 0; i < s.length; i++){
            System.out.print(s[i] + "\n");
        }
    }

    public static void mergeAlternating(String str1, String str2){
        for(int i = 0, j = 0; i < str1.length() || j < str2.length(); i++, j++){
            if(i == str1.length() || i >= str1.length()){
                System.out.print(String.valueOf(str2.charAt(j)));
            }else if(j == str2.length() || j >= str2.length()){
                System.out.print(String.valueOf(str1.charAt(i)));
            }else {
                System.out.print(String.valueOf(str1.charAt(i)) + String.valueOf(str2.charAt(j)));
            }
        }
    }

    public static void main(String[] args) {
        String srtTrue = "started";
        String srtFalse = "stop";
        System.out.println(stringEndsWithEd(srtTrue));
        System.out.println(stringEndsWithEd(srtFalse) + "\n");


        String withNum = "Ma1k2s3i4m5";
        String withoutNum = "Max";
        System.out.println(getDigitsSum(withNum));
        System.out.println(getDigitsSum(withoutNum) + "\n");


        String block1 = "avsd";
        String block2 = "aavsd";
        String block3 = "aavssssd";
        System.out.println(getLongestBlock(block1));
        System.out.println(getLongestBlock(block2));
        System.out.println(getLongestBlock(block3) + "\n");

        String strSolit = "Максим Максимович Максименко";
        splitBySpaces(strSolit);

        String mix1 = "abcd";
        String mix2 = "123";
        mergeAlternating(mix1, mix2);
    }
}





