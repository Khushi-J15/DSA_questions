// calling guests: we can call n guests in two ways 'single' or 'in pair'
class M{
    static int callGuests(int n){
        if(n<1){ // or (n<=1)
            return 1;
        }

        int ways1 = callGuests(n-1); // calling single
        // after calling one guest single rest n-1 guests can be called single or in pair.

        int ways2 = (n-1) * callGuests(n-2); //calling in pair
        // after calling guest in pair rest n-2 guests can be called single or in pair.

        int totalWays = ways1 + ways2;
        return totalWays;
    }

    public static void main(String[] args){
        int n=4;
        System.out.println(callGuests(n));
        
    }
}

//10