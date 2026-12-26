package cf;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qa extends cg.c {
    public JSONObject C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ wa F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ke f4692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xd f4693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f4694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public za f4695f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(wa waVar, cg.c cVar) {
        super(cVar);
        this.F = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.N(null, null, 0, null, null, this);
    }
}
