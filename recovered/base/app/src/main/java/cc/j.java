package cc;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f3147b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f3148c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static j f3149d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zb.d f3150a;

    public j(zb.d dVar) {
        this.f3150a = dVar;
    }

    public final boolean a(dc.b bVar) {
        if (TextUtils.isEmpty(bVar.f19510c)) {
            return true;
        }
        long j = bVar.f19513f + bVar.f19512e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f3150a.getClass();
        return j < timeUnit.toSeconds(System.currentTimeMillis()) + f3147b;
    }
}
