package cf;

import android.content.Context;
import androidx.compose.foundation.BorderModifierNodeElement;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Map f4460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f4464e;

    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, com.google.android.gms.internal.play_billing.p0 p0Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(p0Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(p0Var) != obj && atomicReferenceFieldUpdater.get(p0Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static final void a(Object obj, int i4, z.w wVar, t0.a aVar, l0.o oVar, int i10) throws Throwable {
        oVar.X(-2079116560);
        oVar.W(511388516);
        boolean zG = oVar.g(obj) | oVar.g(wVar);
        Object objM = oVar.M();
        Object obj2 = l0.k.f26310a;
        if (zG || objM == obj2) {
            objM = new z.v(obj, wVar);
            oVar.i0(objM);
        }
        oVar.s(false);
        z.v vVar = (z.v) objM;
        l0.x0 x0Var = vVar.f36870c;
        l0.a1 a1Var = vVar.f36872e;
        l0.a1 a1Var2 = vVar.f36873f;
        x0Var.i(i4);
        l0.g1 g1Var = q1.o0.f30202a;
        z.v vVar2 = (z.v) oVar.l(g1Var);
        v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
        try {
            v0.g gVarJ = gVarH.j();
            try {
                if (vVar2 != ((z.v) a1Var2.getValue())) {
                    a1Var2.setValue(vVar2);
                    if (vVar.f36871d.h() > 0) {
                        z.v vVar3 = (z.v) a1Var.getValue();
                        if (vVar3 != null) {
                            vVar3.b();
                        }
                        if (vVar2 != null) {
                            vVar2.a();
                        } else {
                            vVar2 = null;
                        }
                        a1Var.setValue(vVar2);
                    }
                }
                v0.g.p(gVarJ);
                gVarH.c();
                oVar.W(-913235405);
                boolean zG2 = oVar.g(vVar);
                Object objM2 = oVar.M();
                if (zG2 || objM2 == obj2) {
                    objM2 = new u.c(vVar, 16);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                l0.p.e(vVar, (kg.c) objM2, oVar);
                l0.p.a(g1Var.a(vVar), aVar, oVar, (i10 >> 6) & 112);
                l0.i1 i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new x.q(obj, i4, wVar, aVar, i10);
                }
            } catch (Throwable th2) {
                v0.g.p(gVarJ);
                throw th2;
            }
        } catch (Throwable th3) {
            gVarH.c();
            throw th3;
        }
    }

    public static mj b(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.2.17")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(130950L, "6bbf607ed56154ca78da7fe255dc2712af460f7a469ade2374dc9ad42977bf0ae8fc4e9d3a3236a4e64b760ab3e3b913068dd8c77c6da4c699550fa7060f20b5"));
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
        File file7 = new File(file2, "McHostSkeletalServerRendering.jar");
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
        InputStream resourceAsStream = nj.class.getResourceAsStream("/mchost-compat/skeletal-server-render-133.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new of(29), 30), "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe")) {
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
                    return new mj(arrayList.size());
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

    public static final x0.o d(x0.o oVar, float f10, long j, d1.m0 m0Var) {
        return oVar.j(new BorderModifierNodeElement(f10, new d1.o0(j), m0Var));
    }

    public static final void e(int i4, int i10) {
        if (i4 <= 0 || i10 <= 0) {
            throw new IllegalArgumentException((i4 != i10 ? com.google.android.recaptcha.internal.a.i(i4, i10, "Both size ", " and step ", " must be greater than zero.") : s.f0.n("size ", i4, " must be greater than zero.")).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0036 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Map f(Context context) {
        Object objI;
        Object objI2;
        BufferedReader bufferedReader;
        kotlin.jvm.internal.m.f(context, "context");
        Map map = f4460a;
        if (map == null) {
            try {
                objI = r(new String(x0.f5228a.b(context, "modpack-verdicts-v2.json"), sg.a.f32172a));
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            map = (Map) objI;
            if (map == null) {
                try {
                    InputStream inputStreamOpen = context.getAssets().open("cf-modpack-hints.json");
                    kotlin.jvm.internal.m.e(inputStreamOpen, "open(...)");
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, sg.a.f32172a), 8192);
                    try {
                        String strN = androidx.room.p0.n(bufferedReader);
                        bufferedReader.close();
                        objI2 = h(nh.m(strN));
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            v6.a.e(bufferedReader, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    objI2 = n5.i(th5);
                }
                map = (Map) (objI2 instanceof vf.h ? null : objI2);
                if (map == null) {
                    map = wf.u.f35061a;
                }
            } else {
                if (map.isEmpty()) {
                    map = null;
                }
                if (map == null) {
                    InputStream inputStreamOpen2 = context.getAssets().open("cf-modpack-hints.json");
                    kotlin.jvm.internal.m.e(inputStreamOpen2, "open(...)");
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen2, sg.a.f32172a), 8192);
                    String strN2 = androidx.room.p0.n(bufferedReader);
                    bufferedReader.close();
                    objI2 = h(nh.m(strN2));
                    map = (Map) (objI2 instanceof vf.h ? null : objI2);
                    if (map == null) {
                        map = wf.u.f35061a;
                    }
                }
            }
            f4460a = map;
        }
        return map;
    }

    public static final r2.k g(androidx.room.a1 a1Var, String str, kg.a aVar) {
        kotlin.jvm.internal.m.f(a1Var, "<this>");
        return nh.i(new ad.b(11, a1Var, str, aVar));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    public static LinkedHashMap h(Map map) {
        Integer numValueOf;
        y8 y8Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap(wf.a0.j0(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            v7 v7Var = (v7) entry.getValue();
            Integer num = v7Var.f5081f;
            Boolean bool = v7Var.f5080e;
            String str = null;
            if (num != null) {
                int iIntValue = num.intValue();
                if (!kotlin.jvm.internal.m.a(bool, Boolean.TRUE) || iIntValue <= 0) {
                    num = null;
                }
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    int[] iArr = o7.f4494a;
                    numValueOf = Integer.valueOf(o7.a((((long) iIntValue2) * 100) / ((long) 45)));
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                y8Var = numValueOf.intValue() <= 4 ? y8.f5338a : y8.f5339b;
            } else if (kotlin.jvm.internal.m.a(bool, Boolean.TRUE)) {
                y8Var = y8.f5341d;
            } else {
                Integer num2 = v7Var.f5083h;
                if ((num2 != null ? num2.intValue() : 0) > 0) {
                    y8Var = y8.f5340c;
                } else {
                    y8Var = y8.f5341d;
                }
            }
            y8 y8Var2 = y8Var;
            int iOrdinal = y8Var2.ordinal();
            if (iOrdinal == 1) {
                str = "BIG";
            } else if (iOrdinal == 2) {
                str = "MANUAL";
            }
            linkedHashMap.put(key, new x8(y8Var2, numValueOf, null, str, null, null, v7Var.f5076a, v7Var.f5077b, v7Var.f5079d, v7Var.f5083h, v7Var.f5084i, null));
        }
        return linkedHashMap;
    }

    public static final h1.f i() {
        h1.f fVar = f4461b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(16.0f, 1.0f);
        gVar.h(4.0f, 1.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVar.o(14.0f);
        gVar.g(2.0f);
        gVar.h(4.0f, 3.0f);
        gVar.g(12.0f);
        gVar.h(16.0f, 1.0f);
        gVar.c();
        gVar.j(19.0f, 5.0f);
        gVar.h(8.0f, 5.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
        gVar.o(14.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(11.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.h(21.0f, 7.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.c();
        gVar.j(19.0f, 21.0f);
        gVar.h(8.0f, 21.0f);
        gVar.h(8.0f, 7.0f);
        gVar.g(11.0f);
        gVar.o(14.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4461b = fVarB;
        return fVarB;
    }

    public static final h1.f j() {
        h1.f fVar = f4462c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Inventory2", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 2.0f);
        gVar.f(4.0f);
        gVar.d(3.0f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        gVar.o(3.01f);
        gVar.d(2.0f, 7.73f, 2.43f, 8.35f, 3.0f, 8.7f);
        gVar.n(20.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 1.1f, 2.0f, 2.0f, 2.0f);
        gVar.g(14.0f);
        gVar.e(0.9f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.n(8.7f);
        gVar.e(0.57f, -0.35f, 1.0f, -0.97f, 1.0f, -1.69f);
        gVar.n(4.0f);
        gVar.d(22.0f, 2.9f, 21.0f, 2.0f, 20.0f, 2.0f);
        gVar.c();
        gVar.j(15.0f, 14.0f);
        gVar.f(9.0f);
        gVar.o(-2.0f);
        gVar.g(6.0f);
        gVar.n(14.0f);
        gVar.c();
        gVar.j(20.0f, 7.0f);
        gVar.f(4.0f);
        gVar.n(4.0f);
        gVar.g(16.0f);
        gVar.n(7.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4462c = fVarB;
        return fVarB;
    }

    public static final h1.f k() {
        h1.f fVar = f4463d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Public", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
        gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
        gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
        gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
        gVarG.c();
        gVarG.j(11.0f, 19.93f);
        gVarG.e(-3.95f, -0.49f, -7.0f, -3.85f, -7.0f, -7.93f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.62f, 0.08f, -1.21f, 0.21f, -1.79f);
        gVarG.h(9.0f, 15.0f);
        gVarG.o(1.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVarG.o(1.93f);
        gVarG.c();
        gVarG.j(17.9f, 17.39f);
        gVarG.e(-0.26f, -0.81f, -1.0f, -1.39f, -1.9f, -1.39f);
        gVarG.g(-1.0f);
        gVarG.o(-3.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        gVarG.h(8.0f, 12.0f);
        gVarG.o(-2.0f);
        gVarG.g(2.0f);
        gVarG.e(0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, -0.45f, 1.0f, -1.0f);
        gVarG.h(11.0f, 7.0f);
        gVarG.g(2.0f);
        gVarG.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVarG.o(-0.41f);
        gVarG.e(2.93f, 1.19f, 5.0f, 4.06f, 5.0f, 7.41f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.08f, -0.8f, 3.97f, -2.1f, 5.39f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4463d = fVarB;
        return fVarB;
    }

    public static final int l(g5.a connection) {
        kotlin.jvm.internal.m.f(connection, "connection");
        g5.c cVarJ0 = connection.j0("SELECT changes()");
        try {
            cVarJ0.c0();
            int i4 = (int) cVarJ0.getLong(0);
            t5.e(cVarJ0, null);
            return i4;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public static final h1.f m() {
        h1.f fVar = f4464e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.VerifiedUser", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(12.0f, 1.0f);
        gVar.h(3.0f, 5.0f);
        gVar.o(6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        gVar.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        gVar.h(21.0f, 5.0f);
        gVar.i(-9.0f, -4.0f);
        gVar.c();
        gVar.j(10.0f, 17.0f);
        gVar.i(-4.0f, -4.0f);
        gVar.i(1.41f, -1.41f);
        gVar.h(10.0f, 14.17f);
        gVar.i(6.59f, -6.59f);
        gVar.h(18.0f, 9.0f);
        gVar.i(-8.0f, 8.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4464e = fVarB;
        return fVarB;
    }

    public static r2.k o(ag.h context, kg.e eVar) {
        ug.d0 d0Var = ug.d0.f33522a;
        kotlin.jvm.internal.m.f(context, "context");
        return nh.i(new ad.b(context, d0Var, eVar));
    }

    public static final float p(float f10, float f11, float f12) {
        return (f12 * f11) + ((1 - f12) * f10);
    }

    public static final int q(float f10, int i4, int i10) {
        return af.x2.p(((double) (i10 - i4)) * ((double) f10)) + i4;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0110  */
    public static LinkedHashMap r(String str) {
        Object objI;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Object next;
        Long l10;
        Object next2;
        Integer num;
        try {
            objI = new JSONObject(str);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        JSONObject jSONObject = (JSONObject) objI;
        if (jSONObject == null || jSONObject.optInt("schema") != 2 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("packs")) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        kotlin.jvm.internal.m.e(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next3 = itKeys.next();
            kotlin.jvm.internal.m.c(next3);
            Long lC0 = sg.r.c0(next3);
            if (lC0 != null) {
                if (lC0.longValue() <= 0) {
                    lC0 = null;
                }
                if (lC0 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next3)) != null) {
                    dg.b bVar = y8.f5343f;
                    bVar.getClass();
                    kotlin.jvm.internal.b bVar2 = new kotlin.jvm.internal.b(bVar, 3);
                    do {
                        if (!bVar2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = bVar2.next();
                    } while (!kotlin.jvm.internal.m.a(((y8) next).name(), jSONObjectOptJSONObject2.optString("v")));
                    y8 y8Var = (y8) next;
                    if (y8Var != null) {
                        Integer numS = s("need", jSONObjectOptJSONObject2);
                        Integer numS2 = s("gt", jSONObjectOptJSONObject2);
                        String strT = t("why", jSONObjectOptJSONObject2);
                        if (jSONObjectOptJSONObject2.has("f")) {
                            long jOptLong = jSONObjectOptJSONObject2.optLong("f", 0L);
                            Long lValueOf = Long.valueOf(jOptLong);
                            if (jOptLong > 0) {
                                l10 = lValueOf;
                            } else {
                                l10 = null;
                            }
                        } else {
                            l10 = null;
                        }
                        String strT2 = t("n", jSONObjectOptJSONObject2);
                        String strT3 = t("mc", jSONObjectOptJSONObject2);
                        dg.b bVar3 = q7.C;
                        bVar3.getClass();
                        kotlin.jvm.internal.b bVar4 = new kotlin.jvm.internal.b(bVar3, 3);
                        while (true) {
                            if (!bVar4.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = bVar4.next();
                            q7 q7Var = (q7) next2;
                            if (q7Var != q7.f4676e && kotlin.jvm.internal.m.a(q7Var.name(), jSONObjectOptJSONObject2.optString("l"))) {
                                break;
                            }
                        }
                        q7 q7Var2 = (q7) next2;
                        if (jSONObjectOptJSONObject2.has("m")) {
                            int iOptInt = jSONObjectOptJSONObject2.optInt("m", -1);
                            Integer numValueOf = Integer.valueOf(iOptInt);
                            if (iOptInt >= 0) {
                                num = numValueOf;
                            } else {
                                num = null;
                            }
                        } else {
                            num = null;
                        }
                        linkedHashMap.put(lC0, new x8(y8Var, numS, numS2, strT, l10, strT2, strT3, q7Var2, num, s("b", jSONObjectOptJSONObject2), t("bn", jSONObjectOptJSONObject2), s("k", jSONObjectOptJSONObject2)));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final Integer s(String str, JSONObject jSONObject) {
        if (!jSONObject.has(str)) {
            return null;
        }
        int iOptInt = jSONObject.optInt(str, 0);
        Integer numValueOf = Integer.valueOf(iOptInt);
        if (iOptInt > 0) {
            return numValueOf;
        }
        return null;
    }

    public static final String t(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
        String string = sg.k.V0(strOptString).toString();
        if (sg.k.s0(string)) {
            return null;
        }
        return string;
    }

    public static final long w(float f10, long j) {
        return pj.d(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c1.a.b(j) - f10), Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c1.a.c(j) - f10));
    }

    public abstract int c();

    public abstract boolean n();

    public abstract int u(byte[] bArr, int i4, int i10);

    public abstract long v();

    public abstract int x();

    public Task y(FirebaseAuth firebaseAuth, String str, RecaptchaAction recaptchaAction) {
        v7.n nVar;
        boolean z2;
        r8.i iVar = new r8.i();
        iVar.f31512a = this;
        synchronized (firebaseAuth) {
            nVar = firebaseAuth.j;
        }
        if (nVar != null) {
            synchronized (nVar.f34143a) {
                try {
                    com.google.android.gms.internal.p000firebaseauthapi.q0 q0Var = (com.google.android.gms.internal.p000firebaseauthapi.q0) nVar.f34145c;
                    z2 = q0Var != null && q0Var.a();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z2) {
                return nVar.u(str, Boolean.FALSE, recaptchaAction).continueWithTask(iVar).continueWithTask(new ic.v(str, nVar, recaptchaAction, iVar, 2));
            }
        }
        Task taskZ = z(null);
        af.y2 y2Var = new af.y2();
        y2Var.f943a = recaptchaAction;
        y2Var.f944b = firebaseAuth;
        y2Var.f945c = str;
        y2Var.f946d = iVar;
        return taskZ.continueWithTask(y2Var);
    }

    public abstract Task z(String str);
}
