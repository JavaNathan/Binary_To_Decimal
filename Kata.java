// public class Kata {
//   private int[] arr;
//   private String binaryNum;

//   public Kata(int[] arr) {
//     this.arr = arr;
//     binaryNum = "";
//   }

//   public long totalValue(){
//     for (int i = arr.length - 1; i >= 0; i--){
//             int digit = 256;
//             int arrNum = arr[i];
//             while (digit >= 2){
//                 if (arrNum % digit == arrNum){
//                     binaryNum += "0";
//                 }
//                 else{
//                     arrNum = arrNum % digit;
//                     binaryNum += "1";
//                 }
//                 digit /= 2;
//             }
//             if (arrNum < 1){
//                 binaryNum += "0";
//             }
//             else{
//                 binaryNum += "1";
//             }
//             binaryNum = binaryNum + " ";
//         }
//         char[] binaryNumChars = binaryNum.toCharArray();
//         String replace = " ";
//         char[] replaceChar = replace.toCharArray();
//         for (int i = 0; i < binaryNumChars.length; i += 10){
//             binaryNumChars[i] = replaceChar[0];
//         }
//         binaryNum = String.valueOf(binaryNumChars);
//         binaryNum = binaryNum.replace(" ","");
//         long total = 0;
//         int power = 0;
//         for (int i = binaryNum.length() - 1; i >= 0; i--){
//             if (binaryNum.substring(i,i+1).equals("1")){
//                 total += Math.pow(2,power);
//             }
//             power++;
//         }
//         return total;
//   }