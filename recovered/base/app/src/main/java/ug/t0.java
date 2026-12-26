package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33600a;

    public t0(boolean z2) {
        this.f33600a = z2;
    }

    @Override // ug.e1
    public final w1 c() {
        return null;
    }

    @Override // ug.e1
    public final boolean isActive() {
        return this.f33600a;
    }

    public final String toString() {
        return l.c.m(new StringBuilder("Empty{"), this.f33600a ? "Active" : "New", '}');
    }
}
