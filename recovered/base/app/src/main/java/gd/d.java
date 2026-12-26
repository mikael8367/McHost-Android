package gd;

import android.net.Uri;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dd.b f22245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ag.h f22246b;

    public d(dd.b appInfo, ag.h blockingDispatcher) {
        kotlin.jvm.internal.m.f(appInfo, "appInfo");
        kotlin.jvm.internal.m.f(blockingDispatcher, "blockingDispatcher");
        this.f22245a = appInfo;
        this.f22246b = blockingDispatcher;
    }

    public static final URL a(d dVar) {
        dVar.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme(HttpRequest.DEFAULT_SCHEME).authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath(AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID).appendPath("gmp");
        dd.b bVar = dVar.f22245a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(bVar.f19528a).appendPath("settings");
        dd.a aVar = bVar.f19529b;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", aVar.f19522c).appendQueryParameter("display_version", aVar.f19521b).build().toString());
    }
}
