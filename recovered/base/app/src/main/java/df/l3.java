package df;

import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l3 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ServerProcess f19998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f19999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerService f20001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(ServerService serverService, cg.c cVar) {
        super(cVar);
        this.f20001d = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20000c = obj;
        this.f20002e |= Integer.MIN_VALUE;
        return ServerService.j(this.f20001d, null, this);
    }
}
