package t;

import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f32388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f32389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f32390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f32392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32393f;

    public /* synthetic */ i(c1 c1Var, Object obj, n nVar, int i4) {
        this(c1Var, obj, (i4 & 4) != 0 ? null : nVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // l0.h2
    public final Object getValue() {
        return this.f32389b.getValue();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnimationState(value=");
        sb2.append(this.f32389b.getValue());
        sb2.append(", velocity=");
        sb2.append(this.f32388a.f32355b.invoke(this.f32390c));
        sb2.append(", isRunning=");
        sb2.append(this.f32393f);
        sb2.append(", lastFrameTimeNanos=");
        sb2.append(this.f32391d);
        sb2.append(", finishedTimeNanos=");
        return s.f0.p(sb2, this.f32392e, ')');
    }

    public i(c1 c1Var, Object obj, n nVar, long j, long j10, boolean z2) {
        n nVarG;
        this.f32388a = c1Var;
        this.f32389b = l0.p.M(obj, l0.o0.f26392e);
        if (nVar != null) {
            nVarG = c.g(nVar);
        } else {
            nVarG = (n) c1Var.f32354a.invoke(obj);
            nVarG.d();
        }
        this.f32390c = nVarG;
        this.f32391d = j;
        this.f32392e = j10;
        this.f32393f = z2;
    }
}
