package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.internal.ads.ko1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ka.f f17173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f17174b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Thread f17175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Handler f17176d;

    public static int a(int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return 2;
        }
        if (i4 == 2) {
            return 3;
        }
        if (i4 != 3) {
            return i4 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int b(byte[] bArr, int i4, ko1 ko1Var) {
        int i10 = i4 + 1;
        byte b10 = bArr[i4];
        if (b10 < 0) {
            return f(b10, i10, ko1Var, bArr);
        }
        ko1Var.f9895a = b10;
        return i10;
    }

    public static File c(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            return filesDir;
        }
        SystemClock.sleep(100L);
        File filesDir2 = context.getFilesDir();
        if (filesDir2 != null) {
            return filesDir2;
        }
        throw new IllegalStateException("getFilesDir returned null twice.");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0019, B:20:0x0036, B:75:0x0177, B:15:0x0025, B:17:0x002d, B:21:0x003a, B:23:0x0040, B:25:0x0048, B:74:0x0173, B:76:0x017a, B:77:0x017d, B:78:0x017e, B:26:0x004c, B:28:0x0050, B:29:0x005d, B:31:0x0063, B:37:0x0079, B:39:0x007f, B:40:0x008b, B:61:0x0157, B:62:0x015a, B:70:0x016a, B:69:0x0167, B:71:0x016b, B:72:0x0170, B:73:0x0171, B:32:0x0069, B:36:0x0070), top: B:83:0x0007, inners: #4 }] */
    public static ka.f d(Context context) {
        ka.f fVar;
        ka.f hVar;
        ka.f hVar2;
        char c10;
        ka.f fVar2 = f17173a;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (fb.class) {
            try {
                fVar = f17173a;
                if (fVar == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    q.e eVar = gb.f17250a;
                    if (!str.equals("eng") && !str.equals("userdebug")) {
                        fVar = ka.a.f25511a;
                    } else if (str2.contains("dev-keys") || str2.contains("test-keys")) {
                        Context contextCreateDeviceProtectedStorageContext = !context.isDeviceProtectedStorage() ? context.createDeviceProtectedStorageContext() : context;
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            char c11 = 0;
                            try {
                                File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                hVar = file.exists() ? new ka.h(file) : ka.a.f25511a;
                            } catch (RuntimeException e10) {
                                Log.e("HermeticFileOverrides", "no data dir", e10);
                                hVar = ka.a.f25511a;
                            }
                            if (hVar.b()) {
                                File file2 = (File) hVar.a();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                    try {
                                        q.u uVar = new q.u(0);
                                        HashMap map = new HashMap();
                                        while (true) {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            String[] strArrSplit = line.split(" ", 3);
                                            if (strArrSplit.length != 3) {
                                                StringBuilder sb2 = new StringBuilder(line.length() + 9);
                                                sb2.append("Invalid: ");
                                                sb2.append(line);
                                                Log.e("HermeticFileOverrides", sb2.toString());
                                            } else {
                                                String str3 = new String(strArrSplit[c11]);
                                                String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                String strDecode2 = (String) map.get(strArrSplit[2]);
                                                if (strDecode2 == null) {
                                                    String str4 = new String(strArrSplit[2]);
                                                    strDecode2 = Uri.decode(str4);
                                                    if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                        map.put(str4, strDecode2);
                                                    }
                                                }
                                                q.u uVar2 = (q.u) uVar.get(str3);
                                                if (uVar2 == null) {
                                                    c10 = 0;
                                                    uVar2 = new q.u(0);
                                                    uVar.put(str3, uVar2);
                                                } else {
                                                    c10 = 0;
                                                }
                                                uVar2.put(strDecode, strDecode2);
                                                c11 = c10;
                                            }
                                        }
                                        String string = file2.toString();
                                        String packageName = contextCreateDeviceProtectedStorageContext.getPackageName();
                                        StringBuilder sb3 = new StringBuilder(string.length() + 28 + String.valueOf(packageName).length());
                                        sb3.append("Parsed ");
                                        sb3.append(string);
                                        sb3.append(" for Android package ");
                                        sb3.append(packageName);
                                        Log.w("HermeticFileOverrides", sb3.toString());
                                        eb ebVar = new eb(uVar);
                                        bufferedReader.close();
                                        hVar2 = new ka.h(ebVar);
                                    } catch (Throwable th2) {
                                        try {
                                            bufferedReader.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                } catch (IOException e11) {
                                    throw new RuntimeException(e11);
                                }
                            } else {
                                hVar2 = ka.a.f25511a;
                            }
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            fVar = hVar2;
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } else {
                        fVar = ka.a.f25511a;
                    }
                    f17173a = fVar;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return fVar;
    }

    public static boolean e(Thread thread) {
        if (f17175c == null) {
            f17175c = Looper.getMainLooper().getThread();
        }
        return thread == f17175c;
    }

    public static int f(int i4, int i10, ko1 ko1Var, byte[] bArr) {
        byte b10 = bArr[i10];
        int i11 = i10 + 1;
        int i12 = i4 & 127;
        if (b10 >= 0) {
            ko1Var.f9895a = i12 | (b10 << 7);
            return i11;
        }
        int i13 = i12 | ((b10 & 127) << 7);
        int i14 = i10 + 2;
        byte b11 = bArr[i11];
        if (b11 >= 0) {
            ko1Var.f9895a = i13 | (b11 << 14);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 14);
        int i16 = i10 + 3;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            ko1Var.f9895a = i15 | (b12 << 21);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 21);
        int i18 = i10 + 4;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            ko1Var.f9895a = i17 | (b13 << 28);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                ko1Var.f9895a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static Handler g() {
        if (f17176d == null) {
            synchronized (f17174b) {
                try {
                    if (f17176d == null) {
                        f17176d = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17176d;
    }

    public static void h(kg kgVar) {
        rf rfVar;
        if (l(kgVar) || (rfVar = ((rf) kgVar).f17613a) == null) {
            Trace.beginSection(((rf) kgVar).f17615c);
            n(kgVar);
        } else {
            h(rfVar);
            n(kgVar);
        }
    }

    public static int i(byte[] bArr, int i4, ko1 ko1Var) {
        long j = bArr[i4];
        int i10 = i4 + 1;
        if (j >= 0) {
            ko1Var.f9896b = j;
            return i10;
        }
        int i11 = i4 + 2;
        byte b10 = bArr[i10];
        long j10 = (j & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j10 |= ((long) (b11 & 127)) << i12;
            b10 = b11;
            i11 = i13;
        }
        ko1Var.f9896b = j10;
        return i11;
    }

    public static void j(kg kgVar) {
        if (!l(kgVar)) {
            rf rfVar = (rf) kgVar;
            if (rfVar.f17613a != null) {
                Trace.endSection();
                j(rfVar.f17613a);
                return;
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public static int k(int i4, byte[] bArr) {
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    public static boolean l(kg kgVar) {
        return ((rf) kgVar).f17617e != Thread.currentThread();
    }

    public static long m(int i4, byte[] bArr) {
        return (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }

    public static void n(kg kgVar) {
        String strSubstring = ((rf) kgVar).f17616d;
        AtomicReference atomicReference = wf.f17763a;
        if (strSubstring.length() > 127) {
            strSubstring = strSubstring.substring(0, 127);
        }
        Trace.beginSection(strSubstring);
    }

    public static int o(byte[] bArr, int i4, ko1 ko1Var) throws r1 {
        int iB = b(bArr, i4, ko1Var);
        int i10 = ko1Var.f9895a;
        if (i10 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i10 == 0) {
            ko1Var.f9897c = "";
            return iB;
        }
        ko1Var.f9897c = x2.d(bArr, iB, i10);
        return iB + i10;
    }

    public static int p(byte[] bArr, int i4, ko1 ko1Var) throws r1 {
        int iB = b(bArr, i4, ko1Var);
        int i10 = ko1Var.f9895a;
        if (i10 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i10 > bArr.length - iB) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i10 == 0) {
            ko1Var.f9897c = r0.f17593b;
            return iB;
        }
        ko1Var.f9897c = r0.i(bArr, iB, i10);
        return iB + i10;
    }

    public static int q(Object obj, k2 k2Var, byte[] bArr, int i4, int i10, ko1 ko1Var) throws r1 {
        int iF = i4 + 1;
        int i11 = bArr[i4];
        if (i11 < 0) {
            iF = f(i11, iF, ko1Var, bArr);
            i11 = ko1Var.f9895a;
        }
        int i12 = iF;
        if (i11 < 0 || i11 > i10 - i12) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i13 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i13;
        if (i13 >= 100) {
            throw new r1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i14 = i12 + i11;
        k2Var.e(obj, bArr, i12, i14, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return i14;
    }

    public static int r(Object obj, k2 k2Var, byte[] bArr, int i4, int i10, int i11, ko1 ko1Var) throws r1 {
        c2 c2Var = (c2) k2Var;
        int i12 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i12;
        if (i12 >= 100) {
            throw new r1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iW = c2Var.w(obj, bArr, i4, i10, i11, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return iW;
    }

    public static int s(int i4, byte[] bArr, int i10, int i11, p1 p1Var, ko1 ko1Var) {
        g1 g1Var = (g1) p1Var;
        int iB = b(bArr, i10, ko1Var);
        g1Var.zzh(ko1Var.f9895a);
        while (iB < i11) {
            int iB2 = b(bArr, iB, ko1Var);
            if (i4 != ko1Var.f9895a) {
                break;
            }
            iB = b(bArr, iB2, ko1Var);
            g1Var.zzh(ko1Var.f9895a);
        }
        return iB;
    }

    public static int t(byte[] bArr, int i4, p1 p1Var, ko1 ko1Var) throws r1 {
        g1 g1Var = (g1) p1Var;
        int iB = b(bArr, i4, ko1Var);
        int i10 = ko1Var.f9895a + iB;
        while (iB < i10) {
            iB = b(bArr, iB, ko1Var);
            g1Var.zzh(ko1Var.f9895a);
        }
        if (iB == i10) {
            return iB;
        }
        throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int u(k2 k2Var, int i4, byte[] bArr, int i10, int i11, p1 p1Var, ko1 ko1Var) throws r1 {
        f1 f1VarZza = k2Var.zza();
        k2 k2Var2 = k2Var;
        byte[] bArr2 = bArr;
        int i12 = i11;
        ko1 ko1Var2 = ko1Var;
        int iQ = q(f1VarZza, k2Var2, bArr2, i10, i12, ko1Var2);
        k2Var2.a(f1VarZza);
        ko1Var2.f9897c = f1VarZza;
        p1Var.add(f1VarZza);
        while (iQ < i12) {
            ko1 ko1Var3 = ko1Var2;
            int i13 = i12;
            int iB = b(bArr2, iQ, ko1Var3);
            if (i4 != ko1Var3.f9895a) {
                break;
            }
            byte[] bArr3 = bArr2;
            k2 k2Var3 = k2Var2;
            f1 f1VarZza2 = k2Var3.zza();
            iQ = q(f1VarZza2, k2Var3, bArr3, iB, i13, ko1Var3);
            k2Var2 = k2Var3;
            bArr2 = bArr3;
            i12 = i13;
            ko1Var2 = ko1Var3;
            k2Var2.a(f1VarZza2);
            ko1Var2.f9897c = f1VarZza2;
            p1Var.add(f1VarZza2);
        }
        return iQ;
    }

    public static int v(int i4, byte[] bArr, int i10, int i11, q2 q2Var, ko1 ko1Var) throws r1 {
        if ((i4 >>> 3) == 0) {
            throw new r1("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i4 & 7;
        if (i12 == 0) {
            int i13 = i(bArr, i10, ko1Var);
            q2Var.d(i4, Long.valueOf(ko1Var.f9896b));
            return i13;
        }
        if (i12 == 1) {
            q2Var.d(i4, Long.valueOf(m(i10, bArr)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int iB = b(bArr, i10, ko1Var);
            int i14 = ko1Var.f9895a;
            if (i14 < 0) {
                throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iB) {
                throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                q2Var.d(i4, r0.f17593b);
            } else {
                q2Var.d(i4, r0.i(bArr, iB, i14));
            }
            return iB + i14;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new r1("Protocol message contained an invalid tag (zero).");
            }
            q2Var.d(i4, Integer.valueOf(k(i10, bArr)));
            return i10 + 4;
        }
        int i15 = (i4 & (-8)) | 4;
        q2 q2VarA = q2.a();
        int i16 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i16;
        if (i16 >= 100) {
            throw new r1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (i10 < i11) {
            int iB2 = b(bArr, i10, ko1Var);
            int i18 = ko1Var.f9895a;
            if (i18 == i15) {
                i17 = i18;
                i10 = iB2;
                break;
            }
            i10 = v(i18, bArr, iB2, i11, q2VarA, ko1Var);
            i17 = i18;
        }
        ko1Var.f9898d--;
        if (i10 > i11 || i17 != i15) {
            throw new r1("Failed to parse the message.");
        }
        q2Var.d(i4, q2VarA);
        return i10;
    }

    public static int w(int i4, byte[] bArr, int i10, int i11, ko1 ko1Var) throws r1 {
        if ((i4 >>> 3) == 0) {
            throw new r1("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i4 & 7;
        if (i12 == 0) {
            return i(bArr, i10, ko1Var);
        }
        if (i12 == 1) {
            return i10 + 8;
        }
        if (i12 == 2) {
            return b(bArr, i10, ko1Var) + ko1Var.f9895a;
        }
        if (i12 != 3) {
            if (i12 == 5) {
                return i10 + 4;
            }
            throw new r1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = (i4 & (-8)) | 4;
        int i14 = 0;
        while (i10 < i11) {
            i10 = b(bArr, i10, ko1Var);
            i14 = ko1Var.f9895a;
            if (i14 == i13) {
                break;
            }
            i10 = w(i14, bArr, i10, i11, ko1Var);
        }
        if (i10 > i11 || i14 != i13) {
            throw new r1("Failed to parse the message.");
        }
        return i10;
    }
}
