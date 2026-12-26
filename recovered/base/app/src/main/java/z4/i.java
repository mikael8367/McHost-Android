package z4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import r2.m;
import x9.a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f36921a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f36922b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a0 f36923c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? g.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static a0 b() {
        a0 a0Var = new a0(26);
        f36923c = a0Var;
        f36921a.k(a0Var);
        return f36923c;
    }

    public static void c(Context context, boolean z2) {
        h hVarA;
        int i4;
        if (z2 || f36923c == null) {
            synchronized (f36922b) {
                if (!z2) {
                    try {
                        if (f36923c != null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 28 && i10 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i11 = 0;
                    boolean z8 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z10 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                hVarA = h.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            hVarA = null;
                        }
                        if (hVarA != null && hVarA.f36919c == jA && (i4 = hVarA.f36918b) != 2) {
                            i11 = i4;
                        } else if (z8) {
                            i11 = 1;
                        } else if (z10) {
                            i11 = 2;
                        }
                        if (z2 && z10 && i11 != 1) {
                            i11 = 2;
                        }
                        if (hVarA != null && hVarA.f36918b == 2 && i11 == 1 && length < hVarA.f36920d) {
                            i11 = 3;
                        }
                        h hVar = new h(1, i11, jA, length2);
                        if (hVarA == null || !hVarA.equals(hVar)) {
                            try {
                                hVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
