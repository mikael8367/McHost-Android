package io.wispforest.owosentinel;

import java.io.PrintStream;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/owo-sentinel-0.11.0+1.20.jar:io/wispforest/owosentinel/SentinelConsole.class */
public class SentinelConsole {
    public static void run() throws Exception {
        System.out.println("oωo-lib is required to run the following mods:");
        for (String dependent : OwoSentinel.listOwoDependents()) {
            System.out.println("- " + dependent);
        }
        System.out.println("\noωo-lib is a library used by most mods under the\nWisp Forest domain to ease development. This is\nsimply a convenient installer, as oωo is missing from your\ninstallation. Should you not trust it, feel free to head to the\nrepository and download oωo yourself.\n");
        System.out.print("Download and install (Y/n): ");
        Scanner in = new Scanner(System.in);
        boolean install = false;
        try {
            String answer = in.next();
            install = answer.isBlank() || answer.toLowerCase(Locale.ROOT).startsWith("y");
        } catch (Exception e10) {
            System.out.println("<stdin blocked>");
        }
        if (install) {
            PrintStream printStream = System.out;
            Objects.requireNonNull(printStream);
            OwoSentinel.downloadAndInstall(printStream::println);
            return;
        }
        System.out.println("You can install oωo-lib at https://modrinth.com/mod/owo-lib.");
    }
}
