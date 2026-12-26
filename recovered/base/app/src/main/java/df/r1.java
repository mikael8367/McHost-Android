package df;

import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bi.c f20146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f20147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f20148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f20149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20151f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(ServerProcess serverProcess, cg.c cVar) {
        super(cVar);
        this.f20150e = serverProcess;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20149d = obj;
        this.f20151f |= Integer.MIN_VALUE;
        return ServerProcess.a(this.f20150e, null, 0L, this);
    }
}
