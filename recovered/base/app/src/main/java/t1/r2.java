package t1;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wg.h f32675a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(wg.h hVar, Handler handler) {
        super(handler);
        this.f32675a = hVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2, Uri uri) {
        this.f32675a.f(vf.r.f34459a);
    }
}
