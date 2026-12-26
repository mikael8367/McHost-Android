package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e51 extends a51 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7562a;

    public e51(Object obj) {
        this.f7562a = obj;
    }

    @Override // com.google.android.gms.internal.ads.a51
    public final Object a() {
        return this.f7562a;
    }

    @Override // com.google.android.gms.internal.ads.a51
    public final a51 b(y41 y41Var) {
        Object objApply = y41Var.apply(this.f7562a);
        iz.Q(objApply, "the Function passed to Optional.transform() must not return null.");
        return new e51(objApply);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e51) {
            return this.f7562a.equals(((e51) obj).f7562a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7562a.hashCode() + 1502476572;
    }

    public final String toString() {
        String string = this.f7562a.toString();
        return a4.a.j(new StringBuilder(string.length() + 13), "Optional.of(", string, ")");
    }
}
