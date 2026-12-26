package ze;

import kotlinx.coroutines.sync.Mutex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends cg.c {
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public String H;
    public String I;
    public String J;
    public String K;
    public Object L;
    public String M;
    public int N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public boolean S;
    public /* synthetic */ Object T;
    public final /* synthetic */ u U;
    public int V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f37421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Mutex f37422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f37423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f37424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f37425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f37426f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, cg.c cVar) {
        super(cVar);
        this.U = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.k(null, this);
    }
}
