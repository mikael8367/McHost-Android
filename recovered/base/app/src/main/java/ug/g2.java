package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g2 extends zg.q implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33555e;

    public g2(long j, ag.c cVar) {
        super(cVar, cVar.getContext());
        this.f33555e = j;
    }

    @Override // ug.t1
    public final String I() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.I());
        sb2.append("(timeMillis=");
        return s.f0.p(sb2, this.f33555e, ')');
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0.s(this.f33513c);
        n(new f2("Timed out waiting for " + this.f33555e + " ms", this));
    }
}
