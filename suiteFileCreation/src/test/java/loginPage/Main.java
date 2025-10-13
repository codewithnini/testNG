package loginPage;

import org.testng.annotations.Test;

class Main {
   
    
    @Test
    public void test1() {
    	  int [] arr = {0,1,0,1,0,1,1,1,0,1,0,1};
          int left = 0;
          int right = arr.length;
          int count=0;
          while(left<right){
              if( arr[count]==0){
            	  left++;
              }
               if( arr[count]==1){
                  right--;
              }
               
          }
          count++;
          System.out.println(left+"Try programiz.pro"+right);
    }
}

