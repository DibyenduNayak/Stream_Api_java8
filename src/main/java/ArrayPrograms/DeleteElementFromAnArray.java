package ArrayPrograms;

public class DeleteElementFromAnArray {
    public static void main(String[] args) {
        int a[]={1,2,4,5,6,7};
        int deleteElement=5;
        for (int i=0;i<a.length;i++) {
            if(deleteElement == a[i]) {
                for(int j=i;j<a.length-1;j++){
                    a[j]=a[j+1];
                }
                break;

            }

        }
        for(int i=0;i<a.length-1;i++) {
            System.out.println(a[i] + " ") ;
        }
    }
}
