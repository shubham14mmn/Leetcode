class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(!list.contains(num)){
                    list.add(num);
                }
            }
        }
        Collections.sort(list);
        if(list.size()<2){
            return -1;
        }
        return list.get(list.size()-2);
    }
}