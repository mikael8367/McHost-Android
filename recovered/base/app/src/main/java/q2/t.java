package q2;

import kotlin.jvm.internal.b0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f30302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f30303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m2.j f30304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f30305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f30306e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b0 b0Var, u uVar, m2.j jVar, long j, long j10) {
        super(0);
        this.f30302a = b0Var;
        this.f30303b = uVar;
        this.f30304c = jVar;
        this.f30305d = j;
        this.f30306e = j10;
    }

    @Override // kg.a
    public final Object invoke() {
        u uVar = this.f30303b;
        this.f30302a.f26124a = uVar.getPositionProvider().a(this.f30304c, this.f30305d, uVar.getParentLayoutDirection(), this.f30306e);
        return vf.r.f34459a;
    }
}
