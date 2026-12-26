package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j51 f15786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f15787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dv1 f15788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a60 f15789d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15791f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ly f15793h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f15792g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15790e = 0;

    public zv(Context context, Looper looper, dv1 dv1Var) {
        this.f15786a = yv0.b(new cv(context));
        this.f15788c = dv1Var;
        this.f15787b = new Handler(looper);
    }

    public final void a(a60 a60Var) {
        if (Objects.equals(this.f15789d, a60Var)) {
            return;
        }
        this.f15789d = a60Var;
        this.f15791f = a60Var == null ? 0 : 1;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.lu] */
    public final int b(int i4, boolean z2) {
        if (i4 == 1 || this.f15791f != 1) {
            d();
            e(0);
            return 1;
        }
        if (!z2) {
            int i10 = this.f15790e;
            if (i10 == 1) {
                return -1;
            }
            if (i10 == 3) {
                return 0;
            }
        } else if (this.f15790e != 2) {
            if (this.f15793h == null) {
                a60 a60Var = a60.f6143b;
                a60 a60Var2 = this.f15789d;
                a60Var2.getClass();
                ?? r7 = new AudioManager.OnAudioFocusChangeListener() { // from class: com.google.android.gms.internal.ads.lu
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final /* synthetic */ void onAudioFocusChange(int i11) {
                        zv zvVar = this.f10313a;
                        zvVar.getClass();
                        if (i11 == -3 || i11 == -2) {
                            if (i11 != -2) {
                                zvVar.e(4);
                                return;
                            } else {
                                zvVar.f(0);
                                zvVar.e(3);
                                return;
                            }
                        }
                        if (i11 == -1) {
                            zvVar.f(-1);
                            zvVar.d();
                            zvVar.e(1);
                        } else if (i11 != 1) {
                            a4.a.s(new StringBuilder(String.valueOf(i11).length() + 27), "Unknown focus change type: ", i11, "AudioFocusManager");
                        } else {
                            zvVar.e(2);
                            zvVar.f(1);
                        }
                    }
                };
                Handler handler = this.f15787b;
                handler.getClass();
                this.f15793h = new ly(r7, handler, a60Var2);
            }
            AudioManager audioManager = (AudioManager) this.f15786a.mo48zza();
            AudioFocusRequest audioFocusRequest = this.f15793h.f10383d;
            audioFocusRequest.getClass();
            int iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
            if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
                e(2);
                return 1;
            }
            e(1);
            return -1;
        }
        return 1;
    }

    public final void c() {
        this.f15788c = null;
        d();
        e(0);
    }

    public final void d() {
        int i4 = this.f15790e;
        if (i4 == 1 || i4 == 0 || this.f15793h == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f15786a.mo48zza();
        AudioFocusRequest audioFocusRequest = this.f15793h.f10383d;
        audioFocusRequest.getClass();
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    public final void e(int i4) {
        if (this.f15790e == i4) {
            return;
        }
        this.f15790e = i4;
        float f10 = i4 == 4 ? 0.2f : 1.0f;
        if (this.f15792g != f10) {
            this.f15792g = f10;
            dv1 dv1Var = this.f15788c;
            if (dv1Var != null) {
                dv1Var.C.e(34);
            }
        }
    }

    public final void f(int i4) {
        dv1 dv1Var = this.f15788c;
        if (dv1Var != null) {
            Handler handler = dv1Var.C.f6314a;
            xp0 xp0VarI = aq0.i();
            xp0VarI.f14615a = handler.obtainMessage(33, i4, 0);
            xp0VarI.a();
        }
    }
}
