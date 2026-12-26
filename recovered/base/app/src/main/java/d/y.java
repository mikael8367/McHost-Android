package d;

import androidx.room.h0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements androidx.lifecycle.t, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.p f18957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f18958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f18959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f18960d;

    public y(a0 a0Var, androidx.lifecycle.p pVar, r onBackPressedCallback) {
        kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
        this.f18960d = a0Var;
        this.f18957a = pVar;
        this.f18958b = onBackPressedCallback;
        pVar.a(this);
    }

    @Override // d.c
    public final void cancel() {
        this.f18957a.c(this);
        this.f18958b.f18943b.remove(this);
        z zVar = this.f18959c;
        if (zVar != null) {
            zVar.cancel();
        }
        this.f18959c = null;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
        if (nVar != androidx.lifecycle.n.ON_START) {
            if (nVar != androidx.lifecycle.n.ON_STOP) {
                if (nVar == androidx.lifecycle.n.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                z zVar = this.f18959c;
                if (zVar != null) {
                    zVar.cancel();
                    return;
                }
                return;
            }
        }
        a0 a0Var = this.f18960d;
        a0Var.getClass();
        r onBackPressedCallback = this.f18958b;
        kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
        a0Var.f18902b.addLast(onBackPressedCallback);
        z zVar2 = new z(a0Var, onBackPressedCallback);
        onBackPressedCallback.f18943b.add(zVar2);
        a0Var.e();
        onBackPressedCallback.f18944c = new h0(0, a0Var, a0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 2);
        this.f18959c = zVar2;
    }
}
