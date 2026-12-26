package t1;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends e3.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f32613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.a f32614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f32615f;

    public n(s sVar, androidx.compose.ui.node.a aVar, s sVar2) {
        this.f32613d = sVar;
        this.f32614e = aVar;
        this.f32615f = sVar2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    @Override // e3.b
    public final void c(View view, f3.c cVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = cVar.f21586a;
        this.f20527a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        s sVar = this.f32613d;
        e0 e0Var = sVar.I;
        if (e0Var.u()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        androidx.compose.ui.node.a aVar = this.f32614e;
        androidx.compose.ui.node.a aVarR = aVar.r();
        while (true) {
            if (aVarR == null) {
                aVarR = null;
                break;
            } else if (aVarR.S.e(8)) {
                break;
            } else {
                aVarR = aVarR.r();
            }
        }
        Integer numValueOf = aVarR != null ? Integer.valueOf(aVarR.f1212b) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == sVar.getSemanticsOwner().a().f36432g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        cVar.f21587b = iIntValue;
        s sVar2 = this.f32615f;
        accessibilityNodeInfo.setParent(sVar2, iIntValue);
        int i4 = aVar.f1212b;
        Integer num = (Integer) e0Var.f32553a0.get(Integer.valueOf(i4));
        if (num != null) {
            int iIntValue2 = num.intValue();
            p2.h hVarY = f0.y(sVar.getAndroidViewsHandler$ui_release(), num.intValue());
            if (hVarY != null) {
                accessibilityNodeInfo.setTraversalBefore(hVarY);
            } else {
                accessibilityNodeInfo.setTraversalBefore(sVar2, iIntValue2);
            }
            s.a(sVar, i4, accessibilityNodeInfo, e0Var.f32555c0);
        }
        Integer num2 = (Integer) e0Var.f32554b0.get(Integer.valueOf(i4));
        if (num2 != null) {
            int iIntValue3 = num2.intValue();
            p2.h hVarY2 = f0.y(sVar.getAndroidViewsHandler$ui_release(), num2.intValue());
            if (hVarY2 != null) {
                accessibilityNodeInfo.setTraversalAfter(hVarY2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(sVar2, iIntValue3);
            }
            s.a(sVar, i4, accessibilityNodeInfo, e0Var.f32557d0);
        }
    }
}
