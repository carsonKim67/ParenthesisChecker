//Carson Kim 11.12.25
//This program checks whether or not a string has valid parenthesis (valid open and close)

import java.util.Stack;

public class ParenthesisChecker{
    public  static boolean isValid(String a){
        Stack<Character> stack = new Stack<>();

        //iterating through every character in the string
        for (int i = 0;i<s.length();i++){
            char ch = s.charAt(i);

            //character is pushed onto stack  if its an opening bracket
            if  (ch == '(' || ch == '[' || ch =='{'){
                stack.push(ch);
            }
            else if (ch == ')' || ch == ']' || ch == '}'){
                if (stack.isEmpty()){
                    return false;
                }
                char topO == stack.pop();
                if ((ch==')'&&topO!='(')||
                    (ch==']'&&topO!='[')||
                    (ch=='}'&&topO!='{')){
                    return false;
                    }
                    
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String{} testCases={""}
    }
