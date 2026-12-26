package lc;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import u8.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final oc.a f26617e = oc.a.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f26618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oj.a f26619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f26620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26621d;

    public f(Activity activity) {
        oj.a aVar = new oj.a(11, (byte) 0);
        HashMap map = new HashMap();
        this.f26621d = false;
        this.f26618a = activity;
        this.f26619b = aVar;
        this.f26620c = map;
    }

    public final vc.d a() {
        boolean z2 = this.f26621d;
        oc.a aVar = f26617e;
        if (!z2) {
            aVar.a("No recording has been started.");
            return new vc.d();
        }
        SparseIntArray sparseIntArray = ((SparseIntArray[]) ((m) this.f26619b.f28842b).f33375c)[0];
        if (sparseIntArray == null) {
            aVar.a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
            return new vc.d();
        }
        int i4 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < sparseIntArray.size(); i12++) {
            int iKeyAt = sparseIntArray.keyAt(i12);
            int iValueAt = sparseIntArray.valueAt(i12);
            i4 += iValueAt;
            if (iKeyAt > 700) {
                i11 += iValueAt;
            }
            if (iKeyAt > 16) {
                i10 += iValueAt;
            }
        }
        return new vc.d(new pc.e(i4, i10, i11));
    }

    public final void b() {
        boolean z2 = this.f26621d;
        Activity activity = this.f26618a;
        if (z2) {
            f26617e.b("FrameMetricsAggregator is already recording %s", activity.getClass().getSimpleName());
            return;
        }
        m mVar = (m) this.f26619b.f28842b;
        mVar.getClass();
        if (m.C == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            m.C = handlerThread;
            handlerThread.start();
            m.D = new Handler(m.C.getLooper());
        }
        for (int i4 = 0; i4 <= 8; i4++) {
            SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) mVar.f33375c;
            if (sparseIntArrayArr[i4] == null) {
                if (((1 << i4) & mVar.f33374b) != 0) {
                    sparseIntArrayArr[i4] = new SparseIntArray();
                }
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener((t2.f) mVar.f33377e, m.D);
        ((ArrayList) mVar.f33376d).add(new WeakReference(activity));
        this.f26621d = true;
    }
}
