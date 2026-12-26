package com.google.android.gms.internal.ads;

import android.media.AudioFocusRequest;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ly {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lu f10380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f10381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a60 f10382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioFocusRequest f10383d;

    public ly(lu luVar, Handler handler, a60 a60Var) {
        this.f10381b = handler;
        this.f10382c = a60Var;
        this.f10380a = luVar;
        this.f10383d = new AudioFocusRequest.Builder(1).setAudioAttributes(a60Var.a()).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(luVar, handler).setAcceptsDelayedFocusGain(true).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly)) {
            return false;
        }
        ly lyVar = (ly) obj;
        return equals(lyVar.f10380a) && Objects.equals(this.f10381b, lyVar.f10381b) && Objects.equals(this.f10382c, lyVar.f10382c);
    }

    public final int hashCode() {
        return Objects.hash(1, this.f10380a, this.f10381b, this.f10382c, Boolean.FALSE);
    }
}
