package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mt1 implements rt1, jt1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f10686c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile rt1 f10687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f10688b = f10686c;

    public mt1(rt1 rt1Var) {
        this.f10687a = rt1Var;
    }

    public static mt1 a(rt1 rt1Var) {
        return rt1Var instanceof mt1 ? (mt1) rt1Var : new mt1(rt1Var);
    }

    public static jt1 b(rt1 rt1Var) {
        if (rt1Var instanceof jt1) {
            return (jt1) rt1Var;
        }
        rt1Var.getClass();
        return new mt1(rt1Var);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        Object obj = this.f10688b;
        Object obj2 = f10686c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.f10688b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objZzb = this.f10687a.zzb();
                Object obj4 = this.f10688b;
                if (obj4 != obj2 && obj4 != objZzb) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objZzb + ". This is likely due to a circular dependency.");
                }
                this.f10688b = objZzb;
                this.f10687a = null;
                return objZzb;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
