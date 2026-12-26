package te;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.SurfaceHolder;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import se.u;
import u8.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f32923b;

    public /* synthetic */ e(f fVar, int i4) {
        this.f32922a = i4;
        this.f32923b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = null;
        switch (this.f32922a) {
            case 0:
                f fVar = this.f32923b;
                try {
                    Log.d("f", "Opening camera");
                    fVar.f32927c.c();
                    return;
                } catch (Exception e10) {
                    Handler handler = fVar.f32928d;
                    if (handler != null) {
                        handler.obtainMessage(R.id.zxing_camera_error, e10).sendToTarget();
                    }
                    Log.e("f", "Failed to open camera", e10);
                    return;
                }
            case 1:
                f fVar2 = this.f32923b;
                h hVar = fVar2.f32927c;
                try {
                    Log.d("f", "Configuring camera");
                    hVar.b();
                    Handler handler2 = fVar2.f32928d;
                    if (handler2 != null) {
                        u uVar2 = hVar.j;
                        if (uVar2 != null) {
                            int i4 = hVar.f32949k;
                            if (i4 == -1) {
                                throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                            }
                            uVar = i4 % 180 != 0 ? new u(uVar2.f32162b, uVar2.f32161a) : uVar2;
                        }
                        handler2.obtainMessage(R.id.zxing_prewiew_size_ready, uVar).sendToTarget();
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    Handler handler3 = fVar2.f32928d;
                    if (handler3 != null) {
                        handler3.obtainMessage(R.id.zxing_camera_error, e11).sendToTarget();
                    }
                    Log.e("f", "Failed to configure camera", e11);
                    return;
                }
            case 2:
                f fVar3 = this.f32923b;
                h hVar2 = fVar3.f32927c;
                try {
                    Log.d("f", "Starting preview");
                    j7 j7Var = fVar3.f32926b;
                    Camera camera = hVar2.f32940a;
                    SurfaceHolder surfaceHolder = (SurfaceHolder) j7Var.f16542b;
                    if (surfaceHolder != null) {
                        camera.setPreviewDisplay(surfaceHolder);
                    } else {
                        camera.setPreviewTexture((SurfaceTexture) j7Var.f16543c);
                    }
                    hVar2.f();
                    return;
                } catch (Exception e12) {
                    Handler handler4 = fVar3.f32928d;
                    if (handler4 != null) {
                        handler4.obtainMessage(R.id.zxing_camera_error, e12).sendToTarget();
                    }
                    Log.e("f", "Failed to start preview", e12);
                    return;
                }
            default:
                try {
                    Log.d("f", "Closing camera");
                    h hVar3 = this.f32923b.f32927c;
                    b bVar = hVar3.f32942c;
                    if (bVar != null) {
                        bVar.c();
                        hVar3.f32942c = null;
                    }
                    if (hVar3.f32943d != null) {
                        hVar3.f32943d = null;
                    }
                    Camera camera2 = hVar3.f32940a;
                    if (camera2 != null && hVar3.f32944e) {
                        camera2.stopPreview();
                        hVar3.f32950l.f32936a = null;
                        hVar3.f32944e = false;
                    }
                    h hVar4 = this.f32923b.f32927c;
                    Camera camera3 = hVar4.f32940a;
                    if (camera3 != null) {
                        camera3.release();
                        hVar4.f32940a = null;
                    }
                    break;
                } catch (Exception e13) {
                    Log.e("f", "Failed to close camera", e13);
                }
                f fVar4 = this.f32923b;
                fVar4.f32931g = true;
                fVar4.f32928d.sendEmptyMessage(R.id.zxing_camera_closed);
                m mVar = this.f32923b.f32925a;
                synchronized (mVar.f33377e) {
                    int i10 = mVar.f33374b - 1;
                    mVar.f33374b = i10;
                    if (i10 == 0) {
                        synchronized (mVar.f33377e) {
                            ((HandlerThread) mVar.f33376d).quit();
                            mVar.f33376d = null;
                            mVar.f33375c = null;
                        }
                    }
                    break;
                }
                return;
        }
    }
}
