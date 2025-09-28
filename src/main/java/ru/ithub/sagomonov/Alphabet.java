package ru.ithub.sagomonov;

public final class Alphabet implements IAlphabet {
    /**
     * Начало алфавита.
     */
    private final char alpha;

    /**
     * Конец алфавита.
     */
    private final char omega;

    /**
     * Отступ.
     */
    private final int shift;


    private Alphabet(char alpha, char omega, int shift) {
        this.alpha = alpha;
        this.omega = omega;
        this.shift = shift;
    }

    public static Alphabet create(char alpha, char omega, int shift) {
        if (alpha >= omega) {
            throw new IllegalArgumentException("Начало алфавита должно быть меньше");
        }
        if (shift >= omega - alpha) {
            throw new IllegalArgumentException("Смещение не должно привосходить длинну алфавита");
        }
        if (shift <= 0) {
            throw new IllegalArgumentException("Смещение не должно быть меньше 0");
        }
        return new Alphabet(alpha, omega, shift);

    }

    @Override
    public char encode(char in) {
        if (!isMy(in)) {
            return in;
        }
        int r = in + shift;
        if (r > omega) {
            r = alpha + (r - omega) - 1;
        }

        return (char) r;
    }

    @Override
    public char decode(char in) {
        if (!isMy(in)) {
            return in;
        }
        int r = in - shift;
        if (r < alpha) {
            r = omega - alpha + r + 1;
        }

        return (char) r;
    }

    @Override
    public boolean isMy(char in) {
        return in >= alpha && in <= omega;
    }
}
