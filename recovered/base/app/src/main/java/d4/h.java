package d4;

import android.widget.EditText;
import java.lang.ref.WeakReference;
import m.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f19399a;

    public h(n nVar) {
        this.f19399a = new WeakReference(nVar);
    }

    @Override // b4.h
    public final void b() {
        i.a((EditText) this.f19399a.get(), 1);
    }
}
