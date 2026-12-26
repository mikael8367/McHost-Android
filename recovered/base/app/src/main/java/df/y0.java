package df;

import cf.n5;
import java.io.Closeable;
import java.util.Collection;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 extends cg.i implements kg.e {
    public final /* synthetic */ z0 C;
    public final /* synthetic */ String D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ug.b2 f20286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f20291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var, String str, ag.c cVar) {
        super(2, cVar);
        this.C = z0Var;
        this.D = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        y0 y0Var = new y0(this.C, this.D, cVar);
        y0Var.f20291f = obj;
        return y0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0083 A[PHI: r2 r8
      0x0083: PHI (r2v6 ??) = (r2v4 ??), (r2v4 ??), (r2v7 ??), (r2v7 ??), (r2v7 ??), (r2v7 ??), (r2v7 ??), (r2v7 ??) binds: [B:19:0x0081, B:23:0x008a, B:28:0x00ba, B:36:0x00da, B:68:0x0083, B:41:0x00f1, B:34:0x00d3, B:31:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x0083: PHI (r8v7 ug.b2) = (r8v5 ug.b2), (r8v5 ug.b2), (r8v8 ug.b2), (r8v8 ug.b2), (r8v8 ug.b2), (r8v8 ug.b2), (r8v8 ug.b2), (r8v8 ug.b2) binds: [B:19:0x0081, B:23:0x008a, B:28:0x00ba, B:36:0x00da, B:68:0x0083, B:41:0x00f1, B:34:0x00d3, B:31:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x011e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ug.b2 b2VarD;
        String str;
        ResponseBody responseBody;
        boolean z2;
        JSONArray jSONArrayOptJSONArray;
        ug.c0 c0Var = (ug.c0) this.f20291f;
        bg.a aVar = bg.a.f2840a;
        ?? A = this.f20290e;
        boolean z8 = true;
        try {
            try {
                if (A != 0) {
                    if (A == 1) {
                        str = this.f20288c;
                        Closeable closeable = (Closeable) this.f20287b;
                        b2VarD = this.f20286a;
                        n5.y(obj);
                        A = closeable;
                    } else {
                        if (A != 2) {
                            if (A != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th2 = (Throwable) this.f20287b;
                            n5.y(obj);
                            throw th2;
                        }
                        z2 = this.f20289d;
                        n5.y(obj);
                    }
                    return Boolean.valueOf(z2);
                }
                n5.y(obj);
                z0 z0Var = this.C;
                OkHttpClient okHttpClient = z0Var.f20300a;
                Request.Builder builder = new Request.Builder();
                builder.g(qf.o.f30856a + "/addons/capabilities");
                builder.e("GET", null);
                RealCall realCallB = okHttpClient.b(builder.a());
                b2VarD = ug.e0.D(c0Var, null, ug.d0.f33525d, new cf.m(7, null, realCallB), 1);
                A = realCallB.a();
                str = this.D;
                if (A.I() && (responseBody = A.C) != null) {
                    this.f20291f = null;
                    this.f20286a = b2VarD;
                    this.f20287b = A;
                    this.f20288c = str;
                    this.f20290e = 1;
                    obj = z0.a(z0Var, responseBody, this);
                    A = A;
                    if (obj == aVar) {
                    }
                } else {
                    z8 = false;
                    v6.a.e(A, null);
                    this.f20291f = null;
                    this.f20286a = null;
                    this.f20287b = null;
                    this.f20288c = null;
                    this.f20289d = z8;
                    this.f20290e = 2;
                    if (ug.e0.l(b2VarD, this) != aVar) {
                        z2 = z8;
                        return Boolean.valueOf(z2);
                    }
                }
                return aVar;
                JSONObject jSONObject = new JSONObject(new String((byte[]) obj, sg.a.f32172a));
                if (kotlin.jvm.internal.m.a(jSONObject.opt("protocol"), new Integer(1)) && kotlin.jvm.internal.m.a(jSONObject.opt("enabled"), Boolean.TRUE) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("services")) != null && jSONArrayOptJSONArray.length() <= 10) {
                    Iterable iterableL = cf.l3.L(0, jSONArrayOptJSONArray.length());
                    if (!(iterableL instanceof Collection) || !((Collection) iterableL).isEmpty()) {
                        pg.f it = iterableL.iterator();
                        do {
                            if (it.f29952c) {
                            }
                        } while (!kotlin.jvm.internal.m.a(jSONArrayOptJSONArray.opt(it.nextInt()), str));
                    }
                    z8 = false;
                    break;
                }
                z8 = false;
                break;
                v6.a.e(A, null);
                this.f20291f = null;
                this.f20286a = null;
                this.f20287b = null;
                this.f20288c = null;
                this.f20289d = z8;
                this.f20290e = 2;
                if (ug.e0.l(b2VarD, this) != aVar) {
                    z2 = z8;
                    return Boolean.valueOf(z2);
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    v6.a.e(A, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            this.f20291f = null;
            this.f20286a = null;
            this.f20287b = th5;
            this.f20288c = null;
            this.f20290e = 3;
            if (ug.e0.l(b2VarD, this) != aVar) {
                throw th5;
            }
        }
        return aVar;
    }
}
