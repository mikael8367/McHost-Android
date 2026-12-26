package d1;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f19326a;

    public k(PathMeasure pathMeasure) {
        this.f19326a = pathMeasure;
    }

    public final void a(float f10, float f11, i iVar) {
        if (iVar == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.f19326a.getSegment(f10, f11, iVar.f19316a, true);
    }
}
