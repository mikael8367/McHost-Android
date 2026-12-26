package s5;

import af.u1;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.t0;
import com.google.android.gms.internal.ads.ru0;
import com.google.android.gms.internal.ads.sy0;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.mcdroid.MainActivity;
import gf.c1;
import gf.l2;
import lf.p3;
import ug.e0;
import ug.i0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements h5.b, r2.i, g.b, SuccessContinuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f32017a;

    public /* synthetic */ l(Object obj) {
        this.f32017a = obj;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Iterable, java.lang.Object] */
    public void a() {
        kg.e eVar = (kg.e) this.f32017a;
        synchronized (v0.m.f33947b) {
            v0.m.f33952g = wf.m.z0(v0.m.f33952g, eVar);
        }
    }

    @Override // h5.b
    public h5.c e(ru0 ru0Var) {
        Context context = (Context) this.f32017a;
        kotlin.jvm.internal.m.f(context, "context");
        String str = (String) ru0Var.f12522e;
        sy0 callback = (sy0) ru0Var.f12523f;
        kotlin.jvm.internal.m.f(callback, "callback");
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new i5.h(context, str, callback, true, true);
    }

    @Override // r2.i
    public Object k(r2.h hVar) {
        i0 i0Var = (i0) this.f32017a;
        i0Var.invokeOnCompletion(new p3(27, hVar, i0Var));
        return "Deferred.asListenableFuture";
    }

    @Override // g.b
    public void onActivityResult(Object obj) {
        MainActivity mainActivity = (MainActivity) this.f32017a;
        g.a result = (g.a) obj;
        int i4 = MainActivity.F;
        kotlin.jvm.internal.m.f(result, "result");
        ag.c cVar = null;
        if (result.f21787a != -1) {
            l2 l2VarJ = mainActivity.j();
            e0.D(t0.j(l2VarJ), null, null, new c1(l2VarJ, cVar, 7), 3);
            return;
        }
        l2 l2VarJ2 = mainActivity.j();
        Intent intent = result.f21788b;
        l2VarJ2.F1 = 0L;
        l2VarJ2.E1++;
        e0.D(t0.j(l2VarJ2), null, null, new u1(l2VarJ2, intent, cVar, 12), 3);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return Tasks.forResult((zc.d) this.f32017a);
    }
}
