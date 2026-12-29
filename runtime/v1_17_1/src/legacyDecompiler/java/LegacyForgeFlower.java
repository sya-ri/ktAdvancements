import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.Manifest;

/** Runs the bundle's own decompiler with the target server's toolchain. */
public final class LegacyForgeFlower {
    public static void main(String[] args) throws IOException, InterruptedException {
        String java;
        try (var stream = LegacyForgeFlower.class.getResourceAsStream("/META-INF/MANIFEST.MF")) {
            java = new Manifest(stream).getMainAttributes().getValue("Java-Executable");
        }
        var command = new ArrayList<>(List.of(
            java, "-Xmx4G", "-cp", System.getProperty("java.class.path"),
            "org.jetbrains.java.decompiler.main.decompiler.ConsoleDecompiler"
        ));
        command.addAll(List.of(args));
        System.exit(new ProcessBuilder(command).inheritIO().start().waitFor());
    }
}
