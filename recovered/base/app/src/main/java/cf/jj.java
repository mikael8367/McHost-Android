package cf;

import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class jj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p4 f4085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kj f4086b;

    public jj(p4 fileRepository, od paperJarRepository, kj serverRepository) {
        kotlin.jvm.internal.m.f(fileRepository, "fileRepository");
        kotlin.jvm.internal.m.f(paperJarRepository, "paperJarRepository");
        kotlin.jvm.internal.m.f(serverRepository, "serverRepository");
        this.f4085a = fileRepository;
        this.f4086b = serverRepository;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    public static final void a(jj jjVar, xe.g gVar, File file) throws IOException {
        String strConcat;
        jjVar.getClass();
        file.mkdirs();
        n5.d(file, gVar);
        File file2 = new File(file, "server.properties");
        Properties properties = new Properties();
        if (file2.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    properties.load(fileInputStream);
                    fileInputStream.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(fileInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                n5.i(th4);
            }
        }
        String property = properties.getProperty("level-name");
        if (property == null || (strConcat = sg.k.V0(property).toString()) == null) {
            strConcat = "world_".concat(sg.k.T0(12, sg.r.V(gVar.f35954a, "-", "")));
            if (!new File(file, strConcat).exists()) {
                strConcat = "world";
            }
        } else {
            if (sg.k.s0(strConcat)) {
                strConcat = null;
            }
            if (strConcat == null) {
                strConcat = "world_".concat(sg.k.T0(12, sg.r.V(gVar.f35954a, "-", "")));
                if (!new File(file, strConcat).exists()) {
                    strConcat = "world";
                }
            }
        }
        properties.put("online-mode", String.valueOf(gVar.f35966n));
        properties.put("server-port", String.valueOf(gVar.f35959f));
        properties.put("gamemode", gVar.f35963k);
        properties.put("difficulty", gVar.f35964l);
        properties.put("hardcore", String.valueOf(gVar.f35969q));
        properties.put("level-name", strConcat);
        properties.put("max-players", String.valueOf(gVar.j));
        properties.put("view-distance", String.valueOf(gVar.f35961h));
        properties.put("simulation-distance", String.valueOf(gVar.f35962i));
        String string = sg.k.V0(gVar.f35965m).toString();
        if (sg.k.s0(string) || string.equalsIgnoreCase("Install McHost on Google Play") || string.equalsIgnoreCase("My Phone Server")) {
            string = "A Minecraft Server";
        }
        properties.put("motd", string);
        properties.put("server-ip", "");
        c(properties, "broadcast-rcon-to-ops", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        c(properties, "enable-status", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        c(properties, "hide-online-players", "false");
        c(properties, "enable-query", "false");
        c(properties, "enable-rcon", "false");
        c(properties, "prevent-proxy-connections", "false");
        c(properties, "network-compression-threshold", "256");
        c(properties, "level-type", kotlin.jvm.internal.m.a(gVar.J, "FLAT") ? "minecraft:flat" : "minecraft:normal");
        c(properties, "pvp", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        c(properties, "allow-flight", "false");
        c(properties, "enforce-secure-profile", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            properties.store(fileOutputStream, "Minecraft server properties");
            fileOutputStream.close();
            af.x2.b(file);
            b(new File(file, "bukkit.yml"), th.F("spawn-limits:", "water-underground-creature-spawns: 400", "chunk-gc:", "period-in-ticks: 600"));
            b(new File(file, "spigot.yml"), th.F("entity-activation-range:", "merge-radius:", "mob-spawn-range: 3", "tick-inactive-villagers: false"));
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                v6.a.e(fileOutputStream, th5);
                throw th6;
            }
        }
    }

    public static void b(File file, List list) {
        if (file.exists()) {
            try {
                String strA = hg.l.A(file);
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!sg.k.e0(strA, (String) it.next(), false)) {
                            return;
                        }
                    }
                }
                file.delete();
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static final void c(Properties properties, String str, String str2) {
        String property = properties.getProperty(str);
        if (property == null || sg.k.s0(property)) {
            properties.put(str, str2);
        }
    }
}
