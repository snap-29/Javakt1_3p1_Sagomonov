package ru.ithub.sagomonov;

import java.io.IOException;
import java.io.Writer;

public class AlphabetWriter extends Writer {
    private final Writer delegate;

    private final Encoder cipher;

    public AlphabetWriter(Writer delegate, Encoder cipher) {
        this.delegate = delegate;
        this.cipher = cipher;
    }

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        char[] out = new char[len];
        for (int i = 0; i < len; i++) {
            out[i] = cipher.encode(cbuf[i]);
        }
        delegate.write(out, off, len);
    }

    @Override
    public void flush() throws IOException {
        delegate.flush();
    }

    @Override
    public void close() throws IOException {
        delegate.close();
    }
}
