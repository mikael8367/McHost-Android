package t6;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import cf.t5;
import java.io.Closeable;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config[] f32838a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config f32839b = Bitmap.Config.HARDWARE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Headers f32840c = new Headers.Builder().d();

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || sg.k.s0(str)) {
            return null;
        }
        String strR0 = sg.k.R0('#', str, str);
        String strR1 = sg.k.R0('?', strR0, strR0);
        return mimeTypeMap.getMimeTypeFromExtension(sg.k.M0('.', sg.k.M0('/', strR1, strR1), ""));
    }

    public static final boolean c(Uri uri) {
        return kotlin.jvm.internal.m.a(uri.getScheme(), "file") && kotlin.jvm.internal.m.a((String) wf.m.m0(uri.getPathSegments()), "android_asset");
    }

    public static final int d(t5 t5Var, q6.f fVar) {
        if (t5Var instanceof q6.a) {
            return ((q6.a) t5Var).f30352h;
        }
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        throw new bb.m(false);
    }
}
