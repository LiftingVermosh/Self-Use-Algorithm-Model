package searchP1032;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static int res = Integer.MAX_VALUE;
    public static String InitialString, TargetString;
    public static HashMap<String, List<String>> Actions = new HashMap<>();

    public static void main(String[] args) {
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
        Scanner in = new Scanner(System.in);
        InitialString = in.next();
        TargetString = in.next();
        in.nextLine();
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.isEmpty()) {
                break;
            }
            String[] parts = line.split(" ");
            if (parts.length == 2) {
                if (Actions.containsKey(parts[0])) {
                    Actions.get(parts[0]).add(parts[1]);
                } else {
                    Actions.put(parts[0], new ArrayList<>());
                    Actions.get(parts[0]).add(parts[1]);
                }
            }
        }
        dfs(InitialString, 0);
        if (res > 10) {
            pw.println("NO ANSWER!");
        } else {
            pw.println(res);
        }
        in.close();
        pw.flush();
    }

    public static void dfs(String current, int curActTimes) {
        if (curActTimes > 10) {
            return;
        }
        if (current.equals(TargetString)) {
            res = Math.min(curActTimes, res);
            return;
        }

        for (String key : Actions.keySet()) {
            int index = current.indexOf(key);
            while (index != -1) {
                for (String replacement : Actions.get(key)) {
                    String next = current.substring(0, index) + replacement + current.substring(index + key.length());
                    dfs(next, curActTimes + 1);
                }
                index = current.indexOf(key, index + 1);
            }
        }
    }
}