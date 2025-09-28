package ru.ithub.sagomonov;

import org.apache.commons.cli.BasicParser;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import org.apache.commons.io.IOUtils;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
        Options options = new Options();
        options.addOption(Option.builder("command")
                .option("c")
                .required()
                .hasArg(true)
                .numberOfArgs(1)
                .argName("command")
                .build());
        options.addOption(Option.builder("file")
                .option("f")
                .required()
                .hasArg(true)
                .argName("file")
                .build());
        options.addOption(Option.builder("key")
                .option("k")
                .required()
                .hasArg(true)
                .argName("key")
                .type(Integer.class)
                .build());
        options.addOption(Option.builder("out")
                .option("o")
                .hasArg(true)
                .argName("out")
                .build());
        CommandLine cmd;
        CommandLineParser parser = new BasicParser();
        HelpFormatter helper = new HelpFormatter();
        try {

            cmd = parser.parse(options, args);
            //команда
            String command = cmd.getOptionValue('c');
            //входной файл (путь)
            String filePath = cmd.getOptionValue('f');

            Integer key = cmd.getParsedOptionValue('k');

            Cipher cipher = new ComplexAlphabet(
                    Arrays.asList(
                            ArrayAlphabet.create("АБВГДЁЕЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ".toCharArray(), key),
                            ArrayAlphabet.create("абвгдеёжзийклмнопрстуфхцчшщъыьэюя".toCharArray(), key),
                            Alphabet.create('A', 'Z', key),
                            Alphabet.create('a', 'z', key)
                    )
            );

            if (!Files.exists(Path.of(filePath))) {
                System.out.println("File " + filePath + " does not exists.");
                System.exit(1);
            }
            File in = new File(filePath);

            String out = cmd.getOptionValue('o');
            if (command.toLowerCase().startsWith("e")) {
                try (Reader reader = new FileReader(in);
                     Writer writer = new AlphabetWriter(out != null ? new FileWriter(out) : new PrintWriter(System.out), cipher)) {


                    IOUtils.copy(reader, writer);
                    System.exit(0);
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                    System.exit(1);
                }

            } else {
                try (Reader reader = new AlphabetReader(new FileReader(in), cipher);
                     Writer writer = out != null ? new FileWriter(out) : new PrintWriter(System.out)) {
                    IOUtils.copy(reader, writer);

                } catch (IOException e) {
                    System.out.println(e.getMessage());
                    System.exit(1);
                }

            }


        } catch (ParseException e) {
            System.out.println(e.getMessage());
            helper.printHelp("Usage:", options);
            System.exit(1);
        }

    }
}