package g4;

import android.app.Dialog;
import android.view.View;
import cf.pj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends pj {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f21978e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f21979f;

    public i(j jVar, i iVar) {
        this.f21979f = jVar;
    }

    @Override // cf.pj
    public final View r(int i4) {
        switch (this.f21978e) {
            case 0:
                Dialog dialog = ((j) this.f21979f).f21994x0;
                if (dialog != null) {
                    return dialog.findViewById(i4);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + this.f21979f + " does not have a view");
        }
    }

    @Override // cf.pj
    public final boolean s() {
        switch (this.f21978e) {
            case 0:
                return ((j) this.f21979f).B0;
            default:
                return false;
        }
    }

    public i(m mVar) {
        this.f21979f = mVar;
    }
}
