package m;

import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f27871b;

    public /* synthetic */ c(ActionBarOverlayLayout actionBarOverlayLayout, int i4) {
        this.f27870a = i4;
        this.f27871b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27870a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f27871b;
                actionBarOverlayLayout.c();
                actionBarOverlayLayout.P = actionBarOverlayLayout.f1041c.animate().translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setListener(actionBarOverlayLayout.Q);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f27871b;
                actionBarOverlayLayout2.c();
                actionBarOverlayLayout2.P = actionBarOverlayLayout2.f1041c.animate().translationY(-actionBarOverlayLayout2.f1041c.getHeight()).setListener(actionBarOverlayLayout2.Q);
                break;
        }
    }
}
