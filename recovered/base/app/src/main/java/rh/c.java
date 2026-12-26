package rh;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Serializable {
    public int C;
    public int D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public uh.f f31641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f31642f;

    public final String a() {
        int i4;
        String str = this.f31642f;
        if (str != null) {
            return str;
        }
        b bVar = (b) this.f31641e.f33641b;
        if (bVar == null) {
            return null;
        }
        int i10 = bVar.f31633a;
        int i11 = this.D;
        return (i11 >= i10 || (i4 = this.E) >= i10) ? "<EOF>" : bVar.b(uh.c.a(i11, i4));
    }

    public final String toString() {
        int i4 = this.f31637a;
        int i10 = this.f31640d;
        String strE = i10 > 0 ? l.c.e(i10, ",channel=") : "";
        String strA = a();
        String strReplace = strA != null ? strA.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") : "<no text>";
        String strValueOf = String.valueOf(i4);
        StringBuilder sb2 = new StringBuilder("[@");
        sb2.append(this.C);
        sb2.append(",");
        sb2.append(this.D);
        sb2.append(":");
        l.c.u(sb2, this.E, "='", strReplace, "',<");
        a4.a.u(sb2, strValueOf, ">", strE, ",");
        sb2.append(this.f31638b);
        sb2.append(":");
        return l.c.f(this.f31639c, "]", sb2);
    }
}
