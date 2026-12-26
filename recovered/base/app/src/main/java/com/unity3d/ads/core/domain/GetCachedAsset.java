package com.unity3d.ads.core.domain;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import cf.n5;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.m;
import sg.k;
import ug.e0;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class GetCachedAsset {
    public static final Companion Companion = new Companion(null);
    private final CacheRepository cacheRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final Context context;
    private final GetAssetFileName getAssetFileName;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String reasonPhraseOrDefault$unity_ads_defaultRelease(String reasonPhrase, int i4) {
            m.f(reasonPhrase, "reasonPhrase");
            return k.s0(reasonPhrase) ? l.c.e(i4, "Status ") : reasonPhrase;
        }

        private Companion() {
        }
    }

    public GetCachedAsset(CacheRepository cacheRepository, SessionRepository sessionRepository, Context context, CacheWebViewAssets cacheWebViewAssets, GetAssetFileName getAssetFileName) {
        m.f(cacheRepository, "cacheRepository");
        m.f(sessionRepository, "sessionRepository");
        m.f(context, "context");
        m.f(cacheWebViewAssets, "cacheWebViewAssets");
        m.f(getAssetFileName, "getAssetFileName");
        this.cacheRepository = cacheRepository;
        this.sessionRepository = sessionRepository;
        this.context = context;
        this.cacheWebViewAssets = cacheWebViewAssets;
        this.getAssetFileName = getAssetFileName;
    }

    private final WebResourceResponse buildWebResourceResponse(String str, String str2, int i4, String str3, Map<String, String> map, InputStream inputStream) {
        return new WebResourceResponse(str, str2, i4, Companion.reasonPhraseOrDefault$unity_ads_defaultRelease(str3, i4), map, inputStream);
    }

    private final WebResourceResponse getBundledAsset(Uri uri) {
        String strValueOf = String.valueOf(uri.getPath());
        String strL0 = k.L0(strValueOf, "/", strValueOf);
        try {
            InputStream inputStreamOpen = this.context.getAssets().open(strL0);
            m.e(inputStreamOpen, "open(...)");
            return new WebResourceResponse(StringExtensionsKt.guessMimeType(strL0), null, inputStreamOpen);
        } catch (Exception unused) {
            return getNotFoundResponse();
        }
    }

    private final WebResourceResponse getLegacyCachedAsset(Uri uri) {
        Object objI;
        String string = uri.toString();
        m.e(string, "toString(...)");
        CacheResult cacheResult = (CacheResult) e0.I(ag.i.f965a, new GetCachedAsset$getLegacyCachedAsset$result$1(this, k.O0(string, "/"), null));
        if (!(cacheResult instanceof CacheResult.Success)) {
            return getNotFoundResponse();
        }
        File file = ((CacheResult.Success) cacheResult).getCachedFile().getFile();
        if (file != null) {
            try {
                objI = new FileInputStream(file);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            FileInputStream fileInputStream = (FileInputStream) objI;
            if (fileInputStream != null) {
                String absolutePath = file.getAbsolutePath();
                m.c(absolutePath);
                return new WebResourceResponse(StringExtensionsKt.guessMimeType(absolutePath), null, fileInputStream);
            }
        }
        return null;
    }

    private final WebResourceResponse getNotFoundResponse() {
        return buildWebResourceResponse("text/html", "utf-8", 404, "Not Found", u.f35061a, new ByteArrayInputStream(new byte[0]));
    }

    public static /* synthetic */ WebResourceResponse invoke$default(GetCachedAsset getCachedAsset, Uri uri, String str, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            str = "";
        }
        return getCachedAsset.invoke(uri, str);
    }

    private final WebResourceResponse tryGetWebViewAsset(Uri uri, String str) {
        Object objI;
        File file;
        Object objI2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('/');
        String string = uri.toString();
        m.e(string, "toString(...)");
        sb2.append(k.O0(k.Q0(string, "?"), "/"));
        String string2 = sb2.toString();
        File file2 = this.cacheWebViewAssets.getCached().get(string2);
        if (file2 != null) {
            try {
                objI = new FileInputStream(file2);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            FileInputStream fileInputStream = (FileInputStream) objI;
            if (fileInputStream != null) {
                return new WebResourceResponse(StringExtensionsKt.guessMimeType(string2), null, fileInputStream);
            }
        } else {
            String string3 = uri.toString();
            m.e(string3, "toString(...)");
            CacheResult cacheResult = (CacheResult) e0.I(ag.i.f965a, new GetCachedAsset$tryGetWebViewAsset$result$1(this, this.getAssetFileName.invoke(string3), null));
            if ((cacheResult instanceof CacheResult.Success) && (file = ((CacheResult.Success) cacheResult).getCachedFile().getFile()) != null) {
                try {
                    objI2 = new FileInputStream(file);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                FileInputStream fileInputStream2 = (FileInputStream) objI2;
                if (fileInputStream2 != null) {
                    String absolutePath = file.getAbsolutePath();
                    m.c(absolutePath);
                    return buildWebResourceResponse(StringExtensionsKt.guessMimeType(absolutePath), null, 200, "OK", a4.a.m("Access-Control-Allow-Origin", "*"), fileInputStream2);
                }
            }
        }
        return null;
    }

    public final WebResourceResponse invoke(Uri uri, String webviewType) {
        m.f(uri, "uri");
        m.f(webviewType, "webviewType");
        boolean disableCustomScheme = this.sessionRepository.getFeatureFlags().getDisableCustomScheme();
        String host = uri.getHost();
        if (host != null) {
            int iHashCode = host.hashCode();
            if (iHashCode != -1921537799) {
                if (iHashCode == -1920242293 && host.equals(UnityAdsConstants.DefaultUrls.AD_CACHE_DOMAIN)) {
                    return disableCustomScheme ? tryGetWebViewAsset(uri, webviewType) : getLegacyCachedAsset(uri);
                }
            } else if (host.equals(UnityAdsConstants.DefaultUrls.AD_ASSET_DOMAIN)) {
                return getBundledAsset(uri);
            }
        }
        return tryGetWebViewAsset(uri, webviewType);
    }
}
