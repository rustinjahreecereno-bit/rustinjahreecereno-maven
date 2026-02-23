package com.rustinjahreecereno;

import java.util.*;
import java.io.*;
import com.rustinjahreecereno.model.Student;

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.greet();

        try {
            Scanner sc = new Scanner(new File("data/student.csv"));
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
