package com.stack;

import java.util.Scanner;

public class Main {

    public static  String reverseString(String input){
        var stack = new StackAL<Character>();
        for(char c:input.toCharArray()){
            stack.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.getStack().isEmpty()){
            sb.append(stack.pop());
        }
        return sb.toString();
    }

    public static Boolean isBalancedParentheses(String parentheses){
        if(parentheses.length() % 2 != 0) return false;
        var stack = new StackAL<Character>();
        var openedParenthesis = '(';
        var closedParenthesis = ')';
        for(char c:parentheses.toCharArray()){
            if(c == openedParenthesis) stack.push(c);
            else if(c==closedParenthesis){
                if(stack.getStack().isEmpty()) return false;
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    public static StackAL<Integer>  sortStack(StackAL<Integer> stack){
        var tmpStack = new StackAL<Integer>();
        while (!stack.isEmpty()){
            var top = stack.pop();
            while (!tmpStack.isEmpty() && tmpStack.peek() > top){
                stack.push(tmpStack.pop());
            }
            tmpStack.push(top);
        }
        while (!tmpStack.isEmpty()){
            stack.push(tmpStack.pop());
        }
        return  stack;
    }

    public static void main(String[] args){
//        var stack = new Stack(5);
//        stack.getTop();
//        stack.getHeight();
//        stack.printStack();
//        stack.push(6);
//        stack.push(6);
//        stack.getTop();
//        stack.getHeight();
//        stack.printStack();
//        stack.pop();
//        stack.getTop();
//        stack.getHeight();
//        stack.printStack();
          var stack = new StackAL<Integer>();
          stack.push(2);
          stack.push(7);
          stack.push(9);
          stack.printStack();
          var sortedStack = sortStack(stack);
          sortedStack.printStack();
//          stack.printStack();
//          System.out.println("Removed item value:"+stack.pop());
//          stack.printStack();
//          System.out.print("Enter a string:");
//          var scanner = new Scanner(System.in);
//          var entredString = scanner.nextLine();
//          System.out.println("Reversed string:"+reverseString(entredString));
//            System.out.println("Removed item value:"+stack.pop());
////            stack.printStack();
//            System.out.print("Enter a string:");
//            var scanner = new Scanner(System.in);
//            var entredString = scanner.nextLine();
//            System.out.println("Is balanced parentheses:"+isBalancedParentheses(entredString));




    }
}
