package dsa.collection;

import java.util.*;

public class ValidParentheses {

    public static boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c == '{' || c == '[' || c == '(') {
                stack.push(c);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                else{
                    char pop = stack.pop();
                    if((c == '}' && pop != '{') || (c == ']' && pop != '[') || (c == ')' && pop != '(')) {
                        return false;
                    }
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String s = "(((";

        System.out.println(isValid(s));
    }
}
