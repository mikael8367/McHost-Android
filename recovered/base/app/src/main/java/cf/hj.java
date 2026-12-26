package cf;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f3913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f3914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f3915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f3916d;

    public static final void a(kg.a aVar, x0.o oVar, oj.a aVar2, kg.e eVar, l0.o oVar2, int i4) {
        oVar2.X(2002163445);
        if ((((oVar2.i(aVar) ? 4 : 2) | i4 | (oVar2.g(oVar) ? 32 : 16) | (oVar2.g(aVar2) ? 256 : 128) | (oVar2.i(eVar) ? 2048 : 1024)) & 5851) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            sj.b(t0.f.b(oVar2, -1488997347, new d0.k1(aVar2, oVar, eVar, l0.p.R(aVar, oVar2), 3)), oVar2, 6);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new p2.l(aVar, oVar, aVar2, eVar, i4, 2);
        }
    }

    public static gj b(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.4.20")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(162682L, "90903aaa9f914a4cc87c65d5d80a58128f8be829070cd1de32c8926816c206e750b4749c1d19ef84bb02899b8e767c6f9b63117bf2370ee90d8ef63ae934e6bf"));
        if (!file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        File file2 = new File(file, "mods");
        if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath()) || !kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) || (fileArrListFiles = file2.listFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file3 : fileArrListFiles) {
            if (a4.a.w(file3, file3, "jar")) {
                arrayList.add(file3);
            }
        }
        int size = arrayList.size();
        if (1 > size || size >= 513) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                File file4 = (File) obj;
                if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj2 = arrayList.get(i13);
            i13++;
            if (mapK0.keySet().contains(Long.valueOf(((File) obj2).length()))) {
                arrayList2.add(obj2);
            }
        }
        int iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        int size4 = arrayList2.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj3 = arrayList2.get(i14);
            i14++;
            File file5 = (File) obj3;
            a4.a.p(file5, file5, "SHA-512", linkedHashMap, obj3);
        }
        if (mapK0.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it = mapK0.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            String str2 = (String) entry.getValue();
            if (linkedHashMap.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    File file6 = (File) entry2.getKey();
                    String str3 = (String) entry2.getValue();
                    if (file6.length() == jLongValue && kotlin.jvm.internal.m.a(str3, str2)) {
                        i10++;
                    }
                }
            }
            if (i10 != 1) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return null;
        }
        File file7 = new File(file2, "McHostServerPlayerSelector.jar");
        if (file7.exists() || Files.isSymbolicLink(file7.toPath())) {
            return null;
        }
        int iJ1 = wf.a0.j0(wf.n.T(arrayList, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iJ1 >= 16 ? iJ1 : 16);
        int size5 = arrayList.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj4 = arrayList.get(i15);
            i15++;
            File file8 = (File) obj4;
            a4.a.p(file8, file8, "SHA-256", linkedHashMap2, obj4);
        }
        InputStream resourceAsStream = hj.class.getResourceAsStream("/mchost-compat/server-player-selector153.jar");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        try {
            byte[] bArr = new byte[65537];
            int i16 = 0;
            while (i16 < 65537 && (i11 = resourceAsStream.read(bArr, i16, 65537 - i16)) >= 0) {
                if (!(i11 > 0)) {
                    throw new IllegalStateException("Check failed.");
                }
                i16 += i11;
            }
            if (!(1 <= i16 && i16 < 65537)) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new of(27), 30), "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784")) {
                    throw new IllegalStateException("Check failed.");
                }
                if (linkedHashMap2.isEmpty()) {
                    z8 = true;
                    break;
                }
                Iterator it2 = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z8 = true;
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    File file9 = (File) entry3.getKey();
                    if (!a4.a.x(file9, file9, "SHA-256", (String) entry3.getValue())) {
                        z8 = false;
                        break;
                    }
                }
                if (!z8) {
                    throw new IllegalStateException("Check failed.");
                }
                File[] fileArrListFiles2 = file2.listFiles();
                kotlin.jvm.internal.m.c(fileArrListFiles2);
                int i17 = 0;
                for (File file10 : fileArrListFiles2) {
                    if (a4.a.w(file10, file10, "jar")) {
                        i17++;
                    }
                }
                if (i17 == arrayList.size() + 1) {
                    return new gj(arrayList.size());
                }
                throw new IllegalStateException("Check failed.");
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(resourceAsStream, th4);
                throw th5;
            }
        }
    }

    public static xf.g c(xf.g gVar) {
        xf.e eVar = gVar.f36036a;
        eVar.c();
        return eVar.E > 0 ? gVar : xf.g.f36035b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ag.c d(ag.c cVar, ag.c cVar2, kg.e eVar) {
        kotlin.jvm.internal.m.f(eVar, "<this>");
        if (eVar instanceof cg.a) {
            return ((cg.a) eVar).create(cVar, cVar2);
        }
        ag.h context = cVar2.getContext();
        return context == ag.i.f965a ? new bg.b(cVar2, cVar, eVar) : new bg.c(cVar2, context, eVar, cVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String e(f6 e10) {
        Object objI;
        kotlin.jvm.internal.m.f(e10, "e");
        String str = e10.f3670b;
        switch (str.hashCode()) {
            case -2044189677:
                if (str.equals("LOADER")) {
                    return qf.c.b(new Object[]{e10.f3673e}, R.string.rp_loader, "updated the mod loader to %1$s");
                }
                break;
            case -1905676600:
                if (str.equals("DISABLE")) {
                    return qf.c.b(new Object[]{e10.f3673e}, R.string.rp_disable, "switched off the mod %1$s, which stopped the start");
                }
                break;
            case 64641:
                if (str.equals("ADD")) {
                    return qf.c.b(new Object[]{e10.f3673e}, R.string.rp_add, "added the missing mod %1$s");
                }
                break;
            case 2269730:
                if (str.equals("JAVA")) {
                    return qf.c.b(new Object[]{e10.f3673e}, R.string.rp_java, "switched the server to Java %1$s");
                }
                break;
            case 1512897156:
                if (str.equals("CLEANROOM")) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.rp_cleanroom);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        String str2 = (String) objI;
                        if (str2 != null) {
                            return str2;
                        }
                        break;
                    }
                    return "switched Forge 1.12.2 to Cleanroom";
                }
                break;
            case 1990584267:
                if (str.equals("CLIENT")) {
                    return qf.c.b(new Object[]{e10.f3673e}, R.string.rp_client, "moved %1$s out of the server (it is only for the player's game)");
                }
                break;
        }
        return e10.f3673e;
    }

    public static boolean f(File root) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        vf.g gVarT = t(root);
        if (gVarT == null) {
            return false;
        }
        String files = (String) gVarT.f34445a;
        String detail = (String) gVarT.f34446b;
        File file = new File(root, "mods-disabled-mchost");
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        Files.move(new File(root, l.c.h("mods/", files)).toPath(), new File(file, files).toPath(), StandardCopyOption.REPLACE_EXISTING);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String key = "DISABLE:" + files;
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(detail, "detail");
        hg.l.r(new File(root, ".mchost-repairs.txt"), wf.m.s0(th.F(String.valueOf(jCurrentTimeMillis), "DISABLE", key, files, detail, ""), "\t", null, null, new c5(13), 30) + '\n');
        new File(root, ".mchost-repair-suggestion").delete();
        return true;
    }

    public static String g(List list, String str, b6.j jVar, int i4) {
        if ((i4 & 1) != 0) {
            str = ", ";
        }
        if ((i4 & 32) != 0) {
            jVar = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            i10++;
            if (i10 > 1) {
                sb2.append((CharSequence) str);
            }
            if (jVar != null) {
                com.google.android.recaptcha.internal.a.s(obj);
                throw null;
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    public static final Serializable h(DataInputStream dataInputStream, byte b10) throws IOException {
        if (b10 == 0) {
            return null;
        }
        if (b10 == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b10 == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b10 == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b10 == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b10 == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b10 == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b10 == 7) {
            return dataInputStream.readUTF();
        }
        int i4 = 0;
        if (b10 == 8) {
            int i10 = dataInputStream.readInt();
            ?? r7 = new Boolean[i10];
            while (i4 < i10) {
                r7[i4] = Boolean.valueOf(dataInputStream.readBoolean());
                i4++;
            }
            return r7;
        }
        if (b10 == 9) {
            int i11 = dataInputStream.readInt();
            ?? r10 = new Byte[i11];
            while (i4 < i11) {
                r10[i4] = Byte.valueOf(dataInputStream.readByte());
                i4++;
            }
            return r10;
        }
        if (b10 == 10) {
            int i12 = dataInputStream.readInt();
            ?? r11 = new Integer[i12];
            while (i4 < i12) {
                r11[i4] = Integer.valueOf(dataInputStream.readInt());
                i4++;
            }
            return r11;
        }
        if (b10 == 11) {
            int i13 = dataInputStream.readInt();
            ?? r12 = new Long[i13];
            while (i4 < i13) {
                r12[i4] = Long.valueOf(dataInputStream.readLong());
                i4++;
            }
            return r12;
        }
        if (b10 == 12) {
            int i14 = dataInputStream.readInt();
            ?? r13 = new Float[i14];
            while (i4 < i14) {
                r13[i4] = Float.valueOf(dataInputStream.readFloat());
                i4++;
            }
            return r13;
        }
        if (b10 == 13) {
            int i15 = dataInputStream.readInt();
            ?? r14 = new Double[i15];
            while (i4 < i15) {
                r14[i4] = Double.valueOf(dataInputStream.readDouble());
                i4++;
            }
            return r14;
        }
        if (b10 != 14) {
            throw new IllegalStateException(l.c.e(b10, "Unsupported type "));
        }
        int i16 = dataInputStream.readInt();
        ?? r15 = new String[i16];
        while (i4 < i16) {
            String utf = dataInputStream.readUTF();
            if (kotlin.jvm.internal.m.a(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                utf = null;
            }
            r15[i4] = utf;
            i4++;
        }
        return r15;
    }

    public static void i() {
        bg.a aVar = bg.a.f2840a;
    }

    public static final h1.f j() {
        h1.f fVar = f3915c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.PrivacyTip", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(12.0f, 1.0f);
        gVar.h(3.0f, 5.0f);
        gVar.o(6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        gVar.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        gVar.n(5.0f);
        gVar.h(12.0f, 1.0f);
        gVar.h(12.0f, 1.0f);
        gVar.c();
        gVar.j(11.0f, 7.0f);
        gVar.g(2.0f);
        gVar.o(2.0f);
        gVar.g(-2.0f);
        gVar.n(7.0f);
        gVar.c();
        gVar.j(11.0f, 11.0f);
        gVar.g(2.0f);
        gVar.o(6.0f);
        gVar.g(-2.0f);
        gVar.n(11.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3915c = fVarB;
        return fVarB;
    }

    public static final long k(long j) {
        if (j < 0) {
            tg.g gVar = tg.a.f33001b;
            return tg.a.f33003d;
        }
        tg.g gVar2 = tg.a.f33001b;
        return tg.a.f33002c;
    }

    public static ag.c l(ag.c cVar) {
        ag.c cVarIntercepted;
        kotlin.jvm.internal.m.f(cVar, "<this>");
        cg.c cVar2 = cVar instanceof cg.c ? (cg.c) cVar : null;
        return (cVar2 == null || (cVarIntercepted = cVar2.intercepted()) == null) ? cVar : cVarIntercepted;
    }

    public static ka.j m(ka.j jVar) {
        if ((jVar instanceof ka.l) || (jVar instanceof ka.k)) {
            return jVar;
        }
        if (jVar instanceof Serializable) {
            return new ka.k(jVar);
        }
        ka.l lVar = new ka.l();
        jVar.getClass();
        lVar.f25525a = jVar;
        return lVar;
    }

    public static final void n(HashMap map, kg.c cVar) {
        int i4;
        kotlin.jvm.internal.m.f(map, "map");
        HashMap map2 = new HashMap(999);
        Iterator it = map.keySet().iterator();
        loop0: while (true) {
            i4 = 0;
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                Object next = it.next();
                kotlin.jvm.internal.m.e(next, "next(...)");
                map2.put(next, map.get(next));
                i4++;
            } while (i4 != 999);
            cVar.invoke(map2);
            map2.clear();
        }
        if (i4 > 0) {
            cVar.invoke(map2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0135  */
    public static final long o(long j, long j10, tg.c unit) {
        long j11;
        kotlin.jvm.internal.m.f(unit, "unit");
        long jH = tg.a.h(j10, unit);
        long jU = 0;
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            if (!tg.a.e(j10) || (j ^ jH) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinities of different signs");
        }
        if (((jH - 1) | 1) != Long.MAX_VALUE) {
            long j12 = j + jH;
            if (((jH ^ j12) & (j ^ j12)) < 0) {
                return j < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            return j12;
        }
        long jU2 = tg.a.f33003d;
        long j13 = tg.a.f33002c;
        int i4 = ((int) j10) & 1;
        if (i4 == 0) {
            jU = th.v((j10 >> 1) / ((long) 2));
            j11 = Long.MAX_VALUE;
        } else {
            j11 = Long.MAX_VALUE;
            if (tg.a.e(j10)) {
                int iSignum = Integer.signum(2);
                if (tg.a.e(j10)) {
                    if (iSignum == 0) {
                        throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
                    }
                    jU = iSignum > 0 ? j10 : tg.a.j(j10);
                } else if (iSignum != 0) {
                    long j14 = j10 >> 1;
                    long j15 = iSignum;
                    long j16 = j14 * j15;
                    if (i4 == 0) {
                        if (-2147483647L > j14 || j14 >= 2147483648L) {
                            if (j16 / j15 == j14) {
                                jU2 = (-4611686018426999999L > j16 || j16 >= 4611686018427000000L) ? th.u(j16 / ((long) 1000000)) : th.v(j16);
                            } else {
                                long j17 = 1000000;
                                long j18 = j14 / j17;
                                long j19 = j18 * j15;
                                long j20 = (((j14 - (j18 * j17)) * j15) / j17) + j19;
                                if (j19 / j15 != j18 || (j20 ^ j19) < 0) {
                                    if (Integer.signum(iSignum) * Long.signum(j14) > 0) {
                                        jU = j13;
                                    }
                                } else {
                                    jU = th.u(l3.p(j20, new pg.i(-4611686018427387903L, 4611686018427387903L)));
                                }
                            }
                            jU = jU2;
                        } else {
                            jU = th.v(j16);
                        }
                    } else if (j16 / j15 == j14) {
                        jU = th.u(l3.p(j16, new pg.i(-4611686018427387903L, 4611686018427387903L)));
                    } else {
                        if (Integer.signum(iSignum) * Long.signum(j14) > 0) {
                            jU = j13;
                        } else {
                            jU = jU2;
                        }
                    }
                }
            } else {
                long j21 = j10 >> 1;
                long j22 = 2;
                long j23 = j21 / j22;
                if (-4611686018426L > j23 || j23 >= 4611686018427L) {
                    jU = th.u(j23);
                } else {
                    long j24 = 1000000;
                    jU = th.v((j23 * j24) + (((j21 - (j23 * j22)) * j24) / j22));
                }
            }
        }
        long jH2 = tg.a.h(jU, unit);
        return ((jH2 - 1) | 1) == j11 ? jH2 : o(o(j, jU, unit), tg.a.f(j10, tg.a.j(jU)), unit);
    }

    public static final long p(long j, long j10, tg.c cVar) {
        long j11 = j - j10;
        if (((j11 ^ j) & (~(j11 ^ j10))) >= 0) {
            return th.P(j11, cVar);
        }
        tg.c cVar2 = tg.c.MILLISECONDS;
        if (cVar.compareTo(cVar2) >= 0) {
            return tg.a.j(k(j11));
        }
        long jG = ii.g(1L, cVar2, cVar);
        long j12 = (j / jG) - (j10 / jG);
        long j13 = (j % jG) - (j10 % jG);
        tg.g gVar = tg.a.f33001b;
        return tg.a.f(th.P(j12, cVar2), th.P(j13, cVar));
    }

    public static void q(EditorInfo editorInfo, CharSequence charSequence) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            a3.a.g(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i4 >= 30) {
            a3.a.g(editorInfo, charSequence);
            return;
        }
        int i10 = editorInfo.initialSelStart;
        int i11 = editorInfo.initialSelEnd;
        int i12 = i10 > i11 ? i11 : i10;
        if (i10 <= i11) {
            i10 = i11;
        }
        int length = charSequence.length();
        if (i12 < 0 || i10 > length) {
            s(editorInfo, null, 0, 0);
            return;
        }
        int i13 = editorInfo.inputType & 4095;
        if (i13 == 129 || i13 == 225 || i13 == 18) {
            s(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            s(editorInfo, charSequence, i12, i10);
            return;
        }
        int i14 = i10 - i12;
        int i15 = i14 > 1024 ? 0 : i14;
        int i16 = 2048 - i15;
        int iMin = Math.min(charSequence.length() - i10, i16 - Math.min(i12, (int) (((double) i16) * 0.8d)));
        int iMin2 = Math.min(i12, i16 - iMin);
        int i17 = i12 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i17))) {
            i17++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i10 + iMin) - 1))) {
            iMin--;
        }
        int i18 = iMin2 + i15;
        s(editorInfo, i15 != i14 ? TextUtils.concat(charSequence.subSequence(i17, i17 + iMin2), charSequence.subSequence(i10, iMin + i10)) : charSequence.subSequence(i17, i18 + iMin + i17), iMin2, i18);
    }

    public static Set r(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.m.e(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static void s(EditorInfo editorInfo, CharSequence charSequence, int i4, int i10) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i4);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i10);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    public static vf.g t(File root) {
        String string;
        String str;
        String string2;
        kotlin.jvm.internal.m.f(root, "root");
        File file = new File(root, ".mchost-repair-suggestion");
        if (file.isFile() && file.length() <= 1024) {
            ArrayList arrayListZ = hg.l.z(file);
            String str2 = (String) wf.m.n0(0, arrayListZ);
            if (str2 != null && (string = sg.k.V0(str2).toString()) != null) {
                c2 c2Var = c2.f3349a;
                if (c2.g(string) == null || !new File(root, "mods/".concat(string)).isFile()) {
                    string = null;
                }
                if (string != null) {
                    String str3 = (String) wf.m.n0(1, arrayListZ);
                    if (str3 == null || (string2 = sg.k.V0(str3).toString()) == null) {
                        str = string;
                    } else {
                        str = sg.k.s0(string2) ? null : string2;
                        if (str == null) {
                            str = string;
                        }
                    }
                    return new vf.g(string, str);
                }
            }
        }
        return null;
    }

    public static byte[] u(r5.i data) {
        kotlin.jvm.internal.m.f(data, "data");
        HashMap map = data.f31462a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    v(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                kotlin.jvm.internal.m.e(byteArray, "{\n                ByteAr…          }\n            }");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(dataOutputStream, th2);
                    throw th3;
                }
            }
        } catch (IOException e10) {
            r5.v.e().d(r5.j.f31466a, "Error in Data#toByteArray: ", e10);
            return new byte[0];
        }
    }

    public static final void v(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        int i4;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                throw new IllegalArgumentException("Unsupported value type " + kotlin.jvm.internal.d0.a(obj.getClass()).c());
            }
            Object[] objArr = (Object[]) obj;
            kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(objArr.getClass());
            if (fVarA.equals(kotlin.jvm.internal.d0.a(Boolean[].class))) {
                i4 = 8;
            } else if (fVarA.equals(kotlin.jvm.internal.d0.a(Byte[].class))) {
                i4 = 9;
            } else if (fVarA.equals(kotlin.jvm.internal.d0.a(Integer[].class))) {
                i4 = 10;
            } else if (fVarA.equals(kotlin.jvm.internal.d0.a(Long[].class))) {
                i4 = 11;
            } else if (fVarA.equals(kotlin.jvm.internal.d0.a(Float[].class))) {
                i4 = 12;
            } else if (fVarA.equals(kotlin.jvm.internal.d0.a(Double[].class))) {
                i4 = 13;
            } else {
                if (!fVarA.equals(kotlin.jvm.internal.d0.a(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + kotlin.jvm.internal.d0.a(objArr.getClass()).b());
                }
                i4 = 14;
            }
            dataOutputStream.writeByte(i4);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i4 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i4 == 9) {
                    Byte b10 = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b10 != null ? b10.byteValue() : (byte) 0);
                } else if (i4 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i4 == 11) {
                    Long l10 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l10 != null ? l10.longValue() : 0L);
                } else if (i4 == 12) {
                    Float f10 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f10 != null ? f10.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } else if (i4 == 13) {
                    Double d10 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d10 != null ? d10.doubleValue() : 0.0d);
                } else if (i4 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }

    public static Object w(kg.e eVar, Object obj, ag.c cVar) {
        kotlin.jvm.internal.m.f(eVar, "<this>");
        ag.h context = cVar.getContext();
        Object dVar = context == ag.i.f965a ? new bg.d(cVar) : new bg.e(cVar, context);
        kotlin.jvm.internal.f0.c(2, eVar);
        return eVar.invoke(obj, dVar);
    }

    public static ArrayList y(List list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.p000firebaseauthapi.t0 t0Var = (com.google.android.gms.internal.p000firebaseauthapi.t0) it.next();
            Object rVar = null;
            if (t0Var != null) {
                if (TextUtils.isEmpty(t0Var.f16822a)) {
                    com.google.android.gms.internal.p000firebaseauthapi.x0 x0Var = t0Var.f16826e;
                    if (x0Var != null) {
                        rVar = new za.r(t0Var.f16823b, t0Var.f16824c, t0Var.f16825d, x0Var);
                    }
                } else {
                    String str = t0Var.f16823b;
                    String str2 = t0Var.f16824c;
                    long j = t0Var.f16825d;
                    String str3 = t0Var.f16822a;
                    w8.z.e(str3);
                    rVar = new za.p(j, str, str2, str3);
                }
            }
            if (rVar != null) {
                arrayList.add(rVar);
            }
        }
        return arrayList;
    }

    public abstract void A(com.google.android.gms.internal.play_billing.o0 o0Var, com.google.android.gms.internal.play_billing.o0 o0Var2);

    public abstract void B(com.google.android.gms.internal.play_billing.o0 o0Var, Thread thread);

    public abstract boolean C(com.google.android.gms.internal.play_billing.y0 y0Var, com.google.android.gms.internal.play_billing.j0 j0Var, com.google.android.gms.internal.play_billing.j0 j0Var2);

    public abstract boolean D(com.google.android.gms.internal.play_billing.p0 p0Var, Object obj, Object obj2);

    public abstract boolean E(com.google.android.gms.internal.play_billing.p0 p0Var, com.google.android.gms.internal.play_billing.o0 o0Var, com.google.android.gms.internal.play_billing.o0 o0Var2);

    public abstract com.google.android.gms.internal.play_billing.j0 x(com.google.android.gms.internal.play_billing.y0 y0Var);

    public abstract com.google.android.gms.internal.play_billing.o0 z(com.google.android.gms.internal.play_billing.y0 y0Var);
}
