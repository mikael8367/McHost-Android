package qf;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f30733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f30734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Context context, ag.c cVar, int i4) {
        super(2, cVar);
        this.f30731a = i4;
        this.f30734d = context;
    }

    public static final void j(ConnectivityManager connectivityManager, wg.u uVar) {
        Network activeNetwork = connectivityManager.getActiveNetwork();
        NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
        boolean z2 = false;
        Boolean boolValueOf = Boolean.valueOf(networkCapabilities != null && networkCapabilities.hasCapability(12));
        if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
            z2 = true;
        }
        ((wg.t) uVar).f(new vf.g(boolValueOf, Boolean.valueOf(z2)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public static final void k(ConnectivityManager connectivityManager, wg.u uVar) {
        boolean z2;
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
            z2 = networkCapabilities.hasCapability(16);
        }
        ((wg.t) uVar).f(Boolean.valueOf(z2));
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f30731a) {
            case 0:
                j jVar = new j(this.f30734d, cVar, 0);
                jVar.f30733c = obj;
                return jVar;
            default:
                j jVar2 = new j(this.f30734d, cVar, 1);
                jVar2.f30733c = obj;
                return jVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        wg.u uVar = (wg.u) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f30731a) {
            case 0:
                break;
        }
        return ((j) create(uVar, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f30731a) {
            case 0:
                wg.u uVar = (wg.u) this.f30733c;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f30732b;
                if (i4 == 0) {
                    cf.n5.y(obj);
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.f30734d.getApplicationContext().getSystemService(ConnectivityManager.class);
                    i iVar = new i(connectivityManager, uVar, 0);
                    connectivityManager.registerDefaultNetworkCallback(iVar);
                    j(connectivityManager, uVar);
                    h hVar = new h(0, connectivityManager, iVar);
                    this.f30733c = null;
                    this.f30732b = 1;
                    if (d9.a.d(uVar, hVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                wg.u uVar2 = (wg.u) this.f30733c;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f30732b;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    ConnectivityManager connectivityManager2 = (ConnectivityManager) this.f30734d.getApplicationContext().getSystemService(ConnectivityManager.class);
                    i iVar2 = new i(connectivityManager2, uVar2, 1);
                    connectivityManager2.registerDefaultNetworkCallback(iVar2);
                    k(connectivityManager2, uVar2);
                    h hVar2 = new h(1, connectivityManager2, iVar2);
                    this.f30733c = null;
                    this.f30732b = 1;
                    if (d9.a.d(uVar2, hVar2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
