package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23062d;

    public w(float f10, float f11) {
        super(3);
        this.f23061c = f10;
        this.f23062d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f23061c, wVar.f23061c) == 0 && Float.compare(this.f23062d, wVar.f23062d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23062d) + (Float.hashCode(this.f23061c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RelativeMoveTo(dx=");
        sb2.append(this.f23061c);
        sb2.append(", dy=");
        return l.c.k(sb2, this.f23062d, ')');
    }
}
