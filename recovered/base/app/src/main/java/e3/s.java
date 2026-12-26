package e3;

import android.content.Intent;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static j3.e a(Intent intent) {
        kotlin.jvm.internal.m.f(intent, "intent");
        GetCredentialException getCredentialException = (GetCredentialException) intent.getSerializableExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION", GetCredentialException.class);
        if (getCredentialException == null) {
            return null;
        }
        String type = getCredentialException.getType();
        kotlin.jvm.internal.m.e(type, "getType(...)");
        return l3.K(getCredentialException.getMessage(), type);
    }

    public static i3.o b(Intent intent) {
        kotlin.jvm.internal.m.f(intent, "intent");
        GetCredentialResponse getCredentialResponse = (GetCredentialResponse) intent.getParcelableExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE", GetCredentialResponse.class);
        if (getCredentialResponse == null) {
            return null;
        }
        Credential credential = getCredentialResponse.getCredential();
        kotlin.jvm.internal.m.e(credential, "getCredential(...)");
        String type = credential.getType();
        kotlin.jvm.internal.m.e(type, "getType(...)");
        Bundle data = credential.getData();
        kotlin.jvm.internal.m.e(data, "getData(...)");
        return new i3.o(cf.c1.c(data, type));
    }

    public static AccessibilityNodeInfo.AccessibilityAction c() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float d(VelocityTracker velocityTracker, int i4) {
        return velocityTracker.getAxisVelocity(i4);
    }

    public static void e(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence f(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static int g(ViewConfiguration viewConfiguration, int i4, int i10, int i11) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i4, i10, i11);
    }

    public static int h(ViewConfiguration viewConfiguration, int i4, int i10, int i11) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i4, i10, i11);
    }

    public static boolean i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static void j(TextView textView, int i4, float f10) {
        textView.setLineHeight(i4, f10);
    }
}
