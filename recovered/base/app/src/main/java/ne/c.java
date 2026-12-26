package ne;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.a0;
import com.google.android.gms.internal.ads.gw0;
import com.google.android.gms.internal.ads.hw0;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import je.d;
import je.j;
import le.e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WebView f28458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f28459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f28460h;

    public c(String str, Map map) {
        super(str);
        this.f28459g = null;
        this.f28460h = map;
    }

    @Override // ne.a
    public final void b(j jVar, d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(dVar.f24978d);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (it.hasNext()) {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        c(jVar, dVar, jSONObject);
    }

    @Override // ne.a
    public final void d() {
        super.d();
        new Handler().postDelayed(new a0(this), Math.max(4000 - (this.f28459g == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f28459g.longValue(), TimeUnit.NANOSECONDS)), WebViewScreenCapture.CACHE_TTL_MS));
        this.f28458f = null;
    }

    @Override // ne.a
    public final void f() {
        WebView webView = new WebView(e.f26639b.f26640a);
        this.f28458f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f28458f.getSettings().setAllowContentAccess(false);
        this.f28458f.getSettings().setAllowFileAccess(false);
        this.f28458f.setWebViewClient(new hw0(this, 2));
        this.f28454b = new gw0(this.f28458f);
        WebView webView2 = this.f28458f;
        if (webView2 != null && !TextUtils.isEmpty(null)) {
            try {
                webView2.evaluateJavascript(null, null);
            } catch (IllegalStateException unused) {
                webView2.loadUrl("javascript: null");
            }
        }
        Map map = this.f28460h;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            map.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        this.f28459g = Long.valueOf(System.nanoTime());
    }
}
