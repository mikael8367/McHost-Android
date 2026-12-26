package com.unity3d.ads.core.domain.attribution;

import af.c0;
import ag.c;
import ag.j;
import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.os.ext.SdkExtensions;
import android.view.InputEvent;
import bg.a;
import cf.hj;
import cf.j5;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import i3.i;
import kotlin.jvm.internal.m;
import ug.e0;
import vf.d;
import xg.f1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidAttribution {
    private final ISDKDispatchers dispatchers;
    private final d measurementManager$delegate;
    private final SessionRepository sessionRepository;

    public AndroidAttribution(Context context, ISDKDispatchers dispatchers, SessionRepository sessionRepository) {
        m.f(context, "context");
        m.f(dispatchers, "dispatchers");
        m.f(sessionRepository, "sessionRepository");
        this.dispatchers = dispatchers;
        this.sessionRepository = sessionRepository;
        this.measurementManager$delegate = j5.z(new c0(9, this, context));
    }

    private final MeasurementManager getMeasurementManager() {
        return i.d(this.measurementManager$delegate.getValue());
    }

    private final Uri getUri(String str, AdObject adObject) {
        Uri uri = Uri.parse(str);
        m.e(uri, "parse(this)");
        Uri uriBuild = uri.buildUpon().appendQueryParameter("sessionToken", ProtobufExtensionsKt.toBase64$default(this.sessionRepository.getSessionToken(), false, 1, null)).appendQueryParameter(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(adObject.getTrackingToken(), false, 1, null)).build();
        m.e(uriBuild, "build(...)");
        return uriBuild;
    }

    public final Object isAvailable(c cVar) throws Throwable {
        if (Device.getApiLevel() < 33) {
            return Boolean.FALSE;
        }
        if (SdkExtensions.getExtensionVersion(1000000) < 4) {
            return Boolean.FALSE;
        }
        if (getMeasurementManager() == null) {
            return Boolean.FALSE;
        }
        if (!AdServicesState.isAdServicesStateEnabled()) {
            return Boolean.FALSE;
        }
        final j jVar = new j(hj.l(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.getMeasurementApiStatus(e0.f(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$isAvailable$2$1
                public /* bridge */ /* synthetic */ void onResult(Object obj) {
                    onResult(((Number) obj).intValue());
                }

                public void onError(Exception error) {
                    m.f(error, "error");
                    jVar.resumeWith(Boolean.FALSE);
                }

                public void onResult(int i4) {
                    jVar.resumeWith(Boolean.valueOf(i4 == 1));
                }
            });
        } else {
            jVar.resumeWith(Boolean.FALSE);
        }
        Object objA = jVar.a();
        a aVar = a.f2840a;
        return objA;
    }

    public final Object registerClick(String str, AdObject adObject, c cVar) throws Throwable {
        WebViewContainer webViewContainer;
        f1 lastInputEvent;
        InputEvent inputEvent;
        if (getMeasurementManager() == null) {
            return Boolean.FALSE;
        }
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null || (lastInputEvent = webViewContainer.getLastInputEvent()) == null || (inputEvent = (InputEvent) lastInputEvent.getValue()) == null) {
            return Boolean.FALSE;
        }
        final j jVar = new j(hj.l(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), inputEvent, e0.f(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerClick$2$1
                public void onResult(Object p10) {
                    m.f(p10, "p0");
                    jVar.resumeWith(Boolean.TRUE);
                }

                public void onError(Exception error) {
                    m.f(error, "error");
                    jVar.resumeWith(Boolean.FALSE);
                }
            });
        } else {
            jVar.resumeWith(Boolean.FALSE);
        }
        Object objA = jVar.a();
        a aVar = a.f2840a;
        return objA;
    }

    public final Object registerView(String str, AdObject adObject, c cVar) throws Throwable {
        if (getMeasurementManager() == null) {
            return Boolean.FALSE;
        }
        final j jVar = new j(hj.l(cVar));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), null, e0.f(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerView$2$1
                public void onResult(Object p10) {
                    m.f(p10, "p0");
                    jVar.resumeWith(Boolean.TRUE);
                }

                public void onError(Exception error) {
                    m.f(error, "error");
                    jVar.resumeWith(Boolean.FALSE);
                }
            });
        } else {
            jVar.resumeWith(Boolean.FALSE);
        }
        Object objA = jVar.a();
        a aVar = a.f2840a;
        return objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeasurementManager getMeasurementManager(Context context) {
        if (Device.getApiLevel() >= 33 && SdkExtensions.getExtensionVersion(1000000) >= 4) {
            return i.d(context.getSystemService(i.t()));
        }
        return null;
    }
}
