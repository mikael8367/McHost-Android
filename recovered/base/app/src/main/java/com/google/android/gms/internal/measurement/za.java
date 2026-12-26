package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Process;
import android.os.UserManager;
import android.system.Os;
import android.util.Log;
import com.google.android.gms.internal.ads.ur;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class za {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static UserManager f17856a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f17857b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f17858c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile ur f17859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile ur f17860e;

    public static IOException a(ne neVar, Uri uri, IOException iOException, String str) {
        try {
            af afVar = new af();
            afVar.f17053a = true;
            File file = (File) neVar.a(uri, afVar);
            if (!file.exists()) {
                return d(file, iOException, str);
            }
            if (file.isFile()) {
                if (file.canRead()) {
                    return file.canWrite() ? d(file, iOException, str) : d(file, iOException, str);
                }
                return file.canWrite() ? d(file, iOException, str) : d(file, iOException, str);
            }
            if (file.canRead()) {
                return file.canWrite() ? d(file, iOException, str) : d(file, iOException, str);
            }
            return file.canWrite() ? d(file, iOException, str) : d(file, iOException, str);
        } catch (IOException unused) {
            return new IOException(iOException);
        }
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str.concat(" must not be null"));
        }
    }

    public static x5 c(j1 j1Var, w7 w7Var, ArrayList arrayList, boolean z2) {
        x5 x5VarC;
        qg.f("reduce", 1, arrayList);
        qg.g(2, "reduce", arrayList);
        x5 x5VarE = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
        if (!(x5VarE instanceof l4)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (arrayList.size() == 2) {
            x5VarC = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
            if (x5VarC instanceof p2) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (j1Var.h() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            x5VarC = null;
        }
        l4 l4Var = (l4) x5VarE;
        int iH = j1Var.h();
        int i4 = z2 ? 0 : iH - 1;
        int i10 = z2 ? iH - 1 : 0;
        int i11 = true == z2 ? 1 : -1;
        if (x5VarC == null) {
            x5VarC = j1Var.j(i4);
            i4 += i11;
        }
        while ((i10 - i4) * i11 >= 0) {
            if (j1Var.l(i4)) {
                x5VarC = l4Var.c(w7Var, Arrays.asList(x5VarC, j1Var.j(i4), new k3(Double.valueOf(i4)), j1Var));
                if (x5VarC instanceof p2) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i4 += i11;
            } else {
                i4 += i11;
            }
        }
        return x5VarC;
    }

    public static IOException d(File file, IOException iOException, String str) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return f(file, iOException, str);
        }
        if (!parentFile.exists()) {
            return f(file, iOException, str);
        }
        if (parentFile.isDirectory()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str);
            }
            return parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str);
        }
        return parentFile.canWrite() ? f(file, iOException, str) : f(file, iOException, str);
    }

    public static j1 e(j1 j1Var, w7 w7Var, w5 w5Var, Boolean bool, Boolean bool2) {
        j1 j1Var2 = new j1();
        Iterator itG = j1Var.g();
        while (itG.hasNext()) {
            int iIntValue = ((Integer) itG.next()).intValue();
            if (j1Var.l(iIntValue)) {
                x5 x5VarC = w5Var.c(w7Var, Arrays.asList(j1Var.j(iIntValue), new k3(Double.valueOf(iIntValue)), j1Var));
                if (x5VarC.zze().equals(bool)) {
                    break;
                }
                if (bool2 == null || x5VarC.zze().equals(bool2)) {
                    j1Var2.k(iIntValue, x5VarC);
                }
            }
        }
        return j1Var2;
    }

    public static IOException f(File file, IOException iOException, String str) {
        String strConcat;
        try {
            Locale locale = Locale.US;
            String str2 = " canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + "] protoName[" + str + "]";
            StringBuilder sb2 = new StringBuilder(str2.length() + 16);
            sb2.append("Inoperable file:");
            sb2.append(str2);
            strConcat = sb2.toString();
            try {
                String str3 = " mode[" + Os.stat(file.getCanonicalPath()).st_mode + "]";
                StringBuilder sb3 = new StringBuilder(strConcat.length() + str3.length());
                sb3.append(strConcat);
                sb3.append(str3);
                strConcat = sb3.toString();
            } catch (Exception unused) {
            }
        } catch (IOException unused2) {
            strConcat = "Inoperable file:".concat(" failed");
        }
        return new IOException(strConcat, iOException);
    }

    public static final void g(Level level, Executor executor, Exception exc, String str, Object... objArr) {
        ya yaVar = new ya(level, exc, str, objArr, 1);
        int i4 = lg.f17431a;
        int i10 = 6;
        executor.execute(new androidx.room.n0(i10, new kotlin.jvm.internal.c0(), wf.a(), yaVar));
    }

    public static pa.r h(Context context, Callable callable, Executor executor) {
        m6 m6Var = new m6(callable, 9);
        if (i(context)) {
            pa.z0 z0Var = new pa.z0();
            z0Var.E = new pa.y0(z0Var, m6Var);
            executor.execute(z0Var);
            return z0Var;
        }
        pa.x0 x0Var = new pa.x0();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        ab.k kVar = new ab.k(atomicBoolean, context, x0Var, m6Var, executor);
        context.registerReceiver(kVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        if (!i(context) || !atomicBoolean.compareAndSet(false, true)) {
            x0Var.a(new ya(x0Var, atomicBoolean, context, kVar, 0), pa.d0.f29830a);
            return x0Var;
        }
        try {
            context.unregisterReceiver(kVar);
        } catch (IllegalArgumentException e10) {
            Log.w("DirectBootUtils", "Failed to unregister receiver", e10);
        }
        pa.z0 z0Var2 = new pa.z0();
        z0Var2.E = new pa.y0(z0Var2, m6Var);
        executor.execute(z0Var2);
        x0Var.p(z0Var2);
        return x0Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0050 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:19:0x0025, B:32:0x0050, B:33:0x0052, B:22:0x002b, B:24:0x0031, B:28:0x003e, B:30:0x004c), top: B:39:0x0009, inners: #0 }] */
    public static boolean i(Context context) {
        if (f17857b) {
            return true;
        }
        synchronized (za.class) {
            try {
                if (f17857b) {
                    return true;
                }
                int i4 = 1;
                while (true) {
                    boolean z2 = false;
                    if (i4 <= 2) {
                        if (f17856a == null) {
                            f17856a = (UserManager) context.getSystemService(UserManager.class);
                        }
                        UserManager userManager = f17856a;
                        if (userManager == null) {
                            z2 = true;
                        } else {
                            try {
                                if (userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle())) {
                                    z2 = true;
                                }
                            } catch (NullPointerException e10) {
                                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e10);
                                f17856a = null;
                                i4++;
                            }
                        }
                        if (z2) {
                            f17857b = true;
                        }
                        return z2;
                    }
                    if (z2) {
                        f17856a = null;
                    }
                    if (z2) {
                        f17857b = true;
                    }
                    return z2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
