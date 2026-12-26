package io.wispforest.owosentinel;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModDependency;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/owo-sentinel-0.11.0+1.20.jar:io/wispforest/owosentinel/OwoSentinel.class */
public class OwoSentinel {
    public static final String OWO_EXPLANATION = "oωo-lib is a library used by most mods under the\nWisp Forest domain to ease development. This is\nsimply a convenient installer, as oωo is missing from your\ninstallation. Should you not trust it, feel free to head to the\nrepository and download oωo yourself.\n";
    public static final Logger LOGGER = LogManager.getLogger("oωo-sentinel");
    private static final Gson GSON = new Gson();
    public static final boolean FORCE_HEADLESS = Boolean.getBoolean("owo.sentinel.forceHeadless");

    public static void launch() {
        if (FabricLoader.getInstance().isModLoaded("owo-impl")) {
            return;
        }
        try {
            if (GraphicsEnvironment.isHeadless() || FORCE_HEADLESS || System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("mac")) {
                SentinelConsole.run();
            } else {
                SentinelWindow.open();
            }
        } catch (Exception e10) {
            LOGGER.error("Error thrown while opening sentinel! Exiting", e10);
            System.exit(1);
        }
        System.exit(0);
    }

    public static List<String> listOwoDependents() {
        ArrayList<String> list = new ArrayList<>();
        HashSet<String> used = new HashSet<>();
        for (ModContainer mod : FabricLoader.getInstance().getAllMods()) {
            for (ModDependency dependency : mod.getMetadata().getDependencies()) {
                if (dependency.getModId().equals("owo") || dependency.getModId().equals("owo-lib")) {
                    list.add(mod.getMetadata().getName() + " (explicit dependency)");
                    used.add(mod.getMetadata().getId());
                }
            }
        }
        FabricLoader.getInstance().getModContainer("owo-sentinel").flatMap((v0) -> {
            return v0.getContainingMod();
        }).ifPresent(mod2 -> {
            if (used.contains(mod2.getMetadata().getId())) {
                return;
            }
            list.add(mod2.getMetadata().getName() + " (included sentinel)");
        });
        return list;
    }

    public static void downloadAndInstall(Consumer<String> logger) throws Exception {
        logger.accept("Fetching versions");
        URL url = new URL("https://api.modrinth.com/v2/project/owo-lib/version?game_versions=[%221.20%22]&loaders=[%22fabric%22]");
        JsonArray<JsonElement> response = (JsonArray) GSON.fromJson(new InputStreamReader(url.openStream()), JsonArray.class);
        String targetVersion = ((ModContainer) FabricLoader.getInstance().getModContainer("owo-sentinel").orElseThrow()).getMetadata().getVersion().getFriendlyString();
        JsonObject latestVersion = null;
        for (JsonElement version : response) {
            JsonObject versionObject = version.getAsJsonObject();
            if (versionObject.get("version_number").getAsString().equals(targetVersion)) {
                latestVersion = versionObject;
                break;
            }
        }
        if (latestVersion != null) {
            JsonObject firstFile = latestVersion.get("files").getAsJsonArray().get(0).getAsJsonObject();
            String versionUrl = firstFile.get("url").getAsString();
            String versionFilename = firstFile.get("filename").getAsString();
            logger.accept("Found matching version: " + latestVersion.get("version_number").getAsString());
            Path filePath = FabricLoader.getInstance().getGameDir().resolve("mods").resolve(versionFilename);
            logger.accept("Downloading...");
            InputStream modStream = new URL(versionUrl).openStream();
            try {
                Files.copy(modStream, filePath, StandardCopyOption.REPLACE_EXISTING);
                if (modStream != null) {
                    modStream.close();
                }
                logger.accept("Success!");
                return;
            } catch (Throwable th2) {
                if (modStream != null) {
                    try {
                        modStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
        logger.accept("No matching version found");
    }
}
