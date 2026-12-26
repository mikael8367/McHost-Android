package d1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f19298e;

    public d0(i iVar) {
        this.f19298e = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            return this.f19298e.equals(((d0) obj).f19298e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19298e.hashCode();
    }
}
