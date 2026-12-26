package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1534b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f1535c = new r(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f1536d = new q(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        kotlin.jvm.internal.m.f(intent, "intent");
        return this.f1536d;
    }
}
