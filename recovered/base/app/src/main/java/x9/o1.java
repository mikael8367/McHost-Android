package x9;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g4 f35663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f35664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f35665d;

    public /* synthetic */ o1(p1 p1Var, g4 g4Var, Bundle bundle, int i4) {
        this.f35662a = i4;
        this.f35663b = g4Var;
        this.f35664c = bundle;
        this.f35665d = p1Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f35662a) {
            case 0:
                p1 p1Var = this.f35665d;
                p1Var.f35676a.V();
                return p1Var.f35676a.d0(this.f35664c, this.f35663b);
            default:
                p1 p1Var2 = this.f35665d;
                p1Var2.f35676a.V();
                return p1Var2.f35676a.d0(this.f35664c, this.f35663b);
        }
    }
}
