package se;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.zn0;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f32129n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CaptureActivity f32130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DecoratedBarcodeView f32131b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zn0 f32137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ea.g f32138i;
    public final Handler j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32141m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32132c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32133d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32134e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f32135f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32136g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f32139k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n6.d f32140l = new n6.d(this);

    public j(CaptureActivity captureActivity, DecoratedBarcodeView decoratedBarcodeView) {
        e eVar = new e(this, 1);
        this.f32141m = false;
        this.f32130a = captureActivity;
        this.f32131b = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().F.add(eVar);
        this.j = new Handler();
        this.f32137h = new zn0(captureActivity, new g(this, 0));
        this.f32138i = new ea.g(captureActivity);
    }

    public final void a() {
        DecoratedBarcodeView decoratedBarcodeView = this.f32131b;
        te.f fVar = decoratedBarcodeView.getBarcodeView().f32119a;
        if (fVar == null || fVar.f32931g) {
            this.f32130a.finish();
        } else {
            this.f32139k = true;
        }
        decoratedBarcodeView.f18701a.g();
        this.f32137h.b();
    }

    public final void b(String str) {
        CaptureActivity captureActivity = this.f32130a;
        if (captureActivity.isFinishing() || this.f32136g || this.f32139k) {
            return;
        }
        if (str.isEmpty()) {
            str = captureActivity.getString(R.string.zxing_msg_camera_framework_bug);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(captureActivity);
        builder.setTitle(captureActivity.getString(R.string.zxing_app_name));
        builder.setMessage(str);
        builder.setPositiveButton(R.string.zxing_button_ok, new DialogInterface.OnClickListener() { // from class: se.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                this.f32127a.f32130a.finish();
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: se.i
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f32128a.f32130a.finish();
            }
        });
        builder.show();
    }
}
