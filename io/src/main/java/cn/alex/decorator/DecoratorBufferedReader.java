package cn.alex.decorator;

import lombok.Getter;
import lombok.Setter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

/**
 * Created by WCY on 2022/6/23
 */
@Getter
@Setter
public class DecoratorBufferedReader extends BufferedReader {
    private Reader reader;

    // 自定义参数, 用于特定功能
    private String name;

    public DecoratorBufferedReader(Reader in) {
        super(in);
        this.reader = in;
    }

    @Override
    public String readLine() throws IOException {
        String line = super.readLine();
        String key = "王之涣";
        if (line != null && line.contains(key)) {
            // 狸猫换太子
            if (name != null) {
                return line.replace(key, name);
            }
        }
        return line;
    }

    @Override
    public int read() {
        try {
            if (reader instanceof DecoratorFileReader) {
                return reader.read();
            } else if (reader instanceof DecoratorCharArrayReader) {
                return reader.read();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1;
    }

}
