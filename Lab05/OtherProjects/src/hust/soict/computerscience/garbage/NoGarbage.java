package hust.soict.computerscience.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class NoGarbage {
    private static Path resolveInputPath(String[] args) {
        if (args.length > 0) {
            return Paths.get(args[0]);
        }
        Path[] candidates = new Path[] {
            Paths.get("src/hust/soict/computerscience/garbage/sample.txt"),
            Paths.get("Lab05/OtherProjects/src/hust/soict/computerscience/garbage/sample.txt"),
            Paths.get("sample.txt")
        };
        for (Path p : candidates) {
            if (Files.exists(p)) {
                return p;
            }
        }
        return candidates[0];
    }

    public static void main(String[] args) {
        Path filePath = resolveInputPath(args);
        try {
            byte[] inputBytes = Files.readAllBytes(filePath);
            long startTime = System.currentTimeMillis();
            StringBuffer outputStringBuffer = new StringBuffer();
            for (byte b : inputBytes) {
                outputStringBuffer.append((char) b);
            }
            String outputString = outputStringBuffer.toString();
            long endTime = System.currentTimeMillis();
            System.out.println("NoGarbage (StringBuffer) time: " + (endTime - startTime) + " ms (length=" + outputString.length() + ")");
        } catch (IOException e) {
            System.err.println("Cannot read file: " + filePath.toAbsolutePath());
        }
    }
}
