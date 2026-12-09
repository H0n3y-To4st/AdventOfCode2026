package org.example.days.day1;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 {

    List<Integer> input = new ArrayList<>();
    HashMap<Integer, Integer> map = new HashMap<>();

    public void readFile() {
        try {
            Scanner scanner = new Scanner(new File("./src/main/java/org/example/days/day1/input.txt"));
            while(scanner.hasNextInt()){
                input.add(scanner.nextInt());
            }
        } catch (IOException e) {
            System.out.println("file step went wrong boss :(");
        }
    }

    public void solution(){
        readFile();

        for(int ID: input) {
            if(map.containsKey(ID)) {
                map.put(ID, map.get(ID) + 1);
            } else {
                map.put(ID, 1);
            }
        }
        List<Map.Entry<Integer, Integer>> entryList = map.entrySet().stream().sorted(Map.Entry.comparingByValue())
                                                         .collect(Collectors.toList());

        int part1 = entryList.getLast().getKey() * entryList.get(entryList.size() - 2).getKey()
                     * entryList.get(entryList.size() - 3).getKey();
        int part2 = entryList.get(0).getKey() * entryList.get(1).getKey()
                * entryList.get(2).getKey();
        System.out.println("Multiplication of most occuring: " + part1);
        System.out.println("Multiplication of least occuring: " + part2);
    }
}
