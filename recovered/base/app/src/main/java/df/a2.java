package df;

import cf.e6;
import com.google.android.gms.internal.ads.oa0;
import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public oa0 f19741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e6 f19742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f19744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19745e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(ServerProcess serverProcess, cg.c cVar) {
        super(cVar);
        this.f19744d = serverProcess;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19743c = obj;
        this.f19745e |= Integer.MIN_VALUE;
        return ServerProcess.D(this.f19744d, this);
    }
}
