package h4;

import android.util.Log;
import g4.c0;
import g4.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23100a = b.f23099a;

    public static b a(m mVar) {
        while (mVar != null) {
            if (mVar.O != null && mVar.G) {
                mVar.i();
            }
            mVar = mVar.Q;
        }
        return f23100a;
    }

    public static void b(e eVar) {
        if (c0.G(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(eVar.f23102a.getClass().getName()), eVar);
        }
    }

    public static final void c(m mVar, String previousFragmentId) {
        kotlin.jvm.internal.m.f(previousFragmentId, "previousFragmentId");
        b(new a(mVar, "Attempting to reuse fragment " + mVar + " with previous ID " + previousFragmentId));
        a(mVar).getClass();
    }
}
