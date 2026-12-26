package i3;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.credentials.ClearCredentialStateException;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ Class C() {
        return TopicsManager.class;
    }

    public static /* bridge */ /* synthetic */ MeasurementManager d(Object obj) {
        return (MeasurementManager) obj;
    }

    public static /* synthetic */ GetTopicsRequest.Builder e() {
        return new GetTopicsRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ GetTopicsResponse i(Object obj) {
        return (GetTopicsResponse) obj;
    }

    public static /* bridge */ /* synthetic */ Topic j(Object obj) {
        return (Topic) obj;
    }

    public static /* bridge */ /* synthetic */ TopicsManager l(Object obj) {
        return (TopicsManager) obj;
    }

    public static /* bridge */ /* synthetic */ ClearCredentialStateException p(Throwable th2) {
        return (ClearCredentialStateException) th2;
    }

    public static /* bridge */ /* synthetic */ GetCredentialException q(Throwable th2) {
        return (GetCredentialException) th2;
    }

    public static /* bridge */ /* synthetic */ GetCredentialResponse r(Object obj) {
        return (GetCredentialResponse) obj;
    }

    public static /* bridge */ /* synthetic */ Class t() {
        return MeasurementManager.class;
    }
}
