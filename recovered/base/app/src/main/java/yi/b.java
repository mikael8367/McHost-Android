package yi;

import cj.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bj.a f36792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36794c;

    public b(c cVar) {
        bj.a aVar = cVar.f5522a;
        String str = cVar.f5520d;
        int i4 = cVar.f5519c;
        this.f36792a = aVar;
        this.f36793b = str;
        this.f36794c = i4;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append(b.class.getName());
        sb2.append(" (type=");
        sb2.append(x8.b.h(this.f36794c));
        sb2.append(", value=");
        return l.c.n(sb2, this.f36793b, ")>");
    }
}
