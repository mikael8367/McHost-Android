package ca;

import android.os.Bundle;
import com.unity3d.services.UnityAdsConstants;
import java.util.Set;
import wf.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f3077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f3078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f3079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3080d;

    public a(String str) {
        Bundle bundleO = we.c.o(str);
        Bundle bundleO2 = we.c.o(str);
        this.f3077a = bundleO;
        this.f3078b = bundleO2;
        this.f3079c = v.f35062a;
        bundleO.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundleO2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundleO.putInt("androidx.credentials.BUNDLE_KEY_TYPE_PRIORITY_VALUE", UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        bundleO2.putInt("androidx.credentials.BUNDLE_KEY_TYPE_PRIORITY_VALUE", UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        this.f3080d = str;
        if (str.length() <= 0) {
            throw new IllegalArgumentException("serverClientId should not be empty");
        }
    }
}
