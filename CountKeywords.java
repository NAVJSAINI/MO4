import java.io.*;
import java.util.*;

public class CountKeywords {
    // Define all Java keywords + true, false, null
    private static final String[] keywordString = {
        "abstract", "assert", "boolean", "break", "byte", "case", "catch",
        "char", "class", "const", "continue", "default", "do", "double",
        "else", "enum", "extends", "final", "finally", "float", "for", 
        "goto", "if", "implements", "import", "instanceof", "int", 
        "interface", "long", "native", "new", "package", "private", 
        "protected", "public", "return", "short", "static", "strictfp", 
        "super", "switch", "synchronized", "this", "throw", "throws", 
        "transient", "try", "void", "volatile", "while", "true", "false", "null"
    };

    private static final Set<String> keywordSet = 
        new HashSet<>(Arrays.asList(keywordString));

    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("Usage: java CountKeywords <JavaFile>");
            System.exit(1);
        }

        File file = new File(args[0]);
        if (!file.exists()) {
            System.out.println("File " + args[0] + " does not exist");
            System.exit(2);
        }

        System.out.println("The number of keywords in " + args[0] +
                           " is " + countKeywords(file));
    }

    public static int countKeywords(File file) throws Exception {
        int count = 0;
        boolean inBlockComment = false;
        boolean inString = false;

        try (Scanner input = new Scanner(file)) {
            while (input.hasNextLine()) {
                String line = input.nextLine().trim();

                // Handle block comments
                if (inBlockComment) {
                    if (line.contains("*/")) {
                        inBlockComment = false;
                    }
                    continue;
                }

                // Skip single-line comments
                if (line.startsWith("//")) {
                    continue;
                }

                // Check for start of block comment
                if (line.startsWith("/*")) {
                    inBlockComment = true;
                    continue;
                }

                // Handle strings and words
                StringTokenizer st = new StringTokenizer(line, 
                    " \t\n\r\f(){}[];.,+-/*<>=\"", true);

                while (st.hasMoreTokens()) {
                    String token = st.nextToken();

                    // Skip string literals
                    if (token.equals("\"")) {
                        inString = !inString;
                        continue;
                    }
                    if (inString) continue;

                    if (keywordSet.contains(token)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
