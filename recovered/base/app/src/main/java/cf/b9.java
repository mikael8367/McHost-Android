package cf;

import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b9 extends cg.c {
    public final /* synthetic */ h9 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dc f3291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ci f3292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONArray f3294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f3296f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(h9 h9Var, cg.c cVar) {
        super(cVar);
        this.C = h9Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3296f = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.i(null, false, null, this);
    }
}
