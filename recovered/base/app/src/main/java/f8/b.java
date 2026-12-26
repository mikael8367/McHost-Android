package f8;

import a8.m;
import android.os.RemoteException;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.ro;
import p7.l;
import r8.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xc.c f21656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView.ScaleType f21657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f21659e;

    public l getMediaContent() {
        return null;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        this.f21658d = true;
        this.f21657c = scaleType;
        i iVar = this.f21659e;
        if (iVar != null) {
            iVar.p(scaleType);
        }
    }

    public void setMediaContent(l lVar) {
        boolean zR;
        this.f21655a = true;
        xc.c cVar = this.f21656b;
        if (cVar != null) {
            cVar.n();
        }
        if (lVar == null) {
            return;
        }
        try {
            ro roVarZzb = lVar.zzb();
            if (roVarZzb != null) {
                if (!lVar.a()) {
                    if (lVar.zza()) {
                        zR = roVarZzb.R(new e9.b(this));
                    }
                    removeAllViews();
                }
                zR = roVarZzb.d3(new e9.b(this));
                if (zR) {
                    return;
                }
                removeAllViews();
            }
        } catch (RemoteException e10) {
            removeAllViews();
            m.d("", e10);
        }
    }
}
