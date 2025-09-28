package ru.ithub.sagomonov;

import java.io.IOException;
import java.io.Reader;

public class AlphabetReader extends Reader {
    private final Reader delegate;

    private final Decoder cipher;

    public AlphabetReader(Reader delegate, Decoder cipher) {
        this.delegate = delegate;
        this.cipher = cipher;
    }

    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        int ret = delegate.read(cbuf, off, len);
        for (int i = 0; i < ret; i++) {
            cbuf[i] = cipher.decode(cbuf[i]);
        }
        return ret;
    }

    @Override
    public void close() throws IOException {
        delegate.close();
    }
}
