package cf;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.jar.Attributes;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class se implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final se f4853a = new se();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f4854b = q7.f4673b;

    public static final File d(File file, String str) throws IOException {
        if (sg.r.Y(str, "libraries/", false) && sg.r.P(str, ".jar", false) && !sg.k.f0(str, ':') && !sg.k.f0(str, '\\')) {
            List listG0 = sg.k.G0(str, new char[]{'/'}, 6);
            if (!listG0.isEmpty()) {
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    if (!wf.l.W(new String[]{"", ".", ".."}).contains((String) it.next())) {
                    }
                }
            }
            File file2 = new File(file, str);
            if (!file2.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath()) || !file2.isFile()) {
                e("Forge library missing: ".concat(str));
                throw null;
            }
            JarFile jarFile = new JarFile(file2);
            try {
                if (jarFile.entries().hasMoreElements()) {
                    jarFile.close();
                    return file2;
                }
                e("Empty Forge library.");
                throw null;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(jarFile, th2);
                    throw th3;
                }
            }
        }
        e("Unsafe Forge library path.");
        throw null;
    }

    public static final void e(String str) throws sc {
        throw new sc("UNSUPPORTED", str, wf.u.f35061a);
    }

    @Override // cf.r7
    public final void a(File root, pi profile) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        if (!c(root).equals(profile)) {
            throw new IllegalStateException("Forge layout changed.");
        }
    }

    @Override // cf.r7
    public final q7 b() {
        return f4854b;
    }

    @Override // cf.r7
    public final pi c(File root) {
        Throwable th2;
        kotlin.jvm.internal.m.f(root, "root");
        File[] fileArrListFiles = new File(root, "libraries/net/minecraftforge/forge").listFiles();
        int i4 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                arrayList.add(file);
            }
        }
        int i10 = 1;
        if (arrayList.size() != 1) {
            e("Requires one complete Forge loader layout.");
            throw null;
        }
        String name = ((File) wf.m.E0(arrayList)).getName();
        Pattern patternCompile = Pattern.compile("(26\\.1(?:\\.[0-9]+)?)-([0-9]+\\.[0-9]+\\.[0-9]+)");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.c(name);
        Matcher matcher = patternCompile.matcher(name);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVar = !matcher.matches() ? null : new sg.g(matcher, name);
        if (gVar == null) {
            e("This Forge generation is not implemented. Legacy Forge needs a separate adapter and compatible Java.");
            throw null;
        }
        String str = (String) ((sg.f) gVar.a()).get(1);
        String str2 = (String) ((sg.f) gVar.a()).get(2);
        String strO = s.f0.o("libraries/net/minecraftforge/forge/", name, "/unix_args.txt");
        File file2 = new File(root, strO);
        if (!file2.isFile() || file2.length() > 65536) {
            e("Missing Forge launch metadata.");
            throw null;
        }
        String strO2 = s.f0.o("forge-", name, "-shim.jar");
        List listF = th.F("-Djava.net.preferIPv6Addresses=system", "-XX:+UseCompactObjectHeaders", "-jar", strO2);
        sg.i iVar = ze.f5435a;
        if (!ze.c(hg.l.A(file2)).equals(listF)) {
            e("Unrecognized Forge shim launch arguments.");
            throw null;
        }
        File file3 = new File(root, "user_jvm_args.txt");
        if (file3.exists()) {
            if (file3.length() <= 65536) {
                ArrayList arrayListC = ze.c(hg.l.A(file3));
                if (!arrayListC.isEmpty()) {
                    int size = arrayListC.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayListC.get(i11);
                        i11++;
                        th2 = null;
                        String str3 = (String) obj;
                        if (x8.b.g("-Xm[sx][0-9]+[mMgG]", "compile(...)", str3, "input", str3)) {
                        }
                    }
                }
            } else {
                th2 = null;
            }
            e("Custom Forge JVM arguments require manual review. McHost controls the heap.");
            throw th2;
        }
        JarFile jarFile = new JarFile(new File(root, strO2), false);
        try {
            byte[] bytes = d.f0(jarFile, "META-INF/MANIFEST.MF").getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            Attributes mainAttributes = new Manifest(new ByteArrayInputStream(bytes)).getMainAttributes();
            if (!kotlin.jvm.internal.m.a(mainAttributes.getValue("Main-Class"), "net.minecraftforge.bootstrap.shim.Main")) {
                e("Unexpected Forge shim entrypoint.");
                throw null;
            }
            String value = mainAttributes.getValue("Class-Path");
            if (value == null) {
                e("Forge shim classpath missing.");
                throw null;
            }
            List listG0 = sg.k.G0(value, new char[]{' '}, 6);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listG0) {
                if (!sg.k.s0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj3 = arrayList2.get(i12);
                i12++;
                d(root, (String) obj3);
                i4 = i4;
            }
            int i13 = i4;
            Properties properties = new Properties();
            StringReader stringReader = new StringReader(d.e0(jarFile, "bootstrap-shim.properties", 1048576));
            try {
                properties.load(stringReader);
                stringReader.close();
                if (!kotlin.jvm.internal.m.a(properties.getProperty("Java-Version"), "25") || !kotlin.jvm.internal.m.a(properties.getProperty("Main-Class"), "net.minecraftforge.bootstrap.ForgeBootstrap") || !kotlin.jvm.internal.m.a(properties.getProperty("Arguments"), "--launchTarget forge_server")) {
                    e("Unsupported Forge bootstrap contract.");
                    throw null;
                }
                List<String> listK = rg.l.K(rg.l.C(sg.k.w0(d.e0(jarFile, "bootstrap-shim.list", 1048576)), new ab(26)));
                if (listK.isEmpty() || listK.size() > 4096) {
                    e("Invalid Forge library inventory.");
                    throw null;
                }
                for (String str4 : listK) {
                    char[] cArr = new char[i10];
                    cArr[i13] = '\t';
                    List listG1 = sg.k.G0(str4, cArr, 6);
                    if (listG1.size() == 3) {
                        CharSequence input = (CharSequence) listG1.get(i13);
                        Pattern patternCompile2 = Pattern.compile("[a-fA-F0-9]{64}");
                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                        kotlin.jvm.internal.m.f(input, "input");
                        if (patternCompile2.matcher(input).matches()) {
                            if (!sg.r.R(d.m(d(root, "libraries/" + ((String) listG1.get(2))), "SHA-256", new af.w0(8)), (String) listG1.get(0))) {
                                e("Forge library checksum mismatch.");
                                throw null;
                            }
                            i13 = 0;
                            i10 = 1;
                        }
                    }
                    e("Invalid Forge library hash inventory.");
                    throw null;
                }
                jarFile.close();
                List listI0 = wf.m.I0(listF, 2);
                p7 p7Var = p7.f4570a;
                return new pi(str, str2, 25, strO, listI0, "", wf.t.f35060a, strO2, null, f4854b, "prepared-forge-shim-v1", 3584);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    v6.a.e(stringReader, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                v6.a.e(jarFile, th5);
                throw th6;
            }
        }
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-forge-shim-v1";
    }
}
