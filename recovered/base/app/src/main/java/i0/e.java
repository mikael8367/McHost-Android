package i0;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f23544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23547d;

    public e(float f10, float f11, float f12, float f13) {
        this.f23544a = f10;
        this.f23545b = f11;
        this.f23546c = f12;
        this.f23547d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f23544a == eVar.f23544a && this.f23545b == eVar.f23545b && this.f23546c == eVar.f23546c && this.f23547d == eVar.f23547d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23547d) + f0.d(this.f23546c, f0.d(this.f23545b, Float.hashCode(this.f23544a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb2.append(this.f23544a);
        sb2.append(", focusedAlpha=");
        sb2.append(this.f23545b);
        sb2.append(", hoveredAlpha=");
        sb2.append(this.f23546c);
        sb2.append(", pressedAlpha=");
        return l.c.k(sb2, this.f23547d, ')');
    }
}
