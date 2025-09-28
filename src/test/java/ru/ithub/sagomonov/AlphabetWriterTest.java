package ru.ithub.sagomonov;

import org.apache.commons.io.IOUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;


class AlphabetWriterTest {

    private int shift = 5;
    private Cipher cipher = new ComplexAlphabet(
            Arrays.asList(
                    ArrayAlphabet.create("АБВГДЁЕЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ".toCharArray(), shift),
                    ArrayAlphabet.create("абвгдеёжзийклмнопрстуфхцчшщъыьэюя".toCharArray(), shift),
                    Alphabet.create('A','Z', shift),
                    Alphabet.create('a','z', shift)
            )
    );
@Test
    void testB () throws Exception {
        try (InputStream is = AlphabetWriterTest.class.getResourceAsStream("war_and_peace.txt");
             Reader reader = new InputStreamReader(is);
             Writer writer = new AlphabetWriter(new FileWriter("target/war_and_peace_enc.txt"), cipher);
        ) {


            IOUtils.copy(reader, writer);
        }

        try(
            Reader reader = new AlphabetReader(new FileReader("target/war_and_peace_enc.txt"), cipher);
            Writer writer = new FileWriter("target/war_and_peace.txt") ) {
            IOUtils.copy(reader, writer);
        }

        try (InputStream is = AlphabetWriterTest.class.getResourceAsStream("war_and_peace.txt");){

            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            IOUtils.copy(is, bos);

            Assertions.assertArrayEquals(bos.toByteArray(), Files.readAllBytes(Path.of("target/war_and_peace.txt")));

        }
    }


}