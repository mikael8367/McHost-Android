package f5;

import android.os.Bundle;
import androidx.lifecycle.k;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f21598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f21600e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.f f21596a = new o.f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21601f = true;

    public final Bundle a(String key) {
        m.f(key, "key");
        if (!this.f21599d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f21598c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(key);
        Bundle bundle3 = this.f21598c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f21598c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f21598c = null;
        return bundle2;
    }

    public final e b() {
        String str;
        e eVar;
        Iterator it = this.f21596a.iterator();
        do {
            o.b bVar = (o.b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            Map.Entry components = (Map.Entry) bVar.next();
            m.e(components, "components");
            str = (String) components.getKey();
            eVar = (e) components.getValue();
        } while (!m.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return eVar;
    }

    public final void c(String str, e provider) {
        Object obj;
        m.f(provider, "provider");
        o.f fVar = this.f21596a;
        o.c cVarA = fVar.a(str);
        if (cVarA != null) {
            obj = cVarA.f28507b;
        } else {
            o.c cVar = new o.c(str, provider);
            fVar.f28516d++;
            o.c cVar2 = fVar.f28514b;
            if (cVar2 == null) {
                fVar.f28513a = cVar;
                fVar.f28514b = cVar;
            } else {
                cVar2.f28508c = cVar;
                cVar.f28509d = cVar2;
                fVar.f28514b = cVar;
            }
            obj = null;
        }
        if (((e) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        if (!this.f21601f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        a aVar = this.f21600e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f21600e = aVar;
        try {
            k.class.getDeclaredConstructor(null);
            a aVar2 = this.f21600e;
            if (aVar2 != null) {
                aVar2.f21591a.add(k.class.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
