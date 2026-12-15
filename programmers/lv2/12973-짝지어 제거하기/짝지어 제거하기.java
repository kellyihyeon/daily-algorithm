import java.util.*;

// time = 60m, 기본 메서드 호출 및 디버깅에서 헤맴
class Solution
{
    // 같은 알파벳이 2개 붙어 있는 짝 제거 -> 앞뒤로 문자열 이어 붙임 -> 반복해서 문자열 모두 제거
    // 문자열 모두 제거 가능하면 1, 아니면 0 return
    public int solution(String s)
    {
        // stack에서 peek vs c 와 동일하면 pop
            // 동일하지 않으면 push
        // stack 의 사이즈가 0이면 1, 아니면 0 리턴
        // stack 에 아무것도 없으면 push
        Stack<Character> stack = new Stack<>();
        
        for(char c : s.toCharArray()) {
            if(stack.isEmpty()) {
                stack.push(c);
                continue;
            }
            
            Character peek = stack.peek();
            
            if(peek == c) {
                stack.pop();
                continue;
            } 
            
            stack.push(c);
        }

        return stack.isEmpty() ? 1 : 0;
    }
}