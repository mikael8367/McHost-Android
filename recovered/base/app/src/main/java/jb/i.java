package jb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f24932c = new i(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24934b;

    public i(int i4, int i10) {
        this.f24933a = i4;
        this.f24934b = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i.class.getSimpleName());
        sb2.append("[position = ");
        sb2.append(this.f24933a);
        sb2.append(", length = ");
        return l.c.f(this.f24934b, "]", sb2);
    }
}
