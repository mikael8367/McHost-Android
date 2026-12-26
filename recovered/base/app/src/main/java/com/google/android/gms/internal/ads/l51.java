package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l51 implements j51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n51 f10039a = new n51();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile j51 f10040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10041c;

    public l51(j51 j51Var) {
        this.f10040b = j51Var;
    }

    public final String toString() {
        Object objJ = this.f10040b;
        if (objJ == null) {
            String strValueOf = String.valueOf(this.f10041c);
            objJ = a4.a.j(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        }
        String string = objJ.toString();
        return a4.a.j(new StringBuilder(string.length() + 19), "Suppliers.memoize(", string, ")");
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public final Object mo48zza() {
        if (this.f10040b != null) {
            synchronized (this.f10039a) {
                try {
                    if (this.f10040b != null) {
                        Object objMo48zza = this.f10040b.mo48zza();
                        this.f10041c = objMo48zza;
                        this.f10040b = null;
                        return objMo48zza;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f10041c;
    }
}
