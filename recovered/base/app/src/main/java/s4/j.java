package s4;

import androidx.lifecycle.t;
import androidx.lifecycle.v;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f31944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f31945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r4.k f31946c;

    public j(List list, r4.k kVar, boolean z2) {
        this.f31944a = z2;
        this.f31945b = list;
        this.f31946c = kVar;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, androidx.lifecycle.n nVar) {
        boolean z2 = this.f31944a;
        r4.k kVar = this.f31946c;
        List list = this.f31945b;
        if (z2 && !list.contains(kVar)) {
            list.add(kVar);
        }
        if (nVar == androidx.lifecycle.n.ON_START && !list.contains(kVar)) {
            list.add(kVar);
        }
        if (nVar == androidx.lifecycle.n.ON_STOP) {
            list.remove(kVar);
        }
    }
}
