package com.google.android.gms.internal.play_billing;

import cf.hj;
import com.google.android.gms.internal.ads.qa1;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 extends z0 implements w0 {
    public static final hj C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f18064d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final qa1 f18065e = new qa1(y0.class, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f18066f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f18067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile j0 f18068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile o0 f18069c;

    static {
        boolean z2;
        hj m0Var;
        Throwable th2;
        Throwable th3;
        try {
            z2 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z2 = false;
        }
        f18066f = z2;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th4 = null;
        if (property == null || property.contains("Android")) {
            try {
                m0Var = new n0();
            } catch (Error | Exception e10) {
                try {
                    m0Var = new l0();
                } catch (Error | Exception e11) {
                    th4 = e11;
                    m0Var = new m0();
                }
                th2 = th4;
                th3 = e10;
            }
        } else {
            try {
                m0Var = new l0();
            } catch (NoClassDefFoundError unused2) {
                m0Var = new m0();
            }
        }
        th2 = null;
        th3 = null;
        C = m0Var;
        if (th2 != null) {
            qa1 qa1Var = f18065e;
            Logger loggerA = qa1Var.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            qa1Var.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    public final void c(o0 o0Var) {
        o0Var.f18059a = null;
        while (true) {
            o0 o0Var2 = this.f18069c;
            if (o0Var2 != o0.f18058c) {
                o0 o0Var3 = null;
                while (o0Var2 != null) {
                    o0 o0Var4 = o0Var2.f18060b;
                    if (o0Var2.f18059a != null) {
                        o0Var3 = o0Var2;
                    } else if (o0Var3 != null) {
                        o0Var3.f18060b = o0Var4;
                        if (o0Var3.f18059a == null) {
                        }
                    } else if (!C.E(this, o0Var2, o0Var4)) {
                    }
                    o0Var2 = o0Var4;
                }
                return;
            }
            return;
        }
    }
}
