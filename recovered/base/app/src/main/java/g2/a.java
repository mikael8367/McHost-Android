package g2;

import cf.l3;
import com.google.android.gms.internal.ads.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.g f21820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21821b;

    public a(a2.g gVar, int i4) {
        this.f21820a = gVar;
        this.f21821b = i4;
    }

    @Override // g2.j
    public final void a(b2 b2Var) {
        int i4 = b2Var.f6414d;
        a2.g gVar = this.f21820a;
        if (i4 != -1) {
            b2Var.d(i4, b2Var.f6415e, gVar.f79a);
        } else {
            b2Var.d(b2Var.f6412b, b2Var.f6413c, gVar.f79a);
        }
        int i10 = b2Var.f6412b;
        int i11 = b2Var.f6413c;
        int i12 = i10 == i11 ? i11 : -1;
        int i13 = this.f21821b;
        int iN = l3.n(i13 > 0 ? (i12 + i13) - 1 : (i12 + i13) - gVar.f79a.length(), 0, ((bi.b) b2Var.f6416f).c());
        b2Var.f(iN, iN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.m.a(this.f21820a.f79a, aVar.f21820a.f79a) && this.f21821b == aVar.f21821b;
    }

    public final int hashCode() {
        return (this.f21820a.f79a.hashCode() * 31) + this.f21821b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommitTextCommand(text='");
        sb2.append(this.f21820a.f79a);
        sb2.append("', newCursorPosition=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f21821b, ')');
    }

    public a(String str, int i4) {
        this(new a2.g(6, str, null), i4);
    }
}
