package se;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32147c;

    @Override // se.k
    public final id.b b(id.j jVar) {
        if (this.f32147c) {
            this.f32147c = false;
            return new id.b(new od.e(new id.f(jVar)));
        }
        this.f32147c = true;
        return new id.b(new od.e(jVar));
    }
}
