package n1;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b1.p f28306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28308d;

    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    public h(List list, b1.p pVar) {
        this.f28305a = list;
        this.f28306b = pVar;
        MotionEvent motionEvent = pVar != null ? (MotionEvent) ((com.google.android.gms.internal.p000firebaseauthapi.f) pVar.f1848c).f16406b : null;
        int i4 = 0;
        this.f28307c = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = pVar != null ? (MotionEvent) ((com.google.android.gms.internal.p000firebaseauthapi.f) pVar.f1848c).f16406b : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = pVar != null ? (MotionEvent) ((com.google.android.gms.internal.p000firebaseauthapi.f) pVar.f1848c).f16406b : null;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i4 = 1;
            } else if (actionMasked == 1) {
                i4 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i4 = 1;
                        break;
                    case 6:
                        i4 = 2;
                        break;
                    case 7:
                        i4 = 3;
                        break;
                    case 8:
                        i4 = 6;
                        break;
                    case 9:
                        i4 = 4;
                        break;
                    case 10:
                        i4 = 5;
                        break;
                }
            } else {
                i4 = 3;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i4 < size) {
                    q qVar = (q) list.get(i4);
                    if (o.c(qVar)) {
                        i4 = 2;
                    } else if (o.a(qVar)) {
                        i4 = 1;
                    } else {
                        i4++;
                    }
                } else {
                    i4 = 3;
                }
            }
        }
        this.f28308d = i4;
    }
}
