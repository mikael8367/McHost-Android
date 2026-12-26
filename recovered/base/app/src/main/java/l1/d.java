package l1;

import android.view.KeyEvent;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements c {
    public kg.c J;
    public kg.c K;

    @Override // l1.c
    public final boolean B(KeyEvent keyEvent) {
        kg.c cVar = this.J;
        if (cVar != null) {
            return ((Boolean) cVar.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // l1.c
    public final boolean k(KeyEvent keyEvent) {
        kg.c cVar = this.K;
        if (cVar != null) {
            return ((Boolean) cVar.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }
}
