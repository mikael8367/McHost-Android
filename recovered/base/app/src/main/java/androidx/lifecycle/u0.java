package androidx.lifecycle;

import android.os.Bundle;
import cf.j5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements f5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f5.f f1505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f1507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf.k f1508d;

    public u0(f5.f savedStateRegistry, h1 h1Var) {
        kotlin.jvm.internal.m.f(savedStateRegistry, "savedStateRegistry");
        this.f1505a = savedStateRegistry;
        this.f1508d = j5.z(new a2.a(h1Var, 2));
    }

    @Override // f5.e
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1507c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((v0) this.f1508d.getValue()).f1509a.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((q0) entry.getValue()).f1496e.a();
            if (!kotlin.jvm.internal.m.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f1506b = false;
        return bundle;
    }

    public final void b() {
        if (this.f1506b) {
            return;
        }
        Bundle bundleA = this.f1505a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1507c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        this.f1507c = bundle;
        this.f1506b = true;
    }
}
