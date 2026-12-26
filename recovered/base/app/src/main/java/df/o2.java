package df;

import com.mcdroid.service.ServerService;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o2 extends cg.c {
    public final /* synthetic */ ServerService C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f20082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f20083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f20087f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(ServerService serverService, cg.c cVar) {
        super(cVar);
        this.C = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20087f = obj;
        this.D |= Integer.MIN_VALUE;
        List list = ServerService.f18777k0;
        return this.C.y(null, null, false, this);
    }
}
