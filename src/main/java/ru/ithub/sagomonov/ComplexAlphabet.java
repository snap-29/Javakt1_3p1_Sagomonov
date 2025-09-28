package ru.ithub.sagomonov;

import java.util.List;

public final class ComplexAlphabet implements IAlphabet {
    private final List<IAlphabet> alphabets;

    public ComplexAlphabet(List<IAlphabet> alphabets) {
        this.alphabets = alphabets;
    }

    @Override
    public char encode(char in) {
        for (IAlphabet alphabet : alphabets) {
            if (alphabet.isMy(in)) {
                return alphabet.encode(in);
            }
        }
        return in;
    }

    @Override
    public char decode(char in) {
        for (IAlphabet alphabet : alphabets) {
            if (alphabet.isMy(in)) {
                return alphabet.decode(in);
            }
        }
        return in;
    }
}
