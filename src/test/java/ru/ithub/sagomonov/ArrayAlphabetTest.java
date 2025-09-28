package ru.ithub.sagomonov;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ArrayAlphabetTest {

    ArrayAlphabet ru = ArrayAlphabet.create("АБВГДЁЕЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя".toCharArray(), 3);

    @Test
    void testA() {
        Assertions.assertEquals('А', ru.encode((char) ('я' - 2)));
        Assertions.assertEquals((char) ('я' - 2), ru.decode('А'));


        Assertions.assertEquals('Г', ru.encode((char) ('А')));
        Assertions.assertEquals('А', ru.decode('Г'));
    }

}