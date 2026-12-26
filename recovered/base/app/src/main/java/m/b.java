package m;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f27866b;

    public /* synthetic */ b(ViewGroup viewGroup, int i4) {
        this.f27865a = i4;
        this.f27866b = viewGroup;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f27865a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f27866b;
                actionBarOverlayLayout.P = null;
                actionBarOverlayLayout.E = false;
                break;
            default:
                y7.l lVar = (y7.l) this.f27866b;
                lVar.setEnabled(true);
                lVar.f36551a.setEnabled(true);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f27865a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f27866b;
                actionBarOverlayLayout.P = null;
                actionBarOverlayLayout.E = false;
                break;
            default:
                y7.l lVar = (y7.l) this.f27866b;
                lVar.setEnabled(true);
                lVar.f36551a.setEnabled(true);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f27865a) {
            case 1:
                y7.l lVar = (y7.l) this.f27866b;
                lVar.setEnabled(false);
                lVar.f36551a.setEnabled(false);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
