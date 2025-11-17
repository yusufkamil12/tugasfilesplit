import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplitter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Masukkan path file teks: ");
            String filePath = scanner.nextLine();


            System.out.print("Masukkan jumlah baris per bagian: ");
            int linesPerPart = scanner.nextInt();
            scanner.nextLine(); // consume newline


            BufferedReader reader = new BufferedReader(new FileReader(filePath));

            Queue<String> queue = new LinkedList<>();
            String line;
            int fileCounter = 1;

            while ((line = reader.readLine()) != null) {
                queue.add(line);

                if (queue.size() == linesPerPart) {
                    writePart(queue, fileCounter);
                    fileCounter++;
                }
            }


            if (!queue.isEmpty()) {
                writePart(queue, fileCounter);
            }

            reader.close();
            System.out.println("\nPemotongan file selesai.");

        } catch (Exception e) {
            e.printStackTrace();
        }

        scanner.close();
    }


    private static void writePart(Queue<String> queue, int partNumber) {
        try {
            String fileName = "part_" + partNumber + ".txt";
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

            while (!queue.isEmpty()) {
                writer.write(queue.poll());
                writer.newLine();
            }

            writer.close();
            System.out.println("Membuat file: " + fileName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
