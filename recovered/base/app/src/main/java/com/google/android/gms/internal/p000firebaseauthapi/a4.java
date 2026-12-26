package com.google.android.gms.internal.p000firebaseauthapi;

import a4.a;
import java.util.Objects;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e3 f16198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e3 f16199f;

    public a4(int i4, int i10, int i11, int i12, e3 e3Var, e3 e3Var2) {
        this.f16194a = i4;
        this.f16195b = i10;
        this.f16196c = i11;
        this.f16197d = i12;
        this.f16198e = e3Var;
        this.f16199f = e3Var2;
    }

    public static n b() {
        n nVar = new n();
        nVar.f34143a = null;
        nVar.f34144b = null;
        nVar.f34145c = null;
        nVar.f34146d = null;
        nVar.f34147e = null;
        nVar.f34148f = e3.I;
        return nVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16198e != e3.I;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) obj;
        return a4Var.f16194a == this.f16194a && a4Var.f16195b == this.f16195b && a4Var.f16196c == this.f16196c && a4Var.f16197d == this.f16197d && a4Var.f16198e == this.f16198e && a4Var.f16199f == this.f16199f;
    }

    public final int hashCode() {
        return Objects.hash(a4.class, Integer.valueOf(this.f16194a), Integer.valueOf(this.f16195b), Integer.valueOf(this.f16196c), Integer.valueOf(this.f16197d), this.f16198e, this.f16199f);
    }

    public final String toString() {
        StringBuilder sbL = a.l("AesCtrHmacAead Parameters (variant: ", String.valueOf(this.f16198e), ", hashType: ", String.valueOf(this.f16199f), ", ");
        sbL.append(this.f16196c);
        sbL.append("-byte IV, and ");
        sbL.append(this.f16197d);
        sbL.append("-byte tags, and ");
        sbL.append(this.f16194a);
        sbL.append("-byte AES key, and ");
        sbL.append(this.f16195b);
        sbL.append("-byte HMAC key)");
        return sbL.toString();
    }
}
