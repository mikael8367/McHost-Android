package bf;

import okhttp3.OkHttpClient;
import okhttp3.WebSocketListener;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebSocketListener f2631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OkHttpClient f2632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f2634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2635e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, cg.c cVar) {
        super(cVar);
        this.f2634d = q0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2633c = obj;
        this.f2635e |= Integer.MIN_VALUE;
        return this.f2634d.c(null, null, this);
    }
}
