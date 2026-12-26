package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b7 implements d7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f15898c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile c7 f15899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f15900b;

    /* JADX WARN: Multi-variable type inference failed */
    public static b7 a(c7 c7Var) {
        if (c7Var instanceof b7) {
            return (b7) c7Var;
        }
        b7 b7Var = new b7();
        b7Var.f15900b = f15898c;
        b7Var.f15899a = c7Var;
        return b7Var;
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public final Object zzb() {
        Object obj = this.f15900b;
        Object obj2 = f15898c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.f15900b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objZzb = this.f15899a.zzb();
                Object obj4 = this.f15900b;
                if (obj4 != obj2 && obj4 != objZzb) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objZzb + ". This is likely due to a circular dependency.");
                }
                this.f15900b = objZzb;
                this.f15899a = null;
                return objZzb;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
