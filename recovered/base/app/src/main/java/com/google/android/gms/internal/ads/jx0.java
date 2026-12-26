package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jx0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f9528h = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kx0 f9530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kw0 f9531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final iw0 f9532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public hx0 f9534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f9535g = new Object();

    public jx0(Context context, kx0 kx0Var, kw0 kw0Var, iw0 iw0Var, boolean z2) {
        this.f9529a = context;
        this.f9530b = kx0Var;
        this.f9531c = kw0Var;
        this.f9532d = iw0Var;
        this.f9533e = z2;
    }

    public final boolean a(ex0 ex0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                hx0 hx0Var = new hx0(c(ex0Var).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.f9529a, "msa-r", ex0Var.a(), null, new Bundle(), 2), ex0Var, this.f9530b, this.f9531c, this.f9533e);
                if (!hx0Var.i()) {
                    throw new ix0(4000, "init failed");
                }
                int iL = hx0Var.l();
                if (iL != 0) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iL).length() + 4);
                    sb2.append("ci: ");
                    sb2.append(iL);
                    throw new ix0(4001, sb2.toString());
                }
                synchronized (this.f9535g) {
                    hx0 hx0Var2 = this.f9534f;
                    if (hx0Var2 != null) {
                        try {
                            hx0Var2.j();
                        } catch (ix0 e10) {
                            this.f9531c.c(e10.f9199a, -1L, e10);
                        }
                        this.f9534f = hx0Var;
                    } else {
                        this.f9534f = hx0Var;
                    }
                    throw th;
                }
                this.f9531c.b(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e11) {
                throw new ix0(2004, e11);
            }
        } catch (ix0 e12) {
            this.f9531c.c(e12.f9199a, System.currentTimeMillis() - jCurrentTimeMillis, e12);
            return false;
        } catch (Exception e13) {
            this.f9531c.c(4010, System.currentTimeMillis() - jCurrentTimeMillis, e13);
            return false;
        }
    }

    public final hx0 b() {
        hx0 hx0Var;
        synchronized (this.f9535g) {
            hx0Var = this.f9534f;
        }
        return hx0Var;
    }

    public final synchronized Class c(ex0 ex0Var) {
        try {
            rh rhVar = ex0Var.f7757a;
            if (rhVar == null) {
                throw new ix0(4010, "mc");
            }
            String strZ = rhVar.z();
            HashMap map = f9528h;
            Class cls = (Class) map.get(strZ);
            if (cls != null) {
                return cls;
            }
            try {
                iw0 iw0Var = this.f9532d;
                File file = ex0Var.f7758b;
                iw0Var.getClass();
                if (!iw0.a(file)) {
                    throw new ix0(2026, "VM did not pass signature verification");
                }
                try {
                    File file2 = ex0Var.f7759c;
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(ex0Var.f7758b.getAbsolutePath(), file2.getAbsolutePath(), null, this.f9529a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strZ, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e10) {
                    e = e10;
                    throw new ix0(2008, e);
                } catch (IllegalArgumentException e11) {
                    e = e11;
                    throw new ix0(2008, e);
                } catch (SecurityException e12) {
                    e = e12;
                    throw new ix0(2008, e);
                }
            } catch (GeneralSecurityException e13) {
                throw new ix0(2026, e13);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
