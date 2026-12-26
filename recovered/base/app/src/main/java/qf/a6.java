package qf;

import com.google.firebase.auth.FirebaseAuth;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f30513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f30514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Set f30515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xg.h1 f30516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.h1 f30517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f30518f;

    public a6(OkHttpClient http) {
        kotlin.jvm.internal.m.f(http, "http");
        OkHttpClient.Builder builderC = o.a(http).c();
        builderC.b(15L, TimeUnit.SECONDS);
        this.f30513a = new OkHttpClient(builderC);
        xg.h1 h1VarC = xg.k.c(null);
        this.f30516d = h1VarC;
        this.f30517e = h1VarC;
    }

    public static String b() {
        ab.d dVar = FirebaseAuth.getInstance().f18329f;
        if (dVar != null) {
            return dVar.f333b.f387a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, JSONObject jSONObject, cg.c cVar) throws Throwable {
        y5 y5Var;
        if (cVar instanceof y5) {
            y5Var = (y5) cVar;
            int i4 = y5Var.f31154c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                y5Var.f31154c = i4 - Integer.MIN_VALUE;
            } else {
                y5Var = new y5(this, cVar);
            }
        } else {
            y5Var = new y5(this, cVar);
        }
        Object objP = y5Var.f31152a;
        bg.a aVar = bg.a.f2840a;
        int i10 = y5Var.f31154c;
        if (i10 == 0) {
            cf.n5.y(objP);
            bh.e eVar = ug.p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            z5 z5Var = new z5(str, jSONObject, this, null);
            y5Var.f31154c = 1;
            objP = ug.e0.P(dVar, z5Var, y5Var);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objP);
        }
        kotlin.jvm.internal.m.e(objP, "withContext(...)");
        return objP;
    }
}
