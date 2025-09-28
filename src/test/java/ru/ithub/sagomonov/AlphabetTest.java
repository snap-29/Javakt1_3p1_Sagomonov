package ru.ithub.sagomonov;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class AlphabetTest {

    Alphabet ru = Alphabet.create('А', 'я', 3);

    @Test
    void testA() {
        Assertions.assertEquals('А', ru.encode((char) ('я' - 2)));
        Assertions.assertEquals((char) ('я' - 2), ru.decode('А'));


        Assertions.assertEquals('Г', ru.encode((char) ('А')));
        Assertions.assertEquals('А', ru.decode('Г'));
    }

    @Test
    void testArrayCreation() {
        char[] alphas = IAlphabet.alphas('а', 'я');
        Assertions.assertEquals('я', alphas[alphas.length - 1]);
        for (int i = 0; i < alphas.length; i++) {
            System.out.print(alphas[i]);
        }


    }

}