package df;

import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k3 extends cg.c {
    public ServerProcess C;
    public String D;
    public long E;
    public int F;
    public int G;
    public /* synthetic */ Object H;
    public final /* synthetic */ ServerService I;
    public int J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f19977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f19978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ze.i0 f19979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f19980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Mutex f19981f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(ServerService serverService, cg.c cVar) {
        super(cVar);
        this.I = serverService;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.H = obj;
        this.J |= Integer.MIN_VALUE;
        return this.I.F(false, null, null, 0L, null, null, this);
    }
}
