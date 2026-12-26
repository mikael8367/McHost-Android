package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k51 implements Serializable, j51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient n51 f9692a = new n51();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j51 f9693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile transient boolean f9694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object f9695d;

    public k51(j51 j51Var) {
        this.f9693b = j51Var;
    }

    public final String toString() {
        Object objJ;
        if (this.f9694c) {
            String strValueOf = String.valueOf(this.f9695d);
            objJ = a4.a.j(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        } else {
            objJ = this.f9693b;
        }
        String string = objJ.toString();
        return a4.a.j(new StringBuilder(string.length() + 19), "Suppliers.memoize(", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public final Object mo48zza() {
        if (!this.f9694c) {
            synchronized (this.f9692a) {
                try {
                    if (!this.f9694c) {
                        Object objMo48zza = this.f9693b.mo48zza();
                        this.f9695d = objMo48zza;
                        this.f9694c = true;
                        return objMo48zza;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f9695d;
    }
}
