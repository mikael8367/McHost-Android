package r4;

import java.util.List;
import java.util.ListIterator;
import lf.e4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f31336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31337b;

    public abstract v a();

    public final m b() {
        m mVar = this.f31336a;
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public void d(List list, d0 d0Var) {
        rg.g gVar = new rg.g(new rg.h(rg.l.G(wf.m.c0(list), new b0.d(19, this, d0Var)), false, new e4(29)));
        while (gVar.hasNext()) {
            b().f((k) gVar.next());
        }
    }

    public void e(k popUpTo, boolean z2) {
        kotlin.jvm.internal.m.f(popUpTo, "popUpTo");
        List list = (List) b().f31354e.f36175a.getValue();
        if (!list.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        k kVar = null;
        while (f()) {
            kVar = (k) listIterator.previous();
            if (kotlin.jvm.internal.m.a(kVar, popUpTo)) {
                break;
            }
        }
        if (kVar != null) {
            b().c(kVar, z2);
        }
    }

    public boolean f() {
        return true;
    }

    public v c(v vVar) {
        return vVar;
    }
}
