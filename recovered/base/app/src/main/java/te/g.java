package te;

import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.uj0;
import se.u;
import se.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Camera.PreviewCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public oj.a f32936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f32937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f32938c;

    public g(h hVar) {
        this.f32938c = hVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        u uVar = this.f32937b;
        oj.a aVar = this.f32936a;
        if (uVar == null || aVar == null) {
            Log.d("h", "Got preview callback, but no handler or resolution available");
            if (aVar != null) {
                new Exception("No resolution available");
                aVar.g();
                return;
            }
            return;
        }
        try {
            if (bArr == null) {
                throw new NullPointerException("No preview data received");
            }
            v vVar = new v(bArr, uVar.f32161a, uVar.f32162b, camera.getParameters().getPreviewFormat(), this.f32938c.f32949k);
            if (this.f32938c.f32941b.facing == 1) {
                vVar.f32167e = true;
            }
            synchronized (((uj0) aVar.f28842b).D) {
                try {
                    uj0 uj0Var = (uj0) aVar.f28842b;
                    if (uj0Var.f13596a) {
                        ((Handler) uj0Var.f13599d).obtainMessage(R.id.zxing_decode, vVar).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (RuntimeException e10) {
            Log.e("h", "Camera preview failed", e10);
            aVar.g();
        }
    }
}
