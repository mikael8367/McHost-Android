package d;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements androidx.lifecycle.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18925c;

    public /* synthetic */ g(int i4, Object obj, Object obj2) {
        this.f18923a = i4;
        this.f18924b = obj;
        this.f18925c = obj2;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
        switch (this.f18923a) {
            case 0:
                a0 dispatcher = (a0) this.f18924b;
                o oVar = (o) this.f18925c;
                kotlin.jvm.internal.m.f(dispatcher, "$dispatcher");
                if (nVar == androidx.lifecycle.n.ON_CREATE) {
                    OnBackInvokedDispatcher invoker = h.f18926a.a(oVar);
                    kotlin.jvm.internal.m.f(invoker, "invoker");
                    dispatcher.f18905e = invoker;
                    dispatcher.d(dispatcher.f18907g);
                }
                break;
            default:
                e3.h hVar = (e3.h) this.f18924b;
                e3.i iVar = (e3.i) this.f18925c;
                if (nVar != androidx.lifecycle.n.ON_DESTROY) {
                    hVar.getClass();
                } else {
                    hVar.b(iVar);
                }
                break;
        }
    }
}
