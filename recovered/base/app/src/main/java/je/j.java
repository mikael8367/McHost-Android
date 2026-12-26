package je;

import android.app.ActivityManager;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import androidx.datastore.preferences.protobuf.l1;
import com.google.android.gms.internal.ads.gw0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f25003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f25004b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public gw0 f25006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ne.a f25007e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f25010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25011i;
    public boolean j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f25005c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25008f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25009g = false;

    static {
        Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public j(c cVar, d dVar) {
        ne.a bVar;
        this.f25004b = cVar;
        this.f25003a = dVar;
        String string = UUID.randomUUID().toString();
        this.f25010h = string;
        this.f25006d = new gw0(null);
        e eVar = dVar.f24981g;
        if (eVar == e.HTML || eVar == e.JAVASCRIPT) {
            WebView webView = dVar.f24976b;
            bVar = new ne.b(string);
            if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            bVar.f28454b = new gw0(webView);
        } else {
            bVar = new ne.c(string, Collections.unmodifiableMap(dVar.f24978d));
        }
        this.f25007e = bVar;
        this.f25007e.f();
        le.c.f26636c.f26637a.add(this);
        ne.a aVar = this.f25007e;
        WebView webViewE = aVar.e();
        String str = aVar.f28453a;
        JSONObject jSONObject = new JSONObject();
        oe.b.b(jSONObject, "impressionOwner", cVar.f24970a);
        oe.b.b(jSONObject, "mediaEventsOwner", cVar.f24971b);
        oe.b.b(jSONObject, "creativeType", cVar.f24973d);
        oe.b.b(jSONObject, "impressionType", cVar.f24974e);
        oe.b.b(jSONObject, "isolateVerificationScripts", Boolean.valueOf(cVar.f24972c));
        le.f.f26641a.a(webViewE, "init", jSONObject, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // je.b
    public final void a(View view) {
        if (this.f25009g) {
            return;
        }
        l1.a(view, "AdView is null");
        if (((View) this.f25006d.get()) == view) {
            return;
        }
        this.f25006d = new gw0(view);
        ne.a aVar = this.f25007e;
        aVar.getClass();
        aVar.f28457e = System.nanoTime();
        aVar.f28456d = 1;
        Collection<j> collectionUnmodifiableCollection = Collections.unmodifiableCollection(le.c.f26636c.f26637a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (j jVar : collectionUnmodifiableCollection) {
            if (jVar != this && ((View) jVar.f25006d.get()) == view) {
                jVar.f25006d.clear();
            }
        }
    }

    @Override // je.b
    public final void b() {
        if (this.f25008f) {
            return;
        }
        this.f25008f = true;
        le.c cVar = le.c.f26636c;
        boolean z2 = cVar.f26638b.size() > 0;
        cVar.f26638b.add(this);
        if (!z2) {
            le.g gVarB = le.g.b();
            gVarB.getClass();
            le.b bVar = le.b.f26635e;
            bVar.f10696d = gVarB;
            bVar.f10694b = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z8 = runningAppProcessInfo.importance == 100 || bVar.b();
            bVar.f10695c = z8;
            bVar.a(z8);
            pe.a.f29928g.getClass();
            pe.a.b();
            ke.a aVar = gVarB.f26645c;
            aVar.f25924e = aVar.a();
            aVar.b();
            aVar.f25920a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, aVar);
        }
        float f10 = le.g.b().f26643a;
        ne.a aVar2 = this.f25007e;
        le.f.f26641a.a(aVar2.e(), "setDeviceVolume", Float.valueOf(f10), aVar2.f28453a);
        ne.a aVar3 = this.f25007e;
        Date date = le.a.f26629f.f26631b;
        aVar3.a(date != null ? (Date) date.clone() : null);
        this.f25007e.b(this, this.f25003a);
    }
}
