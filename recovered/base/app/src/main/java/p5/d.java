package p5;

import android.net.Uri;
import android.webkit.WebView;
import q5.n;
import q5.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f29634a = 0;

    static {
        Uri.parse("*");
        Uri.parse("");
    }

    public static n6.d a(WebView webView) {
        return new n6.d(p.f30351a.createWebView(webView));
    }

    public static String b() {
        if (n.f30348h.b()) {
            return p.f30351a.getStatics().getVariationsHeader();
        }
        throw n.a();
    }
}
