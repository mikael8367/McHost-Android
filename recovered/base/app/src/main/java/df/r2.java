package df;

import cf.vj;
import com.mcdroid.service.ServerService;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r2 extends cg.c {
    public final /* synthetic */ ServerService C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f20152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vj f20153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f20154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f20157f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(ServerService serverService, cg.c cVar) {
        super(cVar);
        this.C = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20157f = obj;
        this.D |= Integer.MIN_VALUE;
        return ServerService.f(this.C, null, this);
    }
}
