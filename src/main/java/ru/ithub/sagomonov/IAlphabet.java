package ru.ithub.sagomonov;

public interface IAlphabet extends Cipher {
    /**
     * Возвращает массив букв непрерывного алфавита.
     *
     * @param alpha начало алфавита
     * @param omega конец алфавита
     * @return массив букв непрерывного алфавита
     */
    static char[] alphas(char alpha, char omega) {
        char[] mas = new char[omega - alpha + 1];
        for (int i = 0; i < mas.length; i++) {
            mas[i] = (char) (alpha + i);
        }
        return mas;
    }

    /**
     * Возвращает true если символ принадлежит алфавиту
     *
     * @param in символ
     * @return true если символ принадлежит алфавиту
     */
    default boolean isMy(char in) {
        return true;
    }
}
