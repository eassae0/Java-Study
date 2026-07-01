package input_output;

import java.io.*;
import java.util.Scanner;

public class Names {
    public static void main(String[] args) {
        File file = new File("folder/names.txt");
        try {
            file.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Scanner scanner = new Scanner(System.in);
        String name;
        try (OutputStream outputStream = new BufferedOutputStream(new FileOutputStream(file, true))) {
            System.out.println("Enter name or \"exit\" to stop: ");
            while (true) {
                name = scanner.nextLine();
                if (name.equals("exit")) break;
                outputStream.write(name.getBytes());
                outputStream.write("\n".getBytes());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (InputStream inputStream = new BufferedInputStream(new FileInputStream(file))) {
            System.out.println("List of names: ");
            int a = inputStream.read();
            while (a != -1) {
                System.out.print((char) a);
                a = inputStream.read();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
