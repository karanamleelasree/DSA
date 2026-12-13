package set1;

import java.util.LinkedHashMap;

public class CharacterFrequency {

    public static void main(String[] args) {

        String str = "banana";

        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : map.keySet()) {
            System.out.print(ch + "=" + map.get(ch) + " ");
        }
    }
}