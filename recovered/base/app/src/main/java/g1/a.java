package g1;

import af.x2;
import cf.e1;
import d1.f;
import d1.m;
import f1.d;
import m2.i;
import m2.k;
import s.f0;
import s1.h0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public final long C;
    public final long D;
    public int E = 1;
    public final long F;
    public float G;
    public m H;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f21814f;

    public a(f fVar, long j, long j10) {
        int i4;
        int i10;
        this.f21814f = fVar;
        this.C = j;
        this.D = j10;
        int i11 = i.f28111c;
        if (((int) (j >> 32)) < 0 || ((int) (j & 4294967295L)) < 0 || (i4 = (int) (j10 >> 32)) < 0 || (i10 = (int) (j10 & 4294967295L)) < 0 || i4 > fVar.f19301a.getWidth() || i10 > fVar.f19301a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.F = j10;
        this.G = 1.0f;
    }

    @Override // g1.b
    public final boolean b(float f10) {
        this.G = f10;
        return true;
    }

    @Override // g1.b
    public final void c(m mVar) {
        this.H = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.m.a(this.f21814f, aVar.f21814f) && i.a(this.C, aVar.C) && k.a(this.D, aVar.D) && this.E == aVar.E;
    }

    @Override // g1.b
    public final long h() {
        return e1.K(this.F);
    }

    public final int hashCode() {
        int iHashCode = this.f21814f.hashCode() * 31;
        int i4 = i.f28111c;
        return Integer.hashCode(this.E) + f0.g(f0.g(iHashCode, this.C, 31), this.D, 31);
    }

    @Override // g1.b
    public final void i(h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        d.I(h0Var, this.f21814f, this.C, this.D, 0L, e1.a(x2.q(c1.f.d(bVar.f())), x2.q(c1.f.b(bVar.f()))), this.G, this.H, this.E, 328);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BitmapPainter(image=");
        sb2.append(this.f21814f);
        sb2.append(", srcOffset=");
        sb2.append((Object) i.b(this.C));
        sb2.append(", srcSize=");
        sb2.append((Object) k.b(this.D));
        sb2.append(", filterQuality=");
        int i4 = this.E;
        if (i4 == 0) {
            str = "None";
        } else if (i4 == 1) {
            str = "Low";
        } else if (i4 == 2) {
            str = "Medium";
        } else {
            str = i4 == 3 ? "High" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
