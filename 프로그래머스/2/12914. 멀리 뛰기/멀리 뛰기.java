class Solution {
    public long solution(int n) {
        long answer = 0;
        final int ONE = 1;
        final int TWO = 2;
        final int THREE = 3;
        final int FOUR  = 5;
        final int FIVE = 8;
      
        if(n == 1){
            answer = ONE;
        }else if(n==2){
            answer = TWO;
        }else if(n==3){
            answer = THREE;
        }else if(n==4){
            answer = FOUR;
        }else if(n==5){
            answer = FIVE;
        }
        if(n > 5){
            long prePrev = 3;
            long prev = 5;
            long current = 8;
            for(int i = 0; i < n - 5; i++){
                prePrev = prev; //5 8
                prev = current; //8 13
                current = (prePrev + prev) % 1234567; //13 22
            }
            answer = current;
        }
  
        return answer;
        
        }
    }

  /*    
    long answer = 1;
        if(n % 2 == 0){
            for(int i = 1; i <= n / 2; i++){
                if(i == n / 2){
                    answer++;
                    break;
                }
                answer += n - i;
            }
        }else{
            for(int i = 1; i <= n / 2; i++){
                answer += n - i;
            }
        }
    */