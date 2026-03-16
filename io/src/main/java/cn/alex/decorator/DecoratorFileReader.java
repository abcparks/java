package cn.alex.decorator;

import java.io.FileNotFoundException;
import java.io.FileReader;

/**
 * Created by WCY on 2022/6/23
 */
public class DecoratorFileReader extends FileReader {

    // 构造器
    public DecoratorFileReader(String fileName) throws FileNotFoundException {
        super(fileName);
    }

}
