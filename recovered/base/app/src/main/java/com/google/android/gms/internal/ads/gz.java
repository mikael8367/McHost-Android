package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gz implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f8455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vy f8456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8460f = 1.0f;

    public gz(Context context, vy vyVar) {
        this.f8455a = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.f8456b = vyVar;
    }

    public final void a() {
        boolean z2 = this.f8458d;
        vy vyVar = this.f8456b;
        AudioManager audioManager = this.f8455a;
        if (!z2 || this.f8459e || this.f8460f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (this.f8457c) {
                if (audioManager != null) {
                    this.f8457c = audioManager.abandonAudioFocus(this) == 0;
                }
                vyVar.a();
                return;
            }
            return;
        }
        if (this.f8457c) {
            return;
        }
        if (audioManager != null) {
            this.f8457c = audioManager.requestAudioFocus(this, 3, 2) == 1;
        }
        vyVar.a();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i4) {
        this.f8457c = i4 > 0;
        this.f8456b.a();
    }
}
