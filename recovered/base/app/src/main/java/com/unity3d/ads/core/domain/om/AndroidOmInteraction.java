package com.unity3d.ads.core.domain.om;

import android.webkit.WebView;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OmidOptions;
import je.f;
import je.g;
import je.h;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AndroidOmInteraction implements OmInteraction {
    private final f getCreativeType(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("creativeType");
        if (iOptInt == 1) {
            return f.DEFINED_BY_JAVASCRIPT;
        }
        if (iOptInt == 2) {
            return f.HTML_DISPLAY;
        }
        if (iOptInt == 3) {
            return f.NATIVE_DISPLAY;
        }
        if (iOptInt == 4) {
            return f.VIDEO;
        }
        if (iOptInt == 5) {
            return f.AUDIO;
        }
        throw new IllegalArgumentException("Invalid creativeType");
    }

    private final g getImpressionType(JSONObject jSONObject) {
        switch (jSONObject.optInt("impressionType")) {
            case 1:
                return g.DEFINED_BY_JAVASCRIPT;
            case 2:
                return g.UNSPECIFIED;
            case 3:
                return g.LOADED;
            case 4:
                return g.BEGIN_TO_RENDER;
            case 5:
                return g.ONE_PIXEL;
            case 6:
                return g.VIEWABLE;
            case 7:
                return g.AUDIBLE;
            case 8:
                return g.OTHER;
            default:
                throw new IllegalArgumentException("Invalid impressionType");
        }
    }

    private final h getImpressionsOwner(JSONObject jSONObject) {
        h hVar = h.NONE;
        try {
            int iOptInt = jSONObject.optInt("impressionOwner");
            if (iOptInt == 1) {
                return h.JAVASCRIPT;
            }
            if (iOptInt == 2) {
                return h.NATIVE;
            }
            if (iOptInt == 3) {
                return hVar;
            }
            throw new IllegalArgumentException("Invalid impressionOwner");
        } catch (IllegalArgumentException unused) {
            return hVar;
        }
    }

    private final h getMediaEventsOwner(JSONObject jSONObject) {
        h hVar = h.NONE;
        try {
            int iOptInt = jSONObject.optInt("mediaEventsOwner");
            if (iOptInt == 1) {
                return h.JAVASCRIPT;
            }
            if (iOptInt == 2) {
                return h.NATIVE;
            }
            if (iOptInt == 3) {
                return hVar;
            }
            throw new IllegalArgumentException("Invalid mediaEventsOwner");
        } catch (IllegalArgumentException unused) {
            return hVar;
        }
    }

    private final h getVideoEventsOwner(JSONObject jSONObject) {
        h hVar = h.NONE;
        try {
            int iOptInt = jSONObject.optInt("videoEventsOwner");
            if (iOptInt == 1) {
                return h.JAVASCRIPT;
            }
            if (iOptInt == 2) {
                return h.NATIVE;
            }
            if (iOptInt == 3) {
                return hVar;
            }
            throw new IllegalArgumentException("Invalid videoEventsOwner");
        } catch (IllegalArgumentException unused) {
            return hVar;
        }
    }

    @Override // com.unity3d.ads.core.domain.om.OmInteraction
    public OmidOptions getOMidOptions(JSONObject options) {
        m.f(options, "options");
        return new OmidOptions(options.optBoolean("isolateVerificationScripts"), getImpressionsOwner(options), getVideoEventsOwner(options), options.optString("customReferenceData"), getImpressionType(options), getCreativeType(options), getMediaEventsOwner(options));
    }

    @Override // com.unity3d.ads.core.domain.om.OmInteraction
    public WebView getWebview(AdObject adObject) {
        WebViewContainer webViewContainer;
        m.f(adObject, "adObject");
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null) {
            return null;
        }
        return webViewContainer.getWebView();
    }
}
