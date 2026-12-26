package b5;

import androidx.room.b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b1 f2129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f2130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f2132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2133e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.f2132d = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2131c = obj;
        this.f2133e |= Integer.MIN_VALUE;
        return this.f2132d.e(null, this);
    }
}
