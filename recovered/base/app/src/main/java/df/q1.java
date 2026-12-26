package df;

import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f20125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f20126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(ServerProcess serverProcess, cg.c cVar) {
        super(cVar);
        this.f20127c = serverProcess;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20126b = obj;
        this.f20128d |= Integer.MIN_VALUE;
        return this.f20127c.b0(null, this);
    }
}
