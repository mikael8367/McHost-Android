package cf;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.c10;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f3558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f3559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f3560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f3561d;

    public static IBinder A(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iE);
        return strongBinder;
    }

    public static int B(Parcel parcel, int i4) {
        N(parcel, i4, 4);
        return parcel.readInt();
    }

    public static long C(Parcel parcel, int i4) {
        N(parcel, i4, 8);
        return parcel.readLong();
    }

    public static Long D(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        if (iE == 0) {
            return null;
        }
        O(parcel, iE, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int E(Parcel parcel, int i4) {
        return (i4 & (-65536)) != -65536 ? (char) (i4 >> 16) : parcel.readInt();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void F(b1.o oVar) {
        c10 c10Var;
        x0.n nVar = oVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.node.a aVarA = s1.f.A(oVar);
        x0.n nVar2 = nVar;
        while (aVarA != null) {
            if ((((x0.n) aVarA.S.f6750f).f35304d & 5120) != 0) {
                while (nVar2 != null) {
                    int i4 = nVar2.f35303c;
                    if ((i4 & 5120) != 0) {
                        if (nVar2 != nVar && (i4 & 1024) != 0) {
                            return;
                        }
                        if ((i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                            ?? F = nVar2;
                            ?? fVar = 0;
                            while (F != 0) {
                                if (F instanceof b1.c) {
                                    b1.c cVar = (b1.c) F;
                                    cVar.y(u(cVar));
                                } else if ((F.f35303c & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 && (F instanceof s1.n)) {
                                    x0.n nVar3 = ((s1.n) F).K;
                                    int i10 = 0;
                                    F = F;
                                    fVar = fVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f35303c & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                                            i10++;
                                            fVar = fVar;
                                            if (i10 == 1) {
                                                F = nVar3;
                                            } else {
                                                if (fVar == 0) {
                                                    fVar = new n0.f(new x0.n[16]);
                                                }
                                                if (F != 0) {
                                                    fVar.b(F);
                                                    F = 0;
                                                }
                                                fVar.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f35306f;
                                        F = F;
                                        fVar = fVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                F = s1.f.f(fVar);
                            }
                        }
                    }
                    nVar2 = nVar2.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (s1.i1) c10Var.f6749e;
        }
    }

    public static int G(float f10) {
        return (int) (f10 + (f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -0.5f : 0.5f));
    }

    public static void H(Parcel parcel, int i4) {
        parcel.setDataPosition(parcel.dataPosition() + E(parcel, i4));
    }

    public static String I(Exception exc) {
        String str;
        Object objI;
        Object objI2;
        bf.b1 b1Var = exc instanceof bf.b1 ? (bf.b1) exc : null;
        if (b1Var == null || (str = b1Var.f2347a) == null) {
            qf.b6 b6Var = exc instanceof qf.b6 ? (qf.b6) exc : null;
            str = b6Var != null ? b6Var.f30550a : null;
        }
        int iOrdinal = (kotlin.jvm.internal.m.a(str, "SERVER_TIME_REQUIRED") ? df.p3.f20114a : df.p3.f20115b).ordinal();
        if (iOrdinal == 0) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.sv_no_time);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                String str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 != null) {
                    return str2;
                }
            }
            return "You have no time left for playing over the internet. Open the app, or play at home over Wi-Fi.";
        }
        if (iOrdinal != 1) {
            throw new bb.m(false);
        }
        Context context2 = qf.c.f30553c;
        if (context2 != null) {
            try {
                objI2 = context2.getString(R.string.sv_start_failed);
            } catch (Throwable th3) {
                objI2 = n5.i(th3);
            }
            String str3 = (String) (objI2 instanceof vf.h ? null : objI2);
            if (str3 != null) {
                return str3;
            }
        }
        return "The server could not start. The reason is in the Console.";
    }

    public static int J(int[] iArr) {
        int i4 = 0;
        for (int i10 : iArr) {
            i4 += i10;
        }
        return i4;
    }

    public static final long K(long j) {
        return kb.a2.a((int) (j >> 32), (int) (j & 4294967295L));
    }

    public static int L(Parcel parcel) {
        int i4 = parcel.readInt();
        int iE = E(parcel, i4);
        char c10 = (char) i4;
        int iDataPosition = parcel.dataPosition();
        if (c10 != 20293) {
            throw new x8.c("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i4))), parcel);
        }
        int i10 = iE + iDataPosition;
        if (i10 >= iDataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        throw new x8.c(x8.b.b(new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i10).length()), "Size read is invalid start=", iDataPosition, " end=", i10), parcel);
    }

    public static int M(int i4) {
        int[] iArr = {1, 2, 3};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr[i10];
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            if (i12 == i4) {
                return i11;
            }
        }
        return 1;
    }

    public static void N(Parcel parcel, int i4, int i10) {
        int iE = E(parcel, i4);
        if (iE == i10) {
            return;
        }
        String hexString = Integer.toHexString(iE);
        int length = String.valueOf(i10).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iE).length() + 4 + 1);
        a4.a.t(sb2, "Expected size ", i10, " got ", iE);
        throw new x8.c(a4.a.j(sb2, " (0x", hexString, ")"), parcel);
    }

    public static void O(Parcel parcel, int i4, int i10) {
        if (i4 == i10) {
            return;
        }
        String hexString = Integer.toHexString(i4);
        int length = String.valueOf(i10).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i4).length() + 4 + 1);
        a4.a.t(sb2, "Expected size ", i10, " got ", i4);
        throw new x8.c(a4.a.j(sb2, " (0x", hexString, ")"), parcel);
    }

    public static final long a(int i4, int i10) {
        return (((long) i10) & 4294967295L) | (((long) i4) << 32);
    }

    public static final long b(int i4, int i10) {
        if (i4 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i4 + ", end: " + i10 + ']').toString());
        }
        if (i10 >= 0) {
            long j = (((long) i10) & 4294967295L) | (((long) i4) << 32);
            int i11 = a2.a0.f51c;
            return j;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i4 + ", end: " + i10 + ']').toString());
    }

    public static d1 c(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4673b || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("47.4.0")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(12197L, "6ad33212fe242e189984b1a80899894ddaf24a2ae779e74a034f31c999842b35f482d53a4b3c5b398e1dac034d39131812f3db02fb88e930c4a0ac7d70a916c9"));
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
        File file7 = new File(file2, "McHostSkeletonServerConfigPath.jar");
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
        InputStream resourceAsStream = e1.class.getResourceAsStream("/mchost-compat/skeleton-server-config-path-101.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new r(6), 30), "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a")) {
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
                    return new d1(arrayList.size());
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

    public static List d(File file, String mc2, q7 q7Var, String str, int i4) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (!mc2.equals("1.20.1") || q7Var != q7.f4673b || !str.equals("47.4.16") || i4 != 17) {
            return wf.t.f35060a;
        }
        return f0.f(file, th.E(new yf("reviewed-client-event-subscriber-side-100", 9460L, "916442ff3bcfaa3a5fed6a639b34a139500f95095783ba2bdae69683877bcc38", th.E(new xf("com/corrinedev/tacticalmovement/Events.class", "dbfe41ba005143357de693fe2f53cbe081945e55261cdacfdd6062e5000468f5", "dd6bc1c1e508f60cfb7cdf895d39b4be2182d4d21bbc38753331529146a169a1", 5445, new androidx.room.h(1, ag.f3244a, ag.class, "patch", "patch([B)[B", 0, 10))), null, 240)));
    }

    public static Bundle e(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iE);
        return bundle;
    }

    public static byte[] f(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iE);
        return bArrCreateByteArray;
    }

    public static byte[][] g(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int i10 = parcel.readInt();
        byte[][] bArr = new byte[i10][];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iE);
        return bArr;
    }

    public static final androidx.lifecycle.c1 h(androidx.lifecycle.h1 h1Var, l0.o oVar) throws Throwable {
        androidx.lifecycle.c1 c1VarCreateInternal;
        oVar.W(1770922558);
        if (h1Var instanceof androidx.lifecycle.j) {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            androidx.lifecycle.c1 delegateFactory = ((androidx.lifecycle.j) h1Var).getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.m.f(context, "context");
            kotlin.jvm.internal.m.f(delegateFactory, "delegateFactory");
            while (context instanceof ContextWrapper) {
                if (context instanceof d.o) {
                    c1VarCreateInternal = HiltViewModelFactory.createInternal((d.o) context, delegateFactory);
                    kotlin.jvm.internal.m.e(c1VarCreateInternal, "createInternal(\n        … */ delegateFactory\n    )");
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                    kotlin.jvm.internal.m.e(context, "ctx.baseContext");
                }
            }
            throw new IllegalStateException("Expected an activity context for creating a HiltViewModelFactory but instead found: " + context);
        }
        c1VarCreateInternal = null;
        oVar.s(false);
        return c1VarCreateInternal;
    }

    public static int[] i(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iE);
        return iArrCreateIntArray;
    }

    public static ArrayList j(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = parcel.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iE);
        return arrayList;
    }

    public static Parcelable k(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iE);
        return parcelable;
    }

    public static String l(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iE);
        return string;
    }

    public static String[] m(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iE);
        return strArrCreateStringArray;
    }

    public static ArrayList n(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iE);
        return arrayListCreateStringArrayList;
    }

    public static Object[] o(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iE);
        return objArrCreateTypedArray;
    }

    public static ArrayList p(Parcel parcel, int i4, Parcelable.Creator creator) {
        int iE = E(parcel, i4);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iE);
        return arrayListCreateTypedArrayList;
    }

    public static float q(float f10, float f11, float f12, float f13) {
        double d10 = f10 - f12;
        double d11 = f11 - f13;
        return (float) Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static float r(int i4, int i10, int i11, int i12) {
        double d10 = i4 - i11;
        double d11 = i10 - i12;
        return (float) Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static Bitmap s(String str) throws id.q {
        try {
            od.b bVarK = new oc.b(14).k(str, id.a.H);
            int i4 = bVarK.f28606a;
            int i10 = bVarK.f28607b;
            int[] iArr = new int[i4 * i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * i4;
                for (int i13 = 0; i13 < i4; i13++) {
                    iArr[i12 + i13] = bVarK.c(i13, i11) ? -16777216 : -1;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i4, i10, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i4, 0, 0, i4, i10);
            return bitmapCreateBitmap;
        } catch (id.q e10) {
            throw e10;
        } catch (Exception e11) {
            throw new id.q(e11);
        }
    }

    public static void t(Parcel parcel, int i4) {
        if (parcel.dataPosition() != i4) {
            throw new x8.c(s.f0.m(i4, "Overread allowed size end=", new StringBuilder(String.valueOf(i4).length() + 26)), parcel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final b1.n u(b1.c cVar) {
        x0.n nVar = (x0.n) cVar;
        x0.n nVarF = nVar.f35301a;
        n0.f fVar = null;
        while (true) {
            int i4 = 0;
            if (nVarF == null) {
                x0.n nVar2 = nVar.f35301a;
                if (!nVar2.I) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                n0.f fVar2 = new n0.f(new x0.n[16]);
                x0.n nVar3 = nVar2.f35306f;
                if (nVar3 == null) {
                    s1.f.b(fVar2, nVar2);
                } else {
                    fVar2.b(nVar3);
                }
                while (fVar2.k()) {
                    x0.n nVarF2 = (x0.n) fVar2.m(fVar2.f28283c - 1);
                    if ((nVarF2.f35304d & 1024) == 0) {
                        s1.f.b(fVar2, nVarF2);
                    } else {
                        while (nVarF2 != null) {
                            if ((nVarF2.f35303c & 1024) != 0) {
                                n0.f fVar3 = null;
                                while (nVarF2 != null) {
                                    if (nVarF2 instanceof b1.o) {
                                        b1.n nVarA0 = ((b1.o) nVarF2).A0();
                                        int iOrdinal = nVarA0.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return nVarA0;
                                        }
                                    } else if ((nVarF2.f35303c & 1024) != 0 && (nVarF2 instanceof s1.n)) {
                                        int i10 = 0;
                                        for (x0.n nVar4 = ((s1.n) nVarF2).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                            if ((nVar4.f35303c & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    nVarF2 = nVar4;
                                                } else {
                                                    if (fVar3 == null) {
                                                        fVar3 = new n0.f(new x0.n[16]);
                                                    }
                                                    if (nVarF2 != null) {
                                                        fVar3.b(nVarF2);
                                                        nVarF2 = null;
                                                    }
                                                    fVar3.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    nVarF2 = s1.f.f(fVar3);
                                }
                                break;
                            }
                            nVarF2 = nVarF2.f35306f;
                        }
                    }
                }
                return b1.n.f1844c;
            }
            if (nVarF instanceof b1.o) {
                b1.n nVarA1 = ((b1.o) nVarF).A0();
                int iOrdinal2 = nVarA1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return nVarA1;
                }
            } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                for (x0.n nVar5 = ((s1.n) nVarF).K; nVar5 != null; nVar5 = nVar5.f35306f) {
                    if ((nVar5.f35303c & 1024) != 0) {
                        i4++;
                        if (i4 == 1) {
                            nVarF = nVar5;
                        } else {
                            if (fVar == null) {
                                fVar = new n0.f(new x0.n[16]);
                            }
                            if (nVarF != null) {
                                fVar.b(nVarF);
                                nVarF = null;
                            }
                            fVar.b(nVar5);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            nVarF = s1.f.f(fVar);
        }
    }

    public static final h1.f v() {
        h1.f fVar = f3561d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(12.0f, 1.0f));
        arrayList.add(new h1.n(3.0f, 5.0f));
        arrayList.add(new h1.a0(6.0f));
        arrayList.add(new h1.t(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f));
        arrayList.add(new h1.t(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f));
        arrayList.add(new h1.b0(5.0f));
        arrayList.add(new h1.v(-9.0f, -4.0f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f3561d = fVarF;
        return fVarF;
    }

    public static String w(String minecraft) throws sc {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        Pattern patternCompile = Pattern.compile("[0-9]+(?:\\.[0-9]+){1,2}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(minecraft).matches()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List listG0 = sg.k.G0(minecraft, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            Integer numA0 = sg.r.a0((String) it.next());
            if (numA0 == null) {
                throw new sc("INVALID_MANIFEST", "Invalid Minecraft version", wf.u.f35061a);
            }
            arrayList.add(numA0);
        }
        if (((Number) arrayList.get(0)).intValue() <= 26) {
            return (((Number) arrayList.get(0)).intValue() != 26 || ((Number) arrayList.get(1)).intValue() < 1) ? minecraft : "0.0.0";
        }
        return "0.0.0";
    }

    public static final void x(b1.c cVar) {
        we.d dVar = ((b1.f) ((t1.s) s1.f.C(cVar)).getFocusOwner()).f1819b;
        dVar.s((LinkedHashSet) dVar.f34992d, cVar);
    }

    public static boolean y(Parcel parcel, int i4) {
        N(parcel, i4, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean z(Parcel parcel, int i4) {
        int iE = E(parcel, i4);
        if (iE == 0) {
            return null;
        }
        O(parcel, iE, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }
}
