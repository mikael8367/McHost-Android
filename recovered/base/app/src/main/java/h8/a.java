package h8;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.room.n0;
import com.google.android.gms.internal.ads.hn;
import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.km;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.qf;
import com.google.android.gms.internal.ads.tq0;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.wt0;
import com.google.android.gms.internal.ads.xe0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.yo0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import s.f0;
import z7.d0;
import z7.e0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f23128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qf f23129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final tq0 f23130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xe0 f23132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jy f23134h = ky.f9968f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final wt0 f23135i;
    public final q j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f23136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f23137l;

    public a(WebView webView, qf qfVar, xe0 xe0Var, wt0 wt0Var, tq0 tq0Var, q qVar, b bVar, p pVar) {
        this.f23128b = webView;
        Context context = webView.getContext();
        this.f23127a = context;
        this.f23129c = qfVar;
        this.f23132f = xe0Var;
        yl.a(context);
        ul ulVar = yl.f15170qb;
        v7.r rVar = v7.r.f34166e;
        this.f23131e = ((Integer) rVar.f34169c.a(ulVar)).intValue();
        this.f23133g = ((Boolean) rVar.f34169c.a(yl.f15187rb)).booleanValue();
        this.f23135i = wt0Var;
        this.f23130d = tq0Var;
        this.j = qVar;
        this.f23136k = bVar;
        this.f23137l = pVar;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        try {
            u7.k kVar = u7.k.C;
            kVar.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strH = this.f23129c.f12042b.h(this.f23127a, str, this.f23128b);
            if (!this.f23133g) {
                return strH;
            }
            kVar.f33316k.getClass();
            e0.u(this.f23132f, "csg", new Pair("clat", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            return strH;
        } catch (RuntimeException e10) {
            int i4 = z.f37050b;
            a8.m.d("Exception getting click signals. ", e10);
            u7.k.C.f33314h.d("TaggingLibraryJsInterface.getClickSignals", e10);
            return "";
        }
    }

    @JavascriptInterface
    public String getClickSignalsWithTimeout(String str, int i4) {
        if (i4 <= 0) {
            String strM = f0.m(i4, "Invalid timeout for getting click signals. Timeout=", new StringBuilder(String.valueOf(i4).length() + 51));
            int i10 = z.f37050b;
            a8.m.c(strM);
            return "";
        }
        try {
            return (String) ky.f9963a.I(new a6.u(15, this, str, false)).get(Math.min(i4, this.f23131e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            int i11 = z.f37050b;
            a8.m.d("Exception getting click signals with timeout. ", e10);
            u7.k.C.f33314h.d("TaggingLibraryJsInterface.getClickSignalsWithTimeout", e10);
            return e10 instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public String getQueryInfo() {
        d0 d0Var = u7.k.C.f33309c;
        String string = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        km kmVar = new km(this, string);
        if (((Boolean) hn.f8703e.o()).booleanValue()) {
            this.j.a(this.f23128b, kmVar);
            return string;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.tb)).booleanValue()) {
            this.f23134h.execute(new n0(9, this, bundle, kmVar));
            return string;
        }
        r8.i.d(this.f23127a, new p7.f((p7.e) new p7.e(2).k(bundle)), kmVar);
        return string;
    }

    @JavascriptInterface
    public String getViewSignals() {
        try {
            u7.k kVar = u7.k.C;
            kVar.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strI = this.f23129c.f12042b.i(this.f23127a, this.f23128b, null);
            if (!this.f23133g) {
                return strI;
            }
            kVar.f33316k.getClass();
            e0.u(this.f23132f, "vsg", new Pair("vlat", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
            return strI;
        } catch (RuntimeException e10) {
            int i4 = z.f37050b;
            a8.m.d("Exception getting view signals. ", e10);
            u7.k.C.f33314h.d("TaggingLibraryJsInterface.getViewSignals", e10);
            return "";
        }
    }

    @JavascriptInterface
    public String getViewSignalsWithTimeout(int i4) {
        if (i4 <= 0) {
            String strM = f0.m(i4, "Invalid timeout for getting view signals. Timeout=", new StringBuilder(String.valueOf(i4).length() + 50));
            int i10 = z.f37050b;
            a8.m.c(strM);
            return "";
        }
        try {
            return (String) ky.f9963a.I(new n(this, 0)).get(Math.min(i4, this.f23131e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            int i11 = z.f37050b;
            a8.m.d("Exception getting view signals with timeout. ", e10);
            u7.k.C.f33314h.d("TaggingLibraryJsInterface.getViewSignalsWithTimeout", e10);
            return e10 instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public void recordClick(String str) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15251vb)).booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        ky.f9963a.execute(new yo0(24, this, str));
    }

    @JavascriptInterface
    public void reportTouchEvent(String str) {
        int i4;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i10 = jSONObject.getInt("x");
            int i11 = jSONObject.getInt("y");
            int i12 = jSONObject.getInt("duration_ms");
            float f10 = (float) jSONObject.getDouble("force");
            int i13 = jSONObject.getInt(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
            if (i13 != 0) {
                i4 = 1;
                if (i13 != 1) {
                    i4 = 2;
                    if (i13 != 2) {
                        i4 = 3;
                        if (i13 != 3) {
                            i4 = -1;
                        }
                    }
                }
            } else {
                i4 = 0;
            }
            try {
                this.f23129c.f12042b.b(MotionEvent.obtain(0L, i12, i4, i10, i11, f10, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (RuntimeException e10) {
                e = e10;
                int i14 = z.f37050b;
                a8.m.d("Failed to parse the touch string. ", e);
                u7.k.C.f33314h.d("TaggingLibraryJsInterface.reportTouchEvent", e);
            } catch (JSONException e11) {
                e = e11;
                int i15 = z.f37050b;
                a8.m.d("Failed to parse the touch string. ", e);
                u7.k.C.f33314h.d("TaggingLibraryJsInterface.reportTouchEvent", e);
            }
        } catch (RuntimeException | JSONException e12) {
            e = e12;
        }
    }
}
