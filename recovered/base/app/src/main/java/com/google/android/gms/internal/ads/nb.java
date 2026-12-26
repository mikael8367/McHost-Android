package com.google.android.gms.internal.ads;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class nb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10833a = Log.isLoggable("Volley", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f10834b = nb.class.getName();

    public static void a(String str, Object... objArr) {
        if (f10833a) {
            Log.v("Volley", d(str, objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        Log.d("Volley", d(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e("Volley", d(str, objArr));
    }

    public static String d(String str, Object... objArr) {
        String strJ;
        String str2 = String.format(Locale.US, str, objArr);
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i4 = 2; i4 < stackTrace.length; i4++) {
            if (!stackTrace[i4].getClassName().equals(f10834b)) {
                String className = stackTrace[i4].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1);
                String methodName = stackTrace[i4].getMethodName();
                strJ = a4.a.j(new StringBuilder(s.f0.h(1, strSubstring2) + String.valueOf(methodName).length()), strSubstring2, ".", methodName);
                Locale locale = Locale.US;
                long id2 = Thread.currentThread().getId();
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(id2);
                sb2.append("] ");
                sb2.append(strJ);
                return l.c.n(sb2, ": ", str2);
            }
        }
        strJ = "<unknown>";
        Locale locale2 = Locale.US;
        long id3 = Thread.currentThread().getId();
        StringBuilder sb3 = new StringBuilder("[");
        sb3.append(id3);
        sb3.append("] ");
        sb3.append(strJ);
        return l.c.n(sb3, ": ", str2);
    }
}
