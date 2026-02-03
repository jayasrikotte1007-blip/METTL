class Solution{
static int checkEven(int n){
if(n%2==0){
return 2;
}else{
return 1;
}
}
public static void main(String[] args){
int n = 12;
int result = checkEven(n);
System.out.println(result);
}
} 