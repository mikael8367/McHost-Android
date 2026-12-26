package d;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.w0;
import androidx.room.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f18935b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i4) {
        super(0);
        this.f18934a = i4;
        this.f18935b = oVar;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18934a) {
            case 0:
                o oVar = this.f18935b;
                return new w0(oVar.getApplication(), oVar, oVar.getIntent() != null ? oVar.getIntent().getExtras() : null);
            case 1:
                this.f18935b.reportFullyDrawn();
                return vf.r.f34459a;
            case 2:
                o oVar2 = this.f18935b;
                return new q(oVar2.reportFullyDrawnExecutor, new n(oVar2, 1));
            default:
                o oVar3 = this.f18935b;
                a0 a0Var = new a0(new d(oVar3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (kotlin.jvm.internal.m.a(Looper.myLooper(), Looper.getMainLooper())) {
                        oVar3.getLifecycle().a(new g(0, a0Var, oVar3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new z0(10, oVar3, a0Var));
                    }
                }
                return a0Var;
        }
    }
}
