public class arrayS {
public void isDuplicated(){
int[]numbers={12,45,12,43,87};


for(int i=0;i<numbers.length;i++){
    for(int j=i+ 1;j<numbers.length;j++){
        if(numbers[i]==numbers[j]){
            System.out.println("Duplicate Numbers: "+numbers[i]);
        }
    }
}
}

public void twoSum(){
    int[]numbers={12,45,12,43,87};
    int target=55;
    System.out.println("Two sum problem:  ");
    for(int i=0;i<numbers.length;i++){
        for(int j=i+1;i<numbers.length;j++){
        if(numbers[i]+numbers[j]==target)
            System.out.print(numbers[i]+ " and "+ numbers[j]);
        }
    }
}
public void isMaximum(){
     int[]numbers={12,45,98,43,87};
     int max=numbers[0];
     for(int i=0;i<numbers.length;i++){
        if(numbers[i]>max)
            max=numbers[i];
        
     }
     System.out.println("Maximum : "+max);
}
public void isMinimum(){
   int[]numbers={12,45,98,43,87,2};
   int min=numbers[0];
   for(int i=0;i<numbers.length;i++){
    if(numbers[i]<min){
        min=numbers[i];
    }
   } 
   System.out.println("Minimum: "+min);
}

public int  linearsearch(int[]arr,int target){
    for(int i=0;i<arr.length;i++){
        if(arr[i]==target){
            System.out.println("Exists");
        }else{
            System.out.println("Does not exists");
        }
break;
    }
return -1;

}
   public static void main(String[] args) {
       int[]numbers={12,45,12,43,87};
    int target=12;
arrayS arr=new arrayS();
arr.isDuplicated();
arr.isMaximum();
arr.isMinimum();
arr.linearsearch(numbers, target);

   }
}
