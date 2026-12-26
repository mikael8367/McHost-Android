package bf;

import com.mcdroid.service.ServerService;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 extends cg.c {
    public kotlin.jvm.internal.c0 C;
    public kotlin.jvm.internal.c0 D;
    public r0 E;
    public Object F;
    public String G;
    public r0 H;
    public xe.g I;
    public int J;
    public int K;
    public int L;
    public int M;
    public long N;
    public boolean O;
    public /* synthetic */ Object P;
    public final /* synthetic */ c2 Q;
    public int R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f2563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ServerService f2564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONArray f2566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f2567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2568f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(c2 c2Var, cg.c cVar) {
        super(cVar);
        this.Q = c2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.P = obj;
        this.R |= Integer.MIN_VALUE;
        return this.Q.g(this);
    }
}
