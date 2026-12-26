package z4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import d0.g1;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import x9.b0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f36906a = new b0(24);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f36907b = {112, 114, 111, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f36908c = {112, 114, 109, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f36909d = {48, 49, 53, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f36910e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f36911f = {48, 48, 57, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f36912g = {48, 48, 53, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f36913h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f36914i = {48, 48, 49, 0};
    public static final byte[] j = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            deflater.end();
            throw th4;
        }
    }

    public static byte[] b(a[] aVarArr, byte[] bArr) throws IOException {
        int length = 0;
        for (a aVar : aVarArr) {
            length += ((((aVar.f36903g * 2) + 7) & (-8)) / 8) + (aVar.f36901e * 2) + d(aVar.f36897a, aVar.f36898b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + aVar.f36902f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f36911f)) {
            for (a aVar2 : aVarArr) {
                p(byteArrayOutputStream, aVar2, d(aVar2.f36897a, aVar2.f36898b, bArr));
                r(byteArrayOutputStream, aVar2);
                int[] iArr = aVar2.f36904h;
                int length2 = iArr.length;
                int i4 = 0;
                int i10 = 0;
                while (i4 < length2) {
                    int i11 = iArr[i4];
                    u(byteArrayOutputStream, i11 - i10);
                    i4++;
                    i10 = i11;
                }
                q(byteArrayOutputStream, aVar2);
            }
        } else {
            for (a aVar3 : aVarArr) {
                p(byteArrayOutputStream, aVar3, d(aVar3.f36897a, aVar3.f36898b, bArr));
            }
            for (a aVar4 : aVarArr) {
                r(byteArrayOutputStream, aVar4);
                int[] iArr2 = aVar4.f36904h;
                int length3 = iArr2.length;
                int i12 = 0;
                int i13 = 0;
                while (i12 < length3) {
                    int i14 = iArr2[i12];
                    u(byteArrayOutputStream, i14 - i13);
                    i12++;
                    i13 = i14;
                }
                q(byteArrayOutputStream, aVar4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static boolean c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z2 = true;
        for (File file2 : fileArrListFiles) {
            z2 = c(file2) && z2;
        }
        return z2;
    }

    public static String d(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f36913h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f36912g;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                return l.c.n(sb2, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static void e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] f(InputStream inputStream, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        int i10 = 0;
        while (i10 < i4) {
            int i11 = inputStream.read(bArr, i10, i4 - i10);
            if (i11 < 0) {
                throw new IllegalStateException(l.c.e(i4, "Not enough bytes to read: "));
            }
            i10 += i11;
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i4) {
        int[] iArr = new int[i4];
        int iM = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            iM += (int) m(byteArrayInputStream, 2);
            iArr[i10] = iM;
        }
        return iArr;
    }

    public static byte[] h(FileInputStream fileInputStream, int i4, int i10) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i10];
            byte[] bArr2 = new byte[2048];
            int i11 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i11 < i4) {
                int i12 = fileInputStream.read(bArr2);
                if (i12 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i4 + " bytes");
                }
                inflater.setInput(bArr2, 0, i12);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i10 - iInflate);
                    i11 += i12;
                } catch (DataFormatException e10) {
                    throw new IllegalStateException(e10.getMessage());
                }
            }
            if (i11 == i4) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i4 + " actual=" + i11);
        } catch (Throwable th2) {
            inflater.end();
            throw th2;
        }
    }

    public static a[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, a[] aVarArr) throws IOException {
        byte[] bArr3 = f36914i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM = (int) m(fileInputStream, 2);
            byte[] bArrH = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
            try {
                a[] aVarArrK = k(byteArrayInputStream, bArr2, iM, aVarArr);
                byteArrayInputStream.close();
                return aVarArrK;
            } catch (Throwable th2) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (Arrays.equals(f36909d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM2 = (int) m(fileInputStream, 1);
        byte[] bArrH2 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrH2);
        try {
            a[] aVarArrJ = j(byteArrayInputStream2, iM2, aVarArr);
            byteArrayInputStream2.close();
            return aVarArrJ;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    public static a[] j(ByteArrayInputStream byteArrayInputStream, int i4, a[] aVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        if (i4 != aVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i4];
        int[] iArr = new int[i4];
        for (int i10 = 0; i10 < i4; i10++) {
            int iM = (int) m(byteArrayInputStream, 2);
            iArr[i10] = (int) m(byteArrayInputStream, 2);
            strArr[i10] = new String(f(byteArrayInputStream, iM), StandardCharsets.UTF_8);
        }
        for (int i11 = 0; i11 < i4; i11++) {
            a aVar = aVarArr[i11];
            if (!aVar.f36898b.equals(strArr[i11])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i12 = iArr[i11];
            aVar.f36901e = i12;
            aVar.f36904h = g(byteArrayInputStream, i12);
        }
        return aVarArr;
    }

    public static a[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i4, a[] aVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        if (i4 != aVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i10 = 0; i10 < i4; i10++) {
            m(byteArrayInputStream, 2);
            String str = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM = m(byteArrayInputStream, 4);
            int iM = (int) m(byteArrayInputStream, 2);
            a aVar = null;
            if (aVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i11 = 0; i11 < aVarArr.length; i11++) {
                    if (aVarArr[i11].f36898b.equals(strSubstring)) {
                        aVar = aVarArr[i11];
                        break;
                    }
                }
            }
            if (aVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            aVar.f36900d = jM;
            int[] iArrG = g(byteArrayInputStream, iM);
            if (Arrays.equals(bArr, f36913h)) {
                aVar.f36901e = iM;
                aVar.f36904h = iArrG;
            }
        }
        return aVarArr;
    }

    public static a[] l(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f36910e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM = (int) m(fileInputStream, 1);
        byte[] bArrH = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
        try {
            a[] aVarArrN = n(byteArrayInputStream, str, iM);
            byteArrayInputStream.close();
            return aVarArrN;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static long m(InputStream inputStream, int i4) throws IOException {
        byte[] bArrF = f(inputStream, i4);
        long j10 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            j10 += ((long) (bArrF[i10] & 255)) << (i10 * 8);
        }
        return j10;
    }

    public static a[] n(ByteArrayInputStream byteArrayInputStream, String str, int i4) throws IOException {
        int i10 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        a[] aVarArr = new a[i4];
        for (int i11 = 0; i11 < i4; i11++) {
            int iM = (int) m(byteArrayInputStream, 2);
            int iM2 = (int) m(byteArrayInputStream, 2);
            aVarArr[i11] = new a(str, new String(f(byteArrayInputStream, iM), StandardCharsets.UTF_8), m(byteArrayInputStream, 4), iM2, (int) m(byteArrayInputStream, 4), (int) m(byteArrayInputStream, 4), new int[iM2], new TreeMap());
        }
        int i12 = 0;
        while (i12 < i4) {
            a aVar = aVarArr[i12];
            int iAvailable = byteArrayInputStream.available();
            int i13 = aVar.f36902f;
            int i14 = aVar.f36903g;
            TreeMap treeMap = aVar.f36905i;
            int i15 = iAvailable - i13;
            int iM3 = i10;
            while (byteArrayInputStream.available() > i15) {
                iM3 += (int) m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM3), 1);
                int iM4 = (int) m(byteArrayInputStream, 2);
                while (iM4 > 0) {
                    m(byteArrayInputStream, 2);
                    int iM5 = (int) m(byteArrayInputStream, 1);
                    if (iM5 != 6 && iM5 != 7) {
                        while (iM5 > 0) {
                            m(byteArrayInputStream, 1);
                            int i16 = i10;
                            int i17 = i12;
                            for (int iM6 = (int) m(byteArrayInputStream, 1); iM6 > 0; iM6--) {
                                m(byteArrayInputStream, 2);
                            }
                            iM5--;
                            i10 = i16;
                            i12 = i17;
                        }
                    }
                    iM4--;
                    i10 = i10;
                    i12 = i12;
                }
            }
            int i18 = i10;
            int i19 = i12;
            if (byteArrayInputStream.available() != i15) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            aVar.f36904h = g(byteArrayInputStream, aVar.f36901e);
            BitSet bitSetValueOf = BitSet.valueOf(f(byteArrayInputStream, (((i14 * 2) + 7) & (-8)) / 8));
            for (int i20 = i18; i20 < i14; i20++) {
                int i21 = bitSetValueOf.get(i20) ? 2 : i18;
                if (bitSetValueOf.get(i20 + i14)) {
                    i21 |= 4;
                }
                if (i21 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i20));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i18);
                    }
                    treeMap.put(Integer.valueOf(i20), Integer.valueOf(i21 | numValueOf.intValue()));
                }
            }
            i12 = i19 + 1;
            i10 = i18;
        }
        return aVarArr;
    }

    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, a[] aVarArr) throws IOException {
        long j10;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f36909d;
        int i4 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f36910e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrB = b(aVarArr, bArr3);
                t(byteArrayOutputStream, aVarArr.length, 1);
                t(byteArrayOutputStream, bArrB.length, 4);
                byte[] bArrA = a(bArrB);
                t(byteArrayOutputStream, bArrA.length, 4);
                byteArrayOutputStream.write(bArrA);
                return true;
            }
            byte[] bArr4 = f36912g;
            if (Arrays.equals(bArr, bArr4)) {
                t(byteArrayOutputStream, aVarArr.length, 1);
                for (a aVar : aVarArr) {
                    int size = aVar.f36905i.size() * 4;
                    String strD = d(aVar.f36897a, aVar.f36898b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    u(byteArrayOutputStream, strD.getBytes(charset).length);
                    u(byteArrayOutputStream, aVar.f36904h.length);
                    t(byteArrayOutputStream, size, 4);
                    t(byteArrayOutputStream, aVar.f36899c, 4);
                    byteArrayOutputStream.write(strD.getBytes(charset));
                    Iterator it = aVar.f36905i.keySet().iterator();
                    while (it.hasNext()) {
                        u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        u(byteArrayOutputStream, 0);
                    }
                    for (int i10 : aVar.f36904h) {
                        u(byteArrayOutputStream, i10);
                    }
                }
                return true;
            }
            byte[] bArr5 = f36911f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrB2 = b(aVarArr, bArr5);
                t(byteArrayOutputStream, aVarArr.length, 1);
                t(byteArrayOutputStream, bArrB2.length, 4);
                byte[] bArrA2 = a(bArrB2);
                t(byteArrayOutputStream, bArrA2.length, 4);
                byteArrayOutputStream.write(bArrA2);
                return true;
            }
            byte[] bArr6 = f36913h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            u(byteArrayOutputStream, aVarArr.length);
            for (a aVar2 : aVarArr) {
                String str = aVar2.f36897a;
                TreeMap treeMap = aVar2.f36905i;
                String strD2 = d(str, aVar2.f36898b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                u(byteArrayOutputStream, strD2.getBytes(charset2).length);
                u(byteArrayOutputStream, treeMap.size());
                u(byteArrayOutputStream, aVar2.f36904h.length);
                t(byteArrayOutputStream, aVar2.f36899c, 4);
                byteArrayOutputStream.write(strD2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i11 : aVar2.f36904h) {
                    u(byteArrayOutputStream, i11);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            u(byteArrayOutputStream2, aVarArr.length);
            int i12 = 2;
            int i13 = 2;
            for (a aVar3 : aVarArr) {
                t(byteArrayOutputStream2, aVar3.f36899c, 4);
                t(byteArrayOutputStream2, aVar3.f36900d, 4);
                t(byteArrayOutputStream2, aVar3.f36903g, 4);
                String strD3 = d(aVar3.f36897a, aVar3.f36898b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strD3.getBytes(charset3).length;
                u(byteArrayOutputStream2, length2);
                i13 = i13 + 14 + length2;
                byteArrayOutputStream2.write(strD3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i13 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray.length);
            }
            j jVar = new j(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(jVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i14 = 0;
            int i15 = 0;
            while (i14 < aVarArr.length) {
                try {
                    a aVar4 = aVarArr[i14];
                    u(byteArrayOutputStream3, i14);
                    u(byteArrayOutputStream3, aVar4.f36901e);
                    i15 = i15 + 4 + (aVar4.f36901e * i12);
                    int[] iArr = aVar4.f36904h;
                    int length3 = iArr.length;
                    int i16 = i4;
                    int i17 = i12;
                    int i18 = i16;
                    while (i18 < length3) {
                        int i19 = iArr[i18];
                        u(byteArrayOutputStream3, i19 - i16);
                        i18++;
                        i16 = i19;
                    }
                    i14++;
                    i12 = i17;
                    i4 = 0;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i15 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i15 + ", does not match actual size " + byteArray2.length);
            }
            j jVar2 = new j(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(jVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i20 = 0;
            int i21 = 0;
            while (i20 < aVarArr.length) {
                try {
                    a aVar5 = aVarArr[i20];
                    Iterator it3 = aVar5.f36905i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        q(byteArrayOutputStream5, aVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            r(byteArrayOutputStream6, aVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            u(byteArrayOutputStream4, i20);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i22 = i21 + 6;
                            ArrayList arrayList4 = arrayList3;
                            t(byteArrayOutputStream4, length4, 4);
                            u(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i21 = i22 + length4;
                            i20++;
                            arrayList3 = arrayList4;
                        } catch (Throwable th4) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th4;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                                throw th4;
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th6;
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                            throw th6;
                        }
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th8;
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                        throw th8;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i21 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i21 + ", does not match actual size " + byteArray5.length);
            }
            j jVar3 = new j(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList2.add(jVar3);
            long j11 = 4;
            long size2 = j11 + j11 + 4 + ((long) (arrayList2.size() * 16));
            t(byteArrayOutputStream, arrayList2.size(), 4);
            int i23 = 0;
            while (i23 < arrayList2.size()) {
                j jVar4 = (j) arrayList2.get(i23);
                int i24 = jVar4.f36924a;
                byte[] bArr7 = jVar4.f36925b;
                if (i24 == 1) {
                    j10 = 0;
                } else if (i24 == 2) {
                    j10 = 1;
                } else if (i24 == 3) {
                    j10 = 2;
                } else if (i24 == 4) {
                    j10 = 3;
                } else {
                    if (i24 != 5) {
                        throw null;
                    }
                    j10 = 4;
                }
                t(byteArrayOutputStream, j10, 4);
                t(byteArrayOutputStream, size2, 4);
                if (jVar4.f36926c) {
                    long length5 = bArr7.length;
                    byte[] bArrA3 = a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrA3);
                    t(byteArrayOutputStream, bArrA3.length, 4);
                    t(byteArrayOutputStream, length5, 4);
                    length = bArrA3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    t(byteArrayOutputStream, bArr7.length, 4);
                    t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i23++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i25 = 0; i25 < arrayList6.size(); i25++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i25));
            }
            return true;
        } catch (Throwable th10) {
            try {
                byteArrayOutputStream2.close();
                throw th10;
            } catch (Throwable th11) {
                th10.addSuppressed(th11);
                throw th10;
            }
        }
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, a aVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        u(byteArrayOutputStream, str.getBytes(charset).length);
        u(byteArrayOutputStream, aVar.f36901e);
        t(byteArrayOutputStream, aVar.f36902f, 4);
        t(byteArrayOutputStream, aVar.f36899c, 4);
        t(byteArrayOutputStream, aVar.f36903g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, a aVar) throws IOException {
        byte[] bArr = new byte[(((aVar.f36903g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : aVar.f36905i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i4 = iIntValue / 8;
                bArr[i4] = (byte) (bArr[i4] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i10 = iIntValue + aVar.f36903g;
                int i11 = i10 / 8;
                bArr[i11] = (byte) ((1 << (i10 % 8)) | bArr[i11]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, a aVar) throws IOException {
        int i4 = 0;
        for (Map.Entry entry : aVar.f36905i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                u(byteArrayOutputStream, iIntValue - i4);
                u(byteArrayOutputStream, 0);
                i4 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01d5 A[Catch: all -> 0x01e3, TRY_LEAVE, TryCatch #0 {all -> 0x01e3, blocks: (B:124:0x01c9, B:126:0x01d5, B:135:0x01e6), top: B:218:0x01c9, outer: #31 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01e6 A[Catch: all -> 0x01e3, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01e3, blocks: (B:124:0x01c9, B:126:0x01d5, B:135:0x01e6), top: B:218:0x01c9, outer: #31 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0203  */
    /* JADX WARN: Code duplicated, block: B:150:0x020f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0213  */
    /* JADX WARN: Code duplicated, block: B:159:0x022f A[Catch: all -> 0x0251, TRY_LEAVE, TryCatch #25 {all -> 0x0251, blocks: (B:156:0x0227, B:157:0x0229, B:159:0x022f), top: B:238:0x0227 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x027e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0288  */
    /* JADX WARN: Code duplicated, block: B:209:0x0295 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x0299  */
    /* JADX WARN: Code duplicated, block: B:253:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void s(Context context, Executor executor, b bVar, boolean z2) {
        char c10;
        FileInputStream fileInputStreamN;
        byte[] bArr;
        a[] aVarArrL;
        b bVar2;
        a[] aVarArr;
        byte[] bArr2;
        byte[] bArr3;
        boolean z8;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th2;
        byte[] bArr4;
        int i4;
        boolean z10;
        ByteArrayOutputStream byteArrayOutputStream;
        int i10;
        g1 g1Var;
        boolean z11;
        boolean z12;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z2) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j10 = dataInputStream.readLong();
                            dataInputStream.close();
                            z12 = j10 == packageInfo.lastUpdateTime;
                            if (z12) {
                                bVar.c(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z12 = false;
                    }
                } else {
                    z12 = false;
                }
                if (z12) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    i.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i11 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            g1 g1Var2 = new g1(assets, executor, bVar, name, file2);
            byte[] bArr5 = (byte[]) g1Var2.f19067d;
            if (bArr5 == null) {
                g1Var2.o(3, Integer.valueOf(i11));
            } else {
                try {
                    try {
                        if (file2.exists()) {
                            if (!file2.canWrite()) {
                                g1Var2.o(4, null);
                            }
                            if (z10 || !z2) {
                                z11 = 0;
                            } else {
                                z11 = c10;
                            }
                            i.c(context, z11);
                        }
                        try {
                            file2.createNewFile();
                        } catch (IOException unused2) {
                            c10 = 1;
                            g1Var2.o(4, null);
                            z10 = false;
                        }
                        fileInputStreamN = g1Var2.n(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e10) {
                        bVar.c(6, e10);
                        fileInputStreamN = null;
                    } catch (IOException e11) {
                        bVar.c(7, e11);
                        fileInputStreamN = null;
                    }
                    if (fileInputStreamN != null) {
                        try {
                            if (!Arrays.equals(bArr, f(fileInputStreamN, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            aVarArrL = l(fileInputStreamN, f(fileInputStreamN, 4), (String) g1Var2.f19069f);
                            try {
                                fileInputStreamN.close();
                            } catch (IOException e12) {
                                bVar.c(7, e12);
                            }
                            g1Var2.f19070g = aVarArrL;
                        } catch (IOException e13) {
                            bVar.c(7, e13);
                            try {
                                fileInputStreamN.close();
                            } catch (IOException e14) {
                                bVar.c(7, e14);
                            }
                            aVarArrL = null;
                        } catch (IllegalStateException e15) {
                            bVar.c(8, e15);
                            fileInputStreamN.close();
                            aVarArrL = null;
                        }
                    }
                    a[] aVarArr2 = (a[]) g1Var2.f19070g;
                    if (aVarArr2 != null && (i10 = Build.VERSION.SDK_INT) <= 34) {
                        switch (i10) {
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                                try {
                                    FileInputStream fileInputStreamN2 = g1Var2.n(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamN2 != null) {
                                        try {
                                            if (!Arrays.equals(f36908c, f(fileInputStreamN2, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            g1Var2.f19070g = i(fileInputStreamN2, f(fileInputStreamN2, 4), bArr5, aVarArr2);
                                            fileInputStreamN2.close();
                                            g1Var = g1Var2;
                                        } catch (Throwable th5) {
                                            try {
                                                fileInputStreamN2.close();
                                                throw th5;
                                            } catch (Throwable th6) {
                                                th5.addSuppressed(th6);
                                                throw th5;
                                            }
                                        }
                                    } else {
                                        if (fileInputStreamN2 != null) {
                                            fileInputStreamN2.close();
                                        }
                                        g1Var = null;
                                    }
                                } catch (FileNotFoundException e16) {
                                    bVar.c(9, e16);
                                } catch (IOException e17) {
                                    bVar.c(7, e17);
                                } catch (IllegalStateException e18) {
                                    g1Var2.f19070g = null;
                                    bVar.c(8, e18);
                                }
                                if (g1Var != null) {
                                    g1Var2 = g1Var;
                                    break;
                                }
                            default:
                                bVar2 = (b) g1Var2.f19066c;
                                aVarArr = (a[]) g1Var2.f19070g;
                                bArr2 = (byte[]) g1Var2.f19067d;
                                if (aVarArr != null && bArr2 != null) {
                                    if (g1Var2.f19064a) {
                                        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    }
                                    try {
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        try {
                                            byteArrayOutputStream.write(bArr);
                                            byteArrayOutputStream.write(bArr2);
                                            if (o(byteArrayOutputStream, bArr2, aVarArr)) {
                                                g1Var2.f19071h = byteArrayOutputStream.toByteArray();
                                                byteArrayOutputStream.close();
                                                g1Var2.f19070g = null;
                                            } else {
                                                bVar2.c(5, null);
                                                g1Var2.f19070g = null;
                                                byteArrayOutputStream.close();
                                            }
                                        } catch (Throwable th7) {
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th7;
                                            } catch (Throwable th8) {
                                                th7.addSuppressed(th8);
                                                throw th7;
                                            }
                                        }
                                    } catch (IOException e19) {
                                        bVar2.c(7, e19);
                                    } catch (IllegalStateException e20) {
                                        bVar2.c(8, e20);
                                    }
                                }
                                bArr3 = (byte[]) g1Var2.f19071h;
                                if (bArr3 != null) {
                                    z8 = false;
                                    c10 = 1;
                                } else {
                                    try {
                                        if (g1Var2.f19064a) {
                                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        }
                                        try {
                                            try {
                                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                                try {
                                                    fileOutputStream = new FileOutputStream((File) g1Var2.f19068e);
                                                    try {
                                                        try {
                                                            bArr4 = new byte[512];
                                                            while (true) {
                                                                i4 = byteArrayInputStream.read(bArr4);
                                                                if (i4 > 0) {
                                                                    fileOutputStream.write(bArr4, 0, i4);
                                                                } else {
                                                                    c10 = 1;
                                                                    try {
                                                                        g1Var2.o(1, null);
                                                                        fileOutputStream.close();
                                                                        byteArrayInputStream.close();
                                                                        g1Var2.f19071h = null;
                                                                        g1Var2.f19070g = null;
                                                                        z8 = true;
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                    }
                                                                }
                                                                th2 = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th2;
                                                                } catch (Throwable th10) {
                                                                    th2.addSuppressed(th10);
                                                                    throw th2;
                                                                }
                                                            }
                                                        } catch (Throwable th11) {
                                                            th = th11;
                                                            Throwable th12 = th;
                                                            try {
                                                                byteArrayInputStream.close();
                                                                throw th12;
                                                            } catch (Throwable th13) {
                                                                th12.addSuppressed(th13);
                                                                throw th12;
                                                            }
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                }
                                            } catch (FileNotFoundException e21) {
                                                e = e21;
                                                g1Var2.o(6, e);
                                                g1Var2.f19071h = null;
                                                g1Var2.f19070g = null;
                                                z8 = false;
                                            } catch (IOException e22) {
                                                e = e22;
                                                g1Var2.o(7, e);
                                                g1Var2.f19071h = null;
                                                g1Var2.f19070g = null;
                                                z8 = false;
                                            }
                                        } catch (FileNotFoundException e23) {
                                            e = e23;
                                            c10 = 1;
                                            g1Var2.o(6, e);
                                            g1Var2.f19071h = null;
                                            g1Var2.f19070g = null;
                                            z8 = false;
                                        } catch (IOException e24) {
                                            e = e24;
                                            c10 = 1;
                                            g1Var2.o(7, e);
                                            g1Var2.f19071h = null;
                                            g1Var2.f19070g = null;
                                            z8 = false;
                                        }
                                    } catch (Throwable th16) {
                                        g1Var2.f19071h = null;
                                        g1Var2.f19070g = null;
                                        throw th16;
                                    }
                                }
                                if (z8) {
                                    e(packageInfo, filesDir);
                                }
                                z10 = z8;
                                if (z10) {
                                    z11 = 0;
                                } else {
                                    z11 = 0;
                                }
                                i.c(context, z11);
                        }
                    }
                    bVar2 = (b) g1Var2.f19066c;
                    aVarArr = (a[]) g1Var2.f19070g;
                    bArr2 = (byte[]) g1Var2.f19067d;
                    if (aVarArr != null) {
                        if (g1Var2.f19064a) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        byteArrayOutputStream.write(bArr);
                        byteArrayOutputStream.write(bArr2);
                        if (o(byteArrayOutputStream, bArr2, aVarArr)) {
                            bVar2.c(5, null);
                            g1Var2.f19070g = null;
                            byteArrayOutputStream.close();
                        } else {
                            g1Var2.f19071h = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            g1Var2.f19070g = null;
                        }
                    }
                    bArr3 = (byte[]) g1Var2.f19071h;
                    if (bArr3 != null) {
                        if (g1Var2.f19064a) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                        fileOutputStream = new FileOutputStream((File) g1Var2.f19068e);
                        bArr4 = new byte[512];
                        while (true) {
                            i4 = byteArrayInputStream.read(bArr4);
                            if (i4 > 0) {
                                fileOutputStream.write(bArr4, 0, i4);
                            } else {
                                c10 = 1;
                                g1Var2.o(1, null);
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                g1Var2.f19071h = null;
                                g1Var2.f19070g = null;
                                z8 = true;
                            }
                            th2 = th;
                            fileOutputStream.close();
                            throw th2;
                        }
                    }
                    z8 = false;
                    c10 = 1;
                    if (z8) {
                        e(packageInfo, filesDir);
                    }
                    z10 = z8;
                    if (z10) {
                        z11 = 0;
                    } else {
                        z11 = 0;
                    }
                    i.c(context, z11);
                } catch (Throwable th17) {
                    try {
                        fileInputStreamN.close();
                        throw th17;
                    } catch (IOException e25) {
                        bVar.c(7, e25);
                        throw th17;
                    }
                }
                g1Var2.f19064a = true;
                bArr = f36907b;
                c10 = '\b';
            }
            c10 = 1;
            z10 = false;
            if (z10) {
                z11 = 0;
            } else {
                z11 = 0;
            }
            i.c(context, z11);
        } catch (PackageManager.NameNotFoundException e26) {
            bVar.c(7, e26);
            i.c(context, false);
        }
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, long j10, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        for (int i10 = 0; i10 < i4; i10++) {
            bArr[i10] = (byte) ((j10 >> (i10 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, int i4) throws IOException {
        t(byteArrayOutputStream, i4, 2);
    }
}
