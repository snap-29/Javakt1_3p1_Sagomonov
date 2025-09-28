package ru.ithub.sagomonov;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public final class ArrayAlphabet implements IAlphabet {
    /**
     * Ассоциативный список символ -> позиция.
     */
    private final Map<Character, Integer> alphasMap;

    /**
     * Ассоциативный список позиция -> символ.
     */
    private final Map<Integer, Character> posAlphaMap;

    /**
     * Отступ.
     */
    private final int shift;

    public ArrayAlphabet(Map<Character, Integer> alphasMap,
                         Map<Integer, Character> posAlphaMap,
                         int shift) {
        this.alphasMap = alphasMap;
        this.posAlphaMap = posAlphaMap;
        this.shift = shift;
    }


    public static ArrayAlphabet create(char[] alphas, int shift) {
        if (shift <= 0) {
            throw new IllegalArgumentException("Смещение не должно быть меньше 0");
        }

        if (shift >= alphas.length) {
            throw new IllegalArgumentException("Смещение должно не превышать размер алфавита");
        }

        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < alphas.length; i++) {
            set.add(alphas[i]);
        }
        if (set.size() != alphas.length) {
            throw new IllegalArgumentException("массив не уникален");
        }

        //Ассоциативный список символ -> позиция
        HashMap<Character, Integer> alphasMap = new HashMap<>();
        for (int i = 0; i < alphas.length; i++) {
            alphasMap.put(alphas[i], i);
        }
        HashMap<Integer, Character> posAlphaMap = new HashMap<>();
        for (int i = 0; i < alphas.length; i++) {
            posAlphaMap.put(i, alphas[i]);
        }
        return new ArrayAlphabet(alphasMap, posAlphaMap, shift);
    }

    @Override
    public char encode(char in) {
        if (!isMy(in)) {
            return in;
        }
        int pos = alphasMap.get(in);

        int r = pos + shift;
        if (r >= alphasMap.size()) {
            r = r - alphasMap.size();
        }

        return posAlphaMap.get(r);
    }

    @Override
    public char decode(char in) {
        if (!isMy(in)) {
            return in;
        }

        int r = alphasMap.get(in) - shift;
        if (r < 0) {
            r = alphasMap.size() + r;
        }
        return posAlphaMap.get(r);
    }

    @Override
    public boolean isMy(char in) {
        return alphasMap.containsKey(in);
    }
}
