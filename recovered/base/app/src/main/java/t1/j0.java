package t1;

import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f32591a = new j0();

    public final void a(View view, n1.m mVar) {
        PointerIcon systemIcon = mVar instanceof n1.a ? PointerIcon.getSystemIcon(view.getContext(), ((n1.a) mVar).f28284b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (kotlin.jvm.internal.m.a(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
