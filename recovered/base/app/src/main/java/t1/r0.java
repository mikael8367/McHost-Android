package t1;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32667a;

    public r0(Context context) {
        this.f32667a = context;
    }

    public final void a(String str) {
        this.f32667a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }
}
