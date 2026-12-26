package v5;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import r5.v;
import r5.w;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f34005d = v.g("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f34006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r5.a f34007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34008c;

    public b(Context context, w wVar, boolean z2) {
        this.f34007b = wVar;
        this.f34006a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f34008c = z2;
    }
}
