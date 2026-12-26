package cf;

import android.net.Uri;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4076d;

    public static final File A(File file, String str) {
        if (Files.isSymbolicLink(file.toPath())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Iterator it = sg.k.G0(str, new char[]{'/'}, 6).iterator();
        File file2 = file;
        while (it.hasNext()) {
            File file3 = new File(file2, (String) it.next());
            if (Files.isSymbolicLink(file3.toPath())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            file2 = file3;
        }
        return sj.t(file, str);
    }

    public static final int B(r5.e0 state) {
        kotlin.jvm.internal.m.f(state, "state");
        int iOrdinal = state.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i4 = 1;
        if (iOrdinal != 1) {
            i4 = 2;
            if (iOrdinal != 2) {
                i4 = 3;
                if (iOrdinal != 3) {
                    i4 = 4;
                    if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            return 5;
                        }
                        throw new bb.m(false);
                    }
                }
            }
        }
        return i4;
    }

    public static final b6.f C(byte[] bytes) throws IOException {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bytes.length == 0) {
            return new b6.f(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int i4 = objectInputStream.readInt();
                int[] iArr = new int[i4];
                for (int i10 = 0; i10 < i4; i10++) {
                    iArr[i10] = objectInputStream.readInt();
                }
                int i11 = objectInputStream.readInt();
                int[] iArr2 = new int[i11];
                for (int i12 = 0; i12 < i11; i12++) {
                    iArr2[i12] = objectInputStream.readInt();
                }
                b6.f fVarD = b6.g.d(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return fVarD;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(objectInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(byteArrayInputStream, th4);
                throw th5;
            }
        }
    }

    public static final long D(long j, long j10) {
        int iC;
        int iE = a2.a0.e(j);
        int iD = a2.a0.d(j);
        if (a2.a0.e(j10) >= a2.a0.d(j) || a2.a0.e(j) >= a2.a0.d(j10)) {
            if (iD > a2.a0.e(j10)) {
                iE -= a2.a0.c(j10);
                iC = a2.a0.c(j10);
                iD -= iC;
            }
        } else if (a2.a0.e(j10) > a2.a0.e(j) || a2.a0.d(j) > a2.a0.d(j10)) {
            if (a2.a0.e(j) > a2.a0.e(j10) || a2.a0.d(j10) > a2.a0.d(j)) {
                int iE2 = a2.a0.e(j10);
                if (iE >= a2.a0.d(j10) || iE2 > iE) {
                    iD = a2.a0.e(j10);
                } else {
                    iE = a2.a0.e(j10);
                    iC = a2.a0.c(j10);
                }
            } else {
                iC = a2.a0.c(j10);
            }
            iD -= iC;
        } else {
            iE = a2.a0.e(j10);
            iD = iE;
        }
        return e1.b(iE, iD);
    }

    public static void E(File file, LinkedHashMap linkedHashMap) throws IOException {
        LinkedHashMap linkedHashMapU = u(file);
        if (!kotlin.jvm.internal.m.a(linkedHashMapU.keySet(), linkedHashMap.keySet())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            if (!Arrays.equals((byte[]) wf.z.m0(str, linkedHashMapU), (byte[]) entry.getValue())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
    }

    public static String F(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 16));
        int i4 = 0;
        int i10 = 0;
        while (true) {
            length = objArr.length;
            if (i4 >= length || (iIndexOf = str.indexOf("%s", i10)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i10, iIndexOf);
            sb2.append(G(objArr[i4]));
            i10 = iIndexOf + 2;
            i4++;
        }
        sb2.append((CharSequence) str, i10, str.length());
        if (i4 < length) {
            String str2 = " [";
            while (i4 < objArr.length) {
                sb2.append(str2);
                sb2.append(G(objArr[i4]));
                i4++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static String G(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e10) {
            String strI = l.c.i(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strI), (Throwable) e10);
            return l.c.j("<", strI, " threw ", e10.getClass().getName(), ">");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(androidx.lifecycle.p pVar, cg.c cVar) throws Throwable {
        t6.b bVar;
        androidx.lifecycle.p pVar2;
        kotlin.jvm.internal.c0 c0Var;
        Throwable th2;
        androidx.lifecycle.u uVar;
        androidx.lifecycle.u uVar2;
        if (cVar instanceof t6.b) {
            bVar = (t6.b) cVar;
            int i4 = bVar.f32835d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f32835d = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new t6.b(cVar);
            }
        } else {
            bVar = new t6.b(cVar);
        }
        Object obj = bVar.f32834c;
        bg.a aVar = bg.a.f2840a;
        int i10 = bVar.f32835d;
        vf.r rVar = vf.r.f34459a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = bVar.f32833b;
            pVar2 = bVar.f32832a;
            try {
                n5.y(obj);
                uVar2 = (androidx.lifecycle.u) c0Var.f26126a;
                if (uVar2 != null) {
                    pVar2.c(uVar2);
                }
                return rVar;
            } catch (Throwable th3) {
                th2 = th3;
                uVar = (androidx.lifecycle.u) c0Var.f26126a;
                if (uVar != null) {
                    pVar2.c(uVar);
                }
                throw th2;
            }
        }
        n5.y(obj);
        if (pVar.b().compareTo(androidx.lifecycle.o.f1481d) >= 0) {
            return rVar;
        }
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        try {
            bVar.f32832a = pVar;
            bVar.f32833b = c0Var2;
            bVar.f32835d = 1;
            ug.m mVar = new ug.m(1, hj.l(bVar));
            mVar.s();
            t6.c cVar2 = new t6.c(mVar);
            c0Var2.f26126a = cVar2;
            pVar.a(cVar2);
            if (mVar.r() == aVar) {
                return aVar;
            }
            pVar2 = pVar;
            c0Var = c0Var2;
            uVar2 = (androidx.lifecycle.u) c0Var.f26126a;
            if (uVar2 != null) {
                pVar2.c(uVar2);
            }
            return rVar;
        } catch (Throwable th4) {
            pVar2 = pVar;
            c0Var = c0Var2;
            th2 = th4;
            uVar = (androidx.lifecycle.u) c0Var.f26126a;
            if (uVar != null) {
                pVar2.c(uVar);
            }
            throw th2;
        }
    }

    public static final LinkedHashSet b(byte[] bytes) throws IOException {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i4 = objectInputStream.readInt();
                    for (int i10 = 0; i10 < i4; i10++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean z2 = objectInputStream.readBoolean();
                        kotlin.jvm.internal.m.e(uri, "uri");
                        linkedHashSet.add(new r5.d(z2, uri));
                    }
                    objectInputStream.close();
                    byteArrayInputStream.close();
                    return linkedHashSet;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(objectInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    v6.a.e(byteArrayInputStream, th4);
                    throw th5;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public static void f(int i4, int i10, int i11) {
        if (i4 >= 0 && i10 <= i11) {
            if (i4 > i10) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("startIndex: ", i4, i10, " > endIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("startIndex: " + i4 + ", endIndex: " + i10 + ", size: " + i11);
    }

    public static void g(int i4, int i10, int i11) {
        if (i4 >= 0 && i10 <= i11) {
            if (i4 > i10) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("fromIndex: ", i4, i10, " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i10 + ", size: " + i11);
    }

    public static j6 h(kg.c... cVarArr) {
        if (cVarArr.length > 0) {
            return new j6(cVarArr, 7);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static int i(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] j(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            jArr[i4] = iArr[i4];
        }
        return jArr;
    }

    public static androidx.lifecycle.z0 k(Class modelClass) throws InvocationTargetException {
        kotlin.jvm.internal.m.f(modelClass, "modelClass");
        try {
            Object objNewInstance = modelClass.getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.m.e(objNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return (androidx.lifecycle.z0) objNewInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
        }
    }

    public static String l(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(6), 30);
    }

    public static void m(JSONObject jSONObject, String minecraft, int i4) throws sc {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("javaVersion");
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("majorVersion", 0) : 0;
        if (iOptInt <= i4) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Minecraft ");
        sb2.append(minecraft);
        sb2.append(" needs Java ");
        sb2.append(iOptInt);
        sb2.append("; McHost has Java ");
        throw new sc("UNSUPPORTED", com.google.android.recaptcha.internal.a.n(sb2, i4, '.'), wf.u.f35061a);
    }

    public static final h1.f n() {
        h1.f fVar = f4073a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Cloud", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(19.35f, 10.04f);
        gVarG.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        gVarG.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        gVarG.d(2.34f, 8.36f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.91f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        gVarG.g(13.0f);
        gVarG.e(2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.0f, -2.24f, 5.0f, -5.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4073a = fVarB;
        return fVarB;
    }

    public static final h1.f o() {
        h1.f fVar = f4075c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(8.0f, 5.0f));
        arrayList.add(new h1.a0(14.0f));
        arrayList.add(new h1.v(11.0f, -7.0f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f4075c = fVarF;
        return fVarF;
    }

    public static final int p(int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(s.f0.n("Could not convert ", i4, " to BackoffPolicy"));
    }

    public static final int q(int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return 2;
        }
        if (i4 == 2) {
            return 3;
        }
        if (i4 == 3) {
            return 4;
        }
        if (i4 == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT < 30 || i4 != 5) {
            throw new IllegalArgumentException(s.f0.n("Could not convert ", i4, " to NetworkType"));
        }
        return 6;
    }

    public static final int r(int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(s.f0.n("Could not convert ", i4, " to OutOfQuotaPolicy"));
    }

    public static final r5.e0 s(int i4) {
        if (i4 == 0) {
            return r5.e0.f31434a;
        }
        if (i4 == 1) {
            return r5.e0.f31435b;
        }
        if (i4 == 2) {
            return r5.e0.f31436c;
        }
        if (i4 == 3) {
            return r5.e0.f31437d;
        }
        if (i4 == 4) {
            return r5.e0.f31438e;
        }
        if (i4 == 5) {
            return r5.e0.f31439f;
        }
        throw new IllegalArgumentException(s.f0.n("Could not convert ", i4, " to State"));
    }

    public static LinkedHashMap u(File file) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ZipFile zipFile = new ZipFile(file);
        try {
            int size = zipFile.size();
            int i4 = 1;
            if (1 > size || size >= 4097) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            kotlin.jvm.internal.m.e(enumerationEntries, "entries(...)");
            long j = 0;
            long length = 0;
            for (ZipEntry zipEntry : (rg.a) rg.l.B(new h1.g0(enumerationEntries))) {
                long size2 = zipEntry.getSize();
                if (j > size2 || size2 >= 4194305 || linkedHashMap.containsKey(zipEntry.getName())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String name = zipEntry.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (!sg.k.J0(name)) {
                    String name2 = zipEntry.getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    if (!sg.k.f0(name2, '\\')) {
                        String name3 = zipEntry.getName();
                        kotlin.jvm.internal.m.e(name3, "getName(...)");
                        String strC0 = sg.k.C0(name3, "/");
                        char[] cArr = new char[i4];
                        cArr[0] = '/';
                        List listG0 = sg.k.G0(strC0, cArr, 6);
                        if (!listG0.isEmpty()) {
                            Iterator it = listG0.iterator();
                            while (it.hasNext()) {
                                if (!wf.l.W(new String[]{"", ".", ".."}).contains((String) it.next())) {
                                }
                            }
                        }
                        String name4 = zipEntry.getName();
                        kotlin.jvm.internal.m.e(name4, "getName(...)");
                        for (int i10 = 0; i10 < name4.length(); i10++) {
                            char cCharAt = name4.charAt(i10);
                            if (cCharAt >= ' ' && cCharAt != ':') {
                            }
                        }
                        String name5 = zipEntry.getName();
                        kotlin.jvm.internal.m.e(name5, "getName(...)");
                        Pattern patternCompile = Pattern.compile("(?i)META-INF/.*\\.(SF|RSA|DSA|EC)");
                        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                        if (patternCompile.matcher(name5).matches()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        InputStream inputStream = zipFile.getInputStream(zipEntry);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i11 = inputStream.read(bArr);
                                if (i11 >= 0) {
                                    if (byteArrayOutputStream.size() + i11 > 4194304) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i11);
                                }
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    v6.a.e(zipFile, th);
                                    throw th2;
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStream.close();
                            length += (long) byteArray.length;
                            if (length <= 33554432 && byteArray.length == zipEntry.getSize()) {
                                CRC32 crc32 = new CRC32();
                                crc32.update(byteArray);
                                if (crc32.getValue() == zipEntry.getCrc()) {
                                    linkedHashMap.put(zipEntry.getName(), byteArray);
                                    i4 = 1;
                                    j = 0;
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                v6.a.e(inputStream, th3);
                                throw th4;
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            zipFile.close();
            return linkedHashMap;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public static Integer x(String str, q7 loader) {
        int iIntValue;
        kotlin.jvm.internal.m.f(loader, "loader");
        if (str == null) {
            return null;
        }
        List listG0 = sg.k.G0(str, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            Integer numA0 = sg.r.a0((String) it.next());
            if (numA0 == null) {
                return null;
            }
            arrayList.add(numA0);
        }
        if (arrayList.size() < 2) {
            return null;
        }
        if (((Number) arrayList.get(0)).intValue() == 1 && ((Number) arrayList.get(1)).intValue() <= 16) {
            return 8;
        }
        if (((Number) arrayList.get(0)).intValue() == 1 && ((Number) arrayList.get(1)).intValue() == 17) {
            if (loader != q7.f4674c) {
                return 16;
            }
        } else if (((Number) arrayList.get(0)).intValue() != 1 || 18 > (iIntValue = ((Number) arrayList.get(1)).intValue()) || iIntValue >= 20) {
            if (((Number) arrayList.get(0)).intValue() == 1 && ((Number) arrayList.get(1)).intValue() == 20) {
                Integer num = (Integer) wf.m.n0(2, arrayList);
                if ((num != null ? num.intValue() : 0) >= 5) {
                }
            } else if (((Number) arrayList.get(0)).intValue() != 1 || ((Number) arrayList.get(1)).intValue() != 21) {
                return ((Number) arrayList.get(0)).intValue() >= 26 ? 25 : null;
            }
            return 21;
        }
        return 17;
    }

    public static Integer y(String str, q7 loader, String str2, Integer num) {
        kotlin.jvm.internal.m.f(loader, "loader");
        Integer numX = x(str, loader);
        q7 q7Var = q7.f4674c;
        if (loader == q7Var && numX != null && numX.intValue() == 17 && num != null && num.intValue() == 21 && str != null && x8.b.f("1\\.(?:18|19|20)(?:\\.[0-9]+)?", "compile(...)", str) && str2 != null && x8.b.f("0\\.19\\.[0-9]+", "compile(...)", str2)) {
            return 21;
        }
        if ((loader == q7Var && numX != null && numX.intValue() == 21 && num != null && num.intValue() == 25 && str != null && x8.b.f("1\\.21(?:\\.[0-9]+)?", "compile(...)", str) && str2 != null && x8.b.f("0\\.19\\.[0-9]+", "compile(...)", str2)) || (loader == q7.f4673b && kotlin.jvm.internal.m.a(str, "1.12.2") && num != null && num.intValue() == 25)) {
            return 25;
        }
        return numX;
    }

    public static final Object z(kg.e eVar) {
        Thread.interrupted();
        return ug.e0.I(ag.i.f965a, new af.w(eVar, (ag.c) null));
    }

    public abstract boolean c(r2.g gVar, r2.c cVar, r2.c cVar2);

    public abstract boolean d(r2.g gVar, Object obj, Object obj2);

    public abstract boolean e(r2.g gVar, r2.f fVar, r2.f fVar2);

    public abstract boolean t(char c10);

    public abstract void v(r2.f fVar, r2.f fVar2);

    public abstract void w(r2.f fVar, Thread thread);
}
