package sh;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f32213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n0 f32215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z0 f32217e;

    public b(h hVar, int i4, n0 n0Var) {
        this(hVar, i4, n0Var, u0.f32297a);
    }

    public boolean a(b bVar) {
        if (this != bVar) {
            if (bVar != null && this.f32213a.f32249b == bVar.f32213a.f32249b && this.f32214b == bVar.f32214b && Objects.equals(this.f32215c, bVar.f32215c) && this.f32217e.equals(bVar.f32217e)) {
                if (((this.f32216d & 1073741824) != 0) == ((bVar.f32216d & 1073741824) != 0)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return a((b) obj);
        }
        return false;
    }

    public int hashCode() {
        return cf.v.y(cf.v.Q(cf.v.Q(cf.v.P(cf.v.P(7, this.f32213a.f32249b), this.f32214b), this.f32215c), this.f32217e), 4);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f32213a);
        sb2.append(",");
        sb2.append(this.f32214b);
        if (this.f32215c != null) {
            sb2.append(",[");
            sb2.append(this.f32215c.toString());
            sb2.append("]");
        }
        z0 z0Var = this.f32217e;
        if (z0Var != null && z0Var != u0.f32297a) {
            sb2.append(",");
            sb2.append(z0Var);
        }
        if ((this.f32216d & (-1073741825)) > 0) {
            sb2.append(",up=");
            sb2.append(this.f32216d & (-1073741825));
        }
        sb2.append(')');
        return sb2.toString();
    }

    public b(h hVar, int i4, n0 n0Var, z0 z0Var) {
        this.f32213a = hVar;
        this.f32214b = i4;
        this.f32215c = n0Var;
        this.f32217e = z0Var;
    }

    public b(b bVar, h hVar, n0 n0Var, z0 z0Var) {
        this.f32213a = hVar;
        this.f32214b = bVar.f32214b;
        this.f32215c = n0Var;
        this.f32217e = z0Var;
        this.f32216d = bVar.f32216d;
    }
}
