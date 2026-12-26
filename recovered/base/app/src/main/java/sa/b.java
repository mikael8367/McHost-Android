package sa;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f32085g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SimpleDateFormat f32086h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Date f32090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f32091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f32092f;

    public b(String str, String str2, String str3, Date date, long j, long j10) {
        this.f32087a = str;
        this.f32088b = str2;
        this.f32089c = str3;
        this.f32090d = date;
        this.f32091e = j;
        this.f32092f = j10;
    }

    public final va.a a() {
        va.a aVar = new va.a();
        aVar.f34250a = "frc";
        aVar.f34261m = this.f32090d.getTime();
        aVar.f34251b = this.f32087a;
        aVar.f34252c = this.f32088b;
        String str = this.f32089c;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        aVar.f34253d = str;
        aVar.f34254e = this.f32091e;
        aVar.j = this.f32092f;
        return aVar;
    }
}
