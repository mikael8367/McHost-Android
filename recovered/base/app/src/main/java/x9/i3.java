package x9;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s1.v f35584c;

    public i3(s1.v vVar, long j, long j10) {
        Objects.requireNonNull(vVar);
        this.f35584c = vVar;
        this.f35582a = j;
        this.f35583b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1 h1Var = ((j1) ((k3) this.f35584c.f31916c).f20791a).C;
        j1.l(h1Var);
        h1Var.H(new h3(this, 0));
    }
}
