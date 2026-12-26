package t2;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Window.OnFrameMetricsAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u8.m f32760a;

    public f(u8.m mVar) {
        this.f32760a = mVar;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i4) {
        u8.m mVar = this.f32760a;
        if ((mVar.f33374b & 1) != 0) {
            SparseIntArray sparseIntArray = ((SparseIntArray[]) mVar.f33375c)[0];
            long metric = frameMetrics.getMetric(8);
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + metric) / 1000000);
                if (metric >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }
    }
}
