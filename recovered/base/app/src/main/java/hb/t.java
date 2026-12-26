package hb;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import com.google.android.gms.internal.ads.c10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kb.b1;
import kb.f1;
import kb.g1;
import kb.x0;
import kb.y0;
import kb.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f23333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f23334g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f23336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c10 f23337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.f f23338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.consent_sdk.d f23339e;

    static {
        HashMap map = new HashMap();
        f23333f = map;
        a4.a.o(5, map, "armeabi", 6, "armeabi-v7a");
        a4.a.o(9, map, "arm64-v8a", 0, "x86");
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        f23334g = "Crashlytics Android SDK/20.1.1";
    }

    public t(Context context, z zVar, c10 c10Var, com.google.android.gms.internal.p000firebaseauthapi.f fVar, com.google.android.gms.internal.consent_sdk.d dVar) {
        this.f23335a = context;
        this.f23336b = zVar;
        this.f23337c = c10Var;
        this.f23338d = fVar;
        this.f23339e = dVar;
    }

    public static y0 c(ic.v vVar, int i4) {
        String str = (String) vVar.f23814c;
        String str2 = (String) vVar.f23813b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) vVar.f23815d;
        int i10 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        ic.v vVar2 = (ic.v) vVar.f23816e;
        if (i4 >= 8) {
            ic.v vVar3 = vVar2;
            while (vVar3 != null) {
                vVar3 = (ic.v) vVar3.f23816e;
                i10++;
            }
        }
        int i11 = i10;
        List listD = d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        byte b10 = (byte) (0 | 1);
        y0 y0VarC = null;
        if (vVar2 != null && i11 == 0) {
            y0VarC = c(vVar2, i4 + 1);
        }
        if (b10 == 1) {
            return new y0(str, str2, listD, y0VarC, i11);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i4) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            b1 b1Var = new b1();
            b1Var.f25562e = i4;
            b1Var.f25563f = (byte) (b1Var.f25563f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            b1Var.f25558a = jMax;
            byte b10 = (byte) (b1Var.f25563f | 1);
            b1Var.f25563f = b10;
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            b1Var.f25559b = str;
            b1Var.f25560c = fileName;
            b1Var.f25561d = lineNumber;
            b1Var.f25563f = (byte) (b10 | 2);
            arrayList.add(b1Var.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static z0 e() {
        byte b10 = (byte) 1;
        if (b10 == 1) {
            return new z0(0L, "0", "0");
        }
        StringBuilder sb2 = new StringBuilder();
        if (b10 == 0) {
            sb2.append(" address");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }

    public final List a() {
        byte b10 = (byte) (((byte) (0 | 1)) | 2);
        c10 c10Var = this.f23337c;
        String str = (String) c10Var.f6749e;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        String str2 = (String) c10Var.f6746b;
        if (b10 == 3) {
            return Collections.singletonList(new x0(0L, 0L, str, str2));
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" baseAddress");
        }
        if ((b10 & 2) == 0) {
            sb2.append(" size");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    public final g1 b(int i4) {
        boolean z2;
        Float fValueOf;
        int i10;
        long j;
        Context context = this.f23335a;
        boolean z8 = false;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                z2 = intExtra != -1 && (intExtra == 2 || intExtra == 5);
                try {
                    int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                    if (intExtra2 != -1 && intExtra3 != -1) {
                        fValueOf = Float.valueOf(intExtra2 / intExtra3);
                    }
                } catch (IllegalStateException e10) {
                    e = e10;
                    Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                }
                Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.doubleValue()) : null;
                if (z2 || fValueOf == null) {
                    i10 = 1;
                } else {
                    i10 = ((double) fValueOf.floatValue()) < 0.99d ? 2 : 3;
                }
                if (!f.g() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z8 = true;
                }
                long jA = f.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = jA - memoryInfo.availMem;
                if (j <= 0) {
                    j = 0;
                }
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                long blockSize = statFs.getBlockSize();
                long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
                f1 f1Var = new f1();
                f1Var.f25640a = dValueOf;
                f1Var.f25641b = i10;
                byte b10 = (byte) (f1Var.f25646g | 1);
                f1Var.f25642c = z8;
                f1Var.f25643d = i4;
                f1Var.f25644e = j;
                f1Var.f25645f = blockCount;
                f1Var.f25646g = (byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16);
                return f1Var.a();
            }
            z2 = false;
        } catch (IllegalStateException e11) {
            e = e11;
            z2 = false;
        }
        fValueOf = null;
        if (fValueOf != null) {
        }
        if (z2) {
            i10 = 1;
        } else {
            i10 = 1;
        }
        if (!f.g()) {
            z8 = true;
        }
        long jA2 = f.a(context);
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
        j = jA2 - memoryInfo2.availMem;
        if (j <= 0) {
            j = 0;
        }
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize2 = statFs2.getBlockSize();
        long blockCount2 = (((long) statFs2.getBlockCount()) * blockSize2) - (blockSize2 * ((long) statFs2.getAvailableBlocks()));
        f1 f1Var2 = new f1();
        f1Var2.f25640a = dValueOf;
        f1Var2.f25641b = i10;
        byte b11 = (byte) (f1Var2.f25646g | 1);
        f1Var2.f25642c = z8;
        f1Var2.f25643d = i4;
        f1Var2.f25644e = j;
        f1Var2.f25645f = blockCount2;
        f1Var2.f25646g = (byte) (((byte) (((byte) (((byte) (b11 | 2)) | 4)) | 8)) | 16);
        return f1Var2.a();
    }
}
