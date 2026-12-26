package g;

import af.t3;
import android.os.Bundle;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import cf.j3;
import java.util.LinkedHashMap;
import l0.t0;
import lf.s2;
import ug.c0;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21793e;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f21789a = i4;
        this.f21790b = obj;
        this.f21791c = obj2;
        this.f21792d = obj3;
        this.f21793e = obj4;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        switch (this.f21789a) {
            case 0:
                i iVar = (i) this.f21790b;
                String str = (String) this.f21791c;
                b bVar = (b) this.f21792d;
                h.a aVar = (h.a) this.f21793e;
                Bundle bundle = iVar.f21809g;
                LinkedHashMap linkedHashMap = iVar.f21807e;
                LinkedHashMap linkedHashMap2 = iVar.f21808f;
                if (n.ON_START == nVar) {
                    linkedHashMap.put(str, new e(aVar, bVar));
                    if (linkedHashMap2.containsKey(str)) {
                        Object obj = linkedHashMap2.get(str);
                        linkedHashMap2.remove(str);
                        bVar.onActivityResult(obj);
                    }
                    a aVar2 = (a) j3.n(bundle, str, a.class);
                    if (aVar2 != null) {
                        bundle.remove(str);
                        bVar.onActivityResult(aVar.c(aVar2.f21788b, aVar2.f21787a));
                    }
                } else if (n.ON_STOP == nVar) {
                    linkedHashMap.remove(str);
                } else if (n.ON_DESTROY == nVar) {
                    iVar.e(str);
                }
                break;
            default:
                t0 t0Var = (t0) this.f21790b;
                t0 t0Var2 = (t0) this.f21791c;
                c0 c0Var = (c0) this.f21792d;
                e.h hVar = (e.h) this.f21793e;
                int i4 = s2.f27510a[nVar.ordinal()];
                if (i4 == 1) {
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        t0Var2.setValue(Boolean.TRUE);
                    }
                } else if (i4 == 2 && ((Boolean) t0Var.getValue()).booleanValue() && ((Boolean) t0Var2.getValue()).booleanValue()) {
                    Boolean bool = Boolean.FALSE;
                    t0Var.setValue(bool);
                    t0Var2.setValue(bool);
                    e0.D(c0Var, null, null, new t3(hVar, (ag.c) null, 15), 3);
                }
                break;
        }
    }
}
