class Solution {
    public String frequencySort(String s) {
         Character[] array = new Character[s.length()];

        for (int i = 0; i < s.length(); i++) {
            array[i] = s.charAt(i);
        }
        HashMap<Character, Integer> map3 = new HashMap<>();
        for (Character c : array) {
            map3.put(c, map3.getOrDefault(c, 0) + 1);
        }
        Arrays.sort(array, (a, b) -> {
            if(map3.get(b).equals(map3.get(a))){
                return Character.compare(a, b);
            }
            return map3.get(b) - map3.get(a);
            
            }
        );
        StringBuilder sb = new StringBuilder(array.length);
        for (Character c : array) {
            sb.append(c);
        }
        return sb.toString();

    }
}