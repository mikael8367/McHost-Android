package cf;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.c10;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String[] f4027e;

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i4 = m2.p.f28127c;
        return jFloatToRawIntBits;
    }

    public static final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ia.l lVar = (ia.l) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", lVar.f23712a);
            bundle.putLong("event_timestamp", lVar.f23713b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static i3 c(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.2.17")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(16462213L, "aa88befed67304efc24a536104f88feb9bae5cd278f400ca2588804d1d1c3e307059b4de85e5c7430e2ccda0116d79bae8770696d67cee4a59b0ed17a643796b"));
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
        File file7 = new File(file2, "McHostDh210ForgeHeadless.jar");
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
        InputStream resourceAsStream = j3.class.getResourceAsStream("/mchost-compat/dh-forge-headless-210.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new r(12), 30), "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a")) {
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
                    return new i3(arrayList.size());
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

    public static void d(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    public static void e(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static final boolean f(b1.o oVar, boolean z2, boolean z8) {
        int iOrdinal = oVar.A0().ordinal();
        b1.n nVar = b1.n.f1844c;
        if (iOrdinal == 0) {
            oVar.D0(nVar);
            if (z8) {
                e1.F(oVar);
            }
        } else if (iOrdinal == 1) {
            b1.o oVarY = l3.y(oVar);
            if (!(oVarY != null ? f(oVarY, z2, z8) : true)) {
                return false;
            }
            oVar.D0(nVar);
            if (z8) {
                e1.F(oVar);
                return true;
            }
        } else {
            if (iOrdinal == 2) {
                if (z2) {
                    oVar.D0(nVar);
                    if (z8) {
                        e1.F(oVar);
                    }
                }
                return z2;
            }
            if (iOrdinal != 3) {
                throw new bb.m(false);
            }
        }
        return true;
    }

    public static x8.d g(byte[] bArr, Parcelable.Creator creator) {
        w8.z.h(creator);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        x8.d dVar = (x8.d) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return dVar;
    }

    public static final dg.b h(Enum[] entries) {
        kotlin.jvm.internal.m.f(entries, "entries");
        return new dg.b(entries);
    }

    public static String i(long j) {
        if (j < 0) {
            j = 0;
        }
        long j10 = 60;
        long j11 = j / j10;
        long j12 = j11 / j10;
        long j13 = j11 % j10;
        if (j12 > 0 && j13 > 0) {
            return j12 + " h " + j13 + " min";
        }
        if (j12 > 0) {
            return j12 + " h";
        }
        return j13 + " min";
    }

    public static String j(long j) {
        if (j < 0) {
            j = 0;
        }
        long j10 = 3600;
        long j11 = j / j10;
        long j12 = 60;
        long j13 = (j % j10) / j12;
        long j14 = j % j12;
        if (j11 <= 0) {
            return j13 + ':' + sg.k.z0(2, String.valueOf(j14));
        }
        return j11 + ':' + sg.k.z0(2, String.valueOf(j13)) + ':' + sg.k.z0(2, String.valueOf(j14));
    }

    public static final f5.h k(View view) {
        kotlin.jvm.internal.m.f(view, "<this>");
        return (f5.h) rg.l.D(rg.l.H(rg.l.E(f5.i.f21605b, view), f5.i.f21606c));
    }

    public static final h1.f l() {
        h1.f fVar = f4023a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.CardGiftcard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 6.0f);
        gVar.g(-2.18f);
        gVar.e(0.11f, -0.31f, 0.18f, -0.65f, 0.18f, -1.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        gVar.e(-1.05f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.96f, 0.54f, -2.5f, 1.35f);
        gVar.i(-0.5f, 0.67f);
        gVar.i(-0.5f, -0.68f);
        gVar.d(10.96f, 2.54f, 10.05f, 2.0f, 9.0f, 2.0f);
        gVar.d(7.34f, 2.0f, 6.0f, 3.34f, 6.0f, 5.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.35f, 0.07f, 0.69f, 0.18f, 1.0f);
        gVar.h(4.0f, 6.0f);
        gVar.e(-1.11f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.89f, -1.99f, 2.0f);
        gVar.h(2.0f, 19.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
        gVar.g(16.0f);
        gVar.e(1.11f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.89f, 2.0f, -2.0f);
        gVar.h(22.0f, 8.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
        gVar.c();
        gVar.j(15.0f, 4.0f);
        gVar.e(0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 0.45f, 1.0f, 1.0f);
        gVar.l(-0.45f, 1.0f, -1.0f, 1.0f);
        gVar.l(-1.0f, -0.45f, -1.0f, -1.0f);
        gVar.l(0.45f, -1.0f, 1.0f, -1.0f);
        gVar.c();
        gVar.j(9.0f, 4.0f);
        gVar.e(0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 0.45f, 1.0f, 1.0f);
        gVar.l(-0.45f, 1.0f, -1.0f, 1.0f);
        gVar.l(-1.0f, -0.45f, -1.0f, -1.0f);
        gVar.l(0.45f, -1.0f, 1.0f, -1.0f);
        gVar.c();
        gVar.j(20.0f, 19.0f);
        gVar.h(4.0f, 19.0f);
        gVar.o(-2.0f);
        gVar.g(16.0f);
        gVar.o(2.0f);
        gVar.c();
        gVar.j(20.0f, 14.0f);
        gVar.h(4.0f, 14.0f);
        gVar.h(4.0f, 8.0f);
        gVar.g(5.08f);
        gVar.h(7.0f, 10.83f);
        gVar.h(8.62f, 12.0f);
        gVar.h(11.0f, 8.76f);
        gVar.i(1.0f, -1.36f);
        gVar.i(1.0f, 1.36f);
        gVar.h(15.38f, 12.0f);
        gVar.h(17.0f, 10.83f);
        gVar.h(14.92f, 8.0f);
        gVar.h(20.0f, 8.0f);
        gVar.o(6.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4023a = fVarB;
        return fVarB;
    }

    public static final h1.f m() {
        h1.f fVar = f4024b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.FolderOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 6.0f);
        gVar.g(-8.0f);
        gVar.i(-2.0f, -2.0f);
        gVar.h(4.0f, 4.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
        gVar.h(2.0f, 18.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(16.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.h(22.0f, 8.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.c();
        gVar.j(20.0f, 18.0f);
        gVar.h(4.0f, 18.0f);
        gVar.h(4.0f, 8.0f);
        gVar.g(16.0f);
        gVar.o(10.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4024b = fVarB;
        return fVarB;
    }

    public static Object n(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a3.c.a(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final void o(b1.o oVar) {
        s1.f.y(oVar, new a2.a(oVar, 4));
        int iOrdinal = oVar.A0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            oVar.D0(b1.n.f1842a);
        }
    }

    public static final List p(File file) {
        return th.F(Boolean.valueOf(file.exists()), Long.valueOf(file.length()), Long.valueOf(file.lastModified()));
    }

    public static final int q(b1.o oVar) {
        int iOrdinal = oVar.A0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b1.o oVarY = l3.y(oVar);
                if (oVarY == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                int iQ = q(oVarY);
                if (iQ == 1) {
                    iQ = 0;
                }
                if (iQ != 0) {
                    return iQ;
                }
                if (!oVar.J) {
                    oVar.J = true;
                    try {
                        oVar.z0().f1838k.getClass();
                        b1.k kVar = b1.k.f1839b;
                        return 1;
                    } finally {
                        oVar.J = false;
                    }
                }
            } else {
                if (iOrdinal == 2) {
                    return 2;
                }
                if (iOrdinal != 3) {
                    throw new bb.m(false);
                }
            }
        }
        return 1;
    }

    public static final void r(b1.o oVar) {
        if (oVar.K) {
            return;
        }
        oVar.K = true;
        try {
            oVar.z0().j.getClass();
            b1.k kVar = b1.k.f1839b;
        } finally {
            oVar.K = false;
        }
    }

    public static final int s(b1.o oVar) {
        x0.n nVar;
        c10 c10Var;
        int iOrdinal = oVar.A0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b1.o oVarY = l3.y(oVar);
                if (oVarY != null) {
                    return q(oVarY);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new bb.m(false);
                }
                x0.n nVar2 = oVar.f35301a;
                if (!nVar2.I) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                x0.n nVar3 = nVar2.f35305e;
                androidx.compose.ui.node.a aVarA = s1.f.A(oVar);
                loop0: while (true) {
                    nVar = null;
                    if (aVarA == null) {
                        break;
                    }
                    if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                        while (nVar3 != null) {
                            if ((nVar3.f35303c & 1024) != 0) {
                                x0.n nVarF = nVar3;
                                n0.f fVar = null;
                                while (nVarF != null) {
                                    if (nVarF instanceof b1.o) {
                                        nVar = nVarF;
                                        break loop0;
                                    }
                                    if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                        int i4 = 0;
                                        for (x0.n nVar4 = ((s1.n) nVarF).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                            if ((nVar4.f35303c & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    nVarF = nVar4;
                                                } else {
                                                    if (fVar == null) {
                                                        fVar = new n0.f(new x0.n[16]);
                                                    }
                                                    if (nVarF != null) {
                                                        fVar.b(nVarF);
                                                        nVarF = null;
                                                    }
                                                    fVar.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    nVarF = s1.f.f(fVar);
                                }
                            }
                            nVar3 = nVar3.f35305e;
                        }
                    }
                    aVarA = aVarA.r();
                    nVar3 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (s1.i1) c10Var.f6749e;
                }
                b1.o oVar2 = (b1.o) nVar;
                if (oVar2 != null) {
                    int iOrdinal2 = oVar2.A0().ordinal();
                    if (iOrdinal2 == 0) {
                        r(oVar2);
                        return 1;
                    }
                    if (iOrdinal2 == 1) {
                        return s(oVar2);
                    }
                    if (iOrdinal2 == 2) {
                        return 2;
                    }
                    if (iOrdinal2 != 3) {
                        throw new bb.m(false);
                    }
                    int iS = s(oVar2);
                    int i10 = iS != 1 ? iS : 0;
                    if (i10 != 0) {
                        return i10;
                    }
                    r(oVar2);
                    return 1;
                }
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    public static final boolean t(b1.o oVar) {
        x0.n nVar;
        androidx.compose.ui.node.a aVar;
        s1.b1 b1Var;
        c10 c10Var;
        int iOrdinal = oVar.A0().ordinal();
        boolean zV = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b1.o oVarY = l3.y(oVar);
                if (oVarY != null ? f(oVarY, false, true) : true) {
                    o(oVar);
                } else {
                    zV = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new bb.m(false);
                }
                x0.n nVar2 = oVar.f35301a;
                if (!nVar2.I) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                x0.n nVar3 = nVar2.f35305e;
                androidx.compose.ui.node.a aVarA = s1.f.A(oVar);
                loop0: while (true) {
                    nVar = null;
                    if (aVarA == null) {
                        break;
                    }
                    if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                        while (nVar3 != null) {
                            if ((nVar3.f35303c & 1024) != 0) {
                                x0.n nVarF = nVar3;
                                n0.f fVar = null;
                                while (nVarF != null) {
                                    if (nVarF instanceof b1.o) {
                                        nVar = nVarF;
                                        break loop0;
                                    }
                                    if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                        int i4 = 0;
                                        for (x0.n nVar4 = ((s1.n) nVarF).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                            if ((nVar4.f35303c & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    nVarF = nVar4;
                                                } else {
                                                    if (fVar == null) {
                                                        fVar = new n0.f(new x0.n[16]);
                                                    }
                                                    if (nVarF != null) {
                                                        fVar.b(nVarF);
                                                        nVarF = null;
                                                    }
                                                    fVar.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    nVarF = s1.f.f(fVar);
                                }
                            }
                            nVar3 = nVar3.f35305e;
                        }
                    }
                    aVarA = aVarA.r();
                    nVar3 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (s1.i1) c10Var.f6749e;
                }
                b1.o oVar2 = (b1.o) nVar;
                if (oVar2 != null) {
                    b1.n nVarA0 = oVar2.A0();
                    zV = v(oVar2, oVar);
                    if (zV && nVarA0 != oVar2.A0()) {
                        e1.F(oVar2);
                    }
                } else {
                    s1.w0 w0Var = oVar.D;
                    if (w0Var == null || (aVar = w0Var.E) == null || (b1Var = aVar.E) == null) {
                        throw new IllegalStateException("Owner not initialized.");
                    }
                    if (b1Var.requestFocus()) {
                        o(oVar);
                    } else {
                        zV = false;
                    }
                }
            }
        }
        if (zV) {
            e1.F(oVar);
        }
        return zV;
    }

    public static final boolean u(b1.o oVar) {
        b1.p pVarO = g1.o(oVar);
        try {
            if (pVarO.f1846a) {
                b1.p.a(pVarO);
            }
            boolean zT = true;
            pVarO.f1846a = true;
            int iD = t.f.d(s(oVar));
            if (iD == 0) {
                zT = t(oVar);
            } else if (iD == 1) {
                zT = false;
            } else if (iD != 2) {
                if (iD != 3) {
                    throw new bb.m(false);
                }
                zT = false;
            }
            b1.p.b(pVarO);
            return zT;
        } catch (Throwable th2) {
            b1.p.b(pVarO);
            throw th2;
        }
    }

    public static final boolean v(b1.o oVar, b1.o oVar2) {
        x0.n nVar;
        x0.n nVarF;
        androidx.compose.ui.node.a aVar;
        s1.b1 b1Var;
        c10 c10Var;
        c10 c10Var2;
        x0.n nVar2 = oVar2.f35301a;
        if (!nVar2.I) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        x0.n nVar3 = nVar2.f35305e;
        androidx.compose.ui.node.a aVarA = s1.f.A(oVar2);
        loop0: while (true) {
            nVar = null;
            if (aVarA == null) {
                nVarF = null;
                break;
            }
            if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                while (nVar3 != null) {
                    if ((nVar3.f35303c & 1024) != 0) {
                        nVarF = nVar3;
                        n0.f fVar = null;
                        while (nVarF != null) {
                            if (nVarF instanceof b1.o) {
                                break loop0;
                            }
                            if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                int i4 = 0;
                                for (x0.n nVar4 = ((s1.n) nVarF).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                    if ((nVar4.f35303c & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nVarF = nVar4;
                                        } else {
                                            if (fVar == null) {
                                                fVar = new n0.f(new x0.n[16]);
                                            }
                                            if (nVarF != null) {
                                                fVar.b(nVarF);
                                                nVarF = null;
                                            }
                                            fVar.b(nVar4);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nVarF = s1.f.f(fVar);
                        }
                    }
                    nVar3 = nVar3.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar3 = (aVarA == null || (c10Var2 = aVarA.S) == null) ? null : (s1.i1) c10Var2.f6749e;
        }
        if (!kotlin.jvm.internal.m.a(nVarF, oVar)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int iOrdinal = oVar.A0().ordinal();
        b1.n nVar5 = b1.n.f1843b;
        if (iOrdinal == 0) {
            o(oVar2);
            oVar.D0(nVar5);
            return true;
        }
        if (iOrdinal == 1) {
            if (l3.y(oVar) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            b1.o oVarY = l3.y(oVar);
            if (oVarY != null ? f(oVarY, false, true) : true) {
                o(oVar2);
                return true;
            }
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new bb.m(false);
            }
            x0.n nVar6 = oVar.f35301a;
            if (!nVar6.I) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            x0.n nVar7 = nVar6.f35305e;
            androidx.compose.ui.node.a aVarA2 = s1.f.A(oVar);
            loop4: while (aVarA2 != null) {
                if ((((x0.n) aVarA2.S.f6750f).f35304d & 1024) != 0) {
                    while (nVar7 != null) {
                        if ((nVar7.f35303c & 1024) != 0) {
                            x0.n nVarF2 = nVar7;
                            n0.f fVar2 = null;
                            while (nVarF2 != null) {
                                if (nVarF2 instanceof b1.o) {
                                    nVar = nVarF2;
                                    break loop4;
                                }
                                if ((nVarF2.f35303c & 1024) != 0 && (nVarF2 instanceof s1.n)) {
                                    int i10 = 0;
                                    for (x0.n nVar8 = ((s1.n) nVarF2).K; nVar8 != null; nVar8 = nVar8.f35306f) {
                                        if ((nVar8.f35303c & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                nVarF2 = nVar8;
                                            } else {
                                                if (fVar2 == null) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (nVarF2 != null) {
                                                    fVar2.b(nVarF2);
                                                    nVarF2 = null;
                                                }
                                                fVar2.b(nVar8);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                nVarF2 = s1.f.f(fVar2);
                            }
                        }
                        nVar7 = nVar7.f35305e;
                    }
                }
                aVarA2 = aVarA2.r();
                nVar7 = (aVarA2 == null || (c10Var = aVarA2.S) == null) ? null : (s1.i1) c10Var.f6749e;
            }
            b1.o oVar3 = (b1.o) nVar;
            if (oVar3 == null) {
                s1.w0 w0Var = oVar.D;
                if (w0Var == null || (aVar = w0Var.E) == null || (b1Var = aVar.E) == null) {
                    throw new IllegalStateException("Owner not initialized.");
                }
                if (b1Var.requestFocus()) {
                    oVar.D0(b1.n.f1842a);
                    return v(oVar, oVar2);
                }
            }
            if (oVar3 != null && v(oVar3, oVar)) {
                boolean zV = v(oVar, oVar2);
                if (oVar.A0() != nVar5) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (zV) {
                    e1.F(oVar3);
                }
                return zV;
            }
        }
        return false;
    }

    public static final void w(View view, f5.h hVar) {
        kotlin.jvm.internal.m.f(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, hVar);
    }
}
