package df;

import cf.n5;
import java.io.Closeable;
import java.io.IOException;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 extends cg.i implements kg.e {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ z0 F;
    public final /* synthetic */ Request G;
    public final /* synthetic */ String H;
    public final /* synthetic */ int I;
    public final /* synthetic */ String J;
    public final /* synthetic */ String K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ug.b2 f20248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f20250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f20251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f20252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f20253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(z0 z0Var, Request request, String str, int i4, String str2, String str3, ag.c cVar) {
        super(2, cVar);
        this.F = z0Var;
        this.G = request;
        this.H = str;
        this.I = i4;
        this.J = str2;
        this.K = str3;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        w0 w0Var = new w0(this.F, this.G, this.H, this.I, this.J, this.K, cVar);
        w0Var.E = obj;
        return w0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00fd: INVOKE (r15 I:java.lang.Object) = (r10 I:ug.i1), (r14 I:cg.i) STATIC call: ug.e0.l(ug.i1, cg.i):java.lang.Object A[MD:(ug.i1, cg.i):java.lang.Object (m)] (LINE:254), block:B:43:0x00ed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00e9: INVOKE (r9 I:java.io.Closeable), (r15 I:java.lang.Throwable) STATIC call: v6.a.e(java.io.Closeable, java.lang.Throwable):void A[Catch: all -> 0x00c3, MD:(java.io.Closeable, java.lang.Throwable):void (m), TRY_ENTER] (LINE:234), block:B:41:0x00e9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [ug.i1] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Closeable closeableE;
        ?? L;
        z0 z0Var;
        ug.b2 b2VarD;
        String str;
        String str2;
        int i4;
        String str3;
        Closeable closeable;
        ug.c0 c0Var = (ug.c0) this.E;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.D;
        try {
            try {
                if (i10 == 0) {
                    n5.y(obj);
                    z0Var = this.F;
                    RealCall realCallB = z0Var.f20300a.b(this.G);
                    b2VarD = ug.e0.D(c0Var, null, ug.d0.f33525d, new cf.m(6, null, realCallB), 1);
                    Response responseA = realCallB.a();
                    String str4 = this.H;
                    int i11 = this.I;
                    str = this.J;
                    String str5 = this.K;
                    if (!responseA.I()) {
                        throw new IOException("Plugin UDP allocation failed (HTTP " + responseA.f29035d + ").");
                    }
                    ResponseBody responseBody = responseA.C;
                    if (responseBody == null) {
                        throw new IOException("Empty plugin UDP allocation.");
                    }
                    this.E = null;
                    this.f20248a = b2VarD;
                    this.f20249b = responseA;
                    this.f20250c = z0Var;
                    this.f20251d = str4;
                    this.f20252e = str;
                    this.f20253f = str5;
                    this.C = i11;
                    this.D = 1;
                    Object objA = z0.a(z0Var, responseBody, this);
                    if (objA != aVar) {
                        str2 = str4;
                        obj = objA;
                        i4 = i11;
                        str3 = str5;
                        closeable = responseA;
                    }
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        a1 a1Var = (a1) this.f20249b;
                        n5.y(obj);
                        return a1Var;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.f20249b;
                    n5.y(obj);
                    throw th2;
                }
                i4 = this.C;
                str3 = this.f20253f;
                str = this.f20252e;
                str2 = this.f20251d;
                z0Var = this.f20250c;
                Closeable closeable2 = (Closeable) this.f20249b;
                b2VarD = this.f20248a;
                n5.y(obj);
                closeable = closeable2;
                JSONObject jSONObject = new JSONObject(new String((byte[]) obj, sg.a.f32172a));
                z0Var.getClass();
                a1 a1VarC = z0.c(jSONObject, str2, i4, str, str3);
                v6.a.e(closeable, null);
                this.E = null;
                this.f20248a = null;
                this.f20249b = a1VarC;
                this.f20250c = null;
                this.f20251d = null;
                this.f20252e = null;
                this.f20253f = null;
                this.D = 2;
                return ug.e0.l(b2VarD, this) == aVar ? aVar : a1VarC;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    v6.a.e(closeableE, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            this.E = null;
            this.f20248a = null;
            this.f20249b = th5;
            this.f20250c = null;
            this.f20251d = null;
            this.f20252e = null;
            this.f20253f = null;
            this.D = 3;
            if (ug.e0.l(L, this) != aVar) {
                throw th5;
            }
        }
    }
}
