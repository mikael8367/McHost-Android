package cf;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class te implements r7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final te f4940a = new te();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q7 f4941b = q7.f4673b;

    public static final void d(String str) throws sc {
        throw new sc("UNKNOWN_INSTALL_FORMAT", str, wf.u.f35061a);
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
        return f4941b;
    }

    @Override // cf.r7
    public final pi c(File root) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        boolean zIsFile = new File(root, ".mchost-forge1122.json").isFile();
        wf.t tVar = wf.t.f35060a;
        if (!zIsFile) {
            File[] fileArrListFiles = new File(root, "libraries/net/minecraftforge/forge").listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            ArrayList arrayList = new ArrayList();
            int length = fileArrListFiles.length;
            File[] fileArr = fileArrListFiles;
            int i4 = 0;
            while (i4 < length) {
                int i10 = i4;
                File file = fileArr[i10];
                if (file.isDirectory()) {
                    arrayList.add(file);
                }
                i4 = i10 + 1;
            }
            if (arrayList.size() != 1) {
                d("One Forge installation is required.");
                throw null;
            }
            String name = ((File) wf.m.E0(arrayList)).getName();
            kotlin.jvm.internal.m.c(name);
            String strP0 = sg.k.P0(name, '-');
            String strK0 = sg.k.K0('-', name, name);
            if (!o5.d(strP0, strK0)) {
                d("Unsupported Forge generation.");
                throw null;
            }
            String strO = s.f0.o("forge-", name, ".jar");
            File file2 = new File(root, strO);
            if (!file2.isFile()) {
                d("Forge server JAR is missing: " + strO);
                throw null;
            }
            String strO2 = s.f0.o("minecraft_server.", strP0, ".jar");
            JarFile jarFile = new JarFile(file2, false);
            try {
                byte[] bytes = d.f0(jarFile, "META-INF/MANIFEST.MF").getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                Attributes mainAttributes = new Manifest(new ByteArrayInputStream(bytes)).getMainAttributes();
                String value = mainAttributes.getValue("Main-Class");
                if (value == null) {
                    d("Forge server entrypoint missing.");
                    throw null;
                }
                Pattern patternCompile = Pattern.compile("[A-Za-z_$][A-Za-z0-9_$.]*");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (!patternCompile.matcher(value).matches()) {
                    d("Unexpected Forge server entrypoint.");
                    throw null;
                }
                String value2 = mainAttributes.getValue("Class-Path");
                if (value2 == null) {
                    d("Forge server classpath missing.");
                    throw null;
                }
                List listG0 = sg.k.G0(value2, new char[]{' '}, 6);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listG0) {
                    if (!sg.k.s0((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty() || arrayList2.size() > 512) {
                    d("Invalid Forge server classpath.");
                    throw null;
                }
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    String str = (String) obj2;
                    if (!kotlin.jvm.internal.m.a(str, strO2)) {
                        ze.e(root, str);
                    } else if (!new File(root, strO2).isFile()) {
                        d("Minecraft server JAR is missing: " + strO2);
                        throw null;
                    }
                }
                jarFile.close();
                File file3 = new File(root, "user_jvm_args.txt");
                if (file3.exists()) {
                    if (file3.length() <= 65536) {
                        sg.i iVar = ze.f5435a;
                        ArrayList arrayListC = ze.c(hg.l.A(file3));
                        if (!arrayListC.isEmpty()) {
                            int size2 = arrayListC.size();
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj3 = arrayListC.get(i12);
                                i12++;
                                String str2 = (String) obj3;
                                if (x8.b.g("-Xm[sxn][0-9]+[mMgG]", "compile(...)", str2, "input", str2)) {
                                }
                            }
                        }
                    }
                    d("Custom JVM arguments require manual review. McHost controls the heap.");
                    throw null;
                }
                p7 p7Var = p7.f4570a;
                return new pi(strP0, strK0, 8, strO, tVar, "", tVar, strO, null, f4941b, "prepared-forge-legacyjar-v1", 3584);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(jarFile, th2);
                    throw th3;
                }
            }
        }
        Set set = q4.f4663a;
        File file4 = new File(root, ".mchost-forge1122.json");
        boolean zIsFile2 = file4.isFile();
        wf.u uVar = wf.u.f35061a;
        if (!zIsFile2 || file4.length() > 4096) {
            throw new sc("UNKNOWN_INSTALL_FORMAT", "Forge installation record missing.", uVar);
        }
        JSONObject jSONObject = new JSONObject(hg.l.A(file4));
        String strOptString = jSONObject.optString("minecraft");
        String version = jSONObject.optString("forge");
        Object obj4 = o5.f4487a;
        kotlin.jvm.internal.m.c(strOptString);
        if (!o5.c(strOptString, version)) {
            throw new sc("UNKNOWN_INSTALL_FORMAT", "Unsupported Forge installation record.", uVar);
        }
        String str3 = "minecraft_server." + strOptString + ".jar";
        kotlin.jvm.internal.m.f(version, "version");
        StringBuilder sb2 = new StringBuilder("forge-");
        sb2.append(strOptString);
        String str4 = "input";
        sb2.append('-');
        sb2.append(version);
        sb2.append(".jar");
        String str5 = "compile(...)";
        StringBuilder sb3 = new StringBuilder("forge-");
        sb3.append(strOptString);
        sb3.append('-');
        sb3.append(version);
        sb3.append('-');
        List listF = th.F(sb2.toString(), "forge-" + strOptString + '-' + version + "-universal.jar", l.c.n(sb3, strOptString, "-universal.jar"));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : listF) {
            if (new File(root, (String) obj5).isFile()) {
                arrayList3.add(obj5);
            }
        }
        String str6 = (String) wf.m.F0(arrayList3);
        if (str6 == null) {
            q4.a("Forge " + strOptString + " server JAR is missing or ambiguous.");
            throw null;
        }
        JarFile jarFile2 = new JarFile(new File(root, str6), false);
        try {
            byte[] bytes2 = d.f0(jarFile2, "META-INF/MANIFEST.MF").getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
            Attributes mainAttributes2 = new Manifest(new ByteArrayInputStream(bytes2)).getMainAttributes();
            if (!q4.f4663a.contains(mainAttributes2.getValue("Main-Class"))) {
                q4.a("Unexpected Forge " + strOptString + " server entrypoint.");
                throw null;
            }
            String value3 = mainAttributes2.getValue("Class-Path");
            if (value3 == null) {
                q4.a("Forge server classpath missing.");
                throw null;
            }
            List listG1 = sg.k.G0(value3, new char[]{' '}, 6);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj6 : listG1) {
                if (!sg.k.s0((String) obj6)) {
                    arrayList4.add(obj6);
                }
            }
            if (arrayList4.isEmpty() || arrayList4.size() > 512) {
                q4.a("Invalid Forge server classpath.");
                throw null;
            }
            int size3 = arrayList4.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj7 = arrayList4.get(i13);
                i13++;
                String str7 = (String) obj7;
                if (!kotlin.jvm.internal.m.a(str7, str3)) {
                    ze.e(root, str7);
                } else if (!new File(root, str3).isFile()) {
                    q4.a("Minecraft server JAR is missing: " + str3);
                    throw null;
                }
            }
            jarFile2.close();
            File file5 = new File(root, "user_jvm_args.txt");
            if (file5.exists()) {
                if (file5.length() <= 65536) {
                    sg.i iVar2 = ze.f5435a;
                    ArrayList arrayListC2 = ze.c(hg.l.A(file5));
                    if (!arrayListC2.isEmpty()) {
                        int size4 = arrayListC2.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj8 = arrayListC2.get(i14);
                            i14++;
                            String str8 = (String) obj8;
                            String str9 = str4;
                            String str10 = str5;
                            if (x8.b.g("-Xm[sxn][0-9]+[mMgG]", str10, str8, str9, str8)) {
                                str5 = str10;
                                str4 = str9;
                            }
                        }
                    }
                }
                q4.a("Custom JVM arguments require manual review. McHost controls the heap.");
                throw null;
            }
            p7 p7Var2 = p7.f4570a;
            return new pi(strOptString, version, 8, str6, tVar, "", tVar, str6, null, q7.f4673b, "prepared-forge-legacyjar-v1", 3584);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(jarFile2, th4);
                throw th5;
            }
        }
    }

    @Override // cf.r7
    public final String getId() {
        return "prepared-forge-legacyjar-v1";
    }
}
