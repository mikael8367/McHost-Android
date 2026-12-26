package df;

import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f20060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f20061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f20063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServerService f20064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20065f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(ServerService serverService, cg.c cVar) {
        super(cVar);
        this.f20064e = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20063d = obj;
        this.f20065f |= Integer.MIN_VALUE;
        return ServerService.e(this.f20064e, null, false, this);
    }
}
