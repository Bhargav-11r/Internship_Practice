package com.dakshabhi.day7;

import java.io.*;

public class StudentFileHandling {
    public static void main(String[] args) throws IOException {

        // Writing student records
        try (BufferedWriter bw =
             new BufferedWriter(new FileWriter("students.txt"))) {

            bw.write("101, Bhargav, 85");
            bw.newLine();

            bw.write("102, Rahul, 90");
            bw.newLine();

            bw.write("103, Neha, 95");
        }

        // Reading student records
        try (BufferedReader br =
             new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                System.out.println(line);
            }
        }
    }
}
