package bf;

import android.content.Context;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Call;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2435b;

    public /* synthetic */ f1(Object obj, int i4) {
        this.f2434a = i4;
        this.f2435b = obj;
    }

    public final void a(FirebaseAuth it) {
        ag.c cVar = null;
        switch (this.f2434a) {
            case 0:
                c2 c2Var = (c2) this.f2435b;
                kotlin.jvm.internal.m.f(it, "it");
                ab.d dVar = it.f18329f;
                String str = dVar != null ? dVar.f333b.f387a : null;
                String str2 = c2Var.f2378n;
                if (str2 != null && !str2.equals(str)) {
                    ConcurrentHashMap concurrentHashMap = c2Var.f2381q;
                    ug.b2 b2Var = c2Var.f2374i;
                    if (b2Var != null) {
                        b2Var.cancel(null);
                    }
                    c2Var.f2374i = null;
                    WebSocket webSocket = c2Var.j;
                    if (webSocket != null) {
                        webSocket.cancel();
                    }
                    c2Var.j = null;
                    Collection<ug.i1> collectionValues = concurrentHashMap.values();
                    kotlin.jvm.internal.m.e(collectionValues, "<get-values>(...)");
                    for (ug.i1 i1Var : collectionValues) {
                        kotlin.jvm.internal.m.c(i1Var);
                        i1Var.cancel(null);
                    }
                    concurrentHashMap.clear();
                    c2Var.f2378n = null;
                }
                if (str != null && c2Var.f2376l) {
                    c2Var.l();
                    break;
                }
                break;
            case 1:
                p3 p3Var = (p3) this.f2435b;
                kotlin.jvm.internal.m.f(it, "it");
                String str3 = p3Var.f2664r;
                ab.d dVar2 = it.f18329f;
                if (!kotlin.jvm.internal.m.a(str3, dVar2 != null ? dVar2.f333b.f387a : null)) {
                    ab.d dVar3 = it.f18329f;
                    p3Var.f2664r = dVar3 != null ? dVar3.f333b.f387a : null;
                    Iterator it2 = wf.m.N0(p3Var.f2665s).iterator();
                    while (it2.hasNext()) {
                        ((ug.i1) it2.next()).cancel(null);
                    }
                    xg.h1 h1Var = p3Var.f2653f;
                    wf.t tVar = wf.t.f35060a;
                    h1Var.getClass();
                    h1Var.k(null, tVar);
                    xg.h1 h1Var2 = p3Var.f2657k;
                    h1Var2.getClass();
                    h1Var2.k(null, tVar);
                    p3Var.f2656i.j(null);
                    p3Var.c();
                    xg.h1 h1Var3 = p3Var.f2651d;
                    h1Var3.getClass();
                    h1Var3.k(null, tVar);
                    xg.h1 h1Var4 = p3Var.f2652e;
                    h1Var4.getClass();
                    h1Var4.k(null, tVar);
                    p3Var.f2654g.j(null);
                    p3Var.f2655h.j(null);
                    xg.h1 h1Var5 = p3Var.f2658l;
                    h1Var5.getClass();
                    h1Var5.k(null, tVar);
                    xg.h1 h1Var6 = p3Var.f2660n;
                    h1Var6.getClass();
                    h1Var6.k(null, "");
                }
                break;
            case 2:
                ef.z1 z1Var = (ef.z1) this.f2435b;
                Set set = ef.z1.f21220k;
                kotlin.jvm.internal.m.f(it, "it");
                String str4 = z1Var.f21228h;
                ab.d dVar4 = it.f18329f;
                if (!kotlin.jvm.internal.m.a(str4, dVar4 != null ? dVar4.f333b.f387a : null)) {
                    ab.d dVar5 = it.f18329f;
                    String str5 = dVar5 != null ? dVar5.f333b.f387a : null;
                    z1Var.f21228h = str5;
                    xg.h1 h1Var7 = z1Var.f21226f;
                    boolean z2 = str5 != null;
                    String strG = z1Var.f21221a.g();
                    boolean z8 = z1Var.f21222b.f30514b;
                    Set set2 = z1Var.f21222b.f30515c;
                    boolean z10 = qf.z.f31155a;
                    ef.q1 q1Var = new ef.q1(false, z2, strG, z8, set2, qf.z.a(z1Var.f21225e, z1Var.f21228h), 32734);
                    h1Var7.getClass();
                    h1Var7.k(null, q1Var);
                }
                break;
            case 3:
                l0.t0 t0Var = (l0.t0) this.f2435b;
                kotlin.jvm.internal.m.f(it, "it");
                t0Var.setValue(it.b());
                break;
            default:
                ze.u uVar = (ze.u) this.f2435b;
                kotlin.jvm.internal.m.f(it, "auth");
                ab.d dVar6 = it.f18329f;
                String str6 = dVar6 != null ? dVar6.f333b.f387a : null;
                String str7 = str6 != null ? str6 : "";
                if (!str7.equals(uVar.f37478i)) {
                    uVar.f37478i = str7;
                    uVar.j = null;
                    Call call = uVar.f37485q;
                    if (call != null) {
                        call.cancel();
                    }
                    Context context = uVar.f37470a;
                    kotlin.jvm.internal.m.f(context, "context");
                    s5.p.d(context).c("mchost-diagnostics-upload");
                    xg.h1 h1Var8 = uVar.f37479k;
                    Boolean bool = Boolean.FALSE;
                    h1Var8.getClass();
                    h1Var8.k(null, bool);
                    xg.h1 h1Var9 = uVar.f37480l;
                    h1Var9.getClass();
                    h1Var9.k(null, bool);
                    xg.h1 h1Var10 = uVar.f37481m;
                    h1Var10.getClass();
                    h1Var10.k(null, bool);
                    uVar.f37474e.edit().putBoolean("enabled", false).remove("deleteOwner").remove("activeRun").commit();
                    ug.e0.D(uVar.f37475f, null, null, new af.n(5, cVar, uVar, str7), 3);
                }
                break;
        }
    }
}
