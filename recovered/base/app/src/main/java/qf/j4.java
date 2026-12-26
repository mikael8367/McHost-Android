package qf;

import java.util.Iterator;
import java.util.Map;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j4 extends cg.c {
    public b1 C;
    public Mutex D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ o4 G;
    public int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p4 f30753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f30754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f30755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j1 f30756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f30757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(o4 o4Var, cg.c cVar) {
        super(cVar);
        this.G = o4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.b(null, null, this);
    }
}
