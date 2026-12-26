package e3;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import cf.rc;
import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class b1 extends rc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsController f20529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Window f20530f;

    public b1(Window window, r8.i iVar) {
        this.f20529e = window.getInsetsController();
        this.f20530f = window;
    }

    @Override // cf.rc
    public final void s() {
        this.f20529e.hide(2);
    }

    @Override // cf.rc
    public final void t() {
        if (this.f20530f != null) {
            z(8192);
        }
        this.f20529e.setSystemBarsAppearance(0, 8);
    }

    @Override // cf.rc
    public void u() {
        Window window = this.f20530f;
        if (window == null) {
            this.f20529e.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        z(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | CodedOutputStream.DEFAULT_BUFFER_SIZE);
    }

    public final void z(int i4) {
        View decorView = this.f20530f.getDecorView();
        decorView.setSystemUiVisibility((~i4) & decorView.getSystemUiVisibility());
    }
}
