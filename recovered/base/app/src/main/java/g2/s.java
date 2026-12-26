package g2;

import cf.l3;
import com.google.android.gms.internal.ads.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.g f21868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21869b;

    public s(String str, int i4) {
        this.f21868a = new a2.g(6, str, null);
        this.f21869b = i4;
    }

    @Override // g2.j
    public final void a(b2 b2Var) {
        int i4 = b2Var.f6414d;
        a2.g gVar = this.f21868a;
        if (i4 != -1) {
            int i10 = b2Var.f6415e;
            String str = gVar.f79a;
            String str2 = gVar.f79a;
            b2Var.d(i4, i10, str);
            if (str2.length() > 0) {
                b2Var.e(i4, str2.length() + i4);
            }
        } else {
            int i11 = b2Var.f6412b;
            int i12 = b2Var.f6413c;
            String str3 = gVar.f79a;
            String str4 = gVar.f79a;
            b2Var.d(i11, i12, str3);
            if (str4.length() > 0) {
                b2Var.e(i11, str4.length() + i11);
            }
        }
        int i13 = b2Var.f6412b;
        int i14 = b2Var.f6413c;
        int i15 = i13 == i14 ? i14 : -1;
        int i16 = this.f21869b;
        int iN = l3.n(i16 > 0 ? (i15 + i16) - 1 : (i15 + i16) - gVar.f79a.length(), 0, ((bi.b) b2Var.f6416f).c());
        b2Var.f(iN, iN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.m.a(this.f21868a.f79a, sVar.f21868a.f79a) && this.f21869b == sVar.f21869b;
    }

    public final int hashCode() {
        return (this.f21868a.f79a.hashCode() * 31) + this.f21869b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text='");
        sb2.append(this.f21868a.f79a);
        sb2.append("', newCursorPosition=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f21869b, ')');
    }
}
