package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o91 extends eb1 implements ListenableFuture {
    public static final s80 C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f11247d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final qa1 f11248e = new qa1(g91.class, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f11249f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f11250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile d91 f11251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile n91 f11252c;

    static {
        boolean z2;
        s80 i91Var;
        Throwable th2;
        Throwable th3;
        try {
            z2 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z2 = false;
        }
        f11249f = z2;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th4 = null;
        if (property == null || property.contains("Android")) {
            try {
                i91Var = new m91();
            } catch (Error | Exception e10) {
                try {
                    i91Var = new h91();
                } catch (Error | Exception e11) {
                    th4 = e11;
                    i91Var = new i91();
                }
                th2 = th4;
                th3 = e10;
            }
        } else {
            try {
                i91Var = new h91();
            } catch (NoClassDefFoundError unused2) {
                i91Var = new i91();
            }
        }
        th2 = null;
        th3 = null;
        C = i91Var;
        if (th2 != null) {
            qa1 qa1Var = f11248e;
            Logger loggerA = qa1Var.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            qa1Var.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    public final void c(n91 n91Var) {
        n91Var.f10818a = null;
        while (true) {
            n91 n91Var2 = this.f11252c;
            if (n91Var2 != n91.f10817c) {
                n91 n91Var3 = null;
                while (n91Var2 != null) {
                    n91 n91Var4 = n91Var2.f10819b;
                    if (n91Var2.f10818a != null) {
                        n91Var3 = n91Var2;
                    } else if (n91Var3 != null) {
                        n91Var3.f10819b = n91Var4;
                        if (n91Var3.f10818a == null) {
                        }
                    } else if (!C.J(this, n91Var2, n91Var4)) {
                    }
                    n91Var2 = n91Var4;
                }
                return;
            }
            return;
        }
    }
}
