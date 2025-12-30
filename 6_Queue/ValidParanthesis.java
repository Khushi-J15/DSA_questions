import java.util.*;

class ValidParanthesis{
    public static void main(String[] args){
        System.out.println(isValid("[(){}]"));
    }

    public static boolean isValid(String s) {
        
        if(s.length() %2 != 0) return false;
        Stack<Character> st = new Stack<>(); // Stores Opening Brackets.

        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }
            else if(ch == ')' || ch == ']' || ch == '}'){
                if(st.isEmpty()) return false;
                else if(st.peek() == '(' && ch == ')') st.pop();
                else if(st.peek() == '{' && ch == '}') st.pop();
                else if(st.peek() == '[' && ch == ']') st.pop();
                else return false;
            }
        }

        return st.isEmpty();
    }
}