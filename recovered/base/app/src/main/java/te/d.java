package te;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f32920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ oj.a f32921c;

    public /* synthetic */ d(f fVar, oj.a aVar, int i4) {
        this.f32919a = i4;
        this.f32920b = fVar;
        this.f32921c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f32919a;
        oj.a aVar = this.f32921c;
        f fVar = this.f32920b;
        switch (i4) {
            case 0:
                if (!fVar.f32930f) {
                    Log.d("f", "Camera is closed, not requesting preview");
                } else {
                    fVar.f32925a.j(new d(fVar, aVar, 1));
                }
                break;
            default:
                h hVar = fVar.f32927c;
                Camera camera = hVar.f32940a;
                if (camera != null && hVar.f32944e) {
                    g gVar = hVar.f32950l;
                    gVar.f32936a = aVar;
                    camera.setOneShotPreviewCallback(gVar);
                    break;
                }
                break;
        }
    }
}
