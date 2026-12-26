package g4;

import androidx.lifecycle.c1;
import androidx.lifecycle.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21956a;

    @Override // androidx.lifecycle.c1
    public final z0 create(Class modelClass) {
        switch (this.f21956a) {
            case 0:
                return new f0(true);
            case 1:
                return new o4.b();
            default:
                kotlin.jvm.internal.m.f(modelClass, "modelClass");
                return new r4.p();
        }
    }
}
