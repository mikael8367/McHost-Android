package f5;

import android.os.Bundle;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f21602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f21603b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21604c;

    public g(h hVar) {
        this.f21602a = hVar;
    }

    public final void a() {
        h hVar = this.f21602a;
        p lifecycle = hVar.getLifecycle();
        if (lifecycle.b() != o.f1479b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new b(hVar, 0));
        f fVar = this.f21603b;
        fVar.getClass();
        if (fVar.f21597b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new c(fVar, 0));
        fVar.f21597b = true;
        this.f21604c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.f21604c) {
            a();
        }
        p lifecycle = this.f21602a.getLifecycle();
        if (lifecycle.b().compareTo(o.f1481d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
        }
        f fVar = this.f21603b;
        if (!fVar.f21597b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (fVar.f21599d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        fVar.f21598c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        fVar.f21599d = true;
    }

    public final void c(Bundle bundle) {
        f fVar = this.f21603b;
        fVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = fVar.f21598c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        o.f fVar2 = fVar.f21596a;
        fVar2.getClass();
        o.d dVar = new o.d(fVar2);
        fVar2.f28515c.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((e) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
