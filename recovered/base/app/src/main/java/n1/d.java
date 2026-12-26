package n1;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f28290b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f28291c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f28292d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28293e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28294f = -1;

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:72:0x0143  */
    /* JADX WARN: Code duplicated, block: B:74:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:79:0x014e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0154  */
    /* JADX WARN: Code duplicated, block: B:82:0x0157  */
    /* JADX WARN: Code duplicated, block: B:85:0x0169  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    public final com.google.android.gms.internal.p000firebaseauthapi.f a(MotionEvent motionEvent, t1.s sVar) {
        long j;
        int i4;
        int i10;
        long jValueAt;
        long j10;
        long jN;
        long jA;
        long jX;
        int toolType;
        int i11;
        int historySize;
        int i12;
        char c10;
        char c11;
        long jA2;
        float historicalX;
        int i13;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f28290b;
        SparseBooleanArray sparseBooleanArray = this.f28291c;
        if (actionMasked == 3) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.f28293e || source != this.f28294f) {
                this.f28293e = toolType2;
                this.f28294f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            j = 1;
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j11 = this.f28289a;
                this.f28289a = j11 + 1;
                sparseLongArray.put(pointerId, j11);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 != 9) {
            j = 1;
        } else {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j12 = this.f28289a;
                j = 1;
                this.f28289a = j12 + 1;
                sparseLongArray.put(pointerId2, j12);
            } else {
                j = 1;
            }
        }
        boolean z2 = actionMasked == 10 || actionMasked == 7 || actionMasked == 9;
        boolean z8 = actionMasked == 8;
        if (z2) {
            i4 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i4 = 1;
        }
        int actionIndex2 = actionMasked != i4 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f28292d;
        arrayList.clear();
        long j13 = j;
        int pointerCount = motionEvent.getPointerCount();
        int i14 = 0;
        while (i14 < pointerCount) {
            boolean z10 = (z2 || i14 == actionIndex2 || (z8 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i14);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j14 = this.f28289a;
                this.f28289a = j14 + j13;
                sparseLongArray.put(pointerId3, j14);
                jValueAt = j14;
            }
            float pressure = motionEvent.getPressure(i14);
            long jA3 = d9.a.a(motionEvent.getX(i14), motionEvent.getY(i14));
            long jA4 = c1.c.a(3, jA3);
            if (i14 == 0) {
                jA = d9.a.a(motionEvent.getRawX(), motionEvent.getRawY());
                jX = sVar.x(jA);
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jA = e.f28295a.a(motionEvent, i14);
                    jX = sVar.x(jA);
                } else {
                    j10 = jA3;
                    jN = sVar.n(jA3);
                }
                toolType = motionEvent.getToolType(i14);
                if (toolType == 0) {
                    i11 = 0;
                } else if (toolType != 1) {
                    i13 = 2;
                    if (toolType != 2) {
                        if (toolType != 3) {
                            i13 = 4;
                            if (toolType != 4) {
                                i11 = 0;
                            }
                        }
                        i11 = i13;
                    } else {
                        i11 = 3;
                    }
                } else {
                    i11 = 1;
                }
                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                for (i12 = 0; i12 < historySize; i12++) {
                    historicalX = motionEvent.getHistoricalX(i14, i12);
                    float historicalY = motionEvent.getHistoricalY(i14, i12);
                    if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                        long jA5 = d9.a.a(historicalX, historicalY);
                        arrayList2.add(new c(motionEvent.getHistoricalEventTime(i12), jA5, jA5));
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    c11 = '\n';
                    c10 = '\t';
                    jA2 = d9.a.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } else {
                    c10 = '\t';
                    c11 = '\n';
                    jA2 = c1.c.f2936b;
                }
                arrayList.add(new s(jValueAt, motionEvent.getEventTime(), jN, j10, z10, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i14), false), arrayList2, jA2, jA4));
                i14++;
                z2 = z2;
                z8 = z8;
            }
            jN = jA;
            j10 = jX;
            toolType = motionEvent.getToolType(i14);
            if (toolType == 0) {
                i11 = 0;
            } else if (toolType != 1) {
                i13 = 2;
                if (toolType != 2) {
                    if (toolType != 3) {
                        i13 = 4;
                        if (toolType != 4) {
                            i11 = 0;
                        }
                    }
                    i11 = i13;
                } else {
                    i11 = 3;
                }
            } else {
                i11 = 1;
            }
            ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i12 < historySize) {
                historicalX = motionEvent.getHistoricalX(i14, i12);
                float historicalY2 = motionEvent.getHistoricalY(i14, i12);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                c11 = '\n';
                c10 = '\t';
                jA2 = d9.a.a(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            } else {
                c10 = '\t';
                c11 = '\n';
                jA2 = c1.c.f2936b;
            }
            arrayList.add(new s(jValueAt, motionEvent.getEventTime(), jN, j10, z10, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i14), false), arrayList3, jA2, jA4));
            i14++;
            z2 = z2;
            z8 = z8;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i10 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i10 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i15 = i10;
                while (true) {
                    if (i15 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i15) == iKeyAt) {
                        break;
                    }
                    i15++;
                }
            }
        }
        motionEvent.getEventTime();
        return new com.google.android.gms.internal.p000firebaseauthapi.f(21, arrayList, motionEvent, false);
    }
}
