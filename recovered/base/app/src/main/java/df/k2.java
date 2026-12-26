package df;

import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ServerService f19972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerService f19974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(ServerService serverService, ag.c cVar) {
        super(cVar);
        this.f19974c = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19973b = obj;
        this.f19975d |= Integer.MIN_VALUE;
        return ServerService.d(this.f19974c, this);
    }
}
