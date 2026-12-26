package cf;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.system.Os;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f4208a;

    static {
        w[] wVarArrValues = w.values();
        int iJ0 = wf.a0.j0(wVarArrValues.length);
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        for (w wVar : wVarArrValues) {
            linkedHashMap.put(wVar, new dh.b());
        }
        f4208a = linkedHashMap;
    }

    public static final void a(l5 l5Var, Context context, File file) {
        File file2 = new File(context.getApplicationInfo().nativeLibraryDir);
        File file3 = new File(file, "lib");
        file3.mkdirs();
        File file4 = new File(file3, "server");
        file4.mkdirs();
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file5 : fileArrListFiles) {
                String name = file5.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (sg.r.Y(name, "lib", false)) {
                    String name2 = file5.getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    if (sg.k.e0(name2, ".so", false)) {
                        String name3 = file5.getName();
                        kotlin.jvm.internal.m.e(name3, "getName(...)");
                        String lowerCase = name3.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                        if (!lowerCase.equals("liblightmc.so") && !lowerCase.equals("libpumpkin.so") && !lowerCase.equals("libcuberite.so") && !sg.k.e0(lowerCase, "lightmc", false) && !sg.k.e0(lowerCase, "pumpkin", false) && !sg.k.e0(lowerCase, "cuberite", false)) {
                            arrayList.add(file5);
                        }
                    }
                }
            }
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                File file6 = (File) obj;
                ArrayList arrayListG = th.G(new File(file3, file6.getName()));
                if (kotlin.jvm.internal.m.a(file6.getName(), "libjvm.so")) {
                    arrayListG.add(new File(file4, "libjvm.so"));
                }
                int size2 = arrayListG.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayListG.get(i10);
                    i10++;
                    i(file6, (File) obj2);
                }
            }
        }
        File file7 = new File(file2, w.JRE25.b());
        if (file7.isFile()) {
            File file8 = new File(file, "bin/java");
            File parentFile = file8.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            i(file7, file8);
            b(file8, 493);
        }
    }

    public static void b(File file, int i4) {
        try {
            Os.chmod(file.getAbsolutePath(), i4);
        } catch (Exception unused) {
            file.setExecutable((i4 & 64) != 0, true);
            file.setReadable((i4 & 256) != 0, true);
        }
    }

    public static void c(Context context, w version) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(version, "version");
        File file = new File(h(context, version), "lib");
        Iterator it = th.F("liblightmc.so", "libpumpkin.so", "lightmc", "pumpkin").iterator();
        while (it.hasNext()) {
            try {
                new File(file, (String) it.next()).delete();
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static File e(Context context, w version) {
        Object obj;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(version, "version");
        File file = new File(context.getApplicationInfo().nativeLibraryDir, version.b());
        if (file.exists()) {
            return file;
        }
        File fileH = h(context, version);
        File file2 = new File(fileH, "bin/java");
        if (file2.exists()) {
            return file2;
        }
        hg.h hVar = new hg.h(hg.l.F(fileH));
        while (true) {
            obj = null;
            if (!hVar.hasNext()) {
                break;
            }
            Object next = hVar.next();
            File file3 = (File) next;
            if (kotlin.jvm.internal.m.a(file3.getName(), "java")) {
                File parentFile = file3.getParentFile();
                if (kotlin.jvm.internal.m.a(parentFile != null ? parentFile.getName() : null, "bin")) {
                    obj = next;
                    break;
                }
            }
        }
        return (File) obj;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Map] */
    public static boolean f(Context context, w wVar) {
        Object objI;
        File file = new File(h(context, wVar), "EXTRACTED");
        try {
            objI = j(context, wVar);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (vf.i.b(objI) != null) {
            return false;
        }
        String str = (String) objI;
        if (!file.isFile()) {
            return false;
        }
        String string = sg.k.V0(hg.l.A(file)).toString();
        StringBuilder sbR = s.f0.r(str, "-v");
        sbR.append(wVar.f5133a);
        sbR.append('-');
        bi biVar = bi.f3317a;
        sbR.append(((ai) wf.z.m0(wVar, bi.f3318b)).f3247b);
        return kotlin.jvm.internal.m.a(string, sbR.toString());
    }

    public static boolean g(Context context, w version) {
        Object objI;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(version, "version");
        File fileH = h(context, version);
        c(context, version);
        if (!f(context, version)) {
            return false;
        }
        w wVar = w.JRE25;
        if (version == wVar) {
            File file = new File(context.getApplicationInfo().nativeLibraryDir);
            List<vf.g> listF = th.F(new vf.g(new File(fileH, "bin/java"), new File(file, wVar.b())), new vf.g(new File(fileH, "lib/libjli.so"), new File(file, "libjli.so")), new vf.g(new File(fileH, "lib/libjava.so"), new File(file, "libjava.so")), new vf.g(new File(fileH, "lib/libz.so"), new File(file, "libz.so")), new vf.g(new File(fileH, "lib/server/libjvm.so"), new File(file, "libjvm.so")));
            if (!listF.isEmpty()) {
                for (vf.g gVar : listF) {
                    File file2 = (File) gVar.f34445a;
                    File file3 = (File) gVar.f34446b;
                    if (!file3.isFile()) {
                        return false;
                    }
                    try {
                        objI = Boolean.valueOf(kotlin.jvm.internal.m.a(Os.readlink(file2.getAbsolutePath()), file3.getAbsolutePath()));
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    Object obj = Boolean.FALSE;
                    if (objI instanceof vf.h) {
                        objI = obj;
                    }
                    if (!((Boolean) objI).booleanValue()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static File h(Context context, w version) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(version, "version");
        if (version == w.JRE25) {
            return new File(context.getFilesDir(), "jre");
        }
        return new File(context.getFilesDir(), "jre" + version.f5133a);
    }

    public static void i(File file, File file2) {
        boolean zA;
        try {
            zA = kotlin.jvm.internal.m.a(Os.readlink(file2.getAbsolutePath()), file.getAbsolutePath());
        } catch (Exception unused) {
            zA = false;
        }
        if (zA) {
            return;
        }
        try {
            file2.delete();
            Os.symlink(file.getAbsolutePath(), file2.getAbsolutePath());
        } catch (Exception unused2) {
            try {
                hg.l.t(file, file2, true, 4);
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046 A[PHI: r3
      0x0046: PHI (r3v10 java.lang.String) = (r3v5 java.lang.String), (r3v9 java.lang.String) binds: [B:11:0x0044, B:22:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    public static String j(Context context, w wVar) {
        Object objI;
        String str;
        String str2 = "arm64-v8a";
        List listE = th.E("arm64-v8a");
        kotlin.jvm.internal.m.f(context, "context");
        xf.b bVarR = th.r();
        String str3 = context.getApplicationInfo().nativeLibraryDir;
        if (str3 == null) {
            str3 = "";
        }
        String lowerCase = str3.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        int i4 = 0;
        Object obj = null;
        if (!sg.k.e0(lowerCase, "arm64", false) && !new File(str3, "libjre_java.so").exists()) {
            String str4 = "x86_64";
            if (sg.k.e0(lowerCase, "x86_64", false)) {
                str2 = str4;
            } else {
                String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
                kotlin.jvm.internal.m.e(SUPPORTED_ABIS, "SUPPORTED_ABIS");
                int length = SUPPORTED_ABIS.length;
                while (true) {
                    if (i4 >= length) {
                        str = null;
                        break;
                    }
                    str = SUPPORTED_ABIS[i4];
                    if (kotlin.jvm.internal.m.a(str, "arm64-v8a")) {
                        break;
                    }
                    i4++;
                }
                if (str == null) {
                    String[] SUPPORTED_ABIS2 = Build.SUPPORTED_ABIS;
                    kotlin.jvm.internal.m.e(SUPPORTED_ABIS2, "SUPPORTED_ABIS");
                    str4 = (String) wf.l.J(SUPPORTED_ABIS2);
                    if (str4 != null) {
                        str2 = str4;
                    }
                } else {
                    str2 = str;
                }
            }
        }
        bVarR.add(str2);
        String[] SUPPORTED_ABIS3 = Build.SUPPORTED_ABIS;
        kotlin.jvm.internal.m.e(SUPPORTED_ABIS3, "SUPPORTED_ABIS");
        wf.r.Z(bVarR, SUPPORTED_ABIS3);
        bVarR.addAll(listE);
        for (Object obj2 : wf.m.f0(th.g(bVarR))) {
            String str5 = (String) obj2;
            try {
                AssetManager assets = context.getAssets();
                kotlin.jvm.internal.m.c(str5);
                StringBuilder sb2 = new StringBuilder("jre/");
                sb2.append(str5);
                sb2.append('/');
                sb2.append("jre" + wVar.f5133a + ".tar.xz");
                v6.a.e(assets.open(sb2.toString()), null);
                objI = vf.r.f34459a;
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (!(objI instanceof vf.h)) {
                obj = obj2;
                break;
            }
        }
        String str6 = (String) obj;
        if (str6 != null) {
            return str6;
        }
        StringBuilder sb3 = new StringBuilder("No packaged asset found for device ABIs: ");
        String[] SUPPORTED_ABIS4 = Build.SUPPORTED_ABIS;
        kotlin.jvm.internal.m.e(SUPPORTED_ABIS4, "SUPPORTED_ABIS");
        sb3.append(wf.l.O(SUPPORTED_ABIS4, 63));
        throw new IllegalStateException(sb3.toString());
    }

    public final Object d(Context context, kg.c cVar, kg.c cVar2, w wVar, cg.c cVar3) throws Throwable {
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new k5(wVar, this, context, cVar, cVar2, null), cVar3);
        return objP == bg.a.f2840a ? objP : vf.r.f34459a;
    }
}
