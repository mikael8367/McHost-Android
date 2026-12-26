package com.unity3d.ads.adplayer;

import com.unity3d.services.ads.offerwall.OfferwallEvent;
import java.util.Map;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import vf.r;
import xg.k;
import xg.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface AdPlayer {
    public static final String AD_REFRESH_EVENT = "AD_REFRESH";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public static final String AD_REFRESH_EVENT = "AD_REFRESH";
        public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final p0 broadcastEventChannel = k.b(0, 0, 7);

        private Companion() {
        }

        public final p0 getBroadcastEventChannel() {
            return broadcastEventChannel;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class DefaultImpls {
        public static Object destroy(AdPlayer adPlayer, ag.c cVar) {
            e0.j(adPlayer.getScope(), null);
            return r.f34459a;
        }

        public static void show(AdPlayer adPlayer, ShowOptions showOptions) {
            m.f(showOptions, "showOptions");
            throw new vf.f();
        }
    }

    Object destroy(ag.c cVar);

    void dispatchShowCompleted();

    xg.g getOnLoadEvent();

    xg.g getOnOfferwallEvent();

    xg.g getOnShowEvent();

    c0 getScope();

    WebViewContainer getWebViewContainer();

    Object onAllowedPiiChange(byte[] bArr, ag.c cVar);

    Object onBroadcastEvent(String str, ag.c cVar);

    Object requestShow(Map<String, ? extends Object> map, ag.c cVar);

    Object sendActivityDestroyed(ag.c cVar);

    Object sendFocusChange(boolean z2, ag.c cVar);

    Object sendMuteChange(boolean z2, ag.c cVar);

    Object sendOfferwallEvent(OfferwallEvent offerwallEvent, ag.c cVar);

    Object sendPrivacyFsmChange(byte[] bArr, ag.c cVar);

    Object sendUserConsentChange(byte[] bArr, ag.c cVar);

    Object sendVisibilityChange(boolean z2, ag.c cVar);

    Object sendVolumeChange(double d10, ag.c cVar);

    void show(ShowOptions showOptions);
}
