
import java.util.*;
class ParitySortBit {
    public static void main(String args[] ) throws Exception {
        Scanner s = new Scanner(System.in);
        int a=s.nextInt();
        while(a-- > 0){
            int n=s.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=s.nextInt();
            }
            List<Integer> l1=new ArrayList<>();
            List<Integer> l2=new ArrayList<>();
            for(int i=0;i<n;i++){
                int j=Integer.bitCount(arr[i]);
                if(j%2==0){
                    l1.add(arr[i]);
                }else{
                    l2.add(arr[i]);
                }
            }
            Collections.sort(l1);
            Collections.sort(l2);
            int[] ans=new int[n];
            int t=0;
            for(int i=0;i<n;i++){
                if(i<l1.size()){
                    ans[i]=l1.get(i);
                }else{
                    ans[i]=l2.get(t++);
                }
            }
            for(int i=0;i<n;i++){
                System.out.print(ans[i]+" ");
            }
            System.out.println();
        }
    }
}
