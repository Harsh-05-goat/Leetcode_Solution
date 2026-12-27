class Solution {
    public String trafficSignal(int timer) {
        String a="Green";
        String b="Orange";
        String c="Red";
        String str="Invalid";
        if(timer==0){
            return a;
        }
        else if(timer==30){
            return b;
        }
        else if(30<timer && timer<=90){
            return c;
        }
        else{
            return str;
        }
    }
}