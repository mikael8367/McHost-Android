package h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23034d;

    public o(float f10, float f11) {
        super(3);
        this.f23033c = f10;
        this.f23034d = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f23033c, oVar.f23033c) == 0 && Float.compare(this.f23034d, oVar.f23034d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23034d) + (Float.hashCode(this.f23033c) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MoveTo(x=");
        sb2.append(this.f23033c);
        sb2.append(", y=");
        return l.c.k(sb2, this.f23034d, ')');
    }
}
