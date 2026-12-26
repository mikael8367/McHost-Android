package e3;

import android.view.View;
import android.view.Window;
import cf.rc;
import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends rc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Window f20524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r8.i f20525f;

    public a1(Window window, r8.i iVar) {
        this.f20524e = window;
        this.f20525f = iVar;
    }

    public final void A(int i4) {
        View decorView = this.f20524e.getDecorView();
        decorView.setSystemUiVisibility((~i4) & decorView.getSystemUiVisibility());
    }

    @Override // cf.rc
    public final void s() {
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((2 & i4) != 0) {
                if (i4 == 1) {
                    z(4);
                } else if (i4 == 2) {
                    z(2);
                } else if (i4 == 8) {
                    ((o) this.f20525f.f31512a).a();
                }
            }
        }
    }

    @Override // cf.rc
    public final void t() {
        A(8192);
    }

    @Override // cf.rc
    public final void u() {
        this.f20524e.getDecorView().setTag(356039078, 2);
        A(2048);
        z(CodedOutputStream.DEFAULT_BUFFER_SIZE);
    }

    public final void z(int i4) {
        View decorView = this.f20524e.getDecorView();
        decorView.setSystemUiVisibility(i4 | decorView.getSystemUiVisibility());
    }
}
