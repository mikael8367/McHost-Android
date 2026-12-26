package df;

import com.mcdroid.service.ServerProcess;
import java.io.File;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f20187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f20188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f20190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(ServerProcess serverProcess, cg.c cVar) {
        super(cVar);
        this.f20191e = serverProcess;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20190d = obj;
        this.f20192f |= Integer.MIN_VALUE;
        return this.f20191e.e0(null, this);
    }
}
