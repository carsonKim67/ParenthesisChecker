//Carson Kim 11.12.25
//This program checks whether or not a string has valid parenthesis (valid open and close)

//import stack class from java.util library
import java.util.Stack;

//pre con - Input string must only contain "(","{",or "[", characters and/or their counterparts
//post con - Returns true if every opening bracket is closed by the same type, Brackets close in the correct order,
// and every closing bracket having a matching opening bracket
public class ParenthesisChecker{
    public  static boolean isValid(String a){
        Stack<Character> stack = new Stack<>();

        //iterating through every character in the string
        for (int i = 0;i<a.length();i++){
            char ch = a.charAt(i);

            //character is pushed onto stack  if its an opening bracket
            if  (ch == '(' || ch == '[' || ch =='{'){
                stack.push(ch);
            }
            //check for match if closing
            else if (ch == ')' || ch == ']' || ch == '}'){
                //if stack is empty, no match
                if (stack.isEmpty()){
                    return false;
                }
                //checks if top item in the stack is the counterpart to the character
                char topO = stack.pop();
                if ((ch==')'&&topO!='(')||
                    (ch==']'&&topO!='[')||
                    (ch=='}'&&topO!='{')){
                    return false;
                    }
                    
            }
        }
        //if stack is empty, all brackets were matched
        return stack.isEmpty();
    }
    //pre con -Input string must only contain "(","{",or "[", characters and/or their counterparts
    //post con - Returns true if every opening bracket is closed by the same type, Brackets close in the correct order,
// and every closing bracket having a matching opening bracket
    public static void main(String[] args) {
        System.out.println(isValid("(){}[]")); //true
        System.out.println(isValid("(]")); //false
        System.out.println(isValid("([{({})}])")); //true
        System.out.println(isValid("(([]){})")); //true
        System.out.println(isValid("{}[())()(]")); //false
        System.out.println(isValid("(){}{")); //false   

        System.out.println("");
        System.out.println("Tricky Ones:");

        //Tricky
        System.out.println(isValid("([)]")); //false
        System.out.println(isValid("([{}([)])]")); //false
    }}
