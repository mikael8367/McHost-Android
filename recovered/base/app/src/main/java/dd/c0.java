package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final b0 Companion = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19541b;

    public /* synthetic */ c0(int i4, int i10, String str) {
        if (3 != (i4 & 3)) {
            jh.k.a(i4, 3, a0.f19525a.i());
            throw null;
        }
        this.f19540a = i10;
        this.f19541b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f19540a == c0Var.f19540a && kotlin.jvm.internal.m.a(this.f19541b, c0Var.f19541b);
    }

    public final int hashCode() {
        return this.f19541b.hashCode() + (Integer.hashCode(this.f19540a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessData(pid=");
        sb2.append(this.f19540a);
        sb2.append(", uuid=");
        return l.c.m(sb2, this.f19541b, ')');
    }

    public c0(int i4, String uuid) {
        kotlin.jvm.internal.m.f(uuid, "uuid");
        this.f19540a = i4;
        this.f19541b = uuid;
    }
}
