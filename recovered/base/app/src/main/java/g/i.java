package g;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.t;
import cf.j3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m;
import lf.e4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f21803a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f21804b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f21805c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f21806d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f21807e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f21808f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f21809g = new Bundle();

    public final boolean a(int i4, int i10, Intent intent) {
        String str = (String) this.f21803a.get(Integer.valueOf(i4));
        if (str == null) {
            return false;
        }
        e eVar = (e) this.f21807e.get(str);
        if ((eVar != null ? eVar.f21794a : null) != null) {
            ArrayList arrayList = this.f21806d;
            if (arrayList.contains(str)) {
                eVar.f21794a.onActivityResult(eVar.f21795b.c(intent, i10));
                arrayList.remove(str);
                return true;
            }
        }
        this.f21808f.remove(str);
        this.f21809g.putParcelable(str, new a(intent, i10));
        return true;
    }

    public abstract void b(int i4, h.a aVar, Object obj);

    public final h c(String key, h.a aVar, b bVar) {
        m.f(key, "key");
        d(key);
        this.f21807e.put(key, new e(aVar, bVar));
        LinkedHashMap linkedHashMap = this.f21808f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            bVar.onActivityResult(obj);
        }
        Bundle bundle = this.f21809g;
        a aVar2 = (a) j3.n(bundle, key, a.class);
        if (aVar2 != null) {
            bundle.remove(key);
            bVar.onActivityResult(aVar.c(aVar2.f21788b, aVar2.f21787a));
        }
        return new h(this, key, aVar, 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.f21804b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : new rg.a(new rg.b(g.f21798a, new e4(26)))) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f21803a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void e(String key) {
        Integer num;
        m.f(key, "key");
        if (!this.f21806d.contains(key) && (num = (Integer) this.f21804b.remove(key)) != null) {
            this.f21803a.remove(num);
        }
        this.f21807e.remove(key);
        LinkedHashMap linkedHashMap = this.f21808f;
        if (linkedHashMap.containsKey(key)) {
            StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Dropping pending result for request ", key, ": ");
            sbO.append(linkedHashMap.get(key));
            Log.w("ActivityResultRegistry", sbO.toString());
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f21809g;
        if (bundle.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((a) j3.n(bundle, key, a.class)));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f21805c;
        f fVar = (f) linkedHashMap2.get(key);
        if (fVar != null) {
            ArrayList arrayList = fVar.f21797b;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                fVar.f21796a.c((t) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
