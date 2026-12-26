package t1;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v2 f32729a = new v2();

    public final void a(s sVar) {
        ViewParent parent = sVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(sVar, sVar);
        }
    }
}
