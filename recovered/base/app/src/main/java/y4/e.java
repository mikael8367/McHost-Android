package y4;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;
import cf.rc;
import com.google.android.gms.ads.MobileAds;
import i3.i;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36492b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(TopicsManager topicsManager, int i4) {
        super(topicsManager);
        this.f36492b = i4;
    }

    @Override // y4.g
    public GetTopicsRequest a(b request) {
        switch (this.f36492b) {
            case 0:
                m.f(request, "request");
                GetTopicsRequest getTopicsRequestBuild = i.e().setAdsSdkName(MobileAds.ERROR_DOMAIN).setShouldRecordObservation(request.f36486a).build();
                m.e(getTopicsRequestBuild, "Builder()\n            .s…ion)\n            .build()");
                return getTopicsRequestBuild;
            case 1:
                m.f(request, "request");
                GetTopicsRequest getTopicsRequestBuild2 = i.e().setAdsSdkName(MobileAds.ERROR_DOMAIN).setShouldRecordObservation(request.f36486a).build();
                m.e(getTopicsRequestBuild2, "Builder()\n            .s…ion)\n            .build()");
                return getTopicsRequestBuild2;
            case 2:
                m.f(request, "request");
                GetTopicsRequest getTopicsRequestBuild3 = i.e().setAdsSdkName(MobileAds.ERROR_DOMAIN).setShouldRecordObservation(request.f36486a).build();
                m.e(getTopicsRequestBuild3, "Builder()\n            .s…ion)\n            .build()");
                return getTopicsRequestBuild3;
            case 3:
            default:
                return super.a(request);
            case 4:
                m.f(request, "request");
                GetTopicsRequest getTopicsRequestBuild4 = i.e().setAdsSdkName(MobileAds.ERROR_DOMAIN).setShouldRecordObservation(request.f36486a).build();
                m.e(getTopicsRequestBuild4, "Builder()\n            .s…ion)\n            .build()");
                return getTopicsRequestBuild4;
        }
    }

    @Override // y4.g
    public c b(GetTopicsResponse response) {
        switch (this.f36492b) {
            case 0:
                m.f(response, "response");
                return rc.h(response);
            case 1:
            default:
                return super.b(response);
            case 2:
                m.f(response, "response");
                return rc.h(response);
        }
    }
}
