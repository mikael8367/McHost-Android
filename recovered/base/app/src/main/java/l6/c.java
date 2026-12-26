package l6;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import p6.m;
import t6.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {
    @Override // l6.b
    public final String a(Object obj, m mVar) {
        Uri uri = (Uri) obj;
        if (!kotlin.jvm.internal.m.a(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri);
        sb2.append('-');
        Configuration configuration = mVar.f29703a.getResources().getConfiguration();
        Bitmap.Config[] configArr = e.f32838a;
        sb2.append(configuration.uiMode & 48);
        return sb2.toString();
    }
}
