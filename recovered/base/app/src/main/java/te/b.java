package te;

import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.ArrayList;
import se.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f32911g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Camera f32915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f32916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f32917f;

    static {
        ArrayList arrayList = new ArrayList(2);
        f32911g = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public b(Camera camera, i iVar) {
        n nVar = new n(this, 1);
        this.f32917f = new a(this);
        this.f32916e = new Handler(nVar);
        this.f32915d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        iVar.getClass();
        boolean zContains = f32911g.contains(focusMode);
        this.f32914c = zContains;
        Log.i("b", "Current focus mode '" + focusMode + "'; use auto focus? " + zContains);
        this.f32912a = false;
        b();
    }

    public final synchronized void a() {
        if (!this.f32912a && !this.f32916e.hasMessages(1)) {
            Handler handler = this.f32916e;
            handler.sendMessageDelayed(handler.obtainMessage(1), WebViewScreenCapture.CACHE_TTL_MS);
        }
    }

    public final void b() {
        if (!this.f32914c || this.f32912a || this.f32913b) {
            return;
        }
        try {
            this.f32915d.autoFocus(this.f32917f);
            this.f32913b = true;
        } catch (RuntimeException e10) {
            Log.w("b", "Unexpected exception while focusing", e10);
            a();
        }
    }

    public final void c() {
        this.f32912a = true;
        this.f32913b = false;
        this.f32916e.removeMessages(1);
        if (this.f32914c) {
            try {
                this.f32915d.cancelAutoFocus();
            } catch (RuntimeException e10) {
                Log.w("b", "Unexpected exception while cancelling focusing", e10);
            }
        }
    }
}
