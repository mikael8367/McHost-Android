package df;

import com.mcdroid.service.ServerProcess;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f19808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f19811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19812e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(ServerProcess serverProcess, cg.c cVar) {
        super(cVar);
        this.f19811d = serverProcess;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19810c = obj;
        this.f19812e |= Integer.MIN_VALUE;
        return this.f19811d.G0(this);
    }
}
