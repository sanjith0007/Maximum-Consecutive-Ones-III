import java.util.Scanner;
public class maxConsecutiveOnesIII {
    public static void main(String[] args) {
        Scanner jk=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=jk.nextInt();
       
        System.out.print("Enter the value of k: ");
        int k=jk.nextInt();
         int arr[]=new int[n];
        System.out.print("Enter the values: ");
         for(int i=0;i<n;i++){
            arr[i]=jk.nextInt();
         }
        int l=0;
        int r=0;
        int maxlen=0;
        int zeros=0;
        while(r<arr.length){
           if(arr[r]==0){
            zeros++;
           }
           while(zeros>k){
            if(arr[l]==0){
                zeros--;
            }
           l++;
        }
         int len=r-l+1;
        if(len>maxlen){
            maxlen=len;
        }
       r++;
    }
    

        System.out.print("The maximum size is: "+maxlen);
}
}
