package l;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import m.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f26142b;

    public /* synthetic */ d(l lVar, int i4) {
        this.f26141a = i4;
        this.f26142b = lVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f26141a) {
            case 0:
                g gVar = (g) this.f26142b;
                ArrayList arrayList = gVar.D;
                if (gVar.d() && arrayList.size() > 0) {
                    int i4 = 0;
                    if (!((f) arrayList.get(0)).f26145a.Q) {
                        View view = gVar.K;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                ((f) obj).f26145a.e();
                            }
                        } else {
                            gVar.dismiss();
                        }
                    }
                    break;
                }
                break;
            default:
                s sVar = (s) this.f26142b;
                h1 h1Var = sVar.D;
                if (sVar.d() && !h1Var.Q) {
                    View view2 = sVar.I;
                    if (view2 != null && view2.isShown()) {
                        h1Var.e();
                    } else {
                        sVar.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
