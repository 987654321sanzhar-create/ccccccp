package org.example;

import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {

//        File file = new File("C:\\Users\\gfrbr\\Downloads\\data.txt");
//        file.createNewFile();
//
//        System.out.println("Сушествует "+file.exists());
//        System.out.println("Имя файла "+file.getName());
//        System.out.println("Абсолютный путь "+file.getAbsolutePath());
//
//        FileWriter writer = new FileWriter(file,true);
//        writer.write("Sanzhar - кальян\);
//        writer.write();
//        writer.close();
//
//        BufferedReader reader = new BufferedReader(new FileReader(file));
//        String line;
//        while((line = reader.readLine()) != null){
//            System.out.println(line);
//            int numbers = Integer.parseInt(line.trim());
//        }
//        reader.close();


        File file = new File("C:\\Users\\gfrbr\\Downloads\\data.txt.txt");

        FileWriter writer = new FileWriter(file,true);
        writer.write("dfbebedbdr\n");
        writer.write("wefew\n");
        writer.write("efew\n");
        writer.write("ewfew\n");
        writer.write("wefwefw\n");
        writer.close();


    }
}
