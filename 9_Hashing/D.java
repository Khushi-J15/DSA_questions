import java.util.HashMap;

class D{
    public static String getStart(HashMap<String,String> tick){
        HashMap<String,String> revMap = new HashMap<>();

        for(String key : tick.keySet()){
            revMap.put(tick.get(key),key);
        }

        for(String key : tick.keySet()){
            if(revMap.containsKey(key) == false){
                return key;
            }
        }

        return null;
    }
    // tick = chennai, mumbai, goa, delhi = starting locations
    // revMap = bengaluru, delhi, chennai, goa = destination locations
    // if destination locations doesn't conatins starting position then we get answer.
    public static void main(String[] args){
        HashMap<String,String> tickets = new HashMap<>();
        tickets.put("Chennai","Bengaluru");
        tickets.put("Mumbai","Delhi");
        tickets.put("Goa","Chennai");
        tickets.put("Delhi","Goa");

        String start = getStart(tickets);

        while(tickets.containsKey(start)){
            System.out.print(start + " -> ");
            start = tickets.get(start);
        }
        System.out.println(start);
    }
}

// Mumbai -> Delhi -> Goa -> Chennai -> Bengaluru