package assessment03;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Wordfrequency {
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		FileOutputStream file = new FileOutputStream("src/assessment03/words.txt");
		System.out.print("Enter text: ");
		String s1 = sc.nextLine();

		file.write(s1.getBytes());
		file.close();
		System.out.println("Data written to the file");
		Map<String, Integer> map = new HashMap<>();
		StringBuilder sb = new StringBuilder();
		try {
			FileInputStream in = new FileInputStream("src/assessment03/words.txt");
			int ch;
			while ((ch = in.read()) != -1) {
				sb.append((char) ch);
			}
            in.close();
            String[] words = sb.toString().split("\\s+");
            for (String word : words) {
				map.put(word, map.getOrDefault(word, 0) + 1);
			}
            Set<String> set=new LinkedHashSet<>();
			System.out.println("Word Frequency:");
			for (Map.Entry<String, Integer> entry : map.entrySet()) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
				set.add(entry.getKey());
			}
			System.out.println("Unique words:"+set.size());
			
			
		}
		catch (Exception e) {
			System.out.println("Error: words.txt not found");
		}

		sc.close();

	}

}
