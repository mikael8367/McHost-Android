package g8;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f22127b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f22128c = new AtomicReference(a.UNKNOWN);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f22129d = new AtomicReference(b.UNKNOWN);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f22130e = new AtomicReference(c.UNKNOWN);

    public d(Context context) {
        this.f22126a = context;
    }
}
