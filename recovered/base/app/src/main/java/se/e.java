package se;

import android.graphics.Rect;
import android.util.Log;
import com.fatfrog.mchost.R;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.ViewfinderView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32118b;

    public /* synthetic */ e(Object obj, int i4) {
        this.f32117a = i4;
        this.f32118b = obj;
    }

    public final void a() {
        int i4 = this.f32117a;
        Object obj = this.f32118b;
        switch (i4) {
            case 0:
                ArrayList arrayList = ((BarcodeView) obj).F;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    ((e) obj2).a();
                }
                break;
            case 1:
                j jVar = (j) obj;
                if (jVar.f32139k) {
                    Log.d("j", "Camera closed; finishing activity");
                    jVar.f32130a.finish();
                }
                break;
        }
    }

    public final void c(Exception exc) {
        switch (this.f32117a) {
            case 0:
                ArrayList arrayList = ((BarcodeView) this.f32118b).F;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((e) obj).c(exc);
                }
                break;
            case 1:
                j jVar = (j) this.f32118b;
                jVar.b(jVar.f32130a.getString(R.string.zxing_msg_camera_framework_bug));
                break;
        }
    }

    public final void e() {
        switch (this.f32117a) {
            case 0:
                ArrayList arrayList = ((BarcodeView) this.f32118b).F;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((e) obj).e();
                }
                break;
            case 1:
                break;
            default:
                ViewfinderView viewfinderView = (ViewfinderView) this.f32118b;
                f fVar = viewfinderView.E;
                if (fVar != null) {
                    Rect framingRect = fVar.getFramingRect();
                    u previewSize = viewfinderView.E.getPreviewSize();
                    if (framingRect != null && previewSize != null) {
                        viewfinderView.F = framingRect;
                        viewfinderView.G = previewSize;
                    }
                }
                viewfinderView.invalidate();
                break;
        }
    }

    public final void g() {
        switch (this.f32117a) {
            case 0:
                ArrayList arrayList = ((BarcodeView) this.f32118b).F;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((e) obj).g();
                }
                break;
        }
    }

    public final void j() {
        switch (this.f32117a) {
            case 0:
                ArrayList arrayList = ((BarcodeView) this.f32118b).F;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ((e) obj).j();
                }
                break;
        }
    }

    private final void b() {
    }

    private final void f() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void d(Exception exc) {
    }
}
