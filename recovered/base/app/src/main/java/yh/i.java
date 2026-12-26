package yh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36711f;

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new UnsupportedOperationException("GeneralPurposeBit is not Cloneable?", e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.f36708c == this.f36708c && iVar.f36709d == this.f36709d && iVar.f36706a == this.f36706a && iVar.f36707b == this.f36707b;
    }

    public final int hashCode() {
        return (((((((this.f36708c ? 1 : 0) * 17) + (this.f36709d ? 1 : 0)) * 13) + (this.f36706a ? 1 : 0)) * 7) + (this.f36707b ? 1 : 0)) * 3;
    }
}
