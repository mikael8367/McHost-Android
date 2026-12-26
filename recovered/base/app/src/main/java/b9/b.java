package b9;

import android.app.AppOpsManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import android.util.Base64;
import android.util.Log;
import b4.n;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import v8.i;
import v8.j;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f2198a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f2199b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f2200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f2201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f2202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f2203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f2204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Boolean f2205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f2206i;
    public static int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Boolean f2207k;

    public static void a(Context context, Throwable th2) {
        try {
            z.h(context);
        } catch (Exception e10) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e10);
        }
    }

    public static String b(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i4 = 0;
        for (byte b10 : bArr) {
            char[] cArr2 = f2199b;
            cArr[i4] = cArr2[(b10 & 255) >>> 4];
            cArr[i4 + 1] = cArr2[b10 & 15];
            i4 += 2;
        }
        return new String(cArr);
    }

    public static String c(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = (bArr[i4] & 240) >>> 4;
            char[] cArr = f2198a;
            sb2.append(cArr[i10]);
            sb2.append(cArr[bArr[i4] & 15]);
        }
        return sb2.toString();
    }

    public static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long e(InputStream inputStream, OutputStream outputStream, boolean z2) {
        byte[] bArr = new byte[1024];
        long j10 = 0;
        while (true) {
            try {
                int i4 = inputStream.read(bArr, 0, 1024);
                if (i4 == -1) {
                    break;
                }
                j10 += (long) i4;
                outputStream.write(bArr, 0, i4);
            } catch (Throwable th2) {
                if (z2) {
                    d(inputStream);
                    d(outputStream);
                }
                throw th2;
            }
        }
        if (z2) {
            d(inputStream);
            d(outputStream);
        }
        return j10;
    }

    public static String f(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }

    public static String g() throws Throwable {
        BufferedReader bufferedReader;
        if (f2206i == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f2206i = Application.getProcessName();
            } else {
                int iMyPid = j;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    j = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                        sb2.append("/proc/");
                        sb2.append(iMyPid);
                        sb2.append("/cmdline");
                        String string = sb2.toString();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(string));
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            try {
                                String line = bufferedReader.readLine();
                                z.h(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader2 = bufferedReader;
                                d(bufferedReader2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                    } catch (IOException unused2) {
                        bufferedReader = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    d(bufferedReader);
                }
                f2206i = strTrim;
            }
        }
        return f2206i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    public static byte[] h(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo packageInfoC = d9.b.a(context).c(64, str);
        Signature[] signatureArr = packageInfoC.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            for (int i4 = 0; i4 < 2; i4++) {
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        if (messageDigest != null) {
                            return messageDigest.digest(packageInfoC.signatures[0].toByteArray());
                        }
                    }
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            messageDigest = null;
            if (messageDigest != null) {
                return messageDigest.digest(packageInfoC.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean j(Context context, int i4) {
        if (o(i4, context, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                j jVarA = j.a(context);
                jVarA.getClass();
                if (packageInfo != null) {
                    if (!j.d(packageInfo, false)) {
                        if (j.d(packageInfo, true)) {
                            if (!i.a((Context) jVarA.f34217a)) {
                                Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                            }
                        }
                    }
                    return true;
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static boolean k(Context context) {
        if (f2202e == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean z2 = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services")) {
                z2 = true;
            }
            f2202e = Boolean.valueOf(z2);
        }
        return f2202e.booleanValue();
    }

    public static boolean l(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f2200c == null) {
            f2200c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f2200c.booleanValue();
        return p(context) && i();
    }

    public static List m(Object... objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? Collections.unmodifiableList(Arrays.asList(objArr)) : Collections.singletonList(objArr[0]);
        }
        return Collections.EMPTY_LIST;
    }

    public static byte[] n(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("Hex string has odd number of characters");
        }
        byte[] bArr = new byte[length / 2];
        int i4 = 0;
        while (i4 < length) {
            int i10 = i4 + 2;
            bArr[i4 / 2] = (byte) Integer.parseInt(str.substring(i4, i10), 16);
            i4 = i10;
        }
        return bArr;
    }

    public static boolean o(int i4, Context context, String str) {
        n nVarA = d9.b.a(context);
        nVarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) nVarA.f1976a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i4, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static boolean p(Context context) {
        if (f2201d == null) {
            f2201d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f2201d.booleanValue();
    }
}
