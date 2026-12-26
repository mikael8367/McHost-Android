package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import cf.g1;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import id.d;
import id.h;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Set;
import oj.a;
import se.b;
import se.f;
import se.k;
import se.l;
import se.n;
import se.p;
import se.q;
import se.r;
import u8.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class BarcodeView extends f {
    public int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public j7 f18695a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public uj0 f18696b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public l f18697c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Handler f18698d0;

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = 1;
        this.f18695a0 = null;
        b bVar = new b(this, 0);
        this.f18697c0 = new m(6, false);
        this.f18698d0 = new Handler(bVar);
    }

    public final k f() {
        k kVar;
        if (this.f18697c0 == null) {
            this.f18697c0 = new m(6, false);
        }
        se.m mVar = new se.m();
        HashMap map = new HashMap();
        map.put(d.F, mVar);
        m mVar2 = (m) this.f18697c0;
        mVar2.getClass();
        EnumMap enumMap = new EnumMap(d.class);
        enumMap.putAll(map);
        EnumMap enumMap2 = (EnumMap) mVar2.f33376d;
        if (enumMap2 != null) {
            enumMap.putAll(enumMap2);
        }
        Set set = (Set) mVar2.f33375c;
        if (set != null) {
            enumMap.put(d.f23844c, set);
        }
        String str = (String) mVar2.f33377e;
        if (str != null) {
            enumMap.put(d.f23846e, str);
        }
        h hVar = new h();
        hVar.c(enumMap);
        int i4 = mVar2.f33374b;
        if (i4 == 0) {
            kVar = new k(hVar);
        } else if (i4 == 1) {
            kVar = new p(hVar);
        } else if (i4 != 2) {
            kVar = new k(hVar);
        } else {
            q qVar = new q(hVar);
            qVar.f32147c = true;
            kVar = qVar;
        }
        mVar.f32144a = kVar;
        return kVar;
    }

    public final void g() {
        TextureView textureView;
        SurfaceView surfaceView;
        i();
        g1.t();
        Log.d("f", "pause()");
        this.E = -1;
        te.f fVar = this.f32119a;
        if (fVar != null) {
            g1.t();
            if (fVar.f32930f) {
                fVar.f32925a.j(fVar.f32935l);
            } else {
                fVar.f32931g = true;
            }
            fVar.f32930f = false;
            this.f32119a = null;
            this.C = false;
        } else {
            this.f32121c.sendEmptyMessage(R.id.zxing_camera_closed);
        }
        if (this.L == null && (surfaceView = this.f32123e) != null) {
            surfaceView.getHolder().removeCallback(this.S);
        }
        if (this.L == null && (textureView = this.f32124f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.I = null;
        this.J = null;
        this.N = null;
        m mVar = this.D;
        r rVar = (r) mVar.f33376d;
        if (rVar != null) {
            rVar.disable();
        }
        mVar.f33376d = null;
        mVar.f33375c = null;
        mVar.f33377e = null;
        this.U.j();
    }

    public l getDecoderFactory() {
        return this.f18697c0;
    }

    public final void h() {
        i();
        if (this.W == 1 || !this.C) {
            return;
        }
        uj0 uj0Var = new uj0(getCameraInstance(), f(), this.f18698d0);
        this.f18696b0 = uj0Var;
        uj0Var.C = getPreviewFramingRect();
        uj0 uj0Var2 = this.f18696b0;
        uj0Var2.getClass();
        g1.t();
        HandlerThread handlerThread = new HandlerThread("uj0");
        uj0Var2.f13598c = handlerThread;
        handlerThread.start();
        uj0Var2.f13599d = new Handler(((HandlerThread) uj0Var2.f13598c).getLooper(), (n) uj0Var2.E);
        uj0Var2.f13596a = true;
        te.f fVar = (te.f) uj0Var2.f13597b;
        fVar.f32932h.post(new te.d(fVar, (a) uj0Var2.F, 0));
    }

    public final void i() {
        uj0 uj0Var = this.f18696b0;
        if (uj0Var != null) {
            uj0Var.getClass();
            g1.t();
            synchronized (uj0Var.D) {
                uj0Var.f13596a = false;
                ((Handler) uj0Var.f13599d).removeCallbacksAndMessages(null);
                ((HandlerThread) uj0Var.f13598c).quit();
            }
            this.f18696b0 = null;
        }
    }

    public void setDecoderFactory(l lVar) {
        g1.t();
        this.f18697c0 = lVar;
        uj0 uj0Var = this.f18696b0;
        if (uj0Var != null) {
            uj0Var.f13600e = f();
        }
    }
}
