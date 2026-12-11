public static int solve(int n, int k, int[] a){
        k=k%n;
        int count=0;
        for(int i=0;i<n;i++){
                int ni=(i+k)%n;
                if(a[i]==a[ni]){
                    count++;
                }
        }
        return count;
}
