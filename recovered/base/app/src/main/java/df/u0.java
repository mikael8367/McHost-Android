package df;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import cf.ea;
import cf.n5;
import cf.oj;
import cf.sj;
import cf.th;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f20196a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile int f20197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zg.d f20198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile ug.b2 f20199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile int f20200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f20201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile kg.c f20202g;

    static {
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        f20198c = ug.e0.b(sj.q(c2VarE, bh.d.f2868b));
        f20200e = -1;
        f20201f = new ConcurrentHashMap();
        f20202g = new oj(24);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x02d4 -> B:122:0x02dc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object a(java.io.File r24, df.n0 r25, kg.a r26, cg.c r27) {
        /*
            Method dump skipped, instruction units count: 1118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.u0.a(java.io.File, df.n0, kg.a, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v17, types: [df.u0] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final Object b(File file, n0 n0Var, ea eaVar, cg.c cVar) throws Throwable {
        t0 t0Var;
        u0 u0Var;
        vf.r rVar;
        Object objI;
        ?? arrayList;
        int length;
        File[] fileArr;
        int i4;
        String str;
        ?? r7;
        File file2;
        n0 n0Var2;
        int i10;
        File file3;
        String str2;
        File file4;
        ArrayList arrayList2;
        ea eaVar2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str3;
        bg.a aVar;
        int i11;
        Object obj;
        ?? r16;
        int i12;
        ?? r17;
        u0 u0Var2 = f20196a;
        ?? r10 = "config";
        if (cVar instanceof t0) {
            t0Var = (t0) cVar;
            int i13 = t0Var.G;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                t0Var.G = i13 - Integer.MIN_VALUE;
            } else {
                t0Var = new t0(cVar);
            }
        } else {
            t0Var = new t0(cVar);
        }
        t0 t0Var2 = t0Var;
        Object objR = t0Var2.F;
        bg.a aVar2 = bg.a.f2840a;
        int i14 = t0Var2.G;
        vf.r rVar2 = vf.r.f34459a;
        try {
            try {
                if (i14 == 0) {
                    n5.y(objR);
                    File file5 = n0Var.f20057f;
                    File file6 = new File(file5, "plugins");
                    ArrayList arrayListL = l(file6);
                    try {
                        ArrayList arrayListZ = hg.l.z(new File(file5, "server.properties"));
                        int size = arrayListZ.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size) {
                                u0Var = u0Var2;
                                rVar = rVar2;
                                obj = null;
                                break;
                            }
                            obj = arrayListZ.get(i15);
                            i15++;
                            ArrayList arrayList5 = arrayListZ;
                            u0Var = u0Var2;
                            rVar = rVar2;
                            try {
                                if (sg.r.Y((String) obj, "level-name=", false)) {
                                    break;
                                }
                                arrayListZ = arrayList5;
                                u0Var2 = u0Var;
                                rVar2 = rVar;
                            } catch (Throwable th2) {
                                th = th2;
                                objI = n5.i(th);
                            }
                        }
                        String str4 = (String) obj;
                        objI = str4 != null ? sg.k.V0(sg.k.K0('=', str4, str4)).toString() : null;
                        while (true) {
                            str = "getName(...)";
                            if (i4 >= length) {
                                break;
                            }
                            int i16 = i4;
                            File file7 = fileArr[i16];
                            if (file7.isFile()) {
                                i11 = length;
                                aVar = aVar2;
                                if (a4.a.z(file7, "getName(...)", ".jar", true) && !kotlin.jvm.internal.m.a(file7.getName(), "McHostBridge.jar")) {
                                    arrayList.add(file7);
                                }
                            } else {
                                aVar = aVar2;
                                i11 = length;
                            }
                            i4 = i16 + 1;
                            length = i11;
                            aVar2 = aVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        u0Var = u0Var2;
                        rVar = rVar2;
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    String str5 = (String) objI;
                    if (str5 == null) {
                        str5 = "world";
                    } else {
                        if (!x8.b.f("[A-Za-z0-9_ .-]{1,64}", "compile(...)", str5) || sg.k.e0(str5, "..", false)) {
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "world";
                        }
                    }
                    boolean zExists = new File(file5, str5).exists();
                    File[] fileArrListFiles = file6.listFiles();
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    arrayList = new ArrayList();
                    length = fileArrListFiles.length;
                    fileArr = fileArrListFiles;
                    i4 = 0;
                    bg.a aVar3 = aVar2;
                    List listF = th.F("fALzjamp", "P1OZGk5p");
                    ArrayList arrayList6 = new ArrayList(wf.n.T(listF, 10));
                    Iterator it = listF.iterator();
                    while (it.hasNext()) {
                        arrayList6.add("modrinth-" + ((String) it.next()) + '-');
                        it = it;
                        str5 = str5;
                    }
                    String str6 = str5;
                    ArrayList arrayList7 = new ArrayList();
                    int size2 = arrayList.size();
                    int i17 = 0;
                    while (i17 < size2) {
                        int i18 = size2;
                        Object obj2 = arrayList.get(i17);
                        int i19 = i17 + 1;
                        File file8 = (File) obj2;
                        cf.q qVar = cf.q.f4643a;
                        kotlin.jvm.internal.m.c(file8);
                        if (cf.q.e(file6, file8)) {
                            arrayList3 = arrayListL;
                            arrayList4 = arrayList6;
                            str3 = str;
                        } else {
                            if (arrayList6.isEmpty()) {
                                arrayList3 = arrayListL;
                            } else {
                                int size3 = arrayList6.size();
                                arrayList3 = arrayListL;
                                int i20 = 0;
                                while (true) {
                                    if (i20 < size3) {
                                        Object obj3 = arrayList6.get(i20);
                                        int i21 = i20 + 1;
                                        String str7 = (String) obj3;
                                        arrayList4 = arrayList6;
                                        String name = file8.getName();
                                        kotlin.jvm.internal.m.e(name, str);
                                        str3 = str;
                                        if (!sg.r.Y(name, str7, false)) {
                                            arrayList6 = arrayList4;
                                            i20 = i21;
                                            str = str3;
                                        }
                                    }
                                }
                            }
                            arrayList4 = arrayList6;
                            str3 = str;
                            arrayList7.add(obj2);
                        }
                        size2 = i18;
                        i17 = i19;
                        arrayListL = arrayList3;
                        arrayList6 = arrayList4;
                        str = str3;
                    }
                    ArrayList arrayList8 = arrayListL;
                    if (!arrayList.isEmpty() || !zExists) {
                        File file9 = new File(file, "warm");
                        File file10 = new File(file9, "libraries");
                        try {
                            Files.deleteIfExists(file10.toPath());
                            hg.l.u(file9);
                            try {
                                if (!file9.mkdirs()) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                Iterator it2 = th.F("server.properties", "eula.txt", "bukkit.yml", "spigot.yml", "commands.yml", "help.yml", "permissions.yml").iterator();
                                while (true) {
                                    arrayList7 = arrayList7;
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    try {
                                        String str8 = (String) it2.next();
                                        File file11 = new File(file5, str8);
                                        if (!file11.isFile()) {
                                            file11 = null;
                                        }
                                        if (file11 != null) {
                                            Iterator it3 = it2;
                                            file2 = file10;
                                            try {
                                                hg.l.t(file11, new File(file9, str8), false, 6);
                                                it2 = it3;
                                                file10 = file2;
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        file2 = file10;
                                    }
                                    th = th4;
                                    r10 = file9;
                                    r7 = file2;
                                    Files.deleteIfExists(r7.toPath());
                                    hg.l.u(r10);
                                    throw th;
                                }
                                file2 = file10;
                                try {
                                    File file12 = new File(file5, "config");
                                    if (!file12.isDirectory()) {
                                        file12 = null;
                                    }
                                    if (file12 != null) {
                                        hg.l.s(file12, new File(file9, "config"));
                                    }
                                    new File(file9, "plugins").mkdirs();
                                    int size4 = arrayList.size();
                                    int i22 = 0;
                                    while (i22 < size4) {
                                        Object obj4 = arrayList.get(i22);
                                        i22++;
                                        File file13 = (File) obj4;
                                        kotlin.jvm.internal.m.c(file13);
                                        hg.l.t(file13, new File(file9, "plugins/" + file13.getName()), false, 6);
                                    }
                                    int i23 = 0;
                                    File file14 = new File(file6, ".paper-remapped");
                                    if (!file14.isDirectory()) {
                                        file14 = null;
                                    }
                                    if (file14 != null) {
                                        hg.l.s(file14, new File(file9, "plugins/.paper-remapped"));
                                    }
                                    new File(file5, "libraries").mkdirs();
                                    Os.symlink(new File(file5, "libraries").getAbsolutePath(), file2.getAbsolutePath());
                                    if (!zExists && arrayList7.isEmpty()) {
                                        i23 = 1;
                                    }
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("preparing ");
                                    sb2.append(n0Var.f20052a);
                                    sb2.append(": ");
                                    sb2.append(arrayList.size());
                                    sb2.append(" plugin jars, world ");
                                    sb2.append(i23 != 0 ? "too" : "not");
                                    Log.i("McHostAot", sb2.toString());
                                    ArrayList arrayListA0 = wf.m.A0(th.F("--port", "0"), wf.m.A0(n0Var.f20055d, n0Var.f20054c));
                                    oj ojVar = i23 != 0 ? null : new oj(25);
                                    t0Var2.f20181a = n0Var;
                                    t0Var2.f20182b = eaVar;
                                    t0Var2.f20183c = file5;
                                    t0Var2.f20184d = file6;
                                    t0Var2.f20185e = arrayList8;
                                    t0Var2.f20186f = str6;
                                    t0Var2.C = file9;
                                    arrayList = file2;
                                    try {
                                        t0Var2.D = arrayList;
                                        t0Var2.E = i23;
                                        t0Var2.G = 1;
                                        ?? r11 = i23;
                                        File file15 = file9;
                                        objR = u0Var.r(n0Var, file15, arrayListA0, r11, eaVar, ojVar, t0Var2);
                                        if (objR == aVar3) {
                                            return aVar3;
                                        }
                                        n0Var2 = n0Var;
                                        i10 = r11 == true ? 1 : 0;
                                        file3 = file5;
                                        str2 = str6;
                                        r7 = arrayList;
                                        file4 = file6;
                                        arrayList2 = arrayList8;
                                        eaVar2 = eaVar;
                                        r10 = file15;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        r10 = file9;
                                        r7 = arrayList;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    r10 = file9;
                                    arrayList = file2;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            r10 = file9;
                            arrayList = file10;
                        }
                        r7 = arrayList;
                        Files.deleteIfExists(r7.toPath());
                        hg.l.u(r10);
                        throw th;
                    }
                    return rVar;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = t0Var2.E;
                r7 = t0Var2.D;
                r10 = t0Var2.C;
                str2 = t0Var2.f20186f;
                arrayList2 = t0Var2.f20185e;
                file4 = t0Var2.f20184d;
                file3 = t0Var2.f20183c;
                eaVar2 = t0Var2.f20182b;
                n0Var2 = t0Var2.f20181a;
                try {
                    n5.y(objR);
                    rVar = rVar2;
                    r7 = r7;
                    r10 = r10;
                } catch (Throwable th10) {
                    th = th10;
                }
                if (((Boolean) objR).booleanValue() && !((Boolean) eaVar2.invoke()).booleanValue() && l(file4).equals(arrayList2)) {
                    Log.i("McHostAot", "plugins prepared for " + n0Var2.f20052a);
                    File file16 = new File((File) r10, "plugins/.paper-remapped");
                    if (file16.isDirectory()) {
                        try {
                            rg.g gVar = new rg.g(rg.l.C(hg.l.F(file16), new oj(26)));
                            r7 = r7;
                            while (gVar.hasNext()) {
                                File file17 = (File) gVar.next();
                                File file18 = file16;
                                File file19 = new File(new File(file4, ".paper-remapped"), hg.l.B(file17, file16).getPath());
                                if (file19.isFile() && file19.length() == file17.length()) {
                                    i12 = i10 == true ? 1 : 0;
                                    r17 = r7;
                                } else {
                                    File parentFile = file19.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    File parentFile2 = file19.getParentFile();
                                    i12 = i10 == true ? 1 : 0;
                                    StringBuilder sb3 = new StringBuilder();
                                    r17 = r7;
                                    sb3.append('.');
                                    sb3.append(file19.getName());
                                    sb3.append(".mchost-part");
                                    File file20 = new File(parentFile2, sb3.toString());
                                    hg.l.t(file17, file20, true, 4);
                                    if (((Boolean) eaVar2.invoke()).booleanValue() || !file20.renameTo(file19)) {
                                        file20.delete();
                                    }
                                }
                                file16 = file18;
                                i10 = i12;
                                r7 = r17;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            ?? r18 = r7;
                            r7 = r18;
                            Files.deleteIfExists(r7.toPath());
                            hg.l.u(r10);
                            throw th;
                        }
                    }
                    r16 = r7;
                    if (i10 != 0) {
                        for (String str9 : th.F(str2, str2 + "_nether", str2 + "_the_end")) {
                            File file21 = new File((File) r10, str9);
                            if (!file21.isDirectory()) {
                                file21 = null;
                            }
                            if (file21 != null) {
                                File file22 = new File(file3, str9);
                                if (!file22.exists() && !((Boolean) eaVar2.invoke()).booleanValue()) {
                                    File file23 = new File(file3, '.' + str9 + ".mchost-part");
                                    hg.l.u(file23);
                                    hg.l.s(file21, file23);
                                    if (file22.exists() || ((Boolean) eaVar2.invoke()).booleanValue() || !file23.renameTo(file22)) {
                                        hg.l.u(file23);
                                    } else {
                                        cg.f.b(Log.i("McHostAot", "world " + str9 + " prepared for " + n0Var2.f20052a));
                                    }
                                }
                            }
                        }
                    }
                } else {
                    r16 = r7;
                    Log.i("McHostAot", "preparation of " + n0Var2.f20052a + " not handed over");
                }
                Files.deleteIfExists(r16.toPath());
                hg.l.u(r10);
                return rVar;
            } catch (Throwable th12) {
                th = th12;
            }
        } catch (Throwable th13) {
            th = th13;
        }
    }

    public static void c() {
        ug.b2 b2Var = f20199d;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        int i4 = f20200e;
        if (i4 > 0) {
            try {
                Os.kill(i4, OsConstants.SIGKILL);
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static void d(Context context, Set set) {
        kotlin.jvm.internal.m.f(context, "context");
        File[] fileArrListFiles = new File(context.getFilesDir(), "aot").listFiles();
        int i4 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isDirectory() && !set.contains(file.getName())) {
                arrayList.add(file);
            }
        }
        int size = arrayList.size();
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            File file2 = (File) obj;
            try {
                kotlin.jvm.internal.m.c(file2);
                hg.l.u(file2);
            } catch (Throwable th2) {
                n5.i(th2);
            }
        }
    }

    public static void e(Context context, String serverId) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(serverId, "serverId");
        ConcurrentHashMap concurrentHashMap = f20201f;
        if (concurrentHashMap.get(serverId) != null) {
            concurrentHashMap.remove(serverId);
        }
        c();
        try {
            hg.l.u(f(context, serverId));
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public static File f(Context context, String serverId) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(serverId, "serverId");
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{1,100}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (patternCompile.matcher(serverId).matches()) {
            return new File(new File(context.getFilesDir(), "aot"), serverId);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static m0 g(File serverDir, String jarName) {
        Object objI;
        String string;
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        kotlin.jvm.internal.m.f(jarName, "jarName");
        try {
            ZipFile zipFile = new ZipFile(new File(serverDir, jarName));
            try {
                String strI = i(zipFile, "META-INF/main-class");
                if (strI != null && (string = sg.k.V0(strI).toString()) != null) {
                    Pattern patternCompile = Pattern.compile("[A-Za-z0-9_.$]{1,200}");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    if (!patternCompile.matcher(string).matches()) {
                        string = null;
                    }
                    if (string != null) {
                        ArrayList arrayListH = h(zipFile, "META-INF/versions.list");
                        ArrayList arrayList = new ArrayList(wf.n.T(arrayListH, 10));
                        int size = arrayListH.size();
                        int i4 = 0;
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayListH.get(i10);
                            i10++;
                            arrayList.add(new File(serverDir, "versions/" + ((String) obj)));
                        }
                        ArrayList arrayListH2 = h(zipFile, "META-INF/libraries.list");
                        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayListH2, 10));
                        int size2 = arrayListH2.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayListH2.get(i11);
                            i11++;
                            arrayList2.add(new File(serverDir, "libraries/" + ((String) obj2)));
                        }
                        ArrayList arrayListA0 = wf.m.A0(arrayList2, arrayList);
                        if (!arrayListA0.isEmpty()) {
                            if (!arrayListA0.isEmpty()) {
                                int size3 = arrayListA0.size();
                                while (i4 < size3) {
                                    Object obj3 = arrayListA0.get(i4);
                                    i4++;
                                    if (!((File) obj3).isFile()) {
                                    }
                                }
                            }
                            objI = new m0(string, arrayListA0);
                            zipFile.close();
                            return (m0) (objI instanceof vf.h ? null : objI);
                        }
                    }
                }
                zipFile.close();
                return null;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(zipFile, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            objI = n5.i(th4);
        }
    }

    public static final ArrayList h(ZipFile zipFile, String str) throws IOException {
        String strI = i(zipFile, str);
        if (strI == null) {
            throw new IllegalStateException("no ".concat(str).toString());
        }
        List listX0 = sg.k.x0(strI);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX0) {
            if (!sg.k.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            String str2 = (String) wf.m.n0(2, sg.k.G0((String) obj2, new char[]{'\t'}, 6));
            if (str2 == null) {
                throw new IllegalStateException("bad list");
            }
            if (sg.r.Y(str2, "/", false) || sg.k.e0(str2, "..", false)) {
                throw new IllegalArgumentException("unsafe path");
            }
            arrayList2.add(str2);
        }
        return arrayList2;
    }

    public static final String i(ZipFile zipFile, String str) throws IOException {
        ZipEntry entry = zipFile.getEntry(str);
        if (entry == null) {
            return null;
        }
        InputStream inputStream = zipFile.getInputStream(entry);
        kotlin.jvm.internal.m.e(inputStream, "getInputStream(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, sg.a.f32172a), 8192);
        try {
            String strN = androidx.room.p0.n(bufferedReader);
            bufferedReader.close();
            return strN;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedReader, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public static boolean j(Context context, String str, String str2) {
        Object objI;
        boolean z2;
        try {
            JSONObject jSONObject = new JSONObject(hg.l.A(new File(f(context, str), "failed.json")));
            if (kotlin.jvm.internal.m.a(jSONObject.getString("key"), str2)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - jSONObject.getLong("at");
                if (0 > jCurrentTimeMillis || jCurrentTimeMillis >= 86400000) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            objI = Boolean.valueOf(z2);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Object obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return ((Boolean) objI).booleanValue();
    }

    public static void k(Context context, String serverId, String reason) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(reason, "reason");
        Log.w("McHostAot", "cache for " + serverId + " dropped: " + reason);
        try {
            new File(f(context, serverId), "meta.json").delete();
            new File(f(context, serverId), "paper.aot").delete();
        } catch (Throwable th2) {
            n5.i(th2);
        }
        o(context, serverId, "invalid");
    }

    public static ArrayList l(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && a4.a.z(file2, "getName(...)", ".jar", true)) {
                arrayList.add(file2);
            }
        }
        List<File> listH0 = wf.m.H0(arrayList, new e(1));
        ArrayList arrayList2 = new ArrayList(wf.n.T(listH0, 10));
        for (File file3 : listH0) {
            arrayList2.add(file3.getName() + ':' + file3.length() + ':' + file3.lastModified());
        }
        return arrayList2;
    }

    public static String m(File serverDir, String jarName, m0 direct, List list, String str) {
        kotlin.jvm.internal.m.f(serverDir, "serverDir");
        kotlin.jvm.internal.m.f(jarName, "jarName");
        kotlin.jvm.internal.m.f(direct, "direct");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        n(messageDigest, "v4");
        n(messageDigest, str);
        n(messageDigest, direct.f20038b);
        ArrayList arrayListA0 = wf.m.A0(direct.f20037a, th.E(new File(serverDir, jarName)));
        int size = arrayListA0.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListA0.get(i10);
            i10++;
            File file = (File) obj;
            String absolutePath = file.getAbsolutePath();
            kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
            n(messageDigest, absolutePath);
            n(messageDigest, String.valueOf(file.length()));
            n(messageDigest, String.valueOf(file.lastModified()));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String str2 = (String) obj2;
            if (!sg.r.Y(str2, "-Xmx", false) && !sg.r.Y(str2, "-Xms", false)) {
                arrayList.add(obj2);
            }
        }
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj3 = arrayList.get(i4);
            i4++;
            n(messageDigest, (String) obj3);
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
        return wf.l.N(bArrDigest, "", new oj(28), 30);
    }

    public static final void n(MessageDigest messageDigest, String str) {
        byte[] bytes = str.getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        messageDigest.update((byte) 0);
    }

    public static Object o(Context context, String str, String str2) {
        try {
            File fileF = f(context, str);
            fileF.mkdirs();
            File file = new File(fileF, "failed.json");
            String string = new JSONObject().put("key", str2).put("at", System.currentTimeMillis()).toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            hg.l.H(file, string);
            return vf.r.f34459a;
        } catch (Throwable th2) {
            return n5.i(th2);
        }
    }

    public static void p(Context context, String serverId, kg.a aVar) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        ConcurrentHashMap concurrentHashMap = f20201f;
        n0 n0Var = (n0) concurrentHashMap.remove(serverId);
        if (n0Var == null) {
            return;
        }
        ug.b2 b2Var = f20199d;
        if ((b2Var == null || !b2Var.isActive()) && !((Boolean) aVar.invoke()).booleanValue() && v(context, serverId, n0Var.f20058g) == null && !j(context, serverId, n0Var.f20058g)) {
            File fileF = f(context, serverId);
            fileF.mkdirs();
            if (q(context, fileF)) {
                f20199d = ug.e0.D(f20198c, null, null, new af.f1(context, serverId, n0Var, fileF, aVar, (ag.c) null, 6), 3);
            } else {
                concurrentHashMap.putIfAbsent(serverId, n0Var);
            }
        }
    }

    public static boolean q(Context context, File file) {
        int currentThermalStatus;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i4 = -1;
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
            if (intExtra >= 0 && intExtra2 > 0) {
                i4 = (intExtra * 100) / intExtra2;
            }
        }
        boolean z2 = (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("plugged", 0) : 0) != 0;
        Object systemService = context.getSystemService("power");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        boolean zIsPowerSaveMode = ((PowerManager) systemService).isPowerSaveMode();
        if (Build.VERSION.SDK_INT < 29) {
            currentThermalStatus = 0;
        } else {
            Object systemService2 = context.getSystemService("power");
            kotlin.jvm.internal.m.d(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
            currentThermalStatus = ((PowerManager) systemService2).getCurrentThermalStatus();
        }
        return file.getUsableSpace() >= 1073741824 && currentThermalStatus < 3 && !zIsPowerSaveMode && (z2 || i4 >= 40);
    }

    public static String s(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1048576];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 < 0) {
                    fileInputStream.close();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    return wf.l.N(bArrDigest, "", new oj(27), 30);
                }
                messageDigest.update(bArr, 0, i4);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileInputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object t(n0 n0Var, File file, File file2, File file3, kg.a aVar, File file4, boolean z2, cg.c cVar) throws InterruptedException {
        r0 r0Var;
        if (cVar instanceof r0) {
            r0Var = (r0) cVar;
            int i4 = r0Var.f20145c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r0Var.f20145c = i4 - Integer.MIN_VALUE;
            } else {
                r0Var = new r0(cVar);
            }
        } else {
            r0Var = new r0(cVar);
        }
        r0 r0Var2 = r0Var;
        Object objR = r0Var2.f20144b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = r0Var2.f20145c;
        if (i10 == 0) {
            n5.y(objR);
            if (z2 && f20197b > 0) {
                f20197b--;
                try {
                    hg.l.r(file4, "Cannot archive the sub-graph (forced by a test)\n");
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return Boolean.FALSE;
            }
            ArrayList arrayListA0 = wf.m.A0(n0Var.f20055d, wf.m.A0(z2 ? wf.t.f35060a : th.E("-XX:-AOTClassLinking"), wf.m.A0(th.F("-XX:AOTMode=create", "-XX:AOTConfiguration=" + file2.getAbsolutePath(), "-XX:AOTCache=" + file3.getAbsolutePath()), n0Var.f20054c)));
            r0Var2.f20143a = file3;
            r0Var2.f20145c = 1;
            objR = f20196a.r(n0Var, file, arrayListA0, false, aVar, null, r0Var2);
            if (objR == aVar2) {
                return aVar2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file3 = r0Var2.f20143a;
            n5.y(objR);
        }
        return Boolean.valueOf(((Boolean) objR).booleanValue() && file3.length() > 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object u(n0 n0Var, File file, File file2, List list, kg.a aVar, cg.c cVar) throws InterruptedException {
        s0 s0Var;
        if (cVar instanceof s0) {
            s0Var = (s0) cVar;
            int i4 = s0Var.f20165c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                s0Var.f20165c = i4 - Integer.MIN_VALUE;
            } else {
                s0Var = new s0(cVar);
            }
        } else {
            s0Var = new s0(cVar);
        }
        s0 s0Var2 = s0Var;
        Object objR = s0Var2.f20164b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = s0Var2.f20165c;
        if (i10 == 0) {
            n5.y(objR);
            ArrayList arrayListA0 = wf.m.A0(list, wf.m.A0(n0Var.f20055d, wf.m.A0(th.F("-XX:AOTMode=record", "-XX:AOTConfiguration=" + file2.getAbsolutePath()), n0Var.f20054c)));
            s0Var2.f20163a = file2;
            s0Var2.f20165c = 1;
            objR = f20196a.r(n0Var, file, arrayListA0, true, aVar, null, s0Var2);
            if (objR == aVar2) {
                return aVar2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file2 = s0Var2.f20163a;
            n5.y(objR);
        }
        return Boolean.valueOf(((Boolean) objR).booleanValue() && file2.length() > 0);
    }

    public static File v(Context context, String serverId, String key) {
        Object objI;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(serverId, "serverId");
        kotlin.jvm.internal.m.f(key, "key");
        try {
            File fileF = f(context, serverId);
            JSONObject jSONObject = new JSONObject(hg.l.A(new File(fileF, "meta.json")));
            File file = new File(fileF, "paper.aot");
            if (kotlin.jvm.internal.m.a(jSONObject.getString("key"), key) && file.isFile() && file.length() == jSONObject.getLong("bytes") && file.length() > 1000000) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(file.length());
                sb2.append(':');
                sb2.append(file.lastModified());
                String string = sb2.toString();
                objI = file;
                if (!kotlin.jvm.internal.m.a(jSONObject.optString("checked"), string)) {
                    if (!kotlin.jvm.internal.m.a(s(file), jSONObject.getString("sha256"))) {
                        k(context, serverId, "content changed");
                        return null;
                    }
                    try {
                        File file2 = new File(fileF, "meta.json");
                        String string2 = jSONObject.put("checked", string).toString();
                        kotlin.jvm.internal.m.e(string2, "toString(...)");
                        hg.l.H(file2, string2);
                        objI = file;
                    } catch (Throwable th2) {
                        n5.i(th2);
                        objI = file;
                    }
                }
                return (File) (objI instanceof vf.h ? null : objI);
            }
            return null;
        } catch (Throwable th3) {
            objI = n5.i(th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0138 A[Catch: all -> 0x004d, TryCatch #6 {all -> 0x004d, blocks: (B:12:0x0044, B:36:0x012e, B:38:0x0138, B:47:0x0153, B:50:0x0160, B:54:0x0180, B:42:0x0146), top: B:140:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0146 A[Catch: all -> 0x004d, TryCatch #6 {all -> 0x004d, blocks: (B:12:0x0044, B:36:0x012e, B:38:0x0138, B:47:0x0153, B:50:0x0160, B:54:0x0180, B:42:0x0146), top: B:140:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0153 A[Catch: all -> 0x004d, TryCatch #6 {all -> 0x004d, blocks: (B:12:0x0044, B:36:0x012e, B:38:0x0138, B:47:0x0153, B:50:0x0160, B:54:0x0180, B:42:0x0146), top: B:140:0x0044 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x017a -> B:53:0x017d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object r(df.n0 r26, java.io.File r27, java.util.ArrayList r28, final boolean r29, kg.a r30, final cf.oj r31, cg.c r32) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.u0.r(df.n0, java.io.File, java.util.ArrayList, boolean, kg.a, cf.oj, cg.c):java.lang.Object");
    }
}
