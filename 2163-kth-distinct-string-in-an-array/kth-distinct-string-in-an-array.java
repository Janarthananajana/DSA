class Solution {
    public String kthDistinct(String[] arr, int k) {
        int ds=0;
        for(int i=0;i<arr.length;i++){
            int c=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j]))
                c++;
            }
            if(c==1){
                ds++;
                if(ds==k)
                return arr[i];
            }
        }
        return "";
    }
}