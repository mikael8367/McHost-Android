package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ic f17720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.ads.q3 f17721b;

    public vc(ic icVar, com.google.android.gms.internal.ads.q3 q3Var) {
        this.f17720a = icVar;
        this.f17721b = q3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vc) {
            vc vcVar = (vc) obj;
            ic icVar = vcVar.f17720a;
            ic icVar2 = this.f17720a;
            if (icVar2 != null ? icVar2.equals(icVar) : icVar == null) {
                if (this.f17721b.equals(vcVar.f17721b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ic icVar = this.f17720a;
        return (((icVar == null ? 0 : icVar.hashCode()) ^ 1000003) * 1000003) ^ this.f17721b.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f17720a);
        String string = this.f17721b.toString();
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 52 + string.length() + 1);
        a4.a.u(sb2, "SnapshotBlobAndResult{snapshotBlob=", strValueOf, ", snapshotResult=", string);
        sb2.append("}");
        return sb2.toString();
    }
}
