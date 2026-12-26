package hj;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {
    public List j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f23476k;

    public c(i iVar, boolean z2, List list, bj.a aVar, xi.a aVar2) {
        super(iVar, aVar, null);
        this.f23476k = false;
        if (list == null) {
            throw new NullPointerException("value in a Node is required.");
        }
        this.j = list;
        this.f23485i = z2;
    }

    @Override // hj.d
    public final e a() {
        return e.f23488c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (f fVar : this.j) {
            sb2.append("{ key=");
            sb2.append(fVar.f23491a);
            sb2.append("; value=");
            d dVar = fVar.f23492b;
            if (dVar instanceof b) {
                sb2.append(System.identityHashCode(dVar));
            } else {
                sb2.append(fVar);
            }
            sb2.append(" }");
        }
        return "<" + c.class.getName() + " (tag=" + this.f23477a + ", values=" + sb2.toString() + ")>";
    }
}
