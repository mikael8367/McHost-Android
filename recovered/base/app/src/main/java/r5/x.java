package r5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends h0 {
    @Override // r5.h0
    public final i0 b() {
        if (this.f31457a && this.f31459c.j.f31428d) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
        return new y(this.f31458b, this.f31459c, this.f31460d);
    }

    @Override // r5.h0
    public final h0 c() {
        return this;
    }
}
