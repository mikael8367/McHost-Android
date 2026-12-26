package ic;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements bb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bb.u f23793b;

    public /* synthetic */ m(bb.u uVar, int i4) {
        this.f23792a = i4;
        this.f23793b = uVar;
    }

    @Override // bb.e
    public final Object h(v7.n nVar) {
        switch (this.f23792a) {
            case 0:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(this.f23793b, nVar);
            case 1:
                return FirebasePerfRegistrar.lambda$getComponents$0(this.f23793b, nVar);
            case 2:
                return RemoteConfigRegistrar.lambda$getComponents$0(this.f23793b, nVar);
            default:
                return new zb.c((Context) nVar.a(Context.class), ((ra.e) nVar.a(ra.e.class)).f(), nVar.e(bb.u.a(zb.d.class)), nVar.c(xc.b.class), (Executor) nVar.d(this.f23793b));
        }
    }
}
