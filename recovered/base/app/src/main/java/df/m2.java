package df;

import com.mcdroid.service.ServerService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f20044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f20045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerService f20046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20047d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(ServerService serverService, cg.c cVar) {
        super(cVar);
        this.f20046c = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20045b = obj;
        this.f20047d |= Integer.MIN_VALUE;
        List list = ServerService.f18777k0;
        return this.f20046c.x(null, this);
    }
}
