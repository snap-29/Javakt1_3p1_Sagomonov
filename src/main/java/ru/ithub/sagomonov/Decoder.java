package ru.ithub.sagomonov;

public interface Decoder {

    /**
     * Декодировать символ.
     *
     * @param in Входной символ.
     * @return Декодированный символ.
     */
    char decode(char in);
}
