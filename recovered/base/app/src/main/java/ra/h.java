package ra;

import android.content.Context;
import android.text.TextUtils;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import java.util.Objects;
import s1.v;
import u0.m;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f31545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f31546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f31547h;

    public h(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        z.j("ApplicationId must be set.", !b9.c.b(str));
        this.f31541b = str;
        this.f31540a = str2;
        this.f31542c = str3;
        this.f31543d = str4;
        this.f31544e = str5;
        this.f31545f = str6;
        this.f31546g = str7;
        this.f31547h = str8;
    }

    public static h a(Context context) {
        m mVar = new m(context);
        String strA = mVar.a(AndroidGoogleAppIdDataSource.GOOGLE_APP_ID_RESOURCE_NAME);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new h(strA, mVar.a("google_api_key"), mVar.a("firebase_database_url"), mVar.a("ga_trackingId"), mVar.a("gcm_defaultSenderId"), mVar.a("google_storage_bucket"), mVar.a("recaptcha_site_key"), mVar.a("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Objects.equals(this.f31541b, hVar.f31541b) && Objects.equals(this.f31540a, hVar.f31540a) && Objects.equals(this.f31542c, hVar.f31542c) && Objects.equals(this.f31543d, hVar.f31543d) && Objects.equals(this.f31544e, hVar.f31544e) && Objects.equals(this.f31545f, hVar.f31545f) && Objects.equals(this.f31546g, hVar.f31546g) && Objects.equals(this.f31547h, hVar.f31547h);
    }

    public final int hashCode() {
        return Objects.hash(this.f31541b, this.f31540a, this.f31542c, this.f31543d, this.f31544e, this.f31545f, this.f31546g, this.f31547h);
    }

    public final String toString() {
        v vVar = new v(this);
        vVar.a(this.f31541b, "applicationId");
        vVar.a(this.f31540a, "apiKey");
        vVar.a(this.f31542c, "databaseUrl");
        vVar.a(this.f31544e, "gcmSenderId");
        vVar.a(this.f31545f, "storageBucket");
        vVar.a(this.f31546g, "recaptchaSiteKey");
        vVar.a(this.f31547h, "projectId");
        return vVar.toString();
    }
}
