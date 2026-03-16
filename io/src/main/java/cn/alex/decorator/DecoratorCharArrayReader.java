package cn.alex.decorator;

import java.io.CharArrayReader;
import java.io.IOException;

/**
 * Created by WCY on 2022/6/23
 */
public class DecoratorCharArrayReader extends CharArrayReader {

    public DecoratorCharArrayReader(char[] buf) {
        super(buf);
    }

    @Override
    public int read() throws IOException {
        int read = super.read();
        if (read != -1) {
            read++;
        }
        return read;
    }
}
