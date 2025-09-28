package ru.ithub.sagomonov;

public interface Encoder {
    /**
     * Закодировать символ.
     *
     * @param in Входной символ.
     * @return Закодированный символ.
     */
    char encode(char in);
}
