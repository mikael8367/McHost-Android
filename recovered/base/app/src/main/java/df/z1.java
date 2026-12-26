package df;

import cf.l5;
import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public cf.w f20301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l5 f20302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20305e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(ServerProcess serverProcess, cg.c cVar) {
        super(cVar);
        this.f20304d = serverProcess;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20303c = obj;
        this.f20305e |= Integer.MIN_VALUE;
        return ServerProcess.B(this.f20304d, null, this);
    }
}
