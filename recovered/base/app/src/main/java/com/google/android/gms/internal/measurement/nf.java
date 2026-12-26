package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uc f17496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0 f17497b;

    public nf(uc ucVar, x0 x0Var) {
        this.f17496a = ucVar;
        if (x0Var == null) {
            throw new NullPointerException("Null extensionRegistryLite");
        }
        this.f17497b = x0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nf)) {
            return false;
        }
        nf nfVar = (nf) obj;
        return this.f17496a.equals(nfVar.f17496a) && this.f17497b.equals(nfVar.f17497b);
    }

    public final int hashCode() {
        return ((this.f17496a.hashCode() ^ 1000003) * 1000003) ^ this.f17497b.hashCode();
    }

    public final String toString() {
        String string = this.f17496a.toString();
        int length = string.length();
        String string2 = this.f17497b.toString();
        StringBuilder sb2 = new StringBuilder(length + 53 + string2.length() + 1);
        a4.a.u(sb2, "ProtoSerializer{defaultValue=", string, ", extensionRegistryLite=", string2);
        sb2.append("}");
        return sb2.toString();
    }
}
