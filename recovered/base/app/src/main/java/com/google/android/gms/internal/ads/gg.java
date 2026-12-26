package com.google.android.gms.internal.ads;

import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hg f8270b;

    public /* synthetic */ gg(hg hgVar, int i4) {
        this.f8269a = i4;
        this.f8270b = hgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8269a) {
            case 0:
                hg hgVar = this.f8270b;
                hgVar.getClass();
                try {
                    if (hgVar.f8641f == null && hgVar.f8642g) {
                        t7.b bVar = new t7.b(hgVar.f8636a, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, false);
                        bVar.d(true);
                        hgVar.f8641f = bVar;
                        break;
                    }
                } catch (IOException | v8.g | v8.h unused) {
                    hgVar.f8641f = null;
                    return;
                }
                break;
            default:
                yl.a(this.f8270b.f8636a);
                break;
        }
    }
}
