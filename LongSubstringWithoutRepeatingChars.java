import java.util.HashMap; 
class LongSubstringWithoutRepeatingChars{ 
    static int LongestSubString(String s){
        HashMap<Character , Integer> hm=new HashMap<>(); 
        int i=0; 
        int maxWindow=1; 
        for(int j=0;j<s.length();j++){
            // Expanding
            char ch=s.charAt(j); 
            int prevFreq=hm.getOrDefault(ch,0+1);
            hm.put(ch,prevFreq+1);
            // this expansion can lead to invalid window
            if(hm.get(ch)>1){ 
                // Shrink
                char iChar=s.charAt(i);
                hm.put(iChar,hm.get(iChar)-1);
                i++; 
            } 
            // it became a valid window
            maxWindow =Math.max(maxWindow,j-i+1);
        } return maxWindow;
     }
    public static void main(String[] args){
        String s="abbcabaacab"; 
            System.out.println(LongestSubString(s));
    }
}