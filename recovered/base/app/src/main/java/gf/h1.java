package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22449d;

    public /* synthetic */ h1() {
        this("", null, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f22446a == h1Var.f22446a && kotlin.jvm.internal.m.a(this.f22447b, h1Var.f22447b) && kotlin.jvm.internal.m.a(this.f22448c, h1Var.f22448c) && this.f22449d == h1Var.f22449d;
    }

    public final int hashCode() {
        int iD = com.google.android.recaptcha.internal.a.d(Boolean.hashCode(this.f22446a) * 31, 31, this.f22447b);
        String str = this.f22448c;
        return Boolean.hashCode(this.f22449d) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WebPanelState(on=");
        sb2.append(this.f22446a);
        sb2.append(", code=");
        sb2.append(this.f22447b);
        sb2.append(", address=");
        sb2.append(this.f22448c);
        sb2.append(", failed=");
        return l.c.o(sb2, this.f22449d, ')');
    }

    public h1(String str, String str2, boolean z2, boolean z8) {
        this.f22446a = z2;
        this.f22447b = str;
        this.f22448c = str2;
        this.f22449d = z8;
    }
}
