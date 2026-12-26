package df;

import com.mcdroid.service.ServerProcess;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s1 extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ ServerProcess D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f20166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f20167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f20168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20171f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(ServerProcess serverProcess, cg.c cVar) {
        super(cVar);
        this.D = serverProcess;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.c0(null, 0L, 0L, this);
    }
}
