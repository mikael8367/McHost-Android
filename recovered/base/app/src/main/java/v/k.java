package v;

import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0.i f33748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ug.m f33749b;

    public k(a0.i iVar, ug.m mVar) {
        this.f33748a = iVar;
        this.f33749b = mVar;
    }

    public final String toString() {
        String strO;
        ug.m mVar = this.f33749b;
        ug.b0 b0Var = (ug.b0) mVar.f33575e.get(ug.b0.f33515b);
        String str = b0Var != null ? b0Var.f33516a : null;
        StringBuilder sb2 = new StringBuilder("Request@");
        int iHashCode = hashCode();
        l3.i(16);
        String string = Integer.toString(iHashCode, 16);
        kotlin.jvm.internal.m.e(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        if (str == null || (strO = s.f0.o("[", str, "](")) == null) {
            strO = "(";
        }
        sb2.append(strO);
        sb2.append("currentBounds()=");
        sb2.append(this.f33748a.invoke());
        sb2.append(", continuation=");
        sb2.append(mVar);
        sb2.append(')');
        return sb2.toString();
    }
}
