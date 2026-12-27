class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] arr = new boolean[101];
        for(int i = 0;i<bulbs.size();i++){
            arr[bulbs.get(i)] =  !arr[bulbs.get(i)];
        }


        ArrayList<Integer> list = new ArrayList<>();

         for(int i = 0;i<101;i++){
            if(arr[i]==true){
                list.add(i);
            }
        }

        Collections.sort(list);
        return list;
    }
}