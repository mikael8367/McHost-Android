package cf;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f3739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f3740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f3741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f3742d;

    public static void A(Parcel parcel, int i4, List list) {
        if (list == null) {
            return;
        }
        int iK = K(parcel, i4);
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            parcel.writeInt(((Integer) list.get(i10)).intValue());
        }
        L(parcel, iK);
    }

    public static void B(Parcel parcel, int i4, Long l10) {
        if (l10 == null) {
            return;
        }
        J(parcel, i4, 8);
        parcel.writeLong(l10.longValue());
    }

    public static void C(Parcel parcel, int i4, Parcelable parcelable, int i10) {
        if (parcelable == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcelable.writeToParcel(parcel, i10);
        L(parcel, iK);
    }

    public static void D(Parcel parcel, int i4, String str) {
        if (str == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeString(str);
        L(parcel, iK);
    }

    public static void E(Parcel parcel, int i4, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeStringArray(strArr);
        L(parcel, iK);
    }

    public static void F(Parcel parcel, int i4, List list) {
        if (list == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeStringList(list);
        L(parcel, iK);
    }

    public static void G(Parcel parcel, int i4, Parcelable[] parcelableArr, int i10) {
        if (parcelableArr == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i10);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        L(parcel, iK);
    }

    public static void H(Parcel parcel, int i4, List list) {
        if (list == null) {
            return;
        }
        int iK = K(parcel, i4);
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            Parcelable parcelable = (Parcelable) list.get(i10);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        L(parcel, iK);
    }

    public static int I(int i4) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i10 = 0; i10 < 6; i10++) {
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

    public static void J(Parcel parcel, int i4, int i10) {
        parcel.writeInt(i4 | (i10 << 16));
    }

    public static int K(Parcel parcel, int i4) {
        parcel.writeInt(i4 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void L(Parcel parcel, int i4) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i4 - 4);
        parcel.writeInt(iDataPosition - i4);
        parcel.setDataPosition(iDataPosition);
    }

    public static f1 a(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4674c || !minecraft.equals("1.21") || i4 != 21 || !str.equals("0.16.4")) {
            return null;
        }
        Map mapK0 = wf.a0.k0(new vf.g(627640L, "6c9e7091b7b596b43f3e61e23a7074067864ed310ade9fbba829ad1db6ae8f7fb895df04b4fd69ce1354bb8949fab44c214486e05b54a4956a3c2cb277e9c0cf"));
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
        File file7 = new File(file2, "McHostCore38WatcherShutdown.jar");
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
        InputStream resourceAsStream = g1.class.getResourceAsStream("/mchost-compat/core38-watcher-shutdown.jar");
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
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new r(7), 30), "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c")) {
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
                    return new f1(arrayList.size());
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

    public static List b(File file, String minecraft, q7 q7Var, String str, int i4) {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (!minecraft.equals("1.20.1") || q7Var != q7.f4674c || !str.equals("0.16.14") || i4 != 17) {
            return wf.t.f35060a;
        }
        return f0.f(file, th.E(new yf("reviewed-spb-120-client-tick-method-role", 115866331L, "21fa5810f1e60817112ae75bddc9774e7e08b5815d779118847895811af303b6", th.E(new xf("com/sp/mixin/rain/LightningSkyLightingUpLightningEntity.class", "c79e0598faaaa741a14e59ba2b9657fd442b63557d267676048b154e897be106", "0b171f02c8b22e175877a70d356116e22a8cf74bd6b2330a6c82769c99a9d0fe", 2623, new androidx.room.h(1, bg.f3314a, bg.class, "patch", "patch([B)[B", 0, 11))), null, 240)));
    }

    public static final boolean c(String str, String bedrockHost) {
        kotlin.jvm.internal.m.f(bedrockHost, "bedrockHost");
        String strS = s(str);
        return strS != null && strS.equalsIgnoreCase(sg.k.V0(bedrockHost).toString());
    }

    public static Set d(byte[] bArr) {
        Object objI;
        try {
            int length = bArr.length;
            if (10 > length || length >= 1048577) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            if (dataInputStream.readInt() != -889275714) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            dataInputStream.readUnsignedShort();
            int unsignedShort = dataInputStream.readUnsignedShort();
            if (45 > unsignedShort || unsignedShort >= 70) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int unsignedShort2 = dataInputStream.readUnsignedShort();
            if (unsignedShort2 <= 1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            int i4 = 1;
            while (i4 < unsignedShort2) {
                switch (dataInputStream.readUnsignedByte()) {
                    case 1:
                        linkedHashMap.put(Integer.valueOf(i4), dataInputStream.readUTF());
                        break;
                    case 2:
                    case 13:
                    case 14:
                    default:
                        throw new IllegalStateException("Unknown class constant tag");
                    case 3:
                    case 4:
                        dataInputStream.readInt();
                        break;
                    case 5:
                    case 6:
                        dataInputStream.readLong();
                        i4++;
                        if (i4 >= unsignedShort2) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        break;
                        break;
                    case 7:
                        arrayList.add(Integer.valueOf(dataInputStream.readUnsignedShort()));
                        break;
                    case 8:
                    case 16:
                    case 19:
                    case 20:
                        dataInputStream.readUnsignedShort();
                        break;
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 17:
                    case 18:
                        dataInputStream.readUnsignedShort();
                        dataInputStream.readUnsignedShort();
                        break;
                    case 15:
                        dataInputStream.readUnsignedByte();
                        dataInputStream.readUnsignedShort();
                        break;
                }
                i4++;
            }
            ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                String str = (String) linkedHashMap.get(Integer.valueOf(((Number) obj).intValue()));
                if (str == null) {
                    throw new IllegalStateException("Invalid class name index");
                }
                arrayList2.add(str);
            }
            objI = wf.m.S0(arrayList2);
            if (objI instanceof vf.h) {
                objI = null;
            }
            return (Set) objI;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static String e(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new df.n1(14), 30);
    }

    public static File f(File file, String str) {
        File file2 = new File(file.getCanonicalFile(), "plugins/voicechat/".concat(str));
        File file3 = new File(file, "plugins/voicechat/".concat(str));
        if (kotlin.jvm.internal.m.a(file3.getCanonicalFile(), file2)) {
            return file3;
        }
        throw new IllegalArgumentException("Unsafe voice configuration path");
    }

    public static final h1.f g() {
        h1.f fVar = f3739a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.BugReport", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 8.0f);
        gVar.g(-2.81f);
        gVar.e(-0.45f, -0.78f, -1.07f, -1.45f, -1.82f, -1.96f);
        gVar.h(17.0f, 4.41f);
        gVar.h(15.59f, 3.0f);
        gVar.i(-2.17f, 2.17f);
        gVar.d(12.96f, 5.06f, 12.49f, 5.0f, 12.0f, 5.0f);
        gVar.e(-0.49f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.96f, 0.06f, -1.41f, 0.17f);
        gVar.h(8.41f, 3.0f);
        gVar.h(7.0f, 4.41f);
        gVar.i(1.62f, 1.63f);
        gVar.d(7.88f, 6.55f, 7.26f, 7.22f, 6.81f, 8.0f);
        gVar.h(4.0f, 8.0f);
        gVar.o(2.0f);
        gVar.g(2.09f);
        gVar.e(-0.05f, 0.33f, -0.09f, 0.66f, -0.09f, 1.0f);
        gVar.o(1.0f);
        gVar.h(4.0f, 12.0f);
        gVar.o(2.0f);
        gVar.g(2.0f);
        gVar.o(1.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.34f, 0.04f, 0.67f, 0.09f, 1.0f);
        gVar.h(4.0f, 16.0f);
        gVar.o(2.0f);
        gVar.g(2.81f);
        gVar.e(1.04f, 1.79f, 2.97f, 3.0f, 5.19f, 3.0f);
        gVar.l(4.15f, -1.21f, 5.19f, -3.0f);
        gVar.h(20.0f, 18.0f);
        gVar.o(-2.0f);
        gVar.g(-2.09f);
        gVar.e(0.05f, -0.33f, 0.09f, -0.66f, 0.09f, -1.0f);
        gVar.o(-1.0f);
        gVar.g(2.0f);
        gVar.o(-2.0f);
        gVar.g(-2.0f);
        gVar.o(-1.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.34f, -0.04f, -0.67f, -0.09f, -1.0f);
        gVar.h(20.0f, 10.0f);
        gVar.h(20.0f, 8.0f);
        gVar.c();
        gVar.j(14.0f, 16.0f);
        gVar.g(-4.0f);
        gVar.o(-2.0f);
        gVar.g(4.0f);
        gVar.o(2.0f);
        gVar.c();
        gVar.j(14.0f, 12.0f);
        gVar.g(-4.0f);
        gVar.o(-2.0f);
        gVar.g(4.0f);
        gVar.o(2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3739a = fVarB;
        return fVarB;
    }

    public static final h1.f h() {
        h1.f fVar = f3740b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(10.0f, 4.0f);
        gVar.f(4.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
        gVar.h(2.0f, 18.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        gVar.g(16.0f);
        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
        gVar.n(8.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        gVar.g(-8.0f);
        gVar.i(-2.0f, -2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3740b = fVarB;
        return fVarB;
    }

    public static final long i(double d10) {
        return m((float) d10, 4294967296L);
    }

    public static final long j(int i4) {
        return m(i4, 4294967296L);
    }

    public static i5.c k(q5.j refHolder, SQLiteDatabase sQLiteDatabase) {
        kotlin.jvm.internal.m.f(refHolder, "refHolder");
        i5.c cVar = (i5.c) refHolder.f30337b;
        if (cVar != null && cVar.f23636a.equals(sQLiteDatabase)) {
            return cVar;
        }
        i5.c cVar2 = new i5.c(sQLiteDatabase);
        refHolder.f30337b = cVar2;
        return cVar2;
    }

    public static final boolean l(long j) {
        m2.o[] oVarArr = m2.n.f28122b;
        return (j & 1095216660480L) == 0;
    }

    public static final long m(float f10, long j) {
        long jFloatToIntBits = j | (((long) Float.floatToIntBits(f10)) & 4294967295L);
        m2.o[] oVarArr = m2.n.f28122b;
        return jFloatToIntBits;
    }

    public static void n(File root, df.a1 a1Var) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        q(root);
        File fileF = f(root, "voicechat-server.properties");
        if (fileF.exists() && (!fileF.isFile() || fileF.length() > 65536)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        boolean zExists = fileF.exists();
        byte[] bArrY = zExists ? hg.l.y(fileF) : new byte[0];
        df.m4 m4Var = df.m4.f20048a;
        Charset charset = sg.a.f32174c;
        String str = new String(bArrY, charset);
        if (!kotlin.jvm.internal.m.a(a1Var.f19735a, "simple-voice-chat")) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        byte[] bytes = (wf.m.s0(m4Var.c(str), "\n", null, null, null, 62) + '\n' + wf.m.s0(wf.z.p0(new vf.g("port", String.valueOf(a1Var.f19736b)), new vf.g("bind_address", "127.0.0.1"), new vf.g("voice_host", a1Var.f19740f + ':' + a1Var.f19737c)).entrySet(), "\n", null, null, new df.n1(13), 30) + '\n').getBytes(charset);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        Properties properties = new Properties();
        properties.setProperty("schema", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        properties.setProperty("existed", String.valueOf(zExists));
        properties.setProperty("original", Base64.getEncoder().encodeToString(bArrY));
        properties.setProperty("appliedHash", e(bytes));
        Properties properties2 = new Properties();
        properties2.load(new ByteArrayInputStream(bytes));
        for (String str2 : df.m4.f20049b) {
            properties.setProperty(l.c.h("owned.", str2), properties2.getProperty(str2));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        properties.store(byteArrayOutputStream, "McHost owned voice relay override; contains private server settings");
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        df.m4 m4Var2 = df.m4.f20048a;
        File fileF2 = f(root, ".mchost-voice-relay.properties");
        kotlin.jvm.internal.m.c(byteArray);
        df.m4.d(fileF2, byteArray);
        df.m4.d(fileF, bytes);
    }

    public static final b1.p o(b1.o oVar) {
        return ((b1.f) ((t1.s) s1.f.C(oVar)).getFocusOwner()).f1820c;
    }

    public static final a2.b0 p(a2.b0 b0Var, m2.l lVar) {
        int i4;
        int i10;
        a2.v vVar = b0Var.f61a;
        int i11 = a2.w.f145e;
        l2.o cVar = vVar.f126a;
        long j = vVar.f133h;
        l2.m mVar = l2.m.f26521a;
        if (cVar.equals(mVar)) {
            long j10 = a2.w.f144d;
            cVar = j10 != d1.u.f19349g ? new l2.c(j10) : mVar;
        }
        l2.o oVar = cVar;
        long j11 = vVar.f127b;
        if (l(j11)) {
            j11 = a2.w.f141a;
        }
        f2.s sVar = vVar.f128c;
        if (sVar == null) {
            sVar = f2.s.f21564e;
        }
        f2.s sVar2 = sVar;
        f2.o oVar2 = vVar.f129d;
        f2.o oVar3 = new f2.o(oVar2 != null ? oVar2.f21558a : 0);
        f2.p pVar = vVar.f130e;
        if (pVar != null) {
            i4 = pVar.f21559a;
            i10 = 1;
        } else {
            i4 = 1;
            i10 = 1;
        }
        f2.p pVar2 = new f2.p(i4);
        f2.i iVar = vVar.f131f;
        if (iVar == null) {
            iVar = f2.i.f21541a;
        }
        String str = vVar.f132g;
        if (str == null) {
            str = "";
        }
        if (l(j)) {
            j = a2.w.f142b;
        }
        long j12 = j;
        l2.a aVar = vVar.f134i;
        l2.a aVar2 = new l2.a(aVar != null ? aVar.f26499a : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        l2.p pVar3 = vVar.j;
        if (pVar3 == null) {
            pVar3 = l2.p.f26524c;
        }
        l2.p pVar4 = pVar3;
        h2.b bVarN = vVar.f135k;
        if (bVarN == null) {
            bVarN = h2.c.f23076a.n();
        }
        h2.b bVar = bVarN;
        long j13 = vVar.f136l;
        if (j13 == d1.u.f19349g) {
            j13 = a2.w.f143c;
        }
        long j14 = j13;
        l2.j jVar = vVar.f137m;
        if (jVar == null) {
            jVar = l2.j.f26516b;
        }
        l2.j jVar2 = jVar;
        d1.l0 l0Var = vVar.f138n;
        if (l0Var == null) {
            l0Var = d1.l0.f19329d;
        }
        d1.l0 l0Var2 = l0Var;
        a2.t tVar = vVar.f139o;
        f1.e eVar = vVar.f140p;
        if (eVar == null) {
            eVar = f1.g.f21512a;
        }
        f1.e eVar2 = eVar;
        int i12 = i10;
        a2.v vVar2 = new a2.v(oVar, j11, sVar2, oVar3, pVar2, iVar, str, j12, aVar2, pVar4, bVar, j14, jVar2, l0Var2, tVar, eVar2);
        a2.q qVar = b0Var.f62b;
        int i13 = a2.r.f120b;
        int i14 = qVar.f110a;
        long j15 = qVar.f112c;
        int i15 = 5;
        if (i14 == Integer.MIN_VALUE) {
            i14 = 5;
        }
        int i16 = qVar.f111b;
        if (i16 == 3) {
            int iOrdinal = lVar.ordinal();
            if (iOrdinal == 0) {
                i15 = 4;
            } else if (iOrdinal != i12) {
                throw new bb.m(false);
            }
        } else if (i16 == Integer.MIN_VALUE) {
            int iOrdinal2 = lVar.ordinal();
            if (iOrdinal2 == 0) {
                i15 = i12;
            } else {
                if (iOrdinal2 != i12) {
                    throw new bb.m(false);
                }
                i15 = 2;
            }
        } else {
            i15 = i16;
        }
        if (l(j15)) {
            j15 = a2.r.f119a;
        }
        l2.q qVar2 = qVar.f113d;
        if (qVar2 == null) {
            qVar2 = l2.q.f26527c;
        }
        a2.s sVar3 = qVar.f114e;
        l2.g gVar = qVar.f115f;
        int i17 = qVar.f116g;
        if (i17 == 0) {
            i17 = l2.e.f26504b;
        }
        int i18 = i17;
        int i19 = qVar.f117h;
        int i20 = i19 == Integer.MIN_VALUE ? i12 : i19;
        l2.r rVar = qVar.f118i;
        if (rVar == null) {
            rVar = l2.r.f26530c;
        }
        return new a2.b0(vVar2, new a2.q(i14, i15, j15, qVar2, sVar3, gVar, i18, i20, rVar), b0Var.f63c);
    }

    public static void q(File root) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        File fileF = f(root, ".mchost-voice-relay.properties");
        if (fileF.exists()) {
            if (!fileF.isFile() || fileF.length() > 131072) {
                throw new IllegalArgumentException("Invalid voice recovery record");
            }
            Properties properties = new Properties();
            FileInputStream fileInputStream = new FileInputStream(fileF);
            try {
                properties.load(fileInputStream);
                fileInputStream.close();
                if (!kotlin.jvm.internal.m.a(properties.getProperty("schema"), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION) || !wf.l.W(new String[]{AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE, "false"}).contains(properties.getProperty("existed"))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                byte[] bArrDecode = Base64.getDecoder().decode(properties.getProperty("original"));
                if (bArrDecode.length > 65536) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String property = properties.getProperty("appliedHash");
                if (property == null || !x8.b.f("[a-f0-9]{64}", "compile(...)", property)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File fileF2 = f(root, "voicechat-server.properties");
                if (fileF2.exists() && (!fileF2.isFile() || fileF2.length() > 65536)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                boolean z2 = false;
                byte[] bArrY = fileF2.exists() ? hg.l.y(fileF2) : new byte[0];
                String property2 = properties.getProperty("restoredHash");
                if (property2 != null) {
                    if (!x8.b.f("[a-f0-9]{64}", "compile(...)", property2)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (kotlin.jvm.internal.m.a(e(bArrY), property2)) {
                        if (!fileF.delete()) {
                            throw new IllegalStateException("Cannot remove voice recovery record");
                        }
                        return;
                    }
                }
                boolean zA = kotlin.jvm.internal.m.a(properties.getProperty("existed"), AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                if (Arrays.equals(bArrY, bArrDecode) && fileF2.exists() == zA) {
                    z2 = true;
                }
                if (!z2 && !kotlin.jvm.internal.m.a(e(bArrY), property)) {
                    List listC = df.m4.f20048a.c(new String(bArrY, sg.a.f32174c));
                    Properties properties2 = new Properties();
                    properties2.load(new ByteArrayInputStream(bArrY));
                    Set<String> set = df.m4.f20049b;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        for (String str : set) {
                            if (properties.getProperty("owned." + str) != null) {
                                if (kotlin.jvm.internal.m.a(properties2.getProperty(str), properties.getProperty("owned." + str))) {
                                }
                            }
                            throw new IllegalArgumentException("Voice network settings changed outside McHost. Review them before changing the relay.");
                        }
                    }
                    Charset charset = sg.a.f32174c;
                    byte[] bytes = wf.m.s0(wf.m.A0(rg.l.K(rg.l.C(sg.k.w0(new String(bArrDecode, charset)), new df.y1(1, df.m4.f20048a, df.m4.class, "isOwnedLine", "isOwnedLine$app_release(Ljava/lang/String;)Z", 0, 7))), listC), "\n", null, null, null, 62).getBytes(charset);
                    kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                    properties.setProperty("restoredHash", e(bytes));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    properties.store(byteArrayOutputStream, "McHost voice settings restoration");
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    kotlin.jvm.internal.m.c(byteArray);
                    df.m4.d(fileF, byteArray);
                    df.m4.d(fileF2, bytes);
                } else if (!z2) {
                    if (zA) {
                        df.m4 m4Var = df.m4.f20048a;
                        df.m4.d(fileF2, bArrDecode);
                    } else if (fileF2.exists() && !fileF2.delete()) {
                        throw new IllegalStateException("Cannot restore voice settings");
                    }
                }
                if (!fileF.delete()) {
                    throw new IllegalStateException("Cannot remove voice recovery record");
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
    }

    /* JADX WARN: Code duplicated, block: B:232:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:234:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:237:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:316:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x013f  */
    public static h4 r(File root, z3 z3Var) throws Throwable {
        Object objI;
        Throwable thB;
        Throwable th2;
        Throwable th3;
        int i4;
        Object next;
        Object objI2;
        boolean z2;
        kotlin.jvm.internal.m.f(root, "root");
        File file = new File(root, "mods");
        if (!file.isDirectory()) {
            return new h4(0, 0L, null, "NO_MODS");
        }
        if (Files.isSymbolicLink(file.toPath()) || !kotlin.jvm.internal.m.a(file.getCanonicalFile().getParentFile(), root.getCanonicalFile())) {
            return new h4(0, 0L, null, "UNSAFE_PATH");
        }
        File[] fileArrListFiles = file.listFiles();
        boolean z8 = false;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (a4.a.w(file2, file2, "jar")) {
                arrayList.add(file2);
            }
        }
        List listH0 = wf.m.H0(arrayList, new b(8));
        if (listH0.size() > 512) {
            return new h4(0, 0L, null, "MOD_LIMIT");
        }
        Iterator it = listH0.iterator();
        do {
            int i10 = 65536;
            if (!it.hasNext()) {
                Iterator it2 = listH0.iterator();
                boolean z10 = false;
                int i11 = 0;
                long j = 0;
                while (it2.hasNext()) {
                    File file3 = (File) it2.next();
                    z3Var.invoke();
                    if (!file3.isFile() || Files.isSymbolicLink(file3.toPath()) || !kotlin.jvm.internal.m.a(file3.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                        return new h4(i11, j, null, "UNSAFE_PATH");
                    }
                    try {
                        ZipFile zipFile = new ZipFile(file3);
                        try {
                            try {
                                if (zipFile.size() <= i10) {
                                    HashSet hashSet = new HashSet();
                                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                                    kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
                                    Iterator it3 = ((rg.a) rg.l.B(new h1.g0(enumerationEntries))).iterator();
                                    long j10 = j;
                                    while (true) {
                                        try {
                                            if (it3.hasNext()) {
                                                ZipEntry zipEntry = (ZipEntry) it3.next();
                                                if (hashSet.add(zipEntry.getName())) {
                                                    String name = zipEntry.getName();
                                                    kotlin.jvm.internal.m.e(name, "getName(...)");
                                                    if (!sg.r.P(name, ".class", z8) || zipEntry.isDirectory()) {
                                                        file = file;
                                                        it2 = it2;
                                                        z8 = z8;
                                                        hashSet = hashSet;
                                                    } else {
                                                        z3Var.invoke();
                                                        i11++;
                                                        if (i11 <= 50000) {
                                                            try {
                                                                if (j10 + zipEntry.getSize() <= 268435456) {
                                                                    long size = zipEntry.getSize();
                                                                    if (10 > size || size >= 1048577) {
                                                                        z8 = z8;
                                                                        i11 = i11;
                                                                        hashSet = hashSet;
                                                                        file = file;
                                                                        it2 = it2;
                                                                    } else {
                                                                        InputStream inputStream = zipFile.getInputStream(zipEntry);
                                                                        try {
                                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                            try {
                                                                                byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                                                                HashSet hashSet2 = hashSet;
                                                                                while (true) {
                                                                                    int i12 = inputStream.read(bArr);
                                                                                    if (i12 >= 0) {
                                                                                        try {
                                                                                            file = file;
                                                                                            it2 = it2;
                                                                                            if (byteArrayOutputStream.size() + i12 > 1048576) {
                                                                                                throw new IllegalArgumentException("Failed requirement.");
                                                                                            }
                                                                                            try {
                                                                                                byteArrayOutputStream.write(bArr, 0, i12);
                                                                                                file = file;
                                                                                                it2 = it2;
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                            }
                                                                                            th = th4;
                                                                                        } catch (Throwable th5) {
                                                                                            th = th5;
                                                                                            file = file;
                                                                                            it2 = it2;
                                                                                        }
                                                                                        th3 = th;
                                                                                        i11 = i11;
                                                                                        z8 = false;
                                                                                        try {
                                                                                            throw th3;
                                                                                        } catch (Throwable th6) {
                                                                                            v6.a.e(inputStream, th3);
                                                                                            throw th6;
                                                                                        }
                                                                                    }
                                                                                    file = file;
                                                                                    it2 = it2;
                                                                                    try {
                                                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                                                        try {
                                                                                            inputStream.close();
                                                                                            long length = j10 + ((long) byteArray.length);
                                                                                            try {
                                                                                                if (byteArray.length == zipEntry.getSize()) {
                                                                                                    CRC32 crc32 = new CRC32();
                                                                                                    crc32.update(byteArray);
                                                                                                    if (crc32.getValue() == zipEntry.getCrc()) {
                                                                                                        Set setD = d(byteArray);
                                                                                                        if (setD == null) {
                                                                                                            hashSet = hashSet2;
                                                                                                            j10 = length;
                                                                                                            file = file;
                                                                                                            it2 = it2;
                                                                                                            z8 = false;
                                                                                                        } else {
                                                                                                            Iterator it4 = setD.iterator();
                                                                                                            do {
                                                                                                                if (!it4.hasNext()) {
                                                                                                                    z8 = false;
                                                                                                                    next = null;
                                                                                                                    break;
                                                                                                                }
                                                                                                                try {
                                                                                                                    next = it4.next();
                                                                                                                    z8 = false;
                                                                                                                    try {
                                                                                                                    } catch (Throwable th7) {
                                                                                                                        th = th7;
                                                                                                                    }
                                                                                                                } catch (Throwable th8) {
                                                                                                                    th = th8;
                                                                                                                    z8 = false;
                                                                                                                }
                                                                                                            } while (!sg.r.Y((String) next, "org/apache/commons/compress/", false));
                                                                                                            try {
                                                                                                                String str = (String) next;
                                                                                                                if (str != null) {
                                                                                                                    try {
                                                                                                                        h4 h4Var = new h4(i11, length, str, "CLASS_REFERENCE");
                                                                                                                        try {
                                                                                                                            zipFile.close();
                                                                                                                            return h4Var;
                                                                                                                        } catch (Throwable th9) {
                                                                                                                            th = th9;
                                                                                                                            i11 = i11;
                                                                                                                            j = length;
                                                                                                                        }
                                                                                                                    } catch (Throwable th10) {
                                                                                                                        th = th10;
                                                                                                                        i4 = i11;
                                                                                                                        th2 = th;
                                                                                                                        i11 = i4;
                                                                                                                        j = length;
                                                                                                                        throw th2;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    z8 = z8;
                                                                                                                    hashSet = hashSet2;
                                                                                                                    j10 = length;
                                                                                                                }
                                                                                                            } catch (Throwable th11) {
                                                                                                                th = th11;
                                                                                                                th2 = th;
                                                                                                                j = length;
                                                                                                                throw th2;
                                                                                                            }
                                                                                                        }
                                                                                                        z8 = false;
                                                                                                        th2 = th;
                                                                                                        j = length;
                                                                                                        throw th2;
                                                                                                    }
                                                                                                    th2 = th;
                                                                                                    i11 = i4;
                                                                                                    j = length;
                                                                                                    throw th2;
                                                                                                }
                                                                                                i4 = i11;
                                                                                                z8 = false;
                                                                                                try {
                                                                                                    throw new IllegalArgumentException("Failed requirement.");
                                                                                                } catch (Throwable th12) {
                                                                                                    th = th12;
                                                                                                }
                                                                                            } catch (Throwable th13) {
                                                                                                th = th13;
                                                                                            }
                                                                                        } catch (Throwable th14) {
                                                                                            th = th14;
                                                                                            z8 = false;
                                                                                            th2 = th;
                                                                                            j = j10;
                                                                                        }
                                                                                    } catch (Throwable th15) {
                                                                                        th = th15;
                                                                                        z8 = false;
                                                                                        th3 = th;
                                                                                        throw th3;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th16) {
                                                                                th = th16;
                                                                                file = file;
                                                                                it2 = it2;
                                                                            }
                                                                        } catch (Throwable th17) {
                                                                            th = th17;
                                                                            file = file;
                                                                            it2 = it2;
                                                                            z8 = z8;
                                                                        }
                                                                    }
                                                                    z10 = true;
                                                                }
                                                            } catch (Throwable th18) {
                                                                th = th18;
                                                                z8 = z8;
                                                            }
                                                            th2 = th;
                                                            i11 = i11;
                                                            j = j10;
                                                            throw th2;
                                                        }
                                                        file = file;
                                                        it2 = it2;
                                                        i11 = i11;
                                                        z8 = z8;
                                                        try {
                                                            h4 h4Var2 = new h4(i11, j10, null, "SCAN_LIMIT");
                                                            try {
                                                                zipFile.close();
                                                                return h4Var2;
                                                            } catch (Throwable th19) {
                                                                th = th19;
                                                                i11 = i11;
                                                            }
                                                        } catch (Throwable th20) {
                                                            th2 = th20;
                                                            i11 = i11;
                                                        }
                                                    }
                                                    file = file;
                                                    it2 = it2;
                                                } else {
                                                    file = file;
                                                    it2 = it2;
                                                    z8 = z8;
                                                    try {
                                                        throw new IllegalArgumentException("Failed requirement.");
                                                    } catch (Throwable th21) {
                                                        th = th21;
                                                    }
                                                }
                                                th2 = th;
                                                j = j10;
                                                throw th2;
                                            }
                                            file = file;
                                            it2 = it2;
                                            z8 = z8;
                                            try {
                                                zipFile.close();
                                                objI = vf.r.f34459a;
                                                j = j10;
                                            } catch (Throwable th22) {
                                                th = th22;
                                                j = j10;
                                                objI = n5.i(th);
                                            }
                                            if (objI instanceof vf.h) {
                                                thB = vf.i.b(objI);
                                                kotlin.jvm.internal.m.c(thB);
                                                if (!(thB instanceof CancellationException)) {
                                                    throw thB;
                                                }
                                                z10 = true;
                                            }
                                            i10 = 65536;
                                            j = j10;
                                            if (objI instanceof vf.h) {
                                                thB = vf.i.b(objI);
                                                kotlin.jvm.internal.m.c(thB);
                                                if (!(thB instanceof CancellationException)) {
                                                    throw thB;
                                                }
                                                z10 = true;
                                            }
                                            i10 = 65536;
                                        } catch (Throwable th23) {
                                            th = th23;
                                        }
                                        objI = n5.i(th);
                                    }
                                } else {
                                    try {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    } catch (Throwable th24) {
                                        th = th24;
                                    }
                                }
                            } catch (Throwable th25) {
                                th = th25;
                            }
                            throw th2;
                        } catch (Throwable th26) {
                            try {
                                v6.a.e(zipFile, th2);
                                throw th26;
                            } catch (Throwable th27) {
                                th = th27;
                            }
                        }
                        th2 = th;
                    } catch (Throwable th28) {
                        th = th28;
                        file = file;
                        it2 = it2;
                        z8 = z8;
                    }
                }
                return new h4(i11, j, null, z10 ? "UNVERIFIED" : "NO_REFERENCE");
            }
            File file4 = (File) it.next();
            z3Var.invoke();
            if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                return new h4(0, 0L, null, "UNSAFE_PATH");
            }
            try {
                ZipFile zipFile2 = new ZipFile(file4);
                try {
                    if (zipFile2.size() > 65536) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    Enumeration<? extends ZipEntry> enumerationEntries2 = zipFile2.entries();
                    kotlin.jvm.internal.m.e(enumerationEntries2, "entries(...)");
                    Iterator it5 = ((rg.a) rg.l.B(new h1.g0(enumerationEntries2))).iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z2 = false;
                            break;
                        }
                        ZipEntry zipEntry2 = (ZipEntry) it5.next();
                        String name2 = zipEntry2.getName();
                        kotlin.jvm.internal.m.e(name2, "getName(...)");
                        if (sg.r.Y(name2, "org/apache/commons/compress/", false)) {
                            String name3 = zipEntry2.getName();
                            kotlin.jvm.internal.m.e(name3, "getName(...)");
                            if (sg.r.P(name3, ".class", false) && !zipEntry2.isDirectory()) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    zipFile2.close();
                    objI2 = Boolean.valueOf(z2);
                    if (objI2 instanceof vf.h) {
                        return new h4(0, 0L, null, "PROVIDER_INVENTORY_UNVERIFIED");
                    }
                    n5.y(objI2);
                } catch (Throwable th29) {
                    try {
                        throw th29;
                    } catch (Throwable th30) {
                        v6.a.e(zipFile2, th29);
                        throw th30;
                    }
                }
            } catch (Throwable th31) {
                objI2 = n5.i(th31);
            }
            objI2 = n5.i(th31);
            if (objI2 instanceof vf.h) {
                return new h4(0, 0L, null, "PROVIDER_INVENTORY_UNVERIFIED");
            }
            n5.y(objI2);
        } while (!((Boolean) objI2).booleanValue());
        return new h4(0, 0L, null, "MOD_PROVIDES_LIBRARY");
    }

    public static final String s(String str) {
        String string;
        Character chValueOf = null;
        if (str != null && (string = sg.k.V0(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                int i4 = 0;
                if (!sg.r.Y(string, "LINK:", false)) {
                    if (sg.r.Y(string, "[", false)) {
                        int iP0 = sg.k.p0(string, ']', 0, 6);
                        if (iP0 > 0) {
                            int i10 = iP0 + 1;
                            if (i10 >= 0 && i10 < string.length()) {
                                chValueOf = Character.valueOf(string.charAt(i10));
                            }
                            if (chValueOf != null && chValueOf.charValue() == ':') {
                                String strG0 = sg.k.g0(iP0 + 2, string);
                                while (i4 < strG0.length()) {
                                    if (Character.isDigit(strG0.charAt(i4))) {
                                        i4++;
                                    }
                                }
                                String strSubstring = string.substring(1, iP0);
                                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                                return strSubstring;
                            }
                        }
                    } else {
                        int iU0 = sg.k.u0(string, ':', 0, 6);
                        if (iU0 > 0 && sg.k.p0(string, ':', 0, 6) == iU0) {
                            String strSubstring2 = string.substring(0, iU0);
                            kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
                            String strSubstring3 = string.substring(iU0 + 1);
                            kotlin.jvm.internal.m.e(strSubstring3, "substring(...)");
                            if (!sg.k.s0(strSubstring2) && !sg.k.s0(strSubstring3)) {
                                while (i4 < strSubstring3.length()) {
                                    if (Character.isDigit(strSubstring3.charAt(i4))) {
                                        i4++;
                                    }
                                }
                                return strSubstring2;
                            }
                        }
                    }
                }
                return string;
            }
        }
        return null;
    }

    public static void t() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }

    public static void u(Parcel parcel, int i4, Boolean bool) {
        if (bool == null) {
            return;
        }
        J(parcel, i4, 4);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void v(Parcel parcel, int i4, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeBundle(bundle);
        L(parcel, iK);
    }

    public static void w(Parcel parcel, int i4, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeByteArray(bArr);
        L(parcel, iK);
    }

    public static void x(Parcel parcel, int i4, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        L(parcel, iK);
    }

    public static void y(Parcel parcel, int i4, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeStrongBinder(iBinder);
        L(parcel, iK);
    }

    public static void z(Parcel parcel, int i4, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iK = K(parcel, i4);
        parcel.writeIntArray(iArr);
        L(parcel, iK);
    }
}
