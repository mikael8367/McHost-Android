package cf;

import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.CodedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4600d;

    public static g1.a a(d1.f fVar, int i4) {
        g1.a aVar = new g1.a(fVar, m2.i.f28110b, e1.a(fVar.f19301a.getWidth(), fVar.f19301a.getHeight()));
        aVar.E = i4;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final y1.n b(androidx.compose.ui.node.a aVar, boolean z2) {
        x0.n nVar = (x0.n) aVar.S.f6750f;
        s1.m mVar = null;
        if ((nVar.f35304d & 8) != 0) {
            loop0: while (nVar != null) {
                if ((nVar.f35303c & 8) == 0) {
                    if ((nVar.f35304d & 8) != 0) {
                        break;
                        break;
                    }
                    nVar = nVar.f35306f;
                } else {
                    x0.n nVarF = nVar;
                    n0.f fVar = null;
                    while (nVarF != null) {
                        if (nVarF instanceof s1.h1) {
                            mVar = nVarF;
                            break loop0;
                        }
                        if ((nVarF.f35303c & 8) != 0 && (nVarF instanceof s1.n)) {
                            int i4 = 0;
                            for (x0.n nVar2 = ((s1.n) nVarF).K; nVar2 != null; nVar2 = nVar2.f35306f) {
                                if ((nVar2.f35303c & 8) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        nVarF = nVar2;
                                    } else {
                                        if (fVar == null) {
                                            fVar = new n0.f(new x0.n[16]);
                                        }
                                        if (nVarF != null) {
                                            fVar.b(nVarF);
                                            nVarF = null;
                                        }
                                        fVar.b(nVar2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        nVarF = s1.f.f(fVar);
                    }
                    if ((nVar.f35304d & 8) != 0) {
                        break;
                    }
                    nVar = nVar.f35306f;
                }
            }
        }
        kotlin.jvm.internal.m.c(mVar);
        x0.n nVar3 = ((x0.n) ((s1.h1) mVar)).f35301a;
        y1.j jVarN = aVar.n();
        kotlin.jvm.internal.m.c(jVarN);
        return new y1.n(nVar3, z2, aVar, jVarN);
    }

    public static oc c(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4674c || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("0.15.6")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(960107L, "e49538acd2b86d6c3c3ba902e2ed6d52d3f2a2a58d2d36d9535367a13e911c288770b259842f3da21a675ac70c133fd3673933e601d64d39e3bd5e8de1d25e00"));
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
        File file7 = new File(file2, "McHostOriginalArmorContract.jar");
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
        InputStream resourceAsStream = pc.class.getResourceAsStream("/mchost-compat/original-armor-contract.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new ab(16), 30), "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb")) {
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
                    return new oc(arrayList.size());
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

    public static long d(boolean z2, int i4, int i10, long j, long j10, int i11, boolean z8, long j11, long j12, long j13, long j14) {
        com.google.android.recaptcha.internal.a.r(i10, "backoffPolicy");
        if (j14 != Long.MAX_VALUE && z8) {
            if (i11 != 0) {
                long j15 = j10 + 900000;
                if (j14 < j15) {
                    return j15;
                }
            }
            return j14;
        }
        if (z2) {
            long jScalb = i10 == 2 ? j * ((long) i4) : (long) Math.scalb(j, i4 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j10 + jScalb;
        }
        if (z8) {
            long j16 = i11 == 0 ? j10 + j11 : j10 + j13;
            return (j12 == j13 || i11 != 0) ? j16 : (j13 - j12) + j16;
        }
        if (j10 == -1) {
            return Long.MAX_VALUE;
        }
        return j10 + j11;
    }

    public static final l0.t0 e(w.k kVar, l0.o oVar, int i4) {
        Object objC = t.f.c(-1805515472, -492369756, oVar);
        Object obj = l0.k.f26310a;
        if (objC == obj) {
            objC = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
            oVar.i0(objC);
        }
        oVar.s(false);
        l0.t0 t0Var = (l0.t0) objC;
        oVar.W(2084875410);
        boolean zG = oVar.g(kVar) | oVar.g(t0Var);
        Object objM = oVar.M();
        if (zG || objM == obj) {
            objM = new w.g(kVar, t0Var, null, 0);
            oVar.i0(objM);
        }
        oVar.s(false);
        l0.p.h(kVar, (kg.e) objM, oVar);
        oVar.s(false);
        return t0Var;
    }

    public static com.google.android.gms.internal.ads.d0 f(int i4, byte[] bArr) throws oi.l {
        if (bArr[i4] == 0) {
            byte b10 = bArr[i4 + 1];
            if ((b10 & 255) < 16) {
                com.google.android.gms.internal.ads.d0 d0Var = new com.google.android.gms.internal.ads.d0();
                d0Var.f7069b = -1L;
                d0Var.f7068a = b10;
                return d0Var;
            }
        }
        throw new oi.l();
    }

    public static long g(InputStream inputStream) throws IOException {
        int i4 = inputStream.read();
        if (i4 == -1) {
            throw new EOFException();
        }
        long j = i4 & 127;
        int i10 = 0;
        while ((i4 & 128) != 0) {
            i10++;
            if (i10 >= 9) {
                throw new oi.c();
            }
            i4 = inputStream.read();
            if (i4 == -1) {
                throw new EOFException();
            }
            if (i4 == 0) {
                throw new oi.c();
            }
            j |= ((long) (i4 & 127)) << (i10 * 7);
        }
        return j;
    }

    public static final h1.f h() {
        h1.f fVar = f4597a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(19.0f, 6.41f);
        gVar.h(17.59f, 5.0f);
        gVar.h(12.0f, 10.59f);
        gVar.h(6.41f, 5.0f);
        gVar.h(5.0f, 6.41f);
        gVar.h(10.59f, 12.0f);
        gVar.h(5.0f, 17.59f);
        gVar.h(6.41f, 19.0f);
        gVar.h(12.0f, 13.41f);
        gVar.h(17.59f, 19.0f);
        gVar.h(19.0f, 17.59f);
        gVar.h(13.41f, 12.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4597a = fVarB;
        return fVarB;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final s1.h1 i(androidx.compose.ui.node.a aVar) {
        x0.n nVar = (x0.n) aVar.S.f6750f;
        Object obj = null;
        if ((nVar.f35304d & 8) != 0) {
            loop0: while (nVar != null) {
                if ((nVar.f35303c & 8) == 0) {
                    if ((nVar.f35304d & 8) != 0) {
                        break;
                        break;
                    }
                    nVar = nVar.f35306f;
                } else {
                    x0.n nVarF = nVar;
                    n0.f fVar = null;
                    while (nVarF != null) {
                        if (nVarF instanceof s1.h1) {
                            if (((s1.h1) nVarF).l0()) {
                                obj = nVarF;
                                break loop0;
                            }
                        } else if ((nVarF.f35303c & 8) != 0 && (nVarF instanceof s1.n)) {
                            int i4 = 0;
                            for (x0.n nVar2 = ((s1.n) nVarF).K; nVar2 != null; nVar2 = nVar2.f35306f) {
                                if ((nVar2.f35303c & 8) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        nVarF = nVar2;
                                    } else {
                                        if (fVar == null) {
                                            fVar = new n0.f(new x0.n[16]);
                                        }
                                        if (nVarF != null) {
                                            fVar.b(nVarF);
                                            nVarF = null;
                                        }
                                        fVar.b(nVar2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        nVarF = s1.f.f(fVar);
                    }
                    if ((nVar.f35304d & 8) != 0) {
                        break;
                    }
                    nVar = nVar.f35306f;
                }
            }
        }
        return (s1.h1) obj;
    }

    public static int j(long j) {
        int i4 = 0;
        do {
            i4++;
            j >>= 7;
        } while (j != 0);
        return i4;
    }

    public static int k(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 4) {
            return 2;
        }
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 32) {
            return 5;
        }
        if (i4 == 64) {
            return 6;
        }
        if (i4 == 128) {
            return 7;
        }
        if (i4 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(l.c.e(i4, "type needs to be >= FIRST and <= LAST, type="));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0241  */
    /* JADX WARN: Code duplicated, block: B:108:0x024c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0252  */
    /* JADX WARN: Code duplicated, block: B:114:0x0276 A[LOOP:5: B:110:0x0250->B:114:0x0276, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0279  */
    /* JADX WARN: Code duplicated, block: B:117:0x027d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0288  */
    /* JADX WARN: Code duplicated, block: B:122:0x028e  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b2 A[LOOP:6: B:121:0x028c->B:125:0x02b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x02db  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ef A[LOOP:7: B:136:0x02d9->B:140:0x02ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:145:0x0301  */
    /* JADX WARN: Code duplicated, block: B:148:0x0307  */
    /* JADX WARN: Code duplicated, block: B:150:0x030f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0323  */
    /* JADX WARN: Code duplicated, block: B:156:0x032b  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:208:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:214:0x03f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:216:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:218:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:219:0x0403  */
    /* JADX WARN: Code duplicated, block: B:222:0x03be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x02ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0323 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x033b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01cc  */
    /* JADX WARN: Multi-variable type inference failed */
    public static c6 l(File file, boolean z2, kg.a aVar, boolean z8) {
        aj ajVar;
        Object obj;
        q7 q7Var;
        ArrayList arrayList;
        int size;
        Object obj2;
        r7 r7Var;
        File[] fileArrListFiles;
        int length;
        int i4;
        File file2;
        File[] fileArrListFiles2;
        int length2;
        int i10;
        String name;
        File[] fileArrListFiles3;
        int length3;
        int i11;
        String strP0;
        String name2;
        File[] fileArrListFiles4;
        int length4;
        int i12;
        String strP1;
        String name3;
        pi piVarC;
        List listP;
        String str;
        String str2;
        String str3;
        String strName;
        Object next;
        aVar.invoke();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (new File(file, "libraries/net/neoforged/neoforge").isDirectory()) {
            linkedHashSet.add(q7.f4672a);
            arrayList2.add("neoforge-libraries");
        }
        if (new File(file, "libraries/net/neoforged/forge").isDirectory()) {
            linkedHashSet.add(q7.f4672a);
            arrayList2.add("legacy-neoforge-libraries");
        }
        if (new File(file, "libraries/net/minecraftforge/forge").isDirectory()) {
            linkedHashSet.add(q7.f4673b);
            arrayList2.add("forge-libraries");
        }
        boolean zIsDirectory = new File(file, "libraries/com/cleanroommc/cleanroom").isDirectory();
        if (zIsDirectory) {
            linkedHashSet.add(q7.f4673b);
            arrayList2.add("cleanroom-libraries");
        }
        int i13 = 0;
        boolean z10 = !zIsDirectory && new File(file, ".mchost-forge1122.json").isFile();
        if (z10) {
            linkedHashSet.add(q7.f4673b);
            arrayList2.add("forge-1.12.2-official");
        }
        if (new File(file, "fabric-server-launch.jar").isFile()) {
            linkedHashSet.add(q7.f4674c);
            arrayList2.add("fabric-launcher");
        }
        if (new File(file, "quilt-server-launch.jar").isFile()) {
            linkedHashSet.add(q7.f4675d);
            arrayList2.add("quilt-launcher");
        }
        File file3 = new File(file, "variables.txt");
        if (!file3.isFile() || file3.length() > 65536) {
            ajVar = null;
        } else {
            sg.i iVar = zi.f5452a;
            ajVar = zi.a(hg.l.A(file3)).f5116b;
        }
        if (ajVar != null && (strName = ajVar.f3251b.name()) != null) {
            dg.b bVar = q7.C;
            bVar.getClass();
            kotlin.jvm.internal.b bVar2 = new kotlin.jvm.internal.b(bVar, 3);
            while (true) {
                if (!bVar2.hasNext()) {
                    next = null;
                    break;
                }
                next = bVar2.next();
                q7 q7Var2 = (q7) next;
                if (kotlin.jvm.internal.m.a(q7Var2.name(), strName) && q7Var2 != q7.f4676e) {
                    break;
                }
            }
            q7 q7Var3 = (q7) next;
            if (q7Var3 != null) {
                linkedHashSet.add(q7Var3);
            }
        }
        List listF = th.F("mods", "config", "defaultconfigs", "kubejs", "scripts", "versions");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listF) {
            if (new File(file, (String) obj3).isDirectory()) {
                arrayList3.add(obj3);
            }
        }
        int size2 = arrayList3.size();
        int i14 = 0;
        while (i14 < size2) {
            Object obj4 = arrayList3.get(i14);
            i14++;
            arrayList2.add((String) obj4);
        }
        List listF2 = th.F("start.sh", "run.sh", "run.bat", "startserver.sh");
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : listF2) {
            if (new File(file, (String) obj5).isFile()) {
                arrayList4.add(obj5);
            }
        }
        if (!arrayList4.isEmpty()) {
            arrayList2.add("host-scripts-present-not-executed");
        }
        ArrayList arrayList5 = new ArrayList();
        if (linkedHashSet.size() > 1) {
            arrayList5.add(new u0(y0.E, "Multiple loader layouts were found. Select an unambiguous server pack.", true));
        }
        if (linkedHashSet instanceof List) {
            List list = (List) linkedHashSet;
            if (list.size() == 1) {
                obj = list.get(0);
            } else {
                obj = null;
            }
        } else {
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                Object next2 = it.next();
                if (it.hasNext()) {
                    obj = null;
                } else {
                    obj = next2;
                }
            } else {
                obj = null;
            }
        }
        q7 q7Var4 = (q7) obj;
        if (q7Var4 == null) {
            q7Var4 = q7.f4676e;
        }
        q7 q7Var5 = q7Var4;
        q7 q7Var6 = q7.f4673b;
        if (q7Var5 == q7Var6 && zIsDirectory) {
            r7Var = qe.f4705a;
        } else if (q7Var5 == q7Var6 && z10) {
            r7Var = te.f4940a;
        } else if (q7Var5 == q7Var6) {
            File[] fileArrListFiles5 = new File(file, "libraries/net/minecraftforge/forge").listFiles();
            if (fileArrListFiles5 == null) {
                fileArrListFiles5 = new File[0];
            }
            int length5 = fileArrListFiles5.length;
            int i15 = 0;
            while (true) {
                if (i15 < length5) {
                    File file4 = fileArrListFiles5[i15];
                    Object obj6 = o5.f4487a;
                    String name4 = file4.getName();
                    kotlin.jvm.internal.m.e(name4, "getName(...)");
                    String strP2 = sg.k.P0(name4, '-');
                    String name5 = file4.getName();
                    kotlin.jvm.internal.m.e(name5, "getName(...)");
                    if (o5.e(strP2, sg.k.K0('-', name5, name5))) {
                        r7Var = ue.f5021a;
                    } else {
                        i15++;
                    }
                } else if (q7Var5 != q7.f4673b) {
                    fileArrListFiles4 = new File(file, "libraries/net/minecraftforge/forge").listFiles();
                    if (fileArrListFiles4 == null) {
                        fileArrListFiles4 = new File[0];
                    }
                    length4 = fileArrListFiles4.length;
                    i12 = 0;
                    while (true) {
                        if (i12 < length4) {
                            File file5 = fileArrListFiles4[i12];
                            Object obj7 = o5.f4487a;
                            String name6 = file5.getName();
                            kotlin.jvm.internal.m.e(name6, "getName(...)");
                            strP1 = sg.k.P0(name6, '-');
                            name3 = file5.getName();
                            kotlin.jvm.internal.m.e(name3, "getName(...)");
                            if (o5.d(strP1, sg.k.K0('-', name3, name3))) {
                                r7Var = te.f4940a;
                            } else {
                                i12++;
                            }
                        } else if (q7Var5 != q7.f4673b) {
                            q7Var = q7.f4672a;
                            if (q7Var5 != q7Var) {
                                if (q7Var5 == q7Var) {
                                    fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles2 == null) {
                                        fileArrListFiles2 = new File[0];
                                    }
                                    length2 = fileArrListFiles2.length;
                                    i10 = 0;
                                    while (true) {
                                        if (i10 < length2) {
                                            File file6 = fileArrListFiles2[i10];
                                            Object obj8 = o5.f4487a;
                                            name = file6.getName();
                                            kotlin.jvm.internal.m.e(name, "getName(...)");
                                            if (o5.i(name) != null) {
                                                r7Var = ye.f5361a;
                                            } else {
                                                i10++;
                                            }
                                        } else if (q7Var5 != q7.f4672a) {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        } else {
                                            fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                            if (fileArrListFiles == null) {
                                                fileArrListFiles = new File[0];
                                            }
                                            length = fileArrListFiles.length;
                                            i4 = 0;
                                            while (true) {
                                                if (i4 < length) {
                                                    file2 = fileArrListFiles[i4];
                                                    if (file2.isDirectory()) {
                                                        Object obj9 = o5.f4487a;
                                                        if (o5.j("1.21.4", file2.getName())) {
                                                            r7Var = bc.f3303a;
                                                        }
                                                    }
                                                    i4++;
                                                } else {
                                                    arrayList = b6.f3283a;
                                                    size = arrayList.size();
                                                    do {
                                                        if (i13 < size) {
                                                            obj2 = null;
                                                            break;
                                                        }
                                                        obj2 = arrayList.get(i13);
                                                        i13++;
                                                    } while (((r7) obj2).b() != q7Var5);
                                                    r7Var = (r7) obj2;
                                                }
                                            }
                                        }
                                    }
                                } else if (q7Var5 != q7.f4672a) {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                } else {
                                    fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles == null) {
                                        fileArrListFiles = new File[0];
                                    }
                                    length = fileArrListFiles.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length) {
                                            file2 = fileArrListFiles[i4];
                                            if (file2.isDirectory()) {
                                                Object obj10 = o5.f4487a;
                                                if (o5.j("1.21.4", file2.getName())) {
                                                    r7Var = bc.f3303a;
                                                }
                                            }
                                            i4++;
                                        } else {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        }
                                    }
                                }
                            } else if (q7Var5 == q7Var) {
                                fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles2 == null) {
                                    fileArrListFiles2 = new File[0];
                                }
                                length2 = fileArrListFiles2.length;
                                i10 = 0;
                                while (true) {
                                    if (i10 < length2) {
                                        File file7 = fileArrListFiles2[i10];
                                        Object obj11 = o5.f4487a;
                                        name = file7.getName();
                                        kotlin.jvm.internal.m.e(name, "getName(...)");
                                        if (o5.i(name) != null) {
                                            r7Var = ye.f5361a;
                                        } else {
                                            i10++;
                                        }
                                    } else if (q7Var5 != q7.f4672a) {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    } else {
                                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                        if (fileArrListFiles == null) {
                                            fileArrListFiles = new File[0];
                                        }
                                        length = fileArrListFiles.length;
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < length) {
                                                file2 = fileArrListFiles[i4];
                                                if (file2.isDirectory()) {
                                                    Object obj12 = o5.f4487a;
                                                    if (o5.j("1.21.4", file2.getName())) {
                                                        r7Var = bc.f3303a;
                                                    }
                                                }
                                                i4++;
                                            } else {
                                                arrayList = b6.f3283a;
                                                size = arrayList.size();
                                                do {
                                                    if (i13 < size) {
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = arrayList.get(i13);
                                                    i13++;
                                                } while (((r7) obj2).b() != q7Var5);
                                                r7Var = (r7) obj2;
                                            }
                                        }
                                    }
                                }
                            } else if (q7Var5 != q7.f4672a) {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            } else {
                                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                length = fileArrListFiles.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        file2 = fileArrListFiles[i4];
                                        if (file2.isDirectory()) {
                                            Object obj13 = o5.f4487a;
                                            if (o5.j("1.21.4", file2.getName())) {
                                                r7Var = bc.f3303a;
                                            }
                                        }
                                        i4++;
                                    } else {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    }
                                }
                            }
                        } else {
                            fileArrListFiles3 = new File(file, "libraries/net/minecraftforge/forge").listFiles();
                            if (fileArrListFiles3 == null) {
                                fileArrListFiles3 = new File[0];
                            }
                            length3 = fileArrListFiles3.length;
                            i11 = 0;
                            while (true) {
                                if (i11 < length3) {
                                    File file8 = fileArrListFiles3[i11];
                                    Object obj14 = o5.f4487a;
                                    String name7 = file8.getName();
                                    kotlin.jvm.internal.m.e(name7, "getName(...)");
                                    strP0 = sg.k.P0(name7, '-');
                                    name2 = file8.getName();
                                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                                    if (o5.b(strP0, sg.k.K0('-', name2, name2))) {
                                        r7Var = b5.f3281a;
                                    } else {
                                        i11++;
                                    }
                                } else {
                                    q7Var = q7.f4672a;
                                    if (q7Var5 != q7Var) {
                                        if (q7Var5 == q7Var) {
                                            fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                            if (fileArrListFiles2 == null) {
                                                fileArrListFiles2 = new File[0];
                                            }
                                            length2 = fileArrListFiles2.length;
                                            i10 = 0;
                                            while (true) {
                                                if (i10 < length2) {
                                                    File file9 = fileArrListFiles2[i10];
                                                    Object obj15 = o5.f4487a;
                                                    name = file9.getName();
                                                    kotlin.jvm.internal.m.e(name, "getName(...)");
                                                    if (o5.i(name) != null) {
                                                        r7Var = ye.f5361a;
                                                    } else {
                                                        i10++;
                                                    }
                                                } else if (q7Var5 != q7.f4672a) {
                                                    arrayList = b6.f3283a;
                                                    size = arrayList.size();
                                                    do {
                                                        if (i13 < size) {
                                                            obj2 = null;
                                                            break;
                                                        }
                                                        obj2 = arrayList.get(i13);
                                                        i13++;
                                                    } while (((r7) obj2).b() != q7Var5);
                                                    r7Var = (r7) obj2;
                                                } else {
                                                    fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                                    if (fileArrListFiles == null) {
                                                        fileArrListFiles = new File[0];
                                                    }
                                                    length = fileArrListFiles.length;
                                                    i4 = 0;
                                                    while (true) {
                                                        if (i4 < length) {
                                                            file2 = fileArrListFiles[i4];
                                                            if (file2.isDirectory()) {
                                                                Object obj16 = o5.f4487a;
                                                                if (o5.j("1.21.4", file2.getName())) {
                                                                    r7Var = bc.f3303a;
                                                                }
                                                            }
                                                            i4++;
                                                        } else {
                                                            arrayList = b6.f3283a;
                                                            size = arrayList.size();
                                                            do {
                                                                if (i13 < size) {
                                                                    obj2 = null;
                                                                    break;
                                                                }
                                                                obj2 = arrayList.get(i13);
                                                                i13++;
                                                            } while (((r7) obj2).b() != q7Var5);
                                                            r7Var = (r7) obj2;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (q7Var5 != q7.f4672a) {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        } else {
                                            fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                            if (fileArrListFiles == null) {
                                                fileArrListFiles = new File[0];
                                            }
                                            length = fileArrListFiles.length;
                                            i4 = 0;
                                            while (true) {
                                                if (i4 < length) {
                                                    file2 = fileArrListFiles[i4];
                                                    if (file2.isDirectory()) {
                                                        Object obj17 = o5.f4487a;
                                                        if (o5.j("1.21.4", file2.getName())) {
                                                            r7Var = bc.f3303a;
                                                        }
                                                    }
                                                    i4++;
                                                } else {
                                                    arrayList = b6.f3283a;
                                                    size = arrayList.size();
                                                    do {
                                                        if (i13 < size) {
                                                            obj2 = null;
                                                            break;
                                                        }
                                                        obj2 = arrayList.get(i13);
                                                        i13++;
                                                    } while (((r7) obj2).b() != q7Var5);
                                                    r7Var = (r7) obj2;
                                                }
                                            }
                                        }
                                    } else if (q7Var5 == q7Var) {
                                        fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                        if (fileArrListFiles2 == null) {
                                            fileArrListFiles2 = new File[0];
                                        }
                                        length2 = fileArrListFiles2.length;
                                        i10 = 0;
                                        while (true) {
                                            if (i10 < length2) {
                                                File file10 = fileArrListFiles2[i10];
                                                Object obj18 = o5.f4487a;
                                                name = file10.getName();
                                                kotlin.jvm.internal.m.e(name, "getName(...)");
                                                if (o5.i(name) != null) {
                                                    r7Var = ye.f5361a;
                                                } else {
                                                    i10++;
                                                }
                                            } else if (q7Var5 != q7.f4672a) {
                                                arrayList = b6.f3283a;
                                                size = arrayList.size();
                                                do {
                                                    if (i13 < size) {
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = arrayList.get(i13);
                                                    i13++;
                                                } while (((r7) obj2).b() != q7Var5);
                                                r7Var = (r7) obj2;
                                            } else {
                                                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                                if (fileArrListFiles == null) {
                                                    fileArrListFiles = new File[0];
                                                }
                                                length = fileArrListFiles.length;
                                                i4 = 0;
                                                while (true) {
                                                    if (i4 < length) {
                                                        file2 = fileArrListFiles[i4];
                                                        if (file2.isDirectory()) {
                                                            Object obj19 = o5.f4487a;
                                                            if (o5.j("1.21.4", file2.getName())) {
                                                                r7Var = bc.f3303a;
                                                            }
                                                        }
                                                        i4++;
                                                    } else {
                                                        arrayList = b6.f3283a;
                                                        size = arrayList.size();
                                                        do {
                                                            if (i13 < size) {
                                                                obj2 = null;
                                                                break;
                                                            }
                                                            obj2 = arrayList.get(i13);
                                                            i13++;
                                                        } while (((r7) obj2).b() != q7Var5);
                                                        r7Var = (r7) obj2;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (q7Var5 != q7.f4672a) {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    } else {
                                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                        if (fileArrListFiles == null) {
                                            fileArrListFiles = new File[0];
                                        }
                                        length = fileArrListFiles.length;
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < length) {
                                                file2 = fileArrListFiles[i4];
                                                if (file2.isDirectory()) {
                                                    Object obj110 = o5.f4487a;
                                                    if (o5.j("1.21.4", file2.getName())) {
                                                        r7Var = bc.f3303a;
                                                    }
                                                }
                                                i4++;
                                            } else {
                                                arrayList = b6.f3283a;
                                                size = arrayList.size();
                                                do {
                                                    if (i13 < size) {
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = arrayList.get(i13);
                                                    i13++;
                                                } while (((r7) obj2).b() != q7Var5);
                                                r7Var = (r7) obj2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (q7Var5 != q7.f4673b) {
                    q7Var = q7.f4672a;
                    if (q7Var5 != q7Var) {
                        if (q7Var5 == q7Var) {
                            fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                            if (fileArrListFiles2 == null) {
                                fileArrListFiles2 = new File[0];
                            }
                            length2 = fileArrListFiles2.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length2) {
                                    File file11 = fileArrListFiles2[i10];
                                    Object obj111 = o5.f4487a;
                                    name = file11.getName();
                                    kotlin.jvm.internal.m.e(name, "getName(...)");
                                    if (o5.i(name) != null) {
                                        r7Var = ye.f5361a;
                                    } else {
                                        i10++;
                                    }
                                } else if (q7Var5 != q7.f4672a) {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                } else {
                                    fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles == null) {
                                        fileArrListFiles = new File[0];
                                    }
                                    length = fileArrListFiles.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length) {
                                            file2 = fileArrListFiles[i4];
                                            if (file2.isDirectory()) {
                                                Object obj112 = o5.f4487a;
                                                if (o5.j("1.21.4", file2.getName())) {
                                                    r7Var = bc.f3303a;
                                                }
                                            }
                                            i4++;
                                        } else {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        }
                                    }
                                }
                            }
                        } else if (q7Var5 != q7.f4672a) {
                            arrayList = b6.f3283a;
                            size = arrayList.size();
                            do {
                                if (i13 < size) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = arrayList.get(i13);
                                i13++;
                            } while (((r7) obj2).b() != q7Var5);
                            r7Var = (r7) obj2;
                        } else {
                            fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                            if (fileArrListFiles == null) {
                                fileArrListFiles = new File[0];
                            }
                            length = fileArrListFiles.length;
                            i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    file2 = fileArrListFiles[i4];
                                    if (file2.isDirectory()) {
                                        Object obj113 = o5.f4487a;
                                        if (o5.j("1.21.4", file2.getName())) {
                                            r7Var = bc.f3303a;
                                        }
                                    }
                                    i4++;
                                } else {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                }
                            }
                        }
                    } else if (q7Var5 == q7Var) {
                        fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                        if (fileArrListFiles2 == null) {
                            fileArrListFiles2 = new File[0];
                        }
                        length2 = fileArrListFiles2.length;
                        i10 = 0;
                        while (true) {
                            if (i10 < length2) {
                                File file12 = fileArrListFiles2[i10];
                                Object obj114 = o5.f4487a;
                                name = file12.getName();
                                kotlin.jvm.internal.m.e(name, "getName(...)");
                                if (o5.i(name) != null) {
                                    r7Var = ye.f5361a;
                                } else {
                                    i10++;
                                }
                            } else if (q7Var5 != q7.f4672a) {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            } else {
                                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                length = fileArrListFiles.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        file2 = fileArrListFiles[i4];
                                        if (file2.isDirectory()) {
                                            Object obj115 = o5.f4487a;
                                            if (o5.j("1.21.4", file2.getName())) {
                                                r7Var = bc.f3303a;
                                            }
                                        }
                                        i4++;
                                    } else {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    }
                                }
                            }
                        }
                    } else if (q7Var5 != q7.f4672a) {
                        arrayList = b6.f3283a;
                        size = arrayList.size();
                        do {
                            if (i13 < size) {
                                obj2 = null;
                                break;
                            }
                            obj2 = arrayList.get(i13);
                            i13++;
                        } while (((r7) obj2).b() != q7Var5);
                        r7Var = (r7) obj2;
                    } else {
                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                        length = fileArrListFiles.length;
                        i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                file2 = fileArrListFiles[i4];
                                if (file2.isDirectory()) {
                                    Object obj116 = o5.f4487a;
                                    if (o5.j("1.21.4", file2.getName())) {
                                        r7Var = bc.f3303a;
                                    }
                                }
                                i4++;
                            } else {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            }
                        }
                    }
                } else {
                    fileArrListFiles3 = new File(file, "libraries/net/minecraftforge/forge").listFiles();
                    if (fileArrListFiles3 == null) {
                        fileArrListFiles3 = new File[0];
                    }
                    length3 = fileArrListFiles3.length;
                    i11 = 0;
                    while (true) {
                        if (i11 < length3) {
                            File file13 = fileArrListFiles3[i11];
                            Object obj117 = o5.f4487a;
                            String name8 = file13.getName();
                            kotlin.jvm.internal.m.e(name8, "getName(...)");
                            strP0 = sg.k.P0(name8, '-');
                            name2 = file13.getName();
                            kotlin.jvm.internal.m.e(name2, "getName(...)");
                            if (o5.b(strP0, sg.k.K0('-', name2, name2))) {
                                r7Var = b5.f3281a;
                            } else {
                                i11++;
                            }
                        } else {
                            q7Var = q7.f4672a;
                            if (q7Var5 != q7Var) {
                                if (q7Var5 == q7Var) {
                                    fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles2 == null) {
                                        fileArrListFiles2 = new File[0];
                                    }
                                    length2 = fileArrListFiles2.length;
                                    i10 = 0;
                                    while (true) {
                                        if (i10 < length2) {
                                            File file14 = fileArrListFiles2[i10];
                                            Object obj118 = o5.f4487a;
                                            name = file14.getName();
                                            kotlin.jvm.internal.m.e(name, "getName(...)");
                                            if (o5.i(name) != null) {
                                                r7Var = ye.f5361a;
                                            } else {
                                                i10++;
                                            }
                                        } else if (q7Var5 != q7.f4672a) {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        } else {
                                            fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                            if (fileArrListFiles == null) {
                                                fileArrListFiles = new File[0];
                                            }
                                            length = fileArrListFiles.length;
                                            i4 = 0;
                                            while (true) {
                                                if (i4 < length) {
                                                    file2 = fileArrListFiles[i4];
                                                    if (file2.isDirectory()) {
                                                        Object obj119 = o5.f4487a;
                                                        if (o5.j("1.21.4", file2.getName())) {
                                                            r7Var = bc.f3303a;
                                                        }
                                                    }
                                                    i4++;
                                                } else {
                                                    arrayList = b6.f3283a;
                                                    size = arrayList.size();
                                                    do {
                                                        if (i13 < size) {
                                                            obj2 = null;
                                                            break;
                                                        }
                                                        obj2 = arrayList.get(i13);
                                                        i13++;
                                                    } while (((r7) obj2).b() != q7Var5);
                                                    r7Var = (r7) obj2;
                                                }
                                            }
                                        }
                                    }
                                } else if (q7Var5 != q7.f4672a) {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                } else {
                                    fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles == null) {
                                        fileArrListFiles = new File[0];
                                    }
                                    length = fileArrListFiles.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length) {
                                            file2 = fileArrListFiles[i4];
                                            if (file2.isDirectory()) {
                                                Object obj1110 = o5.f4487a;
                                                if (o5.j("1.21.4", file2.getName())) {
                                                    r7Var = bc.f3303a;
                                                }
                                            }
                                            i4++;
                                        } else {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        }
                                    }
                                }
                            } else if (q7Var5 == q7Var) {
                                fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles2 == null) {
                                    fileArrListFiles2 = new File[0];
                                }
                                length2 = fileArrListFiles2.length;
                                i10 = 0;
                                while (true) {
                                    if (i10 < length2) {
                                        File file15 = fileArrListFiles2[i10];
                                        Object obj1111 = o5.f4487a;
                                        name = file15.getName();
                                        kotlin.jvm.internal.m.e(name, "getName(...)");
                                        if (o5.i(name) != null) {
                                            r7Var = ye.f5361a;
                                        } else {
                                            i10++;
                                        }
                                    } else if (q7Var5 != q7.f4672a) {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    } else {
                                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                        if (fileArrListFiles == null) {
                                            fileArrListFiles = new File[0];
                                        }
                                        length = fileArrListFiles.length;
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < length) {
                                                file2 = fileArrListFiles[i4];
                                                if (file2.isDirectory()) {
                                                    Object obj1112 = o5.f4487a;
                                                    if (o5.j("1.21.4", file2.getName())) {
                                                        r7Var = bc.f3303a;
                                                    }
                                                }
                                                i4++;
                                            } else {
                                                arrayList = b6.f3283a;
                                                size = arrayList.size();
                                                do {
                                                    if (i13 < size) {
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = arrayList.get(i13);
                                                    i13++;
                                                } while (((r7) obj2).b() != q7Var5);
                                                r7Var = (r7) obj2;
                                            }
                                        }
                                    }
                                }
                            } else if (q7Var5 != q7.f4672a) {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            } else {
                                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                length = fileArrListFiles.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        file2 = fileArrListFiles[i4];
                                        if (file2.isDirectory()) {
                                            Object obj1113 = o5.f4487a;
                                            if (o5.j("1.21.4", file2.getName())) {
                                                r7Var = bc.f3303a;
                                            }
                                        }
                                        i4++;
                                    } else {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (q7Var5 != q7.f4673b) {
            fileArrListFiles4 = new File(file, "libraries/net/minecraftforge/forge").listFiles();
            if (fileArrListFiles4 == null) {
                fileArrListFiles4 = new File[0];
            }
            length4 = fileArrListFiles4.length;
            i12 = 0;
            while (true) {
                if (i12 < length4) {
                    File file16 = fileArrListFiles4[i12];
                    Object obj20 = o5.f4487a;
                    String name9 = file16.getName();
                    kotlin.jvm.internal.m.e(name9, "getName(...)");
                    strP1 = sg.k.P0(name9, '-');
                    name3 = file16.getName();
                    kotlin.jvm.internal.m.e(name3, "getName(...)");
                    if (o5.d(strP1, sg.k.K0('-', name3, name3))) {
                        r7Var = te.f4940a;
                    } else {
                        i12++;
                    }
                } else if (q7Var5 != q7.f4673b) {
                    q7Var = q7.f4672a;
                    if (q7Var5 != q7Var) {
                        if (q7Var5 == q7Var) {
                            fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                            if (fileArrListFiles2 == null) {
                                fileArrListFiles2 = new File[0];
                            }
                            length2 = fileArrListFiles2.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length2) {
                                    File file17 = fileArrListFiles2[i10];
                                    Object obj1114 = o5.f4487a;
                                    name = file17.getName();
                                    kotlin.jvm.internal.m.e(name, "getName(...)");
                                    if (o5.i(name) != null) {
                                        r7Var = ye.f5361a;
                                    } else {
                                        i10++;
                                    }
                                } else if (q7Var5 != q7.f4672a) {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                } else {
                                    fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles == null) {
                                        fileArrListFiles = new File[0];
                                    }
                                    length = fileArrListFiles.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length) {
                                            file2 = fileArrListFiles[i4];
                                            if (file2.isDirectory()) {
                                                Object obj1115 = o5.f4487a;
                                                if (o5.j("1.21.4", file2.getName())) {
                                                    r7Var = bc.f3303a;
                                                }
                                            }
                                            i4++;
                                        } else {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        }
                                    }
                                }
                            }
                        } else if (q7Var5 != q7.f4672a) {
                            arrayList = b6.f3283a;
                            size = arrayList.size();
                            do {
                                if (i13 < size) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = arrayList.get(i13);
                                i13++;
                            } while (((r7) obj2).b() != q7Var5);
                            r7Var = (r7) obj2;
                        } else {
                            fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                            if (fileArrListFiles == null) {
                                fileArrListFiles = new File[0];
                            }
                            length = fileArrListFiles.length;
                            i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    file2 = fileArrListFiles[i4];
                                    if (file2.isDirectory()) {
                                        Object obj1116 = o5.f4487a;
                                        if (o5.j("1.21.4", file2.getName())) {
                                            r7Var = bc.f3303a;
                                        }
                                    }
                                    i4++;
                                } else {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                }
                            }
                        }
                    } else if (q7Var5 == q7Var) {
                        fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                        if (fileArrListFiles2 == null) {
                            fileArrListFiles2 = new File[0];
                        }
                        length2 = fileArrListFiles2.length;
                        i10 = 0;
                        while (true) {
                            if (i10 < length2) {
                                File file18 = fileArrListFiles2[i10];
                                Object obj1117 = o5.f4487a;
                                name = file18.getName();
                                kotlin.jvm.internal.m.e(name, "getName(...)");
                                if (o5.i(name) != null) {
                                    r7Var = ye.f5361a;
                                } else {
                                    i10++;
                                }
                            } else if (q7Var5 != q7.f4672a) {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            } else {
                                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                length = fileArrListFiles.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        file2 = fileArrListFiles[i4];
                                        if (file2.isDirectory()) {
                                            Object obj1118 = o5.f4487a;
                                            if (o5.j("1.21.4", file2.getName())) {
                                                r7Var = bc.f3303a;
                                            }
                                        }
                                        i4++;
                                    } else {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    }
                                }
                            }
                        }
                    } else if (q7Var5 != q7.f4672a) {
                        arrayList = b6.f3283a;
                        size = arrayList.size();
                        do {
                            if (i13 < size) {
                                obj2 = null;
                                break;
                            }
                            obj2 = arrayList.get(i13);
                            i13++;
                        } while (((r7) obj2).b() != q7Var5);
                        r7Var = (r7) obj2;
                    } else {
                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                        length = fileArrListFiles.length;
                        i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                file2 = fileArrListFiles[i4];
                                if (file2.isDirectory()) {
                                    Object obj1119 = o5.f4487a;
                                    if (o5.j("1.21.4", file2.getName())) {
                                        r7Var = bc.f3303a;
                                    }
                                }
                                i4++;
                            } else {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            }
                        }
                    }
                } else {
                    fileArrListFiles3 = new File(file, "libraries/net/minecraftforge/forge").listFiles();
                    if (fileArrListFiles3 == null) {
                        fileArrListFiles3 = new File[0];
                    }
                    length3 = fileArrListFiles3.length;
                    i11 = 0;
                    while (true) {
                        if (i11 < length3) {
                            File file19 = fileArrListFiles3[i11];
                            Object obj1120 = o5.f4487a;
                            String name10 = file19.getName();
                            kotlin.jvm.internal.m.e(name10, "getName(...)");
                            strP0 = sg.k.P0(name10, '-');
                            name2 = file19.getName();
                            kotlin.jvm.internal.m.e(name2, "getName(...)");
                            if (o5.b(strP0, sg.k.K0('-', name2, name2))) {
                                r7Var = b5.f3281a;
                            } else {
                                i11++;
                            }
                        } else {
                            q7Var = q7.f4672a;
                            if (q7Var5 != q7Var) {
                                if (q7Var5 == q7Var) {
                                    fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles2 == null) {
                                        fileArrListFiles2 = new File[0];
                                    }
                                    length2 = fileArrListFiles2.length;
                                    i10 = 0;
                                    while (true) {
                                        if (i10 < length2) {
                                            File file110 = fileArrListFiles2[i10];
                                            Object obj11110 = o5.f4487a;
                                            name = file110.getName();
                                            kotlin.jvm.internal.m.e(name, "getName(...)");
                                            if (o5.i(name) != null) {
                                                r7Var = ye.f5361a;
                                            } else {
                                                i10++;
                                            }
                                        } else if (q7Var5 != q7.f4672a) {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        } else {
                                            fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                            if (fileArrListFiles == null) {
                                                fileArrListFiles = new File[0];
                                            }
                                            length = fileArrListFiles.length;
                                            i4 = 0;
                                            while (true) {
                                                if (i4 < length) {
                                                    file2 = fileArrListFiles[i4];
                                                    if (file2.isDirectory()) {
                                                        Object obj11111 = o5.f4487a;
                                                        if (o5.j("1.21.4", file2.getName())) {
                                                            r7Var = bc.f3303a;
                                                        }
                                                    }
                                                    i4++;
                                                } else {
                                                    arrayList = b6.f3283a;
                                                    size = arrayList.size();
                                                    do {
                                                        if (i13 < size) {
                                                            obj2 = null;
                                                            break;
                                                        }
                                                        obj2 = arrayList.get(i13);
                                                        i13++;
                                                    } while (((r7) obj2).b() != q7Var5);
                                                    r7Var = (r7) obj2;
                                                }
                                            }
                                        }
                                    }
                                } else if (q7Var5 != q7.f4672a) {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                } else {
                                    fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles == null) {
                                        fileArrListFiles = new File[0];
                                    }
                                    length = fileArrListFiles.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length) {
                                            file2 = fileArrListFiles[i4];
                                            if (file2.isDirectory()) {
                                                Object obj11112 = o5.f4487a;
                                                if (o5.j("1.21.4", file2.getName())) {
                                                    r7Var = bc.f3303a;
                                                }
                                            }
                                            i4++;
                                        } else {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        }
                                    }
                                }
                            } else if (q7Var5 == q7Var) {
                                fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles2 == null) {
                                    fileArrListFiles2 = new File[0];
                                }
                                length2 = fileArrListFiles2.length;
                                i10 = 0;
                                while (true) {
                                    if (i10 < length2) {
                                        File file111 = fileArrListFiles2[i10];
                                        Object obj11113 = o5.f4487a;
                                        name = file111.getName();
                                        kotlin.jvm.internal.m.e(name, "getName(...)");
                                        if (o5.i(name) != null) {
                                            r7Var = ye.f5361a;
                                        } else {
                                            i10++;
                                        }
                                    } else if (q7Var5 != q7.f4672a) {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    } else {
                                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                        if (fileArrListFiles == null) {
                                            fileArrListFiles = new File[0];
                                        }
                                        length = fileArrListFiles.length;
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < length) {
                                                file2 = fileArrListFiles[i4];
                                                if (file2.isDirectory()) {
                                                    Object obj11114 = o5.f4487a;
                                                    if (o5.j("1.21.4", file2.getName())) {
                                                        r7Var = bc.f3303a;
                                                    }
                                                }
                                                i4++;
                                            } else {
                                                arrayList = b6.f3283a;
                                                size = arrayList.size();
                                                do {
                                                    if (i13 < size) {
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = arrayList.get(i13);
                                                    i13++;
                                                } while (((r7) obj2).b() != q7Var5);
                                                r7Var = (r7) obj2;
                                            }
                                        }
                                    }
                                }
                            } else if (q7Var5 != q7.f4672a) {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            } else {
                                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                length = fileArrListFiles.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        file2 = fileArrListFiles[i4];
                                        if (file2.isDirectory()) {
                                            Object obj11115 = o5.f4487a;
                                            if (o5.j("1.21.4", file2.getName())) {
                                                r7Var = bc.f3303a;
                                            }
                                        }
                                        i4++;
                                    } else {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (q7Var5 != q7.f4673b) {
            q7Var = q7.f4672a;
            if (q7Var5 != q7Var && new File(file, "libraries/net/neoforged/forge").isDirectory()) {
                r7Var = ve.f5100a;
            } else if (q7Var5 == q7Var) {
                fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                if (fileArrListFiles2 == null) {
                    fileArrListFiles2 = new File[0];
                }
                length2 = fileArrListFiles2.length;
                i10 = 0;
                while (true) {
                    if (i10 < length2) {
                        File file112 = fileArrListFiles2[i10];
                        Object obj11116 = o5.f4487a;
                        name = file112.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        if (o5.i(name) != null) {
                            r7Var = ye.f5361a;
                        } else {
                            i10++;
                        }
                    } else if (q7Var5 != q7.f4672a) {
                        arrayList = b6.f3283a;
                        size = arrayList.size();
                        do {
                            if (i13 < size) {
                                obj2 = null;
                                break;
                            }
                            obj2 = arrayList.get(i13);
                            i13++;
                        } while (((r7) obj2).b() != q7Var5);
                        r7Var = (r7) obj2;
                    } else {
                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                        length = fileArrListFiles.length;
                        i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                file2 = fileArrListFiles[i4];
                                if (file2.isDirectory()) {
                                    Object obj11117 = o5.f4487a;
                                    if (o5.j("1.21.4", file2.getName())) {
                                        r7Var = bc.f3303a;
                                    }
                                }
                                i4++;
                            } else {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            }
                        }
                    }
                }
            } else if (q7Var5 != q7.f4672a) {
                arrayList = b6.f3283a;
                size = arrayList.size();
                do {
                    if (i13 < size) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i13);
                    i13++;
                } while (((r7) obj2).b() != q7Var5);
                r7Var = (r7) obj2;
            } else {
                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                length = fileArrListFiles.length;
                i4 = 0;
                while (true) {
                    if (i4 < length) {
                        file2 = fileArrListFiles[i4];
                        if (file2.isDirectory()) {
                            Object obj11118 = o5.f4487a;
                            if (o5.j("1.21.4", file2.getName())) {
                                r7Var = bc.f3303a;
                            }
                        }
                        i4++;
                    } else {
                        arrayList = b6.f3283a;
                        size = arrayList.size();
                        do {
                            if (i13 < size) {
                                obj2 = null;
                                break;
                            }
                            obj2 = arrayList.get(i13);
                            i13++;
                        } while (((r7) obj2).b() != q7Var5);
                        r7Var = (r7) obj2;
                    }
                }
            }
        } else {
            fileArrListFiles3 = new File(file, "libraries/net/minecraftforge/forge").listFiles();
            if (fileArrListFiles3 == null) {
                fileArrListFiles3 = new File[0];
            }
            length3 = fileArrListFiles3.length;
            i11 = 0;
            while (true) {
                if (i11 < length3) {
                    File file113 = fileArrListFiles3[i11];
                    Object obj1121 = o5.f4487a;
                    String name11 = file113.getName();
                    kotlin.jvm.internal.m.e(name11, "getName(...)");
                    strP0 = sg.k.P0(name11, '-');
                    name2 = file113.getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    if (o5.b(strP0, sg.k.K0('-', name2, name2))) {
                        r7Var = b5.f3281a;
                    } else {
                        i11++;
                    }
                } else {
                    q7Var = q7.f4672a;
                    if (q7Var5 != q7Var) {
                        if (q7Var5 == q7Var) {
                            fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                            if (fileArrListFiles2 == null) {
                                fileArrListFiles2 = new File[0];
                            }
                            length2 = fileArrListFiles2.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length2) {
                                    File file114 = fileArrListFiles2[i10];
                                    Object obj11119 = o5.f4487a;
                                    name = file114.getName();
                                    kotlin.jvm.internal.m.e(name, "getName(...)");
                                    if (o5.i(name) != null) {
                                        r7Var = ye.f5361a;
                                    } else {
                                        i10++;
                                    }
                                } else if (q7Var5 != q7.f4672a) {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                } else {
                                    fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                    if (fileArrListFiles == null) {
                                        fileArrListFiles = new File[0];
                                    }
                                    length = fileArrListFiles.length;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < length) {
                                            file2 = fileArrListFiles[i4];
                                            if (file2.isDirectory()) {
                                                Object obj111110 = o5.f4487a;
                                                if (o5.j("1.21.4", file2.getName())) {
                                                    r7Var = bc.f3303a;
                                                }
                                            }
                                            i4++;
                                        } else {
                                            arrayList = b6.f3283a;
                                            size = arrayList.size();
                                            do {
                                                if (i13 < size) {
                                                    obj2 = null;
                                                    break;
                                                }
                                                obj2 = arrayList.get(i13);
                                                i13++;
                                            } while (((r7) obj2).b() != q7Var5);
                                            r7Var = (r7) obj2;
                                        }
                                    }
                                }
                            }
                        } else if (q7Var5 != q7.f4672a) {
                            arrayList = b6.f3283a;
                            size = arrayList.size();
                            do {
                                if (i13 < size) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = arrayList.get(i13);
                                i13++;
                            } while (((r7) obj2).b() != q7Var5);
                            r7Var = (r7) obj2;
                        } else {
                            fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                            if (fileArrListFiles == null) {
                                fileArrListFiles = new File[0];
                            }
                            length = fileArrListFiles.length;
                            i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    file2 = fileArrListFiles[i4];
                                    if (file2.isDirectory()) {
                                        Object obj111111 = o5.f4487a;
                                        if (o5.j("1.21.4", file2.getName())) {
                                            r7Var = bc.f3303a;
                                        }
                                    }
                                    i4++;
                                } else {
                                    arrayList = b6.f3283a;
                                    size = arrayList.size();
                                    do {
                                        if (i13 < size) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i13);
                                        i13++;
                                    } while (((r7) obj2).b() != q7Var5);
                                    r7Var = (r7) obj2;
                                }
                            }
                        }
                    } else if (q7Var5 == q7Var) {
                        fileArrListFiles2 = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                        if (fileArrListFiles2 == null) {
                            fileArrListFiles2 = new File[0];
                        }
                        length2 = fileArrListFiles2.length;
                        i10 = 0;
                        while (true) {
                            if (i10 < length2) {
                                File file115 = fileArrListFiles2[i10];
                                Object obj111112 = o5.f4487a;
                                name = file115.getName();
                                kotlin.jvm.internal.m.e(name, "getName(...)");
                                if (o5.i(name) != null) {
                                    r7Var = ye.f5361a;
                                } else {
                                    i10++;
                                }
                            } else if (q7Var5 != q7.f4672a) {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            } else {
                                fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                                length = fileArrListFiles.length;
                                i4 = 0;
                                while (true) {
                                    if (i4 < length) {
                                        file2 = fileArrListFiles[i4];
                                        if (file2.isDirectory()) {
                                            Object obj111113 = o5.f4487a;
                                            if (o5.j("1.21.4", file2.getName())) {
                                                r7Var = bc.f3303a;
                                            }
                                        }
                                        i4++;
                                    } else {
                                        arrayList = b6.f3283a;
                                        size = arrayList.size();
                                        do {
                                            if (i13 < size) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = arrayList.get(i13);
                                            i13++;
                                        } while (((r7) obj2).b() != q7Var5);
                                        r7Var = (r7) obj2;
                                    }
                                }
                            }
                        }
                    } else if (q7Var5 != q7.f4672a) {
                        arrayList = b6.f3283a;
                        size = arrayList.size();
                        do {
                            if (i13 < size) {
                                obj2 = null;
                                break;
                            }
                            obj2 = arrayList.get(i13);
                            i13++;
                        } while (((r7) obj2).b() != q7Var5);
                        r7Var = (r7) obj2;
                    } else {
                        fileArrListFiles = new File(file, "libraries/net/neoforged/neoforge").listFiles();
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                        length = fileArrListFiles.length;
                        i4 = 0;
                        while (true) {
                            if (i4 < length) {
                                file2 = fileArrListFiles[i4];
                                if (file2.isDirectory()) {
                                    Object obj111114 = o5.f4487a;
                                    if (o5.j("1.21.4", file2.getName())) {
                                        r7Var = bc.f3303a;
                                    }
                                }
                                i4++;
                            } else {
                                arrayList = b6.f3283a;
                                size = arrayList.size();
                                do {
                                    if (i13 < size) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = arrayList.get(i13);
                                    i13++;
                                } while (((r7) obj2).b() != q7Var5);
                                r7Var = (r7) obj2;
                            }
                        }
                    }
                }
            }
        }
        if (r7Var != null && arrayList5.isEmpty()) {
            try {
                piVarC = r7Var.c(file);
            } catch (Exception e10) {
                y0 y0Var = y0.D;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Incomplete prepared server layout.";
                }
                arrayList5.add(new u0(y0Var, message, true));
                piVarC = null;
            }
            if (piVarC != null && ajVar != null && (!kotlin.jvm.internal.m.a(ajVar.f3250a, piVarC.f4621a) || !kotlin.jvm.internal.m.a(ajVar.f3252c, piVarC.f4622b))) {
                arrayList5.add(new u0(y0.E, "Pack variables disagree with the installed loader.", true));
            }
            listP = wf.t.f35060a;
            if (z8) {
                try {
                    listP = p(file, z2, aVar);
                } catch (ZipException e11) {
                    y0 y0Var2 = y0.I;
                    String message2 = e11.getMessage();
                    if (message2 == null) {
                        message2 = "A bundled JAR is corrupt.";
                    }
                    arrayList5.add(new u0(y0Var2, message2, true));
                }
            }
            List list2 = listP;
            if (piVarC == null && (str = piVarC.f4621a) != null) {
                str = str;
            } else if (ajVar != null) {
                String str4 = ajVar.f3250a;
                str = str4;
            } else {
                str = null;
            }
            if (piVarC == null && (str = piVarC.f4622b) != null) {
                str2 = str;
            } else if (ajVar != null) {
                String str5 = ajVar.f3252c;
                str2 = str5;
            } else {
                str2 = null;
            }
            if (piVarC != null) {
                str3 = piVarC.f4632m;
            } else {
                str3 = null;
            }
            return new c6(q7Var5, str, str2, str3, piVarC, list2, wf.m.G0(arrayList2), arrayList5);
        }
        if (arrayList5.isEmpty()) {
            q7 q7Var7 = q7.f4676e;
            arrayList5.add(new u0(q7Var5 == q7Var7 ? y0.D : y0.C, q7Var5 == q7Var7 ? "No understood server launch layout found. Host scripts will not be executed." : q7Var5 + " automatic installation is not implemented for this format.", true));
        }
        piVarC = null;
        if (piVarC != null) {
            arrayList5.add(new u0(y0.E, "Pack variables disagree with the installed loader.", true));
        }
        listP = wf.t.f35060a;
        if (z8) {
            listP = p(file, z2, aVar);
        }
        List list3 = listP;
        if (piVarC == null) {
            if (ajVar != null) {
                String str6 = ajVar.f3250a;
                str = str6;
            } else {
                str = null;
            }
        } else if (ajVar != null) {
            String str7 = ajVar.f3250a;
            str = str7;
        } else {
            str = null;
        }
        if (piVarC == null) {
            if (ajVar != null) {
                String str8 = ajVar.f3252c;
                str2 = str8;
            } else {
                str2 = null;
            }
        } else if (ajVar != null) {
            String str9 = ajVar.f3252c;
            str2 = str9;
        } else {
            str2 = null;
        }
        if (piVarC != null) {
            str3 = piVarC.f4632m;
        } else {
            str3 = null;
        }
        return new c6(q7Var5, str, str2, str3, piVarC, list3, wf.m.G0(arrayList2), arrayList5);
    }

    public static boolean m(int i4, byte[] bArr, int i10, int i11) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, i4, i10);
        long value = crc32.getValue();
        for (int i12 = 0; i12 < 4; i12++) {
            if (((byte) (value >>> (i12 * 8))) != bArr[i11 + i12]) {
                return false;
            }
        }
        return true;
    }

    public static c4.b n(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i4 = byteBufferDuplicate.getShort() & 65535;
        if (i4 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i10 = 0;
        while (true) {
            if (i10 >= i4) {
                j = -1;
                break;
            }
            int i11 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i11) {
                break;
            }
            i10++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j10 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i12 = 0; i12 < j10; i12++) {
                int i13 = byteBufferDuplicate.getInt();
                long j11 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i13 || 1701669481 == i13) {
                    byteBufferDuplicate.position((int) (j11 + j));
                    c4.b bVar = new c4.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f2966d = byteBufferDuplicate;
                    bVar.f2963a = iPosition;
                    int i14 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f2964b = i14;
                    bVar.f2965c = ((ByteBuffer) bVar.f2966d).getShort(i14);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final float o(long j, float f10, m2.b bVar) {
        float fC;
        long jB = m2.n.b(j);
        if (m2.o.a(jB, 4294967296L)) {
            if (bVar.getFontScale() <= 1.05d) {
                return bVar.k0(j);
            }
            fC = m2.n.c(j) / m2.n.c(bVar.H(f10));
        } else {
            if (!m2.o.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = m2.n.c(j);
        }
        return fC * f10;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x0188  */
    /* JADX WARN: Code duplicated, block: B:58:0x019a  */
    public static List p(File file, boolean z2, kg.a aVar) throws IOException {
        String strW;
        String message;
        String message2;
        String strT0;
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
        hg.j jVarF = hg.l.F(file);
        int i4 = 1;
        hg.h hVar = new hg.h(new hg.j(jVarF.f23449a, jVarF.f23450b, new bf.d0(i4, file, z2), null, Integer.MAX_VALUE));
        int i10 = 0;
        while (true) {
            boolean zHasNext = hVar.hasNext();
            int i11 = CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (!zHasNext) {
                return wf.m.I0(arrayList, CodedOutputStream.DEFAULT_BUFFER_SIZE);
            }
            File file2 = (File) hVar.next();
            aVar.invoke();
            int i12 = i10 + 1;
            wf.u uVar = wf.u.f35061a;
            if (i12 > 40000) {
                throw new sc("ARCHIVE_LIMIT", "Too many files for compatibility inspection.", uVar);
            }
            if (file2.isFile()) {
                strW = hg.l.w(hg.l.B(file2, file));
                yb ybVarQ = q(strW);
                if (ybVarQ != null && arrayList.size() < 4096) {
                    arrayList.add(new xb(strW, ybVarQ));
                }
                if (hg.l.v(file2).equalsIgnoreCase("jar")) {
                    try {
                        JarFile jarFile = new JarFile(file2);
                        try {
                            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                            while (enumerationEntries.hasMoreElements()) {
                                aVar.invoke();
                                int i13 = a0Var.f26120a + i4;
                                a0Var.f26120a = i13;
                                if (i13 > 1000000) {
                                    throw new sc("ARCHIVE_LIMIT", "Too many JAR entries for compatibility inspection.", uVar);
                                }
                                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                                String name = jarEntryNextElement.getName();
                                kotlin.jvm.internal.m.e(name, "getName(...)");
                                yb ybVarQ2 = q(name);
                                if (ybVarQ2 != null) {
                                    if (arrayList.size() < i11) {
                                        arrayList.add(new xb(strW + "!/" + jarEntryNextElement.getName(), ybVarQ2));
                                    }
                                    i11 = CodedOutputStream.DEFAULT_BUFFER_SIZE;
                                }
                                i4 = 1;
                                e = e;
                                message = e.getMessage();
                                if (message != null || (!sg.r.Y(message, "Duplicate entry name:", false) && !sg.k.e0(message, "duplicate entry", true))) {
                                    break;
                                }
                                try {
                                    sg.i iVar = v3.f5063a;
                                    i4 = 1;
                                    v3.a(file2, aVar, sg.r.Y(strW, "libraries/", false), new af.h0(i4, a0Var, arrayList, strW));
                                } catch (ZipException e10) {
                                    e = e10;
                                }
                            }
                            jarFile.close();
                            i4 = 1;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                v6.a.e(jarFile, th2);
                                throw th3;
                            }
                        }
                    } catch (ZipException e11) {
                        e = e11;
                        message = e.getMessage();
                        if (message != null) {
                            break;
                            break;
                        }
                        Pattern patternCompile = Pattern.compile("[\\p{Cntrl}]");
                        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                        String strReplaceAll = patternCompile.matcher(strW).replaceAll("?");
                        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
                        String strT1 = sg.k.T0(200, strReplaceAll);
                        message2 = e.getMessage();
                        if (message2 == null) {
                            message2 = "";
                        }
                        String absolutePath = file.getAbsolutePath();
                        kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
                        String strV = sg.r.V(message2, absolutePath, "<pack>");
                        String canonicalPath = file.getCanonicalPath();
                        kotlin.jvm.internal.m.e(canonicalPath, "getCanonicalPath(...)");
                        String strV2 = sg.r.V(strV, canonicalPath, "<pack>");
                        Pattern patternCompile2 = Pattern.compile("[\\p{Cntrl}]");
                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                        String strReplaceAll2 = patternCompile2.matcher(strV2).replaceAll(" ");
                        kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
                        strT0 = sg.k.T0(256, strReplaceAll2);
                        StringBuilder sbO = com.google.android.recaptcha.internal.a.o("A bundled JAR is corrupt: ", strT1, ". ZIP parser: ");
                        if (sg.k.s0(strT0)) {
                            strT0 = "archive rejected";
                        }
                        sbO.append(strT0);
                        ZipException zipException = new ZipException(sbO.toString());
                        zipException.initCause(e);
                        throw zipException;
                    }
                }
            }
            i10 = i12;
        }
        Pattern patternCompile3 = Pattern.compile("[\\p{Cntrl}]");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strW).replaceAll("?");
        kotlin.jvm.internal.m.e(strReplaceAll3, "replaceAll(...)");
        String strT2 = sg.k.T0(200, strReplaceAll3);
        message2 = e.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        String absolutePath2 = file.getAbsolutePath();
        kotlin.jvm.internal.m.e(absolutePath2, "getAbsolutePath(...)");
        String strV3 = sg.r.V(message2, absolutePath2, "<pack>");
        String canonicalPath2 = file.getCanonicalPath();
        kotlin.jvm.internal.m.e(canonicalPath2, "getCanonicalPath(...)");
        String strV4 = sg.r.V(strV3, canonicalPath2, "<pack>");
        Pattern patternCompile4 = Pattern.compile("[\\p{Cntrl}]");
        kotlin.jvm.internal.m.e(patternCompile4, "compile(...)");
        String strReplaceAll4 = patternCompile4.matcher(strV4).replaceAll(" ");
        kotlin.jvm.internal.m.e(strReplaceAll4, "replaceAll(...)");
        strT0 = sg.k.T0(256, strReplaceAll4);
        StringBuilder sbO2 = com.google.android.recaptcha.internal.a.o("A bundled JAR is corrupt: ", strT2, ". ZIP parser: ");
        if (sg.k.s0(strT0)) {
            strT0 = "archive rejected";
        }
        sbO2.append(strT0);
        ZipException zipException2 = new ZipException(sbO2.toString());
        zipException2.initCause(e);
        throw zipException2;
    }

    public static final yb q(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        if (sg.r.P(lowerCase, ".dll", false) || sg.r.P(lowerCase, ".exe", false)) {
            return yb.f5355c;
        }
        if (sg.r.P(lowerCase, ".dylib", false)) {
            return yb.f5356d;
        }
        if (sg.r.P(lowerCase, ".so", false) && (sg.k.e0(lowerCase, "x86", false) || sg.k.e0(lowerCase, "amd64", false))) {
            return yb.f5354b;
        }
        if (sg.r.P(lowerCase, ".so", false) && (sg.k.e0(lowerCase, "aarch64", false) || sg.k.e0(lowerCase, "arm64", false))) {
            return yb.f5353a;
        }
        if (sg.r.P(lowerCase, ".so", false)) {
            return yb.f5356d;
        }
        return null;
    }

    public static final void r(Spannable spannable, long j, int i4, int i10) {
        if (j != d1.u.f19349g) {
            spannable.setSpan(new ForegroundColorSpan(d1.h0.u(j)), i4, i10, 33);
        }
    }

    public static final void s(Spannable spannable, long j, m2.b bVar, int i4, int i10) {
        long jB = m2.n.b(j);
        if (m2.o.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(af.x2.q(bVar.k0(j)), false), i4, i10, 33);
        } else if (m2.o.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(m2.n.c(j)), i4, i10, 33);
        }
    }

    public static void t(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.e()) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(w8.z.m(status));
        }
    }

    public static final List u(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(arrayList)) : Collections.singletonList(wf.m.k0(arrayList));
        }
        return wf.t.f35060a;
    }

    public static final Map v(Map map) {
        int size = map.size();
        if (size == 0) {
            return wf.u.f35061a;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) wf.m.j0(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
