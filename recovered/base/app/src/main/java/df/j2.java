package df;

import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 extends cg.c {
    public boolean C;
    public boolean D;
    public int E;
    public long F;
    public long G;
    public /* synthetic */ Object H;
    public final /* synthetic */ ServerService I;
    public int J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f19944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.l f19945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f19946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ServerService f19947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xe.g f19948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public zg.d f19949f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(ServerService serverService, cg.c cVar) {
        super(cVar);
        this.I = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.H = obj;
        this.J |= Integer.MIN_VALUE;
        return ServerService.b(this.I, null, false, this);
    }
}
